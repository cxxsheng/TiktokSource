package com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel;

import X.AbstractC1842950xww;
import X.C1843040xx5;
import X.C1843240xxP;
import X.C1843290xxU;
import Y.ACListenerS45S0100000_8;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.view.SearchShareHeadView;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VipSearchShareFragment extends SearchShareFragment {
    public static final C1843240xxP Companion = new Object() { // from class: X.0xxP
    };
    public String conversationId = "";
    public final Lazy mAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 743));
    public boolean mIsFinishActivity;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/searchshare/viewmodel/VipSearchShareFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VipSearchShareFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public boolean hasGroupEntry() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void showEmptyView() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public boolean getMIsFinishActivity() {
        return this.mIsFinishActivity;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public AbstractC1842950xww<IMContact> getMAdapter() {
        return (AbstractC1842950xww) this.mAdapter$delegate.getValue();
    }

    private final LinearLayout getSearchHeadContainer() {
        ViewGroup bottomSheetContentView = getBottomSheetContentView();
        if (bottomSheetContentView != null) {
            return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetContentView, R.id.w97);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public View createHeaderView() {
        View viewCreateHeaderView = super.createHeaderView();
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCreateHeaderView, R.id.j_h)).setText("使用群口令邀请入群");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCreateHeaderView, R.id.j_e);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCreateHeaderView, R.id.j_f);
        Context context = getContext();
        if (context != null) {
            imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.im_ic_search_shareg_group_vip));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS45S0100000_8(this, 69));
        return viewCreateHeaderView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void initViews() {
        super.initViews();
        LinearLayout searchHeadContainer = getSearchHeadContainer();
        if (searchHeadContainer != null) {
            searchHeadContainer.setVisibility(8);
        }
        IMViewExtKt.setTopMargin(getMemberListView(), (int) UIUtils.dip2Px(getContext(), 18.0f));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, X.InterfaceC1512505pI
    public void loadMore() {
        SearchShareListViewModel mMemberListViewModel = getMMemberListViewModel();
        Intrinsics.checkNotNull(mMemberListViewModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.VipSearchViewModel");
        if (((C1843290xxU) mMemberListViewModel).P) {
            C1843040xx5.LIZIZ();
            getMMemberListViewModel().refresh();
            getMAdapter().showLoadMoreLoading();
            return;
        }
        getMAdapter().LLLLLLLLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void setMIsFinishActivity(boolean z) {
        this.mIsFinishActivity = z;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("conversation_id", "")) != null) {
            str = string;
        }
        this.conversationId = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void showHeadViewIf(int i) {
        SearchShareHeadView searchHeadListView = getSearchHeadListView();
        if (searchHeadListView != null) {
            searchHeadListView.setSoftInputMode(48);
        }
        SearchShareHeadView searchHeadListView2 = getSearchHeadListView();
        if (searchHeadListView2 != null) {
            searchHeadListView2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public C1843290xxU createViewModel(LifecycleOwner lifecycleOwner) throws IllegalAccessException {
        int i;
        ViewModel viewModel;
        String str;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        SearchShareFragment.Companion.getClass();
        int i2 = SearchShareFragment.DP_56;
        if (i2 > 0) {
            i = SearchShareFragment.SEARCH_HEIGHT / i2;
            if (i < 15) {
                i = 15;
            }
        } else {
            i = UserPublishActiveness.INVALID_VALUE;
        }
        AFLambdaS394S0000000_36 aFLambdaS394S0000000_36 = AFLambdaS394S0000000_36.get$arr$(138);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, getFactory()).get(C1843290xxU.class.getName(), (Class<ViewModel>) C1843290xxU.class);
            aFLambdaS394S0000000_36.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of((FragmentActivity) lifecycleOwner, getFactory()).get(C1843290xxU.class.getName(), (Class<ViewModel>) C1843290xxU.class);
            aFLambdaS394S0000000_36.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        C1843290xxU c1843290xxU = (C1843290xxU) viewModel;
        String str2 = this.conversationId;
        c1843290xxU.getClass();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c1843290xxU.F = str2;
        c1843290xxU.n = getMCurrentType();
        c1843290xxU.wl1(getMInitSharePackage());
        c1843290xxU.y = getMInitShareContent();
        c1843290xxU.z = i;
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        if (mEnterRelationParams == null || (str = mEnterRelationParams.F) == null) {
            str = "";
        }
        c1843290xxU.C = str;
        return c1843290xxU;
    }
}
