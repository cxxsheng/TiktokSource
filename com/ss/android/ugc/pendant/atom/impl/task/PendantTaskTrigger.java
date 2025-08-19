package com.ss.android.ugc.pendant.atom.impl.task;

import X.C1101940efl;
import X.C1102220egD;
import X.C1103020ehV;
import X.C1103110ehe;
import X.C1103120ehf;
import X.C319980CZl;
import X.InterfaceC1101640efH;
import X.InterfaceC1101920efj;
import X.InterfaceC1102410egW;
import X.InterfaceC784100Uib;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.LivePreviewRule;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.match.MatchRuleManager;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.pendant.atom.baseapi.ICountDownTaskBaseService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS299S0300000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantTaskTrigger extends MatchRuleManager {
    public InterfaceC1101640efH mDelegate;
    public InterfaceC1102410egW mTask;
    public boolean canCount = true;
    public final ConcurrentHashMap<ITask, ArrayList<C1103020ehV>> mOtherBoundTask = new ConcurrentHashMap<>();
    public final String MTAG = "PendantTaskTrigger";

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void bindPageRule(InterfaceC1102410egW task, InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    public final boolean getCanCount() {
        return this.canCount;
    }

    public final InterfaceC1101640efH getMDelegate() {
        return this.mDelegate;
    }

    public final ConcurrentHashMap<ITask, ArrayList<C1103020ehV>> getMOtherBoundTask() {
        return this.mOtherBoundTask;
    }

    public final String getMTAG() {
        return this.MTAG;
    }

    public final InterfaceC1102410egW getMTask() {
        return this.mTask;
    }

    public final void setCanCount(boolean z) {
        this.canCount = z;
    }

    public final void setMDelegate(InterfaceC1101640efH interfaceC1101640efH) {
        this.mDelegate = interfaceC1101640efH;
    }

    public final void setMTask(InterfaceC1102410egW interfaceC1102410egW) {
        this.mTask = interfaceC1102410egW;
    }

    public final void changeCanCount(boolean z) {
        String str = this.MTAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeCanCount:");
        sb.append(z);
        C1102220egD.LIZ(str, StringBuilderCache.release(sb));
        this.canCount = z;
        InterfaceC1102410egW interfaceC1102410egW = this.mTask;
        if (interfaceC1102410egW != null) {
            String str2 = this.MTAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkRule:");
            sb2.append(z);
            C1102220egD.LIZ(str2, StringBuilderCache.release(sb2));
            checkRule(interfaceC1102410egW);
        }
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void checkRule(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Function1<Boolean, Unit> mRuleChangeListener = getMRuleChangeListener();
        if (mRuleChangeListener != null) {
            checkRule(task, mRuleChangeListener);
        } else {
            super.checkRule(task);
        }
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void bindRule(InterfaceC1102410egW task, Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        this.mTask = task;
        super.bindRule(task, new ALambdaS498S0200000_25(this, (PendantTaskTrigger) onRuleChange, (Function1<? super Boolean, Unit>) 74));
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void checkRule(ITask task, Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS299S0300000_25 aLambdaS299S0300000_25 = new ALambdaS299S0300000_25(this, (PendantTaskTrigger) task, (ITask) onRuleChange, (Function1<? super Boolean, Unit>) 13);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS299S0300000_25);
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.match.MatchRuleManager, X.InterfaceC1102150eg6
    public void onCreate(InterfaceC1102410egW task, InterfaceC1101640efH delegate) {
        CountDownTaskBaseServiceImpl countDownTaskBaseServiceImpl;
        InterfaceC1102410egW mTask;
        String taskKey;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        super.onCreate(task, delegate);
        this.mDelegate = delegate;
        ICountDownTaskBaseService iCountDownTaskBaseServiceLIZLLL = CountDownTaskBaseServiceImpl.LIZLLL();
        if ((iCountDownTaskBaseServiceLIZLLL instanceof CountDownTaskBaseServiceImpl) && (countDownTaskBaseServiceImpl = (CountDownTaskBaseServiceImpl) iCountDownTaskBaseServiceLIZLLL) != null && (mTask = getMTask()) != null && (taskKey = mTask.getTaskKey()) != null) {
            if (!countDownTaskBaseServiceImpl.LIZ.containsKey(taskKey)) {
                countDownTaskBaseServiceImpl.LIZ.put(taskKey, this);
            }
            InterfaceC1101640efH mDelegate = getMDelegate();
            if (mDelegate != null) {
                mDelegate.LIZ(countDownTaskBaseServiceImpl.LIZIZ.get(taskKey));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void bindVideoProgressRule(InterfaceC1102410egW task, InterfaceC1101920efj<Boolean> observer) {
        Integer numLIZ;
        ArrayList<C1103020ehV> arrayList;
        Integer numLIZIZ;
        int iIntValue;
        C1103110ehe c1103110ehe;
        C1101940efl c1101940eflLIZLLL;
        ArrayList<C1103020ehV> arrayList2;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object ruleData = getRuleData(task);
        if ((ruleData instanceof C1103110ehe) && (c1103110ehe = (C1103110ehe) ruleData) != null && (c1101940eflLIZLLL = c1103110ehe.LIZLLL()) != null && (arrayList2 = getMBoundTask().get(task)) != null) {
            arrayList2.add(new C1103020ehV(task, new PendantVideoProgressRule(c1101940eflLIZLLL)));
        }
        C319980CZl c319980CZlLJIIL = task.LIZLLL().LJIIL();
        if (c319980CZlLJIIL != null && (numLIZIZ = c319980CZlLJIIL.LIZIZ()) != null && (iIntValue = numLIZIZ.intValue()) > 0) {
            if (this.mOtherBoundTask.get(task) == null) {
                this.mOtherBoundTask.put(task, new ArrayList<>());
            }
            ArrayList<C1103020ehV> arrayList3 = this.mOtherBoundTask.get(task);
            if (arrayList3 != null) {
                arrayList3.add(new C1103020ehV(task, new LivePreviewRule(iIntValue)));
            }
        }
        C319980CZl c319980CZlLJIIL2 = task.LIZLLL().LJIIL();
        if (c319980CZlLJIIL2 != null && (numLIZ = c319980CZlLJIIL2.LIZ()) != null) {
            int iIntValue2 = numLIZ.intValue();
            String tag = getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bind countImageTime:");
            sb.append(iIntValue2);
            ALog.d(tag, StringBuilderCache.release(sb));
            if (iIntValue2 > 0 && (arrayList = getMBoundTask().get(task)) != null) {
                arrayList.add(new C1103020ehV(task, new MultiImageTimeRule(iIntValue2)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void bindVideoTypeRule(InterfaceC1102410egW task, InterfaceC1101920efj<Boolean> observer) {
        List<String> listLJ;
        Integer numLIZIZ;
        List<String> listLIZJ;
        ArrayList<C1103020ehV> arrayList;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1103120ehf c1103120ehfLJFF = task.LIZLLL().LJFF();
        if (c1103120ehfLJFF != null && (listLIZJ = c1103120ehfLJFF.LIZJ()) != null && (arrayList = getMBoundTask().get(task)) != null) {
            arrayList.add(new C1103020ehV(task, new PendantVideoTypeRule(listLIZJ, getDefaultRuleValue(), false, true)));
        }
        C1103110ehe c1103110eheLJII = task.LIZLLL().LJII();
        if (c1103110eheLJII != null && (listLJ = c1103110eheLJII.LJ()) != null) {
            ArrayList<C1103020ehV> arrayList2 = getMBoundTask().get(task);
            if (arrayList2 != null) {
                arrayList2.add(new C1103020ehV(task, new PendantVideoTypeRule(listLJ, getDefaultRuleValue(), getDefaultRuleValue(), false)));
            }
            C319980CZl c319980CZlLJIIL = task.LIZLLL().LJIIL();
            if (c319980CZlLJIIL != null && (numLIZIZ = c319980CZlLJIIL.LIZIZ()) != null && numLIZIZ.intValue() > 0) {
                if (this.mOtherBoundTask.get(task) == null) {
                    this.mOtherBoundTask.put(task, new ArrayList<>());
                }
                ArrayList<C1103020ehV> arrayList3 = this.mOtherBoundTask.get(task);
                if (arrayList3 != null) {
                    arrayList3.add(new C1103020ehV(task, new PendantVideoTypeRule(listLJ, getDefaultRuleValue(), getDefaultRuleValue(), false)));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void addTaskStateChangeListener(final InterfaceC1102410egW task, final InterfaceC1101920efj<Boolean> observer, final Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null) {
            iTaskServiceLJJII.LJIIJJI(task, new InterfaceC784100Uib() { // from class: X.0ehS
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
                        ArrayList<C1103020ehV> arrayList2 = this.LIZ.getMOtherBoundTask().get(task);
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
                        this.LIZ.getMOtherBoundTask().remove(task);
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
                        ArrayList<C1103020ehV> arrayList3 = this.LIZ.getMBoundTask().get(task);
                        if (arrayList3 != null) {
                            InterfaceC1101920efj<Boolean> interfaceC1101920efj3 = observer;
                            Iterator<C1103020ehV> it3 = arrayList3.iterator();
                            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                            while (it3.hasNext()) {
                                C1103020ehV next3 = it3.next();
                                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                                next3.LIZIZ.LIZJ(interfaceC1101920efj3);
                            }
                        }
                        ArrayList<C1103020ehV> arrayList4 = this.LIZ.getMOtherBoundTask().get(task);
                        if (arrayList4 != null) {
                            InterfaceC1101920efj<Boolean> interfaceC1101920efj4 = observer;
                            Iterator<C1103020ehV> it4 = arrayList4.iterator();
                            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                            while (it4.hasNext()) {
                                C1103020ehV next4 = it4.next();
                                Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
                                next4.LIZIZ.LIZJ(interfaceC1101920efj4);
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
                        EventBusWrapper.register(this.LIZ);
                        ArrayList<C1103020ehV> arrayList5 = this.LIZ.getMBoundTask().get(task);
                        if (arrayList5 != null) {
                            InterfaceC1101920efj<Boolean> interfaceC1101920efj5 = observer;
                            Iterator<C1103020ehV> it5 = arrayList5.iterator();
                            Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                            while (it5.hasNext()) {
                                C1103020ehV next5 = it5.next();
                                Intrinsics.checkNotNullExpressionValue(next5, "next(...)");
                                next5.LIZIZ.LIZ(interfaceC1101920efj5);
                            }
                        }
                        ArrayList<C1103020ehV> arrayList6 = this.LIZ.getMOtherBoundTask().get(task);
                        if (arrayList6 != null) {
                            InterfaceC1101920efj<Boolean> interfaceC1101920efj6 = observer;
                            Iterator<C1103020ehV> it6 = arrayList6.iterator();
                            Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
                            while (it6.hasNext()) {
                                C1103020ehV next6 = it6.next();
                                Intrinsics.checkNotNullExpressionValue(next6, "next(...)");
                                next6.LIZIZ.LIZ(interfaceC1101920efj6);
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
