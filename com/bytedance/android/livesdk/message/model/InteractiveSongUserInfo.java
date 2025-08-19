package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C0A2Z;
import X.C0AIT;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2578009wl;
import X.C260330A2a;
import X.C260360A2d;
import X.C260370A2e;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class InteractiveSongUserInfo extends FlexModelBase<IInteractiveSongUserInfo> implements IInteractiveSongUserInfo, InterfaceC2508409lX, C07WH {
    public static final C0AIT Companion = new C0AIT();
    public static final InterfaceC21248117ym<InteractiveSongUserInfo> META;
    public static final InterfaceC21252217zR meta_avatar;
    public static final InterfaceC21252217zR meta_high_score_song_count;
    public static final InterfaceC21252217zR meta_high_score_song_tag;
    public static final InterfaceC21252217zR meta_hit_midi_record_ab;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_id_str;
    public static final InterfaceC21252217zR meta_is_high_score_song;
    public static final InterfaceC21252217zR meta_is_support_high_risk_handle_version;
    public static final InterfaceC21252217zR meta_k_song_uid;
    public static final InterfaceC21252217zR meta_ktv_component_lyric_text_first_line;
    public static final InterfaceC21252217zR meta_ktv_component_lyric_text_second_line;
    public static final InterfaceC21252217zR meta_ktv_lyric_text;
    public static final InterfaceC21252217zR meta_ktv_stage_mic_pos_tag_text;
    public static final InterfaceC21252217zR meta_nickname;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_user_midi_score;

    @SerializedName("avatar")
    public IImageModel avatarThumbFlex;
    public NullableCachedModelProperty<IImageModel> avatarThumbFlexDelegate;

    @SerializedName("high_score_song_count")
    public String highScoreSongCountFlex;

    @SerializedName("hit_midi_record_ab")
    public long hitMidiRecordABTest;

    @IgnoreProtoFieldCheck
    @SerializedName("id")
    public long id;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("is_high_score_song")
    public boolean isHighScoreSong;

    @SerializedName("is_support_high_risk_handle_version")
    public final boolean isSupportHighRiskHandleVersion;

    @SerializedName("k_song_uid")
    public long kSongUid;

    @SerializedName("ktv_component_lyric_text_first_line")
    public String ktvComponentLyricTextFirstLine;

    @SerializedName("ktv_component_lyric_text_second_line")
    public int ktvComponentLyricTextSecondLine;

    @SerializedName("ktv_lyric_text")
    public int ktvLyricTextFlex;

    @SerializedName("ktv_stage_mic_pos_tag_text")
    public String ktvStageMicPosTagText;

    @SerializedName("nickname")
    public String nickNameFlex;

    @IgnoreProtoFieldCheck
    @SerializedName("open_id")
    public String openId;

    @SerializedName("high_score_song_tag")
    public UserHighScoreSongTag userHighScoreSongTag;
    public NullableCachedModelProperty<UserHighScoreSongTag> userHighScoreSongTagDelegate;

    @SerializedName("user_midi_score")
    public double userMidiScore;

    @Deprecated(message = "不要直接读取这个字段，SaaS有问题", replaceWith = @ReplaceWith(expression = "idString", imports = {}))
    public static /* synthetic */ void getId$annotations() {
    }

    @Deprecated(message = "不要直接读取这个字段，SaaS有问题", replaceWith = @ReplaceWith(expression = "idString", imports = {}))
    public static /* synthetic */ void getIdStr$annotations() {
    }

    @Deprecated(message = "不要直接读取这个字段，SaaS有问题", replaceWith = @ReplaceWith(expression = "idString", imports = {}))
    public static /* synthetic */ void getOpenId$annotations() {
    }

    public static final Type meta_avatar$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public IImageModel getAvatarThumbFlex() {
        return this.avatarThumbFlexDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public String getHighScoreSongCountFlex() {
        return (String) getDataNode().get(meta_high_score_song_count, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public long getHitMidiRecordABTest() {
        return ((Long) getDataNode().get(meta_hit_midi_record_ab, 0L)).longValue();
    }

    public final long getId() {
        return ((Long) getDataNode().get(meta_id, 0L)).longValue();
    }

    public final String getIdStr() {
        return (String) getDataNode().get(meta_id_str, "");
    }

    public final long getKSongUid() {
        return ((Long) getDataNode().get(meta_k_song_uid, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public String getKtvComponentLyricTextFirstLine() {
        return (String) getDataNode().get(meta_ktv_component_lyric_text_first_line, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public int getKtvComponentLyricTextSecondLine() {
        return ((Integer) getDataNode().get(meta_ktv_component_lyric_text_second_line, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public int getKtvLyricTextFlex() {
        return ((Integer) getDataNode().get(meta_ktv_lyric_text, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public String getKtvStageMicPosTagText() {
        return (String) getDataNode().get(meta_ktv_stage_mic_pos_tag_text, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public String getNickNameFlex() {
        return (String) getDataNode().get(meta_nickname, "");
    }

    public final String getOpenId() {
        return (String) getDataNode().get(meta_open_id, "");
    }

    public final UserHighScoreSongTag getUserHighScoreSongTag() {
        return this.userHighScoreSongTagDelegate.getValue();
    }

    public final double getUserMidiScore() {
        return ((Double) getDataNode().get(meta_user_midi_score, Double.valueOf(0.0d))).doubleValue();
    }

    public final boolean isHighScoreSong() {
        return ((Boolean) getDataNode().get(meta_is_high_score_song, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public boolean isSupportHighRiskHandleVersion() {
        return ((Boolean) getDataNode().get(meta_is_support_high_risk_handle_version, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public void setAvatarThumbFlex(IImageModel iImageModel) {
        this.avatarThumbFlexDelegate.setValue(iImageModel);
    }

    public final void setHighScoreSong(boolean z) {
        getDataNode().set(meta_is_high_score_song, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public void setHighScoreSongCountFlex(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_high_score_song_count, str);
    }

    public void setHitMidiRecordABTest(long j) {
        getDataNode().set(meta_hit_midi_record_ab, Long.valueOf(j));
    }

    public final void setId(long j) {
        getDataNode().set(meta_id, Long.valueOf(j));
    }

    public final void setIdStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_id_str, str);
    }

    public final void setKSongUid(long j) {
        getDataNode().set(meta_k_song_uid, Long.valueOf(j));
    }

    public void setKtvComponentLyricTextFirstLine(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_ktv_component_lyric_text_first_line, str);
    }

    public void setKtvComponentLyricTextSecondLine(int i) {
        getDataNode().set(meta_ktv_component_lyric_text_second_line, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public void setKtvLyricTextFlex(int i) {
        getDataNode().set(meta_ktv_lyric_text, Integer.valueOf(i));
    }

    public void setKtvStageMicPosTagText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_ktv_stage_mic_pos_tag_text, str);
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public void setNickNameFlex(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_nickname, str);
    }

    public final void setOpenId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_open_id, str);
    }

    public final void setUserHighScoreSongTag(UserHighScoreSongTag userHighScoreSongTag) {
        this.userHighScoreSongTagDelegate.setValue(userHighScoreSongTag);
    }

    public final void setUserMidiScore(double d) {
        getDataNode().set(meta_user_midi_score, Double.valueOf(d));
    }

    public static final Type meta_high_score_song_tag$_anonymous_$0() {
        UserHighScoreSongTag__ProtoDecoder.Companion.getClass();
        return UserHighScoreSongTag__ProtoDecoder.META;
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public String getKtvComponentLyricTextSecondLineFlex() {
        return getKtvComponentLyricTextFirstLine();
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public String getHighScoreSongCount() {
        if (Intrinsics.areEqual("", getHighScoreSongCountFlex()) || Intrinsics.areEqual("0", getHighScoreSongCountFlex())) {
            return "";
        }
        return getHighScoreSongCountFlex();
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public String getIdString() {
        String idStr = getIdStr();
        getIdStr();
        String strLIZ = C2578009wl.LIZ(idStr);
        if (strLIZ == null) {
            return C2578009wl.LIZLLL(Long.valueOf(getId()), getOpenId());
        }
        return strLIZ;
    }

    public InteractiveSongUserInfo() {
        super(IInteractiveSongUserInfo.class);
        InterfaceC21252217zR interfaceC21252217zR = meta_avatar;
        this.avatarThumbFlexDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR, IImageModel.CC.instantiate());
        this.userHighScoreSongTagDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_high_score_song_tag, null);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("id_str", 4, c260390A2g, null);
        meta_id_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("nickname", 2, c260390A2g, null);
        meta_nickname = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("avatar", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(274));
        meta_avatar = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("high_score_song_count", 5, c260390A2g, null);
        meta_high_score_song_count = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("ktv_stage_mic_pos_tag_text", 6, c260390A2g, null);
        meta_ktv_stage_mic_pos_tag_text = c21247917yk7;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("ktv_lyric_text", 7, c260330A2a, null);
        meta_ktv_lyric_text = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("ktv_component_lyric_text_first_line", 8, c260390A2g, null);
        meta_ktv_component_lyric_text_first_line = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("ktv_component_lyric_text_second_line", 9, c260330A2a, null);
        meta_ktv_component_lyric_text_second_line = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("high_score_song_tag", 10, new C21247617yh("webcast.data.UserHighScoreSongTag"), new AObjectS15S0000000_5(277));
        meta_high_score_song_tag = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("hit_midi_record_ab", 11, c0a2z, null);
        meta_hit_midi_record_ab = c21247917yk12;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk13 = new C21247917yk("is_support_high_risk_handle_version", 15, c260360A2d, null);
        meta_is_support_high_risk_handle_version = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("user_midi_score", 12, C260370A2e.LIZJ, null);
        meta_user_midi_score = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("is_high_score_song", 13, c260360A2d, null);
        meta_is_high_score_song = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("k_song_uid", 14, c0a2z, null);
        meta_k_song_uid = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk13, c21247917yk8, c21247917yk15, c21247917yk2, c21247917yk7, c21247917yk16, c21247917yk14, c21247917yk6, c21247917yk5, c21247917yk12, c21247917yk10, c21247917yk9, c21247917yk3, c21247917yk4, c21247917yk, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractiveSongUserInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KtvSongStruct.UserInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247817yj(InteractiveSongUserInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public void setKtvComponentLyricTextSecondLineFlex(String ktvComponentLyricTextFirstLine) {
        Intrinsics.checkNotNullParameter(ktvComponentLyricTextFirstLine, "ktvComponentLyricTextFirstLine");
        setKtvComponentLyricTextFirstLine(ktvComponentLyricTextFirstLine);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractiveSongUserInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        InterfaceC21252217zR interfaceC21252217zR = meta_avatar;
        this.avatarThumbFlexDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR, IImageModel.CC.instantiate());
        this.userHighScoreSongTagDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_high_score_song_tag, null);
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo
    public void setIdString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo$idString$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InteractiveSongUserInfo) this.receiver).getIdStr();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InteractiveSongUserInfo) this.receiver).setIdStr((String) obj);
            }
        };
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo$idString$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InteractiveSongUserInfo) this.receiver).getIdStr();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InteractiveSongUserInfo) this.receiver).setIdStr((String) obj);
            }
        };
        mutablePropertyReference0Impl.set(value);
        mutablePropertyReference0Impl2.set(value);
        C2578009wl.LIZIZ(value, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo$idString$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Long.valueOf(((InteractiveSongUserInfo) this.receiver).getId());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InteractiveSongUserInfo) this.receiver).setId(((Number) obj).longValue());
            }
        }, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo$idString$4
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InteractiveSongUserInfo) this.receiver).getOpenId();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InteractiveSongUserInfo) this.receiver).setOpenId((String) obj);
            }
        });
    }
}
