package com.facebook.imagepipeline.cache;

import X.C1888460z8L;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes32.dex */
public class DefaultCacheKeyFactory implements CacheKeyFactory {
    public static DefaultCacheKeyFactory sInstance;
    public Set<String> cacheKeepHostAllowSet;
    public String[] cacheKeepHostAllowlist;
    public boolean cacheKeyOnlyPath;
    public boolean cacheKeyUseSet;
    public Set<String> cacheNoHostAllowSet;
    public String[] cacheNoHostAllowlist;
    public boolean ignoreHttpScheme;
    public boolean ignoreRotationOptions;
    public boolean useUriWithoutHost;
    public boolean useUriWithoutHostBlackList;

    public Uri getCacheKeySourceUri(Uri uri) {
        return uri;
    }

    private boolean isKeepHostCollectionEmpty() {
        return isHostCollectionEmpty(this.cacheKeepHostAllowlist, this.cacheKeepHostAllowSet);
    }

    private boolean isNoHostCollectionEmpty() {
        return isHostCollectionEmpty(this.cacheNoHostAllowlist, this.cacheNoHostAllowSet);
    }

    public static synchronized DefaultCacheKeyFactory getInstance() {
        if (sInstance == null) {
            sInstance = new DefaultCacheKeyFactory();
        }
        return sInstance;
    }

    private void generateCacheSet() {
        String[] strArr = this.cacheNoHostAllowlist;
        if (strArr != null && strArr.length > 0) {
            this.cacheNoHostAllowSet = new HashSet(Arrays.asList(this.cacheNoHostAllowlist));
            this.cacheNoHostAllowlist = null;
        }
        String[] strArr2 = this.cacheKeepHostAllowlist;
        if (strArr2 != null && strArr2.length > 0) {
            this.cacheKeepHostAllowSet = new HashSet(Arrays.asList(this.cacheKeepHostAllowlist));
            this.cacheKeepHostAllowlist = null;
        }
    }

    public void setCacheKeyOnlyPath(boolean z) {
        this.cacheKeyOnlyPath = z;
    }

    public void setIgnoreHttpScheme(boolean z) {
        this.ignoreHttpScheme = z;
    }

    public void setIgnoreRotationOptions(boolean z) {
        this.ignoreRotationOptions = z;
    }

    public void setCacheKeyUseSet(boolean z) {
        this.cacheKeyUseSet = z;
        if (z) {
            generateCacheSet();
        }
    }

    private boolean isInKeepHostCollection(String str) {
        return isInHostCollection(str, this.cacheKeepHostAllowlist, this.cacheKeepHostAllowSet);
    }

    private boolean isInNoHostCollection(String str) {
        return isInHostCollection(str, this.cacheNoHostAllowlist, this.cacheNoHostAllowSet);
    }

    public String getCacheKeySourceUriStr(Uri uri) {
        if (this.useUriWithoutHost) {
            return getUriCacheKey(uri);
        }
        return uri.toString();
    }

    private String getUriCacheKey(Uri uri) {
        if (uri == null) {
            return "";
        }
        if (!"http".equals(uri.getScheme()) && !"https".equals(uri.getScheme())) {
            return uri.toString();
        }
        if (this.useUriWithoutHostBlackList) {
            if (isKeepHostCollectionEmpty()) {
                return toStringWithoutHost(uri);
            }
            String host = uri.getHost();
            if (host != null && !isInKeepHostCollection(host)) {
                return toStringWithoutHost(uri);
            }
            return uri.toString();
        }
        if (isNoHostCollectionEmpty()) {
            return uri.toString();
        }
        String host2 = uri.getHost();
        if (host2 != null && isInNoHostCollection(host2)) {
            return toStringWithoutHost(uri);
        }
        return uri.toString();
    }

    private String toStringWithoutHost(Uri uri) {
        StringBuilder sb = new StringBuilder();
        if (!this.ignoreHttpScheme) {
            sb.append(uri.getScheme());
            sb.append(Constants.COLON_SEPARATOR);
        }
        if (uri.getEncodedAuthority() != null) {
            sb.append("//");
        }
        String encodedPath = uri.getEncodedPath();
        if (encodedPath != null) {
            sb.append(encodedPath);
        }
        if (this.cacheKeyOnlyPath) {
            return sb.toString();
        }
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery != null) {
            sb.append("?");
            sb.append(encodedQuery);
        }
        String encodedFragment = uri.getEncodedFragment();
        if (encodedFragment != null) {
            sb.append("#");
            sb.append(encodedFragment);
        }
        return sb.toString();
    }

    public void setUseUriWithoutHost(boolean z, String[] strArr) {
        this.useUriWithoutHost = z;
        this.cacheNoHostAllowlist = strArr;
        if (this.cacheKeyUseSet) {
            generateCacheSet();
        }
    }

    public void setUseUriWithoutHostBlackList(boolean z, String[] strArr) {
        this.useUriWithoutHostBlackList = z;
        this.cacheKeepHostAllowlist = strArr;
        if (this.cacheKeyUseSet) {
            generateCacheSet();
        }
    }

    private boolean isHostCollectionEmpty(String[] strArr, Set<String> set) {
        if (this.cacheKeyUseSet) {
            if (set != null && set.size() > 0) {
                return false;
            }
            return true;
        }
        if (strArr != null && strArr.length > 0) {
            return false;
        }
        return true;
    }

    @Override // com.facebook.imagepipeline.cache.CacheKeyFactory
    public CacheKey getEncodedCacheKey(ImageRequest imageRequest, Object obj) {
        return getEncodedCacheKey(imageRequest, imageRequest.getSourceUri(), obj);
    }

    @Override // com.facebook.imagepipeline.cache.CacheKeyFactory
    public CacheKey getResizedImageCacheKey(ImageRequest imageRequest, Object obj) {
        Uri sourceUri = imageRequest.getSourceUri();
        getCacheKeySourceUri(sourceUri);
        final String string = sourceUri.toString();
        final ResizeOptions resizeOptions = imageRequest.getResizeOptions();
        final File sourceFile = imageRequest.getSourceFile();
        return new CacheKey(string, resizeOptions, sourceFile) { // from class: X.0wG0
            public final String LIZ;
            public final ResizeOptions LIZIZ;
            public final String LIZJ;
            public final int LIZLLL;

            @Override // com.facebook.cache.common.CacheKey
            public int hashCode() {
                return this.LIZLLL;
            }

            @Override // com.facebook.cache.common.CacheKey
            public String getUriString() {
                return toString();
            }

            @Override // com.facebook.cache.common.CacheKey
            public String toString() {
                return String.format(null, "%s_%s_%s_%d", this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL));
            }

            @Override // com.facebook.cache.common.CacheKey
            public boolean containsUri(Uri uri) {
                return this.LIZ.contains(uri.toString());
            }

            @Override // com.facebook.cache.common.CacheKey
            public boolean equals(Object obj2) {
                if (obj2 == this) {
                    return true;
                }
                if (!(obj2 instanceof C1777890wG0)) {
                    return false;
                }
                C1777890wG0 c1777890wG0 = (C1777890wG0) obj2;
                if (this.LIZLLL == c1777890wG0.LIZLLL && this.LIZ.equals(c1777890wG0.LIZ) && this.LIZIZ.equals(c1777890wG0.LIZIZ) && this.LIZJ.equals(c1777890wG0.LIZJ)) {
                    return true;
                }
                return false;
            }

            {
                Preconditions.checkNotNull(string);
                String str = string;
                this.LIZ = str;
                Preconditions.checkNotNull(resizeOptions);
                this.LIZIZ = resizeOptions;
                StringBuilder sb = StringBuilderCache.get();
                Preconditions.checkNotNull(sourceFile);
                sb.append(Long.toString(sourceFile.lastModified()));
                sb.append(Long.toString(sourceFile.length()));
                this.LIZJ = StringBuilderCache.release(sb);
                int iHashCode = str.hashCode();
                this.LIZLLL = ((((iHashCode + 31) * 31) + resizeOptions.hashCode()) * 31) + str.hashCode();
            }
        };
    }

    @Override // com.facebook.imagepipeline.cache.CacheKeyFactory
    public CacheKey getBitmapCacheKey(ImageRequest imageRequest, Object obj) {
        RotationOptions rotationOptions;
        Uri sourceUri = imageRequest.getSourceUri();
        getCacheKeySourceUri(sourceUri);
        String cacheKeySourceUriStr = getCacheKeySourceUriStr(sourceUri);
        ResizeOptions resizeOptions = imageRequest.getResizeOptions();
        if (this.ignoreRotationOptions) {
            rotationOptions = null;
        } else {
            rotationOptions = imageRequest.getRotationOptions();
        }
        return new C1888460z8L(cacheKeySourceUriStr, resizeOptions, rotationOptions, imageRequest.getImageDecodeOptions(), null, null, obj);
    }

    @Override // com.facebook.imagepipeline.cache.CacheKeyFactory
    public CacheKey getPostprocessedBitmapCacheKey(ImageRequest imageRequest, Object obj) {
        CacheKey postprocessorCacheKey;
        String name;
        Postprocessor postprocessor = imageRequest.getPostprocessor();
        RotationOptions rotationOptions = null;
        if (postprocessor != null) {
            postprocessorCacheKey = postprocessor.getPostprocessorCacheKey();
            name = postprocessor.getClass().getName();
        } else {
            postprocessorCacheKey = null;
            name = null;
        }
        Uri sourceUri = imageRequest.getSourceUri();
        getCacheKeySourceUri(sourceUri);
        String cacheKeySourceUriStr = getCacheKeySourceUriStr(sourceUri);
        ResizeOptions resizeOptions = imageRequest.getResizeOptions();
        if (!this.ignoreRotationOptions) {
            rotationOptions = imageRequest.getRotationOptions();
        }
        return new C1888460z8L(cacheKeySourceUriStr, resizeOptions, rotationOptions, imageRequest.getImageDecodeOptions(), postprocessorCacheKey, name, obj);
    }

    @Override // com.facebook.imagepipeline.cache.CacheKeyFactory
    public CacheKey getEncodedCacheKey(ImageRequest imageRequest, Uri uri, Object obj) {
        getCacheKeySourceUri(uri);
        return new SimpleCacheKey(getCacheKeySourceUriStr(uri));
    }

    private boolean isInHostCollection(String str, String[] strArr, Set<String> set) {
        if (this.cacheKeyUseSet) {
            if (set.contains(str)) {
                return true;
            }
        } else {
            for (String str2 : strArr) {
                if (str2 != null && str.endsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
