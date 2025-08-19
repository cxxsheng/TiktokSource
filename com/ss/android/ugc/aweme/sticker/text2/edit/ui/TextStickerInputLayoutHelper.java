package com.ss.android.ugc.aweme.sticker.text2.edit.ui;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextStickerInputLayoutHelper {
    public final VideoPublishEditModel LIZ;
    public final Lazy LIZIZ;

    public TextStickerInputLayoutHelper(VideoPublishEditModel publishEditModel) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        this.LIZ = publishEditModel;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 283));
    }

    public static EventMapBuilder LIZ(TextStickerInputLayoutHelper textStickerInputLayoutHelper) {
        textStickerInputLayoutHelper.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", textStickerInputLayoutHelper.LIZ.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", textStickerInputLayoutHelper.LIZ.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ(textStickerInputLayoutHelper.LIZ));
        eventMapBuilderNewBuilder.appendParam("content_source", VideoEditPageMobHelper.LJII(textStickerInputLayoutHelper.LIZ));
        eventMapBuilderNewBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(textStickerInputLayoutHelper.LIZ));
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        return eventMapBuilderNewBuilder;
    }
}
