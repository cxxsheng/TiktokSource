package com.ss.android.ugc.aweme.tools.infini.perf;

import X.C0SOB;
import X.C0SOC;
import X.C2274291DtI;
import X.C2311131FRs;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import Y.AConsumerS105S0100000_18;
import Y.AObjectS288S0100000_18;
import Y.AObjectS352S0200000_18;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.composer.editor.CtrlFirstFrameUltraBmpAction;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.SeekPrefMonitor;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.performance.ProgressPerformanceMonitor;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniPerfComponent extends LogicComponent<C0SOB> implements C0SOB, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final CreationData c;
    public final C680160QfL d;
    public final InfiniProjectData e;
    public final CompositeDisposable f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Pair<String, ? extends CtrlFirstFrameUltraBmpAction> j;
    public final Lazy k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C0SOC> f13443m;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.l;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, n[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (!this.g) {
            t0("destroy");
        }
        this.f.clear();
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIJJI("tool_infini_perf");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPerfComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPerfComponent.class, "progressMonitor", "getProgressMonitor()Lcom/ss/android/ugc/tools/performance/ProgressPerformanceMonitor;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        AVPerformance.a.pause(C2274291DtI.LJ(this), "infini", this.c.getEditContextModel().getCreationId(), this.c.getEditReportModel().getShootWay());
        C2311131FRs.LIZ(this.c, "on_pause");
        AVPerformanceMonitor.LJIL("tool_infini_perf");
        super.onPause();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (!this.h) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_edit_first_frame", AFLambdaS371S0000000_16.get$arr$(469));
            AVPerformance.a.step("av_video_infini_edit_first_frame", "Component_Biz_onResume");
            this.h = true;
        }
        C2311131FRs.LIZ(this.c, "on_resume");
        C2311131FRs.LIZIZ(this.c, "tool_infini_perf");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        if (!this.i) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_edit_first_frame", AFLambdaS371S0000000_16.get$arr$(470));
            AVPerformance.a.step("av_video_infini_edit_first_frame", "Component_Biz_onStart");
            this.i = true;
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        LiveData<Long> liveDataYh;
        super.onCreate();
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        if (EditorPerfOptSwitch.LIZ().getEditPerfMobOpt()) {
            liveDataYh = s0().K51();
        } else {
            liveDataYh = s0().Yh();
        }
        liveDataYh.observe(this, new AObjectS352S0200000_18(this, publishSubjectCreate, 9));
        s0().az0().observe(this, new AObjectS288S0100000_18(this, 136));
        s0().Yh0().observe(this, new AObjectS288S0100000_18(this, 137));
        s0().y90().observe(this, new AObjectS288S0100000_18(this, 138));
        CompositeDisposable compositeDisposable = this.f;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        compositeDisposable.add(publishSubjectCreate.timeout(20000L, timeUnit).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 733), 70), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 734), 70)));
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        s0().xM0().observe(this, new AObjectS352S0200000_18(this, publishSubjectCreate2, 10));
        CompositeDisposable compositeDisposable2 = this.f;
        final AFLambdaS417S0000000_4 aFLambdaS417S0000000_4 = AFLambdaS417S0000000_4.get$arr$(112);
        compositeDisposable2.add(Observable.zip(publishSubjectCreate, publishSubjectCreate2, new BiFunction(aFLambdaS417S0000000_4) { // from class: X.0TcQ
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS417S0000000_4, "function");
                this.LIZ = aFLambdaS417S0000000_4;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).observeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 735), 70), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 730), 70)));
        this.f.add(publishSubjectCreate.timeout(20000L, timeUnit).delay(5000L, timeUnit).observeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 731), 70), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 732), 70)));
        this.c.getPublishSafeModel().setEnterEditPageTime(Long.valueOf(System.currentTimeMillis()));
        AVPerformanceMonitor.a.LJFF("tool_infini_perf");
    }

    @Override // X.C0SOB
    public final void ZR0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ((SeekPrefMonitor) this.k.getValue()).LIZIZ(tag);
    }

    @Override // X.C0SOB
    public final void eT0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ((SeekPrefMonitor) this.k.getValue()).LIZ(tag);
    }

    public InfiniPerfComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        CreationData creationData = (CreationData) diContainer.LJII(null, CreationData.class);
        this.c = creationData;
        this.d = C680170QfM.LIZIZ(diContainer, ProgressPerformanceMonitor.class);
        this.e = creationData.getEditorData();
        this.f = new CompositeDisposable();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 746));
        this.l = "InfiniPerfComponent";
        this.f13443m = new MutableLiveData<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t0(final java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.perf.InfiniPerfComponent.t0(java.lang.String):void");
    }
}
