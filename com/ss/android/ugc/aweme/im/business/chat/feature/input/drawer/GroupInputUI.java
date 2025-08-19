package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer;

import X.AbstractC1717930uhI;
import X.C0K09;
import X.C0UWX;
import X.C1707880uR5;
import X.C1711260uWX;
import X.C1711310uWc;
import X.C1719420ujh;
import X.C1722330uoO;
import X.C1740710vI2;
import X.InterfaceC1709380uTV;
import X.InterfaceC1715960ue7;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.SubDraftTitleComponent;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.GroupInputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.FeaturePanelChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread.ThreadSupportInputServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS210S1100000_34;
import kotlin.jvm.internal.ALambdaS84S0100100_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS99S1300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupInputUI extends InputUI<GroupInputLogic> implements GroupInputApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final InterfaceC1715960ue7 actionParam;
    public final ReadOnlyProperty disableInputActionApi$delegate;
    public final ReadOnlyProperty groupSilentServiceLogic$delegate;
    public View inputSilentLayout;
    public Drawable inputSilentLayoutBg;
    public DmtTextView inputSilentTv;
    public final SessionInfo sessionInfo;
    public C1711310uWc silentData;
    public C1711260uWX threadSilent;
    public final ReadOnlyProperty threadSupportInputServiceLogic$delegate;

    /* renamed from: getActionParam, reason: collision with other method in class */
    public InterfaceC1715960ue7 m867getActionParam() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        m867getActionParam();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UWX provideInitialState() {
        return new C0UWX(0);
    }

    private final DisableInputActionApi getDisableInputActionApi() {
        return (DisableInputActionApi) this.disableInputActionApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final GroupSilentServiceLogic getGroupSilentServiceLogic() {
        return (GroupSilentServiceLogic) this.groupSilentServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ThreadSupportInputServiceLogic getThreadSupportInputServiceLogic() {
        return (ThreadSupportInputServiceLogic) this.threadSupportInputServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public GroupInputLogic provideLogic() {
        return new GroupInputLogic(getInjectionAware());
    }

    private final View obtainEditLayout() {
        LinearLayout linearLayout;
        LinearLayout editLayout = getEditLayout();
        if (editLayout != null) {
            return editLayout;
        }
        AbstractC1717930uhI inputViewStyleHolder = getInputViewStyleHolder();
        if (inputViewStyleHolder != null) {
            linearLayout = inputViewStyleHolder.h;
        } else {
            linearLayout = null;
        }
        setEditLayout(linearLayout);
        return getEditLayout();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI
    public String getInitialHint() {
        if (this.sessionInfo.isThreadChat()) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114270);
            Intrinsics.checkNotNull(string);
            return string;
        }
        return super.getInitialHint();
    }

    public final void hide() {
        LinearLayout editLayout = getEditLayout();
        if (editLayout != null) {
            C1707880uR5.LIZLLL(editLayout);
        }
        View bottomDivider = getBottomDivider();
        if (bottomDivider != null) {
            C1707880uR5.LIZLLL(bottomDivider);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI
    public void onChatBusinessInfoReady() {
        FeaturePanelChannelItemView featurePanelChannelItemViewLJJII;
        super.onChatBusinessInfoReady();
        AbstractC1717930uhI inputViewStyleHolder = getInputViewStyleHolder();
        if (inputViewStyleHolder != null && (featurePanelChannelItemViewLJJII = inputViewStyleHolder.LJJII()) != null) {
            featurePanelChannelItemViewLJJII.LJIIL(getMSessionInfo());
        }
    }

    public final void switchSilent() {
        if (this.inputSilentLayout != null) {
            setSilentLayoutVisibility();
            return;
        }
        View viewObtainEditLayout = obtainEditLayout();
        if (viewObtainEditLayout != null) {
            C1707880uR5.LIZ(viewObtainEditLayout, new ALambdaS918S0100000_34(this, 249));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupInputUI.class, "groupSilentServiceLogic", "getGroupSilentServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupSilentServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupInputUI.class, "threadSupportInputServiceLogic", "getThreadSupportInputServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/thread/ThreadSupportInputServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupInputUI.class, "disableInputActionApi", "getDisableInputActionApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/DisableInputActionApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    private final Pair<Boolean, String> getSilentInfo() {
        boolean z = this.silentData.LIZ;
        if (z) {
            return new Pair<>(Boolean.valueOf(z), this.silentData.LIZIZ);
        }
        C1711260uWX c1711260uWX = this.threadSilent;
        if (c1711260uWX.LIZ) {
            Boolean bool = Boolean.TRUE;
            String string = c1711260uWX.LIZIZ;
            if (string == null) {
                string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b12, ImThreadConfigsSetting.LIZLLL());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            return new Pair<>(bool, string);
        }
        return new Pair<>(Boolean.FALSE, "");
    }

    private final void initStateObserver() {
        DisableInputActionApi disableInputActionApi;
        LiveData<Boolean> liveDataExposeState;
        MutableLiveData<C1711260uWX> mutableLiveData;
        MutableLiveData<C1711260uWX> mutableLiveData2;
        C1711260uWX value;
        MutableLiveData<C1711310uWc> mutableLiveData3;
        GroupSilentServiceLogic groupSilentServiceLogic = getGroupSilentServiceLogic();
        if (groupSilentServiceLogic != null && (mutableLiveData3 = groupSilentServiceLogic.e) != null) {
            mutableLiveData3.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K09(new ALambdaS918S0100000_34(this, 246)));
        }
        if (this.sessionInfo.isThreadChat()) {
            ThreadSupportInputServiceLogic threadSupportInputServiceLogic = getThreadSupportInputServiceLogic();
            if (threadSupportInputServiceLogic != null && (mutableLiveData2 = threadSupportInputServiceLogic.f) != null && (value = mutableLiveData2.getValue()) != null) {
                this.threadSilent = value;
                switchSilent();
            }
            ThreadSupportInputServiceLogic threadSupportInputServiceLogic2 = getThreadSupportInputServiceLogic();
            if (threadSupportInputServiceLogic2 != null && (mutableLiveData = threadSupportInputServiceLogic2.f) != null) {
                mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K09(new ALambdaS918S0100000_34(this, 247)));
            }
        }
        if (ABIMDisableActionExp.LIZ() && (disableInputActionApi = getDisableInputActionApi()) != null && (liveDataExposeState = disableInputActionApi.exposeState()) != null) {
            liveDataExposeState.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K09(new ALambdaS918S0100000_34(this, 248)));
        }
    }

    public final void setSilentLayoutVisibility() {
        View viewInflate;
        Drawable background;
        DmtTextView dmtTextView;
        ViewGroup.LayoutParams layoutParams;
        int width;
        int height;
        ViewStub viewStub;
        if (this.inputSilentLayout == null) {
            LinearLayout inputLayout = getInputLayout();
            ViewGroup.LayoutParams layoutParams2 = null;
            if (inputLayout != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(inputLayout, R.id.lyb)) != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.inputSilentLayout = viewInflate;
            if ((viewInflate instanceof LinearLayout) && viewInflate != null) {
                background = viewInflate.getBackground();
            } else {
                background = null;
            }
            this.inputSilentLayoutBg = background;
            if (C1722330uoO.LIZ(Boolean.valueOf(getMSessionInfo().getFromHalfScreen()), getMSessionInfo().getConversationId())) {
                View view = this.inputSilentLayout;
                if ((view instanceof LinearLayout) && view != null) {
                    view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f060004));
                }
            }
            View view2 = this.inputSilentLayout;
            if (view2 != null) {
                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lyi);
            } else {
                dmtTextView = null;
            }
            this.inputSilentTv = dmtTextView;
            LinearLayout editLayout = getEditLayout();
            if (editLayout != null) {
                layoutParams = editLayout.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
            View view3 = this.inputSilentLayout;
            if (view3 != null) {
                layoutParams2 = view3.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            LinearLayout editLayout2 = getEditLayout();
            if (editLayout2 != null) {
                width = editLayout2.getWidth();
            } else {
                width = 0;
            }
            layoutParams2.width = width + layoutParams3.getMarginStart() + layoutParams3.getMarginEnd();
            LinearLayout editLayout3 = getEditLayout();
            if (editLayout3 != null) {
                height = editLayout3.getHeight();
            } else {
                height = 0;
            }
            layoutParams2.height = height + layoutParams3.topMargin + layoutParams3.bottomMargin;
            View view4 = this.inputSilentLayout;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams2);
            }
        }
        Pair<Boolean, String> silentInfo = getSilentInfo();
        if (silentInfo.getFirst().booleanValue()) {
            DmtTextView dmtTextView2 = this.inputSilentTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(silentInfo.getSecond());
            }
            View view5 = this.inputSilentLayout;
            if (view5 != null) {
                C1707880uR5.LJFF(view5);
            }
            LinearLayout editLayout4 = getEditLayout();
            if (editLayout4 != null) {
                C1707880uR5.LIZLLL(editLayout4);
            }
            View bottomDivider = getBottomDivider();
            if (bottomDivider != null) {
                C1707880uR5.LIZLLL(bottomDivider);
            }
            getPanelApi().resetPanel(0, "silent", true, false);
            abortEditMsg(true);
            changeRefVisibility(8);
            return;
        }
        LinearLayout editLayout5 = getEditLayout();
        if (editLayout5 != null) {
            C1707880uR5.LJFF(editLayout5);
        }
        View view6 = this.inputSilentLayout;
        if (view6 != null) {
            C1707880uR5.LIZLLL(view6);
        }
        changeRefVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupInputUI(InterfaceC1728110uxi ripsContext) {
        this(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void removeMentionText(AtCollectionType atCollectionType) {
        SearchableEditText searchableEditTextM869getEditText;
        if (atCollectionType != null && (searchableEditTextM869getEditText = m869getEditText()) != null) {
            searchableEditTextM869getEditText.LJIIL(atCollectionType);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI
    public void updateInputByChatFullBg(boolean z) {
        super.updateInputByChatFullBg(z);
        View view = this.inputSilentLayout;
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f060eb0));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.GroupInputApi
    public void writeWelcomeWordInput(long j) {
        C1719420ujh.LIZ(this, (Context) getInjectionAware().get(Context.class, null), new ALambdaS84S0100100_34(this, j, 0));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        View bottomDivider;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        InputPanelParams params = getMInputPanelParams();
        Intrinsics.checkNotNullParameter(params, "params");
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJJLL(params.LIZ) && (bottomDivider = getBottomDivider()) != null) {
            bottomDivider.setVisibility(8);
        }
        initStateObserver();
        if (this.sessionInfo.isThreadChat()) {
            setDividerVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.GroupInputApi
    public void writeNewYearCelebrate(List<String> wishes) {
        Intrinsics.checkNotNullParameter(wishes, "wishes");
        if (wishes.isEmpty()) {
            IMLog.LIZJ("the wish is empty");
            C1719420ujh.LIZ(this, (Context) getInjectionAware().get(Context.class, null), new ALambdaS865S0100000_34(this, 273));
            return;
        }
        int iRandom = RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(wishes), Random.Default);
        if (iRandom < 0 || iRandom >= wishes.size()) {
            IMLog.LIZJ("random index invalid");
            iRandom = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("randomIndex is ");
        sb.append(iRandom);
        IMLog.i(StringBuilderCache.release(sb));
        C1719420ujh.LIZ(this, (Context) getInjectionAware().get(Context.class, null), new ALambdaS210S1100000_34(this, wishes.get(iRandom), 1));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC574060MWr, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.GroupInputApi
    public void writeActivateTitledInput(final String title, final String content) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        C1719420ujh.LIZ(this, (Context) getInjectionAware().get(Context.class, null), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI.writeActivateTitledInput.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                SubDraftTitleComponent subDraftTitleComponent = GroupInputUI.this.getSubDraftTitleComponent();
                if (subDraftTitleComponent != null) {
                    subDraftTitleComponent.LJJIJL(2, title);
                }
                SearchableEditText searchableEditTextM869getEditText = GroupInputUI.this.m869getEditText();
                if (searchableEditTextM869getEditText != null) {
                    searchableEditTextM869getEditText.setText(content);
                }
                SearchableEditText searchableEditTextM869getEditText2 = GroupInputUI.this.m869getEditText();
                if (searchableEditTextM869getEditText2 != null) {
                    searchableEditTextM869getEditText2.requestFocus();
                }
                SearchableEditText searchableEditTextM869getEditText3 = GroupInputUI.this.m869getEditText();
                if (searchableEditTextM869getEditText3 != null) {
                    searchableEditTextM869getEditText3.setSelection(content.length());
                }
                GroupInputUI.this.switchInput(4, true, false);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC577420Me1
    public void onReferenceMsg(Message message, String str) {
        super.onReferenceMsg(message, str);
        if (message == null) {
            return;
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String conversationId = getMSessionInfo().getConversationId();
        long sender = message.getSender();
        message.getSecSender();
        IMMember iMMemberLJI = GroupMemberManager.LJI(sender, conversationId, "onReferenceMsg");
        if (iMMemberLJI != null) {
            IMUser.Companion companion = IMUser.Companion;
            String uidS = iMMemberLJI.getUidS();
            if (uidS == null) {
                uidS = "";
            }
            companion.getClass();
            if (!IMUser.Companion.LIZJ(uidS)) {
                addMentionText(iMMemberLJI, null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupInputUI(InterfaceC1728110uxi ripsContext, InterfaceC1715960ue7 interfaceC1715960ue7) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.groupSilentServiceLogic$delegate = getInjectionAware().LJI(this, GroupSilentServiceLogic.class, null);
        this.threadSupportInputServiceLogic$delegate = getInjectionAware().LJI(this, ThreadSupportInputServiceLogic.class, null);
        this.disableInputActionApi$delegate = getInjectionAware().LJI(this, DisableInputActionApi.class, null);
        this.silentData = new C1711310uWc(false, "");
        this.threadSilent = new C1711260uWX(false, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void addMentionText(AtCollectionType atCollectionType, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(atCollectionType, "atCollectionType");
        addMentionWithCheck(atCollectionType.getTitle(), new ALambdaS99S1300000_34((Map) map, (Map<String, String>) this, (GroupInputUI) str, (String) atCollectionType, (AtCollectionType) 1));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void urgeLeaveMsgClick4Fans(String title, String nickName, String uid) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(uid, "uid");
        SubDraftTitleComponent subDraftTitleComponent = getSubDraftTitleComponent();
        if (subDraftTitleComponent != null) {
            subDraftTitleComponent.LJJIJL(1, title);
        }
        SearchableEditText searchableEditTextM869getEditText = m869getEditText();
        if (searchableEditTextM869getEditText != null) {
            searchableEditTextM869getEditText.setText("");
        }
        SearchableEditText searchableEditTextM869getEditText2 = m869getEditText();
        if (searchableEditTextM869getEditText2 != null) {
            RichEditText.LJFF(searchableEditTextM869getEditText2, nickName, uid);
        }
        SearchableEditText searchableEditTextM869getEditText3 = m869getEditText();
        if (searchableEditTextM869getEditText3 != null) {
            searchableEditTextM869getEditText3.requestFocus();
        }
        switchInput(4, true, false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void urgeLeaveMsgClick4GroupOwner(String title, String content, AtCollectionType type) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(type, "type");
        SubDraftTitleComponent subDraftTitleComponent = getSubDraftTitleComponent();
        if (subDraftTitleComponent != null) {
            subDraftTitleComponent.LJJIJL(1, title);
        }
        addMentionText(type, content, null);
        switchInput(4, true, false);
    }
}
