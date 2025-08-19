package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2528609on;
import X.C2528709oo;
import X.C2578009wl;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class KTVChallengeRankMessage extends BaseLiveMessage implements IKTVChallengeRankMessage, FlexModel.Delegated<IKTVChallengeRankMessage> {
    public static final C2528609on Companion = new C2528609on();
    public static final InterfaceC21248117ym<KTVChallengeRankMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_singer_avatar_thumb;
    public static final InterfaceC21252217zR meta_singer_id;
    public static final InterfaceC21252217zR meta_singer_nickname;
    public static final InterfaceC21252217zR meta_singer_open_id;
    public static final InterfaceC21252217zR meta_user_list;

    @SerializedName("singer_avatar_thumb")
    public ImageModel _singerAvatarThumb;

    @SerializedName("singer_nickname")
    public String _singerNickName;

    @SerializedName("singer_open_id")
    public String _singerOpenId;

    @SerializedName("singer_id")
    public Long _singerUid;

    @SerializedName("user_list")
    public List<C2528709oo> _userList;
    public final transient FlexModelDelegate<IKTVChallengeRankMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeRankMessage
    public ImageModel getSingerAvatarThumb() {
        return this._singerAvatarThumb;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeRankMessage
    public String getSingerNickName() {
        return this._singerNickName;
    }

    public final String getSingerOpenId() {
        return this._singerOpenId;
    }

    public final Long getSingerUid() {
        return this._singerUid;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeRankMessage
    public List<C2528709oo> getUserList() {
        return this._userList;
    }

    public final ImageModel get_singerAvatarThumb() {
        return this._singerAvatarThumb;
    }

    public final String get_singerNickName() {
        return this._singerNickName;
    }

    public final String get_singerOpenId() {
        return this._singerOpenId;
    }

    public final Long get_singerUid() {
        return this._singerUid;
    }

    public final List<C2528709oo> get_userList() {
        return this._userList;
    }

    public void setSingerAvatarThumb(ImageModel imageModel) {
        this._singerAvatarThumb = imageModel;
    }

    public void setSingerNickName(String str) {
        this._singerNickName = str;
    }

    public final void setSingerOpenId(String str) {
        this._singerOpenId = str;
    }

    public final void setSingerUid(Long l) {
        this._singerUid = l;
    }

    public void setUserList(List<C2528709oo> list) {
        this._userList = list;
    }

    public final void set_singerAvatarThumb(ImageModel imageModel) {
        this._singerAvatarThumb = imageModel;
    }

    public final void set_singerNickName(String str) {
        this._singerNickName = str;
    }

    public final void set_singerOpenId(String str) {
        this._singerOpenId = str;
    }

    public final void set_singerUid(Long l) {
        this._singerUid = l;
    }

    public final void set_userList(List<C2528709oo> list) {
        this._userList = list;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IKTVChallengeRankMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeRankMessage
    public String getSingerUidString() {
        return C2578009wl.LIZLLL(getSingerUid(), getSingerOpenId());
    }

    public KTVChallengeRankMessage() {
        this.type = MessageType.KTV_CHALLENGE_RANK_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKTVChallengeRankMessage.class, this);
        this._singerUid = -1L;
        this._singerOpenId = "";
        this._singerNickName = "";
    }

    private final String userListStr() {
        StringBuilder sb = new StringBuilder("[");
        List<C2528709oo> userList = getUserList();
        if (userList != null) {
            Iterator<C2528709oo> it = userList.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toString());
            }
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
        return string;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("singer_id=");
        sb.append(getSingerUidString());
        sb.append(", singer_nickname=");
        sb.append(getSingerNickName());
        sb.append(", singer_avatar_thumb=");
        sb.append(getSingerAvatarThumb());
        sb.append(" + user_list=");
        sb.append(userListStr());
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user_list", 2, new C1607280rop(new C21247617yh("webcast.im.KTVChallengeRankMessage.ChallengeRankUser")), AFLambdaS301S0000000_5.get$arr$(1596));
        meta_user_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("singer_id", 3, C0A2Z.LIZJ, null);
        meta_singer_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("singer_open_id", 5000, c260390A2g, null);
        meta_singer_open_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("singer_nickname", 4, c260390A2g, null);
        meta_singer_nickname = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("singer_avatar_thumb", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1595));
        meta_singer_avatar_thumb = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1594));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KTVChallengeRankMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KTVChallengeRankMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(KTVChallengeRankMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeRankMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKTVChallengeRankMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeRankMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKTVChallengeRankMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KTVChallengeRankMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.KTV_CHALLENGE_RANK_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKTVChallengeRankMessage.class, this);
        this._singerUid = -1L;
        this._singerOpenId = "";
        this._singerNickName = "";
        getDelegate().getDataNode().initWith(reader, META);
        if (this._userList == null) {
            this._userList = new ArrayList();
        }
    }
}
