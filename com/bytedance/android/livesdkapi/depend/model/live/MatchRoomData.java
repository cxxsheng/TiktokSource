package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AAX;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MatchRoomData implements InterfaceC2508409lX {
    public static final C0AAX Companion = new Object() { // from class: X.0AAX
    };
    public static final InterfaceC21248117ym<MatchRoomData> META;
    public static final InterfaceC21252217zR meta_drawer;
    public static final InterfaceC21252217zR meta_drawer_label;
    public static final InterfaceC21252217zR meta_drawer_official_label;
    public static final InterfaceC21252217zR meta_match;
    public static final InterfaceC21252217zR meta_match_background;
    public static final InterfaceC21252217zR meta_match_user_info;
    public static final InterfaceC21252217zR meta_pcu_str;

    @SerializedName("drawer")
    public MatchDrawer _drawer;

    @SerializedName("drawer_label")
    public IImageModel _drawerLabel;

    @SerializedName("match")
    public MatchData _match;

    @SerializedName("match_user_info")
    public MatchUserInfo _matchUserInfo;

    @SerializedName("drawer_official_label")
    public IImageModel _officialLabel;

    @SerializedName("pcu_str")
    public String _onlineCount;

    @SerializedName("match_background")
    public IImageModel _scoreBoardBackground;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchRoomData(ProtoReader reader) {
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

    public final MatchDrawer getDrawer() {
        return this._drawer;
    }

    public final IImageModel getDrawerLabel() {
        return this._drawerLabel;
    }

    public final MatchData getMatch() {
        return this._match;
    }

    public final MatchUserInfo getMatchUserInfo() {
        return this._matchUserInfo;
    }

    public final IImageModel getOfficialLabel() {
        return this._officialLabel;
    }

    public final String getOnlineCount() {
        return this._onlineCount;
    }

    public final IImageModel getScoreBoardBackground() {
        return this._scoreBoardBackground;
    }

    public final MatchDrawer get_drawer() {
        return this._drawer;
    }

    public final IImageModel get_drawerLabel() {
        return this._drawerLabel;
    }

    public final MatchData get_match() {
        return this._match;
    }

    public final MatchUserInfo get_matchUserInfo() {
        return this._matchUserInfo;
    }

    public final IImageModel get_officialLabel() {
        return this._officialLabel;
    }

    public final String get_onlineCount() {
        return this._onlineCount;
    }

    public final IImageModel get_scoreBoardBackground() {
        return this._scoreBoardBackground;
    }

    public final void setDrawer(MatchDrawer matchDrawer) {
        this._drawer = matchDrawer;
    }

    public final void setDrawerLabel(IImageModel iImageModel) {
        this._drawerLabel = iImageModel;
    }

    public final void setMatch(MatchData matchData) {
        this._match = matchData;
    }

    public final void setMatchUserInfo(MatchUserInfo matchUserInfo) {
        this._matchUserInfo = matchUserInfo;
    }

    public final void setOfficialLabel(IImageModel iImageModel) {
        this._officialLabel = iImageModel;
    }

    public final void setOnlineCount(String str) {
        this._onlineCount = str;
    }

    public final void setScoreBoardBackground(IImageModel iImageModel) {
        this._scoreBoardBackground = iImageModel;
    }

    public final void set_drawer(MatchDrawer matchDrawer) {
        this._drawer = matchDrawer;
    }

    public final void set_drawerLabel(IImageModel iImageModel) {
        this._drawerLabel = iImageModel;
    }

    public final void set_match(MatchData matchData) {
        this._match = matchData;
    }

    public final void set_matchUserInfo(MatchUserInfo matchUserInfo) {
        this._matchUserInfo = matchUserInfo;
    }

    public final void set_officialLabel(IImageModel iImageModel) {
        this._officialLabel = iImageModel;
    }

    public final void set_onlineCount(String str) {
        this._onlineCount = str;
    }

    public final void set_scoreBoardBackground(IImageModel iImageModel) {
        this._scoreBoardBackground = iImageModel;
    }

    public static final class MatchDetail implements InterfaceC2508409lX {
        public static final C21247717yi i;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("left_name")
        public String b;

        @SerializedName("left_logo")
        public IImageModel c;

        @SerializedName("left_goal")
        public String d;

        @SerializedName("right_name")
        public String e;

        @SerializedName("right_logo")
        public IImageModel f;

        @SerializedName("right_goal")
        public String g;

        @SerializedName("timestamp")
        public long h;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MatchDetail(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, i);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public MatchDetail() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("left_name", 1, c260390A2g, null);
            C21247917yk c21247917yk2 = new C21247917yk("left_logo", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2593));
            C21247917yk c21247917yk3 = new C21247917yk("left_goal", 3, c260390A2g, null);
            C21247917yk c21247917yk4 = new C21247917yk("right_name", 6, c260390A2g, null);
            int i2 = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("right_goal", 8, c260390A2g, null), c21247917yk2, c21247917yk3, new C21247917yk("right_logo", 7, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2594)), c21247917yk4, new C21247917yk("timestamp", 11, C0A2Z.LIZJ, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchDetail.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.Against");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i2++;
            } while (i2 < 7);
            i = new C21247717yi(MatchDetail.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class MatchDrawer implements InterfaceC2508409lX {
        public static final C21247717yi g;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("entry_name")
        public String b;

        @SerializedName("entry_icon")
        public IImageModel c;

        @SerializedName("drawer_title")
        public String d;

        @SerializedName("drawer_background")
        public IImageModel e;

        @SerializedName("return_btn_text")
        public String f;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MatchDrawer(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, g);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public MatchDrawer() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("entry_name", 1, c260390A2g, null), new C21247917yk("entry_icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2596)), new C21247917yk("drawer_background", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2595)), new C21247917yk("return_btn_text", 5, c260390A2g, null), new C21247917yk("drawer_title", 3, c260390A2g, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchDrawer.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchDrawer");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            g = new C21247717yi(MatchDrawer.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class MatchUserInfo implements InterfaceC2508409lX {
        public static final C21247717yi f;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("user_team_info")
        public TeamInfo b;

        @SerializedName("user_quiz_info")
        public Map<Long, Long> c;

        @SerializedName("is_activity_account")
        public boolean d;

        @SerializedName("need_retry")
        public boolean e;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MatchUserInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, f);
            if (this.c == null) {
                this.c = new LinkedHashMap();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public MatchUserInfo() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("user_team_info", 1, new C21247617yh("webcast.data.TeamInfo"), AFLambdaS301S0000000_5.get$arr$(2597));
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("user_quiz_info", 2, new C1607300ror(c0a2z, c0a2z), null);
            C260360A2d c260360A2d = C260360A2d.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("is_activity_account", 3, c260360A2d, null), c21247917yk2, c21247917yk, new C21247917yk("need_retry", 4, c260360A2d, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchUserInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchUserInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            f = new C21247717yi(MatchUserInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class TeamInfo implements InterfaceC2508409lX {
        public static final C21247717yi k;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("team_id")
        public long b;

        @SerializedName("team_id_str")
        public String c;

        @SerializedName("team_name")
        public String d;

        @SerializedName("schema_url")
        public String e;

        @SerializedName("system_msg")
        public String f;

        @SerializedName("team_icon")
        public IImageModel g;

        @SerializedName("team_badge")
        public IImageModel h;

        @SerializedName("team_background")
        public IImageModel i;

        @SerializedName("team_avatar_box")
        public IImageModel j;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TeamInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, k);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public TeamInfo() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("team_id", 1, C0A2Z.LIZJ, null);
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("team_id_str", 8, c260390A2g, null);
            C21247917yk c21247917yk3 = new C21247917yk("team_name", 2, c260390A2g, null);
            C21247917yk c21247917yk4 = new C21247917yk("schema_url", 3, c260390A2g, null);
            C21247917yk c21247917yk5 = new C21247917yk("system_msg", 7, c260390A2g, null);
            C21247917yk c21247917yk6 = new C21247917yk("team_icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2601));
            C21247917yk c21247917yk7 = new C21247917yk("team_badge", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2600));
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("team_avatar_box", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2598)), c21247917yk5, c21247917yk4, c21247917yk6, c21247917yk, c21247917yk2, new C21247917yk("team_background", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2599)), c21247917yk3, c21247917yk7};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TeamInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 9);
            k = new C21247717yi(TeamInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public MatchRoomData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0AAX] */
    static {
        C21247917yk c21247917yk = new C21247917yk("drawer", 1, new C21247617yh("webcast.data.MatchDrawer"), AFLambdaS301S0000000_5.get$arr$(2587));
        meta_drawer = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("match", 2, new C21247617yh("webcast.data.ToutiaoMatchData"), AFLambdaS301S0000000_5.get$arr$(2590));
        meta_match = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("drawer_label", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2588));
        meta_drawer_label = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("pcu_str", 4, C260390A2g.LIZJ, null);
        meta_pcu_str = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("drawer_official_label", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2589));
        meta_drawer_official_label = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("match_background", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2591));
        meta_match_background = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("match_user_info", 7, new C21247617yh("webcast.data.MatchUserInfo"), AFLambdaS301S0000000_5.get$arr$(2592));
        meta_match_user_info = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk2, c21247917yk, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchRoomData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchRoomData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(MatchRoomData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
