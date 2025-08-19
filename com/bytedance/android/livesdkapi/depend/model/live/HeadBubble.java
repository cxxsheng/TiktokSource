package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C0AF3;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.Appearance.Bubble")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class HeadBubble extends FlexModelBase<IHeadBubble> implements IHeadBubble, InterfaceC2508409lX, C07WH {
    public static final C0AF3 Companion = new C0AF3();
    public static final InterfaceC21248117ym<HeadBubble> META;
    public static final InterfaceC21252217zR meta_coupon_mate_id;
    public static final InterfaceC21252217zR meta_et_type;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_roll_after_ms;
    public static final InterfaceC21252217zR meta_roll_tips;
    public static final InterfaceC21252217zR meta_type;

    @SerializedName("coupon_mate_id")
    public long couponMateId;

    @SerializedName("et_type")
    public String etType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;
    public boolean hasRollTipShown;

    @SerializedName("icon")
    public ImageModel icon;
    public NullableCachedModelProperty<ImageModel> iconDelegate;

    @SerializedName("roll_after_ms")
    public long rollAfterMs;

    @SerializedName("roll_tips")
    public List<String> rollTips;

    @SerializedName("type")
    public int type;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IHeadBubble
    public long getCouponMateId() {
        return ((Long) getDataNode().get(meta_coupon_mate_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IHeadBubble
    public String getEtType() {
        return (String) getDataNode().get(meta_et_type, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IHeadBubble
    public String getExtra() {
        return (String) getDataNode().get(meta_extra, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IHeadBubble
    public ImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IHeadBubble
    public long getRollAfterMs() {
        Integer num = (Integer) getDataNode().get(meta_roll_after_ms, Integer.valueOf((int) 0));
        return (num == null ? null : Long.valueOf(num.longValue())).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IHeadBubble
    public List<String> getRollTips() {
        return (List) getDataNode().get(meta_roll_tips, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IHeadBubble
    public int getType() {
        return ((Integer) getDataNode().get(meta_type, 0)).intValue();
    }

    public void setCouponMateId(long j) {
        getDataNode().set(meta_coupon_mate_id, Long.valueOf(j));
    }

    public void setEtType(String str) {
        getDataNode().set(meta_et_type, str);
    }

    public void setExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_extra, str);
    }

    public void setIcon(ImageModel imageModel) {
        this.iconDelegate.setValue(imageModel);
    }

    public void setRollAfterMs(long j) {
        getDataNode().set(meta_roll_after_ms, Integer.valueOf((int) j));
    }

    public void setRollTips(List<String> list) {
        getDataNode().set(meta_roll_tips, list);
    }

    public void setType(int i) {
        getDataNode().set(meta_type, Integer.valueOf(i));
    }

    public final boolean getHasRollTipShown() {
        return this.hasRollTipShown;
    }

    public HeadBubble() {
        super(IHeadBubble.class);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c260330A2a, null);
        meta_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("roll_tips", 2, new C1607280rop(c260390A2g), null);
        meta_roll_tips = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2551));
        meta_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("roll_after_ms", 4, c260330A2a, null);
        meta_roll_after_ms = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("coupon_mate_id", 5, C0A2Z.LIZJ, null);
        meta_coupon_mate_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("et_type", 6, c260390A2g, null);
        meta_et_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_EXTRA, 7, c260390A2g, null);
        meta_extra = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk7, c21247917yk3, c21247917yk4, c21247917yk, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(HeadBubble.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Appearance.Bubble");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(HeadBubble.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setHasRollTipShown(boolean z) {
        this.hasRollTipShown = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeadBubble(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        getDataNode().initWith(reader, META);
    }
}
