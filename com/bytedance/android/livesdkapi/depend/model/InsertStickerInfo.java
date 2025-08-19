package com.bytedance.android.livesdkapi.depend.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class InsertStickerInfo {
    public final InsertEffectType LIZ;
    public final Sticker LIZIZ;
    public final Effect LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InsertStickerInfo)) {
            return false;
        }
        InsertStickerInfo insertStickerInfo = (InsertStickerInfo) obj;
        return this.LIZ == insertStickerInfo.LIZ && Intrinsics.areEqual(this.LIZIZ, insertStickerInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, insertStickerInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, insertStickerInfo.LIZLLL) && this.LJ == insertStickerInfo.LJ && this.LJFF == insertStickerInfo.LJFF && this.LJI == insertStickerInfo.LJI && Intrinsics.areEqual(this.LJII, insertStickerInfo.LJII) && this.LJIIIIZZ == insertStickerInfo.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Sticker sticker = this.LIZIZ;
        int iHashCode2 = (iHashCode + (sticker == null ? 0 : sticker.hashCode())) * 31;
        Effect effect = this.LIZJ;
        return ((((((((((((iHashCode2 + (effect != null ? effect.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InsertStickerInfo(insertType=");
        sb.append(this.LIZ);
        sb.append(", sticker=");
        sb.append(this.LIZIZ);
        sb.append(", effect=");
        sb.append(this.LIZJ);
        sb.append(", insertTabKey=");
        sb.append(this.LIZLLL);
        sb.append(", shouldForcePopUp=");
        sb.append(this.LJ);
        sb.append(", shouldForceShowDialog=");
        sb.append(this.LJFF);
        sb.append(", newDialog=");
        sb.append(this.LJI);
        sb.append(", secondaryTabKey=");
        sb.append(this.LJII);
        sb.append(", shouldForceInsert=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Effect getEffect() {
        return this.LIZJ;
    }

    public final String getInsertTabKey() {
        return this.LIZLLL;
    }

    public final InsertEffectType getInsertType() {
        return this.LIZ;
    }

    public final boolean getShouldForceInsert() {
        return this.LJIIIIZZ;
    }

    public final boolean getShouldForceShowDialog() {
        return this.LJFF;
    }

    public final Sticker getSticker() {
        return this.LIZIZ;
    }

    public /* synthetic */ InsertStickerInfo(InsertEffectType insertEffectType, Sticker sticker, Effect effect, String str, boolean z, boolean z2, boolean z3, String str2, int i) {
        this(insertEffectType, sticker, effect, str, z, z2, (i & 64) != 0 ? false : z3, (i & 128) != 0 ? "" : str2, false);
    }

    public InsertStickerInfo(InsertEffectType insertType, Sticker sticker, Effect effect, String insertTabKey, boolean z, boolean z2, boolean z3, String secondaryTabKey, boolean z4) {
        Intrinsics.checkNotNullParameter(insertType, "insertType");
        Intrinsics.checkNotNullParameter(insertTabKey, "insertTabKey");
        Intrinsics.checkNotNullParameter(secondaryTabKey, "secondaryTabKey");
        this.LIZ = insertType;
        this.LIZIZ = sticker;
        this.LIZJ = effect;
        this.LIZLLL = insertTabKey;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = secondaryTabKey;
        this.LJIIIIZZ = z4;
    }
}
