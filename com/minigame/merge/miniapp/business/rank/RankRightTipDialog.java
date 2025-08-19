package com.minigame.merge.miniapp.business.rank;

import X.C1476005jP;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.OnScreenOrientationChangedListener;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RankRightTipDialog extends DialogFragment {
    public final BdpAppContext bdpContext;
    public View dialogContent;
    public final C1476005jP mOnScreenOrientationChangedListener;
    public ArrayList<View> recyclerList;

    public final ArrayList<View> getRecyclerList() {
        return this.recyclerList;
    }

    public final void initWindow() {
        Window window;
        Resources resources;
        Configuration configuration;
        Window window2;
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = null;
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            attributes = window2.getAttributes();
        }
        if (attributes != null) {
            attributes.width = -1;
        }
        View view = getView();
        boolean z = false;
        if (view != null && (resources = view.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 1) {
            z = true;
        }
        if (z) {
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = -2;
                attributes.gravity = 80;
            }
        } else if (attributes != null) {
            attributes.width = -2;
            attributes.height = -2;
            attributes.gravity = 80;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setAttributes(attributes);
        }
    }

    public final void setRecyclerList(ArrayList<View> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.recyclerList = arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.05jP] */
    public RankRightTipDialog(BdpAppContext bdpContext) {
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        this.bdpContext = bdpContext;
        this.recyclerList = new ArrayList<>();
        this.mOnScreenOrientationChangedListener = new OnScreenOrientationChangedListener() { // from class: X.05jP
            @Override // com.bytedance.minigame.merge.cpapi.impl.handler.device.OnScreenOrientationChangedListener
            public final void onScreenOrientationChanged(int i) {
                this.LIZ.initWindow();
                View view = this.LIZ.dialogContent;
                if (view != null) {
                    view.requestLayout();
                }
            }
        };
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        ((ScreenOrientationService) this.bdpContext.getService(ScreenOrientationService.class)).unregisterOnScreenOrientationChangedListener(this.mOnScreenOrientationChangedListener);
    }

    public final void showDialog(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        show(activity.getSupportFragmentManager(), (String) null);
        ((ScreenOrientationService) this.bdpContext.getService(ScreenOrientationService.class)).registerOnScreenOrientationChangedListener(this.mOnScreenOrientationChangedListener);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initWindow();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setType(2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvf), new ACListenerS40S0100000_2(this, 1200));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvg), new ACListenerS40S0100000_2(this, 1201));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2499, viewGroup, false);
        this.dialogContent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
