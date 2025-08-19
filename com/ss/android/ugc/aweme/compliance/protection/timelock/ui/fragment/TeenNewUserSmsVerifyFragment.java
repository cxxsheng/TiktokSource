package com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment;

import X.AbstractC1445805eX;
import X.C2282891EHc;
import X.InterfaceC1448105eu;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TeenNewUserSmsVerifyFragment;
import com.ss.android.ugc.aweme.compliance.protection.viewmodel.api.TeenNewUserOutApi;
import com.ss.android.ugc.aweme.compliance.protection.widgets.TeenRoundRectEditText;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class TeenNewUserSmsVerifyFragment extends AmeBaseFragment {
    public TeenRoundRectEditText c;
    public DuxButton d;
    public String e = "";
    public DuxTextView f;
    public DuxTextView g;
    public DuxBasicPanel h;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TeenNewUserSmsVerifyFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenNewUserSmsVerifyFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        View editText;
        TeenRoundRectEditText teenRoundRectEditText = this.c;
        if (teenRoundRectEditText != null) {
            editText = teenRoundRectEditText.getEditText();
        } else {
            editText = null;
        }
        KeyboardUtils.dismissKeyboard(editText);
        super.onDestroy();
    }

    public final void wV(String str) {
        DuxTextView duxTextView = this.g;
        if (duxTextView != null) {
            int i = 0;
            if (str == null || str.length() == 0) {
                i = 4;
            }
            duxTextView.setVisibility(i);
            duxTextView.setText(str);
        }
    }

    public final void uV(final String str) {
        Lazy lazy = TeenNewUserOutApi.LIZ;
        TeenNewUserOutApi.LIZ().notifySmsCode(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1445805eX<BaseResponse>() { // from class: X.05eY
            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                try {
                    if (e instanceof ApiServerException) {
                        if (((ApiServerException) e).getErrorCode() == 3022055) {
                            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                            Context contextRequireContext = this.a.requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                            DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, ((ApiServerException) e).getErrorMsg(), null, null, 0, false, null, false, 252, null);
                        } else {
                            DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                            Context contextRequireContext2 = this.a.requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                            DuxToastV2.makeShowSystemToast$default(duxToastV22, contextRequireContext2, "网络错误，请重试", null, null, 0, false, null, false, 252, null);
                        }
                    } else {
                        DuxToastV2 duxToastV23 = DuxToastV2.INSTANCE;
                        Context contextRequireContext3 = this.a.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                        DuxToastV2.makeShowSystemToast$default(duxToastV23, contextRequireContext3, "网络错误，请重试", null, null, 0, false, null, false, 252, null);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.tim6.ui.fra.TeenNewUserSmsVerifyFragment$onNotifySmsCode$1", "oer", "java/lang/Exception", ProfileManager.VERSION);
                }
                this.a.vV(0);
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object obj) {
                BaseResponse t2 = (BaseResponse) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                try {
                    if (t2.status_code == 0) {
                        if (Intrinsics.areEqual(str, "sms")) {
                            final TeenNewUserSmsVerifyFragment teenNewUserSmsVerifyFragment = this.a;
                            teenNewUserSmsVerifyFragment.getClass();
                            CountDownTimer countDownTimer = new CountDownTimer() { // from class: X.05eV
                                public AsyncContext _async_context;

                                @Override // android.os.CountDownTimer
                                public final void onFinish() {
                                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                    try {
                                        teenNewUserSmsVerifyFragment.vV(0);
                                        cancel();
                                    } finally {
                                        CallbackContextCarrier.restore(zReplay);
                                    }
                                }

                                {
                                    super(60000L, 1000L);
                                }

                                @Override // android.os.CountDownTimer
                                public final void onTick(long j) {
                                    teenNewUserSmsVerifyFragment.vV((int) (j / 1000));
                                }
                            };
                            CallbackContextCarrier.captureAndSet(countDownTimer);
                            countDownTimer.start();
                        }
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        Context contextRequireContext = this.a.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, "验证码发送成功", null, null, 0, false, null, false, 252, null);
                        return;
                    }
                    DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                    Context contextRequireContext2 = this.a.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    DuxToastV2.makeShowSystemToast$default(duxToastV22, contextRequireContext2, t2.status_msg, null, null, 0, false, null, false, 252, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tim6.ui.fra.TeenNewUserSmsVerifyFragment$onNotifySmsCode$1", "onex", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void vV(int i) {
        if (i > 0) {
            DuxTextView duxTextView = this.f;
            if (duxTextView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append("秒后重新发送");
                duxTextView.setText(StringBuilderCache.release(sb));
            }
            DuxTextView duxTextView2 = this.f;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            }
            DuxTextView duxTextView3 = this.f;
            if (duxTextView3 != null) {
                duxTextView3.setEnabled(false);
                return;
            }
            return;
        }
        DuxTextView duxTextView4 = this.f;
        if (duxTextView4 != null) {
            duxTextView4.setText("重新发送");
        }
        DuxTextView duxTextView5 = this.f;
        if (duxTextView5 != null) {
            duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
        }
        DuxTextView duxTextView6 = this.f;
        if (duxTextView6 == null) {
            return;
        }
        duxTextView6.setEnabled(true);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        final View editText;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        view.setPadding(0, StatusBarUtil.getStatusBarHeight(), 0, 0);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l5t);
        this.f = duxTextView;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 1797));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0by_res_0x7f0aabb0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1798));
        }
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0eu_res_0x7f0aac26);
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f081677);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS40S0100000_2(this, 1799));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_n_res_0x7f0a7f10);
        if (textView != null) {
            Bundle arguments = getArguments();
            if (arguments != null && (string = arguments.getString("phone_number", null)) != null) {
                textView.setVisibility(0);
                StringBuilder sb = new StringBuilder();
                int length = string.length();
                for (int i = 0; i < length; i++) {
                    sb.append(string.charAt(i));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("+86 ");
                sb2.append(PhoneNumberUtil.LIZ(sb));
                textView.setText(StringBuilderCache.release(sb2));
            } else {
                textView.setVisibility(4);
            }
        }
        TeenRoundRectEditText teenRoundRectEditText = (TeenRoundRectEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yna);
        this.c = teenRoundRectEditText;
        if (teenRoundRectEditText != null) {
            teenRoundRectEditText.D1(this, new C2282891EHc(0), AFLambdaS354S0000000_2.get$arr$(117));
            teenRoundRectEditText.setOnTextWatcher(new InterfaceC1448105eu() { // from class: X.05eT
                @Override // X.InterfaceC1448105eu
                public final void LIZ(String str) {
                    View editText2;
                    if (str != null && str.length() == 4) {
                        TeenRoundRectEditText teenRoundRectEditText2 = this.LIZ.c;
                        if (teenRoundRectEditText2 != null) {
                            editText2 = teenRoundRectEditText2.getEditText();
                        } else {
                            editText2 = null;
                        }
                        KeyboardUtils.dismissKeyboard(editText2);
                        DuxButton duxButton = this.LIZ.d;
                        if (duxButton != null) {
                            duxButton.setEnabled(true);
                        }
                    } else {
                        DuxButton duxButton2 = this.LIZ.d;
                        if (duxButton2 != null) {
                            duxButton2.setEnabled(false);
                        }
                    }
                    TeenNewUserSmsVerifyFragment teenNewUserSmsVerifyFragment = this.LIZ;
                    if (str == null) {
                        str = "";
                    }
                    teenNewUserSmsVerifyFragment.e = str;
                }
            });
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(teenRoundRectEditText, R.id.s4p);
            if (textView2 != null) {
                textView2.setText((CharSequence) null);
            }
        }
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        this.d = duxButton;
        if (duxButton != null) {
            duxButton.setEnabled(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 1800));
        }
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0dw_res_0x7f0aac00);
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(this, duxTextView2, 410));
        }
        vV(0);
        uV("sms");
        TeenRoundRectEditText teenRoundRectEditText2 = this.c;
        if (teenRoundRectEditText2 != null && (editText = teenRoundRectEditText2.getEditText()) != null) {
            editText.requestFocus();
            TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.05eS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        KeyboardUtils.openKeyboardImplicit(editText);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tim6.ui.fra.TeenNewUserSmsVerifyFragment$showIme$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e, "teen_new_user_show_ime");
                    }
                }
            }, 200L);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a31, viewGroup, false);
    }
}
