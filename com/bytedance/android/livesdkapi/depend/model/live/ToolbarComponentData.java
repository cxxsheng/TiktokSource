package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2518709nC;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ToolBarComponentData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ToolbarComponentData extends FlexModelBase<IToolbarComponentData> implements IToolbarComponentData, InterfaceC2508409lX, C07WH {
    public static final C2518709nC Companion = new C2518709nC();
    public static final InterfaceC21248117ym<ToolbarComponentData> META;
    public static final InterfaceC21252217zR meta_component_type;
    public static final InterfaceC21252217zR meta_data_status;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_group_id;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_op_type;
    public static final InterfaceC21252217zR meta_schema_url;
    public static final InterfaceC21252217zR meta_show_type;
    public static final InterfaceC21252217zR meta_text;

    @SerializedName("data_status")
    public long dataStatus;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extraData;

    @SerializedName("group_id")
    public int groupId;

    @SerializedName("icon")
    public ImageModel icon;
    public NullableCachedModelProperty<ImageModel> iconDelegate;

    @SerializedName("component_type")
    public int id;

    @SerializedName("text")
    public String name;

    @SerializedName("op_type")
    public int operate;

    @SerializedName("schema_url")
    public String scheme;

    @SerializedName("show_type")
    public int showType;

    public final long getDataStatus() {
        return ((Long) getDataNode().get(meta_data_status, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public String getExtraData() {
        return (String) getDataNode().get(meta_extra, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public int getGroupId() {
        return ((Integer) getDataNode().get(meta_group_id, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public ImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public int getId() {
        return ((Integer) getDataNode().get(meta_component_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public String getName() {
        return (String) getDataNode().get(meta_text, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public int getOperate() {
        return ((Integer) getDataNode().get(meta_op_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public String getScheme() {
        return (String) getDataNode().get(meta_schema_url, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public int getShowType() {
        Long l = (Long) getDataNode().get(meta_show_type, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    public final void setDataStatus(long j) {
        getDataNode().set(meta_data_status, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public void setExtraData(String str) {
        getDataNode().set(meta_extra, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public void setGroupId(int i) {
        getDataNode().set(meta_group_id, Integer.valueOf(i));
    }

    public void setIcon(ImageModel imageModel) {
        this.iconDelegate.setValue(imageModel);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public void setId(int i) {
        getDataNode().set(meta_component_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public void setName(String str) {
        getDataNode().set(meta_text, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public void setOperate(int i) {
        getDataNode().set(meta_op_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public void setScheme(String str) {
        getDataNode().set(meta_schema_url, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData
    public void setShowType(int i) {
        getDataNode().set(meta_show_type, Long.valueOf(i));
    }

    public ToolbarComponentData() {
        super(IToolbarComponentData.class);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("component_type", 2, c260330A2a, null);
        meta_component_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("op_type", 3, c260330A2a, null);
        meta_op_type = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("text", 4, c260390A2g, null);
        meta_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("schema_url", 5, c260390A2g, null);
        meta_schema_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("icon", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2811));
        meta_icon = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_EXTRA, 99, c260390A2g, null);
        meta_extra = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("group_id", 1, c260330A2a, null);
        meta_group_id = c21247917yk7;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("show_type", 7, c0a2z, null);
        meta_show_type = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("data_status", 8, c0a2z, null);
        meta_data_status = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk8, c21247917yk7, c21247917yk6, c21247917yk5, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ToolbarComponentData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ToolBarComponentData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(ToolbarComponentData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToolbarComponentData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        getDataNode().initWith(reader, META);
    }
}
