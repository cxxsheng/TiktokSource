package com.ss.android.ugc.aweme.o.oplayer.modules.physical;

import X.C1683950toU;
import X.C2330908y0;
import X.C23529093s;
import X.C870203Ll;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OBrightnessControlPresenter extends OBasePhysicalPresenter {
    public final C1683950toU e;
    public final Lazy f;
    public float g;
    public float h;
    public float i;
    public int j;
    public boolean k;

    public final float V() {
        WindowManager.LayoutParams attributes;
        Float fValueOf;
        Window window = QPresenterKt.getActivity(this).getWindow();
        if (window != null && (attributes = window.getAttributes()) != null && (fValueOf = Float.valueOf(attributes.screenBrightness)) != null && fValueOf.floatValue() >= 0.0f && fValueOf != null) {
            return fValueOf.floatValue();
        }
        try {
            int i = Settings.System.getInt(QPresenterKt.getActivity(this).getContentResolver(), "screen_brightness");
            if (i > 0) {
                float f = i;
                if (f < ((Number) this.f.getValue()).floatValue()) {
                    return (f * 1.0f) / ((Number) this.f.getValue()).floatValue();
                }
                return 0.5f;
            }
            return 0.5f;
        } catch (Settings.SettingNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.opl.mod1.phy.obr", "gcur1sysbri", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
            return 0.5f;
        }
    }

    public OBrightnessControlPresenter(C1683950toU param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.e = param;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 560));
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.physical.OBasePhysicalPresenter, com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        QArchLiveData<C2330908y0> qArchLiveData;
        super.onBind(qModel);
        C23529093s c23529093sT = T();
        if (c23529093sT != null && (qArchLiveData = c23529093sT.q) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), new C870203Ll(new ALambdaS917S0100000_33(this, 492)));
        }
    }
}
