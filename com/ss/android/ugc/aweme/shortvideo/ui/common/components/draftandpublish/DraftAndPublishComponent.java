package com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish;

import O.O;
import X.C0L9S;
import X.C0SRB;
import X.C0T4D;
import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C0T53;
import X.C0T54;
import X.C0TC3;
import X.C0TC8;
import X.C0TCC;
import X.C0TCD;
import X.C0TCF;
import X.C0TCG;
import X.C0TCI;
import X.C0TCJ;
import X.C0TCL;
import X.C0TF3;
import X.C0TMB;
import X.C1DRD;
import X.C2260271DSc;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C749650TMa;
import X.C759820TkX;
import X.C761500TnF;
import X.C761510TnG;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC428140Gjp;
import X.InterfaceC680210QfQ;
import X.InterfaceC746230T8w;
import X.InterfaceC747030TBy;
import X.InterfaceC747040TBz;
import Y.ACListenerS251S0200000_18;
import Y.AConsumerS105S0100000_18;
import Y.AFunctionS451S0100000_18;
import Y.AObjectS288S0100000_18;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.property.EnablePublishCompileResultReuse;
import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$PublishPageBlockPublishClickTimeSwitch;
import com.ss.android.ugc.aweme.publish.PublishPagePrePublishStartDelaySwitch;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishText;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.InfiniPublishPagePrePublishForceCloseSwitch;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishTaskError;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.SaveDraftTaskError;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.SaveSateScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS46S0100100_18;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__IndentKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes11.dex */
public final class DraftAndPublishComponent extends LogicComponent<DraftAndPublishApi> implements DraftAndPublishApi, InterfaceC680210QfQ, InterfaceC1882870yzK, C0TCI {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C761510TnG f12605m;
    public volatile Long n;
    public volatile Disposable o;
    public final ArrayList<C0TCF> p;
    public final C0TF3 q;
    public final String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public volatile int f12606t;
    public final C694510R5y<DraftAndPublishApi.EventType> u;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi
    public final C694510R5y T9() {
        return this.u;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi
    public final int a10() {
        return this.f12606t;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.r;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi
    public final String y50() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi
    public final boolean isPublishing() {
        if (this.n != null) {
            return true;
        }
        return false;
    }

    public final PublishData z0() {
        return x0().a;
    }

    public final InterfaceC747030TBy A0() {
        return (InterfaceC747030TBy) this.l.getValue(this, v[11]);
    }

    public final C0TMB B0() {
        return (C0TMB) this.k.getValue(this, v[10]);
    }

    public final InterfaceC428140Gjp s0() {
        return (InterfaceC428140Gjp) this.g.getValue(this, v[6]);
    }

    public final C759820TkX t0() {
        return (C759820TkX) this.c.getValue(this, v[1]);
    }

    public final InterfaceC746230T8w u0() {
        return (InterfaceC746230T8w) this.h.getValue(this, v[7]);
    }

    public final PublishPageParams x0() {
        return (PublishPageParams) this.b.getValue(this, v[0]);
    }

    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishComponent$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Bundle> {
        public AnonymousClass1(Object obj) {
            super(0, obj, DraftAndPublishComponent.class, "generateSaveSateBundle", "generateSaveSateBundle()Landroid/os/Bundle;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Bundle invoke() {
            DraftAndPublishComponent draftAndPublishComponent = (DraftAndPublishComponent) this.receiver;
            draftAndPublishComponent.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("key_publish_action_trace_id", draftAndPublishComponent.s);
            return bundle;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r2 = this;
            super.onDestroy()
            X.C0TCC.LIZJ(r2)
            java.util.ArrayList<X.0TCF> r0 = r2.p
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1a
            java.util.ArrayList<X.0TCF> r1 = r2.p
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L2a
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L2a
        L1a:
            java.lang.String r0 = "exit_publish_page"
            r2.cancelPrePublish(r0)
        L1f:
            java.util.ArrayList<X.0TCF> r0 = r2.p
            r0.clear()
            X.0TnG r0 = r2.f12605m
            r0.LIZJ()
            return
        L2a:
            java.util.Iterator r1 = r1.iterator()
        L2e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r1.next()
            X.0TCF r0 = (X.C0TCF) r0
            boolean r0 = r0.intercept()
            r0 = r0 ^ 1
            if (r0 != 0) goto L2e
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishComponent.onDestroy():void");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DraftAndPublishComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DraftAndPublishComponent.class, "navigatorManager", "getNavigatorManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/NavigatorManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DraftAndPublishComponent.class, "saveStateManager", "getSaveStateManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/SaveStateManager;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(DraftAndPublishComponent.class, "loginManager", "getLoginManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/LoginManager;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(DraftAndPublishComponent.class, "componentLoadConditions", "getComponentLoadConditions()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/ComponentLoadConditions;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(DraftAndPublishComponent.class, "recommendHashTagApi", "getRecommendHashTagApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/recommendhashtag/RecommendHashTagApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(DraftAndPublishComponent.class, "debugBoardApi", "getDebugBoardApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/debugboard/DebugBoardApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(DraftAndPublishComponent.class, "otherLogicApi", "getOtherLogicApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/otherlogic/OtherLogicApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(DraftAndPublishComponent.class, "publishProgressApi", "getPublishProgressApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/publishprogress/IPublishProgressApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(DraftAndPublishComponent.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/bottombar/BottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(DraftAndPublishComponent.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(DraftAndPublishComponent.class, "publishPageStateApi", "getPublishPageStateApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/pagestate/PublishPageStateApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        String string;
        String str;
        super.onCreate();
        C0TCC.LIZIZ(this);
        this.f12605m.LIZIZ(new AnonymousClass1(this));
        Bundle bundleLIZ = this.f12605m.LIZ();
        if (bundleLIZ == null || (string = bundleLIZ.getString("key_publish_action_trace_id", UUID.randomUUID().toString())) == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        this.s = string;
        if (EditorNextStepOpt.LIZ().getPublishPrePublishDelay()) {
            ((C0SRB) this.e.getValue(this, v[4])).LIZ.observe(this, new AObjectS288S0100000_18(this, 4));
        } else {
            WX0();
        }
        InterfaceC428140Gjp interfaceC428140GjpS0 = s0();
        if (interfaceC428140GjpS0 != null) {
            String[] strArr = new String[1];
            PublishData publishDataZ0 = z0();
            C0T4E businessType = publishDataZ0.getBusinessType();
            if (businessType instanceof C0T52) {
                publishDataZ0.getBusinessType();
            } else {
                if (businessType instanceof C0T4G) {
                    publishDataZ0.getBusinessType();
                    str = "单视频/单图";
                    strArr[0] = StringsKt__IndentKt.trimIndent(O.C("\n            发布器：", str, "\n        "));
                    interfaceC428140GjpS0.z30(true, strArr);
                }
                if (businessType instanceof C0T53) {
                    publishDataZ0.getBusinessType();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            str = "混合素材";
            strArr[0] = StringsKt__IndentKt.trimIndent(O.C("\n            发布器：", str, "\n        "));
            interfaceC428140GjpS0.z30(true, strArr);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi
    public final synchronized void WX0() {
        if (((Boolean) InfiniPublishPagePrePublishForceCloseSwitch.LIZ.getValue()).booleanValue()) {
            return;
        }
        if (this.o != null) {
            cancelPrePublish("restart");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0TF3 c0tf3 = PrePublishHelper.LIZ;
        Single singleSubscribeOn = Single.create(new C0TC8(new ALambdaS902S0100000_18(this, 242))).subscribeOn(Schedulers.computation());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        if (((Number) PublishPagePrePublishStartDelaySwitch.LIZ.getValue()).longValue() > 0) {
            singleSubscribeOn = singleSubscribeOn.flatMap(new AFunctionS451S0100000_18(AFLambdaS375S0000000_18.get$arr$(106), 6));
            Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "flatMap(...)");
        }
        this.o = singleSubscribeOn.flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 243), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 244), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS893S0100000_9(this, 569), 6)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 245), 23)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 246), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 247), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 248), 6)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS46S0100100_18(this, jCurrentTimeMillis, 6), 23), new AConsumerS105S0100000_18((Function1) new ALambdaS46S0100100_18(this, jCurrentTimeMillis, 7), 23));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi
    public final void U81(C0TCD interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.p.add(interceptor);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPrePublishCompileLevelConfirmed(C0TCL event) {
        InterfaceC428140Gjp interfaceC428140GjpS0;
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        if (TextUtils.equals(null, x0().a.getCreationId()) && (interfaceC428140GjpS0 = s0()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("边合成边上传");
            sb.append("：level");
            sb.append(0);
            interfaceC428140GjpS0.z30(true, new String[]{StringBuilderCache.release(sb)});
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPublishProgressChanged(C0TCJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        if (!TextUtils.equals(null, x0().a.getCreationId())) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预发布进度：");
        sb.append(0);
        sb.append('%');
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC428140Gjp interfaceC428140GjpS0 = s0();
        if (interfaceC428140GjpS0 != null) {
            interfaceC428140GjpS0.bv0(strRelease);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi
    public final void cancelPrePublish(String reason) {
        boolean z;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C0TF3 c0tf3 = PrePublishHelper.LIZ;
        C0T4E businessType = z0().getBusinessType();
        if (PublishScheduler.getPrestartPublishTask() != null) {
            z = true;
        } else {
            z = false;
        }
        PrePublishHelper.LJFF(reason, false, businessType, z);
        this.f12606t = -1;
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.o = null;
        if (EnablePublishCompileResultReuse.LIZ() && Intrinsics.areEqual(reason, "exit_publish_page")) {
            C749650TMa.LIZ.getClass();
            C749650TMa.LIZ("PrePublishSafeAction", reason, false, false);
        } else {
            C749650TMa.LIZ.getClass();
            C749650TMa.LIZ("PrePublishSafeAction", null, false, false);
        }
        this.q.LIZJ("cancel pre publish");
        InterfaceC428140Gjp interfaceC428140GjpS0 = s0();
        if (interfaceC428140GjpS0 != null) {
            interfaceC428140GjpS0.z30(true, new String[]{"取消预发布"});
        }
    }

    public DraftAndPublishComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZ(diContainer, C759820TkX.class);
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, C761500TnF.class);
        this.d = C680170QfM.LIZ(diContainer, LoginManager.class);
        this.e = C680170QfM.LIZ(diContainer, C0SRB.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC747040TBz.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC428140Gjp.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC746230T8w.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0TCG.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0TC3.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0TMB.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC747030TBy.class);
        this.f12605m = ((C761500TnF) c680150QfKLIZ.getValue(this, v[2])).LIZ(SaveSateScene.DRAFT_AND_PUBLISH);
        this.p = new ArrayList<>();
        this.q = new C0TF3("DraftAndPublishComponent");
        this.r = "DraftAndPublishComponent";
        this.s = "";
        this.f12606t = -1;
        this.u = new C694510R5y<>();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi
    public final synchronized void OM(DraftAndPublishApi.SaveDraftFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        final ObjectContainer diContainer = this.a;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: X.0TCA
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Intrinsics.checkNotNullExpressionValue(diContainer.LJII(null, LoginManager.class), "get(...)");
                InterfaceC748890TJc interfaceC748890TJc = (InterfaceC748890TJc) diContainer.LJIILIIL(null, InterfaceC748890TJc.class);
                if (!CreativeLoginDSLKt.LJFF()) {
                    it.onError(SaveDraftTaskError.NoLoginError.INSTANCE);
                } else if (interfaceC748890TJc != null && !interfaceC748890TJc.GY0()) {
                    it.onError(SaveDraftTaskError.NoCoverError.INSTANCE);
                } else {
                    it.onSuccess(Unit.INSTANCE);
                }
            }
        }).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        singleSubscribeOn.doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS482S0200000_9(this, from, 108), 23)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, from, 73), 23)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, from, 74), 23)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS482S0200000_9(this, from, 109), 23), new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, from, 76), 23));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi
    public final synchronized void xj0(DraftAndPublishApi.PublishFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C0T4D.LIZ()) {
            InterfaceC747030TBy interfaceC747030TByA0 = A0();
            if (interfaceC747030TByA0 != null && interfaceC747030TByA0.Wl()) {
                InterfaceC747030TBy interfaceC747030TByA02 = A0();
                if (interfaceC747030TByA02 != null) {
                    interfaceC747030TByA02.CS0();
                }
            } else {
                return;
            }
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (E0(jCurrentTimeMillis, this.n)) {
                this.n = Long.valueOf(jCurrentTimeMillis);
            } else {
                return;
            }
        }
        AVPerformance.a.start("tool_performance_click_to_publish", "start");
        Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
        C0L9S.LIZ().LJ(new ALambdaS849S0100000_18(this, 193));
        PublishHelper.LJ(C2274291DtI.LJ(this), this.a, from, true).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 263), 23)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 264), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 265), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 266), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 267), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 268), 6)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, from, 71), 23)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, from, 72), 23)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 259), 6)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 260), 23)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 261), 23)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 262), 23), new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, from, 70), 23));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi
    public final synchronized void zI(DraftAndPublishApi.PublishFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C0T4D.LIZ()) {
            InterfaceC747030TBy interfaceC747030TByA0 = A0();
            if (interfaceC747030TByA0 != null && interfaceC747030TByA0.Wl()) {
                InterfaceC747030TBy interfaceC747030TByA02 = A0();
                if (interfaceC747030TByA02 != null) {
                    interfaceC747030TByA02.CS0();
                }
            } else {
                return;
            }
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (E0(jCurrentTimeMillis, this.n)) {
                this.n = Long.valueOf(jCurrentTimeMillis);
            } else {
                return;
            }
        }
        PublishHelper.LJ(C2274291DtI.LJ(this), this.a, from, false).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 252), 23)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 253), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 254), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 255), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 256), 6)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 257), 6)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, from, 68), 23)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, from, 69), 23)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 258), 6)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 249), 23)).flatMap(new AFunctionS451S0100000_18(new ALambdaS893S0100000_9(this, 570), 6)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 250), 23)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, from, 66), 23)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 251), 23), new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, from, 67), 23));
    }

    public final synchronized boolean E0(long j, Long l) {
        if (l == null) {
            return true;
        }
        Long l2 = (Long) InfiniPublishExpOptExperiments$PublishPageBlockPublishClickTimeSwitch.LIZ.getValue();
        if (l2 != null) {
            long jLongValue = l2.longValue();
            C0TF3 c0tf3 = this.q;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isPublishStartTimeValid limit time ");
            sb.append(jLongValue);
            sb.append("ms");
            c0tf3.LIZJ(StringBuilderCache.release(sb));
            long jLongValue2 = j - l.longValue();
            if (jLongValue2 <= jLongValue) {
                C0TF3 c0tf32 = this.q;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isPublishStartTimeValid false, usedTime=");
                sb2.append(jLongValue2);
                sb2.append("ms");
                c0tf32.LIZ(StringBuilderCache.release(sb2));
                return false;
            }
        }
        return true;
    }

    public final void D0(DraftAndPublishApi.PublishFrom publishFrom, PublishTaskError publishTaskError) {
        C0TMB c0tmbB0;
        String titleText;
        String titleText2;
        String string;
        if (Intrinsics.areEqual(publishTaskError, PublishTaskError.NoNetworkError.INSTANCE)) {
            CreativeStyleToastFactory.LJ(C2274291DtI.LJ(this), R.string.__res_0x7f115792, CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        if (!Intrinsics.areEqual(publishTaskError, PublishTaskError.BindPhoneError.INSTANCE) && !Intrinsics.areEqual(publishTaskError, PublishTaskError.ServicePrePostCheckError.INSTANCE)) {
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.TeenModeForbidError.INSTANCE)) {
                CreativeStyleToastFactory.LJ(C2274291DtI.LJ(this), R.string.__res_0x7f1188ca, CreativeStyleToastFactory.ToastScene.PUBLISH);
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.PaymentVideoMusicCheckError.INSTANCE)) {
                CreativeStyleToastFactory.LJ(C2274291DtI.LJ(this), R.string.__res_0x7f116655, CreativeStyleToastFactory.ToastScene.PUBLISH);
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.SaveDraftError.INSTANCE)) {
                CreativeStyleToastFactory.LJ(C2274291DtI.LJ(this), R.string.__res_0x7f1171ef, CreativeStyleToastFactory.ToastScene.PUBLISH);
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.NoLoginError.INSTANCE)) {
                if (publishFrom == DraftAndPublishApi.PublishFrom.BOTTOM_BAR_FRIENDS_DAILY) {
                    string = C2274291DtI.LJ(this).getString(R.string.__res_0x7f116b6a, CreationEditQuickPublishText.INSTANCE.value());
                } else {
                    string = C2274291DtI.LJ(this).getString(R.string.__res_0x7f116b69);
                }
                Intrinsics.checkNotNull(string);
                RuntimeBehaviorManager.LIZ("LG");
                ((LoginManager) this.d.getValue(this, v[3])).LIZIZ(string, new ALambdaS849S0100000_18(this, 191));
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.HashTagCountError.INSTANCE)) {
                HashTagCountLimitLevelExperiment.LJFF(C2274291DtI.LJ(this), z0().getMobData().getEditReportModel(), z0().getCreationId());
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.ShouldShowSyncWaringError.INSTANCE)) {
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.NetworkUnavailableError.INSTANCE)) {
                CreativeStyleToastFactory.LJ(C2274291DtI.LJ(this), R.string.__res_0x7f117208, CreativeStyleToastFactory.ToastScene.PUBLISH);
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.EmptyPublishTitleError.INSTANCE)) {
                C0TMB c0tmbB02 = B0();
                if (c0tmbB02 != null && (titleText2 = c0tmbB02.getTitleText()) != null && titleText2.length() != 0) {
                    return;
                }
                C0TMB c0tmbB03 = B0();
                if (c0tmbB03 != null) {
                    c0tmbB03.AM0();
                }
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1171eb, C2274291DtI.LJ(this));
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.EmptyPublishCoverError.INSTANCE)) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1171ea, C2274291DtI.LJ(this));
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.EmptyPublishTitleAndCoverError.INSTANCE)) {
                C0TMB c0tmbB04 = B0();
                if ((c0tmbB04 == null || (titleText = c0tmbB04.getTitleText()) == null || titleText.length() == 0) && (c0tmbB0 = B0()) != null) {
                    c0tmbB0.AM0();
                }
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1171ec, C2274291DtI.LJ(this));
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.ShouldShowRedPacketPoiNoticeError.INSTANCE)) {
                Activity activityLJ = C2274291DtI.LJ(this);
                C1DRD c1drd = new C1DRD();
                String string2 = C2274291DtI.LJ(this).getString(R.string.__res_0x7f1187ee);
                C2260271DSc c2260271DSc = c1drd.LIZ;
                c2260271DSc.LIZ = string2;
                c2260271DSc.LJIIZILJ = true;
                c1drd.LIZ.LIZIZ = C2274291DtI.LJ(this).getString(R.string.__res_0x7f1187f1);
                c1drd.LIZ(C2274291DtI.LJ(this).getString(R.string.__res_0x7f1187ed), null);
                c1drd.LIZIZ(C2274291DtI.LJ(this).getString(R.string.__res_0x7f1187ef), new ACListenerS251S0200000_18(publishFrom, this, 2));
                CreativeStyleDialogFactory.LIZ(activityLJ, 1815, c1drd).show();
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.PublishTimeError.INSTANCE)) {
                CreativeStyleToastFactory.LIZLLL(C2274291DtI.LJ(this), C2274291DtI.LJ(this).getString(R.string.__res_0x7f1177bc), CreativeStyleToastFactory.ToastScene.PUBLISH);
                return;
            }
            if (Intrinsics.areEqual(publishTaskError, PublishTaskError.ScheduledPublishFriendsDailyError.INSTANCE)) {
                CreativeStyleToastFactory.LIZLLL(C2274291DtI.LJFF(this), BrandService.INSTANCE.getString(R.string.__res_0x7f1177b3), CreativeStyleToastFactory.ToastScene.PUBLISH);
                return;
            }
            if (!(publishTaskError instanceof PublishTaskError.MaterialsCheckError)) {
                return;
            }
            String strRelease = "素材异常，请重新拍摄或导入";
            if (!C0T54.LJ(z0())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 31532);
                sb.append(((PublishTaskError.MaterialsCheckError) publishTaskError).getMaterialInfo().LIZ + 1);
                sb.append((char) 20010);
                sb.append("素材异常，请重新拍摄或导入");
                strRelease = StringBuilderCache.release(sb);
            }
            CreativeStyleToastFactory.LIZLLL(C2274291DtI.LJFF(this), strRelease, CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        OM(DraftAndPublishApi.SaveDraftFrom.PUBLISH_ERROR);
    }
}
