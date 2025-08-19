package com.ss.android.ugc.aweme.feed.bottomdialog;

import X.C0WDX;
import X.C20187213s3;
import Y.ACListenerS57S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class OfflineModeGuideDialog extends BottomSheetDialogFragment {
    public static final C0WDX Companion = new Object() { // from class: X.0WDX
    };
    public TextView cacheDesc;
    public TextView cacheDescAppend;
    public ImageView cancelBox;
    public Button enterNow;
    public WeakReference<Context> mContextWeakReference;
    public Button nextTime;
    public ImageView offlineImgTitle;
    public TextView offlineModeTitle;
    public Context offlinemodeContext;
    public Button open;
    public Button openNotNow;
    public OfflineModeGuideDialog settingDialog;

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }

    @JvmStatic
    public static final OfflineModeGuideDialog createSettingDialog() {
        Companion.getClass();
        return new OfflineModeGuideDialog();
    }

    public final void dismissDialog() {
        if (isDialogShowing(this, -1, -1)) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (OfflineReportEvent.LJJLIIIJ > 3) {
            OfflineReportEvent.LIZLLL(C20187213s3.LJIILJJIL);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.isDestroyed();
        }
    }

    public final void setBtnStatusForVideo() {
        Button button = this.open;
        if (button != null) {
            button.setVisibility(8);
        }
        Button button2 = this.openNotNow;
        if (button2 != null) {
            button2.setVisibility(8);
        }
        Button button3 = this.nextTime;
        if (button3 != null) {
            button3.setVisibility(0);
        }
        Button button4 = this.enterNow;
        if (button4 != null) {
            button4.setVisibility(0);
        }
        TextView textView = this.cacheDesc;
        if (textView != null) {
            textView.setText("监测到当前网络信号弱，推荐进入「离线模式」，");
        }
        TextView textView2 = this.cacheDescAppend;
        if (textView2 != null) {
            textView2.setText("不用网络也可以流畅的刷视频。");
        }
        TextView textView3 = this.offlineModeTitle;
        if (textView3 != null) {
            textView3.setText("离线模式");
        }
        ImageView imageView = this.offlineImgTitle;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f081423);
        }
    }

    public final void setFeedDetailContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.offlinemodeContext = context;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12091a);
    }

    private final void initView(View view) {
        this.open = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ccz);
        this.openNotNow = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cc0);
        this.nextTime = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ccu);
        this.enterNow = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cci);
        this.offlineImgTitle = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.shs);
        this.offlineModeTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sht);
        this.cacheDesc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2jc_res_0x7f0ab984);
        this.cacheDescAppend = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2jd_res_0x7f0ab985);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cgd);
        this.cancelBox = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS57S0100000_20(this, 89));
        }
        Button button = this.openNotNow;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS57S0100000_20(this, 90));
        }
        Button button2 = this.open;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS57S0100000_20(this, 91));
        }
        Button button3 = this.enterNow;
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS57S0100000_20(this, 92));
        }
        Button button4 = this.nextTime;
        if (button4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS57S0100000_20(this, 93));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0969, viewGroup, false);
    }

    public final boolean isDialogShowing(OfflineModeGuideDialog dialog, int i, int i2) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (i != -1) {
            OfflineReportEvent.LJJLI = i;
        }
        if (i2 != -1) {
            PthreadTimer pthreadTimer = C20187213s3.LIZ;
            C20187213s3.LJIILJJIL = i2;
        }
        if (dialog.getDialog() != null) {
            Dialog dialog2 = dialog.getDialog();
            Intrinsics.checkNotNull(dialog2);
            if (dialog2.isShowing()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
