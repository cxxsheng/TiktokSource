package com.bytedance.android.shopping.anchorv4.voavhs.head.gallery;

import X.C05QU;
import X.C05QV;
import X.C320370CaO;
import X.C320660Car;
import X.C320790Cb4;
import X.C322460Cdl;
import X.C329630CpK;
import X.C333340CvJ;
import X.C333380CvN;
import X.C337620D5h;
import X.C343520DRz;
import X.InterfaceC1253804of;
import X.InterfaceC331340Cs5;
import X.InterfaceC333440CvT;
import X.InterfaceC333590Cvi;
import X.InterfaceC333620Cvl;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.shopping.anchorv4.containers.FullScreenGalleryDialogActivity;
import com.bytedance.android.shopping.anchorv4.containers.GalleryViewerParams;
import com.bytedance.android.shopping.api.host.feed.IFeedPageInterface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4GalleryDialogFragment extends GalleryViewerDialogFragment {
    public boolean containsSkuImages;
    public InterfaceC333620Cvl kolData;
    public final C05QU mediaTabIndicator;
    public Function0<Unit> setMediaCb;
    public int startIndex;
    public View startView;

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.GalleryViewerDialogFragment, com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv4/voavhs/head/gallery/AnchorV4GalleryDialogFragment";
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.GalleryViewerDialogFragment, com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnchorV4GalleryDialogFragment";
    }

    public final InterfaceC333620Cvl getKolData() {
        return this.kolData;
    }

    public final View getStartView() {
        return this.startView;
    }

    public AnchorV4GalleryDialogFragment() {
        this(null);
    }

    private final C333340CvJ getAdapter() {
        C343520DRz galleryAdapter = getGalleryAdapter();
        Intrinsics.checkNotNull(galleryAdapter, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryCompatAdapter");
        return (C333340CvJ) galleryAdapter;
    }

    public final void setKolData(InterfaceC333620Cvl interfaceC333620Cvl) {
        this.kolData = interfaceC333620Cvl;
    }

    public final void setStartView(View view) {
        this.startView = view;
    }

    private final void setVideoProvider(List<? extends InterfaceC333440CvT> list) {
        C343520DRz galleryAdapter = getGalleryAdapter();
        Intrinsics.checkNotNull(galleryAdapter, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryCompatAdapter");
        ((C333340CvJ) galleryAdapter).LLLLLJIL(list);
    }

    private final void setViewProvider(List<? extends View> list) {
        C343520DRz galleryAdapter = getGalleryAdapter();
        Intrinsics.checkNotNull(galleryAdapter, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryCompatAdapter");
        ((C333340CvJ) galleryAdapter).LLLLLILLIL(list);
    }

    public final void addOnScrollListener(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getPager().addOnScrollListener(listener);
    }

    public AnchorV4GalleryDialogFragment(InterfaceC333590Cvi interfaceC333590Cvi) {
        super(new C333340CvJ(interfaceC333590Cvi));
        C05QU c05qu = new C05QU();
        this.mediaTabIndicator = c05qu;
        c05qu.LIZIZ = new InterfaceC1253804of() { // from class: X.0Cv5
            @Override // X.InterfaceC1253804of
            public final void onSelected(int i) {
                this.LIZ.getPager().smoothScrollToPosition(i);
            }
        };
        c05qu.LIZJ = new ACListenerS40S0100000_2(this, 858);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.GalleryViewerDialogFragment, com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment
    public void initAllViews(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.initAllViews(context);
        this.mediaTabIndicator.LIZ(getRootContainer());
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.GalleryViewerDialogFragment, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
        super.onTransitionEnd(i);
        if (i == 0) {
            PhotoViewDialogFragment.onPageSelected$default(this, getCurrentPosition(), false, 2, null);
            this.mediaTabIndicator.LIZJ(this.startIndex);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.graphics.Rect getStartRect(android.view.View r6) {
        /*
            r5 = this;
            r1 = 0
            if (r6 != 0) goto L4
            return r1
        L4:
            boolean r0 = r6 instanceof com.facebook.drawee.view.GenericDraweeView
            if (r0 == 0) goto Lb
            r1 = r6
            com.facebook.drawee.view.DraweeView r1 = (com.facebook.drawee.view.DraweeView) r1
        Lb:
            r4 = 0
            if (r1 == 0) goto L2c
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r1.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            if (r0 == 0) goto L2c
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.getActualImageBounds(r1)
            float r0 = r1.width()
            int r3 = (int) r0
            float r0 = r1.height()
            int r2 = (int) r0
            if (r2 == 0) goto L2c
            if (r3 != 0) goto L34
        L2c:
            int r3 = r6.getWidth()
            int r2 = r6.getHeight()
        L34:
            r0 = 2
            int[] r1 = new int[r0]
            r1[r4] = r3
            r0 = 1
            r1[r0] = r2
            android.graphics.Rect r0 = com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionUtils.calculateStartRect(r6, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryDialogFragment.getStartRect(android.view.View):android.graphics.Rect");
    }

    public final String mapGalleryPos2TabEventValue(int i) {
        String str = (String) ((HashMap) this.mediaTabIndicator.LJ).get(Integer.valueOf(i));
        if (C337620D5h.LIZJ(str)) {
            return str;
        }
        String str2 = (String) ((HashMap) this.mediaTabIndicator.LIZLLL).get(Integer.valueOf(i));
        if (str2 == null) {
            str2 = "0";
        }
        C320370CaO.LIZ.getClass();
        C320660Car.LJJIJIL.getClass();
        return C320660Car.LJJIJL.get(Integer.valueOf(C320790Cb4.LIZ(str2)));
    }

    private final List<C05QV> extractGalleryModelGroupList(List<Pair<C322460Cdl, String>> list) {
        String str;
        String strLJ;
        String strLJFF;
        Integer numLJIIIZ;
        Integer numLIZJ;
        C322460Cdl c322460Cdl;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        if (pair != null && (c322460Cdl = (C322460Cdl) pair.getFirst()) != null) {
            str = c322460Cdl.LJIIJ;
        } else {
            str = null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(list);
        arrayList3.add(new Pair(new C322460Cdl(null, null, null, null, null, null, false, null, null, 2047), ""));
        String str2 = "0";
        for (int i = 0; i < arrayList3.size(); i++) {
            String str3 = (String) ((Pair) arrayList3.get(i)).getSecond();
            C322460Cdl c322460Cdl2 = (C322460Cdl) ((Pair) arrayList3.get(i)).getFirst();
            String str4 = c322460Cdl2.LJIIJ;
            boolean z = true;
            if (!Intrinsics.areEqual(str3, str2)) {
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(it.next());
                    }
                    arrayList.add(new C05QV(str2, arrayList4, str));
                }
                arrayList2.clear();
                str2 = str3;
                str = str4;
            }
            ECUrlModel eCUrlModel = c322460Cdl2.LIZIZ;
            if (eCUrlModel != null) {
                String str5 = c322460Cdl2.LJFF;
                if (str5 == null) {
                    GalleryMediaModel.Companion companion = GalleryMediaModel.Companion;
                    C320660Car.LJJIJIL.getClass();
                    if (C320790Cb4.LIZ(str3) != 1) {
                        z = false;
                    }
                    arrayList2.add(companion.fromECUrlModel(eCUrlModel, z, c322460Cdl2.LJI, c322460Cdl2.LIZJ));
                } else {
                    arrayList2.add(GalleryMediaModel.Companion.transECUrlToPhoto(eCUrlModel, str5, c322460Cdl2.LJI, c322460Cdl2.LIZJ));
                }
            } else {
                View view = c322460Cdl2.LIZ;
                if (view != null) {
                    arrayList2.add(GalleryMediaModel.Companion.transferToViewModel(view, c322460Cdl2.LJI));
                } else {
                    InterfaceC331340Cs5 interfaceC331340Cs5 = c322460Cdl2.LIZLLL;
                    if (interfaceC331340Cs5 != null) {
                        C329630CpK playInfo = interfaceC331340Cs5.getPlayInfo();
                        GalleryMediaModel.Companion companion2 = GalleryMediaModel.Companion;
                        if (playInfo != null) {
                            strLJ = playInfo.LJ();
                            strLJFF = playInfo.LJFF();
                            numLJIIIZ = playInfo.LJIIIZ();
                            numLIZJ = playInfo.LIZJ();
                        } else {
                            strLJ = null;
                            strLJFF = null;
                            numLJIIIZ = null;
                            numLIZJ = null;
                        }
                        arrayList2.add(companion2.transferToVideoModel(strLJ, strLJFF, numLJIIIZ, numLIZJ, c322460Cdl2.LJI));
                    } else if (c322460Cdl2.LJII) {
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
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 444);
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
        getGalleryAdapter().b = arrayList;
        this.setMediaCb = new ALambdaS532S0200000_7(this, (AnchorV4GalleryDialogFragment) arrayList, (ArrayList<GalleryMediaModel>) 84);
        C343520DRz galleryAdapter = getGalleryAdapter();
        Intrinsics.checkNotNull(galleryAdapter, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryCompatAdapter");
        ((C333340CvJ) galleryAdapter).n = this.kolData;
        setOpenLocation(1);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment
    public void onPageSelected(int i, boolean z) {
        boolean z2;
        IFeedPageInterface iFeedPageInterfaceInvoke;
        if (this.containsSkuImages) {
            Pair<Integer, Integer> pairLLLLLJLJLL = getAdapter().LLLLLJLJLL(i);
            getIndexIndicator().setCurrentPos(pairLLLLLJLJLL.getFirst().intValue());
            getIndexIndicator().setCount(pairLLLLLJLJLL.getSecond().intValue());
        } else {
            super.onPageSelected(i, z);
        }
        this.startIndex = i;
        this.mediaTabIndicator.LIZJ(i);
        C333340CvJ adapter = getAdapter();
        ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 234);
        adapter.getClass();
        C333380CvN c333380CvN = adapter.p;
        if (c333380CvN != null) {
            if (i == adapter.o) {
                z2 = true;
            } else {
                z2 = false;
            }
            Function0<? extends IFeedPageInterface> function0 = c333380CvN.g;
            if (function0 != null && (iFeedPageInterfaceInvoke = function0.invoke()) != null) {
                iFeedPageInterfaceInvoke.onVisibilityChanged(z2);
            }
            aLambdaS891S0100000_7.invoke(Boolean.valueOf(!z2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FullScreenGalleryDialogActivity fullScreenGalleryDialogActivity;
        GalleryViewerParams galleryViewerParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if ((activity instanceof FullScreenGalleryDialogActivity) && (fullScreenGalleryDialogActivity = (FullScreenGalleryDialogActivity) activity) != null && (galleryViewerParams = fullScreenGalleryDialogActivity.b) != null) {
            if (galleryViewerParams.getGalleryIndex() >= getTransitionAdapter().getItemCount()) {
                setCurrentPosInternal(0);
            } else {
                setCurrentPosInternal(galleryViewerParams.getGalleryIndex());
                getPager().scrollToPosition(galleryViewerParams.getGalleryIndex());
                Rect startRect = getStartRect(this.startView);
                if (startRect != null) {
                    getTransitionAdapter().setEnterAnimationParams(galleryViewerParams.getGalleryIndex(), startRect);
                }
                setAnimatedShow(true);
            }
        }
        Function0<Unit> function0 = this.setMediaCb;
        if (function0 != null) {
            function0.invoke();
        }
        if (this.startView == null) {
            getIndexIndicator().setVisibility(4);
        }
    }
}
