package com.bytedance.android.livesdk.message.model;

import X.AbstractC2564209uX;
import X.C09OP;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftInfo;
import com.bytedance.android.livesdk.gift.model.IGiftLiteTrayInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LightGiftMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LightGiftMessage extends AbstractC2564209uX implements FlexModel.Delegated<ILightGiftMessage>, ILightGiftMessage {
    public static final C09OP Companion = new C09OP();
    public static final InterfaceC21248117ym<LightGiftMessage> META;
    public static final InterfaceC21252217zR meta_banned_display_effects;
    public static final InterfaceC21252217zR meta_combo_count;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_count;
    public static final InterfaceC21252217zR meta_diy_item_info;
    public static final InterfaceC21252217zR meta_gift_info;
    public static final InterfaceC21252217zR meta_gift_struct;
    public static final InterfaceC21252217zR meta_group_count;
    public static final InterfaceC21252217zR meta_repeat_count;
    public static final InterfaceC21252217zR meta_send_type;
    public static final InterfaceC21252217zR meta_to_user_id;
    public static final InterfaceC21252217zR meta_tray_info;

    @SerializedName("banned_display_effects")
    public long _bannedDisplayEffects;

    @SerializedName("combo_count")
    public int _comboCount;

    @SerializedName("count")
    public long _count;

    @SerializedName("diy_item_info")
    public String _diyItemInfo;

    @SerializedName("gift_struct")
    public IGift _gift;

    @SerializedName("gift_info")
    public IGiftInfo _giftInfo;

    @SerializedName("group_count")
    public long _groupCount;

    @SerializedName("repeat_count")
    public int _repeatCount;

    @SerializedName("send_type")
    public int _sendType;

    @SerializedName("to_user_id")
    public long _toUserId;

    @SerializedName("tray_info")
    public IGiftLiteTrayInfo _trayInfo;
    public final transient FlexModelDelegate<ILightGiftMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public long getBannedDisplayEffects() {
        return this._bannedDisplayEffects;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public int getComboCount() {
        return this._comboCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public long getCount() {
        return this._count;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public String getDiyItemInfo() {
        return this._diyItemInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public IGift getGift() {
        return this._gift;
    }

    public IGiftIMPriority getGiftIMPriority() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public IGiftInfo getGiftInfo() {
        return this._giftInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public long getGroupCount() {
        return this._groupCount;
    }

    public String getPriorityInfo() {
        return "";
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public int getRepeatCount() {
        return this._repeatCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public int getSendType() {
        return this._sendType;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public long getToUserId() {
        return this._toUserId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public IGiftLiteTrayInfo getTrayInfo() {
        return this._trayInfo;
    }

    public final long get_bannedDisplayEffects() {
        return this._bannedDisplayEffects;
    }

    public final int get_comboCount() {
        return this._comboCount;
    }

    public final long get_count() {
        return this._count;
    }

    public final String get_diyItemInfo() {
        return this._diyItemInfo;
    }

    public final IGift get_gift() {
        return this._gift;
    }

    public final IGiftInfo get_giftInfo() {
        return this._giftInfo;
    }

    public final long get_groupCount() {
        return this._groupCount;
    }

    public final int get_repeatCount() {
        return this._repeatCount;
    }

    public final int get_sendType() {
        return this._sendType;
    }

    public final long get_toUserId() {
        return this._toUserId;
    }

    public final IGiftLiteTrayInfo get_trayInfo() {
        return this._trayInfo;
    }

    public boolean isLocal() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public void setBannedDisplayEffects(long j) {
        this._bannedDisplayEffects = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public void setComboCount(int i) {
        this._comboCount = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public void setCount(long j) {
        this._count = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public void setDiyItemInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._diyItemInfo = str;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public void setGift(IGift iGift) {
        this._gift = iGift;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public void setGiftInfo(IGiftInfo iGiftInfo) {
        this._giftInfo = iGiftInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public void setGroupCount(long j) {
        this._groupCount = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public void setRepeatCount(int i) {
        this._repeatCount = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public void setSendType(int i) {
        this._sendType = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public void setToUserId(long j) {
        this._toUserId = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILightGiftMessage
    public void setTrayInfo(IGiftLiteTrayInfo iGiftLiteTrayInfo) {
        this._trayInfo = iGiftLiteTrayInfo;
    }

    public final void set_bannedDisplayEffects(long j) {
        this._bannedDisplayEffects = j;
    }

    public final void set_comboCount(int i) {
        this._comboCount = i;
    }

    public final void set_count(long j) {
        this._count = j;
    }

    public final void set_diyItemInfo(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._diyItemInfo = value;
    }

    public final void set_gift(IGift iGift) {
        this._gift = iGift;
    }

    public final void set_giftInfo(IGiftInfo iGiftInfo) {
        this._giftInfo = iGiftInfo;
    }

    public final void set_groupCount(long j) {
        this._groupCount = j;
    }

    public final void set_repeatCount(int i) {
        this._repeatCount = i;
    }

    public final void set_sendType(int i) {
        this._sendType = i;
    }

    public final void set_toUserId(long j) {
        this._toUserId = j;
    }

    public final void set_trayInfo(IGiftLiteTrayInfo iGiftLiteTrayInfo) {
        this._trayInfo = iGiftLiteTrayInfo;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILightGiftMessage> getDelegate() {
        return this.delegate;
    }

    public LightGiftMessage() {
        this.type = MessageType.LIGHT_GIFT_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILightGiftMessage.class, this);
        this._diyItemInfo = "{}";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("group_count", 2, c0a2z, null);
        meta_group_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("repeat_count", 3, c0a2z, null);
        meta_repeat_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("combo_count", 4, c0a2z, null);
        meta_combo_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("to_user_id", 5, c0a2z, null);
        meta_to_user_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("gift_info", 7, new C21247617yh("webcast.im.GiftInfo"), AFLambdaS301S0000000_5.get$arr$(1645));
        meta_gift_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("tray_info", 8, new C21247617yh("webcast.im.GiftLiteTrayInfo"), AFLambdaS301S0000000_5.get$arr$(1647));
        meta_tray_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("send_type", 9, c0a2z, null);
        meta_send_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("count", 10, c0a2z, null);
        meta_count = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("diy_item_info", 11, C260390A2g.LIZJ, null);
        meta_diy_item_info = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("banned_display_effects", 12, c0a2z, null);
        meta_banned_display_effects = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("gift_struct", 13, new C21247617yh("webcast.data.GiftStruct"), AFLambdaS301S0000000_5.get$arr$(1646));
        meta_gift_struct = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1644));
        meta_common = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk11, c21247917yk, c21247917yk12, c21247917yk4, c21247917yk7, c21247917yk8, c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk10, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LightGiftMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LightGiftMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247817yj(LightGiftMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILightGiftMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILightGiftMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightGiftMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LIGHT_GIFT_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILightGiftMessage.class, this);
        this._diyItemInfo = "{}";
        getDelegate().getDataNode().initWith(reader, META);
    }
}
