package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.transferentity;

import X.C1709360uTT;
import X.C1754270vdu;
import X.C2285908qk;
import X.InterfaceC1709370uTU;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS71S0100000_34;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class MoveMessageTopBarUI extends TopBarUI<MoveMessageTopBarLogic, C1709360uTT> {
    public final InterfaceC1709370uTU actionParam;
    public DmtButton barBtn;
    public ImageView closeBtn;
    public DmtTextView contentTv;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d19ee;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* renamed from: getActionParam, reason: merged with bridge method [inline-methods] */
    public InterfaceC1709370uTU m858getActionParam() {
        return this.actionParam;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1709360uTT initialState() {
        return new C1709360uTT(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public MoveMessageTopBarLogic provideLogic() {
        boolean zDx;
        InjectionAware injectionAware = getInjectionAware();
        InterfaceC1709370uTU interfaceC1709370uTUM858getActionParam = m858getActionParam();
        if (interfaceC1709370uTUM858getActionParam != null) {
            zDx = interfaceC1709370uTUM858getActionParam.Dx();
        } else {
            zDx = true;
        }
        return new MoveMessageTopBarLogic(injectionAware, zDx);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.transferentity.MoveMessageTopBarUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1709360uTT) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(314)).observe(getLifecycleOwner(), new C2285908qk(new ALambdaS918S0100000_34(this, 156)));
    }

    public final void sendDebugDumpInfo(Conversation conversation) {
        C1754270vdu.LJFF().LJJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        myView.getLayoutParams().height = UExKt.LIZIZ(64);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.cjk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.closeBtn = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.bo__res_0x7f0a0f48);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.barBtn = (DmtButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.d_0_res_0x7f0a2066);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.contentTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C1754270vdu.LJFF().LJJIIJ();
        ImageView imageView = this.closeBtn;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 309));
        DmtButton dmtButton = this.barBtn;
        if (dmtButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("barBtn");
            dmtButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton, new ACListenerS71S0100000_34(this, 14));
        myView.setVisibility(8);
        setMyViewBg(myView.getBackground());
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2285908qk(new ALambdaS507S0200000_34(this, myView, 25)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoveMessageTopBarUI(InterfaceC1728110uxi ripsContext, InterfaceC1709370uTU interfaceC1709370uTU) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.actionParam = interfaceC1709370uTU;
    }
}
