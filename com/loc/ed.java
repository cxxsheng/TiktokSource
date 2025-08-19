package com.loc;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes41.dex */
public final class ed extends eb {
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8235m;
    public int n;
    public int o;

    public ed() {
        this.l = UserPublishActiveness.INVALID_VALUE;
        this.f8235m = UserPublishActiveness.INVALID_VALUE;
        this.n = UserPublishActiveness.INVALID_VALUE;
        this.o = UserPublishActiveness.INVALID_VALUE;
    }

    public ed(boolean z, boolean z2) {
        super(z, z2);
        this.l = UserPublishActiveness.INVALID_VALUE;
        this.f8235m = UserPublishActiveness.INVALID_VALUE;
        this.n = UserPublishActiveness.INVALID_VALUE;
        this.o = UserPublishActiveness.INVALID_VALUE;
    }

    @Override // com.loc.eb
    /* renamed from: a */
    public final eb clone() {
        ed edVar = new ed(this.h, this.i);
        edVar.a(this);
        edVar.j = this.j;
        edVar.k = this.k;
        edVar.l = this.l;
        edVar.f8235m = this.f8235m;
        edVar.n = this.n;
        edVar.o = this.o;
        return edVar;
    }

    @Override // com.loc.eb
    public final /* synthetic */ Object clone() {
        return clone();
    }

    @Override // com.loc.eb
    public final String toString() {
        return "AmapCellGsm{lac=" + this.j + ", cid=" + this.k + ", psc=" + this.l + ", arfcn=" + this.f8235m + ", bsic=" + this.n + ", timingAdvance=" + this.o + ", mcc='" + this.a + "', mnc='" + this.b + "', signalStrength=" + this.c + ", asuLevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.h + ", newApi=" + this.i + '}';
    }
}
