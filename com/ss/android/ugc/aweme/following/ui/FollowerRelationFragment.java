package com.ss.android.ugc.aweme.following.ui;

import X.AbstractC19459410xx;
import X.AbstractC19463110yY;
import X.AnonymousClass1106;
import X.AnonymousClass1111;
import X.C08CP;
import X.C08CQ;
import X.C0XLY;
import X.C1289380jY5;
import X.C19326710cY;
import X.C19353610gt;
import X.C19363210iR;
import X.C19454010x5;
import X.C19454110x6;
import X.C19454510xA;
import X.C19459310xw;
import X.C194747111a;
import X.C19512111Fk;
import X.C2178201A6l;
import X.C2263631Dc6;
import X.C556160Lkp;
import X.InterfaceC20123613hn;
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
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationAdapterConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes33.dex */
public abstract class FollowerRelationFragment extends AbstractC19459410xx implements AnonymousClass1111 {
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f10229m;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final int f10230t;
    public final String u;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 286));
    public final String n = RelationService.INSTANCE.getRelationListPerformanceMonitor().getUniqueKey();

    @Override // X.AbstractC19459410xx
    public final int AV() {
        return R.string.__res_0x7f1170d9;
    }

    @Override // X.AbstractC19459410xx
    public final int BV() {
        return R.string.__res_0x7f116bba;
    }

    public boolean KV() {
        return true;
    }

    public abstract AbstractC19463110yY RV();

    public abstract FollowerRelationViewModel<?> SV();

    public void fW(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/ui/FollowerRelationFragment";
    }

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FollowerRelationFragment";
    }

    public void hW(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public abstract void initAdapter();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public String TV() {
        return this.n;
    }

    public void dW() {
        showEmpty();
    }

    @Override // X.AbstractC19459410xx
    public final int xV() {
        return this.f10230t;
    }

    public final boolean NV() {
        return SV().fl1().LJIIIIZZ();
    }

    public final RecyclerView UV() {
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerList");
        return null;
    }

    public boolean YV() {
        if (RV().getBasicItemCount() <= 0) {
            return true;
        }
        return false;
    }

    public RelationAdapterConfig getRecUserAdapterConfig() {
        return (RelationAdapterConfig) this.r.getValue();
    }

    public RelationItemViewMobParams getRecUserMobParams() {
        return (RelationItemViewMobParams) this.q.getValue();
    }

    public C19326710cY getRecUserReqParams() {
        return (C19326710cY) this.p.getValue();
    }

    public final DmtStatusView getStatusView() {
        DmtStatusView dmtStatusView = this.f10229m;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusView");
        return null;
    }

    public final String VV() {
        String strLIZJ = SV().fl1().LIZJ();
        if (strLIZJ.length() <= 0) {
            String string = getString(R.string.__res_0x7f11b65a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strLIZJ;
    }

    public final void aW() {
        String str = this.u;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("result", "success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment", "com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment", "monitorFollowerListSuccess", "()V", "0");
    }

    public final void oW() {
        if (!XV() && !this.s && NV()) {
            SV().ll1(VV());
            this.s = true;
        }
    }

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C19459310xw.LIZJ("fans_list", CV());
        SV().bl1(this);
        EventBusWrapper.unregister(this);
    }

    public void onLoadMore() {
        if (SV().fl1().LIZIZ()) {
            SV().loadMore();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        super.onPause();
        C1289380jY5.LJFF(1, "fans", "fans_list", C19459310xw.LIZ(getEnterFrom()));
    }

    public final boolean XV() {
        Collection collection = RV().mItems;
        boolean z = false;
        if (collection != null && (!(collection instanceof Collection) || !collection.isEmpty())) {
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if ((next instanceof AnonymousClass1106) && ((AnonymousClass1106) next).LIZ == 1) {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }

    public void nW() {
        oW();
        AbstractC19463110yY abstractC19463110yYRV = RV();
        if (this.s) {
            abstractC19463110yYRV.LLLLLIL("");
            abstractC19463110yYRV.setShowFooter(false);
        } else {
            abstractC19463110yYRV.LLLLLJIL(R.string.__res_0x7f11226e);
            abstractC19463110yYRV.setShowFooter(true);
        }
        abstractC19463110yYRV.LLLLLLLLLL();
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
                numValueOf = Integer.valueOf(user.getFollowerCount());
            } else {
                numValueOf = null;
            }
            c19454110x6.LIZ(numValueOf, false, str, zCV);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C19454110x6 c19454110x6 = ((C19454010x5) ViewModelProviders.of(activity).get(C19454010x5.class)).g;
            int i = SV().k;
            int i2 = SV().l;
            C19454510xA c19454510xALIZIZ = c19454110x6.LIZIZ(c19454110x6.LIZJ);
            c19454510xALIZIZ.LJI = i;
            c19454510xALIZIZ.LJII = i2;
        }
    }

    public FollowerRelationFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 290));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 292));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 291));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 287));
        this.f10230t = R.string.__res_0x7f1132a5;
        this.u = "follower_list_monitor";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public final boolean MV() {
        ?? EmptyList;
        AnonymousClass1106 anonymousClass1106;
        User user;
        String uid;
        List<Object> listEl1 = SV().el1();
        if (listEl1 != null) {
            EmptyList = new ArrayList();
            for (Object obj : listEl1) {
                if ((obj instanceof AnonymousClass1106) && (anonymousClass1106 = (AnonymousClass1106) obj) != null && (user = anonymousClass1106.LIZIZ) != null && (uid = user.getUid()) != null) {
                    EmptyList.add(uid);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (EmptyList.size() <= ABManager.getInstance().getIntValue(true, "rec_list_fans_max_count", 31744, -1)) {
            return true;
        }
        return false;
    }

    public final void showEmpty() {
        SV().al1();
        RV().clearData();
        if (NV() && KV()) {
            DmtStatusView statusView = getStatusView();
            String string = getString(R.string.__res_0x7f11b658);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            IV(statusView, string, SV().fl1().LIZJ());
            return;
        }
        getStatusView().reset();
        getStatusView().showEmpty();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("is_follow_page_rebuild", true);
    }

    @Override // X.AbstractC19459410xx
    public void FV(int i) {
        if (HV(getStatusView())) {
            return;
        }
        this.s = false;
        SV().Zk1();
        SV().nl1(1);
    }

    public void cW(C0XLY it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (SV().d) {
            mW(it);
        } else {
            jW(it);
        }
    }

    public void lW(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        SV().ql1(user.getUid(), new ALambdaS922S0100000_38(user, 406));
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
        IUserActiveViewModel iUserActiveViewModel = (IUserActiveViewModel) this.k.getValue();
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
            iUserActiveViewModel.l80(mutableList, UserActiveFetchScene.FOLLOWER_LIST_PULL, 0);
        }
    }

    public void WV(Bundle bundle) {
        boolean z;
        String string;
        FollowerRelationViewModel<?> followerRelationViewModelSV = SV();
        int i = 1;
        if (bundle != null && bundle.getBoolean("is_follow_page_rebuild", false)) {
            z = true;
        } else {
            z = false;
        }
        followerRelationViewModelSV.b = z;
        SV().e.observe(this, new AObjectS175S0100000_38(this, 50));
        if (!this.f && !HV(getStatusView())) {
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("extra_previous_page")) == null) {
                string = "";
            }
            if (TextUtils.equals(string, "personal_homepage") || TextUtils.equals(string, "others_homepage")) {
                i = 0;
            }
            SV().nl1(i);
        }
    }

    public final void eW(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        aW();
        C19459310xw.LIZIZ("fans_list", C19459310xw.LIZ(getEnterFrom()));
        if (!SV().Yk1(SV().fl1().LJ(), SV().fl1().LIZLLL(), SV().fl1().LIZIZ())) {
            if (YV()) {
                dW();
            } else {
                getStatusView().reset();
                fW(state);
            }
        }
    }

    public void gW(C194747111a state) {
        String string;
        Intrinsics.checkNotNullParameter(state, "state");
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        String enterFrom = getEnterFrom();
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("extra_previous_page")) == null) {
            string = "";
        }
        c19512111Fk.markFollowerNoticeRead(enterFrom, string);
        List<Object> listEl1 = SV().el1();
        C19459310xw.LIZIZ("fans_list", C19459310xw.LIZ(getEnterFrom()));
        if (!CollectionUtils.isEmpty(listEl1)) {
            getStatusView().reset();
        }
        if (!SV().Yk1(SV().fl1().LJ(), SV().fl1().LIZLLL(), SV().fl1().LIZIZ())) {
            if (YV()) {
                dW();
            } else {
                hW(state);
            }
        }
    }

    public final void jW(C0XLY it) {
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
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(applicationContext, it.LIZ), "fans", "fans_list", C19459310xw.LIZ(getEnterFrom()));
        RV().LLLLLLZZ();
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
        ZV(numValueOf, errorMsg);
    }

    public void kW(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        UV().setVisibility(0);
        List<Object> listEl1 = SV().el1();
        RV().setData(listEl1);
        if (!CollectionUtils.isEmpty(listEl1)) {
            InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ(getEnterFrom());
            Intrinsics.checkNotNull(listEl1);
            interfaceC20123613hnLIZJ.LJII(listEl1.size());
        }
        if (SV().d) {
            gW(state);
        } else {
            eW(state);
        }
        PV(listEl1);
        Pj(state.LIZ.LIZ());
    }

    public void mW(C0XLY it) throws Throwable {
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
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(applicationContext, it.LIZ), "fans", "fans_list", C19459310xw.LIZ(getEnterFrom()));
        DmtStatusView statusView = getStatusView();
        Throwable th = it.LIZ;
        Intrinsics.checkNotNull(th, "null cannot be cast to non-null type java.lang.Exception");
        JV(statusView, (Exception) th);
        getStatusView().showError();
        nW();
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
        ZV(numValueOf, errorMsg);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        FragmentActivity activity;
        Integer numValueOf;
        IUserActiveViewModel iUserActiveViewModel;
        super.setUserVisibleHint(z);
        if (isAdded() && (iUserActiveViewModel = (IUserActiveViewModel) this.k.getValue()) != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
        if (z && (activity = getActivity()) != null) {
            C19454110x6 c19454110x6 = ((C19454010x5) ViewModelProviders.of(activity).get(C19454010x5.class)).g;
            boolean zCV = CV();
            String str = this.c;
            User user = this.d;
            if (user != null) {
                numValueOf = Integer.valueOf(user.getFollowerCount());
            } else {
                numValueOf = null;
            }
            c19454110x6.LIZ(numValueOf, false, str, zCV);
        }
    }

    public void initView(View view) {
        SimpleItemAnimator simpleItemAnimator;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.spn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.l = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.f10229m = dmtStatusView;
        initStatusView(getStatusView());
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getActivity());
        wrapLinearLayoutManager.setOrientation(1);
        FpsMonitorFactory.Companion.create(getEnterFrom()).startRecyclerView(UV());
        UV().setLayoutManager(wrapLinearLayoutManager);
        RecyclerView.ItemAnimator itemAnimator = UV().getItemAnimator();
        if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        RecyclerView.ItemAnimator itemAnimator2 = UV().getItemAnimator();
        if (itemAnimator2 != null) {
            C19363210iR c19363210iR = C19363210iR.LIZIZ;
            itemAnimator2.setAddDuration(c19363210iR.LJIIJ());
            itemAnimator2.setRemoveDuration(c19363210iR.LJIIJ());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(UV().getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.110w
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                C19353610gt.LIZJ(this.a.getEnterFrom()).LIZLLL();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.UV().getViewTreeObserver(), this);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        UV().addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.110z
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                C19353610gt.LIZJ(this.a.getEnterFrom()).LJIILJJIL();
                this.a.UV().removeOnChildAttachStateChangeListener(this);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        OV(view, bundle);
    }

    public void OV(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        initView(view);
        initAdapter();
        WV(bundle);
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 405));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJ(c08cqLIZ, new AObjectS175S0100000_38(this, 80));
        iUserService.LJJIZ(c08cqLIZ, new AObjectS175S0100000_38(this, 81));
    }

    public final void ZV(Integer num, String str) {
        String str2 = this.u;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("result", "fail");
        eventMapBuilderNewBuilder.appendParam("error_code", num);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment", "com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment", "monitorFollowerListError", "(Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBusWrapper.register(this);
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
