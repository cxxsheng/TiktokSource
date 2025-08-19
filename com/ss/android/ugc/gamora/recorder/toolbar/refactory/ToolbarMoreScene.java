package com.ss.android.ugc.gamora.recorder.toolbar.refactory;

import X.C0RD6;
import X.C0RD9;
import X.C0RDA;
import X.C0RDB;
import X.C0RDD;
import X.C0RDJ;
import X.C2254908lk;
import X.C685450Qns;
import X.InterfaceC419010GOi;
import X.InterfaceC685160QnP;
import X.InterfaceC685340Qnh;
import Y.ACListenerS46S0100000_9;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.gamora.recorder.toolbar.refactory.ToolbarMoreScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ToolbarMoreScene extends Scene {
    public final ObjectContainer a;
    public final C0RDA b;
    public final InterfaceC685340Qnh c;
    public final Function0<Unit> d;
    public RecyclerView e;
    public C685450Qns f;
    public boolean g;
    public final C0RD9 h;
    public final Lazy i;

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        MutableLiveData mutableLiveDataBV;
        super.onDestroyView();
        this.b.fh((C0RDD) this.i.getValue());
        this.d.invoke();
        this.g = false;
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC685160QnP interfaceC685160QnP = (InterfaceC685160QnP) ((InterfaceC419010GOi) objLJII).B41(InterfaceC685160QnP.class);
        if (interfaceC685160QnP != null && (mutableLiveDataBV = interfaceC685160QnP.BV()) != null) {
            mutableLiveDataBV.removeObserver(this.h.LIZLLL);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.rjn);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireViewById, R.id.vqs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarHiddenRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireActivity(), 1, false));
        this.f = new C685450Qns(C0RD6.LIZ(this.b), this.c);
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarHiddenRecyclerView");
            recyclerView3 = null;
        }
        C685450Qns c685450Qns = this.f;
        if (c685450Qns == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c685450Qns = null;
        }
        recyclerView3.setAdapter(c685450Qns);
        C2254908lk c2254908lk = new C2254908lk(requireActivity());
        Drawable drawable = ContextCompat.getDrawable(requireActivity(), R.drawable.__res_0x7f08072e);
        Intrinsics.checkNotNull(drawable);
        c2254908lk.setDrawable(drawable);
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarHiddenRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.addItemDecoration(c2254908lk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById, new ACListenerS46S0100000_9(this, 59));
        this.g = true;
        ObjectContainerExtensionsKt.LIZIZ(this.a, InterfaceC685160QnP.class, new ALambdaS900S0100000_16(this, 1370));
        RecyclerView recyclerView5 = this.e;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarHiddenRecyclerView");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0RD8
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9;
                ToolbarMoreScene toolbarMoreScene = this.a;
                if (!toolbarMoreScene.g) {
                    return;
                }
                toolbarMoreScene.g = false;
                List<C0RDL> listLJI = toolbarMoreScene.h.LJI();
                ToolbarMoreScene toolbarMoreScene2 = this.a;
                for (C0RDL c0rdl : listLJI) {
                    C0RD9 c0rd9 = toolbarMoreScene2.h;
                    c0rd9.LJIIIZ(c0rdl, C13497059w.LIZIZ(c0rd9.LIZIZ));
                }
                ToolbarMoreScene toolbarMoreScene3 = this.a;
                int i10 = toolbarMoreScene3.h.LIZIZ;
                RecyclerView recyclerView6 = toolbarMoreScene3.e;
                if (recyclerView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarHiddenRecyclerView");
                    recyclerView6 = null;
                }
                int childCount = recyclerView6.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    RecyclerView recyclerView7 = toolbarMoreScene3.e;
                    if (recyclerView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarHiddenRecyclerView");
                        recyclerView7 = null;
                    }
                    Object objFindViewHolderForAdapterPosition = recyclerView7.findViewHolderForAdapterPosition(i11);
                    if (objFindViewHolderForAdapterPosition instanceof C0RDL) {
                        C0RDL c0rdl2 = (C0RDL) objFindViewHolderForAdapterPosition;
                        if (i10 != 0 && i10 == 270) {
                            i9 = 4;
                        } else {
                            i9 = 0;
                        }
                        c0rdl2.LLLJIL(i9);
                    }
                }
            }
        });
        this.b.ch((C0RDD) this.i.getValue());
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d444d, container, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams());
        marginLayoutParams.topMargin = AVScreenAdaptPresenter.LIZ.LIZLLL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0RD9] */
    public ToolbarMoreScene(ObjectContainer diContainer, C0RDA toolbarManager, C0RDB toolBarApi, Function0 onHide) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(toolbarManager, "toolbarManager");
        Intrinsics.checkNotNullParameter(toolBarApi, "toolBarApi");
        Intrinsics.checkNotNullParameter(onHide, "onHide");
        this.a = diContainer;
        this.b = toolbarManager;
        this.c = toolBarApi;
        this.d = onHide;
        this.g = true;
        this.h = new C0RDJ() { // from class: X.0RD9
            @Override // X.C0RDH
            public final List<C0RDL> LJI() {
                ArrayList arrayList = new ArrayList();
                RecyclerView recyclerView = this.LJFF.e;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarHiddenRecyclerView");
                    recyclerView = null;
                }
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    RecyclerView recyclerView2 = this.LJFF.e;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarHiddenRecyclerView");
                        recyclerView2 = null;
                    }
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(i);
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C0RDL) {
                        arrayList.add(viewHolderFindViewHolderForAdapterPosition);
                    }
                }
                return arrayList;
            }

            @Override // X.C0RDH
            public final void LJ(int i) {
                C685450Qns c685450Qns = this.LJFF.f;
                if (c685450Qns == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c685450Qns = null;
                }
                c685450Qns.c = i;
            }
        };
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1288));
    }
}
