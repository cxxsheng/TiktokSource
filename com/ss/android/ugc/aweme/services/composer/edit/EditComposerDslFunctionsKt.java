package com.ss.android.ugc.aweme.services.composer.edit;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EditComposerDslFunctionsKt {
    public static final BasicInfoCompat basic(Function1<? super BasicInfoDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        BasicInfoDsl basicInfoDsl = new BasicInfoDsl();
        init.invoke(basicInfoDsl);
        return basicInfoDsl;
    }

    public static final CanvasCompat canvas(Function1<? super CanvasDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CanvasDsl canvasDsl = new CanvasDsl();
        init.invoke(canvasDsl);
        return canvasDsl;
    }

    public static final EditCallback editCallback(Function1<? super EditCallbackDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EditCallbackDsl editCallbackDsl = new EditCallbackDsl();
        init.invoke(editCallbackDsl);
        return editCallbackDsl;
    }

    public static final FilterConfigCompat filter(Function1<? super FilterConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FilterConfigDsl filterConfigDsl = new FilterConfigDsl();
        init.invoke(filterConfigDsl);
        return filterConfigDsl;
    }

    public static final ImageAlbumCompat images(Function1<? super ImageAlbumDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImageAlbumDsl imageAlbumDsl = new ImageAlbumDsl();
        init.invoke(imageAlbumDsl);
        return imageAlbumDsl;
    }

    /* renamed from: import, reason: not valid java name */
    public static final ImportCompat m957import(Function1<? super ImportDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImportDsl importDsl = new ImportDsl();
        init.invoke(importDsl);
        return importDsl;
    }

    public static final InteractAreaCompat interactArea(Function1<? super InteractAreaDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        InteractAreaDsl interactAreaDsl = new InteractAreaDsl();
        init.invoke(interactAreaDsl);
        return interactAreaDsl;
    }

    public static final MusicCompat music(Function1<? super MusicDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MusicDsl musicDsl = new MusicDsl();
        init.invoke(musicDsl);
        return musicDsl;
    }

    public static final PhotoMvCompat mv(Function1<? super PhotoMvDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PhotoMvDsl photoMvDsl = new PhotoMvDsl();
        init.invoke(photoMvDsl);
        return photoMvDsl;
    }

    public static final RichTextCompat richText(Function1<? super RichTextDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        RichTextDsl richTextDsl = new RichTextDsl();
        init.invoke(richTextDsl);
        return richTextDsl;
    }

    public static final StickersConfigCompat stickers(Function1<? super StickerDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        StickerDsl stickerDsl = new StickerDsl();
        init.invoke(stickerDsl);
        return stickerDsl;
    }
}
