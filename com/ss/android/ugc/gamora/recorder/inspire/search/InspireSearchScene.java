package com.ss.android.ugc.gamora.recorder.inspire.search;

import X.AnonymousClass0452;
import X.C046M;
import X.C0GR3;
import X.C0GX3;
import X.C1223780hqH;
import X.C1373670lk2;
import X.C1797050wku;
import X.C290770BLc;
import X.C308050Bvc;
import X.C423870Gcw;
import X.C424130GdM;
import X.C424490Gdw;
import X.C424530Ge0;
import X.C424540Ge1;
import X.C424560Ge3;
import X.C424570Ge4;
import X.C424580Ge5;
import X.C424590Ge6;
import X.C424620Ge9;
import X.InterfaceC1223800hqJ;
import X.InterfaceC1797070wkw;
import X.InterfaceC383470Ety;
import X.InterfaceC420390GTq;
import X.InterfaceC424300Gdd;
import X.InterfaceC680210QfQ;
import X.InterfaceC688550Qss;
import Y.ATListenerS618S0100000_9;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.setting.AigcUgcFusionInspireCardUiOptimize;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher;
import com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchHistoryOperation;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class InspireSearchScene extends UIScene<C424620Ge9, C424490Gdw> implements InterfaceC680210QfQ {
    public TextView A;
    public RecyclerView B;
    public boolean C;
    public final C424590Ge6 D;
    public final Lazy E;
    public final Lazy F;
    public final C308050Bvc G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final C1797050wku f14011J;
    public volatile boolean K;
    public final C1223780hqH L;
    public final List<Integer> M;
    public final C424130GdM N;
    public final ObjectContainer a;
    public final ShortVideoContext b;
    public final InspireRVFetcher c;
    public final InspireCategory d;
    public final Function1<Class<? extends InterfaceC383470Ety>, InterfaceC383470Ety> e;
    public final InterfaceC420390GTq f;
    public final InterfaceC424300Gdd g;
    public FrameLayout h;
    public FrameLayout i;
    public FrameLayout j;
    public LinearLayout k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public EditText f14012m;
    public ImageView n;
    public TextView o;
    public ImageView p;
    public LinearLayout q;
    public TextView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public InspireSearchFlowLayout f14013t;
    public RecyclerView u;
    public DmtStatusView v;
    public LinearLayout w;
    public TextView x;
    public LinearLayout y;
    public LinearLayout z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InspireVideoCoverController LLJJIJIL() {
        return (InspireVideoCoverController) this.I.getValue();
    }

    public final InspireRVAdapter LLJJJ() {
        return (InspireRVAdapter) this.H.getValue();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        InspireVideoCoverController inspireVideoCoverControllerLLJJIJIL = LLJJIJIL();
        if (inspireVideoCoverControllerLLJJIJIL != null) {
            inspireVideoCoverControllerLLJJIJIL.LJI();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        InspireVideoCoverController inspireVideoCoverControllerLLJJIJIL = LLJJIJIL();
        if (inspireVideoCoverControllerLLJJIJIL != null) {
            inspireVideoCoverControllerLLJJIJIL.LIZLLL("scene_on_pause");
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        ((ArrayList) this.M).clear();
        InspireVideoCoverController inspireVideoCoverControllerLLJJIJIL = LLJJIJIL();
        if (inspireVideoCoverControllerLLJJIJIL != null) {
            inspireVideoCoverControllerLLJJIJIL.LIZLLL("scene_on_stop");
        }
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        String name;
        super.onResume();
        if (getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene.onResume.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C424620Ge9) obj).LIZJ;
            }
        }).getValue() == InspireSearchPageStatus.SEARCH_MIDDLE_PAGE) {
            InspireCategory inspireCategoryT71 = this.g.t71();
            if (inspireCategoryT71 == null || (name = inspireCategoryT71.getName()) == null) {
                name = "";
            }
            List tagList = (List) getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene.onResume.2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C424620Ge9) obj).LJI;
                }
            }).getValue();
            Intrinsics.checkNotNullParameter(tagList, "tagList");
            if (!tagList.isEmpty()) {
                CreativeMonitorExperiment.LJII("show_history_search_tag", new ALambdaS130S1100000_4(name, (String) tagList, (List<String>) 30));
            }
        }
    }

    public final void LLJLLL(boolean z) {
        DmtStatusView dmtStatusView = null;
        if (z) {
            DmtStatusView dmtStatusView2 = this.v;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("svLoadingView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showLoading();
            return;
        }
        DmtStatusView dmtStatusView3 = this.v;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("svLoadingView");
        } else {
            dmtStatusView = dmtStatusView3;
        }
        dmtStatusView.reset();
    }

    public final void LLJLLIL(boolean z) {
        EditText editText = this.f14012m;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        Object systemService = editText.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (z) {
            EditText editText3 = this.f14012m;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            } else {
                editText2 = editText3;
            }
            inputMethodManager.showSoftInput(editText2, 2);
            return;
        }
        EditText editText4 = this.f14012m;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
        } else {
            editText2 = editText4;
        }
        inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
    }

    public final void LLLFF(boolean z) {
        EditText editText = null;
        if (z) {
            EditText editText2 = this.f14012m;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            } else {
                editText = editText2;
            }
            editText.requestFocus();
            LLJLLIL(true);
            LLL(false);
            return;
        }
        EditText editText3 = this.f14012m;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
        } else {
            editText = editText3;
        }
        editText.clearFocus();
        LLJLLIL(false);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0GX3 c0gx3;
        C0GX3 c0gx32;
        super.onActivityCreated(bundle);
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx32 = (C0GX3) componentCallbacks2RequireActivity) != null) {
                c0gx32.LJJLIL(this.D);
                return;
            }
            return;
        }
        Object objLJII = this.a.LJII(null, InterfaceC688550Qss.class);
        if (!(objLJII instanceof C0GX3) || (c0gx3 = (C0GX3) objLJII) == null) {
            return;
        }
        c0gx3.LJJLIL(this.D);
    }

    public final void LLJJIJIIJIL(String str) {
        EditText editText = this.f14012m;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        String string = editText.getText().toString();
        if (StringsKt__StringsKt.isBlank(string) && getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene$doSearch$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C424620Ge9) obj).LIZJ;
            }
        }).getValue() == InspireSearchPageStatus.SEARCH_MIDDLE_PAGE) {
            EditText editText3 = this.f14012m;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            } else {
                editText2 = editText3;
            }
            editText2.setText("");
            return;
        }
        LLLFF(false);
        LLL(false);
        getUiActions().LIZJ.invoke(InspireSearchHistoryOperation.ADD, CollectionsKt__CollectionsJVMKt.listOf(string));
        getUiActions().LIZIZ.invoke(InspireSearchPageStatus.SEARCH_LOADING_PAGE);
        this.K = true;
        this.c.LIZ(this.d, LLJJJ(), true, string, str);
    }

    public final void LLJJJIL(boolean z) {
        RecyclerView recyclerView = null;
        if (z) {
            ImageView imageView = this.n;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivClear");
                imageView = null;
            }
            imageView.setVisibility(0);
            TextView textView = this.o;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
                textView = null;
            }
            Context contextRequireSceneContext = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            textView.setTextColor(C423870Gcw.LIZJ(R.attr.__res_0x7f04072a, contextRequireSceneContext));
            RecyclerView recyclerView2 = this.u;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvSugList");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setVisibility(0);
            return;
        }
        ImageView imageView2 = this.n;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClear");
            imageView2 = null;
        }
        imageView2.setVisibility(8);
        TextView textView2 = this.o;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
            textView2 = null;
        }
        Context contextRequireSceneContext2 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
        textView2.setTextColor(C423870Gcw.LIZJ(R.attr.__res_0x7f040729, contextRequireSceneContext2));
        RecyclerView recyclerView3 = this.u;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSugList");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.setVisibility(8);
    }

    public final void LLJJL(boolean z) {
        View view = null;
        if (z) {
            RecyclerView recyclerView = this.B;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
                recyclerView = null;
            }
            recyclerView.setVisibility(8);
            LinearLayout linearLayout = this.w;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llErrorView");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            LinearLayout linearLayout2 = this.z;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTimeOutView");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(8);
            LinearLayout linearLayout3 = this.y;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llEmptyView");
            } else {
                view = linearLayout3;
            }
            view.setVisibility(0);
            return;
        }
        LinearLayout linearLayout4 = this.y;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llEmptyView");
            linearLayout4 = null;
        }
        linearLayout4.setVisibility(8);
        RecyclerView recyclerView2 = this.B;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
        } else {
            view = recyclerView2;
        }
        view.setVisibility(0);
    }

    public final void LLJLIL(boolean z) {
        View view = null;
        if (z) {
            RecyclerView recyclerView = this.B;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
                recyclerView = null;
            }
            recyclerView.setVisibility(8);
            LinearLayout linearLayout = this.y;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llEmptyView");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            LinearLayout linearLayout2 = this.z;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTimeOutView");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(8);
            LinearLayout linearLayout3 = this.w;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llErrorView");
            } else {
                view = linearLayout3;
            }
            view.setVisibility(0);
            return;
        }
        LinearLayout linearLayout4 = this.w;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llErrorView");
            linearLayout4 = null;
        }
        linearLayout4.setVisibility(8);
        RecyclerView recyclerView2 = this.B;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
        } else {
            view = recyclerView2;
        }
        view.setVisibility(0);
    }

    public final void LLJZIJLIL(boolean z) {
        View view = null;
        if (z) {
            RecyclerView recyclerView = this.B;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
                recyclerView = null;
            }
            recyclerView.setVisibility(8);
            LinearLayout linearLayout = this.w;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llErrorView");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            LinearLayout linearLayout2 = this.y;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llEmptyView");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(8);
            LinearLayout linearLayout3 = this.z;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTimeOutView");
            } else {
                view = linearLayout3;
            }
            view.setVisibility(0);
            return;
        }
        LinearLayout linearLayout4 = this.z;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llTimeOutView");
            linearLayout4 = null;
        }
        linearLayout4.setVisibility(8);
        RecyclerView recyclerView2 = this.B;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
        } else {
            view = recyclerView2;
        }
        view.setVisibility(0);
    }

    public final void LLL(boolean z) {
        C046M c046m;
        C046M c046m2;
        if (z) {
            ImageView imageView = this.p;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivHistoryEdit");
                imageView = null;
            }
            imageView.setVisibility(8);
            LinearLayout linearLayout = this.q;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llHistoryEdit");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            InspireSearchFlowLayout inspireSearchFlowLayout = this.f14013t;
            if (inspireSearchFlowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flHistoryList");
                inspireSearchFlowLayout = null;
            }
            inspireSearchFlowLayout.setEditingMode(true);
            InspireSearchFlowLayout inspireSearchFlowLayout2 = this.f14013t;
            if (inspireSearchFlowLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flHistoryList");
                inspireSearchFlowLayout2 = null;
            }
            Iterator<View> it = new C424560Ge3(inspireSearchFlowLayout2).iterator();
            while (true) {
                C424530Ge0 c424530Ge0 = (C424530Ge0) it;
                if (c424530Ge0.hasNext()) {
                    View view = (View) c424530Ge0.next();
                    if ((view instanceof C046M) && (c046m2 = (C046M) view) != null) {
                        c046m2.setIconVisibility(0);
                    }
                } else {
                    this.C = true;
                    LLLFF(false);
                    return;
                }
            }
        } else {
            ImageView imageView2 = this.p;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivHistoryEdit");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
            LinearLayout linearLayout2 = this.q;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llHistoryEdit");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(8);
            InspireSearchFlowLayout inspireSearchFlowLayout3 = this.f14013t;
            if (inspireSearchFlowLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flHistoryList");
                inspireSearchFlowLayout3 = null;
            }
            inspireSearchFlowLayout3.setEditingMode(false);
            InspireSearchFlowLayout inspireSearchFlowLayout4 = this.f14013t;
            if (inspireSearchFlowLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flHistoryList");
                inspireSearchFlowLayout4 = null;
            }
            Iterator<View> it2 = new C424570Ge4(inspireSearchFlowLayout4).iterator();
            while (true) {
                C424540Ge1 c424540Ge1 = (C424540Ge1) it2;
                if (c424540Ge1.hasNext()) {
                    View view2 = (View) c424540Ge1.next();
                    if ((view2 instanceof C046M) && (c046m = (C046M) view2) != null) {
                        c046m.setIconVisibility(8);
                    }
                } else {
                    this.C = false;
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.xcg);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.h = (FrameLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.xbv);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.i = (FrameLayout) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id.xfn);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.j = (FrameLayout) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.pq4);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.k = (LinearLayout) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.l = (ImageView) viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.iy8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.f14012m = (EditText) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.jg7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.n = (ImageView) viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.x9v);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.o = (TextView) viewRequireViewById8;
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.ka__res_0x7f0a4648), "requireViewById(...)");
        View viewRequireViewById9 = requireViewById(R.id.m5j);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.p = (ImageView) viewRequireViewById9;
        View viewRequireViewById10 = requireViewById(R.id.pj2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.q = (LinearLayout) viewRequireViewById10;
        View viewRequireViewById11 = requireViewById(R.id._2fi_res_0x7f0ab8e7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        this.r = (TextView) viewRequireViewById11;
        View viewRequireViewById12 = requireViewById(R.id._2fj_res_0x7f0ab8e8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById12, "requireViewById(...)");
        this.s = (TextView) viewRequireViewById12;
        View viewRequireViewById13 = requireViewById(R.id.i0d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById13, "requireViewById(...)");
        this.f14013t = (InspireSearchFlowLayout) viewRequireViewById13;
        View viewRequireViewById14 = requireViewById(R.id.wqn);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById14, "requireViewById(...)");
        this.u = (RecyclerView) viewRequireViewById14;
        View viewRequireViewById15 = requireViewById(R.id.zk0);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById15, "requireViewById(...)");
        this.v = (DmtStatusView) viewRequireViewById15;
        View viewRequireViewById16 = requireViewById(R.id.wpu);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById16, "requireViewById(...)");
        this.B = (RecyclerView) viewRequireViewById16;
        View viewRequireViewById17 = requireViewById(R.id.phv);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById17, "requireViewById(...)");
        this.w = (LinearLayout) viewRequireViewById17;
        View viewRequireViewById18 = requireViewById(R.id._19w_res_0x7f0ab763);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById18, "requireViewById(...)");
        this.x = (TextView) viewRequireViewById18;
        View viewRequireViewById19 = requireViewById(R.id.php);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById19, "requireViewById(...)");
        this.y = (LinearLayout) viewRequireViewById19;
        View viewRequireViewById20 = requireViewById(R.id.pt0);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById20, "requireViewById(...)");
        this.z = (LinearLayout) viewRequireViewById20;
        View viewRequireViewById21 = requireViewById(R.id._3e0_res_0x7f0abf20);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById21, "requireViewById(...)");
        this.A = (TextView) viewRequireViewById21;
        ImageView imageView = this.l;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView = null;
        }
        C1373670lk2.LJ(imageView, 300, new ALambdaS840S0100000_9(this, 599));
        final EditText editText = this.f14012m;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        editText.setFilters(new InputFilter[]{this.G});
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene$initView$2$1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                if (!z) {
                    return;
                }
                EditText editText2 = this.a.f14012m;
                RecyclerView recyclerView = null;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSearch");
                    editText2 = null;
                }
                Editable text = editText2.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() == 0) {
                    RecyclerView recyclerView2 = this.a.u;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvSugList");
                    } else {
                        recyclerView = recyclerView2;
                    }
                    recyclerView.setVisibility(8);
                }
                Object value = this.a.getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene$initView$2$1.1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C424620Ge9) obj).LIZJ;
                    }
                }).getValue();
                InspireSearchPageStatus inspireSearchPageStatus = InspireSearchPageStatus.SEARCH_MIDDLE_PAGE;
                if (value != inspireSearchPageStatus) {
                    this.a.getUiActions().LIZIZ.invoke(inspireSearchPageStatus);
                }
            }
        });
        editText.addTextChangedListener((C424580Ge5) this.F.getValue());
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0Ge8
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                if (i == 3) {
                    this.a.LLJJIJIIJIL("search_btn_click");
                    return true;
                }
                return false;
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(editText, new OnApplyWindowInsetsListener() { // from class: X.0zM3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat insets) {
                Intrinsics.checkNotNullParameter(view2, "<unused var>");
                Intrinsics.checkNotNullParameter(insets, "insets");
                Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.ime());
                Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
                boolean zIsVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
                editText.setCursorVisible(zIsVisible);
                C1882950yzS c1882950yzS = new ToolsLogBusiness() { // from class: X.0yzS
                };
                StringBuilder sb = StringBuilderCache.get();
                sb.append("imeVisible:");
                sb.append(zIsVisible);
                sb.append(" imeInset:");
                sb.append(insets2);
                ToolsLogUtil.d(c1882950yzS, StringBuilderCache.release(sb));
                return insets;
            }
        });
        ImageView imageView2 = this.n;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClear");
            imageView2 = null;
        }
        C1373670lk2.LJ(imageView2, 300, new ALambdaS840S0100000_9(this, 600));
        TextView textView2 = this.o;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
            textView2 = null;
        }
        C1373670lk2.LJ(textView2, 300, new ALambdaS840S0100000_9(this, 601));
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchMiddlePageContainer");
            frameLayout = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new ATListenerS618S0100000_9(this, 3));
        ImageView imageView3 = this.p;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivHistoryEdit");
            imageView3 = null;
        }
        C1373670lk2.LJ(imageView3, 300, new ALambdaS840S0100000_9(this, 602));
        TextView textView3 = this.r;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHistoryDeleteAll");
            textView3 = null;
        }
        C1373670lk2.LJ(textView3, 300, new ALambdaS840S0100000_9(this, 603));
        TextView textView4 = this.s;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHistoryFinish");
            textView4 = null;
        }
        C1373670lk2.LJ(textView4, 300, new ALambdaS840S0100000_9(this, 604));
        InspireSearchFlowLayout inspireSearchFlowLayout = this.f14013t;
        if (inspireSearchFlowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flHistoryList");
            inspireSearchFlowLayout = null;
        }
        inspireSearchFlowLayout.setOnExceedMaxRowsListener(new AnonymousClass0452() { // from class: X.0Gdx
            @Override // X.AnonymousClass0452
            public final void LIZ(List<View> list) {
                if (list.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Intrinsics.checkNotNull(list);
                for (View view2 : list) {
                    if (view2 instanceof C046M) {
                        arrayList.add(((C046M) view2).getText());
                    }
                }
                this.LIZ.getUiActions().LIZJ.invoke(InspireSearchHistoryOperation.DELETE, arrayList);
            }
        });
        RecyclerView recyclerView = this.u;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSugList");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireSceneContext()));
        RecyclerView recyclerView2 = this.u;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSugList");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter((RecyclerView.Adapter) this.E.getValue());
        RecyclerView recyclerView3 = this.u;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSugList");
            recyclerView3 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView3, new ATListenerS618S0100000_9(this, 2));
        DmtStatusView dmtStatusView = this.v;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("svLoadingView");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(requireSceneContext()));
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        RecyclerView recyclerView4 = this.B;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
            recyclerView4 = null;
        }
        recyclerView4.setLayoutManager(staggeredGridLayoutManager);
        RecyclerView recyclerView5 = this.B;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
            recyclerView5 = null;
        }
        InspireRVAdapter inspireRVAdapterLLJJJ = LLJJJ();
        inspireRVAdapterLLJJJ.LLLLJI(new ALambdaS893S0100000_9(this, 1161));
        inspireRVAdapterLLJJJ.f = new ALambdaS585S0200000_9(this, inspireRVAdapterLLJJJ, 22);
        inspireRVAdapterLLJJJ.e = new ALambdaS840S0100000_9(this, 594);
        inspireRVAdapterLLJJJ.h = new ALambdaS840S0100000_9(this, 595);
        inspireRVAdapterLLJJJ.i = new ALambdaS840S0100000_9(this, 596);
        inspireRVAdapterLLJJJ.k = new ALambdaS482S0200000_9(staggeredGridLayoutManager, this, 277);
        recyclerView5.setAdapter(inspireRVAdapterLLJJJ);
        if (AigcUgcFusionInspireCardUiOptimize.INSTANCE.enableOptimize()) {
            RecyclerView recyclerView6 = this.B;
            if (recyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
                recyclerView6 = null;
            }
            recyclerView6.addItemDecoration(new C290770BLc());
        }
        this.f.Ea0().LIZJ(this.d, LLJJJ());
        C1223780hqH c1223780hqH = this.L;
        RecyclerView recyclerView7 = this.B;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
            recyclerView7 = null;
        }
        c1223780hqH.LIZJ(recyclerView7, this.N);
        InspireVideoCoverController inspireVideoCoverControllerLLJJIJIL = LLJJIJIL();
        if (inspireVideoCoverControllerLLJJIJIL != null) {
            RecyclerView recyclerView8 = this.B;
            if (recyclerView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
                recyclerView8 = null;
            }
            inspireVideoCoverControllerLLJJIJIL.LJII(recyclerView8, this.f14011J);
        }
        TextView textView5 = this.x;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorBtn");
            textView5 = null;
        }
        C1373670lk2.LJ(textView5, 300, new ALambdaS840S0100000_9(this, 597));
        TextView textView6 = this.A;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTimeOutBtn");
        } else {
            textView = textView6;
        }
        C1373670lk2.LJ(textView, 300, new ALambdaS840S0100000_9(this, 598));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C424620Ge9) obj).LIZ);
            }
        }), new ALambdaS893S0100000_9(this, 1157));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene$initObservers$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C424620Ge9) obj).LIZIZ;
            }
        }), new ALambdaS893S0100000_9(this, 1158));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene$initObservers$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C424620Ge9) obj).LIZJ;
            }
        }), new ALambdaS893S0100000_9(this, 1159));
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene$initObservers$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C424620Ge9) obj).LIZLLL;
            }
        }, null, new ALambdaS893S0100000_9(this, 1160), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene$initObservers$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C424620Ge9) obj).LJ;
            }
        }, null, new ALambdaS893S0100000_9(this, 1153), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene$initObservers$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C424620Ge9) obj).LJFF;
            }
        }, null, new ALambdaS893S0100000_9(this, 1154), 2, null);
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene$initObservers$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C424620Ge9) obj).LJI;
            }
        }), new ALambdaS893S0100000_9(this, 1155));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene$initObservers$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C424620Ge9) obj).LJII;
            }
        }), new ALambdaS893S0100000_9(this, 1156));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        setTheme(R.style.__res_0x7f12049f);
        C423870Gcw.LIZIZ(new ALambdaS840S0100000_9(this, 605), new ALambdaS840S0100000_9(this, 606), true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e43, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0wku] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0GdM] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Ge6] */
    public InspireSearchScene(ObjectContainer diContainer, ShortVideoContext shortVideoContext, InspireRVFetcher fetcher, InspireCategory category, Function1<? super Class<? extends InterfaceC383470Ety>, ? extends InterfaceC383470Ety> apiProvider, InterfaceC420390GTq inspireLogicApi, InterfaceC424300Gdd inspireUIApi) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(apiProvider, "apiProvider");
        Intrinsics.checkNotNullParameter(inspireLogicApi, "inspireLogicApi");
        Intrinsics.checkNotNullParameter(inspireUIApi, "inspireUIApi");
        this.a = diContainer;
        this.b = shortVideoContext;
        this.c = fetcher;
        this.d = category;
        this.e = apiProvider;
        this.f = inspireLogicApi;
        this.g = inspireUIApi;
        this.D = new C0GR3() { // from class: X.0Ge6
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4 && this.a.isVisible()) {
                    this.a.getUiActions().LIZ.invoke();
                    return true;
                }
                return false;
            }
        };
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 614));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 615));
        this.G = C308050Bvc.a;
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 613));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 608));
        this.f14011J = new InterfaceC1797070wkw() { // from class: X.0wku
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ String getEncryptedLocalTime() {
                return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
                VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onAVBadInterlaced(Map map) {
                VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferEnd(int i) {
                VideoEngineCallback.CC.$default$onBufferEnd(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferStart(int i, int i2, int i3) {
                VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCompletion(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onCompletion(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onError(Error error) {
                VideoEngineCallback.CC.$default$onError(this, error);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
                VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameDraw(int i, Map map) {
                VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onInfoIdChanged(int i) {
                VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onPlaybackStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepared(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRenderStart(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRenderStart(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onSARChanged(int i, int i2) {
                VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStatusException(int i) {
                VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
                VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
                VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[PHI: r6
              0x001b: PHI (r6v1 X.0GdW) = (r6v0 X.0GdW), (r6v5 X.0GdW) binds: [B:3:0x0001, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1797070wkw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(int r5, X.C424230GdW r6) {
                /*
                    r4 = this;
                    r3 = 0
                    if (r6 != 0) goto L1b
                    com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene r0 = r4.a
                    androidx.recyclerview.widget.RecyclerView r0 = r0.B
                    if (r0 != 0) goto Lf
                    java.lang.String r0 = "rvResultList"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r0 = r3
                Lf:
                    androidx.recyclerview.widget.RecyclerView$ViewHolder r6 = r0.findViewHolderForAdapterPosition(r5)
                    boolean r0 = r6 instanceof X.C424230GdW
                    if (r0 == 0) goto L5a
                    X.0GdW r6 = (X.C424230GdW) r6
                    if (r6 == 0) goto L23
                L1b:
                    com.bytedance.lighten.loader.SmartImageView r1 = r6.b
                    if (r1 == 0) goto L23
                    r0 = 0
                    r1.setVisibility(r0)
                L23:
                    com.ss.android.ugc.aweme.log.ToolsLogBusiness$RecordInspire r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.RecordInspire.INSTANCE
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "外部回调[onItemStop]： position = "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = ", 停止播放 "
                    r1.append(r0)
                    if (r6 == 0) goto L41
                    android.widget.TextView r0 = r6.d
                    if (r0 == 0) goto L41
                    java.lang.CharSequence r3 = r0.getText()
                L41:
                    r1.append(r3)
                    java.lang.String r0 = ", 展示静态封面，holder = "
                    r1.append(r0)
                    int r0 = java.lang.System.identityHashCode(r6)
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "InspireVideoCoverController"
                    com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.d(r2, r0, r1)
                    return
                L5a:
                    r6 = r3
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1797050wku.LIZ(int, X.0GdW):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[PHI: r6
              0x001b: PHI (r6v1 X.0GdW) = (r6v0 X.0GdW), (r6v5 X.0GdW) binds: [B:3:0x0001, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1797070wkw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(int r5, X.C424230GdW r6) {
                /*
                    r4 = this;
                    r3 = 0
                    if (r6 != 0) goto L1b
                    com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene r0 = r4.a
                    androidx.recyclerview.widget.RecyclerView r0 = r0.B
                    if (r0 != 0) goto Lf
                    java.lang.String r0 = "rvResultList"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r0 = r3
                Lf:
                    androidx.recyclerview.widget.RecyclerView$ViewHolder r6 = r0.findViewHolderForAdapterPosition(r5)
                    boolean r0 = r6 instanceof X.C424230GdW
                    if (r0 == 0) goto L5f
                    X.0GdW r6 = (X.C424230GdW) r6
                    if (r6 == 0) goto L23
                L1b:
                    com.bytedance.lighten.loader.SmartImageView r1 = r6.b
                    if (r1 == 0) goto L23
                    r0 = 0
                    r1.setVisibility(r0)
                L23:
                    com.ss.android.ugc.aweme.log.ToolsLogBusiness$RecordInspire r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.RecordInspire.INSTANCE
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "外部回调[onPlayCompletion]： position = "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = ", 完成播放 "
                    r1.append(r0)
                    if (r6 == 0) goto L41
                    android.widget.TextView r0 = r6.d
                    if (r0 == 0) goto L41
                    java.lang.CharSequence r3 = r0.getText()
                L41:
                    r1.append(r3)
                    java.lang.String r0 = ", 展示静态封面，holder = "
                    r1.append(r0)
                    int r0 = java.lang.System.identityHashCode(r6)
                    r1.append(r0)
                    r0 = 41
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "InspireVideoCoverController"
                    com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.d(r2, r0, r1)
                    return
                L5f:
                    r6 = r3
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1797050wku.LIZJ(int, X.0GdW):void");
            }

            @Override // X.InterfaceC1797070wkw
            public final void LJ(int i, C424230GdW c424230GdW) {
                SmartImageView smartImageView;
                TextView textView;
                CharSequence text = null;
                if (c424230GdW == null) {
                    RecyclerView recyclerView = this.a.B;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvResultList");
                        recyclerView = null;
                    }
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C424230GdW) {
                        c424230GdW = (C424230GdW) viewHolderFindViewHolderForAdapterPosition;
                    } else {
                        c424230GdW = null;
                    }
                }
                ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("外部回调[onItemPlay]： position = ");
                sb.append(i);
                sb.append(", 播放 ");
                if (c424230GdW != null && (textView = c424230GdW.d) != null) {
                    text = textView.getText();
                }
                sb.append((Object) text);
                sb.append(", 静态封面隐藏，holder = ");
                sb.append(System.identityHashCode(c424230GdW));
                sb.append(' ');
                ToolsLogUtil.d(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb));
                if (c424230GdW != null && (smartImageView = c424230GdW.b) != null) {
                    smartImageView.setVisibility(4);
                }
            }
        };
        this.L = new C1223780hqH();
        this.M = new ArrayList();
        this.N = new InterfaceC1223800hqJ() { // from class: X.0GdM
            @Override // X.InterfaceC1223800hqJ
            public final void LIZJ(int i, boolean z) {
            }

            @Override // X.InterfaceC1223800hqJ
            public final void LIZIZ(int i) {
                ((ArrayList) this.LIZ.M).remove(Integer.valueOf(i));
            }

            @Override // X.InterfaceC1223800hqJ
            public final void LIZ(int i, boolean z) {
                MaterialDetail materialDetailLLLLLZL;
                if (((ArrayList) this.LIZ.M).contains(Integer.valueOf(i)) || !z || (materialDetailLLLLLZL = this.LIZ.LLJJJ().LLLLLZL(i)) == null) {
                    return;
                }
                this.LIZ.LLJJJ().LLLLZLL(this.LIZ.d, i, materialDetailLLLLLZL);
                ((ArrayList) this.LIZ.M).add(Integer.valueOf(i));
            }
        };
    }
}
