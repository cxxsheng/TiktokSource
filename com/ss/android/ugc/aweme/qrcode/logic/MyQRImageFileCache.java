package com.ss.android.ugc.aweme.qrcode.logic;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class MyQRImageFileCache {
    public static final Set<String> LIZJ = new LinkedHashSet();
    public final String LIZ;
    public final String LIZIZ;

    public final File LIZ() {
        if (!StringsKt__StringsKt.isBlank(LIZIZ())) {
            File file = new File(LIZIZ());
            if (file.exists()) {
                return file;
            }
            return null;
        }
        return null;
    }

    public final String LIZIZ() {
        String absolutePath = new File(FileUtils.LJIIJJI(AppContextManager.INSTANCE.getApplicationContext()), "qrcode").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append("_qr_");
        sb.append(this.LIZIZ);
        sb.append(".png");
        String absolutePath2 = new File(absolutePath, StringBuilderCache.release(sb)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        return absolutePath2;
    }

    public final void LIZJ(UrlModel urlModel) {
        if (urlModel == null || CollectionsKt___CollectionsKt.contains(LIZJ, urlModel.getUri())) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MyQRImageFileCache$saveOnce$1(this, urlModel, null), 2, null);
    }

    public MyQRImageFileCache(String TAG, String qrType) {
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        Intrinsics.checkNotNullParameter(qrType, "qrType");
        this.LIZ = TAG;
        this.LIZIZ = qrType;
    }
}
