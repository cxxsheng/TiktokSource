package com.ss.android.ugc.aweme.favorites.ui;

import X.C0XZV;
import X.C10GV;
import X.C10HT;
import X.C19274310Ly;
import X.C19280010Od;
import X.C19287610Rb;
import X.C19290610Sf;
import X.C415230G9u;
import X.C566820M4v;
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
import com.GlobalProxyLancet;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.collection.ProfileIndividualCollectionActivity;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.ss.android.ugc.aweme.favorites.event.FavoriteFollowedFolderRefreshEvent;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.experiment.ProfileEmptyStatusUIOptExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.FollowCollectFoldersDataCenter;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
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
public final class FavoritesFollowedListSubFragment extends C10HT implements IProfileSubTabVisibleListener {
    public boolean A;
    public long B;
    public boolean z = true;
    public boolean C = true;

    @Override // X.C10HT
    public final void HV() {
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/FavoritesFollowedListSubFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FavoritesFollowedListSubFragment";
    }

    @Override // X.C10HT
    public final CollectionType KV() {
        return CollectionType.FavoriteFollowedCollectionType;
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        return new C10GV();
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.w && this.z && isVisible()) {
            this.z = false;
            tryRefreshList();
        }
    }

    public final boolean SV() {
        C19280010Od c19280010Od;
        if ((getActivity() instanceof ProfileIndividualCollectionActivity) && C19274310Ly.LIZ()) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                return false;
            }
            return arguments.getBoolean("collection_follow_folder_need_force_top", false);
        }
        C19290610Sf c19290610SfLIZJ = C19287610Rb.LIZJ(this);
        if (c19290610SfLIZJ == null || (c19280010Od = c19290610SfLIZJ.LIZLLL) == null) {
            return false;
        }
        return c19280010Od.LIZIZ;
    }

    @Override // X.C10HT
    public final void loadMore() {
        if (this.C) {
            RV(null, null, AFLambdaS336S0000000_38.get$arr$(265), new ALambdaS922S0100000_38(this, 318));
            return;
        }
        BaseAdapter baseAdapter = this.n;
        if (!(baseAdapter instanceof C10GV) || baseAdapter == null) {
            return;
        }
        baseAdapter.LLLLLLLLLL();
        baseAdapter.setShowFooter(true);
        baseAdapter.LLLLLIL(getString(R.string.__res_0x7f116317));
    }

    @Override // X.C10HT
    public final void refreshData() {
        this.B = 0L;
        BaseAdapter baseAdapter = this.n;
        if (baseAdapter != null) {
            baseAdapter.clearData();
        }
        RV(new ALambdaS869S0100000_38(this, 212), new ALambdaS869S0100000_38(this, 213), AFLambdaS336S0000000_38.get$arr$(266), new ALambdaS922S0100000_38(this, 319));
    }

    public final void showError() {
        String str;
        if (!isEmpty()) {
            DmtStatusView dmtStatusView = this.f3891m;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
                return;
            }
            return;
        }
        if (this.r) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C566820M4v.LIZIZ("homepage_net_error_show", str, null, "collection", "follow");
        DmtStatusView dmtStatusView2 = this.f3891m;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showError();
        }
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
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.10H9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.showError();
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

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void W(User user) {
        super.W(user);
    }

    @Subscribe
    public final void onRefreshEvent(FavoriteFollowedFolderRefreshEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.z = true;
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

    @Override // X.C10HT
    public final void initView(View view) {
        super.initView(view);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && this.w && this.z) {
            this.z = false;
            tryRefreshList();
        }
    }

    @Override // X.C10HT
    public final void PV(DmtStatusView.Builder builder) {
        Context context;
        if (this.w && ProfileNetworkErrorUIOptExp.LIZ() && (context = getContext()) != null) {
            int i = C0XZV.LIZ;
            DuxVacantView duxVacantViewLIZJ = C0XZV.LIZJ(context, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), new ACListenerS50S0100000_13(this, 91));
            if (builder != null) {
                builder.setErrorView(duxVacantViewLIZJ);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantViewLIZJ, new FrameLayout.LayoutParams(-1, -2));
        }
        if (ProfileEmptyStatusUIOptExp.LIZ()) {
            Context context2 = getContext();
            if (context2 != null && builder != null) {
                int i2 = C0XZV.LIZ;
                String string = context2.getString(R.string.__res_0x7f116dc0);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = context2.getString(R.string.__res_0x7f116dbe);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                builder.LIZJ(C0XZV.LIZ(context2, string, string2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false), new ViewGroup.LayoutParams(-1, -2));
                return;
            }
            return;
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d446e, (ViewGroup) null);
        if (builder == null) {
            return;
        }
        builder.setEmptyView(viewInflate);
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener
    public final void Bf(boolean z, IProfileSubTabVisibleListener.VisibleChangeType changeType) {
        Bundle arguments;
        C19280010Od c19280010Od;
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        if (isViewValid() && IProfileSubTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE == changeType && z) {
            this.z = false;
            tryRefreshList();
        }
        if ((changeType == IProfileSubTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE || changeType == IProfileSubTabVisibleListener.VisibleChangeType.PARENT_TAB_SWITCH_CHANGE) && !z) {
            C19290610Sf c19290610SfLIZJ = C19287610Rb.LIZJ(this);
            if (c19290610SfLIZJ != null && (c19280010Od = c19290610SfLIZJ.LIZLLL) != null) {
                c19280010Od.LIZIZ = false;
            }
            if ((getActivity() instanceof ProfileIndividualCollectionActivity) && C19274310Ly.LIZ() && (arguments = getArguments()) != null) {
                arguments.putBoolean("collection_follow_folder_need_force_top", false);
            }
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32be, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public final void RV(Function0 function0, Function0 function02, Function0 function03, Function1 function1) {
        ?? EmptyList;
        if (this.A) {
            return;
        }
        this.A = true;
        ?? arrayList = new ArrayList();
        arrayList.addAll(CollectionsKt___CollectionsKt.toList((Set) FollowCollectFoldersDataCenter.LIZ.getValue()));
        BaseAdapter baseAdapter = this.n;
        if ((baseAdapter instanceof C10GV) && baseAdapter != null) {
            Collection collection = baseAdapter.mItems;
            if (collection != null) {
                EmptyList = new ArrayList();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Long id = ((FavoritesFolderInfo) it.next()).getId();
                    if (id != null) {
                        EmptyList.add(id);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.removeAll(EmptyList);
        }
        C415230G9u.LIZ("强插数据：" + arrayList + "  needForceTop=" + SV());
        Lazy lazy = FavoritesFolderApi.LIZ;
        Observable observableObserveOn = FavoritesFolderApi.LIZIZ().getFollowedFavoritesFolders(15, this.B, SV(), arrayList.toString()).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap((Function) FavoritesFolderApi.LIZIZ.getValue()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS115S0400000_38(this, (FavoritesFollowedListSubFragment) function03, (Function0<Unit>) function0, (Function0<Unit>) function1, (Function1<? super List<FavoritesFolderInfo>, Unit>) 3), 53), new AConsumerS125S0100000_38((Function1) new ALambdaS261S0300000_38(this, (FavoritesFollowedListSubFragment) function02, (Function0<Unit>) function03, (Function0<Unit>) 8), 53));
    }
}
