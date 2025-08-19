package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C264570AIi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomExtra")
/* loaded from: classes51.dex */
public final class RoomExtra implements InterfaceC2508409lX {
    public static final C264570AIi Companion = new C264570AIi();
    public static final InterfaceC21248117ym<RoomExtra> META;
    public static final InterfaceC21252217zR meta_is_sandbox;
    public static final InterfaceC21252217zR meta_realtime_playback_qualities;
    public static final InterfaceC21252217zR meta_realtime_playback_shift;
    public static final InterfaceC21252217zR meta_realtime_playback_start_shift;
    public static final InterfaceC21252217zR meta_realtime_replay_enabled;
    public static final InterfaceC21252217zR meta_xigua_uid;

    @SerializedName("is_sandbox")
    public boolean _isSandbox;

    @SerializedName("realtime_playback_qualities")
    public List<? extends IQuality> _realTimePlaybackQualities;

    @SerializedName("realtime_playback_shift")
    public long _realTimePlaybackShift;

    @SerializedName("realtime_playback_start_shift")
    public long _realTimePlaybackShiftStart;

    @SerializedName("realtime_replay_enabled")
    public boolean _realTimeReplayEnable;

    @SerializedName("xigua_uid")
    public long _xiguaUid;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public static final Type meta_realtime_playback_qualities$_anonymous_() {
        return C21247217yd.LIZJ(IQuality.class);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final List<IQuality> getRealTimePlaybackQualities() {
        return this._realTimePlaybackQualities;
    }

    public final long getRealTimePlaybackShift() {
        return this._realTimePlaybackShift;
    }

    public final long getRealTimePlaybackShiftStart() {
        return this._realTimePlaybackShiftStart;
    }

    public final boolean getRealTimeReplayEnable() {
        return this._realTimeReplayEnable;
    }

    public final long getXiguaUid() {
        return this._xiguaUid;
    }

    public final boolean get_isSandbox() {
        return this._isSandbox;
    }

    public final List<IQuality> get_realTimePlaybackQualities() {
        return this._realTimePlaybackQualities;
    }

    public final long get_realTimePlaybackShift() {
        return this._realTimePlaybackShift;
    }

    public final long get_realTimePlaybackShiftStart() {
        return this._realTimePlaybackShiftStart;
    }

    public final boolean get_realTimeReplayEnable() {
        return this._realTimeReplayEnable;
    }

    public final long get_xiguaUid() {
        return this._xiguaUid;
    }

    public final boolean isSandbox() {
        return this._isSandbox;
    }

    public final void set_isSandbox(boolean z) {
        this._isSandbox = z;
    }

    public final void set_realTimePlaybackQualities(List<? extends IQuality> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._realTimePlaybackQualities = value;
    }

    public final void set_realTimePlaybackShift(long j) {
        this._realTimePlaybackShift = j;
    }

    public final void set_realTimePlaybackShiftStart(long j) {
        this._realTimePlaybackShiftStart = j;
    }

    public final void set_realTimeReplayEnable(boolean z) {
        this._realTimeReplayEnable = z;
    }

    public final void set_xiguaUid(long j) {
        this._xiguaUid = j;
    }

    public RoomExtra() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._realTimePlaybackShiftStart = 10800L;
        this._realTimePlaybackQualities = new ArrayList();
    }

    public final boolean supportPlayBack() {
        if (getRealTimeReplayEnable() && !getRealTimePlaybackQualities().isEmpty()) {
            return true;
        }
        return false;
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_sandbox", 1, c260360A2d, null);
        meta_is_sandbox = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("xigua_uid", 5, c0a2z, null);
        meta_xigua_uid = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("realtime_replay_enabled", 12, c260360A2d, null);
        meta_realtime_replay_enabled = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("realtime_playback_shift", 13, c0a2z, null);
        meta_realtime_playback_shift = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("realtime_playback_start_shift", 14, c0a2z, null);
        meta_realtime_playback_start_shift = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("realtime_playback_qualities", 15, new C1607280rop(new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Options.Quality")), new AObjectS15S0000000_5(360));
        meta_realtime_playback_qualities = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk6, c21247917yk4, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomExtra.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(RoomExtra.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomExtra(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._realTimePlaybackShiftStart = 10800L;
        this._realTimePlaybackQualities = new ArrayList();
        getDataNode().initWith(reader, META);
    }
}
