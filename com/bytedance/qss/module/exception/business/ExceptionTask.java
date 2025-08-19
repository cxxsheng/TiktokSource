package com.bytedance.qss.module.exception.business;

import X.AbstractC2337221GUb;
import X.C827900WSz;
import com.bytedance.qss.logger.LLog;
import kotlin.Unit;

/* loaded from: classes48.dex */
public final class ExceptionTask extends AbstractC2337221GUb {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    @Override // X.InterfaceC856680XcN
    public final Unit run() {
        LLog.LIZ("ExceptionTask", "ExceptionTask load success", new Object[0]);
        return Unit.INSTANCE;
    }

    public ExceptionTask(C827900WSz c827900WSz) {
        super(c827900WSz);
    }
}
