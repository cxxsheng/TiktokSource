package com.ss.android.ugc.aweme.poi.anchor.goods.flavor;

import X.AnonymousClass1689;
import X.C037G;
import X.C1001440c3f;
import X.C1014680cP1;
import X.C1354850lFg;
import X.C1488570ojM;
import X.C1489940olZ;
import X.C1523430pda;
import X.C16A4;
import X.C16AX;
import X.C16B1;
import X.C16BC;
import X.C16XP;
import X.C1756200vh1;
import X.C1907590zdC;
import X.C193I;
import X.C19XY;
import X.C20028013Hv;
import X.C207688168t;
import X.C207712169r;
import X.C207715169u;
import X.C2401111IsM;
import X.C998680bzD;
import X.InterfaceC1659530tB6;
import X.InterfaceC207693168y;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.locallife.FeedAdsLocalLifeMobServiceImpl;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.ab.PoiVideoGoodsInnerChannelPrefetch;
import com.ss.android.ugc.aweme.poi.anchor.goods.GoodsAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiFixAutoOpenLynxPopupSetting;
import com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.DcmInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GoodsFeedsAnchor extends GoodsAnchor {
    public final C207712169r G;
    public boolean H;
    public C1907590zdC I;

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final AnonymousClass1689 LJJIZ() {
        return this.G;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJIIJIL() throws JSONException {
        LJJJJLI("leave");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void LJ() throws JSONException {
        super.LJ();
        C1907590zdC c1907590zdC = this.I;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
        LJJJJLI("slide");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIL() {
        ALog.d("Poi-Anchor", "shrinkPoiAnchor");
        LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJIJI() {
        LIZLLL(0L);
        ALog.d("Poi-Anchor", "expendPoiAnchor");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.goods.GoodsAnchor, X.C16MC
    public final void onClose() {
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        C1488570ojM.LIZ = false;
        if (!this.H && (videoItemParams = this.c) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.LJJIL(this.n);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.goods.GoodsAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void onDestroyView() {
        String aid;
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        C1907590zdC c1907590zdC = this.I;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
        Aweme aweme = this.n;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        ((HashMap) C1756200vh1.LIZ).remove(aid);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() {
        super.LIZLLL();
        if (this.D != null) {
            Aweme aweme = this.n;
            if (aweme == null) {
                aweme = LJJIFFI().d;
            }
            ViewGroup viewGroup = this.a;
            Window window = this.D.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            C1907590zdC c1907590zdC = new C1907590zdC("life_goods_anchor", viewGroup, window, 0L, 0, 0.0f, false, null, false, 2040);
            this.I = c1907590zdC;
            C998680bzD c998680bzD = C998680bzD.LIZ;
            ViewGroup viewGroup2 = this.a;
            Activity activity = this.D;
            String str = this.b;
            c998680bzD.getClass();
            C998680bzD.LIZ(viewGroup2, activity, aweme, c1907590zdC, str, "feed");
        }
    }

    public final void LJJJJJL() {
        this.H = false;
        String strLJJJJJ = LJJJJJ(true);
        if (strLJJJJJ == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("goods anchor open url:");
        sb.append(strLJJJJJ);
        ALog.d("Poi-Anchor", StringBuilderCache.release(sb));
        String aid = null;
        if (StringsKt__StringsJVMKt.startsWith$default(strLJJJJJ, "aweme://lynxview_popup", false, 2, null)) {
            String queryParameter = Uri.parse(strLJJJJJ).getQueryParameter("life_bullet_lynx_resize_video");
            IPoiOpenPageService iPoiOpenPageServiceLJIIJJI = PoiOpenPageServiceImpl.LJIIJJI();
            if (iPoiOpenPageServiceLJIIJJI == null) {
                return;
            }
            if (TextUtils.equals(ProfileManager.VERSION, queryParameter)) {
                Activity activity = this.D;
                C19XY c19xy = new C19XY(this.c, LJIJJLI());
                C16BC c16bc = new C16BC(this.c);
                Aweme aweme = this.n;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                iPoiOpenPageServiceLJIIJJI.LJI(activity, strLJJJJJ, c19xy, c16bc, aid);
            } else {
                iPoiOpenPageServiceLJIIJJI.LJFF(this.D, strLJJJJJ, new C16BC(this.c));
            }
        } else if (LJJJJL(strLJJJJJ)) {
            this.H = true;
            C1488570ojM.LIZ = true;
            PoiOpenPageServiceImpl.LJIIJJI().LIZIZ(this.D, strLJJJJJ, this, this.c, this.h);
        } else {
            SmartRouter.buildRoute(this.D, strLJJJJJ).open();
        }
        C2401111IsM.LIZIZ.LJJI(this.n, this.b);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIIZ() {
        String str;
        PoiViewModel poiViewModel;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        DcmInfo dcmInfo;
        LJJJJ("product_anchor");
        C207688168t c207688168t = new C207688168t("life_anchor_entrance_click");
        c207688168t.LJI(LJJIFFI().d, "aweme");
        c207688168t.LJI(LJJIFFI().e, "event_type");
        c207688168t.LJI(LJJIFFI().b, "request_id");
        c207688168t.LJFF(new C1354850lFg(this.D, LJJIFFI().d, LJJIFFI().e));
        c207688168t.LJII(LJJIFFI().al1(this.d));
        c207688168t.LIZLLL = new InterfaceC207693168y() { // from class: X.169N
            @Override // X.InterfaceC207693168y
            public final void LIZ(InterfaceC207680168l interfaceC207680168l) {
                String str2;
                if (this.LIZ.G.e.e) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                interfaceC207680168l.put("tag_show", str2);
            }
        };
        if (this.e == QUIModuleBusinessScene.FEED) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c207688168t.LJI(str, "is_from_feed_label");
        c207688168t.LJI("old", "anchor_frame");
        c207688168t.LIZJ();
        LJIJJ().LJ();
        if (C193I.LJIIJ(this.n, this.b)) {
            LJJJJLL("anchor_ad_entrance_click");
        }
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", LJJIFFI().e)) {
            C207688168t c207688168t2 = new C207688168t("general_click");
            c207688168t2.LJI(LJJIFFI().e, "event_type");
            c207688168t2.LJI(LJJIFFI().b, "request_id");
            c207688168t2.LJFF(new C1354850lFg(this.D, LJJIFFI().d, LJJIFFI().e));
            String dcm = null;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d546319", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t2.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            Aweme aweme = LJJIFFI().d;
            if (aweme != null && (dcmInfo = aweme.getDcmInfo()) != null) {
                dcm = dcmInfo.getDcm();
            }
            c207688168t2.LJI(dcm, "dcm");
            C16B1 c16b1LJJIFFI = LJJIFFI();
            if ((c16b1LJJIFFI instanceof PoiViewModel) && (poiViewModel = (PoiViewModel) c16b1LJJIFFI) != null && (mutableLiveData = poiViewModel.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t2.LJ(1, "if_new_type");
            }
            if (this.e == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c207688168t2.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(this.d, new GoodsFeedsAnchor$mobGeneralClick$1(c207688168t2));
            c207688168t2.LJI(LJJIFFI().d, "aweme");
            c207688168t2.LJII(LJJIFFI().al1(this.d));
            c207688168t2.LIZLLL = new InterfaceC207693168y() { // from class: X.169O
                @Override // X.InterfaceC207693168y
                public final void LIZ(InterfaceC207680168l interfaceC207680168l) {
                    String str2;
                    if (this.LIZ.G.e.e) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    interfaceC207680168l.put("tag_show", str2);
                }
            };
            c207688168t2.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJ() {
        PoiViewModel poiViewModel;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        DcmInfo dcmInfo;
        LJJJJI("product_anchor");
        C207688168t c207688168t = new C207688168t("life_anchor_entrance_show");
        c207688168t.LJI(LJJIFFI().d, "aweme");
        c207688168t.LJI(LJJIFFI().e, "event_type");
        c207688168t.LJI(LJJIFFI().b, "request_id");
        c207688168t.LJFF(new C1354850lFg(this.D, LJJIFFI().d, LJJIFFI().e));
        c207688168t.LJII(LJJIFFI().al1(this.d));
        c207688168t.LJI("old", "anchor_frame");
        QUIModuleBusinessScene qUIModuleBusinessScene = this.e;
        QUIModuleBusinessScene qUIModuleBusinessScene2 = QUIModuleBusinessScene.COMMENT;
        if (qUIModuleBusinessScene == qUIModuleBusinessScene2) {
            c207688168t.LJI("comment_panel", "show_from");
        }
        QUIModuleBusinessScene qUIModuleBusinessScene3 = this.e;
        QUIModuleBusinessScene qUIModuleBusinessScene4 = QUIModuleBusinessScene.FEED_LAYER_MASK;
        if (qUIModuleBusinessScene3 == qUIModuleBusinessScene4) {
            c207688168t.LJI("title_toast", "show_from");
        }
        QUIModuleBusinessScene qUIModuleBusinessScene5 = this.e;
        QUIModuleBusinessScene qUIModuleBusinessScene6 = QUIModuleBusinessScene.RELATED_VIDEO;
        if (qUIModuleBusinessScene5 == qUIModuleBusinessScene6) {
            c207688168t.LJI("related_video_page", "show_from");
        }
        QUIModuleBusinessScene qUIModuleBusinessScene7 = this.e;
        QUIModuleBusinessScene qUIModuleBusinessScene8 = QUIModuleBusinessScene.FEED_PLAYER_CTRL;
        if (qUIModuleBusinessScene7 == qUIModuleBusinessScene8) {
            c207688168t.LJI("player_ctrl_mode", "show_from");
        }
        QUIModuleBusinessScene qUIModuleBusinessScene9 = this.e;
        QUIModuleBusinessScene qUIModuleBusinessScene10 = QUIModuleBusinessScene.FEED;
        if (qUIModuleBusinessScene9 == qUIModuleBusinessScene10) {
            c207688168t.LJI(ProfileManager.VERSION, "is_from_feed_label");
        } else {
            c207688168t.LJI("0", "is_from_feed_label");
        }
        c207688168t.LIZJ();
        FeedAdsLocalLifeMobServiceImpl.LJ().LIZLLL(LJJIFFI().d);
        if (C193I.LJIIJ(this.n, this.b)) {
            LJJJJLL("anchor_ad_entrance_show");
        }
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", LJJIFFI().e)) {
            C207688168t c207688168t2 = new C207688168t("general_show");
            c207688168t2.LJI(LJJIFFI(), "poi_view_model");
            c207688168t2.LJFF(new C1354850lFg(this.D, LJJIFFI().d, LJJIFFI().e));
            c207688168t2.LJI(this.D, "activity");
            c207688168t2.LJI(LJIJJ(), "poi_event_helper");
            String dcm = null;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d546319", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t2.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            Aweme aweme = LJJIFFI().d;
            if (aweme != null && (dcmInfo = aweme.getDcmInfo()) != null) {
                dcm = dcmInfo.getDcm();
            }
            c207688168t2.LJI(dcm, "dcm");
            C16B1 c16b1LJJIFFI = LJJIFFI();
            if ((c16b1LJJIFFI instanceof PoiViewModel) && (poiViewModel = (PoiViewModel) c16b1LJJIFFI) != null && (mutableLiveData = poiViewModel.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t2.LJ(1, "if_new_type");
            }
            if (this.e == qUIModuleBusinessScene4) {
                c207688168t2.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(this.d, new GoodsFeedsAnchor$mobGeneralShow$1(c207688168t2));
            c207688168t2.LJI(LJJIFFI().d, "aweme");
            c207688168t2.LJI(LJJIFFI().e, "event_type");
            c207688168t2.LJI(LJJIFFI().b, "request_id");
            c207688168t2.LJII(LJJIFFI().al1(this.d));
            if (this.e == qUIModuleBusinessScene2) {
                c207688168t2.LJI("comment_panel", "show_from");
            }
            if (this.e == qUIModuleBusinessScene4) {
                c207688168t2.LJI("title_toast", "show_from");
            }
            if (this.e == qUIModuleBusinessScene6) {
                c207688168t2.LJI("related_video_page", "show_from");
            }
            if (this.e == qUIModuleBusinessScene8) {
                c207688168t2.LJI("player_ctrl_mode", "show_from");
            }
            if (this.e == qUIModuleBusinessScene10) {
                c207688168t2.LJI(ProfileManager.VERSION, "is_from_feed_label");
            } else {
                c207688168t2.LJI("0", "is_from_feed_label");
            }
            c207688168t2.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        super.onClick(view);
        if (PhotosScaleService.INSTANCE.LJI(PhotoScaleScene.POI, new ALambdaS873S0100000_42(this, 449))) {
            return;
        }
        LJJJJJL();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseGoodsDetailPage(C1001440c3f event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.n;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        DialogFragment dialogFragment = (DialogFragment) ((HashMap) C1756200vh1.LIZ).get(aid);
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIII(C16AX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJ(LJJIFFI().Zk1(event));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new anchor event:");
        sb.append(event);
        ALog.d("Poi-Anchor", StringBuilderCache.release(sb));
    }

    public final boolean LJJJJL(String str) {
        if (str == null) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!TextUtils.equals(uri.getHost(), "poi") || !TextUtils.equals(uri.getPath(), "/goodsdetail") || !TextUtils.equals(uri.getQueryParameter("popup"), ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public final void LJJJJLI(String reason) throws JSONException {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!LJJIIJZLJL()) {
            C16A4 c16a4 = this.G.e.g;
            Long lValueOf = null;
            if (c16a4 != null) {
                boolValueOf = Boolean.valueOf(c16a4.LIZIZ);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && !this.f11659m) {
                this.f11659m = true;
                JSONObject jSONObject = new JSONObject();
                if (this.G.e.e) {
                    jSONObject.put("status", "success");
                    C16A4 c16a42 = this.G.e.g;
                    if (c16a42 != null) {
                        lValueOf = Long.valueOf(c16a42.LIZJ);
                    }
                    jSONObject.put("show_time", lValueOf);
                } else {
                    jSONObject.put("status", "fail");
                    jSONObject.put("fail_reason", reason);
                }
                LJIJJ().LJFF(jSONObject);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLL(java.lang.String r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            if (r0 == 0) goto Ld9
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Ld9
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Ld9
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            java.lang.String r6 = "anchor_type"
            java.lang.String r5 = ""
            if (r0 == 0) goto Le1
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto Le1
            java.lang.String r1 = r0.getLogExtra()
            if (r1 == 0) goto Le1
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L34
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L34
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L34
            goto L47
        L34:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.an.goo.fla4.goo5"
            java.lang.String r2 = "senadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L47:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Ldf
            r4 = r5
        L4e:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r2 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            r3 = 0
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L5b:
            java.lang.String r0 = "anchor"
            X.12Zc r2 = r2.LJ(r0, r1, r8, r3)
            java.lang.String r1 = r7.b
            java.lang.String r0 = "enter_from"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            if (r0 == 0) goto L72
            java.lang.String r1 = r0.getAuthorUid()
            if (r1 != 0) goto L73
        L72:
            r1 = r5
        L73:
            java.lang.String r0 = "author_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L88
            java.lang.String r1 = r0.getId()
            if (r1 != 0) goto L89
        L88:
            r1 = r5
        L89:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.getGroupId()
            if (r0 == 0) goto L99
            r5 = r0
        L99:
            java.lang.String r0 = "group_id"
            r2.LIZJ(r5, r0)
            r2.LIZJ(r4, r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            if (r0 == 0) goto Lda
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lda
            int r0 = r0.getStock_type()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lb3:
            java.lang.String r0 = "stock_type"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.commercialize.model.AdEventData r0 = r0.getAdEventData()
            if (r0 == 0) goto Lca
            java.lang.String r3 = r0.getHardtosoft()
        Lca:
            java.lang.String r0 = "hardtosoft"
            r2.LIZJ(r3, r0)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        Ld9:
            return
        Lda:
            r1 = r3
            goto Lb3
        Ldc:
            r1 = r3
            goto L5b
        Ldf:
            if (r4 != 0) goto L4e
        Le1:
            r4 = r5
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.goods.flavor.GoodsFeedsAnchor.LJJJJLL(java.lang.String):void");
    }

    public final String LJJJJIZL(String str) throws JSONException {
        JSONObject jSONObject;
        String tabName;
        Object objCreateFailure;
        JSONObject jSONObjectLIZ;
        FeedParam feedParamLJJ;
        String str2;
        JSONObject jSONObject2;
        String string;
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject = new JSONObject(str);
            } else {
                jSONObject = new JSONObject();
            }
            JSONObject jSONObject3 = LJJIFFI().b;
            boolean z = false;
            if (jSONObject3 != null && jSONObject3.has("nearby_track_params")) {
                z = true;
            }
            if (z && (jSONObject2 = LJJIFFI().b) != null && (string = JSONObjectProtectorUtils.getString(jSONObject2, "nearby_track_params")) != null && !TextUtils.isEmpty(string)) {
                JSONObject jSONObject4 = new JSONObject(string);
                Iterator<String> itKeys = jSONObject4.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, JSONObjectProtectorUtils.getString(jSONObject4, next));
                }
            }
            Aweme aweme = this.n;
            if (aweme != null && (str2 = aweme.respFrom) != null) {
                jSONObject.put("resp_from", str2);
            }
            VideoItemParams videoItemParams = this.c;
            String lifeVideoFavoriteInfo = null;
            if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
                tabName = feedParamLJJ.getTabName();
            } else {
                tabName = null;
            }
            if (Intrinsics.areEqual(tabName, "like")) {
                Aweme aweme2 = this.n;
                if (aweme2 != null) {
                    lifeVideoFavoriteInfo = aweme2.getLifeVideoFavoriteInfo();
                }
            } else if (Intrinsics.areEqual(tabName, "collection")) {
                Aweme aweme3 = this.n;
                if (aweme3 != null) {
                    lifeVideoFavoriteInfo = aweme3.getLifeVideoCollectInfo();
                }
            } else {
                Aweme aweme4 = this.n;
                if (aweme4 != null) {
                    lifeVideoFavoriteInfo = aweme4.getLifeVideoFavoriteInfo();
                }
            }
            if (lifeVideoFavoriteInfo != null && (jSONObjectLIZ = C1014680cP1.LIZ(lifeVideoFavoriteInfo)) != null) {
                Iterator<String> itKeys2 = jSONObjectLIZ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject.put(next2, jSONObjectLIZ.get(next2));
                }
            }
            Map<String, String> mapLJJIJ = C2401111IsM.LIZIZ.LJJIJ(this.b);
            if (mapLJJIJ != null) {
                try {
                    for (Map.Entry<String, String> entry : mapLJJIJ.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.goo.fla4.goo5", "bulifexi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.goo.fla4.goo5", "bulifexi", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0237 A[Catch: Exception -> 0x02a7, TRY_ENTER, TryCatch #0 {Exception -> 0x02a7, blocks: (B:96:0x01c2, B:97:0x01ca, B:101:0x01da, B:102:0x01de, B:104:0x01ea, B:105:0x0200, B:108:0x020c, B:109:0x0211, B:110:0x0217, B:113:0x0223, B:114:0x0228, B:115:0x022e, B:127:0x024f, B:131:0x0259, B:132:0x025e, B:134:0x0262, B:136:0x0268, B:138:0x026e, B:140:0x0274, B:143:0x027e, B:145:0x0286, B:148:0x028e, B:150:0x029e, B:120:0x0237, B:122:0x023d, B:124:0x0243, B:126:0x0249), top: B:158:0x01c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0286 A[Catch: Exception -> 0x02a7, TryCatch #0 {Exception -> 0x02a7, blocks: (B:96:0x01c2, B:97:0x01ca, B:101:0x01da, B:102:0x01de, B:104:0x01ea, B:105:0x0200, B:108:0x020c, B:109:0x0211, B:110:0x0217, B:113:0x0223, B:114:0x0228, B:115:0x022e, B:127:0x024f, B:131:0x0259, B:132:0x025e, B:134:0x0262, B:136:0x0268, B:138:0x026e, B:140:0x0274, B:143:0x027e, B:145:0x0286, B:148:0x028e, B:150:0x029e, B:120:0x0237, B:122:0x023d, B:124:0x0243, B:126:0x0249), top: B:158:0x01c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf A[Catch: Exception -> 0x02a5, TryCatch #2 {Exception -> 0x02a5, blocks: (B:10:0x003f, B:12:0x0077, B:14:0x007b, B:16:0x0081, B:48:0x00dc, B:51:0x00e2, B:53:0x00e8, B:55:0x00ec, B:56:0x00f2, B:59:0x010e, B:60:0x0113, B:61:0x011c, B:63:0x0128, B:65:0x0132, B:66:0x0137, B:68:0x013f, B:69:0x0142, B:70:0x0151, B:72:0x015d, B:74:0x0175, B:76:0x0179, B:90:0x01a6, B:91:0x01aa, B:95:0x01bd, B:86:0x0197, B:19:0x0088, B:21:0x0090, B:23:0x0094, B:29:0x00a0, B:31:0x00a4, B:33:0x00aa, B:35:0x00b0, B:42:0x00bf, B:44:0x00cd, B:78:0x017d, B:80:0x0181, B:82:0x0187, B:83:0x018b), top: B:162:0x003f, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e2 A[Catch: Exception -> 0x02a5, TRY_ENTER, TryCatch #2 {Exception -> 0x02a5, blocks: (B:10:0x003f, B:12:0x0077, B:14:0x007b, B:16:0x0081, B:48:0x00dc, B:51:0x00e2, B:53:0x00e8, B:55:0x00ec, B:56:0x00f2, B:59:0x010e, B:60:0x0113, B:61:0x011c, B:63:0x0128, B:65:0x0132, B:66:0x0137, B:68:0x013f, B:69:0x0142, B:70:0x0151, B:72:0x015d, B:74:0x0175, B:76:0x0179, B:90:0x01a6, B:91:0x01aa, B:95:0x01bd, B:86:0x0197, B:19:0x0088, B:21:0x0090, B:23:0x0094, B:29:0x00a0, B:31:0x00a4, B:33:0x00aa, B:35:0x00b0, B:42:0x00bf, B:44:0x00cd, B:78:0x017d, B:80:0x0181, B:82:0x0187, B:83:0x018b), top: B:162:0x003f, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128 A[Catch: Exception -> 0x02a5, TryCatch #2 {Exception -> 0x02a5, blocks: (B:10:0x003f, B:12:0x0077, B:14:0x007b, B:16:0x0081, B:48:0x00dc, B:51:0x00e2, B:53:0x00e8, B:55:0x00ec, B:56:0x00f2, B:59:0x010e, B:60:0x0113, B:61:0x011c, B:63:0x0128, B:65:0x0132, B:66:0x0137, B:68:0x013f, B:69:0x0142, B:70:0x0151, B:72:0x015d, B:74:0x0175, B:76:0x0179, B:90:0x01a6, B:91:0x01aa, B:95:0x01bd, B:86:0x0197, B:19:0x0088, B:21:0x0090, B:23:0x0094, B:29:0x00a0, B:31:0x00a4, B:33:0x00aa, B:35:0x00b0, B:42:0x00bf, B:44:0x00cd, B:78:0x017d, B:80:0x0181, B:82:0x0187, B:83:0x018b), top: B:162:0x003f, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015d A[Catch: Exception -> 0x02a5, TryCatch #2 {Exception -> 0x02a5, blocks: (B:10:0x003f, B:12:0x0077, B:14:0x007b, B:16:0x0081, B:48:0x00dc, B:51:0x00e2, B:53:0x00e8, B:55:0x00ec, B:56:0x00f2, B:59:0x010e, B:60:0x0113, B:61:0x011c, B:63:0x0128, B:65:0x0132, B:66:0x0137, B:68:0x013f, B:69:0x0142, B:70:0x0151, B:72:0x015d, B:74:0x0175, B:76:0x0179, B:90:0x01a6, B:91:0x01aa, B:95:0x01bd, B:86:0x0197, B:19:0x0088, B:21:0x0090, B:23:0x0094, B:29:0x00a0, B:31:0x00a4, B:33:0x00aa, B:35:0x00b0, B:42:0x00bf, B:44:0x00cd, B:78:0x017d, B:80:0x0181, B:82:0x0187, B:83:0x018b), top: B:162:0x003f, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0175 A[Catch: Exception -> 0x02a5, TryCatch #2 {Exception -> 0x02a5, blocks: (B:10:0x003f, B:12:0x0077, B:14:0x007b, B:16:0x0081, B:48:0x00dc, B:51:0x00e2, B:53:0x00e8, B:55:0x00ec, B:56:0x00f2, B:59:0x010e, B:60:0x0113, B:61:0x011c, B:63:0x0128, B:65:0x0132, B:66:0x0137, B:68:0x013f, B:69:0x0142, B:70:0x0151, B:72:0x015d, B:74:0x0175, B:76:0x0179, B:90:0x01a6, B:91:0x01aa, B:95:0x01bd, B:86:0x0197, B:19:0x0088, B:21:0x0090, B:23:0x0094, B:29:0x00a0, B:31:0x00a4, B:33:0x00aa, B:35:0x00b0, B:42:0x00bf, B:44:0x00cd, B:78:0x017d, B:80:0x0181, B:82:0x0187, B:83:0x018b), top: B:162:0x003f, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJJJJ(boolean r26) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.goods.flavor.GoodsFeedsAnchor.LJJJJJ(boolean):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.goods.GoodsAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) {
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        C037G c037g;
        super.LJIILLIIL(jSONObject, aweme);
        EventBusWrapper.register(this);
        String strLJJJJJ = LJJJJJ(false);
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && anchorInfo.openGrouponAuto && (LJJJJL(strLJJJJJ) || (((c037g = (C037G) PoiFixAutoOpenLynxPopupSetting.LIZ.getValue()) == null || (!Intrinsics.areEqual(c037g.LIZ(), Boolean.FALSE))) && strLJJJJJ != null && StringsKt__StringsJVMKt.startsWith$default(strLJJJJJ, "aweme://lynxview_popup", false, 2, null)))) {
            LJJJJJL();
            if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null) {
                anchorInfo2.openGrouponAuto = false;
            }
        }
        if (PoiVideoGoodsInnerChannelPrefetch.LIZIZ) {
            try {
                if (new C1489940olZ(aweme).LIZ().optInt("is_recommend_product") == 1) {
                    C16XP.LIZIZ(C20028013Hv.LIZ(aweme, this.b));
                    C1523430pda.LIZ.LIZLLL();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.goo.fla4.goo5", "bi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsFeedsAnchor(ViewGroup parent, Activity activity, String eventType) {
        super(parent, activity, eventType);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.G = new C207712169r(parent, this, LJJIFFI(), LJIJJ());
    }
}
