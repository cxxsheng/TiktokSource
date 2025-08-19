package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AFO;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomAvator")
/* loaded from: classes51.dex */
public final class RoomAvator implements InterfaceC2508409lX {
    public static final C0AFO Companion = new C0AFO();
    public static final InterfaceC21248117ym<RoomAvator> META;
    public static final InterfaceC21252217zR meta_animation_type;
    public static final InterfaceC21252217zR meta_authentication_info;
    public static final InterfaceC21252217zR meta_avatar;
    public static final InterfaceC21252217zR meta_fan_ticket;
    public static final InterfaceC21252217zR meta_fans_club_type;
    public static final InterfaceC21252217zR meta_first_label;
    public static final InterfaceC21252217zR meta_first_tab_label;
    public static final InterfaceC21252217zR meta_follow_report_scene;
    public static final InterfaceC21252217zR meta_follow_status;
    public static final InterfaceC21252217zR meta_has_fans_club;
    public static final InterfaceC21252217zR meta_invalid_follow_status;
    public static final InterfaceC21252217zR meta_like_count;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_profile_view_data;
    public static final InterfaceC21252217zR meta_sec_uid;
    public static final InterfaceC21252217zR meta_second_label;
    public static final InterfaceC21252217zR meta_second_tab_label;
    public static final InterfaceC21252217zR meta_total_user_str;
    public static final InterfaceC21252217zR meta_uid;

    @SerializedName("open_id")
    public String __openId;

    @SerializedName("uid")
    public long __uid;

    @SerializedName("animation_type")
    public long _animationType;

    @SerializedName("authentication_info")
    public IImageModel _authenticationInfo;

    @SerializedName("avatar")
    public IImageModel _avatar;

    @SerializedName("fan_ticket")
    public long _fanTicket;

    @SerializedName("fans_club_type")
    public int _fansClubType;

    @SerializedName("first_label")
    public List<Long> _firstLabel;

    @SerializedName("first_tab_label")
    public AnchorTabLabel _firstTabLabel;

    @SerializedName("follow_report_scene")
    public long _followReportScene;

    @SerializedName("follow_status")
    public long _followStatus;

    @SerializedName("has_fans_club")
    public boolean _hasFansClub;

    @SerializedName("invalid_follow_status")
    public boolean _invalidFollowStatus;

    @SerializedName("like_count")
    public long _likeCount;

    @SerializedName("nick_name")
    public String _nickName;

    @SerializedName("profile_view_data")
    public List<ProfileViewData> _profileViewData;

    @SerializedName("sec_uid")
    public String _secUid;

    @SerializedName("second_label")
    public List<Long> _secondLabel;

    @SerializedName("second_tab_label")
    public AnchorTabLabel _secondTabLabel;

    @SerializedName("total_user_str")
    public String _totalUserStr;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public static final Type meta_authentication_info$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_avatar$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public final long getAnimationType() {
        return this._animationType;
    }

    public final IImageModel getAuthenticationInfo() {
        return this._authenticationInfo;
    }

    public final IImageModel getAvatar() {
        return this._avatar;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final long getFanTicket() {
        return this._fanTicket;
    }

    public final int getFansClubType() {
        return this._fansClubType;
    }

    public final List<Long> getFirstLabel() {
        return this._firstLabel;
    }

    public final AnchorTabLabel getFirstTabLabel() {
        return this._firstTabLabel;
    }

    public final long getFollowReportScene() {
        return this._followReportScene;
    }

    public final long getFollowStatus() {
        return this._followStatus;
    }

    public final boolean getHasFansClub() {
        return this._hasFansClub;
    }

    public final boolean getInvalidFollowStatus() {
        return this._invalidFollowStatus;
    }

    public final long getLikeCount() {
        return this._likeCount;
    }

    public final String getNickName() {
        return this._nickName;
    }

    public final List<ProfileViewData> getProfileViewData() {
        return this._profileViewData;
    }

    public final String getSecUid() {
        return this._secUid;
    }

    public final List<Long> getSecondLabel() {
        return this._secondLabel;
    }

    public final AnchorTabLabel getSecondTabLabel() {
        return this._secondTabLabel;
    }

    public final String getTotalUserStr() {
        return this._totalUserStr;
    }

    public final String get__openId() {
        return this.__openId;
    }

    public final long get__uid() {
        return this.__uid;
    }

    public final long get_animationType() {
        return this._animationType;
    }

    public final IImageModel get_authenticationInfo() {
        return this._authenticationInfo;
    }

    public final IImageModel get_avatar() {
        return this._avatar;
    }

    public final long get_fanTicket() {
        return this._fanTicket;
    }

    public final int get_fansClubType() {
        return this._fansClubType;
    }

    public final List<Long> get_firstLabel() {
        return this._firstLabel;
    }

    public final AnchorTabLabel get_firstTabLabel() {
        return this._firstTabLabel;
    }

    public final long get_followReportScene() {
        return this._followReportScene;
    }

    public final long get_followStatus() {
        return this._followStatus;
    }

    public final boolean get_hasFansClub() {
        return this._hasFansClub;
    }

    public final boolean get_invalidFollowStatus() {
        return this._invalidFollowStatus;
    }

    public final long get_likeCount() {
        return this._likeCount;
    }

    public final String get_nickName() {
        return this._nickName;
    }

    public final String get_openId$live_model_api_release() {
        return this.__openId;
    }

    public final List<ProfileViewData> get_profileViewData() {
        return this._profileViewData;
    }

    public final String get_secUid() {
        return this._secUid;
    }

    public final List<Long> get_secondLabel() {
        return this._secondLabel;
    }

    public final AnchorTabLabel get_secondTabLabel() {
        return this._secondTabLabel;
    }

    public final String get_totalUserStr() {
        return this._totalUserStr;
    }

    public final long get_uid$live_model_api_release() {
        return this.__uid;
    }

    public final void setAnimationType(long j) {
        this._animationType = j;
    }

    public final void setAuthenticationInfo(IImageModel iImageModel) {
        this._authenticationInfo = iImageModel;
    }

    public final void setAvatar(IImageModel iImageModel) {
        this._avatar = iImageModel;
    }

    public final void setFanTicket(long j) {
        this._fanTicket = j;
    }

    public final void setFansClubType(int i) {
        this._fansClubType = i;
    }

    public final void setFirstLabel(List<Long> list) {
        this._firstLabel = list;
    }

    public final void setFirstTabLabel(AnchorTabLabel anchorTabLabel) {
        this._firstTabLabel = anchorTabLabel;
    }

    public final void setFollowReportScene(long j) {
        this._followReportScene = j;
    }

    public final void setFollowStatus(long j) {
        this._followStatus = j;
    }

    public final void setLikeCount(long j) {
        this._likeCount = j;
    }

    public final void setProfileViewData(List<ProfileViewData> list) {
        this._profileViewData = list;
    }

    public final void setSecUid(String str) {
        this._secUid = str;
    }

    public final void setSecondLabel(List<Long> list) {
        this._secondLabel = list;
    }

    public final void setSecondTabLabel(AnchorTabLabel anchorTabLabel) {
        this._secondTabLabel = anchorTabLabel;
    }

    public final void setTotalUserStr(String str) {
        this._totalUserStr = str;
    }

    public final void set__openId(String str) {
        this.__openId = str;
    }

    public final void set__uid(long j) {
        this.__uid = j;
    }

    public final void set_animationType(long j) {
        this._animationType = j;
    }

    public final void set_authenticationInfo(IImageModel iImageModel) {
        this._authenticationInfo = iImageModel;
    }

    public final void set_avatar(IImageModel iImageModel) {
        this._avatar = iImageModel;
    }

    public final void set_fanTicket(long j) {
        this._fanTicket = j;
    }

    public final void set_fansClubType(int i) {
        this._fansClubType = i;
    }

    public final void set_firstLabel(List<Long> list) {
        this._firstLabel = list;
    }

    public final void set_firstTabLabel(AnchorTabLabel anchorTabLabel) {
        this._firstTabLabel = anchorTabLabel;
    }

    public final void set_followReportScene(long j) {
        this._followReportScene = j;
    }

    public final void set_followStatus(long j) {
        this._followStatus = j;
    }

    public final void set_hasFansClub(boolean z) {
        this._hasFansClub = z;
    }

    public final void set_invalidFollowStatus(boolean z) {
        this._invalidFollowStatus = z;
    }

    public final void set_likeCount(long j) {
        this._likeCount = j;
    }

    public final void set_nickName(String str) {
        this._nickName = str;
    }

    public final void set_openId$live_model_api_release(String str) {
        this.__openId = str;
    }

    public final void set_profileViewData(List<ProfileViewData> list) {
        this._profileViewData = list;
    }

    public final void set_secUid(String str) {
        this._secUid = str;
    }

    public final void set_secondLabel(List<Long> list) {
        this._secondLabel = list;
    }

    public final void set_secondTabLabel(AnchorTabLabel anchorTabLabel) {
        this._secondTabLabel = anchorTabLabel;
    }

    public final void set_totalUserStr(String str) {
        this._totalUserStr = str;
    }

    public final void set_uid$live_model_api_release(long j) {
        this.__uid = j;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes34.dex */
    public static final class FollowReportScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FollowReportScene[] $VALUES;
        public static final FollowReportScene FollowReportSceneDefault;
        public static final FollowReportScene FollowReportSceneMedia;
        public static final FollowReportScene FollowReportSceneVS;
        public final long scene;

        public static EnumEntries<FollowReportScene> getEntries() {
            return $ENTRIES;
        }

        public final long getScene() {
            return this.scene;
        }

        public static FollowReportScene[] values() {
            return (FollowReportScene[]) $VALUES.clone();
        }

        static {
            FollowReportScene followReportScene = new FollowReportScene("FollowReportSceneDefault", 0, 0L);
            FollowReportSceneDefault = followReportScene;
            FollowReportScene followReportScene2 = new FollowReportScene("FollowReportSceneVS", 1, 1L);
            FollowReportSceneVS = followReportScene2;
            FollowReportScene followReportScene3 = new FollowReportScene("FollowReportSceneMedia", 2, 2L);
            FollowReportSceneMedia = followReportScene3;
            FollowReportScene[] followReportSceneArr = {followReportScene, followReportScene2, followReportScene3};
            $VALUES = followReportSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(followReportSceneArr);
        }

        public static FollowReportScene valueOf(String str) {
            return (FollowReportScene) Enum.valueOf(FollowReportScene.class, str);
        }

        public FollowReportScene(String str, int i, long j) {
            this.scene = j;
        }
    }

    public static final Type meta_first_tab_label$_anonymous_$1() {
        AnchorTabLabel__ProtoDecoder.Companion.getClass();
        return AnchorTabLabel__ProtoDecoder.META;
    }

    public static final Type meta_profile_view_data$_anonymous_$3() {
        ProfileViewData.Companion.getClass();
        return ProfileViewData.META;
    }

    public static final Type meta_second_tab_label$_anonymous_$2() {
        AnchorTabLabel__ProtoDecoder.Companion.getClass();
        return AnchorTabLabel__ProtoDecoder.META;
    }

    public RoomAvator() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this.__openId = "";
    }

    public final String getUserId() {
        return UserIdCompat.Companion.userId(Long.valueOf(get_uid$live_model_api_release()), get_openId$live_model_api_release());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("avatar", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(426));
        meta_avatar = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("authentication_info", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(428));
        meta_authentication_info = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("nick_name", 3, c260390A2g, null);
        meta_nick_name = c21247917yk3;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("has_fans_club", 4, c260360A2d, null);
        meta_has_fans_club = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("invalid_follow_status", 6, c260360A2d, null);
        meta_invalid_follow_status = c21247917yk5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("follow_status", 5, c0a2z, null);
        meta_follow_status = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("follow_report_scene", 7, c0a2z, null);
        meta_follow_report_scene = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("first_label", 9, new C1607280rop(c0a2z), null);
        meta_first_label = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("second_label", 10, new C1607280rop(c0a2z), null);
        meta_second_label = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("fans_club_type", 11, c0a2z, null);
        meta_fans_club_type = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("animation_type", 12, c0a2z, null);
        meta_animation_type = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("uid", 13, c0a2z, null);
        meta_uid = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("sec_uid", 14, c260390A2g, null);
        meta_sec_uid = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("fan_ticket", 15, c0a2z, null);
        meta_fan_ticket = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("like_count", 16, c0a2z, null);
        meta_like_count = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("total_user_str", 17, c260390A2g, null);
        meta_total_user_str = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("first_tab_label", 19, new C21247617yh("webcast.data.AnchorTabLabel"), new AObjectS15S0000000_5(353));
        meta_first_tab_label = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("second_tab_label", 20, new C21247617yh("webcast.data.AnchorTabLabel"), new AObjectS15S0000000_5(355));
        meta_second_tab_label = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("profile_view_data", 21, new C1607280rop(new C21247617yh("webcast.data.ProfileViewData")), new AObjectS15S0000000_5(358));
        meta_profile_view_data = c21247917yk20;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk17, c21247917yk16, c21247917yk14, c21247917yk18, c21247917yk13, c21247917yk20, c21247917yk5, c21247917yk6, c21247917yk8, c21247917yk, c21247917yk11, c21247917yk9, c21247917yk12, c21247917yk2, c21247917yk15, c21247917yk19, c21247917yk10, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomAvator.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomAvator");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 20);
        META = new C21247717yi(RoomAvator.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomAvator(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this.__openId = "";
        getDataNode().initWith(reader, META);
        if (this._firstLabel == null) {
            this._firstLabel = new ArrayList();
        }
        if (this._secondLabel == null) {
            this._secondLabel = new ArrayList();
        }
        if (this._profileViewData == null) {
            this._profileViewData = new ArrayList();
        }
    }
}
