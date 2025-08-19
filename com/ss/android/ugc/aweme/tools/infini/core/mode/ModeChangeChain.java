package com.ss.android.ugc.aweme.tools.infini.core.mode;

import X.C1G59;
import X.C730630SeY;
import X.InterfaceC730640SeZ;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ModeChangeChain {
    public final ModeChangeScene LIZ;
    public final ObjectContainer LIZIZ;
    public final CopyOnWriteArrayList<ModeChangeNode> LIZJ;
    public final CopyOnWriteArraySet<InterfaceC730640SeZ> LIZLLL;
    public boolean LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(hashCode());
        sb.append(")ModeChangeChain");
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(ModeChangeNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Iterator<InterfaceC730640SeZ> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                it.next().LIZJ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.mode.ModeChangeChain", "fireOnAfterNodeRunnableCallback$tools_creative_editkit_common_release", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C730630SeY.LIZIZ, Log.getStackTraceString(e));
            }
        }
    }

    public final void LIZJ(ModeChangeNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Iterator<InterfaceC730640SeZ> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                it.next().LIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.mode.ModeChangeChain", "fireOnBeforeNodeRunnableCallback$tools_creative_editkit_common_release", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C730630SeY.LIZIZ, Log.getStackTraceString(e));
            }
        }
    }

    public final void LIZLLL(InterfaceC730640SeZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C730630SeY c730630SeY = C730630SeY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(".registerListener(");
        sb.append(listener.LIZLLL());
        sb.append(')');
        C1G59.LJIILIIL(c730630SeY, StringBuilderCache.release(sb));
        this.LIZLLL.add(listener);
    }

    public ModeChangeChain(ModeChangeScene scene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = scene;
        this.LIZIZ = diContainer;
        this.LIZJ = new CopyOnWriteArrayList<>();
        this.LIZLLL = new CopyOnWriteArraySet<>();
    }

    public static void LIZ(ModeChangeChain modeChangeChain, ModeChangeNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        C730630SeY c730630SeY = C730630SeY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(modeChangeChain);
        sb.append(".add(");
        sb.append(node);
        sb.append(", ");
        sb.append((Object) null);
        sb.append(')');
        C1G59.LIZJ(c730630SeY, StringBuilderCache.release(sb));
        if (!modeChangeChain.LJ) {
            if (!modeChangeChain.LIZJ.contains(node)) {
                modeChangeChain.LIZJ.add(node);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(node);
            sb2.append(" is ready contain");
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        throw new IllegalStateException("ModeChangeChain.build 已执行, 节点状态锁定");
    }
}
