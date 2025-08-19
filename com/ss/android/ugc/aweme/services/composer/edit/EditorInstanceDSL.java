package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.ugc.aweme.EditorCanvasConfig;
import com.ss.ugc.aweme.EditorResource;
import com.ss.ugc.aweme.richtext.RichText;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EditorInstanceDSL extends EditorInstanceCompat implements Slab {
    public static final Parcelable.Creator<EditorInstanceDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<EditorInstanceDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorInstanceDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditorInstanceDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorInstanceDSL[] newArray(int i) {
            return new EditorInstanceDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceCompat, com.ss.ugc.aweme.EditorInstance, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final EditorCanvasConfig canvas(Function1<? super EditorCanvasConfigDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EditorCanvasConfigDSL editorCanvasConfigDSL = new EditorCanvasConfigDSL();
        init.invoke(editorCanvasConfigDSL);
        setCanvasConfig(editorCanvasConfigDSL);
        return editorCanvasConfigDSL;
    }

    public final FilterConfigCompat filter(Function1<? super FilterConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FilterConfigDsl filterConfigDsl = new FilterConfigDsl();
        init.invoke(filterConfigDsl);
        setFilterConfig(filterConfigDsl);
        return filterConfigDsl;
    }

    public final InteractInfo interactInfo(Function1<? super InteractInfo, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        InteractInfoDSL interactInfoDSL = new InteractInfoDSL();
        init.invoke(interactInfoDSL);
        setInteractInfo(interactInfoDSL);
        return interactInfoDSL;
    }

    public final EditorResource resource(Function1<? super EditorResourceDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EditorResourceDSL editorResourceDSL = new EditorResourceDSL();
        init.invoke(editorResourceDSL);
        setResource(editorResourceDSL);
        return editorResourceDSL;
    }

    public final RichText richText(Function1<? super RichTextDsl, Unit> init) {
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
}
