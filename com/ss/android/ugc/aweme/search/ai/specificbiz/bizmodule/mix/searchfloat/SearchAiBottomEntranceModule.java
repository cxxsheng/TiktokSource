package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat;

import X.C0Z4H;
import X.C0ZFB;
import X.C0ZHL;
import X.C0ZHW;
import X.C1165780gKj;
import X.C1191700h0X;
import X.C1191710h0Y;
import X.C854403Fj;
import X.C874120YAt;
import X.C898070Z4w;
import X.C898510Z6o;
import X.InterfaceC878920YTf;
import X.InterfaceC891850Ys0;
import X.InterfaceC899590ZAs;
import X.InterfaceC900300ZDl;
import Y.AObjectS159S0100000_21;
import Y.AObjectS164S0100000_26;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomEntranceModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomEntranceUiModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public class SearchAiBottomEntranceModule extends BaseModule implements InterfaceC878920YTf, InterfaceC900300ZDl {
    public C1191710h0Y d;
    public InterfaceC891850Ys0<C898510Z6o> e;

    public void L0(C1191700h0X model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC900300ZDl
    public final void LJJJJI() {
    }

    @Override // X.InterfaceC900300ZDl
    public final void LLLLLL() {
    }

    @Override // X.InterfaceC878920YTf
    public final void LLJI() throws JSONException {
        C1191710h0Y c1191710h0Y = this.d;
        if (c1191710h0Y != null) {
            c1191710h0Y.LIZIZ.rootView().setVisibility(8);
            c1191710h0Y.LIZJ.getUiManager().unbind(SearchAiBottomEntranceUiModule.class);
        }
    }

    public C1191710h0Y I0() {
        Object next;
        FrameLayout frameLayout;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null) {
            return null;
        }
        Iterator<T> it = c0zhlB0.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0ZHW) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0ZHW)) {
            next = null;
        }
        C0ZHW c0zhw = (C0ZHW) next;
        if (c0zhw == null || (frameLayout = c0zhw.e) == null) {
            return null;
        }
        return new C1191710h0Y(c0zhlB0.LIZ, frameLayout, c0zhlB0.LIZIZ);
    }

    @Override // X.InterfaceC878920YTf
    public final void LLLLLLLLL(C898510Z6o c898510Z6o) {
        if (!(c898510Z6o instanceof C898510Z6o)) {
            c898510Z6o = null;
        }
        K0(c898510Z6o, false);
    }

    public void J0(int i) {
        boolean z;
        QLiveData<Boolean> qLiveData;
        C1191710h0Y c1191710h0Y = this.d;
        if (c1191710h0Y != null) {
            if (i == C1165780gKj.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            SearchAiBottomVM searchAiBottomVM = (SearchAiBottomVM) c1191710h0Y.LJ.getValue();
            if (searchAiBottomVM != null && (qLiveData = searchAiBottomVM.a) != null) {
                qLiveData.postValue(Boolean.valueOf(z));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        AppBarLayout appBarLayoutLJIILL;
        RecyclerViewAbstract recyclerViewAbstractE;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0Z4H)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        C0Z4H c0z4h = (C0Z4H) next;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 119));
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 329));
        }
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC891850Ys0)) {
            next2 = null;
        }
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = (InterfaceC891850Ys0) next2;
        this.e = interfaceC891850Ys0;
        if (interfaceC891850Ys0 != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
            recyclerViewAbstractE.LJIILLIIL(new w() { // from class: X.0h0T
                @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
                public final void LIZ(int i) {
                    SearchAiBottomVM searchAiBottomVM;
                    QLiveData<Integer> qLiveData;
                    C1191710h0Y c1191710h0Y = this.LIZ.d;
                    if (c1191710h0Y != null && (searchAiBottomVM = (SearchAiBottomVM) c1191710h0Y.LJ.getValue()) != null && (qLiveData = searchAiBottomVM.c) != null) {
                        qLiveData.postValue(Integer.valueOf(i));
                    }
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
                public final void LIZIZ(int i, int i2) {
                    QLiveData<Unit> qLiveData;
                    C1191710h0Y c1191710h0Y = this.LIZ.d;
                    if (c1191710h0Y != null && c1191710h0Y.LIZLLL && i2 > 0) {
                        c1191710h0Y.LIZLLL = false;
                        SearchAiBottomVM searchAiBottomVM = (SearchAiBottomVM) c1191710h0Y.LJ.getValue();
                        if (searchAiBottomVM != null && (qLiveData = searchAiBottomVM.b) != null) {
                            qLiveData.postValue(null);
                        }
                    }
                }
            });
        }
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof InterfaceC899590ZAs) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (next3 instanceof InterfaceC899590ZAs) {
            obj = next3;
        }
        InterfaceC899590ZAs interfaceC899590ZAs = (InterfaceC899590ZAs) obj;
        if (interfaceC899590ZAs != null && (appBarLayoutLJIILL = interfaceC899590ZAs.LJIILL()) != null) {
            appBarLayoutLJIILL.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0h0U
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                    QLiveData<Unit> qLiveData;
                    C1191710h0Y c1191710h0Y = this.a.d;
                    if (c1191710h0Y != null) {
                        int i2 = -i;
                        if (c1191710h0Y.LIZLLL && i2 > 0) {
                            c1191710h0Y.LIZLLL = false;
                            SearchAiBottomVM searchAiBottomVM = (SearchAiBottomVM) c1191710h0Y.LJ.getValue();
                            if (searchAiBottomVM != null && (qLiveData = searchAiBottomVM.b) != null) {
                                qLiveData.postValue(null);
                            }
                        }
                    }
                }
            });
        }
        ((SearchTabStatusViewModel) ViewModelProviders.of(moduleContext.LIZJ).get(SearchTabStatusViewModel.class)).Zk1().observe(moduleContext.LIZIZ, new C854403Fj(new ALambdaS910S0100000_26(this, 331)));
    }

    public final void K0(C898510Z6o c898510Z6o, boolean z) {
        JsonObject businessConfigJson;
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        RecyclerViewAbstract recyclerViewAbstractE;
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        SearchAiBottomEntranceController.LIZ.getClass();
        if (!SearchAiBottomEntranceController.LIZIZ) {
            return;
        }
        if (c898510Z6o != null && (businessData = c898510Z6o.getBusinessData()) != null && businessData.isEmpty()) {
            return;
        }
        if (z && (c0zhlB0 = B0()) != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C0ZFB) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C0ZFB) {
                obj = next;
            }
            C0ZFB c0zfb = (C0ZFB) obj;
            if (c0zfb != null && c0zfb.LJLJI()) {
                return;
            }
        }
        if (c898510Z6o != null && (businessConfigJson = c898510Z6o.getBusinessConfigJson()) != null && (asJsonObject = businessConfigJson.getAsJsonObject(MiPushMessage.KEY_EXTRA)) != null && (asJsonObject2 = asJsonObject.getAsJsonObject("ai_summary_button")) != null) {
            final C1191700h0X c1191700h0X = (C1191700h0X) GsonProtectorUtils.fromJson(C898070Z4w.LIZ, (JsonElement) asJsonObject2, C1191700h0X.class);
            Intrinsics.checkNotNull(c1191700h0X);
            L0(c1191700h0X);
            final InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.e;
            if (interfaceC891850Ys0 != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
                recyclerViewAbstractE.LJIJI(new Runnable() { // from class: X.0h0V
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        Fragment fragment;
                        C0ZHL c0zhlB02 = this.a.B0();
                        if (c0zhlB02 != null && (fragment = c0zhlB02.LIZIZ) != null && fragment.getActivity() != null) {
                            InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys02 = interfaceC891850Ys0;
                            SearchAiBottomEntranceModule searchAiBottomEntranceModule = this.a;
                            C1191700h0X model = c1191700h0X;
                            if (C619602Nb.LIZIZ(interfaceC891850Ys02.LLZZZZ())) {
                                if (searchAiBottomEntranceModule.d == null) {
                                    searchAiBottomEntranceModule.d = searchAiBottomEntranceModule.I0();
                                }
                                C1191710h0Y c1191710h0Y = searchAiBottomEntranceModule.d;
                                if (c1191710h0Y != null) {
                                    Intrinsics.checkNotNull(model);
                                    Intrinsics.checkNotNullParameter(model, "model");
                                    c1191710h0Y.LIZLLL = true;
                                    SearchAiBottomEntranceUiModule searchAiBottomEntranceUiModule = c1191710h0Y.LIZJ;
                                    searchAiBottomEntranceUiModule.getUiManager().unbind(SearchAiBottomEntranceUiModule.class);
                                    searchAiBottomEntranceUiModule.getUiManager().bind(SearchAiBottomEntranceUiModule.class, model);
                                    c1191710h0Y.LIZIZ.rootView().setVisibility(0);
                                }
                            }
                        }
                    }
                });
            }
        }
    }
}
