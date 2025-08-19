package com.bytedance.minigame.merge.appbase.service.shortcut.chain;

import android.os.Looper;
import android.os.Message;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain;
import com.bytedance.minigame.merge.appbase.service.shortcut.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.ProcessPrepare;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.ProcessStatusCheck;
import com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ProcessChainCheckStatus extends AbstractProcessChain {
    public final int sMessageStart;
    public final String sTAG;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.PROCESS_FINISH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.cha5.ProcessChainCheckStatus$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void proceedInternal() {
        try {
            AbstractProcess processStatusCheck = new ProcessStatusCheck(this, null);
            AbstractProcess processPrepare = new ProcessPrepare(this, processStatusCheck);
            getMProcessList$minigame_basic_release().add(processPrepare);
            getMProcessList$minigame_basic_release().add(processStatusCheck);
            processPrepare.proceed(AbstractProcess.Action.CHECK_STATE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.cha5.pro90", "pro26int1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e(this.sTAG, e);
            onCompleted(ResultType.NATIVE_EXCEPTION, e);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain
    public void onRelease() {
        Iterator<T> it = getMProcessList$minigame_basic_release().iterator();
        while (it.hasNext()) {
            ((AbstractProcess) it.next()).onRelease();
        }
        getMProcessList$minigame_basic_release().clear();
        releaseHandler();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain
    public boolean handleMessage(Message m2) {
        Intrinsics.checkNotNullParameter(m2, "m");
        if (m2.what == this.sMessageStart) {
            proceedInternal();
            return false;
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain
    public void proceed(AbstractProcessChain.Callback callback) {
        super.proceed(callback);
        sendMessage(this.sMessageStart, 0L);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain
    public void onCompleted(ResultType res, Object obj) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (WhenMappings.$EnumSwitchMapping$0[res.ordinal()] == 1) {
            try {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat.ShortcutStatus");
                CustomShortcutManagerCompat.ShortcutStatus shortcutStatus = (CustomShortcutManagerCompat.ShortcutStatus) obj;
                callbackSuccess(new ShortcutResultCallback.ShortcutInfo(shortcutStatus.exist, shortcutStatus.needUpdate));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.cha5.pro90", "ocom21", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e(this.sTAG, e);
                callbackFail(ResultType.NATIVE_EXCEPTION);
                return;
            }
        }
        callbackFail(res);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessChainCheckStatus(BdpAppContext context, ShortcutRequest request, Looper looper) {
        super(context, request, looper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.sTAG = "ProcessChainCheckStatus";
        this.sMessageStart = 1000;
    }
}
