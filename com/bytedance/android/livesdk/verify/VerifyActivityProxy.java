package com.bytedance.android.livesdk.verify;

import X.C1415890mq8;
import X.C1634230sWI;
import X.C1713006gX;
import X.C280640AsV;
import X.InterfaceC1416290mqm;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "using for ppx")
/* loaded from: classes25.dex */
public final class VerifyActivityProxy extends C280640AsV {
    public InterfaceC1416290mqm c;
    public Fragment d;
    public String e;
    public String f;

    @Override // X.C280640AsV, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C280640AsV
    public final boolean LIZIZ() {
        Fragment fragment = this.d;
        if (fragment != null && fragment.getActivity() != null) {
            InterfaceC1416290mqm interfaceC1416290mqm = this.c;
            Intrinsics.checkNotNull(interfaceC1416290mqm);
            interfaceC1416290mqm.onBackPressed();
            return true;
        }
        return false;
    }

    @Override // X.C280640AsV
    public final void onCreate() {
        super.onCreate();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this.a, R.layout.__res_0x7f0d3799);
        C1713006gX.LIZLLL().getClass();
        ((InterfaceC918970Zue) ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationEntrance().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ(this.a))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1169), 563));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1415890mq8.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ(this.a))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1170), 563));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyActivityProxy(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
