package com.lynx.tasm.ui.image.helper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.PooledByteBufferInputStream;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.ui.image.ImageRequestJobScheduler;
import com.lynx.tasm.ui.image.fresco.BaseRoundedCornerPostprocessor;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes32.dex */
public class BigImageDrawingHelper {
    public ImageLoaderCallback mCallback;
    public int mDisplayCnt;
    public boolean mIsNoSubSampleMode;
    public Handler mMainHandler;
    public Tile mTile;
    public static int maxTileWidth = Math.min(3379, 3379);
    public static int maxTileHeight = Math.min(3379, 3379);

    public interface ImageLoaderCallback {
        void onImageLoadFailed(String str);

        void onImageLoadSuccess(Tile tile);
    }

    public void destroy() {
        Tile tile = this.mTile;
        if (tile != null) {
            tile.destroy();
        }
        this.mTile = null;
    }

    public static class Tile {
        public ImageBaseData mData;
        public Bitmap mMap;
        public CloseableReference<CloseableImage> mRef;
        public Rect mSourceRect;
        public Rect mTargetRect;
        public int mSampleSize = 1;
        public boolean mIsLoadFromMemory = true;

        public void destroy() {
            Bitmap bitmap = this.mMap;
            if (bitmap != null && !bitmap.isRecycled() && !this.mIsLoadFromMemory) {
                this.mMap.recycle();
                this.mMap = null;
            }
            CloseableReference<CloseableImage> closeableReference = this.mRef;
            if (closeableReference != null) {
                closeableReference.close();
            }
        }

        public Tile(ImageBaseData imageBaseData) {
            this.mData = imageBaseData;
        }
    }

    public void setCnt(int i) {
        this.mDisplayCnt = i;
        destroy();
    }

    public static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void saveTile(final Tile tile) {
        this.mMainHandler.post(new Runnable() { // from class: com.lynx.tasm.ui.image.helper.BigImageDrawingHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BigImageDrawingHelper.this.saveTileSync(tile);
            }
        });
    }

    public static Point getMaxBitmapDimensions(Canvas canvas) {
        return new Point(Math.min(canvas.getMaximumBitmapWidth(), maxTileWidth), Math.min(canvas.getMaximumBitmapHeight(), maxTileHeight));
    }

    public static class ImageBaseData {
        public String mCapInsets;
        public String mCapInsetsScale;
        public int mCnt;
        public float mHeight;
        public Point mMax;
        public boolean mRepeat;
        public ScalingUtils.ScaleType mType;
        public String mUrl;
        public float mWidth;

        public static ImageBaseData clone(ImageBaseData imageBaseData) {
            String strCopyValueOf = null;
            if (imageBaseData == null) {
                return null;
            }
            if (!TextUtils.isEmpty(imageBaseData.mUrl)) {
                strCopyValueOf = String.copyValueOf(imageBaseData.mUrl.toCharArray());
            }
            return new ImageBaseData(imageBaseData.mCnt, imageBaseData.mWidth, imageBaseData.mHeight, imageBaseData.mRepeat, imageBaseData.mType, strCopyValueOf, imageBaseData.mMax, imageBaseData.mCapInsets, imageBaseData.mCapInsetsScale);
        }

        public ImageBaseData(int i, float f, float f2, boolean z, ScalingUtils.ScaleType scaleType, String str, Point point, String str2, String str3) {
            this.mCnt = i;
            this.mWidth = f;
            this.mHeight = f2;
            this.mRepeat = z;
            this.mType = scaleType;
            this.mUrl = str;
            this.mMax = new Point(point.x, point.y);
            this.mCapInsets = str2;
            this.mCapInsetsScale = str3;
        }
    }

    public void saveTileSync(Tile tile) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (tile != null && (bitmap = tile.mMap) != null && !bitmap.isRecycled()) {
            if (tile.mData.mCnt != this.mDisplayCnt) {
                tile.destroy();
                return;
            }
            Tile tile2 = this.mTile;
            if (tile2 == null || (bitmap2 = tile2.mMap) == null || (bitmap2.getWidth() < tile.mMap.getWidth() && this.mTile.mMap.getHeight() < tile.mMap.getHeight())) {
                destroy();
                this.mTile = tile;
                ImageLoaderCallback imageLoaderCallback = this.mCallback;
                if (imageLoaderCallback != null) {
                    imageLoaderCallback.onImageLoadSuccess(tile);
                }
            }
        }
    }

    public BigImageDrawingHelper(ImageLoaderCallback imageLoaderCallback, int i) {
        this.mCallback = imageLoaderCallback;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BigImageDrawingHelper_<init>_mMainHandler");
        this.mMainHandler = transmitHandler;
        this.mDisplayCnt = i;
    }

    private void cacheBitmap(final Bitmap bitmap, final ImageRequest imageRequest) {
        if (imageRequest != null && bitmap != null) {
            LynxThreadPool.getBriefIOExecutor().execute(new Runnable() { // from class: com.lynx.tasm.ui.image.helper.BigImageDrawingHelper.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Fresco.getImagePipeline().getBitmapMemoryCache().cache(Fresco.getImagePipeline().getCacheKeyFactory().getBitmapCacheKey(imageRequest, null), CloseableReference.of(new CloseableStaticBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, false), SimpleBitmapReleaser.getInstance(), ImmutableQualityInfo.FULL_QUALITY, 0)));
                }
            });
        }
    }

    private void loadBitmapFromMemory(ImageRequest imageRequest, ImageBaseData imageBaseData) {
        CloseableReference<CloseableImage> closeableReferenceM680clone;
        if (imageRequest == null) {
            return;
        }
        try {
            CacheKey bitmapCacheKey = Fresco.getImagePipeline().getCacheKeyFactory().getBitmapCacheKey(imageRequest, null);
            if (Fresco.getImagePipeline().getBitmapMemoryCache().get(bitmapCacheKey) != null && (closeableReferenceM680clone = Fresco.getImagePipeline().getBitmapMemoryCache().get(bitmapCacheKey).m680clone()) != null && closeableReferenceM680clone.get() != null && (closeableReferenceM680clone.get() instanceof CloseableStaticBitmap)) {
                Bitmap underlyingBitmap = ((CloseableStaticBitmap) closeableReferenceM680clone.get()).getUnderlyingBitmap();
                Tile tile = getTile(imageBaseData, underlyingBitmap.getWidth(), underlyingBitmap.getHeight());
                if (tile != null) {
                    tile.mRef = closeableReferenceM680clone;
                    tile.mMap = underlyingBitmap;
                    saveTileSync(tile);
                }
            }
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadBitmapFromMemory failed: ");
            sb.append(th.toString());
            LLog.e("BigImageDrawingHelper", StringBuilderCache.release(sb));
        }
    }

    public Tile loadBitmapFromAssetSync(Context context, ImageBaseData imageBaseData) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(imageBaseData.mUrl.substring(9));
            BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpen, false);
            BitmapFactory.Options options = new BitmapFactory.Options();
            Tile tile = getTile(imageBaseData, bitmapRegionDecoderNewInstance.getWidth(), bitmapRegionDecoderNewInstance.getHeight());
            if (tile != null) {
                options.inSampleSize = tile.mSampleSize;
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                tile.mMap = bitmapRegionDecoderNewInstance.decodeRegion(tile.mSourceRect, options);
                tile.mIsLoadFromMemory = false;
            }
            bitmapRegionDecoderNewInstance.recycle();
            inputStreamOpen.close();
            return tile;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadBitmapFromAssetSync error: ");
            sb.append(th.getMessage());
            LLog.e("LynxImageHelper", StringBuilderCache.release(sb));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.lynx.tasm.ui.image.helper.BigImageDrawingHelper.Tile loadBitmapFromDiskSync(com.facebook.imagepipeline.request.ImageRequest r7, com.lynx.tasm.ui.image.helper.BigImageDrawingHelper.ImageBaseData r8) {
        /*
            r6 = this;
            r5 = 0
            if (r8 == 0) goto L7f
            java.lang.String r0 = r8.mUrl
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L7f
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipelineFactory()
            com.facebook.cache.disk.FileCache r2 = r0.getMainFileCache()
            com.facebook.cache.common.SimpleCacheKey r1 = new com.facebook.cache.common.SimpleCacheKey
            java.lang.String r0 = r8.mUrl
            r1.<init>(r0)
            com.facebook.binaryresource.BinaryResource r2 = r2.getResource(r1)
            com.facebook.binaryresource.FileBinaryResource r2 = (com.facebook.binaryresource.FileBinaryResource) r2
            r4 = 0
            if (r2 == 0) goto L29
            java.io.File r0 = r2.getFile()
            if (r0 != 0) goto L44
        L29:
            boolean r0 = r6.mIsNoSubSampleMode
            if (r0 == 0) goto L7f
            java.lang.String r1 = r8.mUrl
            java.lang.String r0 = "://"
            int r0 = r1.indexOf(r0)
            java.lang.String r1 = r8.mUrl
            if (r0 <= 0) goto L42
            int r0 = r0 + 3
        L3b:
            java.lang.String r0 = r1.substring(r0)
            if (r0 != 0) goto L4c
            goto L44
        L42:
            r0 = 0
            goto L3b
        L44:
            java.io.File r0 = r2.getFile()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = r0.getPath()     // Catch: java.lang.Throwable -> L7b
        L4c:
            android.graphics.BitmapRegionDecoder r3 = android.graphics.BitmapRegionDecoder.newInstance(r0, r4)     // Catch: java.lang.Throwable -> L7b
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L7b
            r2.<init>()     // Catch: java.lang.Throwable -> L7b
            int r0 = r3.getWidth()     // Catch: java.lang.Throwable -> L7b
            float r1 = (float) r0     // Catch: java.lang.Throwable -> L7b
            int r0 = r3.getHeight()     // Catch: java.lang.Throwable -> L7b
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L7b
            com.lynx.tasm.ui.image.helper.BigImageDrawingHelper$Tile r1 = r6.getTile(r8, r1, r0)     // Catch: java.lang.Throwable -> L7b
            if (r1 == 0) goto L77
            int r0 = r1.mSampleSize     // Catch: java.lang.Throwable -> L7b
            r2.inSampleSize = r0     // Catch: java.lang.Throwable -> L7b
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> L7b
            r2.inPreferredConfig = r0     // Catch: java.lang.Throwable -> L7b
            android.graphics.Rect r0 = r1.mSourceRect     // Catch: java.lang.Throwable -> L7b
            android.graphics.Bitmap r0 = r3.decodeRegion(r0, r2)     // Catch: java.lang.Throwable -> L7b
            r1.mMap = r0     // Catch: java.lang.Throwable -> L7b
            r1.mIsLoadFromMemory = r4     // Catch: java.lang.Throwable -> L7b
        L77:
            r3.recycle()     // Catch: java.lang.Throwable -> L7b
            return r1
        L7b:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L7f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.ui.image.helper.BigImageDrawingHelper.loadBitmapFromDiskSync(com.facebook.imagepipeline.request.ImageRequest, com.lynx.tasm.ui.image.helper.BigImageDrawingHelper$ImageBaseData):com.lynx.tasm.ui.image.helper.BigImageDrawingHelper$Tile");
    }

    private void drawScaleImage(Canvas canvas, Tile tile) {
        Bitmap bitmap;
        if (tile != null && (bitmap = tile.mMap) != null && !bitmap.isRecycled()) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            ImageBaseData imageBaseData = tile.mData;
            if (imageBaseData.mType == ScalingUtils.ScaleType.FIT_CENTER && imageBaseData.mRepeat) {
                Bitmap bitmap2 = this.mTile.mMap;
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                Matrix matrix = new Matrix();
                float fMin = Math.min((canvas.getWidth() * 1.0f) / this.mTile.mMap.getWidth(), (canvas.getHeight() * 1.0f) / this.mTile.mMap.getHeight());
                matrix.postScale(fMin, fMin);
                bitmapShader.setLocalMatrix(matrix);
                paint.setShader(bitmapShader);
                canvas.drawRect(new Rect(0, 0, canvas.getWidth(), canvas.getHeight()), paint);
                return;
            }
            Matrix matrix2 = new Matrix();
            Rect rect = this.mTile.mTargetRect;
            matrix2.preTranslate(rect.left, rect.top);
            Tile tile2 = this.mTile;
            if (tile2.mIsLoadFromMemory) {
                Rect rect2 = tile2.mTargetRect;
                Rect rect3 = tile2.mSourceRect;
                matrix2.postScale(((rect2.right - rect2.left) * 1.0f) / (rect3.right - rect3.left), ((rect2.bottom - rect2.top) * 1.0f) / (rect3.bottom - rect3.top));
                canvas.drawBitmap(this.mTile.mMap, matrix2, paint);
                return;
            }
            Rect rect4 = tile2.mTargetRect;
            float width = ((rect4.right - rect4.left) * 1.0f) / tile2.mMap.getWidth();
            Rect rect5 = this.mTile.mTargetRect;
            matrix2.postScale(width, ((rect5.bottom - rect5.top) * 1.0f) / r2.mMap.getHeight());
            canvas.drawBitmap(this.mTile.mMap, matrix2, paint);
        }
    }

    private void loadBitmap(Context context, ImageRequest imageRequest, ImageBaseData imageBaseData) {
        loadOriginBitmap(context, imageRequest, imageBaseData);
        loadBitmapFromMemory(imageRequest, imageBaseData);
    }

    private void loadOriginBitmap(final Context context, final ImageRequest imageRequest, final ImageBaseData imageBaseData) {
        if (imageBaseData != null && !TextUtils.isEmpty(imageBaseData.mUrl)) {
            final ImageBaseData imageBaseDataClone = ImageBaseData.clone(imageBaseData);
            ImageRequestJobScheduler.instance().scheduleAsync(new Runnable() { // from class: com.lynx.tasm.ui.image.helper.BigImageDrawingHelper.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String str = imageBaseDataClone.mUrl;
                        if (str != null && str.startsWith("asset")) {
                            Tile tileLoadBitmapFromAssetSync = BigImageDrawingHelper.this.loadBitmapFromAssetSync(context, imageBaseDataClone);
                            if (tileLoadBitmapFromAssetSync != null) {
                                BigImageDrawingHelper.this.saveTile(tileLoadBitmapFromAssetSync);
                                return;
                            }
                            return;
                        }
                        Tile tileLoadBitmapFromDiskSync = BigImageDrawingHelper.this.loadBitmapFromDiskSync(imageRequest, imageBaseDataClone);
                        if (tileLoadBitmapFromDiskSync != null) {
                            BigImageDrawingHelper.this.saveTile(tileLoadBitmapFromDiskSync);
                        } else {
                            BigImageDrawingHelper.this.loadBitmapFromRemote(context, imageRequest, imageBaseData);
                        }
                    } catch (Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadOriginBitmap failed: ");
                        sb.append(th.toString());
                        LLog.e("BigImageDrawingHelper", StringBuilderCache.release(sb));
                    }
                }
            });
        }
    }

    public void loadBitmapFromRemote(Context context, ImageRequest imageRequest, final ImageBaseData imageBaseData) {
        if (imageBaseData != null && !TextUtils.isEmpty(imageBaseData.mUrl)) {
            LLog.d("LynxImageHelper", "loadBitmapFromRemote");
            Uri uri = Uri.parse(imageBaseData.mUrl);
            ImagePipeline imagePipeline = Fresco.getImagePipeline();
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            ByteDanceFrescoUtils.fixAnimationBug(imageRequestBuilderNewBuilderWithSource);
            imagePipeline.fetchEncodedImage(imageRequestBuilderNewBuilderWithSource.build(), context).subscribe(new BaseDataSubscriber<CloseableReference<PooledByteBuffer>>() { // from class: com.lynx.tasm.ui.image.helper.BigImageDrawingHelper.4
                @Override // com.facebook.datasource.BaseDataSubscriber
                public void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                    String string;
                    ImageBaseData imageBaseData2;
                    Throwable failureCause = dataSource.getFailureCause();
                    if (failureCause != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadBitmapFromRemote failed: ");
                        sb.append(failureCause.toString());
                        LLog.e("LynxImageHelper", StringBuilderCache.release(sb));
                    }
                    BigImageDrawingHelper bigImageDrawingHelper = BigImageDrawingHelper.this;
                    if (bigImageDrawingHelper.mCallback != null) {
                        Tile tile = bigImageDrawingHelper.mTile;
                        if (tile != null && (imageBaseData2 = tile.mData) != null && imageBaseData2.mUrl != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Android BigImageDrawingHelper loading image from remote failed, and the url is ");
                            sb2.append(BigImageDrawingHelper.this.mTile.mData.mUrl);
                            sb2.append(". The Fresco throw error msg is ");
                            sb2.append(failureCause.toString());
                            string = StringBuilderCache.release(sb2);
                        } else if (failureCause != null) {
                            string = failureCause.toString();
                        } else {
                            string = "";
                        }
                        BigImageDrawingHelper.this.mCallback.onImageLoadFailed(string);
                    }
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) throws IOException {
                    CloseableReference<PooledByteBuffer> result;
                    PooledByteBufferInputStream pooledByteBufferInputStream;
                    String string;
                    ImageBaseData imageBaseData2;
                    if (dataSource.isFinished() && (result = dataSource.getResult()) != null) {
                        CloseableReference<PooledByteBuffer> closeableReferenceM680clone = result.m680clone();
                        try {
                            pooledByteBufferInputStream = new PooledByteBufferInputStream(closeableReferenceM680clone.get());
                            try {
                                BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance((InputStream) pooledByteBufferInputStream, false);
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                Tile tile = BigImageDrawingHelper.this.getTile(imageBaseData, bitmapRegionDecoderNewInstance.getWidth(), bitmapRegionDecoderNewInstance.getHeight());
                                if (tile != null) {
                                    options.inSampleSize = tile.mSampleSize;
                                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                    tile.mMap = bitmapRegionDecoderNewInstance.decodeRegion(tile.mSourceRect, options);
                                    tile.mIsLoadFromMemory = false;
                                    BigImageDrawingHelper.this.saveTile(tile);
                                }
                                bitmapRegionDecoderNewInstance.recycle();
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    BigImageDrawingHelper bigImageDrawingHelper = BigImageDrawingHelper.this;
                                    if (bigImageDrawingHelper.mCallback != null) {
                                        Tile tile2 = bigImageDrawingHelper.mTile;
                                        if (tile2 != null && (imageBaseData2 = tile2.mData) != null && imageBaseData2.mUrl != null) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Android BigImageDrawingHelper loading image from remote onNewResultImpl failed, and the url is ");
                                            sb.append(BigImageDrawingHelper.this.mTile.mData.mUrl);
                                            sb.append(". The Fresco throw error msg is ");
                                            sb.append(th.toString());
                                            string = StringBuilderCache.release(sb);
                                        } else {
                                            string = th.toString();
                                        }
                                        BigImageDrawingHelper.this.mCallback.onImageLoadFailed(string);
                                    }
                                } finally {
                                    BigImageDrawingHelper.closeQuietly(pooledByteBufferInputStream);
                                    result.close();
                                    closeableReferenceM680clone.close();
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            pooledByteBufferInputStream = null;
                        }
                    }
                }
            }, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor());
        }
    }

    public Tile getTile(ImageBaseData imageBaseData, float f, float f2) {
        if (f != 0.0f && f2 != 0.0f && imageBaseData.mWidth != 0.0f && imageBaseData.mHeight != 0.0f) {
            Tile tile = new Tile(imageBaseData);
            ScalingUtils.ScaleType scaleType = imageBaseData.mType;
            if (scaleType == ScalingUtils.ScaleType.CENTER) {
                tile.mSourceRect = new Rect();
                Rect rect = new Rect();
                tile.mTargetRect = rect;
                float f3 = imageBaseData.mWidth;
                if (f <= f3) {
                    Rect rect2 = tile.mSourceRect;
                    rect2.left = 0;
                    rect2.right = (int) f;
                    rect.left = (int) ((f3 - f) / 2.0f);
                    rect.right = (int) ((f3 + f) / 2.0f);
                } else {
                    Rect rect3 = tile.mSourceRect;
                    float f4 = (f - f3) / 2.0f;
                    rect3.left = (int) f4;
                    rect3.right = (int) (f - f4);
                    rect.left = 0;
                    rect.right = (int) f3;
                }
                float f5 = imageBaseData.mHeight;
                if (f2 <= f5) {
                    Rect rect4 = tile.mSourceRect;
                    rect4.top = 0;
                    rect4.bottom = (int) f2;
                    rect.top = (int) ((f5 - f2) / 2.0f);
                    rect.bottom = (int) ((f5 + f2) / 2.0f);
                } else {
                    Rect rect5 = tile.mSourceRect;
                    float f6 = (f2 - f5) / 2.0f;
                    rect5.top = (int) f6;
                    rect5.bottom = (int) (f2 - f6);
                    rect.top = 0;
                    rect.bottom = (int) f5;
                }
                Rect rect6 = tile.mSourceRect;
                float f7 = rect6.right - rect6.left;
                float f8 = rect6.bottom - rect6.top;
                tile.mSampleSize = calculateInSampleSize(imageBaseData.mMax, f7, f8, f7, f8);
            } else if (scaleType == ScalingUtils.ScaleType.FIT_CENTER) {
                float f9 = imageBaseData.mWidth / f;
                float f10 = imageBaseData.mHeight / f2;
                Rect rect7 = new Rect();
                tile.mSourceRect = rect7;
                rect7.top = 0;
                rect7.bottom = (int) f2;
                rect7.left = 0;
                rect7.right = (int) f;
                Rect rect8 = new Rect();
                tile.mTargetRect = rect8;
                if (f9 <= f10) {
                    float f11 = f9 * f2;
                    rect8.left = 0;
                    rect8.right = (int) imageBaseData.mWidth;
                    float f12 = imageBaseData.mHeight;
                    rect8.top = (int) ((f12 - f11) / 2.0f);
                    rect8.bottom = (int) ((f12 + f11) / 2.0f);
                } else {
                    float f13 = f10 * f;
                    rect8.top = 0;
                    rect8.bottom = (int) imageBaseData.mHeight;
                    float f14 = imageBaseData.mWidth;
                    rect8.left = (int) ((f14 - f13) / 2.0f);
                    rect8.right = (int) ((f14 + f13) / 2.0f);
                }
                tile.mSampleSize = calculateInSampleSize(imageBaseData.mMax, rect8.right - rect8.left, rect8.bottom - rect8.top, f, f2);
            } else if (scaleType == ScalingUtils.ScaleType.CENTER_CROP) {
                float f15 = imageBaseData.mWidth / f;
                float f16 = imageBaseData.mHeight / f2;
                Rect rect9 = new Rect();
                tile.mTargetRect = rect9;
                rect9.top = 0;
                rect9.bottom = (int) imageBaseData.mHeight;
                rect9.left = 0;
                rect9.right = (int) imageBaseData.mWidth;
                Rect rect10 = new Rect();
                tile.mSourceRect = rect10;
                if (f15 >= f16) {
                    float f17 = imageBaseData.mHeight / f15;
                    rect10.left = 0;
                    rect10.right = (int) f;
                    rect10.top = (int) ((f2 - f17) / 2.0f);
                    rect10.bottom = (int) ((f2 + f17) / 2.0f);
                } else {
                    float f18 = imageBaseData.mWidth / f16;
                    rect10.left = (int) ((f - f18) / 2.0f);
                    rect10.right = (int) ((f + f18) / 2.0f);
                    rect10.top = 0;
                    rect10.bottom = (int) f2;
                }
                tile.mSampleSize = calculateInSampleSize(imageBaseData.mMax, imageBaseData.mWidth, imageBaseData.mHeight, rect10.right - rect10.left, rect10.bottom - rect10.top);
            } else {
                tile.mSourceRect = new Rect(0, 0, (int) f, (int) f2);
                tile.mTargetRect = new Rect(0, 0, (int) imageBaseData.mWidth, (int) imageBaseData.mHeight);
                tile.mSampleSize = calculateInSampleSize(imageBaseData.mMax, imageBaseData.mWidth, imageBaseData.mHeight, f, f2);
            }
            if (this.mIsNoSubSampleMode) {
                tile.mSampleSize = 1;
            }
            return tile;
        }
        return null;
    }

    public boolean drawBigImage(Context context, Canvas canvas, ImageRequest imageRequest, ImageBaseData imageBaseData) {
        return drawBigImage(context, canvas, imageRequest, imageBaseData, DisplayMetricsHolder.getRealScreenDisplayMetrics(context));
    }

    public boolean drawImageWithoutSubSample(Context context, Canvas canvas, ImageRequest imageRequest, ImageBaseData imageBaseData) {
        this.mIsNoSubSampleMode = true;
        Tile tile = this.mTile;
        if (tile != null && tile.mMap != null && tile.mData.mCnt == imageBaseData.mCnt) {
            drawScaleImage(canvas, tile);
            return true;
        }
        destroy();
        loadBitmap(context, imageRequest, imageBaseData);
        drawScaleImage(canvas, this.mTile);
        return true;
    }

    public boolean drawImageWithCapInsets(Context context, Canvas canvas, ImageRequest imageRequest, ImageBaseData imageBaseData) {
        Bitmap bitmap;
        this.mIsNoSubSampleMode = true;
        Tile tile = this.mTile;
        if (tile == null || tile.mMap == null || tile.mData.mCnt != imageBaseData.mCnt) {
            destroy();
            loadBitmap(context, imageRequest, imageBaseData);
        }
        Tile tile2 = this.mTile;
        if (tile2 != null && (bitmap = tile2.mMap) != null) {
            BaseRoundedCornerPostprocessor.customDraw((int) imageBaseData.mWidth, (int) imageBaseData.mHeight, bitmap.getWidth(), this.mTile.mMap.getHeight(), imageBaseData.mType, imageBaseData.mCapInsets, imageBaseData.mCapInsetsScale, canvas, this.mTile.mMap);
            return true;
        }
        return false;
    }

    private int calculateInSampleSize(Point point, float f, float f2, float f3, float f4) {
        if (f4 != 0.0f && f3 != 0.0f) {
            float fMin = Math.min(Math.min(f / f3, f2 / f4), Math.min(point.x / f3, point.y / f4));
            int i = (int) (f3 * fMin);
            int i2 = (int) (fMin * f4);
            if (i != 0 && i2 != 0) {
                float f5 = i2;
                int i3 = 1;
                if (f4 > f5 || f3 > i) {
                    int iRound = Math.round(f4 / f5);
                    int iRound2 = Math.round(f3 / i);
                    if (iRound >= iRound2) {
                        iRound = iRound2;
                    }
                    while (true) {
                        int i4 = i3 * 2;
                        if (i4 > iRound) {
                            break;
                        }
                        i3 = i4;
                    }
                }
                return i3;
            }
        }
        return 32;
    }

    public boolean drawBigImage(Context context, Canvas canvas, ImageRequest imageRequest, ImageBaseData imageBaseData, DisplayMetrics displayMetrics) {
        if (displayMetrics == null || imageBaseData == null || (imageBaseData.mWidth <= displayMetrics.widthPixels * 3 && imageBaseData.mHeight <= displayMetrics.heightPixels && !imageBaseData.mRepeat)) {
            return false;
        }
        this.mIsNoSubSampleMode = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("drawBigImage: w:");
        sb.append(imageBaseData.mWidth);
        sb.append(", h:");
        sb.append(imageBaseData.mHeight);
        LLog.d("LynxImageHelper", StringBuilderCache.release(sb));
        Tile tile = this.mTile;
        if (tile != null && tile.mMap != null && tile.mData.mCnt == imageBaseData.mCnt) {
            drawScaleImage(canvas, tile);
            return true;
        }
        destroy();
        loadBitmap(context, imageRequest, imageBaseData);
        drawScaleImage(canvas, this.mTile);
        return true;
    }
}
