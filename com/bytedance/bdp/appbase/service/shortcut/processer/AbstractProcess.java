package com.bytedance.bdp.appbase.service.shortcut.processer;

import X.C0HFQ;
import com.bytedance.bdp.appbase.service.shortcut.entity.ResultType;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class AbstractProcess {
    public final C0HFQ LIZ;
    public final AbstractProcess LIZIZ;

    public enum Action {
        UPDATE_ONLY,
        CHECK_STATE
    }

    public abstract void LIZJ();

    public abstract void LIZLLL(Action action);

    public final void LIZ(Action action) {
        AbstractProcess abstractProcess = this.LIZIZ;
        if (abstractProcess != null) {
            abstractProcess.LIZLLL(action);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        LIZIZ(ResultType.PROCESS_FINISH, null);
    }

    public AbstractProcess(C0HFQ chain, AbstractProcess abstractProcess) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZ = chain;
        this.LIZIZ = abstractProcess;
    }

    public final void LIZIZ(ResultType result, Object obj) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.LIZIZ(result, obj);
    }
}
