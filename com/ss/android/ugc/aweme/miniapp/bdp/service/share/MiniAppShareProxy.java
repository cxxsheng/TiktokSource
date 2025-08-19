package com.ss.android.ugc.aweme.miniapp.bdp.service.share;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes30.dex */
public final class MiniAppShareProxy {
    public static IBaseLibDepend LIZIZ;
    public static final MiniAppShareProxy INSTANCE = new MiniAppShareProxy();
    public static final ArrayMap<String, MiniAppShareTask> LIZ = new ArrayMap<>();
    public static final EventBusCallback LIZJ = new EventBusCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.MiniAppShareProxy$shareEventBusCallback$1
        /* JADX WARN: Removed duplicated region for block: B:51:0x015d  */
        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onEvent(com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent r14) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 371
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.share.MiniAppShareProxy$shareEventBusCallback$1.onEvent(com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent):void");
        }
    };

    /* loaded from: classes13.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[MiniAppShareState.values().length];
            try {
                iArr[MiniAppShareState.START.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.sha.MiniAppShareProxy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MiniAppShareState.CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.bd.se.sha.MiniAppShareProxy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            LIZ = iArr;
        }
    }

    public static void LIZ() {
        BdpLogger.i("MiniAppShareProxy", "registerShareEventBusCallback");
        IBaseLibDepend iBaseLibDepend = LIZIZ;
        if (iBaseLibDepend != null) {
            iBaseLibDepend.register("video_publish_start", LIZJ);
        }
        IBaseLibDepend iBaseLibDepend2 = LIZIZ;
        if (iBaseLibDepend2 != null) {
            iBaseLibDepend2.register("video_publish_final_result", LIZJ);
        }
        IBaseLibDepend iBaseLibDepend3 = LIZIZ;
        if (iBaseLibDepend3 != null) {
            iBaseLibDepend3.register("video_publish_cancel", LIZJ);
        }
    }

    public final void onProxyActivityFinishCall(String str) throws JSONException {
        MiniAppShareState miniAppShareState;
        MiniAppShareResultHandler miniAppShareResultHandler;
        if (str != null) {
            ArrayMap<String, MiniAppShareTask> arrayMap = LIZ;
            MiniAppShareTask miniAppShareTask = arrayMap.get(str);
            if (miniAppShareTask != null) {
                miniAppShareTask.LIZLLL = true;
            }
            MiniAppShareTask miniAppShareTask2 = arrayMap.get(str);
            if (miniAppShareTask2 != null && (miniAppShareState = miniAppShareTask2.LJ) != null) {
                int i = WhenMappings.LIZ[miniAppShareState.ordinal()];
                if (i != 1 && i != 2) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onProxyActivityFinishCall , not publish result ,callback cancel ");
                sb.append(str);
                BdpLogger.i("MiniAppShareProxy", StringBuilderCache.release(sb));
                MiniAppShareTask miniAppShareTask3 = arrayMap.get(str);
                if (miniAppShareTask3 != null && (miniAppShareResultHandler = miniAppShareTask3.LJFF) != null) {
                    miniAppShareResultHandler.LIZ(new MiniAppShareResult(str, false, true, null));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_remove(arrayMap, str);
            }
        }
    }

    public final boolean shareWithVideoCut(Activity activity, Intent intent, String fromAppId, IBaseLibDepend baseLibDepend) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(fromAppId, "fromAppId");
        Intrinsics.checkNotNullParameter(baseLibDepend, "baseLibDepend");
        LIZIZ = baseLibDepend;
        String stringExtra = intent.getStringExtra("creation_id");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = UUID.randomUUID().toString();
            intent.putExtra("creation_id", stringExtra);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareWithVideoCut: creationId = ");
        sb.append(stringExtra);
        BdpLogger.d("MiniAppShareProxy", StringBuilderCache.release(sb));
        AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent);
        if (baseLibDepend.isRecording()) {
            String string = activity.getString(R.string.__res_0x7f1142c8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            baseLibDepend.miniAppToast(activity, string);
            return false;
        }
        LIZ();
        intent.getStringExtra("sticker_id");
        ArrayMap<String, MiniAppShareTask> arrayMap = LIZ;
        Intrinsics.checkNotNull(stringExtra);
        long jCurrentTimeMillis = System.currentTimeMillis();
        MiniAppShareState miniAppShareState = MiniAppShareState.START;
        Intrinsics.checkNotNull(asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent);
        arrayMap.put(stringExtra, new MiniAppShareTask(fromAppId, stringExtra, jCurrentTimeMillis, miniAppShareState, new MiniAppShareResultHandler(stringExtra, asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent)));
        baseLibDepend.videoCut(activity, intent);
        return true;
    }

    public final boolean shareWithVideoCutSame(Activity activity, Intent intent, String fromAppId, IBaseLibDepend baseLibDepend) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(fromAppId, "fromAppId");
        Intrinsics.checkNotNullParameter(baseLibDepend, "baseLibDepend");
        final AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent);
        if (baseLibDepend.isRecording()) {
            String string = activity.getString(R.string.__res_0x7f1142c8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            baseLibDepend.miniAppToast(activity, string);
            return false;
        }
        LIZIZ = baseLibDepend;
        String stringExtra = intent.getStringExtra("creation_id");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = UUID.randomUUID().toString();
            intent.putExtra("creation_id", stringExtra);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareWithVideoCutSame: creationId = ");
        sb.append(stringExtra);
        BdpLogger.d("MiniAppShareProxy", StringBuilderCache.release(sb));
        ArrayMap<String, MiniAppShareTask> arrayMap = LIZ;
        Intrinsics.checkNotNull(stringExtra);
        long jCurrentTimeMillis = System.currentTimeMillis();
        MiniAppShareState miniAppShareState = MiniAppShareState.START;
        Intrinsics.checkNotNull(asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent);
        arrayMap.put(stringExtra, new MiniAppShareTask(fromAppId, stringExtra, jCurrentTimeMillis, miniAppShareState, new MiniAppShareResultHandler(stringExtra, asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent)));
        LIZ();
        baseLibDepend.cutSame(activity, intent, new MpResultCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.MiniAppShareProxy.shareWithVideoCutSame.1
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback
            public final void onCallBack(MpCommonEvent mpCommonEvent) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_result_silent_clip", mpCommonEvent.isSuccess());
                bundle.putString("proxy_result_detail", mpCommonEvent.getMessage());
                bundle.putInt("proxy_result_code", mpCommonEvent.getCode());
                asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent.callback(bundle);
                if (!mpCommonEvent.isSuccess()) {
                    TextUtils.equals(mpCommonEvent.getType(), "to_mv_detail");
                }
            }
        }, fromAppId);
        return true;
    }

    public final boolean shareWithVideoRecord(Activity activity, Intent intent, String fromAppId, IBaseLibDepend baseLibDepend) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(fromAppId, "fromAppId");
        Intrinsics.checkNotNullParameter(baseLibDepend, "baseLibDepend");
        LIZIZ = baseLibDepend;
        String stringExtra = intent.getStringExtra("creation_id");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = UUID.randomUUID().toString();
            intent.putExtra("creation_id", stringExtra);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareWithVideoRecord: creationId = ");
        sb.append(stringExtra);
        BdpLogger.d("MiniAppShareProxy", StringBuilderCache.release(sb));
        AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent);
        if (baseLibDepend.isRecording()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("proxy_result", false);
            bundle.putString("extra_data", "isRecording");
            if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent != null) {
                asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent.callback(bundle);
            }
            String string = activity.getString(R.string.__res_0x7f1142c8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            baseLibDepend.miniAppToast(activity, string);
            return false;
        }
        LIZ();
        intent.getStringExtra("sticker_id");
        ArrayMap<String, MiniAppShareTask> arrayMap = LIZ;
        Intrinsics.checkNotNull(stringExtra);
        long jCurrentTimeMillis = System.currentTimeMillis();
        MiniAppShareState miniAppShareState = MiniAppShareState.START;
        Intrinsics.checkNotNull(asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent);
        arrayMap.put(stringExtra, new MiniAppShareTask(fromAppId, stringExtra, jCurrentTimeMillis, miniAppShareState, new MiniAppShareResultHandler(stringExtra, asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent)));
        baseLibDepend.videoRecord(activity, intent, fromAppId);
        return true;
    }

    public final boolean uploadVideoComposer(Activity activity, Intent intent, String fromAppId, IBaseLibDepend baseLibDepend) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(fromAppId, "fromAppId");
        Intrinsics.checkNotNullParameter(baseLibDepend, "baseLibDepend");
        LIZIZ = baseLibDepend;
        String stringExtra = intent.getStringExtra("creation_id");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = UUID.randomUUID().toString();
            intent.putExtra("creation_id", stringExtra);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadVideoComposer: creationId = ");
        sb.append(stringExtra);
        BdpLogger.d("MiniAppShareProxy", StringBuilderCache.release(sb));
        final AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent);
        if (baseLibDepend.isRecording()) {
            String string = activity.getString(R.string.__res_0x7f1142c8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            baseLibDepend.miniAppToast(activity, string);
            if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_cancel", true);
                bundle.putString("extra_data", "there are works being edited");
                asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent.callback(bundle);
            }
            return false;
        }
        LIZ();
        ArrayMap<String, MiniAppShareTask> arrayMap = LIZ;
        Intrinsics.checkNotNull(stringExtra);
        long jCurrentTimeMillis = System.currentTimeMillis();
        MiniAppShareState miniAppShareState = MiniAppShareState.START;
        Intrinsics.checkNotNull(asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent);
        arrayMap.put(stringExtra, new MiniAppShareTask(fromAppId, stringExtra, jCurrentTimeMillis, miniAppShareState, new MiniAppShareResultHandler(stringExtra, asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent)));
        baseLibDepend.videoComposer(activity, intent, new OnMpActivityResult() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.MiniAppShareProxy.uploadVideoComposer.2
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
            public final void onResultOK() {
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
            public final void onResultCancelled(Bundle bundle2) {
                AsyncIpcHandler asyncIpcHandler = asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent;
                if (asyncIpcHandler != null) {
                    asyncIpcHandler.callback(bundle2);
                }
            }
        }, fromAppId);
        return true;
    }
}
