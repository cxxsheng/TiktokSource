package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2517809n3;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ReplayListExtra implements InterfaceC2508409lX {
    public static final C2517809n3 Companion = new C2517809n3();
    public static final InterfaceC21248117ym<ReplayListExtra> META;
    public static final InterfaceC21252217zR meta_show_replay_list_time;

    @SerializedName("show_replay_list_time")
    public int _showReplayTimeType;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplayListExtra(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final int getShowReplayTimeType() {
        return this._showReplayTimeType;
    }

    public final int get_showReplayTimeType() {
        return this._showReplayTimeType;
    }

    public final void setShowReplayTimeType(int i) {
        this._showReplayTimeType = i;
    }

    public final void set_showReplayTimeType(int i) {
        this._showReplayTimeType = i;
    }

    public ReplayListExtra() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("show_replay_list_time", 1, C260330A2a.LIZJ, null);
        meta_show_replay_list_time = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ReplayListExtra.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.show.ReplayListExtra");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ReplayListExtra.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
