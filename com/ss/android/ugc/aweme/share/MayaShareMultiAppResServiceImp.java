package com.ss.android.ugc.aweme.share;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.service.IShareMultiAppResService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MayaShareMultiAppResServiceImp implements IShareMultiAppResService {
    @Override // com.ss.android.ugc.aweme.share.service.IShareMultiAppResService
    public int getQrcodeDrawableRes() {
        return R.drawable.__res_0x7f085937;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareMultiAppResService
    public int getShareCardLogoDes() {
        return R.drawable.__res_0x7f0851f7;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareMultiAppResService
    public Drawable getQrCodeDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (resources != null) {
            return resources.getDrawable(R.drawable.__res_0x7f085937);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareMultiAppResService
    public String getShareSaveDesRes(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f118157);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareMultiAppResService
    public String getShareScanTipsRes(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f118176);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
