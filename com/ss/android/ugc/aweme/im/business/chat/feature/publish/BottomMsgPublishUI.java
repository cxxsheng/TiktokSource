package com.ss.android.ugc.aweme.im.business.chat.feature.publish;

import X.C1709390uTW;
import X.C1709900uUL;
import X.C2286808qt;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class BottomMsgPublishUI extends NestedRipsUI<BottomMsgPublishLogic, C1709900uUL> {
    public final C1709390uTW actionParam;
    public View funcContainer;
    public View publishBtn;
    public ImageView publishIcon;
    public DuxTextView publishText;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d16ad;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1709390uTW getActionParam() {
        return this.actionParam;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1709900uUL initialState() {
        return new C1709900uUL(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1709900uUL provideInitialState() {
        return new C1709900uUL(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.publish.BottomMsgPublishUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1709900uUL) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(332)).observe(getLifecycleOwner(), new C2286808qt(new ALambdaS918S0100000_34(this, 391)));
    }

    private final void initView() {
        DuxTextView duxTextView;
        this.funcContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.i5i);
        this.publishBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.ppg);
        this.publishIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.t___res_0x7f0a84f0);
        this.publishText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.u6__res_0x7f0a8abe);
        String strLIZLLL = IMMsgPublishConfigSetting.LIZJ().LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() > 0 && (duxTextView = this.publishText) != null) {
            duxTextView.setText(strLIZLLL);
        }
        View view = this.publishBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 320));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        getUiState().observe(getLifecycleOwner(), new C2286808qt(new ALambdaS918S0100000_34(this, 392)));
    }

    public final void setPublishEnable(boolean z) {
        Context context;
        Context context2;
        if (this.sessionInfo.getChatWallpaperSet()) {
            View view = this.funcContainer;
            if (view != null) {
                view.setBackgroundResource(R.color.__res_0x7f061020);
            }
            View view2 = this.publishBtn;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.im_public_group_create_btn_bg_selector_with_wallpaper);
            }
        } else {
            View view3 = this.funcContainer;
            if (view3 != null) {
                view3.setBackgroundColor(0);
            }
            View view4 = this.publishBtn;
            if (view4 != null) {
                view4.setBackgroundResource(R.drawable.im_public_group_create_btn_bg_selector);
            }
        }
        View view5 = this.publishBtn;
        if (view5 != null) {
            view5.setEnabled(z);
        }
        ImageView imageView = this.publishIcon;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        if (z) {
            ImageView imageView2 = this.publishIcon;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.im_ic_publish_enable);
            }
            DuxTextView duxTextView = this.publishText;
            if (duxTextView != null && (context2 = duxTextView.getContext()) != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), R.color.ConstTextInverse));
                return;
            }
            return;
        }
        ImageView imageView3 = this.publishIcon;
        if (imageView3 != null) {
            imageView3.setImageResource(R.drawable.im_ic_publish_disable);
        }
        DuxTextView duxTextView2 = this.publishText;
        if (duxTextView2 == null || (context = duxTextView2.getContext()) == null) {
            return;
        }
        duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060188));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomMsgPublishUI(InterfaceC1728110uxi ripsContext, C1709390uTW c1709390uTW) {
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.actionParam = c1709390uTW;
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
