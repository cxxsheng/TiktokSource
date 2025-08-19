package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2562509uG;
import X.C2590509ym;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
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

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class KtvChorusPermissionMessage extends BaseLiveMessage implements IKtvChorusPermissionMessage, FlexModel.Delegated<IKtvChorusPermissionMessage> {
    public static final C2590509ym Companion = new C2590509ym();
    public static final InterfaceC21248117ym<KtvChorusPermissionMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_join_chorus_gift;
    public static final InterfaceC21252217zR meta_join_permission_type;
    public static final InterfaceC21252217zR meta_order_permission_type;
    public static final InterfaceC21252217zR meta_order_song_gift;

    @SerializedName("join_chorus_gift")
    public C2562509uG _joinChorusGift;

    @SerializedName("join_permission_type")
    public int _joinPermissionType;

    @SerializedName("order_permission_type")
    public int _orderPermissionType;

    @SerializedName("order_song_gift")
    public C2562509uG _orderSongGift;
    public final transient FlexModelDelegate<IKtvChorusPermissionMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusPermissionMessage
    public C2562509uG getJoinChorusGift() {
        return this._joinChorusGift;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusPermissionMessage
    public int getJoinPermissionType() {
        return this._joinPermissionType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusPermissionMessage
    public int getOrderPermissionType() {
        return this._orderPermissionType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusPermissionMessage
    public C2562509uG getOrderSongGift() {
        return this._orderSongGift;
    }

    public final C2562509uG get_joinChorusGift() {
        return this._joinChorusGift;
    }

    public final int get_joinPermissionType() {
        return this._joinPermissionType;
    }

    public final int get_orderPermissionType() {
        return this._orderPermissionType;
    }

    public final C2562509uG get_orderSongGift() {
        return this._orderSongGift;
    }

    public void setJoinChorusGift(C2562509uG c2562509uG) {
        this._joinChorusGift = c2562509uG;
    }

    public void setJoinPermissionType(int i) {
        this._joinPermissionType = i;
    }

    public void setOrderPermissionType(int i) {
        this._orderPermissionType = i;
    }

    public void setOrderSongGift(C2562509uG c2562509uG) {
        this._orderSongGift = c2562509uG;
    }

    public final void set_joinChorusGift(C2562509uG c2562509uG) {
        this._joinChorusGift = c2562509uG;
    }

    public final void set_joinPermissionType(int i) {
        this._joinPermissionType = i;
    }

    public final void set_orderPermissionType(int i) {
        this._orderPermissionType = i;
    }

    public final void set_orderSongGift(C2562509uG c2562509uG) {
        this._orderSongGift = c2562509uG;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IKtvChorusPermissionMessage> getDelegate() {
        return this.delegate;
    }

    public KtvChorusPermissionMessage() {
        this.type = MessageType.KTV_CHORUS_PERMISSION_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKtvChorusPermissionMessage.class, this);
        PermissionType permissionType = PermissionType.All;
        this._orderPermissionType = permissionType.getValue();
        this._joinPermissionType = permissionType.getValue();
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("order_permission_type", 2, c260330A2a, null);
        meta_order_permission_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("join_permission_type", 3, c260330A2a, null);
        meta_join_permission_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("order_song_gift", 4, new C21247617yh("webcast.data.RealTimeChorusGiftDetail"), AFLambdaS301S0000000_5.get$arr$(1621));
        meta_order_song_gift = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("join_chorus_gift", 5, new C21247617yh("webcast.data.RealTimeChorusGiftDetail"), AFLambdaS301S0000000_5.get$arr$(1620));
        meta_join_chorus_gift = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1619));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvChorusPermissionMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvChorusPermissionMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(KtvChorusPermissionMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusPermissionMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvChorusPermissionMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusPermissionMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvChorusPermissionMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvChorusPermissionMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.KTV_CHORUS_PERMISSION_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKtvChorusPermissionMessage.class, this);
        PermissionType permissionType = PermissionType.All;
        this._orderPermissionType = permissionType.getValue();
        this._joinPermissionType = permissionType.getValue();
        getDelegate().getDataNode().initWith(reader, META);
    }
}
