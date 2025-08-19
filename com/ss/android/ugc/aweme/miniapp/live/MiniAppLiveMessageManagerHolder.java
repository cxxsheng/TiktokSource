package com.ss.android.ugc.aweme.miniapp.live;

import X.C2270161Dmd;
import android.content.Context;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp.live.LiveMessageManagerHostWrapperPool;
import com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHostWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MiniAppLiveMessageManagerHolder {
    public static final MiniAppLiveMessageManagerHolder INSTANCE = new MiniAppLiveMessageManagerHolder();
    public static final LiveMessageManagerHostWrapperPool LIZ = new LiveMessageManagerHostWrapperPool();

    public final void unsubscribeLiveMessage(long j) {
        LIZ.LIZ(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHostWrapper$addMessageListener$realListener$1, java.lang.Object] */
    public final void addLiveMessageMethod(long j, final String messageMethod, final int i) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        final MiniAppLiveMessageManagerHostWrapper miniAppLiveMessageManagerHostWrapper = LIZ.LIZ.get(Long.valueOf(j));
        if (miniAppLiveMessageManagerHostWrapper != null) {
            MiniAppLiveMessageManagerHostWrapper.Companion companion = MiniAppLiveMessageManagerHostWrapper.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Host add message listener: messageMethod=");
            sb.append(messageMethod);
            sb.append(", hashCode=");
            sb.append(i);
            String msg = StringBuilderCache.release(sb);
            companion.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            final ?? r2 = new OnMessageListener() { // from class: com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHostWrapper$addMessageListener$realListener$1
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(final IMessage iMessage) {
                    Executor executorBackground = BDARExecutors.INSTANCE.background();
                    final MiniAppLiveMessageManagerHostWrapper miniAppLiveMessageManagerHostWrapper2 = miniAppLiveMessageManagerHostWrapper;
                    final int i2 = i;
                    final String str = messageMethod;
                    executorBackground.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHostWrapper$addMessageListener$realListener$1$onMessage$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            if (iMessage == null) {
                                return;
                            }
                            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonHelper.get(), iMessage);
                            int i3 = i2;
                            String str2 = str;
                            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
                            ExtensionsKt.LJ(jSONObjectAnyToJSONObject, "mini_app_live_msg_listener_hashcode", Integer.valueOf(i3));
                            ExtensionsKt.LJ(jSONObjectAnyToJSONObject, "mini_app_live_msg_listener_method", str2);
                            miniAppLiveMessageManagerHostWrapper2.LIZIZ.onResponse(100, null, jSONObjectAnyToJSONObject);
                        }
                    });
                }
            };
            miniAppLiveMessageManagerHostWrapper.LIZLLL.put(Integer.valueOf(i), r2);
            ExtensionsKt.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHostWrapper$addMessageListener$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    miniAppLiveMessageManagerHostWrapper.LIZ.addMessageListener(messageMethod, r2);
                }
            });
        }
    }

    public final void removeLiveMessageMethod(long j, final String messageMethod, int i) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        final MiniAppLiveMessageManagerHostWrapper miniAppLiveMessageManagerHostWrapper = LIZ.LIZ.get(Long.valueOf(j));
        if (miniAppLiveMessageManagerHostWrapper != null) {
            MiniAppLiveMessageManagerHostWrapper.Companion companion = MiniAppLiveMessageManagerHostWrapper.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Host remove message listener: messageMethod=");
            sb.append(messageMethod);
            sb.append(", hashCode=");
            sb.append(i);
            String msg = StringBuilderCache.release(sb);
            companion.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            final OnMessageListener onMessageListenerRemove = miniAppLiveMessageManagerHostWrapper.LIZLLL.remove(Integer.valueOf(i));
            ExtensionsKt.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHostWrapper$removeMessageListener$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    miniAppLiveMessageManagerHostWrapper.LIZ.removeMessageListener(messageMethod, onMessageListenerRemove);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean subscribeLiveMessage(final Context context, final long j, final String str, final Map<String, String> map, final int i, final IpcBaseCallback<JSONObject> callback) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ILive live = LiveOuterService.LLLLLLIL().getLive();
        if (live != null) {
            final LiveMessageManagerHostWrapperPool liveMessageManagerHostWrapperPool = LIZ;
            Function0<MiniAppLiveMessageManagerHostWrapper> function0 = new Function0<MiniAppLiveMessageManagerHostWrapper>() { // from class: com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHolder$subscribeLiveMessage$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ MiniAppLiveMessageManagerHostWrapper invoke() {
                    IMessageManager iMessageManagerCreateCustomSceneMessageManager = live.createCustomSceneMessageManager(str, j, context, map);
                    IpcBaseCallback<JSONObject> ipcBaseCallback = callback;
                    int i2 = i;
                    Intrinsics.checkNotNull(iMessageManagerCreateCustomSceneMessageManager);
                    return new MiniAppLiveMessageManagerHostWrapper(iMessageManagerCreateCustomSceneMessageManager, ipcBaseCallback, i2);
                }
            };
            liveMessageManagerHostWrapperPool.getClass();
            if (liveMessageManagerHostWrapperPool.LIZ.get(Long.valueOf(j)) == null && (objInvoke = function0.invoke()) != null) {
                LiveMessageManagerHostWrapperPool.Companion companion = LiveMessageManagerHostWrapperPool.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create live message manager: roomId=");
                sb.append(j);
                String msg = StringBuilderCache.release(sb);
                companion.getClass();
                Intrinsics.checkNotNullParameter(msg, "msg");
                liveMessageManagerHostWrapperPool.LIZ.put(Long.valueOf(j), objInvoke);
                if (liveMessageManagerHostWrapperPool.LIZIZ == null) {
                    liveMessageManagerHostWrapperPool.LIZIZ = ThreadPoolHelper.getScheduledExecutor().scheduleAtFixedRate(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.live.LiveMessageManagerHostWrapperPool$startPollingCheck$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LiveMessageManagerHostWrapperPool liveMessageManagerHostWrapperPool2 = liveMessageManagerHostWrapperPool;
                            liveMessageManagerHostWrapperPool2.getClass();
                            LiveMessageManagerHostWrapperPool.LIZJ.getClass();
                            Iterator<Map.Entry<Long, MiniAppLiveMessageManagerHostWrapper>> it = liveMessageManagerHostWrapperPool2.LIZ.entrySet().iterator();
                            while (it.hasNext()) {
                                long jLongValue = it.next().getKey().longValue();
                                if (!C2270161Dmd.LIZIZ(r3.getValue().LIZJ)) {
                                    liveMessageManagerHostWrapperPool2.LIZ(jLongValue);
                                }
                            }
                        }
                    }, 10L, 10L, TimeUnit.SECONDS);
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }
}
