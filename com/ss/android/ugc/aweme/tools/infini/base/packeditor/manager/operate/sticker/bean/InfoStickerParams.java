package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean;

import X.C713850Rsa;
import X.C713910Rsg;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfoStickerParams extends BaseStickerParams implements Parcelable {
    public static final C713910Rsg CREATOR = new Parcelable.Creator<InfoStickerParams>() { // from class: X.0Rsg
        @Override // android.os.Parcelable.Creator
        public final InfoStickerParams[] newArray(int i) {
            return new InfoStickerParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfoStickerParams createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new InfoStickerParams(source);
        }
    };
    public boolean buffer;
    public String[] params;
    public String path;
    public String pinFile;
    public boolean singleTrack;
    public String stickerId;
    public C713850Rsa subtitleStyle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean getBuffer() {
        return this.buffer;
    }

    public final String[] getParams() {
        return this.params;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getPinFile() {
        return this.pinFile;
    }

    public final boolean getSingleTrack() {
        return this.singleTrack;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final C713850Rsa getSubtitleStyle() {
        return this.subtitleStyle;
    }

    public InfoStickerParams() {
        this(BaseStickerParams.Type.INFO);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams
    public String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoStickerParams(path=");
        sb.append(this.path);
        sb.append(", params=");
        String[] strArr = this.params;
        if (strArr != null) {
            string = Arrays.toString(strArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", buffer=");
        sb.append(this.buffer);
        sb.append(')');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public final void setBuffer(boolean z) {
        this.buffer = z;
    }

    public final void setParams(String[] strArr) {
        this.params = strArr;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setPinFile(String str) {
        this.pinFile = str;
    }

    public final void setSingleTrack(boolean z) {
        this.singleTrack = z;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setSubtitleStyle(C713850Rsa c713850Rsa) {
        this.subtitleStyle = c713850Rsa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoStickerParams(BaseStickerParams.Type type) {
        super(type);
        Intrinsics.checkNotNullParameter(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfoStickerParams(Parcel parcel) {
        this(BaseStickerParams.Type.INFO);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        setUuid(string == null ? "" : string);
        setX(parcel.readFloat());
        setY(parcel.readFloat());
        setRotation(parcel.readFloat());
        setAlpha(parcel.readFloat());
        setScale(parcel.readFloat());
        setLayer(parcel.readInt());
    }

    private final List<Double> color2rgba(int i) {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Integer.valueOf(Color.alpha(i))});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Number) it.next()).intValue() / 255.0d));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String uuid = getUuid();
        if (uuid == null) {
            uuid = "";
        }
        parcel.writeString(uuid);
        parcel.writeFloat(getX());
        parcel.writeFloat(getY());
        parcel.writeFloat(getRotation());
        parcel.writeFloat(getAlpha());
        parcel.writeFloat(getScale());
        parcel.writeInt(getLayer());
    }
}
