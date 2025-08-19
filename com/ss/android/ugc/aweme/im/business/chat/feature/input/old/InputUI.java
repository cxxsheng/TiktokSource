package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import X.AbstractC1717930uhI;
import X.AbstractC1718440ui7;
import X.C08ES;
import X.C0FF8;
import X.C0G0D;
import X.C0UWX;
import X.C1435805cv;
import X.C1707880uR5;
import X.C1712650uYm;
import X.C1715320ud5;
import X.C1715910ue2;
import X.C1716730ufM;
import X.C1716820ufV;
import X.C1716940ufh;
import X.C1717130ug0;
import X.C1717200ug7;
import X.C1717210ug8;
import X.C1717220ug9;
import X.C1717450ugW;
import X.C1717600ugl;
import X.C1717920uhH;
import X.C1718130uhc;
import X.C1718220uhl;
import X.C1718230uhm;
import X.C1718290uhs;
import X.C1718430ui6;
import X.C1718460ui9;
import X.C1718510uiE;
import X.C1718600uiN;
import X.C1718690uiW;
import X.C1718820uij;
import X.C1719250ujQ;
import X.C1719970uka;
import X.C1719980ukb;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C1726380uuv;
import X.C1727070uw2;
import X.C1727210uwG;
import X.C1727280uwN;
import X.C1729700v0H;
import X.C1731680v3T;
import X.C1740300vHN;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1837460xo5;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1865690yXc;
import X.C1866710yZG;
import X.C2190708bO;
import X.C2286308qo;
import X.C558270LoE;
import X.C558860LpB;
import X.C568870MCs;
import X.C568890MCu;
import X.C576700Mcr;
import X.C579200Mgt;
import X.InterfaceC1716930ufg;
import X.InterfaceC1717710ugw;
import X.InterfaceC1718330uhw;
import X.InterfaceC1718370ui0;
import X.InterfaceC1718420ui5;
import X.InterfaceC1718630uiQ;
import X.InterfaceC1718760uid;
import X.InterfaceC1728110uxi;
import X.InterfaceC1734660v8H;
import X.ViewOnClickListenerC2154308Pi;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS171S0100000_34;
import Y.AObjectS88S0200000_34;
import Y.ATListenerS640S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.LayoutParamsExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.abtest.ABFeaturePanelExp;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.IMHideBottomLineSetting;
import com.ss.android.ugc.aweme.im.abtest.IMSendMsgWithNlExp;
import com.ss.android.ugc.aweme.im.abtest.ImABVoiceAndTextAppearInTimeFix;
import com.ss.android.ugc.aweme.im.abtest.ImActionBarErrorFix;
import com.ss.android.ugc.aweme.im.abtest.ImColorCardBugfixExp;
import com.ss.android.ugc.aweme.im.abtest.ImEmojiPanelLandingStrategySetting;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgPart3;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordBarNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordIconNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.RefPanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.IInputView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputMobMonitor;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.SubDraftTitleComponent;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputExchangeImageBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.FeaturePanelChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.sendmsgnl.SendMsgNlTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.platform.PlatformConfManager;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.consult.IMConsultViewModel;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.EmojiConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ToastLengthFilter;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.InputMenuManagerNew;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.ConfType;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.manager.PictureSwitchManager;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.EnterChatResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InputMenuStyle;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.servicechat.ServiceChatManager;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.MentionData;
import com.ss.android.ugc.aweme.im.service.model.RecommendQuestion;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.ALambdaS161S1200000_34;
import kotlin.jvm.internal.ALambdaS2S2310000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS99S1300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

@Deprecated(message = "参见InputDrawerUI，重构实验中，本类为对照组，预期废弃，变动更改请同步至实验组代码")
/* loaded from: classes29.dex */
public abstract class InputUI<inputLogic extends InputLogic> extends NestedRipsUI<inputLogic, C0UWX> implements InputApi, RefPanelApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1716940ufh Companion;
    public static final int bgInputBg;
    public final MutableLiveData<Boolean> actionBarNeedAnimation;
    public ExViewStub aiChatInputTips;
    public final ReadOnlyProperty aiCommonServiceLogic$delegate;
    public final ReadOnlyProperty albumQuickSendApi$delegate;
    public final ReadOnlyProperty audioApi$delegate;
    public AudioRecordIconNew audioRecordIconNew;
    public View bottomDivider;
    public final ReadOnlyProperty businessInfoServiceLogic$delegate;
    public final ReadOnlyProperty chatPadServiceLogic$delegate;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public final Conversation conversation;
    public MutableLiveData<Integer> curInput;
    public LinearLayout editLayout;
    public Drawable editLayoutBg;
    public SearchableEditText editText;
    public final MutableLiveData<Boolean> enterPriseMenuShowStatus;
    public final ReadOnlyProperty groupAtApi$delegate;
    public boolean hasInitEnterPriseMenu;
    public int hintColorActivated;
    public int hintColorUnactivated;
    public final ReadOnlyProperty idleTipsApi$delegate;
    public final MutableLiveData<Boolean> imPrivateChatMenuShowStatus;
    public View inputActionContainer;
    public Drawable inputBgLayoutBg;
    public final Observer<Integer> inputChanelObserver;
    public final MutableLiveData<Integer> inputChannelClickStatus;
    public LinearLayout inputLayout;
    public Drawable inputLayoutBg;
    public InputMenuManagerNew inputMenuManagerNew;
    public C1718690uiW inputMonitor;
    public final MutableLiveData<C1717600ugl> inputViewReady;
    public AbstractC1717930uhI inputViewStyleHolder;
    public boolean isActivated;
    public boolean isEnterpriseDataOk;
    public boolean isFirstShowEmoji;
    public boolean isMenuDataOK;
    public Drawable isolateCameraBg;
    public Drawable isolateGifSearchBg;
    public Drawable isolateMultiBg;
    public String lastMessageWithStickerId;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final Activity mActivity;
    public final C1719250ujQ mAudioChannel;
    public InterfaceC1718370ui0 mChannelClickListener;
    public CommonActionBar mInputActionBar;
    public View mInputBgLayout;
    public InterfaceC1718420ui5 mInputMenuOldApi;
    public final InputPanelParams mInputPanelParams;
    public View mIsolateCameraView;
    public View mIsolateGifSearchView;
    public View mIsolateMultiView;
    public final C1718220uhl mLiteMsgChannel;
    public View.OnClickListener mOnClickListener;
    public ViewOnClickListenerC2154308Pi mOnInputViewListener;
    public View.OnKeyListener mOnKeyListener;
    public View.OnTouchListener mOnTouchListener;
    public final SessionInfo mSessionInfo;
    public final List<InterfaceC1717710ugw> mTextChangedListeners;
    public TextWatcher mTextWatcher;
    public boolean menuShow;
    public AudioRecordBarNew microphoneBtnNew;
    public final ReadOnlyProperty msgEditServiceLogic$delegate;
    public long onCreateTs;
    public final ReadOnlyProperty panelApi$delegate;
    public FrameLayout refPanelContainerV2;
    public final MutableLiveData<C568890MCu> refPanelLiveData;
    public final MutableLiveData<Boolean> sendBtnClick;
    public final Map<String, String> sendMsgExt;
    public final ReadOnlyProperty sendMsgNlTipsApi$delegate;
    public final ReadOnlyProperty singleEnterChatRequestServiceLogic$delegate;
    public SubDraftTitleComponent subDraftTitleComponent;
    public int textColorActivated;
    public int textColorUnactivated;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void adjustActionBar(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ad6;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void mentionIfNeed(IMMember iMMember) {
    }

    public void onChatBusinessInfoReady() {
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void removeMentionText(AtCollectionType atCollectionType) {
    }

    public boolean tryInterceptSwitchToVoice() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void trySwitchInput(int i) {
    }

    public void writeActivateTitledInput(String title, String content) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
    }

    public void writeNewYearCelebrate(List<String> wishes) {
        Intrinsics.checkNotNullParameter(wishes, "wishes");
    }

    public void writeWelcomeWordInput(long j) {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public MutableLiveData<Boolean> getActionBarNeedAnimation() {
        return this.actionBarNeedAnimation;
    }

    public final ExViewStub getAiChatInputTips() {
        return this.aiChatInputTips;
    }

    public final View getBottomDivider() {
        return this.bottomDivider;
    }

    public final MutableLiveData<Integer> getCurInput() {
        return this.curInput;
    }

    public final LinearLayout getEditLayout() {
        return this.editLayout;
    }

    /* renamed from: getEditText, reason: collision with other method in class */
    public final SearchableEditText m869getEditText() {
        return this.editText;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public EditText getEditTextView() {
        return this.editText;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public MutableLiveData<Boolean> getEnterPriseMenuShowStatus() {
        return this.enterPriseMenuShowStatus;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public MutableLiveData<Boolean> getImPrivateChatMenuShowStatus() {
        return this.imPrivateChatMenuShowStatus;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public MutableLiveData<Integer> getInputChannelClickStatus() {
        return this.inputChannelClickStatus;
    }

    public final LinearLayout getInputLayout() {
        return this.inputLayout;
    }

    public final C1718690uiW getInputMonitor() {
        return this.inputMonitor;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public MutableLiveData<Integer> getInputStatus() {
        return this.curInput;
    }

    public final MutableLiveData<C1717600ugl> getInputViewReady() {
        return this.inputViewReady;
    }

    public final AbstractC1717930uhI getInputViewStyleHolder() {
        return this.inputViewStyleHolder;
    }

    public final CommonActionBar getMInputActionBar() {
        return this.mInputActionBar;
    }

    public final View getMInputBgLayout() {
        return this.mInputBgLayout;
    }

    public final InputPanelParams getMInputPanelParams() {
        return this.mInputPanelParams;
    }

    public final View getMIsolateCameraView() {
        return this.mIsolateCameraView;
    }

    public final View getMIsolateGifSearchView() {
        return this.mIsolateGifSearchView;
    }

    public final View getMIsolateMultiView() {
        return this.mIsolateMultiView;
    }

    public final SessionInfo getMSessionInfo() {
        return this.mSessionInfo;
    }

    public final long getOnCreateTs() {
        return this.onCreateTs;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.RefPanelApi
    public LiveData<C568890MCu> getRefPanelShowLiveData() {
        return this.refPanelLiveData;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public MutableLiveData<Boolean> getSendBtnClick() {
        return this.sendBtnClick;
    }

    public final SubDraftTitleComponent getSubDraftTitleComponent() {
        return this.subDraftTitleComponent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public SubDraftTitleComponent getSubDraftTitleManager() {
        return this.subDraftTitleComponent;
    }

    public final boolean isEnterpriseDataOk() {
        return this.isEnterpriseDataOk;
    }

    private final Map<String, String> getMessageBubbleExt() {
        return ChatBubbleHelper.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UWX initialState() {
        return new C0UWX(0);
    }

    private final AudioUiApi getAudioApi() {
        return (AudioUiApi) this.audioApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final ChatBusinessServiceLogic getBusinessInfoServiceLogic() {
        return (ChatBusinessServiceLogic) this.businessInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[10]);
    }

    private final ChatPadServiceLogic getChatPadServiceLogic() {
        return (ChatPadServiceLogic) this.chatPadServiceLogic$delegate.getValue(this, $$delegatedProperties[7]);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[9]);
    }

    private final GroupAtApi getGroupAtApi() {
        return (GroupAtApi) this.groupAtApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final IdleTipsApi getIdleTipsApi() {
        return (IdleTipsApi) this.idleTipsApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final void obtainChannelClickListener() {
        if (this.mChannelClickListener == null) {
            this.mChannelClickListener = new InterfaceC1718370ui0(this) { // from class: X.0uh9
                public final /* synthetic */ InputUI<inputLogic> LIZ;

                {
                    this.LIZ = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:60:0x00f0  */
                @Override // X.InterfaceC1718370ui0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.view.View r12, X.AbstractC1718440ui7 r13, int r14, boolean r15) {
                    /*
                        Method dump skipped, instructions count: 641
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1717840uh9.LIZ(android.view.View, X.0ui7, int, boolean):void");
                }
            };
        }
    }

    private final void obtainClickListener() {
        if (this.mOnClickListener == null) {
            this.mOnClickListener = new ACListenerS42S0100000_4(this, 315);
        }
    }

    private final void obtainOnKeyHandle() {
        if (this.mOnKeyListener == null) {
            this.mOnKeyListener = new View.OnKeyListener(this) { // from class: X.0uha
                public final /* synthetic */ InputUI<inputLogic> a;

                {
                    this.a = this;
                }

                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    if (Intrinsics.areEqual(view, this.a.m869getEditText()) && i == 4 && keyEvent.getAction() == 0) {
                        return this.a.getPanelApi().onBackPressed();
                    }
                    return false;
                }
            };
        }
    }

    private final void obtainOnTouchListener() {
        if (this.mOnTouchListener == null) {
            this.mOnTouchListener = new ATListenerS640S0100000_34(this, 11);
        }
    }

    private final void obtainTextWatcher() {
        if (this.mTextWatcher == null) {
            this.mTextWatcher = new SimpleTextWatcher(this) { // from class: X.0ugx
                public final /* synthetic */ InputUI<inputLogic> a;

                {
                    this.a = this;
                }

                @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    MessageEditManager messageEditManagerLJIILLIIL;
                    String str;
                    Integer value;
                    String strWj;
                    Intrinsics.checkNotNullParameter(s, "s");
                    InputMobMonitor.LIZJ("after");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Iterator<T> it = this.a.mTextChangedListeners.iterator();
                    while (true) {
                        String strRelease = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        InterfaceC1717710ugw interfaceC1717710ugw = (InterfaceC1717710ugw) it.next();
                        if (interfaceC1717710ugw.wL() && (strWj = interfaceC1717710ugw.wj()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strWj);
                            sb.append("_after");
                            strRelease = StringBuilderCache.release(sb);
                        }
                        InputMobMonitor.LIZJ(strRelease);
                        interfaceC1717710ugw.afterTextChanged(s);
                        InputMobMonitor.LIZLLL(strRelease);
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("text change time cost, afterTextChange , time : ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append("ms");
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    InputMobMonitor.LIZJ("mInputActionBar_after");
                    boolean z = false;
                    if (((Boolean) ImABVoiceAndTextAppearInTimeFix.LIZ.getValue()).booleanValue() && (value = this.a.getCurInput().getValue()) != null && value.intValue() == 5) {
                        this.a.switchInput(5, false, false);
                    } else {
                        CommonActionBar mInputActionBar = this.a.getMInputActionBar();
                        if (mInputActionBar != null) {
                            int panelType = this.a.getPanelApi().getPanelType();
                            MsgEditServiceLogic msgEditServiceLogic = this.a.getMsgEditServiceLogic();
                            if (msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null && messageEditManagerLJIILLIIL.LJ() != null) {
                                z = true;
                            }
                            mInputActionBar.LIZIZ(s, panelType, true, z, this.a.hasRefMsg(), this.a.mActivity);
                        }
                    }
                    InputMobMonitor.LIZLLL("mInputActionBar_after");
                    IMLog2.LJIIJ(iMModuleTag, "text change time cost, afterTextChange: mInputActionBar , time : " + (System.currentTimeMillis() - jCurrentTimeMillis2) + "ms", null);
                    this.a.refreshEnable();
                    ((InputLogic) this.a.getLogic()).afterTextChanged(s);
                    InputMobMonitor.LIZLLL("after");
                    SearchableEditText searchableEditTextM869getEditText = this.a.m869getEditText();
                    if (searchableEditTextM869getEditText == null || (str = searchableEditTextM869getEditText.getsetTextfrom()) == null) {
                        str = "input";
                    }
                    InputMobMonitor.LJFF(s.length(), str);
                }

                @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    String str;
                    Intrinsics.checkNotNullParameter(s, "s");
                    C1738380vEH c1738380vEH = InputMobMonitor.LIZ;
                    SessionInfo mSessionInfo = this.a.getMSessionInfo();
                    int length = s.length();
                    SearchableEditText searchableEditTextM869getEditText = this.a.m869getEditText();
                    if (searchableEditTextM869getEditText != null) {
                        str = searchableEditTextM869getEditText.getsetTextfrom();
                    } else {
                        str = null;
                    }
                    InputMobMonitor.LJ(mSessionInfo, length, str);
                    InputMobMonitor.LIZJ("before");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    for (InterfaceC1717710ugw interfaceC1717710ugw : this.a.mTextChangedListeners) {
                        interfaceC1717710ugw.mo21if();
                        InputMobMonitor.LIZJ(null);
                        interfaceC1717710ugw.beforeTextChanged(s, i, i2, i3);
                        InputMobMonitor.LIZLLL(null);
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("text change time cost ,beforeTextChanged time : ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append("ms");
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    InputMobMonitor.LIZLLL("before");
                }

                @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    String strWj;
                    Intrinsics.checkNotNullParameter(s, "s");
                    InputMobMonitor.LIZJ("on");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Iterator<T> it = this.a.mTextChangedListeners.iterator();
                    while (true) {
                        String strRelease = null;
                        if (it.hasNext()) {
                            InterfaceC1717710ugw interfaceC1717710ugw = (InterfaceC1717710ugw) it.next();
                            if (interfaceC1717710ugw.Ye() && (strWj = interfaceC1717710ugw.wj()) != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strWj);
                                sb.append("_on_duration");
                                strRelease = StringBuilderCache.release(sb);
                            }
                            InputMobMonitor.LIZJ(strRelease);
                            interfaceC1717710ugw.onTextChanged(s, i, i2, i3);
                            InputMobMonitor.LIZLLL(strRelease);
                        } else {
                            IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("text change time cost ,onTextChanged time : ");
                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            sb2.append("ms");
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                            InputMobMonitor.LIZLLL("on");
                            return;
                        }
                    }
                }
            };
        }
    }

    private final void refreshInputLeftCameraIcon() {
        InputChannelItemView inputChannelItemViewLJ;
        AbstractC1717930uhI abstractC1717930uhI = this.inputViewStyleHolder;
        if (abstractC1717930uhI != null && (inputChannelItemViewLJ = abstractC1717930uhI.LJ()) != null) {
            inputChannelItemViewLJ.LJFF();
        }
    }

    private final void showVoiceUI() {
        AudioRecordBarNew audioRecordBarNew = this.microphoneBtnNew;
        if (audioRecordBarNew != null) {
            audioRecordBarNew.setVisibility(0);
        }
    }

    public void bindSubUI() {
        attach(new ALambdaS865S0100000_34((InputUI) this, 284));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void clearReference() {
        DraftApi draftManager = ((InputLogic) getLogic()).getDraftManager();
        if (draftManager != null) {
            draftManager.clearReference();
        }
    }

    public final AICommonServiceLogic getAiCommonServiceLogic() {
        return (AICommonServiceLogic) this.aiCommonServiceLogic$delegate.getValue(this, $$delegatedProperties[12]);
    }

    public final AlbumQuickSendApi getAlbumQuickSendApi() {
        return (AlbumQuickSendApi) this.albumQuickSendApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public Editable getEditText() {
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            return searchableEditText.getText();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public int[] getInputViewLocation() {
        LinearLayout linearLayout = this.editLayout;
        if (linearLayout != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(linearLayout, iArr);
            return iArr;
        }
        return new int[2];
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible
    public InterfaceC1718330uhw getLightMsgDelegate() {
        return getListLogicApi().getLightMessageDelegate();
    }

    public final MsgEditServiceLogic getMsgEditServiceLogic() {
        return (MsgEditServiceLogic) this.msgEditServiceLogic$delegate.getValue(this, $$delegatedProperties[8]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC1719440ujj
    public Message getReferMessage() {
        return ((InputLogic) getLogic()).getReferMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC1719440ujj
    public MsgRefInfoWrapper getReferenceInfo() {
        return ((InputLogic) getLogic()).getReferenceInfo();
    }

    public final SendMsgNlTipsApi getSendMsgNlTipsApi() {
        return (SendMsgNlTipsApi) this.sendMsgNlTipsApi$delegate.getValue(this, $$delegatedProperties[13]);
    }

    public final AbsEnterChatRequestServiceLogic getSingleEnterChatRequestServiceLogic() {
        return (AbsEnterChatRequestServiceLogic) this.singleEnterChatRequestServiceLogic$delegate.getValue(this, $$delegatedProperties[11]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public boolean hasRefMsg() {
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent == null || !subDraftTitleComponent.LJJI()) {
            return false;
        }
        return true;
    }

    public final void hideAIChatTips() {
        ExViewStub exViewStub = this.aiChatInputTips;
        if (exViewStub != null) {
            exViewStub.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public boolean isSendClear() {
        return ((InputLogic) getLogic()).isSendClear();
    }

    public final void refreshEnable() {
        SearchableEditText searchableEditText;
        if (!this.mInputPanelParams.LJ && (searchableEditText = this.editText) != null) {
            searchableEditText.setVisibility(8);
        }
    }

    public void showAIChatTips() {
        ExViewStub exViewStub = this.aiChatInputTips;
        if (exViewStub != null) {
            exViewStub.setVisibility(0);
        }
    }

    private final void observerPanel() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H(this) { // from class: X.0uhA
            public final /* synthetic */ InputUI<inputLogic> a;

            {
                this.a = this;
            }

            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) throws Resources.NotFoundException {
                Editable text;
                boolean z;
                MessageEditManager messageEditManagerLJIILLIIL;
                C568890MCu value;
                boolean z2;
                C568890MCu value2;
                InterfaceC1718360uhz mPanelHeightChangeListener;
                ((InputLogic) this.a.getLogic()).onPanelChange(i);
                boolean z3 = true;
                if (i != -2) {
                    if (i != -1) {
                        if (i != 1 && i != 2) {
                            this.a.setActivated(false, true);
                        } else {
                            InputUI.setActivated$default(this.a, true, false, 2, null);
                        }
                    } else {
                        this.a.setActivated(false, true);
                    }
                } else {
                    CommonActionBar mInputActionBar = this.a.getMInputActionBar();
                    if (mInputActionBar != null) {
                        SearchableEditText searchableEditTextM869getEditText = this.a.m869getEditText();
                        if (searchableEditTextM869getEditText != null) {
                            text = searchableEditTextM869getEditText.getText();
                        } else {
                            text = null;
                        }
                        MsgEditServiceLogic msgEditServiceLogic = this.a.getMsgEditServiceLogic();
                        if (msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null && messageEditManagerLJIILLIIL.LJ() != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mInputActionBar.LIZIZ(text, i, true, z, this.a.hasRefMsg(), this.a.mActivity);
                    }
                    InputUI.setActivated$default(this.a, true, false, 2, null);
                }
                AudioRecordIconNew audioRecordIconNew = this.a.audioRecordIconNew;
                if (audioRecordIconNew != null && (mPanelHeightChangeListener = audioRecordIconNew.getMPanelHeightChangeListener()) != null) {
                    mPanelHeightChangeListener.LIZ(this.a.getPanelApi().getPanelHeight(this.a.getPanelApi().getPanelType()));
                }
                if (C1722330uoO.LIZJ(Boolean.valueOf(this.a.getMSessionInfo().getFromHalfScreen()), Boolean.FALSE, this.a.getMSessionInfo().getConversationId())) {
                    if (i == -1) {
                        LinearLayout inputLayout = this.a.getInputLayout();
                        if (inputLayout != null) {
                            final InputUI<inputLogic> inputUI = this.a;
                            TimonTransmit.android_view_View_postDelayed(inputLayout, new Runnable() { // from class: X.0uhG
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    LinearLayout inputLayout2 = inputUI.getInputLayout();
                                    if (inputLayout2 != null) {
                                        inputLayout2.setBackground(C1722330uoO.LIZLLL());
                                    }
                                }
                            }, 200L);
                        }
                    } else {
                        LinearLayout inputLayout2 = this.a.getInputLayout();
                        if (inputLayout2 != null) {
                            inputLayout2.setBackgroundColor(0);
                        }
                    }
                    LinearLayout editLayout = this.a.getEditLayout();
                    if (editLayout != null) {
                        editLayout.setBackgroundColor(0);
                    }
                    View mInputBgLayout = this.a.getMInputBgLayout();
                    if (mInputBgLayout != null) {
                        C1716940ufh c1716940ufh = InputUI.Companion;
                        MutableLiveData<C568890MCu> mutableLiveData = this.a.refPanelLiveData;
                        if (mutableLiveData != null && (value2 = mutableLiveData.getValue()) != null && value2.LIZ) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c1716940ufh.getClass();
                        mInputBgLayout.setBackgroundResource(C1716940ufh.LIZ(z2));
                    }
                    InputUI<inputLogic> inputUI2 = this.a;
                    View mInputBgLayout2 = inputUI2.getMInputBgLayout();
                    C1716940ufh c1716940ufh2 = InputUI.Companion;
                    Context context = (Context) this.a.getInjectionAware().get(Context.class, null);
                    MutableLiveData<C568890MCu> mutableLiveData2 = this.a.refPanelLiveData;
                    if (mutableLiveData2 == null || (value = mutableLiveData2.getValue()) == null || !value.LIZ) {
                        z3 = false;
                    }
                    c1716940ufh2.getClass();
                    inputUI2.adJustInputBGRadius(mInputBgLayout2, C1716940ufh.LIZIZ(context, z3));
                    View mIsolateCameraView = this.a.getMIsolateCameraView();
                    if (mIsolateCameraView != null) {
                        mIsolateCameraView.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji_chat_bg_full);
                    }
                    View mIsolateMultiView = this.a.getMIsolateMultiView();
                    if (mIsolateMultiView != null) {
                        mIsolateMultiView.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji_chat_bg_full);
                    }
                    View mIsolateGifSearchView = this.a.getMIsolateGifSearchView();
                    if (mIsolateGifSearchView != null) {
                        mIsolateGifSearchView.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji_chat_bg_full);
                    }
                }
                InputUI<inputLogic> inputUI3 = this.a;
                boolean z4 = inputUI3.menuShow;
                if (z4) {
                    inputUI3.onMenuShowChangeBg(Boolean.valueOf(z4));
                    this.a.resetEnterpriseEditLayoutVisible();
                }
            }
        });
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H(this) { // from class: X.0ugo
            public final /* synthetic */ InputUI<inputLogic> a;

            {
                this.a = this;
            }

            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                if (this.a.isEnterpriseChat() && i == 2) {
                    this.a.getClass();
                }
                if (ConversationExtKt.LLJJJ(this.a.getMSessionInfo())) {
                    IInputView.LIZ.getClass();
                    if (ArraysKt___ArraysKt.contains(C1716880ufb.LIZIZ, Integer.valueOf(i))) {
                        this.a.hideAIChatTips();
                    } else {
                        this.a.showAIChatTips();
                    }
                }
            }
        });
    }

    private final void setupAutoFocus() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: X.0ugn
            public final /* synthetic */ InputUI<inputLogic> a;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver = this.a.getMyView().getViewTreeObserver();
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                }
                Handler handler = this.a.getHandler();
                final InputUI<inputLogic> inputUI = this.a;
                handler.postDelayed(new Runnable() { // from class: X.0ugm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (inputUI.getMSessionInfo().getAutoFocus() && inputUI.getMInputPanelParams().LJ) {
                            SearchableEditText searchableEditTextM869getEditText = inputUI.m869getEditText();
                            if (searchableEditTextM869getEditText != null) {
                                searchableEditTextM869getEditText.requestFocus();
                            }
                            KeyboardUtils.openKeyboardImplicit(inputUI.m869getEditText());
                        }
                    }
                }, 500L);
            }

            {
                this.a = this;
            }
        };
        ViewTreeObserver viewTreeObserver = getMyView().getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
        }
    }

    public final boolean enterChatShowMenu() {
        int inputStyleFromEnterChat = getInputStyleFromEnterChat();
        if (inputStyleFromEnterChat != InputMenuStyle.SHOW_MENU_CAN_SWITCH_INPUT.getStyle() && inputStyleFromEnterChat != InputMenuStyle.SHOW_MENU_NOT_SWITCH_INPUT.getStyle()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public int getEditTextLength() {
        Editable text;
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null && (text = searchableEditText.getText()) != null) {
            return text.length();
        }
        return 0;
    }

    public final InterfaceC1718760uid getInputMenuView() {
        SingleSessionInfo singleSessionInfo;
        SessionInfo sessionInfo = this.mSessionInfo;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null) {
            singleSessionInfo.getFromUser();
        }
        return new InterfaceC1718760uid() { // from class: X.0uhC
            @Override // X.InterfaceC1718760uid
            public final LinearLayout LIZ() {
                LinearLayout linearLayout;
                AbstractC1717930uhI inputViewStyleHolder = this.LIZ.getInputViewStyleHolder();
                if (inputViewStyleHolder != null) {
                    linearLayout = inputViewStyleHolder.h;
                } else {
                    linearLayout = null;
                }
                Intrinsics.checkNotNull(linearLayout);
                return linearLayout;
            }

            @Override // X.InterfaceC1718760uid
            public final void LIZLLL() {
                this.LIZ.getPanelApi().resetPanel(0, "customizeInputMenu", true, false);
            }

            @Override // X.InterfaceC1718760uid
            public final LinearLayout LJ() {
                LinearLayout linearLayout;
                AbstractC1717930uhI inputViewStyleHolder = this.LIZ.getInputViewStyleHolder();
                if (inputViewStyleHolder != null) {
                    linearLayout = inputViewStyleHolder.i;
                } else {
                    linearLayout = null;
                }
                Intrinsics.checkNotNull(linearLayout);
                return linearLayout;
            }

            @Override // X.InterfaceC1718760uid
            public final ViewGroup LIZIZ() {
                ViewGroup viewGroupLJI;
                AbstractC1717930uhI inputViewStyleHolder = this.LIZ.getInputViewStyleHolder();
                if (inputViewStyleHolder != null) {
                    viewGroupLJI = inputViewStyleHolder.LJI();
                } else {
                    viewGroupLJI = null;
                }
                Intrinsics.checkNotNull(viewGroupLJI);
                return viewGroupLJI;
            }

            @Override // X.InterfaceC1718760uid
            public final boolean LIZJ() {
                if (this.LIZ.getPanelApi().getPanelType() != -1) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1718760uid
            public final boolean LJFF() {
                this.LIZ.getMSessionInfo().getSingleChatFromUser();
                if (this.LIZ.getInputStyleFromEnterChat() == InputMenuStyle.SHOW_MENU_NOT_SWITCH_INPUT.getStyle()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1718760uid
            public final void LJI(Boolean bool) {
                boolean zBooleanValue;
                InputUI<inputLogic> inputUI = this.LIZ;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                inputUI.menuShow = zBooleanValue;
                this.LIZ.getEnterPriseMenuShowStatus().postValue(Boolean.valueOf(this.LIZ.menuShow));
                this.LIZ.onMenuShowChangeBg(bool);
                this.LIZ.resetEnterpriseEditLayoutVisible();
                this.LIZ.getImPrivateChatMenuShowStatus().postValue(Boolean.valueOf(this.LIZ.menuShow));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible
    public int getInputType() {
        Integer value = this.curInput.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 4;
    }

    public final boolean isEnterpriseChat() {
        if (this.mSessionInfo.isGroupChat()) {
            return false;
        }
        return this.mSessionInfo.isEnterpriseChat();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        checkMenuStatus();
        PictureSwitchManager.j = null;
        EventBusWrapper.unregister(this);
        getInputChannelClickStatus().removeObserver(this.inputChanelObserver);
        InputMobMonitor.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        InterfaceC1716930ufg interfaceC1716930ufg;
        InputExchangeImageBar inputExchangeImageBar;
        super.onResume();
        CommonActionBar commonActionBar = this.mInputActionBar;
        if (commonActionBar != null && (inputExchangeImageBar = commonActionBar.LJIIJJI) != null) {
            inputExchangeImageBar.LJ();
        }
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null && (interfaceC1716930ufg = subDraftTitleComponent.p) != null) {
            interfaceC1716930ufg.updateByCurMsg();
        }
    }

    public void setChatInputTipsText() {
        TextView textView;
        ExViewStub exViewStub = this.aiChatInputTips;
        View realView = null;
        if (exViewStub != null) {
            realView = exViewStub.getRealView();
        }
        if ((realView instanceof TextView) && (textView = (TextView) realView) != null) {
            textView.setText(IMAbAIChatFoundationSetting.LIZJ().LJIIJJI());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void setSendMsgWithNlMode() {
        AbstractC1717930uhI abstractC1717930uhI = this.inputViewStyleHolder;
        if (abstractC1717930uhI != null) {
            SearchableEditText searchableEditText = abstractC1717930uhI.j;
            if (searchableEditText != null) {
                searchableEditText.setImeOptions(4);
            }
            SearchableEditText searchableEditText2 = abstractC1717930uhI.j;
            if (searchableEditText2 != null) {
                searchableEditText2.setRawInputType(1);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void tryClearRefMsg() {
        InterfaceC1716930ufg interfaceC1716930ufg;
        Message refMsg;
        if (getEditTextLength() == 0) {
            SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
            if (subDraftTitleComponent != null && (interfaceC1716930ufg = subDraftTitleComponent.p) != null && (refMsg = interfaceC1716930ufg.getRefMsg()) != null) {
                C1731680v3T.LIZ(refMsg);
            }
            SubDraftTitleComponent subDraftTitleComponent2 = this.subDraftTitleComponent;
            if (subDraftTitleComponent2 != null) {
                subDraftTitleComponent2.clear();
            }
        }
    }

    private final boolean canRequestMenuData() {
        IMUser singleChatFromUser = this.mSessionInfo.getSingleChatFromUser();
        if (singleChatFromUser == null) {
            return false;
        }
        IMUser.Companion companion = IMUser.Companion;
        String uid = singleChatFromUser.getUid();
        companion.getClass();
        if (IMUser.Companion.LIZJ(uid)) {
            return false;
        }
        if (singleChatFromUser.getFollowStatus() == 2 && !ServiceChatManager.LIZLLL(singleChatFromUser)) {
            return false;
        }
        return true;
    }

    private final void checkLastShowMenu() {
        LinearLayout linearLayout;
        if (PlatformConfManager.LIZIZ(ConfType.MENU_NEW.getType(), this.mSessionInfo.getConversationId())) {
            AbstractC1717930uhI abstractC1717930uhI = this.inputViewStyleHolder;
            if (abstractC1717930uhI != null && (linearLayout = abstractC1717930uhI.i) != null) {
                linearLayout.setVisibility(4);
            }
            getActionBarNeedAnimation().postValue(Boolean.FALSE);
            MutableLiveData<Boolean> imPrivateChatMenuShowStatus = getImPrivateChatMenuShowStatus();
            Boolean bool = Boolean.TRUE;
            imPrivateChatMenuShowStatus.postValue(bool);
            onMenuShowChangeBg(bool);
        }
    }

    private final void observeAwemeStatusChange() {
        LiveData<Message> liveDataAwemeStatusPreloadLiveData;
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ && (liveDataAwemeStatusPreloadLiveData = getListLogicApi().awemeStatusPreloadLiveData()) != null) {
            liveDataAwemeStatusPreloadLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286308qo(new ALambdaS918S0100000_34((InputUI) this, 308)));
        }
    }

    private final void observeChatChangeBgAndRef() {
        LiveData<C558270LoE> chatBgChange;
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286308qo(new ALambdaS918S0100000_34((InputUI) this, 309)));
        }
    }

    private final void observeOtherInfoResponse() {
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        ChatBusinessServiceLogic businessInfoServiceLogic = getBusinessInfoServiceLogic();
        if (businessInfoServiceLogic != null && (mutableLiveData = businessInfoServiceLogic.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286308qo(new ALambdaS918S0100000_34((InputUI) this, 310)));
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 37));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC1719440ujj
    public void clear() {
        Editable text;
        SearchableEditText searchableEditText;
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null && (text = searchableEditText2.getText()) != null && text.length() != 0 && (searchableEditText = this.editText) != null) {
            searchableEditText.LJIILL("", "clear");
        }
        DraftApi draftManager = ((InputLogic) getLogic()).getDraftManager();
        if (draftManager != null) {
            draftManager.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void clearText() {
        Editable text;
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null && (text = searchableEditText.getText()) != null && text.length() != 0) {
            ((InputLogic) getLogic()).clearText();
        }
        DraftApi draftManager = ((InputLogic) getLogic()).getDraftManager();
        if (draftManager != null) {
            draftManager.clearText();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC1719440ujj
    public boolean draftContentIsEmpty() {
        Editable text;
        boolean z;
        SubDraftTitleComponent subDraftTitleComponent;
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            text = searchableEditText.getText();
        } else {
            text = null;
        }
        boolean zIsEmpty = TextUtils.isEmpty(text);
        SubDraftTitleComponent subDraftTitleComponent2 = this.subDraftTitleComponent;
        if (subDraftTitleComponent2 != null && !subDraftTitleComponent2.LJJI() && (subDraftTitleComponent = this.subDraftTitleComponent) != null && !subDraftTitleComponent.LJJIFFI() && this.subDraftTitleComponent != null) {
            z = true;
        } else {
            z = false;
        }
        if (zIsEmpty && z) {
            return true;
        }
        return false;
    }

    public String getInitialHint() {
        if (IMExperienceOpt.LIZ(10)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 8198);
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11426d));
            return StringBuilderCache.release(sb);
        }
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11426d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final int getInputStyleFromEnterChat() {
        String localKV;
        Map<Integer, EnterChatResponse> mapLJIILLIIL;
        EnterChatResponse enterChatResponse;
        AbsEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic = getSingleEnterChatRequestServiceLogic();
        if (singleEnterChatRequestServiceLogic != null && (mapLJIILLIIL = singleEnterChatRequestServiceLogic.LJIILLIIL()) != null && (enterChatResponse = mapLJIILLIIL.get(1)) != null) {
            C1718600uiN c1718600uiNLJJLJ = enterChatResponse.LJJLJ();
            if (c1718600uiNLJJLJ != null) {
                return c1718600uiNLJJLJ.LIZ();
            }
            return 0;
        }
        Conversation conversation = this.conversation;
        if (conversation != null && (localKV = conversation.getLocalKV("menu_input_style")) != null) {
            return Integer.parseInt(localKV);
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void refreshIfNeed() {
        RemoteImageView icon;
        Integer value = this.curInput.getValue();
        if (value != null && value.intValue() == 5 && C1712650uYm.LIZ(this.mInputPanelParams)) {
            AudioRecordIconNew audioRecordIconNew = this.audioRecordIconNew;
            if (audioRecordIconNew != null && (icon = audioRecordIconNew.getIcon()) != null) {
                icon.setSelected(false);
            }
            switchInput(4, false, false);
        }
    }

    public final void refreshInputActions() {
        boolean z;
        MessageEditManager messageEditManagerLJIILLIIL;
        CommonActionBar commonActionBar = this.mInputActionBar;
        if (commonActionBar != null) {
            SearchableEditText searchableEditText = this.editText;
            Editable text = null;
            if (searchableEditText != null) {
                text = searchableEditText.getText();
            }
            int panelType = getPanelApi().getPanelType();
            MsgEditServiceLogic msgEditServiceLogic = getMsgEditServiceLogic();
            if (msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null && messageEditManagerLJIILLIIL.LJ() != null) {
                z = true;
            } else {
                z = false;
            }
            commonActionBar.LIZIZ(text, panelType, true, z, hasRefMsg(), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void setEmojiPanelSelected() {
        List<InputChannelItemView> list;
        InputChannelItemView next;
        AbstractC1718440ui7 channel;
        CommonActionBar commonActionBar;
        CommonActionBar commonActionBar2 = this.mInputActionBar;
        if (commonActionBar2 != null && (list = commonActionBar2.LIZLLL) != null) {
            Iterator<InputChannelItemView> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.getChannel() instanceof C1718460ui9) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InputChannelItemView inputChannelItemView = next;
            if (inputChannelItemView != null && (channel = inputChannelItemView.getChannel()) != null && (commonActionBar = this.mInputActionBar) != null) {
                commonActionBar.LJIIIIZZ(channel);
            }
        }
    }

    private final void checkAutoOpenKeyboard() {
        Integer threadOutDisplayMsgCount;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId());
        if (conversationLJII != null && conversationLJII.isThreadChat()) {
            if (!conversationLJII.isTemp()) {
                SessionInfo sessionInfo = this.mSessionInfo;
                if (!(sessionInfo instanceof ThreadSessionInfo) || (threadOutDisplayMsgCount = ((ThreadSessionInfo) sessionInfo).getThreadInfo().getThreadOutDisplayMsgCount()) == null || threadOutDisplayMsgCount.intValue() != 0) {
                    return;
                }
            }
            Boolean autoOpenKeyBoard = ImThreadConfigsSetting.LIZIZ().getAutoOpenKeyBoard();
            if (autoOpenKeyBoard != null && autoOpenKeyBoard.booleanValue()) {
                IMLog2.LJIIJ(IMModuleTag.InputDrawer, "autoOpenKeyboard", null);
                switchInput(4, true, false);
            }
        }
    }

    private final void checkMenuStatus() {
        boolean z;
        LinearLayout linearLayout;
        boolean z2 = true;
        if (this.inputMenuManagerNew != null) {
            IMKevaConfig.Companion.getClass();
            IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
            String conversationId = this.mSessionInfo.getConversationId();
            AbstractC1717930uhI abstractC1717930uhI = this.inputViewStyleHolder;
            if (abstractC1717930uhI != null && (linearLayout = abstractC1717930uhI.i) != null && linearLayout.getVisibility() == 8) {
                z = true;
            } else {
                z = false;
            }
            iMKevaConfigLIZ.setConvLastShowMenu(conversationId, z);
            C1750190vXK.LIZ().recordConvMenuStatus(this.mSessionInfo.getConversationId());
        }
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ2 = C1750190vXK.LIZ();
        String conversationId2 = this.mSessionInfo.getConversationId();
        if (this.inputMenuManagerNew == null) {
            z2 = false;
        }
        iMKevaConfigLIZ2.setHasPrivateChatMenu(conversationId2, z2);
    }

    private final void initView() {
        C1718290uhs c1718290uhs;
        AbstractC1717930uhI abstractC1717930uhI = this.inputViewStyleHolder;
        if (abstractC1717930uhI != null) {
            initViewRefs(abstractC1717930uhI);
        }
        initViewListeners();
        AbstractC1717930uhI abstractC1717930uhI2 = this.inputViewStyleHolder;
        if (abstractC1717930uhI2 != null) {
            initAudio(abstractC1717930uhI2);
        }
        if (ConversationExtKt.LLJJJ(this.mSessionInfo)) {
            try {
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._1nb_res_0x7f0ab3da);
                if (viewStub == null) {
                    c1718290uhs = null;
                } else {
                    c1718290uhs = new C1718290uhs(viewStub, R.layout.__res_0x7f0d1a71);
                }
                this.aiChatInputTips = c1718290uhs;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.inp.old3.inp6", "inv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        getInputChannelClickStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.inputChanelObserver);
    }

    private final void initViewListeners() {
        obtainOnTouchListener();
        obtainClickListener();
        obtainChannelClickListener();
        obtainTextWatcher();
        obtainOnKeyHandle();
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.removeTextChangedListener(this.mTextWatcher);
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null) {
            searchableEditText2.addTextChangedListener(this.mTextWatcher);
        }
        SearchableEditText searchableEditText3 = this.editText;
        if (searchableEditText3 != null) {
            searchableEditText3.setFilters(new InputFilter[]{new ToastLengthFilter(Constants.LIZIZ)});
        }
        SearchableEditText searchableEditText4 = this.editText;
        if (searchableEditText4 != null) {
            searchableEditText4.setOnKeyListener(this.mOnKeyListener);
        }
        SearchableEditText searchableEditText5 = this.editText;
        if (searchableEditText5 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(searchableEditText5, this.mOnTouchListener);
        }
        SearchableEditText searchableEditText6 = this.editText;
        if (searchableEditText6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchableEditText6, this.mOnClickListener);
        }
        CommonActionBar commonActionBar = this.mInputActionBar;
        if (commonActionBar != null) {
            commonActionBar.LJI = this.mChannelClickListener;
        }
    }

    public final void handleLiteMsgChannel() {
        String strLIZIZ;
        C1837460xo5.LIZ(C1740710vI2.LIZJ());
        if (IMResourceManager.LJIIIIZZ()) {
            if (IMResourceManager.LJFF() != null) {
                EmojiConfig emojiConfigLJFF = IMResourceManager.LJFF();
                Intrinsics.checkNotNull(emojiConfigLJFF);
                strLIZIZ = emojiConfigLJFF.LIZIZ();
            } else {
                strLIZIZ = "";
            }
            new C1854550yFe();
            C1854550yFe.LJFF(this.mSessionInfo.getConversationId(), strLIZIZ);
        } else {
            new C1854550yFe();
            C1854550yFe.LJFF(this.mSessionInfo.getConversationId(), "heart_old");
        }
        if (getListLogicApi().getLightMessageDelegate().LIZ()) {
            C1718230uhm.LIZ(new InputPanelParams(this.mSessionInfo), null);
        } else {
            getListLogicApi().getLightMessageDelegate().showLightAnimation();
        }
    }

    public void initInputViewStyleHolder() {
        AbstractC1717930uhI abstractC1717930uhI;
        if (this.mSessionInfo.isConsultChat()) {
            final Context context = (Context) getInjectionAware().get(Context.class, null);
            final InputPanelParams inputPanelParams = this.mInputPanelParams;
            final Fragment fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
            abstractC1717930uhI = new AbstractC1717930uhI(context, inputPanelParams, fragment) { // from class: X.0uhK
                @Override // X.InterfaceC1718280uhr
                public final InputChannelItemView LJ() {
                    return null;
                }

                @Override // X.InterfaceC1718280uhr
                public final int getLayoutId() {
                    return R.layout.__res_0x7f0d1ac4;
                }

                @Override // X.AbstractC1717930uhI, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.InterfaceC1718280uhr
                public final ViewGroup LJI() {
                    return this.h;
                }

                @Override // X.AbstractC1717930uhI
                public final void onViewCreated(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    super.onViewCreated(view);
                    C1718460ui9 c1718460ui9 = new C1718460ui9(this.g);
                    c1718460ui9.LJII = true;
                    c1718460ui9.LJI = true;
                    LJIJ(c1718460ui9, R.id.lw8);
                    C1718240uhn c1718240uhn = new C1718240uhn(this.g);
                    c1718240uhn.LJFF = true;
                    c1718240uhn.LJI = true;
                    c1718240uhn.LJII = true;
                    LJIJ(c1718240uhn, R.id.lw__res_0x7f0a5076);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    NextLiveData<C1712990uZK> nextLiveDataYk1;
                    super(inputPanelParams);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    IMConsultViewModel iMConsultViewModelLIZJ = C1713430ua2.LIZJ(fragment);
                    if (iMConsultViewModelLIZJ != null && (nextLiveDataYk1 = iMConsultViewModelLIZJ.Yk1()) != null) {
                        nextLiveDataYk1.observe(fragment, new AObjectS88S0200000_34(inputPanelParams, this, 4), true);
                    }
                }
            };
        } else {
            final Context context2 = (Context) getInjectionAware().get(Context.class, null);
            final InputPanelParams inputPanelParams2 = this.mInputPanelParams;
            final ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34((InputUI) this, 286);
            abstractC1717930uhI = new AbstractC1717930uhI(context2, inputPanelParams2, aLambdaS865S0100000_34) { // from class: X.0uhL
                public final Function0<Unit> n;

                @Override // X.AbstractC1717930uhI, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.InterfaceC1718280uhr
                public final ViewGroup LJI() {
                    return this.h;
                }

                @Override // X.InterfaceC1718280uhr
                public final int getLayoutId() {
                    return ShareMergeMsgPart3.LIZ();
                }

                @Override // X.InterfaceC1718280uhr
                public final InputChannelItemView LJ() {
                    View view = this.l;
                    if (view != null) {
                        return (InputChannelItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lw6);
                    }
                    return null;
                }

                @Override // X.AbstractC1717930uhI
                public final InputChannelItemView LJJIFFI() {
                    View view = this.l;
                    if (view != null) {
                        return (InputChannelItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lw_);
                    }
                    return null;
                }

                @Override // X.AbstractC1717930uhI
                public final FeaturePanelChannelItemView LJJII() {
                    View view = this.l;
                    if (view != null) {
                        return (FeaturePanelChannelItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lw9);
                    }
                    return null;
                }

                @Override // X.AbstractC1717930uhI
                public final ViewStub LJJ() {
                    boolean z = C568870MCs.LIZ;
                    if (C568870MCs.LIZ) {
                        View view = this.f3704m;
                        if (view == null) {
                            return null;
                        }
                        return (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4rf_res_0x7f0ac767);
                    }
                    View view2 = this.l;
                    if (view2 == null) {
                        return null;
                    }
                    return (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4sf_res_0x7f0ac790);
                }

                @Override // X.AbstractC1717930uhI
                public final void onViewCreated(View view) {
                    View view2;
                    ViewStub viewStub;
                    Intrinsics.checkNotNullParameter(view, "view");
                    super.onViewCreated(view);
                    C1719250ujQ c1719250ujQ = new C1719250ujQ(this.g);
                    c1719250ujQ.LJFF = true;
                    c1719250ujQ.LJI = true;
                    c1719250ujQ.LJII = false;
                    LJIJ(c1719250ujQ, R.id.lw5);
                    C1718460ui9 c1718460ui9 = new C1718460ui9(this.g);
                    c1718460ui9.LJII = true;
                    c1718460ui9.LJI = true;
                    LJIJ(c1718460ui9, R.id.lw8);
                    C1718240uhn c1718240uhn = new C1718240uhn(this.g);
                    c1718240uhn.LJFF = true;
                    c1718240uhn.LJI = true;
                    c1718240uhn.LJII = true;
                    LJIJ(c1718240uhn, R.id.lw__res_0x7f0a5076);
                    C1718450ui8 c1718450ui8 = new C1718450ui8(this.g);
                    c1718450ui8.LJII = true;
                    c1718450ui8.LJI = true;
                    LJIJI(c1718450ui8, R.id.lw_);
                    Lazy lazy = ABFeaturePanelExp.LIZ;
                    if (ABFeaturePanelExp.LIZIZ(this.g.LIZ)) {
                        C1718250uho c1718250uho = new C1718250uho(this.g);
                        c1718250uho.LJII = true;
                        c1718250uho.LJI = true;
                        c1718250uho.LJFF = true;
                        LJIJI(c1718250uho, R.id.lw9);
                    } else {
                        C1718800uih c1718800uihLJIIJJI = PlatformAbility.LIZIZ.getCamera().LJIIJJI(this.g, new ALambdaS906S0100000_22(view, 574));
                        if (c1718800uihLJIIJJI != null) {
                            LJIJI(c1718800uihLJIIJJI, R.id.lw6);
                        }
                    }
                    this.g.getClass();
                    AudioRecordBarNew audioRecordBarNewLJIJJ = LJIJJ();
                    if (audioRecordBarNewLJIJJ != null) {
                        audioRecordBarNewLJIJJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextPrimary));
                    }
                    CommonActionBar commonActionBar = this.k;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    if (commonActionBar != null && (view2 = this.l) != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lxm)) != null && commonActionBar.LJI()) {
                        commonActionBar.LJIIJJI = new InputExchangeImageBar(viewStub, commonActionBar.LIZ, new C1718010uhQ(commonActionBar), commonActionBar.LIZIZ);
                    }
                    CommonActionBar commonActionBar2 = this.k;
                    if (commonActionBar2 != null) {
                        commonActionBar2.LJIILLIIL = LJJIII();
                    }
                    CommonActionBar commonActionBar3 = this.k;
                    if (commonActionBar3 != null) {
                        View view3 = this.l;
                        if (view3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.y_3_res_0x7f0aa4f0);
                        }
                        commonActionBar3.LJIIZILJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(inputPanelParams2);
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(inputPanelParams2, "inputPanelParams");
                    this.n = aLambdaS865S0100000_34;
                }
            };
        }
        this.inputViewStyleHolder = abstractC1717930uhI;
        abstractC1717930uhI.f3704m = this.inputLayout;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onBootFinished() {
        super.onBootFinished();
        observerPanel();
        observeChatChangeBgAndRef();
        observeOtherInfoResponse();
        AbstractC1717930uhI abstractC1717930uhI = this.inputViewStyleHolder;
        if (abstractC1717930uhI != null && IMSendMsgWithNlExp.LIZIZ()) {
            SearchableEditText searchableEditText = abstractC1717930uhI.j;
            if (searchableEditText != null) {
                searchableEditText.setImeOptions(4);
            }
            SearchableEditText searchableEditText2 = abstractC1717930uhI.j;
            if (searchableEditText2 != null) {
                searchableEditText2.setRawInputType(1);
            }
        }
        if (this.mSessionInfo.isInPadMode()) {
            ChatPadServiceLogic chatPadServiceLogic = getChatPadServiceLogic();
            if (chatPadServiceLogic != null) {
                chatPadServiceLogic.LJIJ(new ALambdaS918S0100000_34((InputUI) this, 311));
            }
            ChatPadServiceLogic chatPadServiceLogic2 = getChatPadServiceLogic();
            if (chatPadServiceLogic2 != null) {
                chatPadServiceLogic2.LJIIZILJ(new ALambdaS865S0100000_34((InputUI) this, 287));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        C1718690uiW c1718690uiW = new C1718690uiW(this.mSessionInfo);
        c1718690uiW.LJ = ImPerfMonitor.LJJ(this.mSessionInfo.getConversationId());
        c1718690uiW.LIZJ = System.currentTimeMillis();
        this.inputMonitor = c1718690uiW;
        this.onCreateTs = System.currentTimeMillis();
        IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("old onCreate:");
        sb.append(this.onCreateTs);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        super.onCreate();
        C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "input_view_reference", this);
        if (!AbIMPreloadWithRedDot.LIZ()) {
            C1719980ukb.LJI(this.mInputPanelParams);
        }
        bindSubUI();
        EventBusWrapper.register(this);
    }

    public final void resetEnterpriseEditLayoutVisible() {
        LinearLayout linearLayout;
        AbstractC1717930uhI abstractC1717930uhI;
        LinearLayout linearLayout2;
        if (this.menuShow) {
            String conversationId = this.mSessionInfo.getConversationId();
            int type = ConfType.MENU.getType();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Boolean bool = Boolean.TRUE;
            ConcurrentHashMap<String, Boolean> concurrentHashMap = PlatformConfManager.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(conversationId);
            sb.append('_');
            sb.append(type);
            concurrentHashMap.put(StringBuilderCache.release(sb), bool);
            return;
        }
        AbstractC1717930uhI abstractC1717930uhI2 = this.inputViewStyleHolder;
        if (abstractC1717930uhI2 == null || (linearLayout = abstractC1717930uhI2.i) == null || linearLayout.getVisibility() != 4) {
            return;
        }
        if (!PlatformConfManager.LIZIZ(ConfType.MENU_NEW.getType(), this.mSessionInfo.getConversationId()) || (abstractC1717930uhI = this.inputViewStyleHolder) == null || (linearLayout2 = abstractC1717930uhI.i) == null) {
            return;
        }
        linearLayout2.setVisibility(0);
    }

    private final void checkValues() {
        if (this.hintColorActivated == 0) {
            Context context = (Context) getInjectionAware().get(Context.class, null);
            this.hintColorActivated = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060698);
            this.hintColorUnactivated = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060699);
            this.textColorActivated = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060697);
            this.textColorUnactivated = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06069a);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the hintColorActivated ");
            sb.append(this.hintColorActivated);
            sb.append(" hintColorUnactivated ");
            sb.append(this.hintColorUnactivated);
            sb.append(" textColorActivated ");
            sb.append(this.textColorActivated);
            sb.append(" textColorUnactivated ");
            sb.append(this.textColorUnactivated);
            IMLog.i(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the context is ");
            sb2.append(context);
            sb2.append(" is ChatRoomActivity ");
            sb2.append(context instanceof ChatRoomActivity);
            sb2.append(' ');
            IMLog.i(StringBuilderCache.release(sb2));
        }
    }

    private final void modifyBackgroundColorForInputView() {
        AudioRecordIconNew audioRecordIconNewLJIJJLI;
        RemoteImageView mIcon;
        AudioRecordIconNew audioRecordIconNewLJIJJLI2;
        RemoteImageView mIcon2;
        if (C1720520ulT.LIZIZ) {
            AbstractC1717930uhI abstractC1717930uhI = this.inputViewStyleHolder;
            if (abstractC1717930uhI != null && (audioRecordIconNewLJIJJLI2 = abstractC1717930uhI.LJIJJLI()) != null && (mIcon2 = audioRecordIconNewLJIJJLI2.getMIcon()) != null) {
                mIcon2.setBackgroundResource(0);
            }
            if (ABIMExperienceOptPart1.LJIILJJIL()) {
                View view = this.mInputBgLayout;
                if (view != null) {
                    view.setBackground(ABIMExperienceOptPart1.LJI((Context) getInjectionAware().get(Context.class, null)));
                }
                adJustInputBGRadius(this.mInputBgLayout, ABIMExperienceOptPart1.LJII());
            } else {
                View view2 = this.mInputBgLayout;
                if (view2 != null) {
                    view2.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji_younger);
                }
                adJustInputBGRadius(this.mInputBgLayout, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f0600fc));
            }
            View view3 = this.mIsolateMultiView;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji_younger);
            }
            View view4 = this.mIsolateCameraView;
            if (view4 != null) {
                view4.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji_younger);
            }
            View view5 = this.mIsolateGifSearchView;
            if (view5 != null) {
                view5.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji_younger);
                return;
            }
            return;
        }
        AbstractC1717930uhI abstractC1717930uhI2 = this.inputViewStyleHolder;
        if (abstractC1717930uhI2 != null && (audioRecordIconNewLJIJJLI = abstractC1717930uhI2.LJIJJLI()) != null && (mIcon = audioRecordIconNewLJIJJLI.getMIcon()) != null) {
            mIcon.setBackgroundResource(0);
        }
        View view6 = this.mInputBgLayout;
        if (view6 != null) {
            view6.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji);
        }
        adJustInputBGRadius(this.mInputBgLayout, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f0600fc));
        View view7 = this.mIsolateMultiView;
        if (view7 != null) {
            view7.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji);
        }
        View view8 = this.mIsolateCameraView;
        if (view8 != null) {
            view8.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji);
        }
        View view9 = this.mIsolateGifSearchView;
        if (view9 == null) {
            return;
        }
        view9.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void resetInput() {
        CommonActionBar commonActionBar;
        ImageView imageView;
        Integer value = this.curInput.getValue();
        if ((value == null || value.intValue() != 5) && (commonActionBar = this.mInputActionBar) != null) {
            if (commonActionBar.LJIIIZ != 5) {
                commonActionBar.LJFF = null;
                commonActionBar.LJIIIIZZ(null);
            }
            InputExchangeImageBar inputExchangeImageBar = commonActionBar.LJIIJJI;
            if (inputExchangeImageBar != null) {
                InputPanelParams params = commonActionBar.LIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                if (C1722330uoO.LIZJ(Boolean.valueOf(params.LIZ.getFromHalfScreen()), Boolean.valueOf(params.LIZ.getChatWallpaperSet()), params.LIZ.getConversationId()) && (imageView = inputExchangeImageBar.j) != null) {
                    C1707880uR5.LJ(imageView);
                }
                inputExchangeImageBar.setVisibility(8);
                View view = inputExchangeImageBar.l;
                if (view != null) {
                    C1707880uR5.LJFF(view);
                }
                C1727280uwN c1727280uwN = C1727280uwN.LIZ;
                View view2 = inputExchangeImageBar.d;
                c1727280uwN.getClass();
                C1727280uwN.LIZLLL(view2, params);
            }
        }
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.clearFocus();
        }
        if (C1722330uoO.LIZ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), this.mSessionInfo.getConversationId())) {
            setChatFullBgBottomPadding(0);
        }
    }

    static {
        int i;
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputUI.class, "audioApi", "getAudioApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/audio/api/AudioUiApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InputUI.class, "groupAtApi", "getGroupAtApi()Lcom/ss/android/ugc/aweme/im/group/api/rips/GroupAtApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InputUI.class, "albumQuickSendApi", "getAlbumQuickSendApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InputUI.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InputUI.class, "idleTipsApi", "getIdleTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/inputtips/idletips/IdleTipsApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InputUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InputUI.class, "chatPadServiceLogic", "getChatPadServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatPadServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InputUI.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InputUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InputUI.class, "businessInfoServiceLogic", "getBusinessInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InputUI.class, "singleEnterChatRequestServiceLogic", "getSingleEnterChatRequestServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InputUI.class, "aiCommonServiceLogic", "getAiCommonServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/AICommonServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InputUI.class, "sendMsgNlTipsApi", "getSendMsgNlTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/sendmsgnl/SendMsgNlTipsApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14};
        Companion = new C1716940ufh();
        if (C568870MCs.LIZ) {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji_chat_bg_full_ref;
        } else {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji_chat_bg_full;
        }
        bgInputBg = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void trySwitchToVoiceInput() {
        String draftContent;
        String str;
        Map<String, String> localExt;
        String draftContent2 = null;
        if (!CommonExtKt.LJJIFFI(this.mSessionInfo)) {
            Conversation conversation = this.conversation;
            if (conversation != null) {
                draftContent = conversation.getDraftContent();
            } else {
                draftContent = null;
            }
            if (TextUtils.isEmpty(draftContent)) {
                if (this.mSessionInfo.getAutoFocus() && this.mInputPanelParams.LJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("curInput value is ");
                    sb.append(this.curInput.getValue());
                    sb.append(", mSessionInfo.autoFocus && mInputPanelParams.isTextEnable  is true");
                    IMLog.i(StringBuilderCache.release(sb));
                    ((InputLogic) getLogic()).trySaveCurInputValue(String.valueOf(this.curInput.getValue()));
                    return;
                }
                Conversation conversation2 = this.conversation;
                if (conversation2 != null && (localExt = conversation2.getLocalExt()) != null) {
                    str = localExt.get("key_chat_input_status");
                } else {
                    str = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("conversation input value is ");
                sb2.append(str);
                IMLog.i(StringBuilderCache.release(sb2));
                if (!Intrinsics.areEqual(str, "5") || tryInterceptSwitchToVoice()) {
                    return;
                }
                switchInput(5, false, true);
                Integer value = this.curInput.getValue();
                if (value != null && value.intValue() == 5) {
                    AudioRecordIconNew audioRecordIconNew = this.audioRecordIconNew;
                    if (audioRecordIconNew != null) {
                        audioRecordIconNew.LJIILIIL();
                    }
                    C1435805cv.LIZJ(this.audioRecordIconNew, ((Context) getInjectionAware().get(Context.class, null)).getResources().getString(R.string.__res_0x7f113ab6));
                    return;
                }
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("curInput value is ");
        sb3.append(this.curInput.getValue());
        sb3.append(", isEnterPriseChat: ");
        sb3.append(CommonExtKt.LJJIFFI(this.mSessionInfo));
        sb3.append(", is draftContent empty = ");
        Conversation conversation3 = this.conversation;
        if (conversation3 != null) {
            draftContent2 = conversation3.getDraftContent();
        }
        sb3.append(TextUtils.isEmpty(draftContent2));
        IMLog.i(StringBuilderCache.release(sb3));
    }

    public final void setAiChatInputTips(ExViewStub exViewStub) {
        this.aiChatInputTips = exViewStub;
    }

    public final void setBottomDivider(View view) {
        this.bottomDivider = view;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void setChatBottomNavigationBar(int i) {
        setChatFullBgBottomPadding(i);
    }

    public final void setEditLayout(LinearLayout linearLayout) {
        this.editLayout = linearLayout;
    }

    public final void setEditText(SearchableEditText searchableEditText) {
        this.editText = searchableEditText;
    }

    public final void setEnterpriseDataOk(boolean z) {
        this.isEnterpriseDataOk = z;
    }

    public final void setInputLayout(LinearLayout linearLayout) {
        this.inputLayout = linearLayout;
    }

    public final void setInputMonitor(C1718690uiW c1718690uiW) {
        this.inputMonitor = c1718690uiW;
    }

    public final void setInputViewStyleHolder(AbstractC1717930uhI abstractC1717930uhI) {
        this.inputViewStyleHolder = abstractC1717930uhI;
    }

    public final void setMInputActionBar(CommonActionBar commonActionBar) {
        this.mInputActionBar = commonActionBar;
    }

    public final void setMInputBgLayout(View view) {
        this.mInputBgLayout = view;
    }

    public final void setMIsolateCameraView(View view) {
        this.mIsolateCameraView = view;
    }

    public final void setMIsolateGifSearchView(View view) {
        this.mIsolateGifSearchView = view;
    }

    public final void setMIsolateMultiView(View view) {
        this.mIsolateMultiView = view;
    }

    public final void setOnCreateTs(long j) {
        this.onCreateTs = j;
    }

    public final void setSubDraftTitleComponent(SubDraftTitleComponent subDraftTitleComponent) {
        this.subDraftTitleComponent = subDraftTitleComponent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public void addInputText(String str) {
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LIZJ(str);
        }
    }

    public final void setCurInput(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.curInput = mutableLiveData;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void setDividerVisibility(int i) {
        View view = this.bottomDivider;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void setOnInputViewListener(ViewOnClickListenerC2154308Pi listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mOnInputViewListener = listener;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void addEmojiText(String emojiText) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LIZIZ(emojiText);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void addQuickReply(RecommendQuickReply quickReply) {
        Intrinsics.checkNotNullParameter(quickReply, "quickReply");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LJI(quickReply);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public void addTextChangeListener(InterfaceC1717710ugw listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mTextChangedListeners.add(listener);
    }

    public final void changeRefVisibility(int i) {
        FrameLayout frameLayout = this.refPanelContainerV2;
        if (frameLayout != null) {
            frameLayout.setVisibility(i);
        }
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null) {
            subDraftTitleComponent.LJIJ();
        }
    }

    @Subscribe
    public final void onEvent(C1715910ue2 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        clearText();
        addSuggestMsg(event.LIZ, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void setSelectedImage(List<MediaModel> list) {
        CommonActionBar commonActionBar = this.mInputActionBar;
        if (commonActionBar != null) {
            commonActionBar.LIZ(list, hasRefMsg());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void insertText(String text) {
        Editable text2;
        Intrinsics.checkNotNullParameter(text, "text");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null && (text2 = searchableEditText.getText()) != null) {
            text2.insert(searchableEditText.getSelectionStart(), text);
        }
        EmojiViewHelper.checkEmoji(searchableEditText);
    }

    @Subscribe
    public final void onEvent(C1718430ui6 c1718430ui6) {
        View view;
        if (c1718430ui6 != null && (view = this.bottomDivider) != null) {
            if (c1718430ui6.LIZ) {
                C1707880uR5.LJFF(view);
            } else {
                C1707880uR5.LIZLLL(view);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void onKeyEvent(KeyEvent event) {
        SearchableEditText searchableEditText;
        Intrinsics.checkNotNullParameter(event, "event");
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null && !searchableEditText2.LJIIJJI() && (searchableEditText = this.editText) != null) {
            searchableEditText.dispatchKeyEvent(event);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void removeMentionText(IMMember iMMember) {
        SearchableEditText searchableEditText;
        if (iMMember != null && (searchableEditText = this.editText) != null) {
            String uidS = iMMember.getUidS();
            if (uidS == null) {
                uidS = "";
            }
            searchableEditText.LJIILIIL(uidS);
        }
    }

    private final boolean isDataInvalid(List<C1726380uuv> list) {
        C1726380uuv c1726380uuv;
        Integer numLIZLLL;
        List<C1726380uuv> listLJ;
        if (list != null && list.size() == 1 && (numLIZLLL = (c1726380uuv = list.get(0)).LIZLLL()) != null && numLIZLLL.intValue() == 1 && ((listLJ = c1726380uuv.LJ()) == null || listLJ.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void abortEditMsg(boolean z) {
        if (!getViewInstalled()) {
            return;
        }
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.setHint(getInitialHint());
        }
        if (z) {
            clear();
        }
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null) {
            subDraftTitleComponent.clear();
        }
        refreshInputActions();
    }

    public final void handleRecallText(TextContent textContent) {
        ArrayList<RichTextInfo> richTextInfos = textContent.getRichTextInfos();
        if (richTextInfos == null) {
            richTextInfos = new ArrayList<>();
        }
        if (textContent.getRichTextInfos() != null && (!richTextInfos.isEmpty())) {
            SearchableEditText searchableEditText = this.editText;
            if (searchableEditText != null) {
                String text = textContent.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                searchableEditText.LJII(text, richTextInfos);
                return;
            }
            return;
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 == null) {
            return;
        }
        String text2 = textContent.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        searchableEditText2.LJIIIIZZ(text2);
    }

    @Subscribe
    public final void onEvent(C08ES event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 1) {
            C1717600ugl value = this.inputViewReady.getValue();
            if (value != null) {
                z = value.LIZIZ;
            } else {
                z = false;
            }
            this.inputViewReady.setValue(new C1717600ugl(true, z));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void onMsgCreaking(Message message) {
        InterfaceC1716930ufg interfaceC1716930ufg;
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null && (interfaceC1716930ufg = subDraftTitleComponent.p) != null && interfaceC1716930ufg.onMsgCracking(message)) {
            abortEditMsg(false);
            C1745020vOz.LJIIIIZZ((Context) getInjectionAware().get(Context.class, null), "该消息不合规", 0, 12);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void onMsgDeleted(Message message) {
        InterfaceC1716930ufg interfaceC1716930ufg;
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null && (interfaceC1716930ufg = subDraftTitleComponent.p) != null && interfaceC1716930ufg.onMsgDeleted(message)) {
            abortEditMsg(false);
            C1745020vOz.LJIIIIZZ((Context) getInjectionAware().get(Context.class, null), "该消息已删除", 0, 12);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void onMsgEdited(Message message) {
        InterfaceC1716930ufg interfaceC1716930ufg;
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null && (interfaceC1716930ufg = subDraftTitleComponent.p) != null && interfaceC1716930ufg.onMsgEdited(message)) {
            abortEditMsg(false);
            C1745020vOz.LJIIIIZZ((Context) getInjectionAware().get(Context.class, null), "该消息已编辑", 0, 12);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void onMsgHidden(Message message) {
        InterfaceC1716930ufg interfaceC1716930ufg;
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null && (interfaceC1716930ufg = subDraftTitleComponent.p) != null && interfaceC1716930ufg.onMsgHidden(message)) {
            abortEditMsg(false);
            C1745020vOz.LJIIIIZZ((Context) getInjectionAware().get(Context.class, null), "该消息不合规", 0, 12);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void onMsgReCalled(Message message) {
        InterfaceC1716930ufg interfaceC1716930ufg;
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null && (interfaceC1716930ufg = subDraftTitleComponent.p) != null && interfaceC1716930ufg.onMsgReCalled(message)) {
            abortEditMsg(false);
            C1745020vOz.LJIIIIZZ((Context) getInjectionAware().get(Context.class, null), "该消息已撤回", 0, 12);
        }
    }

    public final void showRecommendQuestion(String str) {
        int length;
        if (str != null && str.length() != 0) {
            SearchableEditText searchableEditText = this.editText;
            if (searchableEditText != null) {
                searchableEditText.requestFocus();
            }
            SearchableEditText searchableEditText2 = this.editText;
            if (searchableEditText2 != null) {
                searchableEditText2.LJIILL(str, "showRecommendQuestion");
            }
            SearchableEditText searchableEditText3 = this.editText;
            if (searchableEditText3 != null) {
                if (str != null) {
                    length = str.length();
                } else {
                    length = 0;
                }
                searchableEditText3.setSelection(length);
            }
            switchInput(4, true, false);
        }
    }

    private final View getAnchorByAnchorType(AnchorType anchorType) {
        View view;
        int i = C1717450ugW.LIZ[anchorType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        AbstractC1717930uhI abstractC1717930uhI = this.inputViewStyleHolder;
                        if (abstractC1717930uhI == null || (view = abstractC1717930uhI.l) == null) {
                            return null;
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jdf);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC1717930uhI abstractC1717930uhI2 = this.inputViewStyleHolder;
                if (abstractC1717930uhI2 == null) {
                    return null;
                }
                return abstractC1717930uhI2.LJ();
            }
            AbstractC1717930uhI abstractC1717930uhI3 = this.inputViewStyleHolder;
            if (abstractC1717930uhI3 == null) {
                return null;
            }
            return abstractC1717930uhI3.LJJI();
        }
        AbstractC1717930uhI abstractC1717930uhI4 = this.inputViewStyleHolder;
        if (abstractC1717930uhI4 == null) {
            return null;
        }
        return abstractC1717930uhI4.LJJIIJ();
    }

    private final void handleUrgeLeaveMgs(final TextContent textContent) {
        if (!draftContentIsEmpty()) {
            DmtDialog.Builder builder = new DmtDialog.Builder((Context) getInjectionAware().get(Context.class, null));
            builder.setTitle(R.string.__res_0x7f1142fd);
            builder.setPositiveButton(R.string.__res_0x7f11120a, new DialogInterface.OnClickListener(this) { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI.handleUrgeLeaveMgs.1
                public final /* synthetic */ InputUI<inputLogic> a;

                {
                    this.a = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
                    QmiHandler.setName2(transmitHandler, "InputUI$handleUrgeLeaveMgs$1_onClick_handler");
                    final InputUI<inputLogic> inputUI = this.a;
                    final TextContent textContent2 = textContent;
                    transmitHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI.handleUrgeLeaveMgs.1.1
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                r6 = this;
                                com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI<inputLogic extends com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic> r0 = r1
                                com.ss.android.ugc.aweme.im.business.chat.feature.input.SubDraftTitleComponent r2 = r0.getSubDraftTitleComponent()
                                com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI<inputLogic extends com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic> r4 = r1
                                com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r5 = r2
                                if (r2 == 0) goto L12
                                java.lang.String r1 = "[新人报道]"
                                r0 = 2
                                r2.LJJIJL(r0, r1)
                            L12:
                                com.ss.android.ugc.aweme.im.widget.SearchableEditText r2 = r4.m869getEditText()
                                if (r2 == 0) goto L1f
                                java.lang.String r1 = ""
                                java.lang.String r0 = "handleUrgeLeaveMgs"
                                r2.LJIILL(r1, r0)
                            L1f:
                                java.util.ArrayList r0 = r5.getRichTextInfos()
                                java.lang.String r3 = "getText(...)"
                                if (r0 == 0) goto L5a
                                java.util.ArrayList r0 = r5.getRichTextInfos()
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                                boolean r0 = r0.isEmpty()
                                if (r0 != 0) goto L5a
                                com.ss.android.ugc.aweme.im.widget.SearchableEditText r2 = r4.m869getEditText()
                                if (r2 == 0) goto L4b
                                java.lang.String r1 = r5.getText()
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
                                java.util.ArrayList r0 = r5.getRichTextInfos()
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                                r2.LJII(r1, r0)
                            L4b:
                                com.ss.android.ugc.aweme.im.widget.SearchableEditText r1 = r4.m869getEditText()
                                if (r1 == 0) goto L59
                                com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI$handleUrgeLeaveMgs$1$1$1$1 r0 = new com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI$handleUrgeLeaveMgs$1$1$1$1
                                r0.<init>()
                                t.TimonTransmit.android_view_View_post(r1, r0)
                            L59:
                                return
                            L5a:
                                com.ss.android.ugc.aweme.im.widget.SearchableEditText r1 = r4.m869getEditText()
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                                java.lang.String r0 = r5.getText()
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
                                r1.LJIIIIZZ(r0)
                                goto L4b
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI.AnonymousClass1.RunnableC02701.run():void");
                        }
                    }, 500L);
                }
            });
            builder.create().showDmtDialog();
            return;
        }
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null) {
            subDraftTitleComponent.LJJIJL(2, "[新人报道]");
        }
        if (textContent.getRichTextInfos() != null && !C0G0D.LIZ(textContent.getRichTextInfos()).isEmpty()) {
            SearchableEditText searchableEditText = this.editText;
            if (searchableEditText == null) {
                return;
            }
            String text = textContent.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            ArrayList<RichTextInfo> richTextInfos = textContent.getRichTextInfos();
            Intrinsics.checkNotNull(richTextInfos);
            searchableEditText.LJII(text, richTextInfos);
            return;
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 == null) {
            return;
        }
        String text2 = textContent.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        searchableEditText2.LJIIIIZZ(text2);
    }

    public final void landingEmojiTypeIfNeed(AbstractC1718440ui7 abstractC1718440ui7) {
        int iLIZIZ;
        if (abstractC1718440ui7 instanceof C1718460ui9) {
            EmojiServiceProxy.get().LIZLLL();
            if (C1740300vHN.LJIILL) {
                EmojiServiceProxy.get().LIZLLL();
                C1740300vHN.LJIILL = false;
                getPanelApi().landingToCloneXTab();
                return;
            }
            C1718510uiE c1718510uiE = (C1718510uiE) ImEmojiPanelLandingStrategySetting.LIZ.getValue();
            if (c1718510uiE != null && (iLIZIZ = c1718510uiE.LIZIZ()) != -1 && ((C1718460ui9) abstractC1718440ui7).LJIILL(iLIZIZ)) {
                getPanelApi().landingToTargetTab(iLIZIZ, new ALambdaS134S0101000_34(abstractC1718440ui7, iLIZIZ, 6));
                return;
            }
            IEmojiChoosePanel emojiChoosePanel = getPanelApi().getEmojiChoosePanel();
            if (emojiChoosePanel == null) {
                return;
            }
            emojiChoosePanel.LJIILJJIL(new ALambdaS918S0100000_34((InputUI) this, 307));
        }
    }

    @Subscribe
    public final void onEvent(C1718820uij event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Integer num = event.LIZ;
        if (num != null) {
            getMyView().setVisibility(num.intValue());
        }
    }

    public final void onMenuShowChangeBg(Boolean bool) {
        if (C1722330uoO.LIZJ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), Boolean.valueOf(this.mSessionInfo.getChatWallpaperSet()), this.mSessionInfo.getConversationId())) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                LinearLayout linearLayout = this.inputLayout;
                if (linearLayout != null) {
                    linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(linearLayout.getContext(), R.color.__res_0x7f060eb0));
                    return;
                }
                return;
            }
            LinearLayout linearLayout2 = this.inputLayout;
            if (linearLayout2 == null) {
                return;
            }
            linearLayout2.setBackgroundColor(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void sendMsg(boolean z) {
        Editable text;
        List<C1717130ug0> mentionSpans;
        C1717210ug8 suggestMsgSpan;
        C1717200ug7 componentInfoSpan;
        C1717220ug9 quickReplySpan;
        AICommonServiceLogic aiCommonServiceLogic = getAiCommonServiceLogic();
        if (aiCommonServiceLogic != null && aiCommonServiceLogic.LJIIZILJ()) {
            return;
        }
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null && (text = searchableEditText.getText()) != null) {
            getSendBtnClick().postValue(Boolean.TRUE);
            InputLogic inputLogic = (InputLogic) getLogic();
            SearchableEditText searchableEditText2 = this.editText;
            RecommendQuestion recommendQuestionLJIJJLI = null;
            if (searchableEditText2 != null) {
                mentionSpans = searchableEditText2.getMentionSpans();
            } else {
                mentionSpans = null;
            }
            SearchableEditText searchableEditText3 = this.editText;
            if (searchableEditText3 != null) {
                suggestMsgSpan = searchableEditText3.getSuggestMsgSpan();
            } else {
                suggestMsgSpan = null;
            }
            SearchableEditText searchableEditText4 = this.editText;
            if (searchableEditText4 != null) {
                componentInfoSpan = searchableEditText4.getComponentInfoSpan();
            } else {
                componentInfoSpan = null;
            }
            SearchableEditText searchableEditText5 = this.editText;
            if (searchableEditText5 != null) {
                quickReplySpan = searchableEditText5.getQuickReplySpan();
            } else {
                quickReplySpan = null;
            }
            Map<String, String> messageBubbleExt = getMessageBubbleExt();
            SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
            if (subDraftTitleComponent != null) {
                recommendQuestionLJIJJLI = subDraftTitleComponent.LJIJJLI();
            }
            inputLogic.sendMessage(text, mentionSpans, suggestMsgSpan, componentInfoSpan, quickReplySpan, messageBubbleExt, recommendQuestionLJIJJLI, z, null);
        }
        this.sendMsgExt.clear();
    }

    public final void showFastReplyRefInfo(HalfFastReplyInfo halfFastReplyInfo) {
        String id;
        String strLIZJ;
        SearchableEditText searchableEditText;
        InputMenuManagerNew inputMenuManagerNew;
        LinearLayout linearLayout;
        if (halfFastReplyInfo != null && halfFastReplyInfo.getExternalRef() != null) {
            if (C1716820ufV.LIZ && (inputMenuManagerNew = this.inputMenuManagerNew) != null && (linearLayout = inputMenuManagerNew.LIZLLL) != null && linearLayout.getVisibility() == 0) {
                return;
            }
            abortEditMsg(false);
            SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
            if (subDraftTitleComponent != null) {
                subDraftTitleComponent.LJJ(halfFastReplyInfo);
            }
            MentionData mentionData = halfFastReplyInfo.getMentionData();
            if (mentionData != null && mentionData.getType() == 0 && (id = mentionData.getId()) != null && id.length() != 0 && (strLIZJ = C579200Mgt.LIZJ("input.content", mentionData.getId(), null, mentionData.getText(), this.mSessionInfo.getConversationId(), null, 32)) != null && (searchableEditText = this.editText) != null) {
                String id2 = mentionData.getId();
                Intrinsics.checkNotNull(id2);
                RichEditText.LJFF(searchableEditText, strLIZJ, id2);
            }
        }
    }

    private final void initAudio(AbstractC1717930uhI abstractC1717930uhI) {
        AudioRecordIconNew audioRecordIconNewLJIJJLI = abstractC1717930uhI.LJIJJLI();
        this.audioRecordIconNew = audioRecordIconNewLJIJJLI;
        if (audioRecordIconNewLJIJJLI != null) {
            audioRecordIconNewLJIJJLI.setAudioChannel(this.mAudioChannel);
        }
        AudioRecordIconNew audioRecordIconNew = this.audioRecordIconNew;
        if (audioRecordIconNew != null) {
            audioRecordIconNew.setStateViewNew(getAudioApi());
        }
        AudioRecordIconNew audioRecordIconNew2 = this.audioRecordIconNew;
        if (audioRecordIconNew2 != null) {
            audioRecordIconNew2.setRecordIconClickListener(new InterfaceC1718630uiQ(this) { // from class: X.0uhE
                public final /* synthetic */ InputUI<inputLogic> a;

                {
                    this.a = this;
                }

                @Override // X.InterfaceC1718630uiQ
                public final void onClick(int i) {
                    this.a.getInputChannelClickStatus().setValue(5);
                    Integer value = this.a.getCurInput().getValue();
                    if (value != null && value.intValue() == 5) {
                        this.a.switchInput(4, true, false);
                        InputUI<inputLogic> inputUI = this.a;
                        inputUI.mobVoiceChannelSwitch(true, ConversationExtKt.LLJJJ(inputUI.getMSessionInfo()));
                    } else {
                        this.a.switchInput(5, false, false);
                        InputUI<inputLogic> inputUI2 = this.a;
                        inputUI2.mobVoiceChannelSwitch(false, ConversationExtKt.LLJJJ(inputUI2.getMSessionInfo()));
                    }
                }
            });
        }
        this.microphoneBtnNew = abstractC1717930uhI.LJIJJ();
        if (IMExperienceOpt.LIZ(3)) {
            AudioRecordBarNew audioRecordBarNew = this.microphoneBtnNew;
            if (audioRecordBarNew != null) {
                LayoutParamsExtKt.LJ(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 10), audioRecordBarNew);
            }
            AudioRecordBarNew audioRecordBarNew2 = this.microphoneBtnNew;
            if (audioRecordBarNew2 != null) {
                LayoutParamsExtKt.setLayoutMarginBottom(audioRecordBarNew2, ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 10));
            }
        }
        AudioRecordBarNew audioRecordBarNew3 = this.microphoneBtnNew;
        if (audioRecordBarNew3 != null) {
            C1719250ujQ channel = this.mAudioChannel;
            Intrinsics.checkNotNullParameter(channel, "channel");
            audioRecordBarNew3.c = channel;
        }
        AudioRecordBarNew audioRecordBarNew4 = this.microphoneBtnNew;
        if (audioRecordBarNew4 != null) {
            audioRecordBarNew4.setStateViewNew(getAudioApi());
        }
        AudioRecordBarNew audioRecordBarNew5 = this.microphoneBtnNew;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa9));
        sb.append(", ");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        sb.append(", 按住并长按发送消息，向上滑动即可取消");
        C1435805cv.LIZIZ(audioRecordBarNew5, StringBuilderCache.release(sb));
    }

    private final void initViewRefs(AbstractC1717930uhI abstractC1717930uhI) {
        Drawable background;
        Drawable background2;
        Drawable background3;
        Drawable background4;
        boolean z;
        C568890MCu value;
        LinearLayout linearLayout;
        this.editLayout = abstractC1717930uhI.h;
        this.mInputBgLayout = abstractC1717930uhI.LJJIII();
        Drawable background5 = null;
        this.mIsolateCameraView = null;
        this.mIsolateMultiView = null;
        this.mIsolateGifSearchView = null;
        if (ABIMExperienceOptPart1.LJIILJJIL() && (linearLayout = this.editLayout) != null) {
            linearLayout.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
        }
        LinearLayout linearLayout2 = this.editLayout;
        if (linearLayout2 != null) {
            background = linearLayout2.getBackground();
        } else {
            background = null;
        }
        this.editLayoutBg = background;
        View view = this.mInputBgLayout;
        if (view != null) {
            background2 = view.getBackground();
        } else {
            background2 = null;
        }
        this.inputBgLayoutBg = background2;
        View view2 = this.mIsolateCameraView;
        if (view2 != null) {
            background3 = view2.getBackground();
        } else {
            background3 = null;
        }
        this.isolateCameraBg = background3;
        View view3 = this.mIsolateMultiView;
        if (view3 != null) {
            background4 = view3.getBackground();
        } else {
            background4 = null;
        }
        this.isolateMultiBg = background4;
        View view4 = this.mIsolateGifSearchView;
        if (view4 != null) {
            background5 = view4.getBackground();
        }
        this.isolateGifSearchBg = background5;
        if (C1722330uoO.LIZ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), this.mSessionInfo.getConversationId())) {
            MutableLiveData<C568890MCu> mutableLiveData = this.refPanelLiveData;
            if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null) {
                z = value.LIZ;
            } else {
                z = false;
            }
            updateInputByChatFullBg(z);
        }
        SearchableEditText searchableEditText = abstractC1717930uhI.j;
        this.editText = searchableEditText;
        if (searchableEditText != null) {
            searchableEditText.setHint(getInitialHint());
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null) {
            ViewCompat.setAccessibilityDelegate(searchableEditText2, new AccessibilityDelegateCompat() { // from class: X.1CVI
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View view5, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    super.onInitializeAccessibilityNodeInfo(view5, accessibilityNodeInfoCompat);
                    accessibilityNodeInfoCompat.setSelected(false);
                }
            });
        }
        this.mInputActionBar = abstractC1717930uhI.k;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.f_0);
        IMViewExtKt.setBottomMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (((Boolean) IMHideBottomLineSetting.LIZ.getValue()).booleanValue() && !C1719980ukb.LIZ(this.mSessionInfo)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        this.bottomDivider = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final void setChatFullBgBottomPadding(int i) {
        if (C1722330uoO.LIZJ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), Boolean.valueOf(this.mSessionInfo.getChatWallpaperSet()), this.mSessionInfo.getConversationId())) {
            if (i == 0) {
                LinearLayout linearLayout = this.inputLayout;
                if (linearLayout != null) {
                    if (getPanelApi().getPanelType() != -1 && getPanelApi().getPanelType() != 0 && getPanelApi().getPanelType() != -2) {
                        linearLayout.setBackgroundColor(0);
                    } else if (this.menuShow) {
                        linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f060eb0));
                    } else {
                        linearLayout.setBackground(C1722330uoO.LIZLLL());
                    }
                }
            } else {
                LinearLayout linearLayout2 = this.inputLayout;
                if (linearLayout2 != null && !getGroupAtApi().isShowing()) {
                    linearLayout2.setBackgroundColor(0);
                }
            }
        }
        if (this.mSessionInfo.isInPadMode()) {
            AhaUtil.Companion.getClass();
            int iLIZ = C1865690yXc.LIZ(4.0f);
            LinearLayout linearLayout3 = this.inputLayout;
            if (linearLayout3 != null) {
                linearLayout3.setPadding(iLIZ, 0, iLIZ, 0);
            }
        }
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null) {
            subDraftTitleComponent.LJIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Drawable background;
        AudioRecordIconNew audioRecordIconNewLJIJJLI;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id._45w_res_0x7f0ac9b1);
        this.inputLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView.getRootView(), R.id.jdc);
        if (C568870MCs.LIZ) {
            this.inputActionContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.lwl);
            this.refPanelContainerV2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.vt0);
        }
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZIZ(this.inputLayout);
        if (ABIMExperienceOptPart1.LJIILJJIL() && (linearLayout = this.inputLayout) != null) {
            linearLayout.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
        }
        LinearLayout linearLayout2 = this.inputLayout;
        Integer numValueOf = null;
        if (linearLayout2 != null) {
            background = linearLayout2.getBackground();
        } else {
            background = null;
        }
        this.inputLayoutBg = background;
        if (C1722330uoO.LIZ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), this.mSessionInfo.getConversationId())) {
            this.mSessionInfo.setChatWallpaperSet(true);
            LinearLayout linearLayout3 = this.inputLayout;
            if (linearLayout3 != null) {
                linearLayout3.setBackgroundColor(0);
            }
        }
        initInputViewStyleHolder();
        NitaPreloader nitaPreloader = NitaPreloader.LIZIZ;
        Activity activity = (Activity) getInjectionAware().get(Activity.class, null);
        AbstractC1717930uhI abstractC1717930uhI = this.inputViewStyleHolder;
        if (abstractC1717930uhI != null) {
            numValueOf = Integer.valueOf(abstractC1717930uhI.getLayoutId());
        }
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = numValueOf.intValue();
        Intrinsics.checkNotNull(viewGroup);
        String conversationId = this.mSessionInfo.getConversationId();
        nitaPreloader.getClass();
        View view = (View) NitaPreloader.LJIIIZ(activity, iIntValue, viewGroup, "chat_room_input", conversationId).getFirst();
        if (C1722330uoO.LIZ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), this.mSessionInfo.getConversationId())) {
            view.setBackgroundColor(0);
        }
        viewGroup.addView(view);
        AbstractC1717930uhI abstractC1717930uhI2 = this.inputViewStyleHolder;
        if (abstractC1717930uhI2 != null) {
            abstractC1717930uhI2.onViewCreated(viewGroup);
        }
        AbstractC1717930uhI abstractC1717930uhI3 = this.inputViewStyleHolder;
        if (abstractC1717930uhI3 != null && (audioRecordIconNewLJIJJLI = abstractC1717930uhI3.LJIJJLI()) != null) {
            audioRecordIconNewLJIJJLI.setVisibility(0);
        }
        checkLastShowMenu();
        return viewOnCreateView;
    }

    @Subscribe
    public final void onEvent(C1719970uka c1719970uka) {
        View view;
        if (!((C1718130uhc) ImActionBarErrorFix.LIZIZ.getValue()).LIZJ() && (view = this.bottomDivider) != null) {
            Intrinsics.checkNotNull(view);
            if (view.getVisibility() != 0) {
                View view2 = this.bottomDivider;
                Intrinsics.checkNotNull(view2);
                view2.setVisibility(0);
            }
        }
    }

    public void resetInputBgByChatFullBg(boolean z) {
        Window window;
        InputExchangeImageBar inputExchangeImageBar;
        RipsChatRoomFragment ripsChatRoomFragment;
        LinearLayout linearLayout = this.editLayout;
        if (linearLayout != null) {
            linearLayout.setBackground(this.editLayoutBg);
        }
        View view = this.mInputBgLayout;
        if (view != null) {
            Drawable drawable = this.inputBgLayoutBg;
            if (drawable == null) {
                SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
                if (subDraftTitleComponent != null) {
                    drawable = subDraftTitleComponent.v;
                } else {
                    drawable = null;
                }
            }
            view.setBackground(drawable);
        }
        View view2 = this.mIsolateCameraView;
        if (view2 != null) {
            Drawable drawable2 = this.isolateCameraBg;
            if (drawable2 == null) {
                SubDraftTitleComponent subDraftTitleComponent2 = this.subDraftTitleComponent;
                if (subDraftTitleComponent2 != null) {
                    drawable2 = subDraftTitleComponent2.w;
                } else {
                    drawable2 = null;
                }
            }
            view2.setBackground(drawable2);
        }
        View view3 = this.mIsolateMultiView;
        if (view3 != null) {
            Drawable drawable3 = this.isolateMultiBg;
            if (drawable3 == null) {
                SubDraftTitleComponent subDraftTitleComponent3 = this.subDraftTitleComponent;
                if (subDraftTitleComponent3 != null) {
                    drawable3 = subDraftTitleComponent3.x;
                } else {
                    drawable3 = null;
                }
            }
            view3.setBackground(drawable3);
        }
        View view4 = this.mIsolateGifSearchView;
        if (view4 != null) {
            Drawable drawable4 = this.isolateGifSearchBg;
            if (drawable4 == null) {
                SubDraftTitleComponent subDraftTitleComponent4 = this.subDraftTitleComponent;
                if (subDraftTitleComponent4 != null) {
                    drawable4 = subDraftTitleComponent4.y;
                } else {
                    drawable4 = null;
                }
            }
            view4.setBackground(drawable4);
        }
        LinearLayout linearLayout2 = this.inputLayout;
        if (linearLayout2 != null) {
            linearLayout2.setBackground(this.inputLayoutBg);
        }
        Object obj = getInjectionAware().get(Fragment.class, null);
        if (!(obj instanceof RipsChatRoomFragment) || (ripsChatRoomFragment = (RipsChatRoomFragment) obj) == null || (window = ripsChatRoomFragment.getWindow()) == null) {
            window = ((Activity) getInjectionAware().get(FragmentActivity.class, null)).getWindow();
        }
        C1727210uwG.LIZJ((Context) getInjectionAware().get(Context.class, null), window);
        CommonActionBar commonActionBar = this.mInputActionBar;
        if (commonActionBar != null && (inputExchangeImageBar = commonActionBar.LJIIJJI) != null) {
            inputExchangeImageBar.LIZJ(commonActionBar.LIZ, commonActionBar.LJIILLIIL, commonActionBar.LJIIJ, z);
        }
        SubDraftTitleComponent subDraftTitleComponent5 = this.subDraftTitleComponent;
        if (subDraftTitleComponent5 != null) {
            subDraftTitleComponent5.LJIJ();
        }
    }

    public void updateInputByChatFullBg(boolean z) {
        InputExchangeImageBar inputExchangeImageBar;
        C568890MCu value;
        boolean z2;
        C568890MCu value2;
        LinearLayout linearLayout = this.editLayout;
        if (linearLayout != null) {
            linearLayout.setBackgroundColor(0);
        }
        View view = this.mInputBgLayout;
        boolean z3 = true;
        if (view != null) {
            C1716940ufh c1716940ufh = Companion;
            MutableLiveData<C568890MCu> mutableLiveData = this.refPanelLiveData;
            if (mutableLiveData != null && (value2 = mutableLiveData.getValue()) != null && value2.LIZ) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1716940ufh.getClass();
            view.setBackgroundResource(C1716940ufh.LIZ(z2));
        }
        View view2 = this.mInputBgLayout;
        C1716940ufh c1716940ufh2 = Companion;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        MutableLiveData<C568890MCu> mutableLiveData2 = this.refPanelLiveData;
        if (mutableLiveData2 == null || (value = mutableLiveData2.getValue()) == null || !value.LIZ) {
            z3 = false;
        }
        c1716940ufh2.getClass();
        adJustInputBGRadius(view2, C1716940ufh.LIZIZ(context, z3));
        View view3 = this.mIsolateCameraView;
        if (view3 != null) {
            view3.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji_chat_bg_full);
        }
        View view4 = this.mIsolateMultiView;
        if (view4 != null) {
            view4.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji_chat_bg_full);
        }
        View view5 = this.mIsolateGifSearchView;
        if (view5 != null) {
            view5.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji_chat_bg_full);
        }
        setChatFullBgBottomPadding(0);
        CommonActionBar commonActionBar = this.mInputActionBar;
        if (commonActionBar != null && (inputExchangeImageBar = commonActionBar.LJIIJJI) != null) {
            inputExchangeImageBar.LIZJ(commonActionBar.LIZ, commonActionBar.LJIILLIIL, commonActionBar.LJIIJ, z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.High, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.audioApi$delegate = getInjectionAware().LJIIIZ(this, AudioUiApi.class, null);
        this.groupAtApi$delegate = getInjectionAware().LJIIIZ(this, GroupAtApi.class, null);
        this.albumQuickSendApi$delegate = getInjectionAware().LJIIIZ(this, AlbumQuickSendApi.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.idleTipsApi$delegate = getInjectionAware().LJIIIZ(this, IdleTipsApi.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.mSessionInfo = sessionInfo;
        this.mActivity = (Activity) getInjectionAware().get(Activity.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJI(this, ChatRoomRootUIApi.class, null);
        this.chatPadServiceLogic$delegate = getInjectionAware().LJI(this, ChatPadServiceLogic.class, null);
        this.msgEditServiceLogic$delegate = getInjectionAware().LJI(this, MsgEditServiceLogic.class, null);
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.businessInfoServiceLogic$delegate = getInjectionAware().LJI(this, ChatBusinessServiceLogic.class, null);
        this.singleEnterChatRequestServiceLogic$delegate = getInjectionAware().LJI(this, AbsEnterChatRequestServiceLogic.class, null);
        this.aiCommonServiceLogic$delegate = getInjectionAware().LJI(this, AICommonServiceLogic.class, null);
        InputPanelParams inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.mInputPanelParams = inputPanelParams;
        this.sendMsgExt = new LinkedHashMap();
        this.mLiteMsgChannel = new C1718220uhl(inputPanelParams);
        this.isFirstShowEmoji = true;
        this.conversation = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        this.curInput = new MutableLiveData<>(4);
        this.mTextChangedListeners = new ArrayList();
        this.sendMsgNlTipsApi$delegate = getInjectionAware().LJI(this, SendMsgNlTipsApi.class, null);
        this.mAudioChannel = new C1719250ujQ(inputPanelParams);
        this.refPanelLiveData = new MutableLiveData<>();
        this.inputViewReady = new MutableLiveData<>(new C1717600ugl(false, false));
        this.enterPriseMenuShowStatus = new MutableLiveData<>();
        this.imPrivateChatMenuShowStatus = new MutableLiveData<>();
        this.inputChannelClickStatus = new MutableLiveData<>();
        this.inputChanelObserver = new AObjectS171S0100000_34(this, 36);
        this.actionBarNeedAnimation = new MutableLiveData<>();
        this.sendBtnClick = new MutableLiveData<>(Boolean.FALSE);
        this.lastMessageWithStickerId = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0247  */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r18) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI.onViewCreated(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void addSuggestMsg(SuggestMsg suggestMsg, Long l) {
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LJIIIZ(suggestMsg, l);
        }
    }

    public final void adJustInputBGRadius(View view, int i) {
        if (ABIMExperienceOptPart1.LJFF() && view != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(ABIMExperienceOptPart1.LJIIL());
            gradientDrawable.setColor(i);
            view.setBackground(gradientDrawable);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void addMentionText(IMMember iMMember, Map<String, String> map) {
        if (iMMember != null) {
            String strLJI = C1729700v0H.LJI(iMMember, this.mSessionInfo.getConversationId());
            addMentionWithCheck(strLJI, new ALambdaS99S1300000_34((InputUI) this, strLJI, (String) iMMember, (IMMember) map, (Map<String, String>) 2));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void addTextWithExt(String text, Map<String, String> ext) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(ext, "ext");
        addMentionWithCheck(text, new ALambdaS161S1200000_34((InputUI) this, text, (String) ext, (Map<String, String>) 3));
    }

    public final void addMentionWithCheck(String content, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (TextUtils.isEmpty(content)) {
            return;
        }
        getPanelApi().switchPanel(-2, "addMentionWithCheck", false);
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            Intrinsics.checkNotNull(searchableEditText);
            if (searchableEditText.getText() != null) {
                SearchableEditText searchableEditText2 = this.editText;
                Intrinsics.checkNotNull(searchableEditText2);
                Editable text = searchableEditText2.getText();
                Intrinsics.checkNotNull(text);
                if (text.length() + content.length() > Constants.LIZIZ) {
                    C1745020vOz.LIZIZ((Context) getInjectionAware().get(Context.class, null), R.string.__res_0x7f11442a, 0, 12);
                    return;
                }
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        IMLog.e("InputUI", "editText = null");
    }

    public final void mobVoiceChannelSwitch(boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        if (ImAbNewReportV2Experiment.LIZ()) {
            if (!z) {
                str3 = "click_inputbox_audio_btn";
            } else {
                str3 = "click_inputbox_text_btn";
            }
            new C1717920uhH(str3, this.mSessionInfo).report();
            return;
        }
        if (z2) {
            str = "ai_role";
        } else if (this.mSessionInfo.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("conversation_id", this.mSessionInfo.getConversationId());
        String str4 = "audio";
        if (z) {
            str2 = "audio";
        } else {
            str2 = "text";
        }
        c1849320y7D.LJJIFFI("status", str2);
        if (z) {
            str4 = "text";
        }
        c1849320y7D.LJJIFFI("to_status", str4);
        if (!this.mSessionInfo.isGroupChat()) {
            c1849320y7D.LJJIFFI("to_user_id", this.mSessionInfo.getSingleChatFromUserId());
        }
        C1866710yZG.LJFF("input_status_switch", c1849320y7D.builder());
    }

    public void onReferenceMsg(Message message, String str) {
        Integer value;
        InputMenuManagerNew inputMenuManagerNew;
        LinearLayout linearLayout;
        if (message == null) {
            return;
        }
        if (C1716820ufV.LIZ && (inputMenuManagerNew = this.inputMenuManagerNew) != null && (linearLayout = inputMenuManagerNew.LIZLLL) != null && linearLayout.getVisibility() == 0) {
            return;
        }
        abortEditMsg(false);
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null) {
            subDraftTitleComponent.LJJIIZ(message, null);
        }
        if (ShareMergeMsgPart3.LIZIZ() && (value = this.curInput.getValue()) != null && value.intValue() == 5) {
            C576700Mcr c576700Mcr = C576700Mcr.LIZ;
            int msgType = message.getMsgType();
            c576700Mcr.getClass();
            if (C576700Mcr.LIZIZ(msgType)) {
                switchInput(5, false, false);
                return;
            }
        }
        switchInput(4, true, false);
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText == null) {
            return;
        }
        searchableEditText.requestFocus();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void startEditMsg(Message message, boolean z) {
        Editable text;
        String string;
        InputMenuManagerNew inputMenuManagerNew;
        LinearLayout linearLayout;
        if (message == null || !getViewInstalled()) {
            return;
        }
        if (C1716820ufV.LIZ && (inputMenuManagerNew = this.inputMenuManagerNew) != null && (linearLayout = inputMenuManagerNew.LIZLLL) != null && linearLayout.getVisibility() == 0) {
            return;
        }
        switchInput(4, z, false);
        SubDraftTitleComponent subDraftTitleComponent = this.subDraftTitleComponent;
        if (subDraftTitleComponent != null) {
            subDraftTitleComponent.LJJIIJZLJL(message);
        }
        C1716730ufM c1716730ufMLIZ = C1715320ud5.LIZ(message);
        if (c1716730ufMLIZ == null) {
            return;
        }
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LJIILL("", "startEditMsg");
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null) {
            if (IMExperienceOpt.LIZ(10)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 8198);
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114267));
                string = StringBuilderCache.release(sb);
            } else {
                string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114267);
                Intrinsics.checkNotNull(string);
            }
            searchableEditText2.setHint(string);
        }
        if (C1748690vUu.LIZ(c1716730ufMLIZ.LIZ)) {
            if (C1748690vUu.LIZIZ(c1716730ufMLIZ.LIZIZ)) {
                SearchableEditText searchableEditText3 = this.editText;
                if (searchableEditText3 != null) {
                    String str = c1716730ufMLIZ.LIZ;
                    Intrinsics.checkNotNull(str);
                    ArrayList<RichTextInfo> arrayList = c1716730ufMLIZ.LIZIZ;
                    Intrinsics.checkNotNull(arrayList);
                    searchableEditText3.LJII(str, arrayList);
                }
            } else {
                SearchableEditText searchableEditText4 = this.editText;
                if (searchableEditText4 != null) {
                    String str2 = c1716730ufMLIZ.LIZ;
                    Intrinsics.checkNotNull(str2);
                    searchableEditText4.LJIILL(str2, "startEditMsg");
                }
                SearchableEditText searchableEditText5 = this.editText;
                if (searchableEditText5 != null && (text = searchableEditText5.getText()) != null) {
                    Selection.setSelection(text, text.length());
                }
            }
            SearchableEditText searchableEditText6 = this.editText;
            if (searchableEditText6 != null) {
                TimonTransmit.android_view_View_post(searchableEditText6, new Runnable(this) { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI.startEditMsg.2
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ InputUI<inputLogic> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchableEditText searchableEditTextM869getEditText = this.a.m869getEditText();
                        if (searchableEditTextM869getEditText != null) {
                            searchableEditTextM869getEditText.LJIIJ("startEditMsg_emoji", new ALambdaS865S0100000_34((InputUI) this.a, 290));
                        }
                    }
                });
            }
        }
    }

    public final void setActivated(boolean z, boolean z2) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Drawable background;
        Drawable background2;
        LinearLayout linearLayout;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Window window;
        RipsChatRoomFragment ripsChatRoomFragment;
        if (this.isActivated == z && !z2) {
            return;
        }
        this.isActivated = z;
        LinearLayout linearLayout2 = this.editLayout;
        if (linearLayout2 != null) {
            linearLayout2.setActivated(z);
        }
        View view = this.mInputBgLayout;
        if (view != null) {
            view.setActivated(z);
        }
        this.mInputPanelParams.LJIILJJIL = z;
        checkValues();
        View view2 = this.bottomDivider;
        if (view2 != null) {
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) getInjectionAware().get(Context.class, null)).getResources(), R.color.__res_0x7f0600f2));
        }
        View myView = getMyView();
        String str = C1720520ulT.LIZ;
        if (C1720520ulT.LIZJ) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = C1720520ulT.LIZLLL;
        } else if (ABIMExperienceOptPart1.LJIILJJIL()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = ABIMExperienceOptPart1.LIZIZ();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) getInjectionAware().get(Context.class, null)).getResources(), R.color.BGPrimary);
        }
        myView.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        LinearLayout linearLayout3 = this.inputLayout;
        if (linearLayout3 != null) {
            background = linearLayout3.getBackground();
        } else {
            background = null;
        }
        this.inputLayoutBg = background;
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.setHintTextColor(this.hintColorUnactivated);
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null) {
            searchableEditText2.setTextColor(this.textColorUnactivated);
        }
        SearchableEditText searchableEditText3 = this.editText;
        if (searchableEditText3 != null) {
            searchableEditText3.setSelected(z);
        }
        if (C1722330uoO.LIZJ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), Boolean.valueOf(this.mSessionInfo.getChatWallpaperSet()), this.mSessionInfo.getConversationId())) {
            LinearLayout linearLayout4 = this.editLayout;
            if (linearLayout4 != null) {
                linearLayout4.setBackgroundColor(0);
            }
            LinearLayout linearLayout5 = this.inputLayout;
            if (linearLayout5 != null) {
                linearLayout5.setBackgroundColor(0);
            }
        } else {
            if (ImColorCardBugfixExp.LIZ()) {
                LinearLayout linearLayout6 = this.editLayout;
                if (linearLayout6 != null) {
                    if (TiktokSkinHelper.isNightMode()) {
                        if (IMExperienceOpt.LIZ(6)) {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161616");
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823");
                        }
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
                    }
                    linearLayout6.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
            } else {
                LinearLayout linearLayout7 = this.editLayout;
                if (linearLayout7 != null) {
                    linearLayout7.setBackgroundResource(R.drawable.im_bg_layout_chat_foot_unselected);
                }
            }
            C1720520ulT.LIZJ(this.editLayout);
            if (ABIMExperienceOptPart1.LJIILJJIL() && (linearLayout = this.editLayout) != null) {
                linearLayout.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
            }
            LinearLayout linearLayout8 = this.editLayout;
            if (linearLayout8 != null) {
                background2 = linearLayout8.getBackground();
            } else {
                background2 = null;
            }
            this.editLayoutBg = background2;
        }
        refreshEnable();
        Object obj = getInjectionAware().get(Fragment.class, null);
        if (!(obj instanceof RipsChatRoomFragment) || (ripsChatRoomFragment = (RipsChatRoomFragment) obj) == null || (window = ripsChatRoomFragment.getWindow()) == null) {
            window = ((Activity) getInjectionAware().get(FragmentActivity.class, null)).getWindow();
        }
        if (C1722330uoO.LIZJ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), Boolean.valueOf(this.mSessionInfo.getChatWallpaperSet()), this.mSessionInfo.getConversationId())) {
            C1727210uwG.LIZ((Context) getInjectionAware().get(Context.class, null), window);
        } else {
            C1727210uwG.LIZJ((Context) getInjectionAware().get(Context.class, null), window);
        }
    }

    public void addMentionText(AtCollectionType atCollectionType, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(atCollectionType, "atCollectionType");
    }

    public void urgeLeaveMsgClick4Fans(String title, String nickName, String uid) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    public void urgeLeaveMsgClick4GroupOwner(String title, String content, AtCollectionType type) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC577420Me1
    public void onReferenceMsg(Message message, String defaultInput, Map<String, String> map) {
        SubDraftTitleComponent subDraftTitleComponent;
        Intrinsics.checkNotNullParameter(defaultInput, "defaultInput");
        abortEditMsg(false);
        switchInput(4, true, false);
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.setFocusable(true);
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null) {
            searchableEditText2.setFocusableInTouchMode(true);
        }
        SearchableEditText searchableEditText3 = this.editText;
        if (searchableEditText3 != null) {
            searchableEditText3.requestFocus();
        }
        SearchableEditText searchableEditText4 = this.editText;
        if (searchableEditText4 != null) {
            searchableEditText4.LJIILL(defaultInput, "onReferenceMsg");
        }
        SearchableEditText searchableEditText5 = this.editText;
        if (searchableEditText5 != null) {
            searchableEditText5.setSelection(defaultInput.length());
        }
        if (message != null && (subDraftTitleComponent = this.subDraftTitleComponent) != null) {
            subDraftTitleComponent.LJJIIZ(message, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible
    public void showPopTip(AnchorType anchorType, String text, int i) {
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        Intrinsics.checkNotNullParameter(text, "text");
        DuxPopover.Builder builder = new DuxPopover.Builder((Activity) getInjectionAware().get(Activity.class, null));
        builder.setBubbleText(text);
        builder.setOutSideTouchable(true);
        builder.setAutoDismissDelayMillis(i);
        DuxPopover duxPopoverBuild = builder.build();
        int bubbledWidth = duxPopoverBuild.getBubbledWidth();
        int iLJIIIIZZ = duxPopoverBuild.LJIIIIZZ();
        int[] iArr = new int[2];
        int iDp2px = UnitUtils.dp2px(10.0d);
        View anchorByAnchorType = getAnchorByAnchorType(anchorType);
        if (anchorByAnchorType != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchorByAnchorType, iArr);
            int screenWidth = (ScreenUtils.getScreenWidth((Context) getInjectionAware().get(Context.class, null)) - iDp2px) - bubbledWidth;
            int i2 = iArr[0];
            int iDp2px2 = (iArr[1] - iLJIIIIZZ) - UnitUtils.dp2px(10.0d);
            if (i2 <= screenWidth) {
                screenWidth = i2;
            }
            duxPopoverBuild.LJIILL(((iArr[0] + (anchorByAnchorType.getMeasuredWidth() / 2)) - screenWidth) + UnitUtils.dp2px(3.5d), 48, screenWidth, iDp2px2, anchorByAnchorType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0195  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void switchInput(int r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI.switchInput(int, boolean, boolean):void");
    }

    private final SpannableString strAddDrawble(int i, int i2, String str, int i3) throws Resources.NotFoundException {
        SpannableString spannableString = new SpannableString(str);
        Drawable drawable = ((Context) getInjectionAware().get(Context.class, null)).getResources().getDrawable(i3);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2190708bO(drawable), i, i2, 33);
        return spannableString;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void jumpMentionInput(List<String> list, String content, boolean z, String str) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!getViewInstalled()) {
            return;
        }
        int i = 0;
        if (list != null && !list.isEmpty()) {
            try {
                List<String> listSplit = new Regex("(?<=\\{user\\})|(?=\\{user\\})").split(content, 0);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSplit) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    arrayList2.add(new Pair(Integer.valueOf(i), (String) obj2));
                    i = i2;
                }
                Map map = MapsKt__MapsKt.toMap(arrayList2);
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LJ = "InputUI-jumpMentionInput";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZJ = list;
                IMUserRepository.LJIILLIIL(userRequestParam, new ALambdaS2S2310000_34((InputUI) this, (List) arrayList, (List<String>) z, (boolean) "{user}", (String) map, (Map<Integer, String>) str, (String) 1));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.old3.inp6", "jumeninp", "java/lang/Exception", ProfileManager.VERSION);
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jumpMentionInput split error,content=");
                sb.append(content);
                sb.append(",e=");
                sb.append(e.getMessage());
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                return;
            }
        }
        switchInput(4, true, false);
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LIZJ(content);
        }
        if (z) {
            SearchableEditText searchableEditText2 = this.editText;
            if (searchableEditText2 != null) {
                searchableEditText2.requestFocus();
            }
            KeyboardUtils.openKeyboardImplicit(this.editText);
        }
    }

    public static /* synthetic */ void setActivated$default(InputUI inputUI, boolean z, boolean z2, int i, Object obj) throws Resources.NotFoundException {
        if (obj == null) {
            if ((i & 2) != 0) {
                z2 = false;
            }
            inputUI.setActivated(z, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setActivated");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible
    public void sendBigEmoji(View view, BaseEmoji baseEmoji, int i, int i2, Map<String, ? extends Object> map, String str) {
        getPanelApi().sendBigEmoji(view, baseEmoji, i, i2, map, str);
    }
}
