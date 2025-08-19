package com.ss.android.ugc.aweme.virgo.tasker.tasks;

import X.C20300514Oq;
import X.C2336741GSf;
import X.C2336761GSh;
import X.InterfaceC2336721GSd;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.poi.virgo.TaskStatus;
import com.ss.android.ugc.aweme.poi.virgo.TaskStatusAction;
import com.ss.android.ugc.aweme.poi.virgo.model.Scheduled;
import com.ss.android.ugc.aweme.virgo.tasker.utils.TaskerTrackManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public abstract class AbsSimpleTask implements InterfaceC2336721GSd {
    public final MutableLiveData<TaskStatus> LIZ = new MutableLiveData<>(TaskStatus.READY);
    public Map<String, Object> LIZIZ = new LinkedHashMap();

    @Override // X.InterfaceC2336721GSd
    public long LIZ() {
        return 0L;
    }

    @Override // X.InterfaceC2336721GSd
    public long LIZJ() {
        return 0L;
    }

    @Override // X.InterfaceC2336721GSd
    public Map<String, Object> extra() {
        return null;
    }

    @Override // X.InterfaceC2336721GSd
    public int priority() {
        return 0;
    }

    @Override // X.InterfaceC2336721GSd
    public boolean sticky() {
        return true;
    }

    @Override // X.InterfaceC2336721GSd
    public C20300514Oq LIZIZ() {
        return C2336741GSf.LIZ;
    }

    @Override // X.InterfaceC2336721GSd
    public C20300514Oq LIZLLL() {
        return C2336741GSf.LIZIZ;
    }

    @Override // X.InterfaceC2336721GSd
    public C20300514Oq LJFF() {
        return C2336741GSf.LIZIZ;
    }

    @Override // X.InterfaceC513320Jxv
    public final Map<String, Object> LJII() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2336721GSd
    public Scheduled LJIIIIZZ() {
        return Scheduled.SYNC_MAIN;
    }

    @Override // X.InterfaceC513320Jxv
    public final MutableLiveData status() {
        return this.LIZ;
    }

    @Override // X.InterfaceC513320Jxv
    public void LJ(TaskStatusAction action, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(action, "action");
        switch (C2336761GSh.LIZ[action.ordinal()]) {
            case 1:
                LJIIIZ(action, map, new ALambdaS882S0100000_51(this, 364));
                return;
            case 2:
                LJIIIZ(action, map, new ALambdaS882S0100000_51(this, 365));
                return;
            case 3:
                LJIIIZ(action, map, new ALambdaS882S0100000_51(this, 366));
                return;
            case 4:
                LJIIIZ(action, map, new ALambdaS882S0100000_51(this, 367));
                return;
            case 5:
                LJIIIZ(action, map, new ALambdaS882S0100000_51(this, 368));
                return;
            case 6:
                LJIIIZ(action, map, new ALambdaS882S0100000_51(this, 369));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void LJIIIZ(TaskStatusAction taskStatusAction, final Map<String, Object> map, final Function0<Unit> function0) {
        if (this.LIZ.getValue() != TaskStatus.DISCARDED) {
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0lDO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ = map;
                    function0.invoke();
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post ");
        sb.append(taskStatusAction);
        sb.append(" but task has been discarded");
        TaskerTrackManager.LIZ("tasker_module", StringBuilderCache.release(sb), null);
    }
}
