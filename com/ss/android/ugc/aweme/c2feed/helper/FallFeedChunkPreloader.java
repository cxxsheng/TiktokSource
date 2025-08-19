package com.ss.android.ugc.aweme.c2feed.helper;

import X.C13KQ;
import X.C13KR;
import X.C1B9D;
import X.C20224513y4;
import X.C2226908hE;
import X.C2227308hI;
import X.C552300Leb;
import X.InterfaceC942300aWH;
import android.graphics.Bitmap;
import com.bytedance.android.ug.Log;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2feed.helper.FallFeedChunkPreloader;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod.C2FeedPreloader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FallFeedChunkPreloader extends C2FeedPreloader {
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(165));
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(164));
    public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(166));
    public final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(163));
    public final CopyOnWriteArrayList<UrlModel> LJIILL = new CopyOnWriteArrayList<>();

    public final void LJIJJ() {
        C1B9D c1b9d;
        Aweme aweme;
        C1B9D c1b9d2;
        Aweme aweme2;
        C1B9D c1b9d3;
        Aweme aweme3;
        C1B9D c1b9d4;
        Aweme aweme4;
        if (this.LJIIIZ && this.LJIIJ) {
            Log.i("FallFeedChunkPreloader", "retryChunkFallDataPreload...");
            this.LJIIJ = false;
            LJIIZILJ((ArrayList) this.LJIIJJI.getValue());
            ArrayList arrayList = (ArrayList) this.LJIIJJI.getValue();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C13KR c13kr = (C13KR) next;
                if ((c13kr instanceof C1B9D) && (c1b9d4 = (C1B9D) c13kr) != null && (aweme4 = c1b9d4.b) != null && !C552300Leb.LIZJ(aweme4)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                super.LJIILJJIL((C13KR) it2.next());
            }
            Log.i("FallFeedChunkPreloader", "preloadOutImages - " + ((ArrayList) this.LJIIJJI.getValue()).size());
            LJIILLIIL((ArrayList) this.LJIIL.getValue());
            ArrayList arrayList3 = (ArrayList) this.LJIIL.getValue();
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                C13KR c13kr2 = (C13KR) next2;
                if ((c13kr2 instanceof C1B9D) && (c1b9d3 = (C1B9D) c13kr2) != null && (aweme3 = c1b9d3.b) != null && !C552300Leb.LIZJ(aweme3)) {
                    arrayList4.add(next2);
                }
            }
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                super.LJIILIIL((C13KR) it4.next());
            }
            Log.i("FallFeedChunkPreloader", "preloadDetailImages - " + ((ArrayList) this.LJIIL.getValue()).size());
            ArrayList list = (ArrayList) this.LJIILIIL.getValue();
            Intrinsics.checkNotNullParameter(list, "list");
            ((Collection) this.LJ.getValue()).removeAll(list);
            ArrayList arrayList5 = (ArrayList) this.LJIILIIL.getValue();
            ArrayList arrayList6 = new ArrayList();
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                Object next3 = it5.next();
                C13KQ c13kq = (C13KQ) next3;
                if ((c13kq instanceof C1B9D) && (c1b9d2 = (C1B9D) c13kq) != null && (aweme2 = c1b9d2.b) != null && !C552300Leb.LIZJ(aweme2)) {
                    arrayList6.add(next3);
                }
            }
            Iterator it6 = arrayList6.iterator();
            while (it6.hasNext()) {
                super.LJIILL((C13KQ) it6.next());
            }
            Log.i("FallFeedChunkPreloader", "preloadVideos - " + ((ArrayList) this.LJIILIIL.getValue()).size());
            ArrayList list2 = (ArrayList) this.LJIILJJIL.getValue();
            Intrinsics.checkNotNullParameter(list2, "list");
            ((Collection) this.LIZLLL.getValue()).removeAll(list2);
            ArrayList arrayList7 = (ArrayList) this.LJIILJJIL.getValue();
            ArrayList arrayList8 = new ArrayList();
            Iterator it7 = arrayList7.iterator();
            while (it7.hasNext()) {
                Object next4 = it7.next();
                InterfaceC942300aWH interfaceC942300aWH = (InterfaceC942300aWH) next4;
                if ((interfaceC942300aWH instanceof C1B9D) && (c1b9d = (C1B9D) interfaceC942300aWH) != null && (aweme = c1b9d.b) != null && !C552300Leb.LIZJ(aweme)) {
                    arrayList8.add(next4);
                }
            }
            Iterator it8 = arrayList8.iterator();
            while (it8.hasNext()) {
                super.LJIIJ((InterfaceC942300aWH) it8.next());
            }
            Log.i("FallFeedChunkPreloader", "preloadAllVideos - " + ((ArrayList) this.LJIILJJIL.getValue()).size());
            ((ArrayList) this.LJIIJJI.getValue()).clear();
            ((ArrayList) this.LJIIL.getValue()).clear();
            ((ArrayList) this.LJIILIIL.getValue()).clear();
            ((ArrayList) this.LJIILJJIL.getValue()).clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod.C2FeedPreloader
    public final void LJIIJ(InterfaceC942300aWH interfaceC942300aWH) {
        C1B9D c1b9d;
        Aweme aweme;
        if ((interfaceC942300aWH instanceof C1B9D) && (c1b9d = (C1B9D) interfaceC942300aWH) != null && (aweme = c1b9d.b) != null) {
            if (this.LJIIIZ && C552300Leb.LIZJ(aweme)) {
                C20224513y4.LIZ(interfaceC942300aWH, (ArrayList) this.LJIILJJIL.getValue());
            } else {
                super.LJIIJ(interfaceC942300aWH);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod.C2FeedPreloader
    public final void LJIILIIL(C13KR c13kr) {
        C1B9D c1b9d;
        Aweme aweme;
        if ((c13kr instanceof C1B9D) && (c1b9d = (C1B9D) c13kr) != null && (aweme = c1b9d.b) != null) {
            if (this.LJIIIZ && C552300Leb.LIZJ(aweme)) {
                C20224513y4.LIZ(c13kr, (ArrayList) this.LJIIL.getValue());
            } else {
                super.LJIILIIL(c13kr);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod.C2FeedPreloader
    public final void LJIILJJIL(C13KR c13kr) {
        C1B9D c1b9d;
        Aweme aweme;
        super.LJIILJJIL(c13kr);
        if ((c13kr instanceof C1B9D) && (c1b9d = (C1B9D) c13kr) != null && (aweme = c1b9d.b) != null && this.LJIIIZ && C552300Leb.LIZJ(aweme)) {
            C20224513y4.LIZ(c13kr, (ArrayList) this.LJIIJJI.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod.C2FeedPreloader
    public final void LJIILL(C13KQ c13kq) {
        C1B9D c1b9d;
        Aweme aweme;
        if ((c13kq instanceof C1B9D) && (c1b9d = (C1B9D) c13kq) != null && (aweme = c1b9d.b) != null) {
            if (this.LJIIIZ && C552300Leb.LIZJ(aweme)) {
                C20224513y4.LIZ(c13kq, (ArrayList) this.LJIILIIL.getValue());
            } else {
                super.LJIILL(c13kq);
            }
        }
    }

    public static final void LJIJI(FallFeedChunkPreloader fallFeedChunkPreloader, UrlModel urlModel) {
        fallFeedChunkPreloader.LJIILL.remove(urlModel);
        if (fallFeedChunkPreloader.LJIIIZ && fallFeedChunkPreloader.LJIILL.isEmpty()) {
            fallFeedChunkPreloader.LJIJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod.C2FeedPreloader
    public final DataSource<CloseableReference<CloseableImage>> LJIIL(final UrlModel urlModel, String str) {
        if (urlModel != null) {
            this.LJIILL.add(urlModel);
            ImageLoadListener imageLoadListener = new ImageLoadListener() { // from class: X.13vQ
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                    FallFeedChunkPreloader.LJIJI(this.a, urlModel);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    FallFeedChunkPreloader.LJIJI(this.a, urlModel);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C1275970jCS.LIZ(bitmap);
                    FallFeedChunkPreloader.LJIJI(this.a, urlModel);
                }
            };
            C2226908hE c2226908hELIZ = C2227308hI.LIZ(urlModel);
            if (str != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZ);
                lightenImageRequestBuilderLoad.callerId(this.LIZ);
                lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
                lightenImageRequestBuilderLoad.LJJJJI = str;
                LJIIJJI(lightenImageRequestBuilderLoad);
                lightenImageRequestBuilderLoad.loadBitmap(imageLoadListener);
                return null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hELIZ);
            lightenImageRequestBuilderLoad2.callerId(this.LIZ);
            LJIIJJI(lightenImageRequestBuilderLoad2);
            lightenImageRequestBuilderLoad2.loadBitmap(imageLoadListener);
            return null;
        }
        return null;
    }
}
