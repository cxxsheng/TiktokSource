package com.bytedance.minigame.merge.appbase.service.shortcut.processer;

import com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain;
import com.bytedance.minigame.merge.appbase.service.shortcut.entity.ResultType;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class AbstractProcess {
    public final AbstractProcessChain chain;
    public final AbstractProcess nextProcess;

    public enum Action {
        UPDATE_ONLY,
        CHECK_STATE
    }

    public abstract void onRelease();

    public abstract void proceed(Action action);

    public final AbstractProcessChain getChain() {
        return this.chain;
    }

    public final void next(Action action) {
        AbstractProcess abstractProcess = this.nextProcess;
        if (abstractProcess != null) {
            abstractProcess.proceed(action);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        onProcessChainCompleted$minigame_basic_release(ResultType.PROCESS_FINISH, null);
    }

    public AbstractProcess(AbstractProcessChain chain, AbstractProcess abstractProcess) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.chain = chain;
        this.nextProcess = abstractProcess;
    }

    public final void onProcessChainCompleted$minigame_basic_release(ResultType result, Object obj) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.chain.onCompleted(result, obj);
    }
}
