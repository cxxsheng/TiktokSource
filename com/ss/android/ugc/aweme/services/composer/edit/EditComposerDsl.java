package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "使用 infiniEditor { }", replaceWith = @ReplaceWith(expression = "infiniEditor", imports = {}))
/* loaded from: classes5.dex */
public final class EditComposerDsl extends EditComposerCompat implements Slab {
    public static final Parcelable.Creator<EditComposerDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<EditComposerDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditComposerDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditComposerDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditComposerDsl[] newArray(int i) {
            return new EditComposerDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat, com.ss.ugc.aweme.EditComposerModel, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final BasicInfoCompat basic(Function1<? super BasicInfoDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        BasicInfoDsl basicInfoDsl = new BasicInfoDsl();
        init.invoke(basicInfoDsl);
        setBasicInfo(basicInfoDsl);
        return basicInfoDsl;
    }

    public final CanvasCompat canvas(Function1<? super CanvasDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CanvasDsl canvasDsl = new CanvasDsl();
        init.invoke(canvasDsl);
        setCanvas(canvasDsl);
        return canvasDsl;
    }

    @Deprecated(message = "Infini上没有兼容，不再维护")
    public final DownloadInfoCompat downloadPicInfo(Function1<? super DownloadInfoDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        DownloadInfoDsl downloadInfoDsl = new DownloadInfoDsl();
        init.invoke(downloadInfoDsl);
        setDownloadPicInfo(downloadInfoDsl);
        return downloadInfoDsl;
    }

    @Deprecated(message = "Infini上没有兼容，不再维护")
    public final DownloadInfoCompat downloadVideoInfo(Function1<? super DownloadInfoDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        DownloadInfoDsl downloadInfoDsl = new DownloadInfoDsl();
        init.invoke(downloadInfoDsl);
        setDownloadVideoInfo(downloadInfoDsl);
        return downloadInfoDsl;
    }

    public final FilterConfigCompat filter(Function1<? super FilterConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FilterConfigDsl filterConfigDsl = new FilterConfigDsl();
        init.invoke(filterConfigDsl);
        setFilterConfig(filterConfigDsl);
        return filterConfigDsl;
    }

    public final ImageAlbumCompat images(Function1<? super ImageAlbumDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImageAlbumDsl imageAlbumDsl = new ImageAlbumDsl();
        init.invoke(imageAlbumDsl);
        setImageAlbum(imageAlbumDsl);
        return imageAlbumDsl;
    }

    /* renamed from: import, reason: not valid java name */
    public final ImportCompat m956import(Function1<? super ImportDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImportDsl importDsl = new ImportDsl();
        init.invoke(importDsl);
        setImport(importDsl);
        return importDsl;
    }

    @Deprecated(message = "Infini上没有兼容，不再维护")
    public final InteractAreaCompat interactArea(Function1<? super InteractAreaDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        InteractAreaDsl interactAreaDsl = new InteractAreaDsl();
        init.invoke(interactAreaDsl);
        setInteractArea(interactAreaDsl);
        return interactAreaDsl;
    }

    public final MusicCompat music(Function1<? super MusicDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MusicDsl musicDsl = new MusicDsl();
        init.invoke(musicDsl);
        setMusic(musicDsl);
        return musicDsl;
    }

    public final PhotoMvCompat mv(Function1<? super PhotoMvDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PhotoMvDsl photoMvDsl = new PhotoMvDsl();
        init.invoke(photoMvDsl);
        setPhotoMv(photoMvDsl);
        return photoMvDsl;
    }

    public final RichTextCompat richText(Function1<? super RichTextDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        RichTextDsl richTextDsl = new RichTextDsl();
        init.invoke(richTextDsl);
        setRichText(richTextDsl);
        return richTextDsl;
    }

    public final StickersConfigCompat stickers(Function1<? super StickerDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        StickerDsl stickerDsl = new StickerDsl();
        init.invoke(stickerDsl);
        setStickerConfig(stickerDsl);
        return stickerDsl;
    }

    @Deprecated(message = "Infini上没有兼容，不再维护")
    public final EditUiConfig uiConfig(Function1<? super EditUiConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EditUiConfig editUiConfig = new EditUiConfig();
        init.invoke(editUiConfig);
        setUiConfig(editUiConfig);
        return getUiConfig();
    }
}
