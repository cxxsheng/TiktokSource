package com.bytedance.android.ug.expore.cleartips;

import X.C1116990f42;
import X.C15LG;
import X.C1831250xe4;
import X.C1831260xe5;
import X.C1892540zEv;
import X.C975180bNJ;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS615S0100000_4;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.example.ug.explore.api.IDiskCacheService;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class BottomUninstallPreventDialog extends BottomSheetDialogFragment {
    public static final C15LG Companion = new Object() { // from class: X.15LG
    };
    public Function0<Unit> dialogShowCallback;

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f120693;
    }

    public final Function0<Unit> getDialogShowCallback() {
        return this.dialogShowCallback;
    }

    public final void doAfterClickPositiveButton() {
        String str;
        IDiskCacheService iDiskCacheServiceLJII = DiskCacheService.LJII();
        Context context = getContext();
        if (iDiskCacheServiceLJII.LJFF()) {
            str = "//setting/diskdeepclean";
        } else {
            str = "//setting/diskManager";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
        smartRouteBuildRoute.withParam("enter_from_popup", "popup");
        smartRouteBuildRoute.withParam("enter_from", "popup");
        smartRouteBuildRoute.open();
    }

    public final void setDialogShowCallback(Function0<Unit> function0) {
        this.dialogShowCallback = function0;
    }

    private final void alphaPress(View view) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS615S0100000_4(view, 3));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SmartImageView imageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3ta_res_0x7f0ac169);
        C975180bNJ c975180bNJ = new C975180bNJ();
        Intrinsics.checkNotNull(imageView);
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        float fDip2Px = UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 12.0f);
        int i = c975180bNJ.LJ;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c975180bNJ.LIZLLL);
                    CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                    builderNewBuilder.LJFF = new C1892540zEv(fDip2Px, fDip2Px, 0.0f, 0.0f);
                    lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                    lightenImageRequestBuilderLoad.LIZJ();
                    lightenImageRequestBuilderLoad.into(imageView);
                    lightenImageRequestBuilderLoad.display();
                }
            } else {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(c975180bNJ.LIZJ);
                CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
                builderNewBuilder2.LJFF = new C1892540zEv(fDip2Px, fDip2Px, 0.0f, 0.0f);
                lightenImageRequestBuilderLIZJ.circle(builderNewBuilder2.build());
                lightenImageRequestBuilderLIZJ.LIZJ();
                lightenImageRequestBuilderLIZJ.into(imageView);
                lightenImageRequestBuilderLIZJ.display();
            }
        } else {
            String str = c975180bNJ.LIZIZ;
            C1116990f42 c1116990f42 = C1116990f42.LJFF;
            if (c1116990f42.LIZ(str) && c1116990f42.LIZJ(str) != null) {
                imageView.setImageDrawable(c1116990f42.LIZJ(str));
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3tc_res_0x7f0ac16b);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3s__res_0x7f0ac168);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3tb_res_0x7f0ac16a);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3s__res_0x7f0ac167);
        Map<String, String> map = C1831250xe4.LIZ;
        C1831260xe5 c1831260xe5 = new C1831260xe5(R.string.__res_0x7f11b4fd, "bottom_dialog_title");
        Intrinsics.checkNotNull(textView);
        C1831250xe4.LIZ(c1831260xe5, textView);
        C1831260xe5 c1831260xe52 = new C1831260xe5(R.string.__res_0x7f11b4fb, "bottom_dialog_text");
        Intrinsics.checkNotNull(textView2);
        C1831250xe4.LIZ(c1831260xe52, textView2);
        C1831260xe5 c1831260xe53 = new C1831260xe5(R.string.__res_0x7f11b4fc, "positive_btn_text");
        Intrinsics.checkNotNull(textView3);
        C1831250xe4.LIZ(c1831260xe53, textView3);
        C1831260xe5 c1831260xe54 = new C1831260xe5(R.string.__res_0x7f11b4fa, "negative_btn_text");
        Intrinsics.checkNotNull(textView4);
        C1831250xe4.LIZ(c1831260xe54, textView4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 934));
        Intrinsics.checkNotNull(textView3);
        alphaPress(textView3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 935));
        Intrinsics.checkNotNull(textView4);
        alphaPress(textView4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close), new ACListenerS40S0100000_2(this, 936));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Function0<Unit> function0 = this.dialogShowCallback;
        if (function0 != null) {
            function0.invoke();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d440f, new FrameLayout(AppContextManager.INSTANCE.getApplicationContext()), false);
    }
}
