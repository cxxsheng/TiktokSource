package com.ss.android.ugc.aweme.social.schemacheck;

import X.AnonymousClass0540;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.creation.Basic;
import com.ss.android.ugc.aweme.creation.CameraComposerSettings;
import com.ss.android.ugc.aweme.creation.OldSchemaCheck;
import com.ss.android.ugc.aweme.creation.ShootWayCheck;
import com.ss.android.ugc.aweme.property.ComposerShootWayCheckerSettings;
import com.ss.android.ugc.aweme.social.schemacheck.OldSchemaCheckDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes17.dex */
public final class OldSchemaCheckDialog extends DialogFragment {
    public int curTimeCount;
    public TextView descView;
    public final Handler handler;
    public TextView ignoreView;
    public final AnonymousClass0540 listener;
    public final int maxTimeCount;
    public final Runnable runnable;
    public final CameraComposerSettings settings;
    public TextView titleView;

    public final AnonymousClass0540 getListener() {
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

    private final void initViews(View view) {
        String alertButtonNextText;
        String alertButtonNextText2;
        String promptDetail;
        TextView textView;
        String ownerAndroid;
        String promptTitle;
        TextView textView2;
        String testEnvPrefix;
        this.titleView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.descView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.desc);
        OldSchemaCheck oldSchemaCheck = this.settings.getOldSchemaCheck();
        String str = "";
        if (oldSchemaCheck != null && (promptTitle = oldSchemaCheck.getPromptTitle()) != null && (textView2 = this.titleView) != null) {
            StringBuilder sb = StringBuilderCache.get();
            Basic basic = this.settings.getBasic();
            if (basic == null || (testEnvPrefix = basic.getTestEnvPrefix()) == null) {
                testEnvPrefix = "";
            }
            sb.append(testEnvPrefix);
            sb.append(promptTitle);
            textView2.setText(StringBuilderCache.release(sb));
        }
        OldSchemaCheck oldSchemaCheck2 = this.settings.getOldSchemaCheck();
        if (oldSchemaCheck2 != null && (promptDetail = oldSchemaCheck2.getPromptDetail()) != null && (textView = this.descView) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(promptDetail);
            sb2.append("。详情可联系");
            Basic basic2 = this.settings.getBasic();
            if (basic2 == null || (ownerAndroid = basic2.getOwnerAndroid()) == null) {
                ownerAndroid = "";
            }
            sb2.append(ownerAndroid);
            textView.setText(StringBuilderCache.release(sb2));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k33);
        this.ignoreView = textView3;
        if (this.maxTimeCount == 0) {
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
                if (shootWayCheck != null && (alertButtonNextText2 = shootWayCheck.getAlertButtonNextText()) != null) {
                    str = alertButtonNextText2;
                }
                textView5.setText(str);
            }
        } else {
            if (textView3 != null) {
                textView3.setEnabled(false);
            }
            TextView textView6 = this.ignoreView;
            if (textView6 != null) {
                textView6.setAlpha(0.5f);
            }
            TextView textView7 = this.ignoreView;
            if (textView7 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                ShootWayCheck shootWayCheck2 = this.settings.getShootWayCheck();
                if (shootWayCheck2 != null && (alertButtonNextText = shootWayCheck2.getAlertButtonNextText()) != null) {
                    str = alertButtonNextText;
                }
                sb3.append(str);
                sb3.append(this.maxTimeCount - this.curTimeCount);
                sb3.append('s');
                textView7.setText(StringBuilderCache.release(sb3));
            }
            this.handler.postDelayed(this.runnable, 1000L);
        }
        TextView textView8 = this.ignoreView;
        if (textView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, new ACListenerS40S0100000_2(this, 4014));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews(view);
    }

    public OldSchemaCheckDialog(Context context, AnonymousClass0540 listener) {
        int iIntValue;
        Integer alertButtonNextBlockInterval;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        CameraComposerSettings cameraComposerSettingsLIZ = ComposerShootWayCheckerSettings.LIZ();
        this.settings = cameraComposerSettingsLIZ;
        OldSchemaCheck oldSchemaCheck = cameraComposerSettingsLIZ.getOldSchemaCheck();
        if (oldSchemaCheck != null && (alertButtonNextBlockInterval = oldSchemaCheck.getAlertButtonNextBlockInterval()) != null) {
            iIntValue = alertButtonNextBlockInterval.intValue();
        } else {
            iIntValue = 0;
        }
        this.maxTimeCount = iIntValue;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OldSchemaCheckDialog_<init>_handler");
        this.handler = transmitHandler;
        this.runnable = new Runnable() { // from class: X.0cby
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String alertButtonNextText;
                String alertButtonNextText2;
                OldSchemaCheckDialog oldSchemaCheckDialog = this.a;
                int i = oldSchemaCheckDialog.curTimeCount;
                String str = "继续";
                if (i <= oldSchemaCheckDialog.maxTimeCount - 1) {
                    oldSchemaCheckDialog.curTimeCount = i + 1;
                    TextView textView = oldSchemaCheckDialog.ignoreView;
                    if (textView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        OldSchemaCheck oldSchemaCheck2 = this.a.settings.getOldSchemaCheck();
                        if (oldSchemaCheck2 != null && (alertButtonNextText2 = oldSchemaCheck2.getAlertButtonNextText()) != null) {
                            str = alertButtonNextText2;
                        }
                        sb.append(str);
                        OldSchemaCheckDialog oldSchemaCheckDialog2 = this.a;
                        sb.append(oldSchemaCheckDialog2.maxTimeCount - oldSchemaCheckDialog2.curTimeCount);
                        sb.append('s');
                        textView.setText(StringBuilderCache.release(sb));
                    }
                    this.a.postMessages();
                    return;
                }
                TextView textView2 = oldSchemaCheckDialog.ignoreView;
                if (textView2 != null) {
                    textView2.setEnabled(true);
                }
                TextView textView3 = this.a.ignoreView;
                if (textView3 != null) {
                    textView3.setAlpha(1.0f);
                }
                OldSchemaCheckDialog oldSchemaCheckDialog3 = this.a;
                TextView textView4 = oldSchemaCheckDialog3.ignoreView;
                if (textView4 != null) {
                    OldSchemaCheck oldSchemaCheck3 = oldSchemaCheckDialog3.settings.getOldSchemaCheck();
                    if (oldSchemaCheck3 != null && (alertButtonNextText = oldSchemaCheck3.getAlertButtonNextText()) != null) {
                        str = alertButtonNextText;
                    }
                    textView4.setText(str);
                }
                QmiHandler.removeCallbacksAndMessages2(this.a.handler, null);
            }
        };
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
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d376c, viewGroup, false);
    }
}
