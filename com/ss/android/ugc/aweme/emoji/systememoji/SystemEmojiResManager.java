package com.ss.android.ugc.aweme.emoji.systememoji;

import X.C1743050vLo;
import X.C1743080vLr;
import X.InterfaceC1743140vLx;
import Y.AContinuationS679S0100000_34;
import android.graphics.Bitmap;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmojiResInfo;
import com.ss.android.ugc.aweme.emoji.systememoji.SystemEmojiResManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SystemEmojiResManager {
    public static final SystemEmojiResManager LJ = new SystemEmojiResManager();
    public C1743050vLo LIZIZ;
    public volatile boolean LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(207));
    public final CopyOnWriteArraySet<InterfaceC1743140vLx> LIZJ = new CopyOnWriteArraySet<>();

    public final LinkedHashMap<String, String> LIZ() {
        return (LinkedHashMap) this.LIZ.getValue();
    }

    public final Bitmap LIZJ(String str) {
        C1743050vLo c1743050vLo = this.LIZIZ;
        if (c1743050vLo != null) {
            LinkedHashMap<String, String> linkedHashMapLIZ = LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(str);
            sb.append(']');
            return c1743050vLo.LIZIZ(linkedHashMapLIZ.get(StringBuilderCache.release(sb)), str, false);
        }
        return null;
    }

    public final void LIZIZ(OnlineSmallEmojiResInfo resInfo) {
        Intrinsics.checkNotNullParameter(resInfo, "resInfo");
        C1743080vLr c1743080vLr = new C1743080vLr();
        String picFileDirPath = resInfo.getPicFileDirPath();
        Intrinsics.checkNotNullParameter(picFileDirPath, "<set-?>");
        c1743080vLr.LIZIZ = picFileDirPath;
        String md5 = resInfo.getMd5();
        Intrinsics.checkNotNullParameter(md5, "<set-?>");
        c1743080vLr.LIZ = md5;
        Intrinsics.checkNotNullParameter(resInfo.getResDirPath(), "<set-?>");
        c1743080vLr.LIZJ = resInfo.getMiniCover();
        this.LIZIZ = new C1743050vLo(c1743080vLr);
        Task.call(new Callable() { // from class: X.0pAv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                IMLog.i("start load system emoji");
                Set<String> setKeySet = this.a.LIZ().keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                List<String> list = CollectionsKt___CollectionsKt.toList(setKeySet);
                SystemEmojiResManager systemEmojiResManager = this.a;
                for (String str : list) {
                    C1743050vLo c1743050vLo = systemEmojiResManager.LIZIZ;
                    if (c1743050vLo != null) {
                        c1743050vLo.LIZIZ(systemEmojiResManager.LIZ().get(str), str, true);
                    }
                }
                this.a.LIZLLL = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("finish load system emoji, size = ");
                sb.append(list.size());
                IMLog.i(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS679S0100000_34(this, 14), Task.UI_THREAD_EXECUTOR);
    }
}
