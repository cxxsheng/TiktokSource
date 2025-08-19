package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer;

import X.AbstractC1717750uh0;
import X.AbstractC1718440ui7;
import X.C0FF8;
import X.C1712650uYm;
import X.C1712990uZK;
import X.C1713430ua2;
import X.C1715910ue2;
import X.C1716740ufN;
import X.C1716830ufW;
import X.C1716840ufX;
import X.C1716850ufY;
import X.C1716940ufh;
import X.C1717040ufr;
import X.C1717130ug0;
import X.C1717200ug7;
import X.C1717210ug8;
import X.C1717220ug9;
import X.C1717460ugX;
import X.C1717490uga;
import X.C1717500ugb;
import X.C1717600ugl;
import X.C1717800uh5;
import X.C1717810uh6;
import X.C1718210uhk;
import X.C1718320uhv;
import X.C1718400ui3;
import X.C1718540uiH;
import X.C1718550uiI;
import X.C1718680uiV;
import X.C1718690uiW;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C1727210uwG;
import X.C1738380vEH;
import X.C1738420vEL;
import X.C1740710vI2;
import X.C1743950vNG;
import X.C1745020vOz;
import X.C1748700vUv;
import X.C1749930vWu;
import X.C1749990vX0;
import X.C1853250yDY;
import X.C1865690yXc;
import X.C1E66;
import X.C558270LoE;
import X.C558860LpB;
import X.C568870MCs;
import X.C568890MCu;
import X.C577350Mdu;
import X.C856603Gf;
import X.C969760bEZ;
import X.InterfaceC1717700ugv;
import X.InterfaceC1717710ugw;
import X.InterfaceC1717760uh1;
import X.InterfaceC1728110uxi;
import X.InterfaceC1734660v8H;
import X.InterfaceC1828400xZT;
import X.RunnableC1724800usN;
import X.ViewOnClickListenerC2154308Pi;
import X.ViewOnTouchListenerC1728920uz1;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS71S0100000_34;
import Y.AObjectS171S0100000_34;
import Y.ATListenerS640S0100000_34;
import Y.AUListenerS1S0102000_1;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.ABEnterpriseHintTextSetting;
import com.ss.android.ugc.aweme.im.abtest.ABFeaturePanelExp;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.IMRefInputDrawerBgFix;
import com.ss.android.ugc.aweme.im.abtest.IMSendMsgWithNlExp;
import com.ss.android.ugc.aweme.im.abtest.ImColorCardBugfixExp;
import com.ss.android.ugc.aweme.im.abtest.ImLongTouchScrollSwitchSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordBarNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.RefPanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.InputDraftSaveDelayExperiment;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMessageWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMessageWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editrecallmsg.RecallEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.editrecallmsg.RecallTextRewriteViewModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.DrawerConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputMobMonitor;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AudioIconApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentBarApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.InputExchangeImageWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.InputExchangeWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.sendmsgnl.SendMsgNlTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MentionServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OnlySeeOnceServiceLogic;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.consult.IMConsultViewModel;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.RecommendQuestion;
import com.ss.android.ugc.aweme.im.service.model.SearchAdQuestion;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS161S1200000_34;
import kotlin.jvm.internal.ALambdaS2S2310000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class InputDrawerUI extends NestedRipsUI<InputDrawerLogic, C1717490uga> implements InterfaceC1717700ugv, InputDrawerApi, TextWatcher {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1717810uh6 Companion;
    public static final int consultLargeImageSendBtnWidth;
    public static final int consultSmallImageSendBtnWidth;
    public static final int largeImageSendBtnWidth;
    public static final int smallImageSendBtnWidth;
    public final int BG_PRIMARY;
    public final Drawable DRAWABLE_INPUT_ZONE_BG;
    public final Drawable DRAWABLE_ORIGIN_ROOT_BG;
    public final MutableLiveData<Integer> _inputChannelClickStatus;
    public final ReadOnlyProperty aiCommonServiceLogic$delegate;
    public final ReadOnlyProperty albumQuickSendApi$delegate;
    public final ReadOnlyProperty audioApi$delegate;
    public final ReadOnlyProperty audioEntranceApi$delegate;
    public AudioRecordBarNew audioRecordBarNew;
    public final ReadOnlyProperty businessInfoServiceLogic$delegate;
    public final ReadOnlyProperty chatBottomApi$delegate;
    public final ReadOnlyProperty chatPadServiceLogic$delegate;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public final List<DrawerConfig<RipsUI<?, ?>>> config;
    public int curMarginStart;
    public final ReadOnlyProperty disableInputActionApi$delegate;
    public final DraftServiceManager draftApi;
    public SearchableEditText editText;
    public final ReadOnlyProperty editingMsgApi$delegate;
    public final ValueAnimator expandAnimation;
    public final MutableLiveData<C1717500ugb> exposureState;
    public final MutableLiveData<Boolean> hasLeftInWidgetLiveData;
    public int hintColorUnactivated;
    public final LiveData<Integer> inputChannelClickStatus;
    public C1718690uiW inputMonitor;
    public final MutableLiveData<C1717600ugl> inputViewReady;
    public View inputZone;
    public boolean isActivated;
    public LinearLayout leftInnerContainer;
    public LinearLayout leftOutContainer;
    public final InputPanelParams mInputPanelParams;
    public ViewOnClickListenerC2154308Pi mOnInputViewListener;
    public final ReadOnlyProperty mSendMsgServiceLogic$delegate;
    public final SessionInfo mSessionInfo;
    public final List<InterfaceC1717710ugw> mTextChangedListeners;
    public final ReadOnlyProperty mentionApi$delegate;
    public final ValueAnimator narrowAnimation;
    public long onCreateTs;
    public final ReadOnlyProperty onlySeeOnceApi$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final Map<DrawerConfig<RipsUI<?, ?>>, Integer> placeHolderIdMap;
    public final List<AbstractC1717750uh0> placeHolderInfoList;
    public final HashMap<Pair<String, Integer>, PriorityQueue<DrawerConfig<RipsUI<?, ?>>>> prioritySet;
    public final HashMap<Pair<String, Integer>, PriorityQueue<DrawerConfig<RipsUI<?, ?>>>> prioritySet2;
    public final ReadOnlyProperty quickReplyApi$delegate;
    public final ReadOnlyProperty recallEditApi$delegate;
    public final RecallTextRewriteViewModel recallTextRewriteViewModel;
    public final ReadOnlyProperty refMsgApi$delegate;
    public final ReadOnlyProperty refPanelApi$delegate;
    public int rightChannelContainerWidth;
    public LinearLayout rightInnerContainer;
    public LinearLayout rightOutContainer;
    public AutoRTLImageView sendBtn;
    public final ReadOnlyProperty sendMsgNlTipsApi$delegate;
    public final RunnableC1724800usN sendUserAction;
    public final ReadOnlyProperty silentApi$delegate;
    public final ReadOnlyProperty singleEnterChatRequestServiceLogic$delegate;
    public final MutableLiveData<C1717500ugb> tempLiveData;
    public int textColorUnactivated;
    public final Handler uiHandler;
    public View uiView;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI.generateDynamicPlaceHolderView()");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ac6;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final AudioRecordBarNew getAudioRecordBarNew() {
        return this.audioRecordBarNew;
    }

    public final List<DrawerConfig<RipsUI<?, ?>>> getConfig() {
        return this.config;
    }

    /* renamed from: getEditText, reason: collision with other method in class */
    public final SearchableEditText m868getEditText() {
        return this.editText;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public EditText getEditTextView() {
        return this.editText;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public MutableLiveData<C1717500ugb> getExposureState() {
        return this.exposureState;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public LiveData<Integer> getInputChannelClickStatus() {
        return this.inputChannelClickStatus;
    }

    public final C1718690uiW getInputMonitor() {
        return this.inputMonitor;
    }

    public final long getOnCreateTs() {
        return this.onCreateTs;
    }

    @Override // X.InterfaceC1717700ugv
    public List<AbstractC1717750uh0> getPlaceHolderInfoList() {
        return this.placeHolderInfoList;
    }

    @Override // X.InterfaceC1717700ugv
    public HashMap<Pair<String, Integer>, PriorityQueue<DrawerConfig<RipsUI<?, ?>>>> getPrioritySet() {
        return this.prioritySet;
    }

    public final AutoRTLImageView getSendBtn() {
        return this.sendBtn;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public Editable getEditText() {
        return curInput();
    }

    public final void justToEditingMode() {
        justShowAsLarge(this.sendBtn);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void requireEditFocus() {
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.requestFocus();
        }
    }

    private final Editable curInput() {
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            return searchableEditText.getText();
        }
        return null;
    }

    private final AudioUiApi getAudioApi() {
        return (AudioUiApi) this.audioApi$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final AudioIconApi getAudioEntranceApi() {
        return (AudioIconApi) this.audioEntranceApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final ChatBusinessServiceLogic getBusinessInfoServiceLogic() {
        return (ChatBusinessServiceLogic) this.businessInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[9]);
    }

    private final ChatPadServiceLogic getChatPadServiceLogic() {
        return (ChatPadServiceLogic) this.chatPadServiceLogic$delegate.getValue(this, $$delegatedProperties[19]);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[10]);
    }

    private final DisableInputActionApi getDisableInputActionApi() {
        return (DisableInputActionApi) this.disableInputActionApi$delegate.getValue(this, $$delegatedProperties[12]);
    }

    private final int getLargeSendBtnWidth() {
        if (this.mInputPanelParams.LIZ.isConsultChat()) {
            return consultLargeImageSendBtnWidth;
        }
        return largeImageSendBtnWidth;
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final RecallEditServiceLogic getRecallEditApi() {
        return (RecallEditServiceLogic) this.recallEditApi$delegate.getValue(this, $$delegatedProperties[17]);
    }

    private final RefPanelApi getRefPanelApi() {
        return (RefPanelApi) this.refPanelApi$delegate.getValue(this, $$delegatedProperties[21]);
    }

    private final SilentBarApi getSilentApi() {
        return (SilentBarApi) this.silentApi$delegate.getValue(this, $$delegatedProperties[11]);
    }

    private final AbsEnterChatRequestServiceLogic getSingleEnterChatRequestServiceLogic() {
        return (AbsEnterChatRequestServiceLogic) this.singleEnterChatRequestServiceLogic$delegate.getValue(this, $$delegatedProperties[15]);
    }

    private final int getSmallSendBtnWidth() {
        if (this.mInputPanelParams.LIZ.isConsultChat()) {
            return consultSmallImageSendBtnWidth;
        }
        return smallImageSendBtnWidth;
    }

    private final void refreshEnable() {
        SearchableEditText searchableEditText;
        if (!this.mInputPanelParams.LJ && (searchableEditText = this.editText) != null) {
            searchableEditText.setVisibility(8);
        }
    }

    public final AICommonServiceLogic getAiCommonServiceLogic() {
        return (AICommonServiceLogic) this.aiCommonServiceLogic$delegate.getValue(this, $$delegatedProperties[18]);
    }

    public final AlbumQuickSendApi getAlbumQuickSendApi() {
        return (AlbumQuickSendApi) this.albumQuickSendApi$delegate.getValue(this, $$delegatedProperties[16]);
    }

    public final ChatBottomApi getChatBottomApi() {
        return (ChatBottomApi) this.chatBottomApi$delegate.getValue(this, $$delegatedProperties[20]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public int getEditTextLength() {
        Editable editableCurInput = curInput();
        if (editableCurInput != null) {
            return editableCurInput.length();
        }
        return 0;
    }

    public final EditingMsgApi getEditingMsgApi() {
        return (EditingMsgApi) this.editingMsgApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final SendMsgServiceLogic getMSendMsgServiceLogic() {
        return (SendMsgServiceLogic) this.mSendMsgServiceLogic$delegate.getValue(this, $$delegatedProperties[8]);
    }

    public final MentionServiceLogic getMentionApi() {
        return (MentionServiceLogic) this.mentionApi$delegate.getValue(this, $$delegatedProperties[7]);
    }

    public final OnlySeeOnceServiceLogic getOnlySeeOnceApi() {
        return (OnlySeeOnceServiceLogic) this.onlySeeOnceApi$delegate.getValue(this, $$delegatedProperties[14]);
    }

    public final QuickReplyApi getQuickReplyApi() {
        return (QuickReplyApi) this.quickReplyApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final RefMsgApi getRefMsgApi() {
        return (RefMsgApi) this.refMsgApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final SendMsgNlTipsApi getSendMsgNlTipsApi() {
        return (SendMsgNlTipsApi) this.sendMsgNlTipsApi$delegate.getValue(this, $$delegatedProperties[13]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1717490uga initialState() {
        return new C1717490uga(null, 0, NitaOptAB.OPEN_ALL);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public boolean isSendClear() {
        SendMsgServiceLogic mSendMsgServiceLogic = getMSendMsgServiceLogic();
        if (mSendMsgServiceLogic != null) {
            return mSendMsgServiceLogic.f10468m;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        listenInputSilent();
        listenInputDisable();
    }

    private final void listenRecall() {
        RecallEditServiceLogic recallEditApi = getRecallEditApi();
        if (recallEditApi != null) {
            this.recallTextRewriteViewModel.Yk1((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), recallEditApi);
        }
    }

    private final void observeEnterChatResponse() {
        AbsEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic = getSingleEnterChatRequestServiceLogic();
        if (singleEnterChatRequestServiceLogic != null) {
            singleEnterChatRequestServiceLogic.LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 33));
        }
    }

    public final boolean audioViewStubInstalled() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.q92) == null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void checkAudioForbidden() {
        C1717490uga c1717490uga = (C1717490uga) getUiState().getValue();
        if (c1717490uga != null && c1717490uga.e == 5 && C1712650uYm.LIZ(this.mInputPanelParams)) {
            switchInput(4, false, false);
        }
    }

    public final void checkRootColor() {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.mSessionInfo.getFromHalfScreen()), this.mSessionInfo.getConversationId())) {
            adjustWallpaper();
        } else {
            resetToNoWallpaper();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void resetInputType() {
        C1717490uga c1717490uga = (C1717490uga) getUiState().getValue();
        if (c1717490uga == null || c1717490uga.e != 5) {
            onChannelSelected(null);
        }
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.clearFocus();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void setSendMsgWithNlMode() {
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.setImeOptions(4);
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null) {
            searchableEditText2.setRawInputType(1);
        }
    }

    private final boolean lastInputTypeIsVoice() {
        String str;
        Map<String, String> localExt;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId());
        if (conversationLJII != null && (localExt = conversationLJII.getLocalExt()) != null) {
            str = localExt.get("key_chat_input_status");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "5");
    }

    private final void listenAlbumQuickSend() {
        LiveData<List<MediaModel>> liveDataExposeState = getAlbumQuickSendApi().exposeState();
        if (liveDataExposeState != null) {
            liveDataExposeState.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 253)));
        }
    }

    private final void listenChatBGChange() {
        LiveData<C558270LoE> chatBgChange;
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 254)));
        }
    }

    private final void listenDraft() {
        MutableLiveData mutableLiveData;
        DraftServiceManager draftServiceManager = this.draftApi;
        if (draftServiceManager != null && (mutableLiveData = draftServiceManager.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 255)));
        }
    }

    private final void listenEditingMessageEvent() {
        getEditingMsgApi().editingMsgEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 256)));
    }

    private final void listenInputDisable() {
        DisableInputActionApi disableInputActionApi;
        LiveData<Boolean> liveDataExposeState;
        if (ABIMDisableActionExp.LIZ() && (disableInputActionApi = getDisableInputActionApi()) != null && (liveDataExposeState = disableInputActionApi.exposeState()) != null) {
            liveDataExposeState.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 257)));
        }
    }

    private final void listenInputSilent() {
        LiveData<C1718680uiV> liveDataExposeState = getSilentApi().exposeState();
        if (liveDataExposeState != null) {
            liveDataExposeState.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 258)));
        }
    }

    private final void listenQuickReplyEvent() {
        LiveData<C1717040ufr> liveDataExposeState = getQuickReplyApi().exposeState();
        if (liveDataExposeState != null) {
            liveDataExposeState.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 259)));
        }
    }

    private final void listenRefMessageEvent() {
        LiveData<C1716850ufY> liveDataRefMsgEvent = getRefMsgApi().refMsgEvent();
        if (liveDataRefMsgEvent != null) {
            liveDataRefMsgEvent.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 260)));
        }
    }

    private final void observeOtherInfoResponse() {
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        ChatBusinessServiceLogic businessInfoServiceLogic = getBusinessInfoServiceLogic();
        if (businessInfoServiceLogic != null && (mutableLiveData = businessInfoServiceLogic.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 261)));
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 34));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public int[] getInputViewLocation() {
        if (!getViewInstalled()) {
            IMLog2.LJIIL(IMModuleTag.InputDrawer, "chatListLogic getInputViewLocation but inputview not installed");
            return new int[]{0, 0};
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(getMyView(), iArr);
        return iArr;
    }

    public void handleDraftOnDestroy() {
        Editable text;
        List<C1717130ug0> mentionSpans;
        C1717210ug8 suggestMsgSpan;
        C1717200ug7 componentInfoSpan;
        DraftServiceManager draftServiceManager = this.draftApi;
        if (draftServiceManager != null) {
            SearchableEditText searchableEditText = this.editText;
            C1717220ug9 quickReplySpan = null;
            if (searchableEditText != null) {
                text = searchableEditText.getText();
            } else {
                text = null;
            }
            SearchableEditText searchableEditText2 = this.editText;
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
            }
            draftServiceManager.saveDraft(text, mentionSpans, suggestMsgSpan, componentInfoSpan, quickReplySpan);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void hide() {
        if (!getViewInstalled()) {
            return;
        }
        ViewExtensionKt.LJFF(getMyView());
        getRefMsgApi().clear(false);
        ChatBottomApi chatBottomApi = getChatBottomApi();
        if (chatBottomApi != null) {
            chatBottomApi.changeRefContainerVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onBootFinished() {
        super.onBootFinished();
        if (this.mSessionInfo.isInPadMode()) {
            ChatPadServiceLogic chatPadServiceLogic = getChatPadServiceLogic();
            if (chatPadServiceLogic != null) {
                chatPadServiceLogic.LJIJ(new ALambdaS918S0100000_34(this, 262));
            }
            ChatPadServiceLogic chatPadServiceLogic2 = getChatPadServiceLogic();
            if (chatPadServiceLogic2 != null) {
                chatPadServiceLogic2.LJIIZILJ(new ALambdaS865S0100000_34(this, 278));
            }
        }
        if (IMSendMsgWithNlExp.LIZIZ()) {
            setSendMsgWithNlMode();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        this.narrowAnimation.removeAllListeners();
        this.narrowAnimation.removeAllUpdateListeners();
        this.expandAnimation.removeAllListeners();
        this.expandAnimation.removeAllUpdateListeners();
        this.mTextChangedListeners.clear();
        QmiHandler.removeMessages2(this.uiHandler, 100);
        handleDraftOnDestroy();
        EventBusWrapper.unregister(this);
        InputMobMonitor.LIZ();
    }

    public final void showInputKeyboard() {
        if (KeyboardHelper.Companion.getKeyboardHeight() == 0) {
            SearchableEditText searchableEditText = this.editText;
            if (searchableEditText != null) {
                searchableEditText.requestFocus();
            }
            SearchableEditText searchableEditText2 = this.editText;
            if (searchableEditText2 != null) {
                C1749930vWu.LJI(0, searchableEditText2);
                return;
            }
            return;
        }
        getPanelApi().switchPanel(-2, "switchInput2", false);
    }

    private final void adjustWallpaper() {
        LiveData<C568890MCu> refPanelShowLiveData;
        C568890MCu value;
        LiveData<C568890MCu> refPanelShowLiveData2;
        C568890MCu value2;
        View view = this.uiView;
        boolean z = false;
        if (view != null) {
            view.setBackgroundColor(0);
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            View view2 = this.inputZone;
            if (view2 != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                C1716940ufh c1716940ufh = InputUI.Companion;
                Context context = (Context) getInjectionAware().get(Context.class, null);
                RefPanelApi refPanelApi = getRefPanelApi();
                if (refPanelApi != null && (refPanelShowLiveData2 = refPanelApi.getRefPanelShowLiveData()) != null && (value2 = refPanelShowLiveData2.getValue()) != null && value2.LIZ) {
                    z = true;
                }
                c1716940ufh.getClass();
                gradientDrawable.setColor(C1716940ufh.LIZIZ(context, z));
                gradientDrawable.setCornerRadius(ABIMExperienceOptPart1.LJIIL());
                view2.setBackground(gradientDrawable);
                return;
            }
            return;
        }
        View view3 = this.inputZone;
        if (view3 == null) {
            return;
        }
        C1716940ufh c1716940ufh2 = InputUI.Companion;
        RefPanelApi refPanelApi2 = getRefPanelApi();
        if (refPanelApi2 != null && (refPanelShowLiveData = refPanelApi2.getRefPanelShowLiveData()) != null && (value = refPanelShowLiveData.getValue()) != null && value.LIZ) {
            z = true;
        }
        c1716940ufh2.getClass();
        view3.setBackgroundResource(C1716940ufh.LIZ(z));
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

    private final void resetToNoWallpaper() {
        View view;
        View view2;
        int i;
        View view3 = this.uiView;
        if (view3 != null) {
            if (C1720520ulT.LIZJ) {
                i = C1720520ulT.LIZLLL;
            } else {
                i = this.BG_PRIMARY;
            }
            view3.setBackgroundColor(i);
        }
        View view4 = this.uiView;
        if (view4 != null) {
            view4.setBackground(this.DRAWABLE_ORIGIN_ROOT_BG);
        }
        if (!ABIMExperienceOptPart1.LJIILJJIL() && (view = this.uiView) != null) {
            if (ImColorCardBugfixExp.LIZ() && (view2 = this.uiView) != null) {
                BubbleSkinHelper.LIZ.getClass();
                view2.setBackground(BubbleSkinHelper.LIZJ());
            }
            BubbleSkinHelper bubbleSkinHelper = BubbleSkinHelper.LIZ;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable background = view.getBackground();
            bubbleSkinHelper.getClass();
            BubbleSkinHelper.LIZIZ(context, background, "input");
        }
        View view5 = this.inputZone;
        if (view5 != null) {
            view5.setBackground(this.DRAWABLE_INPUT_ZONE_BG);
        }
    }

    private final void updateSendButtonImage() {
        boolean z;
        AlbumQuickSendApi albumQuickSendApi;
        LiveData<List<MediaModel>> liveDataExposeState;
        List<MediaModel> value;
        String str;
        AutoRTLImageView autoRTLImageView = this.sendBtn;
        if (autoRTLImageView != null) {
            autoRTLImageView.setImageResource(R.drawable.im_ic_airplane);
        }
        OnlySeeOnceServiceLogic onlySeeOnceApi = getOnlySeeOnceApi();
        boolean z2 = true;
        if (onlySeeOnceApi != null && onlySeeOnceApi.LJIILLIIL()) {
            z = true;
        } else {
            z = false;
        }
        setSendBtnBg(z);
        AutoRTLImageView autoRTLImageView2 = this.sendBtn;
        if (autoRTLImageView2 != null) {
            C1717490uga c1717490uga = (C1717490uga) getUiState().getValue();
            if ((c1717490uga == null || (str = c1717490uga.b) == null || str.length() == 0) && ((albumQuickSendApi = getAlbumQuickSendApi()) == null || (liveDataExposeState = albumQuickSendApi.exposeState()) == null || (value = liveDataExposeState.getValue()) == null || value.isEmpty())) {
                z2 = false;
            }
            autoRTLImageView2.setEnabled(z2);
        }
    }

    public void bindRelatedWidget() {
        RefMessageWidgetUI refMessageWidgetUI = new RefMessageWidgetUI(getRipsContext());
        linkToParent(refMessageWidgetUI);
        getRipsContext().bindInternal(refMessageWidgetUI, R.id.tgu, RefMessageWidgetUI.class, RefMessageWidgetLogic.class, C1716850ufY.class);
        EditingMessageWidgetUI editingMessageWidgetUI = new EditingMessageWidgetUI(getRipsContext());
        linkToParent(editingMessageWidgetUI);
        getRipsContext().bindInternal(editingMessageWidgetUI, R.id.him, EditingMessageWidgetUI.class, EditingMessageWidgetLogic.class, C1716840ufX.class);
        InputExchangeWidgetUI inputExchangeWidgetUI = new InputExchangeWidgetUI(getRipsContext());
        linkToParent(inputExchangeWidgetUI);
        getRipsContext().bindInternal(inputExchangeWidgetUI, R.id.lxl, InputExchangeWidgetUI.class, InputExchangeImageWidgetLogic.class, C969760bEZ.class);
        QuickReplyWidgetUI quickReplyWidgetUI = new QuickReplyWidgetUI(getRipsContext());
        linkToParent(quickReplyWidgetUI);
        getRipsContext().bindInternal(quickReplyWidgetUI, R.id.ia__res_0x7f0a39bc, QuickReplyWidgetUI.class, QuickReplyWidgetLogic.class, C1717040ufr.class);
    }

    public boolean checkSelfShow() {
        C1718680uiV value;
        DisableInputActionApi disableInputActionApi;
        LiveData<Boolean> liveDataExposeState;
        C1718680uiV value2;
        boolean z = false;
        if (ABIMDisableActionExp.LIZ()) {
            LiveData<C1718680uiV> liveDataExposeState2 = getSilentApi().exposeState();
            if ((liveDataExposeState2 == null || (value2 = liveDataExposeState2.getValue()) == null || !value2.a) && ((disableInputActionApi = getDisableInputActionApi()) == null || (liveDataExposeState = disableInputActionApi.exposeState()) == null || !Intrinsics.areEqual(liveDataExposeState.getValue(), Boolean.TRUE))) {
                return true;
            }
            return false;
        }
        LiveData<C1718680uiV> liveDataExposeState3 = getSilentApi().exposeState();
        if (liveDataExposeState3 != null && (value = liveDataExposeState3.getValue()) != null && value.a) {
            z = true;
        }
        return !z;
    }

    public void handleMsgSaveDraft() {
        Editable text;
        List<C1717130ug0> mentionSpans;
        C1717210ug8 suggestMsgSpan;
        C1717200ug7 componentInfoSpan;
        InputMobMonitor.LIZJ("saveDraft");
        DraftServiceManager draftServiceManager = this.draftApi;
        if (draftServiceManager != null) {
            SearchableEditText searchableEditText = this.editText;
            C1717220ug9 quickReplySpan = null;
            if (searchableEditText != null) {
                text = searchableEditText.getText();
            } else {
                text = null;
            }
            SearchableEditText searchableEditText2 = this.editText;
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
            }
            draftServiceManager.saveDraft(text, mentionSpans, suggestMsgSpan, componentInfoSpan, quickReplySpan);
        }
        InputMobMonitor.LIZLLL("saveDraft");
    }

    public final void notifyDraftWidget() {
        if (((Boolean) InputDraftSaveDelayExperiment.LIZ.getValue()).booleanValue()) {
            if (this.mSessionInfo.isInPadMode()) {
                QmiHandler.removeMessages2(this.uiHandler, 100);
                Message messageObtainMessage = this.uiHandler.obtainMessage(100);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                this.uiHandler.sendMessageDelayed(messageObtainMessage, 2000L);
                return;
            }
            return;
        }
        QmiHandler.removeMessages2(this.uiHandler, 100);
        Message messageObtainMessage2 = this.uiHandler.obtainMessage(100);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage2, "obtainMessage(...)");
        this.uiHandler.sendMessageDelayed(messageObtainMessage2, 500L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void show() {
        IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show():viewInstalled:");
        sb.append(getViewInstalled());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!getViewInstalled()) {
            IMLog2.LJIIJ(iMModuleTag, "ripsContext.installRipsUI", null);
            getRipsContext().LIZLLL(getClass());
            return;
        }
        IMLog2.LJIIJ(iMModuleTag, "myView.setVisibilityVisible()", null);
        ViewExtensionKt.LJI(getMyView());
        ChatBottomApi chatBottomApi = getChatBottomApi();
        if (chatBottomApi == null) {
            return;
        }
        chatBottomApi.changeRefContainerVisibility(0);
    }

    public final void onChatRoomInfoReady() {
        Lazy lazy = ABFeaturePanelExp.LIZ;
        if (!ABFeaturePanelExp.LIZIZ(this.mSessionInfo)) {
            return;
        }
        if (this.config != null) {
            for (Map.Entry<Pair<String, Integer>, PriorityQueue<DrawerConfig<RipsUI<?, ?>>>> entry : this.prioritySet2.entrySet()) {
                IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getClass().getSimpleName());
                sb.append("#judgingShow():");
                sb.append(entry.getKey());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Iterator<DrawerConfig<RipsUI<?, ?>>> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    C1E66 c1e66LIZJ = it.next().LIZJ();
                    Intrinsics.checkNotNull(c1e66LIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ChannelApi");
                    ((InterfaceC1717760uh1) c1e66LIZJ).onChatInfoReady(this.mSessionInfo);
                }
            }
            return;
        }
        Iterator<Map.Entry<Pair<String, Integer>, PriorityQueue<DrawerConfig<RipsUI<?, ?>>>>> it2 = getPrioritySet().entrySet().iterator();
        while (it2.hasNext()) {
            Iterator<DrawerConfig<RipsUI<?, ?>>> it3 = it2.next().getValue().iterator();
            while (it3.hasNext()) {
                C1E66 c1e66LIZJ2 = it3.next().LIZJ();
                Intrinsics.checkNotNull(c1e66LIZJ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ChannelApi");
                ((InterfaceC1717760uh1) c1e66LIZJ2).onChatInfoReady(this.mSessionInfo);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        this.onCreateTs = System.currentTimeMillis();
        C1718690uiW c1718690uiW = new C1718690uiW(this.mSessionInfo);
        c1718690uiW.LJ = ImPerfMonitor.LJJ(this.mSessionInfo.getConversationId());
        c1718690uiW.LIZJ = System.currentTimeMillis();
        this.inputMonitor = c1718690uiW;
        IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate-new: ");
        sb.append(this.onCreateTs);
        IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
        super.onCreate();
        List<DrawerConfig<RipsUI<?, ?>>> list = this.config;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (DrawerConfig<RipsUI<?, ?>> drawerConfig : list) {
                this.placeHolderIdMap.put(drawerConfig, Integer.valueOf(drawerConfig.e.LIZJ));
                if (this.prioritySet2.get(new Pair(drawerConfig.e.LIZ(), Integer.valueOf(drawerConfig.e.LIZ))) == null) {
                    this.prioritySet2.put(new Pair<>(drawerConfig.e.LIZ(), Integer.valueOf(drawerConfig.e.LIZ)), new PriorityQueue<>());
                }
                PriorityQueue<DrawerConfig<RipsUI<?, ?>>> priorityQueue = this.prioritySet2.get(new Pair(drawerConfig.e.LIZ(), Integer.valueOf(drawerConfig.e.LIZ)));
                Intrinsics.checkNotNull(priorityQueue);
                arrayList.add(Boolean.valueOf(priorityQueue.offer(drawerConfig)));
            }
        }
        attach(new ALambdaS865S0100000_34(this, 279));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1717490uga provideInitialState() {
        String string;
        String queryMsg;
        int i;
        C1716740ufN c1716740ufN;
        CharSequence charSequence;
        DraftServiceManager draftServiceManager = this.draftApi;
        Integer num = null;
        if (draftServiceManager != null && (c1716740ufN = draftServiceManager.e) != null && (charSequence = c1716740ufN.LIZ) != null) {
            string = charSequence.toString();
        } else {
            string = null;
        }
        RecommendQuestion recommendQuestion = this.mSessionInfo.getRecommendQuestion();
        if (recommendQuestion == null || (queryMsg = recommendQuestion.getQuestion()) == null) {
            SearchAdQuestion searchAdQuestion = this.mSessionInfo.getSearchAdQuestion();
            if (searchAdQuestion != null) {
                queryMsg = searchAdQuestion.getQueryMsg();
            } else {
                queryMsg = null;
            }
        }
        if (!IMExtensionsKt.isNonNullOrEmpty(string)) {
            string = queryMsg;
        }
        if (lastInputTypeIsVoice() && (string == null || string.length() == 0)) {
            i = 5;
        } else {
            i = 4;
        }
        C1717490uga c1717490uga = new C1717490uga(string, i, 109);
        this.tempLiveData.setValue(new C1717500ugb(c1717490uga.e, c1717490uga.b, c1717490uga.a, false, num, 4));
        getExposureState().setValue(this.tempLiveData.getValue());
        IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#provideInitialState()：");
        sb.append(this);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return c1717490uga;
    }

    /* JADX WARN: Type inference failed for: r0v44, types: [X.0uh6] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputDrawerUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputDrawerUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InputDrawerUI.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InputDrawerUI.class, "editingMsgApi", "getEditingMsgApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/EditingMsgApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InputDrawerUI.class, "quickReplyApi", "getQuickReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickreply/QuickReplyApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InputDrawerUI.class, "audioEntranceApi", "getAudioEntranceApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/AudioIconApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InputDrawerUI.class, "audioApi", "getAudioApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/audio/api/AudioUiApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InputDrawerUI.class, "mentionApi", "getMentionApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/MentionServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InputDrawerUI.class, "mSendMsgServiceLogic", "getMSendMsgServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/sendmsg/SendMsgServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InputDrawerUI.class, "businessInfoServiceLogic", "getBusinessInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InputDrawerUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InputDrawerUI.class, "silentApi", "getSilentApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/silent/SilentBarApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InputDrawerUI.class, "disableInputActionApi", "getDisableInputActionApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/DisableInputActionApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InputDrawerUI.class, "sendMsgNlTipsApi", "getSendMsgNlTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/sendmsgnl/SendMsgNlTipsApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InputDrawerUI.class, "onlySeeOnceApi", "getOnlySeeOnceApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/OnlySeeOnceServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InputDrawerUI.class, "singleEnterChatRequestServiceLogic", "getSingleEnterChatRequestServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(InputDrawerUI.class, "albumQuickSendApi", "getAlbumQuickSendApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(InputDrawerUI.class, "recallEditApi", "getRecallEditApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editrecallmsg/RecallEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(InputDrawerUI.class, "aiCommonServiceLogic", "getAiCommonServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/AICommonServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(InputDrawerUI.class, "chatPadServiceLogic", "getChatPadServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatPadServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(InputDrawerUI.class, "chatBottomApi", "getChatBottomApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/ChatBottomApi;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(InputDrawerUI.class, "refPanelApi", "getRefPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/RefPanelApi;", 0);
        Reflection.property1(propertyReference1Impl22);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22};
        Companion = new Object() { // from class: X.0uh6
        };
        consultSmallImageSendBtnWidth = 48;
        consultLargeImageSendBtnWidth = 66;
        smallImageSendBtnWidth = 44;
        largeImageSendBtnWidth = 62;
    }

    public final void prioritySetLineCheck() {
        boolean z;
        Map map = null;
        boolean z2 = false;
        if (this.config != null) {
            z = false;
            for (Map.Entry<Pair<String, Integer>, PriorityQueue<DrawerConfig<RipsUI<?, ?>>>> entry : this.prioritySet2.entrySet()) {
                Pair<String, Integer> key = entry.getKey();
                String first = key.getFirst();
                key.getSecond().intValue();
                IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getClass().getSimpleName());
                sb.append("#judgingShow():");
                sb.append(entry.getKey());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), map);
                Iterator<DrawerConfig<RipsUI<?, ?>>> it = entry.getValue().iterator();
                boolean z3 = false;
                while (it.hasNext()) {
                    DrawerConfig<RipsUI<?, ?>> next = it.next();
                    C1E66 c1e66LIZJ = next.LIZJ();
                    Intrinsics.checkNotNull(c1e66LIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ChannelApi");
                    InterfaceC1717760uh1 interfaceC1717760uh1 = (InterfaceC1717760uh1) c1e66LIZJ;
                    if (z3) {
                        interfaceC1717760uh1.gone();
                    } else if (interfaceC1717760uh1.canSelfShow()) {
                        interfaceC1717760uh1.visible(z2);
                        if (Intrinsics.areEqual(first, "left_in")) {
                            z = true;
                        }
                        IMModuleTag iMModuleTag2 = IMModuleTag.InputDrawer;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("apHasShow 遇到");
                        sb2.append(interfaceC1717760uh1);
                        sb2.append(" 时触发，位置：");
                        sb2.append(entry.getKey());
                        sb2.append(",优先级为");
                        sb2.append(next.e.LIZIZ);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        z3 = true;
                    } else {
                        interfaceC1717760uh1.gone();
                    }
                    map = null;
                    z2 = false;
                }
            }
        } else {
            z = false;
            for (Map.Entry<Pair<String, Integer>, PriorityQueue<DrawerConfig<RipsUI<?, ?>>>> entry2 : getPrioritySet().entrySet()) {
                Pair<String, Integer> key2 = entry2.getKey();
                String first2 = key2.getFirst();
                key2.getSecond().intValue();
                IMModuleTag iMModuleTag3 = IMModuleTag.InputDrawer;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(getClass().getSimpleName());
                sb3.append("#judgingShow():");
                sb3.append(entry2.getKey());
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                Iterator<DrawerConfig<RipsUI<?, ?>>> it2 = entry2.getValue().iterator();
                boolean z4 = false;
                while (it2.hasNext()) {
                    DrawerConfig<RipsUI<?, ?>> next2 = it2.next();
                    C1E66 c1e66LIZJ2 = next2.LIZJ();
                    Intrinsics.checkNotNull(c1e66LIZJ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ChannelApi");
                    InterfaceC1717760uh1 interfaceC1717760uh12 = (InterfaceC1717760uh1) c1e66LIZJ2;
                    if (z4) {
                        interfaceC1717760uh12.gone();
                    } else if (interfaceC1717760uh12.canSelfShow()) {
                        interfaceC1717760uh12.visible(false);
                        if (Intrinsics.areEqual(first2, "left_in")) {
                            z = true;
                        }
                        IMModuleTag iMModuleTag4 = IMModuleTag.InputDrawer;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("apHasShow 遇到");
                        sb4.append(interfaceC1717760uh12);
                        sb4.append(" 时触发，位置：");
                        sb4.append(entry2.getKey());
                        sb4.append(",优先级为");
                        sb4.append(next2.e.LIZIZ);
                        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                        z4 = true;
                    } else {
                        interfaceC1717760uh12.gone();
                    }
                }
            }
        }
        this.hasLeftInWidgetLiveData.setValue(Boolean.valueOf(z));
    }

    public final void setAudioRecordBarNew(AudioRecordBarNew audioRecordBarNew) {
        this.audioRecordBarNew = audioRecordBarNew;
    }

    public final void setEditText(SearchableEditText searchableEditText) {
        this.editText = searchableEditText;
    }

    public final void setInputMonitor(C1718690uiW c1718690uiW) {
        this.inputMonitor = c1718690uiW;
    }

    public final void setOnCreateTs(long j) {
        this.onCreateTs = j;
    }

    public final void setSendBtn(AutoRTLImageView autoRTLImageView) {
        this.sendBtn = autoRTLImageView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public void addInputText(String str) {
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LIZJ(str);
        }
    }

    public final void expendToEditingMode(boolean z) {
        animationExpand(this.sendBtn, z);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void setOnInputViewListener(ViewOnClickListenerC2154308Pi listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mOnInputViewListener = listener;
    }

    private final void addTextWatcher(InterfaceC1717710ugw interfaceC1717710ugw) {
        if (this.mTextChangedListeners.contains(interfaceC1717710ugw)) {
            return;
        }
        this.mTextChangedListeners.add(interfaceC1717710ugw);
    }

    private final View generatePlaceHolderView(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(-2, -2));
        return frameLayout;
    }

    private final void setupAutoFocus(final View view) {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ugk
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                }
                Handler handler = this.getHandler();
                final InputDrawerUI inputDrawerUI = this;
                handler.postDelayed(new Runnable() { // from class: X.0ugj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (inputDrawerUI.mSessionInfo.getAutoFocus()) {
                            InputDrawerUI inputDrawerUI2 = inputDrawerUI;
                            if (inputDrawerUI2.mInputPanelParams.LJ) {
                                SearchableEditText searchableEditTextM868getEditText = inputDrawerUI2.m868getEditText();
                                if (searchableEditTextM868getEditText != null) {
                                    searchableEditTextM868getEditText.requestFocus();
                                }
                                KeyboardUtils.openKeyboardImplicit(inputDrawerUI.m868getEditText());
                            }
                        }
                    }
                }, 500L);
            }
        };
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void addEmojiText(String emojiText) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LIZIZ(emojiText);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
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
        addTextWatcher(listener);
    }

    public final int getLargeSendBtnWidthPx(AutoRTLImageView autoRTLImageView) {
        return (int) UIUtils.dip2Px(autoRTLImageView.getContext(), getLargeSendBtnWidth());
    }

    public final int getSmallSendBtnWidthPx(AutoRTLImageView autoRTLImageView) {
        return (int) UIUtils.dip2Px(autoRTLImageView.getContext(), getSmallSendBtnWidth());
    }

    public final void justShowAsLarge(AutoRTLImageView autoRTLImageView) {
        if (autoRTLImageView == null) {
            return;
        }
        IndicatorExternalsKt.LIZ(autoRTLImageView, getLargeSendBtnWidthPx(autoRTLImageView));
        ViewExtensionKt.LJI(autoRTLImageView);
    }

    @Subscribe
    public final void onEvent(C1715910ue2 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        clearInputMayHint(null);
        addSuggestMsg(event.LIZ, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void removeMentionText(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LJIILIIL(uid);
        }
    }

    private final void bindSendBtnForEditText(SearchableEditText searchableEditText) {
        final C1718210uhk c1718210uhk = new C1718210uhk(this.mInputPanelParams);
        if (searchableEditText != null) {
            searchableEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0ugs
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (i != 4) {
                        return false;
                    }
                    CharSequence text = textView.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (text.length() > 0 && !C1866920yZb.LIZ(textView.getContext())) {
                        InputDrawerUI inputDrawerUI = this.a;
                        Intrinsics.checkNotNull(textView);
                        inputDrawerUI.onChannelClick(textView, c1718210uhk);
                    }
                    return true;
                }
            });
        }
    }

    private final void sendBtnLongClickChooseOnceView(final View view) {
        final ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1;
        if (view != null) {
            if (ImLongTouchScrollSwitchSetting.LIZ()) {
                AutoRTLImageView autoRTLImageView = this.sendBtn;
                Intrinsics.checkNotNull(autoRTLImageView);
                viewOnTouchListenerC1728920uz1 = new ViewOnTouchListenerC1728920uz1(autoRTLImageView);
            } else {
                viewOnTouchListenerC1728920uz1 = null;
                if (view == null) {
                    return;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.0uh7
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC1717820uh7.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(ViewOnLongClickListenerC1717820uh7 viewOnLongClickListenerC1717820uh7, View view2) {
                    OnlySeeOnceServiceLogic onlySeeOnceApi;
                    IMUser singleChatFromUser;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC1717820uh7.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.dra6.InputDrawerUI$sendBtnLongClickChooseOnceView$1", "com_ss_android_ugc_aweme_im_business_chat_feature_input_drawer_InputDrawerUI$sendBtnLongClickChooseOnceView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (!viewOnLongClickListenerC1717820uh7.a.getEditingMsgApi().isEditing() && !ConversationExtKt.LLJJJ(viewOnLongClickListenerC1717820uh7.a.mInputPanelParams.LIZ) && (onlySeeOnceApi = viewOnLongClickListenerC1717820uh7.a.getOnlySeeOnceApi()) != null) {
                        Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
                        if (ImTextOnceViewShowExperiment.LIZ(onlySeeOnceApi.f.isGroupChat()) && !C0FQE.LIZIZ().isUserEnterprise() && !CommonExtKt.LJJIFFI(viewOnLongClickListenerC1717820uh7.a.mInputPanelParams.LIZ) && (viewOnLongClickListenerC1717820uh7.a.mInputPanelParams.LIZ.isGroupChat() || ((singleChatFromUser = viewOnLongClickListenerC1717820uh7.a.mInputPanelParams.LIZ.getSingleChatFromUser()) != null && singleChatFromUser.getFollowStatus() == 2))) {
                            OnlySeeOnceServiceLogic onlySeeOnceApi2 = viewOnLongClickListenerC1717820uh7.a.getOnlySeeOnceApi();
                            if (onlySeeOnceApi2 != null) {
                                Context context = view.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                Intrinsics.checkNotNull(view2);
                                ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz12 = viewOnTouchListenerC1728920uz1;
                                final View view3 = view;
                                final InputDrawerUI inputDrawerUI = viewOnLongClickListenerC1717820uh7.a;
                                onlySeeOnceApi2.LJIIZILJ(context, view2, viewOnTouchListenerC1728920uz12, new InterfaceC568770MCi() { // from class: X.0uh8
                                    @Override // X.InterfaceC568770MCi
                                    public final void LIZ(View clickedView) {
                                        boolean z;
                                        LiveData<List<MediaModel>> liveDataExposeState;
                                        List<MediaModel> value;
                                        Intrinsics.checkNotNullParameter(clickedView, "clickedView");
                                        if (C1866920yZb.LIZ(view3.getContext())) {
                                            return;
                                        }
                                        if (clickedView.getId() == R.id.k_r_res_0x7f0a4cc8) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        AlbumQuickSendApi albumQuickSendApi = inputDrawerUI.getAlbumQuickSendApi();
                                        if (albumQuickSendApi != null && (liveDataExposeState = albumQuickSendApi.exposeState()) != null && (value = liveDataExposeState.getValue()) != null && !value.isEmpty()) {
                                            AlbumQuickSendApi albumQuickSendApi2 = inputDrawerUI.getAlbumQuickSendApi();
                                            if (albumQuickSendApi2 != null) {
                                                albumQuickSendApi2.sendImage((Context) inputDrawerUI.getInjectionAware().get(Context.class, null), false, z);
                                                return;
                                            }
                                            return;
                                        }
                                        inputDrawerUI.sendMsg(z);
                                    }
                                });
                            }
                            AhaUtil.Companion.getClass();
                            Hardware.LIZ.vibrate().getClass();
                            C559490LqC.LIZIZ(25L);
                        }
                    }
                    if (Boolean.FALSE != null) {
                        return false;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void appendText(String appendText) {
        Editable text;
        Intrinsics.checkNotNullParameter(appendText, "appendText");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.append(appendText);
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null && (text = searchableEditText2.getText()) != null) {
            text.append((CharSequence) appendText);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void onChannelSelected(AbstractC1718440ui7 abstractC1718440ui7) {
        int iLIZLLL;
        InputDrawerLogic inputDrawerLogic = (InputDrawerLogic) getLogic();
        if (abstractC1718440ui7 != null) {
            iLIZLLL = abstractC1718440ui7.LIZLLL();
        } else {
            iLIZLLL = -2;
        }
        inputDrawerLogic.setSelectedChannel(iLIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void onKeyEvent(KeyEvent event) {
        SearchableEditText searchableEditText;
        Intrinsics.checkNotNullParameter(event, "event");
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null && !searchableEditText2.LJIIJJI() && (searchableEditText = this.editText) != null) {
            searchableEditText.dispatchKeyEvent(event);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserUpdate(C1853250yDY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.mSessionInfo.isSingleChat()) {
            updateHint$default(this, null, 1, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void removeMentionText(AtCollectionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LJIIL(type);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void setInputText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LJIILL(text, "setInputText");
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null) {
            searchableEditText2.setSelection(text.length());
        }
    }

    private final void updateBg(int i) {
        float fLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.a3t);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        if (ABIMExperienceOptPart1.LJFF()) {
            fLIZ = ABIMExperienceOptPart1.LJIIL();
        } else {
            AhaUtil.Companion.getClass();
            fLIZ = C1865690yXc.LIZ(24.0f);
        }
        gradientDrawable.setCornerRadius(fLIZ);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
    }

    public final void changeViewByInputString(String str) {
        boolean z;
        C1717490uga c1717490uga = (C1717490uga) getUiState().getValue();
        if (c1717490uga != null) {
            z = c1717490uga.g;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(getEditingMsgApi().isEditing());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inputString changed:【");
        sb.append(str);
        sb.append((char) 12305);
        checkSendBtnBy$default(this, str, boolValueOf, false, StringBuilderCache.release(sb), z, 4, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void clearInputMayHint(String str) {
        String str2;
        SearchableEditText searchableEditText;
        C1717490uga c1717490uga = (C1717490uga) getUiState().getValue();
        if (c1717490uga != null && (str2 = c1717490uga.b) != null && str2.length() != 0 && (searchableEditText = this.editText) != null) {
            searchableEditText.LJIILL("", "clearInputMayHint");
        }
        updateHint(str);
    }

    public final View getAnchorByAnchorType(AnchorType anchorType) {
        AbsWidgetUI absWidgetUI;
        AbsWidgetUI absWidgetUI2;
        int i = C1717460ugX.LIZIZ[anchorType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return this.sendBtn;
            }
            RipsUI<?, ?> ripsUIFindInstalledComponent = findInstalledComponent(3);
            if (!(ripsUIFindInstalledComponent instanceof AbsWidgetUI) || (absWidgetUI2 = (AbsWidgetUI) ripsUIFindInstalledComponent) == null) {
                return null;
            }
            return absWidgetUI2.getThisView();
        }
        RipsUI<?, ?> ripsUIFindInstalledComponent2 = findInstalledComponent(7);
        if (!(ripsUIFindInstalledComponent2 instanceof AbsWidgetUI) || (absWidgetUI = (AbsWidgetUI) ripsUIFindInstalledComponent2) == null) {
            return null;
        }
        return absWidgetUI.getThisView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void sendMsg(boolean z) {
        Editable text;
        List<C1717130ug0> mentionSpans;
        C1717210ug8 suggestMsgSpan;
        C1717200ug7 componentInfoSpan;
        InputDrawerLogic inputDrawerLogic = (InputDrawerLogic) getLogic();
        SearchableEditText searchableEditText = this.editText;
        C1717220ug9 quickReplySpan = null;
        if (searchableEditText != null) {
            text = searchableEditText.getText();
        } else {
            text = null;
        }
        SearchableEditText searchableEditText2 = this.editText;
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
        }
        inputDrawerLogic.onSendMessageBtnClick(text, mentionSpans, suggestMsgSpan, componentInfoSpan, quickReplySpan, z);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void setInputDrawerBGColor(int i) {
        if (C568870MCs.LIZ) {
            if (((Boolean) IMRefInputDrawerBgFix.LIZ.getValue()).booleanValue()) {
                if (!getViewInstalled()) {
                    return;
                }
                updateBg(i);
                return;
            }
            updateBg(i);
        }
    }

    public final void setupSendButton(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        AutoRTLImageView autoRTLImageView = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jdf);
        this.sendBtn = autoRTLImageView;
        sendBtnLongClickChooseOnceView(autoRTLImageView);
        AutoRTLImageView autoRTLImageView2 = this.sendBtn;
        if (autoRTLImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView2, new ACListenerS71S0100000_34(this, 17));
        }
    }

    private final void setSendBtnBg(boolean z) {
        if (z) {
            if (this.mInputPanelParams.LIZ.isConsultChat()) {
                AutoRTLImageView autoRTLImageView = this.sendBtn;
                if (autoRTLImageView != null) {
                    autoRTLImageView.setBackgroundResource(R.drawable.im_bg_consult_send_once_view_message_button);
                    return;
                }
                return;
            }
            AutoRTLImageView autoRTLImageView2 = this.sendBtn;
            if (autoRTLImageView2 == null) {
                return;
            }
            autoRTLImageView2.setBackgroundResource(R.drawable.im_bg_send_once_view_message_button2);
            return;
        }
        if (this.mInputPanelParams.LIZ.isConsultChat()) {
            AutoRTLImageView autoRTLImageView3 = this.sendBtn;
            if (autoRTLImageView3 == null) {
                return;
            }
            autoRTLImageView3.setBackgroundResource(R.drawable.im_bg_consult_send_message_button);
            return;
        }
        AutoRTLImageView autoRTLImageView4 = this.sendBtn;
        if (autoRTLImageView4 == null) {
            return;
        }
        autoRTLImageView4.setBackgroundResource(R.drawable.im_bg_send_message_button2);
    }

    @Override // X.InterfaceC1717700ugv
    public void bind(DrawerConfig<RipsUI<?, ?>> drawerConfig) {
        Intrinsics.checkNotNullParameter(drawerConfig, "drawerConfig");
        getPlaceHolderInfoList().add(drawerConfig.e);
        Pair<String, Integer> pair = TuplesKt.to(drawerConfig.e.LIZ(), Integer.valueOf(drawerConfig.e.LIZ));
        if (getPrioritySet().get(pair) == null) {
            getPrioritySet().put(pair, new PriorityQueue<>());
        }
        PriorityQueue<DrawerConfig<RipsUI<?, ?>>> priorityQueue = getPrioritySet().get(pair);
        Intrinsics.checkNotNull(priorityQueue);
        priorityQueue.offer(drawerConfig);
    }

    public final void ensureAudioViewStubInstall(Function1<? super AudioRecordBarNew, Unit> function1) {
        AudioRecordBarNew audioRecordBarNew;
        LiveData liveDataLIZIZ;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.q92);
        if (viewStub != null) {
            View viewInflate = viewStub.inflate();
            if (viewInflate instanceof AudioRecordBarNew) {
                audioRecordBarNew = (AudioRecordBarNew) viewInflate;
            } else {
                audioRecordBarNew = null;
            }
            this.audioRecordBarNew = audioRecordBarNew;
            if (audioRecordBarNew != null) {
                audioRecordBarNew.setStateViewNew(getAudioApi());
                LiveData<C1718320uhv> liveDataExposeState = getAudioEntranceApi().exposeState();
                if (liveDataExposeState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(liveDataExposeState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI$ensureAudioViewStubInstall$1$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C1718320uhv) obj).a;
                    }
                })) != null) {
                    liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(audioRecordBarNew, 252)));
                }
            }
            function1.invoke(this.audioRecordBarNew);
            return;
        }
        function1.invoke(this.audioRecordBarNew);
    }

    public void onRoomStateChanged(ChatRoomState chatroomState) {
        int i;
        DisableInputActionApi disableInputActionApi;
        LiveData<Boolean> liveDataExposeState;
        Intrinsics.checkNotNullParameter(chatroomState, "chatroomState");
        int i2 = 8;
        if (C1717460ugX.LIZ[chatroomState.ordinal()] == 1) {
            i = 0;
        } else {
            getRefMsgApi().clear(true);
            getEditingMsgApi().clear(false);
            i = 8;
        }
        if (!ABIMDisableActionExp.LIZ() || (disableInputActionApi = getDisableInputActionApi()) == null || (liveDataExposeState = disableInputActionApi.exposeState()) == null || !Intrinsics.areEqual(liveDataExposeState.getValue(), Boolean.TRUE)) {
            i2 = i;
        }
        getMyView().setVisibility(i2);
        ChatBottomApi chatBottomApi = getChatBottomApi();
        if (chatBottomApi != null) {
            chatBottomApi.changeRefContainerVisibility(i2);
        }
    }

    public final void setEditButtonImage(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AutoRTLImageView autoRTLImageView = this.sendBtn;
        if (autoRTLImageView != null) {
            ViewGroup.LayoutParams layoutParams = autoRTLImageView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.width = getSmallSendBtnWidthPx(autoRTLImageView);
                    marginLayoutParams.setMarginStart(0);
                }
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, marginLayoutParams);
        }
        if (z) {
            AutoRTLImageView autoRTLImageView2 = this.sendBtn;
            if ((autoRTLImageView2 instanceof AutoRTLImageView) && autoRTLImageView2 != null) {
                autoRTLImageView2.setImageResource(R.drawable.__res_0x7f08284d);
            }
            AutoRTLImageView autoRTLImageView3 = this.sendBtn;
            if ((autoRTLImageView3 instanceof AutoRTLImageView) && autoRTLImageView3 != null) {
                autoRTLImageView3.setBackgroundResource(0);
            }
            AutoRTLImageView autoRTLImageView4 = this.sendBtn;
            if (autoRTLImageView4 != null) {
                autoRTLImageView4.setEnabled(true);
            }
        } else {
            AutoRTLImageView autoRTLImageView5 = this.sendBtn;
            if ((autoRTLImageView5 instanceof AutoRTLImageView) && autoRTLImageView5 != null) {
                autoRTLImageView5.setImageResource(R.drawable.__res_0x7f08284e);
            }
            AutoRTLImageView autoRTLImageView6 = this.sendBtn;
            if ((autoRTLImageView6 instanceof AutoRTLImageView) && autoRTLImageView6 != null) {
                autoRTLImageView6.setBackgroundResource(0);
            }
            AutoRTLImageView autoRTLImageView7 = this.sendBtn;
            if (autoRTLImageView7 != null) {
                autoRTLImageView7.setEnabled(false);
            }
        }
        AutoRTLImageView autoRTLImageView8 = this.sendBtn;
        if (autoRTLImageView8 != null) {
            autoRTLImageView8.setAlpha(1.0f);
        }
    }

    public final void updateHint(String str) {
        String str2;
        if (IMExperienceOpt.LIZ(10)) {
            str2 = "\u2006";
        } else {
            str2 = "";
        }
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            if (str == null || str.length() == 0) {
                if (this.mSessionInfo.isThreadChat()) {
                    str = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114270);
                } else if (C1748700vUv.LJIILJJIL(this.mSessionInfo.getSingleChatFromUser())) {
                    str = ((C1718400ui3) ABEnterpriseHintTextSetting.LIZIZ.getValue()).LIZIZ();
                } else {
                    str = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11426d);
                }
                Intrinsics.checkNotNull(str);
            }
            sb.append(str);
            searchableEditText.setHint(StringBuilderCache.release(sb));
        }
    }

    private final void setupEditTextView(View view) {
        String draftContent;
        SearchableEditText searchableEditText = (SearchableEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.msg_et);
        searchableEditText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06069a));
        Long lValueOf = null;
        updateHint$default(this, null, 1, null);
        searchableEditText.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060699));
        if (!ImInputDrawerExp.LIZ(Integer.valueOf(this.mSessionInfo.getChatType()))) {
            Intrinsics.checkNotNull(searchableEditText);
            C1743950vNG.LIZ(searchableEditText);
        }
        bindSendBtnForEditText(searchableEditText);
        final SendMsgServiceLogic mSendMsgServiceLogic = getMSendMsgServiceLogic();
        if (mSendMsgServiceLogic != null) {
            Intrinsics.checkNotNull(searchableEditText);
            if (C1716830ufW.LIZ) {
                mSendMsgServiceLogic.l.LIZ(searchableEditText);
                searchableEditText.setTextContextMenuListener(new InterfaceC1828400xZT() { // from class: X.0ufd
                    @Override // X.InterfaceC1828400xZT
                    public final void LIZ(boolean z) {
                        if (z) {
                            mSendMsgServiceLogic.i.appendLogExtras(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("paste_input", ProfileManager.VERSION)));
                        }
                    }
                });
                SessionInfo sessionInfo = mSendMsgServiceLogic.i;
                Pair[] pairArr = new Pair[3];
                Conversation conversation = (Conversation) mSendMsgServiceLogic.k.getValue();
                if (conversation != null) {
                    draftContent = conversation.getDraftContent();
                } else {
                    draftContent = null;
                }
                pairArr[0] = TuplesKt.to("has_draft", C1749990vX0.LJ(Integer.valueOf(StringUtilKt.isNotNullOrEmpty(draftContent) ? 1 : 0)));
                pairArr[1] = TuplesKt.to("con_session_id", C1749990vX0.LJ(mSendMsgServiceLogic.i.getSessionPageId()));
                Conversation conversation2 = (Conversation) mSendMsgServiceLogic.k.getValue();
                if (conversation2 != null) {
                    lValueOf = Long.valueOf(conversation2.getConversationShortId());
                }
                pairArr[2] = TuplesKt.to("conv_short_id", C1749990vX0.LJ(lValueOf));
                sessionInfo.appendLogExtras(MapsKt__MapsKt.mapOf(pairArr));
            }
        }
        searchableEditText.addTextChangedListener(this);
        this.editText = searchableEditText;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void addRecallWithLengthCheck(String str) {
        Editable text;
        if (this.editText != null) {
            TextContent textContent = (TextContent) GsonUtil.LJ(TextContent.class, str);
            if (textContent != null && textContent.getText() != null) {
                SearchableEditText searchableEditText = this.editText;
                if (searchableEditText != null && searchableEditText.getText() != null) {
                    SearchableEditText searchableEditText2 = this.editText;
                    if (searchableEditText2 != null) {
                        text = searchableEditText2.getText();
                    } else {
                        text = null;
                    }
                    Intrinsics.checkNotNull(text);
                    if (text.length() + textContent.getText().length() > Constants.LIZIZ) {
                        C1745020vOz.LIZIZ((Context) getInjectionAware().get(Context.class, null), R.string.__res_0x7f11442a, 0, 12);
                        return;
                    }
                }
                ArrayList<RichTextInfo> richTextInfos = textContent.getRichTextInfos();
                if (richTextInfos == null) {
                    richTextInfos = new ArrayList<>();
                }
                if (textContent.getRichTextInfos() != null && (!richTextInfos.isEmpty())) {
                    SearchableEditText searchableEditText3 = this.editText;
                    if (searchableEditText3 != null) {
                        String text2 = textContent.getText();
                        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                        searchableEditText3.LJII(text2, richTextInfos);
                    }
                } else {
                    SearchableEditText searchableEditText4 = this.editText;
                    if (searchableEditText4 != null) {
                        String text3 = textContent.getText();
                        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                        searchableEditText4.LJIIIIZZ(text3);
                    }
                }
            }
            SearchableEditText searchableEditText5 = this.editText;
            if (searchableEditText5 != null) {
                searchableEditText5.LJIIJ("add_recall_emoji", new ALambdaS865S0100000_34(this, 275));
                return;
            }
            return;
        }
        IMLog2.LIZJ(IMModuleTag.InputDrawer, "editText = null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        Map<String, C1738420vEL> map;
        C1738420vEL c1738420vEL;
        String strWj;
        InputMobMonitor.LIZJ("after");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<T> it = this.mTextChangedListeners.iterator();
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
            interfaceC1717710ugw.afterTextChanged(editable);
            InputMobMonitor.LIZLLL(strRelease);
        }
        C1738380vEH c1738380vEH = InputMobMonitor.LIZ;
        C1738380vEH c1738380vEH2 = InputMobMonitor.LIZ;
        if (c1738380vEH2 != null && (map = c1738380vEH2.LIZJ) != null && (c1738420vEL = map.get("after")) != null) {
            c1738420vEL.LIZJ += System.nanoTime() - c1738420vEL.LIZIZ;
            c1738420vEL.LIZIZ = System.nanoTime();
        }
        ((InputDrawerLogic) getLogic()).afterTextChanged(editable, AFLambdaS332S0000000_34.get$arr$(348), new ALambdaS559S0200000_34(this, editable, 21));
        refreshEnable();
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("text change time cost, afterTextChanged , time : ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append("ms");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, com.ss.android.ugc.aweme.rips.RipsUI<?, ?>] */
    /* JADX WARN: Type inference failed for: r0v32 */
    public final RipsUI<?, ?> findInstalledComponent(int i) {
        Object next;
        ?? LIZJ;
        Object next2;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List<DrawerConfig<RipsUI<?, ?>>> list = this.config;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DrawerConfig) obj).LIZJ().getViewInstalled()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    C1E66 c1e66LIZJ = ((DrawerConfig) next2).LIZJ();
                    Intrinsics.checkNotNull(c1e66LIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ChannelApi");
                    if (((InterfaceC1717760uh1) c1e66LIZJ).exposureChannel().LIZLLL() == i) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            DrawerConfig drawerConfig = (DrawerConfig) next2;
            if (drawerConfig == null) {
                return null;
            }
            return drawerConfig.LIZJ();
        }
        Iterator<Map.Entry<Pair<String, Integer>, PriorityQueue<DrawerConfig<RipsUI<?, ?>>>>> it2 = getPrioritySet().entrySet().iterator();
        while (it2.hasNext()) {
            Iterator<T> it3 = it2.next().getValue().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    C1E66 c1e66LIZJ2 = ((DrawerConfig) next).LIZJ();
                    Intrinsics.checkNotNull(c1e66LIZJ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ChannelApi");
                    if (((InterfaceC1717760uh1) c1e66LIZJ2).exposureChannel().LIZLLL() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            DrawerConfig drawerConfig2 = (DrawerConfig) next;
            if (drawerConfig2 != null) {
                LIZJ = drawerConfig2.LIZJ();
            } else {
                LIZJ = 0;
            }
            objectRef.element = LIZJ;
            if (LIZJ != 0) {
                return LIZJ;
            }
        }
        return (RipsUI) objectRef.element;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) throws Throwable {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        Intrinsics.checkNotNull(viewOnCreateView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup = (ViewGroup) viewOnCreateView;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.mSessionInfo.getChatType()))) {
            NitaPreloader nitaPreloader = NitaPreloader.LIZIZ;
            String conversationId = this.mSessionInfo.getConversationId();
            nitaPreloader.getClass();
            View view = (View) NitaPreloader.LJIIIZ((Activity) getInjectionAware().get(Activity.class, null), R.layout.__res_0x7f0d1ac5, (ViewGroup) viewOnCreateView, "chat_room_input_drawer", conversationId).getFirst();
            IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreateView: preloadView=");
            sb.append(view);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            viewGroup.addView(view, 0);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ac5, parent, false);
            IMLog2.LJIIJ(IMModuleTag.InputDrawer, "onCreateView: normal load", null);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 0);
        }
        checkRootColor();
        this.inputZone = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.a3t);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.oo1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.leftOutContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.ooq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.leftInnerContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.v_w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.rightInnerContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.v_7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.rightOutContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        List<DrawerConfig<RipsUI<?, ?>>> list = this.config;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                DrawerConfig drawerConfig = (DrawerConfig) it.next();
                AbstractC1717750uh0 abstractC1717750uh0 = drawerConfig.e;
                if (abstractC1717750uh0 instanceof C1718550uiI) {
                    linearLayout2 = this.leftOutContainer;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("leftOutContainer");
                        linearLayout2 = null;
                    }
                } else if (abstractC1717750uh0 instanceof C1717800uh5) {
                    linearLayout2 = this.leftInnerContainer;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("leftInnerContainer");
                        linearLayout2 = null;
                    }
                } else if (abstractC1717750uh0 instanceof C1718540uiH) {
                    linearLayout2 = this.rightInnerContainer;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rightInnerContainer");
                        linearLayout2 = null;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                generateDynamicPlaceHolderView(linearLayout2, drawerConfig.e.LIZJ);
                arrayList.add(Unit.INSTANCE);
            }
        }
        List<AbstractC1717750uh0> placeHolderInfoList = getPlaceHolderInfoList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(placeHolderInfoList, 10));
        for (AbstractC1717750uh0 abstractC1717750uh02 : placeHolderInfoList) {
            if (abstractC1717750uh02 instanceof C1718550uiI) {
                linearLayout = this.leftOutContainer;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftOutContainer");
                    linearLayout = null;
                }
            } else if (abstractC1717750uh02 instanceof C1717800uh5) {
                linearLayout = this.leftInnerContainer;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftInnerContainer");
                    linearLayout = null;
                }
            } else if (abstractC1717750uh02 instanceof C1718540uiH) {
                linearLayout = this.rightInnerContainer;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightInnerContainer");
                    linearLayout = null;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            generateDynamicPlaceHolderView(linearLayout, abstractC1717750uh02.LIZJ);
            arrayList2.add(Unit.INSTANCE);
        }
        this.uiView = viewOnCreateView;
        listenDraft();
        listenChatBGChange();
        this.hasLeftInWidgetLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 263)));
        View view2 = this.uiView;
        Intrinsics.checkNotNull(view2);
        return view2;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        NextLiveData<C1712990uZK> nextLiveDataYk1;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        EventBusWrapper.register(this);
        setupEditTextView(myView);
        setupSendButton(myView);
        listenRecall();
        listenAlbumQuickSend();
        observeOtherInfoResponse();
        setupAutoFocus(myView);
        listenRefMessageEvent();
        listenEditingMessageEvent();
        listenQuickReplyEvent();
        checkAutoOpenKeyboard();
        observeEnterChatResponse();
        LinearLayout linearLayout = null;
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1717490uga) obj).b;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 267)));
        getExposureState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 268)));
        IMConsultViewModel iMConsultViewModelLIZJ = C1713430ua2.LIZJ((Fragment) getInjectionAware().get(Fragment.class, null));
        if (iMConsultViewModelLIZJ != null && (nextLiveDataYk1 = iMConsultViewModelLIZJ.Yk1()) != null) {
            nextLiveDataYk1.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 269)));
        }
        RipsLiveDataDslKt.LIZLLL(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI.onViewCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717490uga) obj).a);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI.onViewCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717490uga) obj).e);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI.onViewCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1717490uga) obj).f;
            }
        }, (AnonymousClass8) new Function3<Integer, Integer, Integer, Triple<? extends Integer, ? extends Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI.onViewCreated.8
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Triple<? extends Integer, ? extends Integer, ? extends Integer> invoke(Integer num, Integer num2, Integer num3) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                return new Triple<>(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), num3);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 270)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI.onViewCreated.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717490uga) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 264)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI.onViewCreated.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717490uga) obj).e);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C856603Gf(new ALambdaS918S0100000_34(this, 266)));
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchableEditText, new ACListenerS42S0100000_4(this, 314));
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(searchableEditText2, new ATListenerS640S0100000_34(this, 10));
        }
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0ufx
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                ((InputDrawerLogic) this.a.getLogic()).panelChanged(i);
                SendMsgServiceLogic mSendMsgServiceLogic = this.a.getMSendMsgServiceLogic();
                if (mSendMsgServiceLogic != null) {
                    mSendMsgServiceLogic.LJIJJ(i);
                }
            }
        });
        IMLog2.LJIIL(IMModuleTag.InputDrawer, "onViewCreated-new,time cost: " + (System.currentTimeMillis() - this.onCreateTs));
        LinearLayout linearLayout2 = this.rightOutContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightOutContainer");
        } else {
            linearLayout = linearLayout2;
        }
        TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.0ugz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InputDrawerUI inputDrawerUI = this.a;
                LinearLayout linearLayout3 = inputDrawerUI.rightOutContainer;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightOutContainer");
                    linearLayout3 = null;
                }
                inputDrawerUI.rightChannelContainerWidth = linearLayout3.getWidth();
            }
        });
        C1718690uiW c1718690uiW = this.inputMonitor;
        if (c1718690uiW != null) {
            c1718690uiW.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public boolean addMentionText(AtCollectionType atCollectionType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(atCollectionType, "atCollectionType");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            return searchableEditText.LJ(atCollectionType, map);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void addSuggestMsg(SuggestMsg suggestMsg, Long l) {
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            searchableEditText.LJIIIZ(suggestMsg, l);
        }
    }

    private final void generateDynamicPlaceHolderView(ViewGroup viewGroup, int i) {
        if (viewGroup == null) {
            return;
        }
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewGeneratePlaceHolderView = generatePlaceHolderView(context);
        android_view_View_fork_by_sceneContext_setId(viewGeneratePlaceHolderView, i);
        viewGroup.addView(viewGeneratePlaceHolderView);
    }

    public final boolean animationGone(final AutoRTLImageView autoRTLImageView, final Function0<Unit> afterAnimation) {
        Intrinsics.checkNotNullParameter(afterAnimation, "afterAnimation");
        if (autoRTLImageView == null || autoRTLImageView.getVisibility() == 8) {
            return false;
        }
        if (this.narrowAnimation.isRunning()) {
            return true;
        }
        if (this.expandAnimation.isRunning()) {
            this.expandAnimation.cancel();
        }
        TimonTransmit.android_view_View_post(autoRTLImageView, new Runnable() { // from class: X.0ugr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int width;
                final AutoRTLImageView autoRTLImageView2 = autoRTLImageView;
                InputDrawerUI inputDrawerUI = this;
                final Function0<Unit> function0 = afterAnimation;
                int smallSendBtnWidthPx = inputDrawerUI.getSmallSendBtnWidthPx(autoRTLImageView2);
                int largeSendBtnWidthPx = inputDrawerUI.getLargeSendBtnWidthPx(autoRTLImageView2);
                if (autoRTLImageView2.getWidth() != 0) {
                    if (autoRTLImageView2.getWidth() < smallSendBtnWidthPx) {
                        width = smallSendBtnWidthPx;
                    } else {
                        width = autoRTLImageView2.getWidth();
                    }
                } else {
                    width = largeSendBtnWidthPx;
                }
                IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gone from ");
                sb.append(width);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                autoRTLImageView2.getAlpha();
                DuxUnitExtensionKt.dp2px(-44.0f);
                ViewGroup.LayoutParams layoutParams = autoRTLImageView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart();
                LinearLayout linearLayout = inputDrawerUI.rightOutContainer;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightOutContainer");
                    linearLayout = null;
                }
                linearLayout.getWidth();
                ValueAnimator valueAnimator = inputDrawerUI.narrowAnimation;
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.removeAllListeners();
                long j = (r4 / (largeSendBtnWidthPx - smallSendBtnWidthPx)) * 100;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("largeWidth=");
                sb2.append(largeSendBtnWidthPx);
                sb2.append(", curWidth=");
                sb2.append(width);
                sb2.append(", smallWidth=");
                sb2.append(smallSendBtnWidthPx);
                sb2.append("duration=");
                sb2.append(j);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                valueAnimator.setDuration(j);
                valueAnimator.addUpdateListener(new AUListenerS1S0102000_1(width, width - smallSendBtnWidthPx, (Object) autoRTLImageView2, 13));
                Intrinsics.checkNotNull(valueAnimator);
                TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.0ugy
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        final AutoRTLImageView autoRTLImageView3 = autoRTLImageView2;
                        TimonTransmit.android_view_View_post(autoRTLImageView3, new Runnable() { // from class: X.0uh2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewExtensionKt.LJFF(autoRTLImageView3);
                            }
                        });
                        function0.invoke();
                    }
                });
                inputDrawerUI.narrowAnimation.start();
            }
        });
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void onChannelClick(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numValueOf = null;
        if (abstractC1718440ui7 != null) {
            IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onChannelClick(),channel:");
            sb.append(abstractC1718440ui7);
            sb.append(",channelType=");
            sb.append(abstractC1718440ui7.LIZLLL());
            sb.append(",isSelect=");
            sb.append(abstractC1718440ui7.LIZIZ);
            sb.append(", isActive=");
            sb.append(abstractC1718440ui7.LIZJ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (IMSendMsgWithNlExp.LIZ() && abstractC1718440ui7.LIZLLL() == 6) {
                sendMsg(false);
            } else {
                SendMsgServiceLogic mSendMsgServiceLogic = getMSendMsgServiceLogic();
                if (mSendMsgServiceLogic != null) {
                    mSendMsgServiceLogic.onChannelClick(abstractC1718440ui7.LIZLLL());
                }
            }
        }
        ViewOnClickListenerC2154308Pi viewOnClickListenerC2154308Pi = this.mOnInputViewListener;
        if (viewOnClickListenerC2154308Pi != null) {
            Intrinsics.checkNotNull(viewOnClickListenerC2154308Pi);
            viewOnClickListenerC2154308Pi.onClick(view);
        }
        MutableLiveData<Integer> mutableLiveData = this._inputChannelClickStatus;
        if (abstractC1718440ui7 != null) {
            numValueOf = Integer.valueOf(abstractC1718440ui7.LIZLLL());
        }
        mutableLiveData.setValue(numValueOf);
    }

    public final void setActivated(boolean z, boolean z2) {
        Window window;
        RipsChatRoomFragment ripsChatRoomFragment;
        if (this.isActivated == z && !z2) {
            return;
        }
        this.isActivated = z;
        checkRootColor();
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = this.hintColorUnactivated;
            if (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 == 0) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f060699);
                this.hintColorUnactivated = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            }
            searchableEditText.setHintTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        SearchableEditText searchableEditText2 = this.editText;
        if (searchableEditText2 != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = this.textColorUnactivated;
            if (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 == 0) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f06069a);
                this.textColorUnactivated = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
            }
            searchableEditText2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        }
        SearchableEditText searchableEditText3 = this.editText;
        if (searchableEditText3 != null) {
            searchableEditText3.setSelected(z);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean animationExpand(final AutoRTLImageView autoRTLImageView, final boolean z) {
        final int width;
        AlbumQuickSendApi albumQuickSendApi;
        LiveData<List<MediaModel>> liveDataExposeState;
        List<MediaModel> value;
        TextView textView;
        if (autoRTLImageView == 0) {
            return false;
        }
        if (autoRTLImageView.getVisibility() == 0 && autoRTLImageView.getWidth() == getLargeSendBtnWidthPx(autoRTLImageView)) {
            IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("animationExpand():visible:");
            sb.append(autoRTLImageView.getVisibility());
            sb.append(",expandAnimation.isRunning=");
            sb.append(this.expandAnimation.isRunning());
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return false;
        }
        if (this.expandAnimation.isRunning()) {
            return true;
        }
        if (this.narrowAnimation.isRunning()) {
            this.narrowAnimation.cancel();
        }
        int smallSendBtnWidthPx = getSmallSendBtnWidthPx(autoRTLImageView);
        int largeSendBtnWidthPx = getLargeSendBtnWidthPx(autoRTLImageView);
        if (autoRTLImageView.getWidth() != 0) {
            width = autoRTLImageView.getWidth();
        } else {
            width = smallSendBtnWidthPx;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.InputDrawer;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("animationExpand,smallWidth=");
        sb2.append(smallSendBtnWidthPx);
        sb2.append(", largeWidth=");
        sb2.append(largeSendBtnWidthPx);
        sb2.append(", so curWidth=");
        sb2.append(width);
        sb2.append(", while btn.with = ");
        sb2.append(autoRTLImageView.getWidth());
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        if ((autoRTLImageView instanceof DmtTextView) && (textView = (TextView) autoRTLImageView) != null) {
            textView.setText("发送");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("expend from ");
        sb3.append(width);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
        Editable editableCurInput = curInput();
        if (editableCurInput != null && editableCurInput.length() == 0 && (albumQuickSendApi = getAlbumQuickSendApi()) != null && (liveDataExposeState = albumQuickSendApi.exposeState()) != null && (value = liveDataExposeState.getValue()) != null) {
            value.isEmpty();
        }
        autoRTLImageView.getAlpha();
        if (z) {
            ViewExtensionKt.LJI(autoRTLImageView);
        } else {
            ViewExtensionKt.LJFF(autoRTLImageView);
        }
        LinearLayout linearLayout = this.rightOutContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightOutContainer");
            linearLayout = null;
        }
        linearLayout.getWidth();
        if (this.expandAnimation.isRunning()) {
            return true;
        }
        ValueAnimator valueAnimator = this.expandAnimation;
        valueAnimator.removeAllListeners();
        valueAnimator.removeAllUpdateListeners();
        final int i = largeSendBtnWidthPx - width;
        long j = (i / (largeSendBtnWidthPx - smallSendBtnWidthPx)) * 150;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("largeWidth=");
        sb4.append(largeSendBtnWidthPx);
        sb4.append(", curWidth=");
        sb4.append(width);
        sb4.append(", smallWidth=");
        sb4.append(smallSendBtnWidthPx);
        sb4.append("duration=");
        sb4.append(j);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
        valueAnimator.setDuration(j);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.03ZT
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                AutoRTLImageView autoRTLImageView2;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = width + (i * ((Float) animatedValue).floatValue());
                ViewGroup.LayoutParams layoutParams = autoRTLImageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) fFloatValue;
                }
                if (z && (autoRTLImageView2 = autoRTLImageView) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView2, layoutParams);
                }
            }
        });
        this.expandAnimation.start();
        IMLog2.LJIIJ(iMModuleTag2, "animationExpand():anim start()", null);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public boolean addMentionText(String nickname, String uid, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(uid, "uid");
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText == null) {
            return false;
        }
        return searchableEditText.LIZLLL(0, nickname, uid, map);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void showPopTip(final AnchorType anchorType, final String text, final int i) {
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        Intrinsics.checkNotNullParameter(text, "text");
        getHandler().postDelayed(new Runnable() { // from class: X.0uhD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxPopover.Builder builder = new DuxPopover.Builder((Activity) this.a.getInjectionAware().get(Activity.class, null));
                builder.setBubbleText(text);
                builder.setOutSideTouchable(true);
                builder.setAutoDismissDelayMillis(i);
                DuxPopover duxPopoverBuild = builder.build();
                int bubbledWidth = duxPopoverBuild.getBubbledWidth();
                int iLJIIIIZZ = duxPopoverBuild.LJIIIIZZ();
                int[] iArr = new int[2];
                int iDp2px = UnitUtils.dp2px(10.0d);
                View anchorByAnchorType = this.a.getAnchorByAnchorType(anchorType);
                if (anchorByAnchorType != null) {
                    InputDrawerUI inputDrawerUI = this.a;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchorByAnchorType, iArr);
                    int screenWidth = (ScreenUtils.getScreenWidth((Context) inputDrawerUI.getInjectionAware().get(Context.class, null)) - iDp2px) - bubbledWidth;
                    int i2 = iArr[0];
                    int iDp2px2 = (iArr[1] - iLJIIIIZZ) - UnitUtils.dp2px(10.0d);
                    if (i2 <= screenWidth) {
                        screenWidth = i2;
                    }
                    duxPopoverBuild.LJIILL(((iArr[0] + (anchorByAnchorType.getMeasuredWidth() / 2)) - screenWidth) + UnitUtils.dp2px(3.5d), 48, screenWidth, iDp2px2, anchorByAnchorType);
                }
            }
        }, 200L);
    }

    private final void addTextMayRich(String str, ArrayList<RichTextInfo> arrayList, String str2) {
        Editable text;
        if (str != null && str.length() != 0) {
            if (arrayList != null && !arrayList.isEmpty()) {
                SearchableEditText searchableEditText = this.editText;
                if (searchableEditText != null) {
                    Intrinsics.checkNotNull(arrayList);
                    searchableEditText.LJII(str, arrayList);
                }
            } else {
                SearchableEditText searchableEditText2 = this.editText;
                if (searchableEditText2 != null) {
                    searchableEditText2.LJIILL(str, "addTextMayRich");
                }
                SearchableEditText searchableEditText3 = this.editText;
                if (searchableEditText3 != null && (text = searchableEditText3.getText()) != null) {
                    Selection.setSelection(text, text.length());
                }
            }
            SearchableEditText searchableEditText4 = this.editText;
            if (searchableEditText4 != null) {
                TimonTransmit.android_view_View_post(searchableEditText4, new Runnable() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI.addTextMayRich.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchableEditText searchableEditTextM868getEditText = InputDrawerUI.this.m868getEditText();
                        if (searchableEditTextM868getEditText != null) {
                            searchableEditTextM868getEditText.LJIIJ("addTextMayRich_emoji", new ALambdaS865S0100000_34(InputDrawerUI.this, 276));
                        }
                    }
                });
                return;
            }
            return;
        }
        SearchableEditText searchableEditText5 = this.editText;
        if (searchableEditText5 != null) {
            searchableEditText5.setText((CharSequence) null);
        }
        updateHint(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
    public void switchInput(int i, boolean z, boolean z2) {
        Editable text;
        InterfaceC1717760uh1 interfaceC1717760uh1;
        AbstractC1718440ui7 abstractC1718440ui7ExposureChannel;
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            text = searchableEditText.getText();
        } else {
            text = null;
        }
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (i == 5 && zIsEmpty) {
            if (!z2) {
                C1E66 c1e66FindInstalledComponent = findInstalledComponent(5);
                if (!(c1e66FindInstalledComponent instanceof InterfaceC1717760uh1) || (interfaceC1717760uh1 = (InterfaceC1717760uh1) c1e66FindInstalledComponent) == null || (abstractC1718440ui7ExposureChannel = interfaceC1717760uh1.exposureChannel()) == null || !abstractC1718440ui7ExposureChannel.LJII((Context) getInjectionAware().get(Context.class, null), null)) {
                    return;
                }
            }
            ((InputDrawerLogic) getLogic()).changeCurInput(i);
            getPanelApi().switchPanel(-1, "switchInput", false);
            return;
        }
        ((InputDrawerLogic) getLogic()).changeCurInput(i);
        if (!z) {
            return;
        }
        showInputKeyboard();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InputDrawerUI(InterfaceC1728110uxi ripsContext, List<DrawerConfig<RipsUI<?, ?>>> list, DisplayTiming displayTiming) {
        Drawable drawable;
        Drawable drawableLJI;
        DisplayTiming displayTiming2 = displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.High, displayTiming2 == null ? DisplayTiming.WithFirstFrame : displayTiming2);
        this.config = list;
        this.placeHolderInfoList = new ArrayList();
        this.prioritySet = new HashMap<>();
        this.placeHolderIdMap = new LinkedHashMap();
        this.prioritySet2 = new HashMap<>();
        this.narrowAnimation = ObjectAnimator.ofFloat(0.0f, 1.0f);
        this.expandAnimation = ObjectAnimator.ofFloat(0.0f, 1.0f);
        this.mInputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.mSessionInfo = sessionInfo;
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJI(this, ChatRoomRootUIApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.refMsgApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.editingMsgApi$delegate = getInjectionAware().LJIIIZ(this, EditingMsgApi.class, null);
        this.quickReplyApi$delegate = getInjectionAware().LJIIIZ(this, QuickReplyApi.class, null);
        this.audioEntranceApi$delegate = getInjectionAware().LJIIIZ(this, AudioIconApi.class, null);
        this.audioApi$delegate = getInjectionAware().LJIIIZ(this, AudioUiApi.class, null);
        this.mentionApi$delegate = getInjectionAware().LJI(this, MentionServiceLogic.class, null);
        this.mSendMsgServiceLogic$delegate = getInjectionAware().LJI(this, SendMsgServiceLogic.class, null);
        this.businessInfoServiceLogic$delegate = getInjectionAware().LJI(this, ChatBusinessServiceLogic.class, null);
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.silentApi$delegate = getInjectionAware().LJIIIZ(this, SilentBarApi.class, null);
        this.disableInputActionApi$delegate = getInjectionAware().LJI(this, DisableInputActionApi.class, null);
        this.sendMsgNlTipsApi$delegate = getInjectionAware().LJI(this, SendMsgNlTipsApi.class, null);
        this.onlySeeOnceApi$delegate = getInjectionAware().LJI(this, OnlySeeOnceServiceLogic.class, null);
        this.singleEnterChatRequestServiceLogic$delegate = getInjectionAware().LJI(this, AbsEnterChatRequestServiceLogic.class, null);
        this.albumQuickSendApi$delegate = getInjectionAware().LJIIIZ(this, AlbumQuickSendApi.class, null);
        this.recallEditApi$delegate = getInjectionAware().LJI(this, RecallEditServiceLogic.class, null);
        this.recallTextRewriteViewModel = C577350Mdu.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null));
        this.inputViewReady = new MutableLiveData<>(new C1717600ugl(false, false));
        this.sendUserAction = new RunnableC1724800usN(sessionInfo);
        this.aiCommonServiceLogic$delegate = getInjectionAware().LJI(this, AICommonServiceLogic.class, null);
        this.curMarginStart = (int) DuxUnitExtensionKt.dp2px(-44.0f);
        this.mTextChangedListeners = new ArrayList();
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this._inputChannelClickStatus = mutableLiveData;
        this.inputChannelClickStatus = mutableLiveData;
        this.chatPadServiceLogic$delegate = getInjectionAware().LJI(this, ChatPadServiceLogic.class, null);
        this.chatBottomApi$delegate = getInjectionAware().LJI(this, ChatBottomApi.class, null);
        this.BG_PRIMARY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) getInjectionAware().get(Context.class, null)).getResources(), R.color.BGPrimary);
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(ABIMExperienceOptPart1.LIZIZ());
            drawable = gradientDrawable;
        } else {
            drawable = AppCompatResources.getDrawable((Context) getInjectionAware().get(Context.class, null), R.drawable.im_bg_layout_chat_foot_unselected);
        }
        this.DRAWABLE_ORIGIN_ROOT_BG = drawable;
        if (!ABIMExperienceOptPart1.LJIILJJIL() && !ABIMExperienceOptPart1.LJFF()) {
            if (IMExperienceOpt.LIZ(6)) {
                drawableLJI = AppCompatResources.getDrawable((Context) getInjectionAware().get(Context.class, null), R.drawable.im_selector_bg_edittext_input_greet_emoji_younger);
            } else {
                drawableLJI = AppCompatResources.getDrawable((Context) getInjectionAware().get(Context.class, null), R.drawable.im_selector_bg_edittext_input_greet_emoji);
            }
        } else {
            drawableLJI = ABIMExperienceOptPart1.LJI((Context) getInjectionAware().get(Context.class, null));
        }
        this.DRAWABLE_INPUT_ZONE_BG = drawableLJI;
        this.refPanelApi$delegate = getInjectionAware().LJI(this, RefPanelApi.class, null);
        final Looper looperLIZ = C558860LpB.LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(looperLIZ) { // from class: X.0ugu
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 100) {
                        this.r.handleMsgSaveDraft();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "InputDrawerUI_<init>");
        this.uiHandler = transmitHandler;
        this.exposureState = new MutableLiveData<>();
        this.tempLiveData = new MutableLiveData<>();
        this.draftApi = (DraftServiceManager) getInjectionAware().LIZ(DraftServiceManager.class, null);
        this.hasLeftInWidgetLiveData = new MutableLiveData<>(Boolean.FALSE);
    }

    public static /* synthetic */ void updateHint$default(InputDrawerUI inputDrawerUI, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            inputDrawerUI.updateHint(str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateHint");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int length;
        String str;
        C1738380vEH c1738380vEH = InputMobMonitor.LIZ;
        SessionInfo sessionInfo = this.mSessionInfo;
        if (charSequence != null) {
            length = charSequence.length();
        } else {
            length = 0;
        }
        SearchableEditText searchableEditText = this.editText;
        if (searchableEditText != null) {
            str = searchableEditText.getsetTextfrom();
        } else {
            str = null;
        }
        InputMobMonitor.LJ(sessionInfo, length, str);
        InputMobMonitor.LIZJ("before");
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (InterfaceC1717710ugw interfaceC1717710ugw : this.mTextChangedListeners) {
            interfaceC1717710ugw.mo21if();
            InputMobMonitor.LIZJ(null);
            interfaceC1717710ugw.beforeTextChanged(charSequence, i, i2, i3);
            InputMobMonitor.LIZLLL(null);
        }
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("text change time cost, beforeTextChange , time : ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append("ms");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        InputMobMonitor.LIZLLL("before");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String strWj;
        InputMobMonitor.LIZJ("on");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<T> it = this.mTextChangedListeners.iterator();
        while (true) {
            String strRelease = null;
            if (it.hasNext()) {
                InterfaceC1717710ugw interfaceC1717710ugw = (InterfaceC1717710ugw) it.next();
                if (interfaceC1717710ugw.Ye() && (strWj = interfaceC1717710ugw.wj()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strWj);
                    sb.append("_on");
                    strRelease = StringBuilderCache.release(sb);
                }
                InputMobMonitor.LIZJ(strRelease);
                interfaceC1717710ugw.onTextChanged(charSequence, i, i2, i3);
                InputMobMonitor.LIZLLL(strRelease);
            } else {
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("text change time cost, onTextChange , time : ");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb2.append("ms");
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                InputMobMonitor.LIZLLL("on");
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi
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
                IMUserRepository.LJIILLIIL(userRequestParam, new ALambdaS2S2310000_34(this, (InputDrawerUI) arrayList, (List<String>) z, (boolean) str, "{user}", (String) map, (Map<Integer, String>) 0));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.dra6.inp11", "jumeninp", "java/lang/Exception", ProfileManager.VERSION);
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

    public static /* synthetic */ void setActivated$default(InputDrawerUI inputDrawerUI, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z2 = false;
            }
            inputDrawerUI.setActivated(z, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setActivated");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkSendBtnBy(final String str, Boolean bool, boolean z, String str2, boolean z2) {
        C1717500ugb c1717500ugbLIZ;
        LiveData<List<MediaModel>> liveDataExposeState;
        C1717500ugb c1717500ugbLIZ2;
        boolean zAnimationGone;
        C1717500ugb c1717500ugbLIZ3;
        List<MediaModel> value;
        C1717500ugb c1717500ugbLIZ4;
        IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkSendBtnBy:");
        sb.append(str2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (this.sendBtn != null) {
            if (getEditingMsgApi().isEditing()) {
                AutoRTLImageView autoRTLImageView = this.sendBtn;
                if (autoRTLImageView != null) {
                    TimonTransmit.android_view_View_post(autoRTLImageView, new Runnable() { // from class: X.0ugt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z3;
                            InputDrawerUI inputDrawerUI = this.a;
                            String str3 = str;
                            if (str3 != null && str3.length() != 0) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            inputDrawerUI.setEditButtonImage(!z3);
                            AutoRTLImageView sendBtn = this.a.getSendBtn();
                            if (sendBtn != null) {
                                ViewExtensionKt.LJI(sendBtn);
                            }
                            LinearLayout linearLayout = this.a.rightOutContainer;
                            if (linearLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("rightOutContainer");
                                linearLayout = null;
                            }
                            ViewExtensionKt.LJFF(linearLayout);
                        }
                    });
                }
                MutableLiveData<C1717500ugb> mutableLiveData = this.tempLiveData;
                C1717500ugb value2 = mutableLiveData.getValue();
                if (value2 != null) {
                    c1717500ugbLIZ4 = C1717500ugb.LIZ(value2, str, false, false, null, 0, 0, 62);
                } else {
                    c1717500ugbLIZ4 = null;
                }
                mutableLiveData.setValue(c1717500ugbLIZ4);
                getExposureState().postValue(this.tempLiveData.getValue());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("update for exposureState：");
                sb2.append(getExposureState().getValue());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                return;
            }
            boolean z3 = false;
            if (IMExtensionsKt.isNonNullOrEmpty(str) || ((liveDataExposeState = getAlbumQuickSendApi().exposeState()) != null && (value = liveDataExposeState.getValue()) != null && !value.isEmpty() && !((InputDrawerLogic) getLogic()).getEnableAddPanelAddExchangePath())) {
                updateSendButtonImage();
                C1717490uga c1717490uga = (C1717490uga) getUiState().getValue();
                if (c1717490uga != null && c1717490uga.e == 5) {
                    z3 = true;
                }
                final boolean z4 = !z3;
                if (z2) {
                    if (z4) {
                        justToEditingMode();
                    } else {
                        AutoRTLImageView autoRTLImageView2 = this.sendBtn;
                        if (autoRTLImageView2 != null) {
                            ViewExtensionKt.LJFF(autoRTLImageView2);
                        }
                    }
                } else if (z) {
                    AutoRTLImageView autoRTLImageView3 = this.sendBtn;
                    if (autoRTLImageView3 != null) {
                        TimonTransmit.android_view_View_post(autoRTLImageView3, new Runnable() { // from class: X.0uh3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.expendToEditingMode(z4);
                            }
                        });
                    }
                } else if (z4) {
                    AutoRTLImageView autoRTLImageView4 = this.sendBtn;
                    if (autoRTLImageView4 != null) {
                        TimonTransmit.android_view_View_post(autoRTLImageView4, new Runnable() { // from class: X.0uh4
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.justToEditingMode();
                            }
                        });
                    }
                } else {
                    AutoRTLImageView autoRTLImageView5 = this.sendBtn;
                    if (autoRTLImageView5 != null) {
                        ViewExtensionKt.LJFF(autoRTLImageView5);
                    }
                }
                MutableLiveData<C1717500ugb> mutableLiveData2 = this.tempLiveData;
                C1717500ugb value3 = mutableLiveData2.getValue();
                if (value3 != null) {
                    c1717500ugbLIZ = C1717500ugb.LIZ(value3, str, false, false, null, 0, 0, 62);
                } else {
                    c1717500ugbLIZ = null;
                }
                mutableLiveData2.setValue(c1717500ugbLIZ);
                getExposureState().postValue(this.tempLiveData.getValue());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("update for exposureState：");
                sb3.append(getExposureState().getValue());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                return;
            }
            if (z) {
                AutoRTLImageView autoRTLImageView6 = this.sendBtn;
                if (autoRTLImageView6 != null) {
                    zAnimationGone = animationGone(autoRTLImageView6, new ALambdaS161S1200000_34(this, str, bool, 2));
                } else {
                    zAnimationGone = false;
                }
                MutableLiveData<C1717500ugb> mutableLiveData3 = this.tempLiveData;
                C1717500ugb value4 = mutableLiveData3.getValue();
                if (value4 != null) {
                    c1717500ugbLIZ3 = C1717500ugb.LIZ(value4, str, Intrinsics.areEqual(bool, Boolean.TRUE), zAnimationGone, null, 0, 0, 56);
                } else {
                    c1717500ugbLIZ3 = null;
                }
                mutableLiveData3.setValue(c1717500ugbLIZ3);
                getExposureState().postValue(this.tempLiveData.getValue());
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("update for exposureState：");
                sb4.append(getExposureState().getValue());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                return;
            }
            AutoRTLImageView autoRTLImageView7 = this.sendBtn;
            if (autoRTLImageView7 != null) {
                ViewExtensionKt.LJFF(autoRTLImageView7);
            }
            MutableLiveData<C1717500ugb> mutableLiveData4 = this.tempLiveData;
            C1717500ugb value5 = mutableLiveData4.getValue();
            if (value5 != null) {
                c1717500ugbLIZ2 = C1717500ugb.LIZ(value5, str, Intrinsics.areEqual(bool, Boolean.TRUE), false, null, 0, 0, 56);
            } else {
                c1717500ugbLIZ2 = null;
            }
            mutableLiveData4.setValue(c1717500ugbLIZ2);
            getExposureState().postValue(this.tempLiveData.getValue());
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("update for exposureState：");
            sb5.append(getExposureState().getValue());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb5), null);
        }
    }

    public static void addTextMayRich$default(InputDrawerUI inputDrawerUI, String str, ArrayList arrayList, String str2, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                str2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114267);
            }
            inputDrawerUI.addTextMayRich(str, arrayList, str2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addTextMayRich");
    }

    public static /* synthetic */ void checkSendBtnBy$default(InputDrawerUI inputDrawerUI, String str, Boolean bool, boolean z, String str2, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z = true;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            if ((i & 16) != 0) {
                z2 = false;
            }
            inputDrawerUI.checkSendBtnBy(str, bool, z, str2, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkSendBtnBy");
    }
}
