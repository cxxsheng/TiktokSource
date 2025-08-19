package com.bytedance.android.livesdkapi.ktv;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.multianchor.model.MicDress;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class KtvSeatModel {
    public final String LIZ;
    public final int LIZIZ;
    public final IImageModel LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final MicDress LJII;
    public final Long LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvSeatModel)) {
            return false;
        }
        KtvSeatModel ktvSeatModel = (KtvSeatModel) obj;
        return Intrinsics.areEqual(this.LIZ, ktvSeatModel.LIZ) && this.LIZIZ == ktvSeatModel.LIZIZ && Intrinsics.areEqual(this.LIZJ, ktvSeatModel.LIZJ) && Intrinsics.areEqual(this.LIZLLL, ktvSeatModel.LIZLLL) && Intrinsics.areEqual(this.LJ, ktvSeatModel.LJ) && this.LJFF == ktvSeatModel.LJFF && this.LJI == ktvSeatModel.LJI && Intrinsics.areEqual(this.LJII, ktvSeatModel.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, ktvSeatModel.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        IImageModel iImageModel = this.LIZJ;
        int iHashCode2 = (((((((((iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        MicDress micDress = this.LJII;
        int iHashCode3 = (iHashCode2 + (micDress == null ? 0 : micDress.hashCode())) * 31;
        Long l = this.LJIIIIZZ;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvSeatModel(userId=");
        sb.append(this.LIZ);
        sb.append(", userPosition=");
        sb.append(this.LIZIZ);
        sb.append(", avatarMedium=");
        sb.append(this.LIZJ);
        sb.append(", nickName=");
        sb.append(this.LIZLLL);
        sb.append(", interactIdStr=");
        sb.append(this.LJ);
        sb.append(", gender=");
        sb.append(this.LJFF);
        sb.append(", silenceStatus=");
        sb.append(this.LJI);
        sb.append(", micDress=");
        sb.append(this.LJII);
        sb.append(", followStatus=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IImageModel getAvatarMedium() {
        return this.LIZJ;
    }

    public final String getUserId() {
        return this.LIZ;
    }

    public KtvSeatModel(String userId, int i, IImageModel iImageModel, String nickName, String interactIdStr, int i2, int i3, MicDress micDress, Long l, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        i3 = (i4 & 64) != 0 ? 0 : i3;
        micDress = (i4 & 128) != 0 ? null : micDress;
        l = (i4 & 256) != 0 ? null : l;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(interactIdStr, "interactIdStr");
        this.LIZ = userId;
        this.LIZIZ = i;
        this.LIZJ = iImageModel;
        this.LIZLLL = nickName;
        this.LJ = interactIdStr;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = micDress;
        this.LJIIIIZZ = l;
    }
}
