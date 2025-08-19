package com.bytedance.ies.ugc.aweme.classroom.material.preview;

import X.C0X05;
import X.C0X0N;
import X.C539130KyS;
import X.C842540Wuf;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.router.AbsContainerFragment;
import com.bytedance.classroom.classroom_base.router.model.PdfPreviewRouterParam;
import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostALog;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PdfPreviewContainerFragment extends AbsContainerFragment<PdfPreviewRouterParam> {
    public DuxNormalTitleBar c;

    @Override // com.bytedance.classroom.classroom_base.router.AbsContainerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/material/preview/PdfPreviewContainerFragment";
    }

    @Override // com.bytedance.classroom.classroom_base.router.AbsContainerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PdfPreviewContainerFragment";
    }

    public final String vV() {
        PdfPreviewRouterParam pdfPreviewRouterParamUV = uV();
        if (pdfPreviewRouterParamUV != null) {
            return pdfPreviewRouterParamUV.getPdfFilePath();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ImmersionBar.with(activity).destroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String name;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity);
            immersionBarWith.transparentBar();
            immersionBarWith.init();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxNormalTitleBar duxNormalTitleBar = (DuxNormalTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = duxNormalTitleBar;
        DuxNormalTitleBar duxNormalTitleBar2 = null;
        if (duxNormalTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxNormalTitleBar = null;
        }
        PdfPreviewRouterParam pdfPreviewRouterParamUV = uV();
        if (pdfPreviewRouterParamUV == null || (name = pdfPreviewRouterParamUV.getPdfName()) == null || name.length() == 0) {
            String strVV = vV();
            if (strVV == null) {
                strVV = "";
            }
            name = new File(strVV).getName();
        }
        duxNormalTitleBar.setTitle(name);
        DuxNormalTitleBar duxNormalTitleBar3 = this.c;
        if (duxNormalTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
        } else {
            duxNormalTitleBar2 = duxNormalTitleBar3;
        }
        duxNormalTitleBar2.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: com.bytedance.ies.ugc.aweme.classroom.material.preview.PdfPreviewContainerFragment$initListener$1
            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onBackClick(View view2) {
                FragmentActivity activity2 = this.a.getActivity();
                if (activity2 != null && !activity2.isFinishing() && !activity2.isDestroyed()) {
                    activity2.finish();
                }
            }

            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onEndBtnClick(View view2) {
                String remoteUrl;
                FragmentActivity fragmentActivityLIZIZ = C842540Wuf.LIZIZ(this.a);
                if (fragmentActivityLIZIZ == null) {
                    IBaseHostALog iBaseHostALog = (IBaseHostALog) C0X0N.LIZIZ(IHostALog.class);
                    if (iBaseHostALog != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MaterialShareUtil.showShareDialog -> Top activity is null or not a instance of FragmentActivity: ");
                        sb.append(fragmentActivityLIZIZ);
                        iBaseHostALog.e("MaterialShareUtil", StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                PdfPreviewRouterParam pdfPreviewRouterParamUV2 = this.a.uV();
                if (pdfPreviewRouterParamUV2 != null) {
                    remoteUrl = pdfPreviewRouterParamUV2.getRemoteUrl();
                } else {
                    remoteUrl = null;
                }
                C539130KyS.LIZJ(fragmentActivityLIZIZ, remoteUrl, this.a.vV(), new ALambdaS904S0100000_20(this.a, 75), new ALambdaS904S0100000_20(this.a, 76));
            }
        });
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        String strVV2 = vV();
        C0X05 c0x05 = new C0X05();
        Bundle bundle2 = new Bundle();
        bundle2.putString("pdf_file_path", strVV2);
        c0x05.setArguments(bundle2);
        fragmentTransactionBeginTransaction.replace(R.id.hkp, c0x05);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d067a, viewGroup, false);
    }
}
