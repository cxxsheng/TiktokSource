package com.ss.android.ugc.aweme.im.component;

import X.AbstractC2209641BTj;
import X.C01BA;
import X.C1021840caZ;
import X.C1022560cbj;
import X.C1022570cbk;
import X.C154M;
import X.C157A;
import X.C1867430yaQ;
import X.C1919320zw7;
import X.C196100iS;
import X.C205075156g;
import X.C205092156x;
import X.C2209831BUc;
import X.C2248231CsM;
import X.C2248251CsO;
import X.C232000oF;
import X.C788130Up6;
import X.InterfaceC1021830caY;
import X.InterfaceC1340580ksf;
import X.InterfaceC2248101Cs9;
import X.InterfaceC2248261CsP;
import X.InterfaceC2248271CsQ;
import X.InterfaceC769202sh;
import X.ThreadFactoryC1251870iZa;
import Y.ACallableS428S0100000_41;
import Y.ACallableS434S0100000_48;
import Y.AContinuationS0S0114100_48;
import Y.AContinuationS13S0001000_48;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notice.api.count.NoticeCountService;
import com.ss.android.ugc.aweme.notice.api.count.biz.IMessageTabDotBizFactory;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.search.widget.service.DySearchWidgetServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS51S0200100_48;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class MessageTabDotHelperNew implements InterfaceC2248101Cs9 {
    public final AbsFragment a;
    public volatile boolean b;
    public int c;
    public Map<Integer, Integer> d;
    public boolean e;
    public volatile boolean f;
    public final NoticeCountService g;
    public boolean h;
    public final Lazy i;
    public final CopyOnWriteArrayList<Integer> j;
    public long k;
    public final Function1<Integer, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<Integer, Unit> f10562m;
    public final Function1<Integer, Unit> n;
    public final Function1<Integer, Unit> o;

    @Override // X.InterfaceC2248101Cs9
    public final void register() {
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC2248101Cs9
    public final void unregister() {
        EventBusWrapper.unregister(this);
    }

    public final boolean isViewValid() {
        AbsFragment absFragment = this.a;
        if ((absFragment instanceof AbsFragment) && absFragment != null) {
            return absFragment.isViewValid();
        }
        return false;
    }

    @Override // X.InterfaceC2248101Cs9
    public final void Lm0() {
        if (!isViewValid()) {
            return;
        }
        this.e = false;
        C2209831BUc.LIZLLL("NOTIFICATION", "", false, null);
    }

    public final void LIZLLL() {
        if (C232000oF.LIZ()) {
            Task.call(new ACallableS434S0100000_48(this, 6), Task.BACKGROUND_EXECUTOR);
        } else if (C01BA.LIZ()) {
            Task.call(new ACallableS434S0100000_48(this, 7));
        } else {
            LJ();
        }
    }

    public final void LJ() {
        long j;
        int noticeUnReadCount = this.g.getNoticeUnReadCount("MessageTabDotHelperNew#logFirstMessageNoticeShowOrigin");
        if (noticeUnReadCount > this.c) {
            this.b = false;
        }
        this.c = noticeUnReadCount;
        if (this.b) {
            return;
        }
        if (this.f) {
            this.f = false;
            j = 1000;
        } else {
            j = 0;
        }
        if (noticeUnReadCount > 0 || this.g.hasNewDotNotification()) {
            Task.delay(j).continueWith(new AContinuationS13S0001000_48(noticeUnReadCount, 1), MobClickHelper.getExecutorService());
            this.b = true;
        }
    }

    @Override // X.InterfaceC2248101Cs9
    public final void NI0() {
        C157A.LIZIZ("Hide notification dot");
        if (!isViewValid()) {
            return;
        }
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        C2209831BUc.LIZLLL("NOTIFICATION", "", false, this.l);
        if (NoticeManager.LJIIIIZZ(0)) {
            NoticeManager.LIZ("MessageTabDotHelperNew_hideNotificationDot", 0);
        }
    }

    public final void LJIIIZ() {
        String strSc;
        C157A.LIZIZ("Show notification dot");
        if (!isViewValid()) {
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            NI0();
            return;
        }
        if (this.g.getNoticeUnReadCount("MessageTabDotHelperNew#showNotificationDot") > 0) {
            NI0();
            return;
        }
        AbstractC2209641BTj abstractC2209641BTj = (AbstractC2209641BTj) this.i.getValue();
        if (abstractC2209641BTj != null) {
            strSc = abstractC2209641BTj.sc();
        } else {
            strSc = null;
        }
        if (TextUtils.equals("NOTIFICATION", strSc)) {
            return;
        }
        LIZLLL();
        if (!C2209831BUc.LJIILJJIL("NOTIFICATION")) {
            C205092156x.LIZ("yellow_dot");
        }
        C2209831BUc.LIZLLL("NOTIFICATION", "", true, this.f10562m);
    }

    @Override // X.InterfaceC2248101Cs9
    public final void LK() {
        if (C1919320zw7.LIZIZ && this.h) {
            this.h = false;
            C2248231CsM.LJFF("view_created_nodelay");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (C2248231CsM.LIZJ) {
                C2248231CsM.LIZLLL = jCurrentTimeMillis;
                C2248231CsM.LIZJ = false;
            }
            ACallableS434S0100000_48 aCallableS434S0100000_48 = new ACallableS434S0100000_48(this, 9);
            ImThreadManager imThreadManager = ImThreadManager.LIZ;
            Task.call(aCallableS434S0100000_48, new ImThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1251870iZa(C196100iS.LIZ), ImThreadManager.LIZIZ));
        }
    }

    @Override // X.InterfaceC2248101Cs9
    public final void onResume() {
        Task.callInBackground(new ACallableS428S0100000_41(this, 5));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C2248231CsM.LIZJ) {
            C2248231CsM.LIZLLL = jCurrentTimeMillis;
            C2248231CsM.LIZJ = false;
        }
        boolean zIsPad = PadCommonServiceImpl.LIZJ().isPad();
        if (this.c <= 0 || zIsPad) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelperNew_showNotificationCount for Pad", MapsKt__MapsKt.mapOf(TuplesKt.to("isPad", Boolean.valueOf(zIsPad)), TuplesKt.to("lastShowCnt", Integer.valueOf(this.c))));
            LJIIIIZZ(-1, 0, -1, -1001, System.currentTimeMillis(), false);
        }
        if (AccountProxyService.userService().isLogin()) {
            if (this.g.hasNewDotNotification()) {
                if (this.e) {
                    LJIIIZ();
                    return;
                }
                return;
            }
            NI0();
        }
    }

    public final boolean LIZIZ(Map<Integer, Integer> map) {
        if (Intrinsics.areEqual(this.d, map)) {
            return false;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotificationIndicatorEvent(NotificationIndicator notificationIndicator) {
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelperNew_onNotificationIndicatorEvent", MapsKt__MapsKt.mapOf(TuplesKt.to("event", String.valueOf(notificationIndicator)), TuplesKt.to("NunkiOptAB.isEnabled", Boolean.valueOf(NunkiOptAB.LIZ()))));
        if (notificationIndicator == null) {
            return;
        }
        new ALambdaS566S0200000_41(notificationIndicator, this, 73).invoke();
    }

    public MessageTabDotHelperNew(AbsFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.d = MapsKt__MapsKt.emptyMap();
        this.e = true;
        this.f = true;
        this.g = NoticeCountServiceImpl.LIZIZ();
        this.h = true;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 198));
        this.j = new CopyOnWriteArrayList<>();
        this.k = -1L;
        this.l = (MessageTabDotHelperNew$mHideNotificationDotResult$1) new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.component.MessageTabDotHelperNew$mHideNotificationDotResult$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                int iIntValue = num.intValue();
                IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MessageTabDotHelperNew_mHideNotificationDotResult result: ");
                sb.append(iIntValue);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return Unit.INSTANCE;
            }
        };
        this.f10562m = (MessageTabDotHelperNew$mShowNotificationDotResult$1) new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.component.MessageTabDotHelperNew$mShowNotificationDotResult$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                int iIntValue = num.intValue();
                IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MessageTabDotHelperNew_mShowNotificationDotResult result: ");
                sb.append(iIntValue);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return Unit.INSTANCE;
            }
        };
        this.n = new ALambdaS907S0100000_23(this, 414);
        this.o = AFLambdaS381S0000000_23.get$arr$(232);
    }

    public final void LJI(C2248251CsO c2248251CsO) {
        List<Integer> list;
        List<Integer> listPlus;
        if (c2248251CsO.LIZJ.isEmpty()) {
            list = CollectionsKt__CollectionsKt.emptyList();
        } else {
            list = CollectionsKt___CollectionsKt.toList(c2248251CsO.LIZJ.keySet());
        }
        this.g.updateDowngradeGroupList(list);
        if (this.j.isEmpty()) {
            listPlus = list;
        } else if (list.isEmpty()) {
            listPlus = CollectionsKt___CollectionsKt.toList(this.j);
        } else {
            CopyOnWriteArrayList<Integer> copyOnWriteArrayList = this.j;
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                if (!list.contains(next)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!this.j.contains(Integer.valueOf(((Number) obj).intValue()))) {
                    arrayList2.add(obj);
                }
            }
            listPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
        }
        this.j.clear();
        this.j.addAll(list);
        if (!listPlus.isEmpty()) {
            IMessageTabDotBizFactory.LIZ.getClass();
            Iterator<T> it2 = IMessageTabDotBizFactory.Companion.LIZIZ.getValue().iterator();
            while (it2.hasNext()) {
                ((InterfaceC769202sh) it2.next()).LIZ(listPlus);
            }
        }
    }

    public final void LIZJ(int i, int i2, boolean z, int i3, NotificationIndicator notificationIndicator) {
        String str;
        if (this.g.needShowNoticeDot(i)) {
            if (i2 == -1) {
                NoticeManager.LIZ("MessageTabDotHelperNew_handleNotificationEvent", i);
                if (this.g.hasNewDotNotification()) {
                    return;
                }
                NI0();
                str = "hide dot";
            } else {
                LJIIIZ();
                str = "show dot";
            }
        } else if ((!this.g.needShowNoticeCount(i) || z) && i != -999) {
            if (this.g.isFollowTopTabNotification(i)) {
                if (!this.g.needShowFriendTabNotification()) {
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    C1021840caZ.LIZ.rj();
                }
                str = "follow top tab";
            } else if (i == 53) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                AbsFragment absFragment = this.a;
                c788130Up6.getClass();
                InterfaceC2248271CsQ interfaceC2248271CsQ = (InterfaceC2248271CsQ) C788130Up6.LJFF(InterfaceC2248271CsQ.class, absFragment);
                if (interfaceC2248271CsQ != null) {
                    interfaceC2248271CsQ.m1(i, NoticeManager.LIZLLL(i3));
                }
                str = "familiar notification";
            } else if (i == 501) {
                C788130Up6 c788130Up62 = C788130Up6.LIZ;
                AbsFragment absFragment2 = this.a;
                c788130Up62.getClass();
                InterfaceC2248261CsP interfaceC2248261CsP = (InterfaceC2248261CsP) C788130Up6.LJFF(InterfaceC2248261CsP.class, absFragment2);
                if (interfaceC2248261CsP != null) {
                    interfaceC2248261CsP.m1(i, NoticeManager.LIZLLL(i3));
                }
                str = "discovery tab notification";
            } else {
                str = "";
            }
        } else {
            Long lLIZIZ = notificationIndicator.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(lLIZIZ, "getOpId(...)");
            LJIIIIZZ(i, i2, -1, i3, lLIZIZ.longValue(), false);
            str = "show count";
        }
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageTabDotHelperNew_handleNotificationEvent, ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), MapsKt__MapsKt.mapOf(TuplesKt.to("opId", notificationIndicator.LIZIZ()), TuplesKt.to("group", Integer.valueOf(i)), TuplesKt.to("count", Integer.valueOf(i2)), TuplesKt.to("source", Integer.valueOf(i3))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(int i, int i2, int i3, int i4, long j, boolean z) {
        T tContinueWith;
        if (!isViewValid()) {
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            NI0();
            FragmentActivity activity = this.a.getActivity();
            if (activity != null) {
                DySearchWidgetServiceImpl.LIZ().updateAppWidgetRedPoint(activity, 0);
            }
            C2248231CsM.LJIL = false;
            return;
        }
        Executor executor = Task.UI_THREAD_EXECUTOR;
        C2248231CsM.LIZLLL(System.currentTimeMillis());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if ((C232000oF.LIZ() || C01BA.LIZ()) && !C1867430yaQ.LIZ()) {
                tContinueWith = Task.call(new ACallableS428S0100000_41(this, 7), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS0S0114100_48(this, i, i2, z, i3, i4, j, 1), executor);
            } else {
                Map<Integer, Integer> noticeUnReadMap = this.g.getNoticeUnReadMap("MessageTabDotHelperNew#showNotificationCount");
                C2248231CsM.LJ("undelay");
                LIZ(noticeUnReadMap, i, i2, z, i3, i4, j);
                tContinueWith = Unit.INSTANCE;
            }
            callResult.value = tContinueWith;
        }
        callScope.getCallResult();
    }

    public final void LIZ(Map<Integer, Integer> map, int i, int i2, boolean z, int i3, int i4, long j) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("showNotificationCountOnUI call in no mainthread"));
            return;
        }
        if (!map.isEmpty()) {
            NI0();
        }
        LIZLLL();
        if (i >= 0 && !z) {
            if (i2 < 0 && this.g.needShowNoticeCount(i)) {
                NoticeManager.LJIIJ(i, 0, false);
            } else if (i != 99 && i != 9901) {
                NoticeManager.LJIIJ(i, i2, false);
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        IMLog2.LJIIJ(iMModuleTag, "MessageTabDotHelperNew_checkUnreadDataAndShowDotAndCount 上屏前检查", MapsKt__MapsKt.mapOf(TuplesKt.to("opId", Long.valueOf(j)), TuplesKt.to("lastShowUnreadCountMap", this.d.toString()), TuplesKt.to("unreadMap", map.toString()), TuplesKt.to("type", Integer.valueOf(i)), TuplesKt.to("count", Integer.valueOf(i2)), TuplesKt.to("source", Integer.valueOf(i4)), TuplesKt.to("listVision", Integer.valueOf(i3))));
        boolean zIsPad = PadCommonServiceImpl.LIZJ().isPad();
        if (Intrinsics.areEqual(this.d, map) && !zIsPad) {
            IMLog2.LJIIJ(iMModuleTag, "MessageTabDotHelperNew_checkUnreadDataAndShowDotAndCount 取消更新UI:数字没变", MapsKt__MapsKt.mapOf(TuplesKt.to("opId", Long.valueOf(j)), TuplesKt.to("isPad", Boolean.valueOf(zIsPad))));
            return;
        }
        if (!Intrinsics.areEqual(this.d, map) && (!map.isEmpty())) {
            C205092156x.LIZ("number_dot");
        }
        C2248231CsM.LIZIZ(CollectionsKt___CollectionsKt.sumOfInt(map.values()), CollectionsKt___CollectionsKt.sumOfInt(this.d.values()), i4, j);
        if (i4 == -1001 && !LIZIZ(map)) {
            IMLog2.LJIIJ(iMModuleTag, "MessageTabDotHelperNew_postUnreadToMainTab 取消更新UI,原因B", MapsKt__MapsKt.mapOf(TuplesKt.to("opId", String.valueOf(j)), TuplesKt.to("unreadMap", map.toString()), TuplesKt.to("source", String.valueOf(i4))));
        } else if (((C154M) IMProxy.get().getHuoLongGuoService()).LIZ()) {
            InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), new C1022560cbj(((Number) entry.getValue()).intValue()));
            }
            C2209831BUc.LIZ.Vd(new C1022570cbk(linkedHashMap), false, new ALambdaS51S0200100_48(j, (long) map, (Map<Integer, Integer>) this, (MessageTabDotHelperNew) 0));
        } else {
            C2248231CsM.LJIL = false;
        }
        C205075156g.LIZIZ(i3);
    }
}
