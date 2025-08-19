package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel;

import X.C00DG;
import X.C0FQE;
import X.C0K0L;
import X.C1032810csG;
import X.C1382170lxk;
import X.C1711330uWe;
import X.C1712660uYn;
import X.C1718590uiM;
import X.C1718790uig;
import X.C1718820uij;
import X.C1719050uj6;
import X.C1719280ujT;
import X.C1720520ulT;
import X.C1720620uld;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C1724530urw;
import X.C1724620us5;
import X.C1728220uxt;
import X.C1730840v27;
import X.C1734480v7z;
import X.C1734510v82;
import X.C1734520v83;
import X.C1734560v87;
import X.C1734610v8C;
import X.C1734640v8F;
import X.C1734650v8G;
import X.C1734700v8L;
import X.C1734760v8R;
import X.C1734910v8g;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737160vCJ;
import X.C1737240vCR;
import X.C1737540vCv;
import X.C1739000vFH;
import X.C1739040vFL;
import X.C1743650vMm;
import X.C1751100vYn;
import X.C1754620veT;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20553215Nv;
import X.C2348771Gq8;
import X.C535780Kt3;
import X.C558270LoE;
import X.C568870MCs;
import X.C568890MCu;
import X.InterfaceC1120380f9V;
import X.InterfaceC1216830hf4;
import X.InterfaceC1709380uTV;
import X.InterfaceC1709990uUU;
import X.InterfaceC1715960ue7;
import X.InterfaceC1717710ugw;
import X.InterfaceC1722550uok;
import X.InterfaceC1722610uoq;
import X.InterfaceC1728110uxi;
import X.InterfaceC1734540v85;
import X.InterfaceC1734660v8H;
import X.InterfaceC1734670v8I;
import X.InterfaceC1734730v8O;
import X.InterfaceC1734870v8c;
import X.InterfaceC1734890v8e;
import X.InterfaceC1740010vGu;
import X.InterfaceC1742080vKF;
import X.InterfaceC2348781Gq9;
import X.InterfaceC580460Miv;
import Y.ACallableS127S0200000_34;
import Y.ACallableS421S0100000_34;
import Y.AConsumerS106S0100000_19;
import Y.AObjectS157S0100000_19;
import Y.AObjectS171S0100000_34;
import Y.AObjectS315S0100000_24;
import Y.AUListenerS7S0102000_34;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.emojichoose.BgColorParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParamsBuild;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.event.PanelHeightMode;
import com.ss.android.ugc.aweme.emoji.experiment.AIEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.IMEmojiPanelHeightSetting;
import com.ss.android.ugc.aweme.emoji.experiment.IMEnableEmojiPanelUp;
import com.ss.android.ugc.aweme.emoji.experiment.ImAIEmojiExp;
import com.ss.android.ugc.aweme.emoji.experiment.ImCloneXEmojiExperiment;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.abtest.ABFormatComponentReduceExp;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ABIMIMExperienceOptTrack;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioEmojiPlayHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.OneReservationDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.RefPanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.model.GifReplyBean;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.InputFeaturePanelFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch.GifSearchResultViewModel;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightInteractiveEmojiSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.experiment.ImStrangerDetailOptSetting;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoShareTaskInfo;
import com.ss.android.ugc.aweme.im.service.sub.emoji.XEmojiBiz;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS102S0110000_34;
import kotlin.jvm.internal.ALambdaS123S0201000_34;
import kotlin.jvm.internal.ALambdaS178S0101000_34;
import kotlin.jvm.internal.ALambdaS210S1100000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class InputPanelUI extends RipsUI<InputPanelLogic, C1719050uj6> implements PanelApi, InterfaceC1734660v8H, InterfaceC1722550uok {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1734640v8F Companion;
    public final String TAG_EMOJI;
    public final MutableLiveData<Integer> _panelTypeEvent;
    public final InterfaceC1715960ue7 actionParam;
    public final ReadOnlyProperty aiCommonServiceLogic$delegate;
    public AIEmojiRouteParam aiEmojiParam;
    public final Lazy audioHelper$delegate;
    public final ReadOnlyProperty bottomRipsApi$delegate;
    public final ReadOnlyProperty chatPadServiceLogic$delegate;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public final ReadOnlyProperty chatScreenSizeLogic$delegate;
    public int curPanelType;
    public IEmojiChoosePanel emojiChoosePanel;
    public InterfaceC1740010vGu emojiPanelContainerBridge;
    public InterfaceC1742080vKF emojiPanelTabChangeListener;
    public View emotionPanel;
    public final Observer<Pair<C1734760v8R, Boolean>> gifSearchResultObserver;
    public final Lazy gifSearchResultViewModel$delegate;
    public boolean hasConsumeTaskInfo;
    public boolean hasRefPanel;
    public final ReadOnlyProperty idleTipsApi$delegate;
    public C1718590uiM inputAnswerPanel;
    public final ReadOnlyProperty inputApi$delegate;
    public final ReadOnlyProperty inputDrawerApi$delegate;
    public SoftInputResizeFuncLayoutView inputPanelView;
    public final Observer<Boolean> isSendPanelOpenedLiveData_observe;
    public boolean isShowSoftKeyboardWhenClickMultiPanel;
    public final ReadOnlyProperty listApi$delegate;
    public final ReadOnlyProperty listUIApi$delegate;
    public final InputPanelParams mInputPanelParams;
    public final SessionInfo mSessionInfo;
    public final ReadOnlyProperty msgEditServiceLogic$delegate;
    public View multiPanelllv;
    public InterfaceC1734540v85 multiTypeInputPanel;
    public List<InterfaceC1734660v8H> panelChangeListeners;
    public View panelPopSqueezeView;
    public final LiveData<Integer> panelTypeEvent;
    public final ReadOnlyProperty quickReplyApi$delegate;
    public RecyclerView recyclerView;
    public final ReadOnlyProperty refMsgApi$delegate;
    public final ReadOnlyProperty refPanelApi$delegate;
    public long resourceId;
    public final RipsPanelChannelCompatible ripsPanelCompatible;
    public final MutableLiveData<BaseEmoji> sendEmojiEvent;
    public ViewTreeObserver.OnGlobalLayoutListener tempGlobalLayoutListener;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;
    public final List<Function0<Unit>> waitInstallBlock;

    /* renamed from: getActionParam, reason: collision with other method in class */
    public InterfaceC1715960ue7 mo870getActionParam() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1723;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final void initConsecutiveMock() {
        C1737540vCv.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi, X.InterfaceC1728900uyz
    public int getPanelType() {
        return this.curPanelType;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public LiveData<Integer> getPanelTypeEvent() {
        return this.panelTypeEvent;
    }

    public final RipsPanelChannelCompatible getRipsPanelCompatible() {
        return this.ripsPanelCompatible;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public MutableLiveData<BaseEmoji> getSendEmojiEvent() {
        return this.sendEmojiEvent;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
    }

    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        mo870getActionParam();
        return null;
    }

    private final AICommonServiceLogic getAiCommonServiceLogic() {
        return (AICommonServiceLogic) this.aiCommonServiceLogic$delegate.getValue(this, $$delegatedProperties[11]);
    }

    private final ChatBottomApi getBottomRipsApi() {
        return (ChatBottomApi) this.bottomRipsApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final ChatPadServiceLogic getChatPadServiceLogic() {
        return (ChatPadServiceLogic) this.chatPadServiceLogic$delegate.getValue(this, $$delegatedProperties[14]);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[8]);
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[10]);
    }

    private final ChatScreenSizeLogic getChatScreenSizeLogic() {
        return (ChatScreenSizeLogic) this.chatScreenSizeLogic$delegate.getValue(this, $$delegatedProperties[13]);
    }

    private final GifSearchResultViewModel getGifSearchResultViewModel() {
        return (GifSearchResultViewModel) this.gifSearchResultViewModel$delegate.getValue();
    }

    private final IdleTipsApi getIdleTipsApi() {
        return (IdleTipsApi) this.idleTipsApi$delegate.getValue(this, $$delegatedProperties[7]);
    }

    private final ListApi getListUIApi() {
        return (ListApi) this.listUIApi$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final RefPanelApi getRefPanelApi() {
        return (RefPanelApi) this.refPanelApi$delegate.getValue(this, $$delegatedProperties[15]);
    }

    private final SingleUserInfoServiceLogic getUserInfoServiceLogic() {
        return (SingleUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[12]);
    }

    public final C1751100vYn getAudioHelper() {
        return (C1751100vYn) this.audioHelper$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public IEmojiChoosePanel getEmojiChoosePanel() {
        return (IEmojiChoosePanel) C1718790uig.LIZ(this, new ALambdaS865S0100000_34(this, 296));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public View getEmojiPanelView() {
        return (View) C1718790uig.LIZ(this, new ALambdaS865S0100000_34(this, 297));
    }

    public final String getEnterFrom() {
        if (this.mSessionInfo.getLoadingByHalfScreen()) {
            return "chat_half";
        }
        return "chat";
    }

    public final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InputDrawerApi getInputDrawerApi() {
        return (InputDrawerApi) this.inputDrawerApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final ListLogicApi getListApi() {
        return (ListLogicApi) this.listApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final MsgEditServiceLogic getMsgEditServiceLogic() {
        return (MsgEditServiceLogic) this.msgEditServiceLogic$delegate.getValue(this, $$delegatedProperties[9]);
    }

    public final QuickReplyApi getQuickReplyApi() {
        return (QuickReplyApi) this.quickReplyApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final RefMsgApi getRefMsgApi() {
        return (RefMsgApi) this.refMsgApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0uj6] */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1719050uj6 initialState() {
        return new State() { // from class: X.0uj6
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public Boolean isKeyBoardNoneSwitch() {
        return (Boolean) C1718790uig.LIZ(this, new ALambdaS865S0100000_34(this, 299));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public boolean isPanelLift() {
        int i = this.curPanelType;
        if (i == -2 || i == 2 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public boolean landingToCloneXTab() {
        C1718790uig.LIZ(this, new ALambdaS865S0100000_34(this, 300));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public InterfaceC1216830hf4 onKeyBoardAnimator() {
        return (InterfaceC1216830hf4) C1718790uig.LIZ(this, new ALambdaS865S0100000_34(this, 302));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public void switchPanelNoneDependOnCurrentPanel() {
        C1718790uig.LIZ(this, new ALambdaS865S0100000_34(this, 304));
    }

    public void observeEmojiSearch() {
        ((LiveData) getGifSearchResultViewModel().f.getValue()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.gifSearchResultObserver);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public boolean onBackPressed() {
        BottomPanleAnimatorManager bottomPanleAnimatorManager;
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = this.inputPanelView;
        if (softInputResizeFuncLayoutView == null || (bottomPanleAnimatorManager = softInputResizeFuncLayoutView.b) == null || bottomPanleAnimatorManager.LJ == -1) {
            return false;
        }
        resetPanelWhenLeave("onBackPressed");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onBootFinished() {
        ChatPadServiceLogic chatPadServiceLogic;
        super.onBootFinished();
        if (this.mSessionInfo.isInPadMode() && (chatPadServiceLogic = getChatPadServiceLogic()) != null) {
            chatPadServiceLogic.LJIJI(new ALambdaS865S0100000_34(this, 301));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onStop() {
        super.onStop();
        if (this.mSessionInfo.getLoadingByFragmentInFullScreen()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getMyView().getViewTreeObserver(), this.tempGlobalLayoutListener);
        }
    }

    public final void setMutiliPanelHasRef() {
        MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row;
        InterfaceC1734540v85 interfaceC1734540v85 = this.multiTypeInputPanel;
        if ((interfaceC1734540v85 instanceof MultiTypeInputPanelWith2Row) && (multiTypeInputPanelWith2Row = (MultiTypeInputPanelWith2Row) interfaceC1734540v85) != null) {
            multiTypeInputPanelWith2Row.d.LIZLLL = this.hasRefPanel;
        }
    }

    public final void notifyMultiPanelChange() {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), this.mSessionInfo.getConversationId())) {
            InterfaceC1734540v85 interfaceC1734540v85 = this.multiTypeInputPanel;
            if (interfaceC1734540v85 != null) {
                interfaceC1734540v85.LIZJ();
                return;
            }
            return;
        }
        InterfaceC1734540v85 interfaceC1734540v852 = this.multiTypeInputPanel;
        if (interfaceC1734540v852 == null) {
            return;
        }
        interfaceC1734540v852.LIZLLL();
    }

    @Override // X.InterfaceC1734660v8H
    public void resetToTextPanel() {
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.mSessionInfo.getChatType()))) {
            InputDrawerApi inputDrawerApi = getInputDrawerApi();
            if (inputDrawerApi != null) {
                inputDrawerApi.switchInput(4, false, false);
                return;
            }
            return;
        }
        InputApi inputApi = getInputApi();
        if (inputApi == null) {
            return;
        }
        inputApi.switchInput(4, false, false);
    }

    private final void handleAIEmojiTabLanding() {
        if (!AIEmojiSetting.LIZ().LJFF()) {
            return;
        }
        Observable.fromCallable(new ACallableS421S0100000_34(this, 23)).subscribeOn(ImThreadManager.LIZLLL()).delay(100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS918S0100000_34(this, 325), 153), new AConsumerS106S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(400), 153));
    }

    private final void initShareWindowAndShareCouponListener() {
        C1719280ujT c1719280ujTLIZ;
        LiveDataComponent liveDataComponent;
        GroupChatComponent.GroupChatLiveDatas groupChatLiveDatas;
        LiveData liveData;
        if (this.mSessionInfo.isGroupChat()) {
            SessionInfo sessionInfo = this.mSessionInfo;
            Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
            if ((GroupConfigsManager.LJJLIIIIJ((GroupSessionInfo) sessionInfo) || GroupConfigsManager.LJJLIIIJILLIZJL((GroupSessionInfo) this.mSessionInfo)) && (c1719280ujTLIZ = C1711330uWe.LIZ((Context) getInjectionAware().get(FragmentActivity.class, null))) != null && (liveDataComponent = (LiveDataComponent) c1719280ujTLIZ.LJIILJJIL(GroupChatComponent.class)) != null && (groupChatLiveDatas = (GroupChatComponent.GroupChatLiveDatas) liveDataComponent.LJIJ()) != null && (liveData = (LiveData) groupChatLiveDatas.LIZIZ.getValue()) != null) {
                liveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0L(new ALambdaS918S0100000_34(this, 326)));
            }
        }
    }

    private final void observeRefPanel() {
        LiveData<C568890MCu> refPanelShowLiveData;
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = null;
        if (C568870MCs.LIZ) {
            getInjectionAware().get(Context.class, null);
            RefPanelApi refPanelApi = getRefPanelApi();
            if (refPanelApi != null && (refPanelShowLiveData = refPanelApi.getRefPanelShowLiveData()) != null) {
                refPanelShowLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0L(new ALambdaS918S0100000_34(this, 327)));
            }
        }
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            if (!C1722330uoO.LIZ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), this.mSessionInfo.getConversationId())) {
                SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = this.inputPanelView;
                if (softInputResizeFuncLayoutView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                } else {
                    softInputResizeFuncLayoutView = softInputResizeFuncLayoutView2;
                }
                softInputResizeFuncLayoutView.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
            }
        }
    }

    private final void observeUserFollowStatus() {
        MutableLiveData<IMUser> mutableLiveData;
        if (this.mSessionInfo.isSingleChat()) {
            SingleUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = null;
            if (userInfoServiceLogic != null && (mutableLiveData = userInfoServiceLogic.i) != null) {
                mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0L(new ALambdaS918S0100000_34(this, 328)));
            }
            if (ABIMExperienceOptPart1.LJIILJJIL()) {
                if (!C1722330uoO.LIZ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), this.mSessionInfo.getConversationId())) {
                    SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = this.inputPanelView;
                    if (softInputResizeFuncLayoutView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                    } else {
                        softInputResizeFuncLayoutView = softInputResizeFuncLayoutView2;
                    }
                    softInputResizeFuncLayoutView.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
                }
            }
        }
    }

    public void handlEmojiTabLanding() {
        String str;
        Integer intOrNull;
        if (DanmuEmojiSetting.LIZ().getSwitch() == 0) {
            DanmuEmojiUtil.LJIIL("switch = 0");
            return;
        }
        Map<String, String> logExtras = this.mSessionInfo.getLogExtras();
        if (logExtras != null && (str = logExtras.get("jump_sticker_type")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            final int iIntValue = intOrNull.intValue();
            DanmuEmojiUtil.LJIIL("landingEmojiTypeIfNeed");
            Task.delay(100L).continueWith(new Continuation() { // from class: X.0uyb
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    int i;
                    InputPanelUI inputPanelUI = this.a;
                    if (iIntValue != 12) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    inputPanelUI.landingEmojiTypeIfNeed(i, inputPanelUI.mSessionInfo.getEnterMethodForMob(), null);
                    DanmuEmojiUtil.LJIIL("switchPanel");
                    InputPanelUI inputPanelUI2 = this.a;
                    inputPanelUI2.switchPanel(1, inputPanelUI2.mSessionInfo.getEnterMethodForMob(), false);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        DanmuEmojiUtil.LJIIL("jump_sticker_type is null");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public boolean interceptKeyboardListener() {
        OneReservationDialog.Companion.getClass();
        if (OneReservationDialog.isShowDialog || Intrinsics.areEqual(C1734510v82.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)).a.getValue(), Boolean.TRUE) || C1734520v83.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)).a > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        IEmojiChoosePanel iEmojiChoosePanel;
        super.onResume();
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = this.inputPanelView;
        if (softInputResizeFuncLayoutView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView = null;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            BottomPanleAnimatorManager bottomPanleAnimatorManager = softInputResizeFuncLayoutView.b;
            if (bottomPanleAnimatorManager != null && bottomPanleAnimatorManager.LJ == -2) {
                EditText editText = softInputResizeFuncLayoutView.a;
                if (editText != null) {
                    editText.requestFocus();
                } else {
                    IMLog2.LIZJ(IMModuleTag.InputDrawer, "SoftInputResizeFuncLayoutView onResume editText is null");
                }
            }
        } else {
            softInputResizeFuncLayoutView.getClass();
        }
        boolean z = true;
        if (this.curPanelType == 1 && (iEmojiChoosePanel = this.emojiChoosePanel) != null) {
            iEmojiChoosePanel.onResume();
        }
        IMUser singleChatFromUser = this.mSessionInfo.getSingleChatFromUser();
        if (singleChatFromUser == null || singleChatFromUser.getFollowStatus() != 2) {
            z = false;
        }
        handleupdateElfemojiTab(z);
    }

    public final void showAnswerPanel() {
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = null;
        if (this.inputAnswerPanel == null) {
            Fragment fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = this.inputPanelView;
            if (softInputResizeFuncLayoutView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView2 = null;
            }
            this.inputAnswerPanel = new C1718590uiM(fragment, softInputResizeFuncLayoutView2, this.mSessionInfo);
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView3 = this.inputPanelView;
            if (softInputResizeFuncLayoutView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView3 = null;
            }
            C1718590uiM c1718590uiM = this.inputAnswerPanel;
            Intrinsics.checkNotNull(c1718590uiM);
            softInputResizeFuncLayoutView3.LIZIZ(8, c1718590uiM.b);
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView4 = this.inputPanelView;
            if (softInputResizeFuncLayoutView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView4 = null;
            }
            softInputResizeFuncLayoutView4.LIZ(8, this.inputAnswerPanel);
        }
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView5 = this.inputPanelView;
        if (softInputResizeFuncLayoutView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
        } else {
            softInputResizeFuncLayoutView = softInputResizeFuncLayoutView5;
        }
        softInputResizeFuncLayoutView.LIZJ(8, "showAnswerPanel", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showSearchPanel() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r4.mSessionInfo
            boolean r0 = X.C1719030uj4.LIZLLL(r0)
            r2 = 0
            if (r0 == 0) goto L1c
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r4.getInjectionAware()
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r1 = r1.get(r0, r2)
            android.content.Context r1 = (android.content.Context) r1
            r0 = 2131836590(0x7f113eae, float:1.9306351E38)
            com.bytedance.common.utility.UIUtils.displayToast(r1, r0)
            return
        L1c:
            X.0vGu r0 = r4.emojiPanelContainerBridge
            if (r0 == 0) goto L24
            java.lang.String r2 = r0.getTextFromEditText()
        L24:
            java.lang.String r0 = "search_icon"
            com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper.LJIJJ(r0, r2)
            com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel r0 = r4.emojiChoosePanel
            if (r0 == 0) goto L61
            int r1 = r4.curPanelType
            r3 = 0
            r0 = -2
            if (r1 != r0) goto L67
            r1 = -1
            java.lang.String r0 = "showSearchPanel"
            r4.switchPanel(r1, r0, r3)
        L39:
            r3 = 1
        L3a:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r4.mSessionInfo
            int r0 = r0.getChatType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp.LIZ(r0)
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi r0 = r4.getInputDrawerApi()
        L4e:
            android.text.Editable r0 = r0.getEditText()
            java.lang.String r2 = java.lang.String.valueOf(r0)
            r0 = 14
            androidx.fragment.app.FragmentManager r1 = X.C1728220uxt.LIZJ(r4, r0)
            java.lang.String r0 = "from_search_icon"
            r4.showSearchEmojiPanel(r3, r2, r0, r1)
        L61:
            return
        L62:
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi r0 = r4.getInputApi()
            goto L4e
        L67:
            if (r1 != r0) goto L3a
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI.showSearchPanel():void");
    }

    public final void tryCloseInputPanelIfNeed() {
        if (this.isShowSoftKeyboardWhenClickMultiPanel) {
            switchPanel(-2, "tryCloseInputPanelIfNeed", false);
            return;
        }
        resetPanel(0, "MULTI_PANEL", true, false);
        if (ImAbNewReportExperiment.LIZ()) {
            C1734560v87 c1734560v87 = new C1734560v87(this.mSessionInfo);
            c1734560v87.LIZJ("to_status", "close");
            c1734560v87.LIZJ("album_preview_permission", "0");
            c1734560v87.LIZJ("album_preview", "0");
            c1734560v87.report();
            return;
        }
        C1848800y6N.LJIIZILJ(this.mSessionInfo.getConversationId(), this.mSessionInfo.isGroupChat(), false, false, null);
    }

    public final HashMap<String, String> getMobExtraParams() {
        Integer numValueOf;
        String strValueOf;
        String str;
        AbsEmoticonPage absEmoticonPageLJIIJ;
        Emoji emojiLIZLLL;
        AbsEmoticonPage absEmoticonPageLJIIJ2;
        HashMap<String, String> map = new HashMap<>();
        map.put("enter_from", getEnterFrom());
        IEmojiChoosePanel emojiChoosePanel = getEmojiChoosePanel();
        Integer numValueOf2 = null;
        if (emojiChoosePanel != null && (absEmoticonPageLJIIJ2 = emojiChoosePanel.LJIIJ()) != null) {
            numValueOf = Integer.valueOf(absEmoticonPageLJIIJ2.LIZIZ());
        } else {
            numValueOf = null;
        }
        IEmojiChoosePanel emojiChoosePanel2 = getEmojiChoosePanel();
        if (emojiChoosePanel2 != null && (absEmoticonPageLJIIJ = emojiChoosePanel2.LJIIJ()) != null && (emojiLIZLLL = absEmoticonPageLJIIJ.LIZLLL()) != null) {
            numValueOf2 = Integer.valueOf(emojiLIZLLL.getStickerType());
        }
        String strLJII = EmojiBusinessMobHelper.LJII(numValueOf, numValueOf2);
        String str2 = "";
        if (strLJII == null) {
            strLJII = "";
        }
        map.put("tab_name", strLJII);
        String conversationId = this.mSessionInfo.getConversationId();
        if (conversationId != null) {
            str2 = conversationId;
        }
        map.put("conversation_id", str2);
        if (this.mSessionInfo.isGroupChat()) {
            strValueOf = "0";
            str = "group";
        } else {
            strValueOf = String.valueOf(C1754620veT.LJ(this.mSessionInfo.getConversationId()));
            str = "private";
        }
        map.put("chat_type", str);
        map.put("to_user_id", strValueOf);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        IEmojiChoosePanel iEmojiChoosePanel;
        super.onDestroy();
        if (getViewInstalled()) {
            IEmojiChoosePanel iEmojiChoosePanel2 = this.emojiChoosePanel;
            if (iEmojiChoosePanel2 != null) {
                iEmojiChoosePanel2.onDestroy();
            }
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = this.inputPanelView;
            if (softInputResizeFuncLayoutView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView = null;
            }
            BottomPanleAnimatorManager bottomPanleAnimatorManager = softInputResizeFuncLayoutView.b;
            if (bottomPanleAnimatorManager != null) {
                QmiHandler.removeCallbacksAndMessages2(bottomPanleAnimatorManager.LJIJ, null);
                bottomPanleAnimatorManager.LJII.clear();
                bottomPanleAnimatorManager.LJIIIIZZ.clear();
                bottomPanleAnimatorManager.LJIIIZ = null;
                bottomPanleAnimatorManager.LJIILL = null;
                bottomPanleAnimatorManager.LJIILIIL.stop();
            }
            softInputResizeFuncLayoutView.b = null;
            softInputResizeFuncLayoutView.a = null;
        }
        this.panelChangeListeners.clear();
        InterfaceC1742080vKF interfaceC1742080vKF = this.emojiPanelTabChangeListener;
        if (interfaceC1742080vKF != null && (iEmojiChoosePanel = this.emojiChoosePanel) != null) {
            iEmojiChoosePanel.LIZLLL(interfaceC1742080vKF);
        }
        ((LiveData) getGifSearchResultViewModel().f.getValue()).removeObserver(this.gifSearchResultObserver);
        PlatformAbility.LIZIZ.getAwemeFund().LJJIIJZLJL((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.isSendPanelOpenedLiveData_observe);
        this.emojiPanelContainerBridge = null;
        this.emojiChoosePanel = null;
        EventBusWrapper.unregister(this);
    }

    public final void showPlayPanel() {
        InputFeaturePanelFragment inputFeaturePanelFragment;
        IMUser singleChatFromUser;
        if (!this.mSessionInfo.isSingleChat() || ((singleChatFromUser = this.mSessionInfo.getSingleChatFromUser()) != null && singleChatFromUser.getFollowStatus() == 2)) {
            C1734700v8L c1734700v8L = InputFeaturePanelFragment.Companion;
            SessionInfo sessionInfo = this.mSessionInfo;
            FragmentActivity activity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
            FragmentManager fragmentManagerLIZJ = C1728220uxt.LIZJ(this, 22);
            c1734700v8L.getClass();
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (fragmentManagerLIZJ == null) {
                fragmentManagerLIZJ = activity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(fragmentManagerLIZJ, "getSupportFragmentManager(...)");
            }
            Fragment fragmentFindFragmentByTag = fragmentManagerLIZJ.findFragmentByTag("feature_panel_fragment_tag");
            if (!(fragmentFindFragmentByTag instanceof InputFeaturePanelFragment) || (inputFeaturePanelFragment = (InputFeaturePanelFragment) fragmentFindFragmentByTag) == null) {
                inputFeaturePanelFragment = new InputFeaturePanelFragment();
            }
            inputFeaturePanelFragment.setSessionInfo(sessionInfo);
            inputFeaturePanelFragment.setInputPanelParams(new InputPanelParams(sessionInfo));
            if (!inputFeaturePanelFragment.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManagerLIZJ.beginTransaction();
                fragmentTransactionBeginTransaction.add(inputFeaturePanelFragment, "feature_panel_fragment_tag");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            return;
        }
        UIUtils.displayToast((Context) getInjectionAware().get(Context.class, null), ImStrangerDetailOptSetting.LIZ());
    }

    public final void updatePanelBg() {
        if (!C568870MCs.LIZ) {
            return;
        }
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = null;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        if (C1722330uoO.LIZ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), this.mSessionInfo.getConversationId())) {
            if (this.hasRefPanel) {
                SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = this.inputPanelView;
                if (softInputResizeFuncLayoutView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                    softInputResizeFuncLayoutView2 = null;
                }
                softInputResizeFuncLayoutView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060fd2));
                View view = this.emotionPanel;
                if (view != null) {
                    view.setBackground(null);
                }
                View view2 = this.multiPanelllv;
                if (view2 != null) {
                    view2.setBackground(null);
                    return;
                }
                return;
            }
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView3 = this.inputPanelView;
            if (softInputResizeFuncLayoutView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView3 = null;
            }
            softInputResizeFuncLayoutView3.setBackground(null);
            View view3 = this.emotionPanel;
            if (view3 != null) {
                view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060fd2));
            }
            View view4 = this.multiPanelllv;
            if (view4 == null) {
                return;
            }
            view4.setBackground(null);
            return;
        }
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView4 = this.inputPanelView;
            if (softInputResizeFuncLayoutView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView4 = null;
            }
            softInputResizeFuncLayoutView4.setBackgroundColor(ABIMExperienceOptPart1.LJIIJ());
            View view5 = this.emotionPanel;
            if (view5 != null) {
                view5.setBackgroundColor(ABIMExperienceOptPart1.LJIIJ());
            }
            View view6 = this.multiPanelllv;
            if (view6 != null) {
                view6.setBackgroundColor(ABIMExperienceOptPart1.LJIIJ());
            }
        } else {
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView5 = this.inputPanelView;
            if (softInputResizeFuncLayoutView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView5 = null;
            }
            softInputResizeFuncLayoutView5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
            View view7 = this.emotionPanel;
            if (view7 != null) {
                view7.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060fd2));
            }
            View view8 = this.multiPanelllv;
            if (view8 != null) {
                view8.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
            }
        }
        String str = C1720520ulT.LIZ;
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView6 = this.inputPanelView;
        if (softInputResizeFuncLayoutView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
        } else {
            softInputResizeFuncLayoutView = softInputResizeFuncLayoutView6;
        }
        C1720520ulT.LIZIZ(softInputResizeFuncLayoutView);
        C1720520ulT.LIZIZ(this.multiPanelllv);
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [X.0v8F] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputPanelUI.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputPanelUI.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InputPanelUI.class, "quickReplyApi", "getQuickReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickreply/QuickReplyApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InputPanelUI.class, "inputDrawerApi", "getInputDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InputPanelUI.class, "bottomRipsApi", "getBottomRipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/ChatBottomApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InputPanelUI.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InputPanelUI.class, "listUIApi", "getListUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InputPanelUI.class, "idleTipsApi", "getIdleTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/inputtips/idletips/IdleTipsApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InputPanelUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InputPanelUI.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InputPanelUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InputPanelUI.class, "aiCommonServiceLogic", "getAiCommonServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/AICommonServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InputPanelUI.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/SingleUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InputPanelUI.class, "chatScreenSizeLogic", "getChatScreenSizeLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatScreenSizeLogic;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InputPanelUI.class, "chatPadServiceLogic", "getChatPadServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatPadServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InputPanelUI.class, "refPanelApi", "getRefPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/RefPanelApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16};
        Companion = new Object() { // from class: X.0v8F
        };
    }

    public void performCreateEmojiPanel() {
        boolean z;
        boolean z2;
        int iLJIJI;
        Long lValueOf;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        View view;
        IEmojiChoosePanel iEmojiChoosePanel;
        boolean z7;
        boolean z8;
        IMUser singleChatFromUser;
        View view2 = null;
        if (this.mSessionInfo.isFormatChat() && ABFormatComponentReduceExp.LIZ()) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "format chat not load emojiChoosePanel", null);
            return;
        }
        int iLIZ = 0;
        if (!this.mSessionInfo.isEnterpriseChat() && !PlatformAbility.LIZIZ.getEnterprise().LIZIZ(C0FQE.LIZIZ())) {
            z = false;
        } else {
            z = true;
        }
        if (this.mInputPanelParams.LJI && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        EmojiChooseParamsBuild emojiChooseParamsBuild = new EmojiChooseParamsBuild(0);
        emojiChooseParamsBuild.buildSmallEmojis();
        emojiChooseParamsBuild.LIZ.isBuildSelfEmojis = true;
        emojiChooseParamsBuild.setLandscape(false);
        EmojiChooseParams emojiChooseParams = emojiChooseParamsBuild.LIZ;
        emojiChooseParams.enableHiEmoji = z2;
        emojiChooseParams.showLastEmoji = true;
        emojiChooseParams.canModifyDarkColor = true;
        emojiChooseParamsBuild.setLightDarkMode(true);
        String strLIZJ = SecUidOfIMUserManager.LIZJ(this.mSessionInfo.getConversationId(), "InputPanelUI-onViewCreated");
        EmojiChooseParams emojiChooseParams2 = emojiChooseParamsBuild.LIZ;
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        emojiChooseParams2.otherSecUid = strLIZJ;
        emojiChooseParams2.preloadView = true;
        emojiChooseParamsBuild.LIZ.isPadMode = this.mSessionInfo.isInPadMode();
        ChatScreenSizeLogic chatScreenSizeLogic = getChatScreenSizeLogic();
        if (chatScreenSizeLogic != null) {
            iLJIJI = chatScreenSizeLogic.LJIJI();
        } else {
            iLJIJI = 0;
        }
        emojiChooseParamsBuild.LIZ.screenWidthInject = iLJIJI;
        EmojiExtParams emojiExtParams = new EmojiExtParams();
        emojiExtParams.setConvId(this.mSessionInfo.getConversationId());
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId());
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        emojiExtParams.setConvShortId(lValueOf);
        SessionInfo sessionInfo = this.mSessionInfo;
        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null && singleChatFromUser.getFollowStatus() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        emojiExtParams.setFollowEachOther(Boolean.valueOf(z3));
        if (!this.mSessionInfo.isGroupChat() && !this.mSessionInfo.isThreadChat()) {
            z4 = false;
        } else {
            z4 = true;
        }
        emojiExtParams.setGroupChat(Boolean.valueOf(z4));
        emojiExtParams.setVirtualAi(ConversationExtKt.LLJJJ(this.mSessionInfo));
        EmojiChooseParams emojiChooseParams3 = emojiChooseParamsBuild.LIZ;
        emojiChooseParams3.extParams = emojiExtParams;
        emojiChooseParams3.enableSmallEmojiSendBtn = true;
        emojiChooseParams3.isBuildGifEmojis = true;
        if (!this.mSessionInfo.isConsultChat()) {
            emojiChooseParamsBuild.LIZ.isBuildXEmoji = true;
        }
        if (!this.mSessionInfo.isConsultChat() && !this.mSessionInfo.isEnterpriseChat()) {
            EmojiChooseParams emojiChooseParams4 = emojiChooseParamsBuild.LIZ;
            Lazy lazy = ImCloneXEmojiExperiment.LIZ;
            ((Number) lazy.getValue()).intValue();
            if (C00DG.LIZ) {
                z7 = ImCloneXEmojiExperiment.LIZIZ;
            } else {
                z7 = ImCloneXEmojiExperiment.LIZIZ;
            }
            if (z7 && ImCloneXEmojiExperiment.LIZJ && (((Number) lazy.getValue()).intValue() & 1) == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            emojiChooseParams4.isBuildCloneXEmoji = z8;
        }
        EmojiChooseParams emojiChooseParams5 = emojiChooseParamsBuild.LIZ;
        emojiChooseParams5.enableShopEmoji = true;
        emojiChooseParams5.enableShowSearchTab = true;
        if (!z) {
            emojiChooseParams5.enableInteractiveEmoji = true;
            if (!this.mSessionInfo.isConsultChat()) {
                emojiChooseParamsBuild.LIZ.isBuildAudioEmoji = true;
            }
        }
        emojiChooseParamsBuild.LIZ.initOpt = true;
        if (C1722330uoO.LIZ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), this.mSessionInfo.getConversationId())) {
            emojiChooseParamsBuild.LIZ.hasChatWallpaperSet = true;
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = this.inputPanelView;
            if (softInputResizeFuncLayoutView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView = null;
            }
            softInputResizeFuncLayoutView.setChatWallpaperSet(true);
        }
        if (!this.mSessionInfo.isConsultChat() && !z) {
            z5 = false;
        } else {
            z5 = true;
        }
        emojiChooseParamsBuild.LIZ.isEnterpriseOrConsultChat = z5;
        if (ImAIEmojiExp.LIZ() && !this.mSessionInfo.isConsultChat() && !z) {
            emojiChooseParamsBuild.LIZ.isBuildAIEmojis = true;
        }
        emojiChooseParamsBuild.LIZ.enableVipEmojis = true;
        emojiChooseParamsBuild.LIZ.isIMHalfScreen = this.mSessionInfo.getFromHalfScreen();
        float floatPageHeightBias = this.mSessionInfo.getFloatPageHeightBias();
        EmojiChooseParams emojiChooseParams6 = emojiChooseParamsBuild.LIZ;
        if (floatPageHeightBias > 0.8f) {
            z6 = true;
        } else {
            z6 = false;
        }
        emojiChooseParams6.enableHigherPanel = z6;
        if (DanmuEmojiSetting.LIZ().getEnableTabEntry() == 1) {
            int i = DanmuEmojiUtil.LIZ;
            if (DanmuEmojiUtil.LIZIZ(C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId()))) {
                emojiChooseParamsBuild.LIZ.showDanmuEmojiEntrance = true;
            }
        }
        if (IMEnableEmojiPanelUp.LIZ()) {
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = this.inputPanelView;
            if (softInputResizeFuncLayoutView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView2 = null;
            }
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView3 = this.inputPanelView;
            if (softInputResizeFuncLayoutView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView3 = null;
            }
            softInputResizeFuncLayoutView2.LIZ(1, new C1734910v8g(softInputResizeFuncLayoutView3, this.mSessionInfo, getChatScreenSizeLogic()));
            emojiChooseParamsBuild.LIZ.panelHeight = getPanelHeight(1);
        }
        emojiChooseParamsBuild.LIZ.isChatRoomPanel = true;
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            emojiChooseParamsBuild.LIZ.indicatorDivider = true;
            emojiChooseParamsBuild.LIZ.customBgColor = new BgColorParams(true, false, false, R.color.__res_0x7f060112, 0);
            emojiChooseParamsBuild.LIZ.customIndicatorColor = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f060056));
            emojiChooseParamsBuild.LIZ.customSendDeleteBGRes = Integer.valueOf(R.drawable.__res_0x7f081bf9);
        }
        if (ABIMExperienceOptPart1.LIZJ()) {
            emojiChooseParamsBuild.LIZ.customSendDeleteHeight = Integer.valueOf(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 44));
            emojiChooseParamsBuild.LIZ.customDeleteBGRes = Integer.valueOf(R.drawable.__res_0x7f081c4c);
            emojiChooseParamsBuild.LIZ.customSendBGRes = Integer.valueOf(R.drawable.__res_0x7f081c4f);
            emojiChooseParamsBuild.LIZ.buttonFullBgRes = Integer.valueOf(R.drawable.__res_0x7f081c4a);
        }
        PlatformAbility.LIZIZ.getPerfOpt().LJJIJIIJI().LJIILIIL();
        if (this.emojiPanelContainerBridge != null) {
            IEmojiService iEmojiService = EmojiServiceProxy.get();
            InterfaceC1740010vGu interfaceC1740010vGu = this.emojiPanelContainerBridge;
            Intrinsics.checkNotNull(interfaceC1740010vGu);
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView4 = this.inputPanelView;
            if (softInputResizeFuncLayoutView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView4 = null;
            }
            this.emojiChoosePanel = iEmojiService.getEmojiChoosePanel(1, interfaceC1740010vGu, softInputResizeFuncLayoutView4, emojiChooseParamsBuild.build());
        }
        if (C1722330uoO.LIZ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), this.mSessionInfo.getConversationId()) && (iEmojiChoosePanel = this.emojiChoosePanel) != null) {
            iEmojiChoosePanel.LIZ();
        }
        if (!IMEnableEmojiPanelUp.LIZ()) {
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView5 = this.inputPanelView;
            if (softInputResizeFuncLayoutView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView5 = null;
            }
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView6 = this.inputPanelView;
            if (softInputResizeFuncLayoutView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView6 = null;
            }
            softInputResizeFuncLayoutView5.LIZ(1, new C1734910v8g(softInputResizeFuncLayoutView6, this.mSessionInfo, getChatScreenSizeLogic()));
        }
        ImTask.callInBackground("InputPanelUI_onAnimationRepeat", new ACallableS127S0200000_34(this, EmojiServiceProxy.get().LJIIL(), 17));
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView7 = this.inputPanelView;
        if (softInputResizeFuncLayoutView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView7 = null;
        }
        IEmojiChoosePanel iEmojiChoosePanel2 = this.emojiChoosePanel;
        if (iEmojiChoosePanel2 != null) {
            view = iEmojiChoosePanel2.getView();
        } else {
            view = null;
        }
        softInputResizeFuncLayoutView7.LIZIZ(1, view);
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView8 = this.inputPanelView;
        if (softInputResizeFuncLayoutView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView8 = null;
        }
        BottomPanleAnimatorManager bottomPanleAnimatorManager = softInputResizeFuncLayoutView8.b;
        if (bottomPanleAnimatorManager != null) {
            iLIZ = bottomPanleAnimatorManager.LIZ(1);
        }
        IMViewExtKt.LIZIZ(softInputResizeFuncLayoutView8, iLIZ);
        if (C568870MCs.LIZ) {
            IEmojiChoosePanel iEmojiChoosePanel3 = this.emojiChoosePanel;
            if (iEmojiChoosePanel3 != null) {
                view2 = iEmojiChoosePanel3.getView();
            }
            this.emotionPanel = view2;
            updatePanelBg();
        }
    }

    public final void setEnable(boolean z) {
        IEmojiChoosePanel iEmojiChoosePanel = this.emojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.onInputTextChanged(z);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputPanelUI(InterfaceC1728110uxi ripsContext) {
        this(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    private final void invokeOnInstall(Function0<Unit> function0) {
        if (!getViewInstalled()) {
            this.waitInstallBlock.add(function0);
        } else {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public void addOnPanelChangeListener(InterfaceC1734660v8H interfaceC1734660v8H) {
        if (interfaceC1734660v8H == null) {
            return;
        }
        this.panelChangeListeners.add(interfaceC1734660v8H);
    }

    @Subscribe
    public final void onEvent(C1718820uij event) {
        Intrinsics.checkNotNullParameter(event, "event");
        switchPanel(-1, "ResetInputViewEvent", false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onHidden(boolean z) {
        super.onHidden(z);
        if (z) {
            resetPanelWhenLeave("onHidden");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public void openEmojiPanel(int i) {
        C1718790uig.LIZ(this, new ALambdaS178S0101000_34(this, i, 4));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public void registerTabChangeListener(InterfaceC1742080vKF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        invokeOnInstall(new ALambdaS559S0200000_34(this, listener, 25));
    }

    public final void setCurPanelType(int i) {
        this._panelTypeEvent.setValue(Integer.valueOf(i));
        this.curPanelType = i;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public int getPanelHeight(int i) {
        Integer num = (Integer) C1718790uig.LIZ(this, new ALambdaS178S0101000_34(this, i, 3));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Subscribe
    public final void onEvent(C1734650v8G c1734650v8G) {
        if (c1734650v8G != null && c1734650v8G.LIZIZ && this.mSessionInfo.isSameConversation(c1734650v8G.LIZ)) {
            switchPanel(-2, "CloseSearchEvent", false);
        }
    }

    public final void setEmojiChoosePanel(int i) {
        boolean z;
        IEmojiChoosePanel iEmojiChoosePanel = this.emojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            boolean z2 = false;
            if (i == 1) {
                z = true;
            } else {
                z = false;
                if (i != -1) {
                }
                iEmojiChoosePanel.LJIIIIZZ(z, z2);
            }
            z2 = true;
            iEmojiChoosePanel.LJIIIIZZ(z, z2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public void setOnPanelResetCompleteListener(final Function0<Unit> listener) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.tempGlobalLayoutListener == null) {
            this.tempGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0v7y
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    ViewTreeObserver viewTreeObserver2;
                    View view = this.a.panelPopSqueezeView;
                    ViewGroup.LayoutParams layoutParams = null;
                    if (view != null) {
                        layoutParams = view.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && marginLayoutParams.bottomMargin == 0) {
                        listener.invoke();
                        RecyclerView recyclerView = this.a.recyclerView;
                        if (recyclerView != null && (viewTreeObserver2 = recyclerView.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                    }
                }
            };
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.tempGlobalLayoutListener);
        }
    }

    private final void loadEmojiFile(HashMap<String, String> map) {
        int i = 0;
        for (String str : map.keySet()) {
            if (i <= 38) {
                EmojiServiceProxy.get().LIZ(str);
                i++;
            } else {
                return;
            }
        }
    }

    private final void resetPanelWhenLeave(String str) {
        resetPanel(0, str, true, false);
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.mSessionInfo.getChatType()))) {
            getInputDrawerApi().resetInputType();
        } else {
            getInputApi().resetInput();
        }
    }

    public final void handleupdateElfemojiTab(boolean z) {
        if (this.mSessionInfo.isSingleChat() && PlatformAbility.LIZIZ.getAccount().getCurUser().elfEmojiStatus == 1) {
            C20553215Nv.LIZIZ.LJJIJLIJ(this.mSessionInfo.getConversationId(), new ALambdaS102S0110000_34(this, z, 4));
        }
    }

    public final void loadEmojiFileOpt(HashMap<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(EmojiServiceProxy.get().LJIJJ());
        Set<String> setKeySet = map.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        arrayList.addAll(setKeySet);
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(40, arrayList.size());
        if (iCoerceAtMost < 1) {
            return;
        }
        for (int i = iCoerceAtMost - 1; -1 < i; i--) {
            EmojiServiceProxy.get().LIZ((String) arrayList.get(i));
        }
    }

    @Subscribe
    public final void onEvent(C1734610v8C event) {
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId());
        String str = event.LIZ;
        if (conversationLJII != null) {
            string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(str, string)) {
            C1718790uig.LIZ(this, new ALambdaS559S0200000_34(this, event, 24));
        }
    }

    @Subscribe
    public final void onEvent(C535780Kt3 event) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jump2targetPanel, cid = ");
        sb.append(event.LJ);
        sb.append(", curConversationShortId = ");
        Long lValueOf2 = null;
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        IMLog.LIZIZ("Jump2TargetEmojiPanel", StringBuilderCache.release(sb));
        Long l = event.LJ;
        if (l != null) {
            if (conversationLJII != null) {
                lValueOf2 = Long.valueOf(conversationLJII.getConversationShortId());
            }
            if (!Intrinsics.areEqual(l, lValueOf2)) {
                Function1<Boolean, Unit> function1 = event.LJFF;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
        }
        landingEmojiTypeIfNeed(event.LIZ, event.LIZIZ, event.LIZLLL);
        switchPanel(1, event.LIZIZ, false);
        Function1<Boolean, Unit> function12 = event.LJFF;
        if (function12 != null) {
            function12.invoke(Boolean.TRUE);
        }
    }

    public final void handleSendInteractiveEmoji(BaseEmoji baseEmoji) {
        Integer numValueOf;
        String activityScene;
        if (DanmuEmojiSetting.LIZ().getSwitch() == 0) {
            DanmuEmojiUtil.LJIIL("switch = 0");
            return;
        }
        if (this.hasConsumeTaskInfo) {
            DanmuEmojiUtil.LJIIL("hasConsumeTaskInfo");
            return;
        }
        Emoji detailEmoji = baseEmoji.getDetailEmoji();
        String str = null;
        if (detailEmoji != null) {
            numValueOf = Integer.valueOf(detailEmoji.getStickerType());
        } else {
            numValueOf = null;
        }
        int i = DanmuEmojiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSendInteractiveEmoji, stickerType: ");
        sb.append(numValueOf);
        sb.append(", activityScene: ");
        if (detailEmoji != null) {
            activityScene = detailEmoji.getActivityScene();
        } else {
            activityScene = null;
        }
        sb.append(activityScene);
        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
        if (numValueOf != null && numValueOf.intValue() == 12 && Intrinsics.areEqual("2025mango", detailEmoji.getActivityScene())) {
            Map<String, String> logExtras = this.mSessionInfo.getLogExtras();
            if (logExtras != null) {
                str = logExtras.get("task_info");
            }
            MangoShareTaskInfo mangoShareTaskInfo = (MangoShareTaskInfo) GsonUtil.LJII(MangoShareTaskInfo.class, str);
            if (mangoShareTaskInfo != null) {
                PlatformAbility.LIZIZ.getUg().LJII(mangoShareTaskInfo.getTaskId(), mangoShareTaskInfo.getTaskGroup(), mangoShareTaskInfo.getTaskToken(), new InterfaceC1120380f9V() { // from class: X.0v80
                    @Override // X.InterfaceC1120380f9V
                    public final void LIZIZ(boolean z, Integer num, String str2) {
                    }

                    @Override // X.InterfaceC1120380f9V
                    public final void LIZ(Integer num, List list, boolean z) {
                        int i2 = DanmuEmojiUtil.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleSendInteractiveEmoji: ");
                        sb2.append(z);
                        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb2));
                        if (z) {
                            this.LIZ.hasConsumeTaskInfo = true;
                        }
                    }
                });
            }
        }
    }

    @Subscribe
    public final void onEvent(C1734480v7z event) {
        int iLIZ;
        int panelHeight;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.curPanelType != 1) {
            return;
        }
        PanelHeightMode panelHeightMode = event.LIZ;
        if (panelHeightMode == PanelHeightMode.NORMAL) {
            Integer num = event.LIZIZ;
            if (num != null) {
                panelHeight = num.intValue();
            } else {
                panelHeight = getPanelHeight(1);
            }
            if (panelHeight < getPanelHeight(1)) {
                panelHeight = getPanelHeight(1);
            }
            if (event.LIZJ) {
                addPanelUpAnimator(panelHeight, getPanelHeight(1));
            } else {
                SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = this.inputPanelView;
                if (softInputResizeFuncLayoutView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                    softInputResizeFuncLayoutView = null;
                }
                IMViewExtKt.LIZIZ(softInputResizeFuncLayoutView, panelHeight);
                View view = this.panelPopSqueezeView;
                if (view != null) {
                    IMViewExtKt.setBottomMargin(view, panelHeight);
                }
                getListApi().scrollToBottom("panel_down", true, null, -1);
            }
            String str = this.TAG_EMOJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("let emoji panel higher height: ");
            sb.append(panelHeight);
            IMLog.LIZIZ(str, StringBuilderCache.release(sb));
            return;
        }
        if (panelHeightMode == PanelHeightMode.HIGHER) {
            Integer num2 = event.LIZIZ;
            if (num2 != null) {
                iLIZ = num2.intValue();
            } else {
                iLIZ = IMEmojiPanelHeightSetting.LIZ();
            }
            if (event.LIZJ) {
                addPanelUpAnimator(iLIZ, IMEmojiPanelHeightSetting.LIZ());
            } else {
                SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = this.inputPanelView;
                if (softInputResizeFuncLayoutView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                    softInputResizeFuncLayoutView2 = null;
                }
                IMViewExtKt.LIZIZ(softInputResizeFuncLayoutView2, iLIZ);
                View view2 = this.panelPopSqueezeView;
                if (view2 != null) {
                    IMViewExtKt.setBottomMargin(view2, iLIZ);
                }
                getListApi().scrollToBottom("panel_up", true, null, -1);
            }
            String str2 = this.TAG_EMOJI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("let emoji panel lower height: ");
            sb2.append(iLIZ);
            IMLog.LIZIZ(str2, StringBuilderCache.release(sb2));
            return;
        }
        if (panelHeightMode != PanelHeightMode.VARIABLE) {
            return;
        }
        Integer numValueOf = event.LIZIZ;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(getPanelHeight(1));
        }
        if (numValueOf.intValue() < getPanelHeight(1)) {
            numValueOf = Integer.valueOf(getPanelHeight(1));
        } else if (numValueOf.intValue() > IMEmojiPanelHeightSetting.LIZ()) {
            numValueOf = Integer.valueOf(IMEmojiPanelHeightSetting.LIZ());
        }
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView3 = this.inputPanelView;
        if (softInputResizeFuncLayoutView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView3 = null;
        }
        IMViewExtKt.LIZIZ(softInputResizeFuncLayoutView3, numValueOf.intValue());
        View view3 = this.panelPopSqueezeView;
        if (view3 != null) {
            IMViewExtKt.setBottomMargin(view3, numValueOf.intValue());
        }
        getListApi().scrollToBottom("panel_var", true, null, -1);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LiveData<C558270LoE> chatBgChange;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        EventBusWrapper.register(this);
        initConsecutiveMock();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.s16);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = (SoftInputResizeFuncLayoutView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.inputPanelView = softInputResizeFuncLayoutView;
        String str = C1720520ulT.LIZ;
        if (softInputResizeFuncLayoutView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView = null;
        }
        C1720520ulT.LIZIZ(softInputResizeFuncLayoutView);
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = this.inputPanelView;
        if (softInputResizeFuncLayoutView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView2 = null;
        }
        SessionInfo sessionInfo = this.mSessionInfo;
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0lHz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        };
        BottomPanleAnimatorManager bottomPanleAnimatorManager = softInputResizeFuncLayoutView2.b;
        if (bottomPanleAnimatorManager != null) {
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            bottomPanleAnimatorManager.LJI = sessionInfo;
            bottomPanleAnimatorManager.LJIILL = animatorListener;
            bottomPanleAnimatorManager.LJIIIZ = this;
            bottomPanleAnimatorManager.LJIIZILJ = Boolean.FALSE;
        }
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView3 = this.inputPanelView;
        if (softInputResizeFuncLayoutView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView3 = null;
        }
        softInputResizeFuncLayoutView3.LIZ(-1, new InterfaceC1734730v8O() { // from class: X.0v8J
            @Override // X.InterfaceC1734730v8O
            public final int LIZ() {
                return 0;
            }
        });
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView4 = this.inputPanelView;
        if (softInputResizeFuncLayoutView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView4 = null;
        }
        softInputResizeFuncLayoutView4.LIZ(-2, new InterfaceC1734730v8O() { // from class: X.0v84
            @Override // X.InterfaceC1734730v8O
            public final int LIZ() {
                Activity activityLJ;
                if (Build.VERSION.SDK_INT >= 24 && (activityLJ = C1740710vI2.LJ()) != null && activityLJ.isInMultiWindowMode()) {
                    return 0;
                }
                return KeyboardHelper.Companion.getKeyboardHeight();
            }
        });
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.vp6);
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.mSessionInfo.getChatType()))) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = getBottomRipsApi().getRoot();
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.jdc);
        }
        this.panelPopSqueezeView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView5 = this.inputPanelView;
        if (softInputResizeFuncLayoutView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView5 = null;
        }
        View view = this.panelPopSqueezeView;
        InterfaceC1734670v8I interfaceC1734670v8I = new InterfaceC1734670v8I() { // from class: X.0v7w
            @Override // X.InterfaceC1734670v8I
            public final boolean LIZ() {
                RecyclerView recyclerView = this.LIZ.recyclerView;
                if (recyclerView != null && recyclerView.getLayoutManager() != null) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1734670v8I
            public final void LIZIZ(int i, boolean z) {
                MessageEditManager messageEditManagerLJIILLIIL;
                MsgEditServiceLogic msgEditServiceLogic = this.LIZ.getMsgEditServiceLogic();
                if (msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null && messageEditManagerLJIILLIIL.LIZLLL() && !this.LIZ.getListApi().getInBottom()) {
                    return;
                }
                this.LIZ.getListApi().scrollToBottom("panel", z, null, i);
            }
        };
        BottomPanleAnimatorManager bottomPanleAnimatorManager2 = softInputResizeFuncLayoutView5.b;
        if (bottomPanleAnimatorManager2 != null) {
            bottomPanleAnimatorManager2.LIZJ = view;
            bottomPanleAnimatorManager2.LIZ = interfaceC1734670v8I;
            BottomPanleAnimatorManager bottomPanleAnimatorManager3 = softInputResizeFuncLayoutView5.b;
            bottomPanleAnimatorManager3.getClass();
            bottomPanleAnimatorManager3.LIZIZ = softInputResizeFuncLayoutView5;
        }
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.mSessionInfo.getChatType()))) {
            EditText editTextView = getInputDrawerApi().getEditTextView();
            if (editTextView != null) {
                editTextView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI.onViewCreated.3
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z) {
                        if (!z && C1720620uld.LIZIZ(InputPanelUI.this.recyclerView) != null) {
                            InputPanelUI.this.setOnPanelResetCompleteListener(AFLambdaS309S0000000_12.get$arr$(178));
                            InputPanelUI.this.switchPanelNoneDependOnCurrentPanel();
                        }
                    }
                });
            }
        } else {
            EditText editTextView2 = getInputApi().getEditTextView();
            if (editTextView2 != null) {
                editTextView2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI.onViewCreated.4
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z) {
                        if (!z && C1720620uld.LIZIZ(InputPanelUI.this.recyclerView) != null) {
                            InputPanelUI.this.setOnPanelResetCompleteListener(AFLambdaS309S0000000_12.get$arr$(179));
                            InputPanelUI.this.switchPanelNoneDependOnCurrentPanel();
                        }
                    }
                });
            }
        }
        performCreateEmojiPanel();
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.mSessionInfo.getChatType()))) {
            getInputDrawerApi().addTextChangeListener(new InterfaceC1717710ugw() { // from class: X.0v6v
                @Override // X.InterfaceC1717710ugw
                public final boolean Ye() {
                    return false;
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // X.InterfaceC1717710ugw
                /* renamed from: if */
                public final void mo21if() {
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // X.InterfaceC1717710ugw
                public final boolean wL() {
                    return true;
                }

                @Override // X.InterfaceC1717710ugw
                public final String wj() {
                    return "InputPanelUI";
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    IEmojiChoosePanel iEmojiChoosePanel = this.a.emojiChoosePanel;
                    if (iEmojiChoosePanel != null) {
                        iEmojiChoosePanel.onInputTextChanged(!TextUtils.isEmpty(editable));
                    }
                }
            });
        } else {
            getInputApi().addTextChangeListener(new InterfaceC1717710ugw() { // from class: X.0v6w
                @Override // X.InterfaceC1717710ugw
                public final boolean Ye() {
                    return false;
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // X.InterfaceC1717710ugw
                /* renamed from: if */
                public final void mo21if() {
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // X.InterfaceC1717710ugw
                public final boolean wL() {
                    return true;
                }

                @Override // X.InterfaceC1717710ugw
                public final String wj() {
                    return "InputPanelUI";
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    IEmojiChoosePanel iEmojiChoosePanel = this.a.emojiChoosePanel;
                    if (iEmojiChoosePanel != null) {
                        iEmojiChoosePanel.onInputTextChanged(!TextUtils.isEmpty(editable));
                    }
                }
            });
        }
        PlatformAbility.LIZIZ.getAwemeFund().LJJIIZI((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.isSendPanelOpenedLiveData_observe);
        observeEmojiSearch();
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0L(new ALambdaS918S0100000_34(this, 329)));
        }
        initShareWindowAndShareCouponListener();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS157S0100000_19(this, 67));
        }
        Iterator<T> it = this.waitInstallBlock.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        handlEmojiTabLanding();
        observeUserFollowStatus();
        observeRefPanel();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public void changeKeyboardHeight(int i, int i2) {
        C1718790uig.LIZ(this, new ALambdaS178S0101000_34(this, i, 2));
    }

    @Override // X.InterfaceC1722550uok
    public void clickAudioCall(XrMobParams xrMobParams, String str) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        this.ripsPanelCompatible.clickAudioCall(xrMobParams, str);
    }

    @Override // X.InterfaceC1722550uok
    public void clickFeedShareCall(XrMobParams xrMobParams, String str) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        this.ripsPanelCompatible.clickFeedShareCall(xrMobParams, str);
    }

    @Override // X.InterfaceC1722550uok
    public void clickGameCall(XrMobParams xrMobParams, String str) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        this.ripsPanelCompatible.clickGameCall(xrMobParams, str);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public void landingToTargetTab(int i, Function1<? super Boolean, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C1718790uig.LIZ(this, new ALambdaS123S0201000_34(this, (InputPanelUI) i, (int) block, (Function1<? super Boolean, Unit>) 4));
    }

    @Override // X.InterfaceC1734660v8H
    public void onPanelChange(int i, View view) {
        C1718790uig.LIZ(this, new ALambdaS123S0201000_34(this, i, view, 5));
    }

    public final void addPanelUpAnimator(int i, int i2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS7S0102000_34(i, i2, this, 1));
        valueAnimatorOfFloat.setDuration((((C1032810csG) IMEmojiPanelHeightSetting.LIZIZ.getValue()).LIZ() * Math.abs(i - i2)) / (IMEmojiPanelHeightSetting.LIZ() - getPanelHeight(1)));
        valueAnimatorOfFloat.start();
    }

    public final void handleSendAIEmoji(Integer num, Emoji emoji) {
        AIEmojiRouteParam aIEmojiRouteParam;
        String artID;
        String taskToken;
        if (AIEmojiSetting.LIZ().LJFF() && num != null && num.intValue() == 18 && this.resourceId > 0 && (aIEmojiRouteParam = this.aiEmojiParam) != null && Intrinsics.areEqual(aIEmojiRouteParam.isFestival(), Boolean.TRUE)) {
            String strValueOf = String.valueOf(emoji.getResourcesId());
            AIEmojiRouteParam aIEmojiRouteParam2 = this.aiEmojiParam;
            if (aIEmojiRouteParam2 != null) {
                artID = aIEmojiRouteParam2.getArtID();
            } else {
                artID = null;
            }
            if (Intrinsics.areEqual(strValueOf, artID)) {
                HashMap map = new HashMap();
                AIEmojiRouteParam aIEmojiRouteParam3 = this.aiEmojiParam;
                if (aIEmojiRouteParam3 == null || (taskToken = aIEmojiRouteParam3.getTaskToken()) == null) {
                    taskToken = "";
                }
                map.put("token", taskToken);
                map.put("unique_id", Long.valueOf(System.currentTimeMillis()));
                PlatformAbility.LIZIZ.getUg().LJIILIIL(map, new InterfaceC1120380f9V() { // from class: X.0v7v
                    @Override // X.InterfaceC1120380f9V
                    public final void LIZIZ(boolean z, Integer num2, String str) {
                    }

                    @Override // X.InterfaceC1120380f9V
                    public final void LIZ(Integer num2, List list, boolean z) {
                        String str;
                        String taskID;
                        if (z && list != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
                            InputPanelUI inputPanelUI = this.LIZ;
                            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                            AIEmojiRouteParam aIEmojiRouteParam4 = inputPanelUI.aiEmojiParam;
                            String groupID = null;
                            if (aIEmojiRouteParam4 != null) {
                                taskID = aIEmojiRouteParam4.getTaskID();
                            } else {
                                taskID = null;
                            }
                            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                            c1849320y7D.LJJIFFI("task_name", taskID);
                            AIEmojiRouteParam aIEmojiRouteParam5 = inputPanelUI.aiEmojiParam;
                            if (aIEmojiRouteParam5 != null) {
                                groupID = aIEmojiRouteParam5.getGroupID();
                            }
                            c1849320y7D.LJJIFFI("activity_name", groupID);
                            C1866710yZG.LJFF("pitaya24_activity_popup_show", c1849320y7D.builder());
                            SmartRouter.buildRoute(C1740710vI2.LIZJ(), str).open();
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputPanelUI(InterfaceC1728110uxi ripsContext, InterfaceC1715960ue7 interfaceC1715960ue7) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.refMsgApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.quickReplyApi$delegate = getInjectionAware().LJIIIZ(this, QuickReplyApi.class, null);
        this.inputDrawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.bottomRipsApi$delegate = getInjectionAware().LJIIIZ(this, ChatBottomApi.class, null);
        this.listApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.listUIApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.idleTipsApi$delegate = getInjectionAware().LJIIIZ(this, IdleTipsApi.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJI(this, ChatRoomRootUIApi.class, null);
        this.msgEditServiceLogic$delegate = getInjectionAware().LJI(this, MsgEditServiceLogic.class, null);
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.aiCommonServiceLogic$delegate = getInjectionAware().LJI(this, AICommonServiceLogic.class, null);
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, SingleUserInfoServiceLogic.class, null);
        this.mSessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.mInputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.sendEmojiEvent = new MutableLiveData<>();
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this._panelTypeEvent = mutableLiveData;
        this.panelTypeEvent = mutableLiveData;
        this.panelChangeListeners = new ArrayList();
        this.audioHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 295));
        this.gifSearchResultObserver = new AObjectS157S0100000_19(this, 66);
        this.isSendPanelOpenedLiveData_observe = new AObjectS171S0100000_34(this, 39);
        this.gifSearchResultViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 298));
        this.curPanelType = -1;
        this.waitInstallBlock = new ArrayList();
        this.chatScreenSizeLogic$delegate = getInjectionAware().LJIIIZ(this, ChatScreenSizeLogic.class, null);
        this.chatPadServiceLogic$delegate = getInjectionAware().LJI(this, ChatPadServiceLogic.class, null);
        this.refPanelApi$delegate = getInjectionAware().LJI(this, RefPanelApi.class, null);
        this.TAG_EMOJI = "TAG_EMOJI_ID";
        this.ripsPanelCompatible = new RipsPanelChannelCompatible(getInjectionAware());
        this.emojiPanelContainerBridge = new InterfaceC1740010vGu() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI$emojiPanelContainerBridge$1
            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final void onBigEmojiShow(int i, BaseEmoji baseEmoji, int i2, int i3) {
            }

            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final void onEmojiPanelShow(IEmojiType iEmojiType) {
            }

            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final void searchGif() {
            }

            @Override // X.InterfaceC1740010vGu
            public final InterfaceC1734890v8e LIZIZ() {
                AudioEmojiPlayHelper audioEmojiPlayHelper;
                C1751100vYn audioHelper = this.LIZ.getAudioHelper();
                if (audioHelper != null && (audioEmojiPlayHelper = audioHelper.LJIILJJIL) != null) {
                    return (InterfaceC1734890v8e) audioEmojiPlayHelper.LJI.getValue();
                }
                return null;
            }

            @Override // X.InterfaceC1740010vGu
            public final boolean LIZ() {
                if (DanmuEmojiSetting.LIZ().getEnableTabEntry() != 1) {
                    DanmuEmojiUtil.LJIIL("isDanmuEmojiEntranceShow, switch != 1");
                    return false;
                }
                int i = DanmuEmojiUtil.LIZ;
                return DanmuEmojiUtil.LIZIZ(C1723450uqC.LIZ().LJII(this.LIZ.mSessionInfo.getConversationId()));
            }

            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final String getTextFromEditText() {
                String string;
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.LIZ.mSessionInfo.getChatType()))) {
                    return String.valueOf(this.LIZ.getInputDrawerApi().getEditText());
                }
                Editable editText = this.LIZ.getInputApi().getEditText();
                if (editText != null && (string = editText.toString()) != null) {
                    return string;
                }
                return "";
            }

            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final void sendMsg() {
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.LIZ.mSessionInfo.getChatType()))) {
                    this.LIZ.getInputDrawerApi().sendMsg(false);
                } else {
                    this.LIZ.getInputApi().sendMsg(false);
                }
            }

            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final boolean isEditInputEmpty() {
                Editable text;
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.LIZ.mSessionInfo.getChatType()))) {
                    Editable editText = this.LIZ.getInputDrawerApi().getEditText();
                    if (editText != null && editText.length() == 0) {
                        return true;
                    }
                    return false;
                }
                EditText editTextView = this.LIZ.getInputApi().getEditTextView();
                if (editTextView != null && (text = editTextView.getText()) != null && text.length() == 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final void onKeyCode(int i) {
                if (i == 67) {
                    KeyEvent keyEvent = new KeyEvent(0, 67);
                    if (ImInputDrawerExp.LIZ(Integer.valueOf(this.LIZ.mSessionInfo.getChatType()))) {
                        this.LIZ.getInputDrawerApi().onKeyEvent(keyEvent);
                    } else {
                        this.LIZ.getInputApi().onKeyEvent(keyEvent);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final void inputEmoji(String str, int i) {
                InputPanelUI inputPanelUI = this.LIZ;
                C1718790uig.LIZ(inputPanelUI, new ALambdaS210S1100000_34(str, inputPanelUI, 3));
            }

            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final void inputEmojiClick(String str, String str2) {
                String str3;
                if (this.LIZ.mSessionInfo.isGroupChat()) {
                    str3 = "group";
                } else {
                    str3 = "private";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("chat_type", str3);
                c1849320y7D.LJJIFFI("conversation_id", this.LIZ.mSessionInfo.getConversationId());
                c1849320y7D.LJJIFFI("emoji_type", str2);
                c1849320y7D.LJJIFFI("emoji_name", str);
                C1866710yZG.LJFF("click_chat_emoji", c1849320y7D.builder());
            }

            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final void onTabSelected(boolean z, int i) {
                if (i == 6 && z) {
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("tab_name", "xmoji");
                    c1849320y7D.LJIL(XEmojiBiz.LIZLLL() ? 1 : 0, "is_generated");
                    c1849320y7D.LJJIFFI("enter_from", "chat");
                    C1866710yZG.LJFF("click_emoji_tab", c1849320y7D.builder());
                }
            }

            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final void searchGifWithWord(String str, int i, String str2) {
                InputPanelUI inputPanelUI = this.LIZ;
                C1718790uig.LIZ(inputPanelUI, new ALambdaS210S1100000_34(inputPanelUI, str, 4));
            }

            @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
            public final void sendBigEmoji(View view, BaseEmoji baseEmoji, int i, int i2, Map<String, ? extends Object> map) {
                this.LIZ.sendEmoji(baseEmoji, i, i2, map, "", true);
            }
        };
    }

    public final void handleEmojiPanelChange(int i, String str) {
        boolean z;
        IMUser singleChatFromUser;
        boolean z2;
        String str2;
        IMUser singleChatFromUser2;
        Long lValueOf = null;
        boolean z3 = false;
        boolean z4 = true;
        if (i == 1) {
            IEmojiChoosePanel iEmojiChoosePanel = this.emojiChoosePanel;
            if (iEmojiChoosePanel != null) {
                EmojiExtParams emojiExtParams = new EmojiExtParams();
                emojiExtParams.setEnterFrom(getEnterFrom());
                if (str == null) {
                    str = "";
                }
                emojiExtParams.setEnterMethod(str);
                emojiExtParams.setConvId(this.mSessionInfo.getConversationId());
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId());
                if (conversationLJII != null) {
                    lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
                }
                emojiExtParams.setConvShortId(lValueOf);
                SessionInfo sessionInfo = this.mSessionInfo;
                if (sessionInfo != null && (singleChatFromUser2 = sessionInfo.getSingleChatFromUser()) != null && singleChatFromUser2.getFollowStatus() == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                emojiExtParams.setFollowEachOther(Boolean.valueOf(z2));
                if (this.mSessionInfo.isGroupChat() || this.mSessionInfo.isThreadChat()) {
                    z3 = true;
                }
                emojiExtParams.setGroupChat(Boolean.valueOf(z3));
                emojiExtParams.setVirtualAi(ConversationExtKt.LLJJJ(this.mSessionInfo));
                emojiExtParams.setToUserId(Long.valueOf(C1754620veT.LJ(this.mSessionInfo.getConversationId())));
                if (Intrinsics.areEqual(emojiExtParams.isGroupChat(), Boolean.TRUE)) {
                    Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId());
                    if (ConversationExtKt.LJZI(conversationLJII2)) {
                        str2 = "creator_fans";
                    } else if (ConversationExtKt.LLIIJI(conversationLJII2)) {
                        str2 = "fans";
                    } else {
                        str2 = LiveAudienceAvatarConfig.DEFAULT;
                    }
                    emojiExtParams.setGroupType(str2);
                }
                iEmojiChoosePanel.panelChangeStart(true, emojiExtParams);
                return;
            }
            return;
        }
        IEmojiChoosePanel iEmojiChoosePanel2 = this.emojiChoosePanel;
        if (iEmojiChoosePanel2 == null) {
            return;
        }
        EmojiExtParams emojiExtParams2 = new EmojiExtParams();
        emojiExtParams2.setConvId(this.mSessionInfo.getConversationId());
        Conversation conversationLJII3 = C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId());
        if (conversationLJII3 != null) {
            lValueOf = Long.valueOf(conversationLJII3.getConversationShortId());
        }
        emojiExtParams2.setConvShortId(lValueOf);
        if (!this.mSessionInfo.isGroupChat() && !this.mSessionInfo.isThreadChat()) {
            z = false;
        } else {
            z = true;
        }
        emojiExtParams2.setGroupChat(Boolean.valueOf(z));
        SessionInfo sessionInfo2 = this.mSessionInfo;
        if (sessionInfo2 == null || (singleChatFromUser = sessionInfo2.getSingleChatFromUser()) == null || singleChatFromUser.getFollowStatus() != 2) {
            z4 = false;
        }
        emojiExtParams2.setFollowEachOther(Boolean.valueOf(z4));
        iEmojiChoosePanel2.panelChangeStart(false, emojiExtParams2);
    }

    @Override // X.InterfaceC1722550uok
    public void clickVideoCall(XrMobParams xrMobParams, String str, StartIMSingleCallParams.ApplyEffectParams applyEffectParams) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        this.ripsPanelCompatible.clickVideoCall(xrMobParams, str, applyEffectParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public void searchGifWithWord(String str, int i, String str2) {
        C1718790uig.LIZ(this, new ALambdaS865S0100000_34(this, 303));
    }

    public final void landingEmojiTypeIfNeed(int i, String str, String str2) {
        IEmojiChoosePanel iEmojiChoosePanel;
        if (i >= 0) {
            IEmojiChoosePanel iEmojiChoosePanel2 = this.emojiChoosePanel;
            if (iEmojiChoosePanel2 != null) {
                iEmojiChoosePanel2.LJIIL(i, str);
                return;
            }
            return;
        }
        if (!IMExtensionsKt.isNonNullOrEmpty(str2) || (iEmojiChoosePanel = this.emojiChoosePanel) == null) {
            return;
        }
        Intrinsics.checkNotNull(str2);
        iEmojiChoosePanel.LJIIIZ(str2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi, X.InterfaceC1728900uyz
    public void switchPanel(final int i, final String str, final boolean z) {
        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("input switchPanel panelType =");
        sb.append(i);
        sb.append(" enterMethod = ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMModuleTag iMModuleTag2 = IMModuleTag.InputDrawer;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("input switchPanel panelType =");
        sb2.append(i);
        sb2.append(" enterMethod = ");
        sb2.append(str);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        C1718790uig.LIZ(this, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI.switchPanel.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                EditText editTextView;
                boolean z2;
                boolean z3;
                boolean z4;
                final InputPanelUI inputPanelUI = InputPanelUI.this;
                final int i2 = inputPanelUI.curPanelType;
                final int i3 = i;
                Task.call(new Callable() { // from class: X.0uor
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String str2;
                        String conversationId;
                        String str3;
                        String str4;
                        Map<String, String> logExtras;
                        int i4 = i2;
                        int i5 = i3;
                        InputPanelUI inputPanelUI2 = inputPanelUI;
                        SessionInfo sessionInfo = inputPanelUI2.mSessionInfo;
                        IEmojiChoosePanel iEmojiChoosePanel = inputPanelUI2.emojiChoosePanel;
                        if (i4 != i5) {
                            if (i4 != -2) {
                                if (i4 != -1) {
                                    if (i4 != 1) {
                                        str2 = "";
                                    } else {
                                        str2 = "switch_from_emoji";
                                    }
                                } else {
                                    str2 = "popup";
                                }
                            } else {
                                str2 = "switch_from_text";
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                if (sessionInfo != null) {
                                    conversationId = sessionInfo.getConversationId();
                                } else {
                                    conversationId = null;
                                }
                                long jLJ = C1754620veT.LJ(conversationId);
                                String strValueOf = String.valueOf(jLJ);
                                if (jLJ > 0) {
                                    str3 = "private";
                                } else {
                                    str3 = "group";
                                }
                                String str5 = "chat";
                                if (i5 != -2) {
                                    if (i5 == 1) {
                                        HashMap map = new HashMap();
                                        map.put("to_user_id", strValueOf);
                                        map.put("conversation_id", conversationId);
                                        map.put("chat_type", str3);
                                        map.put("enter_from", "chat");
                                        map.put("show_method", str2);
                                        map.put("process_id", C1854550yFe.LJJIIZ(conversationId));
                                        if (iEmojiChoosePanel != null) {
                                            iEmojiChoosePanel.LJIILJJIL(new AObjectS315S0100000_24(map, 4));
                                        }
                                        C1866710yZG.LJFF("show_emoji_panel", map);
                                    }
                                } else {
                                    if (ABIMIMExperienceOptTrack.LIZ() && sessionInfo != null && sessionInfo.getFromHalfScreen()) {
                                        str5 = "chat_half";
                                    }
                                    if (sessionInfo != null && (logExtras = sessionInfo.getLogExtras()) != null) {
                                        str4 = logExtras.get("enter_chat_time");
                                    } else {
                                        str4 = null;
                                    }
                                    HashMap map2 = new HashMap();
                                    map2.put("to_user_id", strValueOf);
                                    map2.put("conversation_id", conversationId);
                                    map2.put("chat_type", str3);
                                    map2.put("enter_from", str5);
                                    map2.put("show_method", str2);
                                    map2.put("process_id", C1854550yFe.LJJIIZ(conversationId));
                                    map2.put("enter_chat_time", str4);
                                    C1866710yZG.LJFF("show_keyboard", map2);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, ThreadPoolHelper.getIOExecutor());
                int i4 = i;
                if (i4 != -1) {
                    InputPanelUI.this.handleEmojiPanelChange(i4, str);
                }
                SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = InputPanelUI.this.inputPanelView;
                SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = null;
                if (softInputResizeFuncLayoutView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                    softInputResizeFuncLayoutView = null;
                }
                if (ImInputDrawerExp.LIZ(Integer.valueOf(InputPanelUI.this.mSessionInfo.getChatType()))) {
                    editTextView = InputPanelUI.this.getInputDrawerApi().getEditTextView();
                } else {
                    editTextView = InputPanelUI.this.getInputApi().getEditTextView();
                }
                softInputResizeFuncLayoutView.setEditText(editTextView);
                int i5 = i;
                if (i5 != -2) {
                    boolean z5 = false;
                    if (i5 != -1) {
                        if (i5 != 1) {
                            if (i5 != 2) {
                                switch (i5) {
                                    case 8:
                                        InputPanelUI.this.showAnswerPanel();
                                        break;
                                    case 9:
                                        InputPanelUI.this.showSearchPanel();
                                        break;
                                    case 10:
                                        InputPanelUI.this.showPlayPanel();
                                        break;
                                }
                            } else {
                                SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView3 = InputPanelUI.this.inputPanelView;
                                if (softInputResizeFuncLayoutView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                                } else {
                                    softInputResizeFuncLayoutView2 = softInputResizeFuncLayoutView3;
                                }
                                BottomPanleAnimatorManager bottomPanleAnimatorManager = softInputResizeFuncLayoutView2.b;
                                if (bottomPanleAnimatorManager != null && bottomPanleAnimatorManager.LJ == 2) {
                                    InputPanelUI.this.tryCloseInputPanelIfNeed();
                                } else {
                                    InputPanelUI inputPanelUI2 = InputPanelUI.this;
                                    if (inputPanelUI2.curPanelType != -1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    inputPanelUI2.isShowSoftKeyboardWhenClickMultiPanel = z2;
                                    TimonTransmit.android_view_View_post(inputPanelUI2.getMyView(), new Runnable() { // from class: X.0uvz
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            PhotoPermissionChecker.LJFF(ApplicationUtil.INSTANCE.getApplication());
                                        }
                                    });
                                    if (PrivateConfigManager.LIZJ(InputPanelUI.this.mSessionInfo)) {
                                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                        InterfaceC1722610uoq xrtcAwemeService = platformAbility.getXrtcAwemeService();
                                        SessionInfo sessionInfo = InputPanelUI.this.mSessionInfo;
                                        platformAbility.getXrtcAwemeService().LJJJJJ();
                                        xrtcAwemeService.LJJIJIIJIL(sessionInfo, 4, new ALambdaS918S0100000_34(InputPanelUI.this, 330));
                                    } else if (InputPanelUI.this.mSessionInfo.isGroupChat()) {
                                        NoEntranceReason noEntranceReasonGroupDisableVoipEntranceReason = InputPanelUI.this.mSessionInfo.groupDisableVoipEntranceReason();
                                        NoEntranceReason noEntranceReason = NoEntranceReason.ENABLE;
                                        if (noEntranceReasonGroupDisableVoipEntranceReason == noEntranceReason) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (noEntranceReasonGroupDisableVoipEntranceReason == noEntranceReason) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                                        int iLIZIZ = platformAbility2.getXrtcAwemeService().LIZIZ();
                                        if (iLIZIZ != 0 ? !(iLIZIZ != 1 || !z3) : z4) {
                                            if (platformAbility2.getXrtcAwemeService().LJI()) {
                                                z5 = true;
                                            }
                                        }
                                        InputPanelUI.this.showMultiPanel(z3, z4, z5);
                                    } else if (InputPanelUI.this.mSessionInfo.isConsultChat() || InputPanelUI.this.mSessionInfo.isThreadChat() || InputPanelUI.this.mSessionInfo.isFormatChat()) {
                                        InputPanelUI.this.showMultiPanel(false, false, false);
                                    }
                                    UploadManager.LIZJ().LIZLLL();
                                }
                            }
                        } else {
                            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView4 = InputPanelUI.this.inputPanelView;
                            if (softInputResizeFuncLayoutView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                            } else {
                                softInputResizeFuncLayoutView2 = softInputResizeFuncLayoutView4;
                            }
                            softInputResizeFuncLayoutView2.LIZJ(1, str, z);
                        }
                    } else {
                        InputPanelUI.this.resetPanel(0, str, true, z);
                    }
                } else {
                    SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView5 = InputPanelUI.this.inputPanelView;
                    if (softInputResizeFuncLayoutView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                    } else {
                        softInputResizeFuncLayoutView2 = softInputResizeFuncLayoutView5;
                    }
                    softInputResizeFuncLayoutView2.LIZJ(-2, str, z);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public void sendReplyGif(GifReplyBean gifReplyBean, String enterMethod, Map<String, ? extends Object> map) {
        boolean z;
        Intrinsics.checkNotNullParameter(gifReplyBean, "gifReplyBean");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        BaseEmoji baseEmoji = new BaseEmoji();
        Emoji emojiTransformToEmoji = gifReplyBean.transformToEmoji(true);
        String str = this.TAG_EMOJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gifReplyBean.id = ");
        sb.append(gifReplyBean.getId());
        IMLog.LIZIZ(str, StringBuilderCache.release(sb));
        baseEmoji.LIZLLL = emojiTransformToEmoji;
        baseEmoji.LJI = "similar_reply";
        EmojiServiceProxy.get().LJJJJ(emojiTransformToEmoji);
        HashMap map2 = new HashMap();
        if (gifReplyBean.getRankIndex() > 0) {
            map2.put("rank", Integer.valueOf(gifReplyBean.getRankIndex()));
        }
        String replyEmojiId = gifReplyBean.getReplyEmojiId();
        if (replyEmojiId != null && replyEmojiId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (!z) {
            String replyEmojiId2 = gifReplyBean.getReplyEmojiId();
            if (replyEmojiId2 == null) {
                replyEmojiId2 = "";
            }
            map2.put("reply_emoji_id", replyEmojiId2);
        }
        String logPb = gifReplyBean.getLogPb();
        if (logPb != null && logPb.length() != 0) {
            String logPb2 = gifReplyBean.getLogPb();
            if (logPb2 != null) {
                str2 = logPb2;
            }
            map2.put("search_log_id", str2);
        }
        if (map != null && map.get("enter_from") != null) {
            map2.put("enter_from", "chat");
        }
        sendBigEmoji(null, baseEmoji, 20, -1, map2, enterMethod);
    }

    public final void showMultiPanel(boolean z, boolean z2, boolean z3) {
        InterfaceC1734540v85 interfaceC1734540v85;
        String str;
        InterfaceC1734540v85 interfaceC1734540v852 = this.multiTypeInputPanel;
        boolean z4 = false;
        if (interfaceC1734540v852 == null) {
            InputPanelParams inputPanelParams = new InputPanelParams(this.mSessionInfo);
            inputPanelParams.LJIILLIIL = "chat_panel_shoot";
            inputPanelParams.LJIILL = "im_shoot";
            inputPanelParams.LJIIIZ = z;
            inputPanelParams.LJIIJ = z2;
            inputPanelParams.LJIIJJI = z3;
            InputPanelParams inputPanelParams2 = this.mInputPanelParams;
            inputPanelParams.LIZIZ = inputPanelParams2.LIZIZ;
            inputPanelParams.LIZJ = inputPanelParams2.LIZJ;
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = this.inputPanelView;
            if (softInputResizeFuncLayoutView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView = null;
            }
            this.multiTypeInputPanel = new MultiTypeInputPanelWith2Row(softInputResizeFuncLayoutView, inputPanelParams, getChatScreenSizeLogic(), getChatPadServiceLogic(), getLifecycleOwner());
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = this.inputPanelView;
            if (softInputResizeFuncLayoutView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView2 = null;
            }
            InterfaceC1734540v85 interfaceC1734540v853 = this.multiTypeInputPanel;
            Intrinsics.checkNotNull(interfaceC1734540v853);
            softInputResizeFuncLayoutView2.LIZIZ(2, interfaceC1734540v853.LIZIZ());
            if (C568870MCs.LIZ) {
                InterfaceC1734540v85 interfaceC1734540v854 = this.multiTypeInputPanel;
                Intrinsics.checkNotNull(interfaceC1734540v854);
                this.multiPanelllv = interfaceC1734540v854.LIZIZ();
                updatePanelBg();
            }
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView3 = this.inputPanelView;
            if (softInputResizeFuncLayoutView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView3 = null;
            }
            softInputResizeFuncLayoutView3.LIZ(2, this.multiTypeInputPanel);
        } else if (interfaceC1734540v852.LJII() && (interfaceC1734540v85 = this.multiTypeInputPanel) != null) {
            interfaceC1734540v85.LJI();
        }
        setMutiliPanelHasRef();
        if (!this.mSessionInfo.getFromHalfScreen()) {
            notifyMultiPanelChange();
        }
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView4 = this.inputPanelView;
        if (softInputResizeFuncLayoutView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView4 = null;
        }
        softInputResizeFuncLayoutView4.LIZJ(2, "showMultiPanel", false);
        InputPanelParams inputPanelParams3 = this.mInputPanelParams;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        PhotoPermissionChecker.newInstance().getClass();
        if (PhotoPermissionChecker.LJ() && !C1712660uYn.LIZ(inputPanelParams3, context)) {
            z4 = true;
        }
        PhotoPermissionChecker.newInstance().getClass();
        boolean zLJ = PhotoPermissionChecker.LJ();
        if (ImAbNewReportExperiment.LIZ()) {
            C1734560v87 c1734560v87 = new C1734560v87(this.mSessionInfo);
            c1734560v87.LIZJ("to_status", "open");
            String str2 = ProfileManager.VERSION;
            if (!zLJ) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            c1734560v87.LIZJ("album_preview_permission", str);
            if (!z4) {
                str2 = "0";
            }
            c1734560v87.LIZJ("album_preview", str2);
            c1734560v87.report();
            return;
        }
        C1848800y6N.LJIIZILJ(this.mSessionInfo.getConversationId(), this.mSessionInfo.isGroupChat(), true, z4, Boolean.valueOf(zLJ));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi, X.InterfaceC1728900uyz
    public void resetPanel(final int i, final String str, final boolean z, final boolean z2) {
        C1718790uig.LIZ(this, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI.resetPanel.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str2 = "0";
                if (i == 1 && this.curPanelType == 2) {
                    if (ImAbNewReportExperiment.LIZ()) {
                        C1734560v87 c1734560v87 = new C1734560v87(this.mSessionInfo);
                        c1734560v87.LIZJ("to_status", "close");
                        c1734560v87.LIZJ("album_preview_permission", "0");
                        c1734560v87.LIZJ("album_preview", "0");
                        c1734560v87.report();
                    } else {
                        C1848800y6N.LJIIZILJ(this.mSessionInfo.getConversationId(), this.mSessionInfo.isGroupChat(), false, false, null);
                    }
                }
                if (IMEnableEmojiPanelUp.LIZ()) {
                    InputPanelUI inputPanelUI = this;
                    if (inputPanelUI.curPanelType == 1) {
                        Lazy lazy = EmojiBusinessMobHelper.LIZ;
                        EmojiBusinessMobHelper.LJIL("click_other_to_down", inputPanelUI.getMobExtraParams());
                    }
                }
                if (z) {
                    InputPanelUI.handleEmojiPanelChange$default(this, -1, null, 2, null);
                    SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = this.inputPanelView;
                    if (softInputResizeFuncLayoutView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                        softInputResizeFuncLayoutView = null;
                    }
                    boolean zLIZ = C1720620uld.LIZ(this.recyclerView);
                    int i2 = i;
                    String str3 = str;
                    boolean z3 = z2;
                    softInputResizeFuncLayoutView.getClass();
                    HashMap map = new HashMap();
                    if (zLIZ) {
                        str2 = ProfileManager.VERSION;
                    }
                    map.put("keepKeyboard", str2);
                    BottomPanleAnimatorManager bottomPanleAnimatorManager = softInputResizeFuncLayoutView.b;
                    if (bottomPanleAnimatorManager != null) {
                        Context context = softInputResizeFuncLayoutView.getContext();
                        EditText editText = softInputResizeFuncLayoutView.a;
                        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("resetPanel panelType =");
                        sb.append(-1);
                        sb.append(" currentPanelType = ");
                        sb.append(bottomPanleAnimatorManager.LJ);
                        sb.append(", from=");
                        sb.append(i2);
                        sb.append(" source=");
                        sb.append(str3);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (bottomPanleAnimatorManager.LJ != -1) {
                            bottomPanleAnimatorManager.LJFF(context, -1, editText, map, str3, z3);
                        }
                    }
                }
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.mSessionInfo.getChatType()))) {
                    this.getInputDrawerApi().resetInputType();
                } else {
                    this.getInputApi().resetInput();
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void showSearchEmojiPanel(boolean z, String str, String str2, FragmentManager fragmentManager) {
        String str3 = str;
        IEmojiChoosePanel iEmojiChoosePanel = this.emojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            FragmentActivity fragmentActivity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
            InterfaceC1734870v8c interfaceC1734870v8c = new InterfaceC1734870v8c() { // from class: X.0v81
                @Override // X.InterfaceC1734870v8c
                public final void LIZIZ(View view, BaseEmoji baseEmoji, Map map) {
                    InputPanelUI.sendEmoji$default(this.LIZ, baseEmoji, 4, 0, map, "hot", false, 32, null);
                }

                @Override // X.InterfaceC1734870v8c
                public final void LIZ(View view, C1734760v8R stickerBean, BaseEmoji emoji, Map map) {
                    Intrinsics.checkNotNullParameter(stickerBean, "stickerBean");
                    Intrinsics.checkNotNullParameter(emoji, "emoji");
                    this.LIZ.sendSearchGif(stickerBean, true, "search", map);
                }
            };
            EmojiChooseParams emojiChooseParamsLJIILIIL = iEmojiChoosePanel.LJIILIIL();
            if (str3 == null) {
                str3 = "";
            }
            C1737160vCJ.LIZ(fragmentActivity, interfaceC1734870v8c, emojiChooseParamsLJIILIIL, str3, this.mSessionInfo, str2, z, fragmentManager);
        }
    }

    public final boolean sendLightInteractionMsg(int i, BaseEmoji baseEmoji, MsgRefInfoWrapper msgRefInfoWrapper, boolean z) {
        String displayName;
        String str;
        String strLJIIJJI;
        String strLJIJ;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId());
        if ((this.mSessionInfo.isSingleChat() || ImLightInteractiveEmojiSettings.LIZ()) && i == 12) {
            EmojiServiceProxy.get().LJJIL();
            C1737240vCR c1737240vCR = C1737240vCR.LIZ;
            Emoji detailEmoji = baseEmoji.getDetailEmoji();
            String str2 = null;
            if (detailEmoji != null) {
                displayName = detailEmoji.getDisplayName();
            } else {
                displayName = null;
            }
            InteractiveEmojiResource interactiveEmojiResourceLIZJ = c1737240vCR.LIZJ(displayName);
            if (ABIMEmojiMobOpt.LIZ()) {
                str = baseEmoji.LJIIIIZZ;
            } else {
                str = baseEmoji.LJFF;
            }
            if (interactiveEmojiResourceLIZJ != null && (strLJIIJJI = interactiveEmojiResourceLIZJ.LJIIJJI()) != null) {
                LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                if (conversationLJII != null) {
                    strLJIJ = ConversationExtKt.LJIJ(conversationLJII);
                } else {
                    strLJIJ = null;
                }
                if (lightInteractionService.LIZLLL(strLJIIJJI, strLJIJ)) {
                    LightInteractionService lightInteractionService2 = LightInteractionService.LIZIZ;
                    C1735060v8v c1735060v8v = new C1735060v8v();
                    c1735060v8v.LIZJ(strLJIIJJI);
                    c1735060v8v.LJ(this.mSessionInfo.getConversationId());
                    if (!this.mSessionInfo.isSingleChat()) {
                        str2 = "lite_emoji";
                    }
                    c1735060v8v.LJI(new C1734970v8m(str, null, null, null, "chat", false, true, null, msgRefInfoWrapper, false, null, null, null, null, null, null, null, 0, null, str2, 523950));
                    c1735060v8v.LJIIIZ(z);
                    c1735060v8v.LJII(new C1382170lxk(false, 2));
                    lightInteractionService2.LIZJ(c1735060v8v.LIZ());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send light:");
                    sb.append(strLJIIJJI);
                    IMLog.i(StringBuilderCache.release(sb));
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void appendSendEmojiMobParams(com.ss.android.ugc.aweme.emoji.base.BaseEmoji r11, int r12, X.InterfaceC580460Miv r13, java.util.Map<java.lang.String, ? extends java.lang.Object> r14) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI.appendSendEmojiMobParams(com.ss.android.ugc.aweme.emoji.base.BaseEmoji, int, X.0Miv, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01b4  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sendSearchGif(X.C1734760v8R r17, boolean r18, java.lang.String r19, java.util.Map<java.lang.String, ? extends java.lang.Object> r20) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI.sendSearchGif(X.0v8R, boolean, java.lang.String, java.util.Map):void");
    }

    public static /* synthetic */ void handleEmojiPanelChange$default(InputPanelUI inputPanelUI, int i, String str, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                str = null;
            }
            inputPanelUI.handleEmojiPanelChange(i, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleEmojiPanelChange");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public void sendBigEmoji(View view, BaseEmoji baseEmoji, int i, int i2, Map<String, ? extends Object> map, String str) {
        sendEmoji$default(this, baseEmoji, i, i2, map, str, false, 32, null);
    }

    public final void sendEmoji(final BaseEmoji baseEmoji, final int i, final int i2, final Map<String, ? extends Object> map, final String str, final boolean z) {
        AICommonServiceLogic aiCommonServiceLogic = getAiCommonServiceLogic();
        if ((aiCommonServiceLogic != null && aiCommonServiceLogic.LJIIZILJ()) || baseEmoji == null) {
            return;
        }
        new C2348771Gq8((Context) getInjectionAware().get(Context.class, null), new InterfaceC2348781Gq9() { // from class: X.0uvy
            /* JADX WARN: Code restructure failed: missing block: B:133:0x033c, code lost:
            
                r11 = r2.getInputApi().getSubDraftTitleManager();
             */
            /* JADX WARN: Code restructure failed: missing block: B:134:0x0346, code lost:
            
                if (r11 == null) goto L141;
             */
            /* JADX WARN: Code restructure failed: missing block: B:135:0x0348, code lost:
            
                r13 = r11.LJIJJ(new int[0]);
             */
            /* JADX WARN: Code restructure failed: missing block: B:68:0x0149, code lost:
            
                if (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp.LIZ(java.lang.Integer.valueOf(r2.mSessionInfo.getChatType())) == false) goto L133;
             */
            /* JADX WARN: Code restructure failed: missing block: B:69:0x014b, code lost:
            
                r11 = r2.getRefMsgApi().generateRefMsgInfo(new int[0]);
             */
            /* JADX WARN: Code restructure failed: missing block: B:70:0x0157, code lost:
            
                if (r11 == null) goto L73;
             */
            /* JADX WARN: Code restructure failed: missing block: B:71:0x0159, code lost:
            
                com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper.Companion.getClass();
                r13 = X.C1717080ufv.LIZJ(r11);
             */
            /* JADX WARN: Code restructure failed: missing block: B:72:0x0162, code lost:
            
                if (r13 != null) goto L76;
             */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x0164, code lost:
            
                r11 = r2.getQuickReplyApi().generateExternalRefInfo();
             */
            /* JADX WARN: Code restructure failed: missing block: B:74:0x016e, code lost:
            
                if (r11 == null) goto L141;
             */
            /* JADX WARN: Code restructure failed: missing block: B:75:0x0170, code lost:
            
                com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper.Companion.getClass();
                r13 = X.C1717080ufv.LIZLLL(r11);
             */
            /* JADX WARN: Removed duplicated region for block: B:115:0x029e  */
            /* JADX WARN: Removed duplicated region for block: B:118:0x02c2  */
            /* JADX WARN: Removed duplicated region for block: B:125:0x0305  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x03e5  */
            /* JADX WARN: Removed duplicated region for block: B:192:0x0468  */
            /* JADX WARN: Removed duplicated region for block: B:195:0x046e A[PHI: r9
              0x046e: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v8 java.lang.String) binds: [B:193:0x046a, B:31:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00ba  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x00f8  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x010f  */
            /* JADX WARN: Removed duplicated region for block: B:86:0x01d2  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x01ed  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0239  */
            @Override // X.InterfaceC2348781Gq9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void sendMsg() {
                /*
                    Method dump skipped, instructions count: 1140
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1727030uvy.sendMsg():void");
            }
        }).sendMsg();
    }

    public final void mobEmojiGeneralClick(BaseEmoji baseEmoji, Emoji emoji, int i, int i2, Map<String, ? extends Object> map, String str) {
        boolean z;
        Object obj;
        Long l;
        long jLongValue;
        Object obj2;
        String str2;
        Object obj3;
        String str3;
        int iIntValue;
        Integer num;
        String textFromEditText;
        String searchKeyword = emoji.getSearchKeyword();
        if (searchKeyword != null && searchKeyword.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object obj4 = null;
        if (z) {
            InterfaceC1740010vGu interfaceC1740010vGu = this.emojiPanelContainerBridge;
            if (interfaceC1740010vGu != null) {
                textFromEditText = interfaceC1740010vGu.getTextFromEditText();
            } else {
                textFromEditText = null;
            }
            emoji.setSearchKeyword(textFromEditText);
        }
        if (map != null) {
            obj = map.get("from_emoji_id");
        } else {
            obj = null;
        }
        if (obj instanceof Long) {
            l = (Long) obj;
        } else {
            l = null;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        if (map != null) {
            obj2 = map.get("reply_emoji_id");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        if (map != null) {
            obj3 = map.get("search_log_id");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str3 = (String) obj3;
        } else {
            str3 = null;
        }
        if (map != null) {
            obj4 = map.get("rank");
        }
        if ((obj4 instanceof Integer) && (num = (Integer) obj4) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        C1739040vFL c1739040vFL = new C1739040vFL();
        C1739000vFH c1739000vFH = c1739040vFL.LIZ;
        c1739000vFH.LIZLLL = str;
        c1739000vFH.LJJI = false;
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        c1739040vFL.LIZ(EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
        C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
        c1739000vFH2.LJIILLIIL = "chat";
        if (jLongValue != -1) {
            c1739000vFH2.LJIJ = jLongValue;
        }
        if (str2 != null && str2.length() != 0) {
            c1739040vFL.LIZ.LJIJI = str2;
        }
        if (Intrinsics.areEqual(baseEmoji.LJI, "similar_reply")) {
            if (ABIMEmojiMobOpt.LIZ()) {
                c1739040vFL.LIZ.LIZLLL = "click_similar_reply_emoji_panel";
            }
            C1739000vFH c1739000vFH3 = c1739040vFL.LIZ;
            c1739000vFH3.LJJIFFI = "similar_reply";
            c1739000vFH3.LIZ = "similar_reply";
        }
        if (str3 != null && str3.length() != 0) {
            c1739040vFL.LIZ.LJJII = str3;
        }
        C1739000vFH c1739000vFH4 = c1739040vFL.LIZ;
        if (Intrinsics.areEqual(str, "search")) {
            c1739000vFH4.LJ = "search";
        }
        C1730840v27.LIZIZ(this.mSessionInfo.getConversationId(), c1739000vFH4, baseEmoji, i, iIntValue);
    }

    public final void performSendEmojiMsg(InterfaceC580460Miv interfaceC580460Miv, String str, BaseContent baseContent, Map<String, String> map, final BaseEmoji baseEmoji, int i, Map<String, ? extends Object> map2, Map<String, String> map3) {
        C1743650vMm c1743650vMmLJ = interfaceC580460Miv.LJ(str);
        c1743650vMmLJ.LIZ.LJII = map;
        C1724620us5 params = C1724530urw.LIZIZ(null, this.mSessionInfo);
        Intrinsics.checkNotNullParameter(params, "params");
        c1743650vMmLJ.LIZ.LJIIIIZZ = params;
        c1743650vMmLJ.LJIIJ(baseContent);
        appendSendEmojiMobParams(baseEmoji, i, c1743650vMmLJ, map2);
        c1743650vMmLJ.LJFF(new InterfaceC1709990uUU() { // from class: X.0v86
            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LIZIZ(Conversation conversation, Message message, IMError iMError) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map4) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message message) {
                this.LIZ.handleSendInteractiveEmoji(baseEmoji);
            }
        });
        if (map3 != null && !map3.isEmpty()) {
            c1743650vMmLJ.LIZ.LJFF = map3;
        }
    }

    public static /* synthetic */ void sendEmoji$default(InputPanelUI inputPanelUI, BaseEmoji baseEmoji, int i, int i2, Map map, String str, boolean z, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 32) != 0) {
                z = false;
            }
            inputPanelUI.sendEmoji(baseEmoji, i, i2, map, str, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendEmoji");
    }
}
