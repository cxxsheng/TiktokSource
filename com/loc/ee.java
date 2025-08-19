package com.loc;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes41.dex */
public final class ee extends eb {
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8236m;
    public int n;

    public ee() {
        this.l = UserPublishActiveness.INVALID_VALUE;
        this.f8236m = UserPublishActiveness.INVALID_VALUE;
        this.n = UserPublishActiveness.INVALID_VALUE;
    }

    public ee(boolean z) {
        super(z, true);
        this.l = UserPublishActiveness.INVALID_VALUE;
        this.f8236m = UserPublishActiveness.INVALID_VALUE;
        this.n = UserPublishActiveness.INVALID_VALUE;
    }

    @Override // com.loc.eb
    /* renamed from: a */
    public final eb clone() {
        ee eeVar = new ee(this.h);
        eeVar.a(this);
        eeVar.j = this.j;
        eeVar.k = this.k;
        eeVar.l = this.l;
        eeVar.f8236m = this.f8236m;
        eeVar.n = this.n;
        return eeVar;
    }

    @Override // com.loc.eb
    public final /* synthetic */ Object clone() {
        return clone();
    }

    @Override // com.loc.eb
    public final String toString() {
        return "AmapCellLte{tac=" + this.j + ", ci=" + this.k + ", pci=" + this.l + ", earfcn=" + this.f8236m + ", timingAdvance=" + this.n + ", mcc='" + this.a + "', mnc='" + this.b + "', signalStrength=" + this.c + ", asuLevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.h + ", newApi=" + this.i + '}';
    }
}
