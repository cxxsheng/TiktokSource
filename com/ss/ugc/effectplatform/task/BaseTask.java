package com.ss.ugc.effectplatform.task;

import X.C1020003s3;
import X.InterfaceC2316841Ffj;
import X.InterfaceC2316891Ffo;
import bytekn.foundation.task.TaskStrategyType;
import bytekn.foundation.utils.Transmitter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.effectplatform.listener.CallbackManager;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes47.dex */
public abstract class BaseTask implements InterfaceC2316841Ffj {
    public final String LIZ;
    public final CallbackManager LIZIZ;
    public boolean LIZLLL;
    public long LJ;
    public long LJFF;
    public boolean LJI;
    public String LIZJ = "";
    public TaskStrategyType LJII = TaskStrategyType.IO;
    public final String LJIIIIZZ = "";

    @Override // X.InterfaceC2316841Ffj
    public void LIZIZ(long j) {
    }

    public boolean LIZJ() {
        return false;
    }

    public abstract void LIZLLL();

    public abstract void LJFF();

    public void LJI() {
    }

    public void LJII() {
    }

    public String LJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC2316841Ffj
    public long getLevel() {
        return this.LJ;
    }

    @Override // X.InterfaceC2316841Ffj
    public long getModifyTime() {
        return this.LJFF;
    }

    @Override // X.InterfaceC2316841Ffj
    public TaskStrategyType getTaskType() {
        return this.LJII;
    }

    @Override // X.InterfaceC2316841Ffj
    public final String getId() {
        String str = this.LIZ;
        if (str == null) {
            return "0";
        }
        return str;
    }

    @Override // X.InterfaceC2316841Ffj
    public void cancel() {
        this.LIZLLL = true;
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 464));
    }

    @Override // X.InterfaceC2316841Ffj
    public void pause() {
        this.LIZLLL = true;
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 465));
    }

    @Override // X.InterfaceC2316841Ffj
    public final String getTag() {
        if (C1020003s3.LIZIZ(this.LIZJ)) {
            return String.valueOf(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
        }
        return this.LIZJ;
    }

    @Override // X.InterfaceC2316841Ffj
    public final void run() {
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ;
        this.LJI = true;
        String str = this.LIZ;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ2 = null;
        if (str != null) {
            CallbackManager callbackManager = this.LIZIZ;
            if (callbackManager == null) {
                iEffectPlatformBaseListenerLIZ = null;
            } else {
                iEffectPlatformBaseListenerLIZ = callbackManager.LIZ(str);
            }
            if (iEffectPlatformBaseListenerLIZ instanceof InterfaceC2316891Ffo) {
                ((InterfaceC2316891Ffo) iEffectPlatformBaseListenerLIZ).onStart();
            }
        }
        if (this.LIZLLL) {
            return;
        }
        LIZLLL();
        String str2 = this.LIZ;
        if (str2 != null) {
            CallbackManager callbackManager2 = this.LIZIZ;
            if (callbackManager2 != null) {
                iEffectPlatformBaseListenerLIZ2 = callbackManager2.LIZ(str2);
            }
            if (iEffectPlatformBaseListenerLIZ2 instanceof InterfaceC2316891Ffo) {
                ((InterfaceC2316891Ffo) iEffectPlatformBaseListenerLIZ2).onFinally();
            }
        }
        this.LJI = false;
    }

    @Override // X.InterfaceC2316841Ffj
    public void setLevel(long j) {
        this.LJ = j;
    }

    @Override // X.InterfaceC2316841Ffj
    public void setModifyTime(long j) {
        this.LJFF = j;
    }

    @Override // X.InterfaceC2316841Ffj
    public void LIZ(TaskStrategyType taskStrategyType) {
        Intrinsics.checkNotNullParameter(taskStrategyType, "<set-?>");
        this.LJII = taskStrategyType;
    }

    public final void LJIIIIZZ(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Transmitter.LIZ(new Runnable() { // from class: X.0Jbl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                block.invoke();
            }
        });
    }

    public BaseTask(String str, CallbackManager callbackManager) {
        this.LIZ = str;
        this.LIZIZ = callbackManager;
    }
}
