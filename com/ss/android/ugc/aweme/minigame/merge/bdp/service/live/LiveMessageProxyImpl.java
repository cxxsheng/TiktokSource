package com.ss.android.ugc.aweme.minigame.merge.bdp.service.live;

import com.bytedance.android.livesdkapi.minigame.IMessage;
import com.bytedance.android.livesdkapi.minigame.IMessageModule;
import com.bytedance.android.livesdkapi.minigame.MessageClickListener;
import com.bytedance.android.livesdkapi.minigame.OnMessageListener;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.msg.ILiveMessage;
import com.bytedance.minigame.merge.app.minigame.live.api.msg.ILiveMsgClickListener;
import com.bytedance.minigame.merge.app.minigame.live.api.msg.ILiveMsgListener;
import com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveUIUtil;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class LiveMessageProxyImpl implements ILiveMessage, OnMessageListener {
    public final IMessageModule LIZ;
    public ILiveMsgListener LIZIZ;

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.msg.ILiveMessage
    public final void destroy() {
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.msg.ILiveMessage
    public final ILiveMsgClickListener getMessageClickListener() {
        return new ILiveMsgClickListener() { // from class: com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveMessageProxyImpl.getMessageClickListener.1
            @Override // com.bytedance.minigame.merge.app.minigame.live.api.msg.ILiveMsgClickListener
            public final void onMessageClick(JSONObject msg) {
                MessageClickListener messageClickListener;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMessageClick: proxy=");
                sb.append(LiveMessageProxyImpl.this.LIZ);
                sb.append(", listener=");
                IMessageModule iMessageModule = LiveMessageProxyImpl.this.LIZ;
                if (iMessageModule != null) {
                    messageClickListener = iMessageModule.getMessageClickListener();
                } else {
                    messageClickListener = null;
                }
                sb.append(messageClickListener);
                objArr[0] = StringBuilderCache.release(sb);
                AppBrandLogger.i("GLive.host.message", objArr);
                BdpPool.runOnMain(new ALambdaS564S0200000_39(LiveMessageProxyImpl.this, msg, 90));
            }
        };
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.msg.ILiveMessage
    public final void setMessageListener(ILiveMsgListener iLiveMsgListener) {
        this.LIZIZ = iLiveMsgListener;
    }

    public LiveMessageProxyImpl(IMessageModule iMessageModule) {
        this.LIZ = iMessageModule;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMessageProxyImpl init proxy=");
        sb.append(iMessageModule);
        AppBrandLogger.i("GLive.host.message", StringBuilderCache.release(sb));
        if (iMessageModule != null) {
            iMessageModule.setMessageListener(this);
        }
    }

    @Override // com.bytedance.android.livesdkapi.minigame.OnMessageListener
    public final void onMessage(IMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessage: {content=");
        sb.append((Object) msg.getMessageSpannable());
        sb.append(", type=");
        sb.append(msg.getMessageType());
        sb.append(",subType=");
        sb.append(msg.getMessageSubType());
        sb.append(",btn=");
        sb.append(msg.getButtonText());
        sb.append("}, mListener=");
        sb.append(this.LIZIZ);
        AppBrandLogger.i("GLive.host.message", StringBuilderCache.release(sb));
        String html = GLiveUIUtil.INSTANCE.toHtml(msg.getMessageSpannable());
        ILiveMsgListener iLiveMsgListener = this.LIZIZ;
        if (iLiveMsgListener != null) {
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            sandboxJsonObject.put(MiPushMessage.KEY_CONTENT, html);
            sandboxJsonObject.put("type", Integer.valueOf(msg.getMessageType()));
            sandboxJsonObject.put("subtype", Integer.valueOf(msg.getMessageSubType()));
            sandboxJsonObject.put("button", msg.getButtonText());
            iLiveMsgListener.onMessage(sandboxJsonObject.toJson());
        }
    }
}
