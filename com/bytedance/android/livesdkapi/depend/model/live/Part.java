package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0AFN;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C445510HSg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PreviewExposeData.PreviewExtendArea.Part")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class Part extends FlexModelBase<IPart> implements IPart, InterfaceC2508409lX, C07WH, Parcelable {
    public static final Parcelable.Creator<Part> CREATOR = new C445510HSg(Part.class);
    public static final C0AFN Companion = new C0AFN();
    public static final InterfaceC21248117ym<Part> META;
    public static final InterfaceC21252217zR meta_background_color;
    public static final InterfaceC21252217zR meta_bold;
    public static final InterfaceC21252217zR meta_cuttable;
    public static final InterfaceC21252217zR meta_deleted;
    public static final InterfaceC21252217zR meta_fontSize;
    public static final InterfaceC21252217zR meta_font_color;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_interval;
    public static final InterfaceC21252217zR meta_left_image;
    public static final InterfaceC21252217zR meta_part_type;
    public static final InterfaceC21252217zR meta_text;

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("bold")
    public Boolean bold;

    @SerializedName("cuttable")
    public boolean cuttable;

    @SerializedName("deleted")
    public boolean deleted;

    @SerializedName("font_color")
    public String fontColor;

    @SerializedName("fontSize")
    public Integer fontSize;

    @SerializedName("image")
    public ImageModel image;
    public NullableCachedModelProperty<ImageModel> imageDelegate;

    @SerializedName("interval")
    public Integer interval;

    @SerializedName("left_image")
    public ImageModel leftImage;
    public NullableCachedModelProperty<ImageModel> leftImageDelegate;

    @SerializedName("part_type")
    public Integer partType;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPart
    public String getBackgroundColor() {
        return (String) getDataNode().get(meta_background_color, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPart
    public Boolean getBold() {
        return (Boolean) getDataNode().get(meta_bold, Boolean.FALSE);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPart
    public boolean getCuttable() {
        return ((Boolean) getDataNode().get(meta_cuttable, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPart
    public boolean getDeleted() {
        return ((Boolean) getDataNode().get(meta_deleted, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPart
    public String getFontColor() {
        return (String) getDataNode().get(meta_font_color, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPart
    public Integer getFontSize() {
        return (Integer) getDataNode().get(meta_fontSize, 0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPart
    public ImageModel getImage() {
        return this.imageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPart
    public Integer getInterval() {
        return (Integer) getDataNode().get(meta_interval, 0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPart
    public ImageModel getLeftImage() {
        return this.leftImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPart
    public Integer getPartType() {
        return (Integer) getDataNode().get(meta_part_type, 0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPart
    public String getText() {
        return (String) getDataNode().get(meta_text, null);
    }

    public void setBackgroundColor(String str) {
        getDataNode().set(meta_background_color, str);
    }

    public void setBold(Boolean bool) {
        getDataNode().set(meta_bold, bool);
    }

    public void setCuttable(boolean z) {
        getDataNode().set(meta_cuttable, Boolean.valueOf(z));
    }

    public void setDeleted(boolean z) {
        getDataNode().set(meta_deleted, Boolean.valueOf(z));
    }

    public void setFontColor(String str) {
        getDataNode().set(meta_font_color, str);
    }

    public void setFontSize(Integer num) {
        getDataNode().set(meta_fontSize, num);
    }

    public void setImage(ImageModel imageModel) {
        this.imageDelegate.setValue(imageModel);
    }

    public void setInterval(Integer num) {
        getDataNode().set(meta_interval, num);
    }

    public void setLeftImage(ImageModel imageModel) {
        this.leftImageDelegate.setValue(imageModel);
    }

    public void setPartType(Integer num) {
        getDataNode().set(meta_part_type, num);
    }

    public void setText(String str) {
        getDataNode().set(meta_text, str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.fontSize == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.fontSize.intValue());
        }
        if (this.interval == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.interval.intValue());
        }
        parcel.writeString(this.text);
        parcel.writeByte(this.cuttable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.deleted ? (byte) 1 : (byte) 0);
        parcel.writeString(this.fontColor);
        if (this.bold == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.bold.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.image, i);
        if (this.partType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.partType.intValue());
        }
        parcel.writeString(this.backgroundColor);
        parcel.writeParcelable(this.leftImage, i);
        parcel.writeParcelable(this.imageDelegate, i);
        parcel.writeParcelable(this.leftImageDelegate, i);
    }

    public Part() {
        super(IPart.class);
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_image, null);
        this.leftImageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_left_image, null);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("fontSize", 1, c260330A2a, null);
        meta_fontSize = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("interval", 2, c260330A2a, null);
        meta_interval = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("text", 3, c260390A2g, null);
        meta_text = c21247917yk3;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("cuttable", 4, c260360A2d, null);
        meta_cuttable = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("deleted", 5, c260360A2d, null);
        meta_deleted = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("font_color", 6, c260390A2g, null);
        meta_font_color = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("bold", 7, c260360A2d, null);
        meta_bold = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("image", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2610));
        meta_image = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("part_type", 8, c260330A2a, null);
        meta_part_type = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("background_color", 10, c260390A2g, null);
        meta_background_color = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("left_image", 11, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2611));
        meta_left_image = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk4, c21247917yk5, c21247917yk10, c21247917yk6, c21247917yk, c21247917yk2, c21247917yk9, c21247917yk3, c21247917yk7, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Part.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.PreviewExtendArea.Part");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(Part.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Part(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_image, null);
        this.leftImageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_left_image, null);
        getDataNode().initWith(reader, META);
    }

    public Part(Parcel parcel) {
        boolean z;
        boolean z2;
        super(IPart.class);
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_image, null);
        this.leftImageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_left_image, null);
        if (parcel.readByte() == 0) {
            this.fontSize = null;
        } else {
            this.fontSize = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.interval = null;
        } else {
            this.interval = Integer.valueOf(parcel.readInt());
        }
        this.text = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.cuttable = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.deleted = z2;
        this.fontColor = parcel.readString();
        if (parcel.readByte() == 0) {
            this.bold = null;
        } else {
            this.bold = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.image = (ImageModel) parcel.readParcelable(ImageModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.partType = null;
        } else {
            this.partType = Integer.valueOf(parcel.readInt());
        }
        this.backgroundColor = parcel.readString();
        this.leftImage = (ImageModel) parcel.readParcelable(ImageModel.class.getClassLoader());
        this.imageDelegate = (NullableCachedModelProperty) parcel.readParcelable(NullableCachedModelProperty.class.getClassLoader());
        this.leftImageDelegate = (NullableCachedModelProperty) parcel.readParcelable(NullableCachedModelProperty.class.getClassLoader());
    }
}
