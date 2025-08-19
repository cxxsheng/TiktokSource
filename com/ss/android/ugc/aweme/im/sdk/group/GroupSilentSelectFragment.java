package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC397190Fb0;
import X.C1455505g6;
import X.C1754620veT;
import X.C1832960xgp;
import X.C397450FbQ;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.SilentMemberInfo;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SelectValueBottomDialog;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public final class GroupSilentSelectFragment extends BaseSelectFragment<GroupMemberListViewModel> {
    public Map<Integer, View> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public String f10704t;
    public ConversationModelImpl u;
    public Integer v;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_silent_select";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.__res_0x7f0873d2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupSilentSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupSilentSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void cW() {
        FragmentManager supportFragmentManager;
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.popBackStack();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string = getString(R.string.__res_0x7f113b0a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        UV().vl1(3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Integer num = this.v;
        if (num != null) {
            int iIntValue = num.intValue();
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarColorInt(iIntValue);
            immersionBarWith.autoStatusBarDarkModeEnable(true);
            immersionBarWith.init();
        }
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        Integer numValueOf;
        Window window;
        super.initViews();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            numValueOf = Integer.valueOf(window.getStatusBarColor());
        } else {
            numValueOf = null;
        }
        this.v = numValueOf;
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        _$_findCachedViewById(R.id.bqj).setBackgroundResource(R.color.__res_0x7f060004);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(dmtDefaultView.getContext());
        builder.title(R.string.__res_0x7f114546);
        float f = 80;
        builder.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        builder.LIZLLL(R.drawable.__res_0x7f083487);
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        FragmentManager supportFragmentManager;
        FragmentActivity activity;
        FragmentManager supportFragmentManager2;
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            this.f10704t = enterRelationParams.A;
        } else {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null) {
                supportFragmentManager.popBackStack();
            }
        }
        String str = this.f10704t;
        Intrinsics.checkNotNull(str);
        this.u = C1754620veT.LIZ(str);
        Bundle arguments = getArguments();
        if ((arguments == null || Integer.valueOf(arguments.getInt("fragment_container")) == null) && (activity = getActivity()) != null && (supportFragmentManager2 = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager2.popBackStack();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() throws Resources.NotFoundException {
        Resources resources;
        FragmentActivity fragmentActivity;
        gW();
        if (!UV().pl1().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (IMContact iMContact : UV().pl1()) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
                long uid = ((IMMember) iMContact).getUid();
                if (uid > 0) {
                    SilentMemberInfo silentMemberInfo = new SilentMemberInfo();
                    silentMemberInfo.setUserId(uid);
                    arrayList.add(silentMemberInfo);
                }
            }
            C1832960xgp c1832960xgp = new C1832960xgp();
            C397450FbQ c397450FbQ = new C397450FbQ();
            c397450FbQ.LIZLLL("10 分钟");
            c397450FbQ.LJ();
            c397450FbQ.LJFF("10 分钟");
            C397450FbQ c397450FbQ2 = new C397450FbQ();
            c397450FbQ2.LIZLLL("1 小时");
            c397450FbQ2.LJ();
            c397450FbQ2.LJFF("1 小时");
            C397450FbQ c397450FbQ3 = new C397450FbQ();
            c397450FbQ3.LIZLLL("12 小时");
            c397450FbQ3.LJ();
            c397450FbQ3.LJFF("12 小时");
            C397450FbQ c397450FbQ4 = new C397450FbQ();
            c397450FbQ4.LIZLLL("1 天");
            c397450FbQ4.LJ();
            c397450FbQ4.LJFF("1 天");
            c1832960xgp.LJIIZILJ(CollectionsKt__CollectionsKt.listOf((Object[]) new C397450FbQ[]{c397450FbQ, c397450FbQ2, c397450FbQ3, c397450FbQ4}));
            C1455505g6 c1455505g6 = SelectValueBottomDialog.Companion;
            List<C397450FbQ> listLJIIIIZZ = c1832960xgp.LJIIIIZZ();
            FragmentManager fragmentManager = getFragmentManager();
            String string = null;
            if (fragmentManager == null) {
                Context context = getContext();
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    fragmentManager = fragmentActivity.getSupportFragmentManager();
                } else {
                    fragmentManager = null;
                }
            }
            Context context2 = getContext();
            if (context2 != null && (resources = context2.getResources()) != null) {
                string = resources.getString(R.string.__res_0x7f1149b9);
            }
            ALambdaS231S0300000_8 aLambdaS231S0300000_8 = new ALambdaS231S0300000_8(c1832960xgp, (C1832960xgp) arrayList, (ArrayList<SilentMemberInfo>) this, (GroupSilentSelectFragment) 29);
            c1455505g6.getClass();
            C1455505g6.LIZ(listLJIIIIZZ, fragmentManager, 0, string, aLambdaS231S0300000_8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 254);
        ViewModel viewModel = ViewModelProviders.of(this, this.f10833m).get(GroupMemberListViewModel.class.getName(), (Class<ViewModel>) GroupMemberListViewModel.class);
        aLambdaS892S0100000_8.invoke(viewModel);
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

    public static long hW(String str) {
        if (str == null) {
            return 600L;
        }
        switch (str.hashCode()) {
            case 70906:
                if (!str.equals("1 天")) {
                    return 600L;
                }
                return 86400L;
            case 2247190:
                if (!str.equals("1 小时")) {
                    return 600L;
                }
                return 3600L;
            case 47402234:
                str.equals("10 分钟");
                return 600L;
            case 47529510:
                if (!str.equals("12 小时")) {
                    return 600L;
                }
                return 43200L;
            default:
                return 600L;
        }
    }
}
