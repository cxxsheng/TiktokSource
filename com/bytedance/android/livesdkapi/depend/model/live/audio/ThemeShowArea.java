package com.bytedance.android.livesdkapi.depend.model.live.audio;

import X.C07WH;
import X.C0A2Z;
import X.C0AFL;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdkapi.depend.model.live.audio.ThemeShowArea;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ShowArea")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ThemeShowArea extends FlexModelBase<IThemeShowArea> implements Parcelable, IThemeShowArea, InterfaceC2508409lX, C07WH {
    public static final InterfaceC21248117ym<ThemeShowArea> META;
    public static final InterfaceC21252217zR meta_h;
    public static final InterfaceC21252217zR meta_w;
    public static final InterfaceC21252217zR meta_x;
    public static final InterfaceC21252217zR meta_y;

    @SerializedName("h")
    public long h;

    @SerializedName("w")
    public long w;

    @SerializedName("x")
    public long x;

    @SerializedName("y")
    public long y;
    public static final C0AFL Companion = new C0AFL();
    public static final Parcelable.Creator<ThemeShowArea> CREATOR = new Parcelable.Creator<ThemeShowArea>() { // from class: X.0AFu
        @Override // android.os.Parcelable.Creator
        public final ThemeShowArea[] newArray(int i) {
            return new ThemeShowArea[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ThemeShowArea createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ThemeShowArea();
        }
    };

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemeShowArea(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea
    public long getH() {
        return ((Long) getDataNode().get(meta_h, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea
    public long getW() {
        return ((Long) getDataNode().get(meta_w, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea
    public long getX() {
        return ((Long) getDataNode().get(meta_x, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea
    public long getY() {
        return ((Long) getDataNode().get(meta_y, 0L)).longValue();
    }

    public void setH(long j) {
        getDataNode().set(meta_h, Long.valueOf(j));
    }

    public void setW(long j) {
        getDataNode().set(meta_w, Long.valueOf(j));
    }

    public void setX(long j) {
        getDataNode().set(meta_x, Long.valueOf(j));
    }

    public void setY(long j) {
        getDataNode().set(meta_y, Long.valueOf(j));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public ThemeShowArea() {
        super(IThemeShowArea.class);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("x", 1, c0a2z, null);
        meta_x = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("y", 2, c0a2z, null);
        meta_y = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("h", 3, c0a2z, null);
        meta_h = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("w", 4, c0a2z, null);
        meta_w = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ThemeShowArea.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShowArea");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(ThemeShowArea.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
