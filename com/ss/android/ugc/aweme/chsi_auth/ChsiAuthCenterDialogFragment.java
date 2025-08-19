package com.ss.android.ugc.aweme.chsi_auth;

import X.C1438405dL;
import X.InterfaceC13470058v;
import Y.ACListenerS0S1200000_2;
import Y.ACListenerS16S0200000_2;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ChsiAuthCenterDialogFragment extends DialogFragment implements Handler.Callback, SceneInterface {
    public static final C1438405dL Companion = new C1438405dL();
    public InterfaceC13470058v callback;
    public LinearLayout chsiCountDownLayout;
    public TextView chsiCountDownSecond;
    public TextView contentLinkTextView;
    public TextView contentTextView;
    public int currentSeconds;
    public final Handler handler;
    public TextView mainTitleTextView;
    public TextView negativeTextView;
    public TextView positiveTextView;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/chsi_auth/ChsiAuthCenterDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChsiAuthCenterDialogFragment";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_android_ugc_aweme_chsi_auth_ChsiAuthCenterDialogFragment_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final InterfaceC13470058v getCallback() {
        return this.callback;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
    }

    public ChsiAuthCenterDialogFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "ChsiAuthCenterDialogFragment_<init>_handler");
        this.handler = transmitHandler;
        this.currentSeconds = 3;
    }

    public final void setCallback(InterfaceC13470058v interfaceC13470058v) {
        this.callback = interfaceC13470058v;
    }

    public boolean com_ss_android_ugc_aweme_chsi_auth_ChsiAuthCenterDialogFragment_fork_by_async_handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 1) {
            int i = this.currentSeconds - 1;
            this.currentSeconds = i;
            if (i > 0) {
                TextView textView = this.chsiCountDownSecond;
                if (textView != null) {
                    textView.setText(String.valueOf(i));
                }
                QmiHandler.removeCallbacksAndMessages2(this.handler, null);
                this.handler.sendEmptyMessageDelayed(1, 1000L);
            } else {
                InterfaceC13470058v interfaceC13470058v = this.callback;
                if (interfaceC13470058v != null) {
                    interfaceC13470058v.LIZ();
                    return true;
                }
            }
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String string6 = null;
        if (arguments != null) {
            string = arguments.getString("main_title");
        } else {
            string = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString(MiPushMessage.KEY_CONTENT);
        } else {
            string2 = null;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string3 = arguments3.getString("content_link_text");
        } else {
            string3 = null;
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string4 = arguments4.getString("content_link");
        } else {
            string4 = null;
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            string5 = arguments5.getString("positive_text");
        } else {
            string5 = null;
        }
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            string6 = arguments6.getString("negative_text");
        }
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            z = arguments7.getBoolean("count_down");
        } else {
            z = false;
        }
        TextView textView = this.mainTitleTextView;
        if (textView != null) {
            textView.setText(string);
        }
        TextView textView2 = this.contentTextView;
        if (textView2 != null) {
            textView2.setText(string2);
        }
        if (TextUtils.isEmpty(string3)) {
            TextView textView3 = this.contentLinkTextView;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        } else {
            TextView textView4 = this.contentLinkTextView;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            TextView textView5 = this.contentLinkTextView;
            if (textView5 != null) {
                textView5.setText(string3);
            }
            TextView textView6 = this.contentLinkTextView;
            if (textView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS0S1200000_2(textView6, view, string4, 10));
            }
        }
        TextView textView7 = this.positiveTextView;
        if (textView7 != null) {
            textView7.setText(string5);
        }
        TextView textView8 = this.positiveTextView;
        if (textView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, new ACListenerS16S0200000_2(textView8, this, 348));
        }
        if (TextUtils.isEmpty(string6)) {
            TextView textView9 = this.negativeTextView;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
        } else {
            TextView textView10 = this.negativeTextView;
            if (textView10 != null) {
                textView10.setVisibility(0);
            }
            TextView textView11 = this.negativeTextView;
            if (textView11 != null) {
                textView11.setText(string6);
            }
            TextView textView12 = this.negativeTextView;
            if (textView12 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView12, new ACListenerS16S0200000_2(textView12, this, 349));
            }
        }
        if (z) {
            LinearLayout linearLayout = this.chsiCountDownLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            TextView textView13 = this.chsiCountDownSecond;
            if (textView13 != null) {
                textView13.setText(String.valueOf(this.currentSeconds));
            }
            this.handler.sendEmptyMessageDelayed(1, 1000L);
            return;
        }
        LinearLayout linearLayout2 = this.chsiCountDownLayout;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f10, viewGroup, false);
        this.mainTitleTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dlt);
        this.contentTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dlp);
        this.contentLinkTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dlq);
        this.positiveTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dlv);
        this.negativeTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dlu);
        this.chsiCountDownLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dlr);
        this.chsiCountDownSecond = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dls);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
