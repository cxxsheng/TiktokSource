package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0A6H;
import X.C1607300ror;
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
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkerReplyContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkerReplyContent extends FlexModelBase<ILinkerReplyContent> implements ILinkerReplyContent, InterfaceC2508409lX {
    public static final C0A6H Companion = new C0A6H();
    public static final InterfaceC21248117ym<LinkerReplyContent> META;
    public static final InterfaceC21252217zR meta_biz_join_channel;
    public static final InterfaceC21252217zR meta_from_open_id;
    public static final InterfaceC21252217zR meta_from_room_id;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_from_user_linkmic_info;
    public static final InterfaceC21252217zR meta_kicked_users_unique_id;
    public static final InterfaceC21252217zR meta_link_type;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_match_type;
    public static final InterfaceC21252217zR meta_multi_channel_info;
    public static final InterfaceC21252217zR meta_multi_pk_mode;
    public static final InterfaceC21252217zR meta_reply_status;
    public static final InterfaceC21252217zR meta_to_open_id;
    public static final InterfaceC21252217zR meta_to_user_id;
    public static final InterfaceC21252217zR meta_to_user_linkmic_info;
    public static final InterfaceC21252217zR meta_toast;

    @SerializedName("from_open_id")
    public String _fromOpenId;

    @SerializedName("to_open_id")
    public String _toOpenId;

    @SerializedName("biz_join_channel")
    public boolean bizJoinChannel;

    @SerializedName("from_user_linkmic_info")
    public LinkmicInfo fromLinkmicInfo;

    @SerializedName("from_room_id")
    public long fromRoomId;

    @SerializedName("from_user_id")
    public long fromUserId;

    @SerializedName("kicked_users_unique_id")
    public String kickedUsersniqueId;

    @SerializedName("link_type")
    public int linkType;

    @SerializedName("linker_content_map")
    public Map<Long, ? extends RoomLinkerContent> linkerContentMap;

    @SerializedName("match_type")
    public int matchType;

    @SerializedName("multi_channel_info")
    public MultiChannelInfo multiChannelInfo;

    @SerializedName("multi_pk_mode")
    public int multiPkMode;

    @SerializedName("reply_status")
    public int replyStatus;

    @SerializedName("to_user_linkmic_info")
    public LinkmicInfo toLinkmicInfo;

    @SerializedName("to_user_id")
    public long toUserId;

    @SerializedName("toast")
    public String toast;

    public final String getFromOpenId() {
        return this._fromOpenId;
    }

    public final String getToOpenId() {
        return this._toOpenId;
    }

    public final String get_fromOpenId() {
        return this._fromOpenId;
    }

    public final String get_toOpenId() {
        return this._toOpenId;
    }

    public final void set_fromOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._fromOpenId = value;
    }

    public final void set_toOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._toOpenId = value;
    }

    public LinkerReplyContent() {
        super(ILinkerReplyContent.class);
        this._fromOpenId = "";
        this._toOpenId = "";
    }

    public final String getFromUserId() {
        return UserIdCompat.Companion.userId(Long.valueOf(this.fromUserId), getFromOpenId());
    }

    public final String getToUserId() {
        return UserIdCompat.Companion.userId(Long.valueOf(this.toUserId), getToOpenId());
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_user_id", 1, c0a2z, null);
        meta_from_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("from_room_id", 2, c0a2z, null);
        meta_from_room_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("from_user_linkmic_info", 3, new C21247617yh("webcast.im.LinkmicInfo"), AFLambdaS301S0000000_5.get$arr$(3060));
        meta_from_user_linkmic_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("to_user_id", 4, c0a2z, null);
        meta_to_user_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("to_user_linkmic_info", 5, new C21247617yh("webcast.im.LinkmicInfo"), AFLambdaS301S0000000_5.get$arr$(3063));
        meta_to_user_linkmic_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("link_type", 6, c0a2z, null);
        meta_link_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("reply_status", 7, c0a2z, null);
        meta_reply_status = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("biz_join_channel", 9, C260360A2d.LIZJ, null);
        meta_biz_join_channel = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("multi_channel_info", 11, new C21247617yh("webcast.data.MultiChannelInfo"), AFLambdaS301S0000000_5.get$arr$(3062));
        meta_multi_channel_info = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("multi_pk_mode", 10, C260330A2a.LIZJ, null);
        meta_multi_pk_mode = c21247917yk10;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk11 = new C21247917yk("toast", 12, c260390A2g, null);
        meta_toast = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("linker_content_map", 13, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(3061));
        meta_linker_content_map = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("match_type", 16, c0a2z, null);
        meta_match_type = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("kicked_users_unique_id", 15, c260390A2g, null);
        meta_kicked_users_unique_id = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("from_open_id", 5000, c260390A2g, null);
        meta_from_open_id = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("to_open_id", 5001, c260390A2g, null);
        meta_to_open_id = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk2, c21247917yk15, c21247917yk7, c21247917yk12, c21247917yk14, c21247917yk3, c21247917yk6, c21247917yk11, c21247917yk16, c21247917yk4, c21247917yk5, c21247917yk13, c21247917yk8, c21247917yk10, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerReplyContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerReplyContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247817yj(LinkerReplyContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerReplyContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this._fromOpenId = "";
        this._toOpenId = "";
        getDataNode().initWith(reader, META);
        if (this.linkerContentMap == null) {
            this.linkerContentMap = new LinkedHashMap();
        }
    }
}
