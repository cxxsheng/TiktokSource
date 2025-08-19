package com.minigame.merge.miniapp.favorite;

import X.C482310Ip0;
import X.C496360JRv;
import Y.ACListenerS48S0100000_11;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.ServiceCallback;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CollectionToast extends AbsDialog {
    public final String START_TYPE_COLLECT_TOAST;
    public final String appId;
    public final BdpAppContext bdpContext;
    public final ServiceCallback handler;
    public final boolean isCollect;
    public boolean isShowing;
    public View mDialogView;
    public TextView tv;

    public final String getAppId() {
        return this.appId;
    }

    public final ServiceCallback getHandler() {
        return this.handler;
    }

    public final String getSTART_TYPE_COLLECT_TOAST() {
        return this.START_TYPE_COLLECT_TOAST;
    }

    public final boolean isCollect() {
        return this.isCollect;
    }

    public final void showDialog(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.isShowing = true;
        show(activity.getSupportFragmentManager(), (String) null);
        BdpPool.postMain(2000L, new Runnable() { // from class: X.0JBB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isShowing) {
                    SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                    sandboxJsonObject.put("isFavorited", Boolean.TRUE);
                    ServiceCallback handler = this.a.getHandler();
                    if (handler != null) {
                        handler.callBack(sandboxJsonObject);
                    }
                }
                this.a.dismissAllowingStateLoss();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yf9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById<TextView>(R.id.tv_toast)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.tv = textView;
        if (this.isCollect) {
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv");
                textView = null;
            }
            textView.setText(R.string.__res_0x7f1157ed);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1_), new ACListenerS48S0100000_11(this, 14));
        } else {
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv");
                textView = null;
            }
            textView.setText(R.string.__res_0x7f1157eb);
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            dialog.getContext();
            attributes.y = (int) C496360JRv.LIZIZ(40.0f);
            getContext();
            attributes.height = (int) C496360JRv.LIZIZ(40.0f);
            if (this.isCollect) {
                getContext();
                attributes.width = (int) C496360JRv.LIZIZ(188.0f);
            }
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8, 8);
            window.setDimAmount(0.0f);
            window.setGravity(48);
            if (this.isCollect) {
                C482310Ip0.LJJIJ(this.bdpContext, this.START_TYPE_COLLECT_TOAST);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.isCollect) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2553, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflater.inflate(R.layou…layout, container, false)");
            this.mDialogView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2554, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflater.inflate(R.layou…layout, container, false)");
            this.mDialogView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        }
        View view = this.mDialogView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDialogView");
            return null;
        }
        return view;
    }

    public CollectionToast(BdpAppContext bdpContext, String appId, boolean z, ServiceCallback serviceCallback) {
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.bdpContext = bdpContext;
        this.appId = appId;
        this.isCollect = z;
        this.handler = serviceCallback;
        this.isShowing = true;
        this.START_TYPE_COLLECT_TOAST = "collect_toast";
    }
}
