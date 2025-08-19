package com.example.ug.explore.api.widget.guide.picture;

import X.C1116390f34;
import X.C1116710f3a;
import X.C1116740f3d;
import X.C1117040f47;
import X.C2256591DDy;
import X.C689430QuI;
import X.InterfaceC1116770f3g;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.RadiusLayout;
import com.example.ug.explore.api.widget.guide.AppWidgetResourceManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class InquiryGuideDialog extends BottomSheetDialogFragment implements InterfaceC2256481DDn {
    public static final C1116710f3a Companion = new C1116710f3a();
    public boolean autoDismissed;
    public C1116390f34 config;
    public View contentView;
    public InterfaceC1116770f3g listener;
    public C1117040f47 monitorModel;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        RadiusLayout radiusLayout;
        View view = this.contentView;
        if (view != null && (radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container)) != null) {
            radiusLayout.setRadius(0.0f);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.BGReverse, true, null, null, false, false, false, false, false, false, 4092);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int i;
        IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C1116390f34 c1116390f34 = this.config;
        if (c1116390f34 != null) {
            i = c1116390f34.LJIIIZ;
        } else {
            i = R.style.__res_0x7f120c9b;
        }
        return iPadCustomViewServiceLIZIZ.LJIIJ(this, contextRequireContext, i);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1116770f3g interfaceC1116770f3g;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.autoDismissed && (interfaceC1116770f3g = this.listener) != null) {
            interfaceC1116770f3g.LIZJ(null);
        }
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        String str2;
        String str3;
        C1116740f3d c1116740f3d;
        String str4;
        C1116740f3d c1116740f3d2;
        C1116740f3d c1116740f3d3;
        C1116740f3d c1116740f3d4;
        C1116740f3d c1116740f3d5;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.top_bg);
        C1116390f34 c1116390f34 = this.config;
        if (c1116390f34 != null && c1116390f34.LJIIIIZZ > 0 && (layoutParams = imageView.getLayoutParams()) != null) {
            layoutParams.height = C689430QuI.LIZ(c1116390f34.LJIIIIZZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
        C1116390f34 c1116390f342 = this.config;
        if (c1116390f342 != null && (c1116740f3d5 = c1116390f342.LJII) != null) {
            Intrinsics.checkNotNull(imageView);
            AppWidgetResourceManager.LIZJ(imageView, c1116740f3d5, this.monitorModel);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn);
        C1116390f34 c1116390f343 = this.config;
        if (c1116390f343 != null && (c1116740f3d4 = c1116390f343.LJII) != null) {
            str = c1116740f3d4.LJII;
        } else {
            str = null;
        }
        String str5 = "";
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        C1116390f34 c1116390f344 = this.config;
        if (c1116390f344 == null || (c1116740f3d3 = c1116390f344.LJII) == null || (str2 = c1116740f3d3.LJI) == null) {
            str2 = "";
        }
        textView2.setText(str2);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kep);
        C1116390f34 c1116390f345 = this.config;
        if (c1116390f345 == null || (c1116740f3d2 = c1116390f345.LJII) == null || (str3 = c1116740f3d2.LJ) == null) {
            str3 = "";
        }
        textView3.setText(str3);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hob);
        C1116390f34 c1116390f346 = this.config;
        if (c1116390f346 != null && (c1116740f3d = c1116390f346.LJII) != null && (str4 = c1116740f3d.LJFF) != null) {
            str5 = str4;
        }
        textView4.setText(str5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn), new ACListenerS40S0100000_2(this, 1191));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab), new ACListenerS43S0100000_6(this, 354));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b), new ACListenerS43S0100000_6(this, 355));
        InterfaceC1116770f3g interfaceC1116770f3g = this.listener;
        if (interfaceC1116770f3g != null) {
            interfaceC1116770f3g.LIZ(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d43ea, viewGroup, false);
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
