package com.ss.android.ugc.aweme.search.dynamic.tools.checker;

import X.C2219631BnK;
import X.C893610Yuq;
import X.C893980YvR;
import X.InterfaceC893970YvQ;
import Y.AComparatorS72S0000000_19;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DynamicCardSnapshot implements InterfaceC893970YvQ<C893610Yuq> {
    public final int LIZ;
    public final ConcurrentHashMap<String, InterfaceC893970YvQ<C893610Yuq>> LIZIZ;
    public volatile Companion.STATE LIZJ;
    public volatile Companion.STATE LIZLLL;
    public volatile String LJ;
    public volatile boolean LJFF;
    public volatile Exception LJI;
    public volatile Exception LJII;
    public volatile C893610Yuq LJIIIIZZ;

    @Override // X.InterfaceC893970YvQ
    public final void onDestroy() {
        this.LJFF = true;
    }

    @Override // X.InterfaceC893970YvQ
    public final void LIZLLL() {
        LJIIJJI(Companion.STATE.BIND_BEGIN);
    }

    @Override // X.InterfaceC893970YvQ
    public final void LJFF() {
        LJIIJJI(Companion.STATE.SCREEN);
    }

    @Override // X.InterfaceC893970YvQ
    public final void LJI() {
        LJIIJJI(Companion.STATE.UN_SCREEN);
    }

    @Override // X.InterfaceC893970YvQ
    public final void recycle() {
        LJIIJJI(Companion.STATE.RECYCLE);
    }

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class STATE {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ STATE[] $VALUES;
            public static final STATE BIND_BEGIN;
            public static final STATE BIND_ERROR;
            public static final STATE BIND_SUCCESS;
            public static final STATE INIT;
            public static final STATE RECYCLE;
            public static final STATE RUNNING;
            public static final STATE SCREEN;
            public static final STATE UN_SCREEN;

            public static EnumEntries<STATE> getEntries() {
                return $ENTRIES;
            }

            public static STATE[] values() {
                return (STATE[]) $VALUES.clone();
            }

            static {
                STATE state = new STATE("INIT", 0);
                INIT = state;
                STATE state2 = new STATE("BIND_BEGIN", 1);
                BIND_BEGIN = state2;
                STATE state3 = new STATE("BIND_SUCCESS", 2);
                BIND_SUCCESS = state3;
                STATE state4 = new STATE("BIND_ERROR", 3);
                BIND_ERROR = state4;
                STATE state5 = new STATE("SCREEN", 4);
                SCREEN = state5;
                STATE state6 = new STATE("UN_SCREEN", 5);
                UN_SCREEN = state6;
                STATE state7 = new STATE("RECYCLE", 6);
                RECYCLE = state7;
                STATE state8 = new STATE("RUNNING", 7);
                RUNNING = state8;
                STATE[] stateArr = {state, state2, state3, state4, state5, state6, state7, state8};
                $VALUES = stateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
            }

            public static STATE valueOf(String str) {
                return (STATE) Enum.valueOf(STATE.class, str);
            }

            public STATE(String str, int i) {
            }
        }
    }

    @Override // X.InterfaceC893970YvQ
    public final boolean LJII() {
        if (this.LIZJ != Companion.STATE.INIT && this.LIZJ != Companion.STATE.RECYCLE) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC893970YvQ
    public final void LJIIIIZZ() {
        LJIIJJI(Companion.STATE.BIND_SUCCESS);
        this.LJI = null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Snapshot(index=");
        sb.append(this.LIZ);
        sb.append(", currentState=");
        sb.append(this.LIZJ);
        sb.append(", lastState=");
        sb.append(this.LIZLLL);
        sb.append(", runningTriggerName=");
        sb.append(this.LJ);
        sb.append(", destroyed=");
        sb.append(this.LJFF);
        sb.append(", error=");
        sb.append(this.LJI);
        sb.append(", historyError=");
        sb.append(this.LJII);
        sb.append(", cardInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC893970YvQ
    public final void LIZ(C893610Yuq info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LJIIIIZZ = info;
    }

    @Override // X.InterfaceC893970YvQ
    public final void LIZIZ(String triggerName) {
        Intrinsics.checkNotNullParameter(triggerName, "triggerName");
        this.LJ = triggerName;
        LJIIJJI(Companion.STATE.RUNNING);
    }

    @Override // X.InterfaceC893970YvQ
    public final void LJ(Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LJI = error;
        this.LJII = error;
        LJIIJJI(Companion.STATE.BIND_ERROR);
    }

    public final String LJIIJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\ncurrentIndex=");
        sb.append(this.LIZ);
        sb.append(", currentThread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append('\n');
        sb.append(LJIIIZ(this));
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC893970YvQ
    public final void LIZJ(String triggerName) {
        Intrinsics.checkNotNullParameter(triggerName, "triggerName");
        if (!Intrinsics.areEqual(this.LJ, triggerName)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("others trigger not same as last! [");
            sb.append(this.LJ);
            sb.append(" -> ");
            sb.append(triggerName);
            sb.append("]\n");
            sb.append(LJIIIZ(this));
            LJIIL("trigger not same", StringBuilderCache.release(sb));
        }
        this.LJ = null;
        LJIIJJI(this.LIZLLL);
    }

    public static String LJIIIZ(DynamicCardSnapshot dynamicCardSnapshot) {
        Collection<InterfaceC893970YvQ<C893610Yuq>> collectionValues = dynamicCardSnapshot.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            InterfaceC893970YvQ interfaceC893970YvQ = (InterfaceC893970YvQ) it.next();
            if ((interfaceC893970YvQ instanceof DynamicCardSnapshot) && interfaceC893970YvQ != null) {
                arrayList.add(interfaceC893970YvQ);
            }
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS72S0000000_19(62));
        int size = listSortedWith.size();
        StringBuilder sb = new StringBuilder();
        sb.append("[latest snapshots]");
        sb.append('\n');
        for (DynamicCardSnapshot dynamicCardSnapshot2 : listSortedWith.subList(0, Math.min(size, 5))) {
            sb.append(dynamicCardSnapshot2.toString());
            sb.append('\n');
            Exception exc = dynamicCardSnapshot2.LJI;
            if (exc != null || (exc = dynamicCardSnapshot2.LJII) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error stack: ");
                sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(exc));
                sb.append(StringBuilderCache.release(sb2));
                sb.append('\n');
            }
        }
        sb.append("--------");
        sb.append('\n');
        if (sb.length() > 0) {
            sb.delete(sb.length() - 1, sb.length());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LJIIJJI(Companion.STATE state) {
        Collection<InterfaceC893970YvQ<C893610Yuq>> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC893970YvQ interfaceC893970YvQ = (InterfaceC893970YvQ) it.next();
            if (!Intrinsics.areEqual(interfaceC893970YvQ, this) && interfaceC893970YvQ.LJII()) {
                LJIIL("card is already running", LJIIJ("card is already running!"));
                break;
            }
        }
        ALambdaS572S0200000_47 aLambdaS572S0200000_47 = new ALambdaS572S0200000_47(this, state, 39);
        ALambdaS519S0200000_47 aLambdaS519S0200000_47 = new ALambdaS519S0200000_47(this, state, 27);
        switch (C2219631BnK.LIZ[this.LIZJ.ordinal()]) {
            case 1:
                if (state != Companion.STATE.BIND_BEGIN && state != Companion.STATE.RECYCLE) {
                    aLambdaS572S0200000_47.invoke();
                    break;
                }
                break;
            case 2:
                if (state == Companion.STATE.RUNNING) {
                    aLambdaS519S0200000_47.invoke("begin -> running");
                    break;
                } else if (state != Companion.STATE.BIND_SUCCESS && state != Companion.STATE.BIND_ERROR) {
                    aLambdaS572S0200000_47.invoke();
                    break;
                }
                break;
            case 3:
                if (state == Companion.STATE.RECYCLE) {
                    aLambdaS519S0200000_47.invoke("recycle before attach!");
                    break;
                } else if (state != Companion.STATE.SCREEN && state != Companion.STATE.BIND_ERROR && state != Companion.STATE.RUNNING) {
                    aLambdaS572S0200000_47.invoke();
                    break;
                }
                break;
            case 4:
                if (state == Companion.STATE.RUNNING) {
                    aLambdaS519S0200000_47.invoke("error -> running");
                    break;
                } else if (state != Companion.STATE.RECYCLE && state != Companion.STATE.BIND_ERROR) {
                    aLambdaS572S0200000_47.invoke();
                    break;
                }
                break;
            case 5:
                if (state != Companion.STATE.RUNNING && state != Companion.STATE.UN_SCREEN) {
                    aLambdaS572S0200000_47.invoke();
                    break;
                }
                break;
            case 6:
                if (state == Companion.STATE.RUNNING) {
                    aLambdaS519S0200000_47.invoke("un_screen -> running");
                    break;
                } else if (state != Companion.STATE.SCREEN && state != Companion.STATE.RECYCLE) {
                    aLambdaS572S0200000_47.invoke();
                    break;
                }
                break;
            case 7:
                if (state != Companion.STATE.SCREEN && state != Companion.STATE.UN_SCREEN && state != Companion.STATE.BIND_SUCCESS && state != Companion.STATE.RECYCLE) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("running -> ");
                    sb.append(state);
                    aLambdaS519S0200000_47.invoke(StringBuilderCache.release(sb));
                    break;
                }
                break;
            case 8:
                if (state == Companion.STATE.RUNNING) {
                    aLambdaS519S0200000_47.invoke("running after recycle!");
                    break;
                } else if (state != Companion.STATE.BIND_BEGIN) {
                    aLambdaS572S0200000_47.invoke();
                    break;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (this.LIZJ != Companion.STATE.RUNNING) {
            this.LIZLLL = this.LIZJ;
        }
        this.LIZJ = state;
    }

    public DynamicCardSnapshot(ConcurrentHashMap snapshots, int i) {
        Intrinsics.checkNotNullParameter(snapshots, "snapshots");
        this.LIZ = i;
        this.LIZIZ = snapshots;
        Companion.STATE state = Companion.STATE.INIT;
        this.LIZJ = state;
        this.LIZLLL = state;
    }

    public final void LJIIL(String str, String str2) {
        String str3;
        ISearchDynamicHost iSearchDynamicHostLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicCardChecker throw [");
        sb.append(str);
        sb.append("], scene=");
        C893610Yuq c893610Yuq = this.LJIIIIZZ;
        if (c893610Yuq != null) {
            str3 = c893610Yuq.LIZIZ;
        } else {
            str3 = null;
        }
        sb.append(str3);
        sb.append(", ");
        sb.append(str2);
        Exception exc = new Exception(StringBuilderCache.release(sb));
        ISearchDynamicHost.LIZ.getClass();
        ISearchDynamicHost iSearchDynamicHostLIZIZ2 = C893980YvR.LIZIZ();
        if (iSearchDynamicHostLIZIZ2 != null) {
            iSearchDynamicHostLIZIZ2.LJ("DynamicCardChecker", ExceptionsKt__ExceptionsKt.stackTraceToString(exc));
        }
        ISearchDynamicHost iSearchDynamicHostLIZIZ3 = C893980YvR.LIZIZ();
        if (iSearchDynamicHostLIZIZ3 != null) {
            iSearchDynamicHostLIZIZ3.LIZLLL(exc);
        }
        if (DynamicTool.LIZIZ() && (iSearchDynamicHostLIZIZ = C893980YvR.LIZIZ()) != null) {
            iSearchDynamicHostLIZIZ.LJIIJ(exc);
        }
    }
}
