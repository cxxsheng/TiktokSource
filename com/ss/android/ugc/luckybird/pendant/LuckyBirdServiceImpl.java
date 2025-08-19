package com.ss.android.ugc.luckybird.pendant;

import X.C0WDB;
import X.C1132320fSl;
import X.C1132890fTg;
import X.C1132990fTq;
import X.C1133000fTr;
import X.C1133020fTt;
import X.C1133050fTw;
import X.C1133640fUt;
import X.C1133650fUu;
import X.C1133670fUw;
import X.C1133690fUy;
import X.C1133720fV1;
import X.C1134280fVv;
import X.C1134290fVw;
import X.C1134300fVx;
import X.C1134320fVz;
import X.C1134350fW2;
import X.C1134360fW3;
import X.C1134380fW5;
import X.C1134440fWB;
import X.C1134720fWd;
import X.C1134810fWm;
import X.C1134920fWx;
import X.C1135430fXm;
import X.C1135710fYE;
import X.C1136160fYx;
import X.C1136450fZQ;
import X.C1137120faV;
import X.C1137150faY;
import X.C1137170faa;
import X.C1137290fam;
import X.C1137320fap;
import X.C1137350fas;
import X.C1137370fau;
import X.C1137390faw;
import X.C1179530ggu;
import X.InterfaceC1106450en2;
import X.InterfaceC1134780fWj;
import X.InterfaceC1137420faz;
import X.InterfaceC1141750fhy;
import X.InterfaceC1181330gjo;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.PendantAnimationViewType;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.SourceType;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.TaskDataModel;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.luckybird.api.ILuckybirdService;
import com.ss.android.ugc.luckybird.function.AdCoinTaskManager;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.luckybird.pendant.core.view.material.element.FormatTextView;
import com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl;
import com.ss.android.ugc.luckybird.pendant.service.NewPendantFeedComponent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS93S1300000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes19.dex */
public final class LuckyBirdServiceImpl implements ILuckybirdService {
    public static final C1134920fWx LIZ = new C1134920fWx();
    public static volatile LuckyBirdServiceImpl LIZIZ;

    public static LuckyBirdServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (LuckyBirdServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LuckyBirdServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final boolean LJIIIZ() {
        return C1137120faV.LIZ;
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final boolean LIZJ() {
        IncentivePendantPresenter.LIZ.getClass();
        return IncentivePendantPresenter.LJIIJJI();
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final C1134720fWd LJIIIIZZ() {
        IncentivePendantPresenter.LIZ.getClass();
        return IncentivePendantPresenter.LJIIJ();
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJIILL() {
        ConcurrentHashMap<SourceType, InterfaceC1137420faz> concurrentHashMap = TaskDataModel.LIZ;
        TaskDataModel.LIZJ(SourceType.COLD_START, "COLD_START");
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final float getPendantOriginTopMargin() {
        IncentivePendantPresenter.LIZ.getClass();
        MainPendantView mainPendantView = IncentivePendantPresenter.LIZIZ;
        if (mainPendantView != null) {
            return mainPendantView.getPendantOriginTopMargin();
        }
        return 0.0f;
    }

    public static ILuckybirdService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILuckybirdService.class, false);
        if (serviceFromMap != null) {
            return (ILuckybirdService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final boolean LJIJJLI() {
        if (ABManager.getInstance().getIntValue(true, "new_pendant_opt", 31744, 0) == 0 && !C1137120faV.LIZ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final Pair<Integer, String> LJIILJJIL() {
        Integer currentCountDownViewRemainTime;
        IncentivePendantPresenter.LIZ.getClass();
        MainPendantView mainPendantView = IncentivePendantPresenter.LIZIZ;
        if (mainPendantView != null) {
            currentCountDownViewRemainTime = mainPendantView.getCurrentCountDownViewRemainTime();
        } else {
            currentCountDownViewRemainTime = null;
        }
        Pair<Integer, String> pair = new Pair<>(currentCountDownViewRemainTime, C1136160fYx.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBoxVideoTaskData ");
        sb.append(pair);
        C1137170faa.LIZ(4, "LuckyBirdServiceImpl", StringBuilderCache.release(sb));
        return pair;
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJIILLIIL(InterfaceC1106450en2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        boolean z = PlayVideoTask.LJIIIIZZ;
        CopyOnWriteArrayList<InterfaceC1106450en2> copyOnWriteArrayList = PlayVideoTask.LJIIJ;
        if (copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.remove(listener);
        }
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJIL(Aweme aweme) {
        if (LJIJJLI()) {
            C1137170faa.LIZ(4, "LuckyBirdServiceImpl", "updateDetailAwemeChanged return due old pendant");
        } else {
            NewPendantFeedComponent.l.getClass();
            C1134440fWB.LIZLLL(aweme);
        }
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJIJI(InterfaceC1106450en2 listener) {
        PlayVideoTask playVideoTask;
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<InterfaceC1106450en2> copyOnWriteArrayList = PlayVideoTask.LJIIJ;
        if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
        InterfaceC1134780fWj interfaceC1134780fWjLIZ = C1137150faY.LIZ();
        IBaseTask iBaseTaskLIZ = null;
        if (interfaceC1134780fWjLIZ != null) {
            iBaseTaskLIZ = interfaceC1134780fWjLIZ.LIZ();
        }
        if ((iBaseTaskLIZ instanceof PlayVideoTask) && (playVideoTask = (PlayVideoTask) iBaseTaskLIZ) != null) {
            C1137320fap c1137320fap = playVideoTask.LJFF;
            if (c1137320fap != null && c1137320fap.LIZJ()) {
                listener.onStart();
                return;
            } else {
                listener.onPause();
                return;
            }
        }
        C1137170faa.LIZ(4, "LuckyBirdServiceImpl", "下滑任务，会导致不计时，保持跟线上框架现状，后续修复");
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void init(int i) {
        if (!C1137120faV.LIZ && ABManager.getInstance().getIntValue(true, "new_pendant_opt", 31744, 0) == i && i != 0) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" met init optValue: ");
            sb.append(i);
            campaignLogger.i("LuckyBirdServiceImpl", StringBuilderCache.release(sb));
            C1179530ggu.LIZ.post(new Runnable() { // from class: X.0esy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1137120faV.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                }
            });
        }
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJI(Object obj) {
        final C1133650fUu c1133650fUu;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateProcessBarData ");
        sb.append(obj);
        C1137170faa.LIZ(4, "LuckyBirdServiceImpl", StringBuilderCache.release(sb));
        C1134360fW3 c1134360fW3 = C1134360fW3.LIZ;
        if (obj instanceof C1133650fUu) {
            c1133650fUu = (C1133650fUu) obj;
        } else {
            c1133650fUu = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("1updateProcessBarData ");
        sb2.append(c1133650fUu);
        C1137170faa.LIZ(4, "DefaultPendantTaskDataSources", StringBuilderCache.release(sb2));
        final PendantDataSourceForDylite pendantDataSourceForDylite = C1134360fW3.LIZLLL;
        pendantDataSourceForDylite.getClass();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("1updateProcessBarData ");
        sb3.append(c1133650fUu);
        C1137170faa.LIZ(4, "PendantDataSourceForDylite", StringBuilderCache.release(sb3));
        C1179530ggu.LIZ.post(new Runnable() { // from class: com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite$updateProcessBarData$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!C1137120faV.LIZ) {
                    C1137170faa.LIZ(4, "PendantDataSourceForDylite", "updateProcessBarData: has not init");
                } else {
                    PendantDataSourceForDylite pendantDataSourceForDylite2 = pendantDataSourceForDylite;
                    pendantDataSourceForDylite2.LIZLLL(c1133650fUu, new ALambdaS909S0100000_25(pendantDataSourceForDylite2, 274));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJIIJ(String content) {
        String strLJII;
        C1133690fUy c1133690fUy;
        C1134280fVv c1134280fVvLIZJ;
        C1134320fVz c1134320fVzLIZLLL;
        C1134380fW5 c1134380fW5LJFF;
        C1133690fUy c1133690fUy2;
        Intrinsics.checkNotNullParameter(content, "content");
        IncentivePendantPresenter.LIZ.getClass();
        MainPendantView mainPendantView = IncentivePendantPresenter.LIZIZ;
        if (mainPendantView != null) {
            C1134720fWd c1134720fWd = mainPendantView.f14049m;
            if (c1134720fWd != null && (c1133690fUy2 = c1134720fWd.LIZ) != null) {
                strLJII = c1133690fUy2.LJII();
            } else {
                strLJII = null;
            }
            if (Intrinsics.areEqual(strLJII, "task_system")) {
                FormatTextView formatTextView = mainPendantView.Q;
                if (formatTextView != null) {
                    formatTextView.i.setText(content);
                }
                C1134720fWd c1134720fWd2 = mainPendantView.f14049m;
                if (c1134720fWd2 != null && (c1133690fUy = c1134720fWd2.LIZ) != null && (c1134280fVvLIZJ = c1133690fUy.LIZJ()) != null && (c1134320fVzLIZLLL = c1134280fVvLIZJ.LIZLLL()) != null && (c1134380fW5LJFF = c1134320fVzLIZLLL.LJFF()) != null) {
                    c1134380fW5LJFF.LJIJ(content);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJIIJJI(String content) {
        String strLJII;
        C1133690fUy c1133690fUy;
        C1134290fVw c1134290fVwLJFF;
        C1134300fVx c1134300fVxLIZJ;
        C1134380fW5 c1134380fW5LJFF;
        C1133690fUy c1133690fUy2;
        Intrinsics.checkNotNullParameter(content, "content");
        IncentivePendantPresenter.LIZ.getClass();
        MainPendantView mainPendantView = IncentivePendantPresenter.LIZIZ;
        if (mainPendantView != null) {
            C1134720fWd c1134720fWd = mainPendantView.f14049m;
            if (c1134720fWd != null && (c1133690fUy2 = c1134720fWd.LIZ) != null) {
                strLJII = c1133690fUy2.LJII();
            } else {
                strLJII = null;
            }
            if (Intrinsics.areEqual(strLJII, "task_system")) {
                FormatTextView formatTextView = mainPendantView.C;
                if (formatTextView != null) {
                    formatTextView.i.setText(content);
                }
                C1134720fWd c1134720fWd2 = mainPendantView.f14049m;
                if (c1134720fWd2 != null && (c1133690fUy = c1134720fWd2.LIZ) != null && (c1134290fVwLJFF = c1133690fUy.LJFF()) != null && (c1134300fVxLIZJ = c1134290fVwLJFF.LIZJ()) != null && (c1134380fW5LJFF = c1134300fVxLIZJ.LJFF()) != null) {
                    c1134380fW5LJFF.LJIJ(content);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LIZLLL(C1132320fSl c1132320fSl) {
        Object obj;
        Object obj2;
        C1133670fUw c1133670fUw;
        C1134350fW2 c1134350fW2LJ;
        C1133640fUt c1133640fUt;
        C1133000fTr c1133000fTrLJ;
        C1133650fUu c1133650fUu;
        C1132990fTq c1132990fTqLJIJI;
        C1133000fTr c1133000fTrLJ2;
        Object obj3 = null;
        if (!(c1132320fSl instanceof C1132320fSl)) {
            c1132320fSl = null;
        }
        C1137290fam c1137290fam = (C1137290fam) ((LinkedHashMap) C1134360fW3.LIZIZ).get("COLD_START");
        if (c1137290fam != null) {
            C1137350fas c1137350fas = c1137290fam.LIZJ;
            if (c1137350fas != null) {
                obj = c1137350fas.LIZJ;
            } else {
                obj = null;
            }
            if (c1132320fSl != null) {
                if (obj instanceof C1133650fUu) {
                    C1133650fUu c1133650fUu2 = (C1133650fUu) obj;
                    c1133650fUu2.LJJIJLIJ(c1132320fSl.LIZIZ());
                    c1133650fUu2.LJJIJL(c1132320fSl.LIZ());
                    C1137170faa.LIZ(4, "AdCoinTaskManager", "update processbar data for ad coin");
                    C1137290fam c1137290famLIZ = c1137290fam.LIZ();
                    C1137350fas c1137350fas2 = c1137290famLIZ.LIZJ;
                    if (c1137350fas2 != null) {
                        obj3 = c1137350fas2.LIZJ;
                    }
                    if ((obj3 instanceof C1133650fUu) && (c1133650fUu = (C1133650fUu) obj3) != null && (c1132990fTqLJIJI = c1133650fUu.LJIJI()) != null && (c1133000fTrLJ2 = c1132990fTqLJIJI.LJ()) != null) {
                        C1133020fTt c1133020fTtLJFF = c1133000fTrLJ2.LJFF();
                        if (c1133020fTtLJFF != null) {
                            c1133020fTtLJFF.LJIIIZ();
                        }
                        c1133000fTrLJ2.LJIIIIZZ();
                    }
                    AdCoinTaskManager.LIZ(c1137290famLIZ);
                    return;
                }
                if (obj instanceof C1133640fUt) {
                    C1133640fUt c1133640fUt2 = (C1133640fUt) obj;
                    c1133640fUt2.LJJII(c1132320fSl.LIZIZ());
                    c1133640fUt2.LJJIFFI(c1132320fSl.LIZ());
                    C1137170faa.LIZ(4, "AdCoinTaskManager", "update done/read data for ad coin");
                    C1137290fam c1137290famLIZ2 = c1137290fam.LIZ();
                    C1137350fas c1137350fas3 = c1137290famLIZ2.LIZJ;
                    if (c1137350fas3 != null) {
                        obj3 = c1137350fas3.LIZJ;
                    }
                    if ((obj3 instanceof C1133640fUt) && (c1133640fUt = (C1133640fUt) obj3) != null) {
                        C1132990fTq c1132990fTqLJIILIIL = c1133640fUt.LJIILIIL();
                        if (c1132990fTqLJIILIIL != null && (c1133000fTrLJ = c1132990fTqLJIILIIL.LJ()) != null) {
                            C1133020fTt c1133020fTtLJFF2 = c1133000fTrLJ.LJFF();
                            if (c1133020fTtLJFF2 != null) {
                                c1133020fTtLJFF2.LJIIIZ();
                            }
                            c1133000fTrLJ.LJIIIIZZ();
                        }
                        c1133640fUt.LJJIII();
                    }
                    AdCoinTaskManager.LIZ(c1137290famLIZ2);
                    return;
                }
                if (obj instanceof C1133670fUw) {
                    C1133670fUw c1133670fUw2 = (C1133670fUw) obj;
                    c1133670fUw2.LIZLLL(C1132890fTg.LJ(c1132320fSl.LIZIZ()));
                    c1133670fUw2.LIZJ(c1132320fSl.LIZ());
                    C1137170faa.LIZ(4, "AdCoinTaskManager", "update done/read data for ad coin");
                    C1137290fam c1137290famLIZ3 = c1137290fam.LIZ();
                    C1137350fas c1137350fas4 = c1137290famLIZ3.LIZJ;
                    if (c1137350fas4 != null) {
                        obj2 = c1137350fas4.LIZJ;
                    } else {
                        obj2 = null;
                    }
                    if ((obj2 instanceof C1133670fUw) && (c1133670fUw = (C1133670fUw) obj2) != null) {
                        C1133690fUy c1133690fUyLIZIZ = c1133670fUw.LIZIZ();
                        if (c1133690fUyLIZIZ != null && (c1134350fW2LJ = c1133690fUyLIZIZ.LJ()) != null) {
                            C1133050fTw c1133050fTwLJFF = c1134350fW2LJ.LJFF();
                            if (c1133050fTwLJFF != null) {
                                c1133050fTwLJFF.LIZJ();
                            }
                            c1134350fW2LJ.LJIIJJI(null);
                        }
                        c1133670fUw.LJ(0);
                    }
                    AdCoinTaskManager.LIZ(c1137290famLIZ3);
                    return;
                }
                C1137170faa.LIZ(4, "AdCoinTaskManager", "has not data return");
            }
        }
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJIJJ(String str, boolean z) {
        IncentivePendantPresenter.LIZ.getClass();
        if (z) {
            InterfaceC1134780fWj interfaceC1134780fWjLIZ = C1137150faY.LIZ();
            if (interfaceC1134780fWjLIZ != null) {
                interfaceC1134780fWjLIZ.LJ(str);
                return;
            }
            return;
        }
        InterfaceC1134780fWj interfaceC1134780fWjLIZ2 = C1137150faY.LIZ();
        if (interfaceC1134780fWjLIZ2 == null) {
            return;
        }
        interfaceC1134780fWjLIZ2.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJIILIIL(FragmentActivity fragmentActivity, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if ((fragmentActivity instanceof InterfaceC1181330gjo) && scene.length() == 0) {
            LuckyPageSceneServiceImpl luckyPageSceneServiceImpl = LuckyPageSceneServiceImpl.LIZ;
            String strN = ISearchService.Companion.LIZ(ISearchService.LIZ).n();
            if (strN == null) {
                strN = "";
            }
            luckyPageSceneServiceImpl.getClass();
            LuckyPageSceneServiceImpl.LJIIJJI(fragmentActivity, strN);
            return;
        }
        LuckyPageSceneServiceImpl.LIZ.getClass();
        LuckyPageSceneServiceImpl.LJIIJJI(fragmentActivity, scene);
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final <T extends C0WDB> T LJFF(Class<T> clazz, boolean z) {
        T t2;
        C0WDB c0wdb;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C1134920fWx c1134920fWx = LIZ;
        c1134920fWx.getClass();
        try {
            c0wdb = c1134920fWx.LIZ.get(clazz);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.api.abi6", "q", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (c0wdb instanceof C0WDB) {
            t2 = (T) c0wdb;
            if (t2 != null) {
                return t2;
            }
        } else {
            t2 = null;
        }
        if (z && Intrinsics.areEqual(clazz, InterfaceC1141750fhy.class)) {
            IncentivePendantPresenter.LIZ.getClass();
            MainPendantView mainPendantView = IncentivePendantPresenter.LIZIZ;
            if ((mainPendantView instanceof View) && mainPendantView != null) {
                C1136450fZQ c1136450fZQ = new C1136450fZQ(mainPendantView);
                C1134920fWx c1134920fWx2 = LIZ;
                c1134920fWx2.getClass();
                c1134920fWx2.LIZ.put(clazz, c1136450fZQ);
                return c1136450fZQ;
            }
            return t2;
        }
        return t2;
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJII(String str, String str2, boolean z) {
        C1136160fYx.LIZ(str, str2, z);
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJIIL(String str, float f, boolean z) {
        boolean z2 = true;
        if (str != null && str.length() != 0) {
            z2 = z;
        } else {
            f += UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            z = false;
        }
        C1137170faa.LIZ(4, "LuckyBirdServiceImpl", "1onSkyLightHeightChanged newHeight:" + f + ", newRecover" + z + ", needLimitHeight" + z2);
        IncentivePendantPresenter.LIZ.getClass();
        MainPendantView mainPendantView = IncentivePendantPresenter.LIZIZ;
        if (mainPendantView != null) {
            mainPendantView.T2(f, z, z2);
        }
    }

    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJIIZILJ(String scene, C1134720fWd uiData, Function0<Unit> function0) {
        Object next;
        C1135710fYE c1135710fYE;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        IncentivePendantPresenter incentivePendantPresenter = IncentivePendantPresenter.LIZ;
        uiData.LIZJ = true;
        List<C1134810fWm> list = uiData.LIZIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1134810fWm) next).LIZ == PendantAnimationViewType.CENTER_LOTTIE.getViewType()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1134810fWm c1134810fWm = (C1134810fWm) next;
            if (c1134810fWm != null && (c1135710fYE = c1134810fWm.LIZIZ) != null) {
                c1135710fYE.LJFF = false;
            }
        }
        incentivePendantPresenter.getClass();
        IncentivePendantPresenter.LJIIZILJ(scene, uiData, function0);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.luckybird.api.ILuckybirdService
    public final void LJIJ(String scene, C1134720fWd uiData, Function0<Unit> function0) {
        C1137290fam c1137290fam;
        Object obj;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        if (LJIJJLI()) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (!C1137120faV.LIZ) {
            ALog.i("LuckyBirdServiceImpl", "fusion pendant is not created post action to task");
            ALambdaS93S1300000_25 aLambdaS93S1300000_25 = new ALambdaS93S1300000_25(this, (LuckyBirdServiceImpl) scene, (String) uiData, (C1134720fWd) function0, (Function0<Unit>) 5);
            LinkedList linkedList = (LinkedList) C1135430fXm.LIZ;
            if (!linkedList.contains(aLambdaS93S1300000_25)) {
                linkedList.offer(aLambdaS93S1300000_25);
                return;
            }
            return;
        }
        C1134360fW3 c1134360fW3 = C1134360fW3.LIZ;
        C1137290fam c1137290fam2 = (C1137290fam) ((LinkedHashMap) C1134360fW3.LIZIZ).get("COLD_START");
        if (c1137290fam2 != null) {
            c1137290fam = c1137290fam2.LIZ();
            C1137350fas c1137350fas = c1137290fam.LIZJ;
            if (c1137350fas != null) {
                C1137350fas c1137350fas2 = c1137290fam2.LIZJ;
                if (c1137350fas2 != null) {
                    obj = c1137350fas2.LIZJ;
                } else {
                    obj = null;
                }
                c1137350fas.LIZJ = C1133720fV1.LIZ(uiData, obj);
            }
            C1137350fas c1137350fas3 = c1137290fam.LIZJ;
            if (c1137350fas3 != null) {
                c1137350fas3.LJFF = null;
            }
        } else {
            C1137390faw c1137390faw = new C1137390faw(null, "1478");
            C1137370fau c1137370fau = new C1137370fau(C1134360fW3.LIZJ, null);
            C1133670fUw c1133670fUwLIZ = C1133720fV1.LIZ(uiData, null);
            IncentivePendantPresenter.LIZ.getClass();
            c1137290fam = new C1137290fam(c1137390faw, c1137370fau, new C1137350fas(null, null, c1133670fUwLIZ, Boolean.valueOf(IncentivePendantPresenter.LJI), "cold_start", null));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C1134360fW3.LJ.getClass();
            TaskDataModel.LIZ(c1137290fam);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
