package com.bytedance.common.ultra.danmaku.empty;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.empty.ESTrackCenter;
import com.bytedance.common.ultra.danmaku.util.EventTrackerKt;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class ESTrackCenter {
    public static final int $stable;
    public static final ESTrackCenter INSTANCE = new ESTrackCenter();
    public static final CoroutineDispatcher coroutineContext;
    public static long esContainerDelayTime;
    public static final HashMap<ESHolderKey, ESHolderInfo> esHolderMap;
    public static final Lazy esSetGlobal$delegate;
    public static final CoroutineScope scope;

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }

    public final long getEsContainerDelayTime() {
        return esContainerDelayTime;
    }

    public static final ESSceneContainer esSetGlobal_delegate$lambda$0() {
        return new ESSceneContainer(esContainerDelayTime);
    }

    public final ESSceneContainer getEsSetGlobal() {
        return (ESSceneContainer) esSetGlobal$delegate.getValue();
    }

    static {
        CoroutineDispatcher coroutineDispatcherLimitedParallelism = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().limitedParallelism(1);
        coroutineContext = coroutineDispatcherLimitedParallelism;
        scope = CoroutineScopeKt.CoroutineScope(coroutineDispatcherLimitedParallelism);
        esSetGlobal$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: X.0XCq
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ESTrackCenter.esSetGlobal_delegate$lambda$0();
            }
        });
        esHolderMap = new HashMap<>();
        $stable = 8;
    }

    public final void setEsContainerDelayTime(long j) {
        esContainerDelayTime = j;
    }

    private final void ensureExperimentOpen(Function0<Unit> function0) {
        if (DanmakuGlobalConfig.Companion.getInstance().getEnableEmptySceneReport()) {
            function0.invoke();
        }
    }

    public final void onDanmakuSwitch(boolean z) {
        if (!DanmakuGlobalConfig.Companion.getInstance().getEnableEmptySceneReport()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ESTrackCenter$onDanmakuSwitch$1$1(z, null), 3, null);
    }

    public final void onSendDanmaku(ESHolderKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!DanmakuGlobalConfig.Companion.getInstance().getEnableEmptySceneReport()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ESTrackCenter$onSendDanmaku$1$1(key, null), 3, null);
    }

    public final void onUnbind(ESHolderKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!DanmakuGlobalConfig.Companion.getInstance().getEnableEmptySceneReport()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ESTrackCenter$onUnbind$1$1(key, null), 3, null);
    }

    public final void tryReportAbuse(ESHolderKey eSHolderKey, ESHolderInfo eSHolderInfo) {
        String str;
        if (eSHolderInfo.getAbuseCases().isEmpty()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", eSHolderInfo.getEnterFrom());
        jSONObject.put("group_id", eSHolderInfo.getCurrentVideoId());
        jSONObject.put("author_id", eSHolderInfo.getAuthorId());
        if (Intrinsics.areEqual(eSHolderInfo.isLandscapeStatus(), Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_landscape_status", str);
        for (Map.Entry<EScene, Set<EError>> entry : eSHolderInfo.getAbuseCases().entrySet()) {
            Iterator<T> it = entry.getValue().iterator();
            int level = 0;
            while (it.hasNext()) {
                level += ((EError) it.next()).getLevel();
            }
            jSONObject.put(entry.getKey().getTrackKey(), level);
        }
        jSONObject.put("danmaku_method_names", CollectionsKt___CollectionsKt.joinToString$default(eSHolderInfo.getAbuseMethods(), null, null, null, 0, null, null, 63, null));
        EventTrackerKt.report("danmaku_empty_scene_monitor", jSONObject);
    }

    public final void onCompute(ESHolderKey key, String caller, EError eError) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(caller, "caller");
        Intrinsics.checkNotNullParameter(eError, "eError");
        if (!DanmakuGlobalConfig.Companion.getInstance().getEnableEmptySceneReport()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ESTrackCenter$onCompute$1$1(key, eError, caller, null), 3, null);
    }

    public final void onVideoBind(ESHolderKey key, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (DanmakuGlobalConfig.Companion.getInstance().getEnableEmptySceneReport()) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ESTrackCenter$onVideoBind$1$1(key, str2, z2, z3, str, str3, z, null), 3, null);
        }
    }
}
