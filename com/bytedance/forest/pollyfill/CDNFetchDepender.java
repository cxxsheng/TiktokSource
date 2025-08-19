package com.bytedance.forest.pollyfill;

import X.C1530850ppY;
import X.C1531210pq8;
import android.net.Uri;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CDNFetchDepender {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(110));
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"x-gecko-proxy-pkgid", "content-type", "content-length", "content-encoding", "x-gecko-proxy-logid", "x-gecko-proxy-tvid", "x-tos-version-id", "x-bdcdn-cache-status", "x-cache", "x-response-cache", "x-tt-trace-host", "via"});

    public static File LIZJ() {
        return (File) LIZ.getValue();
    }

    public static String LIZ(String str) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : GeckoXAdapter.Companion.getCDNMultiVersionCommonParams().entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "builder.build().toString()");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(String str, File file, C1530850ppY c1530850ppY) {
        String name;
        TTNetDepender.LJ.getClass();
        if (file == null || (name = file.getName()) == null) {
            name = "";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        C1531210pq8.LIZ(str, c1530850ppY.LJI, null, new ALambdaS156S1100000_31(name, objectRef, 6), null);
        Boolean boolValueOf = (Boolean) objectRef.element;
        if (boolValueOf == null) {
            JSONObject jSONObject = DownloadDepender.LIZIZ;
            if (file != null) {
                DownloadInfo downloadInfo = Downloader.getInstance(Forest.Companion.getApp()).getDownloadInfo(str, file.getParent());
                if (downloadInfo != null) {
                    boolValueOf = Boolean.valueOf(downloadInfo.cacheExpierd());
                } else {
                    return true;
                }
            } else {
                boolValueOf = Boolean.TRUE;
            }
            if (boolValueOf == null) {
                return true;
            }
        }
        return boolValueOf.booleanValue();
    }
}
