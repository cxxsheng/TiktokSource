package com.bytedance.lynx.hybrid.resource.model;

import X.C1562100qdx;
import X.C1562930qfI;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ResourceInfo {
    public WebResourceResponse LIZ;
    public String LIZJ;
    public String LIZLLL;
    public final Uri LJ;
    public String LJFF;
    public ResourceType LJI;
    public ResourceFrom LJII;
    public boolean LJIIIIZZ;
    public long LJIIIZ;
    public InputStream LJIIJ;
    public C1562100qdx LJIIJJI;
    public long LJIIL;
    public JSONObject LJIILIIL = null;
    public JSONArray LIZIZ = new JSONArray();

    public final String getContainerID() {
        return this.LIZLLL;
    }

    public final String getFilePath() {
        return this.LJFF;
    }

    public final ResourceFrom getFrom() {
        return this.LJII;
    }

    public final JSONObject getPerformanceInfo() {
        return this.LJIILIIL;
    }

    public final JSONArray getPipelineStatus() {
        return this.LIZIZ;
    }

    public final Uri getSrcUri() {
        return this.LJ;
    }

    public final WebResourceResponse getWebResourceResponse() {
        return this.LIZ;
    }

    public final boolean isCache() {
        return this.LJIIIIZZ;
    }

    public InputStream LIZJ() {
        String str = this.LJFF;
        if (str == null) {
            str = "";
        }
        File file = new File(str);
        InputStream inputStream = this.LJIIJ;
        if (inputStream == null) {
            if (file.exists()) {
                return new FileInputStream(file);
            }
            return null;
        }
        return inputStream;
    }

    public final String LIZ() {
        ResourceFrom resourceFrom = this.LJII;
        if (resourceFrom != null) {
            int i = C1562930qfI.LIZIZ[resourceFrom.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return BuiltinFetcher.BUILTIN_DIR;
                        }
                    } else {
                        if (this.LJIIIIZZ) {
                            return "cdnCache";
                        }
                        return "cdn";
                    }
                } else {
                    if (this.LJI != ResourceType.ASSET) {
                        return BuiltinFetcher.BUILTIN_DIR;
                    }
                    return "buildin";
                }
            } else {
                if (this.LJIIIIZZ) {
                    return "gecko";
                }
                return "geckoUpdate";
            }
        }
        return "unknown";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[srcUri=");
        sb.append(this.LJ);
        sb.append(", filePath=");
        sb.append(this.LJFF);
        sb.append(", type=");
        sb.append(this.LJI);
        sb.append(',');
        sb.append("from=");
        sb.append(this.LJII);
        sb.append(", fileStream=");
        sb.append(this.LJIIJ);
        sb.append(", model=");
        sb.append(this.LJIIJJI);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static File LIZIZ(ResourceInfo resourceInfo) {
        String str = resourceInfo.LJFF;
        if (str == null) {
            str = "";
        }
        ResourceType resourceType = resourceInfo.LJI;
        if (resourceType != null && C1562930qfI.LIZ[resourceType.ordinal()] == 1) {
            return new File(str);
        }
        return new File(str);
    }

    public ResourceInfo(Uri uri, String str, ResourceType resourceType, ResourceFrom resourceFrom, boolean z, long j, boolean z2, InputStream inputStream, C1562100qdx c1562100qdx, String str2, long j2) {
        this.LJ = uri;
        this.LJFF = str;
        this.LJI = resourceType;
        this.LJII = resourceFrom;
        this.LJIIIIZZ = z;
        this.LJIIIZ = j;
        this.LJIIJ = inputStream;
        this.LJIIJJI = c1562100qdx;
        this.LJIIL = j2;
    }
}
