package com.ss.android.ugc.aweme.favorites.ui;

import X.C0MC9;
import X.C0XZV;
import X.C10HA;
import X.C10HT;
import X.C10P5;
import X.C1341480ku7;
import X.C19270310Kk;
import X.C19294910Tw;
import X.C20957082u;
import X.C509250JrM;
import X.C782160UfT;
import X.InterfaceC19259010Gb;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.experiment.ProfileFavListSubCrashFixExp;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.ss.android.ugc.aweme.favorites.event.FavoriteFolderRefreshEvent;
import com.ss.android.ugc.aweme.favorites.event.FavoriteFollowedFolderRefreshEvent;
import com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.experiment.ProfileEmptyStatusUIOptExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS115S0400000_38;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public class FavoritesListSubFragment extends C10HT implements IProfileSubTabVisibleListener {
    public boolean A;
    public View B;
    public User C;
    public String D;
    public String E;
    public boolean F;
    public boolean G;
    public boolean H;
    public C10HA I;

    /* renamed from: J, reason: collision with root package name */
    public long f9757J;
    public boolean K;
    public C10P5 z;

    @Override // X.C10HT
    public final void HV() {
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/FavoritesListSubFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FavoritesListSubFragment";
    }

    @Override // X.C10HT
    public final CollectionType KV() {
        return CollectionType.FavoriteCollectionType;
    }

    @Override // X.C10HT, X.InterfaceC19280410Oh
    public final void yf() {
        tryRefreshList();
    }

    public FavoritesListSubFragment() {
        this(false);
    }

    @Override // X.C10HT
    public final void refreshData() {
        C10HA.D = true;
        VV();
    }

    @Override // X.C10HT
    public BaseAdapter<?> IV() {
        C10HA c10ha = new C10HA();
        c10ha.x = this;
        c10ha.y = this.r;
        this.I = c10ha;
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(c10ha);
        c10ha.z = new ALambdaS869S0100000_38(this, 214);
        return c10ha;
    }

    @Override // X.C10HT
    public final void loadMore() {
        if (this.K) {
            UV(null, null, AFLambdaS336S0000000_38.get$arr$(267), new ALambdaS922S0100000_38(this, 320));
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        C10HA c10ha = this.I;
        if (c10ha != null) {
            ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(c10ha);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.w && this.A && isVisible()) {
            this.A = false;
            tryRefreshList();
        }
    }

    public final void VV() {
        this.G = true;
        C10HA c10ha = this.I;
        if (c10ha != null) {
            c10ha.clearData();
        }
        this.f9757J = 0L;
        UV(new ALambdaS869S0100000_38(this, 215), new ALambdaS869S0100000_38(this, 216), AFLambdaS336S0000000_38.get$arr$(268), new ALambdaS922S0100000_38(this, 321));
    }

    @Override // X.C10HT
    public final boolean tryRefreshList() {
        if (!isViewValid()) {
            return false;
        }
        DmtStatusView dmtStatusView = this.f3891m;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.10HD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        if (this.a.r) {
                            str = "personal_homepage";
                        } else {
                            str = "others_homepage";
                        }
                        C566820M4v.LIZIZ("homepage_net_error_show", str, null, "collection", "mine");
                        DmtStatusView dmtStatusView2 = this.a.f3891m;
                        if (dmtStatusView2 != null) {
                            dmtStatusView2.showError();
                        }
                    }
                });
            }
            this.s = true;
            return false;
        }
        this.s = false;
        boolean z = !this.v.isLoading();
        if (TextUtils.isEmpty(this.o)) {
            this.o = AccountProxyService.userService().getCurUserId();
        }
        if (!TextUtils.isEmpty(this.o)) {
            refreshData();
        }
        return z;
    }

    public final void RV() {
        BaseAdapter baseAdapter;
        List data;
        List<C0MC9> value;
        View view;
        C782160UfT c782160UfT = (C782160UfT) ViewModelProviders.of(this).get(C782160UfT.class);
        if (!c782160UfT.g && !this.G && !this.f3891m.isShowingError()) {
            if (this.H && (view = this.B) != null) {
                view.setVisibility(0);
            }
            if ((!ComplianceServiceProvider.businessService().isPersonalRecommendOn() || PadCommonServiceImpl.LIZJ().isPad() || !this.w || !this.r || C10HA.C || (value = c782160UfT.e.getValue()) == null || value.isEmpty()) && ((baseAdapter = this.n) == null || (data = baseAdapter.getData()) == null || data.size() == 0)) {
                RecyclerView recyclerView = this.l;
                if (recyclerView != null) {
                    recyclerView.setVisibility(4);
                }
                DmtStatusView dmtStatusView = this.f3891m;
                if (dmtStatusView != null) {
                    dmtStatusView.showEmpty();
                    return;
                }
                return;
            }
            RecyclerView recyclerView2 = this.l;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            DmtStatusView dmtStatusView2 = this.f3891m;
            if (dmtStatusView2 == null) {
                return;
            }
            dmtStatusView2.reset();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0116  */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void SV() {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment.SV():void");
    }

    @Override // X.C10HT
    public final void NV(String str) {
        this.q = str;
        this.E = str;
    }

    @Override // X.C10HT
    public final void OV(String str) {
        this.p = str;
        this.D = str;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void W(User user) {
        super.W(user);
        this.C = user;
    }

    public FavoritesListSubFragment(boolean z) {
        this.A = true;
        this.K = true;
    }

    @Subscribe
    public void onCollectEvent(C1341480ku7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.r) {
            this.A = true;
        }
    }

    @Subscribe
    public final void onRefreshEvent(FavoriteFollowedFolderRefreshEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.A = true;
    }

    @Override // X.C10HT, X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (ProfileDarkBgExp.LIZIZ) {
            i = R.color.__res_0x7f060004;
        } else {
            i = R.color.BGPrimary;
        }
        return new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && this.w) {
            if (this.A) {
                this.A = false;
                tryRefreshList();
            }
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f11158a), "getString(...)");
        }
    }

    @Subscribe
    public void onRefreshEvent(FavoriteFolderRefreshEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.A = true;
    }

    @Override // X.C10HT
    public final void initView(View view) {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        super.initView(view);
        Lazy lazy = ProfileFavListSubCrashFixExp.LIZ;
        if (((Boolean) ProfileFavListSubCrashFixExp.LIZ.getValue()).booleanValue() && (recyclerView = this.l) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            layoutManager.setItemPrefetchEnabled(false);
        }
        if (this.r) {
            SV();
        }
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override // X.C10HT
    public final void PV(DmtStatusView.Builder builder) {
        Context context;
        if (this.w && ProfileNetworkErrorUIOptExp.LIZ() && (context = getContext()) != null) {
            int i = C0XZV.LIZ;
            DuxVacantView duxVacantViewLIZJ = C0XZV.LIZJ(context, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), new ACListenerS50S0100000_13(this, 92));
            if (builder != null) {
                builder.setErrorView(duxVacantViewLIZJ);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantViewLIZJ, new FrameLayout.LayoutParams(-1, -2));
        }
        TV(builder);
    }

    public void TV(DmtStatusView.Builder builder) {
        String strRelease;
        User user = null;
        if (ProfileEmptyStatusUIOptExp.LIZ()) {
            Context context = getContext();
            if (context == null) {
                return;
            }
            User user2 = this.C;
            if (user2 == null) {
                C10P5 c10p5 = this.z;
                if (c10p5 != null) {
                    user = c10p5.LIZIZ;
                }
            } else {
                user = user2;
            }
            if (this.r) {
                strRelease = context.getString(R.string.__res_0x7f116dc1);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C19294910Tw.LIZJ(user, false, false));
                sb.append(context.getString(R.string.__res_0x7f116dbc));
                strRelease = StringBuilderCache.release(sb);
            }
            Intrinsics.checkNotNull(strRelease);
            if (builder != null) {
                int i = C0XZV.LIZ;
                String string = context.getString(R.string.__res_0x7f116dc0);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                builder.LIZJ(C0XZV.LIZ(context, string, strRelease, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false), new ViewGroup.LayoutParams(-1, -2));
                return;
            }
            return;
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d446e, (ViewGroup) null);
        if (builder != null) {
            builder.setEmptyView(viewInflate);
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.w) {
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f11158a), "getString(...)");
            C20957082u.LIZ();
        }
        ((C782160UfT) ViewModelProviders.of(this).get(C782160UfT.class)).f.observe(this, new C509250JrM(new ALambdaS922S0100000_38(this, 322)));
    }

    public void Bf(boolean z, IProfileSubTabVisibleListener.VisibleChangeType changeType) {
        C10HA c10ha;
        List<T> list;
        RecyclerView.LayoutManager layoutManager;
        Integer numValueOf;
        RecyclerView.LayoutManager layoutManager2;
        Integer numValueOf2;
        int iIntValue;
        int iIntValue2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        FavoritesFolderInfoViewHolderV2 favoritesFolderInfoViewHolderV2;
        long jLongValue;
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        RecyclerView.LayoutManager layoutManager3;
        Integer numValueOf3;
        RecyclerView.LayoutManager layoutManager4;
        Integer numValueOf4;
        int iIntValue3;
        int iIntValue4;
        Object objFindViewHolderForAdapterPosition;
        InterfaceC19259010Gb interfaceC19259010Gb;
        LinearLayoutManager linearLayoutManager3;
        LinearLayoutManager linearLayoutManager4;
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.H = z;
        if (isViewValid()) {
            RecyclerView recyclerView = this.l;
            if (recyclerView != null) {
                layoutManager3 = recyclerView.getLayoutManager();
            } else {
                layoutManager3 = null;
            }
            if ((layoutManager3 instanceof LinearLayoutManager) && (linearLayoutManager4 = (LinearLayoutManager) layoutManager3) != null) {
                numValueOf3 = Integer.valueOf(linearLayoutManager4.findFirstVisibleItemPosition());
            } else {
                numValueOf3 = null;
            }
            RecyclerView recyclerView2 = this.l;
            if (recyclerView2 != null) {
                layoutManager4 = recyclerView2.getLayoutManager();
            } else {
                layoutManager4 = null;
            }
            if ((layoutManager4 instanceof LinearLayoutManager) && (linearLayoutManager3 = (LinearLayoutManager) layoutManager4) != null) {
                numValueOf4 = Integer.valueOf(linearLayoutManager3.findLastVisibleItemPosition());
            } else {
                numValueOf4 = null;
            }
            if (numValueOf3 != null && numValueOf4 != null && (iIntValue3 = numValueOf3.intValue()) <= (iIntValue4 = numValueOf4.intValue())) {
                while (true) {
                    RecyclerView recyclerView3 = this.l;
                    if (recyclerView3 != null) {
                        objFindViewHolderForAdapterPosition = recyclerView3.findViewHolderForAdapterPosition(iIntValue3);
                    } else {
                        objFindViewHolderForAdapterPosition = null;
                    }
                    if ((objFindViewHolderForAdapterPosition instanceof InterfaceC19259010Gb) && (interfaceC19259010Gb = (InterfaceC19259010Gb) objFindViewHolderForAdapterPosition) != null) {
                        interfaceC19259010Gb.LIZ(z);
                    }
                    if (iIntValue3 == iIntValue4) {
                        break;
                    } else {
                        iIntValue3++;
                    }
                }
            }
        }
        if (z && isViewValid()) {
            View view = this.B;
            if (view != null) {
                view.setVisibility(0);
            }
            C20957082u.LIZ();
        } else {
            View view2 = this.B;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (!z) {
                return;
            }
        }
        if (changeType == IProfileSubTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE && (c10ha = this.I) != null && (list = c10ha.mItems) != 0 && list.size() > 0) {
            RecyclerView recyclerView4 = this.l;
            if (recyclerView4 != null) {
                layoutManager = recyclerView4.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                numValueOf = Integer.valueOf(linearLayoutManager2.findFirstVisibleItemPosition());
            } else {
                numValueOf = null;
            }
            RecyclerView recyclerView5 = this.l;
            if (recyclerView5 != null) {
                layoutManager2 = recyclerView5.getLayoutManager();
            } else {
                layoutManager2 = null;
            }
            if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
                numValueOf2 = Integer.valueOf(linearLayoutManager.findLastVisibleItemPosition());
            } else {
                numValueOf2 = null;
            }
            if (numValueOf == null || numValueOf2 == null || (iIntValue = numValueOf.intValue()) > (iIntValue2 = numValueOf2.intValue())) {
                return;
            }
            while (true) {
                RecyclerView recyclerView6 = this.l;
                if (recyclerView6 != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView6.findViewHolderForAdapterPosition(iIntValue);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof FavoritesFolderInfoViewHolderV2) && (favoritesFolderInfoViewHolderV2 = (FavoritesFolderInfoViewHolderV2) viewHolderFindViewHolderForAdapterPosition) != null) {
                    int adapterPosition = favoritesFolderInfoViewHolderV2.getAdapterPosition();
                    FavoritesFolderInfo favoritesFolderInfo = favoritesFolderInfoViewHolderV2.i;
                    if (favoritesFolderInfo == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
                        favoritesFolderInfo = null;
                    }
                    Long id = favoritesFolderInfo.getId();
                    if (id != null) {
                        jLongValue = id.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    favoritesFolderInfoViewHolderV2.j2(adapterPosition, String.valueOf(jLongValue));
                }
                if (iIntValue != iIntValue2) {
                    iIntValue++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32bd, viewGroup, false);
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.z = data;
    }

    public final void UV(Function0 function0, Function0 function02, Function0 function03, Function1 function1) {
        C19270310Kk c19270310Kk = C19270310Kk.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FavoritesListSubFragment fetchRemoteData ownerUserId=");
        sb.append(this.D);
        c19270310Kk.LJII(StringBuilderCache.release(sb));
        if (this.F) {
            return;
        }
        this.F = true;
        Lazy lazy = FavoritesFolderApi.LIZ;
        FavoritesFolderApi.LIZJ(15, this.f9757J, null, null, null, this.D, this.E, 28).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS115S0400000_38(this, (FavoritesListSubFragment) function03, (Function0<Unit>) function0, (Function0<Unit>) function1, (Function1<? super List<FavoritesFolderInfo>, Unit>) 4), 54), new AConsumerS125S0100000_38((Function1) new ALambdaS261S0300000_38(this, (FavoritesListSubFragment) function02, (Function0<Unit>) function03, (Function0<Unit>) 9), 54));
    }
}
