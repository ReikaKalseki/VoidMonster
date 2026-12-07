package Reika.VoidMonster.API;

import net.minecraft.util.DamageSource;

public interface VoidMonsterMob {

	public boolean isNetherVoid();

	public boolean isGhost();

	public float getDamageCap(DamageSource src, float dmg);

	public boolean isHealing();

}
