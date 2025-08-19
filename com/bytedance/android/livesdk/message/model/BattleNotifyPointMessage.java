package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09O7;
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
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge;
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

@ProtoMessage("webcast.im.BattleNotifyPointMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class BattleNotifyPointMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IBattleNotifyPointMessageBridge>, IBattleNotifyPointMessageBridge {
    public static final C09O7 Companion = new C09O7();
    public static final InterfaceC21248117ym<BattleNotifyPointMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_user_id;

    @SerializedName("open_id")
    public String _openId;

    @SerializedName("user_id")
    public long _userId;
    public final transient FlexModelDelegate<IBattleNotifyPointMessageBridge> delegate;

    public final String getOpenId() {
        return this._openId;
    }

    public final long getUserId() {
        return this._userId;
    }

    public final String get_openId() {
        return this._openId;
    }

    public final long get_userId() {
        return this._userId;
    }

    public final void setOpenId(String str) {
        this._openId = str;
    }

    public final void setUserId(long j) {
        this._userId = j;
    }

    public final void set_openId(String str) {
        this._openId = str;
    }

    public final void set_userId(long j) {
        this._userId = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IBattleNotifyPointMessageBridge> getDelegate() {
        return this.delegate;
    }

    public BattleNotifyPointMessage() {
        this.delegate = new FlexModelDelegate<>(IBattleNotifyPointMessageBridge.class, this);
        this.type = MessageType.LINK_BATTLE_NOTIFY_POINT;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge
    public String get_revUID() {
        return UserIdCompat.Companion.userId(Long.valueOf(getUserId()), getOpenId());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user_id", 2, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        meta_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1340));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BattleNotifyPointMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleNotifyPointMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(BattleNotifyPointMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBattleNotifyPointMessageBridge>> R castTo(Class<R> aClass) {
        Intrinsics.checkNotNullParameter(aClass, "aClass");
        return (R) getDelegate().castTo(aClass);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBattleNotifyPointMessageBridge>> R castToOrNull(Class<R> aClass) {
        Intrinsics.checkNotNullParameter(aClass, "aClass");
        return (R) getDelegate().castToOrNull(aClass);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BattleNotifyPointMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.delegate = new FlexModelDelegate<>(IBattleNotifyPointMessageBridge.class, this);
        this.type = MessageType.LINK_BATTLE_NOTIFY_POINT;
        getDelegate().getDataNode().initWith(reader, META);
    }
}
