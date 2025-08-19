package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09OL;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.GroupLiveGiftRecipientRecommendMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GroupLiveGiftRecipientRecommendMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IGroupLiveGiftRecipientRecommendMessage>, IGroupLiveGiftRecipientRecommendMessage {
    public static final C09OL Companion = new C09OL();
    public static final InterfaceC21248117ym<GroupLiveGiftRecipientRecommendMessage> META;
    public static final InterfaceC21252217zR meta_change_reason_enum;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_recipient_user_id;
    public static final InterfaceC21252217zR meta_recipient_user_open_id;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> _extra;

    @SerializedName("change_reason_enum")
    public long _reason;

    @SerializedName("recipient_user_open_id")
    public String _recipientUserOpenId;

    @SerializedName("recipient_user_id")
    public long _userId;
    public final transient FlexModelDelegate<IGroupLiveGiftRecipientRecommendMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IGroupLiveGiftRecipientRecommendMessage
    public Map<String, String> getExtra() {
        return this._extra;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGroupLiveGiftRecipientRecommendMessage
    public long getReason() {
        return this._reason;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGroupLiveGiftRecipientRecommendMessage
    public String getRecipientUserOpenId() {
        return this._recipientUserOpenId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGroupLiveGiftRecipientRecommendMessage
    public long getUserId() {
        return this._userId;
    }

    public final Map<String, String> get_extra() {
        return this._extra;
    }

    public final long get_reason() {
        return this._reason;
    }

    public final String get_recipientUserOpenId() {
        return this._recipientUserOpenId;
    }

    public final long get_userId() {
        return this._userId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGroupLiveGiftRecipientRecommendMessage
    public void setExtra(Map<String, String> map) {
        this._extra = map;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGroupLiveGiftRecipientRecommendMessage
    public void setReason(long j) {
        this._reason = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGroupLiveGiftRecipientRecommendMessage
    public void setRecipientUserOpenId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._recipientUserOpenId = str;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGroupLiveGiftRecipientRecommendMessage
    public void setUserId(long j) {
        this._userId = j;
    }

    public final void set_extra(Map<String, String> map) {
        this._extra = map;
    }

    public final void set_reason(long j) {
        this._reason = j;
    }

    public final void set_recipientUserOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._recipientUserOpenId = value;
    }

    public final void set_userId(long j) {
        this._userId = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGroupLiveGiftRecipientRecommendMessage> getDelegate() {
        return this.delegate;
    }

    public GroupLiveGiftRecipientRecommendMessage() {
        this.type = MessageType.GROUP_LIVE_GIFT_RECIPIENT_RECOMMEND_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IGroupLiveGiftRecipientRecommendMessage.class, this);
        this._recipientUserOpenId = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("recipient_user_id", 2, c0a2z, null);
        meta_recipient_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("recipient_user_open_id", 5000, c260390A2g, null);
        meta_recipient_user_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("change_reason_enum", 3, c0a2z, null);
        meta_change_reason_enum = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 4, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1530));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GroupLiveGiftRecipientRecommendMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GroupLiveGiftRecipientRecommendMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(GroupLiveGiftRecipientRecommendMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGroupLiveGiftRecipientRecommendMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGroupLiveGiftRecipientRecommendMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupLiveGiftRecipientRecommendMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.GROUP_LIVE_GIFT_RECIPIENT_RECOMMEND_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IGroupLiveGiftRecipientRecommendMessage.class, this);
        this._recipientUserOpenId = "";
        getDelegate().getDataNode().initWith(reader, META);
        if (this._extra == null) {
            this._extra = new LinkedHashMap();
        }
    }
}
