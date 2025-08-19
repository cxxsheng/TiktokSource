package kotlin.jvm.internal;

import X.AnonymousClass1618;
import X.AnonymousClass1622;
import X.AnonymousClass1623;
import X.C0HZA;
import X.C1001050c32;
import X.C1015880cQx;
import X.C1028830clq;
import X.C112J;
import X.C1544500qBZ;
import X.C15TZ;
import X.C161C;
import X.C161D;
import X.C161I;
import X.C162U;
import X.C162V;
import X.C162W;
import X.C162X;
import X.C16YK;
import X.C16YZ;
import X.C16Z1;
import X.C16Z3;
import X.C16Z4;
import X.C16Z5;
import X.C16Z6;
import X.C16Z7;
import X.C19283410Pl;
import X.C20778016Ch;
import X.C20834716Yc;
import X.C20835016Yf;
import X.C20835216Yh;
import X.C20836916Yy;
import X.C20837016Yz;
import X.C20837816Zh;
import X.C856600XcF;
import X.InterfaceC20797516Ju;
import X.InterfaceC20835416Yj;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentDataManagerNew;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.CommentListUI;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ECCommonPublishExtension;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.PublishExtensionServiceImpl;
import com.ss.android.ugc.aweme.commercialize.anchor.ui.GeneralAnchorExtension;
import com.ss.android.ugc.aweme.commercialize.anchor.ui.IPublishExtensionService;
import com.ss.android.ugc.aweme.commercialize.star.StarAtlasPublishExtension;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.presenter.comment.FeedPoiCommentCardPresenter;
import com.ss.android.ugc.aweme.feed.presenter.comment.PoiCommentLynxCard;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMSearchPoiRequestData;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.message.widget.popview.PopupWindowStep;
import com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiSpu;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.poi.model.feed.ContentParams;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.ugc.ui.RateContentView;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.GamePromotePublishExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.MicroAppPublishExtension;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import com.ss.android.ugc.aweme.utils.RecordSettingPanelOption;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.virgo.strategy.base.BaseStrategyResultChangedListener;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingPanelAdapter;
import com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ALambdaS316S0300000_42 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS316S0300000_42(LiveData liveData, LiveData<Object> liveData2, Observer<Object> observer, BaseStrategyResultChangedListener baseStrategyResultChangedListener) {
        super(0);
        this.$t = baseStrategyResultChangedListener;
        this.l0 = liveData;
        this.l1 = liveData2;
        this.l2 = observer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(CommentListUI commentListUI, CommentAdapter commentAdapter, CommentViewModelV2 commentViewModelV2, int i) {
        super(0);
        this.$t = i;
        this.l2 = commentListUI;
        this.l0 = commentAdapter;
        this.l1 = commentViewModelV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(FeedPoiCommentCardPresenter feedPoiCommentCardPresenter, QModel qModel, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = feedPoiCommentCardPresenter;
        this.l0 = qModel;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(PoiViewModel poiViewModel, AnonymousClass1622 anonymousClass1622, C162X c162x, int i) {
        super(0);
        this.$t = i;
        this.l2 = poiViewModel;
        this.l1 = anonymousClass1622;
        this.l0 = c162x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(QModel qModel, AsyncQuery asyncQuery, C161I c161i, int i) {
        super(0);
        this.$t = i;
        this.l0 = qModel;
        this.l1 = asyncQuery;
        this.l2 = c161i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(PopupWindowStep popupWindowStep, C112J c112j, C856600XcF c856600XcF, int i) {
        super(0);
        this.$t = i;
        this.l2 = popupWindowStep;
        this.l0 = c112j;
        this.l1 = c856600XcF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(ContentParams contentParams, RateContentView rateContentView, PoiUgcFeedItem poiUgcFeedItem, int i) {
        super(0);
        this.$t = i;
        this.l0 = contentParams;
        this.l2 = rateContentView;
        this.l1 = poiUgcFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(AnchorTransData anchorTransData, C20835216Yh c20835216Yh, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorTransData;
        this.l2 = c20835216Yh;
        this.l1 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(AnchorTransData anchorTransData, C20836916Yy c20836916Yy, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorTransData;
        this.l2 = c20836916Yy;
        this.l1 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(AnchorTransData anchorTransData, C16Z6 c16z6, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorTransData;
        this.l2 = c16z6;
        this.l1 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(ExtensionMisc extensionMisc, StarAtlasPublishExtension starAtlasPublishExtension, CommerceModel commerceModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = extensionMisc;
        this.l2 = starAtlasPublishExtension;
        this.l1 = commerceModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(AnchorPublishExtension anchorPublishExtension, ExtensionMisc extensionMisc, AVPublishContentType aVPublishContentType, int i) {
        super(0);
        this.$t = i;
        this.l2 = anchorPublishExtension;
        this.l1 = extensionMisc;
        this.l0 = aVPublishContentType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(AnchorPublishExtension anchorPublishExtension, ExtensionMisc extensionMisc, AnchorTransData anchorTransData, int i) {
        super(0);
        this.$t = i;
        this.l2 = anchorPublishExtension;
        this.l0 = extensionMisc;
        this.l1 = anchorTransData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(GamePromotePublishExtension gamePromotePublishExtension, AnchorTransData anchorTransData, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l2 = gamePromotePublishExtension;
        this.l0 = anchorTransData;
        this.l1 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(BasePermissionDialogFragment basePermissionDialogFragment, View view, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l2 = basePermissionDialogFragment;
        this.l0 = view;
        this.l1 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS316S0300000_42(Function2 function2, Function2<? super Integer, ? super Integer, Unit> function22, CommentNodeVO commentNodeVO, C15TZ c15tz) {
        super(0);
        this.$t = c15tz;
        this.l0 = function2;
        this.l1 = function22;
        this.l2 = commentNodeVO;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        PopupWindowStep popupWindowStep = ((PopupWindowStep) aLambdaS316S0300000_42.l2).LIZIZ;
        if (popupWindowStep != null) {
            popupWindowStep.LIZ((C112J) aLambdaS316S0300000_42.l0, (C856600XcF) aLambdaS316S0300000_42.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        ((ContentParams) aLambdaS316S0300000_42.l0).setFolded(Boolean.TRUE);
        ((RateContentView) aLambdaS316S0300000_42.l2).LJJIII((PoiUgcFeedItem) aLambdaS316S0300000_42.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        ((AnchorPublishExtension) aLambdaS316S0300000_42.l2).LJIIIIZZ((ExtensionMisc) aLambdaS316S0300000_42.l1, (AVPublishContentType) aLambdaS316S0300000_42.l0, AnchorPublishExtension.AnchorClickSource.REPLACE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        ((LiveData) aLambdaS316S0300000_42.l0).observeForever((Observer) aLambdaS316S0300000_42.l1);
        ((BaseStrategyResultChangedListener) aLambdaS316S0300000_42.l2).LIZ.put((LiveData) aLambdaS316S0300000_42.l0, (Observer) aLambdaS316S0300000_42.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        Function2 function2 = (Function2) aLambdaS316S0300000_42.l0;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(((CommentNodeVO) aLambdaS316S0300000_42.l1).getCommentIndex()), 0);
        }
        ((C15TZ) aLambdaS316S0300000_42.l2).p = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        View view = ((AnchorPublishExtension) aLambdaS316S0300000_42.l2).q;
        if (view != null) {
            view.setVisibility(8);
        }
        ((ExtensionMisc) aLambdaS316S0300000_42.l0).getExtensionDataRepo().getUpdateAnchor().setValue((AnchorTransData) aLambdaS316S0300000_42.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        ((CommonItemView) aLambdaS316S0300000_42.l1).setChecked(!r1.LJIIIZ());
        ((RecordSettingPanelAdapter) aLambdaS316S0300000_42.l2).c.invoke(new Pair<>(((Pair) ((Ref.ObjectRef) aLambdaS316S0300000_42.l0).element).getFirst(), Boolean.valueOf(((CommonItemView) aLambdaS316S0300000_42.l1).LJIIIZ())));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        ((CommonItemView) aLambdaS316S0300000_42.l1).setChecked(!r1.LJIIIZ());
        ((RecordSettingPanelAdapter) aLambdaS316S0300000_42.l2).c.invoke(new Pair<>(((Pair) ((Ref.ObjectRef) aLambdaS316S0300000_42.l0).element).getFirst(), Boolean.valueOf(((CommonItemView) aLambdaS316S0300000_42.l1).LJIIIZ())));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        ((CommonItemView) aLambdaS316S0300000_42.l1).setChecked(!r1.LJIIIZ());
        ((RecordSettingPanelAdapter) aLambdaS316S0300000_42.l2).c.invoke(new Pair<>(((Pair) ((Ref.ObjectRef) aLambdaS316S0300000_42.l0).element).getFirst(), Boolean.valueOf(((CommonItemView) aLambdaS316S0300000_42.l1).LJIIIZ())));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        ((CommonItemView) aLambdaS316S0300000_42.l1).setChecked(!r1.LJIIIZ());
        ((RecordSettingPanelAdapter) aLambdaS316S0300000_42.l2).c.invoke(new Pair<>(((Pair) ((Ref.ObjectRef) aLambdaS316S0300000_42.l0).element).getFirst(), Boolean.valueOf(((CommonItemView) aLambdaS316S0300000_42.l1).LJIIIZ())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        C0HZA.LJI(((BasePermissionDialogFragment) aLambdaS316S0300000_42.l2).TAG$1, "[requestNotificationPermissionBySysAlertInternal]add origin view to cur activity");
        ViewParent parent = ((View) aLambdaS316S0300000_42.l0).getParent();
        if (parent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, (View) aLambdaS316S0300000_42.l0);
        }
        ((ViewGroup) aLambdaS316S0300000_42.l1).addView((View) aLambdaS316S0300000_42.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        ((BasePermissionDialogFragment) aLambdaS316S0300000_42.l2).setViewToAppDialogView((View) aLambdaS316S0300000_42.l0);
        ViewParent parent = ((View) aLambdaS316S0300000_42.l0).getParent();
        if (parent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, (View) aLambdaS316S0300000_42.l0);
        }
        ((ViewGroup) aLambdaS316S0300000_42.l1).addView((View) aLambdaS316S0300000_42.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        LinearLayoutManager linearLayoutManager;
        boolean z;
        CommentParams commentParams;
        CommentDataManagerNew commentDataManagerNew;
        RecyclerView recyclerView = ((CommentListUI) aLambdaS316S0300000_42.l2).j;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            CommentAdapter commentAdapter = (CommentAdapter) aLambdaS316S0300000_42.l0;
            CommentViewModelV2 commentViewModelV2 = (CommentViewModelV2) aLambdaS316S0300000_42.l1;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (commentAdapter.getItemCount() > 3 && (commentAdapter.getItemCount() - 1) - iFindLastVisibleItemPosition <= 3) {
                z = true;
            } else {
                z = false;
            }
            CommentParams commentParams2 = commentViewModelV2.u;
            if (commentParams2 == null || !commentParams2.enableTagRevision() ? z : !(!z || (commentParams = commentViewModelV2.u) == null || !commentParams.enableTagRevision() || (commentDataManagerNew = commentViewModelV2.s) == null || !commentDataManagerNew.LJI())) {
                commentAdapter.showLoadMoreLoading();
                commentViewModelV2.LJIILJJIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        ((ContentParams) aLambdaS316S0300000_42.l0).setFolded(Boolean.FALSE);
        ((RateContentView) aLambdaS316S0300000_42.l2).LJJIII((PoiUgcFeedItem) aLambdaS316S0300000_42.l1);
        C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(new ALambdaS926S0100000_42((RateContentView) aLambdaS316S0300000_42.l2, 438));
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(((RateContentView) aLambdaS316S0300000_42.l2).r);
        mutableMap.put("comment_pic_status", "rate");
        c1015880cQxLIZIZ.LIZJ("click_poi_comment_more_content", mutableMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        GameAnchorUtils gameAnchorUtils = GameAnchorUtils.LIZ;
        Integer source = ((AnchorTransData) aLambdaS316S0300000_42.l0).getSource();
        gameAnchorUtils.getClass();
        Integer numValueOf = null;
        C16Z7 c16z7 = null;
        if (!GameAnchorUtils.LJ(source)) {
            C19283410Pl c19283410Pl = C19283410Pl.LIZ;
            C16Z7 c16z72 = ((C20836916Yy) aLambdaS316S0300000_42.l2).b;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z72;
            }
            Context context = c16z7.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c19283410Pl.getClass();
            C19283410Pl.LIZ(context);
        } else {
            ((C20836916Yy) aLambdaS316S0300000_42.l2).LIZ((ExtensionMisc) aLambdaS316S0300000_42.l1);
            C20836916Yy c20836916Yy = (C20836916Yy) aLambdaS316S0300000_42.l2;
            AnchorPublishStruct anchorPublishStruct = c20836916Yy.c;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            }
            c20836916Yy.mobDelete(numValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        AnonymousClass1623 anonymousClass1623 = new AnonymousClass1623();
        AnonymousClass1622 anonymousClass1622 = (AnonymousClass1622) aLambdaS316S0300000_42.l1;
        C162X c162x = (C162X) aLambdaS316S0300000_42.l0;
        String str = anonymousClass1622.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str, "getKeywords(...)");
        anonymousClass1623.LIZJ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(anonymousClass1622.LIZ);
        sb.append(',');
        sb.append(anonymousClass1622.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        anonymousClass1623.LIZLLL = strRelease;
        if (c162x != null && c162x.LIZ()) {
            String strValueOf = String.valueOf(c162x.LIZIZ);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            anonymousClass1623.LIZIZ = strValueOf;
            String strValueOf2 = String.valueOf(c162x.LIZ);
            Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
            anonymousClass1623.LIZ = strValueOf2;
        }
        PoiViewModel poiViewModel = (PoiViewModel) aLambdaS316S0300000_42.l2;
        C162U c162u = poiViewModel.q;
        if (c162u != null) {
            c162u.LIZ(anonymousClass1623, (InterfaceC20797516Ju) poiViewModel.r.getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        GameAnchorUtils gameAnchorUtils = GameAnchorUtils.LIZ;
        Integer source = ((AnchorTransData) aLambdaS316S0300000_42.l0).getSource();
        gameAnchorUtils.getClass();
        Integer numValueOf = null;
        C16Z7 c16z7 = null;
        if (!GameAnchorUtils.LJ(source)) {
            C19283410Pl c19283410Pl = C19283410Pl.LIZ;
            C16Z7 c16z72 = ((C16Z4) aLambdaS316S0300000_42.l2).a;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z72;
            }
            Context context = c16z7.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c19283410Pl.getClass();
            C19283410Pl.LIZ(context);
        } else {
            C16Z4 c16z4 = (C16Z4) aLambdaS316S0300000_42.l2;
            ExtensionMisc extensionMisc = (ExtensionMisc) aLambdaS316S0300000_42.l1;
            c16z4.getClass();
            C20837016Yz.LIZ(extensionMisc);
            C16Z7 c16z73 = c16z4.a;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z73 = null;
            }
            c16z73.LJI();
            c16z4.LIZ(true);
            MutableLiveData<Boolean> locationState = extensionMisc.getExtensionDataRepo().getLocationState();
            Boolean bool = Boolean.TRUE;
            locationState.setValue(bool);
            extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
            extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
            extensionMisc.getExtensionDataRepo().getUpdateAnchor().setValue(null);
            C16Z4 c16z42 = (C16Z4) aLambdaS316S0300000_42.l2;
            AnchorPublishStruct anchorPublishStruct = c16z42.b;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            }
            c16z42.mobDelete(numValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        GameAnchorUtils gameAnchorUtils = GameAnchorUtils.LIZ;
        Integer source = ((AnchorTransData) aLambdaS316S0300000_42.l0).getSource();
        gameAnchorUtils.getClass();
        Integer numValueOf = null;
        C16Z7 c16z7 = null;
        if (!GameAnchorUtils.LJ(source)) {
            C19283410Pl c19283410Pl = C19283410Pl.LIZ;
            C16Z7 c16z72 = ((C16Z5) aLambdaS316S0300000_42.l2).a;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z72;
            }
            Context context = c16z7.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c19283410Pl.getClass();
            C19283410Pl.LIZ(context);
        } else {
            C16Z5 c16z5 = (C16Z5) aLambdaS316S0300000_42.l2;
            ExtensionMisc extensionMisc = (ExtensionMisc) aLambdaS316S0300000_42.l1;
            c16z5.getClass();
            C20837016Yz.LIZ(extensionMisc);
            C16Z7 c16z73 = c16z5.a;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z73 = null;
            }
            c16z73.LJI();
            c16z5.LIZ(true);
            MutableLiveData<Boolean> locationState = extensionMisc.getExtensionDataRepo().getLocationState();
            Boolean bool = Boolean.TRUE;
            locationState.setValue(bool);
            extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
            extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
            extensionMisc.getExtensionDataRepo().getUpdateAnchor().setValue(null);
            C16Z5 c16z52 = (C16Z5) aLambdaS316S0300000_42.l2;
            AnchorPublishStruct anchorPublishStruct = c16z52.b;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            }
            c16z52.mobDelete(numValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        if (!C1028830clq.LIZLLL(((AnchorTransData) aLambdaS316S0300000_42.l0).getSource())) {
            Context context = UGFileUtilsKt.getContext();
            Intrinsics.checkNotNullParameter(context, "context");
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f11179d).show();
        } else {
            C20835216Yh c20835216Yh = (C20835216Yh) aLambdaS316S0300000_42.l2;
            ExtensionMisc extensionMisc = (ExtensionMisc) aLambdaS316S0300000_42.l1;
            c20835216Yh.getClass();
            IPublishExtensionService iPublishExtensionServiceLJFF = PublishExtensionServiceImpl.LJFF();
            if (iPublishExtensionServiceLJFF != null) {
                iPublishExtensionServiceLJFF.LJ(extensionMisc);
            }
            InterfaceC20835416Yj interfaceC20835416Yj = c20835216Yh.a;
            if (interfaceC20835416Yj != null) {
                ((C16Z7) interfaceC20835416Yj).LJI();
            }
            c20835216Yh.LIZ(true);
            MutableLiveData<Boolean> locationState = extensionMisc.getExtensionDataRepo().getLocationState();
            Boolean bool = Boolean.TRUE;
            locationState.setValue(bool);
            extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
            extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
            AnchorUpdater updateAnchor = extensionMisc.getExtensionDataRepo().getUpdateAnchor();
            Integer numValueOf = null;
            updateAnchor.setValue(null);
            C20835216Yh c20835216Yh2 = (C20835216Yh) aLambdaS316S0300000_42.l2;
            AnchorPublishStruct anchorPublishStruct = c20835216Yh2.c;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            }
            c20835216Yh2.mobDelete(numValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        GameAnchorUtils gameAnchorUtils = GameAnchorUtils.LIZ;
        Integer source = ((AnchorTransData) aLambdaS316S0300000_42.l0).getSource();
        gameAnchorUtils.getClass();
        Integer numValueOf = null;
        C16Z7 c16z7 = null;
        if (!GameAnchorUtils.LJ(source)) {
            C19283410Pl c19283410Pl = C19283410Pl.LIZ;
            C16Z7 c16z72 = ((C16Z6) aLambdaS316S0300000_42.l2).a;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediumPublishSettingItem");
            } else {
                c16z7 = c16z72;
            }
            Context context = c16z7.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c19283410Pl.getClass();
            C19283410Pl.LIZ(context);
        } else {
            C16Z6 c16z6 = (C16Z6) aLambdaS316S0300000_42.l2;
            ExtensionMisc extensionMisc = (ExtensionMisc) aLambdaS316S0300000_42.l1;
            c16z6.getClass();
            C20837016Yz.LIZ(extensionMisc);
            C16Z7 c16z73 = c16z6.a;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediumPublishSettingItem");
                c16z73 = null;
            }
            c16z73.LJI();
            c16z6.LIZ(true);
            MutableLiveData<Boolean> locationState = extensionMisc.getExtensionDataRepo().getLocationState();
            Boolean bool = Boolean.TRUE;
            locationState.setValue(bool);
            extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
            extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
            extensionMisc.getExtensionDataRepo().getUpdateAnchor().setValue(null);
            C16Z6 c16z62 = (C16Z6) aLambdaS316S0300000_42.l2;
            AnchorPublishStruct anchorPublishStruct = c16z62.b;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            }
            c16z62.mobDelete(numValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        Integer numValueOf;
        GameAnchorUtils gameAnchorUtils = GameAnchorUtils.LIZ;
        Integer source = ((AnchorTransData) aLambdaS316S0300000_42.l0).getSource();
        gameAnchorUtils.getClass();
        C16Z7 c16z7 = null;
        if (!GameAnchorUtils.LJ(source)) {
            C19283410Pl c19283410Pl = C19283410Pl.LIZ;
            C16Z7 c16z72 = ((C16Z3) aLambdaS316S0300000_42.l2).a;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z72;
            }
            Context context = c16z7.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c19283410Pl.getClass();
            C19283410Pl.LIZ(context);
        } else {
            C16Z3 c16z3 = (C16Z3) aLambdaS316S0300000_42.l2;
            ExtensionMisc extensionMisc = (ExtensionMisc) aLambdaS316S0300000_42.l1;
            c16z3.getClass();
            C20837016Yz.LIZ(extensionMisc);
            C16Z7 c16z73 = c16z3.a;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z73 = null;
            }
            c16z73.LJI();
            c16z3.LIZ(true);
            C16Z3 c16z32 = (C16Z3) aLambdaS316S0300000_42.l2;
            AnchorPublishStruct anchorPublishStruct = c16z32.b;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            } else {
                numValueOf = null;
            }
            c16z32.mobDelete(numValueOf);
            MutableLiveData<Boolean> locationState = ((ExtensionMisc) aLambdaS316S0300000_42.l1).getExtensionDataRepo().getLocationState();
            Boolean bool = Boolean.TRUE;
            locationState.setValue(bool);
            ((ExtensionMisc) aLambdaS316S0300000_42.l1).getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
            ((ExtensionMisc) aLambdaS316S0300000_42.l1).getExtensionDataRepo().getLinkState().setValue(bool);
            ((ExtensionMisc) aLambdaS316S0300000_42.l1).getExtensionDataRepo().getUpdateAnchor().setValue(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        Integer numValueOf = null;
        C20835016Yf c20835016Yf = null;
        if (!C1028830clq.LIZLLL(((AnchorTransData) aLambdaS316S0300000_42.l0).getSource())) {
            C20835016Yf c20835016Yf2 = ((ECCommonPublishExtension) aLambdaS316S0300000_42.l2).a;
            if (c20835016Yf2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            } else {
                c20835016Yf = c20835016Yf2;
            }
            Context context = c20835016Yf.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f11179d).show();
        } else {
            ECCommonPublishExtension eCCommonPublishExtension = (ECCommonPublishExtension) aLambdaS316S0300000_42.l2;
            ExtensionMisc extensionMisc = (ExtensionMisc) aLambdaS316S0300000_42.l1;
            eCCommonPublishExtension.LIZJ(extensionMisc);
            MutableLiveData<Boolean> locationState = extensionMisc.getExtensionDataRepo().getLocationState();
            Boolean bool = Boolean.TRUE;
            locationState.setValue(bool);
            extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
            extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
            extensionMisc.getExtensionDataRepo().getUpdateAnchor().setValue(null);
            ECCommonPublishExtension eCCommonPublishExtension2 = (ECCommonPublishExtension) aLambdaS316S0300000_42.l2;
            AnchorPublishStruct anchorPublishStruct = eCCommonPublishExtension2.e;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            }
            eCCommonPublishExtension2.mobDelete(numValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        IMSearchPoiRequestData iMSearchPoiRequestData = new IMSearchPoiRequestData();
        AnonymousClass1622 anonymousClass1622 = (AnonymousClass1622) aLambdaS316S0300000_42.l1;
        PoiViewModel poiViewModel = (PoiViewModel) aLambdaS316S0300000_42.l2;
        C162X c162x = (C162X) aLambdaS316S0300000_42.l0;
        iMSearchPoiRequestData.setKeyword(anonymousClass1622.LIZJ);
        if (Intrinsics.areEqual(poiViewModel.j, Boolean.FALSE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(anonymousClass1622.LIZ);
            sb.append(',');
            sb.append(anonymousClass1622.LIZIZ);
            iMSearchPoiRequestData.setCandidateLoc(StringBuilderCache.release(sb));
        }
        if (c162x != null && c162x.LIZ()) {
            iMSearchPoiRequestData.setLongitude(String.valueOf(c162x.LIZIZ));
            iMSearchPoiRequestData.setLatitude(String.valueOf(c162x.LIZ));
        }
        PoiViewModel poiViewModel2 = (PoiViewModel) aLambdaS316S0300000_42.l2;
        C162V c162v = poiViewModel2.s;
        if (c162v != null) {
            C162W callback = (C162W) poiViewModel2.f10655t.getValue();
            Intrinsics.checkNotNullParameter(callback, "callback");
            c162v.c = callback;
            C20778016Ch c20778016Ch = c162v.a;
            if (c20778016Ch != null) {
                c20778016Ch.sendRequest(1, iMSearchPoiRequestData);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$13(kotlin.jvm.internal.ALambdaS316S0300000_42 r10) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS316S0300000_42.invoke$13(kotlin.jvm.internal.ALambdaS316S0300000_42):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        boolean z;
        String uid;
        Integer numValueOf;
        Anchor anchor = ((GamePromotePublishExtension) aLambdaS316S0300000_42.l2).e;
        boolean z2 = false;
        if (anchor != null && anchor.getType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C16Z7 c16z7 = ((GamePromotePublishExtension) aLambdaS316S0300000_42.l2).a;
            if (c16z7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z7 = null;
            }
            Context context = c16z7.getContext();
            C16Z7 c16z72 = ((GamePromotePublishExtension) aLambdaS316S0300000_42.l2).a;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z72 = null;
            }
            DuxToast.showToast(context, c16z72.getContext().getString(R.string.__res_0x7f116392), (Drawable) null);
        } else {
            GamePromotePublishExtension gamePromotePublishExtension = (GamePromotePublishExtension) aLambdaS316S0300000_42.l2;
            AnchorTransData anchorTransData = (AnchorTransData) aLambdaS316S0300000_42.l0;
            gamePromotePublishExtension.getClass();
            Pair[] pairArr = new Pair[5];
            User curUser = AccountProxyService.userService().getCurUser();
            String str = "";
            if (curUser == null || (uid = curUser.getUid()) == null) {
                uid = "";
            }
            pairArr[0] = TuplesKt.to("author_id", uid);
            String shootWay = gamePromotePublishExtension.getExtensionMisc().getMobParam().getShootWay();
            if (shootWay == null) {
                shootWay = "";
            }
            pairArr[1] = TuplesKt.to("shoot_way", shootWay);
            String creationId = gamePromotePublishExtension.getExtensionMisc().getMobParam().getCreationId();
            if (creationId != null) {
                str = creationId;
            }
            pairArr[2] = TuplesKt.to("creation_id", str);
            pairArr[3] = TuplesKt.to("label_id", C20837016Yz.LIZIZ(gamePromotePublishExtension.getExtensionMisc()));
            pairArr[4] = TuplesKt.to("business_type", String.valueOf(anchorTransData.getBusinessType()));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            mapMutableMapOf.putAll(C16Z1.LIZ(anchorTransData.getAnchorContent()));
            String creationId2 = gamePromotePublishExtension.getExtensionMisc().getMobParam().getCreationId();
            if (gamePromotePublishExtension.d == AVPublishContentType.EditAweme) {
                z2 = true;
            }
            C16Z1.LJIIIZ("label_delete", creationId2, mapMutableMapOf, z2, true);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_label", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.shortvideo.ui.GamePromotePublishExtension", "com.ss.android.ugc.aweme.shortvideo.ui.GamePromotePublishExtension", "deleteLabelMob", "(Lcom/ss/android/ugc/aweme/services/publish/AnchorTransData;)V", "0");
            AnchorPublishStruct anchorPublishStruct = gamePromotePublishExtension.c;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            } else {
                numValueOf = null;
            }
            gamePromotePublishExtension.mobDelete(numValueOf);
            String strLIZIZ = FunctoolsKt.LIZIZ(gamePromotePublishExtension);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteAnchor: ");
            sb.append(anchorTransData.getBusinessType());
            ALog.i(strLIZIZ, StringBuilderCache.release(sb));
            GamePromotePublishExtension gamePromotePublishExtension2 = (GamePromotePublishExtension) aLambdaS316S0300000_42.l2;
            ExtensionMisc extensionMisc = (ExtensionMisc) aLambdaS316S0300000_42.l1;
            gamePromotePublishExtension2.LIZIZ(null);
            C20837016Yz.LIZ(extensionMisc);
            C16Z7 c16z73 = gamePromotePublishExtension2.a;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z73 = null;
            }
            c16z73.LJI();
            gamePromotePublishExtension2.LIZJ(true);
            MutableLiveData<Boolean> locationState = extensionMisc.getExtensionDataRepo().getLocationState();
            Boolean bool = Boolean.TRUE;
            locationState.setValue(bool);
            extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
            extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
            extensionMisc.getExtensionDataRepo().getUpdateAnchor().setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS316S0300000_42 r13) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS316S0300000_42.invoke$21(kotlin.jvm.internal.ALambdaS316S0300000_42):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        String uid;
        Integer numValueOf;
        CommerceModel commerceModel;
        Anchor anchor;
        boolean z;
        C16Z7 c16z7 = null;
        if (!C20837816Zh.LIZ(((AnchorTransData) aLambdaS316S0300000_42.l0).getSource()) && !Intrinsics.areEqual(((AnchorTransData) aLambdaS316S0300000_42.l0).getCanModifyAnchor(), Boolean.TRUE)) {
            C16Z7 c16z72 = ((GeneralAnchorExtension) aLambdaS316S0300000_42.l2).a;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z72;
            }
            DmtToast.makeNeutralToast(c16z7.getContext(), R.string.__res_0x7f112314).show();
        } else {
            int businessType = ((AnchorTransData) aLambdaS316S0300000_42.l0).getBusinessType();
            AnchorBusinessType anchorBusinessType = AnchorBusinessType.GAME_PROMOTE_ANCHOR;
            if (businessType == anchorBusinessType.getTYPE() && C16Z1.LIZIZ(((AnchorTransData) aLambdaS316S0300000_42.l0).getSource())) {
                C16Z7 c16z73 = ((GeneralAnchorExtension) aLambdaS316S0300000_42.l2).a;
                if (c16z73 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                } else {
                    c16z7 = c16z73;
                }
                DmtToast.makeNeutralToast(c16z7.getContext(), R.string.__res_0x7f113457).show();
            } else {
                GeneralAnchorExtension generalAnchorExtension = (GeneralAnchorExtension) aLambdaS316S0300000_42.l2;
                AnchorTransData anchorTransData = (AnchorTransData) aLambdaS316S0300000_42.l0;
                generalAnchorExtension.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                User curUser = AccountProxyService.userService().getCurUser();
                String str = "";
                if (curUser == null || (uid = curUser.getUid()) == null) {
                    uid = "";
                }
                linkedHashMap.put("author_id", uid);
                String shootWay = generalAnchorExtension.getExtensionMisc().getMobParam().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                linkedHashMap.put("shoot_way", shootWay);
                String creationId = generalAnchorExtension.getExtensionMisc().getMobParam().getCreationId();
                if (creationId != null) {
                    str = creationId;
                }
                linkedHashMap.put("creation_id", str);
                linkedHashMap.put("label_id", C20837016Yz.LIZIZ(generalAnchorExtension.getExtensionMisc()));
                linkedHashMap.put("business_type", String.valueOf(anchorTransData.getBusinessType()));
                if (anchorTransData.getBusinessType() == anchorBusinessType.getTYPE()) {
                    linkedHashMap.putAll(C16Z1.LIZ(anchorTransData.getAnchorContent()));
                    String creationId2 = generalAnchorExtension.getExtensionMisc().getMobParam().getCreationId();
                    if (generalAnchorExtension.j == AVPublishContentType.EditAweme) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C16Z1.LJIIIZ("label_delete", creationId2, linkedHashMap, z, true);
                }
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    iAppLogDepend.onEventV3Map("delete_label", MapsKt__MapsKt.toMap(linkedHashMap));
                }
                AnchorPublishStruct anchorPublishStruct = generalAnchorExtension.c;
                if (anchorPublishStruct != null) {
                    numValueOf = Integer.valueOf(anchorPublishStruct.getType());
                } else {
                    numValueOf = null;
                }
                generalAnchorExtension.mobDelete(numValueOf);
                String strLIZIZ = FunctoolsKt.LIZIZ(generalAnchorExtension);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("deleteAnchor: ");
                sb.append(anchorTransData.getBusinessType());
                AdALogHelper.LIZIZ(strLIZIZ, StringBuilderCache.release(sb));
                GeneralAnchorExtension generalAnchorExtension2 = (GeneralAnchorExtension) aLambdaS316S0300000_42.l2;
                ExtensionMisc extensionMisc = (ExtensionMisc) aLambdaS316S0300000_42.l1;
                generalAnchorExtension2.getClass();
                C16YZ publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer();
                if (publishExtensionDataContainer != null && (commerceModel = publishExtensionDataContainer.getCommerceModel()) != null && (anchor = commerceModel.getAnchor()) != null && anchor.getType() == anchorBusinessType.getTYPE()) {
                    generalAnchorExtension2.LJ(null);
                }
                C20837016Yz.LIZ(extensionMisc);
                C16Z7 c16z74 = generalAnchorExtension2.a;
                if (c16z74 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c16z74 = null;
                }
                c16z74.LJI();
                generalAnchorExtension2.LJFF(true);
                MutableLiveData<Boolean> locationState = extensionMisc.getExtensionDataRepo().getLocationState();
                Boolean bool = Boolean.TRUE;
                locationState.setValue(bool);
                extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
                extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
                extensionMisc.getExtensionDataRepo().getUpdateAnchor().setValue(null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS316S0300000_42 aLambdaS316S0300000_42) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        PoiBizStruct poiBizStruct;
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct;
        FrameLayout frameLayout;
        String str;
        PoiBizStruct poiBizStruct2;
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct2;
        List<PoiTagRateGradeStruct> rateGrade;
        QModel qModel = (QModel) aLambdaS316S0300000_42.l0;
        Integer numValueOf = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (poiBizStruct = aweme.getPoiBizStruct()) != null && (poiAwemeTagRateCardStruct = poiBizStruct.getPoiAwemeTagRateCardStruct()) != null && (frameLayout = (FrameLayout) ((AsyncQuery) aLambdaS316S0300000_42.l1).LJIIJ(R.id.t0o).LJJIJL()) != null) {
            ((C161I) aLambdaS316S0300000_42.l2).LIZJ = frameLayout;
            frameLayout.setBackground(null);
            ((C161I) aLambdaS316S0300000_42.l2).LIZIZ = (PoiCommentLynxCard) ((AsyncQuery) aLambdaS316S0300000_42.l1).LJIIJ(R.id.t0q).LJJIJL();
            PoiCommentLynxCard poiCommentLynxCard = ((C161I) aLambdaS316S0300000_42.l2).LIZIZ;
            boolean z = false;
            if (poiCommentLynxCard != null) {
                poiCommentLynxCard.setVisibility(0);
            }
            final C161I c161i = (C161I) aLambdaS316S0300000_42.l2;
            PoiCommentLynxCard poiCommentLynxCard2 = c161i.LIZIZ;
            if (poiCommentLynxCard2 != null) {
                poiCommentLynxCard2.setCardListener(new C161D() { // from class: X.0tSp
                    @Override // X.C161D
                    public final void onCloseClick() {
                        c161i.LJFF.invoke();
                    }

                    @Override // X.C161D
                    public final void LIZIZ() {
                        C13KT c13ktLIZ = c161i.LIZ();
                        c13ktLIZ.getClass();
                        c13ktLIZ.LIZIZ("card_load", new LinkedHashMap());
                    }

                    @Override // X.C161D
                    public final void LIZJ() {
                        String aid;
                        C161I c161i2 = c161i;
                        c161i2.LJIIIIZZ = true;
                        FragmentActivity activity = c161i2.LIZ.LIZ().feedItemFragment.getActivity();
                        if (activity == null) {
                            return;
                        }
                        VideoItemParams videoItemParamsLIZ = c161i.LIZ.LIZ();
                        C1670270tSQ c1670270tSQ = (C1670270tSQ) ViewModelProviders.of(activity).get(C1670270tSQ.class);
                        Aweme awemeLJ = c161i.LIZ.LJ();
                        c1670270tSQ.dl1(awemeLJ, Boolean.TRUE, null);
                        String str2 = "";
                        if (awemeLJ != null) {
                            Map<String, C1654470t2w> map = c1670270tSQ.d;
                            String aid2 = awemeLJ.getAid();
                            if (aid2 == null) {
                                aid2 = "";
                            }
                            C1654470t2w c1654470t2w = (C1654470t2w) ((LinkedHashMap) map).get(aid2);
                            if (c1654470t2w != null && c1654470t2w.LIZIZ) {
                                QContext qContextLIZLLL = c161i.LIZ.LIZLLL();
                                C1025120cfr feedItemFragment = videoItemParamsLIZ.feedItemFragment;
                                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                                QLiveData<String> qLiveData = ((FeedItemFragmentVM) qContextLIZLLL.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).C2;
                                Aweme awemeLJ2 = c161i.LIZ.LJ();
                                if (awemeLJ2 != null && (aid = awemeLJ2.getAid()) != null) {
                                    str2 = aid;
                                }
                                qLiveData.setValue(str2);
                            }
                        }
                    }

                    @Override // X.C161D
                    public void onEventReceived(String event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        C13KT c13ktLIZ = c161i.LIZ();
                        c13ktLIZ.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("card_event", event);
                        c13ktLIZ.LIZIZ("card_event_received", linkedHashMap);
                    }

                    @Override // X.C161D
                    public final void LIZ(Uri uri, int i, String str2) {
                        C161I c161i2 = c161i;
                        boolean z2 = true;
                        if (i != 1) {
                            z2 = false;
                        }
                        c161i2.LJII = z2;
                        C13KT c13ktLIZ = c161i2.LIZ();
                        c13ktLIZ.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("success", String.valueOf(i));
                        if (str2 != null) {
                            linkedHashMap.put("msg", str2);
                        }
                        if (uri != null) {
                            String string = uri.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            linkedHashMap.put("uri", string);
                        }
                        c13ktLIZ.LIZIZ("card_load_result", linkedHashMap);
                    }
                });
            }
            C161I c161i2 = (C161I) aLambdaS316S0300000_42.l2;
            PoiCommentLynxCard poiCommentLynxCard3 = c161i2.LIZIZ;
            if (poiCommentLynxCard3 != null) {
                VideoItemParams videoItemParamsLIZ = c161i2.LIZ.LIZ();
                Aweme awemeLJ = c161i2.LIZ.LJ();
                if (Intrinsics.areEqual(videoItemParamsLIZ.getEventType(), "personal_homepage")) {
                    str = "personal_homepage_bar";
                } else {
                    str = "homepage_familiar_bar";
                }
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("enter_from", videoItemParamsLIZ.getEventType());
                pairArr[1] = TuplesKt.to("entrance_name", str);
                pairArr[2] = TuplesKt.to("source_type", 1);
                pairArr[3] = TuplesKt.to("creation_id", c161i2.LIZ.LIZIZ());
                if (awemeLJ != null && (poiBizStruct2 = awemeLJ.getPoiBizStruct()) != null && (poiAwemeTagRateCardStruct2 = poiBizStruct2.getPoiAwemeTagRateCardStruct()) != null && (rateGrade = poiAwemeTagRateCardStruct2.getRateGrade()) != null) {
                    numValueOf = Integer.valueOf(rateGrade.size());
                }
                pairArr[4] = TuplesKt.to("attitude_grades_cnt", numValueOf);
                poiCommentLynxCard3.LJJ(new C161C(poiAwemeTagRateCardStruct, MapsKt__MapsKt.mutableMapOf(pairArr), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("poi_comment_image_list", AnonymousClass1618.LIZ(((C161I) aLambdaS316S0300000_42.l2).LIZ.LJ())), TuplesKt.to("key.open.poi.comment.page.time", Long.valueOf(System.currentTimeMillis())))));
            }
            if (poiAwemeTagRateCardStruct.getClientConfig() != null) {
                if (UIUtils.getScreenWidth(frameLayout.getContext()) < DimensUtilKt.getDp(Float.valueOf(365.0f))) {
                    z = true;
                }
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                if (z) {
                    ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                    if (layoutParams2 != null) {
                        Context context = frameLayout.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        layoutParams2.width = (int) UIUtils.dip2Px(context, r6.getSmallContainerWidth());
                    }
                    ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
                    if (layoutParams3 != null) {
                        Context context2 = frameLayout.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        layoutParams3.height = (int) UIUtils.dip2Px(context2, r6.getSmallContainerHeight());
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams4 = frameLayout.getLayoutParams();
                    if (layoutParams4 != null) {
                        Context context3 = frameLayout.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        layoutParams4.width = (int) UIUtils.dip2Px(context3, r6.getContainerWidth());
                    }
                    ViewGroup.LayoutParams layoutParams5 = frameLayout.getLayoutParams();
                    if (layoutParams5 != null) {
                        Context context4 = frameLayout.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        layoutParams5.height = (int) UIUtils.dip2Px(context4, r6.getContainerHeight());
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS316S0300000_42 aLambdaS316S0300000_42) throws JSONException {
        long starAtlasOrderId;
        String extra;
        C16YK c16yk;
        if (Intrinsics.areEqual(((ExtensionMisc) aLambdaS316S0300000_42.l0).getExtensionDataRepo().getInterceptCheckStarAtlasOrder().getValue(), Boolean.TRUE)) {
            C20834716Yc.LIZ = false;
        } else {
            C16YK c16yk2 = ((StarAtlasPublishExtension) aLambdaS316S0300000_42.l2).a;
            if (c16yk2 != null && c16yk2.q) {
                c16yk2.setAlpha(1.0f);
            }
            C16YK c16yk3 = ((StarAtlasPublishExtension) aLambdaS316S0300000_42.l2).a;
            if (c16yk3 != null) {
                starAtlasOrderId = c16yk3.getStarAtlasOrderId();
            } else {
                starAtlasOrderId = 0;
            }
            if (starAtlasOrderId <= 0 && c16yk3 != null) {
                c16yk3.setHasStarAtlasOrder(false);
                c16yk3.setStarAtlasOrderId(0L);
                c16yk3.w = "";
                c16yk3.getExtensionDataRepo().getWithStarAtlasOrderPoi().setValue(Boolean.FALSE);
            }
            String outerStarAtlas = ((CommerceModel) aLambdaS316S0300000_42.l1).getOuterStarAtlas();
            if (outerStarAtlas != null && outerStarAtlas.length() != 0) {
                String strOptString = new JSONObject(((CommerceModel) aLambdaS316S0300000_42.l1).getOuterStarAtlas()).optString("mission_id");
                if (strOptString != null && strOptString.length() != 0) {
                    Mission mission = ((CommerceModel) aLambdaS316S0300000_42.l1).getMission();
                    if (mission != null) {
                        mission.setName(new JSONObject(((CommerceModel) aLambdaS316S0300000_42.l1).getOuterStarAtlas()).optString("mission_name"));
                    }
                    Mission mission2 = ((CommerceModel) aLambdaS316S0300000_42.l1).getMission();
                    if (mission2 != null) {
                        mission2.setId(new JSONObject(((CommerceModel) aLambdaS316S0300000_42.l1).getOuterStarAtlas()).optString("mission_id"));
                    }
                    Mission mission3 = ((CommerceModel) aLambdaS316S0300000_42.l1).getMission();
                    if (mission3 != null) {
                        mission3.setType(new JSONObject(((CommerceModel) aLambdaS316S0300000_42.l1).getOuterStarAtlas()).optString("mission_type"));
                    }
                    Mission mission4 = ((CommerceModel) aLambdaS316S0300000_42.l1).getMission();
                    if (mission4 != null) {
                        mission4.setAssign(new JSONObject(((CommerceModel) aLambdaS316S0300000_42.l1).getOuterStarAtlas()).optBoolean("is_assign_mission", true));
                    }
                    ((StarAtlasPublishExtension) aLambdaS316S0300000_42.l2).LJ((CommerceModel) aLambdaS316S0300000_42.l1);
                } else {
                    C16YK c16yk4 = ((StarAtlasPublishExtension) aLambdaS316S0300000_42.l2).a;
                    if (c16yk4 != null && c16yk4.getStarAtlasOrderId() > 0) {
                        ((StarAtlasPublishExtension) aLambdaS316S0300000_42.l2).LJ((CommerceModel) aLambdaS316S0300000_42.l1);
                    } else {
                        Mission mission5 = ((CommerceModel) aLambdaS316S0300000_42.l1).getMission();
                        if (mission5 != null) {
                            mission5.setName("");
                        }
                        Mission mission6 = ((CommerceModel) aLambdaS316S0300000_42.l1).getMission();
                        if (mission6 != null) {
                            mission6.setId("");
                        }
                        Mission mission7 = ((CommerceModel) aLambdaS316S0300000_42.l1).getMission();
                        if (mission7 != null) {
                            mission7.setType("");
                        }
                        Mission mission8 = ((CommerceModel) aLambdaS316S0300000_42.l1).getMission();
                        if (mission8 != null) {
                            mission8.setAssign(true);
                        }
                    }
                }
            }
            C16YK c16yk5 = ((StarAtlasPublishExtension) aLambdaS316S0300000_42.l2).a;
            if (c16yk5 != null) {
                c16yk5.setStarAtlasOrderId(((CommerceModel) aLambdaS316S0300000_42.l1).getStarAtlasOrderId());
            }
            C16YK c16yk6 = ((StarAtlasPublishExtension) aLambdaS316S0300000_42.l2).a;
            if (c16yk6 != null && c16yk6.getStarAtlasOrderId() > 0) {
                C20837016Yz.LJFF("on_create_set_star_atlas_id");
            } else {
                C20837016Yz.LJFF("on_create_star_atlas_id_is_null");
            }
            String outerStarAtlas2 = ((CommerceModel) aLambdaS316S0300000_42.l1).getOuterStarAtlas();
            if (outerStarAtlas2 != null && outerStarAtlas2.length() != 0 && (c16yk = ((StarAtlasPublishExtension) aLambdaS316S0300000_42.l2).a) != null) {
                JSONObject jSONObject = new JSONObject(((CommerceModel) aLambdaS316S0300000_42.l1).getOuterStarAtlas());
                try {
                    if (jSONObject.has("star_atlas_id") || jSONObject.has("order_id")) {
                        long jLJII = C16YK.LJII(jSONObject);
                        if (!jSONObject.has("component_type")) {
                            jSONObject.put("component_type", 0);
                        }
                        c16yk.LJI(jSONObject);
                        c16yk.setStarAtlasOrderId(jLJII);
                        if (c16yk.getStarAtlasOrderId() > 0) {
                            C20837016Yz.LJFF("set_star_atlas_id_by_outer_star_atlas");
                        } else {
                            C20837016Yz.LJFF("set_star_atlas_id_by_outer_star_atlas_is_null");
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sta8.sta27", "deaout1str", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            MicroAppModel transMicroAppInfo = ((ExtensionMisc) aLambdaS316S0300000_42.l0).getTransMicroAppInfo();
            String extra2 = null;
            if (transMicroAppInfo != null) {
                extra = transMicroAppInfo.getExtra();
            } else {
                extra = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(extra)) {
                StarAtlasPublishExtension starAtlasPublishExtension = (StarAtlasPublishExtension) aLambdaS316S0300000_42.l2;
                MicroAppModel transMicroAppInfo2 = ((ExtensionMisc) aLambdaS316S0300000_42.l0).getTransMicroAppInfo();
                if (transMicroAppInfo2 != null) {
                    extra2 = transMicroAppInfo2.getExtra();
                }
                starAtlasPublishExtension.LIZIZ(extra2);
            }
            ((ExtensionMisc) aLambdaS316S0300000_42.l0).getExtensionDataRepo().getStarAtlasExtension().postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS316S0300000_42 r9) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS316S0300000_42.invoke$6(kotlin.jvm.internal.ALambdaS316S0300000_42):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS316S0300000_42(CommonItemView commonItemView, CommonItemView commonItemView2, RecordSettingPanelAdapter recordSettingPanelAdapter, Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = commonItemView;
        this.l2 = commonItemView2;
        this.l0 = recordSettingPanelAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(Context context, PoiSpu poiSpu, PoiBundle poiBundle, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l2 = poiSpu;
        this.l1 = poiBundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(AnchorTransData anchorTransData, C16Z3 c16z3, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorTransData;
        this.l2 = c16z3;
        this.l1 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(AnchorTransData anchorTransData, GeneralAnchorExtension generalAnchorExtension, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorTransData;
        this.l2 = generalAnchorExtension;
        this.l1 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(AnchorTransData anchorTransData, C16Z5 c16z5, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorTransData;
        this.l2 = c16z5;
        this.l1 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(AnchorTransData anchorTransData, C16Z4 c16z4, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorTransData;
        this.l2 = c16z4;
        this.l1 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(AnchorTransData anchorTransData, ECCommonPublishExtension eCCommonPublishExtension, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorTransData;
        this.l2 = eCCommonPublishExtension;
        this.l1 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS316S0300000_42(AnchorTransData anchorTransData, MicroAppPublishExtension microAppPublishExtension, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorTransData;
        this.l2 = microAppPublishExtension;
        this.l1 = extensionMisc;
    }
}
