package com.ss.android.ugc.aweme.search.components.filter;

import X.C083K;
import X.C0IQ4;
import X.C1098090eZY;
import X.C1181590gkE;
import X.C1186850gsi;
import X.C1186870gsk;
import X.C1187840guJ;
import X.C1188020gub;
import X.C895310Yxa;
import X.InterfaceC1184240goV;
import X.InterfaceC1186800gsd;
import X.InterfaceC1186810gse;
import Y.ACListenerS39S0200000_26;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.ToastInfo;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardDialog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes20.dex */
public final class FilterViewModel extends ViewModel {
    public static final /* synthetic */ int K = 0;
    public int A;
    public LinearLayout.LayoutParams B;
    public boolean C;
    public C1188020gub D;
    public int E;
    public String F;
    public boolean G;
    public final NextLiveData<List<RenderItem>> H;
    public final NextLiveData<C1098090eZY> I;

    /* renamed from: J, reason: collision with root package name */
    public final NextLiveData<C083K> f12088J;
    public SelectInfo a;
    public boolean b;
    public int c;
    public FilterBoard g;
    public GoodFilterBoardDialog h;
    public InterfaceC1186800gsd i;
    public View j;
    public InterfaceC1184240goV k;
    public WeakReference<DmtTextView> n;
    public InterfaceC1186810gse p;
    public List<String> q;
    public final MutableStateFlow<Boolean> r;
    public final StateFlow<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<String, Boolean> f12090t;
    public C1186870gsk u;
    public C1187840guJ v;
    public String w;
    public C1187840guJ x;
    public final C1186850gsi y;
    public RecyclerView z;
    public int d = 1;
    public List<? extends TabFeedModel> e = CollectionsKt__CollectionsKt.emptyList();
    public boolean f = true;
    public final SelectStatusHelper l = new SelectStatusHelper();

    /* renamed from: m, reason: collision with root package name */
    public final FilterComponentManager f12089m = new FilterComponentManager();
    public final HashMap<Class<?>, Object> o = new HashMap<>();

    public final void al1() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FilterViewModel$sendHideFilterBoardAction$1(this, null), 3, null);
    }

    public final void Yk1() {
        C1188020gub c1188020gub;
        this.a = null;
        if (C1181590gkE.LIZ && (c1188020gub = this.D) != null) {
            ((ArrayList) c1188020gub.a).clear();
        }
        this.u = new C1186870gsk(null, null, null, null, null, 63);
        FilterBoard filterBoard = this.g;
        if (filterBoard != null) {
            filterBoard.LIZ(false);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Yk1();
        this.g = null;
        this.j = null;
        this.p = null;
        this.o.clear();
        this.z = null;
        this.A = 0;
        this.B = null;
        GoodFilterBoardDialog goodFilterBoardDialog = this.h;
        if (goodFilterBoardDialog != null) {
            goodFilterBoardDialog.dismiss();
        }
        this.h = null;
    }

    public FilterViewModel() {
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.r = MutableStateFlow;
        this.s = FlowKt.asStateFlow(MutableStateFlow);
        this.f12090t = new HashMap<>();
        this.u = new C1186870gsk(null, null, null, null, null, 63);
        this.v = new C1187840guJ(null, null, null, null, null, 63);
        this.x = new C1187840guJ(null, null, null, null, null, 63);
        this.y = new C1186850gsi(0);
        this.H = new NextLiveData<>();
        this.I = new NextLiveData<>();
        this.f12088J = new NextLiveData<>();
    }

    public final void Zk1(boolean z) {
        FilterBoard filterBoard = this.g;
        if (filterBoard != null) {
            filterBoard.LIZ(z);
        }
    }

    public final void bl1(C1098090eZY data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (C0IQ4.LIZ()) {
            this.I.setValue(data);
        } else {
            this.I.postValue(data);
        }
    }

    public final void dl1(SearchNilInfo searchNilInfo, ToastInfo toastInfo, boolean z) {
        DmtTextView dmtTextView;
        String msg;
        Context applicationContext;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        Context applicationContext2;
        DmtTextView dmtTextView4;
        WeakReference<DmtTextView> weakReference = this.n;
        if (weakReference != null && (dmtTextView4 = weakReference.get()) != null) {
            dmtTextView4.setVisibility(0);
        }
        InterfaceC1186800gsd interfaceC1186800gsd = this.i;
        if (interfaceC1186800gsd != null && interfaceC1186800gsd.LIZIZ()) {
            return;
        }
        if (searchNilInfo != null) {
            InterfaceC1186800gsd interfaceC1186800gsd2 = this.i;
            if (interfaceC1186800gsd2 != null) {
                interfaceC1186800gsd2.LIZLLL(0.5f);
            }
            if (!z) {
                View view = this.j;
                if (view == null || (applicationContext2 = view.getContext()) == null) {
                    applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                }
                DmtToast.makeNeutralToast(applicationContext2, "暂无商品，换个条件试试吧").show();
            }
            WeakReference<DmtTextView> weakReference2 = this.n;
            if (weakReference2 != null && (dmtTextView3 = weakReference2.get()) != null) {
                dmtTextView3.setText(R.string.__res_0x7f11787c);
            }
            FilterBoard filterBoard = this.g;
            if (filterBoard != null) {
                filterBoard.setTranslationY(0.0f);
                return;
            }
            return;
        }
        InterfaceC1186800gsd interfaceC1186800gsd3 = this.i;
        if (interfaceC1186800gsd3 != null) {
            interfaceC1186800gsd3.LIZLLL(1.0f);
        }
        InterfaceC1186800gsd interfaceC1186800gsd4 = this.i;
        if (interfaceC1186800gsd4 != null && interfaceC1186800gsd4.LIZ()) {
            WeakReference<DmtTextView> weakReference3 = this.n;
            if (weakReference3 != null && (dmtTextView2 = weakReference3.get()) != null) {
                dmtTextView2.setText(R.string.__res_0x7f11787a);
            }
        } else {
            WeakReference<DmtTextView> weakReference4 = this.n;
            if (weakReference4 != null && (dmtTextView = weakReference4.get()) != null) {
                dmtTextView.setText(R.string.__res_0x7f11787b);
            }
        }
        if (toastInfo == null || (msg = toastInfo.getMsg()) == null || !(!StringsKt__StringsKt.isBlank(msg))) {
            return;
        }
        View view2 = this.j;
        if (view2 == null || (applicationContext = view2.getContext()) == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        DmtToast.makeNeutralToast(applicationContext, msg).show();
    }

    public final void cl1(View content, float f, ACListenerS39S0200000_26 aCListenerS39S0200000_26, Function0 function0) {
        Intrinsics.checkNotNullParameter(content, "content");
        FilterBoard filterBoard = this.g;
        if (filterBoard != null) {
            boolean z = true;
            if (!this.C) {
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ == null || !ecommerceServiceLIZIZ.fromPhotoSearch(content.getContext())) {
                    z = false;
                }
            }
            filterBoard.setFromCommodity(z);
        }
        FilterBoard filterBoard2 = this.g;
        if (filterBoard2 != null) {
            filterBoard2.setTheme(this.E);
        }
        FilterBoard filterBoard3 = this.g;
        if (filterBoard3 != null) {
            filterBoard3.LIZJ(content);
        }
        FilterBoard filterBoard4 = this.g;
        if (filterBoard4 != null) {
            filterBoard4.LIZLLL(f);
        }
        FilterBoard filterBoard5 = this.g;
        if (filterBoard5 != null) {
            filterBoard5.setOnClickHideListener(function0);
        }
        FilterBoard filterBoard6 = this.g;
        if (filterBoard6 != null) {
            filterBoard6.setOnHideListener(aCListenerS39S0200000_26);
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FilterViewModel$showFilterBoard$1(this, null), 3, null);
    }
}
