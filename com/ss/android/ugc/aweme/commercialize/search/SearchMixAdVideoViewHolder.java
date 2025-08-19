package com.ss.android.ugc.aweme.commercialize.search;

import X.AbstractC869470Xx0;
import X.C085A;
import X.C0G0D;
import X.C0Y1L;
import X.C0Z8X;
import X.C1073220dvR;
import X.C1167820gO1;
import X.C1192970h2a;
import X.C1552100qNp;
import X.C1975207hj;
import X.C21403318ii;
import X.C21403418ij;
import X.C21629519e6;
import X.C2188308b0;
import X.C502480JgR;
import X.C834990WiU;
import X.C865800Xr5;
import X.C867920XuV;
import X.C869480Xx1;
import X.C869520Xx5;
import X.C870250XyG;
import X.C872910Y6c;
import X.C876050YIe;
import X.C877410YNk;
import X.C888260YmD;
import X.C938603ev;
import X.InterfaceC869450Xwy;
import X.InterfaceC871420Y0j;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import X.ViewOnAttachStateChangeListenerC868360XvD;
import Y.AComparatorS55S0000000_1;
import Y.AConsumerS108S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdMixVideoCardUIExperiment;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.experiment.SearchAdImgPreloadConfig;
import com.ss.android.ugc.aweme.commercialize.experiment.SearchAdImgPreloadExperiment;
import com.ss.android.ugc.aweme.commercialize.model.AlbumShowcaseStyle;
import com.ss.android.ugc.aweme.commercialize.model.ComponentDisplayControl;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdVideoLabel;
import com.ss.android.ugc.aweme.commercialize.model.SearchAlbumAdaptiveModel;
import com.ss.android.ugc.aweme.commercialize.model.SearchAlbumParams;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SearchEnterLiveInfo;
import com.ss.android.ugc.aweme.commercialize.model.SearchVideoParams;
import com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder;
import com.ss.android.ugc.aweme.commercialize.search.constant.CommercializeSearchConst$SearchImageJumpType;
import com.ss.android.ugc.aweme.commercialize.search.preload.SearchAdPreloadService;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdPreloadService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.service.ILocalTestService;
import com.ss.android.ugc.aweme.commercialize.utils.AdBcmUtilServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdUtils;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.landpage.AdLandpagePlayerService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class SearchMixAdVideoViewHolder extends SearchMixVideoViewHolderMusic {
    public boolean U7;
    public LinearLayout V7;
    public boolean W7;
    public JSONObject X7;
    public int Y7;
    public final C867920XuV Z7;
    public final Lazy a8;
    public AbstractC869470Xx0 b8;

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final void F5() {
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB
    public final void c5() {
        super.c5();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void L2() {
        super.L2();
        Z6();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void t3() {
        g7("click_photo");
    }

    public final InterfaceC869450Xwy b7() {
        return (InterfaceC869450Xwy) this.a8.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.ViewOnAttachStateChangeListenerC868360XvD
    public final Context getContext() {
        Context context = super.getContext();
        if (context == null) {
            return AppContextManager.INSTANCE.getApplicationContext();
        }
        return context;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void onResume() {
        super.onResume();
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.onResume();
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void u2() {
        super.u2();
        this.W.LIZIZ(new ALambdaS905S0100000_21(this, 23));
    }

    @Override // X.C868340XvB
    public final void wI() {
        super.wI();
        AdLandpagePlayerService.LIZLLL().setPlayer(this.W4);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.InterfaceC873680Y9b
    public final void LJJLI() {
        super.LJJLI();
        if (SearchAdUtils.supportShowcaseStyle(this.b) || SearchAdUtils.supportGridsStyle(this.b)) {
            d7();
            d6();
            g3();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void P2() {
        String str;
        if (this.V1.LJIILIIL) {
            str = "click_cancel_like";
        } else {
            str = "click_like";
        }
        g7(str);
        super.P2();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void U2() {
        super.U2();
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.LJFF();
        }
        g7("click_comments");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void g3() {
        if (!SearchAdUtils.supportShowcaseStyle(this.b) && !SearchAdUtils.supportGridsStyle(this.b)) {
            super.g3();
            return;
        }
        RemoteImageView remoteImageView = this.g;
        if (remoteImageView == null) {
            return;
        }
        remoteImageView.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB
    public void i4() throws JSONException {
        super.i4();
        if (this.b.isAd() && this.b.isMultiImage()) {
            return;
        }
        e7();
        g7("click_video");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.InterfaceC887500Ykz
    public final void onViewRecycled() {
        AwemeRawAd awemeRawAdLIZIZ;
        super.onViewRecycled();
        ISearchAdPreloadService iSearchAdPreloadServiceLIZIZ = SearchAdPreloadService.LIZIZ();
        if (iSearchAdPreloadServiceLIZIZ != null) {
            Aweme aweme = this.b;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            iSearchAdPreloadServiceLIZIZ.destoryPreload(awemeRawAdLIZIZ);
        }
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.onViewRecycled();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public final IPlayerManager q4() {
        super.q4();
        AdLandpagePlayerService.LIZLLL().setPlayer(this.W4);
        IPlayerManager mPlayer = this.W4;
        Intrinsics.checkNotNullExpressionValue(mPlayer, "mPlayer");
        return mPlayer;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final void z5() {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!this.b.isAd() || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b)) != null && !awemeRawAdLIZIZ.isHideTimeStamp())) {
            super.z5();
        } else {
            e6();
        }
    }

    private final void d7() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yk4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xeh);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4cs_res_0x7f0ac519);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
    }

    public void f7() {
        String creativeIdStr;
        ISearchAdDataService iSearchAdDataServiceLJI = SearchAdDataService.LJI();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
        if (awemeRawAdLIZIZ != null) {
            creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        iSearchAdDataServiceLJI.LJFF(System.currentTimeMillis(), creativeIdStr);
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.getLog();
            C872910Y6c.LIZ.LJFF(this.b);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final void n6() throws JSONException {
        if (!this.b.isMultiImage()) {
            super.n6();
        } else {
            C876050YIe.LJIIIIZZ(LJJJIL(), AwemeRawAdExtensions.LIZIZ(this.b), "click_text", C877410YNk.LJIIJ(this.b));
            c7();
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void v2() {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchData searchAdData;
        ComponentDisplayControl componentDisplayControl;
        Aweme aweme = this.b;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) != null && (componentDisplayControl = searchAdData.getComponentDisplayControl()) != null && Intrinsics.areEqual(componentDisplayControl.isHideCommentArea(), Boolean.TRUE)) {
            return;
        }
        super.v2();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void G2() {
        boolean zAreEqual;
        AwemeRawAd awemeRawAdLIZIZ;
        SearchData searchAdData;
        ComponentDisplayControl componentDisplayControl;
        Aweme aweme = this.b;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) != null && (componentDisplayControl = searchAdData.getComponentDisplayControl()) != null) {
            zAreEqual = Intrinsics.areEqual(componentDisplayControl.isStrongUserStyle(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual && this.V7 != null) {
            View view = this.i;
            if (view != null) {
                view.setVisibility(8);
            }
            LinearLayout linearLayout = this.V7;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
            if (interfaceC869450XwyB7 != null) {
                interfaceC869450XwyB7.LJIIJ(this.b, this.V7);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.V7;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        View view2 = this.i;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        super.G2();
        InterfaceC869450Xwy interfaceC869450XwyB72 = b7();
        if (interfaceC869450XwyB72 == null) {
            return;
        }
        interfaceC869450XwyB72.LJIILIIL(this.j, this.b);
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void K2() {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchData searchAdData;
        ComponentDisplayControl componentDisplayControl;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.eyw);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && layoutParams != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft(), (int) 0.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
            ViewOnAttachStateChangeListenerC868360XvD.q2(14.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            marginLayoutParams.bottomMargin = (int) C085A.LIZ(1.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
        }
        Aweme aweme = this.b;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) != null && (componentDisplayControl = searchAdData.getComponentDisplayControl()) != null && Intrinsics.areEqual(componentDisplayControl.isHideCommentButton(), Boolean.TRUE)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            super.K2();
        }
    }

    public final void c7() throws JSONException {
        Integer numValueOf;
        SearchAlbumParams searchAlbumParams;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
        if (awemeRawAdLIZIZ != null && (searchAlbumParams = awemeRawAdLIZIZ.searchAlbumParams) != null) {
            numValueOf = Integer.valueOf(searchAlbumParams.getSearchAlbumDescClickStyle());
        } else {
            numValueOf = null;
        }
        int id = CommercializeSearchConst$SearchImageJumpType.JUMP_LOAD_PAGE.getId();
        if (numValueOf != null && numValueOf.intValue() == id) {
            SearchAdDataUtils.INSTANCE.openAdUrl(getContext(), this.b, "", "");
        } else {
            int id2 = CommercializeSearchConst$SearchImageJumpType.JUMP_PIN_JIE_PAGE.getId();
            if (numValueOf != null && numValueOf.intValue() == id2) {
                if (NoDoubleClickUtils.isDoubleClick(this.n4)) {
                    return;
                } else {
                    K5(false, false);
                }
            } else {
                k4();
            }
        }
        h7(0, numValueOf, MiPushMessage.KEY_TITLE);
    }

    public void e7() {
        String str;
        AwemeRawAd awemeRawAdLIZIZ;
        SearchData searchAdData;
        SearchVideoParams searchVideoParams;
        AwemeRawAd awemeRawAdLIZIZ2;
        if (Intrinsics.areEqual(this.y6, "textinfo")) {
            str = MiPushMessage.KEY_TITLE;
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        Aweme aweme = this.b;
        if ((aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.isOpenLandingPageSheet() && !SearchAdUtils.supportGridsStyle(this.b)) || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b)) != null && (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) != null && (searchVideoParams = searchAdData.getSearchVideoParams()) != null && searchVideoParams.getSearchVideoClickStyle() == CommercializeSearchConst$SearchImageJumpType.JUMP_LOAD_PAGE.getId())) {
            SearchAdDataUtils.INSTANCE.logAd(this.b, "click", str, false, 0L, null, true);
        } else {
            SearchAdDataUtils.INSTANCE.logAd(this.b, "otherclick", str, false, 0L, null, true);
        }
    }

    public final void j7() throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.b.isMultiImage()) {
            C876050YIe.LJIIIIZZ(LJJJIL(), AwemeRawAdExtensions.LIZIZ(this.b), "click_text", C877410YNk.LJIIJ(this.b));
            c7();
            return;
        }
        Aweme aweme = this.b;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (C877410YNk.LJIJI(awemeRawAdLIZIZ, this.Z7.getEventType())) {
            super.i4();
        }
        Aweme aweme2 = this.b;
        SearchBtmProvider.INSTANCE.getClass();
        String strLJ = SearchCardMobHelper.LJ(this.itemView, aweme2, SearchBtmProvider.LIZ(aweme2, "title_area"));
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.LJIIJJI(strLJ);
        }
        C876050YIe.LJIIIIZZ(LJJJIL(), AwemeRawAdExtensions.LIZIZ(this.b), "click_text", C877410YNk.LJIIJJI(AwemeRawAdExtensions.LIZIZ(this.b)));
    }

    @Override // X.C868340XvB
    public final void x4() {
        InterfaceC869450Xwy interfaceC869450XwyB7;
        long videoLength;
        if (this.W4 != null && this.b != null) {
            InterfaceC869450Xwy interfaceC869450XwyB72 = b7();
            if ((interfaceC869450XwyB72 != null && interfaceC869450XwyB72.LJIILJJIL()) || (interfaceC869450XwyB7 = b7()) == null) {
                return;
            }
            interfaceC869450XwyB7.getLog();
            C872910Y6c c872910Y6c = C872910Y6c.LIZ;
            long currentPosition = this.W4.getCurrentPosition();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
            Video video = this.b.getVideo();
            if (video != null) {
                videoLength = video.getVideoLength();
            } else {
                videoLength = 0;
            }
            c872910Y6c.LJII(currentPosition, awemeRawAdLIZIZ, videoLength, this.Y7 + 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final void H5() {
        List<SearchAdVideoLabel> videoLabels;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        List<SearchAdVideoLabel> videoLabels2;
        ViewGroup viewGroup;
        AbstractC869470Xx0 abstractC869470Xx0 = this.b8;
        if (abstractC869470Xx0 != null) {
            abstractC869470Xx0.LIZIZ();
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.b);
        if (awemeRawAdLIZIZ3 != null) {
            videoLabels = awemeRawAdLIZIZ3.getVideoLabels();
        } else {
            videoLabels = null;
        }
        if (videoLabels != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.b)) != null && (videoLabels2 = awemeRawAdLIZIZ2.getVideoLabels()) != null && videoLabels2.size() > 0) {
            C865800Xr5 c865800Xr5 = this.V5;
            if (c865800Xr5 != null && (viewGroup = c865800Xr5.LJFF) != null) {
                viewGroup.setVisibility(8);
            }
            AbstractC869470Xx0 abstractC869470Xx02 = this.b8;
            if (abstractC869470Xx02 != null) {
                abstractC869470Xx02.LIZ(AwemeRawAdExtensions.LIZIZ(this.b));
            }
        } else {
            super.H5();
        }
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xie);
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d2fee);
            viewStub.inflate();
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xh2);
        if (C21629519e6.LJJLIIJ(this.b) && (aweme = this.b) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isOpenLandingPageSheet() && !SearchAdUtils.supportGridsStyle(this.b)) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f083048);
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void I3() throws JSONException {
        String str;
        Integer numValueOf;
        SearchAlbumParams searchAlbumParams;
        Integer numValueOf2;
        SearchData searchAdData;
        SearchVideoParams searchVideoParams;
        if (!this.b.isMultiImage()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
            if (awemeRawAdLIZIZ != null && (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) != null && (searchVideoParams = searchAdData.getSearchVideoParams()) != null) {
                numValueOf2 = Integer.valueOf(searchVideoParams.getSearchVideoClickStyle());
            } else {
                numValueOf2 = null;
            }
            int id = CommercializeSearchConst$SearchImageJumpType.JUMP_LOAD_PAGE.getId();
            if (numValueOf2 != null && numValueOf2.intValue() == id) {
                this.U7 = true;
                Aweme aweme = this.b;
                SearchBtmProvider.INSTANCE.getClass();
                String strLJ = SearchCardMobHelper.LJ(this.n4, aweme, SearchBtmProvider.LIZ(aweme, "video_area"));
                if (strLJ == null) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    PageFinder pageFinderVia = PageFinder.via((View) this.n4);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    strLJ = btmSDK.createJumpSourceBtmToken("c310721.d58695", pageFinderVia, null);
                }
                SearchAdDataUtils.INSTANCE.openAdUrl(getContext(), this.b, UGCMonitor.TYPE_VIDEO, strLJ);
                this.y6 = "videoinfo";
                e7();
                return;
            }
            super.I3();
            return;
        }
        if (AwemeRawAdExtensions.LIZIZ(this.b) != null) {
            if (this.z6) {
                str = "blank";
            } else if (this.W7) {
                str = "last_slide";
            } else {
                str = "image";
            }
            C876050YIe.LJIIIIZZ(LJJJIL(), AwemeRawAdExtensions.LIZIZ(this.b), "click_info", C877410YNk.LJIIJ(this.b));
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.b);
            if (awemeRawAdLIZIZ2 != null && (searchAlbumParams = awemeRawAdLIZIZ2.searchAlbumParams) != null) {
                numValueOf = Integer.valueOf(searchAlbumParams.getSearchAlbumImageClickStyle());
            } else {
                numValueOf = null;
            }
            int id2 = CommercializeSearchConst$SearchImageJumpType.JUMP_LOAD_PAGE.getId();
            if (numValueOf != null && numValueOf.intValue() == id2) {
                this.U7 = true;
                Aweme aweme2 = this.b;
                SearchBtmProvider.INSTANCE.getClass();
                String strLJ2 = SearchCardMobHelper.LJ(this.n4, aweme2, SearchBtmProvider.LIZ(aweme2, "video_area"));
                if (strLJ2 == null) {
                    BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                    PageFinder pageFinderVia2 = PageFinder.via((View) this.n4);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                    strLJ2 = btmSDK2.createJumpSourceBtmToken("c310721.d58695", pageFinderVia2, null);
                }
                SearchAdDataUtils.INSTANCE.openAdUrl(getContext(), this.b, "", strLJ2);
            } else {
                int id3 = CommercializeSearchConst$SearchImageJumpType.JUMP_PIN_JIE_PAGE.getId();
                if (numValueOf != null && numValueOf.intValue() == id3) {
                    if (NoDoubleClickUtils.isDoubleClick(this.n4)) {
                        return;
                    }
                    K5(false, false);
                    InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
                    if (interfaceC871420Y0j != null) {
                        interfaceC871420Y0j.onEvent(PopularRecommendEvent.EXPAND_VIDEO, null);
                    }
                } else {
                    this.y6 = "videoinfo";
                    k4();
                }
            }
            h7(this.t6, numValueOf, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z6() {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder.Z6():void");
    }

    @Override // X.C868340XvB
    public final void H4(View view) {
        super.H4(view);
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.LJII();
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void G3(View view) {
        g7("click_name");
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null && interfaceC869450XwyB7.LJIIIZ("name")) {
            return;
        }
        super.G3(view);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void U3(View view) {
        super.U3(view);
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.LJI();
        }
        g7("click_share");
    }

    @Subscribe
    public final void logResultClick(C870250XyG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C876050YIe.LJIIIIZZ(LJJJIL(), AwemeRawAdExtensions.LIZIZ(this.b), event.LIZ, C877410YNk.LJIIJ(this.b));
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPausePlay(String str) {
        if (this.U7) {
            InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
            if (interfaceC871420Y0j != null) {
                interfaceC871420Y0j.onEvent(PopularRecommendEvent.EXPAND_VIDEO, null);
            }
            this.U7 = false;
        }
        super.onPausePlay(str);
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onResumePlay(String str) {
        super.onResumePlay(str);
        this.Y7 = C0Y1L.LIZIZ().LJFF;
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.LIZJ();
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void w3(View view) {
        g7("click_photo");
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null && interfaceC869450XwyB7.LJIIIZ(UGCMonitor.TYPE_PHOTO)) {
            return;
        }
        super.w3(view);
    }

    public final UrlModel k7(ImageUrlStruct imageUrlStruct) {
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(imageUrlStruct.uri);
        urlModel.setUrlList(imageUrlStruct.urlList);
        urlModel.setWidth(Integer.valueOf(imageUrlStruct.width));
        urlModel.setHeight(Integer.valueOf(imageUrlStruct.height));
        return urlModel;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void n3(FollowFeedLayout followFeedLayout) {
        C869520Xx5 c869520Xx5LJIILL;
        super.n3(followFeedLayout);
        LinearLayout linearLayout = null;
        if (followFeedLayout != null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.lk0);
            if (viewGroup != null) {
                o2(10.0f, 0.0f, viewGroup);
                ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
                if (iCommercialFlowFeedServiceLIZ != null) {
                    c869520Xx5LJIILL = iCommercialFlowFeedServiceLIZ.LJIILL(new C869480Xx1(viewGroup));
                } else {
                    c869520Xx5LJIILL = null;
                }
                this.b8 = c869520Xx5LJIILL;
            }
            if (followFeedLayout != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._1c_res_0x7f0a049b);
            }
        }
        this.V7 = linearLayout;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final void o6(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.o6(bundle);
        if (SearchAdUtils.supportShowcaseStyle(this.b) || SearchAdUtils.supportGridsStyle(this.b)) {
            bundle.putInt("photos_position", this.t6 - 1);
        }
    }

    @Subscribe
    public final void onForwardResultEvent(C1073220dvR event) {
        InterfaceC869450Xwy interfaceC869450XwyB7;
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        if (this.b == null && C1975207hj.LIZ(null) && (interfaceC869450XwyB7 = b7()) != null) {
            interfaceC869450XwyB7.getLog();
            C872910Y6c.LIZ.LJIIIZ(AwemeRawAdExtensions.LIZIZ(this.b));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayCompleted(String str) {
        List<ImageUrlStruct> list;
        super.onPlayCompleted(str);
        if (C1975207hj.LIZ(this.b)) {
            if (this.b.isMultiImage() && (list = this.b.images) != null && list.size() == 1) {
                return;
            }
            InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
            if (interfaceC869450XwyB7 != null) {
                interfaceC869450XwyB7.onPlayCompleted();
            }
            this.Y7++;
            C0Y1L.LIZIZ().LJFF = this.Y7;
        }
    }

    @Subscribe
    public final void onReceiveJsBridgeEvent(C1552100qNp event) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, "openAdUrl") && (jSONObject = event.LIZIZ) != null && jSONObject.optBoolean("close_current_page") && (getContext() instanceof Activity)) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            if (activity != null) {
                CommercialFlowFeedDependImpl.LIZ().LJIIIIZZ(activity);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        List<ImageUrlStruct> list;
        super.onRenderFirstFrame(playerFirstFrameEvent);
        if (this.b.isMultiImage() && (list = this.b.images) != null && list.size() == 1) {
            this.b.photosCurPos = 0;
            return;
        }
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.onRenderFirstFrame();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onRenderReady(PlayerEvent playerEvent) {
        super.onRenderReady(playerEvent);
        if (C1975207hj.LIZ(this.b)) {
            C0Y1L.LIZIZ().LJFF = 0;
            this.Y7 = C0Y1L.LIZIZ().LJFF;
            C0Y1L.LIZIZ().LJI = false;
            InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
            if (interfaceC869450XwyB7 != null) {
                interfaceC869450XwyB7.LIZLLL();
            }
        }
    }

    public static String Y6(Uri uri) {
        String host;
        String path;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter = null;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (StringsKt__StringsJVMKt.equals("chatting", host, true)) {
            if (uri != null) {
                path = uri.getPath();
            } else {
                path = null;
            }
            if (StringsKt__StringsJVMKt.equals("/message", path, true)) {
                if (uri != null) {
                    String queryParameter = uri.getQueryParameter("enter_from");
                    if (queryParameter == null || queryParameter.length() == 0) {
                        if (uri != null && (builderBuildUpon = uri.buildUpon()) != null) {
                            builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("enter_from", "general_search");
                        }
                    }
                }
                return String.valueOf(builderAppendQueryParameter);
            }
        }
        return null;
    }

    public final void g7(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (this.b.isMultiImage()) {
            C876050YIe.LJIIIIZZ(LJJJIL(), AwemeRawAdExtensions.LIZIZ(this.b), clickType, C877410YNk.LJIIJ(this.b));
        } else if (C877410YNk.LJIILJJIL(AwemeRawAdExtensions.LIZIZ(this.b))) {
            C876050YIe.LJIIIIZZ(LJJJIL(), AwemeRawAdExtensions.LIZIZ(this.b), clickType, C877410YNk.LJIIJJI(AwemeRawAdExtensions.LIZIZ(this.b)));
        } else {
            C876050YIe.LJIIIIZZ(LJJJIL(), AwemeRawAdExtensions.LIZIZ(this.b), clickType, "ad_nonloop");
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        EventBusWrapper.unregister(this);
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.onViewDetachedFromWindow(v);
        }
        EventBusWrapper.unregister(this);
        ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        iLocalTestService.stopAutoSnapShotMonitor(itemView);
        ISearchAdPreloadService iSearchAdPreloadServiceLIZIZ = SearchAdPreloadService.LIZIZ();
        AwemeRawAd awemeRawAdLIZIZ2 = null;
        if (iSearchAdPreloadServiceLIZIZ != null) {
            Aweme aweme = this.b;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            iSearchAdPreloadServiceLIZIZ.destoryPreload(awemeRawAdLIZIZ);
        }
        ISearchAdPreloadService iSearchAdPreloadServiceLIZIZ2 = SearchAdPreloadService.LIZIZ();
        if (iSearchAdPreloadServiceLIZIZ2 != null) {
            Aweme aweme2 = this.b;
            if (aweme2 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
            }
            iSearchAdPreloadServiceLIZIZ2.clear(awemeRawAdLIZIZ2);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final void q6(int i) {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchData searchAdData;
        int maxTitleLineNum;
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView;
        AwemeRawAd awemeRawAdLIZIZ2;
        SearchData searchAdData2;
        ComponentDisplayControl componentDisplayControl;
        Aweme aweme = this.b;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAdData2 = awemeRawAdLIZIZ2.getSearchAdData()) != null && (componentDisplayControl = searchAdData2.getComponentDisplayControl()) != null && Intrinsics.areEqual(componentDisplayControl.isStrongUserStyle(), Boolean.TRUE)) {
            MentionTextView mentionTextView = this.u;
            if (mentionTextView != null) {
                mentionTextView.setVisibility(8);
                return;
            }
            return;
        }
        super.q6(i);
        MentionTextView mentionTextView2 = this.u;
        if (mentionTextView2 != null) {
            o2(10.0f, 0.0f, mentionTextView2);
        }
        if (C21629519e6.LJJJIL(this.b)) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.b);
        if ((awemeRawAdLIZIZ3 != null && !awemeRawAdLIZIZ3.getEnableDescClick()) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b)) == null || (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) == null || (maxTitleLineNum = searchAdData.getMaxTitleLineNum()) <= 0) {
            return;
        }
        this.u.setMaxLines(maxTitleLineNum);
        MentionTextView mentionTextView3 = this.u;
        if (!(mentionTextView3 instanceof MaxLinesEllipsizeEndTextView) || (maxLinesEllipsizeEndTextView = (MaxLinesEllipsizeEndTextView) mentionTextView3) == null) {
            return;
        }
        Lazy lazy = SearchTools.LIZ;
        maxLinesEllipsizeEndTextView.setEndText(SearchTools.LJIILIIL(R.string.__res_0x7f117925));
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public final void O4(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        C21403318ii c21403318ii;
        HashMap<String, Object> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "general_search"), TuplesKt.to("bundle", "common_video"));
        if (aweme != null && aweme.isAd()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Aweme aweme2 = this.b;
            if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                if (creativeIdStr != null && (c21403318ii = (C21403318ii) ((LinkedHashMap) C21403418ij.LIZ).get(creativeIdStr)) != null) {
                    linkedHashMap.put("pricing_type", Integer.valueOf(c21403318ii.LIZIZ));
                    Object displayType = awemeRawAdLIZIZ.getDisplayType();
                    String str = "";
                    if (displayType == null) {
                        displayType = "";
                    }
                    linkedHashMap.put("display_type", displayType);
                    linkedHashMap.put("ad_style_type", Integer.valueOf(awemeRawAdLIZIZ.getAdStyleType()));
                    linkedHashMap.put("rit", Integer.valueOf(c21403318ii.LIZ));
                    String str2 = c21403318ii.LJIJ;
                    if (str2 != null) {
                        str = str2;
                    }
                    linkedHashMap.put("card_name", str);
                }
                mapHashMapOf.putAll(linkedHashMap);
            } else {
                return;
            }
        }
        this.z5.LJIIL(mapHashMapOf);
        super.O4(aweme);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.text.SpannableString e3(java.lang.String r9) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            android.view.View r0 = r8.itemView
            android.content.Context r0 = r0.getContext()
            boolean r0 = X.C0Z8X.LIZ(r0)
            r7 = 0
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.b
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto L63
            java.lang.String r2 = r0.getHighLightColor()
        L19:
            android.view.View r0 = r8.itemView
            android.content.Context r1 = r0.getContext()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.b
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto L2b
            java.util.List r7 = r0.getHighLightPosition()
        L2b:
            int r0 = X.C1345890l1E.LIZ
            if (r9 != 0) goto L31
            java.lang.String r9 = ""
        L31:
            if (r1 == 0) goto L96
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto L96
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r7)
            if (r0 != 0) goto L96
            android.text.SpannableString r6 = new android.text.SpannableString
            r6.<init>(r9)
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131105509(0x7f0616e5, float:1.7823543E38)
            int r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L76
            goto L65
        L56:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.b
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto L63
            java.lang.String r2 = r0.getWhiteHighLightColor()
            goto L19
        L63:
            r2 = r7
            goto L19
        L65:
            int r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r2)     // Catch: java.lang.Exception -> L6a
            goto L76
        L6a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ba.ut.AppStringUtils"
            java.lang.String r0 = "getSearchAdMatchSpan"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L76:
            java.util.Iterator r2 = r7.iterator()
        L7a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.discover.model.Position r0 = (com.ss.android.ugc.aweme.discover.model.Position) r0
            if (r0 == 0) goto L7a
            int r1 = r0.getBegin()
            int r0 = r0.getEnd()
            int r0 = r0 + 1
            X.C1345890l1E.LJFF(r6, r1, r0, r5)
            goto L7a
        L96:
            android.text.SpannableString r6 = new android.text.SpannableString
            r6.<init>(r9)
        L9b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder.e3(java.lang.String):android.text.SpannableString");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void i3(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        super.i3(root);
        C1167820gO1 c1167820gO1 = new C1167820gO1(root.getContext());
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_b_res_0x7f0aa4d4);
        if (viewStub != null) {
            viewStub.setLayoutInflater(c1167820gO1);
        } else {
            viewStub = null;
        }
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d2ec9);
            o2(4.0f, 0.0f, viewStub.inflate());
        }
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_g_res_0x7f0aa502);
        viewStub2.setLayoutInflater(c1167820gO1);
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d3165);
        o2(12.0f, 0.0f, viewStub2.inflate());
        ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.zbh);
        viewStub3.setLayoutInflater(c1167820gO1);
        viewStub3.setLayoutResource(R.layout.__res_0x7f0d3165);
        View viewInflate = viewStub3.inflate();
        if (viewInflate != null) {
            viewInflate.setId(R.id.w1l);
            SceneContextHookUtil.setViewInvokePoint(viewInflate, "com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder.inflateStub()");
        }
        ViewStub viewStub4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_z_res_0x7f0aa516);
        if (viewStub4 != null) {
            viewStub4.setLayoutInflater(c1167820gO1);
            viewStub4.setLayoutResource(R.layout.__res_0x7f0d3165);
            View viewInflate2 = viewStub4.inflate();
            if (viewInflate2 != null) {
                viewInflate2.setId(R.id.w6j);
                SceneContextHookUtil.setViewInvokePoint(viewInflate2, "com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder.inflateStub()");
                o2(0.0f, 8.0f, viewInflate2);
            }
        }
        ViewStub viewStub5 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_d_res_0x7f0aa4d6);
        if (viewStub5 != null) {
            viewStub5.setLayoutInflater(c1167820gO1);
            viewStub5.setLayoutResource(R.layout.__res_0x7f0d3165);
            View viewInflate3 = viewStub5.inflate();
            if (viewInflate3 != null) {
                viewInflate3.setId(R.id.w1m);
                SceneContextHookUtil.setViewInvokePoint(viewInflate3, "com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder.inflateStub()");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(final View v) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(v, "v");
        Lazy lazy = SearchAdImgPreloadExperiment.LIZIZ;
        String logExtra = null;
        if (((SearchAdImgPreloadConfig) lazy.getValue()).getSearchAdImgPreloadEnable() && SearchAdUtils.supportGridsStyle(this.b)) {
            C888260YmD.LIZIZ(null, this.b, ((SearchAdImgPreloadConfig) lazy.getValue()).getSearchAdImgPreloadPhotoCount());
        }
        EventBusWrapper.register(this);
        C0Y1L.LIZIZ().LIZLLL = false;
        C1192970h2a.LIZ(v, new Runnable() { // from class: X.0XvT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC869450Xwy interfaceC869450XwyB7;
                super/*com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic*/.onViewAttachedToWindow(v);
                EventBusWrapper.register(this.a);
                SearchMixAdVideoViewHolder searchMixAdVideoViewHolder = this.a;
                if (searchMixAdVideoViewHolder.b != null && (interfaceC869450XwyB7 = searchMixAdVideoViewHolder.b7()) != null) {
                    View view = v;
                    Aweme aweme = this.a.b;
                    Intrinsics.checkNotNullExpressionValue(aweme, "access$getMAweme$p$s-1174706219(...)");
                    interfaceC869450XwyB7.LIZIZ(view, aweme);
                }
            }
        });
        ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Aweme aweme = this.b;
        if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        Aweme aweme2 = this.b;
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            logExtra = awemeRawAdLIZIZ.getLogExtra();
        }
        iLocalTestService.startAutoSnapShotMonitor(itemView, creativeIdStr, logExtra, "result_ad", "", "");
        BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via(this), AdBcmUtilServiceImpl.LIZIZ().LIZ(this.b), false);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.ViewOnAttachStateChangeListenerC868360XvD
    public final SpannableString i2(String desc) {
        boolean z;
        SearchData searchAdData;
        SearchEnterLiveInfo searchEnterLiveTitleInfo;
        String enterLiveIconLight;
        if (desc == null) {
            return e3(null);
        }
        if (this.b.isMultiImage()) {
            return super.i2(desc);
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
        if (awemeRawAdLIZIZ != null && (searchEnterLiveTitleInfo = awemeRawAdLIZIZ.getSearchEnterLiveTitleInfo()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(desc);
            sb.append("   ");
            sb.append(searchEnterLiveTitleInfo.getEnterLiveDesc());
            desc = StringBuilderCache.release(sb);
            if (C0Z8X.LIZ(getContext())) {
                enterLiveIconLight = searchEnterLiveTitleInfo.getEnterLiveIconDark();
            } else {
                enterLiveIconLight = searchEnterLiveTitleInfo.getEnterLiveIconLight();
            }
            final String enterLiveDesc = searchEnterLiveTitleInfo.getEnterLiveDesc();
            final MentionTextView mDescView = this.u;
            Intrinsics.checkNotNullExpressionValue(mDescView, "mDescView");
            if (enterLiveIconLight != null && enterLiveIconLight.length() != 0 && enterLiveDesc != null && enterLiveDesc.length() != 0) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(enterLiveIconLight));
                final float f = 14.0f;
                C834990WiU.LIZJ(0, urlModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS108S0100000_21(new Function1<C502480JgR, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.search.SearchAdTitleSpanHelp$buildPicturesTextSpan$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C502480JgR c502480JgR) {
                        Bitmap bitmap = c502480JgR.LIZIZ;
                        String str = enterLiveDesc;
                        float f2 = f;
                        TextView textView = mDescView;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append(textView.getText());
                        int iSp2px = (int) UIUtils.sp2px(textView.getContext(), f2);
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) (((iSp2px * 1.0f) / bitmap.getHeight()) * bitmap.getWidth()), iSp2px, true);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                        Bitmap bitmapLIZLLL = C834990WiU.LIZLLL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                        Context context = textView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C2188308b0 c2188308b0 = new C2188308b0(context, bitmapLIZLLL);
                        c2188308b0.a = (int) C938603ev.LIZ(2);
                        int length = spannableStringBuilder.length();
                        int length2 = (length - str.length()) - 2;
                        spannableStringBuilder.setSpan(c2188308b0, length2, length2 + 1, 17);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0601f2)), length - str.length(), length, 17);
                        textView.setText(spannableStringBuilder);
                        return Unit.INSTANCE;
                    }
                }, 2), new AConsumerS108S0100000_21(AFLambdaS379S0000000_21.get$arr$(12), 2));
            }
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.b);
        if ((awemeRawAdLIZIZ2 == null || (searchAdData = awemeRawAdLIZIZ2.getSearchAdData()) == null || searchAdData.getMaxTitleLineNum() <= 0) && desc.length() > 55) {
            String strSubstring = desc.substring(0, 52);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strSubstring);
            sb2.append("...");
            desc = StringBuilderCache.release(sb2);
        }
        ArrayList arrayList = new ArrayList();
        List<TextExtraStruct> textExtra = this.b.getTextExtra();
        if (textExtra != null && !textExtra.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            arrayList.add(new int[]{0, desc.length()});
        } else {
            List<TextExtraStruct> textExtra2 = this.b.getTextExtra();
            Intrinsics.checkNotNullParameter(desc, "desc");
            arrayList = new ArrayList();
            if (textExtra2 != null && !textExtra2.isEmpty()) {
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                textExtraStruct.setStart(0);
                textExtraStruct.setEnd(0);
                TextExtraStruct textExtraStruct2 = new TextExtraStruct();
                textExtraStruct2.setStart(desc.length());
                textExtraStruct2.setEnd(desc.length());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(CollectionsKt___CollectionsKt.sortedWith(textExtra2, new AComparatorS55S0000000_1(12)));
                arrayList2.add(0, textExtraStruct);
                arrayList2.add(textExtraStruct2);
                Iterator it = arrayList2.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    TextExtraStruct textExtraStruct3 = (TextExtraStruct) it.next();
                    if (i != 0) {
                        int end = ((TextExtraStruct) arrayList2.get(i - 1)).getEnd();
                        int start = textExtraStruct3.getStart();
                        if (start - end > 1) {
                            arrayList.add(new int[]{end, start});
                        }
                    }
                    i = i2;
                }
            }
        }
        SpannableString spannableStringE3 = e3(desc);
        this.u.setMaxSize(spannableStringE3.length());
        if (!TextUtils.isEmpty(spannableStringE3)) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                int[] iArr = (int[]) it2.next();
                int length = iArr[0];
                int length2 = iArr[1];
                if (length > spannableStringE3.length()) {
                    length = spannableStringE3.length();
                }
                if (length2 > spannableStringE3.length()) {
                    length2 = spannableStringE3.length();
                }
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.b);
                if (awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.getEnableDescClick()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringE3, new ClickableSpan() { // from class: X.0XzL
                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                        }

                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View widget) throws JSONException {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            if (NoDoubleClickUtils.isDoubleClick(widget)) {
                                return;
                            }
                            this.a.j7();
                        }
                    }, length, length2, 17);
                }
            }
        }
        return spannableStringE3;
    }

    public void a7(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.LJIIIIZZ(AwemeRawAdExtensions.LIZIZ(aweme), z);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void y3(View view, TextExtraStruct textExtraStruct) {
        super.y3(view, textExtraStruct);
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.LJIIL();
        }
        C876050YIe.LJIIIIZZ(LJJJIL(), AwemeRawAdExtensions.LIZIZ(this.b), "click_text", C877410YNk.LJIIJJI(AwemeRawAdExtensions.LIZIZ(this.b)));
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        super.onPlayProgressChange(str, j, j2);
        InterfaceC869450Xwy interfaceC869450XwyB7 = b7();
        if (interfaceC869450XwyB7 != null) {
            interfaceC869450XwyB7.onPlayProgressChange(str, j, j2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h7(int r24, java.lang.Integer r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder.h7(int, java.lang.Integer, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic
    public final int[] U6(float f, int i, int i2, Aweme aweme) {
        float proportion;
        boolean z;
        int i3;
        float f2;
        SearchData searchAdData;
        SearchAlbumAdaptiveModel albumAdaptive;
        SearchData searchAdData2;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3 = this.n4.getLayoutParams();
        AwemeRawAd awemeRawAdLIZIZ = null;
        albumShowcaseStyle = null;
        AlbumShowcaseStyle albumShowcaseStyle = null;
        if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
            layoutParams2.leftMargin = (int) f;
        }
        ViewGroup.LayoutParams layoutParams4 = this.n4.getLayoutParams();
        if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
            layoutParams.rightMargin = (int) f;
        }
        if (SearchAdUtils.supportShowcaseStyle(aweme)) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (searchAdData2 = awemeRawAdLIZIZ2.getSearchAdData()) != null) {
                albumShowcaseStyle = searchAdData2.getAlbumShowcaseStyle();
            }
            int[] iArr = new int[2];
            if (aweme != null && albumShowcaseStyle != null) {
                iArr[0] = i;
                iArr[1] = (int) C085A.LIZIZ(albumShowcaseStyle.getHeight());
            }
            return iArr;
        }
        if (aweme != null && aweme.isMultiImage() && !CommonAdDataBaseUtils.LJJLIIIIJ(aweme)) {
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            if (!C877410YNk.LJIILJJIL(awemeRawAdLIZIZ)) {
                if (((Boolean) SearchAdMixVideoCardUIExperiment.LIZ.getValue()).booleanValue()) {
                    return super.U6(f, i, i2, aweme);
                }
                int iLIZIZ = SearchUiQualityUpgradeHelper.LIZIZ(i);
                int[] iArr2 = new int[2];
                if (aweme != null) {
                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ3 != null && (searchAdData = awemeRawAdLIZIZ3.getSearchAdData()) != null && (albumAdaptive = searchAdData.getAlbumAdaptive()) != null) {
                        proportion = albumAdaptive.getProportion();
                        if (proportion == 1.77f) {
                            i3 = (int) (iLIZIZ * 0.72f);
                        }
                        f2 = i3 * proportion;
                        iArr2[0] = i3;
                        iArr2[1] = (int) f2;
                    } else {
                        proportion = 0.0f;
                    }
                    for (Object obj : C0G0D.LIZIZ(aweme.images)) {
                        Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                        ImageUrlStruct imageUrlStruct = (ImageUrlStruct) obj;
                        float f3 = (imageUrlStruct.height * 1.0f) / imageUrlStruct.width;
                        if (f3 > proportion) {
                            proportion = f3;
                        }
                    }
                    if (1.3333334f <= proportion && proportion <= 1.78f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f4 = iLIZIZ;
                    if (z) {
                        i3 = (int) ((f4 - (f * 2)) * 0.69f);
                        f2 = i3 * proportion;
                        iArr2[0] = i3;
                        iArr2[1] = (int) f2;
                    } else {
                        i3 = (int) ((f4 - (f * 2)) * 0.69f);
                        f2 = i3 * 1.3333334f;
                        iArr2[0] = i3;
                        iArr2[1] = (int) f2;
                    }
                }
                return iArr2;
            }
        }
        return super.U6(f, i, i2, aweme);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t2(com.ss.android.ugc.aweme.feed.model.Aweme r12, java.util.List<com.ss.android.ugc.aweme.comment.model.Comment> r13, java.util.List<com.ss.android.ugc.aweme.profile.model.User> r14, X.InterfaceC868510XvS r15) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder.t2(com.ss.android.ugc.aweme.feed.model.Aweme, java.util.List, java.util.List, X.0XvS):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMixAdVideoViewHolder(FollowFeedLayout view, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, InterfaceC872790Y5q interfaceC872790Y5q, SearchRecomWordModel searchRecomWordModel, boolean z) {
        super(view, interfaceC872300Y3t, a0Var, interfaceC872790Y5q, searchRecomWordModel);
        Intrinsics.checkNotNullParameter(view, "view");
        this.Z7 = new C867920XuV(this);
        this.a8 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS852S0100000_21(this, 149));
    }
}
