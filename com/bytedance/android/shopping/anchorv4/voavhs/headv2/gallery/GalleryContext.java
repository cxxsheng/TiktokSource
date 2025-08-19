package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery;

import X.C331280Crz;
import X.C332790CuQ;
import X.C332820CuT;
import X.InterfaceC332230CtW;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.shopping.anchorv4.containers.GalleryViewerParams;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GalleryContext {
    public final List<GalleryMediaModel> LIZ;
    public final List<C332790CuQ> LIZIZ;
    public final Context LIZJ;
    public final LifecycleOwner LIZLLL;
    public final GalleryViewModel LJ;
    public final C331280Crz LJFF;
    public final InterfaceC332230CtW LJI;
    public final GalleryLayerItemStateManager LJII;
    public final GalleryViewerParams LJIIIIZZ;
    public final PageFinder LJIIIZ;
    public final C332820CuT LJIIJ;
    public final Lazy LJIIJJI;

    public final boolean LIZ() {
        GalleryFromType fromType;
        InterfaceC332230CtW interfaceC332230CtW = this.LJI;
        if (interfaceC332230CtW != null) {
            fromType = interfaceC332230CtW.getFromType();
        } else {
            fromType = null;
        }
        if (fromType == GalleryFromType.Head) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        GalleryFromType fromType;
        InterfaceC332230CtW interfaceC332230CtW = this.LJI;
        if (interfaceC332230CtW != null) {
            fromType = interfaceC332230CtW.getFromType();
        } else {
            fromType = null;
        }
        if (fromType == GalleryFromType.MoreVideo) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GalleryContext(List<? extends GalleryMediaModel> list, List<C332790CuQ> list2, Context context, LifecycleOwner lifecycleOwner, GalleryViewModel viewModel, C331280Crz eventManager, InterfaceC332230CtW interfaceC332230CtW, GalleryLayerItemStateManager galleryLayerItemStateManager, GalleryViewerParams galleryViewerParams, PageFinder pageFinder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = context;
        this.LIZLLL = lifecycleOwner;
        this.LJ = viewModel;
        this.LJFF = eventManager;
        this.LJI = interfaceC332230CtW;
        this.LJII = galleryLayerItemStateManager;
        this.LJIIIIZZ = galleryViewerParams;
        this.LJIIIZ = pageFinder;
        eventManager.LIZLLL = this;
        this.LJIIJ = new C332820CuT();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 460));
    }
}
