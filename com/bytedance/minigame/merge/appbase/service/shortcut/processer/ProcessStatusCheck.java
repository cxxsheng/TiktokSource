package com.bytedance.minigame.merge.appbase.service.shortcut.processer;

import android.app.Application;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain;
import com.bytedance.minigame.merge.appbase.service.shortcut.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ProcessStatusCheck extends AbstractProcess {
    public final String sTAG;

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess
    public void onRelease() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess
    public void proceed(AbstractProcess.Action action) {
        AbstractProcess.Action action2 = null;
        if (!CustomShortcutManagerCompat.isRequestPinShortcutSupported(getChain().getContext().getApplicationContext())) {
            AppBrandLogger.d(this.sTAG, "device not support shortcut");
            onProcessChainCompleted$minigame_basic_release(ResultType.DEVICE_UNSUPPORTED, null);
            return;
        }
        CustomShortcutManagerCompat.ShortcutStatus shortcutState = CustomShortcutManagerCompat.getShortcutState(getChain().getContext().getApplicationContext(), getChain().getRequest().getShortcutEntity());
        if (action == AbstractProcess.Action.CHECK_STATE) {
            onProcessChainCompleted$minigame_basic_release(ResultType.PROCESS_FINISH, shortcutState);
            return;
        }
        if (shortcutState.exist) {
            if (!shortcutState.needUpdate) {
                AppBrandLogger.i(this.sTAG, "update shortcut exist");
                ToastUtils toastUtils = ToastUtils.INSTANCE;
                Application applicationContext = getChain().getContext().getApplicationContext();
                String string = getChain().getContext().getApplicationContext().getString(R.string.__res_0x7f115c77);
                Intrinsics.checkNotNullExpressionValue(string, "chain.context.applicatio…minigame_m_added_desktop)");
                toastUtils.showToast(applicationContext, string, 0);
                onProcessChainCompleted$minigame_basic_release(ResultType.SAME_SHORTCUT, null);
                return;
            }
            action2 = AbstractProcess.Action.UPDATE_ONLY;
        }
        next(action2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessStatusCheck(AbstractProcessChain chain, AbstractProcess abstractProcess) {
        super(chain, abstractProcess);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.sTAG = "ProcessCheck";
    }
}
