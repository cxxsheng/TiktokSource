package com.loc;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes41.dex */
public final class ef extends eb {
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8237m;

    public ef() {
        this.l = UserPublishActiveness.INVALID_VALUE;
        this.f8237m = UserPublishActiveness.INVALID_VALUE;
    }

    public ef(boolean z, boolean z2) {
        super(z, z2);
        this.l = UserPublishActiveness.INVALID_VALUE;
        this.f8237m = UserPublishActiveness.INVALID_VALUE;
    }

    @Override // com.loc.eb
    /* renamed from: a */
    public final eb clone() {
        ef efVar = new ef(this.h, this.i);
        efVar.a(this);
        efVar.j = this.j;
        efVar.k = this.k;
        efVar.l = this.l;
        efVar.f8237m = this.f8237m;
        return efVar;
    }

    @Override // com.loc.eb
    public final /* synthetic */ Object clone() {
        return clone();
    }

    @Override // com.loc.eb
    public final String toString() {
        return "AmapCellWcdma{lac=" + this.j + ", cid=" + this.k + ", psc=" + this.l + ", uarfcn=" + this.f8237m + ", mcc='" + this.a + "', mnc='" + this.b + "', signalStrength=" + this.c + ", asuLevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.h + ", newApi=" + this.i + '}';
    }
}
