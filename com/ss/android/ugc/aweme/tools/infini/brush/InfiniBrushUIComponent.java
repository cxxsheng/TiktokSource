package com.ss.android.ugc.aweme.tools.infini.brush;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.AbstractC767230TwU;
import X.C0U93;
import X.C1096380eWn;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1396240mKR;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C725320SQl;
import X.C736770SoS;
import X.C760580Tll;
import X.C768780Tyz;
import X.InterfaceC1396280mKV;
import X.InterfaceC1882870yzK;
import X.InterfaceC1900670zS2;
import X.InterfaceC429780GmT;
import X.InterfaceC741680SwN;
import X.InterfaceC744940T3x;
import X.InterfaceC756950Tfu;
import X.InterfaceC767530Twy;
import android.view.SurfaceView;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEBrushStickerState;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.brush.BaseBrushUIComponent;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBrush;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackBrushData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniBrushUIComponent extends BaseBrushUIComponent implements InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] D;
    public final Lazy A;
    public final String B;
    public final Lazy C;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13200t;
    public final C680150QfK u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final void s0() {
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.B;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final NLEEditor D0() {
        return d1().r5().getEditor().LIZ;
    }

    public final InfiniWindowsPreviewApi d1() {
        return (InfiniWindowsPreviewApi) this.r.getValue(this, D[1]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.q.getValue(this, D[0]);
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final EditReportModel getEditReportModel() {
        EditReportModel editReportModel = getCreationData().getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final INLEMediaSession F0() {
        C725320SQl c725320SQlInvoke = d1().r5().getEditor().LJIJJ.invoke();
        return c725320SQlInvoke.LIZIZ.LJIIIZ(c725320SQlInvoke.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final InterfaceC1396280mKV z0() {
        return (InterfaceC1396280mKV) ((Map) this.v.getValue()).get(d1().r5());
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final InterfaceC744940T3x A0() {
        return C2268221DjV.LIZ().LJJIIJ().LJJIJ(getCreationData(), ((InterfaceC756950Tfu) this.s.getValue(this, D[2])).LJJIJLIJ().indexOf(d1().r5()));
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final int B0() {
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorBrush brush;
        Integer defaultColor;
        FeatureConfig featureConfig = getCreationData().getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (brush = feature.getBrush()) != null && (defaultColor = brush.getDefaultColor()) != null) {
            return defaultColor.intValue();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final boolean E0() {
        Map map = (Map) this.z.getValue();
        InterfaceC741680SwN interfaceC741680SwNR5 = d1().r5();
        Object objValueOf = map.get(interfaceC741680SwNR5);
        if (objValueOf == null) {
            objValueOf = Boolean.valueOf(this.f);
            map.put(interfaceC741680SwNR5, objValueOf);
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final void N0() {
        d1().rV("brush", false);
        super.N0();
        this.h.LIZLLL.removeObserver((Observer) this.j.getValue());
        ((InterfaceC429780GmT) this.u.getValue(this, D[4])).zo0().LIZJ((InfiniBrushUIComponent$activityKeyDownListener$2$1) this.C.getValue());
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final boolean Q0() {
        Map map = (Map) this.A.getValue();
        InterfaceC741680SwN interfaceC741680SwNR5 = d1().r5();
        Object objValueOf = map.get(interfaceC741680SwNR5);
        if (objValueOf == null) {
            objValueOf = Boolean.valueOf(this.g);
            map.put(interfaceC741680SwNR5, objValueOf);
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final void a1() {
        d1().rV("brush", true);
        super.a1();
        if (z0() == null) {
            U0();
        }
        ((InterfaceC429780GmT) this.u.getValue(this, D[4])).zo0().LIZIZ((InfiniBrushUIComponent$activityKeyDownListener$2$1) this.C.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniBrushUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniBrushUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniBrushUIComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniBrushUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniBrushUIComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        D = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent, com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        super.hide();
        if (C760580Tll.LIZLLL(d1().r5())) {
            getCreationData().getEditReportModel().setPainted(ProfileManager.VERSION);
            d1().r5().getData().getBrushData().setUseBrush(1);
        } else {
            getCreationData().getEditReportModel().setPainted("0");
            d1().r5().getData().getBrushData().setUseBrush(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final String t0() {
        Map map = (Map) this.w.getValue();
        InterfaceC741680SwN interfaceC741680SwNR5 = d1().r5();
        Object objLJ = map.get(interfaceC741680SwNR5);
        if (objLJ == null) {
            InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("infiniBrushCacheFile-");
            sb.append(d1().r5().getData().getUuid());
            objLJ = fileProvider.LJ(StringBuilderCache.release(sb));
            map.put(interfaceC741680SwNR5, objLJ);
        }
        return (String) objLJ;
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final String u0() {
        Map map = (Map) this.x.getValue();
        InterfaceC741680SwN interfaceC741680SwNR5 = d1().r5();
        Object objLJ = map.get(interfaceC741680SwNR5);
        if (objLJ == null) {
            InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("infiniBrushDraftFile-");
            sb.append(d1().r5().getData().getUuid());
            objLJ = fileProvider.LJ(StringBuilderCache.release(sb));
            map.put(interfaceC741680SwNR5, objLJ);
        }
        return (String) objLJ;
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final String x0() {
        Map map = (Map) this.y.getValue();
        InterfaceC741680SwN interfaceC741680SwNR5 = d1().r5();
        Object objLJ = map.get(interfaceC741680SwNR5);
        if (objLJ == null) {
            InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("infiniBrushImageCacheFile-");
            sb.append(d1().r5().getData().getUuid());
            objLJ = fileProvider.LJ(StringBuilderCache.release(sb));
            map.put(interfaceC741680SwNR5, objLJ);
        }
        return (String) objLJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final C1396240mKR T0() {
        int height;
        int i;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        SurfaceView surfaceViewLIZIZ;
        SurfaceView surfaceView;
        int canvasHeightOnSurface = d1().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
        int canvasWidthOnSurface = d1().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
        int i2 = 0;
        InfiniWindow infiniWindow = (InfiniWindow) CollectionsKt___CollectionsKt.getOrNull(d1().Ky(), 0);
        if (infiniWindow != null && (surfaceView = infiniWindow.p) != null) {
            height = surfaceView.getHeight();
        } else {
            height = 0;
        }
        if ((InfiniPackDataReviewerExtKt.LJJIJIL(d1().r5().getData()) || CreationReviewerExtKt.LLLZ(getCreationData()) || InfiniPackDataReviewerExtKt.LJJIJLIJ(d1().r5().getData())) && height > 0) {
            i = (height - canvasHeightOnSurface) / 2;
        } else {
            i = 0;
        }
        C736770SoS c736770SoS = (C736770SoS) d1().f9().getValue();
        if (c736770SoS != null) {
            i2 = c736770SoS.LIZLLL;
        }
        AbstractC767230TwU activeWindow = d1().FW0().getActiveWindow();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
        if (activeWindow != null && (surfaceViewLIZIZ = activeWindow.LIZIZ()) != null) {
            layoutParams = surfaceViewLIZIZ.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            ViewGroup.LayoutParams layoutParams2 = d1().FW0().getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                PreviewRenderInfo previewInfo = d1().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo();
                marginLayoutParams3 = new ViewGroup.MarginLayoutParams(previewInfo.getCanvasWidthOnSurface(), previewInfo.getCanvasHeightOnSurface());
                marginLayoutParams3.leftMargin = marginLayoutParams.leftMargin + marginLayoutParams2.leftMargin;
                marginLayoutParams3.topMargin = marginLayoutParams.topMargin + marginLayoutParams2.topMargin;
                marginLayoutParams3.rightMargin = marginLayoutParams.rightMargin + marginLayoutParams2.rightMargin;
                marginLayoutParams3.bottomMargin = marginLayoutParams.bottomMargin + marginLayoutParams2.bottomMargin;
            }
        }
        return new C1396240mKR(i2, canvasWidthOnSurface, canvasHeightOnSurface, i, 0, marginLayoutParams3);
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final void W0(C1096380eWn c1096380eWn) {
        ((Map) this.v.getValue()).put(d1().r5(), c1096380eWn);
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final void X0(boolean z) {
        ((Map) this.A.getValue()).put(d1().r5(), Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final void Z0(boolean z) {
        ((Map) this.z.getValue()).put(d1().r5(), Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final void c1(NLEBrushStickerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        InfiniPackBrushData brushData = d1().r5().getData().getBrushData();
        brushData.setBrushStickerTop(newState.LIZLLL());
        brushData.setBrushStickerBottom(newState.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final void vx0(boolean z) {
        C0U93 c0u93LIZLLL;
        AbstractC1373430lje abstractC1373430lje;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.f13200t.getValue(this, D[3]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            if (z) {
                abstractC1373430lje = C1373420ljd.LIZ;
            } else {
                abstractC1373430lje = C1373290ljQ.LIZ;
            }
            c0u93LIZLLL.LJFF(abstractC1373430lje, UIAreaManagerReason.Brush);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBrushUIComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(diContainer, parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.q = C680170QfM.LIZ(this.a, CreationData.class);
        this.r = C680170QfM.LIZ(this.a, InfiniWindowsPreviewApi.class);
        this.s = C680170QfM.LIZ(this.a, InterfaceC756950Tfu.class);
        this.f13200t = C680170QfM.LIZIZ(this.a, InterfaceC767530Twy.class);
        this.u = C680170QfM.LIZ(this.a, InterfaceC429780GmT.class);
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(539));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(536));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(537));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(538));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(540));
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(541));
        this.B = "InfiniBrushUIComponent";
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 435));
    }
}
