package com.ss.android.ugc.aweme.deximage;

import X.C465560I7j;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.deximage.Deximage;
import com.bytedance.common.profilesdk.deximage.ProfileEditor;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.deximage.ClassPreLoader;
import com.ss.android.ugc.aweme.deximage.Logger;
import com.ss.android.ugc.aweme.interfaces.IDexImageConfig;
import com.ss.android.ugc.aweme.interfaces.PreloadConfig;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes3.dex */
public final class ClassPreLoader {
    public final Set<String> LIZ;
    public final List<Runnable> LIZIZ;
    public final Lazy LIZJ;
    public volatile boolean LIZLLL;
    public final Lazy LJ;

    public final IDexImageConfig LIZ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IDexImageConfig) value;
    }

    public ClassPreLoader() {
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        this.LIZ = setSynchronizedSet;
        this.LIZIZ = new ArrayList();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(167));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(168));
    }

    public final void LIZIZ(Runnable runnable) {
        if (this.LIZLLL) {
            return;
        }
        synchronized (this.LIZIZ) {
            if (this.LIZLLL) {
                return;
            }
            ((ArrayList) this.LIZIZ).add(runnable);
        }
    }

    public static List LJ(InputStream inputStream) throws Throwable {
        BufferedReader bufferedReader;
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (!StringUtils.isEmpty(line)) {
                            Intrinsics.checkNotNull(line);
                            arrayList.add(line);
                        }
                    } catch (Exception e) {
                        e = e;
                        bufferedReader2 = bufferedReader;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dex.cla13", "reaclanam1", "java/lang/Exception", ProfileManager.VERSION);
                        String stackTraceString = Log.getStackTraceString(e);
                        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                        Logger.LIZIZ("ClassPreLoader", stackTraceString);
                        IOUtils.close(bufferedReader2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("read count: ");
                        sb.append(arrayList.size());
                        Logger.LIZIZ("ClassPreLoader", StringBuilderCache.release(sb));
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.close(bufferedReader);
                        throw th;
                    }
                }
                IOUtils.close(bufferedReader);
            } catch (Exception e2) {
                e = e2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("read count: ");
            sb2.append(arrayList.size());
            Logger.LIZIZ("ClassPreLoader", StringBuilderCache.release(sb2));
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = bufferedReader2;
        }
    }

    public final void LIZLLL(final PreloadConfig preloadConfig) {
        Intrinsics.checkNotNullParameter(preloadConfig, "preloadConfig");
        if (!LIZ().isPreloadEnable(preloadConfig.getSceneName())) {
            Logger.LIZIZ("ClassPreLoader", "preload is disable");
            return;
        }
        String classNameList = LIZ().getClassNameList(preloadConfig.getSceneName(), LIZ().getUpdateVersionCode());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("input path: ");
        sb.append(classNameList);
        Logger.LIZIZ("ClassPreLoader", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(classNameList)) {
            return;
        }
        if (!FileHelper.LIZ(classNameList)) {
            LIZIZ(new Runnable() { // from class: X.0I7d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(preloadConfig);
                }
            });
            return;
        }
        InputStream inputStream = FileUtils.getInputStream(classNameList);
        if (inputStream == null) {
            return;
        }
        Set<String> set = this.LIZ;
        String sceneName = preloadConfig.getSceneName();
        Intrinsics.checkNotNullExpressionValue(sceneName, "getSceneName(...)");
        if (!set.add(sceneName)) {
            Logger.LIZIZ("ClassPreLoader", "already preload");
        } else {
            LIZJ(0, preloadConfig.getStepLength(), preloadConfig.getInterval(), LJ(inputStream));
        }
    }

    public final void LJFF(final String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        final String classNameList = LIZ().getClassNameList(sceneName, LIZ().getUpdateVersionCode());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("writeToDexImage: ");
        sb.append(classNameList);
        sb.append("  ");
        sb.append(sceneName);
        Logger.LIZIZ("ClassPreLoader", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(classNameList)) {
            return;
        }
        if (!FileHelper.LIZ(classNameList)) {
            LIZIZ(new Runnable() { // from class: X.0I7e
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF(sceneName);
                }
            });
            return;
        }
        synchronized (this) {
            if (Intrinsics.areEqual(((Keva) this.LJ.getValue()).getString(sceneName, ""), LIZ().getUpdateVersionCode())) {
                return;
            }
            ((Keva) this.LJ.getValue()).storeString(sceneName, LIZ().getUpdateVersionCode());
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0HtP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    ClassPreLoader classPreLoader = this.a;
                    InputStream inputStream = FileUtils.getInputStream(classNameList);
                    classPreLoader.getClass();
                    String[] strArr = (String[]) ((ArrayList) ClassPreLoader.LJ(inputStream)).toArray(new String[0]);
                    try {
                        ClassPreLoader classPreLoader2 = this.a;
                        String str = sceneName;
                        Deximage.init(classPreLoader2.LIZ().getContext());
                        Deximage.ProfileEditorBuilder profileEditorBuilderCreateEditorBuidler = Deximage.createEditorBuidler();
                        profileEditorBuilderCreateEditorBuidler.name(str);
                        profileEditorBuilderCreateEditorBuidler.version(classPreLoader2.LIZ().getUpdateVersionCode());
                        profileEditorBuilderCreateEditorBuidler.preload(false);
                        ProfileEditor profileEditorBuild = profileEditorBuilderCreateEditorBuidler.build();
                        profileEditorBuild.putClasses(strArr);
                        int iCommit = profileEditorBuild.commit();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("writeToDexImage: ");
                        sb2.append(strArr.length);
                        sb2.append("  ");
                        sb2.append(iCommit);
                        Logger.LIZIZ("ClassPreLoader", StringBuilderCache.release(sb2));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dex.ClassPreLoader$writeToDexImage$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Logger logger = Logger.LIZ;
                        String stackTraceString = Log.getStackTraceString(th);
                        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                        logger.getClass();
                        Logger.LIZJ("ClassPreLoader", stackTraceString);
                    }
                }
            });
        }
    }

    public final void LIZJ(final int i, final int i2, final long j, final List list) {
        if (list.isEmpty() || i >= list.size()) {
            return;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2 + i, list.size());
        int i3 = 0;
        for (int i4 = i; i4 < iCoerceAtMost; i4++) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) list.get(i4), false, C465560I7j.class.getClassLoader());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dex.cla13", "precla", "java/lang/Throwable", ProfileManager.VERSION);
                i3++;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadClass: ");
        sb.append(i);
        sb.append(' ');
        sb.append(iCoerceAtMost);
        sb.append("  ");
        sb.append(i2);
        sb.append("  ");
        sb.append(j);
        sb.append(" errorCount: ");
        sb.append(i3);
        Logger.LIZIZ("ClassPreLoader", StringBuilderCache.release(sb));
        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0I7c
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ClassPreLoader classPreLoader = this.a;
                List<String> list2 = list;
                int i5 = i;
                int i6 = i2;
                classPreLoader.LIZJ(i5 + i6, i6, j, list2);
            }
        }, j, TimeUnit.MILLISECONDS);
    }
}
