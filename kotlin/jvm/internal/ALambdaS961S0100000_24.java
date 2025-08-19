package kotlin.jvm.internal;

import X.AbstractC1069060doj;
import X.AbstractC1081740e9B;
import X.AbstractC1081750e9C;
import X.AbstractC1081900e9R;
import X.C03B7;
import X.C03WC;
import X.C1026510ci6;
import X.C1027390cjW;
import X.C1029800cnP;
import X.C1033590ctW;
import X.C1034140cuP;
import X.C1035430cwU;
import X.C1035450cwW;
import X.C1038390d1G;
import X.C1040240d4F;
import X.C1042140d7J;
import X.C1042300d7Z;
import X.C1043750d9u;
import X.C1044620dBJ;
import X.C1046280dDz;
import X.C1046450dEG;
import X.C1046950dF4;
import X.C1046960dF5;
import X.C1047160dFP;
import X.C1049200dIh;
import X.C1050820dLJ;
import X.C1050970dLY;
import X.C1053000dOp;
import X.C1055260dST;
import X.C1056130dTs;
import X.C1056140dTt;
import X.C1056150dTu;
import X.C1056170dTw;
import X.C1057130dVU;
import X.C1057160dVX;
import X.C1057570dWC;
import X.C1058100dX3;
import X.C1058120dX5;
import X.C1058930dYO;
import X.C1059750dZi;
import X.C1059880dZv;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1060900dbZ;
import X.C1061950ddG;
import X.C1061960ddH;
import X.C1065070diI;
import X.C1066960dlL;
import X.C1070370dqq;
import X.C1072280dtv;
import X.C1074740dxt;
import X.C1079210e56;
import X.C1081700e97;
import X.C1081760e9D;
import X.C1090930eO0;
import X.C1099404Bp;
import X.C144W;
import X.C14HE;
import X.C1570550qra;
import X.C16EP;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1835810xlQ;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C1994307ko;
import X.C202371140g;
import X.C20433414qf;
import X.C20660015m7;
import X.C21588519Ua;
import X.C21588619Ub;
import X.C21588719Uc;
import X.C21600419Yp;
import X.C2265891Dfk;
import X.C2304211F1c;
import X.C23583095u;
import X.C399680Ff1;
import X.C508450Jq4;
import X.C562730LvQ;
import X.C840780Wrp;
import X.InterfaceC1034370cum;
import X.InterfaceC1034680cvH;
import X.InterfaceC1038780d1t;
import X.InterfaceC1039280d2h;
import X.InterfaceC1041550d6M;
import X.InterfaceC1046370dE8;
import X.InterfaceC1048630dHm;
import X.InterfaceC1051350dMA;
import X.InterfaceC1052380dNp;
import X.InterfaceC1057080dVP;
import X.InterfaceC1058130dX6;
import X.InterfaceC1061780dcz;
import X.InterpolatorC836940Wld;
import X.ViewOnLongClickListenerC1078020e3B;
import Y.AActionS587S0100000_24;
import Y.AConsumerS111S0100000_24;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.processor.inputpanel.JsbInputControllerBravo;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.LongPressPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.PhotosCommentCloseMobDetector;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cmtmanager.adapter.CmtManagerFilterItemAdapter;
import com.ss.android.ugc.aweme.cmtmanager.adapter.SelectAdapter;
import com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.BaseAction;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.BuryAction;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.translate.TranslateStateComponent;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.EvaluationExtraConfig;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.VideoReplyPresenter;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.scrolltofirst.ScrollToFirstViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.panel.CommentListFragmentPanel;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitEvaluationKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.EvaluationKeyboardActivity;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.EvaluationKeyboardHelper;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.image.ImageModule;
import com.ss.android.ugc.aweme.comment.model.ClickPublishParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.EvaluationContent;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.model.TranslateStatus;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentDeletePresenter;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.service.embed.DefaultCommentEmbedInputController;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.PostCommentEvent;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.ui.CommentInputFragment;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper;
import com.ss.android.ugc.aweme.comment.ui.page.CommentPageModule;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.view.CommentTopActionButtonsImageView;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.UpdateFailReason;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.foodtaketout.ECFoodTakeoutAnchor;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.adapter.CommentListAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.PostCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.bravo.InputControllerBravo;
import com.ss.android.ugc.aweme.commerce.sdk.events.ProductEntranceClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.events.ProductEntranceShowEvent;
import com.ss.android.ugc.aweme.common_interaction_bar.BottomActionBarModule;
import com.ss.android.ugc.aweme.experiment.CommentControlTipsExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.VideoScaleType;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPForward2FriendModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMContactAdapter;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.presenter.QPadFeedBottomPresenter;
import com.ss.android.ugc.aweme.feed.presenter.QPadFeedBottomTempPresenter;
import com.ss.android.ugc.aweme.feed.screenshot_panel.ui.ScreenshotShareInsideItemAdapter;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.internal.IGroupService;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.creategroup.CreateNewGroupInputBottomSheetDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.interaction.waterfall.bean.Story2CommentPostStatus;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedInteractionCommentPresenter;
import com.ss.android.ugc.aweme.interaction.waterfall.vm.Story2CommentPostViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.metrics.ShareVideoEvent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeAbTestManager;
import com.ss.android.ugc.aweme.notification.adapter.general.GeneralNoticeTypeAdapter;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTypeListUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerCallback;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.school.api.SchoolParams;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.school.campus2023.popview.trigger.CampusCertificationTrigger;
import com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper;
import com.ss.android.ugc.aweme.school.campus2023.verify.VerifySchoolManager;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchHistoryViewModel;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS1S4200000_24;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ALambdaS961S0100000_24 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(C1099404Bp c1099404Bp, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1099404Bp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(C1035430cwU c1035430cwU, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1035430cwU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(C1042300d7Z c1042300d7Z, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1042300d7Z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(C1057570dWC c1057570dWC, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1057570dWC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(C1058930dYO c1058930dYO, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1058930dYO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(C1059880dZv c1059880dZv, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1059880dZv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B, int i) {
        super(2);
        this.$t = i;
        this.l0 = viewOnLongClickListenerC1078020e3B;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(AbstractC1081740e9B abstractC1081740e9B, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC1081740e9B;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(Editable editable, int i) {
        super(2);
        this.$t = i;
        this.l0 = editable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(JsbInputControllerBravo jsbInputControllerBravo, int i) {
        super(2);
        this.$t = i;
        this.l0 = jsbInputControllerBravo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(LongPressPresenter longPressPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = longPressPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(PhotosCommentCloseMobDetector photosCommentCloseMobDetector, int i) {
        super(2);
        this.$t = i;
        this.l0 = photosCommentCloseMobDetector;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(CmtManagerFilterItemAdapter cmtManagerFilterItemAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = cmtManagerFilterItemAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(SelectAdapter selectAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = selectAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(FeedCollectPresenterV2 feedCollectPresenterV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedCollectPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(BaseAction baseAction, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(BuryAction buryAction, int i) {
        super(2);
        this.$t = i;
        this.l0 = buryAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(TranslateStateComponent translateStateComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = translateStateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(VideoReplyPresenter videoReplyPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoReplyPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(ScrollToFirstViewModel scrollToFirstViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = scrollToFirstViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(CommentListFragmentPanel commentListFragmentPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentListFragmentPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(EvaluationKeyboardActivity evaluationKeyboardActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = evaluationKeyboardActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(ImageModule imageModule, int i) {
        super(2);
        this.$t = i;
        this.l0 = imageModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(CommentFetchPresenter commentFetchPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentFetchPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(DefaultCommentEmbedInputController defaultCommentEmbedInputController, int i) {
        super(2);
        this.$t = i;
        this.l0 = defaultCommentEmbedInputController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(PostCommentEvent postCommentEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = postCommentEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(CommentInputFragment commentInputFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentInputFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(CommentPageModule commentPageModule, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentPageModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(ECFoodTakeoutAnchor eCFoodTakeoutAnchor, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCFoodTakeoutAnchor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(InputControllerBravo inputControllerBravo, int i) {
        super(2);
        this.$t = i;
        this.l0 = inputControllerBravo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(ProductEntranceClickEvent productEntranceClickEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = productEntranceClickEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(BottomActionBarModule bottomActionBarModule, int i) {
        super(2);
        this.$t = i;
        this.l0 = bottomActionBarModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(LPPForward2FriendModule lPPForward2FriendModule, int i) {
        super(2);
        this.$t = i;
        this.l0 = lPPForward2FriendModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(LongPressPanelIMContactAdapter longPressPanelIMContactAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = longPressPanelIMContactAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate, int i) {
        super(2);
        this.$t = i;
        this.l0 = contentConsumptionViewHolderDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(QPadFeedBottomPresenter qPadFeedBottomPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = qPadFeedBottomPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(QPadFeedBottomTempPresenter qPadFeedBottomTempPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = qPadFeedBottomTempPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(ScreenshotShareInsideItemAdapter screenshotShareInsideItemAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = screenshotShareInsideItemAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(CreateNewGroupInputBottomSheetDialog createNewGroupInputBottomSheetDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = createNewGroupInputBottomSheetDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(Story2FeedInteractionCommentPresenter story2FeedInteractionCommentPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = story2FeedInteractionCommentPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(LikeVideoEvent likeVideoEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = likeVideoEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(ShareVideoEvent shareVideoEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareVideoEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(GeneralNoticeTypeListUI generalNoticeTypeListUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = generalNoticeTypeListUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(SchoolParams schoolParams, int i) {
        super(2);
        this.$t = i;
        this.l0 = schoolParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(MentionHintHelper mentionHintHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = mentionHintHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS961S0100000_24(Function2 function2, Function2<? super UpdateFailReason, ? super String, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS961S0100000_24(Function3 function3, Function3<? super Boolean, ? super C20660015m7, ? super Boolean, Unit> function32) {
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
            case 73:
                return invoke$73(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(C1056170dTw c1056170dTw, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1056170dTw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(CommentDeletePresenter commentDeletePresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentDeletePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(LongPressPanelIMShareView longPressPanelIMShareView, int i) {
        super(2);
        this.$t = i;
        this.l0 = longPressPanelIMShareView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(CommentContainerCallback commentContainerCallback, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentContainerCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(InterfaceC1051350dMA interfaceC1051350dMA, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1051350dMA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(AbstractC1081750e9C abstractC1081750e9C, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC1081750e9C;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(C1049200dIh c1049200dIh, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1049200dIh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS961S0100000_24(AbstractC1081900e9R abstractC1081900e9R, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC1081900e9R;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ((DefaultCommentEmbedInputController) aLambdaS961S0100000_24.l0).LIZ.LIZLLL((CommentResponse) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ((InputControllerBravo) aLambdaS961S0100000_24.l0).LIZ.LJFF((CommentResponse) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((LikeVideoEvent) aLambdaS961S0100000_24.l0).LIZLLL(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        InterfaceC1041550d6M interfaceC1041550d6M;
        Object holder = (RecyclerView.ViewHolder) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof InterfaceC1041550d6M) && (interfaceC1041550d6M = (InterfaceC1041550d6M) holder) != null) {
            interfaceC1041550d6M.D0(((BuryAction) aLambdaS961S0100000_24.l0).LJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        TranslateStatus state = (TranslateStatus) obj;
        Comment comment = (Comment) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(comment, "comment");
        ((TranslateStateComponent) aLambdaS961S0100000_24.l0).LJJII(state, comment);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        OnShowHeightChangeListener onShowHeightChangeListener = ((C1058930dYO) aLambdaS961S0100000_24.l0).LIZIZ;
        if (onShowHeightChangeListener != null) {
            onShowHeightChangeListener.onShowHeightChange(fFloatValue, fFloatValue2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ICommentService loadServiceByUser = (ICommentService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        loadServiceByUser.setCommentActivityClass(((VideoReplyPresenter) aLambdaS961S0100000_24.l0).c.b.getClass());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ICommentService loadServiceByUser = (ICommentService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        loadServiceByUser.setCommentActivityClass(((VideoReplyPresenter) aLambdaS961S0100000_24.l0).c.b.getClass());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (C1047160dFP.LJI(((DefaultCommentEmbedInputController) aLambdaS961S0100000_24.l0).LJFF)) {
            ((DefaultCommentEmbedInputController) aLambdaS961S0100000_24.l0).LIZ.LLJJLIIIJLLLLLLLZ(iIntValue, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        C03B7 params = (C03B7) obj;
        String eventName = (String) obj2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        InterfaceC1051350dMA interfaceC1051350dMA = (InterfaceC1051350dMA) aLambdaS961S0100000_24.l0;
        if (interfaceC1051350dMA != null) {
            interfaceC1051350dMA.nh(params, eventName);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((PostCommentEvent) aLambdaS961S0100000_24.l0).LIZLLL(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        ((PhotosCommentCloseMobDetector) aLambdaS961S0100000_24.l0).a = jLongValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((PostCommentEvent) aLambdaS961S0100000_24.l0).LIZLLL(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((C1035430cwU) aLambdaS961S0100000_24.l0).e0("cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        UpdateFailReason reason = (UpdateFailReason) obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        ((Function2) aLambdaS961S0100000_24.l0).invoke(reason, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        UpdateFailReason resaon = (UpdateFailReason) obj;
        Intrinsics.checkNotNullParameter(resaon, "resaon");
        ((Function2) aLambdaS961S0100000_24.l0).invoke(resaon, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        UpdateFailReason reason = (UpdateFailReason) obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        ECFoodTakeoutAnchor eCFoodTakeoutAnchor = (ECFoodTakeoutAnchor) aLambdaS961S0100000_24.l0;
        eCFoodTakeoutAnchor.C = reason;
        eCFoodTakeoutAnchor.D = (String) obj2;
        eCFoodTakeoutAnchor.B = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        ((InputControllerBravo) aLambdaS961S0100000_24.l0).LIZ.c = (Comment) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ((QPadFeedBottomPresenter) aLambdaS961S0100000_24.l0).T();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((QPadFeedBottomPresenter) aLambdaS961S0100000_24.l0).T();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ((QPadFeedBottomTempPresenter) aLambdaS961S0100000_24.l0).T();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ((QPadFeedBottomTempPresenter) aLambdaS961S0100000_24.l0).T();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((QPadFeedBottomTempPresenter) aLambdaS961S0100000_24.l0).T();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((LikeVideoEvent) aLambdaS961S0100000_24.l0).LIZLLL(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((ShareVideoEvent) aLambdaS961S0100000_24.l0).LIZLLL(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        return Integer.valueOf(((Editable) aLambdaS961S0100000_24.l0).getSpanStart((MentionEditText.MentionSpan) obj) - ((Editable) aLambdaS961S0100000_24.l0).getSpanStart((MentionEditText.MentionSpan) obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        Editable text;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        EditText editText = ((MentionHintHelper) aLambdaS961S0100000_24.l0).LIZLLL;
        if (editText != null && (text = editText.getText()) != null) {
            text.delete(iIntValue, iIntValue2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((MentionHintHelper) aLambdaS961S0100000_24.l0).LJI = C1060900dbZ.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        C1043750d9u vm = (C1043750d9u) obj;
        Fragment fragment = (Fragment) obj2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ScrollToFirstViewModel scrollToFirstViewModel = (ScrollToFirstViewModel) aLambdaS961S0100000_24.l0;
        scrollToFirstViewModel.getClass();
        vm.p.observe(fragment, new C508450Jq4(new ALambdaS908S0100000_24(scrollToFirstViewModel, 202)));
        vm.f2846t.observe(fragment.getViewLifecycleOwner(), new C508450Jq4(new ALambdaS908S0100000_24(scrollToFirstViewModel, 203)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        Set<String> consumeFirstLevelSet;
        ((Number) obj).longValue();
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        CommentListFragmentPanel commentListFragmentPanel = (CommentListFragmentPanel) aLambdaS961S0100000_24.l0;
        VideoCommentPageParam videoCommentPageParam = commentListFragmentPanel.c;
        if (videoCommentPageParam != null) {
            videoCommentPageParam.setConsumeFirstLevelCommentFirstShowCount(0);
        }
        VideoCommentPageParam videoCommentPageParam2 = commentListFragmentPanel.c;
        if (videoCommentPageParam2 != null && (consumeFirstLevelSet = videoCommentPageParam2.getConsumeFirstLevelSet()) != null) {
            consumeFirstLevelSet.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        InterfaceC1038780d1t interfaceC1038780d1t;
        List<ImageModel> list;
        int iIntValue = ((Number) obj).intValue();
        ImageModel newImage = (ImageModel) obj2;
        Intrinsics.checkNotNullParameter(newImage, "newImage");
        InputContent inputContentLJI = ((ImageModule) aLambdaS961S0100000_24.l0).e.LJI();
        if (inputContentLJI != null && (list = inputContentLJI.LJFF) != null) {
            list.set(iIntValue, newImage);
        }
        Fragment fragment = ((ImageModule) aLambdaS961S0100000_24.l0).e.e;
        if (fragment != null && (interfaceC1038780d1t = (InterfaceC1038780d1t) C840780Wrp.LIZ(InterfaceC1038780d1t.class, fragment)) != null) {
            interfaceC1038780d1t.iW(iIntValue, newImage);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        LongPressPanelClickEvent event = (LongPressPanelClickEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C1079210e56.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((LongPressPresenter) aLambdaS961S0100000_24.l0).LJJJJ().q.LJIIIIZZ(Boolean.FALSE);
            }
        } else {
            ((LongPressPresenter) aLambdaS961S0100000_24.l0).LJJJJ().q.LJIIIIZZ(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((C1035430cwU) aLambdaS961S0100000_24.l0).e0("confirm");
        EventBus.getDefault().post(new C1035450cwW());
        ((C1035430cwU) aLambdaS961S0100000_24.l0).a.uV(false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        C03B7 params = (C03B7) obj;
        String eventName = (String) obj2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(params, (InputControllerBravo) aLambdaS961S0100000_24.l0, 51));
        c1060860dbVLIZ.LIZIZ = eventName;
        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.CMT_PIC_BUTTON_CLICK, SupportedCmtTrackChainEvents.CMT_EMOJI_BUTTON_CLICK, SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.CMT_MENTION_BUTTON_CLICK);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        double dDoubleValue = ((Number) obj2).doubleValue();
        C144W.LIZLLL.getClass();
        ((ProductEntranceClickEvent) aLambdaS961S0100000_24.l0).LIZIZ("click_moment", C23583095u.LIZ(dDoubleValue, zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        C20660015m7 c20660015m7 = (C20660015m7) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((Function3) aLambdaS961S0100000_24.l0).invoke(Boolean.TRUE, c20660015m7, Boolean.FALSE);
        } else {
            Function3 function3 = (Function3) aLambdaS961S0100000_24.l0;
            Boolean bool = Boolean.FALSE;
            function3.invoke(bool, null, bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        C20660015m7 c20660015m7 = (C20660015m7) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((Function2) aLambdaS961S0100000_24.l0).invoke(Boolean.TRUE, c20660015m7);
        } else {
            ((Function2) aLambdaS961S0100000_24.l0).invoke(Boolean.FALSE, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        C1090930eO0.LJII(((Number) obj2).floatValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new SmartCircleImageView[]{((LongPressPanelIMShareView) aLambdaS961S0100000_24.l0).getAvatarView(), ((LongPressPanelIMShareView) aLambdaS961S0100000_24.l0).getAvatarBGView()}));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        IMContact contact = (IMContact) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(contact, "contact");
        ScreenshotShareInsideItemAdapter screenshotShareInsideItemAdapter = (ScreenshotShareInsideItemAdapter) aLambdaS961S0100000_24.l0;
        Integer numValueOf = Integer.valueOf(screenshotShareInsideItemAdapter.a.indexOf(contact));
        if (numValueOf.intValue() >= 0) {
            int iIntValue = numValueOf.intValue();
            if (screenshotShareInsideItemAdapter.a.remove(iIntValue) != null) {
                screenshotShareInsideItemAdapter.notifyItemRangeRemoved(iIntValue, 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        boolean z;
        ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        int itemCount = ((SelectAdapter) aLambdaS961S0100000_24.l0).getItemCount();
        for (int i = 0; i < itemCount; i++) {
            C1046950dF4 c1046950dF4 = ((SelectAdapter) aLambdaS961S0100000_24.l0).a.get(i);
            SelectAdapter selectAdapter = (SelectAdapter) aLambdaS961S0100000_24.l0;
            C1046950dF4 c1046950dF42 = c1046950dF4;
            boolean z2 = c1046950dF42.LIZJ;
            boolean z3 = true;
            if (i == iIntValue) {
                z = true;
            } else {
                z = false;
            }
            if (z2 != z) {
                if (i != iIntValue) {
                    z3 = false;
                }
                c1046950dF42.LIZJ = z3;
                selectAdapter.notifyItemChanged(i);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        Context context = (Context) obj;
        CommentColorViewModel vm = (CommentColorViewModel) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        ImageView imageView = ((C1042300d7Z) aLambdaS961S0100000_24.l0).i;
        if (imageView != null) {
            imageView.setImageDrawable(CommentColorUtil.tintDrawable(context, R.drawable.__res_0x7f082a00, C1042300d7Z.k2(R.color.__res_0x7f060187), vm.Yk1()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        boolean z;
        CommentFetchModel model = (CommentFetchModel) obj;
        C1046280dDz param = (C1046280dDz) obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC1046370dE8 interfaceC1046370dE8 = ((CommentFetchPresenter) aLambdaS961S0100000_24.l0).e;
        if (interfaceC1046370dE8 != null) {
            interfaceC1046370dE8.LIZIZ(param.LIZ, model.LJJ());
        }
        InterfaceC1046370dE8 interfaceC1046370dE82 = ((CommentFetchPresenter) aLambdaS961S0100000_24.l0).e;
        if (interfaceC1046370dE82 != null) {
            CommentRoot<?> commentRoot = param.LIZ;
            long jLJJ = model.LJJ();
            String str = param.LJIILJJIL;
            model.isHasMore();
            if (model.getListQueryType() == 1) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1046370dE82.LIZJ(commentRoot, jLJJ, str, z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String groupId;
        String eventType;
        Boolean boolValueOf;
        final long jLongValue = ((Number) obj).longValue();
        final String closeType = (String) obj2;
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        VideoCommentPageParam videoCommentPageParam = ((C1049200dIh) aLambdaS961S0100000_24.l0).b;
        if (videoCommentPageParam != null) {
            groupId = videoCommentPageParam.getGroupId();
        } else {
            groupId = null;
        }
        HashMap map = new HashMap();
        C1049200dIh c1049200dIh = (C1049200dIh) aLambdaS961S0100000_24.l0;
        VideoCommentPageParam videoCommentPageParam2 = c1049200dIh.b;
        if (videoCommentPageParam2 != null) {
            eventType = videoCommentPageParam2.getEventType();
        } else {
            eventType = null;
        }
        map.put("enter_from", eventType);
        VideoCommentPageParam videoCommentPageParam3 = c1049200dIh.b;
        if (videoCommentPageParam3 != null) {
            boolValueOf = Boolean.valueOf(videoCommentPageParam3.isSlidesDetail());
        } else {
            boolValueOf = null;
        }
        map.put("is_slides_detail", String.valueOf(boolValueOf));
        C2304211F1c.LIZ("MOB_CLOSE_COMMENT", groupId, map);
        if (jLongValue < 2000) {
            C202371140g.LIZLLL(C202371140g.LIZ(), UGCMonitor.EVENT_COMMENT, null, null);
        }
        final C1049200dIh c1049200dIh2 = (C1049200dIh) aLambdaS961S0100000_24.l0;
        Task.call(new Callable() { // from class: X.0dGA
            /* JADX WARN: Removed duplicated region for block: B:65:0x011e  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 320
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1047630dGA.call():java.lang.Object");
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
        ((C1049200dIh) aLambdaS961S0100000_24.l0).e.invoke(Long.valueOf(jLongValue), closeType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String eventType;
        String previousPage;
        InterfaceC1048630dHm manager = (InterfaceC1048630dHm) obj;
        Context context = (Context) obj2;
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(context, "context");
        MentionEditText mentionEditText = ((CommentInputFragment) aLambdaS961S0100000_24.l0).c;
        if (mentionEditText != null) {
            mentionEditText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060095));
        }
        CommentInputFragment commentInputFragment = (CommentInputFragment) aLambdaS961S0100000_24.l0;
        CommentInputManager commentInputManager = commentInputFragment.y;
        MentionEditText mentionEditText2 = commentInputFragment.c;
        FeedParam feedParamLJJIL = commentInputFragment.LJJIL();
        if (feedParamLJJIL == null || (eventType = feedParamLJJIL.getEventType()) == null) {
            eventType = ((CommentInputFragment) aLambdaS961S0100000_24.l0).A;
        }
        FeedParam feedParamLJJIL2 = ((CommentInputFragment) aLambdaS961S0100000_24.l0).LJJIL();
        if (feedParamLJJIL2 == null || (previousPage = feedParamLJJIL2.getPreviousPage()) == null) {
            previousPage = ((CommentInputFragment) aLambdaS961S0100000_24.l0).B;
        }
        manager.j3(commentInputManager, mentionEditText2, eventType, previousPage);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        View view;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String clickType = (String) obj2;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (zBooleanValue) {
            InterfaceC1057080dVP interfaceC1057080dVPLJJIIJZLJL = ((CommentPageModule) aLambdaS961S0100000_24.l0).LJJIIJZLJL();
            if (interfaceC1057080dVPLJJIIJZLJL != null) {
                interfaceC1057080dVPLJJIIJZLJL.onShow();
            }
        } else {
            InterfaceC1057080dVP interfaceC1057080dVPLJJIIJZLJL2 = ((CommentPageModule) aLambdaS961S0100000_24.l0).LJJIIJZLJL();
            if (interfaceC1057080dVPLJJIIJZLJL2 != null) {
                interfaceC1057080dVPLJJIIJZLJL2.onDismiss(clickType);
            }
        }
        CommentPageModule commentPageModule = (CommentPageModule) aLambdaS961S0100000_24.l0;
        if ((!commentPageModule.e.LIZIZ.isEnterFullScreen()) && (view = commentPageModule.f) != null) {
            if (zBooleanValue) {
                view.setAlpha(0.0f);
                view.animate().alpha(1.0f).setDuration(150L).start();
            } else {
                view.animate().alpha(0.0f).setDuration(150L).start();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        int i;
        CommentTopActionButtonsImageView commentTopActionButtonsImageView;
        Context context = (Context) obj;
        ImageView closeBtn = (ImageView) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(closeBtn, "closeBtn");
        Drawable drawableTintDrawable = CommentColorUtil.tintDrawable(context, R.drawable.__res_0x7f08302a, R.color.TextPrimary, ((C1057570dWC) aLambdaS961S0100000_24.l0).g);
        if (!((C1057570dWC) aLambdaS961S0100000_24.l0).e.LJFF.LIZIZ()) {
            i = 2;
        } else {
            i = 1;
        }
        if ((closeBtn instanceof CommentTopActionButtonsImageView) && (commentTopActionButtonsImageView = (CommentTopActionButtonsImageView) closeBtn) != null) {
            commentTopActionButtonsImageView.setStyle(i);
        }
        closeBtn.setImageDrawable(drawableTintDrawable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        List<CommentImageStruct> imageList;
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        PostCommentManager postCommentManager = ((InputControllerBravo) aLambdaS961S0100000_24.l0).LIZ;
        if (str != null) {
            C1046450dEG c1046450dEG = postCommentManager.b;
            CommentListAdapter commentListAdapter = null;
            if (c1046450dEG != null) {
                commentListAdapter = c1046450dEG.d;
            }
            Comment fakeComment = postCommentManager.g.getFakeComment(str);
            if (fakeComment != null && (imageList = fakeComment.getImageList()) != null && imageList.size() != 0) {
                Iterator<T> it = imageList.iterator();
                while (it.hasNext()) {
                    ((CommentImageStruct) it.next()).setUploadProgress(iIntValue);
                }
                int position = postCommentManager.g.getPosition(fakeComment);
                if (position >= 0 && commentListAdapter != null) {
                    commentListAdapter.notifyItemChanged(position, CmtVhUiUpdateEvent.IMAGE_PROGRESS);
                }
            }
        } else {
            postCommentManager.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        InterfaceC1058130dX6 onPanelHeightChangeListener;
        C21588519Ua c21588519Ua = new C21588519Ua(((Number) obj).intValue(), ((Number) obj2).intValue(), PanelType.CHAPTER_HIGH);
        c21588519Ua.LIZ.LJ = true;
        c21588519Ua.LIZJ(VideoScaleType.BOTTOM);
        int i = C14HE.LJIJ;
        C21588719Uc c21588719Uc = c21588519Ua.LIZ;
        c21588719Uc.LIZLLL = i;
        c21588719Uc.LJIIJ = 120L;
        c21588719Uc.LJIIJJI = 160L;
        c21588519Ua.LIZIZ(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
        c21588519Ua.LIZ(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
        C21588719Uc c21588719Uc2 = c21588519Ua.LIZ;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) aLambdaS961S0100000_24.l0;
        if (contentConsumptionViewHolderDelegate != null && (onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(null)) != null) {
            onPanelHeightChangeListener.LIZ(C21588619Ub.LIZ(c21588719Uc2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        FrameLayout frameLayout;
        QModel qModel = (QModel) obj;
        C1074740dxt iconCollectUiWidgets = (C1074740dxt) obj2;
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        Intrinsics.checkNotNullParameter(iconCollectUiWidgets, "iconCollectUiWidgets");
        DuxTextView duxTextView = iconCollectUiWidgets.LIZLLL;
        Context context = null;
        if (duxTextView != null) {
            Context context2 = ((BottomActionBarModule) aLambdaS961S0100000_24.l0).b;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, ((BottomActionBarModule) aLambdaS961S0100000_24.l0).a.LJIIL));
        }
        ImageView imageView = iconCollectUiWidgets.LIZJ;
        if (imageView != null) {
            Context context3 = ((BottomActionBarModule) aLambdaS961S0100000_24.l0).b;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context = context3;
            }
            imageView.setImageTintList(ContextCompat.getColorStateList(context, ((BottomActionBarModule) aLambdaS961S0100000_24.l0).a.LJIIL));
        }
        int i = ((BottomActionBarModule) aLambdaS961S0100000_24.l0).a.LJIIJJI;
        if (i > 0 && (frameLayout = iconCollectUiWidgets.LIZIZ) != null) {
            ViewExtensionFunctionsKt.updateLayoutSize(i, i, frameLayout);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        InterfaceC1058130dX6 onPanelHeightChangeListener;
        C21588519Ua c21588519Ua = new C21588519Ua(((Number) obj).intValue(), ((Number) obj2).intValue(), PanelType.CHAPTER_HIGH);
        c21588519Ua.LIZ.LJ = true;
        c21588519Ua.LIZJ(VideoScaleType.BOTTOM);
        int i = C14HE.LJIJ;
        C21588719Uc c21588719Uc = c21588519Ua.LIZ;
        c21588719Uc.LIZLLL = i;
        c21588719Uc.LJIIJ = 120L;
        c21588719Uc.LJIIJJI = 160L;
        c21588519Ua.LIZIZ(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
        c21588519Ua.LIZ(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
        C21588719Uc c21588719Uc2 = c21588519Ua.LIZ;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) aLambdaS961S0100000_24.l0;
        if (contentConsumptionViewHolderDelegate != null && (onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(null)) != null) {
            onPanelHeightChangeListener.LIZ(C21588619Ub.LIZ(c21588719Uc2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        InterfaceC1058130dX6 onPanelHeightChangeListener;
        C21588519Ua c21588519Ua = new C21588519Ua(((Number) obj).intValue(), ((Number) obj2).intValue(), PanelType.CHAPTER_HIGH);
        c21588519Ua.LIZ.LJ = true;
        c21588519Ua.LIZJ(VideoScaleType.BOTTOM);
        int i = C14HE.LJIJ;
        C21588719Uc c21588719Uc = c21588519Ua.LIZ;
        c21588719Uc.LIZLLL = i;
        c21588719Uc.LJIIJ = 120L;
        c21588719Uc.LJIIJJI = 160L;
        c21588519Ua.LIZIZ(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
        c21588519Ua.LIZ(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
        C21588719Uc c21588719Uc2 = c21588519Ua.LIZ;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) aLambdaS961S0100000_24.l0;
        if (contentConsumptionViewHolderDelegate != null && (onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(null)) != null) {
            onPanelHeightChangeListener.LIZ(C21588619Ub.LIZ(c21588719Uc2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String id;
        LongPressPanelIMShareView view = (LongPressPanelIMShareView) obj;
        Map map = (Map) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Function2<? super View, ? super Map<String, String>, Unit> function2 = ((LPPForward2FriendModule) aLambdaS961S0100000_24.l0).LJIL().H;
        if (function2 != null) {
            function2.invoke(view, map);
        }
        LPPForward2FriendModule lPPForward2FriendModule = (LPPForward2FriendModule) aLambdaS961S0100000_24.l0;
        lPPForward2FriendModule.getClass();
        if (view.getViewType() != 1) {
            LongPressPanelParams longPressPanelParamsLJIL = lPPForward2FriendModule.LJIL();
            C1081700e97 c1081700e97 = LongPressPanelIMShareView.x;
            int viewType = view.getViewType();
            c1081700e97.getClass();
            if (viewType != 1 && viewType != 2) {
                id = "";
            } else {
                id = LPPConfigModuleId.TO_FRIEND.getId();
            }
            lPPForward2FriendModule.LJIIZILJ(lPPForward2FriendModule.LJIL());
            C1072280dtv.LIZIZ(longPressPanelParamsLJIL, id, null, null, null, 20);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        List<C1046950dF4> listLIZIZ;
        boolean z;
        ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        C1046960dF5 c1046960dF5 = ((CmtManagerFilterItemAdapter) aLambdaS961S0100000_24.l0).b;
        if (c1046960dF5 != null && (listLIZIZ = c1046960dF5.LIZIZ()) != null) {
            CmtManagerFilterItemAdapter cmtManagerFilterItemAdapter = (CmtManagerFilterItemAdapter) aLambdaS961S0100000_24.l0;
            int i = 0;
            for (Object obj3 : listLIZIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1046950dF4 c1046950dF4 = (C1046950dF4) obj3;
                boolean z2 = c1046950dF4.LIZJ;
                boolean z3 = true;
                if (i == iIntValue) {
                    z = true;
                } else {
                    z = false;
                }
                if (z2 != z) {
                    if (i != iIntValue) {
                        z3 = false;
                    }
                    c1046950dF4.LIZJ = z3;
                    cmtManagerFilterItemAdapter.notifyItemChanged(i);
                }
                i = i2;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String string;
        Bundle extras;
        MutableLiveData<IMContact> mutableLiveData;
        IMContact contact = (IMContact) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(contact, "contact");
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = ((LongPressPanelIMContactAdapter) aLambdaS961S0100000_24.l0).b.LIZIZ.LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.v) != null) {
            mutableLiveData.postValue(contact);
        }
        IExternalContactService contactService = IMProxy.get().getContactService();
        Aweme awemeExtractAwemeFromSharePackage = ShareUtilImpl.LJJJLIIL().extractAwemeFromSharePackage(((LongPressPanelIMContactAdapter) aLambdaS961S0100000_24.l0).a.y);
        SharePackage sharePackage = ((LongPressPanelIMContactAdapter) aLambdaS961S0100000_24.l0).a.y;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("enter_from");
        } else {
            string = null;
        }
        contactService.LJFF(iIntValue, contact, awemeExtractAwemeFromSharePackage, false, string, "long_press", "confirm_delete");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        InterfaceC1058130dX6 onPanelHeightChangeListener;
        C21588519Ua c21588519Ua = new C21588519Ua(((Number) obj).intValue(), ((Number) obj2).intValue(), PanelType.CHAPTER_HIGH);
        c21588519Ua.LIZ.LJ = true;
        c21588519Ua.LIZJ(VideoScaleType.BOTTOM);
        int i = C14HE.LJIJ;
        C21588719Uc c21588719Uc = c21588519Ua.LIZ;
        c21588719Uc.LIZLLL = i;
        c21588719Uc.LJIIJ = 120L;
        c21588719Uc.LJIIJJI = 160L;
        c21588519Ua.LIZIZ(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
        c21588519Ua.LIZ(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
        C21588719Uc c21588719Uc2 = c21588519Ua.LIZ;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) aLambdaS961S0100000_24.l0;
        if (contentConsumptionViewHolderDelegate != null && (onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(null)) != null) {
            onPanelHeightChangeListener.LIZ(C21588619Ub.LIZ(c21588719Uc2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        SharePackage sharePackageLIZIZ;
        SharePackage sharePackageLIZIZ2;
        Bundle extras;
        SocialIMViewModel socialIMViewModel;
        IMContact contact = (IMContact) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(contact, "contact");
        SharePanelModel sharePanelModel = ((AbstractC1081740e9B) aLambdaS961S0100000_24.l0).a;
        String string = null;
        if (sharePanelModel != null && (socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(sharePanelModel, SocialIMViewModel.class, null)) != null) {
            socialIMViewModel.h.postValue(contact);
        }
        IExternalContactService contactService = IMProxy.get().getContactService();
        IShareAbility share = PlatformAbility.LIZIZ.getShare();
        AbstractC1069060doj abstractC1069060doj = ((AbstractC1081740e9B) aLambdaS961S0100000_24.l0).a.l;
        if (abstractC1069060doj != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        } else {
            sharePackageLIZIZ = null;
        }
        Aweme awemeExtractAwemeFromSharePackage = share.extractAwemeFromSharePackage(sharePackageLIZIZ);
        AbstractC1081740e9B abstractC1081740e9B = (AbstractC1081740e9B) aLambdaS961S0100000_24.l0;
        boolean z = abstractC1081740e9B instanceof C1081760e9D;
        AbstractC1069060doj abstractC1069060doj2 = abstractC1081740e9B.a.l;
        if (abstractC1069060doj2 != null && (sharePackageLIZIZ2 = abstractC1069060doj2.LIZIZ()) != null && (extras = sharePackageLIZIZ2.getExtras()) != null) {
            string = extras.getString("enter_from");
        }
        contactService.LJFF(iIntValue, contact, awemeExtractAwemeFromSharePackage, z, string, "click_share_button", "confirm_delete");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        SharePackage sharePackage;
        String string;
        Bundle extras;
        Bundle extras2;
        IMContact contact = (IMContact) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(contact, "contact");
        SharePanelViewModel sharePanelViewModel = ((AbstractC1081900e9R) aLambdaS961S0100000_24.l0).a;
        sharePanelViewModel.getClass();
        InterfaceC1034680cvH interfaceC1034680cvH = sharePanelViewModel.d;
        if (interfaceC1034680cvH != null) {
            interfaceC1034680cvH.onRemoveContact(contact);
        }
        String str = C1848800y6N.LIZ;
        IShareAbility share = PlatformAbility.LIZIZ.getShare();
        SharePanelViewModel sharePanelViewModel2 = ((AbstractC1081900e9R) aLambdaS961S0100000_24.l0).a;
        String string2 = null;
        if (sharePanelViewModel2 != null) {
            sharePackage = sharePanelViewModel2.b;
        } else {
            sharePackage = null;
        }
        Aweme awemeExtractAwemeFromSharePackage = share.extractAwemeFromSharePackage(sharePackage);
        SharePackage sharePackage2 = ((AbstractC1081900e9R) aLambdaS961S0100000_24.l0).a.b;
        if (sharePackage2 != null && (extras2 = sharePackage2.getExtras()) != null) {
            string2 = extras2.getString("enter_from");
        }
        SharePackage sharePackage3 = ((AbstractC1081900e9R) aLambdaS961S0100000_24.l0).a.b;
        if (sharePackage3 == null || (extras = sharePackage3.getExtras()) == null || (string = extras.getString("enter_method")) == null) {
            string = "click_share_button";
        }
        C1848800y6N.LJLJJLL(iIntValue, contact, awemeExtractAwemeFromSharePackage, false, string2, string, "confirm_delete");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String string;
        Bundle extras;
        IMContact contact = (IMContact) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(contact, "contact");
        InterfaceC1034370cum interfaceC1034370cum = ((AbstractC1081750e9C) aLambdaS961S0100000_24.l0).d;
        if (interfaceC1034370cum != null) {
            interfaceC1034370cum.LLILZLL(contact);
        }
        String str = C1848800y6N.LIZ;
        Aweme awemeExtractAwemeFromSharePackage = PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(((AbstractC1081750e9C) aLambdaS961S0100000_24.l0).a.LIZLLL);
        SharePackage sharePackage = ((AbstractC1081750e9C) aLambdaS961S0100000_24.l0).a.LIZLLL;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("enter_from");
        } else {
            string = null;
        }
        C1848800y6N.LJLJJLL(iIntValue, contact, awemeExtractAwemeFromSharePackage, false, string, "click_share_button", "confirm_delete");
        ((AbstractC1081750e9C) aLambdaS961S0100000_24.l0).h2(iIntValue, "head", "delete", false, contact);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        Comment comment;
        Story2CommentPostViewModel story2CommentPostViewModel;
        CommentResponse commentResponse = (CommentResponse) obj;
        if (commentResponse != null && (comment = commentResponse.comment) != null && (story2CommentPostViewModel = ((Story2FeedInteractionCommentPresenter) aLambdaS961S0100000_24.l0).o) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPublishSuccess ");
            sb.append(comment.getFakeId());
            ALog.d("Story2CommentPostViewModel", StringBuilderCache.release(sb));
            C1059750dZi c1059750dZi = new C1059750dZi(comment, Story2CommentPostStatus.STATUS_SUCCESS);
            story2CommentPostViewModel.b.put(comment.getFakeId(), c1059750dZi);
            story2CommentPostViewModel.a.postValue(c1059750dZi);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJLIIIJILLIZJL();
            C1047160dFP.LIZ.setPosted(comment);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        FragmentActivity activity = ((ViewOnLongClickListenerC1078020e3B) aLambdaS961S0100000_24.l0).a.getActivity();
        if (activity != null) {
            final ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B = (ViewOnLongClickListenerC1078020e3B) aLambdaS961S0100000_24.l0;
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Comment comment = viewOnLongClickListenerC1078020e3B.k;
            InterfaceC1052380dNp interfaceC1052380dNp = new InterfaceC1052380dNp() { // from class: X.0doW
                @Override // X.InterfaceC1052380dNp
                public final void S6() {
                    DuxToast.showText(viewOnLongClickListenerC1078020e3B.itemView.getContext(), R.string.__res_0x7f110b10);
                }

                @Override // X.InterfaceC1052380dNp
                public final void R6(String str) {
                    Comment comment2 = viewOnLongClickListenerC1078020e3B.k;
                    if (comment2 != null) {
                        comment2.setStatus(0);
                    }
                    ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B2 = viewOnLongClickListenerC1078020e3B;
                    C1078040e3D c1078040e3D = viewOnLongClickListenerC1078020e3B2.D;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(' ');
                    sb.append(viewOnLongClickListenerC1078020e3B2.itemView.getResources().getString(R.string.__res_0x7f1163ae));
                    sb.append(' ');
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease == null) {
                        strRelease = "";
                    }
                    String strLJ = c1078040e3D.LJ(new C1078070e3G(viewOnLongClickListenerC1078020e3B2, strRelease, "", viewOnLongClickListenerC1078020e3B2.e, viewOnLongClickListenerC1078020e3B2.k, true, Boolean.FALSE, R.color.__res_0x7f060198));
                    MentionTextView mentionTextView = viewOnLongClickListenerC1078020e3B2.e;
                    if (mentionTextView != null) {
                        mentionTextView.LJJIFFI(viewOnLongClickListenerC1078020e3B2.i2(strLJ, viewOnLongClickListenerC1078020e3B2.k, Boolean.TRUE), new C861070XjS(NoticeAbTestManager.LIZ.isChallengeToHashTag()));
                    }
                }
            };
            C1050970dLY c1050970dLY = null;
            String awemeId = null;
            if (CommentControlTipsExperiment.LIZ()) {
                Comment comment2 = viewOnLongClickListenerC1078020e3B.k;
                if (comment2 != null) {
                    awemeId = comment2.getAwemeId();
                }
                c1050970dLY = new C1050970dLY(awemeId, "message", C16EP.LIZ("message"));
            }
            commentServiceLLLL.LJIIL(activity, comment, interfaceC1052380dNp, c1050970dLY);
        }
        dialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String aid;
        int pageType;
        String eventType;
        Aweme aweme = (Aweme) obj;
        String str = (String) obj2;
        CommentContainerCallback commentContainerCallback = (CommentContainerCallback) aLambdaS961S0100000_24.l0;
        commentContainerCallback.getClass();
        BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(commentContainerCallback.LJIIIIZZ);
        String eventType2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (baseListFragmentPanelLIZJ != null) {
            eventType2 = baseListFragmentPanelLIZJ.getEventType();
            pageType = baseListFragmentPanelLIZJ.getPageType();
        } else {
            pageType = 0;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, eventType2, pageType, CommentListScene.UNKNOWN);
        FeedCommentDialogParam.LIZIZ(null, baseListFragmentPanelLIZJ, aweme, videoCommentPageParam, null, false);
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLILLJJLI(videoCommentPageParam, aweme);
        if (baseListFragmentPanelLIZJ == null || (eventType = baseListFragmentPanelLIZJ.getEventType()) == null) {
            eventType = "";
        }
        commentContainerCallback.g0(aweme, str, eventType);
        C2265891Dfk c2265891Dfk = (C2265891Dfk) commentContainerCallback.LJIILL.getValue();
        if (c2265891Dfk != null) {
            c2265891Dfk.f4745t = SystemClock.elapsedRealtime();
        }
        CommentServiceImpl.LLLL().LJIILJJIL(commentContainerCallback.LJIIIIZZ, videoCommentPageParam, C1050820dLJ.LIZ(aweme));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        final String str = (String) obj;
        final String str2 = (String) obj2;
        SchoolParams schoolParams = (SchoolParams) aLambdaS961S0100000_24.l0;
        if (schoolParams.LJI) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "VerifySchoolManager$enterVerify$entranceParams$1_invoke");
            final SchoolParams schoolParams2 = (SchoolParams) aLambdaS961S0100000_24.l0;
            transmitHandler.postDelayed(new Runnable() { // from class: X.11Fa
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    LifecycleOwner lifecycleOwner;
                    VerifySchoolManager verifySchoolManager = VerifySchoolManager.LIZ;
                    SchoolParams schoolParams3 = schoolParams2;
                    Context context = schoolParams3.LIZJ;
                    String str3 = str;
                    String str4 = str2;
                    String str5 = schoolParams3.LIZ;
                    Aweme aweme = schoolParams3.LIZLLL;
                    String aid = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    Function0<Unit> function0 = schoolParams2.LJIIJ;
                    verifySchoolManager.getClass();
                    if (SchoolService.INSTANCE.LIZLLL().LIZ()) {
                        if (context != 0 && (context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null) {
                            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, context, lifecycleOwner), CampusCertificationTrigger.LIZ);
                            return;
                        }
                        return;
                    }
                    if (context == 0 || !(context instanceof Activity)) {
                        return;
                    }
                    if (TextUtils.isEmpty(str3)) {
                        DuxToast.showText(context, "设置成功");
                        return;
                    }
                    final C19511211Fb c19511211Fb = new C19511211Fb(new ALambdaS1S4200000_24(function0, context, str3, str4, str5, aid, 1));
                    final Activity context2 = (Activity) context;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    DuxPopupNotice duxPopupNoticeBuild = c19511211Fb.LIZ;
                    if (duxPopupNoticeBuild == null) {
                        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(context2, new NoticeBiz() { // from class: X.11Fe
                        });
                        builder.setLeftTitle("设置完成，去逛逛校园");
                        builder.setLeftIconAttrs(AFLambdaS377S0000000_19.get$arr$(447));
                        builder.setRightTextAttrs(new ALambdaS886S0100000_2(context2, 334));
                        builder.setRightIconAttrs(new ALambdaS885S0100000_1(context2, 259));
                        builder.setPopViewClickAction(new ALambdaS511S0200000_38(c19511211Fb, context2, 145));
                        builder.setCallback(new InterfaceC2285111EPq(context2) { // from class: X.11Fc
                            @Override // X.InterfaceC2285111EPq
                            public final void LIZ(DuxPopupNotice obj3) {
                                Intrinsics.checkNotNullParameter(obj3, "obj");
                            }

                            @Override // X.InterfaceC2285111EPq
                            public final void LIZIZ(DuxPopupNotice obj3) {
                                Intrinsics.checkNotNullParameter(obj3, "obj");
                            }

                            @Override // X.InterfaceC2285111EPq
                            public final void LIZJ(DuxPopupNotice obj3) {
                                Intrinsics.checkNotNullParameter(obj3, "obj");
                                this.LIZ.LIZIZ.getClass();
                            }

                            @Override // X.InterfaceC2285111EPq
                            public final void LIZLLL(DuxPopupNotice obj3) {
                                Intrinsics.checkNotNullParameter(obj3, "obj");
                                this.LIZ.LIZIZ.getClass();
                            }
                        });
                        c19511211Fb.LIZJ.getClass();
                        builder.setOutsideTouchable(true);
                        duxPopupNoticeBuild = builder.build();
                        c19511211Fb.LIZ = duxPopupNoticeBuild;
                    }
                    duxPopupNoticeBuild.show();
                }
            }, 300L);
        } else if (Intrinsics.areEqual(schoolParams.LIZIZ, "publish")) {
            CampusGuideDialogHelper campusGuideDialogHelper = CampusGuideDialogHelper.LIZ;
            campusGuideDialogHelper.getClass();
            CampusGuideDialogHelper.LIZLLL = true;
            campusGuideDialogHelper.getClass();
            CampusGuideDialogHelper.LIZJ = "";
        }
        Function0<Unit> function0 = ((SchoolParams) aLambdaS961S0100000_24.l0).LJIIIIZZ;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        ((C1059880dZv) aLambdaS961S0100000_24.l0).uV("delete");
        RecyclerView recyclerView = ((C1059880dZv) aLambdaS961S0100000_24.l0).f;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.visualsearch.adapter.VisualSearchHistoryCardAdapter");
        C1033590ctW c1033590ctW = (C1033590ctW) adapter;
        c1033590ctW.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = c1033590ctW.b.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                String id = ((ScanHistory) it2.next()).getId();
                if (id != null) {
                    arrayList.add(id);
                }
            }
        }
        VisualSearchHistoryViewModel visualSearchHistoryViewModel = ((C1059880dZv) aLambdaS961S0100000_24.l0).j;
        if (visualSearchHistoryViewModel != null) {
            visualSearchHistoryViewModel.Yk1(arrayList, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        if (com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager.LIZ(r0.h, r0.i) != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS961S0100000_24 r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            r10.booleanValue()
            X.0kt0 r11 = (X.InterfaceC1340790kt0) r11
            java.lang.String r0 = "collectData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.base.utils.NetworkStateManager r0 = com.ss.android.ugc.aweme.base.utils.NetworkStateManager.getInstance()
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L4b
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2 r0 = (com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2) r0
            java.lang.String r1 = r0.i
            java.lang.String r0 = "offline_mode"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L32
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2 r0 = (com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.h
            java.lang.String r0 = r0.i
            boolean r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager.LIZ(r1, r0)
            if (r0 == 0) goto L4b
        L32:
            com.bytedance.dux.toast.DuxToastV2 r1 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r2 = r0.getApplicationContext()
            java.lang.String r3 = "当前无网络，暂不可用"
            r4 = 0
            r6 = 0
            r10 = 252(0xfc, float:3.53E-43)
            r5 = r4
            r7 = r6
            r8 = r4
            r9 = r6
            r11 = r4
            com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L4b:
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2 r0 = (com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.h
            r1 = 0
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r0.getVideoControl()
            if (r0 == 0) goto L5f
            int r0 = r0.timerStatus
            if (r0 != 0) goto L5f
            r1 = 1
        L5f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS961S0100000_24.invoke$7(kotlin.jvm.internal.ALambdaS961S0100000_24, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        boolean z;
        Comment t1 = (Comment) obj;
        Comment t2 = (Comment) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        ((BaseAction) aLambdaS961S0100000_24.l0).getClass();
        if (t1.getUserDigged() == t2.getUserDigged() && t1.getDiggCount() == t2.getDiggCount() && t1.getUserBuried() == t2.getUserBuried() && Intrinsics.areEqual(t1.getLabelList(), t2.getLabelList())) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        Map<String, ? extends Object> map;
        String str;
        Comment comment;
        String cid;
        Integer num;
        Comment comment2;
        JSONObject jSONObject;
        CommentResponse commentResponse = (CommentResponse) obj;
        CommentPublishParameters commentPublishParameters = (CommentPublishParameters) obj2;
        JsbInputControllerBravo jsbInputControllerBravo = (JsbInputControllerBravo) aLambdaS961S0100000_24.l0;
        jsbInputControllerBravo.LIZIZ = true;
        if (!jsbInputControllerBravo.LIZ()) {
            DuxToast.showToast(UGFileUtilsKt.getContext(), "发布成功", (Drawable) null);
        }
        CompletionBlock<InterfaceC1061780dcz> completionBlock = ((JsbInputControllerBravo) aLambdaS961S0100000_24.l0).LIZ.LIZJ;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1061780dcz.class);
        JsbInputControllerBravo jsbInputControllerBravo2 = (JsbInputControllerBravo) aLambdaS961S0100000_24.l0;
        InterfaceC1061780dcz interfaceC1061780dcz = (InterfaceC1061780dcz) xBaseModelCreateXModel;
        if (commentResponse != null && (comment2 = commentResponse.comment) != null && (jSONObject = FormatExtensionKtKt.toJSONObject(comment2)) != null) {
            map = BtmExtKt.toMap(jSONObject);
        } else {
            map = null;
        }
        interfaceC1061780dcz.setCommentModel(map);
        Pair[] pairArr = new Pair[2];
        String str2 = jsbInputControllerBravo2.LJ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("cover_image_path", str2);
        if (commentPublishParameters != null && (num = commentPublishParameters.I) != null && num.intValue() == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("is_anonymous", str);
        interfaceC1061780dcz.setExtra(MapsKt__MapsKt.mapOf(pairArr));
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        String itemID = ((JsbInputControllerBravo) aLambdaS961S0100000_24.l0).LIZ.LIZIZ.getCommentGroupData().getItemID();
        if (commentResponse != null && (comment = commentResponse.comment) != null && (cid = comment.getCid()) != null) {
            str3 = cid;
        }
        C1061950ddG.LIZ(new C1061960ddH("commentPanelJSBEvent", "publish", itemID, "success", str3, null, null, null, null, null, null, 2016));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ICommentInputManager iCommentInputManager;
        CommentInputManager commentInputManagerBuild;
        ICommentInputManager iCommentInputManager2;
        CommentInputManager commentInputManagerLJIILL;
        BravoConfig bravoConfig = (BravoConfig) obj;
        final BravoInputConfig bravoInputConfig = (BravoInputConfig) obj2;
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        Intrinsics.checkNotNullParameter(bravoInputConfig, "bravoInputConfig");
        EvaluationKeyboardActivity evaluationKeyboardActivity = (EvaluationKeyboardActivity) aLambdaS961S0100000_24.l0;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        ((EvaluationKeyboardActivity) aLambdaS961S0100000_24.l0).getClass();
        evaluationKeyboardActivity.e = commentServiceLLLL.LLJLLIL(null, new C1056130dTs(bravoConfig, bravoInputConfig), bravoInputConfig.getSceneId(), (EvaluationKeyboardActivity) aLambdaS961S0100000_24.l0);
        ICommentInputManager iCommentInputManager3 = ((EvaluationKeyboardActivity) aLambdaS961S0100000_24.l0).e;
        if (iCommentInputManager3 != null && (commentInputManagerLJIILL = iCommentInputManager3.LJIILL(new C1055260dST(bravoInputConfig))) != null) {
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_at");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_emoji");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_edit");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_image");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_video_reply");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_keyboard");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_hint");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_multi");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_photo");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_checker");
        }
        final EvaluationKeyboardActivity evaluationKeyboardActivity2 = (EvaluationKeyboardActivity) aLambdaS961S0100000_24.l0;
        ICommentInputManager iCommentInputManager4 = evaluationKeyboardActivity2.e;
        if (iCommentInputManager4 != null) {
            iCommentInputManager4.LIZJ(new OnKeyBoardService() { // from class: X.0dTo
                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void onClickPublishInternal(ClickPublishParams clickPublishParams) {
                    int length;
                    InputContent inputContent;
                    String textEmptyToast;
                    int i;
                    boolean z;
                    Intrinsics.checkNotNullParameter(clickPublishParams, "clickPublishParams");
                    CharSequence textContent = clickPublishParams.getTextContent();
                    if (textContent != null) {
                        length = textContent.length();
                    } else {
                        length = 0;
                    }
                    if (length > bravoInputConfig.getInputAreaConfig().getContentMaxCount()) {
                        DmtToast.makeNeutralToast(evaluationKeyboardActivity2, R.string.__res_0x7f110d33).show();
                        return;
                    }
                    String strValueOf = String.valueOf(clickPublishParams.getTextContent());
                    int length2 = strValueOf.length() - 1;
                    int i2 = 0;
                    boolean z2 = false;
                    while (i2 <= length2) {
                        if (!z2) {
                            i = i2;
                        } else {
                            i = length2;
                        }
                        if (Intrinsics.compare((int) strValueOf.charAt(i), 32) <= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z2) {
                            if (!z) {
                                z2 = true;
                            } else {
                                i2++;
                            }
                        } else if (!z) {
                            break;
                        } else {
                            length2--;
                        }
                    }
                    EvaluationContent content = null;
                    String textEmptyToast2 = null;
                    if (!TextUtils.isEmpty(strValueOf.subSequence(i2, length2 + 1).toString()) || ((inputContent = clickPublishParams.getInputContent()) != null && inputContent.LIZIZ())) {
                        TransmitHandler transmitHandler = new TransmitHandler();
                        QmiHandler.setName2(transmitHandler, "EvaluationKeyboardActivity$initManager$1$1_onClickPublishInternal");
                        final EvaluationKeyboardActivity evaluationKeyboardActivity3 = evaluationKeyboardActivity2;
                        transmitHandler.post(new Runnable() { // from class: X.0dTq
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                EvaluationContent content2;
                                Pair[] pairArr = new Pair[2];
                                pairArr[0] = TuplesKt.to("subEventType", 2);
                                PortraitEvaluationKeyboardFragmentPanel portraitEvaluationKeyboardFragmentPanel = evaluationKeyboardActivity3.f;
                                if (portraitEvaluationKeyboardFragmentPanel != null) {
                                    content2 = portraitEvaluationKeyboardFragmentPanel.getContent();
                                } else {
                                    content2 = null;
                                }
                                pairArr[1] = TuplesKt.to("evaluation_data", EvaluationKeyboardHelper.LIZJ(content2));
                                EvaluationKeyboardHelper.LIZLLL(4, MapsKt__MapsKt.mapOf(pairArr));
                            }
                        });
                        PortraitEvaluationKeyboardFragmentPanel portraitEvaluationKeyboardFragmentPanel = evaluationKeyboardActivity2.f;
                        if (portraitEvaluationKeyboardFragmentPanel != null) {
                            content = portraitEvaluationKeyboardFragmentPanel.getContent();
                        }
                        EventBusWrapper.post(new C1051100dLl(17, content));
                        return;
                    }
                    EvaluationExtraConfig evaluationExtraConfig = bravoInputConfig.getEvaluationExtraConfig();
                    if (evaluationExtraConfig != null && (textEmptyToast = evaluationExtraConfig.getTextEmptyToast()) != null && textEmptyToast.length() == 0) {
                        textEmptyToast2 = evaluationKeyboardActivity2.getString(R.string.__res_0x7f1115f5);
                    } else {
                        EvaluationExtraConfig evaluationExtraConfig2 = bravoInputConfig.getEvaluationExtraConfig();
                        if (evaluationExtraConfig2 != null) {
                            textEmptyToast2 = evaluationExtraConfig2.getTextEmptyToast();
                        }
                    }
                    DmtToast.makeNeutralToast(evaluationKeyboardActivity2, textEmptyToast2).show();
                }
            });
        }
        EvaluationKeyboardActivity evaluationKeyboardActivity3 = (EvaluationKeyboardActivity) aLambdaS961S0100000_24.l0;
        C1056150dTu c1056150dTu = evaluationKeyboardActivity3.c;
        if (c1056150dTu != null && (iCommentInputManager2 = evaluationKeyboardActivity3.e) != null) {
            iCommentInputManager2.LIZJ(new C1056140dTt(c1056150dTu));
        }
        ICommentInputManager iCommentInputManager5 = ((EvaluationKeyboardActivity) aLambdaS961S0100000_24.l0).e;
        if (iCommentInputManager5 != null && (commentInputManagerBuild = iCommentInputManager5.build()) != null) {
            commentInputManagerBuild.LIZLLL(9);
        }
        String sendBtnText = bravoInputConfig.getSendBtnText();
        if (sendBtnText != null && (iCommentInputManager = ((EvaluationKeyboardActivity) aLambdaS961S0100000_24.l0).e) != null) {
            iCommentInputManager.LIZIZ(sendBtnText);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        ICommentInputManager iCommentInputManager;
        CommentInputManager commentInputManagerBuild;
        CommentInputManager commentInputManagerLJIILL;
        BravoConfig bravoConfig = (BravoConfig) obj;
        final BravoInputConfig bravoInputConfig = (BravoInputConfig) obj2;
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        Intrinsics.checkNotNullParameter(bravoInputConfig, "bravoInputConfig");
        C1056170dTw c1056170dTw = (C1056170dTw) aLambdaS961S0100000_24.l0;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        ((C1056170dTw) aLambdaS961S0100000_24.l0).getClass();
        c1056170dTw.f = commentServiceLLLL.LLJLLIL(null, new C1056130dTs(bravoConfig, bravoInputConfig), bravoInputConfig.getSceneId(), ((C1056170dTw) aLambdaS961S0100000_24.l0).d);
        ICommentInputManager iCommentInputManager2 = ((C1056170dTw) aLambdaS961S0100000_24.l0).f;
        if (iCommentInputManager2 != null && (commentInputManagerLJIILL = iCommentInputManager2.LJIILL(new C1055260dST(bravoInputConfig))) != null) {
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_at");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_emoji");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_edit");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_image");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_video_reply");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_keyboard");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_hint");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_multi");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_photo");
            commentInputManagerLJIILL.LJIIJ(null, "commentInputManager_checker");
        }
        final C1056170dTw c1056170dTw2 = (C1056170dTw) aLambdaS961S0100000_24.l0;
        ICommentInputManager iCommentInputManager3 = c1056170dTw2.f;
        if (iCommentInputManager3 != null) {
            iCommentInputManager3.LIZJ(new OnKeyBoardService() { // from class: X.0dTp
                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void onClickPublishInternal(ClickPublishParams clickPublishParams) {
                    int length;
                    EvaluationContent content;
                    Intrinsics.checkNotNullParameter(clickPublishParams, "clickPublishParams");
                    CharSequence textContent = clickPublishParams.getTextContent();
                    if (textContent != null) {
                        length = textContent.length();
                    } else {
                        length = 0;
                    }
                    if (length > bravoInputConfig.getInputAreaConfig().getContentMaxCount()) {
                        DmtToast.makeNeutralToast(c1056170dTw2.getContext(), R.string.__res_0x7f110d33).show();
                        return;
                    }
                    C1056170dTw c1056170dTw3 = c1056170dTw2;
                    PortraitEvaluationKeyboardFragmentPanel portraitEvaluationKeyboardFragmentPanel = c1056170dTw3.g;
                    EvaluationContent content2 = null;
                    if (portraitEvaluationKeyboardFragmentPanel != null) {
                        content = portraitEvaluationKeyboardFragmentPanel.getContent();
                    } else {
                        content = null;
                    }
                    EvaluationKeyboardHelper.LJ(4, "sendevent", MapsKt__MapsKt.mapOf(TuplesKt.to("subEventType", 2), TuplesKt.to("evaluation_data", C779370Uay.LIZ(EvaluationKeyboardHelper.LIZJ(content)))), c1056170dTw3.h);
                    PortraitEvaluationKeyboardFragmentPanel portraitEvaluationKeyboardFragmentPanel2 = c1056170dTw2.g;
                    if (portraitEvaluationKeyboardFragmentPanel2 != null) {
                        content2 = portraitEvaluationKeyboardFragmentPanel2.getContent();
                    }
                    EventBusWrapper.post(new C1051100dLl(17, content2));
                    c1056170dTw2.getClass();
                }
            });
        }
        ((C1056170dTw) aLambdaS961S0100000_24.l0).getClass();
        ICommentInputManager iCommentInputManager4 = ((C1056170dTw) aLambdaS961S0100000_24.l0).f;
        if (iCommentInputManager4 != null && (commentInputManagerBuild = iCommentInputManager4.build()) != null) {
            commentInputManagerBuild.LIZLLL(9);
        }
        String sendBtnText = bravoInputConfig.getSendBtnText();
        if (sendBtnText != null && (iCommentInputManager = ((C1056170dTw) aLambdaS961S0100000_24.l0).f) != null) {
            iCommentInputManager.LIZIZ(sendBtnText);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        List<C1034140cuP> list;
        C1034140cuP struct = (C1034140cuP) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (zBooleanValue) {
            System.currentTimeMillis();
        }
        String strLIZ = struct.LIZ();
        String strValueOf = String.valueOf(struct.LIZJ());
        Pair[] pairArr = new Pair[2];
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
        C1866710yZG.LJFF("msg_box_detail_click", MapsKt__MapsKt.mutableMapOf(pairArr));
        GeneralNoticeTypeAdapter generalNoticeTypeAdapter = ((GeneralNoticeTypeListUI) aLambdaS961S0100000_24.l0).adapter;
        if (generalNoticeTypeAdapter != null) {
            generalNoticeTypeAdapter.d = struct;
            generalNoticeTypeAdapter.notifyDataSetChanged();
        }
        GeneralNoticeTypeAdapter generalNoticeTypeAdapter2 = ((GeneralNoticeTypeListUI) aLambdaS961S0100000_24.l0).adapter;
        if (generalNoticeTypeAdapter2 != null) {
            generalNoticeTypeAdapter2.notifyDataSetChanged();
        }
        GeneralNoticeTypeAdapter generalNoticeTypeAdapter3 = ((GeneralNoticeTypeListUI) aLambdaS961S0100000_24.l0).adapter;
        if (generalNoticeTypeAdapter3 != null && (list = generalNoticeTypeAdapter3.c) != null) {
            int iIndexOf = ((ArrayList) list).indexOf(struct);
            RecyclerView recyclerView = ((GeneralNoticeTypeListUI) aLambdaS961S0100000_24.l0).noticeTypeListRv;
            if (recyclerView != null) {
                recyclerView.smoothScrollToPosition(iIndexOf);
            }
        }
        IGeneralNoticeContentApi iGeneralNoticeContentApi = ((GeneralNoticeTypeListUI) aLambdaS961S0100000_24.l0).getIGeneralNoticeContentApi();
        if (iGeneralNoticeContentApi != null) {
            iGeneralNoticeContentApi.switchNoticeType(struct);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        Fragment fragment;
        InterfaceC1039280d2h interfaceC1039280d2h;
        Comment comment = (Comment) obj;
        CommentItemViewState commentItem = (CommentItemViewState) obj2;
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(commentItem, "commentItem");
        C1040240d4F c1040240d4F = (C1040240d4F) ((TranslateStateComponent) aLambdaS961S0100000_24.l0).LJI.getValue();
        Context context = ((TranslateStateComponent) aLambdaS961S0100000_24.l0).LJIIIZ();
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ((TranslateStateComponent) aLambdaS961S0100000_24.l0);
        String strLIZIZ = null;
        if (vHSharedDataComponentLIZIZ != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) != null) {
            fragment = interfaceC1039280d2h.getFragment();
        } else {
            fragment = null;
        }
        String language = C1570550qra.LIZ();
        ALambdaS961S0100000_24 aLambdaS961S0100000_242 = new ALambdaS961S0100000_24((TranslateStateComponent) aLambdaS961S0100000_24.l0, 11);
        c1040240d4F.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(language, "language");
        TranslateStatus translateStatus = TranslateStatus.NOT_TRANSLATE;
        if (!C1042140d7J.LJIL(commentItem, translateStatus) && !C1042140d7J.LJIL(commentItem, TranslateStatus.TRANSLATE_ERROR)) {
            if (C1042140d7J.LJIL(commentItem, TranslateStatus.TRANSLATED_HIDE) && !TextUtils.isEmpty(commentItem.LIZIZ().LIZLLL())) {
                TranslateStatus translateStatus2 = TranslateStatus.TRANSLATED_SHOW;
                C1042140d7J.LJJI(commentItem, translateStatus2);
                aLambdaS961S0100000_242.invoke(translateStatus2, comment);
            } else if (C1042140d7J.LJIL(commentItem, TranslateStatus.TRANSLATING)) {
                Disposable disposable = c1040240d4F.LIZ;
                if (disposable != null && !disposable.isDisposed()) {
                    disposable.dispose();
                }
                C1042140d7J.LJJI(commentItem, translateStatus);
                aLambdaS961S0100000_242.invoke(translateStatus, comment);
            }
            return Unit.INSTANCE;
        }
        TranslateStatus translateStatus3 = TranslateStatus.TRANSLATING;
        C1042140d7J.LJJI(commentItem, translateStatus3);
        aLambdaS961S0100000_242.invoke(translateStatus3, comment);
        if (!NetworkUtils.isNetworkAvailable(context)) {
            DmtToast.makeNeutralToast(context, R.string.network_unavailable).show();
            TranslateStatus translateStatus4 = TranslateStatus.TRANSLATE_ERROR;
            C1042140d7J.LJJI(commentItem, translateStatus4);
            aLambdaS961S0100000_242.invoke(translateStatus4, comment);
        } else if (!TextUtils.isEmpty(comment.getCid())) {
            Disposable disposable2 = c1040240d4F.LIZ;
            if (disposable2 != null && !disposable2.isDisposed()) {
                disposable2.dispose();
            }
            IRetrofit iRetrofit = CommentApi.LIZ;
            String cid = comment.getCid();
            if (cid == null) {
                cid = "";
            }
            String text = comment.getText();
            List<TextExtraStruct> textExtra = comment.getTextExtra();
            if (textExtra != null) {
                strLIZIZ = C399680Ff1.LIZIZ(textExtra);
            }
            Disposable disposableSubscribe = ((CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class)).commentTranslate(cid, language, text, strLIZIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnDispose(new AActionS587S0100000_24(commentItem, 1)).subscribe(new AConsumerS111S0100000_24(new ALambdaS247S0300000_24(commentItem, (CommentItemViewState) aLambdaS961S0100000_242, (Function2<? super TranslateStatus, ? super Comment, Unit>) comment, (Comment) 7), 5), new AConsumerS111S0100000_24(new ALambdaS247S0300000_24(commentItem, (CommentItemViewState) aLambdaS961S0100000_242, (Function2<? super TranslateStatus, ? super Comment, Unit>) comment, (Comment) 8), 5));
            c1040240d4F.LIZ = disposableSubscribe;
            if (disposableSubscribe != null) {
                C03WC.LIZIZ(disposableSubscribe, fragment);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS961S0100000_24 r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS961S0100000_24.invoke$21(kotlin.jvm.internal.ALambdaS961S0100000_24, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String str;
        View view;
        int iIntValue = ((Number) obj).intValue();
        String closeType = (String) obj2;
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        InterfaceC1057080dVP interfaceC1057080dVPLJJIIJZLJL = ((CommentPageModule) aLambdaS961S0100000_24.l0).LJJIIJZLJL();
        if (interfaceC1057080dVPLJJIIJZLJL != null) {
            interfaceC1057080dVPLJJIIJZLJL.at(iIntValue);
        }
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue == 3) {
                    ((CommentPageModule) aLambdaS961S0100000_24.l0).LJJIIZI();
                    ((CommentPageModule) aLambdaS961S0100000_24.l0).LJJIJ();
                }
            } else {
                CommentPageModule commentPageModule = (CommentPageModule) aLambdaS961S0100000_24.l0;
                commentPageModule.LJJIIZI();
                commentPageModule.LJJIJ();
            }
        } else {
            Pair[] pairArr = new Pair[2];
            if (C1066960dlL.LIZ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[0] = TuplesKt.to("is_fullscreen", str);
            Object obj3 = ((CommentPageModule) aLambdaS961S0100000_24.l0).e.LIZIZ.getExtra().get("search_show_comment_style");
            String str2 = null;
            if (!(obj3 instanceof Integer)) {
                obj3 = null;
            }
            pairArr[1] = TuplesKt.to("search_show_comment_style", String.valueOf(obj3));
            Map<String, String> extraInfo = MapsKt__MapsKt.mapOf(pairArr);
            CommentListState commentListState = new CommentListState(2);
            CommentRoot<?> commentRoot = ((CommentPageModule) aLambdaS961S0100000_24.l0).e.LIZ;
            if (commentRoot != null) {
                str2 = commentRoot.LIZ;
            }
            commentListState.LIZJ = str2;
            commentListState.LIZLLL = str2;
            commentListState.LJFF = closeType;
            FragmentActivity fragmentActivity = ((CommentPageModule) aLambdaS961S0100000_24.l0).e.LIZJ;
            if (fragmentActivity != null) {
                fragmentActivity.hashCode();
            }
            Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
            commentListState.LJI = extraInfo;
            C1057130dVU.LIZ(commentListState);
        }
        ImmerseFullWrapper immerseFullWrapper = ((CommentPageModule) aLambdaS961S0100000_24.l0).e.LJFF;
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                immerseFullWrapper.getClass();
            } else {
                if (immerseFullWrapper.LJFF) {
                    ImmerseFullWrapper.LJIIIZ(immerseFullWrapper);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageHide ");
                sb.append(immerseFullWrapper.LJII);
                sb.append(" isFullScreen ");
                sb.append(immerseFullWrapper.LJFF);
                sb.append(" mLastHeight ");
                sb.append(immerseFullWrapper.LIZIZ);
                sb.append(' ');
                C1053000dOp.LJI(StringBuilderCache.release(sb));
                if (immerseFullWrapper.LJII) {
                    ObjectAnimator objectAnimator = immerseFullWrapper.LJIIIIZZ;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                    }
                    immerseFullWrapper.LJII = false;
                }
                boolean z = immerseFullWrapper.LJFF;
                if (z) {
                    if (immerseFullWrapper.LIZIZ > 0) {
                        if (C1058120dX5.LIZIZ()) {
                            view = immerseFullWrapper.LJIIZILJ;
                        } else {
                            view = immerseFullWrapper.LJIILLIIL;
                        }
                        C1044620dBJ.LJJJLL(view, immerseFullWrapper.LIZIZ);
                    }
                    immerseFullWrapper.LJIIIIZZ(false, true);
                }
                immerseFullWrapper.LIZ.xV(new C1057160dVX(z));
            }
        } else {
            immerseFullWrapper.LJIIIZ = true;
            ((C1058100dX3) immerseFullWrapper.LJIILJJIL.getValue()).LIZ();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPanelHideAnimate ");
        sb2.append(immerseFullWrapper.LJII);
        sb2.append(" isFullScreen ");
        sb2.append(immerseFullWrapper.LJFF);
        sb2.append(" mLastHeight ");
        sb2.append(immerseFullWrapper.LIZIZ);
        sb2.append(' ');
        C1053000dOp.LJI(StringBuilderCache.release(sb2));
        return Integer.valueOf(((CommentPageModule) aLambdaS961S0100000_24.l0).e.LIZIZ.getHideStyle());
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        String enterFrom;
        C1029800cnP data = (C1029800cnP) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        C1099404Bp c1099404Bp = (C1099404Bp) aLambdaS961S0100000_24.l0;
        Context context = c1099404Bp.LIZIZ;
        String strLIZJ = data.LIZJ();
        Aweme aweme = c1099404Bp.LJFF;
        if (aweme != null) {
            ProductEntranceShowEvent productEntranceShowEvent = new ProductEntranceShowEvent(0);
            productEntranceShowEvent.LJFF = aweme.getAuthorUid();
            FeedParam feedParam = c1099404Bp.LIZLLL;
            String previousPage = null;
            if (feedParam != null) {
                enterFrom = feedParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            productEntranceShowEvent.LJIIIIZZ = enterFrom;
            FeedParam feedParam2 = c1099404Bp.LIZLLL;
            if (feedParam2 != null) {
                previousPage = feedParam2.getPreviousPage();
            }
            productEntranceShowEvent.LJIILLIIL = previousPage;
            productEntranceShowEvent.LJIIIZ = Integer.valueOf(aweme.getFollowStatus());
            productEntranceShowEvent.LJ = aweme.getAid();
            productEntranceShowEvent.LJFF = aweme.getAuthorUid();
            productEntranceShowEvent.LJIIZILJ = strLIZJ;
            productEntranceShowEvent.LJIILL = "video_cart_tag";
            productEntranceShowEvent.LJJII = String.valueOf(iIntValue);
            productEntranceShowEvent.LJJJJ = aweme.getRequestId();
            productEntranceShowEvent.LJJJI = aweme.recommendInfo;
            productEntranceShowEvent.LJJJJJ = C1026510ci6.LIZ(aweme);
            C1994307ko.b.getClass();
            JSONObject jSONObjectLJ = C1027390cjW.LJ(C562730LvQ.LIZ(context).getEcParams());
            if (jSONObjectLJ != null) {
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObjectLJ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObjectLJ.optString(next));
                }
                productEntranceShowEvent.LJJJJLI = map;
            }
            HashMap map2 = new HashMap();
            map2.put("aweme_type", String.valueOf(aweme.getAwemeType()));
            productEntranceShowEvent.LIZ(map2);
            C1994307ko.b.getClass();
            JSONObject jSONObjectLJ2 = C1027390cjW.LJ(C562730LvQ.LIZ(context).getTracker());
            if (jSONObjectLJ2 != null) {
                if (jSONObjectLJ2.has("outflow_order")) {
                    productEntranceShowEvent.LJJIJIIJIL = jSONObjectLJ2.optString("outflow_order");
                }
                if (jSONObjectLJ2.has("recommend_info")) {
                    productEntranceShowEvent.LJJJI = jSONObjectLJ2.optString("recommend_info");
                }
                if (jSONObjectLJ2.has("inflow_order")) {
                    productEntranceShowEvent.LJJIJIL = jSONObjectLJ2.optString("inflow_order");
                }
                if (jSONObjectLJ2.has("tab_id")) {
                    productEntranceShowEvent.LJJIJL = jSONObjectLJ2.optString("tab_id");
                }
                if (jSONObjectLJ2.has("click_order")) {
                    productEntranceShowEvent.LJJIL = jSONObjectLJ2.optString("click_order");
                }
                if (jSONObjectLJ2.has("draw_order")) {
                    productEntranceShowEvent.LJJIZ = jSONObjectLJ2.optString("draw_order");
                }
                if (jSONObjectLJ2.has("entrance_type")) {
                    productEntranceShowEvent.LJJIJLIJ = jSONObjectLJ2.optString("entrance_type");
                }
                if (jSONObjectLJ2.has("resource_id")) {
                    productEntranceShowEvent.LJJJIL = jSONObjectLJ2.optString("resource_id");
                }
            }
            productEntranceShowEvent.LJJJJI = UGCMonitor.TYPE_VIDEO;
            productEntranceShowEvent.LJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS961S0100000_24 aLambdaS961S0100000_24, Object obj, Object obj2) {
        boolean z;
        String conversationId;
        String groupTypeMob;
        String statusMsg;
        CheckMsgInfo checkMsgInfoLIZ;
        String conversationId2;
        String groupTypeMob2;
        String groupTypeMob3;
        String conversationName;
        Map mapMapOf;
        String conversationId3;
        String conversationId4;
        Long lValueOf;
        String conversationName2;
        final IMConversation iMConversation = (IMConversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        if (c1835810xlQ != null && c1835810xlQ.LIZIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        String groupTypeMob4 = null;
        if (z && c1835810xlQ.LIZ == 0) {
            IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
            if (iMConversation != null) {
                conversationId2 = iMConversation.getConversationId();
            } else {
                conversationId2 = null;
            }
            CreateNewGroupInputBottomSheetDialog createNewGroupInputBottomSheetDialog = (CreateNewGroupInputBottomSheetDialog) aLambdaS961S0100000_24.l0;
            String str = createNewGroupInputBottomSheetDialog.mEnterMethod;
            String str2 = createNewGroupInputBottomSheetDialog.mEnterFrom;
            if (iMConversation != null) {
                groupTypeMob2 = iMConversation.getGroupTypeMob();
                groupTypeMob3 = iMConversation.getGroupTypeMob();
            } else {
                groupTypeMob2 = null;
                groupTypeMob3 = null;
            }
            HashMap<String, String> map = ((CreateNewGroupInputBottomSheetDialog) aLambdaS961S0100000_24.l0).mobExtra;
            if (map != null) {
                if (iMConversation == null || (conversationName2 = iMConversation.getConversationName()) == null) {
                    conversationName2 = "";
                }
                map.put("group_name", conversationName2);
                mapMapOf = map;
            } else {
                if (iMConversation != null) {
                    conversationName = iMConversation.getConversationName();
                } else {
                    conversationName = null;
                }
                mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("group_name", String.valueOf(conversationName)));
            }
            iGroupServiceLIZLLL.LJIILL(conversationId2, true, str, str2, groupTypeMob2, groupTypeMob3, mapMapOf);
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            if (iMConversation != null) {
                conversationId3 = iMConversation.getConversationId();
            } else {
                conversationId3 = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId3);
            CreateNewGroupInputBottomSheetDialog createNewGroupInputBottomSheetDialog2 = (CreateNewGroupInputBottomSheetDialog) aLambdaS961S0100000_24.l0;
            C1070370dqq c1070370dqq = new C1070370dqq();
            if (iMConversation != null) {
                conversationId4 = iMConversation.getConversationId();
            } else {
                conversationId4 = null;
            }
            c1070370dqq.LIZJ = conversationId4;
            if (iMConversation != null) {
                lValueOf = Long.valueOf(iMConversation.getConversationShortId());
            } else {
                lValueOf = null;
            }
            c1070370dqq.LIZLLL = lValueOf;
            if (iMConversation != null) {
                groupTypeMob4 = iMConversation.getConversationName();
            }
            c1070370dqq.LJ = groupTypeMob4;
            c1070370dqq.LJFF = ConversationExtKt.LJJJJ(conversationLJII);
            createNewGroupInputBottomSheetDialog2.callbackStatus = c1070370dqq;
            ((CreateNewGroupInputBottomSheetDialog) aLambdaS961S0100000_24.l0).dismissAllowingStateLoss();
            if (((CreateNewGroupInputBottomSheetDialog) aLambdaS961S0100000_24.l0).mEnterChat) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CreateNewGroupInputBottomSheetDialog$onViewCreated$3$2$1_invoke");
                final CreateNewGroupInputBottomSheetDialog createNewGroupInputBottomSheetDialog3 = (CreateNewGroupInputBottomSheetDialog) aLambdaS961S0100000_24.l0;
                transmitHandler.post(new Runnable() { // from class: X.0Fe2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String conversationId5;
                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                        Context context = createNewGroupInputBottomSheetDialog3.getContext();
                        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                        IMConversation iMConversation2 = iMConversation;
                        if (iMConversation2 != null) {
                            conversationId5 = iMConversation2.getConversationId();
                        } else {
                            conversationId5 = null;
                        }
                        c0lkr.LIZLLL = conversationId5;
                        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                        businessExtra.setEnterChatCreateGroupType("100");
                        c0lkr.LJIIIIZZ = businessExtra;
                        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
                    }
                });
            }
        } else {
            IGroupService iGroupServiceLIZLLL2 = C1754270vdu.LIZLLL();
            if (iMConversation != null) {
                conversationId = iMConversation.getConversationId();
            } else {
                conversationId = null;
            }
            CreateNewGroupInputBottomSheetDialog createNewGroupInputBottomSheetDialog4 = (CreateNewGroupInputBottomSheetDialog) aLambdaS961S0100000_24.l0;
            String str3 = createNewGroupInputBottomSheetDialog4.mEnterMethod;
            String str4 = createNewGroupInputBottomSheetDialog4.mEnterFrom;
            if (iMConversation != null) {
                groupTypeMob = iMConversation.getGroupTypeMob();
                groupTypeMob4 = iMConversation.getGroupTypeMob();
            } else {
                groupTypeMob = null;
            }
            iGroupServiceLIZLLL2.LJIILL(conversationId, false, str3, str4, groupTypeMob, groupTypeMob4, ((CreateNewGroupInputBottomSheetDialog) aLambdaS961S0100000_24.l0).mobExtra);
            ((TextView) ((CreateNewGroupInputBottomSheetDialog) aLambdaS961S0100000_24.l0)._$_findCachedViewById(R.id.ev__res_0x7f0a23e8)).setEnabled(true);
            Context context = ((CreateNewGroupInputBottomSheetDialog) aLambdaS961S0100000_24.l0).getContext();
            if (c1835810xlQ == null || (checkMsgInfoLIZ = c1835810xlQ.LIZ()) == null || (statusMsg = checkMsgInfoLIZ.getStatusMsg()) == null) {
                statusMsg = "创建失败，请稍后再试";
            }
            C1745020vOz.LJIIIIZZ(context, statusMsg, 0, 12);
        }
        return Unit.INSTANCE;
    }
}
