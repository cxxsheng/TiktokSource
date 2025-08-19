package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC397190Fb0;
import X.C1008460cEz;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1750380vXd;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C194978119x;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.downloadlib.utils.WeakHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.CreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFansResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FansGroupInviteFragment extends BaseSelectFragment<RelationMemberListViewModel> implements WeakHandler.IHandler {
    public final Lazy s = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS839S0100000_8(this, 265));

    /* renamed from: t, reason: collision with root package name */
    public int f10693t;
    public int u;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "FansGroupInviteFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.__res_0x7f0873d2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/FansGroupInviteFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FansGroupInviteFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void cW() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string = getString(R.string.__res_0x7f113f50);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleBackPressed() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LJFF(" ");
        builder.desc(R.string.__res_0x7f114744);
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            this.p = enterRelationParams.d;
            EnterRelationParams enterRelationParams2 = this.k;
            Intrinsics.checkNotNull(enterRelationParams2);
            this.f10693t = enterRelationParams2.H0.getInt("group_total_count", 0);
            EnterRelationParams enterRelationParams3 = this.k;
            Intrinsics.checkNotNull(enterRelationParams3);
            this.u = enterRelationParams3.H0.getInt("group_total_member_count", 0);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        UV().vl1(3);
        showRequestLoading();
        Handler handler = (Handler) this.s.getValue();
        ImApi imApi = C1750380vXd.LIZ;
        C1008460cEz.LIZIZ().LIZ(handler, new Callable() { // from class: X.0vY0
            public final /* synthetic */ int a = 40;
            public final /* synthetic */ int b = 2;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    return CreatorFansGroupApi.CC.getAPI().getRecommendFansGroupList(this.a, this.b).get();
                } catch (ExecutionException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ima40", "lam2rec2fangrlis11", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                    throw C1292670jdO.LIZ(e);
                }
            }
        }, 1);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        IMUser iMUser;
        String uid;
        List<IMContact> value = UV().f1555m.getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList();
            for (IMContact iMContact : value) {
                if ((iMContact instanceof IMUser) && (iMUser = (IMUser) iMContact) != null && (uid = iMUser.getUid()) != null) {
                    arrayList.add(uid);
                }
            }
            C1838840xqJ.LIZIZ.join().LJFF(arrayList, this.f10693t, this.u);
            C1745020vOz.LJII(getContext(), R.string.__res_0x7f11412e, 0, 12);
        }
        String str = C1848800y6N.LIZ;
        C1866710yZG.onEventV3("my_fans_group_invite_send");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        int size;
        Context contextLIZJ;
        DmtTextView rightTexView;
        ViewGroup rightView;
        Context contextLIZJ2;
        Context context;
        ViewGroup rightView2;
        List<IMContact> value = UV().f1555m.getValue();
        if (value != null) {
            size = value.size();
        } else {
            size = 0;
        }
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setLeftIcon(R.drawable.__res_0x7f0873d2);
        }
        ImTextTitleBar titleBar2 = getTitleBar();
        if (titleBar2 != null) {
            titleBar2.setTitle(getTitle());
        }
        if (size == 0) {
            ImTextTitleBar titleBar3 = getTitleBar();
            if (titleBar3 != null) {
                titleBar3.setRightText(R.string.__res_0x7f11433b);
            }
            ImTextTitleBar titleBar4 = getTitleBar();
            if (titleBar4 != null && (rightView2 = titleBar4.getRightView()) != null) {
                rightView2.setEnabled(false);
            }
            ImTextTitleBar titleBar5 = getTitleBar();
            if (titleBar5 != null) {
                ImTextTitleBar titleBar6 = getTitleBar();
                if (titleBar6 == null || (context = titleBar6.getContext()) == null || (contextLIZJ2 = context.getApplicationContext()) == null) {
                    contextLIZJ2 = C1740710vI2.LIZJ();
                }
                titleBar5.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ2, R.color.__res_0x7f0601ce));
                return;
            }
            return;
        }
        ImTextTitleBar titleBar7 = getTitleBar();
        if (titleBar7 != null) {
            titleBar7.setRightText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11435f, String.valueOf(size)));
        }
        ImTextTitleBar titleBar8 = getTitleBar();
        if (titleBar8 != null && (rightView = titleBar8.getRightView()) != null) {
            rightView.setEnabled(true);
        }
        ImTextTitleBar titleBar9 = getTitleBar();
        if (titleBar9 == null) {
            return;
        }
        ImTextTitleBar titleBar10 = getTitleBar();
        if (titleBar10 == null || (rightTexView = titleBar10.getRightTexView()) == null || (contextLIZJ = rightTexView.getContext()) == null) {
            contextLIZJ = C1740710vI2.LIZJ();
        }
        titleBar9.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ, R.color.__res_0x7f060156));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 242);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        boolean z;
        ViewGroup rightView;
        ViewGroup rightView2;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            showEmptyView();
            SearchHeadListView searchHeadListViewWV = WV();
            if (searchHeadListViewWV != null) {
                searchHeadListViewWV.setVisibility(8);
            }
            ImTextTitleBar titleBar = getTitleBar();
            if (titleBar != null && (rightView2 = titleBar.getRightView()) != null) {
                rightView2.setVisibility(8);
            }
        } else {
            SearchHeadListView searchHeadListViewWV2 = WV();
            if (searchHeadListViewWV2 != null) {
                searchHeadListViewWV2.setVisibility(0);
            }
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                statusView.setVisibility(8);
            }
            ImTextTitleBar titleBar2 = getTitleBar();
            if (titleBar2 != null && (rightView = titleBar2.getRightView()) != null) {
                rightView.setVisibility(0);
            }
            getMAdapter().LLLLZLL(list);
        }
        updateTitleBar();
    }

    @Override // com.ss.android.downloadlib.utils.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        int iIntValue;
        RecommendFansResponse recommendFansResponse;
        RecommendFansResponse recommendFansResponse2;
        Integer numLJJLIIIJLLLLLLLZ;
        List<RecommendFans> listLJJLIIIJLJLI;
        boolean z = false;
        if (message != null && message.what == 1) {
            Object obj = message.obj;
            ArrayList arrayList = new ArrayList();
            boolean z2 = obj instanceof RecommendFansResponse;
            if (z2 && (listLJJLIIIJLJLI = ((RecommendFansResponse) obj).LJJLIIIJLJLI()) != null) {
                Iterator<T> it = listLJJLIIIJLJLI.iterator();
                while (it.hasNext()) {
                    IMUser iMUserLIZ = ((RecommendFans) it.next()).LIZ();
                    iMUserLIZ.setType(22);
                    String strLJ = C194978119x.LJ(UExKt.LIZJ(iMUserLIZ));
                    Intrinsics.checkNotNullExpressionValue(strLJ, "hanziToPinyin(...)");
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = strLJ.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    iMUserLIZ.setRemarkPinyin(lowerCase);
                    String strLJFF = C194978119x.LJFF(UExKt.LIZJ(iMUserLIZ));
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "hanziToPinyinInitial(...)");
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                    String lowerCase2 = strLJFF.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    iMUserLIZ.setRemarkInitial(lowerCase2);
                    String strLJ2 = C194978119x.LJ(iMUserLIZ.getNickName());
                    Intrinsics.checkNotNullExpressionValue(strLJ2, "hanziToPinyin(...)");
                    Locale locale3 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                    String lowerCase3 = strLJ2.toLowerCase(locale3);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    iMUserLIZ.setNickNamePinyin(lowerCase3);
                    String strLJFF2 = C194978119x.LJFF(iMUserLIZ.getNickName());
                    Intrinsics.checkNotNullExpressionValue(strLJFF2, "hanziToPinyinInitial(...)");
                    Locale locale4 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
                    String lowerCase4 = strLJFF2.toLowerCase(locale4);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    iMUserLIZ.setNickNameInitial(lowerCase4);
                    String strLJ3 = C194978119x.LJ(iMUserLIZ.getContactName());
                    Intrinsics.checkNotNullExpressionValue(strLJ3, "hanziToPinyin(...)");
                    Locale locale5 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale5, "getDefault(...)");
                    String lowerCase5 = strLJ3.toLowerCase(locale5);
                    Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                    iMUserLIZ.setContactNamePinyin(lowerCase5);
                    String strLJFF3 = C194978119x.LJFF(iMUserLIZ.getContactName());
                    Intrinsics.checkNotNullExpressionValue(strLJFF3, "hanziToPinyinInitial(...)");
                    Locale locale6 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale6, "getDefault(...)");
                    String lowerCase6 = strLJFF3.toLowerCase(locale6);
                    Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                    iMUserLIZ.setContactNameInitial(lowerCase6);
                    arrayList.add(iMUserLIZ);
                }
            }
            if (arrayList.size() > 0) {
                ((IMContact) arrayList.get(0)).setType(20);
            }
            RelationMemberListViewModel relationMemberListViewModelUV = UV();
            if (z2 && (recommendFansResponse2 = (RecommendFansResponse) obj) != null && (numLJJLIIIJLLLLLLLZ = recommendFansResponse2.LJJLIIIJLLLLLLLZ()) != null) {
                iIntValue = numLJJLIIIJLLLLLLLZ.intValue();
            } else {
                iIntValue = 0;
            }
            relationMemberListViewModelUV.H = iIntValue;
            RelationMemberListViewModel relationMemberListViewModelUV2 = UV();
            if (z2 && (recommendFansResponse = (RecommendFansResponse) obj) != null && recommendFansResponse.LJJLIIJ()) {
                z = true;
            }
            relationMemberListViewModelUV2.P = z;
            RelationMemberListViewModel relationMemberListViewModelUV3 = UV();
            relationMemberListViewModelUV3.getClass();
            relationMemberListViewModelUV3.f10816O = arrayList;
            UV().Q = true;
            UV().g.postValue(arrayList);
        }
    }
}
