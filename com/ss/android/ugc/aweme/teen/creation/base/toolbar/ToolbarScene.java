package com.ss.android.ugc.aweme.teen.creation.base.toolbar;

import X.C0SFH;
import X.C0SFM;
import X.C1032860csL;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC722110SEc;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ToolbarScene extends Scene implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C0SFH b;
    public RecyclerView c;
    public C1032860csL d;
    public final C680150QfK e;
    public final Lazy f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ToolbarScene.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/teen/creation/base/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.b.LIZJ((C0SFM) this.f.getValue());
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.vqr);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewRequireViewById;
        this.c = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireActivity(), 1, false));
        this.d = new C1032860csL(this.b.getItems());
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
            recyclerView3 = null;
        }
        C1032860csL c1032860csL = this.d;
        if (c1032860csL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarAdapter");
            c1032860csL = null;
        }
        recyclerView3.setAdapter(c1032860csL);
        final Activity activityRequireActivity = requireActivity();
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(activityRequireActivity) { // from class: X.08lj
            @Override // androidx.recyclerview.widget.DividerItemDecoration, androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView4, RecyclerView.State state) {
                super.getItemOffsets(rect, view, recyclerView4, state);
            }
        };
        Drawable drawable = ContextCompat.getDrawable(requireActivity(), R.drawable.__res_0x7f085d4e);
        Intrinsics.checkNotNull(drawable);
        dividerItemDecoration.setDrawable(drawable);
        RecyclerView recyclerView4 = this.c;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.addItemDecoration(dividerItemDecoration);
        ((InterfaceC722110SEc) this.e.getValue(this, g[0])).Ig().observe(this, new AObjectS287S0100000_17(this, 46));
        this.b.LIZIZ((C0SFM) this.f.getValue());
    }

    public ToolbarScene(ObjectContainer diContainer, C0SFH toolbarManager) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(toolbarManager, "toolbarManager");
        this.a = diContainer;
        this.b = toolbarManager;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC722110SEc.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 330));
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3602, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
