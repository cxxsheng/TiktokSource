package com.bytedance.android.livesdk.wrds.syncdata.openplatform;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.ShelfCardAtmosphereSyncData")
/* loaded from: classes51.dex */
public final class ShelfCardAtmosphereSyncData implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("room_id")
    public final long a;

    @SerializedName("card_id")
    public final long b;

    @SerializedName("img")
    public final List<ImageModel> c;

    @SerializedName("sale_num")
    public final long d;

    @SerializedName("duration")
    public final int e;
    public final transient ReflectiveFlexDataNode f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShelfCardAtmosphereSyncData)) {
            return false;
        }
        ShelfCardAtmosphereSyncData shelfCardAtmosphereSyncData = (ShelfCardAtmosphereSyncData) obj;
        return this.a == shelfCardAtmosphereSyncData.a && this.b == shelfCardAtmosphereSyncData.b && Intrinsics.areEqual(this.c, shelfCardAtmosphereSyncData.c) && this.d == shelfCardAtmosphereSyncData.d && this.e == shelfCardAtmosphereSyncData.e;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.b;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<ImageModel> list = this.c;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j3 = this.d;
        return ((((i2 + iHashCode) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShelfCardAtmosphereSyncData(roomId=");
        sb.append(this.a);
        sb.append(", cardId=");
        sb.append(this.b);
        sb.append(", image=");
        sb.append(this.c);
        sb.append(", saleNum=");
        sb.append(this.d);
        sb.append(", duration=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZIZ() {
        return this.d;
    }

    public final long getCardId() {
        return this.b;
    }

    public final int getDuration() {
        return this.e;
    }

    public ShelfCardAtmosphereSyncData() {
        this(0L, 0L, null, 0L, 0);
    }

    public final String LIZ() {
        ImageModel imageModel;
        List<String> urls;
        List<ImageModel> list = this.c;
        if (list != null && (imageModel = (ImageModel) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (urls = imageModel.getUrls()) != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
        }
        return null;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("card_id", 2, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("duration", 5, C260330A2a.LIZJ, null), new C21247917yk("img", 3, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(2400)), new C21247917yk("sale_num", 4, c0a2z, null), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShelfCardAtmosphereSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ShelfCardAtmosphereSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(ShelfCardAtmosphereSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShelfCardAtmosphereSyncData(ProtoReader reader) {
        this(0L, 0L, null, 0L, 0);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShelfCardAtmosphereSyncData(long j, long j2, List<? extends ImageModel> list, long j3, int i) {
        this.a = j;
        this.b = j2;
        this.c = list;
        this.d = j3;
        this.e = i;
        this.f = new ReflectiveFlexDataNode(this);
    }
}
