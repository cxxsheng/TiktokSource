package com.ss.android.ugc.aweme.poi.bridge.helper;

import X.C502830Jh0;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS116S0101000_12;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class PoiImageDeleteHelper$deletePublishInfoImage$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AVPublishInfo a;
    public final /* synthetic */ String b;

    public PoiImageDeleteHelper$deletePublishInfoImage$1(AVPublishInfo aVPublishInfo, String str) {
        this.a = aVPublishInfo;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iLIZIZ = C502830Jh0.LIZIZ(this.b, this.a.getImageList());
        Lazy lazy = PoiCommentImgKevaHelper.LIZ;
        PoiCommentImgKevaHelper.LIZ(this.a);
        BaseShortVideoContext videoContext = this.a.getVideoContext();
        if (videoContext != null) {
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS116S0101000_12(videoContext, iLIZIZ, 15));
        }
    }
}
