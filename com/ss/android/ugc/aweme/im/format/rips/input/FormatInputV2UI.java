package com.ss.android.ugc.aweme.im.format.rips.input;

import X.AbstractC1717930uhI;
import X.C0K1O;
import X.C1707880uR5;
import X.C1717970uhM;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatInputV2UI extends InputUI<FormatInputV2Logic> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public String chatTips;
    public final ReadOnlyProperty disableInputActionApi$delegate;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final DisableInputActionApi getDisableInputActionApi() {
        return (DisableInputActionApi) this.disableInputActionApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI
    public void bindSubUI() {
        attach(new ALambdaS865S0100000_34(this, 763));
    }

    public final void hideInputUI() {
        LinearLayout editLayout = getEditLayout();
        if (editLayout != null) {
            C1707880uR5.LIZLLL(editLayout);
        }
        View bottomDivider = getBottomDivider();
        if (bottomDivider != null) {
            C1707880uR5.LIZLLL(bottomDivider);
        }
        if (ConversationExtKt.LLJJJ(getMSessionInfo())) {
            hideAIChatTips();
        }
    }

    public final boolean isEditTextEmpty() {
        Editable text;
        SearchableEditText searchableEditTextM869getEditText = m869getEditText();
        if (searchableEditTextM869getEditText == null || (text = searchableEditTextM869getEditText.getText()) == null || text.length() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI
    public void setChatInputTipsText() {
        TextView textView;
        ExViewStub aiChatInputTips = getAiChatInputTips();
        View realView = null;
        if (aiChatInputTips != null) {
            realView = aiChatInputTips.getRealView();
        }
        if ((realView instanceof TextView) && (textView = (TextView) realView) != null) {
            String str = this.chatTips;
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatInputV2UI.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatInputV2UI.class, "disableInputActionApi", "getDisableInputActionApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/DisableInputActionApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI
    public void initInputViewStyleHolder() {
        setInputViewStyleHolder(new C1717970uhM((Context) getInjectionAware().get(Context.class, null), getMInputPanelParams(), new ALambdaS865S0100000_34(this, 764)));
        AbstractC1717930uhI inputViewStyleHolder = getInputViewStyleHolder();
        if (inputViewStyleHolder != null) {
            inputViewStyleHolder.f3704m = getInputLayout();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatInputV2UI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.disableInputActionApi$delegate = getInjectionAware().LJI(this, DisableInputActionApi.class, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a A[PHI: r3
      0x003a: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean) binds: [B:21:0x0037, B:8:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean enablePlusPanel(com.ss.android.ugc.aweme.im.format.model.FormatRoom r6) {
        /*
            r5 = this;
            r4 = 0
            if (r6 == 0) goto L36
            com.ss.android.ugc.aweme.im.format.model.FormatRoom$Extra r0 = r6.getExtra()
            if (r0 == 0) goto L36
            boolean r3 = r0.getEnableOtherSendImage()
        Ld:
            com.ss.android.ugc.aweme.im.format.model.FormatRoom$Extra r0 = r6.getExtra()
            if (r0 == 0) goto L3a
            boolean r2 = r0.getEnableOtherSendVideo()
        L17:
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r1 = r5.getMInputPanelParams()
            if (r3 == 0) goto L34
            if (r2 != 0) goto L34
            r0 = 1
        L20:
            r1.LIZIZ = r0
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r1 = r5.getMInputPanelParams()
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r5.getMInputPanelParams()
            boolean r0 = r0.LIZIZ
            r1.LIZJ = r0
            if (r3 != 0) goto L32
            if (r2 == 0) goto L33
        L32:
            r4 = 1
        L33:
            return r4
        L34:
            r0 = 0
            goto L20
        L36:
            r3 = 0
            if (r6 == 0) goto L3a
            goto Ld
        L3a:
            r2 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.rips.input.FormatInputV2UI.enablePlusPanel(com.ss.android.ugc.aweme.im.format.model.FormatRoom):boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        DisableInputActionApi disableInputActionApi;
        LiveData<Boolean> liveDataExposeState;
        InputChannelItemView inputChannelItemViewLJJIIJ;
        InputChannelItemView inputChannelItemViewLJJI;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        AbstractC1717930uhI inputViewStyleHolder = getInputViewStyleHolder();
        if (inputViewStyleHolder != null && (inputChannelItemViewLJJI = inputViewStyleHolder.LJJI()) != null) {
            inputChannelItemViewLJJI.setVisibility(8);
        }
        AbstractC1717930uhI inputViewStyleHolder2 = getInputViewStyleHolder();
        if (inputViewStyleHolder2 != null && (inputChannelItemViewLJJIIJ = inputViewStyleHolder2.LJJIIJ()) != null) {
            inputChannelItemViewLJJIIJ.setVisibility(8);
        }
        this.chatTips = myView.getContext().getString(R.string.__res_0x7f1132f5);
        showAIChatTips();
        setChatInputTipsText();
        getFormatPlayServiceLogic().f.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1O(new ALambdaS918S0100000_34(this, 727)));
        if (ABIMDisableActionExp.LIZ() && (disableInputActionApi = getDisableInputActionApi()) != null && (liveDataExposeState = disableInputActionApi.exposeState()) != null) {
            liveDataExposeState.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1O(new ALambdaS918S0100000_34(this, 728)));
        }
    }
}
