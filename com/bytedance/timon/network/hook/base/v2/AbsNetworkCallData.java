package com.bytedance.timon.network.hook.base.v2;

import X.InterfaceC1242370iKG;
import X.InterfaceC1242590iKc;
import android.net.Uri;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public abstract class AbsNetworkCallData implements InterfaceC1242370iKG, InterfaceC1242590iKc {
    public final long LIZ = System.currentTimeMillis();
    public final Uri LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final Map<String, List<String>> LJII() {
        return (Map) this.LJFF.getValue();
    }

    @Override // X.InterfaceC1242370iKG
    public final long LJI() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1242310iKA
    public final String getUrl() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1242310iKA
    public final String source() {
        return this.LJII;
    }

    @Override // X.InterfaceC1242310iKA
    public final Map<String, List<String>> getQueries() {
        return LJII();
    }

    @Override // X.InterfaceC1242310iKA
    public final String getHost() {
        return (String) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1242310iKA
    public final String getSchema() {
        return (String) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1242310iKA
    public final String getPath() {
        return StringsKt__StringsKt.trimEnd((String) this.LJ.getValue(), '/');
    }

    public AbsNetworkCallData(String str, String str2) {
        Object objCreateFailure;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        try {
            objCreateFailure = Uri.parse(str2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ba.v2.AbsNetworkCallData", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.LIZIZ = (Uri) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.timon.network.hook.base.v2.AbsNetworkCallData$schema$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String scheme;
                Uri uri = this.this$0.LIZIZ;
                if (uri != null && (scheme = uri.getScheme()) != null) {
                    return scheme;
                }
                return "";
            }
        });
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.timon.network.hook.base.v2.AbsNetworkCallData$host$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String host;
                Uri uri = this.this$0.LIZIZ;
                if (uri != null && (host = uri.getHost()) != null) {
                    return host;
                }
                return "";
            }
        });
        this.LJ = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.timon.network.hook.base.v2.AbsNetworkCallData$path$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String path;
                Uri uri = this.this$0.LIZIZ;
                if (uri != null && (path = uri.getPath()) != null) {
                    return path;
                }
                return "";
            }
        });
        this.LJFF = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, List<? extends String>>>() { // from class: com.bytedance.timon.network.hook.base.v2.AbsNetworkCallData$query$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, List<? extends String>> invoke() {
                Uri uri = this.this$0.LIZIZ;
                if (uri != null && !uri.isOpaque()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Set<String> queryParameterNames = this.this$0.LIZIZ.getQueryParameterNames();
                    if (queryParameterNames != null) {
                        for (String it : queryParameterNames) {
                            Intrinsics.checkExpressionValueIsNotNull(it, "it");
                            List<String> queryParameters = this.this$0.LIZIZ.getQueryParameters(it);
                            Intrinsics.checkExpressionValueIsNotNull(queryParameters, "uri.getQueryParameters(it)");
                            linkedHashMap.put(it, queryParameters);
                        }
                        return linkedHashMap;
                    }
                    return linkedHashMap;
                }
                return new LinkedHashMap();
            }
        });
        this.LJI = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.timon.network.hook.base.v2.AbsNetworkCallData$normalizedPath$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String str3 = (String) this.this$0.LJ.getValue();
                if (Build.VERSION.SDK_INT >= 26) {
                    return Paths.get(str3, new String[0]).normalize().toString();
                }
                return new File(str3).getCanonicalPath();
            }
        });
    }
}
