package com.ss.android.ugc.aweme.im.creama;

import X.AbstractC397190Fb0;
import X.C1740710vI2;
import X.C1849320y7D;
import X.C1866710yZG;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class FriendRadioSelectFragment extends BaseSelectFragment<FriendRadioSelectViewModel> {
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10574t = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 173));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "photo_for_photo";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/creama/FriendRadioSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FriendRadioSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int getLayoutResId() {
        initParams();
        return R.layout.__res_0x7f0d183e;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final BaseSelectListAdapter<IMContact> getMAdapter() {
        return (BaseSelectListAdapter) this.f10574t.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114644);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strHW = hW(MiPushMessage.KEY_TITLE);
        if (strHW != null && strHW.length() != 0) {
            return strHW;
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        super.initViews();
        View view = this.f;
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        SearchHeadListView searchHeadListViewWV;
        super.onResume();
        if (UV().sl1() && (searchHeadListViewWV = WV()) != null) {
            searchHeadListViewWV.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        boolean z = false;
        Bundle bundle = enterRelationParams.H0;
        if (bundle != null && bundle.getBoolean("pineapple")) {
            z = true;
        }
        this.s = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String hW(final String str) {
        Bundle bundle;
        final String string;
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams == null || (bundle = enterRelationParams.H0) == null || (string = bundle.getString("origin_scheme")) == null || string.length() == 0) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IMExtKt.LJIJJLI(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.creama.FriendRadioSelectFragment$parseFlowerParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                objectRef.element = Uri.parse(string).getQueryParameter(str);
                return Unit.INSTANCE;
            }
        }, (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e2 = exc;
                Intrinsics.checkNotNullParameter(e2, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return Unit.INSTANCE;
            }
        });
        return (String) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 193);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(FriendRadioSelectViewModel.class.getName(), (Class<ViewModel>) FriendRadioSelectViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(FriendRadioSelectViewModel.class.getName(), (Class<ViewModel>) FriendRadioSelectViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FriendRadioSelectViewModel friendRadioSelectViewModel;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FriendRadioSelectViewModel friendRadioSelectViewModelUV = UV();
        if ((friendRadioSelectViewModelUV instanceof FriendRadioSelectViewModel) && (friendRadioSelectViewModel = friendRadioSelectViewModelUV) != null) {
            friendRadioSelectViewModel.yl1();
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", hW("enter_from"));
        if (this.s) {
            c1849320y7D.LJJIFFI("params_for_activity", "ug_activity");
        }
        C1866710yZG.LJFF("sf_friends_exchange_photo", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 1101 && i2 == 1001) {
            finish();
        }
        SceneContextTracker.pop(zPush);
    }
}
