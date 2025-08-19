package com.ss.android.ugc.aweme.tools.infini.aienhance.animation;

import X.AbstractC2274651Dts;
import X.C1374730llk;
import X.C1374750llm;
import X.C1374760lln;
import X.C1G59;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C765390TtW;
import X.InterfaceC1374430llG;
import X.InterfaceC1374460llJ;
import X.InterfaceC1882870yzK;
import X.InterfaceC429620GmD;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC760660Tlt;
import X.InterfaceC767530Twy;
import Y.AObjectS289S0100000_29;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.widget.ImageView;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.CreativeAIEnhanceConfig;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.EnhanceBasicCommonConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class AiEnhanceAnimationComponent extends UISlotComponent<InterfaceC1374460llJ, AiEnhanceAnimationScene, C1374760lln, C1374750llm> implements InterfaceC680210QfQ, InterfaceC1374460llJ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final String b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C694510R5y<Object> h;
    public final C694510R5y<Object> i;
    public final EnhanceBasicCommonConfig j;
    public final C1374730llk k;

    @Override // X.InterfaceC1374460llJ
    public final C694510R5y OV0() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1374760lln> getDefaultStates() {
        return new ALambdaS860S0100000_29(this, 807);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1374750llm> getSceneActions() {
        return new ALambdaS860S0100000_29(this, 808);
    }

    @Override // X.InterfaceC1374460llJ
    public final void n90() {
        setState(AFLambdaS387S0000000_29.get$arr$(243));
    }

    @Override // X.InterfaceC1374460llJ
    public final void FU() {
        setState(AFLambdaS387S0000000_29.get$arr$(246));
        C1G59.LIZJ(C765390TtW.LIZIZ, "startSwipeAnimation");
    }

    @Override // X.InterfaceC1374460llJ
    public final void hideLoading() {
        setState(AFLambdaS387S0000000_29.get$arr$(242));
        ((InterfaceC760660Tlt) this.f.getValue(this, l[3])).rp(this.b, false);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.e.getValue(this, l[2]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZJ(this.k);
        }
        super.onDestroy();
    }

    @Override // X.InterfaceC1374460llJ
    public final void showLoading() {
        show();
        setState(AFLambdaS387S0000000_29.get$arr$(245));
        ((InterfaceC760660Tlt) this.f.getValue(this, l[3])).rp(this.b, true);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AiEnhanceAnimationComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AiEnhanceAnimationComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AiEnhanceAnimationComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AiEnhanceAnimationComponent.class, "globalGestureApi", "getGlobalGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/core/root/GlobalGestureApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AiEnhanceAnimationComponent.class, "enhanceApplyApi", "getEnhanceApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/apply/AiEnhanceApplyApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AiEnhanceAnimationComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yCq;
        C694510R5y c694510R5yIl;
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        super.onCreate();
        C680160QfL c680160QfL = this.e;
        KProperty<?>[] kPropertyArr = l;
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZIZ(this.k);
        }
        InterfaceC1374430llG interfaceC1374430llG = (InterfaceC1374430llG) this.g.getValue(this, kPropertyArr[4]);
        if (interfaceC1374430llG != null && (c694510R5yIl = interfaceC1374430llG.Il()) != null) {
            c694510R5yIl.observe(this, new AObjectS289S0100000_29(this, 29));
        }
        InterfaceC1374430llG interfaceC1374430llG2 = (InterfaceC1374430llG) this.g.getValue(this, kPropertyArr[4]);
        if (interfaceC1374430llG2 != null && (c694510R5yCq = interfaceC1374430llG2.cq()) != null) {
            c694510R5yCq.observe(this, new AObjectS289S0100000_29(this, 30));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0llk] */
    public AiEnhanceAnimationComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "AiEnhanceAnimationComponent";
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = c680150QfKLIZ;
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC429780GmT.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC760660Tlt.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC1374430llG.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        C694510R5y<Object> c694510R5y = new C694510R5y<>();
        this.h = c694510R5y;
        this.i = c694510R5y;
        CreativeAIEnhanceConfig creativeAIEnhanceConfig = AIEnhanceSwitch.LIZ;
        this.j = AIEnhanceSwitch.LIZIZ(CreationReviewerExtKt.LLLZ((CreationData) c680150QfKLIZ.getValue(this, l[1])));
        this.k = new InterfaceC429700GmL() { // from class: X.0llk
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429700GmL
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    if (this.a.getState().LIZ || this.a.getState().LIZIZ) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    @Override // X.InterfaceC1374460llJ
    public final void w60(Rect surfaceRect, ImageView.ScaleType scaleType, Bitmap fakePreviewBitmap) {
        Intrinsics.checkNotNullParameter(surfaceRect, "surfaceRect");
        Intrinsics.checkNotNullParameter(fakePreviewBitmap, "fakePreviewBitmap");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        show();
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareSwipeAnimation surfaceRect = ");
        sb.append(surfaceRect);
        sb.append(", fakePreviewBitmap = ");
        sb.append(fakePreviewBitmap.getWidth());
        sb.append(':');
        sb.append(fakePreviewBitmap.getHeight());
        sb.append(", scaleType= ");
        sb.append(scaleType);
        C1G59.LIZJ(c765390TtW, StringBuilderCache.release(sb));
        setState(new ALambdaS252S0300000_29(surfaceRect, scaleType, fakePreviewBitmap, 29));
    }
}
