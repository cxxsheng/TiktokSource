package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import X.C0GH0;
import X.C0GH1;
import X.C0GH2;
import X.C0GIE;
import X.C2268221DjV;
import android.app.Activity;
import android.content.Context;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.data.DiskDataSource;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class AIGCRetryControllerImpl implements C0GIE {
    public static WeakReference<Activity> LIZIZ;
    public static final AIGCRetryControllerImpl LIZ = new AIGCRetryControllerImpl();
    public static final C0GH0 LIZJ = new C0GH0(new C0GH1(), new DiskDataSource());

    @Override // X.C0GIE
    public final void LIZ() {
    }

    @Override // X.C0GIE
    public final C0GH0 LIZIZ() {
        return LIZJ;
    }

    public final void LJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LIZIZ = new WeakReference<>(activity);
    }

    public final AiPortraitModelStruct LJFF(String str, AiPortraitModelListResponse aiPortraitModelListResponse) {
        AiPortraitUserModelStruct modelInfoImpl;
        List<AiPortraitModelStruct> modelListImpl;
        Object obj = null;
        if (str == null || (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) == null || (modelListImpl = modelInfoImpl.getModelListImpl()) == null) {
            return null;
        }
        Iterator<T> it = modelListImpl.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((AiPortraitModelStruct) next).getModeIdImpl(), str)) {
                obj = next;
                break;
            }
        }
        return (AiPortraitModelStruct) obj;
    }

    @Override // X.C0GIE
    public final void LJ(Activity currentActivity, Function0<Unit> launchAction) {
        Activity activity;
        Activity activity2;
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        Intrinsics.checkNotNullParameter(launchAction, "launchAction");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishPreviousEditActivity ");
        WeakReference<Activity> weakReference = LIZIZ;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        sb.append(activity);
        sb.append(' ');
        sb.append(currentActivity);
        StringBuilderCache.release(sb);
        WeakReference<Activity> weakReference2 = LIZIZ;
        if (weakReference2 != null && (activity2 = weakReference2.get()) != null) {
            if (!C2268221DjV.LIZ().LJJLJLI().LIZLLL(activity2) || !C2268221DjV.LIZ().LJJLJLI().LIZLLL(currentActivity)) {
                activity2.finish();
            } else {
                C2268221DjV.LIZ().LJJLJLI().LIZJ(activity2);
            }
        }
        launchAction.invoke();
    }

    @Override // X.C0GIE
    public final void LIZLLL(Context context, String str, String str2, int i, String str3) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//tools/ai_creation/task/invalid");
        smartRouteBuildRoute.withParam("enter_from", "notification_message");
        smartRouteBuildRoute.withParam("task_id", str);
        smartRouteBuildRoute.withParam("aigc_type", str2);
        smartRouteBuildRoute.withParam("is_create_role", i);
        smartRouteBuildRoute.withParam("effect_id", str3);
        smartRouteBuildRoute.open();
    }

    @Override // X.C0GIE
    public final boolean LIZJ(Context context, String taskId, String str, String serverTaskStatus, C0GH2 c0gh2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(serverTaskStatus, "serverTaskStatus");
        if (!Intrinsics.areEqual(serverTaskStatus, GeckoXAdapter.DEFAULT_BUCKET_ID) && !Intrinsics.areEqual(serverTaskStatus, "3")) {
            return false;
        }
        if (!AIGCRetryConfig.LIZ()) {
            ToolsExtKt.runInUIThread(new ALambdaS840S0100000_9(context, 195));
            return false;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AIGCRetryControllerImpl$loadTaskInfoAndTryOpen$1(context, c0gh2, taskId, str, null), 3, null);
        return true;
    }
}
