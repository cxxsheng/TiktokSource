package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C262540AAn;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class SeasonBriefInfo implements InterfaceC2508409lX {
    public static final C262540AAn Companion = new C262540AAn();
    public static final InterfaceC21248117ym<SeasonBriefInfo> META;
    public static final InterfaceC21252217zR meta_actors;
    public static final InterfaceC21252217zR meta_background;
    public static final InterfaceC21252217zR meta_directors;
    public static final InterfaceC21252217zR meta_episode_actors;
    public static final InterfaceC21252217zR meta_episode_count;
    public static final InterfaceC21252217zR meta_introduce;
    public static final InterfaceC21252217zR meta_multi_season_order;
    public static final InterfaceC21252217zR meta_multi_season_tag;
    public static final InterfaceC21252217zR meta_previewT_text;
    public static final InterfaceC21252217zR meta_release_time;
    public static final InterfaceC21252217zR meta_running_time;
    public static final InterfaceC21252217zR meta_season_type;
    public static final InterfaceC21252217zR meta_updating_status;
    public static final InterfaceC21252217zR meta_users;

    @SerializedName("actors")
    public String _actors;

    @SerializedName("background")
    public IImageModel _background;

    @SerializedName("directors")
    public String _directors;

    @SerializedName("episode_actors")
    public List<EpisodeActors> _episodeActors;

    @SerializedName("episode_count")
    public int _episodeCount;

    @SerializedName("introduce")
    public String _introduce;

    @SerializedName("multi_season_order")
    public int _multiSeasonOrder;

    @SerializedName("multi_season_tag")
    public String _multiSeasonTag;

    @SerializedName("previewT_text")
    public String _previewText;

    @SerializedName("release_time")
    public String _releaseTime;

    @SerializedName("running_time")
    public String _runningTime;

    @SerializedName("season_type")
    public int _seasonType;

    @SerializedName("updating_status")
    public int _updatingStatus;

    @SerializedName("users")
    public List<? extends IBaseUser> _users;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeasonBriefInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._users == null) {
            this._users = new ArrayList();
        }
        if (this._episodeActors == null) {
            this._episodeActors = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public static /* synthetic */ void getSeasonType$annotations() {
    }

    public static /* synthetic */ void getUpdatingStatus$annotations() {
    }

    public final String getActors() {
        return this._actors;
    }

    public final IImageModel getBackground() {
        return this._background;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getDirectors() {
        return this._directors;
    }

    public final List<EpisodeActors> getEpisodeActors() {
        return this._episodeActors;
    }

    public final int getEpisodeCount() {
        return this._episodeCount;
    }

    public final String getIntroduce() {
        return this._introduce;
    }

    public final int getMultiSeasonOrder() {
        return this._multiSeasonOrder;
    }

    public final String getMultiSeasonTag() {
        return this._multiSeasonTag;
    }

    public final String getPreviewText() {
        return this._previewText;
    }

    public final String getReleaseTime() {
        return this._releaseTime;
    }

    public final String getRunningTime() {
        return this._runningTime;
    }

    public final int getSeasonType() {
        return this._seasonType;
    }

    public final int getUpdatingStatus() {
        return this._updatingStatus;
    }

    public final List<IBaseUser> getUsers() {
        return this._users;
    }

    public final String get_actors() {
        return this._actors;
    }

    public final IImageModel get_background() {
        return this._background;
    }

    public final String get_directors() {
        return this._directors;
    }

    public final List<EpisodeActors> get_episodeActors() {
        return this._episodeActors;
    }

    public final int get_episodeCount() {
        return this._episodeCount;
    }

    public final String get_introduce() {
        return this._introduce;
    }

    public final int get_multiSeasonOrder() {
        return this._multiSeasonOrder;
    }

    public final String get_multiSeasonTag() {
        return this._multiSeasonTag;
    }

    public final String get_previewText() {
        return this._previewText;
    }

    public final String get_releaseTime() {
        return this._releaseTime;
    }

    public final String get_runningTime() {
        return this._runningTime;
    }

    public final int get_seasonType() {
        return this._seasonType;
    }

    public final int get_updatingStatus() {
        return this._updatingStatus;
    }

    public final List<IBaseUser> get_users() {
        return this._users;
    }

    public final void setBackground(IImageModel iImageModel) {
        this._background = iImageModel;
    }

    public final void setEpisodeActors(List<EpisodeActors> list) {
        this._episodeActors = list;
    }

    public final void setPreviewText(String str) {
        this._previewText = str;
    }

    public final void setUsers(List<? extends IBaseUser> list) {
        this._users = list;
    }

    public final void set_actors(String str) {
        this._actors = str;
    }

    public final void set_background(IImageModel iImageModel) {
        this._background = iImageModel;
    }

    public final void set_directors(String str) {
        this._directors = str;
    }

    public final void set_episodeActors(List<EpisodeActors> list) {
        this._episodeActors = list;
    }

    public final void set_episodeCount(int i) {
        this._episodeCount = i;
    }

    public final void set_introduce(String str) {
        this._introduce = str;
    }

    public final void set_multiSeasonOrder(int i) {
        this._multiSeasonOrder = i;
    }

    public final void set_multiSeasonTag(String str) {
        this._multiSeasonTag = str;
    }

    public final void set_previewText(String str) {
        this._previewText = str;
    }

    public final void set_releaseTime(String str) {
        this._releaseTime = str;
    }

    public final void set_runningTime(String str) {
        this._runningTime = str;
    }

    public final void set_seasonType(int i) {
        this._seasonType = i;
    }

    public final void set_updatingStatus(int i) {
        this._updatingStatus = i;
    }

    public final void set_users(List<? extends IBaseUser> list) {
        this._users = list;
    }

    public SeasonBriefInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("season_type", 1, c260330A2a, null);
        meta_season_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("updating_status", 2, c260330A2a, null);
        meta_updating_status = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("episode_count", 3, c0a2z, null);
        meta_episode_count = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("release_time", 4, c260390A2g, null);
        meta_release_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("running_time", 5, c260390A2g, null);
        meta_running_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("directors", 6, c260390A2g, null);
        meta_directors = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("actors", 7, c260390A2g, null);
        meta_actors = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("previewT_text", 8, c260390A2g, null);
        meta_previewT_text = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("background", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2958));
        meta_background = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("users", 10, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(2960));
        meta_users = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("episode_actors", 11, new C1607280rop(new C21247617yh("webcast.data.EpisodeActors")), AFLambdaS301S0000000_5.get$arr$(2959));
        meta_episode_actors = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("introduce", 12, c260390A2g, null);
        meta_introduce = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("multi_season_order", 13, c0a2z, null);
        meta_multi_season_order = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("multi_season_tag", 14, c260390A2g, null);
        meta_multi_season_tag = c21247917yk14;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk12, c21247917yk2, c21247917yk6, c21247917yk14, c21247917yk10, c21247917yk7, c21247917yk, c21247917yk11, c21247917yk9, c21247917yk5, c21247917yk8, c21247917yk13, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SeasonBriefInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SeasonBriefInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        META = new C21247717yi(SeasonBriefInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
