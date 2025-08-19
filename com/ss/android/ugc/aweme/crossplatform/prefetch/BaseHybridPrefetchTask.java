package com.ss.android.ugc.aweme.crossplatform.prefetch;

import X.C716902kG;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.ies.tools.prefetch.ILocalStorage;
import com.bytedance.ies.tools.prefetch.IMonitor;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.IPrefetchLogger;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.ies.tools.prefetch.PrefetchRequest;
import com.bytedance.ies.tools.prefetch.ies.IESPrefetchProcessor;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.experiment.BootFinishOptReplaceAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.RandomKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BaseHybridPrefetchTask implements LegoTask {
    public static final AtomicBoolean a = new AtomicBoolean();

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    public final void LIZ() {
        C716902kG c716902kG = C716902kG.LIZ;
        final String strLIZ = c716902kG.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        c716902kG.getClass();
        final Keva repo = Keva.getRepo("KEY_PREFETCH_CACHE");
        IESPrefetchProcessor.EnvConfigurator envConfigurator = new IESPrefetchProcessor.EnvConfigurator("default_business");
        envConfigurator.setCacheCapacity(32);
        envConfigurator.setDebug(false);
        envConfigurator.setLocalStorage(new ILocalStorage() { // from class: X.02Zg
            @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
            public final void removeAll() {
            }

            @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
            public final String getString(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return repo.getString(key, null);
            }

            @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
            public final Collection<String> getStringSet(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return repo.getStringSet(key, null);
            }

            @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
            public final void remove(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                repo.erase(key);
            }

            @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
            public final void putString(String key, String value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                repo.storeString(key, value);
            }

            @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
            public final void putStringSet(String key, Collection<String> collection) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(collection, "collection");
                repo.storeStringSet(key, (Set) collection);
            }
        });
        envConfigurator.setConfigProvider(new IConfigProvider() { // from class: X.02kJ
            @Override // com.bytedance.ies.tools.prefetch.IConfigProvider
            public final List<String> getConfigString() {
                return CollectionsKt__CollectionsJVMKt.listOf(strLIZ);
            }
        });
        envConfigurator.setLogger(new IPrefetchLogger() { // from class: X.02kL
            @Override // com.bytedance.ies.tools.prefetch.IPrefetchLogger
            public final void onLog(int i, String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // com.bytedance.ies.tools.prefetch.IPrefetchLogger
            public final void onLog(int i, String message, Throwable throwable) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }
        });
        envConfigurator.setMonitor(new IMonitor() { // from class: X.02kK
            @Override // com.bytedance.ies.tools.prefetch.IMonitor
            public final void onConfigLoaded(boolean z, String str) {
            }

            @Override // com.bytedance.ies.tools.prefetch.IMonitor
            public final void onDataFetched(PrefetchRequest request, long j, boolean z, PrefetchProcess.HitState hitState) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(hitState, "hitState");
            }
        });
        envConfigurator.setUrlAdapterList(CollectionsKt__CollectionsKt.emptyList());
        envConfigurator.setNetworkExecutor(new INetworkExecutor() { // from class: X.02kN
            @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
            public final void get(String url, Map<String, String> headers, INetworkExecutor.Callback callback) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C716902kG c716902kG2 = C716902kG.LIZ;
            }

            @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
            public final void get(String str, Map<String, String> map, boolean z, Map<String, String> map2, INetworkExecutor.Callback callback) {
                INetworkExecutor.DefaultImpls.get(this, str, map, z, map2, callback);
            }

            @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
            public final void post(String url, Map<String, String> headers, String mimeType, JSONObject body, INetworkExecutor.Callback callback) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(mimeType, "mimeType");
                Intrinsics.checkNotNullParameter(body, "body");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C716902kG c716902kG2 = C716902kG.LIZ;
            }

            @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
            public final void post(String str, Map<String, String> map, String str2, JSONObject jSONObject, boolean z, Map<String, String> map2, INetworkExecutor.Callback callback) {
                INetworkExecutor.DefaultImpls.post(this, str, map, str2, jSONObject, z, map2, callback);
            }
        });
        ExecutorService workerExecutor = C716902kG.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(workerExecutor, "workerExecutor");
        envConfigurator.setWorkerExecutor((Executor) workerExecutor);
        envConfigurator.registerCondition("login", (HybridPrefetchInitializer$config$6) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.crossplatform.prefetch.HybridPrefetchInitializer$config$6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(AccountService.LIZLLL().userService().isLogin());
            }
        });
        envConfigurator.apply();
        StringsKt__StringsKt.isBlank(strLIZ);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public void run(Context context) {
        if (!a.compareAndSet(false, true)) {
            return;
        }
        if (((Boolean) BootFinishOptReplaceAB.LJIIIIZZ.getValue()).booleanValue()) {
            Task.delay(RandomKt.Random(0).nextLong(5000L) + LivePhotoEditExperiments.DEFAULT).continueWith(new Continuation() { // from class: X.02kI
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    this.a.LIZ();
                    return null;
                }
            }, Task.BACKGROUND_EXECUTOR);
        } else {
            LIZ();
        }
    }
}
