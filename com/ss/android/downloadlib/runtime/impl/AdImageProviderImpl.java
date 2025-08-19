package com.ss.android.downloadlib.runtime.impl;

import android.content.Context;
import com.bytedance.android.ad.sdk.api.IAdImageDepend;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.ss.android.download.api.runtime.IAdImageProvider;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;

/* loaded from: classes35.dex */
public final class AdImageProviderImpl implements IAdImageProvider {
    public static final Companion Companion = new Companion();
    public final boolean enableRuntime;

    public static final class Companion {
    }

    public AdImageProviderImpl(boolean z) {
        this.enableRuntime = z;
    }

    @Override // com.ss.android.download.api.runtime.IAdImageProvider
    public IAdImageView createAdImageView(Context context) {
        if (this.enableRuntime) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdImageProviderImpl", "createAdImageView", "采用了Runtime提供的图片能力");
            IAdImageDepend iAdImageDepend = (IAdImageDepend) BDASdkServiceManager.Companion.getService(IAdImageDepend.class, null);
            if (iAdImageDepend == null) {
                return null;
            }
            return iAdImageDepend.createAdImageView(context);
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdImageProviderImpl", "createAdImageView", "未开启Runtime能力开关,不使用Runtime能力展示图片");
        return null;
    }
}
