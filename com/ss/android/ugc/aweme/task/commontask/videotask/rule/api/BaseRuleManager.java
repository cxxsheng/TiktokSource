package com.ss.android.ugc.aweme.task.commontask.videotask.rule.api;

import X.AbstractC1103060ehZ;
import X.C1101910efi;
import X.C1101940efl;
import X.C1102010efs;
import X.C1103020ehV;
import X.C1103050ehY;
import X.C1103110ehe;
import X.C1103120ehf;
import X.C1104510eju;
import X.C1104520ejv;
import X.C1106150emY;
import X.InterfaceC1101920efj;
import X.InterfaceC1102410egW;
import X.InterfaceC1103090ehc;
import X.InterfaceC784100Uib;
import Y.AObjectS113S0000000_19;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.PageRule;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.PageRuleV2;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.VideoTimeRule;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS43S0310000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public abstract class BaseRuleManager {
    public volatile Boolean mLastMatchRule;
    public InterfaceC1101920efj<Boolean> mObserver;
    public Function1<? super Boolean, Unit> mRuleChangeListener;
    public final ConcurrentHashMap<ITask, ArrayList<C1103020ehV>> mBoundTask = new ConcurrentHashMap<>();
    public final String TAG = "BaseRuleManager";

    public abstract boolean getDefaultRuleValue();

    public abstract Object getRuleData(InterfaceC1102410egW interfaceC1102410egW);

    public abstract boolean operateRule(boolean z, boolean z2);

    public final ConcurrentHashMap<ITask, ArrayList<C1103020ehV>> getMBoundTask() {
        return this.mBoundTask;
    }

    public final Boolean getMLastMatchRule() {
        return this.mLastMatchRule;
    }

    public final InterfaceC1101920efj<Boolean> getMObserver() {
        return this.mObserver;
    }

    public final Function1<Boolean, Unit> getMRuleChangeListener() {
        return this.mRuleChangeListener;
    }

    public String getTAG() {
        return this.TAG;
    }

    public final void setMLastMatchRule(Boolean bool) {
        this.mLastMatchRule = bool;
    }

    public final void setMObserver(InterfaceC1101920efj<Boolean> interfaceC1101920efj) {
        this.mObserver = interfaceC1101920efj;
    }

    public final void setMRuleChangeListener(Function1<? super Boolean, Unit> function1) {
        this.mRuleChangeListener = function1;
    }

    public void checkRule(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Function1<? super Boolean, Unit> aObjectS113S0000000_19 = this.mRuleChangeListener;
        if (aObjectS113S0000000_19 == null) {
            aObjectS113S0000000_19 = new AObjectS113S0000000_19(5);
        }
        checkRuleInner(task, aObjectS113S0000000_19, false);
    }

    @Subscribe
    public final void onServiceReplace(C1106150emY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.i(getTAG(), "onServiceReplace");
        for (Map.Entry<ITask, ArrayList<C1103020ehV>> entry : this.mBoundTask.entrySet()) {
            ITask key = entry.getKey();
            ArrayList<C1103020ehV> value = entry.getValue();
            String tag = getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onServiceReplace ");
            sb.append(key.getTaskKey());
            ALog.i(tag, StringBuilderCache.release(sb));
            InterfaceC1101920efj<Boolean> interfaceC1101920efj = this.mObserver;
            if (interfaceC1101920efj != null) {
                Iterator<C1103020ehV> it = value.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C1103020ehV next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.LIZIZ.LIZ(interfaceC1101920efj);
                }
                checkRule(key, new ALambdaS498S0200000_25(this, key, 56));
            }
        }
    }

    @Subscribe
    public final void onPageServiceLazyInit(C1103050ehY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.i(getTAG(), "onPageServiceLazyInit");
        for (Map.Entry<ITask, ArrayList<C1103020ehV>> entry : this.mBoundTask.entrySet()) {
            ITask key = entry.getKey();
            ArrayList<C1103020ehV> value = entry.getValue();
            String tag = getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageServiceLazyInit ");
            sb.append(key.getTaskKey());
            ALog.i(tag, StringBuilderCache.release(sb));
            InterfaceC1101920efj<Boolean> interfaceC1101920efj = this.mObserver;
            if (interfaceC1101920efj != null) {
                Iterator<C1103020ehV> it = value.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C1103020ehV next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    AbstractC1103060ehZ abstractC1103060ehZ = next.LIZIZ;
                    if ((abstractC1103060ehZ instanceof PageRule) || (abstractC1103060ehZ instanceof PageRuleV2)) {
                        abstractC1103060ehZ.LIZ(interfaceC1101920efj);
                        checkRule(key, new ALambdaS498S0200000_25(this, key, 55));
                    }
                }
            }
        }
    }

    public void checkRule(ITask task, Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        checkRuleInner(task, onRuleChange, true);
    }

    public final InterfaceC1101920efj<Boolean> getRuleObserver(final InterfaceC1102410egW task, final Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        return new InterfaceC1101920efj<Boolean>() { // from class: X.0ehU
            @Override // X.InterfaceC1101920efj
            public final void onChange(Boolean bool) {
                bool.booleanValue();
                this.LIZ.checkRule(task, onRuleChange);
            }
        };
    }

    public final void bindHostInfoRule(InterfaceC1102410egW task, InterfaceC1101920efj<Boolean> observer) {
        C1103120ehf c1103120ehf;
        C1104520ejv c1104520ejvLIZ;
        ArrayList<C1103020ehV> arrayList;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object ruleData = getRuleData(task);
        if ((ruleData instanceof C1103120ehf) && (c1103120ehf = (C1103120ehf) ruleData) != null && (c1104520ejvLIZ = c1103120ehf.LIZ()) != null && (arrayList = this.mBoundTask.get(task)) != null) {
            arrayList.add(new C1103020ehV(task, new C1104510eju(c1104520ejvLIZ, new InterfaceC1103090ehc() { // from class: X.0ehW
                @Override // X.InterfaceC1103090ehc
                public final boolean LIZ(boolean z, boolean z2) {
                    return this.LIZ.operateRule(z, z2);
                }
            })));
        }
    }

    public void bindRule(InterfaceC1102410egW task, Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        if (this.mBoundTask.containsKey(task)) {
            return;
        }
        this.mRuleChangeListener = onRuleChange;
        this.mBoundTask.put(task, new ArrayList<>());
        InterfaceC1101920efj<Boolean> ruleObserver = getRuleObserver(task, onRuleChange);
        this.mObserver = ruleObserver;
        bindVideoTypeRule(task, ruleObserver);
        bindVideoProgressRule(task, ruleObserver);
        bindPageRule(task, ruleObserver);
        bindHostInfoRule(task, ruleObserver);
        bindVideoTimeRule(task, ruleObserver);
        addTaskStateChangeListener(task, ruleObserver, onRuleChange);
    }

    public void bindVideoProgressRule(InterfaceC1102410egW task, InterfaceC1101920efj<Boolean> observer) {
        C1103110ehe c1103110ehe;
        C1101940efl c1101940eflLIZLLL;
        ArrayList<C1103020ehV> arrayList;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object ruleData = getRuleData(task);
        if ((ruleData instanceof C1103110ehe) && (c1103110ehe = (C1103110ehe) ruleData) != null && (c1101940eflLIZLLL = c1103110ehe.LIZLLL()) != null && (arrayList = this.mBoundTask.get(task)) != null) {
            arrayList.add(new C1103020ehV(task, new C1101910efi(c1101940eflLIZLLL, false)));
        }
    }

    public void bindVideoTypeRule(InterfaceC1102410egW task, InterfaceC1101920efj<Boolean> observer) {
        C1103120ehf c1103120ehf;
        List<String> listLIZJ;
        ArrayList<C1103020ehV> arrayList;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object ruleData = getRuleData(task);
        if ((ruleData instanceof C1103120ehf) && (c1103120ehf = (C1103120ehf) ruleData) != null && (listLIZJ = c1103120ehf.LIZJ()) != null && (arrayList = this.mBoundTask.get(task)) != null) {
            arrayList.add(new C1103020ehV(task, new C1102010efs(listLIZJ, getDefaultRuleValue(), false, false)));
        }
    }

    public void bindPageRule(InterfaceC1102410egW task, InterfaceC1101920efj<Boolean> observer) {
        C1103120ehf c1103120ehf;
        List<String> listLIZIZ;
        ArrayList<C1103020ehV> arrayList;
        C1103110ehe c1103110ehe;
        List<String> listLIZIZ2;
        ArrayList<C1103020ehV> arrayList2;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object ruleData = getRuleData(task);
        if (ruleData instanceof C1103110ehe) {
            Object ruleData2 = getRuleData(task);
            if ((ruleData2 instanceof C1103110ehe) && (c1103110ehe = (C1103110ehe) ruleData2) != null && (listLIZIZ2 = c1103110ehe.LIZIZ()) != null && (arrayList2 = this.mBoundTask.get(task)) != null) {
                arrayList2.add(new C1103020ehV(task, new PageRule(listLIZIZ2, getDefaultRuleValue())));
                return;
            }
            return;
        }
        if (!(ruleData instanceof C1103120ehf)) {
            return;
        }
        Object ruleData3 = getRuleData(task);
        if (!(ruleData3 instanceof C1103120ehf) || (c1103120ehf = (C1103120ehf) ruleData3) == null || (listLIZIZ = c1103120ehf.LIZIZ()) == null || (arrayList = this.mBoundTask.get(task)) == null) {
            return;
        }
        arrayList.add(new C1103020ehV(task, new PageRule(listLIZIZ, getDefaultRuleValue())));
    }

    public final void bindVideoTimeRule(InterfaceC1102410egW task, InterfaceC1101920efj<Boolean> observer) {
        C1103110ehe c1103110ehe;
        Long lLIZ;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object ruleData = getRuleData(task);
        if ((ruleData instanceof C1103110ehe) && (c1103110ehe = (C1103110ehe) ruleData) != null && (lLIZ = c1103110ehe.LIZ()) != null) {
            long jLongValue = lLIZ.longValue();
            if (jLongValue > 0) {
                ArrayList<C1103020ehV> arrayList = this.mBoundTask.get(task);
                if (arrayList != null) {
                    arrayList.add(new C1103020ehV(task, new VideoTimeRule(jLongValue)));
                    return;
                }
                return;
            }
            String tag = getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not bind VideoTimeRule cause time below zero:");
            sb.append(jLongValue);
            ALog.e(tag, StringBuilderCache.release(sb));
        }
    }

    private final void checkRuleInner(ITask iTask, Function1<? super Boolean, Unit> function1, boolean z) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS43S0310000_25 aLambdaS43S0310000_25 = new ALambdaS43S0310000_25(this, (BaseRuleManager) iTask, (ITask) function1, (Function1<? super Boolean, Unit>) z, false);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS43S0310000_25);
    }

    public void addTaskStateChangeListener(final InterfaceC1102410egW task, final InterfaceC1101920efj<Boolean> observer, final Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        ALog.i("liujia debug", "addTaskStateChangeListener");
        EventBusWrapper.register(this);
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null) {
            iTaskServiceLJJII.LJIIJJI(task, new InterfaceC784100Uib() { // from class: X.0ehR
                @Override // X.InterfaceC784100Uib
                public final void LIZ(ITask.State originState, ITask.State destState) {
                    Intrinsics.checkNotNullParameter(originState, "originState");
                    Intrinsics.checkNotNullParameter(destState, "destState");
                    if (CollectionsKt__CollectionsKt.arrayListOf(ITask.State.ERROR, ITask.State.FINISH, ITask.State.SUBMITTING, ITask.State.SUBMITTED).contains(destState)) {
                        EventBusWrapper.unregister(this.LIZ);
                        ArrayList<C1103020ehV> arrayList = this.LIZ.getMBoundTask().get(task);
                        if (arrayList != null) {
                            InterfaceC1101920efj<Boolean> interfaceC1101920efj = observer;
                            Iterator<C1103020ehV> it = arrayList.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                C1103020ehV next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                next.LIZIZ.LIZJ(interfaceC1101920efj);
                            }
                        }
                        this.LIZ.getMBoundTask().remove(task);
                        ITaskService iTaskServiceLJJII2 = TaskServiceImpl.LJJII();
                        if (iTaskServiceLJJII2 != null) {
                            iTaskServiceLJJII2.LJIJI(task, this);
                        }
                        String tag = this.LIZ.getTAG();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("has remove observer and state change listener for task ");
                        sb.append(task);
                        ALog.d(tag, StringBuilderCache.release(sb));
                        return;
                    }
                    if (destState == ITask.State.STOP) {
                        ArrayList<C1103020ehV> arrayList2 = this.LIZ.getMBoundTask().get(task);
                        if (arrayList2 != null) {
                            InterfaceC1101920efj<Boolean> interfaceC1101920efj2 = observer;
                            Iterator<C1103020ehV> it2 = arrayList2.iterator();
                            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                            while (it2.hasNext()) {
                                C1103020ehV next2 = it2.next();
                                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                next2.LIZIZ.LIZJ(interfaceC1101920efj2);
                            }
                        }
                        this.LIZ.setMLastMatchRule(null);
                        String tag2 = this.LIZ.getTAG();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("has remove observer for task ");
                        sb2.append(task);
                        ALog.d(tag2, StringBuilderCache.release(sb2));
                        return;
                    }
                    if (destState == ITask.State.START) {
                        ArrayList<C1103020ehV> arrayList3 = this.LIZ.getMBoundTask().get(task);
                        if (arrayList3 != null) {
                            InterfaceC1101920efj<Boolean> interfaceC1101920efj3 = observer;
                            Iterator<C1103020ehV> it3 = arrayList3.iterator();
                            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                            while (it3.hasNext()) {
                                C1103020ehV next3 = it3.next();
                                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                                next3.LIZIZ.LIZ(interfaceC1101920efj3);
                            }
                        }
                        this.LIZ.checkRule(task, onRuleChange);
                        String tag3 = this.LIZ.getTAG();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("has add observer for task ");
                        sb3.append(task);
                        ALog.d(tag3, StringBuilderCache.release(sb3));
                    }
                }
            });
        }
    }
}
