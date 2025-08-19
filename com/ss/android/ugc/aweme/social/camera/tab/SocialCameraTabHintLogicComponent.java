package com.ss.android.ugc.aweme.social.camera.tab;

import X.C0QW0;
import X.C1G59;
import X.C675800QVz;
import X.C680160QfL;
import X.C680170QfM;
import X.C756860Tfl;
import X.C763150Tpu;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC675780QVx;
import X.InterfaceC680210QfQ;
import X.InterfaceC688740QtB;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class SocialCameraTabHintLogicComponent extends LogicComponent<InterfaceC688740QtB> implements InterfaceC688740QtB, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final Lazy c;
    public boolean d;
    public boolean e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "SocialCameraTabHintLogicComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.SHOOT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SocialCameraTabHintLogicComponent.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC688740QtB
    public final void QC() {
        Log.INSTANCE.d("SocialCameraTabHintLogicComponent", "tryHandleHideHint");
        this.e = true;
        InterfaceC675780QVx interfaceC675780QVxLJFF = C763150Tpu.LIZIZ.LJFF();
        if (interfaceC675780QVxLJFF != null) {
            interfaceC675780QVxLJFF.LIZLLL();
        }
        View view = (View) this.c.getValue();
        if (view != null) {
            C0QW0.LIZIZ.LIZJ(this.a, CameraShootMode.SHOOT_MODE_STORY.getUiTag(), false, view);
        }
    }

    @Override // X.InterfaceC688740QtB
    public final void vP() {
        Boolean boolValueOf;
        View view = (View) this.c.getValue();
        if (view == null) {
            return;
        }
        C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialCameraTabHintLogicComponent, tryHandleShowHint hasShowedHint = ");
        sb.append(this.d);
        sb.append(", hasClickedHint = ");
        sb.append(this.e);
        sb.append(", canShowHint = ");
        C763150Tpu c763150Tpu = C763150Tpu.LIZIZ;
        InterfaceC675780QVx interfaceC675780QVxLJFF = c763150Tpu.LJFF();
        if (interfaceC675780QVxLJFF != null) {
            boolValueOf = Boolean.valueOf(interfaceC675780QVxLJFF.LJFF());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
        if (this.d) {
            if (!this.e) {
                s0(view);
                C675800QVz.LIZ = true;
                return;
            }
            return;
        }
        InterfaceC675780QVx interfaceC675780QVxLJFF2 = c763150Tpu.LJFF();
        if (interfaceC675780QVxLJFF2 == null || !interfaceC675780QVxLJFF2.LJFF()) {
            return;
        }
        this.d = true;
        s0(view);
        C675800QVz.LIZ = true;
        InterfaceC675780QVx interfaceC675780QVxLJFF3 = c763150Tpu.LJFF();
        if (interfaceC675780QVxLJFF3 == null) {
            return;
        }
        interfaceC675780QVxLJFF3.LIZIZ();
    }

    public SocialCameraTabHintLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, Activity.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 761));
    }

    public final void s0(View view) {
        ViewGroup viewGroup;
        C0QW0.LIZIZ.LIZJ(this.a, CameraShootMode.SHOOT_MODE_STORY.getUiTag(), false, view);
        try {
            ViewParent parent = view.getParent();
            Unit unit = null;
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.tab.SocialCameraTabHintLogicComponent", "safeShowHintView", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C0QW0.LIZIZ.LIZJ(this.a, CameraShootMode.SHOOT_MODE_STORY.getUiTag(), true, view);
    }
}
