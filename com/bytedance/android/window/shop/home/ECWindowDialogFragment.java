package com.bytedance.android.window.shop.home;

import X.C608470Nn0;
import X.C609560Nol;
import X.C609960NpP;
import X.C609980NpR;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.window.shop.home.module.ECWindowRootModule;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.io.Serializable;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ECWindowDialogFragment extends ECBaseDialogFragment<ECWindowViewModel> {
    public static final C609980NpR Companion = new C609980NpR();
    public final boolean isBaseOnWidth;
    public Activity mActivity;
    public final float sizeInDp;

    @Override // com.bytedance.android.window.shop.home.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/window/shop/home/ECWindowDialogFragment";
    }

    @Override // com.bytedance.android.window.shop.home.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECWindowDialogFragment";
    }

    public float getSizeInDp() {
        return this.sizeInDp;
    }

    public boolean isBaseOnWidth() {
        return this.isBaseOnWidth;
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(ECWindowDialogFragment.class, "a1.b7635", true);
    }

    public ECWindowDialogFragment() {
        super(Reflection.getOrCreateKotlinClass(ECWindowViewModel.class));
        this.isBaseOnWidth = true;
        this.sizeInDp = 390.0f;
    }

    @Override // com.bytedance.android.window.shop.home.ECBaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C609960NpP.LIZJ(getViewModel().i.getLifecycleMonitorId());
    }

    @Override // com.bytedance.android.window.shop.home.ECBaseDialogFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (!getViewModel().i.isSplitStyle()) {
            super.dismissAllowingStateLoss();
            return;
        }
        IECPadSplitService padSplitService = ECBaseHostService.INSTANCE.getPadSplitService();
        if (padSplitService != null) {
            padSplitService.LIZIZ(getActivity(), new ALambdaS845S0100000_14(this, 630));
        }
    }

    @Override // com.bytedance.android.window.shop.home.ECBaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String queryParameter;
        Serializable serializable;
        ECWindowParam eCWindowParam;
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        Uri schema = getSchema();
        String strLIZLLL = null;
        if (schema != null) {
            queryParameter = schema.getQueryParameter("source_btm_token");
        } else {
            queryParameter = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b7635", queryParameter);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("shop_param");
        } else {
            serializable = null;
        }
        if ((serializable instanceof ECWindowParam) && (eCWindowParam = (ECWindowParam) serializable) != null) {
            C609560Nol c609560NolLIZ = C609960NpP.LIZ(eCWindowParam.getLifecycleMonitorId());
            if (c609560NolLIZ != null) {
                c609560NolLIZ.LJIIIZ(getContext(), eCWindowParam);
            }
            ECWindowViewModel viewModel = getViewModel();
            Uri schema2 = getSchema();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                strLIZLLL = C608470Nn0.LIZLLL(activity);
            }
            viewModel.hl1(eCWindowParam, schema2, strLIZLLL);
            getViewModel().appendEventParams(TuplesKt.to("icon_page", "101"));
            getViewModel().i.setBtmPageId(BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) this)));
            getViewModel().ll1();
        }
    }

    @Override // com.bytedance.android.window.shop.home.ECBaseDialogFragment
    public QUIModule createRootModule(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0c54, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ECWindowRootModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS845S0100000_14(this, 629), getViewModel().il1(), getViewModel().jl1());
    }
}
