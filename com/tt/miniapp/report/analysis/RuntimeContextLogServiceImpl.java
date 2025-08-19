package com.tt.miniapp.report.analysis;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.diagnose.DiagnoseSettings;
import com.bytedance.bdp.appbase.base.log.diagnose.LogOperator;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS104S0201000_11;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS31S1201000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS65S2100000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RuntimeContextLogServiceImpl extends RuntimeContextLogService {
    public boolean authWritten;
    public boolean envWritten;
    public final AtomicInteger extraId;
    public final AtomicInteger networkId;
    public final Lazy operator$delegate;
    public final Lazy taskBuilder$delegate;

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public boolean isLogTruncated() {
        return getOperator().isLogTruncated;
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public int networkId() {
        return this.networkId.getAndIncrement();
    }

    private final BdpTask getTaskBuilder() {
        return (BdpTask) this.taskBuilder$delegate.getValue();
    }

    public final LogOperator getOperator() {
        return (LogOperator) this.operator$delegate.getValue();
    }

    private final boolean enableCollectLogs() {
        return DiagnoseSettings.logDebugMode(getAppContext().getAppInfo().getAppId());
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public void authorizeEnv() {
        if (enableCollectLogs() && !this.authWritten) {
            BdpTask.Builder builderNewBuilder = getTaskBuilder().newBuilder();
            builderNewBuilder.runnable(new ALambdaS842S0100000_11(this, 646));
            builderNewBuilder.start();
        }
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public void baseEnv() {
        if (enableCollectLogs() && !this.envWritten) {
            BdpTask.Builder builderNewBuilder = getTaskBuilder().newBuilder();
            builderNewBuilder.runnable(new ALambdaS842S0100000_11(this, 647));
            builderNewBuilder.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RuntimeContextLogServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.networkId = new AtomicInteger(1);
        this.extraId = new AtomicInteger();
        this.taskBuilder$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(596));
        this.operator$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(594));
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public void metaEnv(JSONObject metaInfo) {
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        if (!enableCollectLogs()) {
            return;
        }
        BdpTask.Builder builderNewBuilder = getTaskBuilder().newBuilder();
        builderNewBuilder.runnable(new ALambdaS536S0200000_11(metaInfo, this, 146));
        builderNewBuilder.start();
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public void routeExtra(String routeString) {
        Intrinsics.checkNotNullParameter(routeString, "routeString");
        if (!enableCollectLogs()) {
            return;
        }
        BdpTask.Builder builderNewBuilder = getTaskBuilder().newBuilder();
        builderNewBuilder.runnable(new ALambdaS187S1100000_11(routeString, this, 32));
        builderNewBuilder.start();
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public void suffixMetaEnv(String str) {
        if (enableCollectLogs() && !TextUtils.isEmpty(str)) {
            BdpTask.Builder builderNewBuilder = getTaskBuilder().newBuilder();
            builderNewBuilder.runnable(new ALambdaS187S1100000_11(str, this, 33));
            builderNewBuilder.start();
        }
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public void jsErrorExtra(String str, String str2) {
        if (!enableCollectLogs()) {
            return;
        }
        BdpTask.Builder builderNewBuilder = getTaskBuilder().newBuilder();
        builderNewBuilder.runnable(new ALambdaS65S2100000_11(this, str2, str, 7));
        builderNewBuilder.start();
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public void baseLaunch(SchemaInfo schemaInfo, String pageUrl) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (!enableCollectLogs()) {
            return;
        }
        BdpTask.Builder builderNewBuilder = getTaskBuilder().newBuilder();
        builderNewBuilder.runnable(new ALambdaS140S1200000_11(pageUrl, this, schemaInfo, 24));
        builderNewBuilder.start();
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public void startNetwork(int i, BdpRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!enableCollectLogs()) {
            return;
        }
        BdpTask.Builder builderNewBuilder = getTaskBuilder().newBuilder();
        builderNewBuilder.runnable(new ALambdaS104S0201000_11(request, this, i, 8));
        builderNewBuilder.start();
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public void uploadFile(String str, Function1<? super String, Unit> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        if (!enableCollectLogs()) {
            return;
        }
        BdpTask.Builder builderNewBuilder = getTaskBuilder().newBuilder();
        builderNewBuilder.runnable(new ALambdaS140S1200000_11(this, (RuntimeContextLogServiceImpl) str, (String) func, (Function1<? super String, Unit>) 25));
        builderNewBuilder.start();
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public void finishNetwork(int i, String url, BdpResponse response) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!enableCollectLogs()) {
            return;
        }
        BdpTask.Builder builderNewBuilder = getTaskBuilder().newBuilder();
        builderNewBuilder.runnable(new ALambdaS31S1201000_11(url, response, this, i, 2));
        builderNewBuilder.start();
    }

    @Override // com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService
    public void customLogs(final List<Pair<String, String>> list, final String type, final String msg, final JSONObject jSONObject, final boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!enableCollectLogs()) {
            return;
        }
        BdpTask.Builder builderNewBuilder = getTaskBuilder().newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.analysis.RuntimeContextLogServiceImpl.customLogs.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                RuntimeContextLogServiceImpl.this.getOperator().saveCollectLogs(list, type, msg, jSONObject, z);
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }
}
