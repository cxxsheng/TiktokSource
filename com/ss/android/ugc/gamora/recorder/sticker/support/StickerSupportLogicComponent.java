package com.ss.android.ugc.gamora.recorder.sticker.support;

import O.O;
import X.AbstractC694000R3z;
import X.C0R1H;
import X.C0R40;
import X.C1339120kqJ;
import X.C1G59;
import X.C680150QfK;
import X.C680170QfM;
import X.C693890R3o;
import X.InterfaceC383470Ety;
import X.InterfaceC429690GmK;
import X.InterfaceC680210QfQ;
import X.InterfaceC683220QkH;
import X.InterfaceC684500QmL;
import X.InterfaceC687550QrG;
import X.InterfaceC688480Qsl;
import X.InterfaceC697230RGk;
import Y.AObjectS286S0100000_16;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bef.effectsdk.view.BEFView;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class StickerSupportLogicComponent extends LogicComponent<InterfaceC683220QkH> implements InterfaceC683220QkH, InterfaceC429690GmK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final int b;
    public BEFView c;
    public final C680150QfK d;
    public final FragmentActivity e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final C693890R3o i;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerSupportLogicComponent.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        BEFView bEFView = this.c;
        if (bEFView != null) {
            bEFView.onPause();
            ViewGroup viewGroup = (ViewGroup) this.f.getValue();
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bEFView);
            }
            bEFView.onDestroy();
        }
        this.c = null;
        ((LifecycleOwner) this.h.getValue()).getLifecycle().removeObserver(this.i);
    }

    public final void u0() {
        View view;
        int[] iArr;
        if (!this.e.isDestroyed() && !this.e.isFinishing() && (view = (View) this.f.getValue()) != null && (iArr = (int[]) this.g.getValue()) != null && iArr.length >= 2) {
            AVScreenAdaptPresenter.LIZ.LIZJ(iArr[0], iArr[1], view);
        }
    }

    public final void z0() {
        long effectHandler = ((C0R1H) this.d.getValue(this, j[0])).l0().getEffectController().getEffectHandler();
        BEFView bEFView = this.c;
        if (bEFView != null) {
            bEFView.attachEffect(effectHandler);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((C0R1H) this.d.getValue(this, j[0])).oS0().observe(this, new AObjectS286S0100000_16(this, 854));
        if (this.a.LIZLLL(InterfaceC697230RGk.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC697230RGk.class, new ALambdaS900S0100000_16(this, 1361));
        }
        if (this.a.LIZLLL(InterfaceC684500QmL.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 1362));
        }
        if (this.a.LIZLLL(InterfaceC688480Qsl.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688480Qsl.class, new ALambdaS900S0100000_16(this, 1363));
        }
        u0();
    }

    @Override // X.InterfaceC429690GmK
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        u0();
    }

    public static BEFView.FitMode t0(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return BEFView.FitMode.NO_CLIP;
                    }
                    return BEFView.FitMode.FIT_WIDTH_BOTTOM;
                }
                return BEFView.FitMode.FILL_SCREEN;
            }
            return BEFView.FitMode.FIT_HEIGHT;
        }
        return BEFView.FitMode.FIT_WIDTH;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0R3o] */
    public StickerSupportLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = R.id.vps;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1283));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(861));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1282));
        this.i = new ByteXGenericLifecycleObserver() { // from class: X.0R3o
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                BEFView bEFView = this.a.c;
                if (bEFView != null) {
                    bEFView.onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                BEFView bEFView = this.a.c;
                if (bEFView != null) {
                    bEFView.onResume();
                }
                this.a.z0();
            }
        };
    }

    public final void s0(JSONObject jSONObject) {
        FragmentActivity fragmentActivity = this.e;
        double dOptDouble = jSONObject.optDouble("befViewRenderFPS");
        int iOptInt = jSONObject.optInt("befViewFitMode", -1);
        BEFView.Builder builderObtain = BEFView.Builder.obtain();
        int[] iArr = (int[]) this.g.getValue();
        if (iArr != null && iArr.length >= 2) {
            builderObtain.setRenderSize(iArr[0], iArr[1]);
        }
        if (!Double.isNaN(dOptDouble)) {
            builderObtain.setFPS(dOptDouble);
        }
        if (t0(iOptInt) != null) {
            builderObtain.setFitMode(t0(iOptInt));
        }
        BEFView bEFViewBuild = builderObtain.build(fragmentActivity);
        this.c = bEFViewBuild;
        if (bEFViewBuild != null) {
            bEFViewBuild.setOpaque(false);
        }
        z0();
        ViewGroup viewGroup = (ViewGroup) this.f.getValue();
        if (viewGroup != null) {
            viewGroup.addView(this.c);
        }
    }

    public final void x0(Effect effect) {
        BEFView bEFView = this.c;
        if (bEFView != null) {
            bEFView.setStickerPath("");
        }
        BEFView bEFView2 = this.c;
        if (bEFView2 != null) {
            bEFView2.onPause();
            ViewGroup viewGroup = (ViewGroup) this.f.getValue();
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bEFView2);
            }
            bEFView2.onDestroy();
        }
        this.c = null;
        if (effect == null || TextUtils.isEmpty(effect.getSdkExtra())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(effect.getSdkExtra());
            String strOptString = jSONObject.optString("befViewResRoot");
            if (!TextUtils.isEmpty(strOptString)) {
                s0(jSONObject);
                new StringBuilder();
                String strC = O.C(effect.getUnzipPath(), File.separator, strOptString);
                BEFView bEFView3 = this.c;
                if (bEFView3 != null) {
                    bEFView3.setStickerPath(strC);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.st.sup.sti30", "sestisupres2pat", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C1339120kqJ.LIZIZ, "fail to get sticker support resource path from sticker.sdkExtra");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
