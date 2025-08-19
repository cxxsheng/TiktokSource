package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09P6;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkMicStarWishInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.StarwishStageToast;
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

@ProtoMessage("webcast.im.LinkmicStarWishWrdsMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicStarWishWrdsMessage extends FlexModelBase<ILinkmicStarWishWrdsMessage> implements ILinkmicStarWishWrdsMessage, InterfaceC2508409lX, C07WH {
    public static final C09P6 Companion = new C09P6();
    public static final InterfaceC21248117ym<LinkmicStarWishWrdsMessage> META;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_stage_toast;
    public static final InterfaceC21252217zR meta_starwish_info;

    @SerializedName("msg_type")
    public int msgType;

    @SerializedName("stage_toast")
    public StarwishStageToast stageToast;
    public NullableCachedModelProperty<StarwishStageToast> stageToastDelegate;

    @SerializedName("starwish_info")
    public LinkMicStarWishInfo starWishInfo;
    public NullableCachedModelProperty<LinkMicStarWishInfo> starWishInfoDelegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicStarWishWrdsMessage
    public int getMsgType() {
        return ((Integer) getDataNode().get(meta_msg_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicStarWishWrdsMessage
    public StarwishStageToast getStageToast() {
        return this.stageToastDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicStarWishWrdsMessage
    public LinkMicStarWishInfo getStarWishInfo() {
        return this.starWishInfoDelegate.getValue();
    }

    public void setMsgType(int i) {
        getDataNode().set(meta_msg_type, Integer.valueOf(i));
    }

    public void setStageToast(StarwishStageToast starwishStageToast) {
        this.stageToastDelegate.setValue(starwishStageToast);
    }

    public void setStarWishInfo(LinkMicStarWishInfo linkMicStarWishInfo) {
        this.starWishInfoDelegate.setValue(linkMicStarWishInfo);
    }

    public LinkmicStarWishWrdsMessage() {
        super(ILinkmicStarWishWrdsMessage.class);
        this.starWishInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_starwish_info, null);
        this.stageToastDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_stage_toast, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("starwish_info", 1, new C21247617yh("webcast.data.LinkmicStarWishInfo"), AFLambdaS301S0000000_5.get$arr$(1938));
        meta_starwish_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("stage_toast", 2, new C21247617yh("webcast.data.StarwishStageToast"), AFLambdaS301S0000000_5.get$arr$(1937));
        meta_stage_toast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("msg_type", 3, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicStarWishWrdsMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicStarWishWrdsMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkmicStarWishWrdsMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicStarWishWrdsMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.starWishInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_starwish_info, null);
        this.stageToastDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_stage_toast, null);
        getDataNode().initWith(reader, META);
    }
}
