package com.ss.android.ugc.aweme.pad.topic;

import X.C1120910fAM;
import X.C1830160xcJ;
import X.C1D5G;
import X.C1FFA;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.bubble.ability.listener.FailType;
import com.ss.android.ugc.aweme.pad.topic.PadTabBubbleTimeManager;
import com.ss.android.ugc.aweme.pad.topic.PadTopicTabDataManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.AbstractCollection;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PadTabBubbleTimeManager extends ActivityTimeManager {
    public final String LIZJ;
    public final C1FFA LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.1FF0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                boolean z2;
                String strLIZ;
                int iLIZJ;
                int iLJ;
                AbstractCollection abstractCollection = (AbstractCollection) this.a.LJ.getValue();
                if (abstractCollection != null && !abstractCollection.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tabId: ");
                    sb.append(this.a.LIZJ);
                    sb.append(", bubbleConfigs is empty, return");
                    ALog.w("PadBubbleTimeManager", StringBuilderCache.release(sb));
                    return;
                }
                LinkedList linkedList = (LinkedList) this.a.LJ.getValue();
                if (linkedList != null) {
                    final PadTabBubbleTimeManager padTabBubbleTimeManager = this.a;
                    long jLIZJ = padTabBubbleTimeManager.LIZJ();
                    String strCurrentSelectTab = null;
                    C1120910fAM c1120910fAM = null;
                    long jLIZLLL = 0;
                    long jLIZIZ = 0;
                    while (!linkedList.isEmpty()) {
                        c1120910fAM = (C1120910fAM) linkedList.peek();
                        if (c1120910fAM != null) {
                            jLIZLLL = c1120910fAM.LIZLLL();
                            jLIZIZ = c1120910fAM.LIZIZ();
                        } else {
                            jLIZLLL = 0;
                            jLIZIZ = 0;
                        }
                        if (jLIZJ <= jLIZIZ) {
                            break;
                        }
                        C1120910fAM c1120910fAM2 = (C1120910fAM) linkedList.poll();
                        if (c1120910fAM2 != null) {
                            iLJ = c1120910fAM2.LJ();
                        } else {
                            iLJ = 0;
                        }
                        Lazy lazy = PadTopicTabDataManager.LIZ;
                        PadTopicTabDataManager.LIZJ(iLJ, padTabBubbleTimeManager.LIZJ);
                    }
                    if (jLIZJ > jLIZIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tabId: ");
                        sb2.append(padTabBubbleTimeManager.LIZJ);
                        sb2.append(", all bubbleConfigs is expired, return");
                        ALog.w("PadBubbleTimeManager", StringBuilderCache.release(sb2));
                        return;
                    }
                    if (jLIZLLL <= jLIZJ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        if (topTabAbility != null) {
                            strCurrentSelectTab = topTabAbility.currentSelectTab(false);
                        }
                        if (!Intrinsics.areEqual(strCurrentSelectTab, padTabBubbleTimeManager.LIZJ)) {
                            if (c1120910fAM == null || (strLIZ = c1120910fAM.LIZ()) == null) {
                                strLIZ = "";
                            }
                            if (c1120910fAM != null) {
                                iLIZJ = c1120910fAM.LIZJ();
                            } else {
                                iLIZJ = 5;
                            }
                            C1022180cb7 c1022180cb7 = new C1022180cb7(padTabBubbleTimeManager.LIZJ, strLIZ, 5);
                            c1022180cb7.LIZJ = iLIZJ;
                            c1022180cb7.LIZLLL = false;
                            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                            if (mPFHomeTabBubbleAbility != null) {
                                mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.1FF1
                                    @Override // X.InterfaceC1005100c9Z
                                    public final void LIZ() {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("tabId: ");
                                        sb3.append(padTabBubbleTimeManager.LIZJ);
                                        sb3.append(", bubble onclick");
                                        ALog.i("PadBubbleTimeManager", StringBuilderCache.release(sb3));
                                    }

                                    @Override // X.InterfaceC1005100c9Z
                                    public final void onDismiss() {
                                        PadTabBubbleTimeManager padTabBubbleTimeManager2 = padTabBubbleTimeManager;
                                        padTabBubbleTimeManager2.LJFF = false;
                                        padTabBubbleTimeManager2.LJI();
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("tabId: ");
                                        sb3.append(padTabBubbleTimeManager.LIZJ);
                                        sb3.append(", bubble onDismiss");
                                        ALog.i("PadBubbleTimeManager", StringBuilderCache.release(sb3));
                                    }

                                    @Override // X.InterfaceC1005100c9Z
                                    public final void onShow() {
                                        PadTabBubbleTimeManager padTabBubbleTimeManager2 = padTabBubbleTimeManager;
                                        padTabBubbleTimeManager2.LJFF = true;
                                        C1830160xcJ.LIZIZ("bubble", padTabBubbleTimeManager2.LIZJ);
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("tabId: ");
                                        sb3.append(padTabBubbleTimeManager.LIZJ);
                                        sb3.append(", bubble onShow");
                                        ALog.i("PadBubbleTimeManager", StringBuilderCache.release(sb3));
                                    }

                                    @Override // X.InterfaceC1005100c9Z
                                    public final void onFail(String failMessage) {
                                        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                                        if (Intrinsics.areEqual(failMessage, FailType.HAS_BUBBLE_SHOWING.getMessage())) {
                                            final PadTabBubbleTimeManager padTabBubbleTimeManager2 = padTabBubbleTimeManager;
                                            padTabBubbleTimeManager2.LJ(1L, new Runnable() { // from class: X.1FF4
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    padTabBubbleTimeManager2.LIZLLL();
                                                }
                                            });
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("tabId: ");
                                        sb3.append(padTabBubbleTimeManager.LIZJ);
                                        sb3.append(", bubble onFail, failMessage: ");
                                        sb3.append(failMessage);
                                        ALog.i("PadBubbleTimeManager", StringBuilderCache.release(sb3));
                                    }
                                });
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("tabId: ");
                            sb3.append(padTabBubbleTimeManager.LIZJ);
                            sb3.append(", curTime: ");
                            sb3.append(jLIZJ);
                            sb3.append(" match config: ");
                            sb3.append(c1120910fAM);
                            sb3.append(", try show bubble");
                            ALog.i("PadBubbleTimeManager", StringBuilderCache.release(sb3));
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("tabId: ");
                            sb4.append(padTabBubbleTimeManager.LIZJ);
                            sb4.append(", is selecting, can not show red point.");
                            ALog.w("PadBubbleTimeManager", StringBuilderCache.release(sb4));
                            padTabBubbleTimeManager.LJFF();
                        }
                        padTabBubbleTimeManager.LJ(jLIZIZ - jLIZJ, new Runnable() { // from class: X.1FF2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                padTabBubbleTimeManager.LIZLLL();
                            }
                        });
                        return;
                    }
                    if (jLIZJ >= jLIZLLL) {
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("tabId: ");
                    sb5.append(padTabBubbleTimeManager.LIZJ);
                    sb5.append(", curTime: ");
                    sb5.append(jLIZJ);
                    sb5.append(" is pre startTime: ");
                    sb5.append(jLIZLLL);
                    sb5.append(", wait");
                    ALog.i("PadBubbleTimeManager", StringBuilderCache.release(sb5));
                    padTabBubbleTimeManager.LJ(jLIZLLL - jLIZJ, new Runnable() { // from class: X.1FF3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            padTabBubbleTimeManager.LIZLLL();
                        }
                    });
                }
            }
        });
    }

    public final void LJFF() {
        long jLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tabId: ");
        sb.append(this.LIZJ);
        sb.append(", curTime: ");
        sb.append(jLIZJ);
        sb.append(" enter tab, isShowing: ");
        sb.append(this.LJFF);
        sb.append(", bubbleConfigs: ");
        sb.append(this.LJ.getValue());
        ALog.i("PadBubbleTimeManager", StringBuilderCache.release(sb));
        LJI();
    }

    public final void LJI() {
        long jLIZLLL;
        long jLIZJ = LIZJ();
        LinkedList linkedList = (LinkedList) this.LJ.getValue();
        if (linkedList != null) {
            int iLJ = 0;
            if (this.LJFF) {
                this.LJFF = false;
                C1830160xcJ.LIZ("bubble", this.LIZJ);
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility != null) {
                    mPFHomeTabBubbleAbility.Bh1(this.LIZJ);
                }
            }
            C1120910fAM c1120910fAM = (C1120910fAM) linkedList.peek();
            if (c1120910fAM != null) {
                jLIZLLL = c1120910fAM.LIZLLL();
            } else {
                jLIZLLL = 0;
            }
            if (jLIZJ >= jLIZLLL) {
                C1120910fAM c1120910fAM2 = (C1120910fAM) linkedList.poll();
                if (c1120910fAM2 != null) {
                    iLJ = c1120910fAM2.LJ();
                }
                Lazy lazy = PadTopicTabDataManager.LIZ;
                PadTopicTabDataManager.LIZJ(iLJ, this.LIZJ);
            }
        }
    }

    public PadTabBubbleTimeManager(String tabId, C1FFA c1ffa) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZJ = tabId;
        this.LIZLLL = c1ffa;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 249));
    }
}
