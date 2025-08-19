package com.ss.android.ugc.aweme.im.ecom.ui;

import X.AbstractC1866010yY8;
import X.C1728470uyI;
import X.C1737790vDK;
import X.C1866270yYY;
import X.C1E64;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.ImRipsInflaterProvider2;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class EcomMessageListFragment extends AbstractC1866010yY8 implements C1E64, InterfaceC1721500un3, FragmentCompactApi {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(447));
    public View f;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "FRAGMENT_ECOM_MESSAGE_LIST";
    }

    @Override // X.C1E64
    public final boolean enableContextProvider() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final LiveData<C1866270yYY> getActivityResultEvent() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final LiveData<Boolean> getHiddenChangedLiveData() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final String getRealTag() {
        return "FRAGMENT_ECOM_MESSAGE_LIST";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/ecom/ui/EcomMessageListFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EcomMessageListFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final /* bridge */ /* synthetic */ LiveData getVisibleChangedLiveData() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final boolean hiddenByChatRoomFragment() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final boolean isInPadMode() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final void registerPadOrientationChange(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final void unregisterPadOrientationChange(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1721500un3
    public final RipsScene getScene() {
        return RipsScene.EcomList;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    static {
        C1737790vDK.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final View getRootView() {
        return requireView();
    }

    @Override // X.InterfaceC1721500un3
    public final InterfaceC1728110uxi getRipsContext() {
        return (InterfaceC1728110uxi) this.e.getValue();
    }

    @Override // X.C1E64
    public final FragmentActivity provideActivity() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // X.C1E64
    public final Application provideApplication() {
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return application;
    }

    @Override // X.C1E64
    public final Context provideApplicationContext() {
        Context applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @Override // X.C1E64
    public final Context provideContext() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    public EcomMessageListFragment() {
        BtmSDK.INSTANCE.registerPageClass(EcomMessageListFragment.class, "a1128.b70867.c0.d0", true);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        View view;
        super.onStart();
        final Context context = getContext();
        if (context != null && (view = this.f) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0ySN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BusinessSessionProxyManager.INSTANCE.showPrivacyDialog(context, null);
                }
            }, 200L);
        }
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getRipsContext().clean();
        InterfaceC1728110uxi ripsContext = getRipsContext();
        InterfaceC1728110uxi ripsContext2 = getRipsContext();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ripsContext.LIZJ(new ImRipsInflaterProvider2(contextRequireContext, ripsContext2));
        RipsDslKt.attach(this, null, new ALambdaS865S0100000_34(this, 725));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1bf0, viewGroup, false);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1721500un3
    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T t2, int i, Class<T> cls, Class<L> cls2, Class<S> cls3) {
        C1728470uyI.LIZ(this, t2, i, cls, cls2, cls3);
    }
}
