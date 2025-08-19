package com.ss.android.ugc.aweme.tools.infini.core.mode;

import X.C1G59;
import X.C730630SeY;
import X.C730650Sea;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class ModeChangeNode {
    public final ModeChangeChain LIZ;
    public final Lazy LIZIZ;
    public ModeChangeNode LIZJ;

    public abstract ExecuteType LIZJ();

    public abstract NodeType LIZLLL();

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
    /* loaded from: classes2.dex */
    public static final class NodeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NodeType[] $VALUES;
        public static final NodeType COMPONENT;
        public static final NodeType EDITOR;
        public static final NodeType MODEL;

        public static EnumEntries<NodeType> getEntries() {
            return $ENTRIES;
        }

        public static NodeType[] values() {
            return (NodeType[]) $VALUES.clone();
        }

        static {
            NodeType nodeType = new NodeType("MODEL", 0);
            MODEL = nodeType;
            NodeType nodeType2 = new NodeType("EDITOR", 1);
            EDITOR = nodeType2;
            NodeType nodeType3 = new NodeType("COMPONENT", 2);
            COMPONENT = nodeType3;
            NodeType[] nodeTypeArr = {nodeType, nodeType2, nodeType3};
            $VALUES = nodeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(nodeTypeArr);
        }

        public static NodeType valueOf(String str) {
            return (NodeType) Enum.valueOf(NodeType.class, str);
        }

        public NodeType(String str, int i) {
        }
    }

    public String LIZ() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(LIZLLL());
        sb.append(", ");
        sb.append(hashCode());
        sb.append(')');
        sb.append(LIZ());
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ() {
        C1G59.LJIILIIL(C730630SeY.LIZIZ, this.LIZ + '.' + this + ".innerRunnable | start");
        ExecuteType executeTypeLIZJ = ExecuteType.CONTINUE;
        try {
            this.LIZ.LIZJ(this);
            executeTypeLIZJ = LIZJ();
            this.LIZ.LIZIZ(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.mode.ModeChangeNode", "innerRunnable$tools_creative_editkit_common_release", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJI(C730630SeY.LIZIZ, this.LIZ + '.' + this + ".innerRunnable | " + Log.getStackTraceString(th));
        }
        C1G59.LJIILIIL(C730630SeY.LIZIZ, this.LIZ + '.' + this + ".innerRunnable | end | executeType=" + executeTypeLIZJ);
        int i = C730650Sea.LIZ[executeTypeLIZJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            ModeChangeNode modeChangeNode = this.LIZJ;
            if (modeChangeNode != null) {
                modeChangeNode.LIZIZ();
            }
        }
    }

    public ModeChangeNode(ModeChangeChain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZ = chain;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 517));
    }
}
