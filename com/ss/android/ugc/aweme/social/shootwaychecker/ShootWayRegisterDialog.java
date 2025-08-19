package com.ss.android.ugc.aweme.social.shootwaychecker;

import X.InterfaceC1650206Rl;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS110S0100000_23;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.creation.Basic;
import com.ss.android.ugc.aweme.creation.CameraComposerSettings;
import com.ss.android.ugc.aweme.creation.ShootWayCheck;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.shootwaychecker.ShootWayRegisterDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes17.dex */
public final class ShootWayRegisterDialog extends DialogFragment {
    public int curTimeCount;
    public TextView descView;
    public final Handler handler;
    public TextView ignoreView;
    public final InterfaceC1650206Rl listener;
    public final int maxTimeCount;
    public TextView noShowTodyView;
    public EditText ownerEdit;
    public TextView registerView;
    public final Runnable runnable;
    public final String schema;
    public final CameraComposerSettings settings;
    public final String shootWay;
    public EditText titleEdit;
    public TextView titleView;

    public final InterfaceC1650206Rl getListener() {
        return this.listener;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
    }

    public final void postMessages() {
        this.handler.postDelayed(this.runnable, 1000L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(MathKt__MathJVMKt.roundToInt(getScreenWidth(getContext()) * 0.9d), -2);
        }
    }

    public final void onSuccess() {
        String alertButtonNextText;
        EditText editText = this.ownerEdit;
        if (editText != null) {
            editText.setVisibility(8);
        }
        EditText editText2 = this.titleEdit;
        if (editText2 != null) {
            editText2.setVisibility(8);
        }
        TextView textView = this.registerView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.descView;
        if (textView2 != null) {
            textView2.setText(requireContext().getApplicationContext().getString(R.string.__res_0x7f111e5a));
        }
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
        TextView textView3 = this.ignoreView;
        if (textView3 != null) {
            textView3.setEnabled(true);
        }
        TextView textView4 = this.ignoreView;
        if (textView4 != null) {
            textView4.setAlpha(1.0f);
        }
        TextView textView5 = this.ignoreView;
        if (textView5 != null) {
            ShootWayCheck shootWayCheck = this.settings.getShootWayCheck();
            if (shootWayCheck == null || (alertButtonNextText = shootWayCheck.getAlertButtonNextText()) == null) {
                alertButtonNextText = "";
            }
            textView5.setText(alertButtonNextText);
        }
    }

    private final int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = MathKt__MathJVMKt.roundToInt(getScreenWidth(view.getContext()) * 0.9d);
                layoutParams.height = -2;
            }
            view.requestLayout();
        }
    }

    public final void register(InterfaceC1650206Rl interfaceC1650206Rl) {
        String string;
        Editable text;
        String string2;
        Editable text2;
        EditText editText = this.ownerEdit;
        String str = "";
        if (editText == null || (text2 = editText.getText()) == null || (string = text2.toString()) == null) {
            string = "";
        }
        EditText editText2 = this.titleEdit;
        if (editText2 != null && (text = editText2.getText()) != null && (string2 = text.toString()) != null) {
            str = string2;
        }
        if (string.length() != 0 && str.length() != 0) {
            TextView textView = this.registerView;
            if (textView != null) {
                textView.setText("注册中");
                textView.setAlpha(0.5f);
                textView.setEnabled(false);
            }
            Lazy<Keva> lazy = ShootWayCheckerRepo.LIZ;
            String shootWay = this.shootWay;
            String schema = this.schema;
            Intrinsics.checkNotNullParameter(shootWay, "shootWay");
            Intrinsics.checkNotNullParameter(schema, "schema");
            ((ShootWayCheckerApi) CreativeNetworkFactory.LIZ("https://creativity.bytedance.net", ShootWayCheckerApi.class, 1701, null)).searchCoCreateUser(string, shootWay, schema, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 463), 75), new AConsumerS110S0100000_23((Function1) new ALambdaS476S0200000_3(this, interfaceC1650206Rl, 153), 75));
            return;
        }
        CreativeStyleToastFactory.LIZJ(getContext(), "请输入有效邮箱前缀和配置名称");
    }

    private final void initViews(View view) {
        String alertButtonNextText;
        String alertButtonNextText2;
        String alertButtonRegisterText;
        String string;
        Context applicationContext;
        String registerNamePlaceholder;
        EditText editText;
        String registerOwnerPlaceholder;
        EditText editText2;
        String alertMessage;
        TextView textView;
        String ownerAndroid;
        String alertTitle;
        TextView textView2;
        String testEnvPrefix;
        this.titleView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.descView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.desc);
        this.ownerEdit = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jcf);
        this.titleEdit = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lyo);
        this.registerView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_6_res_0x7f0a8bd1);
        this.noShowTodyView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_i_res_0x7f0a78b4);
        ShootWayCheck shootWayCheck = this.settings.getShootWayCheck();
        String str = "";
        if (shootWayCheck != null && (alertTitle = shootWayCheck.getAlertTitle()) != null && (textView2 = this.titleView) != null) {
            StringBuilder sb = StringBuilderCache.get();
            Basic basic = this.settings.getBasic();
            if (basic == null || (testEnvPrefix = basic.getTestEnvPrefix()) == null) {
                testEnvPrefix = "";
            }
            sb.append(testEnvPrefix);
            sb.append(alertTitle);
            textView2.setText(StringBuilderCache.release(sb));
        }
        ShootWayCheck shootWayCheck2 = this.settings.getShootWayCheck();
        if (shootWayCheck2 != null && (alertMessage = shootWayCheck2.getAlertMessage()) != null && (textView = this.descView) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(alertMessage);
            Basic basic2 = this.settings.getBasic();
            if (basic2 == null || (ownerAndroid = basic2.getOwnerAndroid()) == null) {
                ownerAndroid = "";
            }
            sb2.append(ownerAndroid);
            textView.setText(StringBuilderCache.release(sb2));
        }
        ShootWayCheck shootWayCheck3 = this.settings.getShootWayCheck();
        if (shootWayCheck3 != null && (registerOwnerPlaceholder = shootWayCheck3.getRegisterOwnerPlaceholder()) != null && (editText2 = this.ownerEdit) != null) {
            editText2.setHint(registerOwnerPlaceholder);
        }
        ShootWayCheck shootWayCheck4 = this.settings.getShootWayCheck();
        if (shootWayCheck4 != null && (registerNamePlaceholder = shootWayCheck4.getRegisterNamePlaceholder()) != null && (editText = this.titleEdit) != null) {
            editText.setHint(registerNamePlaceholder);
        }
        TextView textView3 = this.noShowTodyView;
        if (textView3 != null) {
            Context context = getContext();
            if (context == null || (applicationContext = context.getApplicationContext()) == null || (string = applicationContext.getString(R.string.__res_0x7f111e59)) == null) {
                string = "";
            }
            textView3.setText(string);
        }
        TextView textView4 = this.registerView;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS41S0100000_3(this, 412));
            ShootWayCheck shootWayCheck5 = this.settings.getShootWayCheck();
            if (shootWayCheck5 != null) {
                alertButtonRegisterText = shootWayCheck5.getAlertButtonRegisterText();
            } else {
                alertButtonRegisterText = null;
            }
            textView4.setText(alertButtonRegisterText);
        }
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k33);
        this.ignoreView = textView5;
        if (this.maxTimeCount == 0) {
            if (textView5 != null) {
                textView5.setEnabled(true);
            }
            TextView textView6 = this.ignoreView;
            if (textView6 != null) {
                textView6.setAlpha(1.0f);
            }
            TextView textView7 = this.ignoreView;
            if (textView7 != null) {
                ShootWayCheck shootWayCheck6 = this.settings.getShootWayCheck();
                if (shootWayCheck6 != null && (alertButtonNextText2 = shootWayCheck6.getAlertButtonNextText()) != null) {
                    str = alertButtonNextText2;
                }
                textView7.setText(str);
            }
        } else {
            if (textView5 != null) {
                textView5.setEnabled(false);
            }
            TextView textView8 = this.ignoreView;
            if (textView8 != null) {
                textView8.setAlpha(0.5f);
            }
            TextView textView9 = this.ignoreView;
            if (textView9 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                ShootWayCheck shootWayCheck7 = this.settings.getShootWayCheck();
                if (shootWayCheck7 != null && (alertButtonNextText = shootWayCheck7.getAlertButtonNextText()) != null) {
                    str = alertButtonNextText;
                }
                sb3.append(str);
                sb3.append(this.maxTimeCount - this.curTimeCount);
                sb3.append('s');
                textView9.setText(StringBuilderCache.release(sb3));
            }
            this.handler.postDelayed(this.runnable, 1000L);
        }
        TextView textView10 = this.ignoreView;
        if (textView10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView10, new ACListenerS41S0100000_3(this, 413));
        }
        TextView textView11 = this.noShowTodyView;
        if (textView11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView11, new ACListenerS41S0100000_3(this, 414));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3771, viewGroup, false);
    }

    public ShootWayRegisterDialog(Context context, InterfaceC1650206Rl listener, String schema, String shootWay, CameraComposerSettings settings) {
        int iIntValue;
        Integer alertButtonNextBlockInterval;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.listener = listener;
        this.schema = schema;
        this.shootWay = shootWay;
        this.settings = settings;
        ShootWayCheck shootWayCheck = settings.getShootWayCheck();
        if (shootWayCheck != null && (alertButtonNextBlockInterval = shootWayCheck.getAlertButtonNextBlockInterval()) != null) {
            iIntValue = alertButtonNextBlockInterval.intValue();
        } else {
            iIntValue = 10;
        }
        this.maxTimeCount = iIntValue;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShootWayRegisterDialog_<init>_handler");
        this.handler = transmitHandler;
        this.runnable = new Runnable() { // from class: X.0cbx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String alertButtonNextText;
                String alertButtonNextText2;
                ShootWayRegisterDialog shootWayRegisterDialog = this.a;
                int i = shootWayRegisterDialog.curTimeCount;
                String str = "";
                if (i <= shootWayRegisterDialog.maxTimeCount - 1) {
                    shootWayRegisterDialog.curTimeCount = i + 1;
                    TextView textView = shootWayRegisterDialog.ignoreView;
                    if (textView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        ShootWayCheck shootWayCheck2 = this.a.settings.getShootWayCheck();
                        if (shootWayCheck2 != null && (alertButtonNextText2 = shootWayCheck2.getAlertButtonNextText()) != null) {
                            str = alertButtonNextText2;
                        }
                        sb.append(str);
                        ShootWayRegisterDialog shootWayRegisterDialog2 = this.a;
                        sb.append(shootWayRegisterDialog2.maxTimeCount - shootWayRegisterDialog2.curTimeCount);
                        sb.append('s');
                        textView.setText(StringBuilderCache.release(sb));
                    }
                    this.a.postMessages();
                    return;
                }
                TextView textView2 = shootWayRegisterDialog.ignoreView;
                if (textView2 != null) {
                    textView2.setEnabled(true);
                }
                TextView textView3 = this.a.ignoreView;
                if (textView3 != null) {
                    textView3.setAlpha(1.0f);
                }
                ShootWayRegisterDialog shootWayRegisterDialog3 = this.a;
                TextView textView4 = shootWayRegisterDialog3.ignoreView;
                if (textView4 != null) {
                    ShootWayCheck shootWayCheck3 = shootWayRegisterDialog3.settings.getShootWayCheck();
                    if (shootWayCheck3 != null && (alertButtonNextText = shootWayCheck3.getAlertButtonNextText()) != null) {
                        str = alertButtonNextText;
                    }
                    textView4.setText(str);
                }
                QmiHandler.removeCallbacksAndMessages2(this.a.handler, null);
            }
        };
    }
}
