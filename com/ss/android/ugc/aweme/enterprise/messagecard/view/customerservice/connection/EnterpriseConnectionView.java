package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.connection;

import X.AbstractC1707290uQ8;
import X.AbstractC575740MbJ;
import X.C0XNL;
import X.C931360aEd;
import X.InterfaceC1028630clW;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.api.EnterpriseMessageCardApi;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes32.dex */
public final class EnterpriseConnectionView extends AbstractC1707290uQ8 {
    public ProgressBar b;
    public ImageView c;
    public TextView d;
    public TextView e;
    public String f;
    public InterfaceC1028630clW g;
    public final Lazy h;
    public final Lazy i;

    private final CoroutineScope getEnterpriseUIScope() {
        return (CoroutineScope) this.h.getValue();
    }

    public final EnterpriseMessageCardApi getEnterpriseNetworkService() {
        return (EnterpriseMessageCardApi) this.i.getValue();
    }

    public final void I1() {
        BuildersKt__Builders_commonKt.launch$default(getEnterpriseUIScope(), null, null, new EnterpriseConnectionView$sendCancelConnectionAction$1(this, null), 3, null);
        InterfaceC1028630clW interfaceC1028630clW = this.g;
        if (interfaceC1028630clW != null) {
            interfaceC1028630clW.LIZ(new HashMap<>());
        }
    }

    @Override // X.AbstractC1707290uQ8
    public final void D1() throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0fa6, this, true);
        this.b = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.exe);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.exc);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y1j);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c1__res_0x7f0a17fc);
        this.e = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 1975));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseConnectionView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(257));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(451));
    }

    @Override // X.AbstractC1707290uQ8, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.con86.EnterpriseConnectionView", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_connection_EnterpriseConnectionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final SpannableStringBuilder H1(int i, int i2, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString(getContext().getString(i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198)), 0, spannableString.length(), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(getContext(), 12.0f)), 0, spannableString.length(), 0);
        spannableStringBuilder.append((CharSequence) spannableString);
        SpannableString spannableString2 = new SpannableString(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary)), 0, spannableString2.length(), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new AbsoluteSizeSpan((int) UIUtils.dip2Px(getContext(), 12.0f)), 0, spannableString2.length(), 0);
        spannableStringBuilder.append((CharSequence) spannableString2);
        SpannableString spannableString3 = new SpannableString(getContext().getString(i2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198)), 0, spannableString3.length(), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, new AbsoluteSizeSpan((int) UIUtils.dip2Px(getContext(), 12.0f)), 0, spannableString3.length(), 0);
        spannableStringBuilder.append((CharSequence) spannableString3);
        return spannableStringBuilder;
    }

    @Override // X.AbstractC1707290uQ8
    public final void E1(Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW enterpriseMessageCardAction) {
        Map<String, String> ext;
        String string;
        int i2;
        Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
        if (message != null && (ext = message.getExt()) != null) {
            if (bundle != null) {
                string = bundle.getString("conversation_id");
            } else {
                string = null;
            }
            this.f = string;
            this.g = enterpriseMessageCardAction;
            String str = ext.get("a:ecs:queue_status");
            if (Intrinsics.areEqual(str, EnterpriseConnectionStatus.IN_QUEUE.getStatus())) {
                String str2 = ext.get("a:ecs:now_queue_num");
                if (str2 == null) {
                    str2 = "0";
                }
                C931360aEd.LJ(this.b);
                C931360aEd.LIZJ(this.c);
                TextView textView = this.d;
                if (textView != null) {
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    layoutParams.width = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                    C931360aEd.LJ(textView);
                    textView.setText(H1(R.string.__res_0x7f112b94, R.string.__res_0x7f112b95, str2), TextView.BufferType.SPANNABLE);
                }
                TextView textView2 = this.e;
                if (textView2 != null) {
                    C931360aEd.LJ(textView2);
                    textView2.setText(textView2.getContext().getString(R.string.__res_0x7f112b87));
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(str, EnterpriseConnectionStatus.CONNECTED.getStatus())) {
                String str3 = ext.get("a:ecs:staff_name");
                if (str3 == null) {
                    str3 = "";
                }
                C931360aEd.LIZJ(this.b);
                C931360aEd.LJ(this.c);
                TextView textView3 = this.d;
                if (textView3 != null) {
                    ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
                    layoutParams2.width = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams2);
                    C931360aEd.LJ(textView3);
                    textView3.setText(H1(R.string.__res_0x7f112b92, R.string.__res_0x7f112b93, str3), TextView.BufferType.SPANNABLE);
                }
                C931360aEd.LIZJ(this.e);
                return;
            }
            EnterpriseConnectionStatus enterpriseConnectionStatus = EnterpriseConnectionStatus.CUSTOMER_CANCEL;
            if (!Intrinsics.areEqual(str, enterpriseConnectionStatus.getStatus()) && !Intrinsics.areEqual(str, EnterpriseConnectionStatus.SYSTEM_CANCEL.getStatus())) {
                return;
            }
            C931360aEd.LIZJ(this.b);
            C931360aEd.LIZJ(this.c);
            C931360aEd.LIZJ(this.e);
            TextView textView4 = this.d;
            if (textView4 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = textView4.getLayoutParams();
            layoutParams3.width = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, layoutParams3);
            C931360aEd.LJ(textView4);
            if (Intrinsics.areEqual(str, enterpriseConnectionStatus.getStatus())) {
                i2 = R.string.__res_0x7f112b89;
            } else {
                i2 = R.string.__res_0x7f112b88;
            }
            textView4.setText(textView4.getContext().getString(i2));
        }
    }
}
