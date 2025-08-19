package com.ss.android.ugc.aweme.shortvideo.ui.camera;

import X.AbstractC2274651Dts;
import X.C1G59;
import X.C2274291DtI;
import X.C530450KkS;
import X.C680150QfK;
import X.C680170QfM;
import X.C687690QrU;
import X.C690140QvR;
import X.C690300Qvh;
import X.C692300Qyv;
import X.InterfaceC680210QfQ;
import X.InterfaceC689810Quu;
import X.InterfaceC690160QvT;
import X.InterfaceC690230Qva;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.property.ToolLowEndLazyUiComponent;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.MainRecordRootScene;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS20S1400000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public class MainRecordRootScene extends AbstractC2274651Dts implements InterfaceC680210QfQ, InterfaceC689810Quu {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final Bundle b;
    public final C680150QfK c;
    public final C692300Qyv<Boolean> d;
    public InterfaceC690230Qva e;
    public final Lazy f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C692300Qyv<Boolean> LLJJIJIL() {
        if (SupportRecordComponentsLoadOnDemand.LIZ()) {
            return this.d;
        }
        return null;
    }

    public AttachOption LLJJJ() {
        if (SupportRecordComponentsLoadOnDemand.LIZ()) {
            return AttachOption.LAZY;
        }
        return AttachOption.IMMEDIATE;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.c.getValue(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MainRecordRootScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    public void LLJJIJIIJIL() {
        String string;
        C1G59.LIZJ(C530450KkS.LIZIZ, "ZAG-D MainCameraScene-bindComponents: ");
        C690300Qvh.LIZIZ(this, AFLambdaS371S0000000_16.get$arr$(285));
        C2274291DtI.LIZIZ(this, false, new ALambdaS900S0100000_16(this, 716), 3);
        Bundle bundle = this.b;
        ArrayList parcelableArrayList = null;
        if (bundle != null) {
            string = bundle.getString("update_effect_id");
        } else {
            string = null;
        }
        Bundle bundle2 = this.b;
        if (bundle2 != null) {
            parcelableArrayList = bundle2.getParcelableArrayList("update_effect_extra");
        }
        AlsDSLKt.LIZIZ(this, new ALambdaS20S1400000_16(LLJJJ(), (AttachOption) LLJJIJIL(), (C692300Qyv<Boolean>) this, (MainRecordRootScene) string, (String) parcelableArrayList, (ArrayList<StickerWrapper>) 3));
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.d.LJFF(Boolean.FALSE);
        Lazy lazy = ToolLowEndLazyUiComponent.LIZIZ;
        if (((ToolLowEndLazyUiComponent.Config) lazy.getValue()).getEnable()) {
            if (((ToolLowEndLazyUiComponent.Config) lazy.getValue()).getOnlyHotLazy() && ToolLowEndLazyUiComponent.LIZJ) {
                ToolLowEndLazyUiComponent.LIZJ = false;
            } else {
                SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0Qur
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                            return;
                        }
                        final MainRecordRootScene mainRecordRootScene = this.a;
                        final ScheduleType scheduleType = ScheduleType.ACTIVITY_ENTER_ANIMATION_END;
                        if (scheduleType.compareTo(C690140QvR.LIZIZ) <= 0) {
                            mainRecordRootScene.d.LJFF(Boolean.TRUE);
                        } else {
                            C690140QvR.LIZ.add(new InterfaceC690160QvT() { // from class: X.0Qut
                                @Override // X.InterfaceC690160QvT
                                public final void LIZ(ScheduleType state) {
                                    Intrinsics.checkNotNullParameter(state, "state");
                                    if (scheduleType == state) {
                                        mainRecordRootScene.d.LJFF(Boolean.TRUE);
                                    }
                                }
                            });
                        }
                        this.a.LLJJIJIIJIL();
                    }
                }, ((ToolLowEndLazyUiComponent.Config) lazy.getValue()).getLazyTime());
                return;
            }
        }
        final ScheduleType scheduleType = ScheduleType.ACTIVITY_ENTER_ANIMATION_END;
        if (scheduleType.compareTo(C690140QvR.LIZIZ) <= 0) {
            this.d.LJFF(Boolean.TRUE);
        } else {
            C690140QvR.LIZ.add(new InterfaceC690160QvT() { // from class: X.0Qus
                @Override // X.InterfaceC690160QvT
                public final void LIZ(ScheduleType state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (scheduleType == state) {
                        this.d.LJFF(Boolean.TRUE);
                    }
                }
            });
        }
        LLJJIJIIJIL();
    }

    public MainRecordRootScene(ObjectContainer diContainer, Bundle bundle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = bundle;
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = new C692300Qyv<>(Boolean.FALSE);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(612));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater p0, ViewGroup p1, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            int iIntValue = ((Number) this.f.getValue()).intValue();
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C687690QrU.LIZIZ(iIntValue, activityRequireActivity);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(p0, ((Number) this.f.getValue()).intValue(), p1, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
