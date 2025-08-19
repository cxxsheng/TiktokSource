package com.ss.android.ugc.aweme.miniapp.ad;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.excitingvideo.IImageLoadListener;
import com.ss.android.excitingvideo.ImageLoadCallback;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback;

/* loaded from: classes30.dex */
public class FrescoImageLoadImpl implements IImageLoadListener {
    public View LIZ;

    @Override // com.ss.android.excitingvideo.IImageLoadListener
    public final View createImageView(Context context, float f) {
        IBaseLibDepend baseLibDepend = MiniAppService.inst().getBaseLibDepend();
        if (baseLibDepend != null) {
            if (this.LIZ == null) {
                this.LIZ = baseLibDepend.createImageView(context);
            }
            baseLibDepend.setRadius(context, this.LIZ, f);
        }
        return this.LIZ;
    }

    @Override // com.ss.android.excitingvideo.IImageLoadListener
    public final void setRadius(Context context, float f, float f2, float f3, float f4) {
        IBaseLibDepend baseLibDepend = MiniAppService.inst().getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.setRadius(context, this.LIZ, f, f2, f3, f4);
        }
    }

    @Override // com.ss.android.excitingvideo.IImageLoadListener
    public final void setUrl(Context context, String str, int i, int i2, final ImageLoadCallback imageLoadCallback) {
        IBaseLibDepend baseLibDepend;
        if (!TextUtils.isEmpty(str) && context != null && this.LIZ != null && (baseLibDepend = MiniAppService.inst().getBaseLibDepend()) != null) {
            baseLibDepend.setUrl(context, this.LIZ, str, i, i2, new MpImageLoadCallback() { // from class: com.ss.android.ugc.aweme.miniapp.ad.FrescoImageLoadImpl.1
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback
                public final void onFail() {
                    imageLoadCallback.onFail();
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback
                public final void onSuccess() {
                    imageLoadCallback.onSuccess();
                }
            });
        }
    }
}
