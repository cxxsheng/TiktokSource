package com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg;

import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MicroGameScreenshotSharePackage extends ImageSharePackage {
    public static final /* synthetic */ int c = 0;
    public OnMicroShareEventListener b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MicroGameScreenshotSharePackage(SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
    }
}
