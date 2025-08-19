package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C0LMC;
import X.C1233050i5E;
import X.C1695010u6K;
import X.C1695130u6W;
import X.C1695610u7I;
import X.C1695620u7J;
import X.C1695660u7N;
import X.C1695870u7i;
import X.C1697580uAT;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import X.InterfaceC1695680u7P;
import X.InterfaceC1701200uGJ;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.ugc.aweme.SeriesHighlight;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RTSFeedPlayletAutoPlayContextImpl implements InterfaceC1701200uGJ {
    public final InterfaceC1659530tB6 LIZ;
    public final C1695010u6K LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC1701200uGJ
    public final void LJFF() {
        ViewGroup viewGroup;
        if (FeedPinchService.INSTANCE.getSpeedService().LIZ() && PlayletAutoPlayLongPressFix.LIZIZ) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            VerticalViewPager verticalViewPagerLJFF = this.LIZ.feedViewPagerContext().LJFF();
            ViewParent parent = null;
            if (verticalViewPagerLJFF != null) {
                parent = verticalViewPagerLJFF.getParent();
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.dispatchTouchEvent(motionEventObtain);
            }
        }
    }

    @Override // X.InterfaceC1701200uGJ
    public final void LJ(String str) {
        IFeedViewHolder currentViewHolderP;
        VideoItemParams videoItemParams;
        Fragment fragment;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
        if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null && (fragment = videoItemParams.fragment) != null) {
            C1233050i5E.LIZ(fragment).a.setValue(str);
        }
    }

    @Override // X.InterfaceC1701200uGJ
    public final void LJII(Aweme next) {
        VideoItemParams videoItemParams;
        IFeedViewHolder currentViewHolderP;
        Intrinsics.checkNotNullParameter(next, "next");
        C1695620u7J c1695620u7J = C1695620u7J.LIZIZ;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
        if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
            videoItemParams = currentViewHolderP.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        c1695620u7J.LJ(next, videoItemParams);
    }

    @Override // X.InterfaceC1701200uGJ
    public final void LJIIIZ(Aweme model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C1697580uAT c1697580uAT = (C1697580uAT) this.LIZJ.getValue();
        if (c1697580uAT != null) {
            c1697580uAT.Yk1(model);
        }
    }

    @Override // X.InterfaceC1701200uGJ
    public final InterfaceC1685090tqK LIZLLL(Aweme model) {
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ;
        String paymentEntranceKey;
        IPaymentService iPaymentServiceLJIILJJIL;
        Intrinsics.checkNotNullParameter(model, "model");
        IFeedViewHolder currentViewHolderP = this.LIZ.getCurrentViewHolderP();
        if (currentViewHolderP == null || (videoItemParams = currentViewHolderP.getVideoItemParams()) == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (paymentEntranceKey = feedParamLJJ.getPaymentEntranceKey()) == null || (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) == null) {
            return null;
        }
        return iPaymentServiceLJIILJJIL.LJI(model.getAid(), paymentEntranceKey);
    }

    @Override // X.InterfaceC1701200uGJ
    public final String LJI(Aweme model) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            List<BottomBarInfo> list = model.commonBarInfo;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((BottomBarInfo) next).id, "playlet_bar")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                BottomBarInfo bottomBarInfo = (BottomBarInfo) next;
                if (bottomBarInfo != null && (str = bottomBarInfo.schema) != null) {
                    Uri uri = Uri.parse(str);
                    if (uri == null) {
                        return null;
                    }
                    return RouterServiceKt.getQueryParameterSafely(uri, "advertise_param");
                }
            }
            Result.m1866constructorimpl(null);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.com12.RTSFeedPlayletAutoPlayContextImpl", "advertiseParamFromPlayletBar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public RTSFeedPlayletAutoPlayContextImpl(InterfaceC1659530tB6 feedContext, C1695010u6K c1695010u6K) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = feedContext;
        this.LIZIZ = c1695010u6K;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 926));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 925));
    }

    @Override // X.InterfaceC1701200uGJ
    public final void LIZ(Aweme model, String apiType) {
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(apiType, "apiType");
        EntBillPreloadViewModel entBillPreloadViewModel = (EntBillPreloadViewModel) this.LIZLLL.getValue();
        Context contextP = this.LIZ.getContextP();
        String eventType = this.LIZ.getFeedParamP().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        IFeedViewHolder currentViewHolderP = this.LIZ.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            videoItemParams = currentViewHolderP.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        entBillPreloadViewModel.dl1(101, contextP, model, videoItemParams, eventType, apiType);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0008 A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #0 {all -> 0x0044, blocks: (B:5:0x0008, B:15:0x003e, B:6:0x0013, B:8:0x001a, B:10:0x001e, B:12:0x0022, B:14:0x002c), top: B:20:0x0013 }] */
    @Override // X.InterfaceC1701200uGJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            if (r6 == 0) goto L8
            goto L13
        L8:
            com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider r0 = com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider.INSTANCE     // Catch: java.lang.Throwable -> L44
            com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService r1 = r0.getPlayletHelper()     // Catch: java.lang.Throwable -> L44
            r0 = 0
            r1.LJJIJIIJIL(r0)     // Catch: java.lang.Throwable -> L44
            goto L3e
        L13:
            boolean r1 = r6.isSeriesAweme()     // Catch: java.lang.Throwable -> L44
            r0 = 1
            if (r1 != r0) goto L8
            X.0u6K r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L44
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM r0 = r0.a     // Catch: java.lang.Throwable -> L44
            if (r0 == 0) goto L3e
            long r3 = r0.Jl1()     // Catch: java.lang.Throwable -> L44
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L3e
            com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider r0 = com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider.INSTANCE     // Catch: java.lang.Throwable -> L44
            com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService r2 = r0.getPlayletHelper()     // Catch: java.lang.Throwable -> L44
            android.util.Pair r1 = new android.util.Pair     // Catch: java.lang.Throwable -> L44
            java.lang.Long r0 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L44
            r1.<init>(r7, r0)     // Catch: java.lang.Throwable -> L44
            r2.LJJIJIIJIL(r1)     // Catch: java.lang.Throwable -> L44
        L3e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L44
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L44
            return
        L44:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pla2.com12.RTSFeedPlayletAutoPlayContextImpl"
            java.lang.String r2 = "recordPreCurrentEpisode"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.commonfeed.RTSFeedPlayletAutoPlayContextImpl.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    @Override // X.InterfaceC1701200uGJ
    public final String R8(int i, Aweme next) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(next, "next");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
        String str = null;
        if (interfaceC1659530tB6 instanceof C0LMC) {
            Intrinsics.checkNotNull(interfaceC1659530tB6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel");
            if (!((C0LMC) interfaceC1659530tB6).R8(i, next)) {
                return "DetailFragmentPanel";
            }
        } else {
            ReplaceResult replaceResultLJIILJJIL = interfaceC1659530tB6.feedDataContext().LJIILJJIL("playlet_video", next, i);
            if (replaceResultLJIILJJIL == null || replaceResultLJIILJJIL.LIZ != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("status_code: ");
                if (replaceResultLJIILJJIL != null) {
                    numValueOf = Integer.valueOf(replaceResultLJIILJJIL.LIZ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", status_msg: ");
                if (replaceResultLJIILJJIL != null) {
                    str = replaceResultLJIILJJIL.LIZIZ;
                }
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
        }
        return null;
    }

    @Override // X.InterfaceC1701200uGJ
    public final void LIZIZ(Aweme aweme, Aweme next, String enterFrom) {
        String playletFromGroupId;
        String string;
        String isBargeInPlaylet;
        SeriesHighlight seriesHighlight;
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(next, "next");
        C1695130u6W c1695130u6W = new C1695130u6W(aweme);
        if (MobExp.LIZ()) {
            Map mapLJ = MobTrackerChain.Companion.LJ(aweme, enterFrom);
            List<InterfaceC1695680u7P> list = C1695660u7N.LIZ;
            C1695660u7N.LIZIZ(enterFrom, new C1695610u7I(aweme, mapLJ), new C1695610u7I(next, mapLJ));
            return;
        }
        MobTracker mobTracker = MobTracker.INSTANCE;
        String str2 = "";
        String str3 = null;
        if (aweme == null || ((playletFromGroupId = aweme.getPlayletFromGroupId()) == null && (playletFromGroupId = aweme.getAid()) == null)) {
            playletFromGroupId = "";
        }
        mobTracker.getClass();
        MobTracker.LIZJ(enterFrom, "from_group_id", playletFromGroupId);
        MobTracker.LIZ(enterFrom, "from_group_id", next.getPlayletFromGroupId());
        MobTracker.LIZ(enterFrom, "group_id", next.getAid());
        Map<String, String> mapLIZ = c1695130u6W.LIZ().LIZ();
        LJIIJ(aweme, next, "from_group_item_panytype", mapLIZ.get("ce_item_pany_type"));
        LJIIJ(aweme, next, "from_group_item_succtype", mapLIZ.get("ce_item_pany_type"));
        if (aweme != null) {
            string = Long.valueOf(aweme.getSeriesCurrentEpisode()).toString();
        } else {
            string = null;
        }
        LJIIJ(aweme, next, "from_group_item_index", string);
        String isBargeInPlaylet2 = next.getIsBargeInPlaylet();
        if (isBargeInPlaylet2 == null || isBargeInPlaylet2.length() == 0) {
            if (aweme == null || (isBargeInPlaylet = aweme.getIsBargeInPlaylet()) == null) {
                isBargeInPlaylet = "";
            }
            next.setIsBargeInPlaylet(isBargeInPlaylet);
            if (!TextUtils.isEmpty(next.getIsBargeInPlaylet())) {
                MobTracker.LIZJ(enterFrom, "is_barge_in_playlet", next.getIsBargeInPlaylet());
                String isBargeInPlaylet3 = next.getIsBargeInPlaylet();
                if (isBargeInPlaylet3 != null) {
                    str2 = isBargeInPlaylet3;
                }
                MobTracker.LIZLLL(enterFrom, "is_barge_in_playlet", str2);
                MobTracker.LIZ(enterFrom, "is_barge_in_playlet", next.getIsBargeInPlaylet());
            }
        }
        Map mapLJII = MobTracker.LJII(aweme, enterFrom, false);
        if (mapLJII != null && (str = (String) mapLJII.get("from_ce_item_id")) != null && str.length() != 0) {
            return;
        }
        if (C1695870u7i.LIZ(aweme)) {
            if (aweme != null && (seriesHighlight = aweme.seriesHighlight) != null) {
                str3 = seriesHighlight.parentItemId;
            }
            MobTracker.LIZJ(enterFrom, "from_ce_item_id", str3);
            MobTracker.LIZJ(enterFrom, "from_group_type", "highlight");
            return;
        }
        MobTracker.LIZJ(enterFrom, "from_group_type", LiveAudienceAvatarConfig.DEFAULT);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01ca  */
    @Override // X.InterfaceC1701200uGJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.commonfeed.RTSFeedPlayletAutoPlayContextImpl.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    public static void LJIIJ(Aweme aweme, Aweme aweme2, String str, String str2) {
        HashMap<String, String> mobParams;
        String str3;
        if (aweme != null && (mobParams = aweme.getMobParams()) != null && (str3 = mobParams.get(str)) != null && str3.length() != 0) {
            aweme2.appendMobParam(str, str3);
        } else {
            if (str2 == null) {
                return;
            }
            aweme2.appendMobParam(str, str2);
        }
    }
}
