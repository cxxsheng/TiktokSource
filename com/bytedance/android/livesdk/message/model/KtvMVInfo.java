package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C261270A5q;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.message.MVUrlStruct;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class KtvMVInfo implements InterfaceC2508409lX {
    public static final C261270A5q Companion = new C261270A5q();
    public static final InterfaceC21248117ym<KtvMVInfo> META;
    public static final InterfaceC21252217zR meta_count;
    public static final InterfaceC21252217zR meta_create_time;
    public static final InterfaceC21252217zR meta_ktv_mv_type;
    public static final InterfaceC21252217zR meta_mv_base_info;

    @SerializedName("mv_base_info")
    public MVBaseInfo baseInfo;

    @SerializedName("count")
    public Integer count;

    @SerializedName("create_time")
    public long createTime;
    public transient FlexDataNode dataNode;
    public String fromRequestType;

    @SerializedName("ktv_mv_type")
    public int ktvMVType;
    public Long playDuration;
    public Long playStartTs;
    public Long songId;
    public String songName;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final KtvMVInfo copy(MVBaseInfo mVBaseInfo, Integer num, long j, int i) {
        return new KtvMVInfo(mVBaseInfo, num, j, i);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public int hashCode() {
        MVBaseInfo mVBaseInfo = this.baseInfo;
        int iHashCode = (mVBaseInfo == null ? 0 : mVBaseInfo.hashCode()) * 31;
        Integer num = this.count;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        long j = this.createTime;
        return ((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.ktvMVType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvMVInfo(baseInfo=");
        sb.append(this.baseInfo);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", ktvMVType=");
        sb.append(this.ktvMVType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MVBaseInfo getBaseInfo() {
        return this.baseInfo;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final String getFromRequestType() {
        return this.fromRequestType;
    }

    public final int getKtvMVType() {
        return this.ktvMVType;
    }

    public final Long getPlayDuration() {
        return this.playDuration;
    }

    public final Long getPlayStartTs() {
        return this.playStartTs;
    }

    public final Long getSongId() {
        return this.songId;
    }

    public final String getSongName() {
        return this.songName;
    }

    public static final Type meta_mv_base_info$_anonymous_() {
        MVBaseInfo.Companion.getClass();
        return MVBaseInfo.META;
    }

    public final void clearTsRecord() {
        this.playStartTs = null;
        this.playDuration = null;
    }

    public final String getCoverUrl() {
        MVBaseInfo mVBaseInfo = this.baseInfo;
        if (mVBaseInfo != null) {
            return mVBaseInfo.getCoverUrl();
        }
        return null;
    }

    public final String getVideoId() {
        String videoId;
        MVBaseInfo mVBaseInfo = this.baseInfo;
        if (mVBaseInfo == null || (videoId = mVBaseInfo.getVideoId()) == null) {
            return "";
        }
        return videoId;
    }

    public final boolean isOfficial() {
        if (this.ktvMVType == KtvTypetv.KTVMVType_OFFICIAl.ordinal()) {
            return true;
        }
        return false;
    }

    public final String mvType() {
        if (isOfficial()) {
            return "recommend";
        }
        return "user";
    }

    public KtvMVInfo() {
        this(null, 0, 0L, KtvTypetv.KTVMVType_Unknown.ordinal());
    }

    public final String getDownloadUrl() {
        MVUrlStruct downloadAddr;
        List<String> urlList;
        MVBaseInfo mVBaseInfo = this.baseInfo;
        Object obj = null;
        if (mVBaseInfo == null || (downloadAddr = mVBaseInfo.getDownloadAddr()) == null || (urlList = downloadAddr.getUrlList()) == null) {
            return null;
        }
        Iterator<T> it = urlList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!TextUtils.isEmpty((String) next)) {
                obj = next;
                break;
            }
        }
        return (String) obj;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("mv_base_info", 1, new C21247617yh("webcast.data.MVBaseInfo"), new AObjectS15S0000000_5(300));
        meta_mv_base_info = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("count", 2, c0a2z, null);
        meta_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("create_time", 3, c0a2z, null);
        meta_create_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ktv_mv_type", 4, C260330A2a.LIZJ, null);
        meta_ktv_mv_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvMVInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KTVMVInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(KtvMVInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void recordDuration() {
        Long l = this.playStartTs;
        if (l == null) {
            this.playStartTs = Long.valueOf(System.currentTimeMillis());
            return;
        }
        Long l2 = this.playDuration;
        if (l2 == null) {
            this.playDuration = Long.valueOf(System.currentTimeMillis() - l.longValue());
            this.playStartTs = Long.valueOf(System.currentTimeMillis());
        } else {
            this.playDuration = Long.valueOf(l2.longValue() + (System.currentTimeMillis() - l.longValue()));
            this.playStartTs = Long.valueOf(System.currentTimeMillis());
        }
    }

    public final void setBaseInfo(MVBaseInfo mVBaseInfo) {
        this.baseInfo = mVBaseInfo;
    }

    public final void setCount(Integer num) {
        this.count = num;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setFromRequestType(String str) {
        this.fromRequestType = str;
    }

    public final void setKtvMVType(int i) {
        this.ktvMVType = i;
    }

    public final void setPlayDuration(Long l) {
        this.playDuration = l;
    }

    public final void setPlayStartTs(Long l) {
        this.playStartTs = l;
    }

    public final void setSongId(Long l) {
        this.songId = l;
    }

    public final void setSongName(String str) {
        this.songName = str;
    }

    public boolean equals(Object obj) {
        String videoId;
        if (obj instanceof KtvMVInfo) {
            MVBaseInfo mVBaseInfo = this.baseInfo;
            String videoId2 = null;
            if (mVBaseInfo != null) {
                videoId = mVBaseInfo.getVideoId();
            } else {
                videoId = null;
            }
            MVBaseInfo mVBaseInfo2 = ((KtvMVInfo) obj).baseInfo;
            if (mVBaseInfo2 != null) {
                videoId2 = mVBaseInfo2.getVideoId();
            }
            return Intrinsics.areEqual(videoId, videoId2);
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvMVInfo(ProtoReader reader) {
        this(null, 0, 0L, KtvTypetv.KTVMVType_Unknown.ordinal());
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public KtvMVInfo(MVBaseInfo mVBaseInfo, Integer num, long j, int i) {
        this.baseInfo = mVBaseInfo;
        this.count = num;
        this.createTime = j;
        this.ktvMVType = i;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }
}
