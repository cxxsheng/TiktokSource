package com.ss.android.ugc.aweme.feed.pause_mode.framework.feed;

import X.C03XW;
import X.C03XX;
import X.C857320XdP;
import X.C857350XdS;
import X.C900603Xd;
import X.C901703Xo;
import X.C901903Xq;
import X.C918503bg;
import X.C918603bh;
import X.InterfaceC1400190mQo;
import X.InterfaceC1659530tB6;
import Y.AComparatorS55S0000000_1;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModePriority;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeShowCount;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS990S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes12.dex */
public final class FeedPauseModeModulesManager implements InterfaceC1400190mQo {
    public final InterfaceC1659530tB6 LIZ;
    public final Lazy LIZIZ;
    public List<C918503bg> LIZJ;
    public VideoItemParams LIZLLL;
    public View LJ;
    public View LJFF;
    public final Lazy LJI;

    public final C03XW LJI() {
        return (C03XW) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1400190mQo
    public final void release() {
        this.LIZLLL = null;
        this.LIZJ = null;
        this.LJFF = null;
        this.LJ = null;
        C857320XdP.LIZ.getClass();
        C857320XdP.LJI = null;
    }

    @Override // X.InterfaceC1400190mQo
    public final void LJFF() {
        FragmentActivity fragmentActivity;
        QArchLiveData<C901703Xo> qArchLiveData;
        QArchLiveData<C901703Xo> qArchLiveData2;
        Fragment fragmentP = this.LIZ.getFragmentP();
        if (fragmentP == null) {
            return;
        }
        Activity activityP = this.LIZ.getActivityP();
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            C03XW c03xwLJI = LJI();
            if (c03xwLJI != null && (qArchLiveData2 = c03xwLJI.c) != null) {
                qArchLiveData2.observe(fragmentP, new C900603Xd(new ALambdaS474S0200000_1(this, fragmentActivity, 19)));
            }
            C03XW c03xwLJI2 = LJI();
            if (c03xwLJI2 != null && (qArchLiveData = c03xwLJI2.b) != null) {
                qArchLiveData.observe(fragmentP, new C900603Xd(new ALambdaS474S0200000_1(this, fragmentActivity, 20)));
            }
            C857320XdP c857320XdP = C857320XdP.LIZ;
            ALambdaS990S0100000_1 aLambdaS990S0100000_1 = new ALambdaS990S0100000_1(this, 2);
            c857320XdP.getClass();
            C857320XdP.LJI = aLambdaS990S0100000_1;
        }
    }

    @Override // X.InterfaceC1400190mQo
    public final boolean LJIIL() {
        List<C918503bg> list;
        if (this.LIZLLL != null && (list = this.LIZJ) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            for (C918503bg c918503bg : list) {
                C03XX c03xx = c918503bg.LIZLLL;
                if (c03xx != null && c03xx.LJIIL()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("interceptResume = ");
                    sb.append(c918503bg.LIZJ.getValue());
                    String msg = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    CrashlyticsWrapper.log(4, "FeedPauseMode", msg);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1400190mQo
    public final void LIZ() {
        List<C918503bg> list;
        QArchLiveData<C901703Xo> qArchLiveData;
        QArchLiveData<C901703Xo> qArchLiveData2;
        QArchLiveData<C901703Xo> qArchLiveData3;
        if (this.LIZLLL != null && (list = this.LIZJ) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C918503bg c918503bg = (C918503bg) obj;
                if (c918503bg.LJI && !c918503bg.LJII) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C918503bg c918503bg2 = (C918503bg) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hideModulesDirectly = ");
                sb.append(c918503bg2.LIZJ.getValue());
                C901903Xq.LIZ(StringBuilderCache.release(sb));
                c918503bg2.LJII = true;
                C901703Xo c901703Xo = new C901703Xo(false, c918503bg2, this.LIZLLL, false, "temporarily");
                int i = C918603bh.LIZ[c918503bg2.position().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            C03XW c03xwLJI = LJI();
                            if (c03xwLJI != null && (qArchLiveData = c03xwLJI.c) != null) {
                                qArchLiveData.setValue(c901703Xo);
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        C03XW c03xwLJI2 = LJI();
                        if (c03xwLJI2 != null && (qArchLiveData2 = c03xwLJI2.b) != null) {
                            qArchLiveData2.setValue(c901703Xo);
                        }
                    }
                } else {
                    C03XW c03xwLJI3 = LJI();
                    if (c03xwLJI3 != null && (qArchLiveData3 = c03xwLJI3.a) != null) {
                        qArchLiveData3.setValue(c901703Xo);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1400190mQo
    public final void LIZIZ() {
        List<C918503bg> list;
        QArchLiveData<C901703Xo> qArchLiveData;
        QArchLiveData<C901703Xo> qArchLiveData2;
        QArchLiveData<C901703Xo> qArchLiveData3;
        if (this.LIZLLL != null && (list = this.LIZJ) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C918503bg) obj).LJII) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C918503bg c918503bg = (C918503bg) it.next();
                C901703Xo c901703Xo = new C901703Xo(true, c918503bg, this.LIZLLL, false, "temporarily");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showModulesDirectly = ");
                sb.append(c918503bg.LIZJ.getValue());
                C901903Xq.LIZ(StringBuilderCache.release(sb));
                int i = C918603bh.LIZ[c918503bg.position().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            C03XW c03xwLJI = LJI();
                            if (c03xwLJI != null && (qArchLiveData3 = c03xwLJI.c) != null) {
                                qArchLiveData3.setValue(c901703Xo);
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        C03XW c03xwLJI2 = LJI();
                        if (c03xwLJI2 != null && (qArchLiveData2 = c03xwLJI2.b) != null) {
                            qArchLiveData2.setValue(c901703Xo);
                        }
                    }
                } else {
                    C03XW c03xwLJI3 = LJI();
                    if (c03xwLJI3 != null && (qArchLiveData = c03xwLJI3.a) != null) {
                        qArchLiveData.setValue(c901703Xo);
                    }
                }
                c918503bg.LJII = false;
            }
        }
    }

    @Override // X.InterfaceC1400190mQo
    public final void LIZJ() {
        Context contextP;
        int iIntValue;
        int iIntValue2;
        if (this.LIZJ != null || (contextP = this.LIZ.getContextP()) == null) {
            return;
        }
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_pause_mode_framework_service_IFeedPauseModeBizModuleFactory = MonsterSingleTon.com_ss_android_ugc_aweme_feed_pause_mode_framework_service_IFeedPauseModeBizModuleFactory(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_pause_mode_framework_service_IFeedPauseModeBizModuleFactory, "getServices(...)");
        Sequence map = SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(setCom_ss_android_ugc_aweme_feed_pause_mode_framework_service_IFeedPauseModeBizModuleFactory), new ALambdaS885S0100000_1(this, 162)), AFLambdaS353S0000000_1.get$arr$(248));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : map) {
            IFeedPauseModeBizModule.PositionType positionTypePosition = ((IFeedPauseModeBizModule) obj).position();
            Object arrayList = linkedHashMap.get(positionTypePosition);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(positionTypePosition, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Iterable) ((Map.Entry) it.next()).getValue()).iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    IFeedPauseModeBizModule iFeedPauseModeBizModule = (IFeedPauseModeBizModule) next;
                    Map<String, Integer> map2 = FeedPauseModePriority.LIZ;
                    Integer num = (Integer) ((Map) FeedPauseModePriority.LIZIZ.getValue()).get(iFeedPauseModeBizModule.name().getValue());
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getPriority: module: ");
                    sb.append(iFeedPauseModeBizModule.name().getValue());
                    sb.append(", priority: ");
                    sb.append(iIntValue);
                    C901903Xq.LIZ(StringBuilderCache.release(sb));
                    do {
                        Object next2 = it2.next();
                        IFeedPauseModeBizModule iFeedPauseModeBizModule2 = (IFeedPauseModeBizModule) next2;
                        Map<String, Integer> map3 = FeedPauseModePriority.LIZ;
                        Integer num2 = (Integer) ((Map) FeedPauseModePriority.LIZIZ.getValue()).get(iFeedPauseModeBizModule2.name().getValue());
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getPriority: module: ");
                        sb2.append(iFeedPauseModeBizModule2.name().getValue());
                        sb2.append(", priority: ");
                        sb2.append(iIntValue2);
                        C901903Xq.LIZ(StringBuilderCache.release(sb2));
                        if (iIntValue < iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it2.hasNext());
                }
                if (next != null) {
                    arrayList2.add(next);
                }
            }
        }
        List<IFeedPauseModeBizModule> listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS55S0000000_1(20)), ((Number) FeedPauseModeShowCount.LIZ.getValue()).intValue());
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
        for (IFeedPauseModeBizModule iFeedPauseModeBizModule3 : listTake) {
            C918503bg c918503bg = new C918503bg(iFeedPauseModeBizModule3, contextP);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("registerModule: module: ");
            sb3.append(iFeedPauseModeBizModule3.name().getValue());
            C901903Xq.LIZ(StringBuilderCache.release(sb3));
            if (iFeedPauseModeBizModule3.position() == IFeedPauseModeBizModule.PositionType.BOTTOM_TAB) {
                C857320XdP c857320XdP = C857320XdP.LIZ;
                String bizId = iFeedPauseModeBizModule3.name().getValue();
                c857320XdP.getClass();
                Intrinsics.checkNotNullParameter(bizId, "bizId");
                C857320XdP.LIZJ = bizId;
                C857320XdP.LIZLLL = C857350XdS.LJFF.get(bizId);
                Keva keva = C857320XdP.LIZIZ;
                String string = keva.getString("key_last_bottom_tab_module", "");
                if (!TextUtils.isEmpty(string) && !Intrinsics.areEqual(string, bizId)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("key_setting_switch_business_");
                    sb4.append(string);
                    keva.storeBoolean(StringBuilderCache.release(sb4), true);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("key_close_times_business_");
                    sb5.append(string);
                    keva.storeInt(StringBuilderCache.release(sb5), 0);
                }
            }
            arrayList3.add(c918503bg);
        }
        this.LIZJ = CollectionsKt___CollectionsKt.toList(arrayList3);
    }

    public FeedPauseModeModulesManager(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = feedContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 208));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 207));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    @Override // X.InterfaceC1400190mQo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r25) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeModulesManager.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.InterfaceC1400190mQo
    public final void LJ(String method, boolean z) {
        String desc;
        boolean z2;
        QArchLiveData<C901703Xo> qArchLiveData;
        QArchLiveData<C901703Xo> qArchLiveData2;
        QArchLiveData<C901703Xo> qArchLiveData3;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(method, "method");
        if (this.LIZLLL == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideModules: showingData = ");
        VideoItemParams videoItemParams = this.LIZLLL;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(", closeMethod = ");
        sb.append(method);
        sb.append(", withAnimation = ");
        sb.append(z);
        C901903Xq.LIZ(StringBuilderCache.release(sb));
        List<C918503bg> list = this.LIZJ;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C918503bg) obj).LJI) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C918503bg c918503bg = (C918503bg) it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hide = ");
                sb2.append(c918503bg.LIZJ.getValue());
                C901903Xq.LIZ(StringBuilderCache.release(sb2));
                c918503bg.LJI = false;
                if (c918503bg.LJII) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                C901703Xo c901703Xo = new C901703Xo(false, c918503bg, this.LIZLLL, z2, method);
                c918503bg.LJII = false;
                int i = C918603bh.LIZ[c918503bg.position().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            C03XW c03xwLJI = LJI();
                            if (c03xwLJI != null && (qArchLiveData = c03xwLJI.c) != null) {
                                qArchLiveData.setValue(c901703Xo);
                            }
                            VideoItemParams videoItemParams2 = this.LIZLLL;
                            if (videoItemParams2 != null) {
                                FeedPauseModeMobHelper.LIZJ(this.LIZ.getFeedParamP().getEventType(), videoItemParams2.getAweme(), c918503bg.LIZJ.getValue(), method, new ALambdaS526S0200000_1(c918503bg, videoItemParams2, 29));
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        C03XW c03xwLJI2 = LJI();
                        if (c03xwLJI2 != null && (qArchLiveData2 = c03xwLJI2.b) != null) {
                            qArchLiveData2.setValue(c901703Xo);
                        }
                    }
                } else {
                    C03XW c03xwLJI3 = LJI();
                    if (c03xwLJI3 != null && (qArchLiveData3 = c03xwLJI3.a) != null) {
                        qArchLiveData3.setValue(c901703Xo);
                    }
                }
            }
        }
        this.LIZLLL = null;
    }
}
