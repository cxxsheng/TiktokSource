package com.ss.android.ugc.aweme.utils;

import X.C1G59;
import X.C385001Uv;
import X.C530450KkS;
import X.C676810QZw;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.FileDeleteInterceptorReportCustomCrash;
import com.ss.android.ugc.aweme.property.FileDeleteLancetDeep;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class FileDeleteLancetUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final File file) {
        List<String> filePatternPathList;
        String strLJFF = C385001Uv.LJ("ab_repo_cold_boot").LJFF("file_delete_lancet_list", "com/ss/android/ugc/aweme/property/FileDeleteLancetList", "", "ExpGroup2");
        if (TextUtils.isEmpty(strLJFF)) {
            return;
        }
        Intrinsics.checkNotNull(strLJFF);
        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJFF, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        if (C676810QZw.LIZ(listSplit$default)) {
            return;
        }
        for (String str : listSplit$default) {
            final String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath);
            if (StringsKt__StringsKt.contains((CharSequence) absolutePath, (CharSequence) str, true)) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) absolutePath, new String[]{str}, true, 0, 4, (Object) null);
                if (!listSplit$default2.isEmpty()) {
                    CharSequence charSequence = (CharSequence) CollectionsKt___CollectionsKt.last(listSplit$default2);
                    int i = 0;
                    for (int i2 = 0; i2 < charSequence.length(); i2++) {
                        if (charSequence.charAt(i2) == File.separatorChar) {
                            i++;
                        }
                    }
                    if (i > ((Number) FileDeleteLancetDeep.LIZ.getValue()).intValue()) {
                    }
                }
                Lazy lazy = FileDeleteInterceptorReportCustomCrash.LIZIZ;
                if (((FileDeleteInterceptorReportCustomCrash.Config) lazy.getValue()).getEnable() && (filePatternPathList = ((FileDeleteInterceptorReportCustomCrash.Config) lazy.getValue()).getFilePatternPathList()) != null && (!(filePatternPathList instanceof Collection) || !filePatternPathList.isEmpty())) {
                    Iterator<T> it = filePatternPathList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        try {
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.fil36", "ispat1mat", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()).matcher(absolutePath).find()) {
                            CreativeMonitorExperiment.LIZLLL(null, 1, "文件删除拦截上报:filePath=" + file.getAbsolutePath());
                            break;
                        }
                    }
                }
                final String stackTraceString = Log.getStackTraceString(new Throwable());
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete file path:");
                sb.append(absolutePath);
                sb.append(", trace:");
                sb.append(stackTraceString);
                C1G59.LJIILJJIL(C530450KkS.LIZIZ, "FileDeleteLancet", StringBuilderCache.release(sb));
                CreativeMonitorExperiment.LJII("file_delete_lancet", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.utils.FileDeleteLancetUtils$reportLog$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam("name", file.getName());
                        creativeMobEvent.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, absolutePath);
                        creativeMobEvent.appendParam("is_dir", file.isDirectory() ? 1 : 0);
                        creativeMobEvent.appendParam("trace", stackTraceString);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }
}
