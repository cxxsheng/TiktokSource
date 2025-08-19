package com.ss.android.ugc.aweme.setting.ui;

import X.AbstractC336600D1j;
import X.C0DZA;
import X.C0G0D;
import X.InterfaceC1232404lD;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.setting.model.AuthInfoModel;
import com.ss.android.ugc.aweme.setting.viewmodel.AuthListViewModel;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes23.dex */
public final class AuthAppInfoFragment extends AbstractC336600D1j implements InterfaceC1232404lD {
    public static final /* synthetic */ int g = 0;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy e;
    public AuthInfoModel f;

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/AuthAppInfoFragment";
    }

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AuthAppInfoFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    public AuthAppInfoFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(AuthListViewModel.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 89));
    }

    @Override // X.InterfaceC1232404lD
    public final void onDelete() throws Throwable {
        AuthListViewModel authListViewModel = (AuthListViewModel) this.e.getValue();
        AuthInfoModel authInfoModel = this.f;
        if (authInfoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authInfo");
            authInfoModel = null;
        }
        String clientKey = authInfoModel.getClientKey();
        Intrinsics.checkNotNull(clientKey);
        authListViewModel.getClass();
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        C0DZA c0dza = authListViewModel.a;
        c0dza.getClass();
        Single singleFromObservable = Single.fromObservable(c0dza.b.request(clientKey));
        Intrinsics.checkNotNullExpressionValue(singleFromObservable, "fromObservable(...)");
        singleFromObservable.observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.05P6
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                DmtToast.makeNegativeToast(this.a.getContext(), R.string.__res_0x7f117f7c).show();
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                AuthListViewModel authListViewModel2 = (AuthListViewModel) this.a.e.getValue();
                AuthInfoModel authInfoModel2 = this.a.f;
                if (authInfoModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authInfo");
                    authInfoModel2 = null;
                }
                String clientKey2 = authInfoModel2.getClientKey();
                Intrinsics.checkNotNull(clientKey2);
                authListViewModel2.Yk1(clientKey2);
                DmtToast.makeNegativeToast(this.a.getContext(), R.string.__res_0x7f117f7d).show();
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("auth_info_key");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.setting.model.AuthInfoModel");
        this.f = (AuthInfoModel) serializable;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RemoteImageView remoteImageView = (RemoteImageView) _$_findCachedViewById(R.id.a_9_res_0x7f0a0c6d);
        AuthInfoModel authInfoModel = this.f;
        if (authInfoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authInfo");
            authInfoModel = null;
        }
        FrescoHelper.bindImage(remoteImageView, authInfoModel.getIcon());
        TextView textView = (TextView) _$_findCachedViewById(R.id.a___res_0x7f0a0c6e);
        AuthInfoModel authInfoModel2 = this.f;
        if (authInfoModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authInfo");
            authInfoModel2 = null;
        }
        textView.setText(authInfoModel2.getName());
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.a___res_0x7f0a0c6f);
        StringBuilder sb = StringBuilderCache.get();
        Context context = getContext();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f117b2e);
        } else {
            string = null;
        }
        sb.append(string);
        AuthInfoModel authInfoModel3 = this.f;
        if (authInfoModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authInfo");
            authInfoModel3 = null;
        }
        sb.append(authInfoModel3.getAuthorizedTime());
        textView2.setText(StringBuilderCache.release(sb));
        AuthInfoModel authInfoModel4 = this.f;
        if (authInfoModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authInfo");
            authInfoModel4 = null;
        }
        for (String str : C0G0D.LIZ(authInfoModel4.getScopeNames())) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d330d, (ViewGroup) null);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1p9_res_0x7f0ab44e)).setText(str);
            ((ViewGroup) _$_findCachedViewById(R.id.ww__res_0x7f0a95c5)).addView(viewInflate);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cp7), new ACListenerS40S0100000_2(this, 3770));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((ButtonTitleBar) _$_findCachedViewById(R.id.a___res_0x7f0a0c70)).getStartBtn(), new ACListenerS40S0100000_2(this, 3771));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32b8, viewGroup, false);
    }
}
