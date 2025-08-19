package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2495109jO;
import X.C2495209jP;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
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

@ProtoMessage("webcast.data.UserMicrophoneItem")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class UserMicrophoneItem extends FlexModelBase<IUserMicrophoneItem> implements IUserMicrophoneItem, InterfaceC2508409lX, C07WH {
    public static final C2495109jO Companion = new C2495109jO();
    public static final InterfaceC21248117ym<UserMicrophoneItem> META;
    public static final InterfaceC21252217zR meta_is_singing;
    public static final InterfaceC21252217zR meta_microphone_list;
    public static final InterfaceC21252217zR meta_order_user;

    @SerializedName("is_singing")
    public boolean isSinging;

    @SerializedName("microphone_list")
    public List<MicrophoneItem> microphoneList;

    @SerializedName("order_user")
    public User orderUser;
    public NullableCachedModelProperty<User> orderUserDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.message.IUserMicrophoneItem
    public List<MicrophoneItem> getMicrophoneList() {
        return (List) getDataNode().get(meta_microphone_list, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IUserMicrophoneItem
    public User getOrderUser() {
        return this.orderUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IUserMicrophoneItem
    public boolean isSinging() {
        return ((Boolean) getDataNode().get(meta_is_singing, Boolean.FALSE)).booleanValue();
    }

    public void setMicrophoneList(List<MicrophoneItem> list) {
        getDataNode().set(meta_microphone_list, list);
    }

    public void setOrderUser(User user) {
        this.orderUserDelegate.setValue(user);
    }

    public void setSinging(boolean z) {
        getDataNode().set(meta_is_singing, Boolean.valueOf(z));
    }

    @ProtoMessage("webcast.data.MicrophoneItem")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class MicrophoneItem extends FlexModelBase<IMicrophoneItem> implements IMicrophoneItem, InterfaceC2508409lX, C07WH {
        public static final C2495209jP Companion = new C2495209jP();
        public static final InterfaceC21248117ym<MicrophoneItem> META;
        public static final InterfaceC21252217zR meta_micro_phone_num;
        public static final InterfaceC21252217zR meta_microphone_type;

        @SerializedName("micro_phone_num")
        public int microPhoneNum;

        @SerializedName("microphone_type")
        public int microphoneType;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MicrophoneItem(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.livesdkapi.depend.message.IMicrophoneItem
        public int getMicroPhoneNum() {
            Long l = (Long) getDataNode().get(meta_micro_phone_num, 0L);
            return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
        }

        public void setMicroPhoneNum(int i) {
            getDataNode().set(meta_micro_phone_num, Long.valueOf(i));
        }

        public void setMicrophoneType(int i) {
            getDataNode().set(meta_microphone_type, Integer.valueOf(i));
        }

        public MicrophoneItem() {
            super(IMicrophoneItem.class);
        }

        public int hashCode() {
            return (getMicrophoneType() * 31) + getMicroPhoneNum();
        }

        @Override // com.bytedance.android.livesdkapi.depend.message.IMicrophoneItem
        public int getMicrophoneType() {
            return ((Integer) getDataNode().get(meta_microphone_type, Integer.valueOf(MicrophoneType.Unknown.ordinal()))).intValue();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MicrophoneItem {type:");
            sb.append(getMicrophoneType());
            sb.append(",num:");
            sb.append(getMicroPhoneNum());
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("microphone_type", 1, C260330A2a.LIZJ, null);
            meta_microphone_type = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("micro_phone_num", 2, C0A2Z.LIZJ, null);
            meta_micro_phone_num = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MicrophoneItem.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.MicrophoneItem");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247817yj(MicrophoneItem.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        public boolean equals(Object obj) {
            return super.equals(obj);
        }
    }

    public UserMicrophoneItem() {
        super(IUserMicrophoneItem.class);
        this.orderUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_order_user, null);
    }

    public int hashCode() {
        int iHashCode;
        User orderUser = getOrderUser();
        int iHashCode2 = 0;
        if (orderUser != null) {
            iHashCode = orderUser.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        List<MicrophoneItem> microphoneList = getMicrophoneList();
        if (microphoneList != null) {
            iHashCode2 = microphoneList.hashCode();
        }
        return i + iHashCode2;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("order_user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2463));
        meta_order_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("microphone_list", 2, new C1607280rop(new C21247617yh("webcast.data.MicrophoneItem")), AFLambdaS301S0000000_5.get$arr$(2462));
        meta_microphone_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_singing", 3, C260360A2d.LIZJ, null);
        meta_is_singing = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UserMicrophoneItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.UserMicrophoneItem");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(UserMicrophoneItem.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserMicrophoneItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.orderUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_order_user, null);
        getDataNode().initWith(reader, META);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(UserMicrophoneItem.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.message.UserMicrophoneItem");
        UserMicrophoneItem userMicrophoneItem = (UserMicrophoneItem) obj;
        User orderUser = getOrderUser();
        if (orderUser != null && !orderUser.equals(userMicrophoneItem.getOrderUser())) {
            return false;
        }
        List<MicrophoneItem> microphoneList = getMicrophoneList();
        if (microphoneList == null || microphoneList.equals(userMicrophoneItem.getMicrophoneList())) {
            return true;
        }
        return false;
    }
}
