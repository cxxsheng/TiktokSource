package com.ss.android.ugc.aweme.im.ecom.ui.list;

import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1728110uxi;
import Y.ACListenerS45S0100000_8;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.ecom.ui.title.EcomTitleBarRightApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus.LoadingStatusApi;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class EcomSessionListUI extends ServiceTabListUI implements EcomSessionListUiApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty ecomTitleBarRightApi$delegate;
    public final ReadOnlyProperty loadingStatusApi$delegate;
    public boolean mShowEmptyFlag;
    public DuxVacantView mVacantView;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bef;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, X.InterfaceC2276871DxS
    public String scopeName() {
        return "114";
    }

    public final boolean getMShowEmptyFlag() {
        return this.mShowEmptyFlag;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public /* bridge */ /* synthetic */ BaseSessionListLogic provideLogic() {
        return provideLogic();
    }

    public final EcomTitleBarRightApi getEcomTitleBarRightApi() {
        return (EcomTitleBarRightApi) this.ecomTitleBarRightApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final LoadingStatusApi getLoadingStatusApi() {
        return (LoadingStatusApi) this.loadingStatusApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public SessionListLogic provideLogic() {
        return new EcomSessionListLogic(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public /* bridge */ /* synthetic */ BasicRipsLogic provideLogic() {
        return provideLogic();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EcomSessionListUI.class, "loadingStatusApi", "getLoadingStatusApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessioncontent/loadingstatus/LoadingStatusApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EcomSessionListUI.class, "ecomTitleBarRightApi", "getEcomTitleBarRightApi()Lcom/ss/android/ugc/aweme/im/ecom/ui/title/EcomTitleBarRightApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void setMShowEmptyFlag(boolean z) {
        this.mShowEmptyFlag = z;
    }

    @Override // com.ss.android.ugc.aweme.im.ecom.ui.list.EcomSessionListUiApi
    public void setShowEmptyFlag(boolean z) {
        this.mShowEmptyFlag = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcomSessionListUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.loadingStatusApi$delegate = getInjectionAware().LJIIIZ(this, LoadingStatusApi.class, null);
        this.ecomTitleBarRightApi$delegate = getInjectionAware().LJIIIZ(this, EcomTitleBarRightApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        getLoadingStatusApi().showLoading(0L);
        DuxVacantView duxVacantView = (DuxVacantView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._01__res_0x7f0aafeb);
        this.mVacantView = duxVacantView;
        if (duxVacantView != null) {
            duxVacantView.setTitle("暂无客服消息");
            duxVacantView.getTitleView().setTextSize(1, 17.0f);
            duxVacantView.getStatusImageView().setImageResource(R.drawable.__res_0x7f08348c);
            duxVacantView.getStatusImageView().setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            duxVacantView.getBtnView().setText("我的客服");
            DuxButton btnView = duxVacantView.getBtnView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnView, new ACListenerS45S0100000_8(btnView, 24));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI
    public void setEmptyViewStatus(String from, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.mShowEmptyFlag) {
            DuxVacantView duxVacantView = this.mVacantView;
            if (duxVacantView != null && duxVacantView.getVisibility() == 8) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "homepage_navigation");
                C1866710yZG.LJFF("my_service_show", c1849320y7D.builder());
            }
            DuxVacantView duxVacantView2 = this.mVacantView;
            if (duxVacantView2 != null) {
                duxVacantView2.setVisibility(0);
                return;
            }
            return;
        }
        DuxVacantView duxVacantView3 = this.mVacantView;
        if (duxVacantView3 == null) {
            return;
        }
        duxVacantView3.setVisibility(8);
    }
}
