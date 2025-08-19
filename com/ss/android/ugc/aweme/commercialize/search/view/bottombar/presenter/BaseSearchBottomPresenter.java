package com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter;

import X.C0G0D;
import X.C0YUT;
import X.C1678590tfq;
import X.C870250XyG;
import X.C875460YFx;
import X.C877350YNe;
import X.C877410YNk;
import X.C877950YPm;
import X.C879230YUk;
import X.C879300YUr;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.SearchAdBottomBar;
import com.ss.android.ugc.aweme.discover.absettings.EcomSearchAdCardBcmSupport;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class BaseSearchBottomPresenter {
    public final SearchAdBottomBar LIZ;
    public final Aweme LIZIZ;
    public Function0<Unit> LIZJ;
    public ICommercializeFlowFeedCallback LIZLLL;
    public Context LJ;
    public int LJFF;
    public final AwemeRawAd LJI;
    public final Lazy LJII;
    public final int LJIIIIZZ;
    public final Lazy LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;

    public void LJIILIIL() {
        this.LJIIJ = false;
    }

    public void LJIILJJIL() {
    }

    public void LJIILL() {
    }

    public void LJIIZILJ(int i, String str) {
    }

    public int LIZIZ() {
        return UnitUtils.dp2px(-40.0d);
    }

    public final int LIZJ() {
        return ((Number) this.LJIIIZ.getValue()).intValue();
    }

    public final int LIZLLL() {
        return ((Number) this.LJII.getValue()).intValue();
    }

    public final boolean LJII() {
        AwemeRawAd awemeRawAd = this.LJI;
        if (awemeRawAd != null && 2 == awemeRawAd.getOutFlowButtonStyle()) {
            return true;
        }
        return false;
    }

    public void LJIIIIZZ() {
        SimpleDraweeView bottomBarIcon = this.LIZ.getBottomBarIcon();
        if (bottomBarIcon != null) {
            bottomBarIcon.setImageResource(LJ(false));
        }
    }

    public int LJFF() {
        if (!LJII()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.__res_0x7f060035);
        }
        if (C877350YNe.LIZIZ(this.LJIIJJI)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.__res_0x7f060127);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.__res_0x7f06004e);
    }

    public void LJIIJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.LIZ.getVisibility() != 0 || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZIZ)) == null) {
            return;
        }
        if (awemeRawAdLIZIZ.getShowButtonSeconds() <= 0) {
            this.LIZ.setMargin(0);
            Function0<Unit> function0 = this.LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
            LJIIIZ();
        } else {
            this.LIZ.setMargin(LIZIZ());
        }
        if (awemeRawAdLIZIZ.getShowButtonColorSeconds() <= 0) {
            LJIIJJI();
        } else {
            LJIILLIIL();
        }
    }

    public final int LJI() {
        AwemeRawAd awemeRawAd;
        if (C879230YUk.LJI(this.LJI) && (awemeRawAd = this.LJI) != null && awemeRawAd.isAppAd()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.TextPrimary);
        }
        if (!LJII()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.__res_0x7f060097);
        }
        if (C877350YNe.LIZIZ(this.LJIIJJI)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.__res_0x7f060291);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.__res_0x7f0601c0);
    }

    public final void LJIIIZ() {
        AwemeRawAd awemeRawAdLIZIZ;
        String searchKeyWord;
        String searchId;
        if (this.LJIIJ || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZIZ)) == null) {
            return;
        }
        this.LJIIJ = true;
        C0YUT.LIZIZ("othershow", awemeRawAdLIZIZ.getCreativeIdStr(), "button", awemeRawAdLIZIZ.getLogExtra());
        C1678590tfq.LIZIZ(this.LIZIZ, "show");
        C877950YPm c877950YPm = C877950YPm.LIZ;
        Aweme aweme = this.LIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        String str = "";
        if (awemeRawAdLIZIZ2 == null || (searchKeyWord = awemeRawAdLIZIZ2.getSearchKeyWord()) == null) {
            searchKeyWord = "";
        }
        ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback = this.LIZLLL;
        if (iCommercializeFlowFeedCallback != null && (searchId = iCommercializeFlowFeedCallback.getSearchId()) != null) {
            str = searchId;
        }
        c877950YPm.getClass();
        C877950YPm.LIZLLL(searchKeyWord, 0, aweme, str);
    }

    public final void LJIIJJI() {
        SearchAdBottomBar searchAdBottomBar = this.LIZ;
        DmtTextView bottomBarText = searchAdBottomBar.getBottomBarText();
        if (bottomBarText != null) {
            bottomBarText.setTextColor(LIZLLL());
        }
        DmtTextView bottomBarTitle = searchAdBottomBar.getBottomBarTitle();
        if (bottomBarTitle != null) {
            bottomBarTitle.setTextColor(LIZLLL());
        }
        DmtTextView downloadPermission = searchAdBottomBar.getDownloadPermission();
        if (downloadPermission != null) {
            downloadPermission.setTextColor(LIZJ());
        }
        DmtTextView downloadPolicy = searchAdBottomBar.getDownloadPolicy();
        if (downloadPolicy != null) {
            downloadPolicy.setTextColor(LIZJ());
        }
        View splitLine = searchAdBottomBar.getSplitLine();
        if (splitLine != null) {
            splitLine.setBackgroundColor(LIZJ());
        }
        LJIIIIZZ();
        ImageView bottomBarArrow = searchAdBottomBar.getBottomBarArrow();
        if (bottomBarArrow != null) {
            bottomBarArrow.setImageResource(LIZ(false));
        }
        searchAdBottomBar.setBackgroundColor(this.LJFF);
    }

    public void LJIILLIIL() {
        SearchAdBottomBar searchAdBottomBar = this.LIZ;
        DmtTextView bottomBarText = searchAdBottomBar.getBottomBarText();
        if (bottomBarText != null) {
            bottomBarText.setTextColor(LJI());
        }
        DmtTextView bottomBarTitle = searchAdBottomBar.getBottomBarTitle();
        if (bottomBarTitle != null) {
            bottomBarTitle.setTextColor(LJI());
        }
        DmtTextView downloadPermission = searchAdBottomBar.getDownloadPermission();
        if (downloadPermission != null) {
            downloadPermission.setTextColor(this.LJIIIIZZ);
        }
        DmtTextView downloadPolicy = searchAdBottomBar.getDownloadPolicy();
        if (downloadPolicy != null) {
            downloadPolicy.setTextColor(this.LJIIIIZZ);
        }
        View splitLine = searchAdBottomBar.getSplitLine();
        if (splitLine != null) {
            splitLine.setBackgroundColor(this.LJIIIIZZ);
        }
        SimpleDraweeView bottomBarIcon = searchAdBottomBar.getBottomBarIcon();
        if (bottomBarIcon != null) {
            bottomBarIcon.setImageResource(LJ(true));
        }
        ImageView bottomBarArrow = searchAdBottomBar.getBottomBarArrow();
        if (bottomBarArrow != null) {
            bottomBarArrow.setImageResource(LIZ(true));
        }
        searchAdBottomBar.setBackgroundColor(LJFF());
    }

    public void LJIIL() {
        boolean z;
        String str;
        String searchId;
        Integer type;
        BcmParams bcmParams;
        Object objOpt;
        JSONObject logExtraJSONObject;
        Object objOpt2;
        JSONObject logExtraJSONObject2;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
        if (awemeRawAdLIZIZ == null) {
            return;
        }
        C875460YFx.LIZ(awemeRawAdLIZIZ);
        if (awemeRawAdLIZIZ.getAdStyleType() == 11) {
            z = true;
        } else {
            z = false;
        }
        Long creativeId = null;
        if (z) {
            if (EcomSearchAdCardBcmSupport.LIZ()) {
                BcmParams bcmParams2 = new BcmParams();
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                if (awemeRawAdLIZIZ2 != null && (logExtraJSONObject2 = awemeRawAdLIZIZ2.getLogExtraJSONObject()) != null) {
                    objOpt2 = logExtraJSONObject2.opt("search_id");
                } else {
                    objOpt2 = null;
                }
                bcmParams2.put("search_id", String.valueOf(objOpt2));
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                if (awemeRawAdLIZIZ3 != null) {
                    creativeId = awemeRawAdLIZIZ3.getCreativeId();
                }
                bcmParams2.put("search_result_id", String.valueOf(creativeId));
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via((View) this.LIZ);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                C879300YUr.LIZIZ.LJIJ(this.LJ, this.LIZIZ, "button", btmSDK.createJumpSourceBtmToken("c310721.d262609", pageFinderVia, bcmParams2));
            }
            C879300YUr.LIZIZ.LJIILL(this.LJ, this.LIZIZ);
            str = "click_into_live";
        } else {
            C879300YUr c879300YUr = C879300YUr.LIZIZ;
            if (!c879300YUr.LJIIJ(this.LJ, this.LIZIZ, this.LIZLLL, "button")) {
                if (EcomSearchAdCardBcmSupport.LIZ()) {
                    bcmParams = new BcmParams();
                    AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                    if (awemeRawAdLIZIZ4 != null && (logExtraJSONObject = awemeRawAdLIZIZ4.getLogExtraJSONObject()) != null) {
                        objOpt = logExtraJSONObject.opt("search_id");
                    } else {
                        objOpt = null;
                    }
                    bcmParams.put("search_id", String.valueOf(objOpt));
                    AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                    if (awemeRawAdLIZIZ5 != null) {
                        creativeId = awemeRawAdLIZIZ5.getCreativeId();
                    }
                    bcmParams.put("search_result_id", String.valueOf(creativeId));
                } else {
                    bcmParams = null;
                }
                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                PageFinder pageFinderVia2 = PageFinder.via((View) this.LIZ);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                c879300YUr.LJIJ(this.LJ, this.LIZIZ, "button", btmSDK2.createJumpSourceBtmToken("c310721.d262609", pageFinderVia2, bcmParams));
            }
            C0YUT.LIZ(awemeRawAdLIZIZ.getCreativeIdStr(), "button", awemeRawAdLIZIZ.getLogExtra());
            if (awemeRawAdLIZIZ.getAdStyleType() == 3 || awemeRawAdLIZIZ.getAdStyleType() == 28 || awemeRawAdLIZIZ.getAdStyleType() == 13) {
                C877410YNk.LIZIZ(this.LIZIZ);
            }
            if (this.LIZIZ.isMultiImage()) {
                str = "click_goods";
            } else if (C877410YNk.LJIILJJIL(awemeRawAdLIZIZ)) {
                if (C0G0D.LJI(Integer.valueOf(awemeRawAdLIZIZ.getLocalAssetType())) > 0) {
                    str = "click_ad_button";
                } else {
                    AnchorInfo anchorInfo = this.LIZIZ.getAnchorInfo();
                    if (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 2) {
                        str = "click_store";
                    } else {
                        str = "click_product";
                    }
                }
            } else {
                C877950YPm c877950YPm = C877950YPm.LIZ;
                Aweme aweme = this.LIZIZ;
                String searchKeyWord = awemeRawAdLIZIZ.getSearchKeyWord();
                String str2 = "";
                if (searchKeyWord == null) {
                    searchKeyWord = "";
                }
                ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback = this.LIZLLL;
                if (iCommercializeFlowFeedCallback != null && (searchId = iCommercializeFlowFeedCallback.getSearchId()) != null) {
                    str2 = searchId;
                }
                c877950YPm.getClass();
                C877950YPm.LIZJ(searchKeyWord, 0, aweme, str2);
                str = "click_convert_area";
            }
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            EventBusWrapper.post(new C870250XyG(str));
        }
        C1678590tfq.LIZIZ(this.LIZIZ, "click");
    }

    public final int LIZ(boolean z) {
        String brandIconColor;
        if (!z) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
            if (awemeRawAdLIZIZ != null) {
                brandIconColor = awemeRawAdLIZIZ.getBrandIconColor();
            } else {
                brandIconColor = null;
            }
            if (Intrinsics.areEqual(brandIconColor, "light") || !Intrinsics.areEqual(brandIconColor, "dark")) {
                return R.drawable.__res_0x7f081f82;
            }
        } else {
            if (!LJII()) {
                return R.drawable.__res_0x7f081f85;
            }
            if (C877350YNe.LIZIZ(this.LJIIJJI)) {
                return R.drawable.__res_0x7f081f84;
            }
        }
        return R.drawable.__res_0x7f081f86;
    }

    public int LJ(boolean z) {
        String brandIconColor;
        if (!z) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
            if (awemeRawAdLIZIZ != null) {
                brandIconColor = awemeRawAdLIZIZ.getBrandIconColor();
            } else {
                brandIconColor = null;
            }
            if (Intrinsics.areEqual(brandIconColor, "light") || !Intrinsics.areEqual(brandIconColor, "dark")) {
                return R.drawable.__res_0x7f081f8b;
            }
        } else {
            if (!LJII()) {
                return R.drawable.__res_0x7f081f8d;
            }
            if (C877350YNe.LIZIZ(this.LJIIJJI)) {
                return R.drawable.__res_0x7f081f8c;
            }
        }
        return R.drawable.__res_0x7f081f8e;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00fe A[Catch: Exception -> 0x0103, TRY_LEAVE, TryCatch #0 {Exception -> 0x0103, blocks: (B:44:0x00e4, B:46:0x00ea, B:51:0x00f5, B:52:0x00f9, B:53:0x00fe), top: B:66:0x00e4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BaseSearchBottomPresenter(com.ss.android.ugc.aweme.commercialize.search.view.bottombar.SearchAdBottomBar r8, com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter.<init>(com.ss.android.ugc.aweme.commercialize.search.view.bottombar.SearchAdBottomBar, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
