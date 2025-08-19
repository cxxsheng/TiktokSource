package com.ss.android.ugc.aweme.im.business.chat.feature.at;

import X.AbstractC1719650uk4;
import X.C03WC;
import X.C0FE8;
import X.C1710490uVI;
import X.C1719640uk3;
import X.C1719720ukB;
import X.C1719800ukJ;
import X.C1719990ukc;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2285408qf;
import X.InterfaceC1719700uk9;
import X.InterfaceC1734660v8H;
import Y.AConsumerS121S0100000_34;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.awemereplypage.IDetailReplyPanel;
import com.ss.android.ugc.aweme.im.business.awemereplypage.ReplyKeyboardDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.SingleChatAtLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MentionServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.adapter.NewAtMemberAdapter;
import com.ss.android.ugc.aweme.im.business.group.adapter.NewAtMemberAdapterHorizontal;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.SingleChatAIMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.mention.MentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS115S1200000_34;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS62S1300000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class SingleChatAtLogic extends PriorityLogic<C1719800ukJ> implements ISingleChatAtApi, C0FE8 {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1719720ukB Companion;
    public SingleAtMemberListViewModel atMemberListViewModel;
    public final MutableLiveData<List<IMContact>> atMembersListLiveData;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public int checkCount;
    public Conversation conversation;
    public final ReadOnlyProperty detailReplyPanel$delegate;
    public final MutableLiveData<Boolean> forceNotifyLiveData;
    public final ReadOnlyProperty gifRecomReplyApi$delegate;
    public final ReadOnlyProperty inputChatCompatible$delegate;
    public final ReadOnlyProperty inputDrawerApi$delegate;
    public SearchableEditText inputEt;
    public final ReadOnlyProperty inputFuncCompatible$delegate;
    public final ReadOnlyProperty inputMentionCompatible$delegate;
    public boolean isAnimating;
    public boolean isShowing;
    public boolean isUpdate;
    public InterfaceC1719700uk9 mSearchAtCallBack;
    public ViewStub memberAtViewStub;
    public final ReadOnlyProperty mentionApi$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final MutableLiveData<Boolean> refreshHeaderViewLiveData;
    public final MutableLiveData<Boolean> scrollToTopLiveData;
    public final SessionInfo sessionInfo;
    public final C1719640uk3 textWatcher;
    public String triggerFrom;

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
    }

    public final MutableLiveData<List<IMContact>> getAtMembersListLiveData() {
        return this.atMembersListLiveData;
    }

    public final MutableLiveData<Boolean> getForceNotifyLiveData() {
        return this.forceNotifyLiveData;
    }

    public final SearchableEditText getInputEt() {
        return this.inputEt;
    }

    public final MutableLiveData<Boolean> getRefreshHeaderViewLiveData() {
        return this.refreshHeaderViewLiveData;
    }

    public final MutableLiveData<Boolean> getScrollToTopLiveData() {
        return this.scrollToTopLiveData;
    }

    public final boolean isAnimating() {
        return this.isAnimating;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi
    public boolean isShowing() {
        return this.isShowing;
    }

    public final boolean isUpdate() {
        return this.isUpdate;
    }

    private final InterfaceC1719700uk9 generateSearchAtCallBack() {
        return new InterfaceC1719700uk9() { // from class: X.0uk2
            @Override // X.InterfaceC1719700uk9
            public final void LIZ(IMMember iMMember, AtCollectionType atCollectionType) {
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.LIZ.sessionInfo.getChatType()))) {
                    SearchableEditText inputEt = this.LIZ.getInputEt();
                    if (inputEt != null) {
                        inputEt.setDeleting(true);
                    }
                    if (this.LIZ.getInputMentionCompatible() instanceof ReplyKeyboardDialogFragment) {
                        this.LIZ.getInputMentionCompatible().removeMentionText(iMMember);
                        this.LIZ.getInputMentionCompatible().removeMentionText(atCollectionType);
                    } else {
                        InputDrawerApi inputDrawerApi = this.LIZ.getInputDrawerApi();
                        if (iMMember != null) {
                            inputDrawerApi.removeMentionText(iMMember.getUidS());
                        }
                        if (atCollectionType != null) {
                            inputDrawerApi.removeMentionText(atCollectionType);
                        }
                    }
                    SearchableEditText inputEt2 = this.LIZ.getInputEt();
                    if (inputEt2 != null) {
                        inputEt2.setDeleting(false);
                        return;
                    }
                    return;
                }
                SearchableEditText inputEt3 = this.LIZ.getInputEt();
                if (inputEt3 != null) {
                    inputEt3.setDeleting(true);
                }
                this.LIZ.getInputMentionCompatible().removeMentionText(iMMember);
                this.LIZ.getInputMentionCompatible().removeMentionText(atCollectionType);
                SearchableEditText inputEt4 = this.LIZ.getInputEt();
                if (inputEt4 == null) {
                    return;
                }
                inputEt4.setDeleting(false);
            }

            @Override // X.InterfaceC1719700uk9
            public final void LIZIZ(IMMember iMMember, AtCollectionType atCollectionType) {
                LinkedHashMap linkedHashMap;
                if (iMMember instanceof SingleChatAIMember) {
                    linkedHashMap = new LinkedHashMap();
                    PetAIMsgAtUtil.LIZIZ(linkedHashMap);
                    this.LIZ.mobAtPetAI("preselect");
                } else {
                    linkedHashMap = null;
                }
                String str = "";
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.LIZ.sessionInfo.getChatType()))) {
                    if (this.LIZ.getInputEt() != null) {
                        SearchableEditText inputEt = this.LIZ.getInputEt();
                        Intrinsics.checkNotNull(inputEt);
                        Editable text = inputEt.getText();
                        SearchableEditText inputEt2 = this.LIZ.getInputEt();
                        Intrinsics.checkNotNull(inputEt2);
                        int selectionStart = inputEt2.getSelectionStart();
                        SingleChatAtLogic singleChatAtLogic = this.LIZ;
                        SearchableEditText inputEt3 = singleChatAtLogic.getInputEt();
                        Intrinsics.checkNotNull(inputEt3);
                        String searchAtKey = singleChatAtLogic.getSearchAtKey(selectionStart, inputEt3.getText(), false);
                        if (searchAtKey != null) {
                            str = searchAtKey;
                        }
                        this.LIZ.textWatcher.a = false;
                        if (text != null) {
                            text.delete(selectionStart - str.length(), selectionStart);
                        }
                        if (iMMember != null) {
                            SingleChatAtLogic singleChatAtLogic2 = this.LIZ;
                            if (singleChatAtLogic2.getInputMentionCompatible() instanceof ReplyKeyboardDialogFragment) {
                                singleChatAtLogic2.getInputMentionCompatible().addMentionText(iMMember, linkedHashMap);
                            } else {
                                MentionServiceLogic mentionApi = singleChatAtLogic2.getMentionApi();
                                if (mentionApi != null) {
                                    mentionApi.addMentionText(iMMember, linkedHashMap);
                                }
                            }
                        }
                        if (atCollectionType != null) {
                            SingleChatAtLogic singleChatAtLogic3 = this.LIZ;
                            if (singleChatAtLogic3.getInputMentionCompatible() instanceof ReplyKeyboardDialogFragment) {
                                singleChatAtLogic3.getInputMentionCompatible().addMentionText(atCollectionType, null, null);
                            } else {
                                MentionServiceLogic mentionApi2 = singleChatAtLogic3.getMentionApi();
                                if (mentionApi2 != null) {
                                    mentionApi2.addMentionText(atCollectionType, null, null);
                                }
                            }
                        }
                        this.LIZ.textWatcher.a = true;
                    }
                } else if (this.LIZ.getInputEt() != null) {
                    SearchableEditText inputEt4 = this.LIZ.getInputEt();
                    Intrinsics.checkNotNull(inputEt4);
                    Editable text2 = inputEt4.getText();
                    SearchableEditText inputEt5 = this.LIZ.getInputEt();
                    Intrinsics.checkNotNull(inputEt5);
                    int selectionStart2 = inputEt5.getSelectionStart();
                    SingleChatAtLogic singleChatAtLogic4 = this.LIZ;
                    SearchableEditText inputEt6 = singleChatAtLogic4.getInputEt();
                    Intrinsics.checkNotNull(inputEt6);
                    String searchAtKey2 = singleChatAtLogic4.getSearchAtKey(selectionStart2, inputEt6.getText(), false);
                    if (searchAtKey2 != null) {
                        str = searchAtKey2;
                    }
                    this.LIZ.textWatcher.a = false;
                    if (text2 != null) {
                        text2.delete(selectionStart2 - str.length(), selectionStart2);
                    }
                    if (iMMember != null) {
                        this.LIZ.getInputMentionCompatible().addMentionText(iMMember, linkedHashMap);
                    }
                    if (atCollectionType != null) {
                        this.LIZ.getInputMentionCompatible().addMentionText(atCollectionType, null, null);
                    }
                    this.LIZ.textWatcher.a = true;
                }
                this.LIZ.dismiss(true);
            }
        };
    }

    private final String getConversationId() {
        return this.sessionInfo.getConversationId();
    }

    public final boolean isFromHalfScreen() {
        return this.sessionInfo.getFromHalfScreen();
    }

    public final void onRealShow() {
        sendHorizontalMentionAtEvent("show");
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[8]);
    }

    private final IDetailReplyPanel getDetailReplyPanel() {
        return (IDetailReplyPanel) this.detailReplyPanel$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final GifRecomReplyApi getGifRecomReplyApi() {
        return (GifRecomReplyApi) this.gifRecomReplyApi$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final IChatInputCompatible getInputChatCompatible() {
        return (IChatInputCompatible) this.inputChatCompatible$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[7]);
    }

    public final InputDrawerApi getInputDrawerApi() {
        return (InputDrawerApi) this.inputDrawerApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final IInputFuncCompatible getInputFuncCompatible() {
        return (IInputFuncCompatible) this.inputFuncCompatible$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final IMentionCompatible getInputMentionCompatible() {
        return (IMentionCompatible) this.inputMentionCompatible$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final MentionServiceLogic getMentionApi() {
        return (MentionServiceLogic) this.mentionApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final void observerPanelChange() {
        PanelApi panelApi = getPanelApi();
        if (panelApi != null) {
            panelApi.addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0uk6
                @Override // X.InterfaceC1734660v8H
                public final /* synthetic */ void resetToTextPanel() {
                }

                @Override // X.InterfaceC1734660v8H
                public final void onPanelChange(int i, View view) {
                    if (i == -2) {
                        SearchableEditText inputEt = this.a.getInputEt();
                        if (inputEt != null) {
                            this.a.search(inputEt);
                        }
                    } else {
                        this.a.dismiss(false);
                    }
                    this.a.triggerFrom = "";
                }
            });
        }
        IDetailReplyPanel detailReplyPanel = getDetailReplyPanel();
        if (detailReplyPanel != null) {
            detailReplyPanel.addKeyboardChangeListener(new ALambdaS918S0100000_34(this, 108));
        }
    }

    public final void afterRealDismiss() {
        String str;
        List<IMContact> listPl1 = this.atMemberListViewModel.pl1();
        if (listPl1 != null && !listPl1.isEmpty()) {
            if (listPl1.size() > 1) {
                str = "multi_click";
            } else {
                str = "single_click";
            }
            sendHorizontalMentionAtEvent(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi
    public boolean canFullScreenChange() {
        return C1722330uoO.LIZJ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), Boolean.valueOf(this.sessionInfo.getChatWallpaperSet()), this.sessionInfo.getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        requestToHide();
        EventBusWrapper.register(this);
        observeMemberLoad();
        observerPanelChange();
        observeInputState();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        SearchableEditText searchableEditText = this.inputEt;
        if (searchableEditText != null) {
            searchableEditText.removeTextChangedListener(this.textWatcher);
        }
        this.inputEt = null;
        EventBusWrapper.unregister(this);
        Disposable disposable = this.atMemberListViewModel.w;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void observeInputState() {
        SearchableEditText searchableEditText = null;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            EditText editTextView = getInputFuncCompatible().getEditTextView();
            if (editTextView instanceof SearchableEditText) {
                searchableEditText = (SearchableEditText) editTextView;
            }
        } else {
            EditText editTextView2 = getInputFuncCompatible().getEditTextView();
            if (editTextView2 instanceof SearchableEditText) {
                searchableEditText = (SearchableEditText) editTextView2;
            }
        }
        this.inputEt = searchableEditText;
        if (searchableEditText != null) {
            searchableEditText.addTextChangedListener(this.textWatcher);
        }
    }

    private final void observeMemberLoad() {
        SingleAtMemberListViewModel singleAtMemberListViewModel = this.atMemberListViewModel;
        singleAtMemberListViewModel.ul1(1);
        singleAtMemberListViewModel.g.observe(getOwner(), new C2285408qf(new ALambdaS918S0100000_34(this, 106)));
        singleAtMemberListViewModel.f1555m.observe(getOwner(), new C2285408qf(new ALambdaS918S0100000_34(this, 107)));
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0ukB] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleChatAtLogic.class, "inputFuncCompatible", "getInputFuncCompatible()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/IInputFuncCompatible;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleChatAtLogic.class, "inputMentionCompatible", "getInputMentionCompatible()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/IMentionCompatible;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleChatAtLogic.class, "inputChatCompatible", "getInputChatCompatible()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/IChatInputCompatible;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleChatAtLogic.class, "inputDrawerApi", "getInputDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SingleChatAtLogic.class, "mentionApi", "getMentionApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/MentionServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SingleChatAtLogic.class, "detailReplyPanel", "getDetailReplyPanel()Lcom/ss/android/ugc/aweme/im/business/awemereplypage/IDetailReplyPanel;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(SingleChatAtLogic.class, "gifRecomReplyApi", "getGifRecomReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/emojihorizontal/gifreply/GifRecomReplyApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(SingleChatAtLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(SingleChatAtLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl9);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
        Companion = new Object() { // from class: X.0ukB
        };
    }

    public final void setAnimating(boolean z) {
        this.isAnimating = z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi
    public void setShowing(boolean z) {
        this.isShowing = z;
    }

    public final void setUpdate(boolean z) {
        this.isUpdate = z;
    }

    public final void deleteSelectMember(String str) {
        this.atMemberListViewModel.kl1(str);
    }

    public final void onMemberSelected(List<? extends IMContact> list) {
        this.forceNotifyLiveData.setValue(Boolean.TRUE);
    }

    private final List<IMContact> updateAtAllItem(List<? extends IMContact> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    private final void sendHorizontalMentionAtEvent(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", str);
        C1866710yZG.LJFF("chat_mention_list", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi
    public void dismiss(boolean z) {
        if (isShowing()) {
            setState(new ALambdaS41S0010000_34(z, 4));
            requestToHide();
        }
    }

    public final void doSearch(String str) {
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            this.atMemberListViewModel.Bl1(str);
        } else {
            this.isUpdate = true;
            this.atMemberListViewModel.Bl1(null);
        }
    }

    public final NewAtMemberAdapter generateRvAdapter(RecyclerView recyclerView) {
        return new NewAtMemberAdapterHorizontal(this, this.atMemberListViewModel, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), recyclerView);
    }

    public final void mobAtPetAI(String str) {
        String str2;
        String conversationId;
        if (this.sessionInfo.getFromHalfScreen()) {
            str2 = "chat_half";
        } else {
            str2 = "chat";
        }
        Conversation conversation = this.conversation;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        PetAIMsgAtUtil.LJ(conversationId, str, str2);
    }

    public final void show(boolean z) {
        if (!isShowing()) {
            GifRecomReplyApi gifRecomReplyApi = getGifRecomReplyApi();
            if (gifRecomReplyApi != null) {
                gifRecomReplyApi.closePanel(true);
            }
            setState(new ALambdaS41S0010000_34(z, 5));
            requestToShow();
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onEvent(C1710490uVI event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(this.sessionInfo.getConversationId(), event.LIZ)) {
            IMLog.e("atChatBot", "not this conversation");
        } else {
            EventBus.getDefault().removeStickyEvent(event);
            addAIMention(new ALambdaS918S0100000_34(event, 109), "ai_chat", new Consumer() { // from class: X.04ZM
                @Override // io.reactivex.functions.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj) {
                }
            }, new Consumer() { // from class: X.02Lj
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addAIMention error: ");
                    sb.append(obj);
                    IMLog.e("atChatBot", StringBuilderCache.release(sb));
                }
            });
        }
    }

    public final void search(EditText editText) {
        Editable text;
        final String searchAtKey = getSearchAtKey(editText.getSelectionStart(), editText.getText(), true);
        if (searchAtKey != null && (text = editText.getText()) != null && text.length() != 0) {
            if (this.isAnimating) {
                TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0uk8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.doSearch(searchAtKey);
                    }
                });
                return;
            } else {
                doSearch(searchAtKey);
                return;
            }
        }
        dismiss(true);
    }

    @Override // X.C0FE8
    public void tryModifyAtIMContact(IMContact iMContact) {
        if (!(iMContact instanceof IMMember)) {
            return;
        }
        Iterator<T> it = this.atMemberListViewModel.pl1().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(next, iMContact)) {
                if (next != null) {
                    this.mSearchAtCallBack.LIZ((IMMember) iMContact, null);
                    return;
                }
            }
        }
        this.mSearchAtCallBack.LIZIZ((IMMember) iMContact, null);
    }

    public final void onMemberLoaded(List<? extends IMContact> list) {
        Pair<List<String>, List<String>> singleMentionIdsAndLabels;
        if (list != null && !list.isEmpty()) {
            List<IMContact> listUpdateAtAllItem = updateAtAllItem(list);
            show(true);
            this.atMembersListLiveData.setValue(listUpdateAtAllItem);
            if (this.isUpdate) {
                this.scrollToTopLiveData.setValue(Boolean.TRUE);
                this.isUpdate = false;
            }
        } else {
            dismiss(true);
        }
        SearchableEditText searchableEditText = this.inputEt;
        if (searchableEditText != null && (singleMentionIdsAndLabels = searchableEditText.getSingleMentionIdsAndLabels()) != null) {
            tryRefreshSelectState(singleMentionIdsAndLabels.getFirst(), singleMentionIdsAndLabels.getSecond());
        } else {
            tryRefreshSelectState(null, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0uk3] */
    public SingleChatAtLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.atMembersListLiveData = new MutableLiveData<>();
        this.forceNotifyLiveData = new MutableLiveData<>();
        this.scrollToTopLiveData = new MutableLiveData<>();
        this.refreshHeaderViewLiveData = new MutableLiveData<>();
        this.inputFuncCompatible$delegate = getInjectionAware().LJIIIZ(this, IInputFuncCompatible.class, null);
        this.inputMentionCompatible$delegate = getInjectionAware().LJIIIZ(this, IMentionCompatible.class, null);
        this.inputChatCompatible$delegate = getInjectionAware().LJI(this, IChatInputCompatible.class, null);
        this.inputDrawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.mentionApi$delegate = getInjectionAware().LJI(this, MentionServiceLogic.class, null);
        this.detailReplyPanel$delegate = getInjectionAware().LJI(this, IDetailReplyPanel.class, null);
        this.gifRecomReplyApi$delegate = getInjectionAware().LJI(this, GifRecomReplyApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJI(this, PanelApi.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.conversation = C1723450uqC.LIZ().LJII(getConversationId());
        this.mSearchAtCallBack = generateSearchAtCallBack();
        this.triggerFrom = "";
        SingleAtMemberListViewModel singleAtMemberListViewModel = (SingleAtMemberListViewModel) ViewModelProviders.of((Fragment) getInjectionAware().get(Fragment.class, null)).get(SingleAtMemberListViewModel.class);
        singleAtMemberListViewModel.v = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
        this.atMemberListViewModel = singleAtMemberListViewModel;
        singleAtMemberListViewModel.f1532t = sessionInfo != null ? sessionInfo.getConversationId() : null;
        this.textWatcher = new AbstractC1719650uk4() { // from class: X.0uk3
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                SearchableEditText inputEt;
                List<C1717130ug0> mentionSpans;
                if (!TextUtils.isEmpty(charSequence) && i3 == 0 && this.a && (inputEt = this.b.getInputEt()) != null && (mentionSpans = inputEt.getMentionSpans()) != null) {
                    SingleChatAtLogic singleChatAtLogic = this.b;
                    for (C1717130ug0 c1717130ug0 : mentionSpans) {
                        Range rangeLIZJ = c1717130ug0.LIZJ();
                        if (rangeLIZJ != null && c1717130ug0.LJ() == 0 && rangeLIZJ.contains(i, i + i2)) {
                            singleChatAtLogic.deleteSelectMember(c1717130ug0.LIZIZ());
                        }
                    }
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                int size;
                boolean zIsSendClear;
                if (!this.a || this.b.getInputEt() == null) {
                    return;
                }
                SearchableEditText inputEt = this.b.getInputEt();
                Intrinsics.checkNotNull(inputEt);
                Pair<List<String>, List<String>> singleMentionIdsAndLabels = inputEt.getSingleMentionIdsAndLabels();
                if (singleMentionIdsAndLabels != null) {
                    SingleChatAtLogic singleChatAtLogic = this.b;
                    size = singleMentionIdsAndLabels.getFirst().size() + singleMentionIdsAndLabels.getSecond().size();
                    singleChatAtLogic.tryRefreshSelectState(singleMentionIdsAndLabels.getFirst(), singleMentionIdsAndLabels.getSecond());
                } else {
                    this.b.tryRefreshSelectState(null, null);
                    size = 0;
                }
                SearchableEditText inputEt2 = this.b.getInputEt();
                if (inputEt2 == null || !inputEt2.i || size < 1) {
                    SingleChatAtLogic singleChatAtLogic2 = this.b;
                    SearchableEditText inputEt3 = singleChatAtLogic2.getInputEt();
                    Intrinsics.checkNotNull(inputEt3);
                    singleChatAtLogic2.search(inputEt3);
                    if (ImInputDrawerExp.LIZ(Integer.valueOf(this.b.sessionInfo.getChatType()))) {
                        zIsSendClear = this.b.getInputFuncCompatible().isSendClear();
                    } else {
                        zIsSendClear = this.b.getInputFuncCompatible().isSendClear();
                    }
                    if (zIsSendClear) {
                        this.b.dismiss(true);
                        this.b.atMemberListViewModel.f1555m.postValue(null);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi
    public void show(int i) {
        List<ChatBot> chatBots;
        List<ChatBot> chatBots2;
        if (i == GroupAtMemberListViewModel.GroupAtType.AI.getValue()) {
            IMLog2.LIZJ(IMModuleTag.GROUP_AI, "废弃的旧群bot at面板");
            return;
        }
        if (i == GroupAtMemberListViewModel.GroupAtType.AI_DOUBLE.getValue()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(getConversationId());
            if (conversationLJII != null && (chatBots = conversationLJII.getChatBots()) != null && !chatBots.isEmpty()) {
                if (conversationLJII != null && (chatBots2 = conversationLJII.getChatBots()) != null) {
                    Iterator<T> it = chatBots2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((ChatBot) next).isAiDouble()) {
                            if (next == null) {
                                break;
                            }
                        }
                    }
                } else {
                    IMLog.LIZJ("ai double is empty");
                    GroupAtMemberListViewModel.GroupAtType.DEFAULT.getValue();
                }
            } else {
                IMLog.LIZJ("bots is empty");
                GroupAtMemberListViewModel.GroupAtType.DEFAULT.getValue();
            }
        }
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            getInputFuncCompatible().addInputText("@");
            InputDrawerApi inputDrawerApi = getInputDrawerApi();
            if (inputDrawerApi != null) {
                inputDrawerApi.switchInput(4, true, false);
            }
            SearchableEditText searchableEditText = this.inputEt;
            if (searchableEditText != null) {
                searchableEditText.requestFocus();
                return;
            }
            return;
        }
        getInputFuncCompatible().addInputText("@");
        IChatInputCompatible inputChatCompatible = getInputChatCompatible();
        if (inputChatCompatible != null) {
            inputChatCompatible.switchInput(4, true, false);
        }
        EditText editTextView = getInputFuncCompatible().getEditTextView();
        if (!(editTextView instanceof SearchableEditText) || editTextView == null) {
            return;
        }
        editTextView.requestFocus();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi
    public Observable<IMMember> getPetAIMentionUser(Message msg, String str) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2.LJIIJ(IMModuleTag.PETAI, "getPetAIMentionUser", null);
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        if (!C1719990ukc.LIZIZ.LIZIZ().LIZLLL(this.conversation)) {
            publishSubjectCreate.onError(new Exception("no pet elf"));
            return publishSubjectCreate;
        }
        Disposable disposableSubscribe = this.atMemberListViewModel.Al1(AFLambdaS392S0000000_34.get$arr$(29)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS62S1300000_34(this, (SingleChatAtLogic) msg, (Message) publishSubjectCreate, (PublishSubject<IMMember>) str, (String) 2), 23), new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(publishSubjectCreate, (PublishSubject<IMMember>) 105), 23));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C03WC.LIZIZ(disposableSubscribe, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null));
        return publishSubjectCreate;
    }

    public final void tryRefreshSelectState(final List<String> list, List<String> list2) {
        this.refreshHeaderViewLiveData.setValue(Boolean.valueOf(C1748690vUu.LIZIZ(list2)));
        if (list != null && !list.isEmpty()) {
            List<IMContact> value = this.atMemberListViewModel.g.getValue();
            if (value != null && !value.isEmpty()) {
                this.atMemberListViewModel.f1555m.postValue(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(value), AFLambdaS392S0000000_34.get$arr$(30))), new Function1<IMMember, Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.at.SingleChatAtLogic$tryRefreshSelectState$selectedList$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(IMMember iMMember) {
                        boolean z;
                        IMMember it = iMMember;
                        Intrinsics.checkNotNullParameter(it, "it");
                        String uidS = it.getUidS();
                        if (uidS != null && list.contains(uidS)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                }), list.size())));
                return;
            }
            return;
        }
        this.atMemberListViewModel.f1555m.postValue(null);
    }

    public final String getSearchAtKey(int i, Editable editable, boolean z) {
        boolean z2;
        if (editable != null && editable.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && i != 0) {
            Iterator<Integer> it = RangesKt___RangesKt.until(0, i).iterator();
            Integer num = null;
            while (it.hasNext()) {
                Integer next = it.next();
                if (editable.charAt(next.intValue()) == '@') {
                    num = next;
                }
            }
            Integer num2 = num;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                MentionEditText.MentionSpan[] mentionSpanArr = (MentionEditText.MentionSpan[]) editable.getSpans(iIntValue, i, MentionEditText.MentionSpan.class);
                if (mentionSpanArr != null && mentionSpanArr.length != 0) {
                    return null;
                }
                String string = editable.subSequence(iIntValue + 1, i).toString();
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) " ", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) string, '\n', false, 2, (Object) null)) {
                    return null;
                }
                if (z) {
                    string = StringsKt__StringsKt.trim((CharSequence) string).toString();
                }
                if (string.length() > 24) {
                    return null;
                }
                return string;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi
    public void addAIMention(Function1<? super ChatBot, Boolean> function1, String str, Consumer<List<SingleChatAIMember>> consumer, Consumer<Throwable> consumer2) {
        boolean z;
        ChatRoomStateServiceLogic chatRoomStateServiceLogic;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add ai mention from ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        Conversation conversation = this.conversation;
        if (conversation != null && conversation.getConversationId() != null) {
            ChatRoomStateServiceLogic chatRoomStateServiceLogic2 = getChatRoomStateServiceLogic();
            if (chatRoomStateServiceLogic2 != null && chatRoomStateServiceLogic2.LJIJI(ChatRoomState.MULTI_CHOOSE)) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = null;
            if (z || ((chatRoomStateServiceLogic = getChatRoomStateServiceLogic()) != null && chatRoomStateServiceLogic.LJIJI(ChatRoomState.REPORT))) {
                IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add ai mention failed, chat room status error ");
                ChatRoomStateServiceLogic chatRoomStateServiceLogic3 = getChatRoomStateServiceLogic();
                if (chatRoomStateServiceLogic3 != null) {
                    boolValueOf = Boolean.valueOf(chatRoomStateServiceLogic3.LJIJI(ChatRoomState.MULTI_CHOOSE));
                }
                sb2.append(boolValueOf);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                if (consumer2 != null) {
                    consumer2.accept(new Exception("add ai mention failed, chat room status error"));
                    return;
                }
                return;
            }
            if (!C1719990ukc.LIZIZ.LIZIZ().LIZLLL(this.conversation)) {
                return;
            }
            Disposable disposableSubscribe = this.atMemberListViewModel.Al1(function1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS115S1200000_34((Consumer) consumer, (Consumer<List<SingleChatAIMember>>) this, (SingleChatAtLogic) str, (String) 0), 23), new AConsumerS121S0100000_34(new ALambdaS130S1100000_4(str, (String) consumer2, (Consumer<Throwable>) 9), 23));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C03WC.LIZIZ(disposableSubscribe, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null));
        }
    }
}
