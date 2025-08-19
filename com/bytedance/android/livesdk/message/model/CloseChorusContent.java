package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2590309yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.model.ChorusInfo;
import com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge;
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

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class CloseChorusContent extends FlexModelBase<ICloseChorusContentBridge> implements ICloseChorusContentBridge, InterfaceC2508409lX, C07WH {
    public static final C2590309yk Companion = new C2590309yk();
    public static final InterfaceC21248117ym<CloseChorusContent> META;
    public static final InterfaceC21252217zR meta_chorus_info;
    public static final InterfaceC21252217zR meta_close_open_id;
    public static final InterfaceC21252217zR meta_close_reason;
    public static final InterfaceC21252217zR meta_close_user_id;

    @SerializedName("close_user_id")
    public final long _closerId;

    @SerializedName("close_open_id")
    public final String _closerOpenId;

    @SerializedName("chorus_info")
    public ChorusInfo chorusInfo;
    public NullableCachedModelProperty<ChorusInfo> chorusInfoDelegate;

    @SerializedName("close_reason")
    public int closeReason;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge
    public ChorusInfo getChorusInfo() {
        return this.chorusInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge
    public int getCloseReason() {
        return ((Integer) getDataNode().get(meta_close_reason, 0)).intValue();
    }

    public final long get_closerId() {
        return ((Long) getDataNode().get(meta_close_user_id, 0L)).longValue();
    }

    public final String get_closerOpenId() {
        return (String) getDataNode().get(meta_close_open_id, null);
    }

    public void setChorusInfo(ChorusInfo chorusInfo) {
        this.chorusInfoDelegate.setValue(chorusInfo);
    }

    public void setCloseReason(int i) {
        getDataNode().set(meta_close_reason, Integer.valueOf(i));
    }

    public CloseChorusContent() {
        super(ICloseChorusContentBridge.class);
        this.chorusInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_chorus_info, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge
    public String getCloserId() {
        return UserIdCompat.Companion.userId(Long.valueOf(get_closerId()), get_closerOpenId());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("close_user_id", 2, C0A2Z.LIZJ, null);
        meta_close_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("close_open_id", 5000, C260390A2g.LIZJ, null);
        meta_close_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("chorus_info", 1, new C21247617yh("webcast.data.ChorusInfo"), AFLambdaS301S0000000_5.get$arr$(1397));
        meta_chorus_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("close_reason", 4, C260330A2a.LIZJ, null);
        meta_close_reason = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CloseChorusContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CloseChorusContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(CloseChorusContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CloseChorusContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.chorusInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_chorus_info, null);
        getDataNode().initWith(reader, META);
    }
}
