package com.ss.android.ugc.aweme.im.business.chat.feature.at;

import X.AbstractC1719650uk4;
import X.C0FE8;
import X.C0FSO;
import X.C1717130ug0;
import X.C1719620uk1;
import X.C1719710ukA;
import X.C1719790ukI;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433414qf;
import X.C20433614qh;
import X.C2285208qd;
import X.C398660FdN;
import X.InterfaceC1719700uk9;
import X.InterfaceC1734660v8H;
import X.InterfaceC375860Ehh;
import android.content.Context;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMGroupAIAcbQuickExp;
import com.ss.android.ugc.aweme.im.business.awemereplypage.IDetailReplyPanel;
import com.ss.android.ugc.aweme.im.business.awemereplypage.ReplyKeyboardDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MentionServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.adapter.NewAtMemberAdapter;
import com.ss.android.ugc.aweme.im.business.group.adapter.NewAtMemberAdapterHorizontal;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupMemberVersionExp;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupMemberVersionSetting;
import com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.MangoAIPhase2Setting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.AIIMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.random.Random;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class GroupAtLogic extends PriorityLogic<C1719790ukI> implements GroupAtApi, C0FE8 {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1719710ukA Companion;
    public final MutableLiveData<List<IMContact>> atMembersListLiveData;
    public int checkCount;
    public Conversation conversation;
    public final ReadOnlyProperty detailReplyPanel$delegate;
    public final MutableLiveData<Boolean> forceNotifyLiveData;
    public final ReadOnlyProperty gifRecomReplyApi$delegate;
    public GroupAtMemberListViewModel groupAtMemberListViewModel;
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
    public final MutableLiveData<Boolean> removeOrAddHeaderViewLiveData;
    public final MutableLiveData<Boolean> scrollToTopLiveData;
    public final SessionInfo sessionInfo;
    public final C1719620uk1 textWatcher;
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

    public final MutableLiveData<Boolean> getRemoveOrAddHeaderViewLiveData() {
        return this.removeOrAddHeaderViewLiveData;
    }

    public final MutableLiveData<Boolean> getScrollToTopLiveData() {
        return this.scrollToTopLiveData;
    }

    public final boolean isAnimating() {
        return this.isAnimating;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi
    public boolean isShowing() {
        return this.isShowing;
    }

    public final boolean isUpdate() {
        return this.isUpdate;
    }

    private final InterfaceC1719700uk9 generateSearchAtCallBack() {
        return new InterfaceC1719700uk9() { // from class: X.0uk0
            @Override // X.InterfaceC1719700uk9
            public final void LIZ(IMMember iMMember, AtCollectionType atCollectionType) {
                boolean z;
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
                if ((iMMember instanceof AIIMMember) && ((AIIMMember) iMMember).isMangoAIMention()) {
                    z = true;
                    this.LIZ.textWatcher.a = false;
                } else {
                    z = false;
                }
                SearchableEditText inputEt3 = this.LIZ.getInputEt();
                if (inputEt3 != null) {
                    inputEt3.setDeleting(true);
                }
                this.LIZ.getInputMentionCompatible().removeMentionText(iMMember);
                this.LIZ.getInputMentionCompatible().removeMentionText(atCollectionType);
                SearchableEditText inputEt4 = this.LIZ.getInputEt();
                if (inputEt4 != null) {
                    inputEt4.setDeleting(false);
                }
                if (!z) {
                    return;
                }
                this.LIZ.textWatcher.a = true;
            }

            @Override // X.InterfaceC1719700uk9
            public final void LIZIZ(IMMember iMMember, AtCollectionType atCollectionType) {
                String strFindMangoAIMentionText;
                String strFindMangoAIMentionText2;
                String str = "";
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.LIZ.sessionInfo.getChatType()))) {
                    if (this.LIZ.getInputEt() != null) {
                        SearchableEditText inputEt = this.LIZ.getInputEt();
                        Intrinsics.checkNotNull(inputEt);
                        Editable text = inputEt.getText();
                        SearchableEditText inputEt2 = this.LIZ.getInputEt();
                        Intrinsics.checkNotNull(inputEt2);
                        int selectionStart = inputEt2.getSelectionStart();
                        InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
                        SearchableEditText inputEt3 = this.LIZ.getInputEt();
                        Intrinsics.checkNotNull(inputEt3);
                        String strLJIILL = interfaceC1749770vWeLJFF.LJIILL(selectionStart, inputEt3.getText(), false);
                        if (strLJIILL != null) {
                            str = strLJIILL;
                        }
                        this.LIZ.textWatcher.a = false;
                        if (text != null) {
                            text.delete(selectionStart - str.length(), selectionStart);
                        }
                        if (iMMember != null) {
                            GroupAtLogic groupAtLogic = this.LIZ;
                            if (groupAtLogic.getInputMentionCompatible() instanceof ReplyKeyboardDialogFragment) {
                                groupAtLogic.getInputMentionCompatible().addMentionText(iMMember, null);
                            } else {
                                MentionServiceLogic mentionApi = groupAtLogic.getMentionApi();
                                if (mentionApi != null) {
                                    mentionApi.addMentionText(iMMember, null);
                                }
                            }
                        }
                        if (iMMember instanceof AIIMMember) {
                            AIIMMember aIIMMember = (AIIMMember) iMMember;
                            if (aIIMMember.isMangoAIMention() && (strFindMangoAIMentionText2 = this.LIZ.findMangoAIMentionText(aIIMMember)) != null) {
                                GroupAtLogic groupAtLogic2 = this.LIZ;
                                IMModuleTag iMModuleTag = IMModuleTag.MANGO_AI;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("findMangoAIMentionText1,text =");
                                sb.append(strFindMangoAIMentionText2);
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                groupAtLogic2.getInputFuncCompatible().addInputText(strFindMangoAIMentionText2);
                            }
                        }
                        if (atCollectionType != null) {
                            GroupAtLogic groupAtLogic3 = this.LIZ;
                            if (groupAtLogic3.getInputMentionCompatible() instanceof ReplyKeyboardDialogFragment) {
                                groupAtLogic3.getInputMentionCompatible().addMentionText(atCollectionType, null, null);
                            } else {
                                MentionServiceLogic mentionApi2 = groupAtLogic3.getMentionApi();
                                if (mentionApi2 != null) {
                                    mentionApi2.addMentionText(atCollectionType, null, null);
                                }
                            }
                        }
                        this.LIZ.textWatcher.a = true;
                        return;
                    }
                    return;
                }
                if (this.LIZ.getInputEt() == null) {
                    return;
                }
                SearchableEditText inputEt4 = this.LIZ.getInputEt();
                Intrinsics.checkNotNull(inputEt4);
                Editable text2 = inputEt4.getText();
                SearchableEditText inputEt5 = this.LIZ.getInputEt();
                Intrinsics.checkNotNull(inputEt5);
                int selectionStart2 = inputEt5.getSelectionStart();
                InterfaceC1749770vWe interfaceC1749770vWeLJFF2 = C1838840xqJ.LIZIZ.LJFF();
                SearchableEditText inputEt6 = this.LIZ.getInputEt();
                Intrinsics.checkNotNull(inputEt6);
                String strLJIILL2 = interfaceC1749770vWeLJFF2.LJIILL(selectionStart2, inputEt6.getText(), false);
                if (strLJIILL2 != null) {
                    str = strLJIILL2;
                }
                this.LIZ.textWatcher.a = false;
                if (text2 != null) {
                    text2.delete(selectionStart2 - str.length(), selectionStart2);
                }
                if (iMMember != null) {
                    this.LIZ.getInputMentionCompatible().addMentionText(iMMember, null);
                }
                if (iMMember instanceof AIIMMember) {
                    AIIMMember aIIMMember2 = (AIIMMember) iMMember;
                    if (aIIMMember2.isMangoAIMention() && (strFindMangoAIMentionText = this.LIZ.findMangoAIMentionText(aIIMMember2)) != null) {
                        GroupAtLogic groupAtLogic4 = this.LIZ;
                        IMModuleTag iMModuleTag2 = IMModuleTag.MANGO_AI;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("findMangoAIMentionText2,text =");
                        sb2.append(strFindMangoAIMentionText);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        groupAtLogic4.getInputFuncCompatible().addInputText(strFindMangoAIMentionText);
                    }
                }
                if (atCollectionType != null) {
                    this.LIZ.getInputMentionCompatible().addMentionText(atCollectionType, null, null);
                }
                this.LIZ.textWatcher.a = true;
            }
        };
    }

    public final boolean isFromHalfScreen() {
        return this.sessionInfo.getFromHalfScreen();
    }

    public final void onRealShow() {
        sendHorizontalMentionAtEvent("show");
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

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        requestToHide();
        observeMemberLoad();
        observerPanelChange();
        observeInputState();
    }

    public final boolean supportAtAllMember() {
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        return GroupConfigsManager.LJJJJZI(this.conversation);
    }

    private final void observerPanelChange() {
        PanelApi panelApi = getPanelApi();
        if (panelApi != null) {
            panelApi.addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0uk5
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
            detailReplyPanel.addKeyboardChangeListener(new ALambdaS918S0100000_34(this, 94));
        }
    }

    public final void afterRealDismiss() {
        String str;
        List<IMContact> listPl1 = this.groupAtMemberListViewModel.pl1();
        if (listPl1 != null && !listPl1.isEmpty()) {
            if (listPl1.size() > 1) {
                str = "multi_click";
            } else {
                str = "single_click";
            }
            sendHorizontalMentionAtEvent(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi
    public boolean canFullScreenChange() {
        return C1722330uoO.LIZJ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), Boolean.valueOf(this.sessionInfo.getChatWallpaperSet()), this.sessionInfo.getConversationId());
    }

    public final String getConversationId() {
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo instanceof ThreadSessionInfo) {
            return ((ThreadSessionInfo) sessionInfo).getAttachedConversationId();
        }
        return sessionInfo.getConversationId();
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
        GroupAtMemberListViewModel groupAtMemberListViewModel = this.groupAtMemberListViewModel;
        groupAtMemberListViewModel.ul1(1);
        groupAtMemberListViewModel.g.observe(getOwner(), new C2285208qd(new ALambdaS918S0100000_34(this, 91)));
        groupAtMemberListViewModel.f1555m.observe(getOwner(), new C2285208qd(new ALambdaS918S0100000_34(this, 92)));
        groupAtMemberListViewModel.i.observe(getOwner(), new C2285208qd(new ALambdaS918S0100000_34(this, 93)));
        groupAtMemberListViewModel.q.observe(getOwner(), new C2285208qd(new ALambdaS892S0100000_8(groupAtMemberListViewModel, 178)));
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0ukA] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupAtLogic.class, "inputFuncCompatible", "getInputFuncCompatible()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/IInputFuncCompatible;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupAtLogic.class, "inputMentionCompatible", "getInputMentionCompatible()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/IMentionCompatible;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupAtLogic.class, "inputChatCompatible", "getInputChatCompatible()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/IChatInputCompatible;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GroupAtLogic.class, "inputDrawerApi", "getInputDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GroupAtLogic.class, "mentionApi", "getMentionApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/MentionServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GroupAtLogic.class, "detailReplyPanel", "getDetailReplyPanel()Lcom/ss/android/ugc/aweme/im/business/awemereplypage/IDetailReplyPanel;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GroupAtLogic.class, "gifRecomReplyApi", "getGifRecomReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/emojihorizontal/gifreply/GifRecomReplyApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GroupAtLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
        Companion = new Object() { // from class: X.0ukA
        };
    }

    public final void setAnimating(boolean z) {
        this.isAnimating = z;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi
    public void setShowing(boolean z) {
        this.isShowing = z;
    }

    public final void setUpdate(boolean z) {
        this.isUpdate = z;
    }

    public final void deleteSelectMember(String str) {
        this.groupAtMemberListViewModel.kl1(str);
    }

    public final void onMemberSelected(List<? extends IMContact> list) {
        this.forceNotifyLiveData.setValue(Boolean.TRUE);
    }

    public final void setModelType(int i) {
        this.groupAtMemberListViewModel.v = i;
    }

    private final void sendHorizontalMentionAtEvent(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", str);
        C1866710yZG.LJFF("chat_mention_list", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi
    public void atGroupAssistantAI(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass1(enterMethod, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi
    public void dismiss(boolean z) {
        if (isShowing()) {
            setState(new ALambdaS41S0010000_34(z, 2));
            requestToHide();
        }
        GroupAtMemberListViewModel groupAtMemberListViewModel = this.groupAtMemberListViewModel;
        groupAtMemberListViewModel.v = 0;
        groupAtMemberListViewModel.x = null;
        groupAtMemberListViewModel.w = null;
    }

    public final void doSearch(String str) {
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            this.groupAtMemberListViewModel.search(str);
        } else {
            this.isUpdate = true;
            this.groupAtMemberListViewModel.refresh();
        }
    }

    public final NewAtMemberAdapter generateRvAdapter(RecyclerView recyclerView) {
        return new NewAtMemberAdapterHorizontal(this, this.groupAtMemberListViewModel, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), recyclerView);
    }

    public final void show(boolean z) {
        if (!isShowing()) {
            GifRecomReplyApi gifRecomReplyApi = getGifRecomReplyApi();
            if (gifRecomReplyApi != null) {
                gifRecomReplyApi.closePanel(true);
            }
            setState(new ALambdaS41S0010000_34(z, 3));
            requestToShow();
        }
    }

    public final void onMemberSearched(List<? extends IMContact> list) {
        if (list != null && !list.isEmpty()) {
            this.removeOrAddHeaderViewLiveData.setValue(Boolean.FALSE);
            show(true);
            this.scrollToTopLiveData.setValue(Boolean.TRUE);
            this.atMembersListLiveData.setValue(list);
            return;
        }
        dismiss(true);
    }

    public final void search(EditText editText) {
        Editable text;
        final String strLJIILL = C1838840xqJ.LIZIZ.LJFF().LJIILL(editText.getSelectionStart(), editText.getText(), true);
        if (strLJIILL != null && (text = editText.getText()) != null && text.length() != 0) {
            if (this.isAnimating) {
                TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0uk7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.doSearch(strLJIILL);
                    }
                });
                return;
            } else {
                doSearch(strLJIILL);
                return;
            }
        }
        dismiss(true);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtLogic$atGroupAssistantAI$1", f = "GroupAtLogic.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtLogic$atGroupAssistantAI$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $enterMethod;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$enterMethod = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupAtLogic.this.new AnonymousClass1(this.$enterMethod, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IMMember iMMember;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                GroupAtMemberListViewModel groupAtMemberListViewModel = GroupAtLogic.this.groupAtMemberListViewModel;
                this.label = 1;
                obj = groupAtMemberListViewModel.Bl1(49L, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List list = (List) obj;
            if (list != null && (iMMember = (IMMember) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
                String str = this.$enterMethod;
                GroupAtLogic groupAtLogic = GroupAtLogic.this;
                C0FSO.LIZ(groupAtLogic.conversation, iMMember.getUidS(), str);
                if (ImInputDrawerExp.LIZ(Boxing.boxInt(groupAtLogic.sessionInfo.getChatType()))) {
                    MentionServiceLogic mentionApi = groupAtLogic.getMentionApi();
                    if (mentionApi != null) {
                        mentionApi.addMentionText(iMMember, null);
                    }
                } else {
                    groupAtLogic.getInputMentionCompatible().addMentionText(iMMember, null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtLogic$showMangoAIAt$2", f = "GroupAtLogic.kt", i = {}, l = {597}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtLogic$showMangoAIAt$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $source;
        public int label;
        public final /* synthetic */ GroupAtLogic this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, GroupAtLogic groupAtLogic, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$source = str;
            this.this$0 = groupAtLogic;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$source, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(this.$source, "incentive_task_panel")) {
                    j = 500;
                } else {
                    j = 0;
                }
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            EditText editTextView = this.this$0.getInputFuncCompatible().getEditTextView();
            if ((editTextView instanceof SearchableEditText) && editTextView != null) {
                Boxing.boxBoolean(editTextView.requestFocus());
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtLogic$showMangoAIAt$3", f = "GroupAtLogic.kt", i = {}, l = {610}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtLogic$showMangoAIAt$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $source;
        public int label;
        public final /* synthetic */ GroupAtLogic this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, GroupAtLogic groupAtLogic, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$source = str;
            this.this$0 = groupAtLogic;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$source, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(this.$source, "incentive_task_panel")) {
                    j = 500;
                } else {
                    j = 0;
                }
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            EditText editTextView = this.this$0.getInputFuncCompatible().getEditTextView();
            if ((editTextView instanceof SearchableEditText) && editTextView != null) {
                Boxing.boxBoolean(editTextView.requestFocus());
            }
            return Unit.INSTANCE;
        }
    }

    public final String findMangoAIMentionText(AIIMMember aIIMMember) {
        List<String> list;
        int size;
        String str;
        String str2 = this.groupAtMemberListViewModel.x;
        if (str2 != null) {
            if (str2.length() > 0) {
                return str2;
            }
            this.groupAtMemberListViewModel.x = null;
        }
        IMUser imUser = aIIMMember.getImUser();
        if (imUser == null) {
            return null;
        }
        C398660FdN c398660FdN = MangoAIPhase2Setting.LIZ;
        String uid = imUser.getUid();
        Map<String, List<String>> mapLIZIZ = ((C398660FdN) MangoAIPhase2Setting.LIZIZ.getValue()).LIZIZ();
        if (mapLIZIZ != null && (list = mapLIZIZ.get(uid)) != null && (size = list.size()) != 0) {
            if (size != 1) {
                str = list.get(Random.Default.nextInt(list.size()));
            } else {
                str = list.get(0);
            }
            if (str != null) {
                return str;
            }
        }
        return null;
    }

    public final void selectBy(AtCollectionType atCollectionType) {
        List<C1717130ug0> mentionSpans;
        boolean z;
        Intrinsics.checkNotNullParameter(atCollectionType, "atCollectionType");
        SearchableEditText searchableEditText = this.inputEt;
        if (searchableEditText != null && (mentionSpans = searchableEditText.getMentionSpans()) != null) {
            Iterator<T> it = mentionSpans.iterator();
            while (true) {
                z = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C1717130ug0 c1717130ug0 = (C1717130ug0) next;
                if (c1717130ug0.LJ() == 2 && StringsKt__StringsJVMKt.equals$default(c1717130ug0.LIZIZ(), String.valueOf(atCollectionType.getType()), false, 2, null)) {
                    if (next != null) {
                        z = true;
                        this.mSearchAtCallBack.LIZ(null, atCollectionType);
                    }
                }
            }
            this.mSearchAtCallBack.LIZIZ(null, atCollectionType);
            this.refreshHeaderViewLiveData.setValue(Boolean.valueOf(!z));
        }
    }

    @Override // X.C0FE8
    public void tryModifyAtIMContact(IMContact iMContact) {
        Object next;
        if (!(iMContact instanceof IMMember)) {
            return;
        }
        Iterator<T> it = this.groupAtMemberListViewModel.pl1().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next, iMContact)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next != null) {
            this.mSearchAtCallBack.LIZ((IMMember) iMContact, null);
        } else {
            this.mSearchAtCallBack.LIZIZ((IMMember) iMContact, null);
        }
        if ((iMContact instanceof AIIMMember) && ((AIIMMember) iMContact).isMangoAIMention()) {
            dismiss(true);
            PanelApi panelApi = getPanelApi();
            if (panelApi != null) {
                panelApi.switchPanel(-2, "at_group_ai", false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0uk1] */
    public GroupAtLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.atMembersListLiveData = new MutableLiveData<>();
        this.forceNotifyLiveData = new MutableLiveData<>();
        this.scrollToTopLiveData = new MutableLiveData<>();
        this.removeOrAddHeaderViewLiveData = new MutableLiveData<>();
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
        this.conversation = C1723450uqC.LIZ().LJII(getConversationId());
        this.mSearchAtCallBack = generateSearchAtCallBack();
        this.triggerFrom = "";
        GroupAtMemberListViewModel groupAtMemberListViewModel = (GroupAtMemberListViewModel) ViewModelProviders.of((Fragment) getInjectionAware().get(Fragment.class, null)).get(GroupAtMemberListViewModel.class);
        this.groupAtMemberListViewModel = groupAtMemberListViewModel;
        groupAtMemberListViewModel.f = 13;
        groupAtMemberListViewModel.f1532t = sessionInfo.getConversationId();
        groupAtMemberListViewModel.u = sessionInfo.isThreadChat();
        this.groupAtMemberListViewModel.A = new InterfaceC375860Ehh() { // from class: X.0ugp
            @Override // X.InterfaceC375860Ehh
            public final void LIZ() {
                C395700FWr.LIZ((Context) this.LIZ.getInjectionAware().get(Context.class, null), this.LIZ.getConversationId());
            }

            @Override // X.InterfaceC375860Ehh
            public final void LIZIZ() {
                this.LIZ.dismiss(true);
                IMLog2.LJIIJ(IMModuleTag.MANGO_AI, "showAIDoubleInvitePanel", null);
                Context context = (Context) this.LIZ.getInjectionAware().get(Context.class, null);
                String conversationId = this.LIZ.sessionInfo.getConversationId();
                HashMap map = new HashMap();
                map.put("enter_from", "chat");
                map.put("enter_method", "click_more");
                AIDoubleManageUtils.LJII(context, "at_panel_more", conversationId, map);
            }
        };
        this.textWatcher = new AbstractC1719650uk4() { // from class: X.0uk1
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                SearchableEditText inputEt;
                List<C1717130ug0> mentionSpans;
                if (!TextUtils.isEmpty(charSequence) && i3 == 0 && this.a && (inputEt = this.b.getInputEt()) != null && (mentionSpans = inputEt.getMentionSpans()) != null) {
                    GroupAtLogic groupAtLogic = this.b;
                    for (C1717130ug0 c1717130ug0 : mentionSpans) {
                        Range rangeLIZJ = c1717130ug0.LIZJ();
                        if (rangeLIZJ != null && c1717130ug0.LJ() == 0 && rangeLIZJ.contains(i, i + i2)) {
                            groupAtLogic.deleteSelectMember(c1717130ug0.LIZIZ());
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
                    GroupAtLogic groupAtLogic = this.b;
                    size = singleMentionIdsAndLabels.getFirst().size() + singleMentionIdsAndLabels.getSecond().size();
                    groupAtLogic.tryRefreshSelectState(singleMentionIdsAndLabels.getFirst(), singleMentionIdsAndLabels.getSecond());
                } else {
                    this.b.tryRefreshSelectState(null, null);
                    size = 0;
                }
                SearchableEditText inputEt2 = this.b.getInputEt();
                Intrinsics.checkNotNull(inputEt2);
                if (!inputEt2.i || size < 1) {
                    GroupAtLogic groupAtLogic2 = this.b;
                    SearchableEditText inputEt3 = groupAtLogic2.getInputEt();
                    Intrinsics.checkNotNull(inputEt3);
                    groupAtLogic2.search(inputEt3);
                    if (ImInputDrawerExp.LIZ(Integer.valueOf(this.b.sessionInfo.getChatType()))) {
                        zIsSendClear = this.b.getInputFuncCompatible().isSendClear();
                    } else {
                        zIsSendClear = this.b.getInputFuncCompatible().isSendClear();
                    }
                    if (zIsSendClear) {
                        this.b.dismiss(true);
                        this.b.groupAtMemberListViewModel.f1555m.postValue(null);
                    }
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> updateAtAllItem(java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r10) {
        /*
            r9 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            if (r10 == 0) goto La
            r3.addAll(r10)
        La:
            com.bytedance.im.core.model.Conversation r0 = r9.conversation
            r4 = 0
            if (r0 == 0) goto Le7
            com.bytedance.im.core.model.Member r6 = r0.getMember()
        L13:
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager r0 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LIZ
            com.bytedance.im.core.model.Conversation r0 = r9.conversation
            java.lang.String r5 = ""
            if (r0 == 0) goto L21
            java.lang.String r2 = r0.getConversationId()
            if (r2 != 0) goto L22
        L21:
            r2 = r5
        L22:
            if (r6 == 0) goto Le3
            long r0 = r6.getUid()
            r6.getSecUid()
        L2b:
            com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember r1 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LJI(r0, r2, r5)
            if (r1 == 0) goto Le0
            com.bytedance.im.core.model.Member r0 = r1.getMember()
        L35:
            boolean r6 = X.C1711230uWU.LIZJ(r0)
            if (r1 == 0) goto Ldd
            com.bytedance.im.core.model.Member r0 = r1.getMember()
        L3f:
            boolean r2 = X.C1711230uWU.LIZIZ(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r9.sessionInfo
            boolean r5 = r0 instanceof com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r9.removeOrAddHeaderViewLiveData
            r7 = 0
            if (r6 != 0) goto L4e
            if (r2 == 0) goto Lda
        L4e:
            com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel r0 = r9.groupAtMemberListViewModel
            int r0 = r0.v
            if (r0 != 0) goto Lda
            if (r5 != 0) goto Lda
            r0 = 1
        L57:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.setValue(r0)
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r9.getConversationId()
            com.bytedance.im.core.model.Conversation r8 = r1.LJII(r0)
            com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel r0 = r9.groupAtMemberListViewModel
            java.lang.Boolean r0 = r0.w
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupSupportAiSetting r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupSupportAiSetting.INSTANCE
            boolean r0 = r0.isEnable()
            if (r0 == 0) goto Lb3
            if (r5 != 0) goto Lb3
            com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel r0 = r9.groupAtMemberListViewModel
            int r2 = r0.v
            com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel$GroupAtType r1 = com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel.GroupAtType.AI_DOUBLE_MANGO
            int r0 = r1.getValue()
            if (r2 != r0) goto Lb3
            if (r8 == 0) goto L98
            java.util.List r0 = r8.getChatBots()
            if (r0 == 0) goto L98
            int r7 = r0.size()
        L98:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.MangoAIPhase2Setting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0FdN r0 = (X.C398660FdN) r0
            int r0 = r0.LIZ()
            if (r7 >= r0) goto Lb3
            com.ss.android.ugc.aweme.im.business.group.adapter.FakeSearchMoreAiIMContact r0 = new com.ss.android.ugc.aweme.im.business.group.adapter.FakeSearchMoreAiIMContact
            r0.<init>(r1)
            r3.add(r0)
        Lae:
            com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel r0 = r9.groupAtMemberListViewModel
            r0.w = r4
            return r3
        Lb3:
            com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel r0 = r9.groupAtMemberListViewModel
            java.lang.Boolean r0 = r0.w
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto Lae
            boolean r0 = com.ss.android.ugc.aweme.im.group.api.exp.IMGroupEnableAssistantAI.LIZ()
            if (r0 == 0) goto Lae
            if (r5 != 0) goto Lae
            com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel r0 = r9.groupAtMemberListViewModel
            int r2 = r0.v
            com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel$GroupAtType r1 = com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel.GroupAtType.AI_SATISFY_ROLE
            int r0 = r1.getValue()
            if (r2 != r0) goto Lae
            com.ss.android.ugc.aweme.im.business.group.adapter.FakeSearchMoreAiIMContact r0 = new com.ss.android.ugc.aweme.im.business.group.adapter.FakeSearchMoreAiIMContact
            r0.<init>(r1)
            r3.add(r0)
            goto Lae
        Lda:
            r0 = 0
            goto L57
        Ldd:
            r0 = r4
            goto L3f
        Le0:
            r0 = r4
            goto L35
        Le3:
            r0 = 0
            goto L2b
        Le7:
            r6 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtLogic.updateAtAllItem(java.util.List):java.util.List");
    }

    public final void onMemberLoaded(List<? extends IMContact> list) {
        Pair<List<String>, List<String>> singleMentionIdsAndLabels;
        if (list != null && !list.isEmpty()) {
            GroupAtMemberListViewModel groupAtMemberListViewModel = this.groupAtMemberListViewModel;
            if (groupAtMemberListViewModel.B > 0) {
                groupAtMemberListViewModel.C = System.currentTimeMillis();
            }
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
        String conversationId = null;
        if (searchableEditText != null && (singleMentionIdsAndLabels = searchableEditText.getSingleMentionIdsAndLabels()) != null) {
            tryRefreshSelectState(singleMentionIdsAndLabels.getFirst(), singleMentionIdsAndLabels.getSecond());
        } else {
            tryRefreshSelectState(null, null);
        }
        if (IMGroupMemberVersionExp.INSTANCE.isEnable(this.conversation) && this.checkCount < ImGroupMemberVersionSetting.INSTANCE.getValue().getSceneAtCheckCount()) {
            this.checkCount++;
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            Conversation conversation = this.conversation;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            }
            c20433414qfLIZ.getClass();
            C20433614qh.LJ().U1(conversationId);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi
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
                    IMLog.LIZJ("ai double is empty");
                    i = GroupAtMemberListViewModel.GroupAtType.DEFAULT.getValue();
                } else {
                    IMLog.LIZJ("ai double is empty");
                    i = GroupAtMemberListViewModel.GroupAtType.DEFAULT.getValue();
                }
            } else {
                IMLog.LIZJ("bots is empty");
                i = GroupAtMemberListViewModel.GroupAtType.DEFAULT.getValue();
            }
        } else {
            GroupAtMemberListViewModel.GroupAtType groupAtType = GroupAtMemberListViewModel.GroupAtType.AI_DOUBLE_MANGO;
            if (i == groupAtType.getValue()) {
                showMangoAIAt(groupAtType.getValue(), getConversationId(), null, false, null, null);
                return;
            }
        }
        this.groupAtMemberListViewModel.v = i;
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

    public final void tryRefreshSelectState(final List<String> list, List<String> list2) {
        this.refreshHeaderViewLiveData.setValue(Boolean.valueOf(C1748690vUu.LIZIZ(list2)));
        if (list != null && !list.isEmpty()) {
            List<IMContact> value = this.groupAtMemberListViewModel.g.getValue();
            if (value != null && !value.isEmpty()) {
                this.groupAtMemberListViewModel.f1555m.postValue(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(value), AFLambdaS392S0000000_34.get$arr$(28))), new Function1<IMMember, Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtLogic$tryRefreshSelectState$selectedList$2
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
        this.groupAtMemberListViewModel.f1555m.postValue(null);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi
    public void showMangoAIAt(int i, String str, String str2, boolean z, String str3, List<Long> list) {
        boolean z2;
        Conversation conversation;
        List<ChatBot> chatBots;
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_AI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showMangoAIAt, solidAITip=");
        sb.append(str2);
        sb.append(", addInviteEntrance=");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!Intrinsics.areEqual(str, getConversationId())) {
            return;
        }
        if (C1748690vUu.LIZIZ(list) && ((Boolean) IMGroupAIAcbQuickExp.LIZ.getValue()).booleanValue() && (conversation = this.conversation) != null && (chatBots = conversation.getChatBots()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : chatBots) {
                if (((ChatBot) obj).isEnable()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == 1 && ((ChatBot) CollectionsKt___CollectionsKt.first((List) arrayList)).isGroupAssistAIBot()) {
                atGroupAssistantAI("click_action_bar");
                return;
            }
        }
        GroupAtMemberListViewModel groupAtMemberListViewModel = this.groupAtMemberListViewModel;
        groupAtMemberListViewModel.v = i;
        groupAtMemberListViewModel.y = list;
        if (z && AIDoubleManageUtils.LIZLLL(this.conversation)) {
            z2 = true;
        } else {
            z2 = false;
        }
        groupAtMemberListViewModel.w = Boolean.valueOf(z2);
        groupAtMemberListViewModel.x = str2;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            getInputFuncCompatible().addInputText("@");
            InputDrawerApi inputDrawerApi = getInputDrawerApi();
            if (inputDrawerApi != null) {
                inputDrawerApi.switchInput(4, true, false);
            }
            BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass2(str3, this, null), 3, null);
            return;
        }
        getInputFuncCompatible().addInputText("@");
        IChatInputCompatible inputChatCompatible = getInputChatCompatible();
        if (inputChatCompatible != null) {
            inputChatCompatible.switchInput(4, true, false);
        }
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass3(str3, this, null), 3, null);
    }
}
