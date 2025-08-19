package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.C1435805cv;
import X.C1720910um6;
import X.C1720930um8;
import X.C1721000umF;
import X.C1721110umQ;
import X.C1721120umR;
import X.C1754270vdu;
import X.C1881440yx1;
import X.InterfaceC1720920um7;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class ChatProfileUI extends RipsUI<ChatProfileLogical, C1721120umR> implements InterfaceC1720920um7 {
    public final C1721000umF actionParam;
    public final C1721120umR initState;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d066d;
    }

    @Override // X.InterfaceC1720920um7
    public void onHide() {
    }

    @Override // X.InterfaceC1720920um7
    public void onShow() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1721000umF getActionParam() {
        return this.actionParam;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1721120umR initialState() {
        return this.initState;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1721120umR provideInitialState() {
        return this.initState;
    }

    public void refreshSlot() {
        C1720930um8.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void doUILogicAfterFirstFrame() {
        observeChange(getMyView());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public boolean needDoFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ChatProfileLogical provideLogic() {
        return new ChatProfileLogical(getInjectionAware(), getActionParam());
    }

    @Override // X.InterfaceC1720920um7
    public C1720910um6 provideSize() {
        return new C1720910um6(48, 44);
    }

    @Override // X.InterfaceC1720920um7
    public boolean needShow() {
        C1721120umR value = getUiState().getValue();
        if (value == null) {
            value = this.initState;
        }
        return value.b;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS42S0100000_4(this, 332));
        observeChange(myView);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreatedOpt(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreatedOpt(myView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS42S0100000_4(this, 333));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = (Context) getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutResource(), parent, false)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return super.onCreateView(parent);
    }

    private final void observeChange(View view) {
        C1754270vdu.LJFF().LJJIIJ();
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileUI.observeChange.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1721120umR) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881440yx1(new ALambdaS885S0100000_1(view, 185)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileUI.observeChange.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1721120umR) obj).b);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881440yx1(new ALambdaS918S0100000_34(this, 467)));
        if (ABIMDisableActionExp.LIZ()) {
            RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileUI.observeChange.6
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C1721120umR) obj).c);
                }
            }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881440yx1(new ALambdaS886S0100000_2(view, 228)));
        }
        C1435805cv.LIZJ(view, ((Context) getInjectionAware().get(Context.class, null)).getString(R.string.__res_0x7f1144ab));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatProfileUI(InterfaceC1728110uxi ripsContext, C1721000umF actionParam) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(actionParam, "actionParam");
        this.actionParam = actionParam;
        this.initState = C1721110umQ.LIZ((SessionInfo) getInjectionAware().get(SessionInfo.class, null));
    }
}
