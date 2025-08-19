package com.ss.android.ugc.aweme.editSticker.text.effect;

import X.C1FSV;
import X.C744200T1b;
import X.InterfaceC744210T1c;
import com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler;
import com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EffectDownloadMgr<T extends C744200T1b> implements InterfaceC744210T1c<T> {
    public final Lazy LIZ;

    public EffectDownloadMgr() {
        this(null);
    }

    public final PrioritySerialTaskScheduler<T, Void> LIZJ() {
        return (PrioritySerialTaskScheduler) this.LIZ.getValue();
    }

    public EffectDownloadMgr(Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50((Function2) function2, 204));
    }

    @Override // X.InterfaceC744210T1c
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int LIZ(T bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        if (bean.LIZIZ() || bean.LIZ()) {
            return 4;
        }
        if (!LIZJ().LJFF(bean) && !LIZJ().LJ(bean)) {
            bean.LIZIZ = EffectExtKt.LIZIZ(bean.LIZ);
            if (bean.LIZ()) {
                return 4;
            }
            return 2;
        }
        return 8;
    }

    public final void LIZLLL(List<? extends T> beans) {
        Intrinsics.checkNotNullParameter(beans, "beans");
        if (!beans.isEmpty()) {
            PrioritySerialTaskScheduler<T, Void> prioritySerialTaskSchedulerLIZJ = LIZJ();
            prioritySerialTaskSchedulerLIZJ.getClass();
            for (Object obj : beans) {
                if (obj != null) {
                    prioritySerialTaskSchedulerLIZJ.LJIILIIL.add(obj);
                }
            }
        }
    }

    public final void LJ(T bean, C1FSV<T, Void> c1fsv) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        LIZJ().LJIIJJI(bean, c1fsv);
    }
}
