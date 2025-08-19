package com.ss.android.ugc.aweme.tools.infini.core.transfer;

import X.C1G59;
import X.C680150QfK;
import X.C680170QfM;
import X.C730690See;
import X.C730700Sef;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public abstract class OperationTransferNode {
    public static final /* synthetic */ KProperty<Object>[] LJ;
    public final OperationTransferChain LIZ;
    public final Lazy LIZIZ;
    public final C680150QfK LIZJ;
    public OperationTransferNode LIZLLL;

    public abstract NodeType LJ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExecuteType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExecuteType[] $VALUES;
        public static final ExecuteType AWAIT;
        public static final ExecuteType CONTINUE;

        public static EnumEntries<ExecuteType> getEntries() {
            return $ENTRIES;
        }

        public static ExecuteType[] values() {
            return (ExecuteType[]) $VALUES.clone();
        }

        static {
            ExecuteType executeType = new ExecuteType("CONTINUE", 0);
            CONTINUE = executeType;
            ExecuteType executeType2 = new ExecuteType("AWAIT", 1);
            AWAIT = executeType2;
            ExecuteType[] executeTypeArr = {executeType, executeType2};
            $VALUES = executeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(executeTypeArr);
        }

        public static ExecuteType valueOf(String str) {
            return (ExecuteType) Enum.valueOf(ExecuteType.class, str);
        }

        public ExecuteType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NodeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NodeType[] $VALUES;
        public static final NodeType CLIP;
        public static final NodeType PACK;

        public static EnumEntries<NodeType> getEntries() {
            return $ENTRIES;
        }

        public static NodeType[] values() {
            return (NodeType[]) $VALUES.clone();
        }

        static {
            NodeType nodeType = new NodeType("PACK", 0);
            PACK = nodeType;
            NodeType nodeType2 = new NodeType("CLIP", 1);
            CLIP = nodeType2;
            NodeType[] nodeTypeArr = {nodeType, nodeType2};
            $VALUES = nodeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(nodeTypeArr);
        }

        public static NodeType valueOf(String str) {
            return (NodeType) Enum.valueOf(NodeType.class, str);
        }

        public NodeType(String str, int i) {
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OperationTransferNode.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl);
        LJ = new KProperty[]{propertyReference1Impl};
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(LJ());
        sb.append(", ");
        sb.append(hashCode());
        sb.append(')');
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        sb.append((String) value);
        return StringBuilderCache.release(sb);
    }

    public ExecuteType LIZJ(String oldClipId) {
        Intrinsics.checkNotNullParameter(oldClipId, "oldClipId");
        return ExecuteType.CONTINUE;
    }

    public ExecuteType LJFF(String newClipId) {
        Intrinsics.checkNotNullParameter(newClipId, "newClipId");
        return ExecuteType.CONTINUE;
    }

    public OperationTransferNode(OperationTransferChain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZ = chain;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 520));
        this.LIZJ = C680170QfM.LIZ(chain.LIZIZ, InterfaceC756950Tfu.class);
    }

    public final InterfaceC732090Sgu LIZLLL(String str) {
        if (str == null) {
            return null;
        }
        Iterator<InterfaceC741680SwN> it = ((InterfaceC756950Tfu) this.LIZJ.getValue(this, LJ[0])).LJJIJLIJ().iterator();
        while (it.hasNext()) {
            for (InterfaceC732090Sgu interfaceC732090Sgu : it.next().getEditor().LJIIJ().LLJ()) {
                if (Intrinsics.areEqual(interfaceC732090Sgu.LJJIJIIJI(), str)) {
                    return interfaceC732090Sgu;
                }
            }
        }
        return null;
    }

    public final void LIZ(String str, String oldPackId) {
        C1G59.LJIILIIL(C730690See.LIZIZ, this.LIZ + '.' + this + ".innerRead(" + str + ", " + oldPackId + ") | start");
        ExecuteType executeTypeLIZJ = ExecuteType.CONTINUE;
        try {
            this.LIZ.LIZJ(this);
            if (LJ() == NodeType.CLIP && str != null && !StringsKt__StringsKt.isBlank(str)) {
                executeTypeLIZJ = LIZJ(str);
            } else if (LJ() == NodeType.PACK && oldPackId != null && !StringsKt__StringsKt.isBlank(oldPackId)) {
                Intrinsics.checkNotNullParameter(oldPackId, "oldPackId");
            }
            this.LIZ.LIZIZ(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.tra.OperationTransferNode", "innerRead$tools_creative_editkit_common_release", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJI(C730690See.LIZIZ, this.LIZ + '.' + this + ".innerRead(" + str + ", " + oldPackId + ") | " + Log.getStackTraceString(th));
        }
        C1G59.LJIILIIL(C730690See.LIZIZ, this.LIZ + '.' + this + ".innerRead(" + str + ", " + oldPackId + ") | end | executeType=" + executeTypeLIZJ);
        int i = C730700Sef.LIZ[executeTypeLIZJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            OperationTransferNode operationTransferNode = this.LIZLLL;
            if (operationTransferNode != null) {
                operationTransferNode.LIZ(str, oldPackId);
            }
        }
    }

    public final void LIZIZ(String str, String newPackId) {
        C1G59.LJIILIIL(C730690See.LIZIZ, this.LIZ + '.' + this + ".innerWrite(" + str + ", " + newPackId + ") | start");
        ExecuteType executeTypeLJFF = ExecuteType.CONTINUE;
        try {
            this.LIZ.LIZJ(this);
            if (LJ() == NodeType.CLIP && str != null && !StringsKt__StringsKt.isBlank(str)) {
                executeTypeLJFF = LJFF(str);
            } else if (LJ() == NodeType.PACK && newPackId != null && !StringsKt__StringsKt.isBlank(newPackId)) {
                Intrinsics.checkNotNullParameter(newPackId, "newPackId");
            }
            this.LIZ.LIZIZ(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.tra.OperationTransferNode", "innerWrite$tools_creative_editkit_common_release", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJI(C730690See.LIZIZ, this.LIZ + '.' + this + ".innerWrite(" + str + ", " + newPackId + ") | " + Log.getStackTraceString(th));
        }
        C1G59.LJIILIIL(C730690See.LIZIZ, this.LIZ + '.' + this + ".innerWrite(" + str + ", " + newPackId + ") | end | executeType=" + executeTypeLJFF);
        int i = C730700Sef.LIZ[executeTypeLJFF.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            OperationTransferNode operationTransferNode = this.LIZLLL;
            if (operationTransferNode != null) {
                operationTransferNode.LIZIZ(str, newPackId);
            }
        }
    }
}
