package com.ss.android.ugc.aweme.longervideo;

import X.C09EG;
import X.C09FA;
import X.C1688800twJ;
import X.C1688830twM;
import X.C1690690tzM;
import X.C1972707hK;
import X.C1994307ko;
import X.C20150213m5;
import X.C2380909Em;
import X.C2382209Ez;
import X.C562730LvQ;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedSharePlayerViewModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes28.dex */
public final class LandscapeNavigator {
    public final FragmentActivity LIZ;
    public final String LIZIZ;
    public C09EG LIZJ;
    public Function2<? super C09EG, ? super Aweme, C09EG> LIZLLL;
    public Function2<? super LandscapeListData, ? super Intent, Unit> LJ;
    public Function1<? super EventMapBuilder, Unit> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public final void LIZ(boolean z) {
        KeyEventDispatcher.Component component = this.LIZ;
        if (component instanceof AmeSSActivity) {
            if (z) {
                ((AmeSSActivity) component).setOnActivityResultListener(1228, (AmeSSActivity.IOnActivityResultListener) this.LJI.getValue());
                return;
            } else {
                ((AmeSSActivity) component).setOnActivityResultListener(1228, null);
                return;
            }
        }
        if (!(component instanceof IActivityResult) || !z) {
            return;
        }
        ((IActivityResult) component).setActivityResultListener((ActivityResultListener) this.LJII.getValue());
    }

    public LandscapeNavigator(FragmentActivity activity, String eventType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = activity;
        this.LIZIZ = eventType;
        this.LIZLLL = AFLambdaS446S0000000_33.get$arr$(33);
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 487));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 486));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(int r13, int r14, android.content.Intent r15) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.LandscapeNavigator.LIZJ(int, int, android.content.Intent):boolean");
    }

    public static void LIZIZ(LandscapeNavigator landscapeNavigator, Aweme aweme, boolean z, View view, String str, boolean z2, int i) {
        String str2;
        String str3;
        Bundle bundle;
        String enterMethod = str;
        if ((i & 8) != 0) {
            enterMethod = "click";
        }
        if ((i & 16) != 0) {
            z2 = true;
        }
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid()) && aweme.getVideo() != null) {
            FragmentActivity activity = landscapeNavigator.LIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            C09FA.LIZ = -1L;
            C09FA.LIZIZ = -1L;
            C09FA.LIZJ = -1L;
            C09FA.LJ = -1L;
            C09FA.LJI = -1L;
            boolean z3 = false;
            C09FA.LJFF = false;
            C09FA.LJIILIIL = false;
            C09FA.LJIIL = null;
            C09FA.LJII = -1L;
            C09FA.LJIIIIZZ = -1L;
            C09FA.LJIIJJI = null;
            C09FA.LJIIIZ = -1;
            C09FA.LJIIJ = -1;
            C09FA.LIZ = SystemClock.elapsedRealtime();
            C09FA.LJIIL = activity.getClass().getSimpleName();
            FeedSharePlayerViewModel.Companion companion = FeedSharePlayerViewModel.Companion;
            FragmentActivity fragmentActivity = landscapeNavigator.LIZ;
            companion.getClass();
            IPlayerManager iPlayerManagerLIZ = FeedSharePlayerViewModel.Companion.LIZ(fragmentActivity);
            if (iPlayerManagerLIZ == null) {
                iPlayerManagerLIZ = C1690690tzM.LIZJ();
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LandscapeNavigator$gotoLandscapePage$1(aweme, null), 2, null);
            ILongerVideoLandscapeService iLongerVideoLandscapeServiceLandscapeService = LongerVideoProxyService.landscapeService();
            ISimPlayer iSimPlayerLLIIJLIL = iPlayerManagerLIZ.LLIIJLIL();
            Intrinsics.checkNotNullExpressionValue(iSimPlayerLLIIJLIL, "getSimPlayer(...)");
            if (iLongerVideoLandscapeServiceLandscapeService.LIZJ(aweme, iSimPlayerLLIIJLIL)) {
                C2382209Ez.LIZIZ(view);
            }
            aweme.getAid();
            landscapeNavigator.LIZ(true);
            C562730LvQ c562730LvQ = C1994307ko.b;
            FragmentActivity fragmentActivity2 = landscapeNavigator.LIZ;
            c562730LvQ.getClass();
            FeedParam feedParamLIZ = C562730LvQ.LIZ(fragmentActivity2);
            String profileUid = aweme.getProfileUid();
            if (profileUid == null && (profileUid = feedParamLIZ.getUid()) == null) {
                profileUid = "";
            }
            C1688800twJ c1688800twJ = new C1688800twJ(landscapeNavigator.LIZ);
            c1688800twJ.LIZLLL = new C2380909Em();
            c1688800twJ.LIZJ = iPlayerManagerLIZ.LLIIJLIL();
            c1688800twJ.LJI = enterMethod;
            c1688800twJ.LIZIZ("from_page", landscapeNavigator.LIZIZ);
            c1688800twJ.LIZJ("can_scroll", false);
            c1688800twJ.LIZ(1);
            c1688800twJ.LIZIZ("from_uid", profileUid);
            C09EG c09egInvoke = landscapeNavigator.LIZLLL.invoke(c1688800twJ.LIZLLL(C1688830twM.LIZ(aweme, z, false)), aweme);
            landscapeNavigator.LIZJ = c09egInvoke;
            if (c09egInvoke != null) {
                ILongerVideoLandscapeService iLongerVideoLandscapeServiceLandscapeService2 = LongerVideoProxyService.landscapeService();
                C09EG c09eg = landscapeNavigator.LIZJ;
                Intrinsics.checkNotNull(c09eg);
                iLongerVideoLandscapeServiceLandscapeService2.LJIIIZ(c09eg);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("enter_from", landscapeNavigator.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
            eventMapBuilderNewBuilder.appendParam("click_time", iPlayerManagerLIZ.getCurrentPosition());
            Video video = aweme.getVideo();
            Intrinsics.checkNotNull(video);
            eventMapBuilderNewBuilder.appendParam("item_duration", video.getDuration());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
            eventMapBuilderNewBuilder.appendParam("is_fake_landscape", LongerVideoSizeUtils.LIZ(aweme) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
            C20150213m5 c20150213m5LJFF = LongerVideoProxyService.landscapeService().LJFF();
            ILongerVideoLandscapeService iLongerVideoLandscapeServiceLandscapeService3 = LongerVideoProxyService.landscapeService();
            C09EG c09eg2 = landscapeNavigator.LIZJ;
            if (c09eg2 != null && (bundle = c09eg2.LJII) != null) {
                z3 = bundle.getBoolean("can_scroll");
            }
            eventMapBuilderNewBuilder.appendParam("play_mode_status", iLongerVideoLandscapeServiceLandscapeService3.LJIIIIZZ(z3));
            String str4 = "on";
            if (c20150213m5LJFF.LIZIZ()) {
                str2 = "on";
            } else {
                str2 = "off";
            }
            eventMapBuilderNewBuilder.appendParam("phone_rotate_status", str2);
            if (c20150213m5LJFF.LIZ()) {
                str3 = "on";
            } else {
                str3 = "off";
            }
            eventMapBuilderNewBuilder.appendParam("app_rotate_status", str3);
            eventMapBuilderNewBuilder.appendParam("app_rotate_status_source", c20150213m5LJFF.LJIIIIZZ());
            if (!PadPIPServiceImpl.LIZIZ().LIZ()) {
                str4 = "off";
            }
            eventMapBuilderNewBuilder.appendParam("small_window_status", str4);
            Function1<? super EventMapBuilder, Unit> function1 = landscapeNavigator.LJFF;
            if (function1 != null) {
                function1.invoke(eventMapBuilderNewBuilder);
            }
            if (z2) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_landscape_mode_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.LandscapeNavigator", "com.ss.android.ugc.aweme.longervideo.LandscapeNavigator", "gotoLandscapePage", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLandroid/view/View;Ljava/lang/String;Z)V", "0");
            }
        }
    }
}
