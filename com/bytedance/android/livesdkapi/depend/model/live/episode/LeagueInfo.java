package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2527509oc;
import X.C260390A2g;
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
public final class LeagueInfo implements InterfaceC2508409lX {
    public static final C2527509oc Companion = new C2527509oc();
    public static final InterfaceC21248117ym<LeagueInfo> META;
    public static final InterfaceC21252217zR meta_cnn_name;
    public static final InterfaceC21252217zR meta_enn_name;
    public static final InterfaceC21252217zR meta_league_id;
    public static final InterfaceC21252217zR meta_season;

    @SerializedName("cnn_name")
    public String _cnnName;

    @SerializedName("enn_name")
    public String _ennName;

    @SerializedName("league_id")
    public long _leagueId;

    @SerializedName("season")
    public String _season;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getCnnName() {
        return this._cnnName;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getEnnName() {
        return this._ennName;
    }

    public final long getLeagueId() {
        return this._leagueId;
    }

    public final String getSeason() {
        return this._season;
    }

    public final String get_cnnName() {
        return this._cnnName;
    }

    public final String get_ennName() {
        return this._ennName;
    }

    public final long get_leagueId() {
        return this._leagueId;
    }

    public final String get_season() {
        return this._season;
    }

    public final void setCnnName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._cnnName = str;
    }

    public final void setEnnName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._ennName = str;
    }

    public final void setLeagueId(long j) {
        this._leagueId = j;
    }

    public final void setSeason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._season = str;
    }

    public final void set_cnnName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._cnnName = value;
    }

    public final void set_ennName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._ennName = value;
    }

    public final void set_leagueId(long j) {
        this._leagueId = j;
    }

    public final void set_season(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._season = value;
    }

    public LeagueInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._cnnName = "";
        this._ennName = "";
        this._season = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("league_id", 1, C0A2Z.LIZJ, null);
        meta_league_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("cnn_name", 2, c260390A2g, null);
        meta_cnn_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enn_name", 3, c260390A2g, null);
        meta_enn_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("season", 4, c260390A2g, null);
        meta_season = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LeagueInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LeagueInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(LeagueInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LeagueInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._cnnName = "";
        this._ennName = "";
        this._season = "";
        getDataNode().initWith(reader, META);
    }
}
