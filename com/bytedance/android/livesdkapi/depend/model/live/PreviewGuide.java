package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C0AFD;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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

@ProtoMessage("webcast.data.PreviewExposeData.PreviewGuide")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreviewGuide extends FlexModelBase<IPreviewGuide> implements IPreviewGuide, InterfaceC2508409lX, C07WH {
    public static final C0AFD Companion = new C0AFD();
    public static final InterfaceC21248117ym<PreviewGuide> META;
    public static final InterfaceC21252217zR meta_coupon_mate_id;
    public static final InterfaceC21252217zR meta_enter_roll_tips;
    public static final InterfaceC21252217zR meta_enter_tip;
    public static final InterfaceC21252217zR meta_et_type;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_live_mession_style;
    public static final InterfaceC21252217zR meta_roll_tips;
    public static final InterfaceC21252217zR meta_tip;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_user_tag_get_coin;

    @SerializedName("coupon_mate_id")
    public long couponMateId;

    @SerializedName("enter_roll_tips")
    public List<String> enterRollTips;

    @SerializedName("enter_tip")
    public String enterTip;

    @SerializedName("et_type")
    public String etType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;
    public boolean hasGuideShown;

    @SerializedName("icon")
    public ImageModel icon;
    public NullableCachedModelProperty<ImageModel> iconDelegate;

    @SerializedName("live_mession_style")
    public long liveMessionStyleABkey;

    @SerializedName("roll_tips")
    public List<String> rollTips;

    @SerializedName("tip")
    public String tip;

    @SerializedName("type")
    public long type;

    @SerializedName("user_tag_get_coin")
    public long userTagGetCoin;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide
    public long getCouponMateId() {
        return ((Long) getDataNode().get(meta_coupon_mate_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide
    public List<String> getEnterRollTips() {
        return (List) getDataNode().get(meta_enter_roll_tips, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide
    public String getEnterTip() {
        return (String) getDataNode().get(meta_enter_tip, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide
    public String getEtType() {
        return (String) getDataNode().get(meta_et_type, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide
    public String getExtra() {
        return (String) getDataNode().get(meta_extra, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide
    public ImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide
    public long getLiveMessionStyleABkey() {
        return ((Long) getDataNode().get(meta_live_mession_style, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide
    public List<String> getRollTips() {
        return (List) getDataNode().get(meta_roll_tips, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide
    public String getTip() {
        return (String) getDataNode().get(meta_tip, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide
    public long getType() {
        return ((Long) getDataNode().get(meta_type, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide
    public long getUserTagGetCoin() {
        return ((Long) getDataNode().get(meta_user_tag_get_coin, 0L)).longValue();
    }

    public void setCouponMateId(long j) {
        getDataNode().set(meta_coupon_mate_id, Long.valueOf(j));
    }

    public void setEnterRollTips(List<String> list) {
        getDataNode().set(meta_enter_roll_tips, list);
    }

    public void setEnterTip(String str) {
        getDataNode().set(meta_enter_tip, str);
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

    public void setLiveMessionStyleABkey(long j) {
        getDataNode().set(meta_live_mession_style, Long.valueOf(j));
    }

    public void setRollTips(List<String> list) {
        getDataNode().set(meta_roll_tips, list);
    }

    public void setTip(String str) {
        getDataNode().set(meta_tip, str);
    }

    public void setType(long j) {
        getDataNode().set(meta_type, Long.valueOf(j));
    }

    public void setUserTagGetCoin(long j) {
        getDataNode().set(meta_user_tag_get_coin, Long.valueOf(j));
    }

    public final boolean getHasGuideShown() {
        return this.hasGuideShown;
    }

    public PreviewGuide() {
        super(IPreviewGuide.class);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2639));
        meta_icon = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("tip", 2, c260390A2g, null);
        meta_tip = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enter_tip", 11, c260390A2g, null);
        meta_enter_tip = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("type", 3, c0a2z, null);
        meta_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("roll_tips", 4, new C1607280rop(c260390A2g), null);
        meta_roll_tips = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("enter_roll_tips", 12, new C1607280rop(c260390A2g), null);
        meta_enter_roll_tips = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("coupon_mate_id", 5, c0a2z, null);
        meta_coupon_mate_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("user_tag_get_coin", 6, c0a2z, null);
        meta_user_tag_get_coin = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("live_mession_style", 7, c0a2z, null);
        meta_live_mession_style = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("et_type", 8, c260390A2g, null);
        meta_et_type = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk(MiPushMessage.KEY_EXTRA, 9, c260390A2g, null);
        meta_extra = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk11, c21247917yk, c21247917yk2, c21247917yk9, c21247917yk4, c21247917yk8, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewGuide.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.PreviewGuide");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(PreviewGuide.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setHasGuideShown(boolean z) {
        this.hasGuideShown = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewGuide(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        getDataNode().initWith(reader, META);
    }
}
