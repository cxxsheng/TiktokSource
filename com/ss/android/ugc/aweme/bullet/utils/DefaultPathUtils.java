package com.ss.android.ugc.aweme.bullet.utils;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DefaultPathUtils {
    public static final DefaultPathUtils INSTANCE = new DefaultPathUtils();
    public static final List<String> DEFAULT_PREFIX = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"aweme_bullet_prefix", "ies/fe/hts_godzilla"});
    public static final ConcurrentHashMap<String, Pattern> sPatternCacheMap = new ConcurrentHashMap<>();
    public static final Lazy gson$delegate = LazyKt__LazyJVMKt.lazy((DefaultPathUtils$gson$2) new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils$gson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            return new Gson();
        }
    });

    public final List<String> getDEFAULT_PREFIX() {
        return DEFAULT_PREFIX;
    }

    public final Gson getGson() {
        return (Gson) gson$delegate.getValue();
    }

    public final boolean isNotNullOrEmpty(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    private final Pattern buildPrefixPattern(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/((\\w+)/(.*))");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb));
    }

    private final Pattern createOrGetPattern(String str) {
        ConcurrentHashMap<String, Pattern> concurrentHashMap = sPatternCacheMap;
        Pattern patternBuildPrefixPattern = concurrentHashMap.get(str);
        if (patternBuildPrefixPattern == null) {
            patternBuildPrefixPattern = buildPrefixPattern(str);
            concurrentHashMap.get(str);
        }
        Intrinsics.checkNotNull(patternBuildPrefixPattern);
        return patternBuildPrefixPattern;
    }

    public final void parseChannelBundlePath(Uri uri, Function3<? super String, ? super String, ? super Boolean, Unit> callback) {
        List<String> listListOf;
        String strGroup;
        DefaultPathUtils defaultPathUtils;
        Matcher matcher;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String path = uri.getPath();
        if (path != null && path.length() != 0) {
            String queryParameter = uri.getQueryParameter("prefix");
            if (queryParameter == null || (listListOf = CollectionsKt__CollectionsJVMKt.listOf(queryParameter)) == null) {
                listListOf = DEFAULT_PREFIX;
            }
            String str = "";
            String str2 = "";
            for (String str3 : listListOf) {
                if (str3 != null && str3.length() != 0) {
                    try {
                        defaultPathUtils = INSTANCE;
                        matcher = defaultPathUtils.createOrGetPattern(str3).matcher(uri.getPath());
                    } catch (Exception e) {
                        e = e;
                    }
                    if (matcher.find() && matcher.groupCount() == 3) {
                        String strGroup2 = matcher.group(2);
                        Intrinsics.checkNotNullExpressionValue(strGroup2, "group(...)");
                        try {
                            strGroup = matcher.group(3);
                            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                        } catch (Exception e2) {
                            e = e2;
                        }
                        try {
                            if (defaultPathUtils.isNotNullOrEmpty(strGroup2) && defaultPathUtils.isNotNullOrEmpty(strGroup)) {
                                callback.invoke(strGroup2, strGroup, Boolean.TRUE);
                                return;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            str2 = strGroup;
                            str = strGroup2;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.def52", "pacha2bunpat", "java/lang/Exception", ProfileManager.VERSION);
                            Lazy lazy = BulletLogger.LIZ;
                            String msg = "parse channel and path failed with:" + e.getMessage();
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (!((Boolean) BulletLogger.LIZ.getValue()).booleanValue()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('[');
                                sb.append("RifleLoader");
                                sb.append("] ");
                                sb.append(msg);
                                ALog.e("BulletLoggerOnline", StringBuilderCache.release(sb));
                            }
                            strGroup2 = str;
                            strGroup = str2;
                            str2 = strGroup;
                            str = strGroup2;
                        }
                        str2 = strGroup;
                        str = strGroup2;
                    }
                }
            }
            callback.invoke(str, str2, Boolean.FALSE);
        }
    }
}
