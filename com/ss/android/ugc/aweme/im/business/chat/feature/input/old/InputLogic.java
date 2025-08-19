package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import X.AbstractC1754990vf4;
import X.C0UWX;
import X.C1715400udD;
import X.C1716740ufN;
import X.C1716830ufW;
import X.C1716870ufa;
import X.C1716880ufb;
import X.C1716890ufc;
import X.C1717130ug0;
import X.C1717200ug7;
import X.C1717210ug8;
import X.C1717220ug9;
import X.C1723450uqC;
import X.C1724530urw;
import X.C1724620us5;
import X.C1733220v5x;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1749990vX0;
import X.C1754620veT;
import X.C1858640yMF;
import X.C1866710yZG;
import X.C505380Jl7;
import X.C558860LpB;
import X.C577350Mdu;
import X.InterfaceC1709990uUU;
import X.InterfaceC1828400xZT;
import X.InterfaceC577380Mdx;
import X.InterfaceC580460Miv;
import X.RunnableC1724800usN;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.TypingLogRecord;
import com.ss.android.ugc.aweme.im.abtest.InputMenuAdditionalQuerySettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantCombinedApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.InputDraftSaveDelayExperiment;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.editrecallmsg.RecallTextRewriteViewModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.IInputView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputMobMonitor;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.SubDraftTitleComponent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.platform.PlatformConfManager;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.InputMenuDataPreloader;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABMateApplyMessageReply;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RecommendQuestion;
import com.ss.android.ugc.aweme.im.service.model.SearchAdQuestion;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS6S0700000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public abstract class InputLogic extends NestedRipsLogic<C0UWX> implements InputLogicApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1716890ufc Companion;
    public final String SCENE_STICKER_PANEL;
    public final MutableLiveData<Unit> _clearEvent;
    public final MutableLiveData<C1716740ufN> _initDraftEvent;
    public final ReadOnlyProperty aiCommonServiceLogic$delegate;
    public final LiveData<Unit> clearEvent;
    public final Conversation conversation;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final IMUser curUser;
    public final Lazy draftManager$delegate;
    public SearchableEditText editText;
    public final MutableLiveData<HalfFastReplyInfo> halfFastReplyInfo;
    public boolean hasSendMsg;
    public boolean hasShowAdQuestionLog;
    public final LiveData<C1716740ufN> initDraftEvent;
    public C1716870ufa inputMenuMonitor;
    public boolean isSendClear;
    public String lastDraftContent;
    public final ReadOnlyProperty listLogic$delegate;
    public AbstractC1754990vf4 mConversationModel;
    public final SessionInfo mSessionInfo;
    public final MutableLiveData<Boolean> menuData;
    public final MutableLiveData<ServiceComponentConf> menuNewData;
    public final ReadOnlyProperty msgEditServiceLogic$delegate;
    public final RecallTextRewriteViewModel recallTextRewriteViewModel;
    public final MutableLiveData<String> recommendQuestion;
    public final RunnableC1724800usN sendUserAction;
    public final ReadOnlyProperty smartAssistantCombinedApi$delegate;
    public SubDraftTitleComponent subDraftTitleManager;
    public final TypingLogRecord typingLogRecord;
    public final Handler uiHandler;

    public void addSmartAssistantMessageExt(Map<String, String> ext, C1717210ug8 c1717210ug8, C1717220ug9 c1717220ug9) {
        Intrinsics.checkNotNullParameter(ext, "ext");
    }

    public String getAiExt() {
        return "";
    }

    public Map<String, String> getLocalExt(Map<String, String> map) {
        return map;
    }

    public abstract void onSendMsgResponse(Conversation conversation, Message message);

    public void sendComponentInfoMessage(Context context, C1717200ug7 c1717200ug7) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void tryInsertGroupChatParam(Map<String, String> ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
    }

    public final LiveData<Unit> getClearEvent() {
        return this.clearEvent;
    }

    public final IMUser getCurUser() {
        return this.curUser;
    }

    public final SearchableEditText getEditText() {
        return this.editText;
    }

    public final MutableLiveData<HalfFastReplyInfo> getHalfFastReplyInfo() {
        return this.halfFastReplyInfo;
    }

    public final boolean getHasSendMsg() {
        return this.hasSendMsg;
    }

    public final boolean getHasShowAdQuestionLog() {
        return this.hasShowAdQuestionLog;
    }

    public final LiveData<C1716740ufN> getInitDraftEvent() {
        return this.initDraftEvent;
    }

    public final C1716870ufa getInputMenuMonitor() {
        return this.inputMenuMonitor;
    }

    public final SessionInfo getMSessionInfo() {
        return this.mSessionInfo;
    }

    public final MutableLiveData<Boolean> getMenuData() {
        return this.menuData;
    }

    public final MutableLiveData<ServiceComponentConf> getMenuNewData() {
        return this.menuNewData;
    }

    public final MutableLiveData<String> getRecommendQuestion() {
        return this.recommendQuestion;
    }

    public final String getSCENE_STICKER_PANEL() {
        return this.SCENE_STICKER_PANEL;
    }

    public final boolean isSendClear() {
        return this.isSendClear;
    }

    public final void clearText() {
        this._clearEvent.setValue(Unit.INSTANCE);
    }

    private final AICommonServiceLogic getAiCommonServiceLogic() {
        return (AICommonServiceLogic) this.aiCommonServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final ListLogicApi getListLogic() {
        return (ListLogicApi) this.listLogic$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final boolean showFastReplyRef() {
        if (this.mSessionInfo.getHalfFastReplyInfo() != null) {
            return true;
        }
        return false;
    }

    public final DraftApi getDraftManager() {
        return (DraftApi) this.draftManager$delegate.getValue();
    }

    public final MsgEditServiceLogic getMsgEditServiceLogic() {
        return (MsgEditServiceLogic) this.msgEditServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final Message getReferMessage() {
        DraftApi draftManager = getDraftManager();
        if (draftManager != null) {
            return draftManager.getReferMessage();
        }
        return null;
    }

    public final MsgRefInfoWrapper getReferenceInfo() {
        DraftApi draftManager = getDraftManager();
        if (draftManager != null) {
            return draftManager.getReferenceInfo();
        }
        return null;
    }

    public final SmartAssistantCombinedApi getSmartAssistantCombinedApi() {
        return (SmartAssistantCombinedApi) this.smartAssistantCombinedApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final void appendInputMethodUseTimeParams() {
        this.mSessionInfo.appendLogExtras(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("input_method_use_time", String.valueOf(System.currentTimeMillis()))));
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0ufc] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputLogic.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputLogic.class, "smartAssistantCombinedApi", "getSmartAssistantCombinedApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/b2c/smartassistant/SmartAssistantCombinedApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InputLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InputLogic.class, "aiCommonServiceLogic", "getAiCommonServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/AICommonServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InputLogic.class, "listLogic", "getListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        Companion = new Object() { // from class: X.0ufc
        };
    }

    private final void initActionMob() {
        String draftContent;
        if (!C1716830ufW.LIZ) {
            return;
        }
        SessionInfo sessionInfo = this.mSessionInfo;
        Pair[] pairArr = new Pair[3];
        Conversation conversation = this.conversation;
        Long lValueOf = null;
        if (conversation != null) {
            draftContent = conversation.getDraftContent();
        } else {
            draftContent = null;
        }
        pairArr[0] = TuplesKt.to("has_draft", C1749990vX0.LJ(Integer.valueOf(StringUtilKt.isNotNullOrEmpty(draftContent) ? 1 : 0)));
        pairArr[1] = TuplesKt.to("con_session_id", C1749990vX0.LJ(this.mSessionInfo.getSessionPageId()));
        Conversation conversation2 = this.conversation;
        if (conversation2 != null) {
            lValueOf = Long.valueOf(conversation2.getConversationShortId());
        }
        pairArr[2] = TuplesKt.to("conv_short_id", C1749990vX0.LJ(lValueOf));
        sessionInfo.appendLogExtras(MapsKt__MapsKt.mapOf(pairArr));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        C1716870ufa c1716870ufa = new C1716870ufa(this.mSessionInfo);
        c1716870ufa.LJ = ImPerfMonitor.LJJ(this.mSessionInfo.getConversationId());
        this.inputMenuMonitor = c1716870ufa;
        Lazy lazy = ABMateApplyMessageReply.LIZ;
        if (ABMateApplyMessageReply.LIZ(this.mSessionInfo.getHalfFastReplyInfo())) {
            this.halfFastReplyInfo.setValue(this.mSessionInfo.getHalfFastReplyInfo());
        } else {
            DraftApi draftManager = getDraftManager();
            if (draftManager != null) {
                draftManager.initSubDraftTitle();
            }
            DraftApi draftManager2 = getDraftManager();
            if (draftManager2 != null) {
                draftManager2.initDraft(new ALambdaS971S0100000_34(this, 20));
            }
        }
        requestMenuData();
        initActionMob();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        Editable text;
        List<C1717130ug0> mentionSpans;
        C1717210ug8 suggestMsgSpan;
        C1717200ug7 componentInfoSpan;
        super.onDestroy();
        this.typingLogRecord.LIZIZ();
        SearchableEditText searchableEditText = this.editText;
        C1717220ug9 quickReplySpan = null;
        if (searchableEditText != null) {
            searchableEditText.setTextContextMenuListener(null);
        }
        QmiHandler.removeMessages2(this.uiHandler, 100);
        DraftApi draftManager = getDraftManager();
        if (draftManager != null) {
            SearchableEditText searchableEditText2 = this.editText;
            if (searchableEditText2 != null) {
                text = searchableEditText2.getText();
            } else {
                text = null;
            }
            SearchableEditText searchableEditText3 = this.editText;
            if (searchableEditText3 != null) {
                mentionSpans = searchableEditText3.getMentionSpans();
            } else {
                mentionSpans = null;
            }
            SearchableEditText searchableEditText4 = this.editText;
            if (searchableEditText4 != null) {
                suggestMsgSpan = searchableEditText4.getSuggestMsgSpan();
            } else {
                suggestMsgSpan = null;
            }
            SearchableEditText searchableEditText5 = this.editText;
            if (searchableEditText5 != null) {
                componentInfoSpan = searchableEditText5.getComponentInfoSpan();
            } else {
                componentInfoSpan = null;
            }
            SearchableEditText searchableEditText6 = this.editText;
            if (searchableEditText6 != null) {
                quickReplySpan = searchableEditText6.getQuickReplySpan();
            }
            draftManager.saveDraft(text, mentionSpans, suggestMsgSpan, componentInfoSpan, quickReplySpan);
        }
    }

    public final void saveDraftOpt() {
        Editable text;
        List<C1717130ug0> mentionSpans;
        C1717210ug8 suggestMsgSpan;
        C1717200ug7 componentInfoSpan;
        SearchableEditText searchableEditText = this.editText;
        C1717220ug9 quickReplySpan = null;
        if (searchableEditText != null) {
            text = searchableEditText.getText();
        } else {
            text = null;
        }
        InputMobMonitor.LIZJ("saveDraft");
        DraftApi draftManager = getDraftManager();
        if (draftManager != null) {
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
            draftManager.saveDraft(text, mentionSpans, suggestMsgSpan, componentInfoSpan, quickReplySpan);
        }
        InputMobMonitor.LIZLLL("saveDraft");
    }

    private final void requestMenuData() {
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIIIZ) {
            return;
        }
        C1716870ufa c1716870ufa = new C1716870ufa(this.mSessionInfo);
        this.inputMenuMonitor = c1716870ufa;
        c1716870ufa.LIZJ = System.currentTimeMillis();
        if (((C1715400udD) ConvCellSmartPredictConfig.LIZIZ.getValue()).LIZJ()) {
            InputMenuDataPreloader inputMenuDataPreloader = InputMenuDataPreloader.LIZIZ;
            String conversationId = this.mSessionInfo.getConversationId();
            inputMenuDataPreloader.getClass();
            if (InputMenuDataPreloader.LJIIIZ(conversationId) != null) {
                IMLog2.LIZ(IMModuleTag.SMART_CLIENT, "get preload input menu data", null);
                this.menuNewData.postValue(InputMenuDataPreloader.LJIIIZ(this.mSessionInfo.getConversationId()));
                return;
            }
        }
        if (this.conversation == null && ((Boolean) InputMenuAdditionalQuerySettings.LIZ.getValue()).booleanValue()) {
            getConversationInfoServiceLogic().i.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C505380Jl7(new ALambdaS918S0100000_34(this, 305)));
        } else {
            PlatformConfManager.LIZ(this.mSessionInfo, new ALambdaS918S0100000_34(this, 303));
        }
    }

    public final void setEditText(SearchableEditText searchableEditText) {
        this.editText = searchableEditText;
    }

    public final void setHasSendMsg(boolean z) {
        this.hasSendMsg = z;
    }

    public final void setHasShowAdQuestionLog(boolean z) {
        this.hasShowAdQuestionLog = z;
    }

    public final void setInputMenuMonitor(C1716870ufa c1716870ufa) {
        this.inputMenuMonitor = c1716870ufa;
    }

    public final void setSendClear(boolean z) {
        this.isSendClear = z;
    }

    private final void testForSingleBot(String str) {
    }

    public final void initRecallViewModel(InterfaceC577380Mdx view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.recallTextRewriteViewModel.Yk1((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), view);
    }

    public final void injectEditText(SearchableEditText searchableEditText) {
        this.editText = searchableEditText;
        if (searchableEditText != null) {
            this.typingLogRecord.LIZ(searchableEditText);
            searchableEditText.setTextContextMenuListener(new InterfaceC1828400xZT() { // from class: X.0ufZ
                @Override // X.InterfaceC1828400xZT
                public final void LIZ(boolean z) {
                    if (z) {
                        this.LIZ.getMSessionInfo().appendLogExtras(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("paste_input", ProfileManager.VERSION)));
                    }
                }
            });
        }
    }

    public final boolean isOnceMode(SessionInfo sessionInfo) {
        Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
        if (!ImTextOnceViewShowExperiment.LIZ(sessionInfo.isGroupChat()) || TextOnceViewHelper.LJ(sessionInfo.getConversationId(), sessionInfo.getSingleChatFromUser(), sessionInfo.isGroupChat(), false, sessionInfo)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogicApi
    public void onChannelClick(int i) {
        if (!C1716830ufW.LIZ) {
            return;
        }
        if (i != 3) {
            if (i == 5) {
                appendInputMethodUseTimeParams();
                this.mSessionInfo.getMessageRelatedRecorder().setFirst(new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic.onChannelClick.2
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Long.valueOf(((SessionInfo.MessageRelatedRecorder) obj).getFirstAudioClickTime());
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((SessionInfo.MessageRelatedRecorder) obj).setFirstAudioClickTime(((Number) obj2).longValue());
                    }
                }, System.currentTimeMillis());
                return;
            }
            return;
        }
        appendInputMethodUseTimeParams();
        this.mSessionInfo.getMessageRelatedRecorder().setFirst(new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic.onChannelClick.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((SessionInfo.MessageRelatedRecorder) obj).getFirstCameraClickTime());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((SessionInfo.MessageRelatedRecorder) obj).setFirstCameraClickTime(((Number) obj2).longValue());
            }
        }, System.currentTimeMillis());
    }

    public final void setSubDraftComponent(SubDraftTitleComponent subDraftTitleComponent) {
        C1716740ufN draftResult;
        Intrinsics.checkNotNullParameter(subDraftTitleComponent, "subDraftTitleComponent");
        this.subDraftTitleManager = subDraftTitleComponent;
        DraftApi draftManager = getDraftManager();
        if (draftManager != null) {
            SubDraftTitleComponent subDraftTitleComponent2 = this.subDraftTitleManager;
            Intrinsics.checkNotNull(subDraftTitleComponent2);
            draftManager.attachComponent(subDraftTitleComponent2);
        }
        DraftApi draftManager2 = getDraftManager();
        if (draftManager2 != null && (draftResult = draftManager2.getDraftResult()) != null && draftResult.LIZIZ()) {
            this._initDraftEvent.setValue(draftResult);
        }
    }

    public final void afterTextChanged(Editable s) {
        boolean z;
        Intrinsics.checkNotNullParameter(s, "s");
        RunnableC1724800usN runnableC1724800usN = this.sendUserAction;
        if (s.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        runnableC1724800usN.LIZ(z);
        this.isSendClear = false;
        if (((Boolean) InputDraftSaveDelayExperiment.LIZ.getValue()).booleanValue()) {
            if (this.mSessionInfo.isInPadMode()) {
                QmiHandler.removeMessages2(this.uiHandler, 100);
                android.os.Message messageObtainMessage = this.uiHandler.obtainMessage(100);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                this.uiHandler.sendMessageDelayed(messageObtainMessage, 2000L);
                return;
            }
            return;
        }
        QmiHandler.removeMessages2(this.uiHandler, 100);
        android.os.Message messageObtainMessage2 = this.uiHandler.obtainMessage(100);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage2, "obtainMessage(...)");
        this.uiHandler.sendMessageDelayed(messageObtainMessage2, 500L);
    }

    public final void mobForSearchAdQuestion(C1716740ufN c1716740ufN) {
        CharSequence charSequence;
        Map<String, String> mapEmptyMap;
        CharSequence charSequence2;
        String queryMsg = null;
        if (this.mSessionInfo.getSearchAdQuestion() == null || (c1716740ufN != null && (charSequence2 = c1716740ufN.LIZ) != null && charSequence2.length() != 0)) {
            if (this.mSessionInfo.getSearchAdQuestion() == null) {
                return;
            }
            if (c1716740ufN != null) {
                charSequence = c1716740ufN.LIZ;
            } else {
                charSequence = null;
            }
            String strValueOf = String.valueOf(charSequence);
            SearchAdQuestion searchAdQuestion = this.mSessionInfo.getSearchAdQuestion();
            if (searchAdQuestion != null) {
                queryMsg = searchAdQuestion.getQueryMsg();
            }
            if (!Intrinsics.areEqual(strValueOf, queryMsg)) {
                return;
            }
        }
        SearchAdQuestion searchAdQuestion2 = this.mSessionInfo.getSearchAdQuestion();
        if (searchAdQuestion2 == null || (mapEmptyMap = searchAdQuestion2.getEnterChatParams()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        C1866710yZG.LJFF("preset_content_show", MapsKt__MapsKt.plus(mapEmptyMap, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_chat_id", this.mSessionInfo.getConversationId()))));
        this.hasShowAdQuestionLog = true;
    }

    public final void onPanelChange(int i) {
        if (!C1716830ufW.LIZ) {
            return;
        }
        IInputView.LIZ.getClass();
        if (ArraysKt___ArraysKt.contains(C1716880ufb.LIZIZ, Integer.valueOf(i))) {
            appendInputMethodUseTimeParams();
        }
        if (i != -2) {
            if (i != 1) {
                if (i == 2) {
                    this.mSessionInfo.getMessageRelatedRecorder().setFirst(new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic.onPanelChange.2
                        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return Long.valueOf(((SessionInfo.MessageRelatedRecorder) obj).getFirstPlusPanelShowTime());
                        }

                        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                        public void set(Object obj, Object obj2) {
                            ((SessionInfo.MessageRelatedRecorder) obj).setFirstPlusPanelShowTime(((Number) obj2).longValue());
                        }
                    }, System.currentTimeMillis());
                    return;
                }
                return;
            }
            this.mSessionInfo.getMessageRelatedRecorder().setFirst(new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic.onPanelChange.1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Long.valueOf(((SessionInfo.MessageRelatedRecorder) obj).getFirstEmojiPanelShowTime());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((SessionInfo.MessageRelatedRecorder) obj).setFirstEmojiPanelShowTime(((Number) obj2).longValue());
                }
            }, System.currentTimeMillis());
            return;
        }
        this.mSessionInfo.getMessageRelatedRecorder().setFirst(new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic.onPanelChange.3
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((SessionInfo.MessageRelatedRecorder) obj).getFirstKeyBoardShowTime());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((SessionInfo.MessageRelatedRecorder) obj).setFirstKeyBoardShowTime(((Number) obj2).longValue());
            }
        }, System.currentTimeMillis());
    }

    public final void trySaveCurInputValue(String curInput) {
        Intrinsics.checkNotNullParameter(curInput, "curInput");
        if (CommonExtKt.LJJIFFI(this.mSessionInfo)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("curInput is ");
            sb.append(curInput);
            sb.append(", chatType is ");
            sb.append(this.mSessionInfo.getChatType());
            sb.append(", isGroupOwnerEnterprised");
            IMLog.i(StringBuilderCache.release(sb));
            return;
        }
        if (this.conversation != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("save curInput is ");
            sb2.append(curInput);
            IMLog.i(StringBuilderCache.release(sb2));
            updateConversationExt(this.conversation, "key_chat_input_status", curInput);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.mSessionInfo = sessionInfo;
        this.msgEditServiceLogic$delegate = getInjectionAware().LJI(this, MsgEditServiceLogic.class, null);
        MutableLiveData<C1716740ufN> mutableLiveData = new MutableLiveData<>();
        this._initDraftEvent = mutableLiveData;
        this.initDraftEvent = mutableLiveData;
        this.recommendQuestion = new MutableLiveData<>();
        this.halfFastReplyInfo = new MutableLiveData<>();
        this.menuData = new MutableLiveData<>();
        this.menuNewData = new MutableLiveData<>();
        MutableLiveData<Unit> mutableLiveData2 = new MutableLiveData<>();
        this._clearEvent = mutableLiveData2;
        this.clearEvent = mutableLiveData2;
        this.sendUserAction = new RunnableC1724800usN(sessionInfo);
        this.conversation = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        this.recallTextRewriteViewModel = C577350Mdu.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null));
        this.draftManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(injectionAware, 281));
        this.curUser = (IMUser) getInjectionAware().get(IMUser.class, "mine");
        this.smartAssistantCombinedApi$delegate = getInjectionAware().LJIIIZ(this, SmartAssistantCombinedApi.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.aiCommonServiceLogic$delegate = getInjectionAware().LJI(this, AICommonServiceLogic.class, null);
        this.listLogic$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.typingLogRecord = new TypingLogRecord();
        final Looper looperLIZ = C558860LpB.LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(looperLIZ) { // from class: X.0Jk6
            @Override // android.os.Handler
            public final void handleMessage(android.os.Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 100) {
                        this.r.saveDraftOpt();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "InputLogic_<init>");
        this.uiHandler = transmitHandler;
        this.SCENE_STICKER_PANEL = "sticker_panel_show";
    }

    private final void sendBulletContent(String str, final Function1<? super Boolean, Unit> function1) {
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        c1743650vMmLIZIZ.LIZ.LIZIZ = this.mSessionInfo.getConversationId();
        c1743650vMmLIZIZ.LJIIJ((C1733220v5x) GsonUtil.LJ(ImBulletViewContent.class, str));
        c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0Egk
            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message message) {
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }
        });
    }

    public final C1724620us5 buildBizMessageMobParams(String str, SessionInfo sessionInfo) {
        String enterMethodForMob;
        Map<String, String> mutableMap;
        String queryMsg;
        String str2;
        Map<String, String> mapEmptyMap;
        Map<String, String> mapEmptyMap2;
        SearchAdQuestion searchAdQuestion;
        Map<String, String> sendMsgParams;
        C1724620us5 c1724620us5 = new C1724620us5();
        if (ABIMSendMessageResponseMobRefactor.LIZ()) {
            enterMethodForMob = "click_message";
        } else {
            enterMethodForMob = sessionInfo.getEnterMethodForMob();
        }
        c1724620us5.LIZIZ = enterMethodForMob;
        if (sessionInfo instanceof IMConsultSessionInfo) {
            c1724620us5.LIZ = sessionInfo.getEnterMethodForMob();
        }
        c1724620us5.LJIILLIIL = sessionInfo.isStrangerChat();
        c1724620us5.LIZJ = sessionInfo.getPreviousPage();
        Map<String, String> logExtras = sessionInfo.getLogExtras();
        String queryMsg2 = null;
        if (logExtras != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(logExtras);
        } else {
            mutableMap = null;
        }
        c1724620us5.LJIJI = mutableMap;
        C1724530urw.LIZIZ(c1724620us5, sessionInfo);
        if (sessionInfo.isSingleChat()) {
            c1724620us5.LJIIZILJ = sessionInfo.getSecondPreviousPage();
            c1724620us5.LJIJ = sessionInfo.isPeerStrange();
        }
        if (!this.hasSendMsg) {
            SearchAdQuestion searchAdQuestion2 = sessionInfo.getSearchAdQuestion();
            if (searchAdQuestion2 != null) {
                queryMsg = searchAdQuestion2.getQueryMsg();
            } else {
                queryMsg = null;
            }
            if (Intrinsics.areEqual(str, queryMsg) && (searchAdQuestion = sessionInfo.getSearchAdQuestion()) != null && (sendMsgParams = searchAdQuestion.getSendMsgParams()) != null) {
                if (c1724620us5.LJJIFFI == null) {
                    c1724620us5.LJJIFFI = new LinkedHashMap();
                }
                Map<String, String> map = c1724620us5.LJJIFFI;
                if (map != null) {
                    map.putAll(sendMsgParams);
                }
            }
            if (this.hasShowAdQuestionLog && sessionInfo.getSearchAdQuestion() != null) {
                SearchAdQuestion searchAdQuestion3 = sessionInfo.getSearchAdQuestion();
                if (searchAdQuestion3 != null) {
                    queryMsg2 = searchAdQuestion3.getQueryMsg();
                }
                if (Intrinsics.areEqual(str, queryMsg2)) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_chat_id", sessionInfo.getConversationId()), TuplesKt.to("is_preset_content_match", str2));
                SearchAdQuestion searchAdQuestion4 = sessionInfo.getSearchAdQuestion();
                if (searchAdQuestion4 == null || (mapEmptyMap = searchAdQuestion4.getEnterChatParams()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                Map mapPlus = MapsKt__MapsKt.plus(mapMapOf, mapEmptyMap);
                SearchAdQuestion searchAdQuestion5 = sessionInfo.getSearchAdQuestion();
                if (searchAdQuestion5 == null || (mapEmptyMap2 = searchAdQuestion5.getSendMsgParams()) == null) {
                    mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                }
                C1866710yZG.LJFF("preset_content_send", MapsKt__MapsKt.plus(mapPlus, mapEmptyMap2));
            }
        }
        return c1724620us5;
    }

    private final void updateConversationExt(Conversation conversation, String str, String str2) {
        Map<String, String> localExt = conversation.getLocalExt();
        if (localExt == null) {
            localExt = new LinkedHashMap<>();
        }
        if (Intrinsics.areEqual(localExt.get(str), str2)) {
            return;
        }
        localExt.put(str, str2);
        conversation.setLocalExt(localExt);
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1754620veT.LIZ(conversationId).LJJ(localExt, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendBulletContent$default(InputLogic inputLogic, String str, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            inputLogic.sendBulletContent(str, function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendBulletContent");
    }

    public void sendTextMsg(InterfaceC580460Miv taskBuilder, BaseContent baseContent, C1724620us5 params, Map<String, String> map, Map<String, String> map2, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(taskBuilder, "taskBuilder");
        Intrinsics.checkNotNullParameter(params, "params");
        C1743650vMm c1743650vMmLJ = taskBuilder.LJ(this.mSessionInfo.getConversationId());
        c1743650vMmLJ.LJIIJ(baseContent);
        MessageTask messageTask = c1743650vMmLJ.LIZ;
        messageTask.LJIIIIZZ = params;
        messageTask.LJFF = map;
        Map<String, String> localExt = getLocalExt(map2);
        if (localExt != null) {
            c1743650vMmLJ.LIZ.LJII = localExt;
        }
        c1743650vMmLJ.LJFF(new InterfaceC1709990uUU() { // from class: X.0uSj
            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map3) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message msg) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.onSendMsgResponse(conversation, msg);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
    }

    public final void sendMsg(InterfaceC580460Miv interfaceC580460Miv, BaseContent baseContent, C1724620us5 c1724620us5, RecommendQuestion recommendQuestion, Map<String, String> map, Map<String, String> map2, Function0<Unit> function0) {
        String str;
        if (baseContent != null) {
            baseContent.setAiExt(getAiExt());
        }
        if (recommendQuestion != null) {
            String strLIZIZ = RecommendQuestionCache.LIZIZ(recommendQuestion);
            ConcurrentHashMap<String, String> concurrentHashMap = RecommendQuestionCache.LIZ;
            if (concurrentHashMap.containsKey(strLIZIZ) && (str = concurrentHashMap.get(strLIZIZ)) != null && !TextUtils.isEmpty(str)) {
                sendBulletContent(str, new ALambdaS6S0700000_34(this, (InputLogic) interfaceC580460Miv, (InterfaceC580460Miv) baseContent, (BaseContent) c1724620us5, (C1724620us5) map, map2, (Map<String, String>) function0, (Function0<Unit>) 1));
                return;
            } else {
                sendTextMsg(interfaceC580460Miv, baseContent, c1724620us5, map, map2, function0);
                RecommendQuestionCache.LIZLLL(recommendQuestion, new ALambdaS918S0100000_34(this, 306));
                return;
            }
        }
        sendTextMsg(interfaceC580460Miv, baseContent, c1724620us5, map, map2, function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogicApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sendMessage(final java.lang.CharSequence r18, final java.util.List<X.C1717130ug0> r19, final X.C1717210ug8 r20, final X.C1717200ug7 r21, final X.C1717220ug9 r22, final java.util.Map<java.lang.String, java.lang.String> r23, final com.ss.android.ugc.aweme.im.service.model.RecommendQuestion r24, boolean r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26) {
        /*
            r17 = this;
            java.lang.String r0 = "editable"
            r11 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "sendMsgExt"
            r15 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            r8 = r17
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic r0 = r8.getAiCommonServiceLogic()
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L1f
            boolean r0 = r0.LJIIZILJ()
            if (r0 != r4) goto L1f
            return
        L1f:
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r8.getInjectionAware()
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r2 = 0
            java.lang.Object r7 = r1.get(r0, r2)
            android.content.Context r7 = (android.content.Context) r7
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r8.getInjectionAware()
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo> r0 = com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo.class
            java.lang.Object r9 = r1.get(r0, r2)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r9 = (com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo) r9
            r6 = r21
            if (r6 == 0) goto Ld3
            com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo r0 = r6.LIZ()
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.im.sdk.chat.model.Range r1 = r6.LIZIZ()
            if (r1 == 0) goto L74
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            int r0 = r1.getFrom()
            java.lang.CharSequence r0 = r11.subSequence(r3, r0)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            int r1 = r1.getTo()
            int r0 = r11.length()
            java.lang.CharSequence r0 = r11.subSequence(r1, r0)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r5 != 0) goto L78
        L74:
            java.lang.String r5 = r11.toString()
        L78:
            java.lang.String r0 = r9.getConversationId()
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper.LIZLLL(r0)
            if (r0 == 0) goto Lb1
            java.lang.String r0 = r11.toString()
            int r2 = X.C522410KUa.LIZIZ(r3, r0)
            if (r2 <= 0) goto L99
            com.bytedance.commerce.base.context.ApplicationUtil r0 = com.bytedance.commerce.base.context.ApplicationUtil.INSTANCE
            android.app.Application r1 = r0.getApplication()
            java.lang.String r0 = r9.getConversationId()
            X.C1717190ug6.LIZIZ(r1, r2, r4, r0)
        L99:
            X.1Gq8 r0 = new X.1Gq8
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic$sendMessage$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic$sendMessage$1
            r16 = r26
            r12 = r24
            r14 = r22
            r13 = r20
            r10 = r19
            r4.<init>()
            r0.<init>(r7, r4)
            r0.sendMsg()
            return
        Lb1:
            java.lang.String r0 = r9.getConversationId()
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper.LIZJ(r0)
            if (r0 == 0) goto L99
            java.lang.String r0 = r11.toString()
            int r2 = X.C522410KUa.LIZIZ(r3, r0)
            if (r2 <= 0) goto L99
            com.bytedance.commerce.base.context.ApplicationUtil r0 = com.bytedance.commerce.base.context.ApplicationUtil.INSTANCE
            android.app.Application r1 = r0.getApplication()
            java.lang.String r0 = r9.getConversationId()
            X.C1717190ug6.LIZIZ(r1, r2, r3, r0)
            goto L99
        Ld3:
            java.lang.String r5 = r11.toString()
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic.sendMessage(java.lang.CharSequence, java.util.List, X.0ug8, X.0ug7, X.0ug9, java.util.Map, com.ss.android.ugc.aweme.im.service.model.RecommendQuestion, boolean, kotlin.jvm.functions.Function0):void");
    }

    public static /* synthetic */ void sendMsg$default(InputLogic inputLogic, InterfaceC580460Miv interfaceC580460Miv, BaseContent baseContent, C1724620us5 c1724620us5, RecommendQuestion recommendQuestion, Map map, Map map2, Function0 function0, int i, Object obj) {
        Map map3 = map2;
        if (obj == null) {
            Function0 function02 = null;
            if ((i & 32) != 0) {
                map3 = null;
            }
            if ((i & 64) == 0) {
                function02 = function0;
            }
            inputLogic.sendMsg(interfaceC580460Miv, baseContent, c1724620us5, recommendQuestion, map, map3, function02);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMsg");
    }
}
