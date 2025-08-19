package com.ss.android.ugc.aweme.share.service;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* loaded from: classes38.dex */
public interface IShareMultiAppResService {
    Drawable getQrCodeDrawable(Context context);

    int getQrcodeDrawableRes();

    int getShareCardLogoDes();

    String getShareSaveDesRes(Context context);

    String getShareScanTipsRes(Context context);
}
