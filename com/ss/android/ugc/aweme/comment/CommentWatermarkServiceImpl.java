package com.ss.android.ugc.aweme.comment;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.services.CommentWatermarkService;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentWatermarkServiceImpl implements CommentWatermarkService {
    public static volatile CommentWatermarkServiceImpl LIZIZ;

    public static CommentWatermarkServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (CommentWatermarkServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommentWatermarkServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static CommentWatermarkService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(CommentWatermarkService.class, false);
        if (serviceFromMap != null) {
            return (CommentWatermarkService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentWatermarkService
    public final void LIZ(WatermarkVersion version, LifecycleOwner lifecycleOwner, View watermarkView) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(watermarkView, "watermarkView");
        Intrinsics.checkNotNullParameter(version, "version");
        CommentWatermarkHelper.LIZJ(version, lifecycleOwner, watermarkView);
    }
}
