package com.ss.android.ugc.aweme.following.ui;

import X.AbstractC19459410xx;
import X.AnonymousClass1106;
import X.C0FFS;
import X.C0G0D;
import X.C0XLY;
import X.C111X;
import X.C1289380jY5;
import X.C19334810dr;
import X.C19353610gt;
import X.C19363210iR;
import X.C19454010x5;
import X.C19454110x6;
import X.C19454510xA;
import X.C19459310xw;
import X.C19463210yZ;
import X.C194747111a;
import X.C2178201A6l;
import X.C2263631Dc6;
import X.C808510Vgs;
import X.InterfaceC1512505pI;
import X.InterfaceC19334510do;
import X.InterfaceC20123613hn;
import Y.ACListenerS56S0100000_19;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.experiment.FollowAvatarAnimOptimizeExperiment;
import com.ss.android.ugc.aweme.following.ui.adapter.FollowingListUtils$LiveAnimatorManager;
import com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes33.dex */
public abstract class FollowingRelationFragment extends AbstractC19459410xx implements C111X {
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f10231m;
    public DmtStatusView n;
    public final Lazy o;
    public final Lazy p;
    public boolean q;
    public final int r;
    public final String s;

    @Override // X.AbstractC19459410xx
    public final int AV() {
        return R.string.__res_0x7f1170d8;
    }

    @Override // X.AbstractC19459410xx
    public final int BV() {
        return R.string.__res_0x7f116bbb;
    }

    public abstract C19463210yZ SV();

    public abstract FollowingRelationViewModel<?> TV();

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/ui/FollowingRelationFragment";
    }

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FollowingRelationFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public void eW() {
        showEmpty();
    }

    @Override // X.AbstractC19459410xx
    public final int xV() {
        return this.r;
    }

    public InterfaceC19334510do<Object> NV() {
        return new InterfaceC19334510do<Object>() { // from class: X.111D
            public final C104P LIZ;
            public final C19463210yZ LIZIZ;

            @Override // X.InterfaceC19334510do
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC19334510do
            public final void LIZIZ(boolean z) {
            }

            @Override // X.InterfaceC19334510do
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC19334510do
            public final void LJFF() {
            }

            @Override // X.InterfaceC19334510do
            public final void LJI() {
            }

            @Override // X.InterfaceC19334510do
            public final void LJII(boolean z) {
            }

            @Override // X.InterfaceC19334510do
            public final boolean LJIIIIZZ(Object obj) {
                return true;
            }

            @Override // X.InterfaceC19334510do
            public final RecyclerView.Adapter<RecyclerView.ViewHolder> LJ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC19334510do
            public final C104P LJIILJJIL() {
                return this.LIZ;
            }

            @Override // X.InterfaceC19334510do
            public final int LJIIL() {
                return C19435410u5.LIZ(this);
            }

            @Override // X.InterfaceC19334510do
            public final List<Object> LIZJ() {
                return this.LIZJ.SV().mItems;
            }

            {
                this.LIZ = (C104P) this.LIZJ.o.getValue();
                this.LIZIZ = this.LIZJ.SV();
            }
        };
    }

    public RecyclerView.Adapter<?> RV() {
        return SV();
    }

    public int UV() {
        return TV().k;
    }

    public final boolean MV() {
        return TV().dl1().LJII();
    }

    public final C0FFS VV() {
        return (C0FFS) this.p.getValue();
    }

    public final RecyclerView WV() {
        RecyclerView recyclerView = this.f10231m;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rv_list");
        return null;
    }

    public final DmtStatusView XV() {
        DmtStatusView dmtStatusView = this.n;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("status_view");
        return null;
    }

    public final String YV() {
        String strLIZJ = TV().dl1().LIZJ();
        if (strLIZJ.length() <= 0) {
            String string = getString(R.string.__res_0x7f11b659);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strLIZJ;
    }

    public final void cW() {
        String str = this.s;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("result", "success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment", "com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment", "monitorFollowingListSuccess", "()V", "0");
    }

    public void lW() {
        XV().showLoading();
        C19459310xw.LIZLLL(1, "fans_follow", CV());
        C19353610gt.LIZJ(getEnterFrom()).LJIIZILJ();
    }

    public void onLoadMore() {
        if (TV().dl1().LIZIZ()) {
            TV().loadMore();
        }
    }

    public final boolean ZV() {
        Collection collection = SV().mItems;
        boolean z = false;
        if (collection != null && (!(collection instanceof Collection) || !collection.isEmpty())) {
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if ((next instanceof AnonymousClass1106) && ((AnonymousClass1106) next).LIZ == 0) {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }

    public void initViewModel() {
        TV().c.observe(this, new AObjectS175S0100000_38(this, 51));
        if (!this.f) {
            mW();
        }
        TV().nl1(this, new ALambdaS869S0100000_38(this, 293));
    }

    public void mW() {
        String string;
        int i;
        if (HV(XV())) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("extra_previous_page")) == null) {
            string = "";
        }
        if (!TextUtils.equals(string, "personal_homepage") && !TextUtils.equals(string, "others_homepage")) {
            i = 1;
        } else {
            i = 0;
        }
        TV().ol1(i, 0);
    }

    public final void nW() {
        if (!this.q && !ZV() && MV()) {
            TV().ml1(YV());
            this.q = true;
        }
        C19463210yZ c19463210yZSV = SV();
        if (this.q) {
            c19463210yZSV.LLLLLIL("");
            c19463210yZSV.setShowFooter(false);
        } else {
            c19463210yZSV.LLLLLJIL(R.string.__res_0x7f11226e);
            c19463210yZSV.setShowFooter(true);
        }
        c19463210yZSV.LLLLLLLLLL();
    }

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C19459310xw.LIZJ("fans_follow", CV());
        TV().al1(this);
        FollowingListUtils$LiveAnimatorManager.LIZIZ();
        ((LinkedHashMap) FollowingListUtils$LiveAnimatorManager.LIZ).clear();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        super.onPause();
        C1289380jY5.LJFF(1, "fans", "fans_follow", C19459310xw.LIZ(getEnterFrom()));
        if (getUserVisibleHint() && ((Boolean) FollowAvatarAnimOptimizeExperiment.LIZ.getValue()).booleanValue()) {
            FollowingListUtils$LiveAnimatorManager.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C19454110x6 c19454110x6 = ((C19454010x5) ViewModelProviders.of(activity).get(C19454010x5.class)).g;
            int i = TV().i;
            int iUV = UV();
            C19454510xA c19454510xALIZIZ = c19454110x6.LIZIZ(c19454110x6.LIZIZ);
            c19454510xALIZIZ.LJI = i;
            c19454510xALIZIZ.LJII = iUV;
        }
    }

    public FollowingRelationFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 260));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 294));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 297));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 298));
        this.r = R.string.__res_0x7f1132b9;
        this.s = "following_list_monitor";
    }

    public boolean KV() {
        Integer numValueOf;
        List<Object> listCl1 = TV().cl1();
        if (listCl1 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listCl1) {
                if (obj instanceof AnonymousClass1106) {
                    arrayList.add(obj);
                }
            }
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        if (C0G0D.LJI(numValueOf) <= ABManager.getInstance().getIntValue(true, "rec_list_follow_max_count", 31744, -1)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        FragmentActivity activity;
        Integer numValueOf;
        super.onResume();
        if (getUserVisibleHint() && (activity = getActivity()) != null) {
            C19454110x6 c19454110x6 = ((C19454010x5) ViewModelProviders.of(activity).get(C19454010x5.class)).g;
            boolean zCV = CV();
            String str = this.c;
            User user = this.d;
            if (user != null) {
                numValueOf = Integer.valueOf(user.getFollowingCount());
            } else {
                numValueOf = null;
            }
            c19454110x6.LIZ(numValueOf, true, str, zCV);
        }
        if (getUserVisibleHint() && ((Boolean) FollowAvatarAnimOptimizeExperiment.LIZ.getValue()).booleanValue()) {
            FollowingListUtils$LiveAnimatorManager.LIZ(null);
        }
    }

    public void showEmpty() {
        if (MV()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("vcd_relation_acquire_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment", "com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment", "showEmpty", "()V", "0");
            if (CV() && !C808510Vgs.LIZJ.LIZIZ()) {
                DmtStatusView dmtStatusViewXV = XV();
                String string = getString(R.string.__res_0x7f11b658);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String strLIZJ = TV().dl1().LIZJ();
                dmtStatusViewXV.reset();
                if (string.length() != 0 && strLIZJ.length() != 0) {
                    DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(requireContext());
                    builder.LIZLLL(R.drawable.__res_0x7f0840aa);
                    builder.LJFF(string);
                    builder.LIZJ(strLIZJ);
                    builder.button(ButtonStyle.SOLID, R.string.__res_0x7f11b64d, new ACListenerS56S0100000_19(this, 59));
                    zV().LJI(builder.build());
                    dmtStatusViewXV.setBuilder(zV());
                    dmtStatusViewXV.showError2();
                    return;
                }
                dmtStatusViewXV.showEmpty();
                return;
            }
            DmtStatusView dmtStatusViewXV2 = XV();
            String string2 = getString(R.string.__res_0x7f11b658);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            IV(dmtStatusViewXV2, string2, TV().dl1().LIZJ());
            return;
        }
        XV().reset();
        XV().showEmpty();
    }

    @Override // X.AbstractC19459410xx
    public void FV(int i) {
        if (!HV(XV())) {
            TV().d = this.h ? 1 : 0;
            this.q = false;
            TV().Zk1();
            SV().clearData();
            TV().ol1(1, i);
        }
    }

    public void OV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        initView(view);
        WV().setAdapter(RV());
        SV().o = new InterfaceC1512505pI() { // from class: X.111K
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                if (this.a.TV().dl1().LJFF() != 0 || this.a.SV().getBasicItemCount() > 0) {
                    this.a.onLoadMore();
                }
            }
        };
        initViewModel();
    }

    public void dW(C0XLY it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (TV().b) {
            kW(it);
            VV().LJFF(new C19334810dr(false, 0, false, 0));
        } else {
            hW(it);
        }
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/user/follower/list/?", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/user/following/list/?", false, 2, (Object) null)) {
                EventBusWrapper.cancelEventDelivery(event);
                FV(0);
            }
        }
    }

    public final void PV(List list) {
        User user;
        AnonymousClass1106 anonymousClass1106;
        IUserActiveViewModel iUserActiveViewModel = (IUserActiveViewModel) this.l.getValue();
        if (iUserActiveViewModel != null) {
            List<?> mutableList = null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (Object obj : list) {
                    if (!(obj instanceof AnonymousClass1106) || (anonymousClass1106 = (AnonymousClass1106) obj) == null || (user = anonymousClass1106.LIZIZ) == null) {
                        user = new User();
                    }
                    arrayList.add(user);
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            }
            iUserActiveViewModel.l80(mutableList, UserActiveFetchScene.FOLLOWING_LIST_PULL, 0);
        }
    }

    public final void fW(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C19459310xw.LIZIZ("fans_follow", C19459310xw.LIZ(getEnterFrom()));
        if (!TV().Yk1(TV().dl1().LJ(), TV().dl1().LIZLLL(), TV().dl1().LIZIZ())) {
            if (SV().getBasicItemCount() <= 0) {
                eW();
            } else {
                XV().reset();
                Og(state);
            }
        }
    }

    public final void gW(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<Object> listCl1 = TV().cl1();
        C19459310xw.LIZIZ("fans_follow", C19459310xw.LIZ(getEnterFrom()));
        if (!CollectionUtils.isEmpty(listCl1)) {
            XV().reset();
        }
        if (!TV().Yk1(TV().dl1().LJ(), TV().dl1().LIZLLL(), TV().dl1().LIZIZ())) {
            if (SV().getBasicItemCount() <= 0) {
                eW();
            } else {
                XV().reset();
                qa(state);
            }
        }
    }

    public final void hW(C0XLY it) {
        Context applicationContext;
        Integer numValueOf;
        ApiServerException apiServerException;
        ApiException apiException;
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = getContext();
        String errorMsg = null;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(applicationContext, it.LIZ), "fans", "fans_follow", C19459310xw.LIZ(getEnterFrom()));
        SV().LLLLLLZZ();
        C19353610gt.LIZIZ(getEnterFrom());
        Throwable th = it.LIZ;
        if ((th instanceof ApiServerException) && (apiException = (ApiException) th) != null) {
            numValueOf = Integer.valueOf(apiException.getErrorCode());
        } else {
            numValueOf = null;
        }
        Throwable th2 = it.LIZ;
        if ((th2 instanceof ApiServerException) && (apiServerException = (ApiServerException) th2) != null) {
            errorMsg = apiServerException.getErrorMsg();
        }
        aW(numValueOf, errorMsg);
    }

    public void jW(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<Object> listCl1 = TV().cl1();
        WV().setVisibility(0);
        SV().setData(listCl1);
        if (!CollectionUtils.isEmpty(listCl1)) {
            InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ(getEnterFrom());
            Intrinsics.checkNotNull(listCl1);
            interfaceC20123613hnLIZJ.LJII(listCl1.size());
        }
        if (TV().b) {
            gW(state);
        } else {
            fW(state);
        }
        PV(listCl1);
        Pj(state.LIZ.LIZ());
    }

    public void kW(C0XLY it) throws Throwable {
        Context applicationContext;
        Integer numValueOf;
        ApiServerException apiServerException;
        ApiException apiException;
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = getContext();
        String errorMsg = null;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(applicationContext, it.LIZ), "fans", "fans_follow", C19459310xw.LIZ(getEnterFrom()));
        DmtStatusView dmtStatusViewXV = XV();
        Throwable th = it.LIZ;
        Intrinsics.checkNotNull(th, "null cannot be cast to non-null type java.lang.Exception");
        JV(dmtStatusViewXV, (Exception) th);
        XV().showError();
        WV().setVisibility(8);
        C19353610gt.LIZIZ(getEnterFrom());
        Throwable th2 = it.LIZ;
        if ((th2 instanceof ApiServerException) && (apiException = (ApiException) th2) != null) {
            numValueOf = Integer.valueOf(apiException.getErrorCode());
        } else {
            numValueOf = null;
        }
        Throwable th3 = it.LIZ;
        if ((th3 instanceof ApiServerException) && (apiServerException = (ApiServerException) th3) != null) {
            errorMsg = apiServerException.getErrorMsg();
        }
        aW(numValueOf, errorMsg);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        FragmentActivity activity;
        Integer numValueOf;
        IUserActiveViewModel iUserActiveViewModel;
        super.setUserVisibleHint(z);
        if (isAdded() && (iUserActiveViewModel = (IUserActiveViewModel) this.l.getValue()) != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
        if (z && (activity = getActivity()) != null) {
            C19454110x6 c19454110x6 = ((C19454010x5) ViewModelProviders.of(activity).get(C19454010x5.class)).g;
            boolean zCV = CV();
            String str = this.c;
            User user = this.d;
            if (user != null) {
                numValueOf = Integer.valueOf(user.getFollowingCount());
            } else {
                numValueOf = null;
            }
            c19454110x6.LIZ(numValueOf, true, str, zCV);
        }
    }

    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.spn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.f10231m = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.n = dmtStatusView;
        initStatusView(XV());
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getActivity());
        wrapLinearLayoutManager.setOrientation(1);
        FpsMonitorFactory.Companion.create(getEnterFrom()).startRecyclerView(WV());
        WV().setLayoutManager(wrapLinearLayoutManager);
        RecyclerView.ItemAnimator itemAnimator = WV().getItemAnimator();
        if (itemAnimator != null) {
            C19363210iR c19363210iR = C19363210iR.LIZIZ;
            itemAnimator.setAddDuration(c19363210iR.LJIIJ());
            itemAnimator.setRemoveDuration(c19363210iR.LJIIJ());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(WV().getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.111F
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                C19353610gt.LIZJ(this.a.getEnterFrom()).LIZLLL();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.WV().getViewTreeObserver(), this);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        WV().addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.111H
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                C19353610gt.LIZJ(this.a.getEnterFrom()).LJIILJJIL();
                this.a.WV().removeOnChildAttachStateChangeListener(this);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        OV(view);
    }

    public final void aW(Integer num, String str) {
        String str2 = this.s;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("result", "fail");
        eventMapBuilderNewBuilder.appendParam("error_code", num);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment", "com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment", "monitorFollowingListError", "(Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBusWrapper.register(this);
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
