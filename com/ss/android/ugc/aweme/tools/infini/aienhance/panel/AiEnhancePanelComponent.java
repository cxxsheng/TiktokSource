package com.ss.android.ugc.aweme.tools.infini.aienhance.panel;

import X.AbstractC2274651Dts;
import X.C0U93;
import X.C0UCM;
import X.C1373420ljd;
import X.C1373800lkF;
import X.C1373810lkG;
import X.C1374440llH;
import X.C1374470llK;
import X.C1G59;
import X.C500380Jd3;
import X.C501510Jes;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C765390TtW;
import X.C768780Tyz;
import X.InterfaceC1374430llG;
import X.InterfaceC1374460llJ;
import X.InterfaceC1882870yzK;
import X.InterfaceC429620GmD;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC764920Tsl;
import X.InterfaceC767530Twy;
import X.InterfaceC768140Txx;
import X.InterfaceC768250Ty8;
import Y.AObjectS289S0100000_29;
import android.view.KeyEvent;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.aigc.manager.AigcEcgMonitor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceMob;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.CreativeAIEnhanceConfig;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.EnhanceBasicCommonConfig;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes24.dex */
public final class AiEnhancePanelComponent extends UISlotComponent<InterfaceC768250Ty8, AiEnhancePanelScene, C1373810lkG, C1373800lkF> implements InterfaceC680210QfQ, InterfaceC768250Ty8, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer a;
    public final String b;
    public final Lazy c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public SurfaceView k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final EnhanceBasicCommonConfig f13167m;
    public int n;
    public HashMap<String, Object> o;
    public Function0<Unit> p;
    public final C1374440llH q;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData s;

    /* renamed from: t, reason: collision with root package name */
    public final String f13168t;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f13168t;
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
    public final Function0<C1373810lkG> getDefaultStates() {
        return new ALambdaS860S0100000_29(this, 809);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373800lkF> getSceneActions() {
        return new ALambdaS860S0100000_29(this, 812);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, u[1]);
    }

    public final InterfaceC1374460llJ s0() {
        return (InterfaceC1374460llJ) this.l.getValue(this, u[8]);
    }

    public final InterfaceC1374430llG t0() {
        return (InterfaceC1374430llG) this.i.getValue(this, u[6]);
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, u[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.f.getValue(this, u[2]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZJ(this.q);
        }
        super.onDestroy();
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        super.onCreate();
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.f.getValue(this, u[2]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZIZ(this.q);
        }
        t0().xB0().observe(this, new AObjectS289S0100000_29(this, 31));
    }

    public final void cancel() {
        hidePanel();
        t0().release();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Level", Integer.valueOf(this.n));
        linkedHashMap.put("action", "cancel");
        linkedHashMap.put("style", "adjust_bar");
        AigcEcgMonitor.LIZLLL(0L, "tool_performance_ai_enhance", "", linkedHashMap, false);
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        AIEnhancePerfHelper.LJFF(0L, creationId, "cancel", linkedHashMap);
        AIEnhanceMob.LIZIZ(getCreationData(), this.n);
    }

    public final void hidePanel() {
        C0U93 c0u93LIZLLL;
        Boolean value = this.r.getValue();
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        this.r.setValue(bool);
        u0().rW(C1374470llK.LIZIZ);
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.g.getValue(this, u[3]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.AE_ENHANCE);
        }
        u0().rV(this.b, false);
        hide();
        setState(AFLambdaS387S0000000_29.get$arr$(247));
        C501510Jes.LIZ(0L, new ALambdaS860S0100000_29(this, 810));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AiEnhancePanelComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AiEnhancePanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AiEnhancePanelComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AiEnhancePanelComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AiEnhancePanelComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AiEnhancePanelComponent.class, "livePhotoApi", "getLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniLivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AiEnhancePanelComponent.class, "aiEnhanceApplyApi", "getAiEnhanceApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/apply/AiEnhanceApplyApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AiEnhancePanelComponent.class, "aiEnhanceDataApi", "getAiEnhanceDataApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/apply/EditAiEnhanceDataApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AiEnhancePanelComponent.class, "aiEnhanceAnimationApi", "getAiEnhanceAnimationApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/animation/AiEnhanceAnimationApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // X.InterfaceC768250Ty8
    public final void LJJLIIIJ() {
        boolean z;
        this.r.setValue(Boolean.TRUE);
        u0().mj(C1374470llK.LIZIZ);
        u0().rV(this.b, true);
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        Map extra = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "showPanel"));
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        AIEnhancePerfHelper.LIZIZ(creationId, 0L, "start", "ai_enhance_apply", extra);
        final String strLIZJ = AigcEcgMonitor.LIZJ("tool_performance_ai_enhance", false, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "showPanel")), 2);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> map = new HashMap<>();
        map.put("action", "showPanel");
        this.o = map;
        final boolean zUX = ((InterfaceC768140Txx) this.j.getValue(this, u[7])).UX(t0().pq());
        if (zUX && this.k != null) {
            z = true;
        } else {
            z = false;
            C501510Jes.LIZ(0L, new ALambdaS860S0100000_29(this, 813));
        }
        if (this.k == null) {
            C1G59.LIZJ(C765390TtW.LIZIZ, "[showPanel] wait for surface created to show");
            this.p = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelComponent$showPanel$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), null, null, new AnonymousClass1(this.this$0, jCurrentTimeMillis, zUX, strLIZJ, null), 3, null);
                    this.this$0.p = null;
                    return Unit.INSTANCE;
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelComponent$showPanel$3$1", f = "AiEnhancePanelComponent.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelComponent$showPanel$3$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ boolean $aipCacheReady;
                    public final /* synthetic */ long $startTime;
                    public final /* synthetic */ String $traceId;
                    public int label;
                    public final /* synthetic */ AiEnhancePanelComponent this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(AiEnhancePanelComponent aiEnhancePanelComponent, long j, boolean z, String str, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = aiEnhancePanelComponent;
                        this.$startTime = j;
                        this.$aipCacheReady = z;
                        this.$traceId = str;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$startTime, this.$aipCacheReady, this.$traceId, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            AiEnhancePanelComponent aiEnhancePanelComponent = this.this$0;
                            long j = this.$startTime;
                            this.label = 1;
                            if (aiEnhancePanelComponent.x0(j, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        AiEnhancePanelComponent aiEnhancePanelComponent2 = this.this$0;
                        boolean z = this.$aipCacheReady;
                        aiEnhancePanelComponent2.z0(this.$startTime, this.$traceId, z);
                        return Unit.INSTANCE;
                    }
                }
            };
        } else {
            C1G59.LIZJ(C765390TtW.LIZIZ, "[showPanel] direct show");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AiEnhancePanelComponent$showPanel$4(this, jCurrentTimeMillis, z, zUX, strLIZJ, null), 3, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0llH] */
    public AiEnhancePanelComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "InfiniAIEnhanceConfig";
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 406));
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC429780GmT.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC764920Tsl.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC1374430llG.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC768140Txx.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC1374460llJ.class);
        CreativeAIEnhanceConfig creativeAIEnhanceConfig = AIEnhanceSwitch.LIZ;
        EnhanceBasicCommonConfig enhanceBasicCommonConfigLIZIZ = AIEnhanceSwitch.LIZIZ(CreationReviewerExtKt.LLLZ(getCreationData()));
        this.f13167m = enhanceBasicCommonConfigLIZIZ;
        this.n = enhanceBasicCommonConfigLIZIZ.getDefaultStrength();
        this.o = new HashMap<>();
        this.q = new InterfaceC429700GmL() { // from class: X.0llH
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429700GmL
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4 && Intrinsics.areEqual(this.a.s.getValue(), Boolean.TRUE)) {
                    this.a.cancel();
                    return true;
                }
                return false;
            }
        };
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.FALSE);
        this.r = mutableLiveData;
        this.s = mutableLiveData;
        this.f13168t = "AiEnhancePanelComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0212 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x0(long r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelComponent.x0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void z0(long j, String str, boolean z) {
        this.o.put("level", Integer.valueOf(this.n));
        this.o.put("action", "showPanel");
        this.o.put("style", "adjust_bar");
        this.o.put("aipCacheReady", Boolean.valueOf(z));
        AigcEcgMonitor.LIZLLL(System.currentTimeMillis() - j, "tool_performance_ai_enhance", str, this.o, false);
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        AIEnhancePerfHelper.LJFF(System.currentTimeMillis() - j, creationId, "showPanel", this.o);
    }
}
