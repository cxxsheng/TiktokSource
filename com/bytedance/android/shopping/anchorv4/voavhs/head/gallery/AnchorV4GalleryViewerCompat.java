package com.bytedance.android.shopping.anchorv4.voavhs.head.gallery;

import X.C05QU;
import X.C05QV;
import X.C320370CaO;
import X.C320660Car;
import X.C320790Cb4;
import X.C322460Cdl;
import X.C329630CpK;
import X.C333340CvJ;
import X.C337620D5h;
import X.C343520DRz;
import X.InterfaceC1253804of;
import X.InterfaceC331340Cs5;
import X.InterfaceC333440CvT;
import X.InterfaceC333590Cvi;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.shopping.gallery2.GalleryViewer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4GalleryViewerCompat extends GalleryViewer {
    public boolean containsSkuImages;
    public final C05QU mediaTabIndicator;
    public int startIndex;

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer, com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final C333340CvJ getAdapter() {
        C343520DRz galleyAdapter = getGalleyAdapter();
        Intrinsics.checkNotNull(galleyAdapter, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryCompatAdapter");
        return (C333340CvJ) galleyAdapter;
    }

    private final void setVideoProvider(List<? extends InterfaceC333440CvT> list) {
        C343520DRz galleyAdapter = getGalleyAdapter();
        Intrinsics.checkNotNull(galleyAdapter, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryCompatAdapter");
        ((C333340CvJ) galleyAdapter).LLLLLJIL(list);
    }

    private final void setViewProvider(List<? extends View> list) {
        C343520DRz galleyAdapter = getGalleyAdapter();
        Intrinsics.checkNotNull(galleyAdapter, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryCompatAdapter");
        ((C333340CvJ) galleyAdapter).LLLLLILLIL(list);
    }

    public final void addOnScrollListener(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getPager().addOnScrollListener(listener);
    }

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
        super.onTransitionEnd(i);
        if (i == 0) {
            this.mediaTabIndicator.LIZ(getRootContainer());
            onPageSelected(getCurrentPosition());
            this.mediaTabIndicator.LIZJ(this.startIndex);
        }
    }

    public final String mapGalleryPos2TabEventValue(int i) {
        String str = (String) ((HashMap) this.mediaTabIndicator.LIZLLL).get(Integer.valueOf(i));
        if (str == null) {
            str = "0";
        }
        C320370CaO.LIZ.getClass();
        C320660Car.LJJIJIL.getClass();
        return C320660Car.LJJIJL.get(Integer.valueOf(C320790Cb4.LIZ(str)));
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog
    public void onPageSelected(int i) {
        if (this.containsSkuImages) {
            Pair<Integer, Integer> pairLLLLLJLJLL = getAdapter().LLLLLJLJLL(i);
            getIndexIndicator().setCurrentPos(pairLLLLLJLJLL.getFirst().intValue());
            getIndexIndicator().setCount(pairLLLLLJLJLL.getSecond().intValue());
        } else {
            super.onPageSelected(i);
        }
        this.startIndex = i;
        this.mediaTabIndicator.LIZJ(i);
    }

    private final List<C05QV> extractGalleryModelGroupList(List<Pair<C322460Cdl, String>> list) {
        String strLJFF;
        Integer numLJIIIZ;
        Integer numLIZJ;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(list);
        arrayList3.add(new Pair(new C322460Cdl(null, null, null, null, null, null, false, null, null, 2047), ""));
        String str = "0";
        for (int i = 0; i < arrayList3.size(); i++) {
            String str2 = (String) ((Pair) arrayList3.get(i)).getSecond();
            C322460Cdl c322460Cdl = (C322460Cdl) ((Pair) arrayList3.get(i)).getFirst();
            String str3 = c322460Cdl.LJIIJ;
            boolean z = true;
            if (!Intrinsics.areEqual(str2, str)) {
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(it.next());
                    }
                    arrayList.add(new C05QV(str, arrayList4, str3));
                }
                arrayList2.clear();
                str = str2;
            }
            ECUrlModel eCUrlModel = c322460Cdl.LIZIZ;
            if (eCUrlModel != null) {
                String str4 = c322460Cdl.LJFF;
                if (str4 == null) {
                    GalleryMediaModel.Companion companion = GalleryMediaModel.Companion;
                    C320660Car.LJJIJIL.getClass();
                    if (C320790Cb4.LIZ(str2) != 1) {
                        z = false;
                    }
                    arrayList2.add(companion.fromECUrlModel(eCUrlModel, z, c322460Cdl.LJI, c322460Cdl.LIZJ));
                } else {
                    arrayList2.add(GalleryMediaModel.Companion.transECUrlToPhoto(eCUrlModel, str4, c322460Cdl.LJI, c322460Cdl.LIZJ));
                }
            } else {
                View view = c322460Cdl.LIZ;
                if (view != null) {
                    arrayList2.add(GalleryMediaModel.Companion.transferToViewModel(view, c322460Cdl.LJI));
                } else {
                    InterfaceC331340Cs5 interfaceC331340Cs5 = c322460Cdl.LIZLLL;
                    if (interfaceC331340Cs5 != null) {
                        C329630CpK playInfo = interfaceC331340Cs5.getPlayInfo();
                        GalleryMediaModel.Companion companion2 = GalleryMediaModel.Companion;
                        String strLJ = null;
                        if (playInfo != null) {
                            strLJ = playInfo.LJ();
                            strLJFF = playInfo.LJFF();
                            numLJIIIZ = playInfo.LJIIIZ();
                            numLIZJ = playInfo.LIZJ();
                        } else {
                            strLJFF = null;
                            numLJIIIZ = null;
                            numLIZJ = null;
                        }
                        arrayList2.add(companion2.transferToVideoModel(strLJ, strLJFF, numLJIIIZ, numLIZJ, c322460Cdl.LJI));
                    } else if (c322460Cdl.LJII) {
                        arrayList2.add(GalleryMediaModel.Companion.transferToCustomViewModel());
                    }
                }
            }
        }
        return arrayList;
    }

    public final void setMediaGroup(List<Pair<C322460Cdl, String>> galleryDisplayData) {
        int iValueOf;
        Intrinsics.checkNotNullParameter(galleryDisplayData, "galleryDisplayData");
        List<C05QV> listExtractGalleryModelGroupList = extractGalleryModelGroupList(galleryDisplayData);
        this.mediaTabIndicator.LIZIZ(listExtractGalleryModelGroupList);
        ArrayList arrayList = new ArrayList();
        Iterator<C05QV> it = listExtractGalleryModelGroupList.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().LIZIZ);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = galleryDisplayData.iterator();
        while (true) {
            int i = 1;
            if (!it2.hasNext()) {
                break;
            }
            Pair pair = (Pair) it2.next();
            if (((C322460Cdl) pair.getFirst()).LIZLLL != null) {
                iValueOf = 2;
            } else if (((C322460Cdl) pair.getFirst()).LIZ != null) {
                iValueOf = 4;
            } else if (((C322460Cdl) pair.getFirst()).LIZIZ != null) {
                if (C337620D5h.LIZJ(((C322460Cdl) pair.getFirst()).LIZJ)) {
                    this.containsSkuImages = true;
                    i = 7;
                } else {
                    String str = ((C322460Cdl) pair.getFirst()).LJFF;
                    if (str != null && str.length() != 0) {
                        i = 5;
                    } else if (((C322460Cdl) pair.getFirst()).LJ != 0) {
                        i = 6;
                    }
                }
                iValueOf = Integer.valueOf(i);
            } else if (((C322460Cdl) pair.getFirst()).LJII) {
                iValueOf = 8;
            }
            if (iValueOf != null) {
                arrayList2.add(Integer.valueOf(((C322460Cdl) pair.getFirst()).LJ));
                arrayList3.add(iValueOf);
            }
        }
        getAdapter().LLLLLIL(arrayList3, arrayList2);
        C333340CvJ adapter = getAdapter();
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 445);
        adapter.getClass();
        adapter.f1476m = aLambdaS838S0100000_7;
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it3 = galleryDisplayData.iterator();
        while (it3.hasNext()) {
            InterfaceC331340Cs5 interfaceC331340Cs5 = ((C322460Cdl) ((Pair) it3.next()).getFirst()).LIZLLL;
            if (interfaceC331340Cs5 != null) {
                arrayList4.add(interfaceC331340Cs5);
            }
        }
        setVideoProvider(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it4 = galleryDisplayData.iterator();
        while (it4.hasNext()) {
            View view = ((C322460Cdl) ((Pair) it4.next()).getFirst()).LIZ;
            if (view != null) {
                arrayList5.add(view);
            }
        }
        setViewProvider(arrayList5);
        GalleryViewer.setMedias$default(this, arrayList, false, 2, null);
        setOpenLocation(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4GalleryViewerCompat(Context context, InterfaceC333590Cvi galleryLog) {
        super(context, new C333340CvJ(galleryLog));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(galleryLog, "galleryLog");
        C05QU c05qu = new C05QU();
        this.mediaTabIndicator = c05qu;
        c05qu.LIZIZ = new InterfaceC1253804of() { // from class: X.0Cv6
            @Override // X.InterfaceC1253804of
            public final void onSelected(int i) {
                this.LIZ.getPager().smoothScrollToPosition(i);
            }
        };
        c05qu.LIZJ = new ACListenerS40S0100000_2(this, 859);
    }
}
