package com.ss.android.ugc.pendant_base.presenter;

import X.C1126060fIf;
import X.C1128530fMe;
import X.C1129430fO6;
import X.C1129750fOc;
import X.C1130750fQE;
import X.C1131490fRQ;
import X.C1131800fRv;
import X.C1132410fSu;
import X.C1138780fdB;
import X.C817760Vvn;
import X.InterfaceC1126030fIc;
import X.InterfaceC1129700fOX;
import X.InterfaceC1130900fQT;
import X.InterfaceC929120aB1;
import X.ViewOnClickListenerC1129930fOu;
import Y.ACListenerS62S0100000_25;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.pipeline.DoneReadAwardType;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.pipeline.topview.copyreward.FeedAdRewardPendantGuideView;
import com.ss.android.ugc.pendant_base.pipeline.topview.copyreward.TopViewAdRewardPendantUIModule;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes19.dex */
public final class TopViewPresenter extends BasePendantPresenter implements InterfaceC929120aB1, InterfaceC1129700fOX {
    public boolean A;
    public boolean B;
    public TopViewAdRewardPendantUIModule C;
    public boolean D;
    public final Lazy E;
    public Aweme F;
    public float G;
    public final String o;
    public final C1129430fO6 p;
    public String q;
    public long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f14067t;
    public FeedAdRewardPendantGuideView u;
    public ViewGroup v;
    public Integer w;
    public String x;
    public String y;
    public String z;

    @Override // X.InterfaceC929120aB1
    public final void LJJLIIJ() {
        this.D = true;
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void updateText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, X.AbstractC1130810fQK
    public final String LLZLLLL() {
        return this.o;
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
    public final C1129430fO6 b() {
        return this.p;
    }

    public final boolean h() {
        if (this.f14067t == 2) {
            return true;
        }
        return false;
    }

    public static VideoCountPresenter g() {
        IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
        if (iVideoPendantLIZIZ instanceof VideoCountPresenter) {
            return (VideoCountPresenter) iVideoPendantLIZIZ;
        }
        return null;
    }

    @Override // X.AbstractC1130810fQK
    public final void LLZZJLIL() {
        ViewGroup viewGroup;
        super.LLZZJLIL();
        FeedAdRewardPendantGuideView feedAdRewardPendantGuideView = this.u;
        if (feedAdRewardPendantGuideView != null && (viewGroup = this.v) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, feedAdRewardPendantGuideView);
        }
        this.u = null;
    }

    @Override // X.AbstractC1130810fQK
    public final void LLZZZZ() {
        int i = C1131490fRQ.LIZ;
        boolean z = C1131490fRQ.LJ;
        if (z) {
            super.LLZZZZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopViewPresenter showView (), isTopViewPendant = ");
        sb.append(z);
        C1128530fMe.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AnonymousClass1931
    public final void onAdUnSelected() {
        C1130750fQE c1130750fQE;
        InterfaceC1130900fQT topView = getTopView();
        if ((topView instanceof ViewOnClickListenerC1129930fOu) && (c1130750fQE = (C1130750fQE) topView) != null) {
            float f = this.G;
            Lazy lazy = VideoPendantPosition.LIZ;
            if (f == VideoPendantPosition.LIZIZ) {
                c1130750fQE.animate().y(0.0f).setDuration(300L).start();
                VideoPendantPosition.LIZIZ = 0.0f;
            }
            c1130750fQE.g = UIUtils.getStatusBarHeight(r2) + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 32.0f);
        }
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void startPendantCount() {
        if (h() && this.A) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPendantCount, 过滤启动计时器 isTopViewEcomStyle ");
            sb.append(h());
            sb.append(" isTopViewEcomStyle() ");
            sb.append(this.A);
            C1128530fMe.LIZ(StringBuilderCache.release(sb));
            return;
        }
        super.startPendantCount();
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void updateProgress(float f) {
        String strLIZLLL;
        C1131800fRv c1131800fRv;
        super.updateProgress(f);
        VideoCountPresenter videoCountPresenterG = g();
        if (videoCountPresenterG != null && (c1131800fRv = videoCountPresenterG.q) != null) {
            strLIZLLL = c1131800fRv.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        C1132410fSu.LIZIZ(strLIZLLL, f, true);
    }

    @Override // X.InterfaceC929120aB1
    public final void LLLFF(String str) {
        C1131800fRv c1131800fRv;
        C1128530fMe.LIZ("onCancelPlayTopView");
        stopPendantCount();
        if (!PendantController.a.LIZLLL()) {
            LLZZJLIL();
            return;
        }
        this.s = true;
        VideoCountPresenter videoCountPresenterG = g();
        if (videoCountPresenterG != null && (c1131800fRv = videoCountPresenterG.q) != null) {
            c1131800fRv.LJJJZ();
        }
        LLZZJLIL();
    }

    @Override // X.InterfaceC929120aB1
    public final void LLLIIL(String str) {
        C1131800fRv c1131800fRv;
        C1128530fMe.LIZ("onStopPlayTopView");
        if (!this.s && AccountProxyService.userService().isLogin() && FloatViewActiveStatusManager.a.LJJIJL()) {
            if (!PendantController.a.LIZLLL()) {
                LLZZJLIL();
                return;
            }
            C1128530fMe.LIZ("stopPendantCount");
            stopPendantCount();
            VideoCountPresenter videoCountPresenterG = g();
            if (videoCountPresenterG != null && (c1131800fRv = videoCountPresenterG.q) != null) {
                c1131800fRv.LJJJZ();
            }
        }
    }

    @Override // X.AnonymousClass1931
    public final void onAdSelected(float f) {
        C1130750fQE c1130750fQE;
        InterfaceC1130900fQT topView = getTopView();
        if ((topView instanceof ViewOnClickListenerC1129930fOu) && (c1130750fQE = (C1130750fQE) topView) != null) {
            float fDip2Px = f + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 25.0f);
            Lazy lazy = VideoPendantPosition.LIZ;
            if (VideoPendantPosition.LIZIZ < fDip2Px) {
                c1130750fQE.animate().y(fDip2Px).setDuration(300L).start();
                VideoPendantPosition.LIZIZ = fDip2Px;
            }
            this.G = VideoPendantPosition.LIZIZ;
            c1130750fQE.g = fDip2Px;
        }
    }

    @Override // X.InterfaceC929120aB1
    public final void LLLLLIL(String tag) {
        C1131800fRv c1131800fRv;
        C1131800fRv c1131800fRv2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1128530fMe.LIZ("onStartPlayTopView");
        VideoCountPresenter videoCountPresenterG = g();
        if (videoCountPresenterG != null && (c1131800fRv2 = videoCountPresenterG.q) != null && c1131800fRv2.c) {
            C1128530fMe.LIZ("isPlayingVideo, return");
            return;
        }
        int i = this.f14067t;
        if (i >= 0 && i < 3) {
            if (!this.s && AccountProxyService.userService().isLogin() && FloatViewActiveStatusManager.a.LJJIJL() && TextUtils.equals(tag, this.q)) {
                if (!PendantController.a.LIZLLL()) {
                    LLZZJLIL();
                    return;
                }
                int i2 = C1131490fRQ.LIZ;
                C1131490fRQ.LJ = true;
                C1128530fMe.LIZ("show top view, startPendantCount");
                f(false);
                VideoCountPresenter videoCountPresenterG2 = g();
                if (videoCountPresenterG2 != null && (c1131800fRv = videoCountPresenterG2.q) != null) {
                    c1131800fRv.LJJLJ(tag);
                }
                startPendantCount();
                return;
            }
            C1128530fMe.LIZ("cancelTopView, hide top view");
            return;
        }
        C1128530fMe.LIZ("showType not valid");
    }

    public final void f(boolean z) {
        if (z) {
            if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                VideoCountPresenter videoCountPresenterG = g();
                if (videoCountPresenterG != null) {
                    videoCountPresenterG.LLZZZZ();
                }
            } else {
                LuckyBirdServiceImpl.LIZ().LJIJJ("top_view", true);
            }
            LLZZJLIL();
            return;
        }
        if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
            VideoCountPresenter videoCountPresenterG2 = g();
            if (videoCountPresenterG2 != null) {
                videoCountPresenterG2.LLZZJLIL();
            }
        } else {
            LuckyBirdServiceImpl.LIZ().LJIJJ("top_view", false);
        }
        if (!h()) {
            LLZZZZ();
        }
        if (!h()) {
            return;
        }
        if (this.B) {
            this.B = false;
        } else {
            LLZZZZ();
        }
    }

    public final void j(int i) {
        C1126060fIf c1126060fIfLIZ;
        if (h()) {
            InterfaceC1126030fIc toastService = GoldBoosterDowngradeImpl.LIZ().getToastService();
            if (toastService != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116b40);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                c1126060fIfLIZ.LIZLLL(i, strLJFF);
            }
        } else {
            IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) this.E.getValue();
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C817760Vvn.LJFF(R.string.__res_0x7f116b42));
            sb.append(i);
            iGoldBoosterService.showIconToast(applicationContext, StringBuilderCache.release(sb), R.drawable.__res_0x7f0827d4, 1);
        }
        String str = this.q;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            linkedHashMap.put("enter_from", "ad");
            linkedHashMap.put("gold_amount", String.valueOf(i));
            linkedHashMap.put("group_id", String.valueOf(str));
            linkedHashMap.put("redpacket_type", ProfileManager.VERSION);
            linkedHashMap.put("type", "ad");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.uti.vid35", "moc1ins6tadon1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TrackerAttributionWrapper.LIZJ("read_progress_bar_active_show", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "mocInspireTaskDone", "(Ljava/lang/String;I)V", "0", linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0129 A[PHI: r0
      0x0129: PHI (r0v33 java.lang.String) = (r0v27 java.lang.String), (r0v32 java.lang.String), (r0v36 java.lang.String) binds: [B:80:0x0126, B:73:0x0115, B:56:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(X.InterfaceC1130900fQT r10) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.presenter.TopViewPresenter.i(X.0fQT):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(final X.InterfaceC1130900fQT r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.presenter.TopViewPresenter.d(X.0fQT):void");
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
    public final void LJJLIIIJ(float f, float f2) {
        super.LJJLIIIJ(f, f2);
        VideoPendantPosition.LIZJ = f;
        VideoPendantPosition.LIZIZ = f2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopViewPresenter(C1129430fO6 pipelineConfig, String key) {
        super(pipelineConfig, key);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
        this.o = key;
        this.p = pipelineConfig;
        this.f14067t = -1;
        this.w = 0;
        this.B = true;
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(616));
    }

    @Override // X.InterfaceC1129700fOX
    public final void LLLLJ(Throwable t2, DoneReadAwardType awardType) {
        C1130750fQE c1130750fQE;
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        this.s = true;
        InterfaceC1130900fQT topView = getTopView();
        if ((topView instanceof ViewOnClickListenerC1129930fOu) && (c1130750fQE = (C1130750fQE) topView) != null) {
            c1130750fQE.setOnContentClickListener(new ACListenerS62S0100000_25(this, 39));
        }
    }

    @Override // X.InterfaceC1129700fOX
    public final void LLLLLL(Object response, DoneReadAwardType awardType) {
        C1130750fQE c1130750fQE;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        C1128530fMe.LIZ("onResultSuccess");
        this.s = true;
        C1129750fOc c1129750fOc = (C1129750fOc) response;
        if (c1129750fOc.LIZ() <= 0) {
            return;
        }
        int i = C1131490fRQ.LIZ;
        if (!C1131490fRQ.LJ) {
            j(c1129750fOc.LIZ());
            return;
        }
        j(c1129750fOc.LIZ());
        String str = this.q;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            linkedHashMap.put("group_id", String.valueOf(str));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.uti.vid35", "mgol1coig", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TrackerAttributionWrapper.LIZJ("ad_golden_coin_get", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "mobGoldenCoinGet", "(Ljava/lang/String;)V", "0", linkedHashMap);
        InterfaceC1130900fQT topView = getTopView();
        if ((topView instanceof ViewOnClickListenerC1129930fOu) && (c1130750fQE = (C1130750fQE) topView) != null) {
            c1130750fQE.setOnContentClickListener(new ACListenerS62S0100000_25(this, 39));
        }
    }

    @Override // X.InterfaceC929120aB1
    public final void LLIFFJFJJ(String str, long j, int i, ViewGroup root, Integer num, String str2, String str3, String str4) {
        String str5;
        Intrinsics.checkNotNullParameter(root, "root");
        if (AccountProxyService.userService().isLogin() && FloatViewActiveStatusManager.a.LJJIJL() && PendantController.a.LIZLLL()) {
            C1128530fMe.LIZ("init top view");
            this.q = str;
            this.r = j;
            updateTotalCount(j);
            this.f14067t = i;
            if (this.i) {
                return;
            }
            C1128530fMe.LIZ("init top view, createView");
            this.v = root;
            this.w = num;
            this.x = str2;
            this.y = str3;
            this.z = str4;
            this.F = AwemeService.LJIJI().getAwemeById(this.q);
            createView(root, null);
            String str6 = this.q;
            HashMap map = new HashMap();
            try {
                map.put("fold_status", ProfileManager.VERSION);
                map.put("group_id", String.valueOf(str6));
                map.put("type", "ad");
                if (AccountProxyService.userService().isLogin()) {
                    str5 = ProfileManager.VERSION;
                } else {
                    str5 = "0";
                }
                map.put("is_login", str5);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.uti.vid35", "moc1ins6pro2bars", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            TrackerAttributionWrapper.LIZJ("read_progress_bar_show", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "mocInspireProgressBarShow", "(Ljava/lang/String;)V", "0", map);
            C1138780fdB.LIZIZ("lucky_progress");
            return;
        }
        C1128530fMe.LIZ("not login, return");
    }
}
