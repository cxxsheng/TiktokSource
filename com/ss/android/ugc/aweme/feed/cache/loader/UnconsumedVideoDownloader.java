package com.ss.android.ugc.aweme.feed.cache.loader;

import X.InterfaceC1240360iH1;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.experiment.UnconsumedVideoDownloadConfigExp;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class UnconsumedVideoDownloader {
    public static int LIZIZ;
    public static final List<InterfaceC1240360iH1> LIZ = new ArrayList();
    public static final CopyOnWriteArraySet<String> LIZJ = new CopyOnWriteArraySet<>();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(834));

    public static boolean LIZ() {
        boolean z;
        if (PlayerSettingCenter.isEnableErrorRetryWithInitialTime() && UnconsumedVideoDownloadConfigExp.LIZ().getOverrideDownload()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is override download: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        return z;
    }
}
