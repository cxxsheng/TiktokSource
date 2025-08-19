package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.AbstractC2274651Dts;
import X.C06TN;
import X.C0GLV;
import X.C0GOD;
import X.C0GT0;
import X.C420200GSx;
import X.C420220GSz;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC767530Twy;
import android.content.res.Resources;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class InfiniAIStickerGuideComponent extends UIStateComponent<C0GLV, C0GT0, C420220GSz> implements C0GLV, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final String d;
    public AIGCDialog e;
    public final C680160QfL f;
    public boolean g;
    public final C680160QfL h;
    public final Lazy i;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0GLV
    public final boolean T20() {
        AIGCDialog aIGCDialog = this.e;
        if (aIGCDialog != null) {
            return aIGCDialog.isShowing();
        }
        return false;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GT0> getDefaultStates() {
        return AFLambdaS305S0000000_9.get$arr$(756);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C420220GSz> getSceneActions() {
        return AFLambdaS305S0000000_9.get$arr$(757);
    }

    public final C420200GSx s0() {
        return (C420200GSx) this.i.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS893S0100000_9(this, 862));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAIStickerGuideComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAIStickerGuideComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.C0GLV
    public final void yj(boolean z) {
        if (z) {
            AIGCDialog aIGCDialog = this.e;
            if (aIGCDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(aIGCDialog);
            }
            AIGCDialog aIGCDialog2 = this.e;
            if (aIGCDialog2 != null) {
                aIGCDialog2.showOrHideLoading(true);
                return;
            }
            return;
        }
        C06TN.LIZ(this.e);
        AIGCDialog aIGCDialog3 = this.e;
        if (aIGCDialog3 == null) {
            return;
        }
        aIGCDialog3.showOrHideLoading(false);
    }

    public InfiniAIStickerGuideComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id._304_res_0x7f0ac2a1;
        this.d = "InfiniAIStickerGuideComponent";
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 378));
    }

    @Override // X.C0GLV
    public final void kB(String str, boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.b.isAdded(s0())) {
                this.b.add(this.c, s0(), "Infini_guide");
            }
            TextView textView = s0().a;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView = null;
            }
            textView.setText(str);
            this.b.show(s0());
        } else if (this.b.isAdded(s0())) {
            this.b.hide(s0());
        }
        this.g = z;
    }
}
