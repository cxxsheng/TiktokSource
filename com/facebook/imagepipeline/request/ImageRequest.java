package com.facebook.imagepipeline.request;

import X.C1141340fhJ;
import X.C1791730wcK;
import X.C1884810z2S;
import X.C1884950z2g;
import X.C1887680z75;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Objects;
import com.facebook.common.media.MediaUtils;
import com.facebook.common.util.UriUtil;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imageutils.BitmapUtil;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes32.dex */
public class ImageRequest {
    public boolean isFallBackToMainMemory;
    public int mAwebpScanNumber;
    public final List<Uri> mBackupUris;
    public final C1884810z2S mBlurHashOptions;
    public final C1791730wcK mBytesRange;
    public final CacheChoice mCacheChoice;
    public C1884950z2g mCalculateColorConfig;
    public final String mCustomCacheName;
    public Map<String, String> mCustomParam;
    public boolean mHasDecodedThumb;
    public Map<String, String> mHttpHeader;
    public final ImageDecodeOptions mImageDecodeOptions;
    public final boolean mIsDiskCacheEnabled;
    public final boolean mIsMemoryCacheEnabled;
    public boolean mIsOptPrefetch;
    public boolean mIsPrefetch;
    public final boolean mIsResizedImageDiskCacheEnabled;
    public final boolean mLoadThumbnailOnly;
    public final boolean mLocalThumbnailPreviewsEnabled;
    public final RequestLevel mLowestPermittedRequestLevel;
    public boolean mMultiplexerEnabled;
    public boolean mNeedReplaceUri;
    public final Postprocessor mPostprocessor;
    public int mPreviewAlgo;
    public long mPreviewDecodeEnd;
    public long mPreviewDecodeTime;
    public int mPreviewDuration;
    public String mPreviewError;
    public boolean mPreviewUsed;
    public final boolean mProgressiveRenderingAnimatedEnabled;
    public final boolean mProgressiveRenderingEnabled;
    public final boolean mProgressiveRenderingHeicEnabled;
    public String mPublicKey;
    public final RequestListener mRequestListener;
    public final Priority mRequestPriority;
    public final ResizeOptions mResizeOptions;
    public final RotationOptions mRotationOptions;
    public int mSampleSize;
    public C1141340fhJ mSizeDeterminer;
    public File mSourceFile;
    public final Uri mSourceUri;
    public final int mSourceUriType;
    public int mTargetHeight;
    public int mTargetWidth;
    public boolean mThumbDataInFetch;
    public String mUrlKey;
    public boolean useSingleHeaderBlurhash;

    public enum CacheChoice {
        CUSTOM,
        SMALL,
        DEFAULT
    }

    public enum RequestLevel {
        FULL_FETCH(1),
        DISK_CACHE(2),
        ENCODED_MEMORY_CACHE(3),
        BITMAP_MEMORY_CACHE(4);

        public int mValue;

        public int getValue() {
            return this.mValue;
        }

        public static RequestLevel getMax(RequestLevel requestLevel, RequestLevel requestLevel2) {
            if (requestLevel.getValue() <= requestLevel2.getValue()) {
                return requestLevel2;
            }
            return requestLevel;
        }

        RequestLevel(int i) {
            this.mValue = i;
        }
    }

    public int getAwebpScanNumber() {
        return this.mAwebpScanNumber;
    }

    public List<Uri> getBackupUris() {
        return this.mBackupUris;
    }

    public C1884810z2S getBlurHashOptions() {
        return this.mBlurHashOptions;
    }

    public C1791730wcK getBytesRange() {
        return this.mBytesRange;
    }

    public CacheChoice getCacheChoice() {
        return this.mCacheChoice;
    }

    public C1884950z2g getCalculateColorConfig() {
        return this.mCalculateColorConfig;
    }

    public String getCustomCacheName() {
        return this.mCustomCacheName;
    }

    public Map<String, String> getCustomParam() {
        return this.mCustomParam;
    }

    public boolean getHasDecodedThumb() {
        return this.mHasDecodedThumb;
    }

    public Map<String, String> getHttpHeader() {
        return this.mHttpHeader;
    }

    public ImageDecodeOptions getImageDecodeOptions() {
        return this.mImageDecodeOptions;
    }

    public boolean getLocalThumbnailPreviewsEnabled() {
        return this.mLocalThumbnailPreviewsEnabled;
    }

    public RequestLevel getLowestPermittedRequestLevel() {
        return this.mLowestPermittedRequestLevel;
    }

    public Postprocessor getPostprocessor() {
        return this.mPostprocessor;
    }

    public int getPreviewAlgo() {
        return this.mPreviewAlgo;
    }

    public long getPreviewDecodeEnd() {
        return this.mPreviewDecodeEnd;
    }

    public long getPreviewDecodeTime() {
        return this.mPreviewDecodeTime;
    }

    public int getPreviewDuration() {
        return this.mPreviewDuration;
    }

    public String getPreviewError() {
        return this.mPreviewError;
    }

    public boolean getPreviewUsed() {
        return this.mPreviewUsed;
    }

    public Priority getPriority() {
        return this.mRequestPriority;
    }

    public boolean getProgressiveRenderingAnimatedEnabled() {
        return this.mProgressiveRenderingAnimatedEnabled;
    }

    public boolean getProgressiveRenderingEnabled() {
        return this.mProgressiveRenderingEnabled;
    }

    public boolean getProgressiveRenderingHeicEnabled() {
        return this.mProgressiveRenderingHeicEnabled;
    }

    public String getPublicKey() {
        return this.mPublicKey;
    }

    public RequestListener getRequestListener() {
        return this.mRequestListener;
    }

    public ResizeOptions getResizeOptions() {
        return this.mResizeOptions;
    }

    public RotationOptions getRotationOptions() {
        return this.mRotationOptions;
    }

    public int getSampleSize() {
        return this.mSampleSize;
    }

    public C1141340fhJ getSizeDeterminer() {
        return this.mSizeDeterminer;
    }

    public Uri getSourceUri() {
        return this.mSourceUri;
    }

    public int getSourceUriType() {
        return this.mSourceUriType;
    }

    public int getTargetHeight() {
        return this.mTargetHeight;
    }

    public int getTargetWidth() {
        return this.mTargetWidth;
    }

    public String getUrlKey() {
        return this.mUrlKey;
    }

    public boolean isDiskCacheEnabled() {
        return this.mIsDiskCacheEnabled;
    }

    public boolean isFallBackToMainMemory() {
        return this.isFallBackToMainMemory;
    }

    public boolean isMemoryCacheEnabled() {
        return this.mIsMemoryCacheEnabled;
    }

    public boolean isMultiplexerEnabled() {
        return this.mMultiplexerEnabled;
    }

    public boolean isNeedReplaceUri() {
        return this.mNeedReplaceUri;
    }

    public boolean isOptPrefetch() {
        return this.mIsOptPrefetch;
    }

    public boolean isPrefetch() {
        return this.mIsPrefetch;
    }

    public boolean isResizedImageDiskCacheEnabled() {
        return this.mIsResizedImageDiskCacheEnabled;
    }

    public boolean isThumbDataInFetch() {
        return this.mThumbDataInFetch;
    }

    public boolean isUseSingleHeaderBlurhash() {
        return this.useSingleHeaderBlurhash;
    }

    public boolean getAutoRotateEnabled() {
        return this.mRotationOptions.useImageMetadata();
    }

    public boolean getLoadThumbnailOnlyForAndroidSdkAboveQ() {
        if (Build.VERSION.SDK_INT >= 29 && this.mLoadThumbnailOnly) {
            return true;
        }
        return false;
    }

    public int getPreferredHeight() {
        ResizeOptions resizeOptions = this.mResizeOptions;
        if (resizeOptions != null) {
            return resizeOptions.height;
        }
        return (int) BitmapUtil.LIZIZ;
    }

    public int getPreferredWidth() {
        ResizeOptions resizeOptions = this.mResizeOptions;
        if (resizeOptions != null) {
            return resizeOptions.width;
        }
        return (int) BitmapUtil.LIZIZ;
    }

    public boolean isResizedImageDiskCacheActuallyEnabled() {
        if (isResizedImageDiskCacheEnabled() && getResizeOptions() != null) {
            return true;
        }
        return false;
    }

    public synchronized File getSourceFile() {
        if (this.mSourceFile == null) {
            this.mSourceFile = new File(this.mSourceUri.getPath());
        }
        return this.mSourceFile;
    }

    public int hashCode() {
        CacheKey postprocessorCacheKey;
        Postprocessor postprocessor = this.mPostprocessor;
        if (postprocessor != null) {
            postprocessorCacheKey = postprocessor.getPostprocessorCacheKey();
        } else {
            postprocessorCacheKey = null;
        }
        if (postprocessorCacheKey != null) {
            return Objects.hashCode(this.mCacheChoice, this.mSourceUri, this.mSourceFile, this.mBytesRange, null, this.mResizeOptions, this.mRotationOptions, postprocessorCacheKey, Boolean.valueOf(this.mLoadThumbnailOnly));
        }
        return Objects.hashCode(this.mCacheChoice, this.mSourceUri, this.mSourceFile, this.mBytesRange, this.mImageDecodeOptions, this.mResizeOptions, this.mRotationOptions, postprocessorCacheKey, Boolean.valueOf(this.mLoadThumbnailOnly));
    }

    public String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("uri", this.mSourceUri);
        stringHelper.add("cacheChoice", this.mCacheChoice);
        stringHelper.add("decodeOptions", this.mImageDecodeOptions);
        stringHelper.add("postprocessor", this.mPostprocessor);
        stringHelper.add("priority", this.mRequestPriority);
        stringHelper.add("resizeOptions", this.mResizeOptions);
        stringHelper.add("rotationOptions", this.mRotationOptions);
        stringHelper.add("bytesRange", this.mBytesRange);
        return stringHelper.toString();
    }

    public void setHasDecodedThumb(boolean z) {
        this.mHasDecodedThumb = z;
    }

    public void setHttpHeader(Map<String, String> map) {
        this.mHttpHeader = map;
    }

    public void setMultiplexerEnabled(boolean z) {
        this.mMultiplexerEnabled = z;
    }

    public void setPrefetchMark(boolean z) {
        this.mIsPrefetch = z;
    }

    public void setPreviewAlgo(int i) {
        this.mPreviewAlgo = i;
    }

    public void setPreviewDecodeEnd(long j) {
        this.mPreviewDecodeEnd = j;
    }

    public void setPreviewDecodeTime(long j) {
        this.mPreviewDecodeTime = j;
    }

    public void setPreviewDuration(int i) {
        this.mPreviewDuration = i;
    }

    public void setPreviewError(String str) {
        this.mPreviewError = str;
    }

    public void setPreviewUsed(boolean z) {
        this.mPreviewUsed = z;
    }

    public void setSizeDeterminer(C1141340fhJ c1141340fhJ) {
        this.mSizeDeterminer = c1141340fhJ;
    }

    public void setThumbDataInFetch(boolean z) {
        this.mThumbDataInFetch = z;
    }

    public static int getSourceUriType(Uri uri) {
        return getSourceUriType(uri, "");
    }

    public static ImageRequest fromFile(File file) {
        if (file == null) {
            return null;
        }
        return fromUri(UriUtil.getUriForFile(file));
    }

    public static ImageRequest fromUri(Uri uri) {
        if (uri == null) {
            return null;
        }
        return ImageRequestBuilder.newBuilderWithSource(uri).build();
    }

    public static ImageRequest fromUri(String str) {
        if (str != null && str.length() != 0) {
            return fromUri(Uri.parse(str));
        }
        return null;
    }

    public boolean equals(Object obj) {
        CacheKey postprocessorCacheKey;
        if (!(obj instanceof ImageRequest)) {
            return false;
        }
        ImageRequest imageRequest = (ImageRequest) obj;
        if (!Objects.equal(this.mSourceUri, imageRequest.mSourceUri) || !Objects.equal(this.mCacheChoice, imageRequest.mCacheChoice) || !Objects.equal(this.mSourceFile, imageRequest.mSourceFile) || !Objects.equal(this.mBytesRange, imageRequest.mBytesRange) || !Objects.equal(this.mImageDecodeOptions, imageRequest.mImageDecodeOptions) || !Objects.equal(this.mResizeOptions, imageRequest.mResizeOptions) || !Objects.equal(this.mRotationOptions, imageRequest.mRotationOptions) || this.mLoadThumbnailOnly != imageRequest.mLoadThumbnailOnly) {
            return false;
        }
        Postprocessor postprocessor = this.mPostprocessor;
        CacheKey postprocessorCacheKey2 = null;
        if (postprocessor != null) {
            postprocessorCacheKey = postprocessor.getPostprocessorCacheKey();
        } else {
            postprocessorCacheKey = null;
        }
        Postprocessor postprocessor2 = imageRequest.mPostprocessor;
        if (postprocessor2 != null) {
            postprocessorCacheKey2 = postprocessor2.getPostprocessorCacheKey();
        }
        return Objects.equal(postprocessorCacheKey, postprocessorCacheKey2);
    }

    public ImageRequest(ImageRequestBuilder imageRequestBuilder) {
        RotationOptions rotationOptions;
        this.mCacheChoice = imageRequestBuilder.getCacheChoice();
        Uri sourceUri = imageRequestBuilder.getSourceUri();
        this.mSourceUri = sourceUri;
        this.mBackupUris = imageRequestBuilder.getBackupUris();
        this.mSourceUriType = getSourceUriType(sourceUri, imageRequestBuilder.getMimeType());
        this.mProgressiveRenderingEnabled = imageRequestBuilder.isProgressiveRenderingEnabled();
        this.mProgressiveRenderingAnimatedEnabled = imageRequestBuilder.isProgressiveRenderingAnimatedEnabled();
        this.mProgressiveRenderingHeicEnabled = imageRequestBuilder.isProgressiveRenderingHeicEnabled();
        this.mLocalThumbnailPreviewsEnabled = imageRequestBuilder.isLocalThumbnailPreviewsEnabled();
        this.mLoadThumbnailOnly = imageRequestBuilder.getLoadThumbnailOnly();
        this.mImageDecodeOptions = imageRequestBuilder.getImageDecodeOptions();
        this.mResizeOptions = imageRequestBuilder.getResizeOptions();
        this.mBlurHashOptions = imageRequestBuilder.getBlurHashOptions();
        if (imageRequestBuilder.getRotationOptions() == null) {
            rotationOptions = RotationOptions.autoRotate();
        } else {
            rotationOptions = imageRequestBuilder.getRotationOptions();
        }
        this.mRotationOptions = rotationOptions;
        this.mBytesRange = imageRequestBuilder.getBytesRange();
        this.mRequestPriority = imageRequestBuilder.getRequestPriority();
        this.mLowestPermittedRequestLevel = imageRequestBuilder.getLowestPermittedRequestLevel();
        this.mIsDiskCacheEnabled = imageRequestBuilder.isDiskCacheEnabled();
        this.mIsResizedImageDiskCacheEnabled = imageRequestBuilder.isResizedImageDiskCacheEnabled();
        this.mIsMemoryCacheEnabled = imageRequestBuilder.isMemoryCacheEnabled();
        this.mPostprocessor = imageRequestBuilder.getPostprocessor();
        this.mRequestListener = imageRequestBuilder.getRequestListener();
        this.mCustomCacheName = imageRequestBuilder.getCustomCacheName();
        this.mMultiplexerEnabled = imageRequestBuilder.isMultiplexerEnabled();
        this.mNeedReplaceUri = imageRequestBuilder.isNeedReplaceUri();
        this.mHttpHeader = imageRequestBuilder.getHttpHeader();
        this.mAwebpScanNumber = imageRequestBuilder.getAwebpScanNumber();
        this.mCustomParam = imageRequestBuilder.getCustomParam();
        this.mPublicKey = imageRequestBuilder.getPublicKey();
        this.mUrlKey = imageRequestBuilder.getUrlKey();
        this.mIsOptPrefetch = imageRequestBuilder.isOptPrefetch();
        this.mSampleSize = imageRequestBuilder.getSampleSize();
        this.mTargetWidth = imageRequestBuilder.getTargetWidth();
        this.mTargetHeight = imageRequestBuilder.getTargetHeight();
        this.mIsPrefetch = imageRequestBuilder.getPrefetchMark();
        this.useSingleHeaderBlurhash = imageRequestBuilder.isUseSingleHeaderBlurhash();
        this.isFallBackToMainMemory = imageRequestBuilder.isFallBackToMainMemory();
        this.mCalculateColorConfig = imageRequestBuilder.getCalculateColorConfig();
    }

    public static int getSourceUriType(Uri uri, String str) {
        String strSubstring;
        String lowerCase;
        if (uri == null) {
            return -1;
        }
        if (UriUtil.isNetworkUri(uri)) {
            return 0;
        }
        if (UriUtil.isLocalFileUri(uri)) {
            String path = uri.getPath();
            int iLastIndexOf = path.lastIndexOf(46);
            String mimeTypeFromExtension = null;
            if (iLastIndexOf >= 0 && iLastIndexOf != path.length() - 1 && (strSubstring = path.substring(iLastIndexOf + 1)) != null && (mimeTypeFromExtension = C1887680z75.LIZJ.get((lowerCase = strSubstring.toLowerCase(Locale.US)))) == null && (mimeTypeFromExtension = C1887680z75.LIZ.getMimeTypeFromExtension(lowerCase)) == null) {
                mimeTypeFromExtension = MediaUtils.LIZ.get(lowerCase);
            }
            if (MediaUtils.isVideo(mimeTypeFromExtension)) {
                return 2;
            }
            return 3;
        }
        if (UriUtil.isLocalContentUri(uri)) {
            if (!TextUtils.isEmpty(str)) {
                if (MediaUtils.isVideo(str)) {
                    return 9;
                }
                if (MediaUtils.isPhoto(str)) {
                    return 10;
                }
                return 4;
            }
            return 4;
        }
        if (UriUtil.isLocalAssetUri(uri)) {
            return 5;
        }
        if (UriUtil.isLocalResourceUri(uri)) {
            return 6;
        }
        if (UriUtil.isDataUri(uri)) {
            return 7;
        }
        if (!UriUtil.isQualifiedResourceUri(uri)) {
            return -1;
        }
        return 8;
    }
}
