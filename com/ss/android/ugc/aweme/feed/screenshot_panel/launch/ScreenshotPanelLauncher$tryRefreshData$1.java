package com.ss.android.ugc.aweme.feed.screenshot_panel.launch;

import X.InterfaceC1659530tB6;
import Y.AComparatorS64S0000000_10;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS39S0000100_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes38.dex */
public final class ScreenshotPanelLauncher$tryRefreshData$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ String b;
    public final /* synthetic */ FragmentActivity c;
    public final /* synthetic */ Fragment d;
    public final /* synthetic */ Aweme e;
    public final /* synthetic */ String f;
    public final /* synthetic */ InterfaceC1659530tB6 g;

    public ScreenshotPanelLauncher$tryRefreshData$1(long j, Fragment fragment, FragmentActivity fragmentActivity, Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = fragmentActivity;
        this.d = fragment;
        this.e = aweme;
        this.f = str2;
        this.g = interfaceC1659530tB6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        List<BdMediaItem> images = BdMediaFileSystem.getImages(applicationContext, null, null, "date_added", -1, -1);
        Intrinsics.checkNotNullExpressionValue(images, "getImages(...)");
        BdMediaItem bdMediaItem = (BdMediaItem) CollectionsKt___CollectionsKt.firstOrNull(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.sortedWith(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(images), new ALambdaS39S0000100_42(this.a, 2)), new AComparatorS64S0000000_10(14)), 10)));
        if (bdMediaItem != null) {
            long j = this.a;
            String str = this.b;
            FragmentActivity fragmentActivity = this.c;
            Fragment fragment = this.d;
            Aweme aweme = this.e;
            String str2 = this.f;
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.g;
            String strConvertUriToPath = BdFileUtils.convertUriToPath(applicationContext, bdMediaItem.getUri());
            if (strConvertUriToPath == null) {
                strConvertUriToPath = "";
            }
            if (Intrinsics.areEqual(ScreenshotPanelLauncher.LIZIZ, strConvertUriToPath)) {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The path already used: ");
                sb.append(ScreenshotPanelLauncher.LIZIZ);
                feedCommonLogger.e("SSPanelLauncher", StringBuilderCache.release(sb), null);
                return;
            }
            boolean zLJJLIIIJLLLLLLLZ = ((IPoiService) ScreenshotPanelLauncher.LIZJ.getValue()).LJJLIIIJLLLLLLLZ(strConvertUriToPath);
            long j2 = j - bdMediaItem.f5104m;
            if (j2 < 8000) {
                z = true;
            } else {
                z = false;
            }
            FeedCommonLogger feedCommonLogger2 = FeedCommonLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryRefreshData, path: ");
            sb2.append(zLJJLIIIJLLLLLLLZ);
            sb2.append(", interval: ");
            sb2.append(j2);
            sb2.append(", time: ");
            sb2.append(z);
            feedCommonLogger2.d("SSPanelLauncher", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryRefreshData: newPath: ");
            sb3.append(strConvertUriToPath);
            sb3.append(", oldPath: ");
            sb3.append(str);
            feedCommonLogger2.d("SSPanelLauncher", StringBuilderCache.release(sb3));
            if (zLJJLIIIJLLLLLLLZ && z) {
                ScreenshotPanelLauncher.LIZIZ = strConvertUriToPath;
                ScreenshotPanelLauncher.LIZIZ(strConvertUriToPath, fragmentActivity, fragment, aweme, str2, interfaceC1659530tB6);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("tryRefreshData but verify failed, interval: ");
            sb4.append(j2);
            sb4.append(", path: ");
            sb4.append(strConvertUriToPath);
            sb4.append(", oldPath: ");
            sb4.append(str);
            Ensure.ensureNotReachHere(new Exception(StringBuilderCache.release(sb4)), "ScreenshotLauncher_verify");
        }
    }
}
