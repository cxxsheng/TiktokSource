package com.bytedance.gamecp.cloudgame_impl.providerv2.monitor;

import X.AnonymousClass1280;
import X.C01Z4;
import X.C0X5B;
import X.C127H;
import X.C12A1;
import X.C12BW;
import X.C197407125i;
import X.C197509129g;
import X.C19758012Bz;
import Y.AConsumerS126S0100000_39;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGQueueProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS116S0400000_39;
import kotlin.jvm.internal.ALambdaS91S0400000_13;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CGCoreMonitor extends C127H implements C12BW {
    public final /* synthetic */ C0X5B b;
    public final BehaviorSubject<Boolean> c;
    public boolean d;
    public C01Z4 e;
    public final Lazy f;
    public long g;
    public long h;
    public boolean i;
    public long j;
    public final BehaviorSubject<Integer> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public String f7548m;
    public final AnonymousClass1280 n;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.b.autoDispose(disposable);
    }

    @Override // X.C127H
    public final void LJ() {
        LIZJ();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LaunchStage {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LaunchStage[] $VALUES;
        public static final LaunchStage CLOUDGAME_INIT;
        public static final LaunchStage CLOUDGAME_INIT_REQ;
        public static final LaunchStage CLOUDGAME_PLAY;
        public static final LaunchStage CONTAINER_START;
        public static final LaunchStage LAUNCH_START;
        public static final LaunchStage RESET_CONTAINER_END;
        public static final LaunchStage RESET_CONTAINER_START;
        public static final LaunchStage START_INIT_CORE;
        public static final LaunchStage START_INIT_REQ;
        public static final LaunchStage START_INIT_WITH_QUEUE;
        public static final LaunchStage XPLAY_PLUGIN_READY;

        public static EnumEntries<LaunchStage> getEntries() {
            return $ENTRIES;
        }

        public static LaunchStage[] values() {
            return (LaunchStage[]) $VALUES.clone();
        }

        static {
            LaunchStage launchStage = new LaunchStage("LAUNCH_START", 0);
            LAUNCH_START = launchStage;
            LaunchStage launchStage2 = new LaunchStage("XPLAY_PLUGIN_READY", 1);
            XPLAY_PLUGIN_READY = launchStage2;
            LaunchStage launchStage3 = new LaunchStage("START_INIT_REQ", 2);
            START_INIT_REQ = launchStage3;
            LaunchStage launchStage4 = new LaunchStage("START_INIT_WITH_QUEUE", 3);
            START_INIT_WITH_QUEUE = launchStage4;
            LaunchStage launchStage5 = new LaunchStage("CLOUDGAME_INIT_REQ", 4);
            CLOUDGAME_INIT_REQ = launchStage5;
            LaunchStage launchStage6 = new LaunchStage("CONTAINER_START", 5);
            CONTAINER_START = launchStage6;
            LaunchStage launchStage7 = new LaunchStage("RESET_CONTAINER_START", 6);
            RESET_CONTAINER_START = launchStage7;
            LaunchStage launchStage8 = new LaunchStage("RESET_CONTAINER_END", 7);
            RESET_CONTAINER_END = launchStage8;
            LaunchStage launchStage9 = new LaunchStage("START_INIT_CORE", 8);
            START_INIT_CORE = launchStage9;
            LaunchStage launchStage10 = new LaunchStage("CLOUDGAME_INIT", 9);
            CLOUDGAME_INIT = launchStage10;
            LaunchStage launchStage11 = new LaunchStage("CLOUDGAME_PLAY", 10);
            CLOUDGAME_PLAY = launchStage11;
            LaunchStage[] launchStageArr = {launchStage, launchStage2, launchStage3, launchStage4, launchStage5, launchStage6, launchStage7, launchStage8, launchStage9, launchStage10, launchStage11};
            $VALUES = launchStageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(launchStageArr);
        }

        public static LaunchStage valueOf(String str) {
            return (LaunchStage) Enum.valueOf(LaunchStage.class, str);
        }

        public LaunchStage(String str, int i) {
        }
    }

    @Override // X.C127H
    public final void LIZJ() {
        this.i = false;
        this.g = 0L;
        this.d = false;
        LJIIJ();
    }

    @Override // X.C127H
    public final void LIZLLL() {
        this.i = false;
        AnonymousClass1280 anonymousClass1280 = this.n;
        anonymousClass1280.LIZIZ = 0;
        anonymousClass1280.LIZJ = 0L;
        anonymousClass1280.LIZLLL = 0L;
    }

    public final void LJIIJ() {
        C01Z4 c01z4 = this.e;
        if (c01z4 != null) {
            QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), c01z4);
        }
        this.e = null;
    }

    @Override // X.C127H
    public final void LIZ() {
        AnonymousClass1280 anonymousClass1280 = this.n;
        anonymousClass1280.LIZ = false;
        anonymousClass1280.LIZIZ++;
        anonymousClass1280.LIZLLL = System.currentTimeMillis();
    }

    @Override // X.C127H
    public final void LIZIZ() {
        AnonymousClass1280 anonymousClass1280 = this.n;
        anonymousClass1280.LIZ = true;
        if (anonymousClass1280.LIZLLL > 0) {
            anonymousClass1280.LIZJ += System.currentTimeMillis() - anonymousClass1280.LIZLLL;
        }
    }

    public final boolean LJFF() {
        CGQueueProvider cGQueueProvider;
        C19758012Bz c19758012Bz = this.a.a;
        if (c19758012Bz != null && (cGQueueProvider = (CGQueueProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
            return cGQueueProvider.b;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.01Z4, java.lang.Runnable] */
    public final void LJIIIZ() {
        LJIIJ();
        final JSONObject jSONObjectLIZ = UtilsKt.LIZ(this.a.LJJJJZI());
        final ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(this, 429);
        ?? r3 = new Runnable(jSONObjectLIZ, aLambdaS923S0100000_39) { // from class: X.01Z4
            public CallbackRunnable _d_p;
            public final JSONObject a;
            public final Function1<JSONObject, Unit> b;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.invoke(this.a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(jSONObjectLIZ, "oldCommonParams");
                Intrinsics.checkNotNullParameter(aLambdaS923S0100000_39, "action");
                this.a = jSONObjectLIZ;
                this.b = aLambdaS923S0100000_39;
            }
        };
        ThreadUtils.LIZ().postDelayed(r3, ((C12A1) this.f.getValue()).LIZ());
        this.e = r3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CGCoreMonitor(C197407125i cgCoreMonitor) {
        super(cgCoreMonitor);
        Intrinsics.checkNotNullParameter(cgCoreMonitor, "cgCoreMonitor");
        this.b = new C0X5B();
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.c = behaviorSubjectCreateDefault;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(257));
        BehaviorSubject<Integer> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(-1);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.k = behaviorSubjectCreateDefault2;
        this.f7548m = "";
        this.n = new AnonymousClass1280();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, io.reactivex.disposables.Disposable] */
    public final void LJIIJJI(Function1<? super JSONObject, Unit> function1) {
        JSONObject jSONObjectLJJJJZI = this.a.LJJJJZI();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BehaviorSubject<Boolean> behaviorSubject = this.c;
        final AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(179);
        ?? Subscribe = behaviorSubject.filter(new Predicate(aFLambdaS397S0000000_39) { // from class: X.1295
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS397S0000000_39, "function");
                this.a = aFLambdaS397S0000000_39;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).timeout(C197509129g.LIZ.getValue().LIZIZ(), TimeUnit.MILLISECONDS).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS116S0400000_39(atomicBoolean, (AtomicBoolean) this, (CGCoreMonitor) function1, (Function1<? super JSONObject, Unit>) objectRef, (Ref.ObjectRef<Disposable>) 3), 119), new AConsumerS126S0100000_39((Function1) new ALambdaS91S0400000_13(atomicBoolean, (AtomicBoolean) function1, (Function1<? super JSONObject, Unit>) jSONObjectLJJJJZI, (JSONObject) objectRef, (Ref.ObjectRef<Disposable>) 1), 119));
        objectRef.element = Subscribe;
        if (Subscribe != 0) {
            autoDispose(Subscribe);
        }
    }

    public final void LJIIIIZZ(LaunchStage stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (stage == LaunchStage.LAUNCH_START) {
            this.h = System.currentTimeMillis();
            return;
        }
        if (this.h == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
        this.h = System.currentTimeMillis();
        JSONObject jSONObjectLJJJJZI = this.a.LJJJJZI();
        String lowerCase = stage.name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        jSONObjectLJJJJZI.put("stage", lowerCase);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", jCurrentTimeMillis);
        LiveTracingMonitor.LIZ("ttlive_cg_launch_duration", C197407125i.f4001m, C197407125i.n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
        this.a.getClass();
        C197407125i.LJJLIL("dygame_tech_cg_launch_duration", jSONObjectLJJJJZI, jSONObject);
        C197407125i c197407125i = this.a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            String lowerCase2 = stage.name().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            jSONObject2.put("stage", lowerCase2);
            Result.m1866constructorimpl(jSONObject2.put("duration", jCurrentTimeMillis));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgc", "monitorLaunchStageTime", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        c197407125i.LJIILIIL("boot", "launch_duration", null, null, jSONObject, jSONObject2);
    }

    public final void LJII(int i, String str, boolean z) {
        int i2;
        JSONObject jSONObjectLJJJJZI = this.a.LJJJJZI();
        if (z) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        try {
            jSONObjectLJJJJZI.put("status", i2);
            jSONObjectLJJJJZI.put("error_code", i);
            jSONObjectLJJJJZI.put("error_msg", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.mon.cgc", "molaures", "org/json/JSONException", ProfileManager.VERSION);
        }
        JSONObject jSONObject = new JSONObject();
        LiveTracingMonitor.EventModule eventModule = C197407125i.f4001m;
        LiveTracingMonitor.LIZ("ttlive_cg_launch_result_with_pod_info", C197407125i.f4001m, C197407125i.n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
    }

    public final void LJI(int i, Boolean bool, String errorMsg) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (this.g == 0) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.g;
        }
        LJIIJ();
        JSONObject jSONObjectLJJJJZI = this.a.LJJJJZI();
        jSONObjectLJJJJZI.put("status", 1);
        jSONObjectLJJJJZI.put("error_code", i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openCloudGame:fail ");
        sb.append(errorMsg);
        jSONObjectLJJJJZI.put("error_msg", StringBuilderCache.release(sb));
        if (bool != null) {
            jSONObjectLJJJJZI.put("alreadyExit", bool.booleanValue());
        }
        jSONObjectLJJJJZI.put("launch_timeout", this.d ? 1 : 0);
        jSONObjectLJJJJZI.put("launch_back_count", this.n.LIZIZ);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", jCurrentTimeMillis);
        jSONObject.put("launch_back_duration", this.n.LIZ());
        LiveTracingMonitor.LIZ("ttlive_cg_launch_fail", C197407125i.f4001m, C197407125i.n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
        this.a.getClass();
        C197407125i.LJJLIL("dygame_tech_cg_launch_fail", jSONObjectLJJJJZI, jSONObject);
        C197407125i c197407125i = this.a;
        Integer numValueOf = Integer.valueOf(i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("openCloudGame:fail ");
        sb2.append(errorMsg);
        c197407125i.LJIILIIL("boot", "launch_fail", numValueOf, StringBuilderCache.release(sb2), jSONObject, null);
        this.l = i;
        this.f7548m = errorMsg;
        this.k.onNext(1);
    }
}
