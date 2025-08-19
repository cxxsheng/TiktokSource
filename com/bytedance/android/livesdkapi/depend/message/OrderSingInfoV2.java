package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2432909Ym;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.OrderSingInfoV2")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class OrderSingInfoV2 extends FlexModelBase<IOrderSingInfoV2> implements IOrderSingInfoV2, InterfaceC2508409lX, C07WH {
    public static final C2432909Ym Companion = new C2432909Ym();
    public static final InterfaceC21248117ym<OrderSingInfoV2> META;
    public static final InterfaceC21252217zR meta_ai_lyrics_switch_on;
    public static final InterfaceC21252217zR meta_audition_gift_ids;
    public static final InterfaceC21252217zR meta_auto_enlarge;
    public static final InterfaceC21252217zR meta_current_sing_item;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_gift_ids;
    public static final InterfaceC21252217zR meta_mode;
    public static final InterfaceC21252217zR meta_mv_info;
    public static final InterfaceC21252217zR meta_show_gift_info;
    public static final InterfaceC21252217zR meta_user_microphone_list;

    @SerializedName("ai_lyrics_switch_on")
    public final boolean aiLyricsSwitchOn;

    @SerializedName("audition_gift_ids")
    public final List<Long> auditionGiftIds;

    @SerializedName("auto_enlarge")
    public boolean autoEnlarge;

    @SerializedName("current_sing_item")
    public String curSingItemId;

    @SerializedName("gift_id")
    public long giftId;

    @SerializedName("gift_ids")
    public final List<Long> giftIds;

    @SerializedName("mode")
    public Long mode;

    @SerializedName("mv_info")
    public OrderSingMVInfo mvInfo;
    public NullableCachedModelProperty<OrderSingMVInfo> mvInfoDelegate;

    @SerializedName("show_gift_info")
    public final Boolean showGiftInfo;

    @SerializedName("user_microphone_list")
    public List<IUserMicrophoneItem> userMicrophoneList;

    @Override // com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2
    public boolean getAiLyricsSwitchOn() {
        return ((Boolean) getDataNode().get(meta_ai_lyrics_switch_on, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2
    public List<Long> getAuditionGiftIds() {
        return (List) getDataNode().get(meta_audition_gift_ids, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2
    public boolean getAutoEnlarge() {
        return ((Boolean) getDataNode().get(meta_auto_enlarge, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2
    public String getCurSingItemId() {
        return (String) getDataNode().get(meta_current_sing_item, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2
    public long getGiftId() {
        return ((Long) getDataNode().get(meta_gift_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2
    public List<Long> getGiftIds() {
        return (List) getDataNode().get(meta_gift_ids, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2
    public Long getMode() {
        Integer num = (Integer) getDataNode().get(meta_mode, null);
        if (num != null) {
            return Long.valueOf(num.longValue());
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2
    public OrderSingMVInfo getMvInfo() {
        return this.mvInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2
    public Boolean getShowGiftInfo() {
        return (Boolean) getDataNode().get(meta_show_gift_info, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2
    public List<IUserMicrophoneItem> getUserMicrophoneList() {
        List<IUserMicrophoneItem> list = (List) getDataNode().get(meta_user_microphone_list, new ArrayList());
        if (list == null) {
            return null;
        }
        return list;
    }

    public void setAutoEnlarge(boolean z) {
        getDataNode().set(meta_auto_enlarge, Boolean.valueOf(z));
    }

    public void setCurSingItemId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_current_sing_item, str);
    }

    public void setGiftId(long j) {
        getDataNode().set(meta_gift_id, Long.valueOf(j));
    }

    public void setMode(Long l) {
        getDataNode().set(meta_mode, l == null ? null : Integer.valueOf(l.intValue()));
    }

    public void setMvInfo(OrderSingMVInfo orderSingMVInfo) {
        this.mvInfoDelegate.setValue(orderSingMVInfo);
    }

    public void setUserMicrophoneList(List<IUserMicrophoneItem> list) {
        if (list == null) {
            list = null;
        }
        getDataNode().set(meta_user_microphone_list, list);
    }

    public OrderSingInfoV2() {
        super(IOrderSingInfoV2.class);
        this.mvInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_mv_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user_microphone_list", 1, new C1607280rop(new C21247617yh("webcast.data.UserMicrophoneItem")), AFLambdaS301S0000000_5.get$arr$(2441));
        meta_user_microphone_list = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("gift_id", 2, c0a2z, null);
        meta_gift_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gift_ids", 5, new C1607280rop(c0a2z), null);
        meta_gift_ids = c21247917yk3;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("auto_enlarge", 3, c260360A2d, null);
        meta_auto_enlarge = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("current_sing_item", 4, C260390A2g.LIZJ, null);
        meta_current_sing_item = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("mv_info", 6, new C21247617yh("webcast.data.OrderSingMVInfo"), AFLambdaS301S0000000_5.get$arr$(2440));
        meta_mv_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("audition_gift_ids", 7, new C1607280rop(c0a2z), null);
        meta_audition_gift_ids = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("show_gift_info", 8, c260360A2d, null);
        meta_show_gift_info = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("ai_lyrics_switch_on", 10, c260360A2d, null);
        meta_ai_lyrics_switch_on = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("mode", 11, C260330A2a.LIZJ, null);
        meta_mode = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk10, c21247917yk2, c21247917yk7, c21247917yk9, c21247917yk6, c21247917yk8, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OrderSingInfoV2.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OrderSingInfoV2");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(OrderSingInfoV2.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrderSingInfoV2(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.mvInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_mv_info, null);
        getDataNode().initWith(reader, META);
    }
}
