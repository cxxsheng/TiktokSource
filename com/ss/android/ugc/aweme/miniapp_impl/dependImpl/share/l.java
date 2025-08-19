package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share;

import X.InterfaceC1512505pI;
import Y.ACListenerS65S0100000_28;
import Y.ACallableS12S1000000_28;
import Y.AContinuationS676S0100000_28;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes22.dex */
public class l extends AmeBaseFragment implements InterfaceC1512505pI {
    public static final /* synthetic */ int k = 0;
    public RecyclerView c;
    public a d;
    public DmtStatusView e;
    public SharePackage f;
    public ImageView g;
    public FragmentActivity h;
    public final Map<String, Boolean> j = MiniAppManager.inst().getShareMaps();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniapp_impl/dependImpl/share/ShareMicroGameFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShareMicroGameFragment";
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        this.d.showLoadMoreLoading();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Map<String, Boolean> map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f = (SharePackage) getArguments().getParcelable("share_package");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.d = new a(this.f);
        FragmentActivity activity = getActivity();
        this.h = activity;
        this.d.o = this;
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(activity);
        wrapLinearLayoutManager.setOrientation(1);
        this.c.setLayoutManager(wrapLinearLayoutManager);
        this.c.setAdapter(this.d);
        SharePackage sharePackage = this.f;
        String string = "";
        if (sharePackage != null) {
            string = sharePackage.getExtras().getString(Constants.APP_ID, "");
        }
        Task.callInBackground(new ACallableS12S1000000_28(string, 0)).continueWith(new AContinuationS676S0100000_28(this, 9), Task.UI_THREAD_EXECUTOR);
        DmtStatusView dmtStatusView = this.e;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.h);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this.h);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builderCreateDefaultBuilder.setErrorViewStatus(builder.build());
        String string2 = getString(R.string.__res_0x7f11b49a);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(this.h);
        builder2.title(R.string.__res_0x7f1150e1);
        builder2.LIZJ(string2);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder2.build());
        builderCreateDefaultBuilder.setColorMode(0);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS65S0100000_28(this, 57));
        if (NetworkUtils.isNetworkAvailable(this.h)) {
            this.e.showLoading();
        } else {
            this.e.showError();
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_mp_share_page", new HashMap(), "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.ShareMicroGameFragment", "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.ShareMicroGameFragment", "init", "()V", "0");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d12bd, viewGroup, false);
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vp6);
        this.e = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cjk);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
