package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.AbstractC2345521Gkt;
import X.C2308241FGp;
import X.C2330211G3c;
import X.C2345151GkI;
import X.C2345271GkU;
import X.C389440F8p;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.live.api.commerce.event.ECInteractionStatusEvent;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.Toggle;
import com.bytedance.android.livesdk.livecommerce.promotionlist.module.LivePromotionListGroupModule;
import com.bytedance.android.livesdk.livecommerce.promotionlist.module.LivePromotionListTopModule;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.promotionlist.widget.LivePromotionListTopTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes48.dex */
public final class LivePromotionListRootPresenter extends AbstractC2345521Gkt {
    public ViewPager e;
    public LivePromotionListTopTabLayout f;
    public View g;
    public boolean h;
    public boolean i;
    public LivePromotionListViewModel j;
    public QUIManager k;
    public LivePromotionListGroupModule l;

    /* renamed from: m, reason: collision with root package name */
    public LivePromotionListRootPresenter$getOnPageChangeListener$1 f6845m;
    public Toggle n;

    @Override // X.AbstractC2345521Gkt, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() throws JSONException {
        LLJLIL();
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    public final void LLJLIL() throws JSONException {
        LivePromotionListRootPresenter$getOnPageChangeListener$1 livePromotionListRootPresenter$getOnPageChangeListener$1 = this.f6845m;
        if (livePromotionListRootPresenter$getOnPageChangeListener$1 != null) {
            ViewPager viewPager = this.e;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            viewPager.removeOnPageChangeListener(livePromotionListRootPresenter$getOnPageChangeListener$1);
        }
        this.f6845m = null;
        QUIManager qUIManager = this.k;
        if (qUIManager != null) {
            qUIManager.unbind(LivePromotionListGroupModule.class);
        }
        this.k = null;
        LivePromotionListViewModel livePromotionListViewModel = this.j;
        if (livePromotionListViewModel != null) {
            livePromotionListViewModel.onCleared();
        }
        this.j = null;
        LLJJL().f6848X = null;
        this.l = null;
        this.i = false;
        this.h = false;
        this.n = null;
    }

    @Override // X.AbstractC2345521Gkt
    public final void LLJL() {
        this.e = (ViewPager) getQuery().find(R.id._418_res_0x7f0ac917).view();
        this.f = (LivePromotionListTopTabLayout) getQuery().find(R.id._0rp_res_0x7f0aae2d).view();
        LifecycleOwner lifecycleOwnerLifecycleOwnerSafe = ECQuickUtilKt.lifecycleOwnerSafe(getQContext());
        C2308241FGp.LIZ(LLJJL(), lifecycleOwnerLifecycleOwnerSafe, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListRootPresenter$init$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2345151GkI) obj).LJIIIIZZ;
            }
        }, new LivePromotionListRootPresenter$init$2(this));
        C2330211G3c.LIZJ(LLJJL(), lifecycleOwnerLifecycleOwnerSafe, Reflection.getOrCreateKotlinClass(C2345271GkU.class), new ALambdaS935S0100000_51(this, 81));
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View LLJLLL() {
        QUIManager qUIManager;
        QUIManager qUIManager2 = this.k;
        if (qUIManager2 != null) {
            return qUIManager2.rootView();
        }
        Context context = getQContext().context();
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3475, (ViewGroup) view, false);
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment != 0) {
            if (this.k == null) {
                this.k = new QUIManager();
            }
            if (this.l == null) {
                this.l = new LivePromotionListGroupModule(viewInflate, fragment, "live_list_second_view_model", true);
            }
            if (this.j == null) {
                ViewModelStore viewModelStore = fragment.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
                LivePromotionListViewModel livePromotionListViewModel = (LivePromotionListViewModel) new ViewModelProvider(viewModelStore, ((QViewModelOwner) fragment).getFactory(), C389440F8p.LIZIZ).get("live_list_second_view_model", LivePromotionListViewModel.class);
                this.j = livePromotionListViewModel;
                if (livePromotionListViewModel != null) {
                    livePromotionListViewModel.W = new ALambdaS882S0100000_51(this, 95);
                }
                LLJJL().f6848X = this.j;
            }
            LivePromotionListGroupModule livePromotionListGroupModule = this.l;
            if (livePromotionListGroupModule != null && (qUIManager = this.k) != null) {
                Context contextRequireContext = fragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                qUIManager.init((QUIModule) livePromotionListGroupModule, contextRequireContext, true);
            }
            QUIManager qUIManager3 = this.k;
            if (qUIManager3 != null) {
                qUIManager3.setFragment(fragment);
            }
            LivePromotionListViewModel livePromotionListViewModel2 = this.j;
            if (livePromotionListViewModel2 != null) {
                livePromotionListViewModel2.F = true;
                livePromotionListViewModel2.G = false;
            }
        }
        return viewInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListRootPresenter(Fragment fragment) {
        super(fragment, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final void LLJLILLLLZIIL(boolean z) throws JSONException {
        boolean z2;
        if (z && !LLJJL().bl1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        LLJJL().F = !z2;
        if (z2) {
            getQContext().getUiManager().bind(LivePromotionListTopModule.class, null);
            getQContext().getUiManager().setVisibility(LivePromotionListTopModule.class, 0);
        } else {
            getQContext().getUiManager().unbind(LivePromotionListTopModule.class);
            getQContext().getUiManager().setVisibility(LivePromotionListTopModule.class, 8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveTopFragmentStatusChanged(ECInteractionStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.h) {
            LivePromotionListTopTabLayout livePromotionListTopTabLayout = this.f;
            LivePromotionListTopTabLayout livePromotionListTopTabLayout2 = null;
            if (livePromotionListTopTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                livePromotionListTopTabLayout = null;
            }
            if (livePromotionListTopTabLayout.getVisibility() == 0) {
                ECInteractionStatusEvent.Status status = event.getStatus();
                if (Intrinsics.areEqual(status, ECInteractionStatusEvent.Status.Show.INSTANCE)) {
                    LivePromotionListTopTabLayout livePromotionListTopTabLayout3 = this.f;
                    if (livePromotionListTopTabLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    } else {
                        livePromotionListTopTabLayout2 = livePromotionListTopTabLayout3;
                    }
                    livePromotionListTopTabLayout2.setAlpha(1.0f);
                    return;
                }
                if (Intrinsics.areEqual(status, ECInteractionStatusEvent.Status.Hide.INSTANCE)) {
                    LivePromotionListTopTabLayout livePromotionListTopTabLayout4 = this.f;
                    if (livePromotionListTopTabLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    } else {
                        livePromotionListTopTabLayout2 = livePromotionListTopTabLayout4;
                    }
                    livePromotionListTopTabLayout2.setAlpha(0.0f);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}
