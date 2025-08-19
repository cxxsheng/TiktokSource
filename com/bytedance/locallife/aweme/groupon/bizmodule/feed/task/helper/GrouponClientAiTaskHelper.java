package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper;

import X.C382901Ua;
import X.C972830bJW;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class GrouponClientAiTaskHelper {
    public static final C972830bJW<GrouponClientAiTaskHelper> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(52));
    public final NearbyPageType LIZ;

    public GrouponClientAiTaskHelper(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public final void LIZIZ(JSONObject msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GrouponClientAiTaskHelper$handleGrouponTask$1(this, msg, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(org.json.JSONObject r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper.GrouponClientAiTaskHelper.LIZJ(org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00f1 -> B:11:0x004c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C979330bU0 r19, org.json.JSONObject r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper.GrouponClientAiTaskHelper.LIZ(X.0bU0, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZLLL(String userRealtimeKey, String userRealtimeActions, String str, JSONObject jSONObject) throws JSONException {
        Object objLIZIZ;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(userRealtimeKey, "userRealtimeKey");
        Intrinsics.checkNotNullParameter(userRealtimeActions, "userRealtimeActions");
        if (Intrinsics.areEqual(str, "map")) {
            objLIZIZ = C382901Ua.LIZIZ(userRealtimeActions);
        } else {
            objLIZIZ = userRealtimeActions;
            if (Intrinsics.areEqual(str, "list")) {
                try {
                    Object objFromJson = new Gson().fromJson(userRealtimeActions, List.class);
                    Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                    objLIZIZ = (List) objFromJson;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.ta.h.gro9", "tli", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("GrouponClientAiTask", "handleGrouponTask error: parse fail " + e.getMessage());
                    objLIZIZ = null;
                }
            }
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putDataRealType...");
        sb.append(objLIZIZ);
        log.d("GrouponClientAiTask", StringBuilderCache.release(sb));
        jSONObject.put(userRealtimeKey, objLIZIZ);
    }
}
