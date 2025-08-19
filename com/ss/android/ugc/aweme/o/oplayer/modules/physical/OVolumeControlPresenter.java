package com.ss.android.ugc.aweme.o.oplayer.modules.physical;

import X.C1683950toU;
import X.C2330908y0;
import X.C2331108y2;
import X.C2336108yq;
import X.C23529093s;
import X.C505760Jlj;
import X.C878700YSj;
import android.media.AudioManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OVolumeControlPresenter extends OBasePhysicalPresenter {
    public final C1683950toU e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public int i;
    public float j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11463m;

    public final int W() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final int V() {
        if (C878700YSj.LIZ < 0) {
            try {
                C878700YSj.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume((AudioManager) this.f.getValue(), 3);
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.opl.mod1.phy.ovo", "invo", "java/lang/NullPointerException", ProfileManager.VERSION);
            }
        }
        return C878700YSj.LIZ;
    }

    public OVolumeControlPresenter(C1683950toU param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.e = param;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, NitaOptAB.OPEN_ALL));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 721));
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.physical.OBasePhysicalPresenter, com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        QArchLiveData<C2330908y0> qArchLiveData;
        super.onBind(qModel);
        C23529093s c23529093sT = T();
        if (c23529093sT != null && (qArchLiveData = c23529093sT.q) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), new C505760Jlj(new ALambdaS917S0100000_33(this, 493)));
        }
    }

    public final void X(Float f) {
        MutableLiveData<C2336108yq> mutableLiveData;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 2;
        int iV = V();
        this.i = iV;
        this.f11463m = false;
        float fW = (iV * 1.0f) / W();
        if (f != null) {
            this.c = new C2331108y2(f.floatValue(), fW);
            this.d = new C2331108y2(0.0f, 0.0f);
        }
        C23529093s c23529093sT = T();
        if (c23529093sT != null && (mutableLiveData = c23529093sT.u) != null) {
            mutableLiveData.setValue(new C2336108yq(true, false, false, fW));
        }
    }
}
