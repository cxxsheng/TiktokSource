package kotlin.jvm.internal;

import X.C0DOK;
import X.C0OGU;
import X.C0OP7;
import X.C0OY9;
import X.C0OYD;
import X.C15TZ;
import X.C15WS;
import X.C15YU;
import X.C16K0;
import X.C16K1;
import X.C16PI;
import X.C16PJ;
import X.C16PK;
import X.C1894460zI1;
import X.C1909230zfq;
import X.C1910320zhb;
import X.C1910330zhc;
import X.C19886112ka;
import X.C20537415Ht;
import X.C20565715Sq;
import X.C20627715gu;
import X.C20631515hW;
import X.C20658415lr;
import X.C20660015m7;
import X.C20661015mH;
import X.C20738415yl;
import X.C20816316Ra;
import X.C20816416Rb;
import X.C460020Hu9;
import X.InterfaceC1916910zsE;
import X.InterfaceC1918100zu9;
import X.InterfaceC20657615lj;
import X.InterfaceC207680168l;
import X.InterfaceC20812516Po;
import X.InterfaceC20812616Pp;
import Y.AConsumerS116S0100000_29;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment;
import com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter;
import com.bytedance.android.shopping.anchorv3.comment.adapter.MeaninglessShrinkCommentAdapter;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.ies.ui_for_d.view.ProfileNaviActivity;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment;
import com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.view.GoodsDetailStatusView;
import com.bytedance.locallife.pdp.view.MenuGoodsHeaderView;
import com.bytedance.locallife.pdp.view.OldGoodsHeaderView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.ShoppingAIGuideAggrFragmentViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodSharePosterTemplateView;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodShareQrTemplateView;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityPosterTemplateView;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityQrTemplateView;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodListViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodsCollectFragment;
import com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.model.AnchorV3GoodDataManager;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailActivity;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.EcomTagStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.adapter.PoiCollectListAdapter;
import com.ss.android.ugc.aweme.favorites.ui.JediPoiCollectListFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageDialog;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.rate.adapter.PoiOrderRateAdapter;
import com.ss.android.ugc.aweme.poi.rate.ui.PoiSpuRateListFragment;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListState;
import com.ss.android.ugc.aweme.poi.search.searchbar.PoiSearchBarView;
import com.ss.android.ugc.aweme.poi.search.searchbar.PoiSearchTypeSelectPop;
import com.ss.android.ugc.aweme.poi.search.searchbar.PoiTagSearchBarView;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapLayoutOptimize;
import com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewFragment;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeInfo;
import com.ss.android.ugc.aweme.socialnotice.view.activity.LikeUserListActivity;
import com.ss.android.ugc.aweme.socialnotice.view.adapter.LikeUserListAdapter;
import com.ss.android.ugc.aweme.socialnotice.viewmodel.LikeUserListState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.CenterPermissionDialogFragment;
import com.ss.android.ugc.push.permission_dialog.unionview.OptionUnionDialogFragment;
import com.ss.ugc.aweme.poi.POIModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class ALambdaS979S0100000_42 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(C1909230zfq c1909230zfq, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1909230zfq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(InterfaceC1916910zsE interfaceC1916910zsE, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1916910zsE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(InterfaceC1918100zu9 interfaceC1918100zu9, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1918100zu9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(C20565715Sq c20565715Sq, int i) {
        super(2);
        this.$t = i;
        this.l0 = c20565715Sq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(InterfaceC20657615lj interfaceC20657615lj, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC20657615lj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(InterfaceC207680168l interfaceC207680168l, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC207680168l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(LiveFlashNewFragment liveFlashNewFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveFlashNewFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(CommentAdapter commentAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(ProfileNaviActivity profileNaviActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(ProfileNaviPublishFragment profileNaviPublishFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviPublishFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviVirtualRoleFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(GoodsDetailBizContainerFragment goodsDetailBizContainerFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = goodsDetailBizContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(SimpleDraweeView simpleDraweeView, int i) {
        super(2);
        this.$t = i;
        this.l0 = simpleDraweeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(GoodSharePosterTemplateView goodSharePosterTemplateView, int i) {
        super(2);
        this.$t = i;
        this.l0 = goodSharePosterTemplateView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(EcomActivityQrTemplateView ecomActivityQrTemplateView, int i) {
        super(2);
        this.$t = i;
        this.l0 = ecomActivityQrTemplateView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(GoodListViewModel goodListViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = goodListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(GoodsCollectFragment goodsCollectFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = goodsCollectFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(TagDetailActivity tagDetailActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = tagDetailActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(TageDetailHeaderFragment tageDetailHeaderFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = tageDetailHeaderFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(JediPoiCollectListFragment jediPoiCollectListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = jediPoiCollectListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(AIDoubleManageDialog aIDoubleManageDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = aIDoubleManageDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(AddCompilationPublishExtension addCompilationPublishExtension, int i) {
        super(2);
        this.$t = i;
        this.l0 = addCompilationPublishExtension;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(PoiPublishExtension poiPublishExtension, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiPublishExtension;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(PoiSpuRateListFragment poiSpuRateListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiSpuRateListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(PoiTagSearchBarView poiTagSearchBarView, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiTagSearchBarView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(PoiRouteNewFragment poiRouteNewFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiRouteNewFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment goodsDetailBizContainerFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = goodsDetailBizContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(CenterPermissionDialogFragment centerPermissionDialogFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = centerPermissionDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS979S0100000_42(Function1 function1, Function1<? super V, ? extends V1> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS979S0100000_42(Function2 function2, Function2<? super V1, ? super V, Boolean> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS979S0100000_42(Function3 function3, Function3<? super Boolean, ? super C20660015m7, ? super Boolean, Unit> function32) {
        super(2);
        this.$t = function32;
        this.l0 = function3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(EcomActivityPosterTemplateView ecomActivityPosterTemplateView, int i) {
        super(2);
        this.$t = i;
        this.l0 = ecomActivityPosterTemplateView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(C20537415Ht c20537415Ht, int i) {
        super(2);
        this.$t = i;
        this.l0 = c20537415Ht;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(OptionUnionDialogFragment optionUnionDialogFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = optionUnionDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(GoodShareQrTemplateView goodShareQrTemplateView, int i) {
        super(2);
        this.$t = i;
        this.l0 = goodShareQrTemplateView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(PoiSearchBarView poiSearchBarView, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiSearchBarView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(MeaninglessShrinkCommentAdapter meaninglessShrinkCommentAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = meaninglessShrinkCommentAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(ShoppingAIGuideAggrFragmentViewModel shoppingAIGuideAggrFragmentViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = shoppingAIGuideAggrFragmentViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS979S0100000_42(LikeUserListActivity likeUserListActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = likeUserListActivity;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        return ((Function1) aLambdaS979S0100000_42.l0).invoke(obj);
    }

    public static final Object invoke$11(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        return ((Function1) aLambdaS979S0100000_42.l0).invoke(obj);
    }

    public static final Object invoke$12(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        return ((Function1) aLambdaS979S0100000_42.l0).invoke(obj);
    }

    public static final Object invoke$14(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        return ((Function1) aLambdaS979S0100000_42.l0).invoke(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        ((C1909230zfq) aLambdaS979S0100000_42.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        return ((Function1) aLambdaS979S0100000_42.l0).invoke(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new MenuGoodsHeaderView(context, (InterfaceC1916910zsE) aLambdaS979S0100000_42.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((C1909230zfq) aLambdaS979S0100000_42.l0).LIZLLL(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((C20738415yl) obj2, "<unused var>");
        ((ShoppingAIGuideAggrFragmentViewModel) aLambdaS979S0100000_42.l0).i.postValue(Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        List list = (List) obj;
        List refresh = (List) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        if (!refresh.isEmpty()) {
            ((GoodListViewModel) aLambdaS979S0100000_42.l0).b = false;
            return refresh;
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((GoodsCollectFragment) aLambdaS979S0100000_42.l0).KV().showError(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (!zBooleanValue) {
            ((TagDetailActivity) aLambdaS979S0100000_42.l0).c.LLLLJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((AIDoubleManageDialog) aLambdaS979S0100000_42.l0).changeGroupAIState();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((InterfaceC207680168l) aLambdaS979S0100000_42.l0).put(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((InterfaceC207680168l) aLambdaS979S0100000_42.l0).put(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((InterfaceC207680168l) aLambdaS979S0100000_42.l0).put(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((InterfaceC207680168l) aLambdaS979S0100000_42.l0).put(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ((ProfileNaviPublishFragment) aLambdaS979S0100000_42.l0).uV().el1();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        InterfaceC20657615lj interfaceC20657615lj = (InterfaceC20657615lj) aLambdaS979S0100000_42.l0;
        if (interfaceC20657615lj != null) {
            interfaceC20657615lj.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ((ProfileNaviPublishFragment) aLambdaS979S0100000_42.l0).uV().il1();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        LikeUserListAdapter likeUserListAdapter = ((LikeUserListActivity) aLambdaS979S0100000_42.l0).k;
        if (likeUserListAdapter != null) {
            likeUserListAdapter.LLLLLLZZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView(context, (InterfaceC1918100zu9) aLambdaS979S0100000_42.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((CenterPermissionDialogFragment) aLambdaS979S0100000_42.l0).positiveBtnClickListener(dialog, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((CenterPermissionDialogFragment) aLambdaS979S0100000_42.l0).negativeBtnClickListener(dialog, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        List curV = (List) obj2;
        Intrinsics.checkNotNullParameter(curV, "curV");
        return CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) curV, ((Function1) aLambdaS979S0100000_42.l0).invoke(obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        C15TZ c15tz;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        RecyclerView.LayoutManager layoutManager = ((CommentAdapter) aLambdaS979S0100000_42.l0).u.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        View viewFindViewByPosition = layoutManager.findViewByPosition(((CommentAdapter) aLambdaS979S0100000_42.l0).y);
        if ((viewFindViewByPosition instanceof C15TZ) && (c15tz = (C15TZ) viewFindViewByPosition) != null) {
            c15tz.LIZJ(iIntValue, iIntValue2);
        }
        ((CommentAdapter) aLambdaS979S0100000_42.l0).y = iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        List curV = (List) obj2;
        Intrinsics.checkNotNullParameter(curV, "curV");
        Function2 function2 = (Function2) aLambdaS979S0100000_42.l0;
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : curV) {
            if (!((Boolean) function2.invoke(obj3, obj)).booleanValue()) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC20812516Po interfaceC20812516PoLLLZZIL = ((GoodsDetailBizContainerFragment) aLambdaS979S0100000_42.l0).LLLZZIL();
        HashMap map = new HashMap();
        map.put(key, value);
        interfaceC20812516PoLLLZZIL.LIZLLL(map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        Boolean boolLJIJJ;
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        C16PI c16pi = C16PK.LIZ;
        if (c16pi != null && (boolLJIJJ = c16pi.LJIJJ()) != null && boolLJIJJ.booleanValue()) {
            return new OldGoodsHeaderView(context, (InterfaceC1916910zsE) aLambdaS979S0100000_42.l0);
        }
        return new C20816416Rb(context, (InterfaceC1916910zsE) aLambdaS979S0100000_42.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new GoodsDetailStatusView(context, ((InterfaceC1916910zsE) aLambdaS979S0100000_42.l0).r0(), new ALambdaS873S0100000_42((InterfaceC1916910zsE) aLambdaS979S0100000_42.l0, 104));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        C15TZ c15tz;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        RecyclerView.LayoutManager layoutManager = ((MeaninglessShrinkCommentAdapter) aLambdaS979S0100000_42.l0).f7004t.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        View viewFindViewByPosition = layoutManager.findViewByPosition(((MeaninglessShrinkCommentAdapter) aLambdaS979S0100000_42.l0).w);
        if ((viewFindViewByPosition instanceof C15TZ) && (c15tz = (C15TZ) viewFindViewByPosition) != null) {
            c15tz.LIZJ(iIntValue, iIntValue2);
        }
        ((MeaninglessShrinkCommentAdapter) aLambdaS979S0100000_42.l0).w = iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        UrlModel urlModelLJJLJ;
        List<String> urlList;
        QRCodeInfo qRCodeInfo = (QRCodeInfo) obj2;
        String str = null;
        if (((Boolean) obj).booleanValue()) {
            IECHostFrescoService iECHostFrescoServiceLIZ = C0DOK.LIZ(C1894460zI1.LIZ);
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) aLambdaS979S0100000_42.l0;
            Intrinsics.checkNotNull(simpleDraweeView);
            if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            }
            iECHostFrescoServiceLIZ.bindImage(simpleDraweeView, str);
        } else {
            DuxToast.showToast(UGFileUtilsKt.getContext(), "网络异常，请稍后再试", (Drawable) null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String str;
        UrlModel urlModelLJJLJ;
        List<String> urlList;
        QRCodeInfo qRCodeInfo = (QRCodeInfo) obj2;
        if (((Boolean) obj).booleanValue()) {
            GoodShareQrTemplateView goodShareQrTemplateView = (GoodShareQrTemplateView) aLambdaS979S0100000_42.l0;
            if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            goodShareQrTemplateView.LJJIFFI(str, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String str;
        UrlModel urlModelLJJLJ;
        List<String> urlList;
        QRCodeInfo qRCodeInfo = (QRCodeInfo) obj2;
        if (((Boolean) obj).booleanValue()) {
            GoodSharePosterTemplateView goodSharePosterTemplateView = (GoodSharePosterTemplateView) aLambdaS979S0100000_42.l0;
            if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            GoodSharePosterTemplateView.LJJI(goodSharePosterTemplateView, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String str;
        UrlModel urlModelLJJLJ;
        List<String> urlList;
        QRCodeInfo qRCodeInfo = (QRCodeInfo) obj2;
        if (((Boolean) obj).booleanValue()) {
            EcomActivityPosterTemplateView ecomActivityPosterTemplateView = (EcomActivityPosterTemplateView) aLambdaS979S0100000_42.l0;
            if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            EcomActivityPosterTemplateView.LJJI(ecomActivityPosterTemplateView, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String str;
        UrlModel urlModelLJJLJ;
        List<String> urlList;
        QRCodeInfo qRCodeInfo = (QRCodeInfo) obj2;
        if (((Boolean) obj).booleanValue()) {
            EcomActivityPosterTemplateView ecomActivityPosterTemplateView = (EcomActivityPosterTemplateView) aLambdaS979S0100000_42.l0;
            if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            EcomActivityPosterTemplateView.LJJI(ecomActivityPosterTemplateView, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String str;
        UrlModel urlModelLJJLJ;
        List<String> urlList;
        QRCodeInfo qRCodeInfo = (QRCodeInfo) obj2;
        if (((Boolean) obj).booleanValue()) {
            EcomActivityQrTemplateView ecomActivityQrTemplateView = (EcomActivityQrTemplateView) aLambdaS979S0100000_42.l0;
            if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            ecomActivityQrTemplateView.LJJIFFI(str, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        C20565715Sq c20565715Sq = (C20565715Sq) aLambdaS979S0100000_42.l0;
        c20565715Sq.j = zBooleanValue;
        c20565715Sq.l = iIntValue;
        c20565715Sq.l2();
        final C20565715Sq c20565715Sq2 = (C20565715Sq) aLambdaS979S0100000_42.l0;
        TimonTransmit.android_view_View_post(c20565715Sq2.itemView, new Runnable() { // from class: X.15T0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.LayoutParams layoutParams;
                SliceCardView slicecardview = c20565715Sq2.c;
                if (slicecardview != 0 && (layoutParams = slicecardview.getLayoutParams()) != null) {
                    C20565715Sq c20565715Sq3 = c20565715Sq2;
                    layoutParams.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c20565715Sq3.c, layoutParams);
                }
                C20565715Sq c20565715Sq4 = c20565715Sq2;
                c20565715Sq4.h2(c20565715Sq4.d);
                C20565715Sq c20565715Sq5 = c20565715Sq2;
                SliceCardView slicecardview2 = c20565715Sq5.c;
                if (slicecardview2 != 0) {
                    TimonTransmit.android_view_View_post(slicecardview2, new C15T1(c20565715Sq5));
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((GoodsCollectFragment) aLambdaS979S0100000_42.l0).NV()) {
            C20627715gu c20627715gu = ((GoodsCollectFragment) aLambdaS979S0100000_42.l0).o;
            if (c20627715gu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c20627715gu = null;
            }
            c20627715gu.LLLLLLZZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ListListener.withState(((GoodsCollectFragment) aLambdaS979S0100000_42.l0).JV(), new ALambdaS926S0100000_42((GoodsCollectFragment) aLambdaS979S0100000_42.l0, 179));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0).uV().c = false;
        ((DmtStatusView) ((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0)._$_findCachedViewById(R.id.uje)).showError();
        PoiCollectListAdapter poiCollectListAdapter = ((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0).f;
        if (poiCollectListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            poiCollectListAdapter = null;
        }
        poiCollectListAdapter.LLLLLLLLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        PoiCollectListAdapter poiCollectListAdapter = ((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0).f;
        if (poiCollectListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            poiCollectListAdapter = null;
        }
        poiCollectListAdapter.LLLLLLZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ListListener.withState(((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0).uV(), new ALambdaS926S0100000_42((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0, 222));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        PoiCollectListAdapter poiCollectListAdapter = null;
        if (zBooleanValue) {
            PoiCollectListAdapter poiCollectListAdapter2 = ((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0).f;
            if (poiCollectListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                poiCollectListAdapter = poiCollectListAdapter2;
            }
            poiCollectListAdapter.resetLoadMoreState();
        } else {
            PoiCollectListAdapter poiCollectListAdapter3 = ((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0).f;
            if (poiCollectListAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                poiCollectListAdapter = poiCollectListAdapter3;
            }
            poiCollectListAdapter.LLLLLLLLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        ((C20537415Ht) aLambdaS979S0100000_42.l0).getClass();
        IMLog2.LJIIJ(C20537415Ht.b, "guide dialog onClickDisallow", null);
        DefaultIMOpenPushService.LJIILIIL().LJIIJ("click", "ds_launch_popup");
        dialogInterface.dismiss();
        PlatformAbility.LIZIZ.getGuidePopupWindow().LIZ(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        POIModel pOIModel = (POIModel) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (pOIModel != null && iIntValue != 6) {
            ((PoiPublishExtension) aLambdaS979S0100000_42.l0).LJ(true);
        }
        ((PoiPublishExtension) aLambdaS979S0100000_42.l0).LJJIIJZLJL(pOIModel, null, false, false, Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DmtStatusView) ((PoiSpuRateListFragment) aLambdaS979S0100000_42.l0)._$_findCachedViewById(R.id.y0f)).showError();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List data = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isEmpty()) {
            ((DmtStatusView) ((PoiSpuRateListFragment) aLambdaS979S0100000_42.l0)._$_findCachedViewById(R.id.y0f)).showEmpty();
        } else {
            ((DmtStatusView) ((PoiSpuRateListFragment) aLambdaS979S0100000_42.l0)._$_findCachedViewById(R.id.y0f)).reset();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        PoiOrderRateAdapter poiOrderRateAdapter = ((PoiSpuRateListFragment) aLambdaS979S0100000_42.l0).k;
        if (poiOrderRateAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("poiOrderRateAdapter");
            poiOrderRateAdapter = null;
        }
        poiOrderRateAdapter.LLLLLLZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        PoiOrderRateAdapter poiOrderRateAdapter = null;
        if (zBooleanValue) {
            PoiOrderRateAdapter poiOrderRateAdapter2 = ((PoiSpuRateListFragment) aLambdaS979S0100000_42.l0).k;
            if (poiOrderRateAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("poiOrderRateAdapter");
            } else {
                poiOrderRateAdapter = poiOrderRateAdapter2;
            }
            poiOrderRateAdapter.resetLoadMoreState();
        } else {
            PoiOrderRateAdapter poiOrderRateAdapter3 = ((PoiSpuRateListFragment) aLambdaS979S0100000_42.l0).k;
            if (poiOrderRateAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("poiOrderRateAdapter");
            } else {
                poiOrderRateAdapter = poiOrderRateAdapter3;
            }
            poiOrderRateAdapter.LLLLLLLLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        PoiSpuRateListState viewModel = (PoiSpuRateListState) obj;
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        PoiSpuRateListFragment poiSpuRateListFragment = (PoiSpuRateListFragment) aLambdaS979S0100000_42.l0;
        String str = poiSpuRateListFragment.e;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = poiSpuRateListFragment.f;
        if (str3 != null) {
            str2 = str3;
        }
        return viewModel.copy(str, str2, poiSpuRateListFragment.g, viewModel.poiRateAwemeResponse, viewModel.listState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((PoiSearchBarView) aLambdaS979S0100000_42.l0).d.setText((String) obj2);
        C16K1 poiSearchBarCallback = ((PoiSearchBarView) aLambdaS979S0100000_42.l0).getPoiSearchBarCallback();
        if (poiSearchBarCallback != null) {
            poiSearchBarCallback.LJ(iIntValue);
        }
        PoiSearchTypeSelectPop poiSearchTypeSelectPop = ((PoiSearchBarView) aLambdaS979S0100000_42.l0).k;
        if (poiSearchTypeSelectPop != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(poiSearchTypeSelectPop);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((PoiTagSearchBarView) aLambdaS979S0100000_42.l0).d.setText((String) obj2);
        C16K0 poiSearchBarCallback = ((PoiTagSearchBarView) aLambdaS979S0100000_42.l0).getPoiSearchBarCallback();
        if (poiSearchBarCallback != null) {
            poiSearchBarCallback.LJ(iIntValue);
        }
        PoiSearchTypeSelectPop poiSearchTypeSelectPop = ((PoiTagSearchBarView) aLambdaS979S0100000_42.l0).j;
        if (poiSearchTypeSelectPop != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(poiSearchTypeSelectPop);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable error = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(error, "error");
        Logger.getLogger(LikeUserListActivity.class.getName()).warning(error.getMessage());
        ((LikeUserListActivity) aLambdaS979S0100000_42.l0).Z3().showError();
        LikeUserListAdapter likeUserListAdapter = ((LikeUserListActivity) aLambdaS979S0100000_42.l0).k;
        if (likeUserListAdapter != null) {
            likeUserListAdapter.LLLLLLLLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List data = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) ((LikeUserListActivity) aLambdaS979S0100000_42.l0).n).addAll(data);
        LikeUserListActivity likeUserListActivity = (LikeUserListActivity) aLambdaS979S0100000_42.l0;
        LikeUserListAdapter likeUserListAdapter = likeUserListActivity.k;
        if (likeUserListAdapter != null) {
            likeUserListAdapter.LLLLZI(likeUserListActivity.n);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        if (zBooleanValue) {
            LikeUserListAdapter likeUserListAdapter = ((LikeUserListActivity) aLambdaS979S0100000_42.l0).k;
            if (likeUserListAdapter != null) {
                likeUserListAdapter.resetLoadMoreState();
            }
        } else {
            subscribe.withState(((LikeUserListActivity) aLambdaS979S0100000_42.l0).Y3(), new ALambdaS926S0100000_42((LikeUserListActivity) aLambdaS979S0100000_42.l0, 496));
            LikeUserListAdapter likeUserListAdapter2 = ((LikeUserListActivity) aLambdaS979S0100000_42.l0).k;
            if (likeUserListAdapter2 != null) {
                likeUserListAdapter2.LLLLLLLLLL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) throws NumberFormatException {
        long j;
        String noticeId;
        LikeUserListState viewModel = (LikeUserListState) obj;
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        NoticeInfo noticeInfo = ((LikeUserListActivity) aLambdaS979S0100000_42.l0).c;
        if (noticeInfo != null && (noticeId = noticeInfo.getNoticeId()) != null) {
            j = Long.parseLong(noticeId);
        } else {
            j = -1;
        }
        return viewModel.copy(viewModel.listState, j, ((LikeUserListActivity) aLambdaS979S0100000_42.l0).d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = ((com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment) aLambdaS979S0100000_42.l0).LLLZZIL();
        HashMap map = new HashMap();
        map.put(key, value);
        interfaceC20812616PpLLLZZIL.LIZLLL(map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        if (!C16PJ.LIZLLL()) {
            return new C20816316Ra(context, (InterfaceC1918100zu9) aLambdaS979S0100000_42.l0);
        }
        return new com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView(context, (InterfaceC1918100zu9) aLambdaS979S0100000_42.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailStatusView(context, ((InterfaceC1918100zu9) aLambdaS979S0100000_42.l0).r0(), new ALambdaS873S0100000_42((InterfaceC1918100zu9) aLambdaS979S0100000_42.l0, 599));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (str != null && str.length() != 0) {
            ((NaviRenderView) ((ProfileNaviVirtualRoleFragment) aLambdaS979S0100000_42.l0)._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).setStickerPath(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            Bitmap bitmapLIZLLL = C460020Hu9.LIZLLL(bitmap);
            RemoteImageView remoteImageView = ((OptionUnionDialogFragment) aLambdaS979S0100000_42.l0).mPushAvatar;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPushAvatar");
                remoteImageView = null;
            }
            remoteImageView.setImageBitmap(bitmapLIZLLL);
        }
        ((OptionUnionDialogFragment) aLambdaS979S0100000_42.l0).requestNotificationPermissionBySysAlertInternal();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        C20627715gu c20627715gu = null;
        if (zBooleanValue) {
            C20627715gu c20627715gu2 = ((GoodsCollectFragment) aLambdaS979S0100000_42.l0).o;
            if (c20627715gu2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c20627715gu = c20627715gu2;
            }
            c20627715gu.resetLoadMoreState();
        } else {
            GoodsCollectFragment goodsCollectFragment = (GoodsCollectFragment) aLambdaS979S0100000_42.l0;
            int i = goodsCollectFragment.r;
            if (i <= 0) {
                goodsCollectFragment.r = i + 1;
            } else if (goodsCollectFragment.NV()) {
                ((GoodsCollectFragment) aLambdaS979S0100000_42.l0).KV().reset();
                C20627715gu c20627715gu3 = ((GoodsCollectFragment) aLambdaS979S0100000_42.l0).o;
                if (c20627715gu3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c20627715gu = c20627715gu3;
                }
                c20627715gu.setShowFooter(false);
            } else {
                C20627715gu c20627715gu4 = ((GoodsCollectFragment) aLambdaS979S0100000_42.l0).o;
                if (c20627715gu4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c20627715gu = c20627715gu4;
                }
                c20627715gu.LLLLLLLLLL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        C20661015mH c20661015mHLIZ;
        C20660015m7 c20660015m7 = (C20660015m7) obj2;
        if (((Boolean) obj).booleanValue()) {
            Object obj3 = Boolean.TRUE;
            try {
                Object obj4 = ExperimentEntityUtiilKt.setting("ec_community_share_clear_before_share_cache", Boolean.class, obj3, Setting.INSTANCE.isSticky());
                if (obj4 == null) {
                    Intrinsics.throwNpe();
                }
                obj3 = obj4;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getCLEAR_BEFORE_SHARE_CACHE", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (((Boolean) obj3).booleanValue() && c20660015m7 != null && (c20661015mHLIZ = c20660015m7.LIZ()) != null && c20661015mHLIZ.LIZIZ() != null) {
                AnchorV3GoodDataManager.LIZ.LIZJ = null;
            } else {
                AnchorV3GoodDataManager.LIZ.LIZJ = c20660015m7;
            }
            C20658415lr c20658415lr = AnchorV3GoodDataManager.LIZ;
            c20658415lr.LIZIZ = 0;
            c20658415lr.LIZLLL = System.currentTimeMillis();
            ((Function3) aLambdaS979S0100000_42.l0).invoke(Boolean.TRUE, c20660015m7, Boolean.FALSE);
        } else {
            Function3 function3 = (Function3) aLambdaS979S0100000_42.l0;
            Boolean bool = Boolean.FALSE;
            function3.invoke(bool, null, bool);
            AnchorV3GoodDataManager.LIZ.LIZIZ = -1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String title;
        EcomTagStruct ecomTagStructLJ;
        EcomTagStruct ecomTagStructLJ2;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C20631515hW c20631515hW = (C20631515hW) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        TextView textView = (TextView) ((TagDetailActivity) aLambdaS979S0100000_42.l0)._$_findCachedViewById(R.id.vz6);
        String title2 = null;
        if (c20631515hW != null && (ecomTagStructLJ2 = c20631515hW.LJ()) != null) {
            title = ecomTagStructLJ2.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
        TextView textView2 = (TextView) ((TagDetailActivity) aLambdaS979S0100000_42.l0)._$_findCachedViewById(R.id.zxz);
        if (c20631515hW != null && (ecomTagStructLJ = c20631515hW.LJ()) != null) {
            title2 = ecomTagStructLJ.getTitle();
        }
        textView2.setText(title2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List data = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(data, "data");
        ((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0).uV().b = true;
        if (!CollectionUtils.isEmpty(data)) {
            ((DmtStatusView) ((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0)._$_findCachedViewById(R.id.uje)).reset();
        } else {
            ((DmtStatusView) ((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0)._$_findCachedViewById(R.id.uje)).showEmpty();
        }
        ListListener.withState(((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0).uV(), new ALambdaS926S0100000_42((JediPoiCollectListFragment) aLambdaS979S0100000_42.l0, 220));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isEmpty()) {
            ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel = (ProfileNaviMultipleRolesViewModel) ((ProfileNaviActivity) aLambdaS979S0100000_42.l0).d.getValue();
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) it);
            mutableList.remove(0);
            profileNaviMultipleRolesViewModel.getClass();
            Iterator it2 = mutableList.iterator();
            while (it2.hasNext()) {
                profileNaviMultipleRolesViewModel.fl1(true, true, (UserStruct) it2.next());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("create_compilation_cancel_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "mobDeleteConfirm", "(Ljava/lang/String;)V", "0");
        AddCompilationPublishExtension addCompilationPublishExtension = (AddCompilationPublishExtension) aLambdaS979S0100000_42.l0;
        String str = addCompilationPublishExtension.g;
        AddCompilationViewModel addCompilationViewModel = addCompilationPublishExtension.n;
        if (addCompilationViewModel != null) {
            addCompilationViewModel.Zk1(str, new ALambdaS926S0100000_42(addCompilationPublishExtension, 320));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        int dp;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        PoiMapLayoutOptimize poiMapLayoutOptimize = (PoiMapLayoutOptimize) ((PoiRouteNewFragment) aLambdaS979S0100000_42.l0)._$_findCachedViewById(R.id.t91);
        if (poiMapLayoutOptimize != null) {
            int i = poiMapLayoutOptimize.s;
            if (i != 1 && i != 2) {
                dp = DimensUtilKt.getDp(20);
            } else {
                iIntValue = DimensUtilKt.getDp(20);
                dp = DimensUtilKt.getDp(20);
            }
            poiMapLayoutOptimize.j = iIntValue + dp;
            poiMapLayoutOptimize.k = iIntValue2 + DimensUtilKt.getDp(20);
            poiMapLayoutOptimize.q = true;
            poiMapLayoutOptimize.LJII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List data = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) ((LikeUserListActivity) aLambdaS979S0100000_42.l0).n).clear();
        ((ArrayList) ((LikeUserListActivity) aLambdaS979S0100000_42.l0).n).addAll(data);
        ((LikeUserListActivity) aLambdaS979S0100000_42.l0).Z3().reset();
        LikeUserListActivity likeUserListActivity = (LikeUserListActivity) aLambdaS979S0100000_42.l0;
        LikeUserListAdapter likeUserListAdapter = likeUserListActivity.k;
        if (likeUserListAdapter != null) {
            likeUserListAdapter.setData(likeUserListActivity.n);
        }
        ListListener.withState(((LikeUserListActivity) aLambdaS979S0100000_42.l0).Y3(), new ALambdaS926S0100000_42((LikeUserListActivity) aLambdaS979S0100000_42.l0, 494));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        LiveFlashViewModel viewModel = (LiveFlashViewModel) obj;
        C15YU dataHelper = (C15YU) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(dataHelper, "dataHelper");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(new URI(dataHelper.LIZJ));
        String str = C0OY9.LIZ;
        String strLIZ = C0OY9.LIZ(C0OYD.LJJIFFI);
        Disposable disposableSubscribe = C0OY9.LIZIZ(strLIZ, new C19886112ka(file, strLIZ, null)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS48S0200100_42(viewModel, dataHelper, jElapsedRealtime, 0), 10), new AConsumerS116S0100000_29((Function1) new ALambdaS926S0100000_42((LiveFlashNewFragment) aLambdaS979S0100000_42.l0, 4), 10));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C0OGU.LIZIZ(disposableSubscribe);
        Context context = ((LiveFlashNewFragment) aLambdaS979S0100000_42.l0).getContext();
        if (context != null) {
            ((LiveFlashNewFragment) aLambdaS979S0100000_42.l0).loadingDialog = C0OP7.LJIILL(context, PluginResourcesKt.string(context, R.string.__res_0x7f112811));
        }
        LiveFlashNewFragment liveFlashNewFragment = (LiveFlashNewFragment) aLambdaS979S0100000_42.l0;
        liveFlashNewFragment.updateButtonStateAndText(false, C15WS.LIZ(R.string.__res_0x7f112810, liveFlashNewFragment.getContext()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS979S0100000_42 aLambdaS979S0100000_42, Object obj, Object obj2) {
        String string;
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List data = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(data, "data");
        ((GoodsCollectFragment) aLambdaS979S0100000_42.l0).KV().reset(true);
        ListListener.withState(((GoodsCollectFragment) aLambdaS979S0100000_42.l0).JV(), new ALambdaS926S0100000_42((GoodsCollectFragment) aLambdaS979S0100000_42.l0, 177));
        Bundle arguments = ((GoodsCollectFragment) aLambdaS979S0100000_42.l0).getArguments();
        if (arguments != null) {
            string = arguments.getString("previous_page");
        } else {
            string = null;
        }
        int i = ((GoodsCollectFragment) aLambdaS979S0100000_42.l0).JV().g;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        if (string == null || string.length() == 0) {
            string = "personal_homepage";
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", string);
        eventMapBuilderNewBuilder.appendParam("page_name", "collect_list_page");
        eventMapBuilderNewBuilder.appendParam("product_num", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("collect_list_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.collection.MobUtils", "com.ss.android.ugc.aweme.commerce.sdk.collection.MobUtils", "mobCollectionListShow", "(Ljava/lang/String;I)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$37(kotlin.jvm.internal.ALambdaS979S0100000_42 r14, java.lang.Object r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS979S0100000_42.invoke$37(kotlin.jvm.internal.ALambdaS979S0100000_42, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
