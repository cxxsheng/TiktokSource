package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean;

import X.C713870Rsc;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.ImageStickerParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageStickerParams extends BaseStickerParams implements Parcelable {
    public static final C713870Rsc CREATOR = new Parcelable.Creator<ImageStickerParams>() { // from class: X.0Rsc
        @Override // android.os.Parcelable.Creator
        public final ImageStickerParams[] newArray(int i) {
            return new ImageStickerParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageStickerParams createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            ImageStickerParams imageStickerParams = new ImageStickerParams(0);
            String string = source.readString();
            String str = "";
            if (string == null) {
                string = "";
            }
            imageStickerParams.setUuid(string);
            String string2 = source.readString();
            if (string2 != null) {
                str = string2;
            }
            imageStickerParams.a = str;
            imageStickerParams.b = source.readFloat();
            imageStickerParams.c = source.readFloat();
            imageStickerParams.setX(source.readFloat());
            imageStickerParams.setY(source.readFloat());
            imageStickerParams.setRotation(source.readFloat());
            imageStickerParams.setAlpha(source.readFloat());
            imageStickerParams.setScale(source.readFloat());
            imageStickerParams.setLayer(source.readInt());
            return imageStickerParams;
        }
    };
    public String a;
    public float b;
    public float c;
    public String d;

    public ImageStickerParams() {
        this(0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageStickerParams(path=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        sb.append(this.c);
        sb.append(')');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public ImageStickerParams(int i) {
        super(BaseStickerParams.Type.IMAGE);
        this.a = null;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String uuid = getUuid();
        String str = "";
        if (uuid == null) {
            uuid = "";
        }
        parcel.writeString(uuid);
        String str2 = this.a;
        if (str2 != null) {
            str = str2;
        }
        parcel.writeString(str);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.c);
        parcel.writeFloat(getX());
        parcel.writeFloat(getY());
        parcel.writeFloat(getRotation());
        parcel.writeFloat(getAlpha());
        parcel.writeFloat(getScale());
        parcel.writeInt(getLayer());
    }
}
