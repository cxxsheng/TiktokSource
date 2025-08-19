package com.bytedance.ies.security.fp;

import X.C2063007vt;
import X.C459520HtL;
import android.content.Context;
import android.net.Uri;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes3.dex */
public final class FileProviderUsedDetectorImpl {
    public static final FileProviderUsedDetectorImpl LIZ = new FileProviderUsedDetectorImpl();
    public static final File LIZIZ = new File("/");
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"root-path", "files-path", "cache-path", "external-path", "external-files-path", "external-cache-path", "external-media-path"});
    public static final Map<String, List<C459520HtL>> LIZLLL = new ConcurrentHashMap();
    public static final Lazy LJ;

    static {
        new Gson();
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(108));
    }

    public final boolean LIZ(final Context context, final Uri shareUri, final File file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareUri, "shareUri");
        Intrinsics.checkNotNullParameter(file, "file");
        Lazy lazy = LJ;
        if (!((C2063007vt) lazy.getValue()).LIZIZ()) {
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (CollectionsKt___CollectionsKt.contains(((C2063007vt) lazy.getValue()).LJ(), shareUri.getAuthority())) {
            final Throwable th = new Throwable("Illegal FileProvider Used, Path Must Be Pri-Dir");
            List<String> list = ((C2063007vt) lazy.getValue()).LIZ().get(shareUri.getAuthority());
            String path = shareUri.getPath();
            if (path != null && list != null) {
                for (String str : list) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('/');
                    sb.append(str);
                    if (StringsKt__StringsJVMKt.startsWith$default(path, StringBuilderCache.release(sb), false, 2, null)) {
                        booleanRef.element = true;
                    }
                }
            }
            Task.callInBackground(new Callable() { // from class: X.0HtJ
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:115:0x026d  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x0170  */
                /* JADX WARN: Removed duplicated region for block: B:72:0x0178  */
                /* JADX WARN: Removed duplicated region for block: B:87:0x01cc  */
                /* JADX WARN: Type inference failed for: r0v59, types: [java.util.concurrent.ConcurrentHashMap] */
                /* JADX WARN: Type inference failed for: r1v28, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r1v29, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r1v31, types: [java.lang.Object] */
                /* JADX WARN: Type inference failed for: r1v34, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r1v35, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r9v1 */
                /* JADX WARN: Type inference failed for: r9v2, types: [X.0HtL] */
                /* JADX WARN: Type inference failed for: r9v3 */
                /* JADX WARN: Type inference failed for: r9v4, types: [X.0HtL] */
                /* JADX WARN: Type inference failed for: r9v5 */
                /* JADX WARN: Type inference failed for: r9v6 */
                /* JADX WARN: Type inference failed for: r9v7 */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 714
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC459500HtJ.call():java.lang.Object");
                }
            });
        }
        return booleanRef.element;
    }
}
