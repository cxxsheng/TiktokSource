package com.ss.android.ugc.aweme.miniapp.live;

import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MiniAppLiveMessageManagerHostWrapper {
    public static final Companion LJ = new Companion(0);
    public final IMessageManager LIZ;
    public final IpcBaseCallback<JSONObject> LIZIZ;
    public final int LIZJ;
    public final Map<Integer, OnMessageListener> LIZLLL;

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public MiniAppLiveMessageManagerHostWrapper(IMessageManager messageManager, IpcBaseCallback<JSONObject> callBack, int i) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = messageManager;
        this.LIZIZ = callBack;
        this.LIZJ = i;
        this.LIZLLL = new LinkedHashMap();
        ExtensionsKt.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHostWrapper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppLiveMessageManagerHostWrapper.this.LIZ.startMessage();
            }
        });
        Companion companion = LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Host start live message manager: targetPid=");
        sb.append(i);
        String msg = StringBuilderCache.release(sb);
        companion.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
