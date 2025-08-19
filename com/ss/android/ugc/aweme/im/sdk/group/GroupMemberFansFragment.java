package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC1023460cdB;
import X.AbstractC397190Fb0;
import X.C0M19;
import X.C1740710vI2;
import X.C1842730xwa;
import X.C398470Fd4;
import X.InterfaceC1512505pI;
import Y.ACListenerS558S0100000_36;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberFansFragment;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupMemberFansFragment extends BaseSelectFragment<GroupMemberFansViewModel> implements InterfaceC1512505pI {
    public Map<Integer, View> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public String f10703t;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_member_fans_group";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean MV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.__res_0x7f0873d2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupMemberFansFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupMemberFansFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void cW() {
        FragmentActivity activity;
        if (!handleBackPressed() && (activity = getActivity()) != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            this.f10703t = enterRelationParams.A;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        getMAdapter().o = this;
        super.initViews();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        final List<IMContact> value = UV().f1555m.getValue();
        if (value != null) {
            C398470Fd4.LIZIZ(getContext(), this.f10703t, new Runnable() { // from class: X.0FEx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    new C1854550yFe();
                    String str = this.a.f10703t;
                    int size = value.size();
                    HashMap map = new HashMap();
                    map.put("conversation_id", str);
                    map.put("fans_cnt", String.valueOf(size));
                    C1866710yZG.LJFF("invite_fans_to_group", map);
                    GroupMemberFansFragment groupMemberFansFragment = this.a;
                    List<IMContact> list = value;
                    groupMemberFansFragment.getClass();
                    if (list != null && !list.isEmpty() && 0 == 0) {
                        ArrayList arrayList = new ArrayList();
                        for (IMContact iMContact : list) {
                            if (iMContact instanceof IMUser) {
                                String uid = ((IMUser) iMContact).getUid();
                                if (uid == null) {
                                    uid = "";
                                }
                                arrayList.add(uid);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
                            String str2 = groupMemberFansFragment.f10703t;
                            Intrinsics.checkNotNull(str2);
                            interfaceC1836980xnJJoin.LJIIIZ(str2, arrayList, false, 0, null, null);
                            C1745020vOz.LIZLLL(groupMemberFansFragment.getContext(), R.string.__res_0x7f11125b);
                            FragmentActivity activity = groupMemberFansFragment.getActivity();
                            if (activity != null) {
                                activity.finish();
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11125f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void showEmptyView() {
        super.showEmptyView();
        getMAdapter().resetLoadMoreState();
        getMAdapter().clearData();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleBackPressed() {
        List<IMContact> value = UV().f1555m.getValue();
        if (value == null || value.isEmpty()) {
            return false;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        builder.setMessage(R.string.__res_0x7f111263);
        builder.setPositiveButton(R.string.__res_0x7f111264, new ACListenerS558S0100000_36(this, 12));
        builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0xwZ
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.create().showDmtDialog();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        UV().vl1(3);
        UV().cl1(this, C0M19.LIZ(new ALambdaS867S0100000_36(this, 466), new ALambdaS920S0100000_36(this, 242), new ALambdaS945S0100000_8(this, 52)), C0M19.LIZ(new ALambdaS867S0100000_36(this, 467), new ALambdaS920S0100000_36(this, 243), new ALambdaS945S0100000_8(this, 53)), null);
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        GroupMemberFansViewModel groupMemberFansViewModelUV = UV();
        Integer value = groupMemberFansViewModelUV.l.getValue();
        if (value != null && value.intValue() == 0) {
            BaseListPresenter<AbstractC1023460cdB<User, FollowerItemList>> baseListPresenterXl1 = groupMemberFansViewModelUV.xl1();
            if (baseListPresenterXl1 != null) {
                baseListPresenterXl1.sendRequest(4);
                return;
            }
            return;
        }
        C1842730xwa c1842730xwa = groupMemberFansViewModelUV.x;
        if (c1842730xwa.LIZ.length() > 0 && c1842730xwa.LIZIZ > 0) {
            groupMemberFansViewModelUV.fl1();
            groupMemberFansViewModelUV.zl1(c1842730xwa.LIZIZ, c1842730xwa.LIZ);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreSearchFollowers param invalid: ");
        sb.append(groupMemberFansViewModelUV.x.LIZ);
        sb.append(", ");
        sb.append(groupMemberFansViewModelUV.x.LIZIZ);
        StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        super.updateTitleBar();
        ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setTitle(getTitle());
        ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setLeftIcon(R.drawable.__res_0x7f0873d2);
        int iQl1 = UV().ql1();
        if (iQl1 > 0) {
            ImTextTitleBar imTextTitleBar = (ImTextTitleBar) _$_findCachedViewById(R.id.title_bar);
            StringBuilder sb = StringBuilderCache.get();
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            sb.append(context.getResources().getString(R.string.__res_0x7f111260));
            sb.append('(');
            sb.append(iQl1);
            sb.append(')');
            imTextTitleBar.setRightText(StringBuilderCache.release(sb));
            return;
        }
        ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightText(R.string.__res_0x7f111260);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        View view = this.g;
        if (view != null) {
            getMAdapter().LLLLZLLIL(view);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSearched(List<? extends IMContact> list) {
        if (this.g != null) {
            getMAdapter().LLLZIIL();
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 251);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(GroupMemberFansViewModel.class.getName(), (Class<ViewModel>) GroupMemberFansViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(GroupMemberFansViewModel.class.getName(), (Class<ViewModel>) GroupMemberFansViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }
}
