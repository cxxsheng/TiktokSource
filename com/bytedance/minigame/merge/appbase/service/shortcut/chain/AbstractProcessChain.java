package com.bytedance.minigame.merge.appbase.service.shortcut.chain;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.minigame.merge.appbase.service.shortcut.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.minigame.merge.appbase.util.RomUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class AbstractProcessChain {
    public final BdpAppContext context;
    public final BdpHandler handler;
    public final String id;
    public Callback mCallback;
    public final List<AbstractProcess> mProcessList;
    public RomUtil.RomEntity mRomInfo;
    public final ShortcutRequest request;
    public final String sTAG;

    public static abstract class Callback {
        public abstract void onFail(ResultType resultType);

        public void onShowDialog() {
        }

        public abstract void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo);
    }

    public abstract boolean handleMessage(Message message);

    public abstract void onCompleted(ResultType resultType, Object obj);

    public abstract void onRelease();

    public final BdpAppContext getContext() {
        return this.context;
    }

    public final BdpHandler getHandler$minigame_basic_release() {
        return this.handler;
    }

    public final String getId() {
        return this.id;
    }

    public final Callback getMCallback$minigame_basic_release() {
        return this.mCallback;
    }

    public final List<AbstractProcess> getMProcessList$minigame_basic_release() {
        return this.mProcessList;
    }

    public final RomUtil.RomEntity getMRomInfo() {
        return this.mRomInfo;
    }

    public final ShortcutRequest getRequest() {
        return this.request;
    }

    public final void callbackShowDialogOnUIThread() {
        BdpPool.runOnMain(new ALambdaS841S0100000_10(this, 104));
    }

    public final void releaseHandler() {
        try {
            QmiHandler.removeCallbacksAndMessages2(this.handler, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.cha5.abs99", "relhan", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e(this.sTAG, e);
            BdpLogger.logOrThrow(this.sTAG, "release with exception:", e);
        }
    }

    public void proceed(Callback callback) {
        this.mCallback = callback;
    }

    public final void setMCallback$minigame_basic_release(Callback callback) {
        this.mCallback = callback;
    }

    public final void setMRomInfo(RomUtil.RomEntity romEntity) {
        this.mRomInfo = romEntity;
    }

    public final void removeMessage(int i) {
        QmiHandler.removeMessages2(this.handler, i);
    }

    public final void callbackSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onSuccess(shortcutInfo);
        }
        onRelease();
    }

    public final void callbackFail(ResultType res) {
        Intrinsics.checkNotNullParameter(res, "res");
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onFail(res);
        }
        onRelease();
    }

    public final void sendMessage(int i, long j) {
        BdpHandler bdpHandler = this.handler;
        bdpHandler.sendMessageDelayed(Message.obtain(bdpHandler, i), j);
    }

    public AbstractProcessChain(BdpAppContext context, ShortcutRequest request, Looper looper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.context = context;
        this.request = request;
        this.sTAG = "AbstractProcessChain";
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.id = string;
        BdpHandler bdpHandler = new BdpHandler(looper, new Handler.Callback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain$handler$1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return com_bytedance_minigame_merge_appbase_service_shortcut_chain_AbstractProcessChain$handler$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final boolean com_bytedance_minigame_merge_appbase_service_shortcut_chain_AbstractProcessChain$handler$1_fork_by_async_handleMessage(Message it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return this.this$0.handleMessage(it);
            }
        });
        QmiHandler.setName2(bdpHandler, "AbstractProcessChain_<init>_handler");
        this.handler = bdpHandler;
        this.mProcessList = new ArrayList();
    }
}
