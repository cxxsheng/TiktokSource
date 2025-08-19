package kotlin.jvm.internal;

import X.C0BAV;
import X.C0XZ2;
import X.C1027220cjF;
import X.C1034140cuP;
import X.C1047160dFP;
import X.C1057070dVO;
import X.C1058940dYP;
import X.C1059750dZi;
import X.C1060940dbd;
import X.C1061950ddG;
import X.C1061960ddH;
import X.C1067490dmC;
import X.C1068800doJ;
import X.C1068910doU;
import X.C1082870eB0;
import X.C1227850hwq;
import X.C144W;
import X.C1688480tvn;
import X.C1699130uCy;
import X.C1866710yZG;
import X.C19512111Fk;
import X.C1994307ko;
import X.C1ISK;
import X.C202371140g;
import X.C20640315iw;
import X.C214200lN;
import X.C23583095u;
import X.C2396821IlR;
import X.C508520JqB;
import X.C562730LvQ;
import X.InterfaceC1049520dJD;
import X.InterfaceC1067480dmB;
import X.InterfaceC1297170jke;
import X.InterfaceC1863300yTl;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.processor.inputpanel.JsbInputControllerBravo;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.HorizonPhotosPlayPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2;
import com.ss.android.ugc.aweme.collection.MusicCardCollectPresenter;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.experiment.CommentListPageHeightInitOpt;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.comment.model.LoadingCommentEmoji;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.service.embed.DefaultCommentEmbedInputController;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.FastEmojiCommentEditManager;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper;
import com.ss.android.ugc.aweme.comment.ui.page.CommentPageModule;
import com.ss.android.ugc.aweme.comment.ui.page.pad.CommentPadModule;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.bravo.InputControllerBravo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.ECVideoViewHolder;
import com.ss.android.ugc.aweme.commerce.service.models.DetailPromotion;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.experiment.CommentFoldScreenVideoSizeFixOpt;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.interaction.waterfall.bean.Story2CommentPostStatus;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedInteractionCommentPresenter;
import com.ss.android.ugc.aweme.interaction.waterfall.vm.Story2CommentPostViewModel;
import com.ss.android.ugc.aweme.notification.adapter.general.GeneralNoticeTypeAdapter;
import com.ss.android.ugc.aweme.notification.general.view.NoticeTypeFilterListPopupWindow;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTypeListUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils;
import com.ss.ugc.aweme.CommerceLabelStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ALambdaS1010S0100000_24 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(C1058940dYP c1058940dYP, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1058940dYP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(FeedCollectPresenterV2 feedCollectPresenterV2, int i) {
        super(3);
        this.$t = i;
        this.l0 = feedCollectPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(DefaultCommentEmbedInputController defaultCommentEmbedInputController, int i) {
        super(3);
        this.$t = i;
        this.l0 = defaultCommentEmbedInputController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(FastEmojiCommentEditManager fastEmojiCommentEditManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = fastEmojiCommentEditManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(CommentPageModule commentPageModule, int i) {
        super(3);
        this.$t = i;
        this.l0 = commentPageModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(CommentPadModule commentPadModule, int i) {
        super(3);
        this.$t = i;
        this.l0 = commentPadModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(InputControllerBravo inputControllerBravo, int i) {
        super(3);
        this.$t = i;
        this.l0 = inputControllerBravo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(ECVideoViewHolder eCVideoViewHolder, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(CommentBottomInputPresenter commentBottomInputPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = commentBottomInputPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(Story2FeedInteractionCommentPresenter story2FeedInteractionCommentPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = story2FeedInteractionCommentPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(ShareQrcodeConfig shareQrcodeConfig, int i) {
        super(3);
        this.$t = i;
        this.l0 = shareQrcodeConfig;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            case 18:
                return invoke$18(this, obj, obj2, obj3);
            case 19:
                return invoke$19(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(JsbInputControllerBravo jsbInputControllerBravo, int i) {
        super(3);
        this.$t = i;
        this.l0 = jsbInputControllerBravo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(CommonPhotosInitPresenter commonPhotosInitPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = commonPhotosInitPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1010S0100000_24(Function1 function1, Function1<? super Boolean, Unit> function12) {
        super(3);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(HorizonPhotosPlayPresenter horizonPhotosPlayPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = horizonPhotosPlayPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(GeneralNoticeTypeListUI generalNoticeTypeListUI, int i) {
        super(3);
        this.$t = i;
        this.l0 = generalNoticeTypeListUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(MusicCardCollectPresenter musicCardCollectPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = musicCardCollectPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(Ref.IntRef intRef, int i) {
        super(3);
        this.$t = i;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1010S0100000_24(NoticeTypeFilterListPopupWindow noticeTypeFilterListPopupWindow, int i) {
        super(3);
        this.$t = i;
        this.l0 = noticeTypeFilterListPopupWindow;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        FragmentActivity activity;
        final int iIntValue = ((Number) obj).intValue();
        final ViewGroup parent = (ViewGroup) obj2;
        final boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(parent, "parent");
        Fragment fragment = ((CommonPhotosInitPresenter) aLambdaS1010S0100000_24.l0).c;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        if (!(activity instanceof Activity) || activity == null) {
            return null;
        }
        Nita nita = Nita.INSTANCE;
        Function0<View> function0 = new Function0<View>() { // from class: com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter$customInflate$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), iIntValue, parent, zBooleanValue);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
        nita.getClass();
        return Nita.LJIIIIZZ(iIntValue, activity, "feed_preload_photo", function0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        JsbInputControllerBravo jsbInputControllerBravo = (JsbInputControllerBravo) aLambdaS1010S0100000_24.l0;
        jsbInputControllerBravo.LIZIZ = true;
        C1061950ddG.LIZ(new C1061960ddH("commentPanelJSBEvent", "publish", jsbInputControllerBravo.LIZ.LIZIZ.getCommentGroupData().getItemID(), "failed", null, null, null, null, null, null, null, 2032));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        Exception exc = (Exception) obj;
        ((Number) obj2).intValue();
        Comment comment = (Comment) obj3;
        InputControllerBravo inputControllerBravo = (InputControllerBravo) aLambdaS1010S0100000_24.l0;
        MapModeKtxKt.runOnUiThread(inputControllerBravo, inputControllerBravo.LIZLLL.publishFailDelayTime(comment, exc), new ALambdaS298S0300000_24((InputControllerBravo) aLambdaS1010S0100000_24.l0, exc, comment, 19));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        C1034140cuP c1034140cuP = (C1034140cuP) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(c1034140cuP, "new");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((NoticeTypeFilterListPopupWindow) aLambdaS1010S0100000_24.l0);
        if (!Intrinsics.areEqual((C1034140cuP) obj, c1034140cuP)) {
            ((NoticeTypeFilterListPopupWindow) aLambdaS1010S0100000_24.l0).LIZ.invoke(c1034140cuP, Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String path = (String) obj2;
        String url = (String) obj3;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(url, "url");
        if (zBooleanValue) {
            ShareQrCodeUtils shareQrCodeUtils = ShareQrCodeUtils.LIZ;
            UGPermissionsCert.LIZ.getClass();
            TokenCert tokenCert = UGPermissionsCert.LJIJI;
            shareQrCodeUtils.getClass();
            ShareQrCodeUtils.LIZLLL(url, tokenCert);
            DmtToast.makeNeutralToast(((ShareQrcodeConfig) aLambdaS1010S0100000_24.l0).getContext(), R.string.__res_0x7f1105cd, 0).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        Activity activity;
        int iIntValue = ((Number) obj).intValue();
        ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter((ViewGroup) obj2, "<unused var>");
        Object objLJJIJIIJIL = ((HorizonPhotosPlayPresenter) aLambdaS1010S0100000_24.l0).LJJIJIIJIL();
        if (!(objLJJIJIIJIL instanceof Activity) || (activity = (Activity) objLJJIJIIJIL) == null) {
            return null;
        }
        return C1688480tvn.LIZ(activity, iIntValue, "flow_page_photo_item_nita_view");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        return Boolean.valueOf(((C1058940dYP) aLambdaS1010S0100000_24.l0).LIZ.LIZIZ(((Number) obj).floatValue(), ((Number) obj2).floatValue(), ((Number) obj3).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        Exception exc = (Exception) obj;
        ((Number) obj2).intValue();
        Comment comment = (Comment) obj3;
        MapModeKtxKt.runOnUiThread((DefaultCommentEmbedInputController) aLambdaS1010S0100000_24.l0, C1047160dFP.LIZ.publishFailDelayTime(comment, exc), new ALambdaS298S0300000_24((DefaultCommentEmbedInputController) aLambdaS1010S0100000_24.l0, exc, comment, 12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        FragmentActivity activity = (FragmentActivity) obj;
        Aweme aweme = (Aweme) obj2;
        VideoCommentPageParam videoCommentPageParam = (VideoCommentPageParam) obj3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(videoCommentPageParam, "videoCommentPageParam");
        ((Ref.IntRef) aLambdaS1010S0100000_24.l0).element = CommentServiceImpl.LLLL().LJIILIIL(activity, aweme, videoCommentPageParam);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        int iLJI;
        FragmentActivity activity = (FragmentActivity) obj;
        Aweme aweme = (Aweme) obj2;
        VideoCommentPageParam videoCommentPageParam = (VideoCommentPageParam) obj3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(videoCommentPageParam, "videoCommentPageParam");
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS1010S0100000_24.l0;
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        if (commentServiceLLLL != null) {
            iLJI = commentServiceLLLL.LJI(activity, aweme, videoCommentPageParam);
        } else {
            iLJI = 0;
        }
        intRef.element = iLJI;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        Context context = (Context) obj;
        DetailPromotion data = (DetailPromotion) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        ((ECVideoViewHolder) aLambdaS1010S0100000_24.l0).LJIILIIL(context, data);
        ECVideoViewHolder eCVideoViewHolder = (ECVideoViewHolder) aLambdaS1010S0100000_24.l0;
        data.getPromotionId();
        data.getCommodityType();
        data.getProductId();
        eCVideoViewHolder.LJIILJJIL(data);
        ((ECVideoViewHolder) aLambdaS1010S0100000_24.l0).LJIIL(context, data.getPromotionId(), Integer.valueOf((int) data.getCommodityType()), data.getProductId(), iIntValue, data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        boolean z;
        View view = (View) obj;
        CommentEmoji commentEmoji = (CommentEmoji) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(commentEmoji instanceof LoadingCommentEmoji)) {
            CommentBottomInputPresenter commentBottomInputPresenter = (CommentBottomInputPresenter) aLambdaS1010S0100000_24.l0;
            commentBottomInputPresenter.y = commentEmoji;
            commentBottomInputPresenter.w = iIntValue;
            if (commentEmoji != null) {
                commentBottomInputPresenter.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = commentBottomInputPresenter.p;
                if (j != 0 && jCurrentTimeMillis - j < 1500) {
                    z = true;
                } else {
                    z = false;
                }
                commentBottomInputPresenter.p = jCurrentTimeMillis;
                if (!z) {
                    commentBottomInputPresenter.b0("click_emoji", commentEmoji);
                    commentBottomInputPresenter.tryMobFeedButtonClick();
                    commentBottomInputPresenter.V(commentEmoji);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        Story2CommentPostViewModel story2CommentPostViewModel;
        Context context;
        String errorMsg;
        ApiServerException apiServerException;
        Exception exc = (Exception) obj;
        ((Number) obj2).intValue();
        Comment comment = (Comment) obj3;
        View view = ((Story2FeedInteractionCommentPresenter) aLambdaS1010S0100000_24.l0).e;
        if (view != null && (context = view.getContext()) != null) {
            if (!(exc instanceof ApiServerException) || (apiServerException = (ApiServerException) exc) == null || (errorMsg = apiServerException.getErrorMsg()) == null) {
                errorMsg = "评论失败";
            }
            DmtToast.makeNeutralToast(context, errorMsg).show();
        }
        if (comment != null && (story2CommentPostViewModel = ((Story2FeedInteractionCommentPresenter) aLambdaS1010S0100000_24.l0).o) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPublishFail ");
            sb.append(comment.getFakeId());
            ALog.d("Story2CommentPostViewModel", StringBuilderCache.release(sb));
            C1059750dZi c1059750dZi = new C1059750dZi(comment, Story2CommentPostStatus.STATUS_FAILED);
            story2CommentPostViewModel.b.put(comment.getFakeId(), c1059750dZi);
            story2CommentPostViewModel.a.postValue(c1059750dZi);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJLIIIJILLIZJL();
            C1047160dFP.LIZ.setFailed(comment);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String path = (String) obj2;
        String url = (String) obj3;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download saveBitmap sucess ");
        sb.append(zBooleanValue);
        sb.append(" url ");
        sb.append(url);
        CrashlyticsWrapper.log("LoopHelper", StringBuilderCache.release(sb));
        if (!zBooleanValue) {
            ((Function1) aLambdaS1010S0100000_24.l0).invoke(Boolean.FALSE);
        } else {
            ShareQrCodeUtils shareQrCodeUtils = ShareQrCodeUtils.LIZ;
            TokenCert providerQrcodeCert = UGPermissionsCert.LIZ.getProviderQrcodeCert();
            shareQrCodeUtils.getClass();
            ShareQrCodeUtils.LIZLLL(url, providerQrcodeCert);
            ((Function1) aLambdaS1010S0100000_24.l0).invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        LiveData<C0XZ2> liveDataLJJI;
        final FragmentActivity activity = (FragmentActivity) obj;
        final ViewGroup bgView = (ViewGroup) obj2;
        final ViewPager viewPager = (ViewPager) obj3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bgView, "bgView");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        final CommentPadModule commentPadModule = (CommentPadModule) aLambdaS1010S0100000_24.l0;
        if (commentPadModule.e.LJ) {
            commentPadModule.LJJIIJ(activity);
            if (C2396821IlR.LIZIZ.LJIILJJIL()) {
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                C1227850hwq c1227850hwq = new C1227850hwq(activity);
                InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0dWK
                    @Override // X.InterfaceC1297170jke
                    public final void onChange(C1I11 windowSizeUpdate) {
                        Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                        commentPadModule.LJJIIJ(activity);
                    }
                };
                duxWindowAdaptManager.getClass();
                commentPadModule.h = DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
            }
            MutableLiveData<Boolean> mutableLiveDataLJI = C1068910doU.LIZIZ.LJI(activity);
            if (mutableLiveDataLJI != null) {
                mutableLiveDataLJI.observe(commentPadModule.e.LIZLLL, new C508520JqB(new ALambdaS497S0200000_24(commentPadModule, activity, 59)));
            }
        } else if ((IPadCommonServiceDelegate.INSTANCE.isPad() && !C1068910doU.LIZIZ.LIZIZ(activity)) || (C214200lN.LIZ == 1 && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice())) {
            DuxWindowAdaptManager duxWindowAdaptManager2 = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq2 = new C1227850hwq(commentPadModule.e.LIZLLL);
            InterfaceC1297170jke interfaceC1297170jke2 = new InterfaceC1297170jke() { // from class: X.0dWI
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    CommentOrientationViewModel commentOrientationViewModel = commentPadModule.e.LJI;
                    if (commentOrientationViewModel != null) {
                        CommentOrientationViewModel.Yk1(commentOrientationViewModel, activity, bgView, viewPager, null, 24);
                    }
                }
            };
            duxWindowAdaptManager2.getClass();
            commentPadModule.h = DuxWindowAdaptManager.LJ(c1227850hwq2, false, interfaceC1297170jke2);
        }
        CommentPadModule commentPadModule2 = (CommentPadModule) aLambdaS1010S0100000_24.l0;
        if (commentPadModule2.e.LJ && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && (liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(activity)) != null) {
            liveDataLJJI.observe(commentPadModule2.e.LIZLLL, new C508520JqB(new ALambdaS908S0100000_24(commentPadModule2, 284)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        long jCurrentTimeMillis;
        String str;
        List<C1034140cuP> list;
        C1034140cuP c1034140cuP = (C1034140cuP) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(c1034140cuP, "new");
        if (!Intrinsics.areEqual((C1034140cuP) obj, c1034140cuP)) {
            if (zBooleanValue) {
                jCurrentTimeMillis = System.currentTimeMillis() - ((GeneralNoticeTypeListUI) aLambdaS1010S0100000_24.l0).currentTs;
            } else {
                jCurrentTimeMillis = 0;
            }
            String strLIZ = c1034140cuP.LIZ();
            String strValueOf = String.valueOf(c1034140cuP.LIZJ());
            Pair[] pairArr = new Pair[4];
            if (strLIZ == null) {
                strLIZ = "";
            }
            pairArr[0] = TuplesKt.to("box_name", strLIZ);
            if (Intrinsics.areEqual(strValueOf, GeckoXAdapter.INVALID_BUCKET_ID)) {
                strValueOf = "all";
            } else if (strValueOf == null) {
                strValueOf = "";
            }
            pairArr[1] = TuplesKt.to("type_id", strValueOf);
            if (zBooleanValue) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[2] = TuplesKt.to("has_red_dot", str);
            pairArr[3] = TuplesKt.to("last_dot_time", String.valueOf(jCurrentTimeMillis));
            C1866710yZG.LJFF("msg_box_click", MapsKt__MapsKt.mutableMapOf(pairArr));
            IGeneralNoticeContentApi iGeneralNoticeContentApi = ((GeneralNoticeTypeListUI) aLambdaS1010S0100000_24.l0).getIGeneralNoticeContentApi();
            if (iGeneralNoticeContentApi != null) {
                iGeneralNoticeContentApi.switchNoticeType(c1034140cuP);
            }
            GeneralNoticeTypeAdapter generalNoticeTypeAdapter = ((GeneralNoticeTypeListUI) aLambdaS1010S0100000_24.l0).adapter;
            if (generalNoticeTypeAdapter != null && (list = generalNoticeTypeAdapter.c) != null) {
                int iIndexOf = ((ArrayList) list).indexOf(c1034140cuP);
                RecyclerView recyclerView = ((GeneralNoticeTypeListUI) aLambdaS1010S0100000_24.l0).noticeTypeListRv;
                if (recyclerView != null) {
                    recyclerView.smoothScrollToPosition(iIndexOf);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        CommentOrientationViewModel commentOrientationViewModel;
        LiveData liveData;
        CommentOrientationViewModel commentOrientationViewModel2;
        LiveData liveData2;
        MutableLiveData<Integer> mutableLiveDataZk1;
        CommentOrientationViewModel commentOrientationViewModel3;
        int iAl1;
        int i;
        CommentNestedLayout commentNestedLayout = (CommentNestedLayout) obj;
        ViewGroup bgView = (ViewGroup) obj2;
        ViewPager viewPager = (ViewPager) obj3;
        Intrinsics.checkNotNullParameter(commentNestedLayout, "commentNestedLayout");
        Intrinsics.checkNotNullParameter(bgView, "bgView");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        CommentPageModule commentPageModule = (CommentPageModule) aLambdaS1010S0100000_24.l0;
        C1057070dVO c1057070dVO = commentPageModule.e;
        FragmentActivity fragmentActivity = c1057070dVO.LIZJ;
        if (fragmentActivity != null) {
            CommentOrientationViewModel commentOrientationViewModel4 = c1057070dVO.LJI;
            commentPageModule.j = commentOrientationViewModel4;
            if (commentOrientationViewModel4 != null) {
                VideoCommentPageParam videoCommentPageParam = c1057070dVO.LIZIZ;
                if (!commentOrientationViewModel4.d && videoCommentPageParam != null) {
                    if (commentOrientationViewModel4.fl1(fragmentActivity, videoCommentPageParam)) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    commentOrientationViewModel4.el1(i, false);
                }
            }
            CommentOrientationViewModel commentOrientationViewModel5 = commentPageModule.j;
            if (commentOrientationViewModel5 != null) {
                C1057070dVO c1057070dVO2 = commentPageModule.e;
                ImmerseFullWrapper wrapper = c1057070dVO2.LJFF;
                Long customHeight = c1057070dVO2.LIZIZ.getCustomHeight();
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindData customHeight=");
                sb.append(customHeight);
                CrashlyticsWrapper.log(4, "CommentOrientation", StringBuilderCache.release(sb));
                commentOrientationViewModel5.f = customHeight;
            }
            CommentOrientationViewModel commentOrientationViewModel6 = commentPageModule.j;
            if (commentOrientationViewModel6 != null) {
                commentOrientationViewModel6.jl1(fragmentActivity, commentNestedLayout, bgView, viewPager);
            }
            if (((Number) CommentListPageHeightInitOpt.LIZ.getValue()).intValue() == 1 && (commentOrientationViewModel3 = commentPageModule.j) != null && (iAl1 = commentOrientationViewModel3.al1(fragmentActivity)) > 0) {
                commentNestedLayout.setTranslationY(iAl1);
            }
            CommentOrientationViewModel commentOrientationViewModel7 = commentPageModule.j;
            if (commentOrientationViewModel7 != null && (mutableLiveDataZk1 = commentOrientationViewModel7.Zk1()) != null) {
                mutableLiveDataZk1.observe(commentPageModule.e.LIZLLL.getViewLifecycleOwner(), new C0BAV(new ALambdaS34S0500000_24(commentPageModule, fragmentActivity, commentNestedLayout, bgView, viewPager, 0)));
            }
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            if (iFoldCommonServiceDelegate.isFoldDevice() && CommentFoldScreenVideoSizeFixOpt.LIZ() && (commentOrientationViewModel2 = commentPageModule.j) != null && (liveData2 = (LiveData) commentOrientationViewModel2.b.getValue()) != null) {
                liveData2.observe(commentPageModule.e.LIZLLL.getViewLifecycleOwner(), new C0BAV(new ALambdaS247S0300000_24(commentPageModule, commentNestedLayout, fragmentActivity, 18)));
            }
            if ((IPadCommonServiceDelegate.INSTANCE.isPad() || iFoldCommonServiceDelegate.isFoldDevice()) && (commentOrientationViewModel = commentPageModule.j) != null && (liveData = (LiveData) commentOrientationViewModel.c.getValue()) != null) {
                liveData.observe(commentPageModule.e.LIZLLL.getViewLifecycleOwner(), new C0BAV(new ALambdaS247S0300000_24(commentPageModule, commentNestedLayout, fragmentActivity, 19)));
            }
            final CommentOrientationViewModel commentOrientationViewModel8 = commentPageModule.j;
            if (commentOrientationViewModel8 != null) {
                if (iFoldCommonServiceDelegate.isFoldDevice() && CommentFoldScreenVideoSizeFixOpt.LIZ()) {
                    DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                    C1227850hwq c1227850hwq = new C1227850hwq(fragmentActivity);
                    InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0dWJ
                        @Override // X.InterfaceC1297170jke
                        public final void onChange(C1I11 windowSizeUpdate) {
                            Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                            ((LiveData) commentOrientationViewModel8.b.getValue()).setValue(Boolean.TRUE);
                        }
                    };
                    duxWindowAdaptManager.getClass();
                    DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
                }
                if (C2396821IlR.LIZIZ.LJIIIZ()) {
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    AvailableWindowSize availableWindowSizeLJII = DuxWindowAdaptManager.LJII(fragmentActivity);
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    floatRef.element = availableWindowSizeLJII.getWidth();
                    final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                    floatRef2.element = availableWindowSizeLJII.getHeight();
                    DuxWindowAdaptManager.LJ(new C1227850hwq(fragmentActivity), false, new InterfaceC1297170jke() { // from class: X.0dWH
                        @Override // X.InterfaceC1297170jke
                        public final void onChange(C1I11 windowSizeUpdate) {
                            Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                            if (floatRef.element == windowSizeUpdate.LIZIZ.getWidth() && floatRef2.element == windowSizeUpdate.LIZIZ.getHeight()) {
                                return;
                            }
                            floatRef.element = windowSizeUpdate.LIZIZ.getWidth();
                            floatRef2.element = windowSizeUpdate.LIZIZ.getHeight();
                            Object value = ((LiveData) commentOrientationViewModel8.c.getValue()).getValue();
                            CommentOrientationViewModel commentOrientationViewModel9 = commentOrientationViewModel8;
                            if (((Boolean) value) == null) {
                                ((LiveData) commentOrientationViewModel9.c.getValue()).setValue(Boolean.TRUE);
                            } else {
                                ((LiveData) commentOrientationViewModel9.c.getValue()).setValue(Boolean.valueOf(!r2.booleanValue()));
                            }
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        String strLJ;
        String str;
        String strLIZIZ;
        View view = (View) obj;
        CommentEmoji commentEmoji = (CommentEmoji) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        FastEmojiCommentEditManager fastEmojiCommentEditManager = (FastEmojiCommentEditManager) aLambdaS1010S0100000_24.l0;
        fastEmojiCommentEditManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleEmojiClick, emoji name =  ");
        Context context = null;
        if (commentEmoji != null) {
            strLJ = commentEmoji.LJ();
        } else {
            strLJ = null;
        }
        sb.append(strLJ);
        sb.append(", position = ");
        sb.append(iIntValue);
        ALog.d("FastEmojiPresenter", StringBuilderCache.release(sb));
        if (commentEmoji != null) {
            String strLJ2 = commentEmoji.LJ();
            if (strLJ2 == null || strLJ2.length() == 0 || (strLIZIZ = commentEmoji.LIZIZ()) == null || strLIZIZ.length() == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("emoji name is null or empty, value = ");
                sb2.append(commentEmoji.LJ());
                sb2.append(", position = ");
                sb2.append(iIntValue);
                ALog.d("FastEmojiPresenter", StringBuilderCache.release(sb2));
            }
            CommentRoot<?> commentRootLJIIJJI = fastEmojiCommentEditManager.LIZ.LJIIJJI();
            if (commentRootLJIIJJI != null) {
                str = commentRootLJIIJJI.LIZ;
            } else {
                str = null;
            }
            Iterator it = ((CopyOnWriteArrayList) fastEmojiCommentEditManager.LJIILIIL).iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((C1060940dbd) it.next()).LIZ, str)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ignore emoji name = ");
                        sb3.append(commentEmoji.LJ());
                        sb3.append(", position = ");
                        sb3.append(iIntValue);
                        ALog.d("FastEmojiPresenter", StringBuilderCache.release(sb3));
                        InterfaceC1049520dJD interfaceC1049520dJD = fastEmojiCommentEditManager.LJIIJJI;
                        if (interfaceC1049520dJD != null) {
                            context = interfaceC1049520dJD.getContext();
                        }
                        DmtToast.makeNeutralToast(context, "已经发过表情了，请稍后再试").show();
                    }
                } else if (AccountProxyService.userService().isLogin()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("handleEmojiClick(), current aid = ");
                    sb4.append(str);
                    ALog.d("FastEmojiPresenter", StringBuilderCache.release(sb4));
                    ((CopyOnWriteArrayList) fastEmojiCommentEditManager.LJIILIIL).add(new C1060940dbd(str, commentEmoji, iIntValue));
                    InterfaceC1049520dJD interfaceC1049520dJD2 = fastEmojiCommentEditManager.LJIIJJI;
                    if (interfaceC1049520dJD2 != null) {
                        String strLIZIZ2 = commentEmoji.LIZIZ();
                        Intrinsics.checkNotNull(strLIZIZ2);
                        interfaceC1049520dJD2.X9(strLIZIZ2, null, null, null);
                    }
                } else {
                    FastEmojiCommentEditManager.LJI(str, commentEmoji, iIntValue);
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    PublishMobParam publishMobParam = new PublishMobParam();
                    fastEmojiCommentEditManager.LJ(publishMobParam, false, commentEmoji.LJ(), commentEmoji.LIZIZ(), iIntValue);
                    commentServiceLLLL.LJJLJLI(publishMobParam);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        String str;
        JSONObject jSONObjectOptJSONObject;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        InterfaceC1863300yTl mobService;
        String str2;
        HashMap<String, String> priceTrackerParam;
        String str3;
        Iterator<String> itKeys;
        String strOptString;
        EventMapBuilder setAwemeDefaultMob = (EventMapBuilder) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Aweme aweme = (Aweme) obj3;
        Intrinsics.checkNotNullParameter(setAwemeDefaultMob, "$this$setAwemeDefaultMob");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FeedCollectPresenterV2 feedCollectPresenterV2 = (FeedCollectPresenterV2) aLambdaS1010S0100000_24.l0;
        feedCollectPresenterV2.getClass();
        JSONObject jSONObject = null;
        if (zBooleanValue) {
            C202371140g.LIZIZ("favorite", null);
        } else {
            C202371140g.LIZJ(C202371140g.LIZ, "favorite", 0L, null, 6);
        }
        setAwemeDefaultMob.appendParam("previous_page", feedCollectPresenterV2.g.LJJ().getPreviousPage());
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context context = feedCollectPresenterV2.getQContext().context();
        c562730LvQ.getClass();
        if (C562730LvQ.LIZ(context).getIsInMentionFeed()) {
            setAwemeDefaultMob.appendParam("account_type", C562730LvQ.LIZ(feedCollectPresenterV2.getQContext().context()).getAccountType());
        }
        setAwemeDefaultMob.appendParam("is_bubble_show", Boolean.valueOf(feedCollectPresenterV2.z));
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        VideoItemParams videoItemParams = feedCollectPresenterV2.g;
        c1067490dmC.getClass();
        C1068800doJ.LJFF(setAwemeDefaultMob, C1067490dmC.LIZIZ(videoItemParams), CollectionsKt__CollectionsKt.emptyList());
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null && C1699130uCy.LJIIL(mixInfo)) {
            String str4 = mixInfo.mixId;
            if (!TextUtils.isEmpty(str4)) {
                setAwemeDefaultMob.appendParam("playlist_id", str4);
            }
            String gameContentCollectionId = mixInfo.getGameContentCollectionId();
            if (!TextUtils.isEmpty(gameContentCollectionId)) {
                setAwemeDefaultMob.appendParam("game_content_collection_id", gameContentCollectionId);
            }
        }
        String tracker = C562730LvQ.LIZ(feedCollectPresenterV2.getQContext().context()).getTracker();
        if (tracker != null && C1027220cjF.LIZIZ().isCommerceVideo(tracker)) {
            try {
                JSONObject jSONObject2 = new JSONObject(tracker);
                Iterator<String> itKeys2 = jSONObject2.keys();
                String commerceTracker = aweme.getCommerceTracker();
                if (commerceTracker != null) {
                    jSONObject = new JSONObject(commerceTracker);
                    itKeys = jSONObject.keys();
                } else {
                    itKeys = null;
                }
                while (itKeys2.hasNext()) {
                    String next = itKeys2.next();
                    String strOptString2 = jSONObject2.optString(next);
                    if (Intrinsics.areEqual("similar_card_type", next) && !Intrinsics.areEqual("trend_card", strOptString2)) {
                        strOptString2 = aweme.getPromotion() != null ? UGCMonitor.TYPE_VIDEO : "nontaken_video";
                    }
                    setAwemeDefaultMob.appendParam(next, strOptString2);
                }
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next2 = itKeys.next();
                        if (jSONObject == null || (strOptString = jSONObject.optString(next2)) == null) {
                            strOptString = "";
                        }
                        setAwemeDefaultMob.appendParam(next2, strOptString);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.fee115", "apcom7tra7", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e.getMessage());
            }
        }
        CommerceLabelStruct ecomFriendBoughtLabel = aweme.getEcomFriendBoughtLabel();
        if (ecomFriendBoughtLabel != null) {
            str = ecomFriendBoughtLabel.labelText;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            CommerceLabelStruct ecomFriendBoughtLabel2 = aweme.getEcomFriendBoughtLabel();
            if (ecomFriendBoughtLabel2 != null) {
                str3 = ecomFriendBoughtLabel2.labelText;
            } else {
                str3 = null;
            }
            setAwemeDefaultMob.appendParam("friends_ecom_tag", str3);
            String strLJIIJJI = C1027220cjF.LIZIZ().getShareEventDataService().LJIIJJI(aweme);
            if (!TextUtils.isEmpty(strLJIIJJI)) {
                setAwemeDefaultMob.appendParam("tag_video_type", strLJIIJJI);
            }
            String strLJII = C1027220cjF.LIZIZ().getShareEventDataService().LJII(aweme);
            if (!TextUtils.isEmpty(strLJII)) {
                setAwemeDefaultMob.appendParam("shop_id", strLJII);
            }
        }
        SimplePromotion promotion = aweme.getPromotion();
        if (promotion != null && (priceTrackerParam = promotion.getPriceTrackerParam()) != null) {
            setAwemeDefaultMob.appendParam((HashMap<? extends String, ? extends String>) priceTrackerParam);
        }
        if (aweme.isAd()) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context2 = feedCollectPresenterV2.getQContext().context();
            if (zBooleanValue) {
                str2 = "collect";
            } else {
                str2 = "collect_cancel";
            }
            iFeedRawAdLogServiceLJLLI.LJJLI(context2, aweme, str2, "", null);
        }
        if (Intrinsics.areEqual(feedCollectPresenterV2.y.LIZJ, feedCollectPresenterV2.h.getAid())) {
            C23583095u c23583095u = C144W.LIZLLL;
            C144W c144w = feedCollectPresenterV2.y;
            boolean z = c144w.LIZIZ;
            double d = c144w.LIZ;
            c23583095u.getClass();
            setAwemeDefaultMob.appendParam("click_moment", C23583095u.LIZ(d, z));
        }
        if (C19512111Fk.LIZIZ.isUnwatchedCollectionVideo(aweme)) {
            setAwemeDefaultMob.appendParam("is_unwatched_collection_video", 1);
        }
        setAwemeDefaultMob.appendParam("is_video_close_friend_visible", String.valueOf(C1ISK.LIZIZ.LJIIIIZZ(feedCollectPresenterV2.h) ? 1 : 0));
        setAwemeDefaultMob.appendParam("video_visible_status", PrivacyPermissionService.LIZIZ.LIZLLL(aweme));
        if (TextUtils.equals(feedCollectPresenterV2.i, "chat") && (iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && (mobService = iIMServiceCreateIIMServicebyMonsterPlugin.getMobService()) != null) {
            ((C20640315iw) mobService).LJIJI(setAwemeDefaultMob, aweme);
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d15240", null);
        btmItemBuilder.withPageFinder(PageFinder.via(feedCollectPresenterV2.getView()));
        setAwemeDefaultMob.appendParam("btm_id", btmItemBuilder.obtainEventBtmParams());
        if (TextUtils.equals(feedCollectPresenterV2.i, "fanstong_homepage") || TextUtils.equals(feedCollectPresenterV2.i, "fanstong_homepage_favourite")) {
            setAwemeDefaultMob.appendParam("enter_play_method", feedCollectPresenterV2.g.LJJ().getEnterMethodValue());
            try {
                String str5 = aweme.extraInfo;
                if (str5 != null && (jSONObjectOptJSONObject = new JSONObject(str5).optJSONObject("extra_log_info")) != null) {
                    Iterator<String> itKeys3 = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                    while (itKeys3.hasNext()) {
                        String next3 = itKeys3.next();
                        Intrinsics.checkNotNull(next3, "null cannot be cast to non-null type kotlin.String");
                        String str6 = next3;
                        setAwemeDefaultMob.appendParam(str6, jSONObjectOptJSONObject.optString(str6));
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.col1.fee115", "aexm", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1010S0100000_24 aLambdaS1010S0100000_24, Object obj, Object obj2, Object obj3) {
        String str;
        JSONObject jSONObjectOptJSONObject;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        InterfaceC1863300yTl mobService;
        String str2;
        HashMap<String, String> priceTrackerParam;
        String str3;
        Iterator<String> itKeys;
        String strOptString;
        EventMapBuilder setMusicCardAwemeDefaultMob = (EventMapBuilder) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Aweme aweme = (Aweme) obj3;
        Intrinsics.checkNotNullParameter(setMusicCardAwemeDefaultMob, "$this$setMusicCardAwemeDefaultMob");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        MusicCardCollectPresenter musicCardCollectPresenter = (MusicCardCollectPresenter) aLambdaS1010S0100000_24.l0;
        musicCardCollectPresenter.getClass();
        JSONObject jSONObject = null;
        if (zBooleanValue) {
            C202371140g.LIZIZ("favorite", null);
        } else {
            C202371140g.LIZJ(C202371140g.LIZ, "favorite", 0L, null, 6);
        }
        setMusicCardAwemeDefaultMob.appendParam("previous_page", musicCardCollectPresenter.g.LJJ().getPreviousPage());
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context context = musicCardCollectPresenter.getQContext().context();
        c562730LvQ.getClass();
        if (C562730LvQ.LIZ(context).getIsInMentionFeed()) {
            setMusicCardAwemeDefaultMob.appendParam("account_type", C562730LvQ.LIZ(musicCardCollectPresenter.getQContext().context()).getAccountType());
        }
        setMusicCardAwemeDefaultMob.appendParam("is_bubble_show", Boolean.FALSE);
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        VideoItemParams videoItemParams = musicCardCollectPresenter.g;
        c1067490dmC.getClass();
        C1068800doJ.LJFF(setMusicCardAwemeDefaultMob, C1067490dmC.LIZIZ(videoItemParams), CollectionsKt__CollectionsKt.emptyList());
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null && C1699130uCy.LJIIL(mixInfo)) {
            String str4 = mixInfo.mixId;
            if (!TextUtils.isEmpty(str4)) {
                setMusicCardAwemeDefaultMob.appendParam("playlist_id", str4);
            }
            String gameContentCollectionId = mixInfo.getGameContentCollectionId();
            if (!TextUtils.isEmpty(gameContentCollectionId)) {
                setMusicCardAwemeDefaultMob.appendParam("game_content_collection_id", gameContentCollectionId);
            }
        }
        String tracker = C562730LvQ.LIZ(musicCardCollectPresenter.getQContext().context()).getTracker();
        if (tracker != null && C1027220cjF.LIZIZ().isCommerceVideo(tracker)) {
            try {
                JSONObject jSONObject2 = new JSONObject(tracker);
                Iterator<String> itKeys2 = jSONObject2.keys();
                String commerceTracker = aweme.getCommerceTracker();
                if (commerceTracker != null) {
                    jSONObject = new JSONObject(commerceTracker);
                    itKeys = jSONObject.keys();
                } else {
                    itKeys = null;
                }
                while (itKeys2.hasNext()) {
                    String next = itKeys2.next();
                    String strOptString2 = jSONObject2.optString(next);
                    if (Intrinsics.areEqual("similar_card_type", next) && !Intrinsics.areEqual("trend_card", strOptString2)) {
                        strOptString2 = aweme.getPromotion() != null ? UGCMonitor.TYPE_VIDEO : "nontaken_video";
                    }
                    setMusicCardAwemeDefaultMob.appendParam(next, strOptString2);
                }
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next2 = itKeys.next();
                        if (jSONObject == null || (strOptString = jSONObject.optString(next2)) == null) {
                            strOptString = "";
                        }
                        setMusicCardAwemeDefaultMob.appendParam(next2, strOptString);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.mus15", "apcom7tra7", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e.getMessage());
            }
        }
        CommerceLabelStruct ecomFriendBoughtLabel = aweme.getEcomFriendBoughtLabel();
        if (ecomFriendBoughtLabel != null) {
            str = ecomFriendBoughtLabel.labelText;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            CommerceLabelStruct ecomFriendBoughtLabel2 = aweme.getEcomFriendBoughtLabel();
            if (ecomFriendBoughtLabel2 != null) {
                str3 = ecomFriendBoughtLabel2.labelText;
            } else {
                str3 = null;
            }
            setMusicCardAwemeDefaultMob.appendParam("friends_ecom_tag", str3);
            String strLJIIJJI = C1027220cjF.LIZIZ().getShareEventDataService().LJIIJJI(aweme);
            if (!TextUtils.isEmpty(strLJIIJJI)) {
                setMusicCardAwemeDefaultMob.appendParam("tag_video_type", strLJIIJJI);
            }
            String strLJII = C1027220cjF.LIZIZ().getShareEventDataService().LJII(aweme);
            if (!TextUtils.isEmpty(strLJII)) {
                setMusicCardAwemeDefaultMob.appendParam("shop_id", strLJII);
            }
        }
        SimplePromotion promotion = aweme.getPromotion();
        if (promotion != null && (priceTrackerParam = promotion.getPriceTrackerParam()) != null) {
            setMusicCardAwemeDefaultMob.appendParam((HashMap<? extends String, ? extends String>) priceTrackerParam);
        }
        if (aweme.isAd()) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context2 = musicCardCollectPresenter.getQContext().context();
            if (zBooleanValue) {
                str2 = "collect";
            } else {
                str2 = "collect_cancel";
            }
            iFeedRawAdLogServiceLJLLI.LJJLI(context2, aweme, str2, "", null);
        }
        if (Intrinsics.areEqual(musicCardCollectPresenter.u.LIZJ, musicCardCollectPresenter.h.getAid())) {
            C23583095u c23583095u = C144W.LIZLLL;
            C144W c144w = musicCardCollectPresenter.u;
            boolean z = c144w.LIZIZ;
            double d = c144w.LIZ;
            c23583095u.getClass();
            setMusicCardAwemeDefaultMob.appendParam("click_moment", C23583095u.LIZ(d, z));
        }
        if (C19512111Fk.LIZIZ.isUnwatchedCollectionVideo(aweme)) {
            setMusicCardAwemeDefaultMob.appendParam("is_unwatched_collection_video", 1);
        }
        setMusicCardAwemeDefaultMob.appendParam("is_video_close_friend_visible", String.valueOf(C1ISK.LIZIZ.LJIIIIZZ(musicCardCollectPresenter.h) ? 1 : 0));
        setMusicCardAwemeDefaultMob.appendParam("video_visible_status", PrivacyPermissionService.LIZIZ.LIZLLL(aweme));
        if (TextUtils.equals(musicCardCollectPresenter.i, "chat") && (iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && (mobService = iIMServiceCreateIIMServicebyMonsterPlugin.getMobService()) != null) {
            ((C20640315iw) mobService).LJIJI(setMusicCardAwemeDefaultMob, aweme);
        }
        if (TextUtils.equals(musicCardCollectPresenter.i, "fanstong_homepage") || TextUtils.equals(musicCardCollectPresenter.i, "fanstong_homepage_favourite")) {
            setMusicCardAwemeDefaultMob.appendParam("enter_play_method", musicCardCollectPresenter.g.LJJ().getEnterMethodValue());
            try {
                String str5 = aweme.extraInfo;
                if (str5 != null && (jSONObjectOptJSONObject = new JSONObject(str5).optJSONObject("extra_log_info")) != null) {
                    Iterator<String> itKeys3 = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                    while (itKeys3.hasNext()) {
                        String next3 = itKeys3.next();
                        Intrinsics.checkNotNull(next3, "null cannot be cast to non-null type kotlin.String");
                        String str6 = next3;
                        setMusicCardAwemeDefaultMob.appendParam(str6, jSONObjectOptJSONObject.optString(str6));
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.col1.mus15", "aexm", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C1082870eB0.LIZ(setMusicCardAwemeDefaultMob, aweme);
        return Unit.INSTANCE;
    }
}
