package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262590AAs;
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
public final class EpisodeStats implements InterfaceC2508409lX {
    public static final C262590AAs Companion = new C262590AAs();
    public static final InterfaceC21248117ym<EpisodeStats> META;
    public static final InterfaceC21252217zR meta_up_right_stats_str;

    @SerializedName("up_right_stats_str")
    public String _upRightStatusStr;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getUpRightStatusStr() {
        return this._upRightStatusStr;
    }

    public final String get_upRightStatusStr() {
        return this._upRightStatusStr;
    }

    public final void setUpRightStatusStr(String str) {
        this._upRightStatusStr = str;
    }

    public final void set_upRightStatusStr(String str) {
        this._upRightStatusStr = str;
    }

    public EpisodeStats() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._upRightStatusStr = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("up_right_stats_str", 1, C260390A2g.LIZJ, null);
        meta_up_right_stats_str = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EpisodeStats.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EpisodeStats");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(EpisodeStats.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EpisodeStats(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._upRightStatusStr = "";
        getDataNode().initWith(reader, META);
    }
}
