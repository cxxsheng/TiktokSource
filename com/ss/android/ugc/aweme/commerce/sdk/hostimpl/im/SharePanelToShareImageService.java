package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.im;

import X.C1401530mSy;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.im.IECSharePanelToShareImageService;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SharePanelToShareImageService implements IECSharePanelToShareImageService {
    @Override // com.bytedance.android.ec.host.api.im.IECSharePanelToShareImageService
    public final String captureScreenShot() {
        String strLJJIJ;
        Bitmap bitmapCaptureScreenshot = ScreenUtils.captureScreenshot();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCaptureScreenshot, 0, 0, ScreenUtils.getScreenWidth(currentActivity), ScreenUtils.getScreenHeight(currentActivity) - ScreenUtils.getNavigationBarHeight(currentActivity));
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        if (!bitmapCaptureScreenshot.isRecycled()) {
            bitmapCaptureScreenshot.recycle();
        }
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        if (iShareUtilServiceLJJJLIIL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get_screen_shot_image_");
            sb.append(System.currentTimeMillis());
            String strRelease = StringBuilderCache.release(sb);
            UGPermissionsCert.LIZ.getClass();
            strLJJIJ = iShareUtilServiceLJJJLIIL.LJJIJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strRelease, UGPermissionsCert.LJIL);
        } else {
            strLJJIJ = null;
        }
        if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        }
        return strLJJIJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.commerce.sdk.hostimpl.im.SharePanelToShareImageService$sharePanelToShareImage$2] */
    @Override // com.bytedance.android.ec.host.api.im.IECSharePanelToShareImageService
    public final void sharePanelToShareImage(Context context, String str, final String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        IExternalShareService shareService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService();
        C1401530mSy c1401530mSy = new C1401530mSy();
        c1401530mSy.LIZIZ = 2;
        c1401530mSy.LIZJ = str;
        shareService.LJJIIZ(context, c1401530mSy, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.im.SharePanelToShareImageService.sharePanelToShareImage.2
            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onChannelShare(String channel, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public boolean onPreShare(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareCancel(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareFailed(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareSuccess(SharePackage sharePackage, boolean z) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareStart(SharePackage sharePackage, List<? extends IMContact> contractList) {
                Intrinsics.checkNotNullParameter(contractList, "contractList");
                super.onShareStart(sharePackage, contractList);
                if (sharePackage != null) {
                    ECShareService.LJIIIZ.getValue().LJIIIIZZ(str2, "good", "chat_merge", "chat_merge", null, contractList);
                }
            }
        });
    }
}
