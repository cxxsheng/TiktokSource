package com.bytedance.ies.bullet.kit.resourceloader.loader;

import X.C1530020poD;
import X.C1530060poH;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS109S0400000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class AssetsLoader extends IXResourceLoader {
    public final String LIZ = "BuildIn";

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void cancelLoad() {
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final String getTAG() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssetsLoader@");
        sb.append(this);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1530060poH LIZIZ(android.net.Uri r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.kit.resourceloader.loader.AssetsLoader.LIZIZ(android.net.Uri):X.0poH");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final ResourceInfo loadSync(ResourceInfo input, TaskConfig config) throws InterruptedException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", config.getResourceLoaderSession());
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XResourceLoader", "start to sync load from assets", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString())), loggerContext);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        loadAsync(input, config, new ALambdaS109S0400000_31(objectRef, (Ref.ObjectRef<ResourceInfo>) input, (ResourceInfo) countDownLatch, (CountDownLatch) this, (AssetsLoader) 5), new ALambdaS109S0400000_31(input, booleanRef, countDownLatch, this, 6));
        countDownLatch.await(config.getLoadTimeOut(), TimeUnit.MILLISECONDS);
        hybridLogger.i("XResourceLoader", "AssetsLoader sync load from assets", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("success", Boolean.valueOf(booleanRef.element))), loggerContext);
        return (ResourceInfo) objectRef.element;
    }

    public static C1530060poH LIZ(String str, String str2) {
        Object objCreateFailure;
        String strSubstring;
        RLLogger rLLogger = RLLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptAssetRequest# url=");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        rLLogger.getClass();
        RLLogger.LIZ(strRelease);
        ResourceLoaderConfig resourceConfig = ResourceLoader.INSTANCE.with(str2, "default_bid").getResourceConfig();
        if (resourceConfig.getPrefix().isEmpty()) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
            return new C1530060poH(uri);
        }
        ArrayList arrayList = new ArrayList();
        List<String> prefix = resourceConfig.getPrefix();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(prefix, 10));
        for (String str3 : prefix) {
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str3)) {
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str3);
                Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(it)");
                arrayList.add(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
            }
            arrayList2.add(Unit.INSTANCE);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                objCreateFailure = ((Pattern) arrayList.get(i)).matcher(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.loa.ass15", "intass1re", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Matcher matcher = (Matcher) objCreateFailure;
            if (matcher != null && matcher.find()) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null);
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, "#", 0, false, 6, (Object) null);
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iIndexOf$default, iIndexOf$default2);
                if (iCoerceAtMost == -1) {
                    iCoerceAtMost = RangesKt___RangesKt.coerceAtLeast(iIndexOf$default, iIndexOf$default2);
                }
                if (iCoerceAtMost != -1) {
                    strSubstring = str.substring(matcher.end(), iCoerceAtMost);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = str.substring(matcher.end());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                if (StringsKt__StringsJVMKt.endsWith$default(strSubstring, "/", false, 2, null)) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                if (!TextUtils.isEmpty(strSubstring)) {
                    return LIZIZ(C1530020poD.LIZ(strSubstring));
                }
            }
        }
        Uri uri2 = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(url)");
        return new C1530060poH(uri2);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0165 A[Catch: Exception -> 0x0334, TryCatch #4 {Exception -> 0x0334, blocks: (B:39:0x0152, B:40:0x015f, B:42:0x0165, B:48:0x0196, B:51:0x01ac, B:53:0x01b0, B:55:0x01b6, B:57:0x01ba, B:60:0x01c2, B:62:0x01ca, B:63:0x01da, B:67:0x01e4, B:68:0x01e6, B:70:0x0215, B:71:0x0220, B:75:0x0259, B:78:0x028e, B:80:0x0294), top: B:127:0x0152 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0294 A[Catch: Exception -> 0x0334, TRY_LEAVE, TryCatch #4 {Exception -> 0x0334, blocks: (B:39:0x0152, B:40:0x015f, B:42:0x0165, B:48:0x0196, B:51:0x01ac, B:53:0x01b0, B:55:0x01b6, B:57:0x01ba, B:60:0x01c2, B:62:0x01ca, B:63:0x01da, B:67:0x01e4, B:68:0x01e6, B:70:0x0215, B:71:0x0220, B:75:0x0259, B:78:0x028e, B:80:0x0294), top: B:127:0x0152 }] */
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void loadAsync(com.bytedance.ies.bullet.service.base.ResourceInfo r29, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r30, kotlin.jvm.functions.Function1<? super com.bytedance.ies.bullet.service.base.ResourceInfo, kotlin.Unit> r31, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 937
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.kit.resourceloader.loader.AssetsLoader.loadAsync(com.bytedance.ies.bullet.service.base.ResourceInfo, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }
}
