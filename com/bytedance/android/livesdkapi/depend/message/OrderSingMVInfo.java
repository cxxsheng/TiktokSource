package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2433009Yn;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.OrderSingMVInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class OrderSingMVInfo extends FlexModelBase<IOrderSingMVInfo> implements IOrderSingMVInfo, InterfaceC2508409lX, C07WH {
    public static final C2433009Yn Companion = new C2433009Yn();
    public static final InterfaceC21248117ym<OrderSingMVInfo> META;
    public static final InterfaceC21252217zR meta_is_high_quality;
    public static final InterfaceC21252217zR meta_is_locked;
    public static final InterfaceC21252217zR meta_mv_base_info;
    public static final InterfaceC21252217zR meta_mv_type;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_play_status;
    public static final InterfaceC21252217zR meta_user_id;

    @SerializedName("user_id")
    public final long _userId;

    @SerializedName("is_high_quality")
    public final boolean isHighQuality;

    @SerializedName("is_locked")
    public final boolean isLocked;

    @SerializedName("mv_base_info")
    public IMVBaseInfo mvBaseInfo;
    public NullableCachedModelProperty<IMVBaseInfo> mvBaseInfoDelegate;

    @SerializedName("mv_type")
    public final int mvType;

    @SerializedName("play_status")
    public final int playStatus;

    @SerializedName("open_id")
    public final String userOpenId;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo
    public IMVBaseInfo getMvBaseInfo() {
        return this.mvBaseInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo
    public int getMvType() {
        return ((Integer) getDataNode().get(meta_mv_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo
    public int getPlayStatus() {
        return ((Integer) getDataNode().get(meta_play_status, 0)).intValue();
    }

    public final String getUserOpenId() {
        return (String) getDataNode().get(meta_open_id, "");
    }

    public final long get_userId() {
        return ((Long) getDataNode().get(meta_user_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo
    public boolean isHighQuality() {
        return ((Boolean) getDataNode().get(meta_is_high_quality, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo
    public boolean isLocked() {
        return ((Boolean) getDataNode().get(meta_is_locked, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo
    public void setMvBaseInfo(IMVBaseInfo iMVBaseInfo) {
        this.mvBaseInfoDelegate.setValue(iMVBaseInfo);
    }

    public OrderSingMVInfo() {
        super(IOrderSingMVInfo.class);
        this.mvBaseInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_mv_base_info, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo
    public String getUserId() {
        return UserIdCompat.Companion.userId(Long.valueOf(get_userId()), getUserOpenId());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("mv_base_info", 1, new C21247617yh("webcast.data.MVBaseInfo"), AFLambdaS301S0000000_5.get$arr$(2442));
        meta_mv_base_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_id", 2, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        meta_open_id = c21247917yk3;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("is_high_quality", 3, c260360A2d, null);
        meta_is_high_quality = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("is_locked", 4, c260360A2d, null);
        meta_is_locked = c21247917yk5;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("mv_type", 5, c260330A2a, null);
        meta_mv_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("play_status", 6, c260330A2a, null);
        meta_play_status = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OrderSingMVInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OrderSingMVInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(OrderSingMVInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrderSingMVInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.mvBaseInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_mv_base_info, null);
        getDataNode().initWith(reader, META);
    }
}
