package com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule;

import X.C03FP;
import X.C1012560cLb;
import X.C1014100cO5;
import X.C1657820t8L;
import X.C5798027t;
import X.C818380Vwn;
import X.InterfaceC1012550cLa;
import X.InterfaceC1398350mNq;
import X.InterfaceC1659530tB6;
import X.RunnableC1014080cO3;
import Y.AObjectS161S0100000_23;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.PoiCardFeedPhotosPresenter;
import com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.view.CardPriceView;
import com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.view.DescView;
import com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.view.PoiTagView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.SpecialImageStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes17.dex */
public final class PoiCardFeedPhotosPresenter extends C818380Vwn implements InterfaceC1012550cLa {

    /* renamed from: m, reason: collision with root package name */
    public View f11690m;
    public CardPriceView n;
    public PoiTagView o;
    public DescView p;
    public int q = 1;
    public String r = "auto";
    public final Set<Integer> s = new LinkedHashSet();

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f11691t;
    public final RunnableC1014080cO3 u;

    @Override // X.C818380Vwn
    public final void unBind() {
        EventBusWrapper.unregister(this);
        CardPriceView cardPriceView = this.n;
        if (cardPriceView != null) {
            cardPriceView.d = null;
        }
        PoiTagView poiTagView = this.o;
        if (poiTagView != null) {
            poiTagView.d = null;
        }
        DescView descView = this.p;
        if (descView != null) {
            descView.f = null;
        }
        QmiHandler.removeCallbacks2(this.f11691t, this.u);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0cO3] */
    public PoiCardFeedPhotosPresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PoiCardFeedPhotosPresenter_<init>_mHandler");
        this.f11691t = transmitHandler;
        this.u = new Runnable() { // from class: X.0cO3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PoiCardFeedPhotosPresenter poiCardFeedPhotosPresenter = this.a;
                poiCardFeedPhotosPresenter.V(poiCardFeedPhotosPresenter.q - 1, poiCardFeedPhotosPresenter.r);
            }
        };
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f11690m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.t78);
        this.n = (CardPriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.j6n);
        this.o = (PoiTagView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.t_i);
        this.p = (DescView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.t19);
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        C1657820t8L c1657820t8LWC;
        C1657820t8L c1657820t8LNK0;
        QLiveData<Boolean> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.X4) != null) {
            qLiveData2.observe(fragment, new AObjectS161S0100000_23(this, 87));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LNK0 = iFeedSlidesPhotosVM.NK0()) != null) {
            c1657820t8LNK0.LIZ(fragment, new AObjectS161S0100000_23(this, 88), true, AFLambdaS377S0000000_19.get$arr$(33));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.g;
        if (iFeedSlidesPhotosVM2 != null && (c1657820t8LWC = iFeedSlidesPhotosVM2.wC()) != null) {
            c1657820t8LWC.LIZ(fragment, new C03FP(new ALambdaS907S0100000_23(this, 446)), true, AFLambdaS377S0000000_19.get$arr$(33));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null) {
            qLiveData.observe(fragment, new AObjectS161S0100000_23(this, 89));
        }
    }

    @Subscribe
    public final void onEvent(C1014100cO5 controlFeedPlay) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedPlayerContext feedPlayerContext2;
        InterfaceC1659530tB6 interfaceC1659530tB63;
        FeedPlayerContext feedPlayerContext3;
        InterfaceC1398350mNq interfaceC1398350mNqLJ;
        InterfaceC1659530tB6 interfaceC1659530tB64;
        FeedPlayerContext feedPlayerContext4;
        InterfaceC1659530tB6 interfaceC1659530tB65;
        FeedPlayerContext feedPlayerContext5;
        InterfaceC1659530tB6 interfaceC1659530tB66;
        FeedPlayerContext feedPlayerContext6;
        InterfaceC1398350mNq interfaceC1398350mNqLJ2;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB67;
        FeedPlayerContext feedPlayerContext7;
        InterfaceC1659530tB6 interfaceC1659530tB68;
        FeedPlayerContext feedPlayerContext8;
        InterfaceC1659530tB6 interfaceC1659530tB69;
        FeedPlayerContext feedPlayerContext9;
        InterfaceC1398350mNq interfaceC1398350mNqLJ3;
        VideoItemParams videoItemParams2;
        InterfaceC1659530tB6 interfaceC1659530tB610;
        FeedPlayerContext feedPlayerContext10;
        InterfaceC1659530tB6 interfaceC1659530tB611;
        FeedPlayerContext feedPlayerContext11;
        InterfaceC1659530tB6 interfaceC1659530tB612;
        FeedPlayerContext feedPlayerContext12;
        InterfaceC1398350mNq interfaceC1398350mNqLJ4;
        Intrinsics.checkNotNullParameter(controlFeedPlay, "controlFeedPlay");
        String str = controlFeedPlay.LIZ;
        int iHashCode = str.hashCode();
        if (iHashCode != -284840886) {
            if (iHashCode != 3443508) {
                if (iHashCode == 106440182 && str.equals("pause") && (videoItemParams2 = this.d) != null && (interfaceC1659530tB610 = videoItemParams2.mFeedContext) != null && (feedPlayerContext10 = interfaceC1659530tB610.feedPlayerContext()) != null && feedPlayerContext10.LJIJJLI(this.j)) {
                    VideoItemParams videoItemParams3 = this.d;
                    if (videoItemParams3 != null && (interfaceC1659530tB612 = videoItemParams3.mFeedContext) != null && (feedPlayerContext12 = interfaceC1659530tB612.feedPlayerContext()) != null && (interfaceC1398350mNqLJ4 = feedPlayerContext12.LJ()) != null) {
                        interfaceC1398350mNqLJ4.showPlayIcon();
                    }
                    VideoItemParams videoItemParams4 = this.d;
                    if (videoItemParams4 != null && (interfaceC1659530tB611 = videoItemParams4.mFeedContext) != null && (feedPlayerContext11 = interfaceC1659530tB611.feedPlayerContext()) != null) {
                        feedPlayerContext11.LJJIJIL(this.j, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!str.equals("play") || (videoItemParams = this.d) == null || (interfaceC1659530tB67 = videoItemParams.mFeedContext) == null || (feedPlayerContext7 = interfaceC1659530tB67.feedPlayerContext()) == null || !feedPlayerContext7.LJIJI(this.j)) {
                return;
            }
            VideoItemParams videoItemParams5 = this.d;
            if (videoItemParams5 != null && (interfaceC1659530tB69 = videoItemParams5.mFeedContext) != null && (feedPlayerContext9 = interfaceC1659530tB69.feedPlayerContext()) != null && (interfaceC1398350mNqLJ3 = feedPlayerContext9.LJ()) != null) {
                interfaceC1398350mNqLJ3.hidePlayIcon();
            }
            VideoItemParams videoItemParams6 = this.d;
            if (videoItemParams6 == null || (interfaceC1659530tB68 = videoItemParams6.mFeedContext) == null || (feedPlayerContext8 = interfaceC1659530tB68.feedPlayerContext()) == null) {
                return;
            }
            feedPlayerContext8.LJJIZ();
            return;
        }
        if (!str.equals("unknown")) {
            return;
        }
        VideoItemParams videoItemParams7 = this.d;
        if (videoItemParams7 != null && (interfaceC1659530tB64 = videoItemParams7.mFeedContext) != null && (feedPlayerContext4 = interfaceC1659530tB64.feedPlayerContext()) != null && feedPlayerContext4.LJIJJLI(this.j)) {
            VideoItemParams videoItemParams8 = this.d;
            if (videoItemParams8 != null && (interfaceC1659530tB66 = videoItemParams8.mFeedContext) != null && (feedPlayerContext6 = interfaceC1659530tB66.feedPlayerContext()) != null && (interfaceC1398350mNqLJ2 = feedPlayerContext6.LJ()) != null) {
                interfaceC1398350mNqLJ2.showPlayIcon();
            }
            VideoItemParams videoItemParams9 = this.d;
            if (videoItemParams9 == null || (interfaceC1659530tB65 = videoItemParams9.mFeedContext) == null || (feedPlayerContext5 = interfaceC1659530tB65.feedPlayerContext()) == null) {
                return;
            }
            feedPlayerContext5.LJJIJIL(this.j, false);
            return;
        }
        VideoItemParams videoItemParams10 = this.d;
        if (videoItemParams10 == null || (interfaceC1659530tB6 = videoItemParams10.mFeedContext) == null || (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) == null || !feedPlayerContext.LJIJI(this.j)) {
            return;
        }
        VideoItemParams videoItemParams11 = this.d;
        if (videoItemParams11 != null && (interfaceC1659530tB63 = videoItemParams11.mFeedContext) != null && (feedPlayerContext3 = interfaceC1659530tB63.feedPlayerContext()) != null && (interfaceC1398350mNqLJ = feedPlayerContext3.LJ()) != null) {
            interfaceC1398350mNqLJ.hidePlayIcon();
        }
        VideoItemParams videoItemParams12 = this.d;
        if (videoItemParams12 == null || (interfaceC1659530tB62 = videoItemParams12.mFeedContext) == null || (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) == null) {
            return;
        }
        feedPlayerContext2.LJJIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0393 A[PHI: r4
      0x0393: PHI (r4v5 java.lang.String) = (r4v4 java.lang.String), (r4v7 java.lang.String), (r4v7 java.lang.String) binds: [B:292:0x038f, B:162:0x01fc, B:164:0x0200] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e8 A[PHI: r11
      0x00e8: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v7 java.lang.String), (r11v7 java.lang.String), (r11v7 java.lang.String) binds: [B:82:0x00e5, B:47:0x0078, B:49:0x007c, B:51:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ec A[PHI: r2 r11
      0x00ec: PHI (r2v12 java.lang.String) = (r2v11 java.lang.String), (r2v26 java.lang.String), (r2v26 java.lang.String), (r2v26 java.lang.String) binds: [B:85:0x00e9, B:54:0x0086, B:56:0x008a, B:58:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v6 java.lang.String), (r11v6 java.lang.String), (r11v6 java.lang.String) binds: [B:85:0x00e9, B:54:0x0086, B:56:0x008a, B:58:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f0 A[PHI: r2 r6 r11
      0x00f0: PHI (r2v13 java.lang.String) = (r2v12 java.lang.String), (r2v25 java.lang.String), (r2v25 java.lang.String), (r2v25 java.lang.String) binds: [B:88:0x00ed, B:61:0x0094, B:63:0x0098, B:65:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String) binds: [B:88:0x00ed, B:61:0x0094, B:63:0x0098, B:65:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r11v3 java.lang.String) = (r11v2 java.lang.String), (r11v5 java.lang.String), (r11v5 java.lang.String), (r11v5 java.lang.String) binds: [B:88:0x00ed, B:61:0x0094, B:63:0x0098, B:65:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C818380Vwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams r15) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.PoiCardFeedPhotosPresenter.bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    @Override // X.InterfaceC1012550cLa
    public final void LJJIL(String scene, String str) {
        String string;
        Context context;
        String aid;
        String str2;
        SpecialImageStruct specialImageStruct;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Aweme aweme = this.j;
        if (aweme != null && (specialImageStruct = aweme.specialImageInfo) != null) {
            string = specialImageStruct.detailSchema;
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            Uri uri = Uri.parse(string);
            HashMap<String, String> map = new HashMap<>();
            String str3 = "";
            if (C1012560cLb.LIZIZ(this.j)) {
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                map.put("detail_enter_page", str2);
                map.put("detail_enter_method", "click_groupbuy_detail");
            }
            String strLJJLJLI = PoiServiceImpl.LLJJJJLIIL().LJJLJLI(map);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("trace_session_id", strLJJLJLI);
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("enter_from", str);
            linkedHashMap.put("enter_method", scene);
            Aweme aweme2 = this.j;
            if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                str3 = aid;
            }
            linkedHashMap.put("group_id", str3);
            Intrinsics.checkNotNull(uri);
            string = C5798027t.LIZ(uri, linkedHashMap).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.hor.fee101.poi217", "opsc", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(string) && (context = this.a) != null) {
            SmartRouter.buildRoute(context, string).open();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009d A[PHI: r4
      0x009d: PHI (r4v7 java.lang.String) = (r4v5 java.lang.String), (r4v8 java.lang.String) binds: [B:42:0x009b, B:40:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(int r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.PoiCardFeedPhotosPresenter.V(int, java.lang.String):void");
    }
}
