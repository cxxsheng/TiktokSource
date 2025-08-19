package com.ss.android.ugc.aweme.im.component;

import X.AbstractC2209641BTj;
import X.C01BA;
import X.C08D7;
import X.C1021840caZ;
import X.C13EV;
import X.C154M;
import X.C157A;
import X.C1867430yaQ;
import X.C1919320zw7;
import X.C196100iS;
import X.C205075156g;
import X.C205092156x;
import X.C2209831BUc;
import X.C2237311Cak;
import X.C2248231CsM;
import X.C232000oF;
import X.C788130Up6;
import X.InterfaceC1021830caY;
import X.InterfaceC1340580ksf;
import X.InterfaceC2248101Cs9;
import X.InterfaceC2248261CsP;
import X.InterfaceC2248271CsQ;
import X.ThreadFactoryC1251870iZa;
import Y.ACallableS428S0100000_41;
import Y.ACallableS434S0100000_48;
import Y.ACallableS61S0101000_41;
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
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceViewManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDebugMobRepeatReportDetectSetting;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notice.api.count.NoticeCountService;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.search.widget.service.DySearchWidgetServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class MessageTabDotHelper implements InterfaceC2248101Cs9 {
    public final AbsFragment a;
    public volatile boolean b;
    public int c;
    public int d;
    public boolean e;
    public volatile boolean f;
    public final NoticeCountService g;
    public boolean h;
    public final Lazy i;
    public long j;
    public final Function1<Integer, Unit> k;
    public final Function1<Integer, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<Integer, Unit> f10561m;
    public final Function1<Integer, Unit> n;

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

    public final void LIZJ() {
        if (C232000oF.LIZ()) {
            Task.call(new ACallableS434S0100000_48(this, 4), Task.BACKGROUND_EXECUTOR);
        } else if (C01BA.LIZ()) {
            Task.call(new ACallableS434S0100000_48(this, 5));
        } else {
            LIZLLL();
        }
    }

    public final void LIZLLL() {
        long j;
        int noticeUnReadCount = this.g.getNoticeUnReadCount("MessageTabDotHelper#logFirstMessageNoticeShowOrigin");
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
            Task.delay(j).continueWith(new AContinuationS13S0001000_48(noticeUnReadCount, 0), MobClickHelper.getExecutorService());
            this.b = true;
        }
    }

    @Override // X.InterfaceC2248101Cs9
    public final void NI0() {
        C157A.LIZIZ("Hide notification dot");
        if (isViewValid() && C2209831BUc.LJII() != null) {
            C2209831BUc.LIZLLL("NOTIFICATION", "", false, this.k);
            if (NoticeManager.LJIIIIZZ(0)) {
                NoticeManager.LIZ("MessageTabDotHelper_hideNotificationDot", 0);
            }
        }
    }

    public final void LJI() {
        String strSc;
        C157A.LIZIZ("Show notification dot");
        if (!isViewValid()) {
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            NI0();
            return;
        }
        if (this.g.getNoticeUnReadCount("MessageTabDotHelper#showNotificationDot") > 0) {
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
        LIZJ();
        if (!C2209831BUc.LJIILJJIL("NOTIFICATION")) {
            C205092156x.LIZ("yellow_dot");
        }
        C2209831BUc.LIZLLL("NOTIFICATION", "", true, this.l);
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
            ACallableS434S0100000_48 aCallableS434S0100000_48 = new ACallableS434S0100000_48(this, 8);
            ImThreadManager imThreadManager = ImThreadManager.LIZ;
            Task.call(aCallableS434S0100000_48, new ImThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1251870iZa(C196100iS.LIZ), ImThreadManager.LIZIZ));
        }
    }

    @Override // X.InterfaceC2248101Cs9
    public final void onResume() {
        Task.callInBackground(new ACallableS428S0100000_41(this, 4));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C2248231CsM.LIZJ) {
            C2248231CsM.LIZLLL = jCurrentTimeMillis;
            C2248231CsM.LIZJ = false;
        }
        if (this.c <= 0 || PadCommonServiceImpl.LIZJ().isPad()) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelper_showNotificationCount for Pad", null);
            LJ(-1, 0, -1, -1001, System.currentTimeMillis(), false);
        }
        if (AccountProxyService.userService().isLogin()) {
            if (this.g.hasNewDotNotification()) {
                if (this.e) {
                    LJI();
                    return;
                }
                return;
            }
            NI0();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotificationIndicatorEvent(NotificationIndicator notificationIndicator) {
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelper_onNotificationIndicatorEvent", MapsKt__MapsKt.mapOf(TuplesKt.to("event", String.valueOf(notificationIndicator)), TuplesKt.to("NunkiOptAB.isEnabled", Boolean.valueOf(NunkiOptAB.LIZ()))));
        if (notificationIndicator == null) {
            return;
        }
        new ALambdaS566S0200000_41(notificationIndicator, this, 72).invoke();
    }

    public MessageTabDotHelper(AbsFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.d = Integer.MIN_VALUE;
        this.e = true;
        this.f = true;
        this.g = NoticeCountServiceImpl.LIZIZ();
        this.h = true;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 197));
        this.j = -1L;
        this.k = (MessageTabDotHelper$mHideNotificationDotResult$1) new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.component.MessageTabDotHelper$mHideNotificationDotResult$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                int iIntValue = num.intValue();
                IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MessageTabDotHelper_mHideNotificationDotResult result: ");
                sb.append(iIntValue);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return Unit.INSTANCE;
            }
        };
        this.l = (MessageTabDotHelper$mShowNotificationDotResult$1) new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.component.MessageTabDotHelper$mShowNotificationDotResult$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                int iIntValue = num.intValue();
                IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MessageTabDotHelper_mShowNotificationDotResult result: ");
                sb.append(iIntValue);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return Unit.INSTANCE;
            }
        };
        this.f10561m = new ALambdaS907S0100000_23(this, 413);
        this.n = AFLambdaS381S0000000_23.get$arr$(231);
    }

    public final void LIZIZ(int i, int i2, boolean z, int i3, NotificationIndicator notificationIndicator) {
        String str;
        if (this.g.needShowNoticeDot(i)) {
            if (i2 == -1) {
                NoticeManager.LIZ("MessageTabDotHelper_handleNotificationEvent", i);
                if (this.g.hasNewDotNotification()) {
                    return;
                }
                NI0();
                str = "hide dot";
            } else {
                LJI();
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
            LJ(i, i2, -1, i3, lLIZIZ.longValue(), false);
            str = "show count";
        }
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageTabDotHelper_handleNotificationEvent ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), MapsKt__MapsKt.mapOf(TuplesKt.to("opId", notificationIndicator.LIZIZ()), TuplesKt.to("group", Integer.valueOf(i)), TuplesKt.to("count", Integer.valueOf(i2)), TuplesKt.to("source", Integer.valueOf(i3))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(int i, int i2, int i3, int i4, long j, boolean z) {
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
                tContinueWith = Task.call(new ACallableS428S0100000_41(this, 6), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS0S0114100_48(this, i, i2, z, i3, i4, j, 0), executor);
            } else {
                int noticeUnReadCount = this.g.getNoticeUnReadCount("MessageTabDotHelper#showNotificationCount");
                C2248231CsM.LJ("undelay");
                LIZ(noticeUnReadCount, i, i2, i3, i4, j, z);
                tContinueWith = Unit.INSTANCE;
            }
            callResult.value = tContinueWith;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [T, kotlin.Unit] */
    public final void LIZ(int i, int i2, int i3, int i4, int i5, long j, boolean z) {
        int i6;
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("showNotificationCountOnUI call in no mainthread"));
            return;
        }
        if (i > 0) {
            NI0();
        }
        LIZJ();
        if (i2 >= 0 && !z) {
            if (i3 < 0 && this.g.needShowNoticeCount(i2)) {
                NoticeManager.LJIIJ(i2, 0, false);
            } else if (i2 != 99 && i2 != 9901) {
                NoticeManager.LJIIJ(i2, i3, false);
            }
        }
        int i7 = C08D7.LIZ;
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        IMLog2.LJIIJ(iMModuleTag, "MessageTabDotHelper_checkUnreadDataAndShowDotAndCount 上屏前检查", MapsKt__MapsKt.mapOf(TuplesKt.to("opId", Long.valueOf(j)), TuplesKt.to("lastShowUnreadCount", Integer.valueOf(this.d)), TuplesKt.to("noticeUnReadCount", Integer.valueOf(i)), TuplesKt.to("type", Integer.valueOf(i2)), TuplesKt.to("count", Integer.valueOf(i3)), TuplesKt.to("source", Integer.valueOf(i5)), TuplesKt.to("listVision", Integer.valueOf(i4))));
        boolean zIsPad = PadCommonServiceImpl.LIZJ().isPad();
        int i8 = this.d;
        if (i8 == i && !zIsPad) {
            IMLog2.LJIIJ(iMModuleTag, "MessageTabDotHelper_checkUnreadDataAndShowDotAndCount 取消更新UI:数字没变", MapsKt__MapsKt.mapOf(TuplesKt.to("opId", Long.valueOf(j)), TuplesKt.to("isPad", Boolean.valueOf(zIsPad))));
            return;
        }
        if (i8 != i && i > 0) {
            C205092156x.LIZ("number_dot");
        }
        if (C1919320zw7.LIZJ && i5 != -1001) {
            Task.callInBackground(new ACallableS61S0101000_41(this, i, 1));
        }
        int iMin = Math.min(i, 99);
        C2248231CsM.LIZIZ(iMin, this.d, i5, j);
        if (i5 == -1001 && (i6 = this.d) == iMin) {
            IMLog2.LJIIJ(iMModuleTag, "MessageTabDotHelper_postUnreadToMainTab 取消更新UI,原因B", MapsKt__MapsKt.mapOf(TuplesKt.to("opId", String.valueOf(j)), TuplesKt.to("realShowCount", String.valueOf(iMin)), TuplesKt.to("lastShowUnreadCountFirstFrame", String.valueOf(i6)), TuplesKt.to("source", String.valueOf(i5))));
        } else if (((C154M) IMProxy.get().getHuoLongGuoService()).LIZ()) {
            InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
            Function1<Integer, Unit> function1 = this.f10561m;
            C13EV c13evLJI = C2209831BUc.LJI();
            if (c13evLJI != null) {
                c13evLJI.iv(iMin, "NOTIFICATION", "message_notice_number", function1);
            }
            IMLog2.LJIIJ(iMModuleTag, "MessageTabDotHelper_postUnreadToMainTab 更新UI结束", MapsKt__MapsKt.mapOf(TuplesKt.to("opId", String.valueOf(j)), TuplesKt.to("realShowCount", String.valueOf(iMin)), TuplesKt.to("source", String.valueOf(i5))));
            this.d = iMin;
            IMProxy.get().getMiscService().setUnReadNotification(iMin);
            if (ImDebugMobRepeatReportDetectSetting.LIZ()) {
                int i9 = C2237311Cak.LIZ;
                C2237311Cak.LIZ("homepage_red_dot_show", String.valueOf(iMin));
            }
        } else {
            C2248231CsM.LJIL = false;
        }
        if (ABImGlobalPlaneExp.LIZ()) {
            IMProxy.get().getImGlobalPlaneService().getClass();
            ImPlaneEntranceViewManager.LJFF(iMin);
        }
        C205075156g.LIZIZ(i4);
        IMProxy.get().getMiscService().setUnReadNotification(i);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            DySearchWidgetServiceImpl.LIZ().updateAppWidgetRedPoint(activity, i);
        }
    }
}
