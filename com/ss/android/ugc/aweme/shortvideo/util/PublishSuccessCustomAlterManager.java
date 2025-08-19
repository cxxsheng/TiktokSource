package com.ss.android.ugc.aweme.shortvideo.util;

import X.C0TT6;
import X.C0TTA;
import X.C0TTD;
import X.C10K4;
import X.C2268221DjV;
import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.publish.HealthScoreSwitch;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleSnackBarType;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleSnackBarFactory;
import com.ss.android.ugc.aweme.shortvideo.util.PublishSuccessCustomAlterManager;
import java.util.List;
import kotlin.jvm.internal.ALambdaS543S0200000_18;

/* loaded from: classes11.dex */
public final class PublishSuccessCustomAlterManager {
    public static final PublishSuccessCustomAlterManager LIZ = new PublishSuccessCustomAlterManager();
    public static C0TTA LIZIZ;

    public static View LIZ(Activity activity, CreateBaseAwemeResponse createBaseAwemeResponse) {
        CreateAwemeResponse.AfterPublishAlertTip afterPublishAlertTip;
        List<String> urlList;
        if (HealthScoreSwitch.LIZ().LIZ() && activity != null && (createBaseAwemeResponse instanceof CreateAwemeResponse) && (afterPublishAlertTip = ((CreateAwemeResponse) createBaseAwemeResponse).afterPublishAlertTip) != null && !TextUtils.isEmpty(afterPublishAlertTip.text) && !TextUtils.isEmpty(afterPublishAlertTip.btnText) && !TextUtils.isEmpty(afterPublishAlertTip.linkUrl)) {
            C0TTA c0tta = LIZIZ;
            if (c0tta != null) {
                c0tta.hide();
            }
            C0TT6 c0tt6 = new C0TT6();
            c0tt6.LIZ = true;
            c0tt6.LIZLLL = afterPublishAlertTip.text;
            c0tt6.LJ = afterPublishAlertTip.btnText;
            c0tt6.LJFF = new ALambdaS543S0200000_18(activity, afterPublishAlertTip, 28);
            c0tt6.LJI = new C0TTD() { // from class: X.0TT9
                @Override // X.C0TTD
                public final void onHide() {
                    PublishSuccessCustomAlterManager.LIZIZ = null;
                }

                @Override // X.C0TTD
                public final void onShow() {
                }
            };
            C0TTA c0ttaLIZ = CreativeStyleSnackBarFactory.LIZ(activity, c0tt6.LIZ(activity, CreativeStyleSnackBarType.PUBLISH_SUCCESS_ALTER));
            if (c0ttaLIZ == null) {
                return null;
            }
            LIZIZ = c0ttaLIZ;
            UrlModel avatarThumb = C2268221DjV.LIZ().getAccountService().getCurUser().getAvatarThumb();
            if (avatarThumb != null) {
                urlList = avatarThumb.getUrlList();
            } else {
                urlList = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0TTB
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C0TTA c0tta2;
                    ImageView imageViewLIZ;
                    C1275970jCS.LIZ(bitmap);
                    if (bitmap != null && (c0tta2 = PublishSuccessCustomAlterManager.LIZIZ) != null && (imageViewLIZ = c0tta2.LIZ()) != null) {
                        imageViewLIZ.setImageBitmap(bitmap);
                    }
                }
            });
            C0TTA c0tta2 = LIZIZ;
            if (c0tta2 != null) {
                c0tta2.show();
            }
            C0TTA c0tta3 = LIZIZ;
            if (c0tta3 != null) {
                return c0tta3.LIZIZ();
            }
        }
        return null;
    }
}
