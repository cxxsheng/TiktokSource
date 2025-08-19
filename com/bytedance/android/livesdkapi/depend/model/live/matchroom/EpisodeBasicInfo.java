package com.bytedance.android.livesdkapi.depend.model.live.matchroom;

import X.C07WH;
import X.C0A2Z;
import X.C0A8A;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IShareResource;
import com.bytedance.android.livesdkapi.depend.model.live.MatchData;
import com.bytedance.android.livesdkapi.depend.model.live.MatchShareBackground;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSTitleIcon;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class EpisodeBasicInfo extends FlexModelBase<IEpisodeBasicInfo> implements IEpisodeBasicInfo, InterfaceC2508409lX, C07WH {
    public static final C0A8A Companion = new C0A8A();
    public static final InterfaceC21248117ym<EpisodeBasicInfo> META;
    public static final InterfaceC21252217zR meta_background_color;
    public static final InterfaceC21252217zR meta_content_id;
    public static final InterfaceC21252217zR meta_enter_room;
    public static final InterfaceC21252217zR meta_group_id;
    public static final InterfaceC21252217zR meta_main_replay_id;
    public static final InterfaceC21252217zR meta_match_data;
    public static final InterfaceC21252217zR meta_match_share_background;
    public static final InterfaceC21252217zR meta_match_title;
    public static final InterfaceC21252217zR meta_multi_tab;
    public static final InterfaceC21252217zR meta_origin_episode_id;
    public static final InterfaceC21252217zR meta_origin_episode_id_str;
    public static final InterfaceC21252217zR meta_replay_background;
    public static final InterfaceC21252217zR meta_replay_background_pad;
    public static final InterfaceC21252217zR meta_replay_camera_id;
    public static final InterfaceC21252217zR meta_replay_theme_id;
    public static final InterfaceC21252217zR meta_replay_type;
    public static final InterfaceC21252217zR meta_share_icon;
    public static final InterfaceC21252217zR meta_share_poster_info;
    public static final InterfaceC21252217zR meta_share_resource;
    public static final InterfaceC21252217zR meta_tab_color;
    public static final InterfaceC21252217zR meta_title_icon;

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("tab_color")
    public String color;

    @SerializedName("content_id")
    public long contentId;

    @SerializedName("group_id")
    public long groupId;

    @SerializedName("main_replay_id")
    public long mainReplayId;

    @SerializedName("match_data")
    public MatchData matchData;
    public NullableCachedModelProperty<MatchData> matchDataDelegate;

    @SerializedName("match_share_background")
    public MatchShareBackground matchShareBackground;
    public NullableCachedModelProperty<MatchShareBackground> matchShareBackgroundDelegate;

    @SerializedName("match_title")
    public MatchTitle matchTitle;
    public NullableCachedModelProperty<MatchTitle> matchTitleDelegate;

    @SerializedName("enter_room")
    public boolean openNewRoom;

    @SerializedName("origin_episode_id")
    public long originEpisodeId;

    @SerializedName("origin_episode_id_str")
    public String originEpisodeIdStr;

    @SerializedName("replay_background_pad")
    public IImageModel padReplayBackground;
    public NullableCachedModelProperty<IImageModel> padReplayBackgroundDelegate;

    @SerializedName("replay_background")
    public IImageModel replayBackground;
    public NullableCachedModelProperty<IImageModel> replayBackgroundDelegate;

    @SerializedName("replay_camera_id")
    public long replayCameraId;

    @SerializedName("replay_theme_id")
    public String replayThemeId;

    @SerializedName("replay_type")
    public int replayType;

    @SerializedName("multi_tab")
    public MultiTab replaysTabs;
    public NullableCachedModelProperty<MultiTab> replaysTabsDelegate;

    @SerializedName("share_icon")
    public IImageModel shareIcon;
    public NullableCachedModelProperty<IImageModel> shareIconDelegate;

    @SerializedName("share_poster_info")
    public SharePosterInfo sharePostInfo;
    public NullableCachedModelProperty<SharePosterInfo> sharePostInfoDelegate;

    @SerializedName("share_resource")
    public IShareResource shareResource;
    public NullableCachedModelProperty<IShareResource> shareResourceDelegate;

    @SerializedName("title_icon")
    public VSTitleIcon titleIcon;
    public NullableCachedModelProperty<VSTitleIcon> titleIconDelegate;

    public final String getBackgroundColor() {
        return (String) getDataNode().get(meta_background_color, null);
    }

    public final String getColor() {
        return (String) getDataNode().get(meta_tab_color, null);
    }

    public final long getContentId() {
        return ((Long) getDataNode().get(meta_content_id, 0L)).longValue();
    }

    public final long getGroupId() {
        return ((Long) getDataNode().get(meta_group_id, 0L)).longValue();
    }

    public final long getMainReplayId() {
        return ((Long) getDataNode().get(meta_main_replay_id, 0L)).longValue();
    }

    public final MatchData getMatchData() {
        return this.matchDataDelegate.getValue();
    }

    public final MatchShareBackground getMatchShareBackground() {
        return this.matchShareBackgroundDelegate.getValue();
    }

    public final MatchTitle getMatchTitle() {
        return this.matchTitleDelegate.getValue();
    }

    public final boolean getOpenNewRoom() {
        return ((Boolean) getDataNode().get(meta_enter_room, Boolean.FALSE)).booleanValue();
    }

    public final long getOriginEpisodeId() {
        return ((Long) getDataNode().get(meta_origin_episode_id, 0L)).longValue();
    }

    public final String getOriginEpisodeIdStr() {
        return (String) getDataNode().get(meta_origin_episode_id_str, "");
    }

    public final IImageModel getPadReplayBackground() {
        return this.padReplayBackgroundDelegate.getValue();
    }

    public final IImageModel getReplayBackground() {
        return this.replayBackgroundDelegate.getValue();
    }

    public final long getReplayCameraId() {
        return ((Long) getDataNode().get(meta_replay_camera_id, 0L)).longValue();
    }

    public final String getReplayThemeId() {
        return (String) getDataNode().get(meta_replay_theme_id, null);
    }

    public final int getReplayType() {
        return ((Integer) getDataNode().get(meta_replay_type, 0)).intValue();
    }

    public final MultiTab getReplaysTabs() {
        return this.replaysTabsDelegate.getValue();
    }

    public final IImageModel getShareIcon() {
        return this.shareIconDelegate.getValue();
    }

    public final SharePosterInfo getSharePostInfo() {
        return this.sharePostInfoDelegate.getValue();
    }

    public final IShareResource getShareResource() {
        return this.shareResourceDelegate.getValue();
    }

    public final VSTitleIcon getTitleIcon() {
        return this.titleIconDelegate.getValue();
    }

    public final void setBackgroundColor(String str) {
        getDataNode().set(meta_background_color, str);
    }

    public final void setColor(String str) {
        getDataNode().set(meta_tab_color, str);
    }

    public final void setContentId(long j) {
        getDataNode().set(meta_content_id, Long.valueOf(j));
    }

    public final void setGroupId(long j) {
        getDataNode().set(meta_group_id, Long.valueOf(j));
    }

    public final void setMainReplayId(long j) {
        getDataNode().set(meta_main_replay_id, Long.valueOf(j));
    }

    public final void setMatchData(MatchData matchData) {
        this.matchDataDelegate.setValue(matchData);
    }

    public final void setMatchShareBackground(MatchShareBackground matchShareBackground) {
        this.matchShareBackgroundDelegate.setValue(matchShareBackground);
    }

    public final void setMatchTitle(MatchTitle matchTitle) {
        this.matchTitleDelegate.setValue(matchTitle);
    }

    public final void setOpenNewRoom(boolean z) {
        getDataNode().set(meta_enter_room, Boolean.valueOf(z));
    }

    public final void setOriginEpisodeId(long j) {
        getDataNode().set(meta_origin_episode_id, Long.valueOf(j));
    }

    public final void setOriginEpisodeIdStr(String str) {
        getDataNode().set(meta_origin_episode_id_str, str);
    }

    public final void setPadReplayBackground(IImageModel iImageModel) {
        this.padReplayBackgroundDelegate.setValue(iImageModel);
    }

    public final void setReplayBackground(IImageModel iImageModel) {
        this.replayBackgroundDelegate.setValue(iImageModel);
    }

    public final void setReplayCameraId(long j) {
        getDataNode().set(meta_replay_camera_id, Long.valueOf(j));
    }

    public final void setReplayThemeId(String str) {
        getDataNode().set(meta_replay_theme_id, str);
    }

    public final void setReplayType(int i) {
        getDataNode().set(meta_replay_type, Integer.valueOf(i));
    }

    public final void setReplaysTabs(MultiTab multiTab) {
        this.replaysTabsDelegate.setValue(multiTab);
    }

    public final void setShareIcon(IImageModel iImageModel) {
        this.shareIconDelegate.setValue(iImageModel);
    }

    public final void setSharePostInfo(SharePosterInfo sharePosterInfo) {
        this.sharePostInfoDelegate.setValue(sharePosterInfo);
    }

    public final void setShareResource(IShareResource iShareResource) {
        this.shareResourceDelegate.setValue(iShareResource);
    }

    public final void setTitleIcon(VSTitleIcon vSTitleIcon) {
        this.titleIconDelegate.setValue(vSTitleIcon);
    }

    public final boolean isReplayCamera() {
        if (getReplayCameraId() != getOriginEpisodeId()) {
            return true;
        }
        return false;
    }

    public EpisodeBasicInfo() {
        super(IEpisodeBasicInfo.class);
        this.matchTitleDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_title, null);
        this.matchDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_data, null);
        this.replaysTabsDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_multi_tab, null);
        this.matchShareBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_share_background, null);
        this.sharePostInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_share_poster_info, null);
        this.shareResourceDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_share_resource, null);
        this.shareIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_share_icon, null);
        this.replayBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_replay_background, null);
        this.padReplayBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_replay_background_pad, null);
        this.titleIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_title_icon, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("tab_color", 7, c260390A2g, null);
        meta_tab_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("match_title", 3, new C21247617yh("webcast.data.MatchTitle"), AFLambdaS301S0000000_5.get$arr$(3073));
        meta_match_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("match_data", 4, new C21247617yh("webcast.data.ToutiaoMatchData"), AFLambdaS301S0000000_5.get$arr$(3071));
        meta_match_data = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("multi_tab", 26, new C21247617yh("webcast.data.MultiTab"), AFLambdaS301S0000000_5.get$arr$(3074));
        meta_multi_tab = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("replay_camera_id", 10, c0a2z, null);
        meta_replay_camera_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("main_replay_id", 9, c0a2z, null);
        meta_main_replay_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("replay_type", 11, C260330A2a.LIZJ, null);
        meta_replay_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("match_share_background", 15, new C21247617yh("webcast.data.MatchShareBackground"), AFLambdaS301S0000000_5.get$arr$(3072));
        meta_match_share_background = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("share_poster_info", 14, new C21247617yh("webcast.data.SharePosterInfo"), AFLambdaS301S0000000_5.get$arr$(3078));
        meta_share_poster_info = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("share_resource", 16, new C21247617yh("webcast.data.ShareResource"), AFLambdaS301S0000000_5.get$arr$(3079));
        meta_share_resource = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("share_icon", 17, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3077));
        meta_share_icon = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("background_color", 18, c260390A2g, null);
        meta_background_color = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("replay_background", 21, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3075));
        meta_replay_background = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("replay_theme_id", 22, c260390A2g, null);
        meta_replay_theme_id = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("replay_background_pad", 23, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3076));
        meta_replay_background_pad = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("origin_episode_id", 19, c0a2z, null);
        meta_origin_episode_id = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("origin_episode_id_str", 20, c260390A2g, null);
        meta_origin_episode_id_str = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("title_icon", 27, new C21247617yh("webcast.data.TitleIcon"), AFLambdaS301S0000000_5.get$arr$(3080));
        meta_title_icon = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("enter_room", 30, C260360A2d.LIZJ, null);
        meta_enter_room = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("content_id", 28, c0a2z, null);
        meta_content_id = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("group_id", 29, c0a2z, null);
        meta_group_id = c21247917yk21;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk3, c21247917yk, c21247917yk20, c21247917yk5, c21247917yk18, c21247917yk8, c21247917yk9, c21247917yk16, c21247917yk11, c21247917yk13, c21247917yk12, c21247917yk17, c21247917yk19, c21247917yk21, c21247917yk6, c21247917yk15, c21247917yk7, c21247917yk4, c21247917yk2, c21247917yk14};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EpisodeBasicInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EpisodeBasicInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 21);
        META = new C21247817yj(EpisodeBasicInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EpisodeBasicInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.matchTitleDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_title, null);
        this.matchDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_data, null);
        this.replaysTabsDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_multi_tab, null);
        this.matchShareBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_share_background, null);
        this.sharePostInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_share_poster_info, null);
        this.shareResourceDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_share_resource, null);
        this.shareIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_share_icon, null);
        this.replayBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_replay_background, null);
        this.padReplayBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_replay_background_pad, null);
        this.titleIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_title_icon, null);
        getDataNode().initWith(reader, META);
    }
}
