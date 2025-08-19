package com.ss.android.ugc.aweme.share;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.service.IShareMultiAppResService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DefaultShareMultiAppResServiceImp implements IShareMultiAppResService {
    public static volatile DefaultShareMultiAppResServiceImp LIZ;

    public static DefaultShareMultiAppResServiceImp LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultShareMultiAppResServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new DefaultShareMultiAppResServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareMultiAppResService
    public final int getQrcodeDrawableRes() {
        return R.drawable.__res_0x7f085933;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareMultiAppResService
    public final int getShareCardLogoDes() {
        return R.drawable.__res_0x7f0851f2;
    }

    public static IShareMultiAppResService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareMultiAppResService.class, false);
        if (serviceFromMap != null) {
            return (IShareMultiAppResService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareMultiAppResService
    public final Drawable getQrCodeDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (resources != null) {
            return resources.getDrawable(R.drawable.__res_0x7f085933);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareMultiAppResService
    public final String getShareSaveDesRes(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f118129);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareMultiAppResService
    public final String getShareScanTipsRes(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f11816f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
