package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A7N;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.toolbar.ToolbarExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.toolbar.ToolbarPermutation;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ToolBarData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LiveToolbarData extends FlexModelBase<ILiveToolbarData> implements ILiveToolbarData, InterfaceC2508409lX, C07WH {
    public static final C0A7N Companion = new C0A7N();
    public static final InterfaceC21248117ym<LiveToolbarData> META;
    public static final InterfaceC21252217zR meta_entrance_list;
    public static final InterfaceC21252217zR meta_extra_info;
    public static final InterfaceC21252217zR meta_landscape_up_right;
    public static final InterfaceC21252217zR meta_max_entrance_cnt;
    public static final InterfaceC21252217zR meta_max_entrance_cnt_landscape;
    public static final InterfaceC21252217zR meta_more_panel;
    public static final InterfaceC21252217zR meta_permutation;
    public static final InterfaceC21252217zR meta_skin_resource;

    @SerializedName("extra_info")
    public ToolbarExtraInfo extraInfo;
    public NullableCachedModelProperty<ToolbarExtraInfo> extraInfoDelegate;

    @SerializedName("landscape_up_right")
    public List<ToolbarComponentData> landScapeTop;

    @SerializedName("max_entrance_cnt")
    public int maxCount;

    @SerializedName("max_entrance_cnt_landscape")
    public int maxCountLandscape;

    @SerializedName("more_panel")
    public List<ToolbarComponentData> morePanelDataList;

    @SerializedName("permutation")
    public ToolbarPermutation rules;
    public NullableCachedModelProperty<ToolbarPermutation> rulesDelegate;

    @SerializedName("skin_resource")
    public Map<Integer, ? extends IToolbarComponentSkin> skinResource;

    @SerializedName("entrance_list")
    public List<? extends IToolbarComponentData> toolbarDataList;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData
    public ToolbarExtraInfo getExtraInfo() {
        return this.extraInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData
    public List<ToolbarComponentData> getLandScapeTop() {
        return (List) getDataNode().get(meta_landscape_up_right, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData
    public Integer getMaxCount() {
        return (Integer) getDataNode().get(meta_max_entrance_cnt, 0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData
    public int getMaxCountLandscape() {
        return ((Integer) getDataNode().get(meta_max_entrance_cnt_landscape, 5)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData
    public List<ToolbarComponentData> getMorePanelDataList() {
        return (List) getDataNode().get(meta_more_panel, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData
    public ToolbarPermutation getRules() {
        return this.rulesDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData
    public Map<Integer, IToolbarComponentSkin> getSkinResource() {
        return (Map) getDataNode().get(meta_skin_resource, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData
    public List<IToolbarComponentData> getToolbarDataList() {
        return (List) getDataNode().get(meta_entrance_list, new ArrayList());
    }

    public void setExtraInfo(ToolbarExtraInfo toolbarExtraInfo) {
        this.extraInfoDelegate.setValue(toolbarExtraInfo);
    }

    public void setLandScapeTop(List<ToolbarComponentData> list) {
        getDataNode().set(meta_landscape_up_right, list);
    }

    public void setMaxCount(int i) {
        getDataNode().set(meta_max_entrance_cnt, Integer.valueOf(i));
    }

    public void setMaxCountLandscape(int i) {
        getDataNode().set(meta_max_entrance_cnt_landscape, Integer.valueOf(i));
    }

    public void setMorePanelDataList(List<ToolbarComponentData> list) {
        getDataNode().set(meta_more_panel, list);
    }

    public void setRules(ToolbarPermutation toolbarPermutation) {
        this.rulesDelegate.setValue(toolbarPermutation);
    }

    public void setSkinResource(Map<Integer, ? extends IToolbarComponentSkin> map) {
        getDataNode().set(meta_skin_resource, map);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData
    public void setToolbarDataList(List<? extends IToolbarComponentData> list) {
        getDataNode().set(meta_entrance_list, list);
    }

    public LiveToolbarData() {
        super(ILiveToolbarData.class);
        this.rulesDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_permutation, null);
        this.extraInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_extra_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("entrance_list", 1, new C1607280rop(new C21247617yh("webcast.data.ToolBarComponentData")), AFLambdaS301S0000000_5.get$arr$(2574));
        meta_entrance_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("more_panel", 2, new C1607280rop(new C21247617yh("webcast.data.ToolBarComponentData")), AFLambdaS301S0000000_5.get$arr$(2577));
        meta_more_panel = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("landscape_up_right", 4, new C1607280rop(new C21247617yh("webcast.data.ToolBarComponentData")), AFLambdaS301S0000000_5.get$arr$(2576));
        meta_landscape_up_right = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("max_entrance_cnt", 3, c260330A2a, null);
        meta_max_entrance_cnt = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("skin_resource", 5, new C1607300ror(c260330A2a, new C21247617yh("webcast.data.ComponentSkin")), AFLambdaS301S0000000_5.get$arr$(2579));
        meta_skin_resource = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("max_entrance_cnt_landscape", 6, c260330A2a, null);
        meta_max_entrance_cnt_landscape = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("permutation", 7, new C21247617yh("webcast.data.ToolbarPermutation"), AFLambdaS301S0000000_5.get$arr$(2578));
        meta_permutation = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("extra_info", 100, new C21247617yh("webcast.data.ToolbarExtraInfo"), AFLambdaS301S0000000_5.get$arr$(2575));
        meta_extra_info = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk8, c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveToolbarData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ToolBarData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(LiveToolbarData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveToolbarData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.rulesDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_permutation, null);
        this.extraInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_extra_info, null);
        getDataNode().initWith(reader, META);
    }
}
