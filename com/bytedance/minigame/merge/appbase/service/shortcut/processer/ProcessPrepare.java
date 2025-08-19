package com.bytedance.minigame.merge.appbase.service.shortcut.processer;

import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain;
import com.bytedance.minigame.merge.appbase.service.shortcut.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.minigame.merge.appbase.util.RomUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ProcessPrepare extends AbstractProcess {
    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess
    public void onRelease() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess
    public void proceed(AbstractProcess.Action action) {
        if (!((ShortcutService) getChain().getContext().getService(ShortcutService.class)).isSupported()) {
            onProcessChainCompleted$minigame_basic_release(ResultType.FEATURE_UNSUPPORTED, null);
        } else {
            getChain().setMRomInfo(RomUtil.getRomEntity());
            next(action);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessPrepare(AbstractProcessChain chain, AbstractProcess abstractProcess) {
        super(chain, abstractProcess);
        Intrinsics.checkNotNullParameter(chain, "chain");
    }
}
