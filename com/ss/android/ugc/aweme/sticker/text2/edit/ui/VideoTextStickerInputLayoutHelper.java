package com.ss.android.ugc.aweme.sticker.text2.edit.ui;

import X.AbstractC737950SqM;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VideoTextStickerInputLayoutHelper {
    public final IEditDataDelegate LIZ;
    public final AbstractC737950SqM LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;

    public static EventMapBuilder LIZ(VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper) {
        String str;
        videoTextStickerInputLayoutHelper.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", videoTextStickerInputLayoutHelper.LIZ.getShortVideoContext().getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", videoTextStickerInputLayoutHelper.LIZ.getShortVideoContext().getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("content_type", videoTextStickerInputLayoutHelper.LIZ.getMobData().getContentType());
        eventMapBuilderNewBuilder.appendParam("content_source", videoTextStickerInputLayoutHelper.LIZ.getMobData().getContentSource());
        eventMapBuilderNewBuilder.appendParam("is_multi_content", videoTextStickerInputLayoutHelper.LIZ.getMobData().LIZ());
        if (videoTextStickerInputLayoutHelper.LIZJ) {
            str = "clip_edit_page";
        } else {
            str = "video_edit_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        return eventMapBuilderNewBuilder;
    }

    public VideoTextStickerInputLayoutHelper(IEditDataDelegate _editData, AbstractC737950SqM abstractC737950SqM, boolean z) {
        Intrinsics.checkNotNullParameter(_editData, "_editData");
        this.LIZ = _editData;
        this.LIZIZ = abstractC737950SqM;
        this.LIZJ = z;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 284));
    }
}
