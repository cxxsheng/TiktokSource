package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2596909zo;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.Text__ProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkInviteRoomInfo extends FlexModelBase<ILinkInviteRoomInfo> implements ILinkInviteRoomInfo, InterfaceC2508409lX, C07WH {
    public static final C2596909zo Companion = new C2596909zo();
    public static final InterfaceC21248117ym<LinkInviteRoomInfo> META;
    public static final InterfaceC21252217zR meta_inviter_room_id;
    public static final InterfaceC21252217zR meta_live_room_mode;
    public static final InterfaceC21252217zR meta_room_desc;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_score_fuzzy;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_user_count;
    public static final InterfaceC21252217zR meta_user_count_fuzzy;

    @SerializedName("inviter_room_id")
    public long inviterRoomId;

    @SerializedName("live_room_mode")
    public long liveRoomMode;

    @SerializedName("room_desc")
    public String roomDesc;

    @SerializedName("score")
    public long score;

    @SerializedName("score_fuzzy")
    public String scoreFuzzy;

    @SerializedName("tags")
    public List<? extends Text> tags;

    @SerializedName("user_count")
    public long userCount;

    @SerializedName("user_count_fuzzy")
    public String userCountFuzzy;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkInviteRoomInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo
    public long getInviterRoomId() {
        return ((Long) getDataNode().get(meta_inviter_room_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo
    public long getLiveRoomMode() {
        return ((Long) getDataNode().get(meta_live_room_mode, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo
    public String getRoomDesc() {
        return (String) getDataNode().get(meta_room_desc, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo
    public long getScore() {
        return ((Long) getDataNode().get(meta_score, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo
    public String getScoreFuzzy() {
        return (String) getDataNode().get(meta_score_fuzzy, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo
    public List<? extends Text> getTags() {
        List<? extends Text> list = (List) getDataNode().get(meta_tags, new ArrayList());
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo
    public long getUserCount() {
        return ((Long) getDataNode().get(meta_user_count, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo
    public String getUserCountFuzzy() {
        return (String) getDataNode().get(meta_user_count_fuzzy, "");
    }

    public void setInviterRoomId(long j) {
        getDataNode().set(meta_inviter_room_id, Long.valueOf(j));
    }

    public void setLiveRoomMode(long j) {
        getDataNode().set(meta_live_room_mode, Long.valueOf(j));
    }

    public void setRoomDesc(String str) {
        getDataNode().set(meta_room_desc, str);
    }

    public void setScore(long j) {
        getDataNode().set(meta_score, Long.valueOf(j));
    }

    public void setScoreFuzzy(String str) {
        getDataNode().set(meta_score_fuzzy, str);
    }

    public void setTags(List<? extends Text> list) {
        if (list == null) {
            list = null;
        }
        getDataNode().set(meta_tags, list);
    }

    public void setUserCount(long j) {
        getDataNode().set(meta_user_count, Long.valueOf(j));
    }

    public void setUserCountFuzzy(String str) {
        getDataNode().set(meta_user_count_fuzzy, str);
    }

    public LinkInviteRoomInfo() {
        super(ILinkInviteRoomInfo.class);
    }

    public static final Type meta_tags$_anonymous_() {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public int hashCode() {
        long inviterRoomId = getInviterRoomId();
        return (((((((int) (inviterRoomId ^ (inviterRoomId >>> 32))) * 31) + ((int) getLiveRoomMode())) * 31) + ((int) getUserCount())) * 31) + ((int) getScore());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkInviteRoomInfo(inviterRoomId=");
        sb.append(getInviterRoomId());
        sb.append(", liveRoomMode=");
        sb.append(getLiveRoomMode());
        sb.append(", userCount=");
        sb.append(getUserCount());
        sb.append(", userCountFuzzy=");
        sb.append(getUserCountFuzzy());
        sb.append(", score=");
        sb.append(getScore());
        sb.append(", scoreFuzzy=");
        sb.append(getScoreFuzzy());
        sb.append(", roomDesc=");
        sb.append(getRoomDesc());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("inviter_room_id", 1, c0a2z, null);
        meta_inviter_room_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_room_mode", 2, c0a2z, null);
        meta_live_room_mode = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_count", 3, c0a2z, null);
        meta_user_count = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("user_count_fuzzy", 5, c260390A2g, null);
        meta_user_count_fuzzy = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("score", 4, c0a2z, null);
        meta_score = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("score_fuzzy", 6, c260390A2g, null);
        meta_score_fuzzy = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("room_desc", 7, c260390A2g, null);
        meta_room_desc = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("tags", 9, new C1607280rop(new C21247617yh("webcast.data.Text")), new AObjectS15S0000000_5(399));
        meta_tags = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk6, c21247917yk, c21247917yk7, c21247917yk2, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkInviteRoomInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.InviteRoomInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(LinkInviteRoomInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LinkInviteRoomInfo)) {
            return false;
        }
        LinkInviteRoomInfo linkInviteRoomInfo = (LinkInviteRoomInfo) obj;
        if (getInviterRoomId() != linkInviteRoomInfo.getInviterRoomId() || getLiveRoomMode() != linkInviteRoomInfo.getLiveRoomMode() || getUserCount() != linkInviteRoomInfo.getUserCount() || getScore() != linkInviteRoomInfo.getScore()) {
            return false;
        }
        return true;
    }
}
