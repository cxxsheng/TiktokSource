package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C1233080i5H;
import X.C1849320y7D;
import X.C1856440yIh;
import X.C1866710yZG;
import X.C514970K1k;
import X.InterfaceC1728110uxi;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.ChatSettingManager;
import com.ss.android.ugc.aweme.im.service.experiment.StrangerDisturbSetting;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class ChatPermissionGuideUI extends RipsUI<ChatPermissionGuideLogic, C1856440yIh> {
    public ViewGroup containerView;
    public final Context context;
    public final FragmentActivity fragmentActivity;
    public AutoRTLImageView imgClose;
    public DuxTextView subTitleTextView;
    public DuxTextView titleTextView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1a91;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1856440yIh initialState() {
        return new C1856440yIh(2);
    }

    public final void tryHideBar() {
        getLogic().setClickExit(true);
        getLogic().requestCheckPriority();
    }

    public final void clickDetail() {
        FragmentActivity fragmentActivity = this.fragmentActivity;
        if (fragmentActivity != null) {
            getLogic().tryForceModifyChatPermission();
            new ChatSettingManager(fragmentActivity, (C1233080i5H) new ViewModelProvider(fragmentActivity).get(C1233080i5H.class)).LJIIIZ("message_privacy_update_bar", "message_privacy_update_bar");
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        IMExtKt.LJIIJ(RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.ChatPermissionGuideUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1856440yIh) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(424)), getLifecycleOwner(), new AObjectS173S0100000_36(this, 48));
    }

    private final void initSubTitle() {
        int iIndexOf$default;
        this.subTitleTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._3od_res_0x7f0ac0a0);
        String strLIZJ = StrangerDisturbSetting.LIZ().LIZJ();
        SpannableString spannableString = new SpannableString(strLIZJ);
        String strLIZIZ = StrangerDisturbSetting.LIZ().LIZIZ();
        if (!TextUtils.isEmpty(strLIZIZ) && strLIZIZ != null) {
            if (strLIZJ != null && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZJ, strLIZIZ, 0, false, 6, (Object) null)) >= 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0yJD
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        this.a.mobEnableImGuideBanner("click_detail");
                        this.a.clickDetail();
                        this.a.tryHideBar();
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.context, R.color.__res_0x7f060280));
                    }
                }, iIndexOf$default, strLIZIZ.length() + iIndexOf$default, 33);
            }
            DuxTextView duxTextView = this.subTitleTextView;
            if (duxTextView != null) {
                duxTextView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        DuxTextView duxTextView2 = this.subTitleTextView;
        if (duxTextView2 != null) {
            duxTextView2.setText(spannableString);
        }
    }

    private final void initView() {
        this.titleTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._3og_res_0x7f0ac0a3);
        this.imgClose = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.lj1);
        DuxTextView duxTextView = this.titleTextView;
        if (duxTextView != null) {
            duxTextView.setText(StrangerDisturbSetting.LIZ().LIZLLL());
        }
        DuxTextView duxTextView2 = this.subTitleTextView;
        if (duxTextView2 != null) {
            duxTextView2.setText(StrangerDisturbSetting.LIZ().LIZJ());
        }
        this.containerView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.u81);
        initSubTitle();
        AutoRTLImageView autoRTLImageView = this.imgClose;
        if (autoRTLImageView != null) {
            ViewExtensionKt.LIZJ(autoRTLImageView, new ALambdaS920S0100000_36(this, 309));
        }
    }

    public final void mobEnableImGuideBanner(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", str);
        c1849320y7D.LJJIFFI("enter_from", "message");
        C1866710yZG.LJFF("message_privacy_update_bar", c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatPermissionGuideUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.context = (Context) getInjectionAware().get(Context.class, null);
        this.fragmentActivity = (FragmentActivity) getInjectionAware().LIZ(FragmentActivity.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.ChatPermissionGuideUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1856440yIh) obj).a);
            }
        }).observe(getLifecycleOwner(), new C514970K1k(new ALambdaS920S0100000_36(this, 310)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.ChatPermissionGuideUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1856440yIh) obj).b;
            }
        }).observe(getLifecycleOwner(), new C514970K1k(new ALambdaS920S0100000_36(this, 311)));
    }
}
