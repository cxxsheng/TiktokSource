package com.ss.android.ugc.aweme.tools.infini.core.transfer;

import X.C1G59;
import X.C730690See;
import X.InterfaceC730680Sed;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferScene;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class OperationTransferChain {
    public final OperationTransferScene LIZ;
    public final ObjectContainer LIZIZ;
    public final CopyOnWriteArrayList<OperationTransferNode> LIZJ;
    public final CopyOnWriteArraySet<InterfaceC730680Sed> LIZLLL;
    public boolean LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(hashCode());
        sb.append(")OperationTransferChain");
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(OperationTransferNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Iterator<InterfaceC730680Sed> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                it.next().LIZJ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.tra.OperationTransferChain", "fireOnAfterNodeRunnableCallback$tools_creative_editkit_common_release", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C730690See.LIZIZ, Log.getStackTraceString(e));
            }
        }
    }

    public final void LIZJ(OperationTransferNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Iterator<InterfaceC730680Sed> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                it.next().LIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.tra.OperationTransferChain", "fireOnBeforeNodeRunnableCallback$tools_creative_editkit_common_release", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C730690See.LIZIZ, Log.getStackTraceString(e));
            }
        }
    }

    public final void LIZLLL(InterfaceC730680Sed listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C730690See c730690See = C730690See.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(".registerListener(");
        sb.append(listener.LIZLLL());
        sb.append(')');
        C1G59.LJIILIIL(c730690See, StringBuilderCache.release(sb));
        this.LIZLLL.add(listener);
    }

    public OperationTransferChain(OperationTransferScene.HDPhotoScene scene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = scene;
        this.LIZIZ = diContainer;
        this.LIZJ = new CopyOnWriteArrayList<>();
        this.LIZLLL = new CopyOnWriteArraySet<>();
    }

    public static void LIZ(OperationTransferChain operationTransferChain, OperationTransferNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        C730690See c730690See = C730690See.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(operationTransferChain);
        sb.append(".add(");
        sb.append(node);
        sb.append(", ");
        sb.append((Object) null);
        sb.append(')');
        C1G59.LIZJ(c730690See, StringBuilderCache.release(sb));
        if (!operationTransferChain.LJ) {
            if (!operationTransferChain.LIZJ.contains(node)) {
                operationTransferChain.LIZJ.add(node);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(node);
            sb2.append(" is ready contain");
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        throw new IllegalStateException("OperationTransferChain.build 已执行, 节点状态锁定");
    }
}
