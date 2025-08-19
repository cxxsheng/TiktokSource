package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C0A9B;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C264810AJg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class KtvStreamSingSyncData implements InterfaceC2508409lX {
    public static final C0A9B Companion = new C0A9B();
    public static final InterfaceC21248117ym<KtvStreamSingSyncData> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_mv_info;
    public static final InterfaceC21252217zR meta_song;
    public static final InterfaceC21252217zR meta_time_stamp;
    public static final InterfaceC21252217zR meta_video_info;

    @SerializedName("mv_info")
    public KtvMVInfo _mvInfo;

    @SerializedName("action")
    public Integer action;
    public transient FlexDataNode dataNode;

    @SerializedName("song")
    public KtvMusic songInfo;

    @SerializedName("time_stamp")
    public Long timeStamp;

    @SerializedName("video_info")
    public C264810AJg videoInfo;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final KtvMVInfo getMvInfo() {
        return this._mvInfo;
    }

    public final KtvMVInfo get_mvInfo() {
        return this._mvInfo;
    }

    public final void setMvInfo(KtvMVInfo ktvMVInfo) {
        this._mvInfo = ktvMVInfo;
    }

    public final void set_mvInfo(KtvMVInfo ktvMVInfo) {
        this._mvInfo = ktvMVInfo;
    }

    public static final Type meta_mv_info$_anonymous_$1() {
        KtvMVInfo.Companion.getClass();
        return KtvMVInfo.META;
    }

    public static final Type meta_song$_anonymous_() {
        KtvMusic.I.getClass();
        return KtvMusic.f6879J;
    }

    public KtvStreamSingSyncData() {
        this.action = Integer.valueOf(Action.ACTION_START.getValue());
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("song", 1, new C21247617yh("webcast.data.KtvSongStruct"), new AObjectS15S0000000_5(329));
        meta_song = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("video_info", 2, new C21247617yh("webcast.data.KtvAtmosphereVideoInfo"), new AObjectS15S0000000_5(330));
        meta_video_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("mv_info", 5, new C21247617yh("webcast.data.KTVMVInfo"), new AObjectS15S0000000_5(332));
        meta_mv_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("time_stamp", 3, C0A2Z.LIZJ, null);
        meta_time_stamp = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("action", 4, C260330A2a.LIZJ, null);
        meta_action = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvStreamSingSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvStreamSingSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(KtvStreamSingSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvStreamSingSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.action = Integer.valueOf(Action.ACTION_START.getValue());
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
