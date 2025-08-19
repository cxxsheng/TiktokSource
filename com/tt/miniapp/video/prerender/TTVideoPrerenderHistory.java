package com.tt.miniapp.video.prerender;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TTVideoPrerenderHistory {
    public static final TTVideoPrerenderHistory INSTANCE = new TTVideoPrerenderHistory();
    public static final Set<String> stoppedRecordUniqueIdSet = Collections.synchronizedSet(new HashSet());
    public static final ConcurrentHashMap<String, Vector<History>> historyMap = new ConcurrentHashMap<>();

    public static final class History {
        public final long createTimeStamp;
        public final String prerenderId;
        public final String src;
        public State state;

        private Object[] getObjects() {
            return new Object[]{this.prerenderId, this.src, Long.valueOf(this.createTimeStamp), this.state};
        }

        public final History copy(String prerenderId, String src, long j, State state) {
            Intrinsics.checkNotNullParameter(prerenderId, "prerenderId");
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(state, "state");
            return new History(prerenderId, src, j, state);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof History) {
                return CheckNpe.checkEqual(((History) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("TTVideoPrerenderHistory$History:%s,%s,%s,%s", getObjects());
        }

        public final long getCreateTimeStamp() {
            return this.createTimeStamp;
        }

        public final String getPrerenderId() {
            return this.prerenderId;
        }

        public final String getSrc() {
            return this.src;
        }

        public final State getState() {
            return this.state;
        }

        public final void setState(State state) {
            Intrinsics.checkNotNullParameter(state, "<set-?>");
            this.state = state;
        }

        public History(String prerenderId, String src, long j, State state) {
            Intrinsics.checkNotNullParameter(prerenderId, "prerenderId");
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(state, "state");
            this.prerenderId = prerenderId;
            this.src = src;
            this.createTimeStamp = j;
            this.state = state;
        }
    }

    public final synchronized void stop(String str) {
        if (str == null) {
            return;
        }
        stoppedRecordUniqueIdSet.add(str);
    }

    public final synchronized Vector<History> read(String str) {
        if (str == null) {
            return null;
        }
        return historyMap.get(str);
    }

    public final synchronized Vector<History> remove(String str) {
        if (str == null) {
            return null;
        }
        return historyMap.remove(str);
    }

    /* loaded from: classes30.dex */
    public enum State {
        CREATE("create"),
        PLAY("play"),
        PREPARED("prepared"),
        ERROR("error");

        State(String str) {
        }
    }

    public final synchronized void record(String str, String str2, State state, String src) {
        Object next;
        Vector<History> vectorPutIfAbsent;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(src, "src");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("record: ");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(state);
        sb.append(", ");
        sb.append(src);
        BdpLogger.d("TTVideoPrerenderHistory", StringBuilderCache.release(sb));
        if (str == null) {
            return;
        }
        if (str2 == null) {
            return;
        }
        if (stoppedRecordUniqueIdSet.contains(str)) {
            return;
        }
        ConcurrentHashMap<String, Vector<History>> concurrentHashMap = historyMap;
        Vector<History> vector = concurrentHashMap.get(str);
        if (vector == null && (vectorPutIfAbsent = concurrentHashMap.putIfAbsent(str, (vector = new Vector<>()))) != null) {
            vector = vectorPutIfAbsent;
        }
        Vector<History> vector2 = vector;
        if (vector2.size() > 5) {
            return;
        }
        Iterator<T> it = vector2.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((History) next).getPrerenderId(), str2)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        History history = (History) next;
        if (history == null) {
            history = new History(str2, src, System.currentTimeMillis(), State.CREATE);
            vector2.add(history);
        }
        history.setState(state);
    }
}
