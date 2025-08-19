package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import X.AbstractC1717930uhI;
import X.C0K0K;
import X.C1707880uR5;
import X.C1718400ui3;
import X.C1719990ukc;
import X.C1722330uoO;
import X.C1740710vI2;
import X.C1748700vUv;
import X.C1853250yDY;
import X.C1AK7;
import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABEnterpriseHintTextSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.SingleStrangerApiServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerServiceApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar.StrangerBarApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS102S0110000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Deprecated(message = "参见InputDrawerUI，重构实验中，本类为对照组，预期废弃，变动更改请同步至实验组代码")
/* loaded from: classes29.dex */
public final class SingleInputUI extends InputUI<SingleInputLogic> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty aiChatStatusServiceLogic$delegate;
    public final ReadOnlyProperty disableInputActionApi$delegate;
    public View inputSilentLayout;
    public Drawable inputSilentLayoutBg;
    public DmtTextView inputSilentTv;
    public boolean isActionBarShow;
    public final ReadOnlyProperty mStrangerServiceApi$delegate;
    public final boolean showStrangerBar;
    public final ReadOnlyProperty singChatAtApi$delegate;
    public final ReadOnlyProperty strangerBarApi$delegate;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean isActionBarShow() {
        return this.isActionBarShow;
    }

    private final AIChatStatusServiceLogic getAiChatStatusServiceLogic() {
        return (AIChatStatusServiceLogic) this.aiChatStatusServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final StrangerServiceApi getMStrangerServiceApi() {
        return (StrangerServiceApi) this.mStrangerServiceApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final ISingleChatAtApi getSingChatAtApi() {
        return (ISingleChatAtApi) this.singChatAtApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final StrangerBarApi getStrangerBarApi() {
        return (StrangerBarApi) this.strangerBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI
    public void bindSubUI() {
        attach(new ALambdaS865S0100000_34(this, 291));
    }

    public final DisableInputActionApi getDisableInputActionApi() {
        return (DisableInputActionApi) this.disableInputActionApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onBootFinished() {
        super.onBootFinished();
        observerChatAI();
        observeNewStrangerApi();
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

    private final void observeDisableInputApi() {
        LiveData<Boolean> liveDataExposeState;
        DisableInputActionApi disableInputActionApi = getDisableInputActionApi();
        if (disableInputActionApi != null && (liveDataExposeState = disableInputActionApi.exposeState()) != null) {
            liveDataExposeState.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0K(new ALambdaS918S0100000_34(this, 320)));
        }
    }

    private final void observeNewStrangerApi() {
        LiveData<Boolean> liveDataIsStrangerHideChannel;
        StrangerServiceApi mStrangerServiceApi = getMStrangerServiceApi();
        if (mStrangerServiceApi != null && (liveDataIsStrangerHideChannel = mStrangerServiceApi.isStrangerHideChannel()) != null) {
            liveDataIsStrangerHideChannel.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0K(new ALambdaS918S0100000_34(this, 321)));
        }
    }

    private final void observerChatAI() {
        AIChatStatusServiceLogic aiChatStatusServiceLogic;
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        if (ConversationExtKt.LLJJJ(getMSessionInfo()) && (aiChatStatusServiceLogic = getAiChatStatusServiceLogic()) != null && (mutableLiveDataLJIIZILJ = aiChatStatusServiceLogic.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0K(new ALambdaS918S0100000_34(this, 322)));
        }
    }

    private final void updateEditInputHint() {
        SearchableEditText searchableEditTextM869getEditText;
        if (C1748700vUv.LJIILJJIL(getMSessionInfo().getSingleChatFromUser())) {
            String strLIZIZ = ((C1718400ui3) ABEnterpriseHintTextSetting.LIZIZ.getValue()).LIZIZ();
            if (!TextUtils.isEmpty(strLIZIZ) && (searchableEditTextM869getEditText = m869getEditText()) != null) {
                searchableEditTextM869getEditText.setHint(strLIZIZ);
            }
        }
    }

    public final void hideInputUI() {
        LinearLayout editLayout = getEditLayout();
        if (editLayout != null) {
            C1707880uR5.LIZLLL(editLayout);
        }
        changeRefVisibility(8);
        View bottomDivider = getBottomDivider();
        if (bottomDivider != null) {
            C1707880uR5.LIZLLL(bottomDivider);
        }
        if (ConversationExtKt.LLJJJ(getMSessionInfo())) {
            hideAIChatTips();
        }
        getPanelApi().resetPanel(0, "strangerBar", true, false);
    }

    public final void resetInputUI() {
        LinearLayout editLayout = getEditLayout();
        if (editLayout != null) {
            C1707880uR5.LJFF(editLayout);
        }
        changeRefVisibility(0);
        if (ConversationExtKt.LLJJJ(getMSessionInfo())) {
            showAIChatTips();
            View bottomDivider = getBottomDivider();
            if (bottomDivider != null) {
                C1707880uR5.LIZLLL(bottomDivider);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI
    public boolean tryInterceptSwitchToVoice() {
        LiveData<Boolean> liveDataIsStrangerHideChannel;
        StrangerServiceApi mStrangerServiceApi = getMStrangerServiceApi();
        if (mStrangerServiceApi == null || (liveDataIsStrangerHideChannel = mStrangerServiceApi.isStrangerHideChannel()) == null || !Intrinsics.areEqual(liveDataIsStrangerHideChannel.getValue(), Boolean.TRUE)) {
            return false;
        }
        ((InputLogic) getLogic()).trySaveCurInputValue(String.valueOf(getCurInput().getValue()));
        IMLog2.LJIIJ(IMModuleTag.ActionBar, "stranger only show text bar", null);
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleInputUI.class, "strangerBarApi", "getStrangerBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/stranger/strangerbar/StrangerBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleInputUI.class, "mStrangerServiceApi", "getMStrangerServiceApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/stranger/StrangerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleInputUI.class, "aiChatStatusServiceLogic", "getAiChatStatusServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/common/content/root/ai/AIChatStatusServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleInputUI.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SingleInputUI.class, "singChatAtApi", "getSingChatAtApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/at/ISingleChatAtApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SingleInputUI.class, "disableInputActionApi", "getDisableInputActionApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/DisableInputActionApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void setActionBarShow(boolean z) {
        this.isActionBarShow = z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void adjustActionBar(boolean z) {
        super.adjustActionBar(z);
        this.isActionBarShow = z;
        updateEditInputHint();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserUpdate(C1853250yDY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateEditInputHint();
    }

    public final void switchSilent(boolean z) {
        if (this.inputSilentLayout != null) {
            setSilentLayoutVisibility(z);
            return;
        }
        View viewObtainEditLayout = obtainEditLayout();
        if (viewObtainEditLayout != null) {
            C1707880uR5.LIZ(viewObtainEditLayout, new ALambdaS102S0110000_34(this, z, 3));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    public void trySwitchInput(int i) {
        if (i == 5) {
            Integer value = getCurInput().getValue();
            if (value == null || value.intValue() != 5) {
                switchInput(5, false, false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleInputUI(InterfaceC1728110uxi ripsContext) {
        boolean zBooleanValue;
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.strangerBarApi$delegate = getInjectionAware().LJI(this, StrangerBarApi.class, null);
        this.mStrangerServiceApi$delegate = getInjectionAware().LJI(this, SingleStrangerApiServiceLogic.class, null);
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "showStrangerBar");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.showStrangerBar = zBooleanValue;
        this.aiChatStatusServiceLogic$delegate = getInjectionAware().LJI(this, AIChatStatusServiceLogic.class, null);
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.singChatAtApi$delegate = getInjectionAware().LJI(this, ISingleChatAtApi.class, null);
        this.disableInputActionApi$delegate = getInjectionAware().LJI(this, DisableInputActionApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        C1AK7<IMUser> c1ak7LJIJ;
        SearchableEditText searchableEditTextM869getEditText;
        LiveData<Boolean> strangerBarData;
        AIChatStatusServiceLogic aiChatStatusServiceLogic;
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        Integer value;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (this.showStrangerBar) {
            hideInputUI();
        }
        if (ConversationExtKt.LLJJJ(getMSessionInfo()) && (aiChatStatusServiceLogic = getAiChatStatusServiceLogic()) != null && (mutableLiveDataLJIIZILJ = aiChatStatusServiceLogic.LJIIZILJ()) != null && (value = mutableLiveDataLJIIZILJ.getValue()) != null && value.intValue() == 0) {
            hideInputUI();
        }
        StrangerBarApi strangerBarApi = getStrangerBarApi();
        if (strangerBarApi != null && (strangerBarData = strangerBarApi.getStrangerBarData()) != null) {
            strangerBarData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0K(new ALambdaS918S0100000_34(this, 323)));
        }
        if (C1748700vUv.LJIILJJIL(getMSessionInfo().getSingleChatFromUser())) {
            String strLIZIZ = ((C1718400ui3) ABEnterpriseHintTextSetting.LIZIZ.getValue()).LIZIZ();
            if (!TextUtils.isEmpty(strLIZIZ) && (searchableEditTextM869getEditText = m869getEditText()) != null) {
                searchableEditTextM869getEditText.setHint(strLIZIZ);
            }
        }
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 324), 38));
        }
        if (ABIMDisableActionExp.LIZ()) {
            observeDisableInputApi();
        }
    }

    public final void setSilentLayoutVisibility(boolean z) {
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
        if (z) {
            DmtTextView dmtTextView2 = this.inputSilentTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1145f9));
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC577420Me1
    public void onReferenceMsg(Message message, String str) {
        ISingleChatAtApi singChatAtApi;
        super.onReferenceMsg(message, str);
        if (C1719990ukc.LIZIZ.LIZIZ().LIZ(message) && (singChatAtApi = getSingChatAtApi()) != null) {
            singChatAtApi.addAIMention(AFLambdaS392S0000000_34.get$arr$(68), PetAIMsgAtUtil.LIZ(message, str), null, null);
        }
    }
}
