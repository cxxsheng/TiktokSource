package com.ss.android.ugc.aweme.privacy.commonpanel;

import X.C1DC1;
import X.C1DC4;
import X.C1DC6;
import X.C1DCB;
import X.C1DCS;
import X.C941150aUQ;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS183S0100000_48;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.ListViewModel;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectCombineViewModel;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes44.dex */
public final class UserSelectFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int j = 0;
    public UserSelectCombineViewModel d;
    public C1DC4 e;
    public CommonPanelParams f;
    public boolean g;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS833S0100000_2(this, 360));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/privacy/commonpanel/UserSelectFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UserSelectFragment";
    }

    public final UserSelectAdapter vV() {
        return (UserSelectAdapter) this.h.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        CommonPanelParams commonPanelParams;
        String awemeId;
        super.onDestroyView();
        C1DC4 c1dc4 = this.e;
        if (c1dc4 != null) {
            boolean z = this.g;
            ArrayList arrayList = new ArrayList();
            if (z) {
                arrayList.addAll(c1dc4.dl1());
            } else {
                arrayList.addAll(c1dc4.g);
            }
            UserSelectCombineViewModel userSelectCombineViewModel = this.d;
            if (userSelectCombineViewModel != null) {
                ArrayList arrayList2 = (ArrayList) UserSelectCombineViewModel.o;
                if (arrayList2.size() < ((ArrayList) userSelectCombineViewModel.g).size()) {
                    arrayList2.clear();
                    arrayList2.addAll(CollectionsKt___CollectionsKt.filterNotNull(userSelectCombineViewModel.g));
                }
                Aweme aweme = userSelectCombineViewModel.k.getAweme();
                if (((aweme != null && (awemeId = aweme.getAid()) != null) || ((commonPanelParams = userSelectCombineViewModel.k) != null && (awemeId = commonPanelParams.getAwemeId()) != null)) && awemeId.length() != 0) {
                    ArrayList arrayList3 = new ArrayList();
                    if (arrayList.isEmpty()) {
                        arrayList3.addAll(CollectionsKt___CollectionsKt.filterNotNull(userSelectCombineViewModel.e));
                    } else {
                        arrayList3.addAll(arrayList);
                    }
                    Map<String, List<User>> map = UserSelectCombineViewModel.n;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(userSelectCombineViewModel.k.getTitle());
                    sb.append(awemeId);
                    map.put(StringBuilderCache.release(sb), arrayList3);
                    UserSelectCombineViewModel.p.put(userSelectCombineViewModel.k.getTitle(), arrayList3);
                }
            }
        }
        ((LinkedHashMap) this.c).clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void wV(int i) {
        String bottomText;
        String strRelease;
        String bottomText2;
        if (getContext() != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.ccd);
            CommonPanelParams commonPanelParams = this.f;
            boolean z = false;
            if (commonPanelParams != null && (bottomText2 = commonPanelParams.getBottomText()) != null && bottomText2.length() == 0) {
                z = true;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("完成（");
                sb.append(i);
                sb.append((char) 65289);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                CommonPanelParams commonPanelParams2 = this.f;
                if (commonPanelParams2 != null) {
                    bottomText = commonPanelParams2.getBottomText();
                } else {
                    bottomText = null;
                }
                sb2.append(bottomText);
                sb2.append((char) 65288);
                sb2.append(i);
                sb2.append((char) 65289);
                strRelease = StringBuilderCache.release(sb2);
            }
            textView.setText(strRelease);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        C1DC4 c1dc4;
        NextLiveData nextLiveData;
        MutableLiveData<Pair<Boolean, Object>> mutableLiveData;
        NextLiveData nextLiveData2;
        NextLiveData nextLiveData3;
        Fragment parentFragment;
        ViewModelProvider viewModelProviderOf;
        super.onActivityCreated(bundle);
        CommonPanelParams commonPanelParams = this.f;
        UserSelectCombineViewModel userSelectCombineViewModel = null;
        if (commonPanelParams != null && (parentFragment = getParentFragment()) != null && (viewModelProviderOf = ViewModelProviders.of(parentFragment, new C1DC1(commonPanelParams))) != null) {
            c1dc4 = (C1DC4) viewModelProviderOf.get(C1DC4.class);
        } else {
            c1dc4 = null;
        }
        this.e = c1dc4;
        CommonPanelParams commonPanelParams2 = this.f;
        if (commonPanelParams2 != null) {
            ViewModelProviders.of(this, new C1DC6(commonPanelParams2)).get(C1DCB.class);
        }
        final CommonPanelParams commonPanelParams3 = this.f;
        if (commonPanelParams3 != null) {
            userSelectCombineViewModel = (UserSelectCombineViewModel) ViewModelProviders.of(this, new ViewModelProvider.Factory(commonPanelParams3) { // from class: X.1DC5
                public final CommonPanelParams a;

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                {
                    Intrinsics.checkNotNullParameter(commonPanelParams3, "commonPanelParams");
                    this.a = commonPanelParams3;
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new UserSelectCombineViewModel(this.a);
                }
            }).get(UserSelectCombineViewModel.class);
        }
        this.d = userSelectCombineViewModel;
        if (userSelectCombineViewModel != null && (nextLiveData3 = userSelectCombineViewModel.h) != null) {
            nextLiveData3.observe(this, new AObjectS183S0100000_48(this, 65));
        }
        UserSelectCombineViewModel userSelectCombineViewModel2 = this.d;
        if (userSelectCombineViewModel2 != null) {
            ListViewModel.Zk1(userSelectCombineViewModel2, this, C1DCS.LIZ(new ALambdaS879S0100000_48(this, 422), new ALambdaS932S0100000_48(this, 340), new ALambdaS984S0100000_48(this, 67)), C1DCS.LIZ(new ALambdaS879S0100000_48(this, 423), new ALambdaS932S0100000_48(this, 341), new ALambdaS984S0100000_48(this, 68)));
        }
        C1DC4 c1dc42 = this.e;
        if (c1dc42 != null && (nextLiveData2 = c1dc42.i) != null) {
            nextLiveData2.observe(this, new AObjectS183S0100000_48(this, 66));
        }
        C1DC4 c1dc43 = this.e;
        if (c1dc43 != null && (mutableLiveData = c1dc43.j) != null) {
            mutableLiveData.observe(this, new AObjectS183S0100000_48(this, 67));
        }
        C1DC4 c1dc44 = this.e;
        if (c1dc44 != null && (nextLiveData = c1dc44.i) != null) {
            nextLiveData.observe(this, new AObjectS183S0100000_48(this, 64));
        }
        vA(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vA(boolean r10) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectFragment.vA(boolean):void");
    }

    public final void uV(User user, boolean z) {
        C1DC4 c1dc4 = this.e;
        if (c1dc4 != null) {
            Function5<Integer, User, Boolean, List<User>, List<User>, Boolean> selfCheck = c1dc4.e.getSelfCheck();
            if (selfCheck != null && !selfCheck.invoke(Integer.valueOf(((ArrayList) c1dc4.f).size()), user, Boolean.valueOf(z), c1dc4.e.getLastSelectList(), c1dc4.dl1()).booleanValue()) {
                return;
            }
            if (c1dc4.e.getSelfCheck() == null && z && ((ArrayList) c1dc4.f).size() >= c1dc4.e.getMaxSelectSize()) {
                DmtToast.makeNeutralToast(getContext(), "已达最高人数上限，无法勾选").show();
            } else {
                c1dc4.el1(user, z);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context != null) {
            ((TextView) _$_findCachedViewById(R.id.ccd)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        }
        ((RecyclerView) _$_findCachedViewById(R.id._32z_res_0x7f0ac2ec)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id._32z_res_0x7f0ac2ec)).setAdapter(vV());
        ((RecyclerView) _$_findCachedViewById(R.id._32z_res_0x7f0ac2ec)).setItemAnimator(null);
        ((RecyclerView) _$_findCachedViewById(R.id._32z_res_0x7f0ac2ec)).setNestedScrollingEnabled(true);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id._32z_res_0x7f0ac2ec);
        final Context context2 = getContext();
        recyclerView.addOnScrollListener(new C941150aUQ(context2) { // from class: X.1DC9
            @Override // X.C941150aUQ, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                MutableLiveData<Unit> mutableLiveData;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i);
                C1DC4 c1dc4 = this.b.e;
                if (c1dc4 != null && (mutableLiveData = c1dc4.n) != null) {
                    mutableLiveData.setValue(Unit.INSTANCE);
                }
            }
        });
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id._321_res_0x7f0ac2ee);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840ac, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3453));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView2 = (DmtStatusView) _$_findCachedViewById(R.id._320_res_0x7f0ac2ed);
        DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder2.useDefaultLoadingView();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LJFF("当前可选列表为空");
        builder.LIZJ("暂时无法勾选");
        builderCreateDefaultBuilder2.setEmptyViewStatus(builder.build());
        dmtStatusView2.setBuilder(builderCreateDefaultBuilder2);
        vV().o = new InterfaceC1512505pI() { // from class: X.1DCQ
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                UserSelectCombineViewModel userSelectCombineViewModel = this.a.d;
                if (userSelectCombineViewModel != null) {
                    userSelectCombineViewModel.hl1();
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ccd), new ACListenerS40S0100000_2(this, 3452));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1026, viewGroup, false);
    }
}
