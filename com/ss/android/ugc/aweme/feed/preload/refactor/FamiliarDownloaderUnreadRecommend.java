package com.ss.android.ugc.aweme.feed.preload.refactor;

import X.AbstractC1024290ceW;
import X.C011R;
import bytedance.io.BdFile;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarDownloaderUnreadRecommend extends AbstractC1024290ceW {
    public static final Lazy<FamiliarDownloaderUnreadRecommend> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(549));

    @Override // X.InterfaceC1024300ceX
    public final FamiliarFeedStashType getDownloadType() {
        return FamiliarFeedStashType.CACHE_UNREAD;
    }

    @Override // X.AbstractC1024290ceW
    public final long LJIIIIZZ() {
        int i = C011R.LIZIZ;
        return C011R.LIZ;
    }

    @Override // X.InterfaceC1024300ceX
    public final String LIZJ(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new BdFile("y+2X0bfqfIqkZDbYHfFiN/8XI5L6pbEB5c+baWVP2GFL6LH940HpM7zcbGmHdDg2LtpV6a/S").getPath());
        sb.append(File.separator);
        sb.append(LJI(CacheVideoMethod.DOWNLOAD_VIDEO_URL, AccountProxyService.userService().getCurUserId()));
        sb.append(awemeId);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1024300ceX
    public final String LJI(CacheVideoMethod method, String str) {
        Intrinsics.checkNotNullParameter(method, "method");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cache_unread_video_through_download_");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('_');
        return StringBuilderCache.release(sb);
    }
}
