package com.ss.android.ugc.gamora.recorder.toolbar.refactory;

import X.C0RD6;
import X.C0RD7;
import X.C0RDA;
import X.C0RDB;
import X.C0RDD;
import X.C0RDJ;
import X.C2254908lk;
import X.C423810Gcq;
import X.C685330Qng;
import X.C685450Qns;
import X.C694510R5y;
import X.C705340Rer;
import X.InterfaceC419010GOi;
import X.InterfaceC685160QnP;
import X.InterfaceC685340Qnh;
import Y.AComparatorS799S0100000_16;
import Y.AObjectS282S0100000_9;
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
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ToolbarScene extends Scene {
    public final ObjectContainer a;
    public final C0RDA b;
    public final C705340Rer<Boolean> c;
    public final MutableLiveData<Unit> d;
    public final InterfaceC685340Qnh e;
    public RecyclerView f;
    public C685450Qns g;
    public final int h;
    public final C0RD7 i;
    public final Lazy j;

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        MutableLiveData mutableLiveDataBV;
        super.onDestroyView();
        this.b.fh((C0RDD) this.j.getValue());
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC685160QnP interfaceC685160QnP = (InterfaceC685160QnP) ((InterfaceC419010GOi) objLJII).B41(InterfaceC685160QnP.class);
        if (interfaceC685160QnP != null && (mutableLiveDataBV = interfaceC685160QnP.BV()) != null) {
            mutableLiveDataBV.removeObserver(this.i.LIZLLL);
        }
    }

    public final List<C685330Qng> LLJJIJIIJIL() {
        int i;
        List<C685330Qng> items = this.b.getItems();
        int iBh = this.b.bh();
        C685330Qng c685330QngEh = this.b.eh();
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (((C685330Qng) obj).s) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() <= iBh) {
            Collections.sort(arrayList, new AComparatorS799S0100000_16((Function2) AFLambdaS429S0000000_16.get$arr$(34), 4));
            return C0RD6.LIZIZ(iBh, arrayList);
        }
        if (c685330QngEh != null) {
            i = 1;
        } else {
            i = 0;
        }
        List<C685330Qng> listLIZIZ = C0RD6.LIZIZ(iBh - i, FamiliarRecordPageUtil.LJFF(iBh, arrayList));
        if (c685330QngEh == null) {
            return listLIZIZ;
        }
        ((ArrayList) listLIZIZ).add(c685330QngEh);
        return listLIZIZ;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.vqr);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewRequireViewById;
        this.f = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireActivity(), 1, false));
        this.g = new C685450Qns(LLJJIJIIJIL(), this.e);
        RecyclerView recyclerView3 = this.f;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
            recyclerView3 = null;
        }
        C685450Qns c685450Qns = this.g;
        if (c685450Qns == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarAdapter");
            c685450Qns = null;
        }
        recyclerView3.setAdapter(c685450Qns);
        C2254908lk c2254908lk = new C2254908lk(requireActivity());
        Drawable drawable = ContextCompat.getDrawable(requireActivity(), R.drawable.__res_0x7f08072e);
        Intrinsics.checkNotNull(drawable);
        c2254908lk.setDrawable(drawable);
        RecyclerView recyclerView4 = this.f;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.addItemDecoration(c2254908lk);
        this.c.observe(this, new AObjectS282S0100000_9(this, 65));
        ObjectContainerExtensionsKt.LIZIZ(this.a, InterfaceC685160QnP.class, new ALambdaS900S0100000_16(this, 1371));
        this.b.ch((C0RDD) this.j.getValue());
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4459, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0RD7] */
    public ToolbarScene(ObjectContainer diContainer, C0RDA toolbarManager, C694510R5y topMargin, MutableLiveData rotateFinished, C0RDB toolBarApi) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(toolbarManager, "toolbarManager");
        Intrinsics.checkNotNullParameter(topMargin, "topMargin");
        Intrinsics.checkNotNullParameter(rotateFinished, "rotateFinished");
        Intrinsics.checkNotNullParameter(toolBarApi, "toolBarApi");
        this.a = diContainer;
        this.b = toolbarManager;
        this.c = topMargin;
        this.d = rotateFinished;
        this.e = toolBarApi;
        this.h = C423810Gcq.LIZ(32.0d);
        this.i = new C0RDJ() { // from class: X.0RD7
            @Override // X.C0RDH
            public final void LJFF() {
                this.LJFF.d.setValue(Unit.INSTANCE);
            }

            @Override // X.C0RDH
            public final List<C0RDL> LJI() {
                ArrayList arrayList = new ArrayList();
                RecyclerView recyclerView = this.LJFF.f;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
                    recyclerView = null;
                }
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    RecyclerView recyclerView2 = this.LJFF.f;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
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
                C685450Qns c685450Qns = this.LJFF.g;
                if (c685450Qns == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarAdapter");
                    c685450Qns = null;
                }
                c685450Qns.c = i;
            }
        };
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1290));
    }
}
