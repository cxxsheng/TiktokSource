package com.ss.android.ugc.aweme.poi.anchor.v2.goods;

import X.AnonymousClass1689;
import X.C037G;
import X.C09BC;
import X.C1001440c3f;
import X.C1002310c54;
import X.C1014680cP1;
import X.C1025120cfr;
import X.C1354850lFg;
import X.C1488570ojM;
import X.C1489930olY;
import X.C1523430pda;
import X.C168U;
import X.C168W;
import X.C169D;
import X.C169H;
import X.C169S;
import X.C16A4;
import X.C16AX;
import X.C16B1;
import X.C16BC;
import X.C16XP;
import X.C1756200vh1;
import X.C193I;
import X.C19XY;
import X.C20028013Hv;
import X.C207669168a;
import X.C207670168b;
import X.C207688168t;
import X.C207705169k;
import X.C207711169q;
import X.C207715169u;
import X.C2401111IsM;
import X.InterfaceC1659530tB6;
import X.InterfaceC207693168y;
import X.InterfaceC21562519Ka;
import Y.AObjectS0S0400001_42;
import Y.AObjectS166S0100000_29;
import Y.AObjectS179S0100000_42;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.locallife.FeedAdsLocalLifeMobServiceImpl;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.ab.PoiVideoGoodsInnerChannelPrefetch;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiFixAutoOpenLynxPopupSetting;
import com.ss.android.ugc.aweme.poi.anchor.v2.goods.GoodsFeedAnchorV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2;
import com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.DcmInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GoodsFeedAnchorV2 extends C168W {
    public final C169H D;
    public boolean E;
    public C1025120cfr F;
    public final List<Observer<C09BC>> G;
    public boolean H;
    public boolean I;

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final AnonymousClass1689 LJJIJLIJ() {
        return this.D;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIJIIJI() throws JSONException {
        LJJJJIZL("leave");
    }

    @Override // X.InterfaceC21564619Kv
    public final void LJI() {
        C169S c169s = this.D.c;
        c169s.d = true;
        c169s.g.b.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJIJ() {
        LJJJI(0L);
        ALog.d("Goods-AnchorV2", "expendPoiAnchor");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIJL() {
        ALog.d("Goods-AnchorV2", "shrinkPoiAnchor");
        C169S c169s = this.D.c;
        c169s.d = false;
        c169s.c.cancel();
    }

    @Override // X.C16MC
    public final void onClose() {
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        C1488570ojM.LIZ = false;
        if (!this.E && (videoItemParams = this.c) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.LJJIL(this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void LIZLLL() {
        String aid;
        super.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select : Aweme: ");
        Aweme aweme = this.k;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.d("Goods-AnchorV2", StringBuilderCache.release(sb));
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.169l
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v10, types: [T, java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r2v36 */
            /* JADX WARN: Type inference failed for: r2v37 */
            @Override // java.lang.Runnable
            public final void run() {
                C1318760kJT c1318760kJT;
                androidx.lifecycle.Observer aObjectS166S0100000_29;
                String str;
                C1318760kJT c1318760kJT2;
                Aweme aweme2;
                ?? ValueOf;
                Number numberValueOf;
                int duration;
                GoodsFeedAnchorV2 goodsFeedAnchorV2 = this.a;
                VideoItemParams videoItemParams = goodsFeedAnchorV2.c;
                if (videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
                    Iterator it = ((ArrayList) goodsFeedAnchorV2.G).iterator();
                    while (it.hasNext()) {
                        c1318760kJT.dl1((androidx.lifecycle.Observer) it.next());
                    }
                    long jLJII = C207705169k.LJII(goodsFeedAnchorV2.k);
                    VideoItemParams videoItemParams2 = goodsFeedAnchorV2.c;
                    if (videoItemParams2 != null && (c1318760kJT2 = videoItemParams2.mDataCenter) != null && (aweme2 = goodsFeedAnchorV2.LJJI().d) != null && jLJII != -1) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        if (C21629519e6.LJJJIL(aweme2)) {
                            if (aweme2.getMusic() == null) {
                                duration = 0;
                            } else {
                                Music music = aweme2.getMusic();
                                Intrinsics.checkNotNull(music);
                                duration = music.getDuration() * 1000;
                            }
                            ValueOf = Integer.valueOf(duration);
                        } else {
                            ValueOf = aweme2.duration;
                        }
                        objectRef.element = ValueOf;
                        if (ValueOf != 0) {
                            ValueOf.intValue();
                            if (jLJII >= 0) {
                                if (jLJII > ((Number) objectRef.element).intValue()) {
                                    numberValueOf = Integer.valueOf(((Number) objectRef.element).intValue() - 1);
                                } else if (((Number) objectRef.element).intValue() > 0) {
                                    numberValueOf = Long.valueOf(jLJII);
                                }
                                float fFloatValue = numberValueOf.floatValue();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("video duration:");
                                sb2.append(objectRef.element);
                                sb2.append(", extend time ");
                                sb2.append(jLJII);
                                sb2.append(" and target progress :");
                                sb2.append(fFloatValue);
                                ALog.d("Goods-ExpandViewV2", StringBuilderCache.release(sb2));
                                AObjectS0S0400001_42 aObjectS0S0400001_42 = new AObjectS0S0400001_42(objectRef, goodsFeedAnchorV2, aweme2, fFloatValue, c1318760kJT2, 1);
                                ((ArrayList) goodsFeedAnchorV2.G).add(aObjectS0S0400001_42);
                                c1318760kJT2.al1("video_progress", aObjectS0S0400001_42, false);
                            }
                        }
                    }
                    for (AnchorIntentionAction anchorIntentionAction : C207705169k.LJI(goodsFeedAnchorV2.k)) {
                        int[] iArr = C16AA.LIZ;
                        int i = iArr[anchorIntentionAction.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                aObjectS166S0100000_29 = new Observer() { // from class: X.03Bz
                                    @Override // androidx.lifecycle.Observer
                                    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                                    }
                                };
                            } else {
                                aObjectS166S0100000_29 = new AObjectS179S0100000_42(goodsFeedAnchorV2, 129);
                            }
                        } else {
                            aObjectS166S0100000_29 = new AObjectS166S0100000_29(goodsFeedAnchorV2, 193);
                        }
                        int i2 = iArr[anchorIntentionAction.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                str = "feed_focus_from_avatar";
                            }
                        } else {
                            str = "video_digg";
                        }
                        ((ArrayList) goodsFeedAnchorV2.G).add(aObjectS166S0100000_29);
                        c1318760kJT.al1(str, aObjectS166S0100000_29, false);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void LJ() throws JSONException {
        String aid;
        super.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unselect : Aweme: ");
        Aweme aweme = this.k;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.d("Goods-AnchorV2", StringBuilderCache.release(sb));
        LJJJJIZL("slide");
    }

    @Override // X.C168W, com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void onDestroyView() {
        String aid;
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.169L
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1318760kJT c1318760kJT;
                GoodsFeedAnchorV2 goodsFeedAnchorV2 = this.a;
                VideoItemParams videoItemParams = goodsFeedAnchorV2.c;
                if (videoItemParams != null) {
                    c1318760kJT = videoItemParams.mDataCenter;
                } else {
                    c1318760kJT = null;
                }
                Iterator it = ((ArrayList) goodsFeedAnchorV2.G).iterator();
                while (it.hasNext()) {
                    androidx.lifecycle.Observer observer = (androidx.lifecycle.Observer) it.next();
                    if (c1318760kJT != null) {
                        c1318760kJT.dl1(observer);
                    }
                }
            }
        });
        this.I = false;
        Aweme aweme = this.k;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        ((HashMap) C1756200vh1.LIZ).remove(aid);
    }

    public final void LJJJJ() {
        this.E = false;
        String strLJJJIL = LJJJIL(true);
        if (strLJJJIL == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("goods anchor open url:");
        sb.append(strLJJJIL);
        ALog.d("Goods-AnchorV2", StringBuilderCache.release(sb));
        String aid = null;
        if (StringsKt__StringsJVMKt.startsWith$default(strLJJJIL, "aweme://lynxview_popup", false, 2, null)) {
            String queryParameter = Uri.parse(strLJJJIL).getQueryParameter("life_bullet_lynx_resize_video");
            IPoiOpenPageService iPoiOpenPageServiceLJIIJJI = PoiOpenPageServiceImpl.LJIIJJI();
            if (iPoiOpenPageServiceLJIIJJI == null) {
                return;
            }
            if (TextUtils.equals(ProfileManager.VERSION, queryParameter)) {
                Activity activity = this.A;
                C19XY c19xy = new C19XY(this.c, LJIJJ());
                C16BC c16bc = new C16BC(this.c);
                Aweme aweme = this.k;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                iPoiOpenPageServiceLJIIJJI.LJI(activity, strLJJJIL, c19xy, c16bc, aid);
            } else {
                iPoiOpenPageServiceLJIIJJI.LJFF(this.A, strLJJJIL, new C16BC(this.c));
            }
        } else if (LJJJJI(strLJJJIL)) {
            this.E = true;
            C1488570ojM.LIZ = true;
            PoiOpenPageServiceImpl.LJIIJJI().LIZIZ(this.A, strLJJJIL, this, this.c, null);
        } else {
            SmartRouter.buildRoute(this.A, strLJJJIL).open();
        }
        C2401111IsM.LIZIZ.LJJI(this.k, this.b);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIIZI() throws JSONException {
        String microAppId;
        PoiViewModelV2 poiViewModelV2;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        DcmInfo dcmInfo;
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = LJJI().l;
        if (poiTradeGoodsLifeComment != null) {
            microAppId = poiTradeGoodsLifeComment.getMicroAppId();
        } else {
            microAppId = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(microAppId)) {
            C168U c168uLJIJI = LJIJI();
            C207711169q c207711169qLJJI = LJJI();
            String str = this.b;
            c168uLJIJI.getClass();
            if (c207711169qLJJI != null) {
                C207670168b c207670168b = new C207670168b();
                c207670168b.LIZ(c207711169qLJJI.d);
                c207670168b.LIZIZ(str, "product_anchor");
                C168U.LIZJ(c207670168b, c207711169qLJJI);
                C1002310c54.LIZLLL(c207670168b.LIZ, c207670168b.toJson());
            }
        }
        C207688168t c207688168t = new C207688168t("life_anchor_entrance_show");
        c207688168t.LJI(LJJI(), "poi_view_model");
        c207688168t.LJFF(new C1354850lFg(this.A, LJJI().d, LJJI().e));
        LJJI().getClass();
        c207688168t.LJII(false);
        c207688168t.LJI("new", "anchor_frame");
        QUIModuleBusinessScene qUIModuleBusinessScene = this.d;
        QUIModuleBusinessScene qUIModuleBusinessScene2 = QUIModuleBusinessScene.COMMENT;
        if (qUIModuleBusinessScene == qUIModuleBusinessScene2) {
            c207688168t.LJI("comment_panel", "show_from");
        }
        QUIModuleBusinessScene qUIModuleBusinessScene3 = this.d;
        QUIModuleBusinessScene qUIModuleBusinessScene4 = QUIModuleBusinessScene.FEED_LAYER_MASK;
        if (qUIModuleBusinessScene3 == qUIModuleBusinessScene4) {
            c207688168t.LJI("title_toast", "show_from");
        }
        QUIModuleBusinessScene qUIModuleBusinessScene5 = this.d;
        QUIModuleBusinessScene qUIModuleBusinessScene6 = QUIModuleBusinessScene.RELATED_VIDEO;
        if (qUIModuleBusinessScene5 == qUIModuleBusinessScene6) {
            c207688168t.LJI("related_video_page", "show_from");
        }
        QUIModuleBusinessScene qUIModuleBusinessScene7 = this.d;
        QUIModuleBusinessScene qUIModuleBusinessScene8 = QUIModuleBusinessScene.FEED_PLAYER_CTRL;
        if (qUIModuleBusinessScene7 == qUIModuleBusinessScene8) {
            c207688168t.LJI("player_ctrl_mode", "show_from");
        }
        QUIModuleBusinessScene qUIModuleBusinessScene9 = this.d;
        QUIModuleBusinessScene qUIModuleBusinessScene10 = QUIModuleBusinessScene.FEED;
        if (qUIModuleBusinessScene9 == qUIModuleBusinessScene10) {
            c207688168t.LJI(ProfileManager.VERSION, "is_from_feed_label");
        } else {
            c207688168t.LJI("0", "is_from_feed_label");
        }
        c207688168t.LIZJ();
        FeedAdsLocalLifeMobServiceImpl.LJ().LIZ(LJJI().d);
        if (C193I.LJIIJ(this.k, this.b)) {
            LJJJJJ("anchor_ad_entrance_show");
        }
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", LJJI().e)) {
            C207688168t c207688168t2 = new C207688168t("general_show");
            c207688168t2.LJI(LJJI(), "poi_view_model");
            c207688168t2.LJFF(new C1354850lFg(this.A, LJJI().d, LJJI().e));
            c207688168t2.LJI(this.A, "activity");
            c207688168t2.LJI(LJIJI(), "poi_event_helper");
            String dcm = null;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d546319", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t2.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            Aweme aweme = LJJI().d;
            if (aweme != null && (dcmInfo = aweme.getDcmInfo()) != null) {
                dcm = dcmInfo.getDcm();
            }
            c207688168t2.LJI(dcm, "dcm");
            C16B1 c16b1LJJI = LJJI();
            if ((c16b1LJJI instanceof PoiViewModelV2) && (poiViewModelV2 = (PoiViewModelV2) c16b1LJJI) != null && (mutableLiveData = poiViewModelV2.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t2.LJ(1, "if_new_type");
            }
            if (this.d == qUIModuleBusinessScene4) {
                c207688168t2.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(null, new GoodsFeedAnchorV2$mobGeneralShow$1(c207688168t2));
            c207688168t2.LJI(LJJI().d, "aweme");
            c207688168t2.LJI(LJJI().e, "event_type");
            c207688168t2.LJI(LJJI().b, "request_id");
            LJJI().getClass();
            c207688168t2.LJII(false);
            if (this.d == qUIModuleBusinessScene2) {
                c207688168t2.LJI("comment_panel", "show_from");
            }
            if (this.d == qUIModuleBusinessScene4) {
                c207688168t2.LJI("title_toast", "show_from");
            }
            if (this.d == qUIModuleBusinessScene6) {
                c207688168t2.LJI("related_video_page", "show_from");
            }
            if (this.d == qUIModuleBusinessScene8) {
                c207688168t2.LJI("player_ctrl_mode", "show_from");
            }
            if (this.d == qUIModuleBusinessScene10) {
                c207688168t2.LJI(ProfileManager.VERSION, "is_from_feed_label");
            } else {
                c207688168t2.LJI("0", "is_from_feed_label");
            }
            c207688168t2.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void onClick(View view) {
        super.onClick(view);
        if (PhotosScaleService.INSTANCE.LJI(PhotoScaleScene.POI, new ALambdaS873S0100000_42(this, 462))) {
            return;
        }
        LJJJJ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseGoodsDetailPage(C1001440c3f event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.k;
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

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJII(C16AX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AnchorIntentionAction anchorIntentionActionZk1 = LJJI().Zk1(event);
        this.D.c.LIZJ(anchorIntentionActionZk1);
        if (C207705169k.LJI(this.k).contains(anchorIntentionActionZk1)) {
            LJJJI(300L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new anchor event:");
        sb.append(event);
        ALog.d("Goods-AnchorV2", StringBuilderCache.release(sb));
    }

    public final void LJJJI(long j) {
        if (LJJI().a == QUIModuleBusinessScene.FEED_PLAYER_CTRL || this.I) {
            return;
        }
        if (j == 0) {
            this.I = true;
            ThreadUtils.runOnUiThread(new C169D(this));
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "GoodsFeedAnchorV2_expendPoiAnchor_handler");
            transmitHandler.postDelayed(new Runnable() { // from class: X.169V
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GoodsFeedAnchorV2 goodsFeedAnchorV2 = this.a;
                    goodsFeedAnchorV2.getClass();
                    ThreadUtils.runOnUiThread(new C169D(goodsFeedAnchorV2));
                }
            }, j);
        }
    }

    public final boolean LJJJJI(String str) {
        if (str == null) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!TextUtils.equals(uri.getHost(), "poi") || !TextUtils.equals(uri.getPath(), "/goodsdetail") || !TextUtils.equals(uri.getQueryParameter("popup"), ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public final void LJJJJIZL(String reason) throws JSONException {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!LJJIIJ()) {
            C16A4 c16a4 = this.D.c.e;
            Long lValueOf = null;
            if (c16a4 != null) {
                boolValueOf = Boolean.valueOf(c16a4.LIZIZ);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && !this.j) {
                this.j = true;
                JSONObject jSONObject = new JSONObject();
                if (this.D.c.d) {
                    jSONObject.put("status", "success");
                    C16A4 c16a42 = this.D.c.e;
                    if (c16a42 != null) {
                        lValueOf = Long.valueOf(c16a42.LIZJ);
                    }
                    jSONObject.put("show_time", lValueOf);
                } else {
                    jSONObject.put("status", "fail");
                    jSONObject.put("fail_reason", reason);
                }
                LJIJI().LJ(jSONObject);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ(java.lang.String r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            if (r0 == 0) goto Ld9
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Ld9
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Ld9
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            java.lang.String r6 = "anchor_type"
            java.lang.String r5 = ""
            if (r0 == 0) goto Le1
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r0.commonAnchor
            if (r0 == 0) goto Le1
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto Le1
            java.lang.String r1 = r0.tracerInfo
            if (r1 == 0) goto Le1
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L34
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L34
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L34
            goto L47
        L34:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.an.v2.goo.goo6"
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
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            r3 = 0
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L5b:
            java.lang.String r0 = "anchor"
            X.12Zc r2 = r2.LJ(r0, r1, r8, r3)
            java.lang.String r1 = r7.b
            java.lang.String r0 = "enter_from"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            if (r0 == 0) goto L72
            java.lang.String r1 = r0.getAuthorUid()
            if (r1 != 0) goto L73
        L72:
            r1 = r5
        L73:
            java.lang.String r0 = "author_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            if (r0 == 0) goto L88
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r0.commonAnchor
            if (r0 == 0) goto L88
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto L88
            java.lang.String r1 = r0.id
            if (r1 != 0) goto L89
        L88:
            r1 = r5
        L89:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.getGroupId()
            if (r0 == 0) goto L99
            r5 = r0
        L99:
            java.lang.String r0 = "group_id"
            r2.LIZJ(r5, r0)
            r2.LIZJ(r4, r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            if (r0 == 0) goto Lda
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lda
            int r0 = r0.getStock_type()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lb3:
            java.lang.String r0 = "stock_type"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.goods.GoodsFeedAnchorV2.LJJJJJ(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIIJZLJL(Integer num) throws JSONException {
        String microAppId;
        String str;
        String dcm;
        PoiViewModelV2 poiViewModelV2;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        DcmInfo dcmInfo;
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = LJJI().l;
        if (poiTradeGoodsLifeComment != null) {
            microAppId = poiTradeGoodsLifeComment.getMicroAppId();
        } else {
            microAppId = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(microAppId)) {
            C168U c168uLJIJI = LJIJI();
            C207711169q c207711169qLJJI = LJJI();
            String str2 = this.b;
            c168uLJIJI.getClass();
            if (c207711169qLJJI != null) {
                C207669168a c207669168a = new C207669168a();
                c207669168a.LIZ(c207711169qLJJI.d);
                c207669168a.LIZIZ(str2, "product_anchor");
                C168U.LIZJ(c207669168a, c207711169qLJJI);
                C1002310c54.LIZLLL(c207669168a.LIZ, c207669168a.toJson());
            }
        }
        C207688168t c207688168t = new C207688168t("life_anchor_entrance_click");
        c207688168t.LJI(LJJI(), "poi_view_model");
        c207688168t.LJFF(new C1354850lFg(this.A, LJJI().d, LJJI().e));
        LJJI().getClass();
        c207688168t.LJII(false);
        c207688168t.LIZLLL = new InterfaceC207693168y() { // from class: X.169P
            @Override // X.InterfaceC207693168y
            public final void LIZ(InterfaceC207680168l interfaceC207680168l) {
                String str3;
                if (this.LIZ.D.c.d) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                interfaceC207680168l.put("tag_show", str3);
            }
        };
        if (this.d == QUIModuleBusinessScene.FEED) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c207688168t.LJI(str, "is_from_feed_label");
        c207688168t.LJI("new", "anchor_frame");
        c207688168t.LIZJ();
        LJIJI().LIZLLL();
        if (C193I.LJIIJ(this.k, this.b)) {
            LJJJJJ("anchor_ad_entrance_click");
        }
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", LJJI().e)) {
            C207688168t c207688168t2 = new C207688168t("general_click");
            c207688168t2.LJI(LJJI().e, "event_type");
            c207688168t2.LJI(LJJI().b, "request_id");
            c207688168t2.LJFF(new C1354850lFg(this.A, LJJI().d, LJJI().e));
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d546319", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t2.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            Aweme aweme = LJJI().d;
            if (aweme != null && (dcmInfo = aweme.getDcmInfo()) != null) {
                dcm = dcmInfo.getDcm();
            } else {
                dcm = null;
            }
            c207688168t2.LJI(dcm, "dcm");
            C16B1 c16b1LJJI = LJJI();
            if ((c16b1LJJI instanceof PoiViewModelV2) && (poiViewModelV2 = (PoiViewModelV2) c16b1LJJI) != null && (mutableLiveData = poiViewModelV2.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t2.LJ(1, "if_new_type");
            }
            if (this.d == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c207688168t2.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(null, new GoodsFeedAnchorV2$mobGeneralClick$1(c207688168t2));
            c207688168t2.LJI(LJJI().d, "aweme");
            LJJI().getClass();
            c207688168t2.LJII(false);
            c207688168t2.LIZLLL = new InterfaceC207693168y() { // from class: X.169Q
                @Override // X.InterfaceC207693168y
                public final void LIZ(InterfaceC207680168l interfaceC207680168l) {
                    String str3;
                    if (this.LIZ.D.c.d) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    interfaceC207680168l.put("tag_show", str3);
                }
            };
            c207688168t2.LIZJ();
        }
    }

    public final String LJJJ(String str) throws JSONException {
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
            JSONObject jSONObject3 = LJJI().b;
            boolean z = false;
            if (jSONObject3 != null && jSONObject3.has("nearby_track_params")) {
                z = true;
            }
            if (z && (jSONObject2 = LJJI().b) != null && (string = JSONObjectProtectorUtils.getString(jSONObject2, "nearby_track_params")) != null && !TextUtils.isEmpty(string)) {
                JSONObject jSONObject4 = new JSONObject(string);
                Iterator<String> itKeys = jSONObject4.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, JSONObjectProtectorUtils.getString(jSONObject4, next));
                }
            }
            Aweme aweme = this.k;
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
                Aweme aweme2 = this.k;
                if (aweme2 != null) {
                    lifeVideoFavoriteInfo = aweme2.getLifeVideoFavoriteInfo();
                }
            } else if (Intrinsics.areEqual(tabName, "collection")) {
                Aweme aweme3 = this.k;
                if (aweme3 != null) {
                    lifeVideoFavoriteInfo = aweme3.getLifeVideoCollectInfo();
                }
            } else {
                Aweme aweme4 = this.k;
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
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.v2.goo.goo6", "bulifexi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.goo.goo6", "bulifexi", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0211 A[Catch: Exception -> 0x0280, TRY_ENTER, TryCatch #0 {Exception -> 0x0280, blocks: (B:92:0x019c, B:93:0x01a4, B:97:0x01b4, B:98:0x01b8, B:100:0x01c4, B:101:0x01da, B:104:0x01e6, B:105:0x01eb, B:106:0x01f1, B:109:0x01fd, B:110:0x0202, B:111:0x0208, B:123:0x0229, B:127:0x0233, B:128:0x0238, B:130:0x023c, B:132:0x0242, B:134:0x0248, B:136:0x024e, B:139:0x0258, B:141:0x0260, B:144:0x0268, B:146:0x0278, B:116:0x0211, B:118:0x0217, B:120:0x021d, B:122:0x0223), top: B:155:0x019c }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0260 A[Catch: Exception -> 0x0280, TryCatch #0 {Exception -> 0x0280, blocks: (B:92:0x019c, B:93:0x01a4, B:97:0x01b4, B:98:0x01b8, B:100:0x01c4, B:101:0x01da, B:104:0x01e6, B:105:0x01eb, B:106:0x01f1, B:109:0x01fd, B:110:0x0202, B:111:0x0208, B:123:0x0229, B:127:0x0233, B:128:0x0238, B:130:0x023c, B:132:0x0242, B:134:0x0248, B:136:0x024e, B:139:0x0258, B:141:0x0260, B:144:0x0268, B:146:0x0278, B:116:0x0211, B:118:0x0217, B:120:0x021d, B:122:0x0223), top: B:155:0x019c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099 A[Catch: Exception -> 0x0282, TryCatch #2 {Exception -> 0x0282, blocks: (B:6:0x0021, B:8:0x0059, B:10:0x005d, B:12:0x0063, B:42:0x00b6, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00cc, B:53:0x00e8, B:54:0x00ed, B:55:0x00f6, B:57:0x0102, B:59:0x010c, B:60:0x0111, B:62:0x0119, B:63:0x011c, B:64:0x012b, B:66:0x0137, B:68:0x014f, B:70:0x0153, B:86:0x0180, B:87:0x0184, B:91:0x0197, B:82:0x0171, B:15:0x006a, B:17:0x0072, B:19:0x0076, B:24:0x0081, B:26:0x0085, B:28:0x0089, B:30:0x008d, B:36:0x0099, B:38:0x00a7, B:72:0x0157, B:74:0x015b, B:76:0x015f, B:78:0x0163, B:79:0x0165), top: B:159:0x0021, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc A[Catch: Exception -> 0x0282, TRY_ENTER, TryCatch #2 {Exception -> 0x0282, blocks: (B:6:0x0021, B:8:0x0059, B:10:0x005d, B:12:0x0063, B:42:0x00b6, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00cc, B:53:0x00e8, B:54:0x00ed, B:55:0x00f6, B:57:0x0102, B:59:0x010c, B:60:0x0111, B:62:0x0119, B:63:0x011c, B:64:0x012b, B:66:0x0137, B:68:0x014f, B:70:0x0153, B:86:0x0180, B:87:0x0184, B:91:0x0197, B:82:0x0171, B:15:0x006a, B:17:0x0072, B:19:0x0076, B:24:0x0081, B:26:0x0085, B:28:0x0089, B:30:0x008d, B:36:0x0099, B:38:0x00a7, B:72:0x0157, B:74:0x015b, B:76:0x015f, B:78:0x0163, B:79:0x0165), top: B:159:0x0021, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102 A[Catch: Exception -> 0x0282, TryCatch #2 {Exception -> 0x0282, blocks: (B:6:0x0021, B:8:0x0059, B:10:0x005d, B:12:0x0063, B:42:0x00b6, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00cc, B:53:0x00e8, B:54:0x00ed, B:55:0x00f6, B:57:0x0102, B:59:0x010c, B:60:0x0111, B:62:0x0119, B:63:0x011c, B:64:0x012b, B:66:0x0137, B:68:0x014f, B:70:0x0153, B:86:0x0180, B:87:0x0184, B:91:0x0197, B:82:0x0171, B:15:0x006a, B:17:0x0072, B:19:0x0076, B:24:0x0081, B:26:0x0085, B:28:0x0089, B:30:0x008d, B:36:0x0099, B:38:0x00a7, B:72:0x0157, B:74:0x015b, B:76:0x015f, B:78:0x0163, B:79:0x0165), top: B:159:0x0021, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0137 A[Catch: Exception -> 0x0282, TryCatch #2 {Exception -> 0x0282, blocks: (B:6:0x0021, B:8:0x0059, B:10:0x005d, B:12:0x0063, B:42:0x00b6, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00cc, B:53:0x00e8, B:54:0x00ed, B:55:0x00f6, B:57:0x0102, B:59:0x010c, B:60:0x0111, B:62:0x0119, B:63:0x011c, B:64:0x012b, B:66:0x0137, B:68:0x014f, B:70:0x0153, B:86:0x0180, B:87:0x0184, B:91:0x0197, B:82:0x0171, B:15:0x006a, B:17:0x0072, B:19:0x0076, B:24:0x0081, B:26:0x0085, B:28:0x0089, B:30:0x008d, B:36:0x0099, B:38:0x00a7, B:72:0x0157, B:74:0x015b, B:76:0x015f, B:78:0x0163, B:79:0x0165), top: B:159:0x0021, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014f A[Catch: Exception -> 0x0282, TryCatch #2 {Exception -> 0x0282, blocks: (B:6:0x0021, B:8:0x0059, B:10:0x005d, B:12:0x0063, B:42:0x00b6, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00cc, B:53:0x00e8, B:54:0x00ed, B:55:0x00f6, B:57:0x0102, B:59:0x010c, B:60:0x0111, B:62:0x0119, B:63:0x011c, B:64:0x012b, B:66:0x0137, B:68:0x014f, B:70:0x0153, B:86:0x0180, B:87:0x0184, B:91:0x0197, B:82:0x0171, B:15:0x006a, B:17:0x0072, B:19:0x0076, B:24:0x0081, B:26:0x0085, B:28:0x0089, B:30:0x008d, B:36:0x0099, B:38:0x00a7, B:72:0x0157, B:74:0x015b, B:76:0x015f, B:78:0x0163, B:79:0x0165), top: B:159:0x0021, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJJIL(boolean r26) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.goods.GoodsFeedAnchorV2.LJJJIL(boolean):java.lang.String");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsFeedAnchorV2(ViewGroup parent, Activity activity, String eventType) {
        super(parent, activity, eventType);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.D = new C169H(parent, this, LJJI(), LJIJI());
        this.G = new ArrayList();
    }

    @Override // X.C168W, com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void LJIIJ(Aweme aweme, JSONObject jSONObject, C1025120cfr c1025120cfr) {
        String aid;
        C037G c037g;
        String str;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorTextInfo anchorTextInfo;
        super.LJIIJ(aweme, jSONObject, c1025120cfr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind : Aweme: ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.d("Goods-AnchorV2", StringBuilderCache.release(sb));
        this.F = c1025120cfr;
        EventBusWrapper.register(this);
        if (c1025120cfr != null) {
            String strLJ = C207705169k.LJ(aweme);
            if (!TextUtils.isEmpty(C207705169k.LJ(aweme))) {
                AnchorTextInfo anchorTextInfo2 = new AnchorTextInfo(strLJ, null, null, null, Boolean.FALSE);
                InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ = C207705169k.LJIIIIZZ(c1025120cfr);
                if (interfaceC21562519KaLJIIIIZZ != null) {
                    interfaceC21562519KaLJIIIIZZ.LJLIIL(anchorTextInfo2, true);
                }
            }
            if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (anchorTextInfo = commonAnchorBasicInfoStruct.funcDesc) != null) {
                str = anchorTextInfo.content;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                AnchorAnimation anchorAnimation = new AnchorAnimation(Integer.valueOf(AnchorAnimationType.Default.getValue()), 0L, 0L);
                InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ2 = C207705169k.LJIIIIZZ(c1025120cfr);
                if (interfaceC21562519KaLJIIIIZZ2 != null) {
                    interfaceC21562519KaLJIIIIZZ2.k(anchorAnimation);
                }
            } else {
                AnchorAnimation anchorAnimation2 = new AnchorAnimation(Integer.valueOf(AnchorAnimationType.ManualControl.getValue()), 0L, 0L);
                InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ3 = C207705169k.LJIIIIZZ(c1025120cfr);
                if (interfaceC21562519KaLJIIIIZZ3 != null) {
                    interfaceC21562519KaLJIIIIZZ3.k(anchorAnimation2);
                }
            }
        }
        String strLJJJIL = LJJJIL(false);
        if (aweme != null && aweme.openGrouponAutoV2 && (LJJJJI(strLJJJIL) || (((c037g = (C037G) PoiFixAutoOpenLynxPopupSetting.LIZ.getValue()) == null || (!Intrinsics.areEqual(c037g.LIZ(), Boolean.FALSE))) && strLJJJIL != null && StringsKt__StringsJVMKt.startsWith$default(strLJJJIL, "aweme://lynxview_popup", false, 2, null)))) {
            LJJJJ();
            if (aweme != null) {
                aweme.openGrouponAutoV2 = false;
            }
        }
        if (PoiVideoGoodsInnerChannelPrefetch.LIZIZ) {
            try {
                if (new C1489930olY(aweme).LIZ().optInt("is_recommend_product") == 1) {
                    C16XP.LIZIZ(C20028013Hv.LIZIZ(aweme, this.b));
                    C1523430pda.LIZ.LIZLLL();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.goo.goo6", "bi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
