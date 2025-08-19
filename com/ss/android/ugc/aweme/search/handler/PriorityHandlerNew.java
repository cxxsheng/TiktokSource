package com.ss.android.ugc.aweme.search.handler;

import X.RunnableC1196860h8r;
import android.os.Looper;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.ChunkStreamPriorityHandlerFlushDoubleCheckExp;
import com.ss.android.ugc.aweme.search.handler.PriorityHandlerNew;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PriorityHandlerNew extends TransmitHandler {
    public static final /* synthetic */ int x = 0;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final List<Runnable> f12134t;
    public final List<Runnable> u;
    public final RunnableC1196860h8r v;
    public final int w;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class EmergencyLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EmergencyLevel[] $VALUES;
        public static final EmergencyLevel FAST;
        public static final EmergencyLevel NORMAL;
        public static final EmergencyLevel SLOW;

        public static EnumEntries<EmergencyLevel> getEntries() {
            return $ENTRIES;
        }

        public static EmergencyLevel[] values() {
            return (EmergencyLevel[]) $VALUES.clone();
        }

        static {
            EmergencyLevel emergencyLevel = new EmergencyLevel("FAST", 0);
            FAST = emergencyLevel;
            EmergencyLevel emergencyLevel2 = new EmergencyLevel("NORMAL", 1);
            NORMAL = emergencyLevel2;
            EmergencyLevel emergencyLevel3 = new EmergencyLevel("SLOW", 2);
            SLOW = emergencyLevel3;
            EmergencyLevel[] emergencyLevelArr = {emergencyLevel, emergencyLevel2, emergencyLevel3};
            $VALUES = emergencyLevelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(emergencyLevelArr);
        }

        public static EmergencyLevel valueOf(String str) {
            return (EmergencyLevel) Enum.valueOf(EmergencyLevel.class, str);
        }

        public EmergencyLevel(String str, int i) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0h8r, java.lang.Object] */
    public PriorityHandlerNew(Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.r = true;
        this.s = true;
        this.f12134t = new ArrayList();
        this.u = new ArrayList();
        ?? r0 = new Runnable() { // from class: X.0h8r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<Runnable> list = null;
                if (!((Boolean) ChunkStreamPriorityHandlerFlushDoubleCheckExp.LIZ.getValue()).booleanValue()) {
                    PriorityHandlerNew priorityHandlerNew = this.a;
                    synchronized (priorityHandlerNew) {
                        if (!((ArrayList) priorityHandlerNew.f12134t).isEmpty()) {
                            list = CollectionsKt___CollectionsKt.toList(priorityHandlerNew.f12134t);
                            ((ArrayList) priorityHandlerNew.f12134t).clear();
                        }
                    }
                    if (list != null) {
                        for (Runnable runnable : list) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("prune fast task ");
                            sb.append(System.identityHashCode(runnable));
                            CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb));
                            runnable.run();
                        }
                        return;
                    }
                    return;
                }
                while (!((ArrayList) this.a.f12134t).isEmpty()) {
                    PriorityHandlerNew priorityHandlerNew2 = this.a;
                    synchronized (priorityHandlerNew2) {
                        if (!((ArrayList) priorityHandlerNew2.f12134t).isEmpty()) {
                            list = CollectionsKt___CollectionsKt.toList(priorityHandlerNew2.f12134t);
                            ((ArrayList) priorityHandlerNew2.f12134t).clear();
                        }
                    }
                    if (list != null) {
                        for (Runnable runnable2 : list) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("prune fast task ");
                            sb2.append(System.identityHashCode(runnable2));
                            CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb2));
                            runnable2.run();
                        }
                    }
                }
            }
        };
        this.v = r0;
        this.w = System.identityHashCode(r0);
    }

    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public final void dispatchMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatching message: ");
            sb.append(System.identityHashCode(msg.getCallback()));
            CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb));
            super.dispatchMessage(msg);
        } finally {
            StackCarrier.restore();
        }
    }
}
