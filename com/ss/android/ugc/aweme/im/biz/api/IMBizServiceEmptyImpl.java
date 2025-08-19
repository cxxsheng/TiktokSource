package com.ss.android.ugc.aweme.im.biz.api;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class IMBizServiceEmptyImpl implements IIMBizService {
    @Override // com.ss.android.ugc.aweme.im.biz.api.IIMBizService
    public final boolean compressBitmap(Bitmap bitmap, int i, boolean z, OutputStream stream) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(stream, "stream");
        IMLog.LIZJ("IMBizServiceEmptyImpl compressBitmap");
        return false;
    }
}
