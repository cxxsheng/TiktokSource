package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C0IF4;
import X.C445510HSg;
import X.InterfaceC1735810vA8;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StrategyNode implements InterfaceC1735810vA8<StrategyIndexNode>, Parcelable {
    public static final Parcelable.Creator<StrategyNode> CREATOR = new C445510HSg(StrategyNode.class);

    @SerializedName("index_local")
    public Integer a;

    @SerializedName("node_attribute")
    public String b;

    @SerializedName("node_type")
    public String c;

    @SerializedName("node_operation")
    public String d;

    @SerializedName("node_value")
    public String e;

    @SerializedName("config_name")
    public String f;

    @SerializedName("sub_node")
    public List<StrategyNode> g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.a.intValue());
        }
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeTypedList(this.g);
    }

    public StrategyNode() {
    }

    public final String LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.f;
    }

    public final Integer LIZJ() {
        return this.a;
    }

    public final List<StrategyNode> LIZLLL() {
        return this.g;
    }

    public final String LJ() {
        return this.d;
    }

    public final String LJFF() {
        return this.e;
    }

    public final String getType() {
        return this.c;
    }

    @Override // X.InterfaceC1735810vA8
    public final String buildIndex() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(this.c);
        sb.append(this.d);
        sb.append(this.e);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
        String strLJ = C0IF4.LJ(strRelease);
        Intrinsics.checkNotNull(strLJ);
        return strLJ;
    }

    @Override // X.InterfaceC1735810vA8
    public final void clearWithIndex(int i) {
        this.a = Integer.valueOf(i);
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    @Override // X.InterfaceC1735810vA8
    public final StrategyIndexNode buildIndexNode(int i) {
        StrategyIndexNode strategyIndexNode = new StrategyIndexNode();
        strategyIndexNode.LIZLLL(this.b);
        strategyIndexNode.LJFF(this.c);
        strategyIndexNode.LJ(this.d);
        strategyIndexNode.LJI(this.e);
        return strategyIndexNode;
    }

    public StrategyNode(Parcel parcel) {
        Integer numValueOf;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.a = numValueOf;
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.createTypedArrayList(CREATOR);
    }
}
