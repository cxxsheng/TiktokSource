package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape;

import X.AbstractC1071370dsS;
import X.C1071640dst;
import X.C1663080tGp;
import X.C506770JnM;
import X.InterfaceC1068150dnG;
import X.InterfaceC1075570dzE;
import X.InterfaceC1665920tLP;
import android.util.LruCache;
import android.view.MotionEvent;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery.LandscapePhotosGalleryLayout;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.DoubleClickDiggLayout;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class LandscapePhotosGalleryPresenter extends AbstractC1071370dsS {
    public LandscapePhotosGalleryLayout h;
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 144), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 145), null);
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 143), null);
    public InterfaceC1665920tLP l;

    /* renamed from: m, reason: collision with root package name */
    public DoubleClickDiggLayout f7776m;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
    }

    public final void LJJIZ() {
        if (AwemeUtilKt.isFromNotes(LJJIJLIJ())) {
            return;
        }
        if (PhotosService.LIZIZ.LJJIIZI() && !Intrinsics.areEqual(((C1663080tGp) this.i.getValue()).e.getValue(), Boolean.TRUE)) {
            InterfaceC1665920tLP interfaceC1665920tLP = this.l;
            if (interfaceC1665920tLP != null) {
                interfaceC1665920tLP.setProgressVisible(false);
                return;
            }
            return;
        }
        InterfaceC1665920tLP interfaceC1665920tLP2 = this.l;
        if (interfaceC1665920tLP2 == null) {
            return;
        }
        interfaceC1665920tLP2.setProgressVisible(true);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        this.h = (LandscapePhotosGalleryLayout) LJJII(R.id.jp__res_0x7f0a425d);
        this.f7776m = (DoubleClickDiggLayout) LJJIII(R.id.gby);
        LruCache<String, String> lruCache = HorizonPhotoUrlSelector.LIZ;
        List<ImageUrlStruct> listLJFF = HorizonPhotoUrlSelector.LJFF(LJJIJLIJ());
        LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = null;
        if (listLJFF != null) {
            LandscapePhotosGalleryLayout landscapePhotosGalleryLayout2 = this.h;
            if (landscapePhotosGalleryLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galleryLayout");
                landscapePhotosGalleryLayout2 = null;
            }
            landscapePhotosGalleryLayout2.setData(listLJFF);
        }
        LandscapePhotosGalleryLayout landscapePhotosGalleryLayout3 = this.h;
        if (landscapePhotosGalleryLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryLayout");
        } else {
            landscapePhotosGalleryLayout = landscapePhotosGalleryLayout3;
        }
        landscapePhotosGalleryLayout.setListener(new InterfaceC1075570dzE() { // from class: X.0dzK
            @Override // X.InterfaceC1075570dzE
            public final void LIZ(int i) {
                InterfaceC1665920tLP interfaceC1665920tLP = this.LIZ.l;
                if (interfaceC1665920tLP != null) {
                    interfaceC1665920tLP.LJI(i);
                }
            }

            @Override // X.InterfaceC1075570dzE
            public final void onItemClick(int i) {
                InterfaceC1665920tLP interfaceC1665920tLP = this.LIZ.l;
                if (interfaceC1665920tLP != null) {
                    interfaceC1665920tLP.LJI(i);
                }
            }

            @Override // X.InterfaceC1075570dzE
            public void onInterceptTouchEvent(MotionEvent motionEvent) {
                DoubleClickDiggLayout doubleClickDiggLayout;
                if (motionEvent != null && motionEvent.getAction() == 0 && (doubleClickDiggLayout = this.LIZ.f7776m) != null) {
                    doubleClickDiggLayout.LIZJ();
                }
            }
        });
        ((C1071640dst) this.j.getValue()).d.LIZLLL(getOwner(), new C506770JnM(new ALambdaS908S0100000_24(this, 72)));
        ((C1663080tGp) this.i.getValue()).e.LJFF(getOwner(), new C506770JnM(new ALambdaS908S0100000_24(this, 73)));
        ((LargeScreenPageVM) this.k.getValue()).e.LIZLLL(getOwner(), new C506770JnM(new ALambdaS908S0100000_24(this, 74)));
    }
}
