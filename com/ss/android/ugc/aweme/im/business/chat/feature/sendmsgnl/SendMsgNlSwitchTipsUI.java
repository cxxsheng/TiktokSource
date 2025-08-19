package com.ss.android.ugc.aweme.im.business.chat.feature.sendmsgnl;

import X.C1719190ujK;
import X.C19904112nU;
import X.C2275208p1;
import X.InterfaceC1728110uxi;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMSendMsgWithNlSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.sendmsgnl.SendMsgNlSwitchTipsLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class SendMsgNlSwitchTipsUI extends RipsUI<SendMsgNlSwitchTipsLogic, C1719190ujK> {
    public ImageView closeIv;
    public TextView tipsTv;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1c10;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1719190ujK initialState() {
        return new C1719190ujK(false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onBootFinished() {
        super.onBootFinished();
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2275208p1(new ALambdaS918S0100000_34(this, 427)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendMsgNlSwitchTipsUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(final View myView) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.closeIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.iv_close);
        this.tipsTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.tv_tips);
        if (((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).isConsultChat() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.zpb)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        Lazy lazy = IMSendMsgWithNlSetting.LIZIZ;
        String strLIZJ = ((C19904112nU) lazy.getValue()).LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        SpannableString spannableString = new SpannableString(strLIZJ);
        String[] strArrLIZIZ = ((C19904112nU) lazy.getValue()).LIZIZ();
        if (strArrLIZIZ == null) {
            strArrLIZIZ = new String[0];
        }
        int length = strArrLIZIZ.length;
        for (int i = 0; i < length; i++) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZJ, strArrLIZIZ[i], 0, false, 6, (Object) null);
            if (iIndexOf$default != -1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.08Vu
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(myView.getContext(), R.color.__res_0x7f060280));
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        if (myView.getContext() instanceof Activity) {
                            SendMsgNlSwitchTipsLogic logic = this.getLogic();
                            Context context = myView.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                            logic.gotoSettingPage((Activity) context);
                        } else {
                            IMLog2.LIZJ(IMModuleTag.CHAT_ROOM, "the context is not activity");
                        }
                        this.getLogic().mobClick("try");
                    }
                }, iIndexOf$default, strArrLIZIZ[i].length() + iIndexOf$default, 33);
            }
        }
        TextView textView = this.tipsTv;
        if (textView != null) {
            textView.setText(spannableString);
        }
        TextView textView2 = this.tipsTv;
        if (textView2 != null) {
            textView2.setClickable(true);
        }
        TextView textView3 = this.tipsTv;
        if (textView3 != null) {
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
        TextView textView4 = this.tipsTv;
        if (textView4 != null) {
            textView4.setHighlightColor(0);
        }
        ImageView imageView = this.closeIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 327));
        }
        if (PlatformAbility.LIZIZ.getFont().LJII()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS18S0200000_4(this, myView, 183));
        }
        getLogic().mobShow();
    }
}
