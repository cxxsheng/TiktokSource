package com.bytedance.android.livesdkapi.depend.model.live.matchroom;

import X.C07WH;
import X.C0A88;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.MatchData;
import com.bytedance.android.livesdkapi.depend.model.live.MatchShareBackground;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MatchRoomInfo extends FlexModelBase<IMatchRoomInfo> implements IMatchRoomInfo, InterfaceC2508409lX, C07WH {
    public static final C0A88 Companion = new C0A88();
    public static final InterfaceC21248117ym<MatchRoomInfo> META;
    public static final InterfaceC21252217zR meta_background_image_url_list;
    public static final InterfaceC21252217zR meta_im_info;
    public static final InterfaceC21252217zR meta_match_data;
    public static final InterfaceC21252217zR meta_match_hash_tag;
    public static final InterfaceC21252217zR meta_match_share_background;
    public static final InterfaceC21252217zR meta_match_tab_frame;
    public static final InterfaceC21252217zR meta_match_title;
    public static final InterfaceC21252217zR meta_share_icon;
    public static final InterfaceC21252217zR meta_theme_id;

    @SerializedName("background_image_url_list")
    public List<? extends IImageModel> backgroundImageUrlList;

    @SerializedName("im_info")
    public MatchRoomImInfo imInfo;
    public NullableCachedModelProperty<MatchRoomImInfo> imInfoDelegate;

    @SerializedName("match_data")
    public MatchData matchData;
    public NullableCachedModelProperty<MatchData> matchDataDelegate;

    @SerializedName("match_hash_tag")
    public String matchHashTag;

    @SerializedName("match_share_background")
    public MatchShareBackground matchShareBackground;
    public NullableCachedModelProperty<MatchShareBackground> matchShareBackgroundDelegate;

    @SerializedName("match_tab_frame")
    public MatchTabFrame matchTabFrame;
    public NullableCachedModelProperty<MatchTabFrame> matchTabFrameDelegate;

    @SerializedName("match_title")
    public MatchTitle matchTitle;
    public NullableCachedModelProperty<MatchTitle> matchTitleDelegate;

    @SerializedName("share_icon")
    public IImageModel shareIcon;
    public NullableCachedModelProperty<IImageModel> shareIconDelegate;

    @SerializedName("theme_id")
    public String themeId;

    public final List<IImageModel> getBackgroundImageUrlList() {
        return (List) getDataNode().get(meta_background_image_url_list, new ArrayList());
    }

    public final MatchRoomImInfo getImInfo() {
        return this.imInfoDelegate.getValue();
    }

    public final MatchData getMatchData() {
        return this.matchDataDelegate.getValue();
    }

    public final String getMatchHashTag() {
        return (String) getDataNode().get(meta_match_hash_tag, "");
    }

    public final MatchShareBackground getMatchShareBackground() {
        return this.matchShareBackgroundDelegate.getValue();
    }

    public final MatchTabFrame getMatchTabFrame() {
        return this.matchTabFrameDelegate.getValue();
    }

    public final MatchTitle getMatchTitle() {
        return this.matchTitleDelegate.getValue();
    }

    public final IImageModel getShareIcon() {
        return this.shareIconDelegate.getValue();
    }

    public final String getThemeId() {
        return (String) getDataNode().get(meta_theme_id, "");
    }

    public final void setBackgroundImageUrlList(List<? extends IImageModel> list) {
        getDataNode().set(meta_background_image_url_list, list);
    }

    public final void setImInfo(MatchRoomImInfo matchRoomImInfo) {
        this.imInfoDelegate.setValue(matchRoomImInfo);
    }

    public final void setMatchData(MatchData matchData) {
        this.matchDataDelegate.setValue(matchData);
    }

    public final void setMatchHashTag(String str) {
        getDataNode().set(meta_match_hash_tag, str);
    }

    public final void setMatchShareBackground(MatchShareBackground matchShareBackground) {
        this.matchShareBackgroundDelegate.setValue(matchShareBackground);
    }

    public final void setMatchTabFrame(MatchTabFrame matchTabFrame) {
        this.matchTabFrameDelegate.setValue(matchTabFrame);
    }

    public final void setMatchTitle(MatchTitle matchTitle) {
        this.matchTitleDelegate.setValue(matchTitle);
    }

    public final void setShareIcon(IImageModel iImageModel) {
        this.shareIconDelegate.setValue(iImageModel);
    }

    public final void setThemeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_theme_id, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchRoomInfo
    public List<IImageModel> backgroundImageUrlList() {
        return getBackgroundImageUrlList();
    }

    public MatchRoomInfo() {
        super(IMatchRoomInfo.class);
        this.matchTabFrameDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_tab_frame, null);
        this.matchTitleDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_title, null);
        this.matchDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_data, null);
        this.imInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_im_info, null);
        this.shareIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_share_icon, null);
        this.matchShareBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_share_background, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("match_tab_frame", 1, new C21247617yh("webcast.data.MatchTabFrame"), AFLambdaS301S0000000_5.get$arr$(3086));
        meta_match_tab_frame = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("match_title", 2, new C21247617yh("webcast.data.MatchTitle"), AFLambdaS301S0000000_5.get$arr$(3087));
        meta_match_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("match_data", 3, new C21247617yh("webcast.data.ToutiaoMatchData"), AFLambdaS301S0000000_5.get$arr$(3084));
        meta_match_data = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("theme_id", 10, c260390A2g, null);
        meta_theme_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("match_hash_tag", 5, c260390A2g, null);
        meta_match_hash_tag = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("im_info", 8, new C21247617yh("webcast.data.MatchRoomImInfo"), AFLambdaS301S0000000_5.get$arr$(3083));
        meta_im_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("share_icon", 7, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3088));
        meta_share_icon = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("background_image_url_list", 6, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(3082));
        meta_background_image_url_list = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("match_share_background", 9, new C21247617yh("webcast.data.MatchShareBackground"), AFLambdaS301S0000000_5.get$arr$(3085));
        meta_match_share_background = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk3, c21247917yk8, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk9, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchRoomInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchRoomInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(MatchRoomInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchRoomInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.matchTabFrameDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_tab_frame, null);
        this.matchTitleDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_title, null);
        this.matchDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_data, null);
        this.imInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_im_info, null);
        this.shareIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_share_icon, null);
        this.matchShareBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_match_share_background, null);
        getDataNode().initWith(reader, META);
    }
}
