package com.ss.android.ugc.aweme.utils;

import X.C1893040zFj;
import X.C332501Aq;
import X.C385001Uv;
import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS33S2000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class SystemAlbumFileIOLancetUtils {
    public static final String[] LIZ = {"DCIM", "Pictures", "Download", "Movies", "Music"};
    public static final String[] LIZIZ = {"VEVideoPublishEditActivity", "ImageEditingActivity", "MvChoosePhotoActivity", "VideoPublishActivity", "ChooseMusicActivity", "MvDetailActivity", "ChooseCoverActivity", "XiguaPublishActivity", "LivePublishActivity", "ECommerceVideoPreviewActivity", "ShootingPhotoPreviewActivity", "ECommerceIMVideoPreviewActivity", "ECommerceIMPhotoPreviewActivity", "DynamicVideoRecordActivity", "IMEditActivity", "CloudAlbumDetailActivity"};
    public static final HashSet<String> LIZJ = new HashSet<>();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(232));

    public static boolean LIZJ() {
        Activity topActivity = ActivityStack.getTopActivity();
        for (String str : LIZIZ) {
            String localClassName = topActivity.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
            if (StringsKt__StringsKt.contains((CharSequence) localClassName, (CharSequence) str, true)) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZ(String filePath) {
        String strRelease;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        List<String> mutableList = ArraysKt___ArraysKt.toMutableList(LIZ);
        try {
            String strLJFF = C385001Uv.LJ("ab_repo_cold_boot").LJFF("file_delete_interceptor_list", "com/ss/android/ugc/aweme/property/FileDeleteInterceptorLancetList", "", "ExpGroup2");
            if (!TextUtils.isEmpty(strLJFF)) {
                Intrinsics.checkNotNull(strLJFF);
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJFF, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                if (listSplit$default != null && !listSplit$default.isEmpty()) {
                    mutableList.addAll(listSplit$default);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.sys13", "handelfiwor", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!C332501Aq.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
            sb.append(File.separator);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = (String) LIZLLL.getValue();
        }
        for (String str : mutableList) {
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(str);
                if (StringsKt__StringsJVMKt.startsWith(filePath, StringBuilderCache.release(sb2), true)) {
                    LIZLLL(filePath, true);
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        boolean z;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
        sb.append(File.separator);
        String strRelease = StringBuilderCache.release(sb);
        String[] strArr = LIZ;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i < length) {
                String str2 = strArr[i];
                if (str.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(str2);
                    if (StringsKt__StringsJVMKt.startsWith(str, StringBuilderCache.release(sb2), true)) {
                        z = true;
                        break;
                    }
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        Iterator<String> it = LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            if (it.hasNext()) {
                String next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (StringsKt__StringsJVMKt.startsWith(str, next, true)) {
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        if (z && !z2) {
            HashSet<String> hashSet = LIZJ;
            if (hashSet.size() > 50) {
                hashSet.clear();
            }
            Intrinsics.checkNotNull(str);
            hashSet.add(str);
            String name = new File(str).getName();
            Iterator<String> it2 = C1893040zFj.LIZ.keySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    String next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    Intrinsics.checkNotNull(name);
                    if (StringsKt__StringsJVMKt.startsWith(name, next2, true)) {
                        break;
                    }
                } else if (LIZJ()) {
                    LIZLLL(str, false);
                    return true;
                }
            }
        }
        return false;
    }

    public static void LIZLLL(String str, boolean z) {
        String str2;
        if (z) {
            str2 = "av_extra_delete_file";
        } else {
            str2 = "av_extra_save_file";
        }
        String stackTraceString = Log.getStackTraceString(new Throwable());
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete_msg:");
        sb.append(str);
        sb.append(',');
        sb.append(stackTraceString);
        ToolsLogUtil.LIZIZ(StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII(str2, new ALambdaS33S2000000_37(str, stackTraceString, 10));
        Intrinsics.checkNotNullExpressionValue(Log.getStackTraceString(new Throwable()), "getStackTraceString(...)");
    }
}
