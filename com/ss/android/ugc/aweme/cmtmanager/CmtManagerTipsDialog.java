package com.ss.android.ugc.aweme.cmtmanager;

import X.C1317804yz;
import X.C1317904z0;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CmtManagerTipsDialog extends BottomSheetDialogFragment {
    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f120654);
    }

    private final void initView(View view) throws Resources.NotFoundException {
        String string;
        Resources resources;
        Resources resources2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dialog_root);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        c1317904z0LIZ.LIZ(R.color.ConstTextInverse);
        c1317904z0LIZ.LIZIZ(UnitUtils.dp2px(12.0d), UnitUtils.dp2px(12.0d), 0.0f, 0.0f);
        c1317904z0LIZ.LIZJ();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.desc);
        Context context = getContext();
        String string2 = null;
        if (context != null && (resources2 = context.getResources()) != null) {
            string = resources2.getString(R.string.__res_0x7f110a17);
        } else {
            string = null;
        }
        textView.setText(string);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nxt);
        Context context2 = textView2.getContext();
        if (context2 != null && (resources = context2.getResources()) != null) {
            string2 = resources.getString(R.string.__res_0x7f110a18);
        }
        textView2.setText(string2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 1593));
        Intrinsics.checkNotNull(textView2);
        C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(textView2);
        c1317904z0LIZ2.LIZ(R.color.__res_0x7f060156);
        c1317904z0LIZ2.LIZJ.setCornerRadius(UnitUtils.dp2px(4.0d));
        c1317904z0LIZ2.LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xkf), new ACListenerS40S0100000_2(this, 1594));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    public final void showFragment(FragmentManager fragmentManager, String str) {
        if (fragmentManager != null) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                if (fragmentTransactionBeginTransaction != null) {
                    fragmentTransactionBeginTransaction.remove(this);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
                super.show(fragmentManager, str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cmt.cmt1", "sfr", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d04a0, viewGroup, false);
    }
}
