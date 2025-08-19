package kotlin.jvm.internal;

import X.AbstractC1069060doj;
import X.C0CVR;
import X.C0SUM;
import X.C1042140d7J;
import X.C1044620dBJ;
import X.C1044780dBZ;
import X.C1045200dCF;
import X.C1051150dLq;
import X.C1060910dba;
import X.C1060920dbb;
import X.C1060930dbc;
import X.C1064820dht;
import X.C1065070diI;
import X.C1069070dok;
import X.C1072740duf;
import X.C1075280dyl;
import X.C1082510eAQ;
import X.C1084420eDV;
import X.C1084430eDW;
import X.C1086920eHX;
import X.C1092190eQ2;
import X.C1289590jYQ;
import X.C1690690tzM;
import X.C1847680y4Z;
import X.C1856210yIK;
import X.C2078807yR;
import X.C2082707z4;
import X.InterfaceC1051180dLt;
import X.InterfaceC1087000eHf;
import X.InterfaceC821540W4n;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.creation.LargeScreenCreationBarPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action.DeleteCommentEventHandler;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentShowAB;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveShareFixFragmentLoss;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelNavModuleOpt;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelUserIMShareViewManager;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.ChapterPrefixTransform;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.forward.entrance.LPPForward2StoryModule;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.IMShareChannelModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialRecentItemModel;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.share.aweme.only.comment.ImCommentComponentProvider$createHorizontalModel$imModel$1;
import com.ss.android.ugc.aweme.im.share.aweme.only.comment.MultiShareEditPanelModelPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveShareToThirdAppAction;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.DialogPanel;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopItemModel;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopItemPresenter;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopPresenter;
import com.ss.android.ugc.aweme.share.qrcode.loop.land.LoopItemLandModel;
import com.ss.android.ugc.aweme.share.qrcode.loop.land.LoopLandItemPresenter;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.DialogType;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.LinkShareToThirdDialogFragment;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.SocialEditPanelPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import com.ss.android.ugc.aweme.tools.infini.im.ui.NewSharePanelDialog;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class ALambdaS102S0400000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(C1082510eAQ c1082510eAQ, Aweme aweme, SharePanelModel sharePanelModel, SocialCoreModel socialCoreModel, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1082510eAQ;
        this.l0 = aweme;
        this.l2 = sharePanelModel;
        this.l1 = socialCoreModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(LargeScreenCreationBarPresenter largeScreenCreationBarPresenter, View view, ViewGroup viewGroup, ViewGroup viewGroup2, int i) {
        super(1);
        this.$t = i;
        this.l3 = largeScreenCreationBarPresenter;
        this.l0 = view;
        this.l1 = viewGroup;
        this.l2 = viewGroup2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(DeleteCommentEventHandler deleteCommentEventHandler, Comment comment, CommentReplyButtonStruct commentReplyButtonStruct, C1045200dCF c1045200dCF, int i) {
        super(1);
        this.$t = i;
        this.l3 = deleteCommentEventHandler;
        this.l0 = comment;
        this.l2 = commentReplyButtonStruct;
        this.l1 = c1045200dCF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(LPPForward2StoryModule lPPForward2StoryModule, LongPressPanelCommonItemView longPressPanelCommonItemView, Context context, C1084430eDW c1084430eDW, int i) {
        super(1);
        this.$t = i;
        this.l3 = lPPForward2StoryModule;
        this.l2 = longPressPanelCommonItemView;
        this.l0 = context;
        this.l1 = c1084430eDW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(LiveShareToThirdAppAction liveShareToThirdAppAction, Ref.IntRef intRef, SharePackage sharePackage, Context context, int i) {
        super(1);
        this.$t = i;
        this.l3 = liveShareToThirdAppAction;
        this.l1 = intRef;
        this.l2 = sharePackage;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(CommentLongPressItemDelegate commentLongPressItemDelegate, C1060920dbb c1060920dbb, C2078807yR c2078807yR, C1060910dba c1060910dba, int i) {
        super(1);
        this.$t = i;
        this.l3 = commentLongPressItemDelegate;
        this.l1 = c1060920dbb;
        this.l2 = c2078807yR;
        this.l0 = c1060910dba;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(LoopItemPresenter loopItemPresenter, Ref.IntRef intRef, ShareQrcodeConfig shareQrcodeConfig, View view, int i) {
        super(1);
        this.$t = i;
        this.l3 = loopItemPresenter;
        this.l2 = intRef;
        this.l0 = shareQrcodeConfig;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS102S0400000_24(SocialEditPanelPresenter socialEditPanelPresenter, SocialEditPanelPresenter socialEditPanelPresenter2, SharePanelModel sharePanelModel, SocialIMViewModel socialIMViewModel, List<IMContact> list) {
        super(1);
        this.$t = list;
        this.l3 = socialEditPanelPresenter;
        this.l1 = socialEditPanelPresenter2;
        this.l2 = sharePanelModel;
        this.l0 = socialIMViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS102S0400000_24(Function1 function1, Function1<? super Boolean, Unit> function12, LongPressPanelUserIMShareViewManager longPressPanelUserIMShareViewManager, LongPressPanelIMShareView longPressPanelIMShareView, IMContact iMContact) {
        super(1);
        this.$t = iMContact;
        this.l1 = function1;
        this.l3 = function12;
        this.l2 = longPressPanelUserIMShareViewManager;
        this.l0 = longPressPanelIMShareView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS102S0400000_24(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, VideoItemParams videoItemParams, QContext qContext, Ref.ObjectRef<ChapterListDialogFragment> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = booleanRef;
        this.l3 = booleanRef2;
        this.l2 = videoItemParams;
        this.l0 = qContext;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        C1060910dba c1060910dba = (C1060910dba) aLambdaS102S0400000_24.l0;
        execute.LLL(c1060910dba.LIZIZ, new ALambdaS102S0400000_24((CommentLongPressItemDelegate) aLambdaS102S0400000_24.l3, (C1060920dbb) aLambdaS102S0400000_24.l1, (C2078807yR) aLambdaS102S0400000_24.l2, c1060910dba, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        CommentListModuleState commentListModuleStateLIZIZ = ((DeleteCommentEventHandler) aLambdaS102S0400000_24.l3).LIZIZ();
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((DeleteCommentEventHandler) aLambdaS102S0400000_24.l3).LIZIZ().LIZ);
        Comment comment = (Comment) aLambdaS102S0400000_24.l0;
        CommentReplyButtonStruct commentReplyButtonStruct = (CommentReplyButtonStruct) aLambdaS102S0400000_24.l2;
        C1045200dCF c1045200dCF = (C1045200dCF) aLambdaS102S0400000_24.l1;
        TypeIntrinsics.asMutableCollection(mutableList).remove(C1044780dBZ.LIZJ(C1042140d7J.LJ(comment), mutableList));
        if (commentReplyButtonStruct != null && c1045200dCF.LIZ.getReplyCommentTotal() == 0) {
            mutableList.remove(commentReplyButtonStruct);
        }
        commentListModuleStateLIZIZ.getClass();
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.AUTO_DIFF);
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
            InterfaceC821540W4n spService = IMProxy.get().getSpService();
            List<IMContact> value = ((SocialIMViewModel) aLambdaS102S0400000_24.l2).d.getValue();
            if (value == null) {
                value = CollectionsKt__CollectionsKt.emptyList();
            }
            spService.LJFF(value, (List) aLambdaS102S0400000_24.l0);
            Dialog dialog = ((SharePanelModel) aLambdaS102S0400000_24.l1).e;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("调用发送 成功 ");
        sb.append(zBooleanValue);
        sb.append(" contacts length ");
        sb.append(((List) aLambdaS102S0400000_24.l0).size());
        CrashlyticsWrapper.log(4, "SocialEditPanelPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        InterfaceC1087000eHf interfaceC1087000eHf;
        AbsFragmentInfer dialogFragment;
        SocialCoreModel socialCoreModel;
        InterfaceC1087000eHf interfaceC1087000eHf2;
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC1069060doj abstractC1069060doj = ((SharePanelModel) aLambdaS102S0400000_24.l2).l;
        AbsFragmentInfer dialogFragment2 = null;
        if (abstractC1069060doj != null) {
            C1086920eHX c1086920eHX = (C1086920eHX) aLambdaS102S0400000_24.l0;
            abstractC1069060doj.LIZLLL(it);
            if ((it instanceof InterfaceC1087000eHf) && (interfaceC1087000eHf2 = (InterfaceC1087000eHf) it) != null) {
                dialogFragment2 = interfaceC1087000eHf2.getDialogFragment();
            }
            abstractC1069060doj.LIZLLL = dialogFragment2;
            Lazy lazy = LiveShareFixFragmentLoss.LIZ;
            if (((Boolean) LiveShareFixFragmentLoss.LIZ.getValue()).booleanValue() && (socialCoreModel = c1086920eHX.LJIJ) != null) {
                Fragment fragment = socialCoreModel.b;
                if (fragment == null) {
                    fragment = abstractC1069060doj.LIZLLL;
                }
                socialCoreModel.b = fragment;
            }
        }
        final ShareParams shareParams = (ShareParams) aLambdaS102S0400000_24.l1;
        final LiveSharePackage liveSharePackage = (LiveSharePackage) aLambdaS102S0400000_24.l3;
        it.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0eLF
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                IExternalShareService shareService;
                IIMService iIMService = IMProxy.get();
                if (iIMService != null && (shareService = iIMService.getShareService()) != null) {
                    shareService.LJJJJZ();
                }
                InterfaceC1093570eSG shareDialogListener = shareParams.getShareDialogListener();
                if (shareDialogListener != null) {
                    shareDialogListener.f();
                }
                EventBus.getDefault().register(LiveSharePackage.f);
                C20675815of.LIZJ(liveSharePackage, "one_level", true);
            }
        });
        if ((it instanceof InterfaceC1087000eHf) && (interfaceC1087000eHf = (InterfaceC1087000eHf) it) != null && (dialogFragment = interfaceC1087000eHf.getDialogFragment()) != null) {
            dialogFragment.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0eLH
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    LiveSharePackage.f.LJIIL();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        View view;
        LargeScreenPageVM.Orientation it = (LargeScreenPageVM.Orientation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isVertical() && ((LargeScreenPageVM) ((LargeScreenCreationBarPresenter) aLambdaS102S0400000_24.l3).i.getValue()).Yk1() == 1.0f) {
            LargeScreenCreationBarPresenter largeScreenCreationBarPresenter = (LargeScreenCreationBarPresenter) aLambdaS102S0400000_24.l3;
            View view2 = (View) aLambdaS102S0400000_24.l0;
            ViewGroup viewGroup = (ViewGroup) aLambdaS102S0400000_24.l1;
            largeScreenCreationBarPresenter.getClass();
            if (LargeScreenCreationBarPresenter.LJJJJ(view2, viewGroup) && (view = ((LargeScreenCreationBarPresenter) aLambdaS102S0400000_24.l3).j) != null) {
                view.setBackgroundResource(R.color.__res_0x7f061a7b);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.leftMargin = 0;
                    marginLayoutParams.rightMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    view.setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
        } else {
            LargeScreenCreationBarPresenter largeScreenCreationBarPresenter2 = (LargeScreenCreationBarPresenter) aLambdaS102S0400000_24.l3;
            View view3 = (View) aLambdaS102S0400000_24.l0;
            ViewGroup viewGroup2 = (ViewGroup) aLambdaS102S0400000_24.l2;
            largeScreenCreationBarPresenter2.getClass();
            if (LargeScreenCreationBarPresenter.LJJJJ(view3, viewGroup2)) {
                ((LargeScreenCreationBarPresenter) aLambdaS102S0400000_24.l3).LJJJJI();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        LiveSharePackage liveSharePackage;
        String str;
        ShareParams shareParams;
        String copiedResultString = (String) obj;
        Intrinsics.checkNotNullParameter(copiedResultString, "copiedResultString");
        C1856210yIK c1856210yIK = LinkShareToThirdDialogFragment.Companion;
        String string = ((LiveShareToThirdAppAction) aLambdaS102S0400000_24.l3).b.getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        String identifier = ((LiveShareToThirdAppAction) aLambdaS102S0400000_24.l3).b.getIdentifier();
        int i = ((Ref.IntRef) aLambdaS102S0400000_24.l1).element;
        Pair[] pairArr = new Pair[2];
        SharePackage sharePackage = (SharePackage) aLambdaS102S0400000_24.l2;
        if (sharePackage instanceof LiveSharePackage) {
            liveSharePackage = (LiveSharePackage) sharePackage;
        } else {
            liveSharePackage = null;
        }
        if (liveSharePackage != null && (shareParams = liveSharePackage.a) != null && shareParams.isAnchor()) {
            str = "anchor";
        } else {
            str = "audience";
        }
        pairArr[0] = TuplesKt.to("user_type", str);
        pairArr[1] = TuplesKt.to("group_source", "live");
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        int type = DialogType.DEFAULT.getType();
        c1856210yIK.getClass();
        LinkShareToThirdDialogFragment linkShareToThirdDialogFragmentLIZ = C1856210yIK.LIZ(copiedResultString, string, identifier, i, false, type, null, mapMapOf);
        FragmentManager supportFragmentManager = ((FragmentActivity) ((Context) aLambdaS102S0400000_24.l0)).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        linkShareToThirdDialogFragmentLIZ.showAllowingStateLoss(supportFragmentManager, "ShareToThirdDialogFragment");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer num = (Integer) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeItem ");
        sb.append(num);
        sb.append(" pos ");
        LoopItemModel loopItemModel = ((LoopItemPresenter) aLambdaS102S0400000_24.l3).c;
        Integer numValueOf3 = null;
        if (loopItemModel != null) {
            numValueOf = Integer.valueOf(loopItemModel.g);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        CrashlyticsWrapper.log("LoopItemPresenter", StringBuilderCache.release(sb));
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS102S0400000_24.l2;
        Intrinsics.checkNotNull(num);
        intRef.element = num.intValue();
        LoopItemModel loopItemModel2 = ((LoopItemPresenter) aLambdaS102S0400000_24.l3).c;
        if (loopItemModel2 != null) {
            numValueOf2 = Integer.valueOf(loopItemModel2.g);
        } else {
            numValueOf2 = null;
        }
        if (Intrinsics.areEqual(numValueOf2, num) && Intrinsics.areEqual(((LinkedHashMap) ((ShareQrcodeConfig) aLambdaS102S0400000_24.l0).LJII).get("download_finish"), Boolean.TRUE)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("changeItem ");
            sb2.append(num);
            sb2.append(" pos ");
            LoopItemModel loopItemModel3 = ((LoopItemPresenter) aLambdaS102S0400000_24.l3).c;
            if (loopItemModel3 != null) {
                numValueOf3 = Integer.valueOf(loopItemModel3.g);
            }
            sb2.append(numValueOf3);
            sb2.append(" DOWNLOAD_FINISH =true");
            CrashlyticsWrapper.log("LoopItemPresenter", StringBuilderCache.release(sb2));
            View view = (View) aLambdaS102S0400000_24.l1;
            Intrinsics.checkNotNull(view);
            ViewExtensionsKt.LJIIJJI(view, true);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("changeItem ");
            sb3.append(num);
            sb3.append(" pos ");
            LoopItemModel loopItemModel4 = ((LoopItemPresenter) aLambdaS102S0400000_24.l3).c;
            if (loopItemModel4 != null) {
                numValueOf3 = Integer.valueOf(loopItemModel4.g);
            }
            sb3.append(numValueOf3);
            sb3.append(" DOWNLOAD_FINISH =false");
            CrashlyticsWrapper.log("LoopItemPresenter", StringBuilderCache.release(sb3));
            View view2 = (View) aLambdaS102S0400000_24.l1;
            Intrinsics.checkNotNull(view2);
            ViewExtensionsKt.LJII(view2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        DialogPanel dialogPanel;
        DialogPanel dialogPanel2;
        if (((Boolean) obj).booleanValue()) {
            Dialog dialog = ((C1069070dok) ((QModel) aLambdaS102S0400000_24.l1)).e;
            if ((dialog instanceof DialogPanel) && (dialogPanel2 = (DialogPanel) dialog) != null) {
                dialogPanel2.setDialogTouch(false);
            }
            ((LoopPresenter) aLambdaS102S0400000_24.l3).getView().setVisibility(8);
            if (((Ref.IntRef) aLambdaS102S0400000_24.l0).element == 0 && ((RecyclerView) aLambdaS102S0400000_24.l2).getHeight() != 0) {
                ((Ref.IntRef) aLambdaS102S0400000_24.l0).element = ((RecyclerView) aLambdaS102S0400000_24.l2).getHeight();
            }
        } else {
            if (((Ref.IntRef) aLambdaS102S0400000_24.l0).element > 0 && ((LoopPresenter) aLambdaS102S0400000_24.l3).a == 0) {
                ViewGroup.LayoutParams layoutParams = ((RecyclerView) aLambdaS102S0400000_24.l2).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.height = ((Ref.IntRef) aLambdaS102S0400000_24.l0).element;
                marginLayoutParams.width = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((RecyclerView) aLambdaS102S0400000_24.l2, marginLayoutParams);
            }
            Dialog dialog2 = ((C1069070dok) ((QModel) aLambdaS102S0400000_24.l1)).e;
            if ((dialog2 instanceof DialogPanel) && (dialogPanel = (DialogPanel) dialog2) != null) {
                dialogPanel.setDialogTouch(true);
            }
            ((LoopPresenter) aLambdaS102S0400000_24.l3).getView().setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        Integer numValueOf;
        Function2 function2 = (Function2) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channelClickData observe  pos");
        sb.append(((Ref.IntRef) aLambdaS102S0400000_24.l1).element);
        sb.append(" config ");
        sb.append((ShareQrcodeConfig) aLambdaS102S0400000_24.l0);
        sb.append(" loopItemModel?.pos ");
        LoopItemLandModel loopItemLandModel = ((LoopLandItemPresenter) aLambdaS102S0400000_24.l3).c;
        if (loopItemLandModel != null) {
            numValueOf = Integer.valueOf(loopItemLandModel.g);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        CrashlyticsWrapper.log("LoopLandItemPresenter", StringBuilderCache.release(sb));
        LoopItemLandModel loopItemLandModel2 = ((LoopLandItemPresenter) aLambdaS102S0400000_24.l3).c;
        if (loopItemLandModel2 != null && ((Ref.IntRef) aLambdaS102S0400000_24.l1).element == loopItemLandModel2.g) {
            Map<String, Object> map = ((ShareQrcodeConfig) aLambdaS102S0400000_24.l0).LJII;
            if (map != null && Intrinsics.areEqual(((LinkedHashMap) map).get("download_finish"), Boolean.TRUE)) {
                ShareQrcodeConfig shareQrcodeConfig = (ShareQrcodeConfig) aLambdaS102S0400000_24.l0;
                C1092190eQ2 c1092190eQ2 = (C1092190eQ2) aLambdaS102S0400000_24.l2;
                if (c1092190eQ2.LIZ == 4) {
                    Toast toast = DuxToast.lastShownToast.get();
                    if (toast != null) {
                        toast.cancel();
                    }
                    DuxToast.showToast(shareQrcodeConfig.getContext(), "图片正在保存中，请勿重复操作～", (Drawable) null);
                    function2.invoke(-1, null);
                } else {
                    c1092190eQ2.LIZ = 4;
                    ShareQrCodeManager.LJFF(new ALambdaS247S0300000_24(function2, (Function2<? super Integer, ? super Bitmap, Unit>) shareQrcodeConfig, (ShareQrcodeConfig) c1092190eQ2, (C1092190eQ2) 58), shareQrcodeConfig);
                }
            } else {
                DuxToast.showToast(((ShareQrcodeConfig) aLambdaS102S0400000_24.l0).getContext(), "图片加载失败，请稍后再试", (Drawable) null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        ((ImageView) aLambdaS102S0400000_24.l0).clearAnimation();
        if (((Boolean) obj).booleanValue()) {
            ((ImageView) aLambdaS102S0400000_24.l0).setImageResource(R.drawable.__res_0x7f08303f);
            ((ImageView) aLambdaS102S0400000_24.l0).startAnimation(((NewSharePanelDialog) aLambdaS102S0400000_24.l3).createSaveLoadingAnimation());
            ((TextView) aLambdaS102S0400000_24.l2).setText(R.string.__res_0x7f112a3a);
            ((TextView) aLambdaS102S0400000_24.l2).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((NewSharePanelDialog) aLambdaS102S0400000_24.l3).requireContext(), R.color.__res_0x7f060187));
            View view = (View) aLambdaS102S0400000_24.l1;
            Intrinsics.checkNotNull(view);
            C0SUM.LIZIZ(view);
        } else {
            ((ImageView) aLambdaS102S0400000_24.l0).setImageResource(R.drawable.__res_0x7f0829b1);
            ((TextView) aLambdaS102S0400000_24.l2).setText(R.string.__res_0x7f112a37);
            ((TextView) aLambdaS102S0400000_24.l2).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((NewSharePanelDialog) aLambdaS102S0400000_24.l3).requireContext(), R.color.TextPrimary));
            View view2 = (View) aLambdaS102S0400000_24.l1;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        String authorUid;
        LinkedHashSet<IMContact> linkedHashSet;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Function1 function1 = (Function1) aLambdaS102S0400000_24.l1;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        if (zBooleanValue) {
            ((LongPressPanelUserIMShareViewManager) aLambdaS102S0400000_24.l3).LJFF(3, (LongPressPanelIMShareView) aLambdaS102S0400000_24.l2, (IMContact) aLambdaS102S0400000_24.l0);
            LongPressPanelViewModel longPressPanelViewModelLIZLLL = ((LongPressPanelUserIMShareViewManager) aLambdaS102S0400000_24.l3).LIZIZ.LIZIZ.LIZLLL();
            if (longPressPanelViewModelLIZLLL != null && (linkedHashSet = longPressPanelViewModelLIZLLL.k) != null) {
                linkedHashSet.add((IMContact) aLambdaS102S0400000_24.l0);
            }
            Toast toast = DuxToast.lastShownToast.get();
            if (toast != null) {
                toast.cancel();
            }
            DuxToast.showText(((LongPressPanelUserIMShareViewManager) aLambdaS102S0400000_24.l3).LIZIZ.LIZIZ.LIZIZ(), R.string.__res_0x7f111b21);
            LongPressPanelUserIMShareViewManager longPressPanelUserIMShareViewManager = (LongPressPanelUserIMShareViewManager) aLambdaS102S0400000_24.l3;
            Aweme aweme = longPressPanelUserIMShareViewManager.LIZ.getAweme();
            String str = ((LongPressPanelUserIMShareViewManager) aLambdaS102S0400000_24.l3).LIZ.b;
            longPressPanelUserIMShareViewManager.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
            String aid = null;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            if (aweme != null) {
                aid = aweme.getAid();
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("panel_type", "long_press");
            eventMapBuilderNewBuilder.appendParam("postscript_type", "share_video");
            eventMapBuilderNewBuilder.appendParam("button_name", "捎句话");
            eventMapBuilderNewBuilder.appendParam("button_type", "under_portrait");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_postscript", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelUserIMShareViewManager", "com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelUserIMShareViewManager", "mobShowPostScript", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        C1075280dyl bean = (C1075280dyl) obj;
        Intrinsics.checkNotNullParameter(bean, "bean");
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS102S0400000_24.l1;
        boolean z = bean.LIZIZ;
        booleanRef.element = z;
        if (z) {
            ChapterPrefixTransform chapterPrefixTransform = ChapterPrefixTransform.b;
            final VideoItemParams videoItemParams = (VideoItemParams) aLambdaS102S0400000_24.l3;
            final QContext qContext = (QContext) aLambdaS102S0400000_24.l2;
            final ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(booleanRef, 516);
            chapterPrefixTransform.getClass();
            if (BravoCommentShowAB.LIZ()) {
                C1072740duf.LIZ(videoItemParams, qContext.activity(), new ALambdaS247S0300000_24((Function0) aLambdaS855S0100000_24, (Function0<Boolean>) videoItemParams, (VideoItemParams) qContext, (QContext) 36));
            } else {
                String aid = videoItemParams.getAweme().getAid();
                if (aid == null) {
                    aid = "";
                }
                VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, videoItemParams.getEventType(), videoItemParams.getPageType(), CommentListScene.CHAPTER);
                videoCommentPageParam.setEnterCommentMethod("click_comment_button");
                videoCommentPageParam.setLocatePageType(1);
                videoCommentPageParam.setExternalAbility(new InterfaceC1051180dLt() { // from class: com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.ChapterPrefixTransform$showComment$commentDialogParam$1$1
                    @Override // X.InterfaceC1051180dLt
                    public final Function1<Boolean, Unit> LJJJJL() {
                        return null;
                    }

                    @Override // X.InterfaceC1051180dLt
                    public final Function1<C1051150dLq, Unit> LLFZ() {
                        return null;
                    }

                    @Override // X.InterfaceC1051180dLt
                    public final Function0<Unit> LLIIZ() {
                        return null;
                    }

                    @Override // X.InterfaceC1051180dLt
                    public final Function0<Unit> LLLJIL() {
                        return null;
                    }

                    @Override // X.InterfaceC1051180dLt
                    public final Function1<C0CVR, Unit> LLLLJ() {
                        return null;
                    }

                    @Override // X.InterfaceC1051180dLt
                    public final Function0<Unit> LLLZZIL() {
                        return null;
                    }

                    @Override // X.InterfaceC1051180dLt
                    public final Function0<Unit> LLZL() {
                        return null;
                    }

                    @Override // X.InterfaceC1051180dLt
                    public final Function0<Unit> f() {
                        return null;
                    }

                    @Override // X.InterfaceC1051180dLt
                    public final Function1<C2082707z4, Unit> LL() {
                        return new ALambdaS247S0300000_24((Function0) aLambdaS855S0100000_24, (Function0<Boolean>) videoItemParams, (VideoItemParams) qContext, (QContext) 37);
                    }
                });
                videoCommentPageParam.setIgnoreVideoBehavior(true);
                videoCommentPageParam.setEnterMethod("chapter_content_pg");
                videoCommentPageParam.getMobExtra().put("enter_method", "chapter_content_pg");
                CommonFeedServiceImpl.LJJJ().LJIJJLI(qContext.activity(), videoItemParams, videoItemParams.getAweme(), videoCommentPageParam, null, true);
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LLIILZL(qContext.activity(), videoItemParams.getAweme(), videoCommentPageParam);
                C1289590jYQ.LJII();
                CommentServiceImpl.LLLL().LJJJJ(qContext.activity(), videoItemParams.getAweme(), videoCommentPageParam);
            }
        }
        ((Ref.ObjectRef) aLambdaS102S0400000_24.l0).element = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        MutableLiveData<Boolean> mutableLiveData;
        RecyclerView.Adapter adapter;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isEmpty() && ((adapter = ((RecyclerView) aLambdaS102S0400000_24.l2).getAdapter()) == null || adapter.getItemCount() == 0)) {
            ((RecyclerView) aLambdaS102S0400000_24.l2).setVisibility(8);
        }
        ImCommentComponentProvider$createHorizontalModel$imModel$1 imCommentComponentProvider$createHorizontalModel$imModel$1 = (ImCommentComponentProvider$createHorizontalModel$imModel$1) aLambdaS102S0400000_24.l3;
        RecyclerView view = (RecyclerView) aLambdaS102S0400000_24.l2;
        C1069070dok panelModel = (C1069070dok) aLambdaS102S0400000_24.l0;
        for (Object module : it) {
            Context context = imCommentComponentProvider$createHorizontalModel$imModel$1.getQContext().context();
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(module, "module");
            Intrinsics.checkNotNullParameter(panelModel, "panelModel");
            Intrinsics.checkNotNullParameter(context, "context");
            QUIManager qUIManager = new QUIManager();
            int size = imCommentComponentProvider$createHorizontalModel$imModel$1.a.size();
            imCommentComponentProvider$createHorizontalModel$imModel$1.a.add(module);
            RecyclerView.Adapter adapter2 = view.getAdapter();
            if (adapter2 != null) {
                adapter2.notifyItemChanged(size);
            }
            qUIManager.bind(module.getClass(), panelModel);
        }
        C1064820dht c1064820dht = (C1064820dht) C1065070diI.LIZ((C1069070dok) aLambdaS102S0400000_24.l0, C1064820dht.class, null);
        if (c1064820dht != null && (mutableLiveData = c1064820dht.a) != null) {
            mutableLiveData.setValue(Boolean.valueOf(!it.isEmpty()));
        }
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        String str = ((CommentActionParams) aLambdaS102S0400000_24.l1).LJIIIZ;
        if (str == null) {
            str = "";
        }
        c1847680y4Z.LIZJ(3, str, it.isEmpty(), "empty_contact", null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) throws Resources.NotFoundException {
        if (((Boolean) obj).booleanValue()) {
            String string = null;
            C1064820dht c1064820dht = (C1064820dht) C1065070diI.LIZ((C1069070dok) aLambdaS102S0400000_24.l1, C1064820dht.class, null);
            if (c1064820dht != null) {
                c1064820dht.Yk1((IMConversation) aLambdaS102S0400000_24.l0);
            }
            MultiShareEditPanelModelPresenter multiShareEditPanelModelPresenter = (MultiShareEditPanelModelPresenter) aLambdaS102S0400000_24.l3;
            C1069070dok c1069070dok = (C1069070dok) aLambdaS102S0400000_24.l1;
            multiShareEditPanelModelPresenter.getClass();
            MultiShareEditPanelModelPresenter.T(c1069070dok, 1);
            PlatformAbility.LIZIZ.getAwemeComment().LJIIJ((CommentSharePackage) aLambdaS102S0400000_24.l2, (IMConversation) aLambdaS102S0400000_24.l0);
            if (Intrinsics.areEqual(((CommentSharePackage) aLambdaS102S0400000_24.l2).getExtras().getString("is_with_create_group"), ProfileManager.VERSION) && !((CommentSharePackage) aLambdaS102S0400000_24.l2).getExtras().getBoolean("hideToast", false)) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context context = ((MultiShareEditPanelModelPresenter) aLambdaS102S0400000_24.l3).getQContext().context();
                Resources resources = ((MultiShareEditPanelModelPresenter) aLambdaS102S0400000_24.l3).getQContext().context().getResources();
                if (resources != null) {
                    string = resources.getString(R.string.__res_0x7f1180eb);
                }
                DuxToastV2.makeShowSystemToast$default(duxToastV2, context, string, null, null, 0, false, null, false, 252, null);
            }
            View view = ((MultiShareEditPanelModelPresenter) aLambdaS102S0400000_24.l3).getView();
            final C1069070dok c1069070dok2 = (C1069070dok) aLambdaS102S0400000_24.l1;
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0crw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Dialog dialog = c1069070dok2.e;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                }
            }, 50L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        Function1<String, Unit> function1;
        String strValueOf;
        CommentLongPressItemDelegate commentLongPressItemDelegate = (CommentLongPressItemDelegate) aLambdaS102S0400000_24.l3;
        C1060920dbb c1060920dbb = (C1060920dbb) aLambdaS102S0400000_24.l1;
        C2078807yR c2078807yR = (C2078807yR) aLambdaS102S0400000_24.l2;
        C1060910dba c1060910dba = (C1060910dba) aLambdaS102S0400000_24.l0;
        commentLongPressItemDelegate.getClass();
        c1060920dbb.LIZIZ = (C1060930dbc) obj;
        if (!c1060920dbb.LIZJ && c2078807yR.a != null) {
            String str = "";
            if (c1060920dbb.LIZ()) {
                String strLIZLLL = c1060920dbb.LIZLLL();
                MutableLiveData<String> mutableLiveData = c2078807yR.a;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(strLIZLLL);
                }
                StringBuilder sbLIZJ = commentLongPressItemDelegate.LIZJ(c1060910dba.LJ);
                int i = 0;
                if (StringsKt__StringsKt.startsWith$default((CharSequence) sbLIZJ, (CharSequence) C1044620dBJ.LJJJJZ(R.string.__res_0x7f1178ad), false, 2, (Object) null) && (function1 = c1060910dba.LJFF) != null) {
                    if (strLIZLLL != null) {
                        strValueOf = ((Object) sbLIZJ) + (char) 65306 + strLIZLLL;
                    } else {
                        strValueOf = String.valueOf(sbLIZJ);
                    }
                    function1.invoke(strValueOf);
                }
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("words_source", "comment_panel");
                C1060930dbc c1060930dbc = c1060920dbb.LIZIZ;
                if (c1060930dbc != null) {
                    i = c1060930dbc.LIZJ;
                }
                eventMapBuilder.appendParam("words_position", i);
                eventMapBuilder.appendParam("words_content", c1060920dbb.LIZLLL());
                eventMapBuilder.appendParam("comment_id", c1060910dba.LIZIZ.getCid());
                String str2 = c1060910dba.LIZJ;
                if (str2 == null) {
                    str2 = "";
                }
                eventMapBuilder.appendParam("enter_from", str2);
                String str3 = c1060910dba.LIZLLL;
                if (str3 == null) {
                    str3 = "";
                }
                eventMapBuilder.appendParam("enter_group_id", str3);
                eventMapBuilder.appendParam("group_id", c1060920dbb.LIZIZ());
                eventMapBuilder.appendParamIfNotNull("sort_tags", c1060910dba.LIZIZ.getSortTags());
                eventMapBuilder.appendParamIfNotNull("parent_sort_tags", c1060910dba.LIZIZ.getParentSortTags());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate", "handleCmtSearchSuggest", "(Lcom/ss/android/ugc/aweme/search/entrance/siyuzhanghao/comment/SuggestWordRequest;Lcom/ss/android/ugc/aweme/search/model/CommentSearchSuggestResult;Lcom/ss/android/ugc/aweme/search/entrance/siyuzhanghao/comment/SuggestWordSearchViewModel;Lcom/ss/android/ugc/aweme/comment/param/CommentLongPressDelegateParam;)V", "0");
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str4 = c1060910dba.LIZJ;
            if (str4 != null) {
                str = str4;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("query_type", c1060920dbb.LIZJ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_search_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate", "handleCmtSearchSuggest", "(Lcom/ss/android/ugc/aweme/search/entrance/siyuzhanghao/comment/SuggestWordRequest;Lcom/ss/android/ugc/aweme/search/model/CommentSearchSuggestResult;Lcom/ss/android/ugc/aweme/search/entrance/siyuzhanghao/comment/SuggestWordSearchViewModel;Lcom/ss/android/ugc/aweme/comment/param/CommentLongPressDelegateParam;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        Long lValueOf;
        int currentPosition;
        String string7;
        Serializable serializable;
        SearchVTagInfo searchVTagInfo;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Context context = (Context) aLambdaS102S0400000_24.l2;
        Bundle bundle = (Bundle) aLambdaS102S0400000_24.l1;
        if (bundle != null) {
            string = bundle.getString("group_id");
        } else {
            string = null;
        }
        Bundle bundle2 = (Bundle) aLambdaS102S0400000_24.l1;
        if (bundle2 != null) {
            string2 = bundle2.getString("author_id");
        } else {
            string2 = null;
        }
        Bundle bundle3 = (Bundle) aLambdaS102S0400000_24.l1;
        if (bundle3 != null) {
            string3 = bundle3.getString("enter_from");
        } else {
            string3 = null;
        }
        Bundle bundle4 = (Bundle) aLambdaS102S0400000_24.l1;
        if (bundle4 != null) {
            string4 = bundle4.getString("enter_from_second");
        } else {
            string4 = null;
        }
        Bundle bundle5 = (Bundle) aLambdaS102S0400000_24.l1;
        if (bundle5 != null) {
            string5 = bundle5.getString("search_from");
        } else {
            string5 = null;
        }
        Bundle bundle6 = (Bundle) aLambdaS102S0400000_24.l1;
        if (bundle6 != null) {
            string6 = bundle6.getString("federation_info");
        } else {
            string6 = null;
        }
        Bundle bundle7 = (Bundle) aLambdaS102S0400000_24.l1;
        if (bundle7 != null) {
            lValueOf = Long.valueOf(bundle7.getLong("click_search_at"));
        } else {
            lValueOf = null;
        }
        Integer num = (Integer) aLambdaS102S0400000_24.l3;
        if (num != null) {
            currentPosition = num.intValue();
        } else {
            currentPosition = (int) ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
        }
        Bundle bundle8 = (Bundle) aLambdaS102S0400000_24.l1;
        if (bundle8 != null) {
            string7 = bundle8.getString("entrance_tag_name");
        } else {
            string7 = null;
        }
        Bundle bundle9 = (Bundle) aLambdaS102S0400000_24.l1;
        if (bundle9 != null) {
            serializable = bundle9.getSerializable("tag_info");
        } else {
            serializable = null;
        }
        if (serializable instanceof SearchVTagInfo) {
            searchVTagInfo = (SearchVTagInfo) serializable;
        } else {
            searchVTagInfo = null;
        }
        SearchVTagInfo searchVTagInfo2 = searchVTagInfo;
        execute.LLLLLJLJLL(context, new VisualSearchParams(string3, string4, null, string5, null, string, string2, "result", 0, Float.valueOf(-1.0f), null, null, 1, 1, Boolean.FALSE, searchVTagInfo2, null, Integer.valueOf(currentPosition), lValueOf, null, null, string6, Boolean.FALSE, null, null, null, "scan", null, null, null, null, null, null, string7, null, null, null, null, null, null, 0, null, null), (Bitmap) aLambdaS102S0400000_24.l0);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        int iRoundToInt;
        ViewGroup.LayoutParams layoutParams;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        SmartCircleImageView iconAttrs = (SmartCircleImageView) obj;
        Intrinsics.checkNotNullParameter(iconAttrs, "$this$iconAttrs");
        float f = 24;
        iconAttrs.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        iconAttrs.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (((LPPForward2StoryModule) aLambdaS102S0400000_24.l3).LJIL().H0.LIZIZ() && LongPressPanelNavModuleOpt.LIZ()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else if (((LPPForward2StoryModule) aLambdaS102S0400000_24.l3).LJIL().H0.LIZIZ()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ViewGroup.LayoutParams layoutParams2 = iconAttrs.getLayoutParams();
        ViewGroup.LayoutParams layoutParams3 = null;
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams3.leftMargin = iRoundToInt;
            marginLayoutParams3.setMarginStart(iRoundToInt);
        }
        TextView titleTextView = ((LongPressPanelCommonItemView) aLambdaS102S0400000_24.l2).getTitleTextView();
        if (titleTextView != null) {
            layoutParams = titleTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (((LPPForward2StoryModule) aLambdaS102S0400000_24.l3).LJIL().LIZ()) {
            LPPForward2StoryModule lPPForward2StoryModule = (LPPForward2StoryModule) aLambdaS102S0400000_24.l3;
            LongPressPanelCommonItemView longPressPanelCommonItemView = (LongPressPanelCommonItemView) aLambdaS102S0400000_24.l2;
            lPPForward2StoryModule.getClass();
            LppAdaptLargeFontModeExp.LIZ.getClass();
            if (LppAdaptLargeFontModeExp.LIZLLL()) {
                LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                SmartCircleImageView iconImageView = longPressPanelCommonItemView.getIconImageView();
                longPressPanelUtils.getClass();
                LongPressPanelUtils.LJIJ(longPressPanelUtils, iconImageView, Integer.valueOf(LongPressPanelUtils.LJI()), null, null, 12);
            } else {
                LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
                SmartCircleImageView iconImageView2 = longPressPanelCommonItemView.getIconImageView();
                longPressPanelUtils2.getClass();
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, iconImageView2, Integer.valueOf(LongPressPanelUtils.LJFF()), null, null, 12);
                TextView titleTextView2 = longPressPanelCommonItemView.getTitleTextView();
                if (titleTextView2 != null) {
                    layoutParams3 = titleTextView2.getLayoutParams();
                }
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams.setMarginStart(LongPressPanelUtils.LIZIZ());
                }
            }
        }
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(iconAttrs.getLayoutParams().width / 2.0f);
        iconAttrs.setCircleOptions(builderNewBuilder.build());
        if (AccountProxyService.userService().isLogin()) {
            iconAttrs.clearColorFilter();
            FrescoHelper.LIZJ(iconAttrs, AccountProxyService.userService().getCurUser().getAvatarMedium());
        } else {
            Context context = (Context) aLambdaS102S0400000_24.l0;
            if (((LPPForward2StoryModule) aLambdaS102S0400000_24.l3).LJIL().H0.LIZIZ()) {
                i = R.drawable.__res_0x7f08145a;
            } else {
                i = R.drawable.__res_0x7f0827c8;
            }
            Drawable drawable = ContextCompat.getDrawable(context, i);
            if (drawable != null) {
                ((LongPressPanelCommonItemView) aLambdaS102S0400000_24.l2).V1(drawable, ((LPPForward2StoryModule) aLambdaS102S0400000_24.l3).LJIL().H0.LIZIZ());
            }
        }
        if (C1084420eDV.LIZ()) {
            ((LongPressPanelCommonItemView) aLambdaS102S0400000_24.l2).setGrayedMode(!((C1084430eDW) aLambdaS102S0400000_24.l1).LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS102S0400000_24 aLambdaS102S0400000_24, Object obj) {
        SharePackage sharePackageLIZIZ;
        SocialFriendItemModel socialFriendItemModel;
        IMContact iMContact;
        IMConversation iMConversation;
        IMConversation iMConversation2;
        List<IMContact> list = (List) obj;
        String str = ((C1082510eAQ) aLambdaS102S0400000_24.l3).LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click recentShareContacts contacts len ");
        sb.append(list.size());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        if (list.size() > 0) {
            C1082510eAQ c1082510eAQ = (C1082510eAQ) aLambdaS102S0400000_24.l3;
            Intrinsics.checkNotNull(list);
            RecyclerView recyclerView = ((C1082510eAQ) aLambdaS102S0400000_24.l3).LIZIZ;
            Aweme aweme = (Aweme) aLambdaS102S0400000_24.l0;
            AbstractC1069060doj abstractC1069060doj = ((SharePanelModel) aLambdaS102S0400000_24.l2).l;
            if (abstractC1069060doj != null) {
                sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
            } else {
                sharePackageLIZIZ = null;
            }
            SocialCoreModel socialCoreModel = (SocialCoreModel) aLambdaS102S0400000_24.l1;
            SharePanelModel sharePanelModel = (SharePanelModel) aLambdaS102S0400000_24.l2;
            c1082510eAQ.getClass();
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    IMContact iMContact2 = (IMContact) obj2;
                    Iterator<IMShareChannelModel> it = c1082510eAQ.LJI.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        IMShareChannelModel next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        IMShareChannelModel iMShareChannelModel = next;
                        if (iMShareChannelModel != null && iMShareChannelModel.LJIIJ() == ChannelKey.IMFriend && (iMShareChannelModel instanceof SocialFriendItemModel) && (socialFriendItemModel = (SocialFriendItemModel) iMShareChannelModel) != null && (iMContact = socialFriendItemModel.v) != null) {
                            if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null && iMConversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                                if ((iMContact2 instanceof IMConversation) && (iMConversation2 = (IMConversation) iMContact2) != null && iMConversation2.getConversationType() == IMEnum.ConversationType.GROUP_CHAT && Intrinsics.areEqual(((IMConversation) iMContact2).getConversationId(), ((IMConversation) iMContact).getConversationId())) {
                                    c1082510eAQ.LJII(iMContact2, aweme, sharePackageLIZIZ);
                                    arrayList.add(iMContact2);
                                    arrayList2.add(iMShareChannelModel);
                                }
                            } else if (Intrinsics.areEqual(iMContact2.getSecUid(), iMContact.getSecUid())) {
                                c1082510eAQ.LJII(iMContact2, aweme, sharePackageLIZIZ);
                                arrayList.add(iMContact2);
                                arrayList2.add(iMShareChannelModel);
                            }
                        }
                    }
                    i = i2;
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    c1082510eAQ.LJI.remove(it2.next());
                }
                for (IMContact iMContact3 : list) {
                    if (!arrayList.contains(iMContact3)) {
                        arrayList2.add(C1082510eAQ.LIZJ(iMContact3, socialCoreModel, sharePanelModel, "", -1));
                        arrayList.add(iMContact3);
                        c1082510eAQ.LJII(iMContact3, aweme, sharePackageLIZIZ);
                    }
                }
                GifImageSpanUtilsKt.tryCatch(new ALambdaS549S0200000_24(c1082510eAQ, (C1082510eAQ) arrayList2, (List<IMShareChannelModel>) 82), AFLambdaS353S0000000_1.get$arr$(280));
                for (int size = c1082510eAQ.LJI.size() - 1; -1 < size; size--) {
                    if (c1082510eAQ.LJI.get(size) instanceof SocialRecentItemModel) {
                        c1082510eAQ.LJI.remove(size);
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    IMContact iMContact4 = (IMContact) it3.next();
                    SocialIMViewModel socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(c1082510eAQ.LIZLLL, SocialIMViewModel.class, null);
                    if (socialIMViewModel != null) {
                        socialIMViewModel.Yk1(iMContact4, 0);
                    }
                }
                SharePanelModel sharePanelModel2 = c1082510eAQ.LIZLLL;
                if (sharePanelModel2 != null) {
                    c1082510eAQ.LJIIIIZZ(recyclerView, sharePanelModel2, c1082510eAQ.LJI);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(SharePanelModel sharePanelModel, C1086920eHX c1086920eHX, ShareParams shareParams, LiveSharePackage liveSharePackage, int i) {
        super(1);
        this.$t = i;
        this.l2 = sharePanelModel;
        this.l0 = c1086920eHX;
        this.l1 = shareParams;
        this.l3 = liveSharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(C1069070dok c1069070dok, IMConversation iMConversation, MultiShareEditPanelModelPresenter multiShareEditPanelModelPresenter, CommentSharePackage commentSharePackage, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1069070dok;
        this.l0 = iMConversation;
        this.l3 = multiShareEditPanelModelPresenter;
        this.l2 = commentSharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(Ref.IntRef intRef, ShareQrcodeConfig shareQrcodeConfig, LoopLandItemPresenter loopLandItemPresenter, C1092190eQ2 c1092190eQ2, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = shareQrcodeConfig;
        this.l3 = loopLandItemPresenter;
        this.l2 = c1092190eQ2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(RecyclerView recyclerView, C1069070dok c1069070dok, CommentActionParams commentActionParams, ImCommentComponentProvider$createHorizontalModel$imModel$1 imCommentComponentProvider$createHorizontalModel$imModel$1, int i) {
        super(1);
        this.$t = i;
        this.l2 = recyclerView;
        this.l0 = c1069070dok;
        this.l1 = commentActionParams;
        this.l3 = imCommentComponentProvider$createHorizontalModel$imModel$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(Context context, Bundle bundle, Integer num, Bitmap bitmap, int i) {
        super(1);
        this.$t = i;
        this.l2 = context;
        this.l1 = bundle;
        this.l3 = num;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(QModel qModel, LoopPresenter loopPresenter, Ref.IntRef intRef, RecyclerView recyclerView, int i) {
        super(1);
        this.$t = i;
        this.l1 = qModel;
        this.l3 = loopPresenter;
        this.l0 = intRef;
        this.l2 = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(C1060910dba c1060910dba, CommentLongPressItemDelegate commentLongPressItemDelegate, C1060920dbb c1060920dbb, C2078807yR c2078807yR, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1060910dba;
        this.l3 = commentLongPressItemDelegate;
        this.l1 = c1060920dbb;
        this.l2 = c2078807yR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0400000_24(ImageView imageView, NewSharePanelDialog newSharePanelDialog, TextView textView, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = imageView;
        this.l3 = newSharePanelDialog;
        this.l2 = textView;
        this.l1 = view;
    }
}
