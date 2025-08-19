package com.facebook.drawee.backends.pipeline;

import X.C0X3E;
import X.C1664940tJp;
import X.C1884780z2P;
import X.C1884890z2a;
import X.C1884900z2b;
import X.C1884960z2h;
import X.C1885130z2y;
import X.C1885730z3w;
import X.C1889150z9S;
import X.C2399681Iq3;
import X.InterfaceC1331420kdt;
import X.InterfaceC1884980z2j;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.ImmutableList;
import com.facebook.common.internal.Objects;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.components.DeferredReleaser;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScaleTypeDrawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.imagepipeline.cache.InstrumentedMemoryCache;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ColorCalculator;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes32.dex */
public class PipelineDraweeController extends AbstractDraweeController<CloseableReference<CloseableImage>, ImageInfo> {
    public static final Class<?> n = PipelineDraweeController.class;
    public final C1884780z2P a;
    public final ImmutableList<DrawableFactory> b;
    public final MemoryCache<CacheKey, CloseableImage> c;
    public final InstrumentedMemoryCache d;
    public final InstrumentedMemoryCache e;
    public CacheKey f;
    public Supplier<DataSource<CloseableReference<CloseableImage>>> g;
    public boolean h;
    public ImmutableList<DrawableFactory> i;
    public C1884890z2a j;
    public Set<RequestListener> k;
    public ImageOriginListener l;

    /* renamed from: m, reason: collision with root package name */
    public C1884960z2h f8163m;

    @Override // com.facebook.drawee.controller.AbstractDraweeController
    public final String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("super", super.toString());
        stringHelper.add("dataSourceSupplier", this.g);
        return stringHelper.toString();
    }

    public final synchronized RequestListener LIZJ() {
        C1885730z3w c1885730z3w;
        if (this.l != null) {
            c1885730z3w = new C1885730z3w(getId(), this.l);
        } else {
            c1885730z3w = null;
        }
        Set<RequestListener> set = this.k;
        if (set != null) {
            C1885130z2y c1885130z2y = new C1885130z2y(set);
            if (c1885730z3w != null) {
                c1885130z2y.addRequestListener(c1885730z3w);
            }
            return c1885130z2y;
        }
        return c1885730z3w;
    }

    @Override // com.facebook.drawee.controller.AbstractDraweeController
    public final DataSource<CloseableReference<CloseableImage>> getDataSource() {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("PipelineDraweeController#getDataSource");
        }
        if (FLog.isLoggable(2)) {
            FLog.v(n, "controller %x: getDataSource", Integer.valueOf(System.identityHashCode(this)));
        }
        DataSource<CloseableReference<CloseableImage>> dataSource = this.g.get();
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return dataSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007a  */
    @Override // com.facebook.drawee.controller.AbstractDraweeController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage> getCachedImage() {
        /*
            r4 = this;
            boolean r0 = X.C2399681Iq3.isTracing()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "PipelineDraweeController#getCachedImage"
            X.C2399681Iq3.beginSection(r0)
        Lb:
            com.facebook.imagepipeline.cache.MemoryCache<com.facebook.cache.common.CacheKey, com.facebook.imagepipeline.image.CloseableImage> r0 = r4.c     // Catch: java.lang.Throwable -> L7e
            r3 = 0
            if (r0 == 0) goto L74
            com.facebook.cache.common.CacheKey r0 = r4.f     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L74
            com.facebook.cache.common.CacheKey r0 = X.C1888460z8L.getReuseOptCacheKey(r0)     // Catch: java.lang.Throwable -> L7e
            r4.f = r0     // Catch: java.lang.Throwable -> L7e
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.imagepipeline.core.ImagePipelineFactory.getInstance()     // Catch: java.lang.Throwable -> L7e
            boolean r0 = r0.isEnableBigImgCache()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L30
            com.facebook.imagepipeline.cache.InstrumentedMemoryCache r1 = r4.d     // Catch: java.lang.Throwable -> L7e
            if (r1 == 0) goto L30
            com.facebook.cache.common.CacheKey r0 = r4.f     // Catch: java.lang.Throwable -> L7e
            com.facebook.common.references.CloseableReference r2 = r1.get(r0)     // Catch: java.lang.Throwable -> L7e
            if (r2 != 0) goto L50
        L30:
            com.facebook.imagepipeline.cache.MemoryCache<com.facebook.cache.common.CacheKey, com.facebook.imagepipeline.image.CloseableImage> r1 = r4.c     // Catch: java.lang.Throwable -> L7e
            com.facebook.cache.common.CacheKey r0 = r4.f     // Catch: java.lang.Throwable -> L7e
            com.facebook.common.references.CloseableReference r2 = r1.get(r0)     // Catch: java.lang.Throwable -> L7e
            if (r2 != 0) goto L50
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.imagepipeline.core.ImagePipelineFactory.getInstance()     // Catch: java.lang.Throwable -> L7e
            boolean r0 = r0.isSplitPrefetchCache()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L6a
            com.facebook.imagepipeline.cache.InstrumentedMemoryCache r1 = r4.e     // Catch: java.lang.Throwable -> L7e
            if (r1 == 0) goto L6a
            com.facebook.cache.common.CacheKey r0 = r4.f     // Catch: java.lang.Throwable -> L7e
            com.facebook.common.references.CloseableReference r2 = r1.get(r0)     // Catch: java.lang.Throwable -> L7e
            if (r2 == 0) goto L6a
        L50:
            java.lang.Object r0 = r2.get()     // Catch: java.lang.Throwable -> L7e
            com.facebook.imagepipeline.image.CloseableImage r0 = (com.facebook.imagepipeline.image.CloseableImage) r0     // Catch: java.lang.Throwable -> L7e
            com.facebook.imagepipeline.image.QualityInfo r0 = r0.getQualityInfo()     // Catch: java.lang.Throwable -> L7e
            boolean r0 = r0.isOfFullQuality()     // Catch: java.lang.Throwable -> L7e
            if (r0 != 0) goto L6a
            r2.close()     // Catch: java.lang.Throwable -> L7e
            boolean r0 = X.C2399681Iq3.isTracing()
            if (r0 == 0) goto L7d
            goto L7a
        L6a:
            boolean r0 = X.C2399681Iq3.isTracing()
            if (r0 == 0) goto L73
            X.C2399681Iq3.endSection()
        L73:
            return r2
        L74:
            boolean r0 = X.C2399681Iq3.isTracing()
            if (r0 == 0) goto L7d
        L7a:
            X.C2399681Iq3.endSection()
        L7d:
            return r3
        L7e:
            r1 = move-exception
            boolean r0 = X.C2399681Iq3.isTracing()
            if (r0 == 0) goto L88
            X.C2399681Iq3.endSection()
        L88:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.drawee.backends.pipeline.PipelineDraweeController.getCachedImage():java.lang.Object");
    }

    @Override // com.facebook.drawee.controller.AbstractDraweeController
    public final void releaseImage(CloseableReference<CloseableImage> closeableReference) {
        CloseableReference.closeSafely(closeableReference);
    }

    @Override // com.facebook.drawee.controller.AbstractDraweeController, com.facebook.drawee.interfaces.DraweeController
    public final void setHierarchy(DraweeHierarchy draweeHierarchy) {
        super.setHierarchy(draweeHierarchy);
        LJI(null);
    }

    @Override // com.facebook.drawee.controller.AbstractDraweeController
    public final int getImageHash(CloseableReference<CloseableImage> closeableReference) {
        CloseableReference<CloseableImage> closeableReference2 = closeableReference;
        if (closeableReference2 != null) {
            return closeableReference2.getValueHash();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.drawee.controller.AbstractDraweeController
    public final void releaseDrawable(Drawable drawable) {
        if (drawable instanceof InterfaceC1331420kdt) {
            ((InterfaceC1331420kdt) drawable).dropCaches();
        }
    }

    public final synchronized void LIZIZ(C1885130z2y c1885130z2y) {
        if (this.k == null) {
            this.k = new HashSet();
        }
        ((HashSet) this.k).add(c1885130z2y);
    }

    public final synchronized void LJII(C1885130z2y c1885130z2y) {
        Set<RequestListener> set = this.k;
        if (set == null) {
            return;
        }
        ((HashSet) set).remove(c1885130z2y);
    }

    @Override // com.facebook.drawee.interfaces.DraweeController
    public final boolean isSameImageRequest(DraweeController draweeController) {
        CacheKey cacheKey = this.f;
        if (cacheKey != null && (draweeController instanceof PipelineDraweeController)) {
            return Objects.equal(cacheKey, ((PipelineDraweeController) draweeController).f);
        }
        return false;
    }

    public final synchronized void LIZ(ImageOriginListener imageOriginListener) {
        ImageOriginListener imageOriginListener2 = this.l;
        if (imageOriginListener2 instanceof C1884900z2b) {
            ((C1884900z2b) imageOriginListener2).LIZ(imageOriginListener);
        } else if (imageOriginListener2 != null) {
            this.l = new C1884900z2b(imageOriginListener2, imageOriginListener);
        } else {
            this.l = imageOriginListener;
        }
    }

    public final synchronized void LJ(InterfaceC1884980z2j interfaceC1884980z2j) {
        C1884890z2a c1884890z2a = this.j;
        if (c1884890z2a != null) {
            c1884890z2a.LIZLLL();
        }
        if (interfaceC1884980z2j != null) {
            if (this.j == null) {
                this.j = new C1884890z2a(AwakeTimeSinceBootClock.get(), this);
            }
            C1884890z2a c1884890z2a2 = this.j;
            if (c1884890z2a2.LJIIIIZZ == null) {
                c1884890z2a2.LJIIIIZZ = new LinkedList();
            }
            ((LinkedList) c1884890z2a2.LJIIIIZZ).add(interfaceC1884980z2j);
            this.j.LJ(true);
        }
    }

    @Override // com.facebook.drawee.controller.AbstractDraweeController
    public final ImageInfo getImageInfo(CloseableReference<CloseableImage> closeableReference) {
        C1664940tJp colorByAlgorithm;
        CloseableReference<CloseableImage> closeableReference2 = closeableReference;
        Preconditions.checkState(CloseableReference.isValid(closeableReference2));
        if (C1889150z9S.isEnableCalculateColor()) {
            CloseableImage closeableImage = closeableReference2.get();
            if (closeableImage instanceof CloseableStaticBitmap) {
                Bitmap underlyingBitmap = ((CloseableBitmap) closeableImage).getUnderlyingBitmap();
                ImageRequest imageRequest = getImageRequest();
                if (imageRequest != null && imageRequest.getCalculateColorConfig() != null && (colorByAlgorithm = ColorCalculator.getColorByAlgorithm(underlyingBitmap, imageRequest.getCalculateColorConfig().getCalculateHeight(), imageRequest.getCalculateColorConfig().getResizeBitmapTo(), imageRequest.getCalculateColorConfig().getPhotoBgColorStyle())) != null) {
                    closeableImage.setCalculateColorInfo(colorByAlgorithm);
                }
            }
            return closeableImage;
        }
        return closeableReference2.get();
    }

    public final void LJI(CloseableImage closeableImage) {
        ScalingUtils.ScaleType scaleType;
        String str;
        ScaleTypeDrawable activeScaleTypeDrawable;
        if (!this.h) {
            return;
        }
        if (getControllerOverlay() == null) {
            final C0X3E c0x3e = new C0X3E();
            BaseControllerListener baseControllerListener = new BaseControllerListener(c0x3e) { // from class: X.0X3F
                public long LIZ = -1;
                public final C0X3G LIZIZ;

                {
                    this.LIZIZ = c0x3e;
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str2, Object obj) {
                    this.LIZ = System.currentTimeMillis();
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C0X3G c0x3g = this.LIZIZ;
                    if (c0x3g != null) {
                        C0X3E c0x3e2 = (C0X3E) c0x3g;
                        c0x3e2.r = jCurrentTimeMillis - this.LIZ;
                        c0x3e2.invalidateSelf();
                    }
                }
            };
            this.f8163m = new C1884960z2h();
            addControllerListener(baseControllerListener);
            setControllerOverlay(c0x3e);
        }
        if (this.l == null) {
            LIZ(this.f8163m);
        }
        if (getControllerOverlay() instanceof C0X3E) {
            C0X3E c0x3e2 = (C0X3E) getControllerOverlay();
            String id = getId();
            c0x3e2.getClass();
            if (id == null) {
                id = "none";
            }
            c0x3e2.a = id;
            c0x3e2.invalidateSelf();
            DraweeHierarchy hierarchy = getHierarchy();
            if (hierarchy != null && (activeScaleTypeDrawable = ScalingUtils.getActiveScaleTypeDrawable(hierarchy.getTopLevelDrawable())) != null) {
                scaleType = activeScaleTypeDrawable.getScaleType();
            } else {
                scaleType = null;
            }
            c0x3e2.e = scaleType;
            int i = this.f8163m.LIZ;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                str = "unknown";
                            } else {
                                str = "local";
                            }
                        } else {
                            str = "memory_bitmap";
                        }
                    } else {
                        str = "memory_encoded";
                    }
                } else {
                    str = "disk";
                }
            } else {
                str = "network";
            }
            c0x3e2.s = str;
            c0x3e2.invalidateSelf();
            if (closeableImage != null) {
                int width = closeableImage.getWidth();
                int height = closeableImage.getHeight();
                c0x3e2.b = width;
                c0x3e2.c = height;
                c0x3e2.invalidateSelf();
                c0x3e2.d = closeableImage.getSizeInBytes();
                try {
                    closeableImage.getFileSize();
                    return;
                } catch (Exception e) {
                    Class<?> cls = n;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateDebugOverlay setFileSize failed, exception is: ");
                    sb.append(e);
                    FLog.e(cls, StringBuilderCache.release(sb));
                    return;
                }
            }
            c0x3e2.b = -1;
            c0x3e2.c = -1;
            c0x3e2.d = -1;
            c0x3e2.f = -1;
            c0x3e2.g = -1;
            c0x3e2.a = "none";
            c0x3e2.invalidateSelf();
            c0x3e2.r = -1L;
            c0x3e2.s = null;
            c0x3e2.invalidateSelf();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (X.C2399681Iq3.isTracing() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        if (X.C2399681Iq3.isTracing() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        return r1;
     */
    @Override // com.facebook.drawee.controller.AbstractDraweeController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable createDrawable(com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage> r5) {
        /*
            r4 = this;
            com.facebook.common.references.CloseableReference r5 = (com.facebook.common.references.CloseableReference) r5
            boolean r0 = X.C2399681Iq3.isTracing()     // Catch: java.lang.Throwable -> L8f
            if (r0 == 0) goto Ld
            java.lang.String r0 = "PipelineDraweeController#createDrawable"
            X.C2399681Iq3.beginSection(r0)     // Catch: java.lang.Throwable -> L8f
        Ld:
            boolean r0 = com.facebook.common.references.CloseableReference.isValid(r5)     // Catch: java.lang.Throwable -> L8f
            com.facebook.common.internal.Preconditions.checkState(r0)     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r3 = r5.get()     // Catch: java.lang.Throwable -> L8f
            com.facebook.imagepipeline.image.CloseableImage r3 = (com.facebook.imagepipeline.image.CloseableImage) r3     // Catch: java.lang.Throwable -> L8f
            r4.LJI(r3)     // Catch: java.lang.Throwable -> L8f
            boolean r0 = r3 instanceof X.C1884870z2Y     // Catch: java.lang.Throwable -> L8f
            if (r0 == 0) goto L28
            X.0z2Y r3 = (X.C1884870z2Y) r3     // Catch: java.lang.Throwable -> L8f
            android.graphics.drawable.Drawable r1 = r3.getUnderlyingDrawable()     // Catch: java.lang.Throwable -> L8f
            goto L6f
        L28:
            com.facebook.common.internal.ImmutableList<com.facebook.imagepipeline.drawable.DrawableFactory> r0 = r4.i     // Catch: java.lang.Throwable -> L8f
            android.graphics.drawable.Drawable r1 = LJFF(r0, r3)     // Catch: java.lang.Throwable -> L8f
            if (r1 == 0) goto L31
            goto L65
        L31:
            com.facebook.common.internal.ImmutableList<com.facebook.imagepipeline.drawable.DrawableFactory> r0 = r4.b     // Catch: java.lang.Throwable -> L8f
            android.graphics.drawable.Drawable r1 = LJFF(r0, r3)     // Catch: java.lang.Throwable -> L8f
            if (r1 == 0) goto L40
            boolean r0 = X.C2399681Iq3.isTracing()
            if (r0 == 0) goto L78
            goto L6b
        L40:
            com.facebook.imagepipeline.core.ImagePipeline r0 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline()     // Catch: java.lang.Throwable -> L8f
            X.0z2k r0 = r0.getWebpOptSwitch()     // Catch: java.lang.Throwable -> L8f
            boolean r0 = r0.isEnableWebpFrameCacheKeyOpt()     // Catch: java.lang.Throwable -> L8f
            if (r0 != 0) goto L52
            r0 = 0
            r3.setSourceUri(r0)     // Catch: java.lang.Throwable -> L8f
        L52:
            X.0z2P r1 = r4.a     // Catch: java.lang.Throwable -> L8f
            android.graphics.drawable.Drawable r0 = r4.getDrawable()     // Catch: java.lang.Throwable -> L8f
            android.graphics.drawable.Drawable r1 = r1.createDrawable(r3, r0)     // Catch: java.lang.Throwable -> L8f
            if (r1 == 0) goto L79
            boolean r0 = X.C2399681Iq3.isTracing()
            if (r0 == 0) goto L78
            goto L6b
        L65:
            boolean r0 = X.C2399681Iq3.isTracing()
            if (r0 == 0) goto L78
        L6b:
            X.C2399681Iq3.endSection()
            return r1
        L6f:
            boolean r0 = X.C2399681Iq3.isTracing()
            if (r0 == 0) goto L78
            X.C2399681Iq3.endSection()
        L78:
            return r1
        L79:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException     // Catch: java.lang.Throwable -> L8f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8f
            java.lang.String r0 = "Unrecognized image class: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L8f
            r1.append(r3)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8f
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L8f
            throw r2     // Catch: java.lang.Throwable -> L8f
        L8f:
            r1 = move-exception
            boolean r0 = X.C2399681Iq3.isTracing()
            if (r0 == 0) goto L99
            X.C2399681Iq3.endSection()
        L99:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.drawee.backends.pipeline.PipelineDraweeController.createDrawable(java.lang.Object):android.graphics.drawable.Drawable");
    }

    public static Drawable LJFF(ImmutableList immutableList, CloseableImage closeableImage) {
        Drawable drawableCreateDrawable;
        if (immutableList == null) {
            return null;
        }
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            DrawableFactory drawableFactory = (DrawableFactory) it.next();
            if (drawableFactory.supportsImageType(closeableImage) && (drawableCreateDrawable = drawableFactory.createDrawable(closeableImage)) != null) {
                return drawableCreateDrawable;
            }
        }
        return null;
    }

    @Override // com.facebook.drawee.controller.AbstractDraweeController
    public final void onImageLoadedFromCacheImmediately(String str, CloseableReference<CloseableImage> closeableReference) {
        super.onImageLoadedFromCacheImmediately(str, closeableReference);
        synchronized (this) {
            ImageOriginListener imageOriginListener = this.l;
            if (imageOriginListener != null) {
                imageOriginListener.onImageLoaded(str, 5, true);
            }
            RequestListener requestListenerForRequest = ImagePipelineFactory.getInstance().getImagePipeline().getRequestListenerForRequest(getImageRequest(), LIZJ());
            requestListenerForRequest.onRequestStart(getImageRequest(), getCallerContext(), getId(), false);
            requestListenerForRequest.onRequestSuccess(getImageRequest(), getId(), false);
        }
    }

    public PipelineDraweeController(Resources resources, DeferredReleaser deferredReleaser, DrawableFactory drawableFactory, Executor executor, MemoryCache<CacheKey, CloseableImage> memoryCache, ImmutableList<DrawableFactory> immutableList) {
        InstrumentedMemoryCache<CacheKey, CloseableImage> bigImgBitmapMemoryCache;
        super(deferredReleaser, executor, null, null);
        this.a = new C1884780z2P(resources, drawableFactory);
        this.b = immutableList;
        this.c = memoryCache;
        if (ImagePipelineFactory.getInstance().isEnableBigImgCache()) {
            bigImgBitmapMemoryCache = ImagePipelineFactory.getInstance().getBigImgBitmapMemoryCache();
        } else {
            bigImgBitmapMemoryCache = null;
        }
        this.d = bigImgBitmapMemoryCache;
        this.e = ImagePipelineFactory.getInstance().isSplitPrefetchCache() ? ImagePipelineFactory.getInstance().getPrefetchImgBitmapMemoryCache() : null;
    }

    public final void LIZLLL(Supplier<DataSource<CloseableReference<CloseableImage>>> supplier, String str, CacheKey cacheKey, Object obj, ImmutableList<DrawableFactory> immutableList, ImageOriginListener imageOriginListener, ImageRequest imageRequest) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("PipelineDraweeController#initialize");
        }
        super.initialize(str, obj, imageRequest);
        this.g = supplier;
        LJI(null);
        this.f = cacheKey;
        this.i = immutableList;
        synchronized (this) {
            this.l = null;
        }
        LJI(null);
        LIZ(imageOriginListener);
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }
}
