package com.bytedance.bdp.app.miniapp.pkg.preload;

import X.C0IYU;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS77S0500000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PreloadTask implements Comparable<PreloadTask> {
    public final Context context;
    public final ExtraParams extraParams;
    public final boolean forcePreload;
    public final int groupPriority;
    public final MiniAppMetaInfo inputMetaInfo;
    public boolean isFinish;
    public boolean isPause;
    public final Lazy isPreloadAllPlugins$delegate;
    public final Lazy isPreloadAllSubPkg$delegate;
    public final String preloadId;
    public final int priority;
    public String resultType;
    public final SchemaInfo schemaInfo;
    public final PreloadStateListener stateListener;
    public Flow taskFlow;
    public final int taskId;
    public final TriggerType triggerType;
    public static final C0IYU Companion = new Object() { // from class: X.0IYU
    };
    public static final AtomicInteger ID = new AtomicInteger(100);
    public static final Lazy<Boolean> preloadAllSubPkgSetting$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(124));
    public static final Lazy<Boolean> ignoreHostDegrade$delegate = LazyKt__LazyJVMKt.lazy((PreloadTask$Companion$ignoreHostDegrade$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask$Companion$ignoreHostDegrade$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_silence_update_config");
            boolean z = false;
            if (settingJson != null && settingJson.optInt("ignore_degrade", 0) == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });

    public interface PreloadStateListener {
        void onPreloadCancel(PreloadTask preloadTask, String str);

        void onPreloadFail(PreloadTask preloadTask, String str);

        void onPreloadFinish(PreloadTask preloadTask, MiniAppFileDao miniAppFileDao);

        void onPreloadPause(PreloadTask preloadTask);

        void onPreloadProgress(PreloadTask preloadTask, int i);

        void onPreloadResume(PreloadTask preloadTask);

        void onPreloadStart(PreloadTask preloadTask);
    }

    public final String getResultType() {
        return this.resultType;
    }

    public final Flow getTaskFlow() {
        return this.taskFlow;
    }

    public final boolean isFinish() {
        return this.isFinish;
    }

    public final boolean isPause() {
        return this.isPause;
    }

    public final boolean isTaskPause() {
        boolean z;
        synchronized (this) {
            z = this.isPause;
        }
        return z;
    }

    public final void cancel() {
        Flow flow = this.taskFlow;
        if (flow != null) {
            flow.cancel();
        }
        this.taskFlow = null;
    }

    public final boolean isPreloadAllPlugins() {
        return ((Boolean) this.isPreloadAllPlugins$delegate.getValue()).booleanValue();
    }

    public final boolean isPreloadAllSubPkg() {
        return ((Boolean) this.isPreloadAllSubPkg$delegate.getValue()).booleanValue();
    }

    public static final boolean getPreloadAllSubPkgSetting() {
        Companion.getClass();
        return preloadAllSubPkgSetting$delegate.getValue().booleanValue();
    }

    public final void pause() {
        synchronized (this) {
            if (this.isFinish) {
                return;
            }
            this.isPause = true;
            cancel();
        }
    }

    public Chain<Unit> getTask() {
        if (this.isFinish) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        Chain<N> chainJoin = chainCreate.join(new ALambdaS587S0200000_11(this, longRef, 56));
        chainJoin.runOnAsync();
        Chain chainNullJoin = chainJoin.map(new ALambdaS172S0400000_11(objectRef2, (Ref.ObjectRef<Long>) this, (PreloadTask) booleanRef2, booleanRef, (Ref.BooleanRef) 12)).nullJoin(new ALambdaS587S0200000_11(this, booleanRef2, 57));
        chainNullJoin.trace("start prefetch request data");
        return chainNullJoin.certain(new ALambdaS77S0500000_11(longRef, (Ref.LongRef) this, (PreloadTask) objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<Long>) booleanRef, (Ref.BooleanRef) 0));
    }

    public final void setFinish(boolean z) {
        this.isFinish = z;
    }

    public final void setPause(boolean z) {
        this.isPause = z;
    }

    public final void setTaskFlow(Flow flow) {
        this.taskFlow = flow;
    }

    public final void setResultType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resultType = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(PreloadTask other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.priority - other.priority;
    }

    public PreloadTask(Context context, SchemaInfo schemaInfo, ExtraParams extraParams, int i, int i2, TriggerType triggerType, boolean z, String preloadId, PreloadStateListener stateListener, MiniAppMetaInfo miniAppMetaInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(stateListener, "stateListener");
        this.context = context;
        this.schemaInfo = schemaInfo;
        this.extraParams = extraParams;
        this.groupPriority = i;
        this.priority = i2;
        this.triggerType = triggerType;
        this.forcePreload = z;
        this.preloadId = preloadId;
        this.stateListener = stateListener;
        this.inputMetaInfo = miniAppMetaInfo;
        this.taskId = ID.getAndIncrement();
        this.resultType = "cancel";
        this.isPreloadAllSubPkg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 201));
        this.isPreloadAllPlugins$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, CameraPositionSearchWaitTime.DEFAULT));
    }
}
