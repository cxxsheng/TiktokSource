package com.bytedance.lynx.hybrid.resource.loader;

import X.C1562100qdx;
import X.C1562160qe3;
import X.C1562170qe4;
import X.C1562300qeH;
import X.C1562850qfA;
import X.C1562950qfK;
import X.C1563220qfl;
import X.C1563260qfp;
import X.C1563330qfw;
import X.C595820NIj;
import X.InterfaceC595830NIk;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceFrom;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.resource.model.ResourceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AssetsLoader extends IHybridResourceLoader {
    public final String LIZ = "BuildIn";

    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final void cancelLoad() {
    }

    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final String getTAG() {
        return this.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1563220qfl LIZIZ(android.net.Uri r9) throws java.io.IOException {
        /*
            java.lang.String r2 = r9.getScheme()
            if (r2 == 0) goto Lcf
            int r1 = r2.hashCode()
            r0 = -1408207997(0xffffffffac107383, float:-2.0527753E-12)
            if (r1 != r0) goto Lcf
            java.lang.String r8 = "assets"
            boolean r0 = r2.equals(r8)
            if (r0 == 0) goto Lcf
            java.lang.String r2 = r9.getAuthority()
            java.lang.String r7 = "absolute"
            r5 = 0
            if (r2 == 0) goto L88
            int r1 = r2.hashCode()
            r0 = -554435892(0xffffffffdef3facc, float:-8.7902942E18)
            if (r1 == r0) goto L43
            r0 = 1728122231(0x67010d77, float:6.0943366E23)
            if (r1 != r0) goto L88
            boolean r0 = r2.equals(r7)
            if (r0 == 0) goto L88
            java.lang.String r0 = r9.getPath()
            java.lang.String r6 = java.lang.String.valueOf(r0)
        L3c:
            X.0qeF r0 = X.C1562300qeH.LIZ
            android.app.Application r0 = r0.LIZJ
            if (r0 != 0) goto L8e
            goto L8b
        L43:
            java.lang.String r0 = "relative"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L88
            java.lang.String r3 = r9.getPath()
            r2 = 0
            if (r3 == 0) goto L75
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 != 0) goto L75
            r0 = 0
        L59:
            java.lang.String r6 = "offline"
            if (r0 != 0) goto L3c
            java.lang.String r1 = "/"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r3, r1, r2, r0, r5)
            if (r0 == 0) goto L77
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r3)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L3c
        L75:
            r0 = 1
            goto L59
        L77:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "offline/"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L3c
        L88:
            java.lang.String r6 = ""
            goto L3c
        L8b:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Exception -> L97
        L8e:
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: java.lang.Exception -> L97
            java.io.InputStream r5 = r0.open(r6)     // Catch: java.lang.Exception -> L97
            goto La3
        L97:
            r4 = move-exception
            java.lang.String r3 = "c.b.ly.hy.res2.loa.ass15"
            java.lang.String r2 = "loass1str1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        La3:
            X.0qfl r3 = new X.0qfl
            r3.<init>()
            X.0qfp r2 = new X.0qfp
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            android.net.Uri$Builder r0 = r0.scheme(r8)
            android.net.Uri$Builder r0 = r0.authority(r7)
            android.net.Uri$Builder r1 = r0.path(r6)
            java.lang.String r0 = "Uri.Builder()\n    .schem…RITY_ABSOLUTE).path(path)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            android.net.Uri r1 = r1.build()
            java.lang.String r0 = "Uri.Builder()\n    .schem…raPart(sourceUri).build()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            r2.<init>(r5, r1)
            r3.LIZ = r2
            return r3
        Lcf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "error scheme"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.hybrid.resource.loader.AssetsLoader.LIZIZ(android.net.Uri):X.0qfl");
    }

    public final C1563220qfl LIZ(String str) {
        String strSubstring;
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptAssetRequest# url=");
        sb.append(str);
        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
        C1562160qe3 c1562160qe3LIZ = C1562300qeH.LIZ.LIZ(getService());
        if (c1562160qe3LIZ.LIZIZ.isEmpty()) {
            Intrinsics.checkExpressionValueIsNotNull(Uri.parse(str), "Uri.parse(url)");
            return new C1563220qfl();
        }
        ArrayList arrayList = new ArrayList();
        List<String> list = c1562160qe3LIZ.LIZIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (String str2 : list) {
            if (C1562170qe4.LIZLLL(str2)) {
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2);
                Intrinsics.checkExpressionValueIsNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "Pattern.compile(it)");
                arrayList.add(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
            }
            arrayList2.add(Unit.INSTANCE);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Matcher matcher = ((Pattern) arrayList.get(i)).matcher(str);
            if (matcher.find()) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null);
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, "#", 0, false, 6, (Object) null);
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iIndexOf$default, iIndexOf$default2);
                if (iCoerceAtMost == -1) {
                    iCoerceAtMost = RangesKt___RangesKt.coerceAtLeast(iIndexOf$default, iIndexOf$default2);
                }
                if (iCoerceAtMost != -1) {
                    int iEnd = matcher.end();
                    if (str != null) {
                        strSubstring = str.substring(iEnd, iCoerceAtMost);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                } else {
                    int iEnd2 = matcher.end();
                    if (str != null) {
                        strSubstring = str.substring(iEnd2);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                }
                if (StringsKt__StringsJVMKt.endsWith$default(strSubstring, "/", false, 2, null)) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                if (!TextUtils.isEmpty(strSubstring)) {
                    return LIZIZ(C1562950qfK.LIZ(strSubstring));
                }
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(Uri.parse(str), "Uri.parse(url)");
        return new C1563220qfl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final ResourceInfo loadSync(final ResourceInfo resourceInfo, TaskConfig taskConfig) throws InterruptedException {
        C595820NIj.LIZIZ("start to sync load from assets", null, null, 6);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        loadAsync(resourceInfo, taskConfig, new Function1<ResourceInfo, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.loader.AssetsLoader.loadSync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.lynx.hybrid.resource.model.ResourceInfo] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo2) throws JSONException {
                objectRef.element = resourceInfo2;
                JSONArray pipelineStatus = resourceInfo.getPipelineStatus();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", AssetsLoader.this.LIZ);
                jSONObject.put("status", "success");
                pipelineStatus.put(jSONObject);
                countDownLatch.countDown();
                return Unit.INSTANCE;
            }
        }, new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.loader.AssetsLoader.loadSync.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                JSONArray pipelineStatus = resourceInfo.getPipelineStatus();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", AssetsLoader.this.LIZ);
                jSONObject.put("status", "fail");
                jSONObject.put("message", String.valueOf(th.getMessage()));
                pipelineStatus.put(jSONObject);
                countDownLatch.countDown();
                return Unit.INSTANCE;
            }
        });
        countDownLatch.await(taskConfig.LIZJ, TimeUnit.MILLISECONDS);
        return (ResourceInfo) objectRef.element;
    }

    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final void loadAsync(ResourceInfo resourceInfo, TaskConfig taskConfig, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12) throws JSONException {
        boolean z;
        String channel;
        String bundle;
        String path;
        InputStream inputStream;
        Uri uri;
        String path2;
        InputStream inputStream2;
        Uri uri2;
        C1563330qfw c1563330qfw = new C1563330qfw();
        InputStream inputStream3 = null;
        C595820NIj.LIZIZ("start to async load from assets", null, null, 6);
        if (taskConfig.getDisableAssetsLoader()) {
            if (resourceInfo instanceof C1562850qfA) {
                resourceInfo.getClass();
            }
            function12.invoke(new Throwable("buildIn disable"));
            return;
        }
        boolean z2 = false;
        if (taskConfig.getChannel().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String strSubstring = "";
        if (z) {
            C1562100qdx c1562100qdx = resourceInfo.LJIIJJI;
            if (c1562100qdx == null || !c1562100qdx.LIZJ || (channel = c1562100qdx.LIZ) == null) {
                channel = "";
            }
        } else {
            channel = taskConfig.getChannel();
        }
        if (taskConfig.getBundle().length() == 0) {
            C1562100qdx c1562100qdx2 = resourceInfo.LJIIJJI;
            if (c1562100qdx2 == null || (bundle = c1562100qdx2.LIZIZ()) == null) {
                bundle = "";
            }
        } else {
            bundle = taskConfig.getBundle();
        }
        if (channel.length() == 0) {
            z2 = true;
        }
        if (z2) {
            if (resourceInfo instanceof C1562850qfA) {
                resourceInfo.getClass();
                JSONObject performanceInfo = resourceInfo.getPerformanceInfo();
                if (performanceInfo != null) {
                    performanceInfo.put("b_total", c1563330qfw.LIZIZ());
                }
            }
            function12.invoke(new Exception("buildIn Channel/Bundle invalid"));
            return;
        }
        try {
            C1563220qfl c1563220qflLIZIZ = LIZIZ(C1562950qfK.LIZ(C1562170qe4.LIZ(channel, bundle)));
            C1563260qfp c1563260qfpLIZIZ = c1563220qflLIZIZ.LIZIZ();
            if (c1563260qfpLIZIZ != null) {
                inputStream3 = c1563260qfpLIZIZ.LIZ;
            }
            try {
                if (inputStream3 == null) {
                    String string = resourceInfo.getSrcUri().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "input.srcUri.toString()");
                    C1563220qfl c1563220qflLIZ = LIZ(string);
                    C1563260qfp c1563260qfpLIZIZ2 = c1563220qflLIZ.LIZIZ();
                    if (c1563260qfpLIZIZ2 != null && c1563260qfpLIZIZ2.LIZ != null) {
                        C1563260qfp c1563260qfpLIZIZ3 = c1563220qflLIZ.LIZIZ();
                        if (c1563260qfpLIZIZ3 == null || (uri2 = c1563260qfpLIZIZ3.LIZIZ) == null || (path2 = uri2.getPath()) == null) {
                            path2 = "";
                        }
                        if (C1562170qe4.LIZLLL(path2)) {
                            strSubstring = path2.substring(1, path2.length());
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        }
                        resourceInfo.LJFF = strSubstring;
                        if (c1563260qfpLIZIZ3 == null) {
                            inputStream2 = null;
                        } else {
                            inputStream2 = c1563260qfpLIZIZ3.LIZ;
                        }
                        resourceInfo.LJIIJ = inputStream2;
                        resourceInfo.LJI = ResourceType.ASSET;
                        resourceInfo.LJII = ResourceFrom.BUILTIN;
                        resourceInfo.LJIIIIZZ = true;
                        JSONArray pipelineStatus = resourceInfo.getPipelineStatus();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", "BUILDIN");
                        jSONObject.put("status", "success");
                        pipelineStatus.put(jSONObject);
                        JSONObject performanceInfo2 = resourceInfo.getPerformanceInfo();
                        if (performanceInfo2 != null) {
                            performanceInfo2.put("b_total", c1563330qfw.LIZIZ());
                        }
                        function1.invoke(resourceInfo);
                        return;
                    }
                    if (resourceInfo instanceof C1562850qfA) {
                    }
                    JSONObject performanceInfo3 = resourceInfo.getPerformanceInfo();
                    if (performanceInfo3 != null) {
                        performanceInfo3.put("b_total", c1563330qfw.LIZIZ());
                    }
                    function12.invoke(new FileNotFoundException("buildIn File Not Found"));
                    return;
                }
                C1563260qfp c1563260qfpLIZIZ4 = c1563220qflLIZIZ.LIZIZ();
                JSONArray pipelineStatus2 = resourceInfo.getPipelineStatus();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", "BUILDIN");
                jSONObject2.put("status", "success");
                pipelineStatus2.put(jSONObject2);
                if (c1563260qfpLIZIZ4 == null || (uri = c1563260qfpLIZIZ4.LIZIZ) == null || (path = uri.getPath()) == null) {
                    path = "";
                }
                if (C1562170qe4.LIZLLL(path)) {
                    strSubstring = path.substring(1, path.length());
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                resourceInfo.LJFF = strSubstring;
                if (c1563260qfpLIZIZ4 == null) {
                    inputStream = null;
                } else {
                    inputStream = c1563260qfpLIZIZ4.LIZ;
                }
                resourceInfo.LJIIJ = inputStream;
                resourceInfo.LJI = ResourceType.ASSET;
                resourceInfo.LJII = ResourceFrom.BUILTIN;
                resourceInfo.LJIIIIZZ = true;
                JSONObject performanceInfo4 = resourceInfo.getPerformanceInfo();
                if (performanceInfo4 != null) {
                    performanceInfo4.put("b_total", c1563330qfw.LIZIZ());
                }
                function1.invoke(resourceInfo);
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.loa.ass15", "loas", "java/lang/Exception", ProfileManager.VERSION);
                JSONObject performanceInfo5 = resourceInfo.getPerformanceInfo();
                if (performanceInfo5 != null) {
                    performanceInfo5.put("b_total", c1563330qfw.LIZIZ());
                }
                if (resourceInfo instanceof C1562850qfA) {
                    e.getMessage();
                }
                function12.invoke(e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
