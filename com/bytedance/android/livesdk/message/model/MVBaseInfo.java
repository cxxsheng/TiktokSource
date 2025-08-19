package com.bytedance.android.livesdk.message.model;

import X.C0A2V;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MVUrlStruct;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MVBaseInfo implements InterfaceC2508409lX {
    public static final C0A2V Companion = new C0A2V();
    public static final InterfaceC21248117ym<MVBaseInfo> META;
    public static final InterfaceC21252217zR meta_cover_url;
    public static final InterfaceC21252217zR meta_download_addr;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_vid;

    @SerializedName("cover_url")
    public String coverUrl;
    public transient FlexDataNode dataNode;

    @SerializedName("download_addr")
    public MVUrlStruct downloadAddr;

    @SerializedName("duration")
    public int duration;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("vid")
    public String videoId;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final MVBaseInfo copy(String videoId, String str, String title, int i, MVUrlStruct mVUrlStruct) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(title, "title");
        return new MVBaseInfo(videoId, str, title, i, mVUrlStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MVBaseInfo)) {
            return false;
        }
        MVBaseInfo mVBaseInfo = (MVBaseInfo) obj;
        return Intrinsics.areEqual(this.videoId, mVBaseInfo.videoId) && Intrinsics.areEqual(this.coverUrl, mVBaseInfo.coverUrl) && Intrinsics.areEqual(this.title, mVBaseInfo.title) && this.duration == mVBaseInfo.duration && Intrinsics.areEqual(this.downloadAddr, mVBaseInfo.downloadAddr);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public int hashCode() {
        int iHashCode = this.videoId.hashCode() * 31;
        String str = this.coverUrl;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.title.hashCode()) * 31) + this.duration) * 31;
        MVUrlStruct mVUrlStruct = this.downloadAddr;
        return iHashCode2 + (mVUrlStruct != null ? mVUrlStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MVBaseInfo(videoId=");
        sb.append(this.videoId);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", downloadAddr=");
        sb.append(this.downloadAddr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final MVUrlStruct getDownloadAddr() {
        return this.downloadAddr;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public static final Type meta_download_addr$_anonymous_() {
        MVUrlStruct.Companion.getClass();
        return MVUrlStruct.META;
    }

    public MVBaseInfo() {
        this("", null, "", 0, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("vid", 1, c260390A2g, null);
        meta_vid = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("cover_url", 2, c260390A2g, null);
        meta_cover_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("duration", 4, C260330A2a.LIZJ, null);
        meta_duration = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("download_addr", 5, new C21247617yh("webcast.data.MVUrlStruct"), new AObjectS15S0000000_5(290));
        meta_download_addr = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MVBaseInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MVBaseInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(MVBaseInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setDownloadAddr(MVUrlStruct mVUrlStruct) {
        this.downloadAddr = mVUrlStruct;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setVideoId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoId = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MVBaseInfo(ProtoReader reader) {
        this("", null, "", 0, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public MVBaseInfo(String videoId, String str, String title, int i, MVUrlStruct mVUrlStruct) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(title, "title");
        this.videoId = videoId;
        this.coverUrl = str;
        this.title = title;
        this.duration = i;
        this.downloadAddr = mVUrlStruct;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }
}
