package com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea;

import X.C1708290uRk;
import X.C1718290uhs;
import X.C514460Jzl;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar.StrangerBarApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleChatBottomArea extends ChatBottomRipsUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public ExViewStub aiChatInputTips;
    public final ReadOnlyProperty aiChatStatusServiceLogic$delegate;
    public final boolean showStrangerBar;
    public final ReadOnlyProperty strangerBarApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomRipsUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final AIChatStatusServiceLogic getAiChatStatusServiceLogic() {
        return (AIChatStatusServiceLogic) this.aiChatStatusServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final StrangerBarApi getStrangerBarApi() {
        return (StrangerBarApi) this.strangerBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void hideAIChatTips() {
        ExViewStub exViewStub = this.aiChatInputTips;
        if (exViewStub != null) {
            exViewStub.setVisibility(8);
        }
    }

    public final void showAIChatTips() {
        ExViewStub exViewStub = this.aiChatInputTips;
        if (exViewStub != null) {
            exViewStub.setVisibility(0);
        }
    }

    public final void aiChatTipShow() {
        if (ConversationExtKt.LLJJJ(getSessionInfo())) {
            showAIChatTips();
            deviderGone();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleChatBottomArea.class, "strangerBarApi", "getStrangerBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/stranger/strangerbar/StrangerBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleChatBottomArea.class, "aiChatStatusServiceLogic", "getAiChatStatusServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/common/content/root/ai/AIChatStatusServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void hideInputUI() {
        getDrawerApi().hide();
        View bottomTop = getBottomTop();
        if (bottomTop != null) {
            ViewExtensionKt.LJFF(bottomTop);
        }
        if (ConversationExtKt.LLJJJ(getSessionInfo())) {
            hideAIChatTips();
        }
        getPanelApi().resetPanel(0, "strangerBar", true, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatBottomArea(InterfaceC1728110uxi ripsContext) {
        boolean zBooleanValue;
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.strangerBarApi$delegate = getInjectionAware().LJI(this, StrangerBarApi.class, null);
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "showStrangerBar");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.showStrangerBar = zBooleanValue;
        this.aiChatStatusServiceLogic$delegate = getInjectionAware().LJI(this, AIChatStatusServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomRipsUI, com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.SingleChatBottomArea.onCreateView.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1708290uRk) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514460Jzl(new ALambdaS918S0100000_34(this, 159)));
        return viewOnCreateView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomRipsUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        C1718290uhs c1718290uhs;
        View realView;
        TextView textView;
        AIChatStatusServiceLogic aiChatStatusServiceLogic;
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        LiveData<Boolean> strangerBarData;
        AIChatStatusServiceLogic aiChatStatusServiceLogic2;
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ2;
        Integer value;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (this.showStrangerBar) {
            hideInputUI();
        }
        if (ConversationExtKt.LLJJJ(getSessionInfo()) && (aiChatStatusServiceLogic2 = getAiChatStatusServiceLogic()) != null && (mutableLiveDataLJIIZILJ2 = aiChatStatusServiceLogic2.LJIIZILJ()) != null && (value = mutableLiveDataLJIIZILJ2.getValue()) != null && value.intValue() == 0) {
            hideInputUI();
        }
        if (ConversationExtKt.LLJJJ(getSessionInfo())) {
            try {
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._1nb_res_0x7f0ab3da);
                if (viewStub == null) {
                    c1718290uhs = null;
                    realView = null;
                } else {
                    c1718290uhs = new C1718290uhs(viewStub, R.layout.__res_0x7f0d1a71);
                    realView = c1718290uhs.getRealView();
                }
                if ((realView instanceof TextView) && (textView = (TextView) realView) != null) {
                    textView.setText(IMAbAIChatFoundationSetting.LIZJ().LJIIJJI());
                }
                this.aiChatInputTips = c1718290uhs;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.bottomarea.SingleChatBottomArea", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            showAIChatTips();
        } else {
            hideAIChatTips();
        }
        StrangerBarApi strangerBarApi = getStrangerBarApi();
        if (strangerBarApi != null && (strangerBarData = strangerBarApi.getStrangerBarData()) != null) {
            strangerBarData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514460Jzl(new ALambdaS918S0100000_34(this, BalanceExecutionNormalLow.ID)));
        }
        if (ConversationExtKt.LLJJJ(getSessionInfo()) && (aiChatStatusServiceLogic = getAiChatStatusServiceLogic()) != null && (mutableLiveDataLJIIZILJ = aiChatStatusServiceLogic.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514460Jzl(new ALambdaS918S0100000_34(this, 161)));
        }
    }
}
