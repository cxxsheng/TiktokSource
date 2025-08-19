package com.ss.android.ugc.aweme.tools.infini.aienhance.quick;

import X.AbstractC767230TwU;
import X.C0UCM;
import X.C1374450llI;
import X.C2268221DjV;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1374430llG;
import X.InterfaceC1374460llJ;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC767530Twy;
import X.InterfaceC768140Txx;
import X.InterfaceC768230Ty6;
import Y.AObjectS289S0100000_29;
import android.graphics.Rect;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.CreativeAIEnhanceConfig;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.EnhanceBasicCommonConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes24.dex */
public final class AiEnhanceQuickSwitchComponent extends LogicComponent<InterfaceC768230Ty6> implements InterfaceC768230Ty6, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final String b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final EnhanceBasicCommonConfig j;
    public final float k;
    public final Map<C1374450llI, String> l;

    /* renamed from: m, reason: collision with root package name */
    public Job f13169m;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "AiEnhanceQuickSwitchApi";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, n[1]);
    }

    public final InterfaceC1374460llJ u0() {
        return (InterfaceC1374460llJ) this.h.getValue(this, n[5]);
    }

    public final InterfaceC1374430llG x0() {
        return (InterfaceC1374430llG) this.g.getValue(this, n[4]);
    }

    public final InfiniWindowsPreviewApi z0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, n[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AiEnhanceQuickSwitchComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AiEnhanceQuickSwitchComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AiEnhanceQuickSwitchComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AiEnhanceQuickSwitchComponent.class, "enhanceDataApi", "getEnhanceDataApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/apply/EditAiEnhanceDataApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AiEnhanceQuickSwitchComponent.class, "aiEnhanceApplyApi", "getAiEnhanceApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/apply/AiEnhanceApplyApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AiEnhanceQuickSwitchComponent.class, "aiEnhanceAnimationApi", "getAiEnhanceAnimationApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/animation/AiEnhanceAnimationApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AiEnhanceQuickSwitchComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // X.InterfaceC768230Ty6
    public final void VW() {
        Job job = this.f13169m;
        if (job != null && job.isActive()) {
            return;
        }
        InterfaceC1374430llG interfaceC1374430llGX0 = x0();
        if (interfaceC1374430llGX0 != null) {
            interfaceC1374430llGX0.dz(false);
        }
        C0UCM c0ucm = (C0UCM) this.e.getValue(this, n[2]);
        if (c0ucm != null) {
            c0ucm.WA(OptimizeEditToolbarLocalPosition.AI_ENHANCE, 3);
        }
        CreationData creationData = getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        InfiniEditPageMobKt.LIZJ(C2268221DjV.LIZ().LJJIIJ().LJJJI(null, creationData), false);
    }

    @Override // X.InterfaceC768230Ty6
    public final void nm0() {
        SurfaceView surfaceViewLIZIZ;
        C694510R5y c694510R5yOV0;
        Job job = this.f13169m;
        if (job != null && job.isActive()) {
            return;
        }
        z0().rV(this.b, true);
        InterfaceC1374460llJ interfaceC1374460llJU0 = u0();
        if (interfaceC1374460llJU0 != null && (c694510R5yOV0 = interfaceC1374460llJU0.OV0()) != null) {
            c694510R5yOV0.observe(this, new AObjectS289S0100000_29(this, 32));
        }
        AbstractC767230TwU activeWindow = z0().FW0().getActiveWindow();
        if (activeWindow != null) {
            surfaceViewLIZIZ = activeWindow.LIZIZ();
        } else {
            surfaceViewLIZIZ = null;
        }
        Rect rectLIZLLL = ViewUtils.LIZLLL(surfaceViewLIZIZ);
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        AIEnhancePerfHelper.LIZIZ(creationId, 0L, "start", "ai_enhance_apply", linkedHashMap);
        AIEnhancePerfHelper.LIZ("immediateApply", null);
        this.f13169m = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AiEnhanceQuickSwitchComponent$immediateApply$2(this, rectLIZLLL, null), 3, null);
    }

    public AiEnhanceQuickSwitchComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "AiEnhanceQuickSwitchComponent";
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZ(diContainer, C0UCM.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC768140Txx.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC1374430llG.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC1374460llJ.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        CreativeAIEnhanceConfig creativeAIEnhanceConfig = AIEnhanceSwitch.LIZ;
        this.j = AIEnhanceSwitch.LIZIZ(CreationReviewerExtKt.LLLZ(getCreationData()));
        this.k = r0.getDefaultStrength() / 100;
        this.l = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t0(android.graphics.Rect r21, java.lang.String r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.quick.AiEnhanceQuickSwitchComponent.t0(android.graphics.Rect, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s0(java.lang.String r18, android.graphics.Rect r19, java.lang.String r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.quick.AiEnhanceQuickSwitchComponent.s0(java.lang.String, android.graphics.Rect, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
