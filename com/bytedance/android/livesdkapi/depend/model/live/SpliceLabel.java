package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AFJ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.SpliceLabel")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class SpliceLabel extends FlexModelBase<ISpliceLabel> implements ISpliceLabel, InterfaceC2508409lX {
    public static final C0AFJ Companion = new C0AFJ();
    public static final InterfaceC21248117ym<SpliceLabel> META;
    public static final InterfaceC21252217zR meta_background_color;
    public static final InterfaceC21252217zR meta_background_image;
    public static final InterfaceC21252217zR meta_icon_height;
    public static final InterfaceC21252217zR meta_icon_image;
    public static final InterfaceC21252217zR meta_icon_raduis;
    public static final InterfaceC21252217zR meta_icon_width;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_text_color;
    public static final InterfaceC21252217zR meta_text_front_bold;
    public static final InterfaceC21252217zR meta_text_front_italic;
    public static final InterfaceC21252217zR meta_text_front_size;

    @SerializedName("background_image")
    public final ImageModel background;

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("text_front_bold")
    public final long bold;

    @SerializedName("icon_image")
    public final ImageModel icon;

    @SerializedName("icon_height")
    public final long iconHeight;

    @SerializedName("icon_raduis")
    public final long iconRadius;

    @SerializedName("icon_width")
    public final long iconWidth;

    @SerializedName("text_front_italic")
    public final long italic;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_front_size")
    public final long textSize;

    public final SpliceLabel copy(String str, String str2, ImageModel imageModel, ImageModel imageModel2, long j, long j2, long j3, long j4, long j5, long j6) {
        return new SpliceLabel(str, str2, imageModel, imageModel2, j, j2, j3, j4, j5, j6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpliceLabel)) {
            return false;
        }
        SpliceLabel spliceLabel = (SpliceLabel) obj;
        return Intrinsics.areEqual(this.text, spliceLabel.text) && Intrinsics.areEqual(this.textColor, spliceLabel.textColor) && Intrinsics.areEqual(this.background, spliceLabel.background) && Intrinsics.areEqual(this.icon, spliceLabel.icon) && this.iconWidth == spliceLabel.iconWidth && this.iconHeight == spliceLabel.iconHeight && this.iconRadius == spliceLabel.iconRadius && this.textSize == spliceLabel.textSize && this.bold == spliceLabel.bold && this.italic == spliceLabel.italic;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageModel imageModel = this.background;
        int iHashCode3 = (iHashCode2 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        ImageModel imageModel2 = this.icon;
        int iHashCode4 = (iHashCode3 + (imageModel2 != null ? imageModel2.hashCode() : 0)) * 31;
        long j = this.iconWidth;
        int i = (iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.iconHeight;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.iconRadius;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.textSize;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.bold;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.italic;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpliceLabel(text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", iconWidth=");
        sb.append(this.iconWidth);
        sb.append(", iconHeight=");
        sb.append(this.iconHeight);
        sb.append(", iconRadius=");
        sb.append(this.iconRadius);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", bold=");
        sb.append(this.bold);
        sb.append(", italic=");
        sb.append(this.italic);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ISpliceLabel
    public ImageModel getBackground() {
        return this.background;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ISpliceLabel
    public long getBold() {
        return this.bold;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ISpliceLabel
    public ImageModel getIcon() {
        return this.icon;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ISpliceLabel
    public long getIconHeight() {
        return this.iconHeight;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ISpliceLabel
    public long getIconRadius() {
        return this.iconRadius;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ISpliceLabel
    public long getIconWidth() {
        return this.iconWidth;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ISpliceLabel
    public long getItalic() {
        return this.italic;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ISpliceLabel
    public String getText() {
        return this.text;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ISpliceLabel
    public String getTextColor() {
        return this.textColor;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ISpliceLabel
    public long getTextSize() {
        return this.textSize;
    }

    public SpliceLabel() {
        this("", "", null, null, 0L, 0L, 0L, 0L, 0L, 0L);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("text_color", 2, c260390A2g, null);
        meta_text_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("background_image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2793));
        meta_background_image = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("icon_image", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2794));
        meta_icon_image = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("icon_width", 6, c0a2z, null);
        meta_icon_width = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("icon_height", 7, c0a2z, null);
        meta_icon_height = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("icon_raduis", 8, c0a2z, null);
        meta_icon_raduis = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("text_front_size", 9, c0a2z, null);
        meta_text_front_size = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("text_front_bold", 10, c0a2z, null);
        meta_text_front_bold = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("text_front_italic", 11, c0a2z, null);
        meta_text_front_italic = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("background_color", 5, c260390A2g, null);
        meta_background_color = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk7, c21247917yk9, c21247917yk11, c21247917yk6, c21247917yk4, c21247917yk10, c21247917yk, c21247917yk2, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SpliceLabel.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SpliceLabel");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(SpliceLabel.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpliceLabel(ProtoReader reader) {
        this("", "", null, null, 0L, 0L, 0L, 0L, 0L, 0L);
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public SpliceLabel(String str, String str2, ImageModel imageModel, ImageModel imageModel2, long j, long j2, long j3, long j4, long j5, long j6) {
        super(ISpliceLabel.class);
        this.text = str;
        this.textColor = str2;
        this.background = imageModel;
        this.icon = imageModel2;
        this.iconWidth = j;
        this.iconHeight = j2;
        this.iconRadius = j3;
        this.textSize = j4;
        this.bold = j5;
        this.italic = j6;
    }
}
