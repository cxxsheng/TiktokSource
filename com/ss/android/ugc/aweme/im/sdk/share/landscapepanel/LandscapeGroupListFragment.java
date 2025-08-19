package com.ss.android.ugc.aweme.im.sdk.share.landscapepanel;

import X.AbstractC397190Fb0;
import X.C0M19;
import X.C1841940xvJ;
import X.C1842550xwI;
import X.InterfaceC1512505pI;
import X.InterfaceC1842560xwJ;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class LandscapeGroupListFragment extends BaseSelectFragment<GroupListViewModel> implements InterfaceC1512505pI {
    public static final C1842550xwI A = new Object() { // from class: X.0xwI
    };

    /* renamed from: t, reason: collision with root package name */
    public SharePackage f10858t;
    public BaseContent u;
    public LinkedHashSet<IMContact> v;
    public InterfaceC1842560xwJ x;
    public Map<Integer, View> s = new LinkedHashMap();
    public int w = 10;
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 747));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 303));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_list";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean JV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean KV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean MV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.im_title_bar_landscape_share_left_back_icon;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/share/landscapepanel/LandscapeGroupListFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LandscapeGroupListFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void cW() {
        hW(false);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        gW();
        hW(true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final BaseSelectListAdapter<IMContact> getMAdapter() {
        return (BaseSelectListAdapter) this.z.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string = getString(R.string.__res_0x7f11450f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        UV().loadMore();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int getLayoutResId() {
        if (((Boolean) this.y.getValue()).booleanValue()) {
            return R.layout.__res_0x7f0d182a;
        }
        return R.layout.__res_0x7f0d1829;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        super.initViews();
        _$_findCachedViewById(R.id.w98).setVisibility(8);
        getMAdapter().o = this;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void showEmptyView() {
        super.showEmptyView();
        getMAdapter().resetLoadMoreState();
        getMAdapter().clearData();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(dmtDefaultView.getContext());
        builder.title(R.string.__res_0x7f1140ff);
        builder.desc(R.string.__res_0x7f1140dc);
        dmtDefaultView.setStatus(builder.build());
        dmtDefaultView.LIZJ(Boolean.TRUE);
        return dmtDefaultView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        BaseContent baseContentLIZ;
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            enterRelationParams.getClass();
            EnterRelationParams enterRelationParams2 = this.k;
            Intrinsics.checkNotNull(enterRelationParams2);
            this.v = enterRelationParams2.x;
            EnterRelationParams enterRelationParams3 = this.k;
            Intrinsics.checkNotNull(enterRelationParams3);
            this.w = enterRelationParams3.f10892O;
            EnterRelationParams enterRelationParams4 = this.k;
            Intrinsics.checkNotNull(enterRelationParams4);
            SharePackage sharePackage = enterRelationParams4.b;
            this.f10858t = sharePackage;
            if (sharePackage != null) {
                baseContentLIZ = C1841940xvJ.LIZ(sharePackage);
            } else {
                baseContentLIZ = null;
            }
            this.u = baseContentLIZ;
            EnterRelationParams enterRelationParams5 = this.k;
            Intrinsics.checkNotNull(enterRelationParams5);
            BaseContent.wrapForward(baseContentLIZ, enterRelationParams5.H);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        View view = getView();
        Intrinsics.checkNotNull(view);
        view.setFocusableInTouchMode(true);
        View view2 = getView();
        Intrinsics.checkNotNull(view2);
        view2.requestFocus();
        View view3 = getView();
        Intrinsics.checkNotNull(view3);
        view3.setOnKeyListener(new View.OnKeyListener() { // from class: X.0xwO
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view4, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 1 || i != 4) {
                    return false;
                }
                this.a.hW(false);
                return true;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        UV().vl1(3);
        LinkedHashSet<IMContact> linkedHashSet = this.v;
        if (linkedHashSet != null) {
            UV().Ol1(CollectionsKt___CollectionsKt.toList(linkedHashSet), true);
        }
        UV().cl1(this, C0M19.LIZ(new ALambdaS867S0100000_36(this, 745), new ALambdaS920S0100000_36(this, 419), new ALambdaS945S0100000_8(this, 55)), C0M19.LIZ(new ALambdaS867S0100000_36(this, 746), new ALambdaS920S0100000_36(this, 420), new ALambdaS945S0100000_8(this, 56)), null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        ViewGroup rightView;
        ViewGroup.LayoutParams layoutParams;
        super.updateTitleBar();
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            View titleLayout = titleBar.getTitleLayout();
            if (titleLayout != null) {
                layoutParams = titleLayout.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = -2;
                }
            } else {
                layoutParams = null;
            }
            View titleLayout2 = titleBar.getTitleLayout();
            if (titleLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleLayout2, layoutParams);
            }
        }
        int i = this.p;
        if ((i == 2 || i == 49) && (rightView = ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightView()) != null) {
            rightView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        super.onMemberLoaded(list);
        _$_findCachedViewById(R.id.w98).setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 418);
        ViewModel viewModel = ViewModelProviders.of(this, this.f10833m).get(GroupListViewModel.class.getName(), (Class<ViewModel>) GroupListViewModel.class);
        aLambdaS920S0100000_36.invoke(viewModel);
        return (AbstractC397190Fb0) viewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View _$_findCachedViewById(int i) {
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.s.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.s.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void hW(boolean z) {
        if (this.x == null) {
            return;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_selected_contact", new LinkedHashSet(UV().pl1()));
        bundle.putBoolean("key_sure_result", z);
        intent.putExtras(bundle);
        InterfaceC1842560xwJ interfaceC1842560xwJ = this.x;
        if (interfaceC1842560xwJ != null) {
            interfaceC1842560xwJ.backFromTopFragment(intent);
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.popBackStack();
        }
    }
}
