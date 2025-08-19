package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2578009wl;
import X.C260390A2g;
import X.C264810AJg;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class KtvAtmosphereVideoContent implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @IgnoreProtoFieldCheck
    @SerializedName("uid")
    public long a;

    @IgnoreProtoFieldCheck
    @SerializedName("open_id")
    public String b;

    @SerializedName("song_id")
    public Long c;

    @SerializedName("video_info")
    public C264810AJg d;

    @SerializedName("mv_info")
    public KtvMVInfo e;

    @SerializedName("k_song_uid")
    public long f;
    public final transient ReflectiveFlexDataNode g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvAtmosphereVideoContent)) {
            return false;
        }
        KtvAtmosphereVideoContent ktvAtmosphereVideoContent = (KtvAtmosphereVideoContent) obj;
        return this.a == ktvAtmosphereVideoContent.a && Intrinsics.areEqual(this.b, ktvAtmosphereVideoContent.b) && Intrinsics.areEqual(this.c, ktvAtmosphereVideoContent.c) && Intrinsics.areEqual(this.d, ktvAtmosphereVideoContent.d) && Intrinsics.areEqual(this.e, ktvAtmosphereVideoContent.e) && this.f == ktvAtmosphereVideoContent.f;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public final int hashCode() {
        long j = this.a;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.b.hashCode()) * 31;
        Long l = this.c;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        C264810AJg c264810AJg = this.d;
        int iHashCode3 = (iHashCode2 + (c264810AJg == null ? 0 : c264810AJg.hashCode())) * 31;
        KtvMVInfo ktvMVInfo = this.e;
        int iHashCode4 = ktvMVInfo != null ? ktvMVInfo.hashCode() : 0;
        long j2 = this.f;
        return ((iHashCode3 + iHashCode4) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvAtmosphereVideoContent(uid=");
        sb.append(this.a);
        sb.append(", openId=");
        sb.append(this.b);
        sb.append(", songId=");
        sb.append(this.c);
        sb.append(", videoInfo=");
        sb.append(this.d);
        sb.append(", mvInfo=");
        sb.append(this.e);
        sb.append(", kSongUid=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final KtvMVInfo getMvInfo() {
        return this.e;
    }

    public final Long getSongId() {
        return this.c;
    }

    public final C264810AJg getVideoInfo() {
        return this.d;
    }

    public KtvAtmosphereVideoContent() {
        this(0L, "", null, null, null, 0L);
    }

    public final String getIdString() {
        return C2578009wl.LIZLLL(Long.valueOf(this.a), this.b);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("uid", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("song_id", 2, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("video_info", 3, new C21247617yh("webcast.data.KtvAtmosphereVideoInfo"), new AObjectS15S0000000_5(281));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, new C21247917yk("k_song_uid", 5, c0a2z, null), new C21247917yk("mv_info", 4, new C21247617yh("webcast.data.KTVMVInfo"), new AObjectS15S0000000_5(283)), c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvAtmosphereVideoContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvAtmosphereVideoContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(KtvAtmosphereVideoContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvAtmosphereVideoContent(ProtoReader reader) {
        this(0L, "", null, null, null, 0L);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    public KtvAtmosphereVideoContent(long j, String openId, Long l, C264810AJg c264810AJg, KtvMVInfo ktvMVInfo, long j2) {
        Intrinsics.checkNotNullParameter(openId, "openId");
        this.a = j;
        this.b = openId;
        this.c = l;
        this.d = c264810AJg;
        this.e = ktvMVInfo;
        this.f = j2;
        this.g = new ReflectiveFlexDataNode(this);
    }
}
