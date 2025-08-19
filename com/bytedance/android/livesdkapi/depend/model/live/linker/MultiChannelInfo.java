package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2535909py;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.MultiChannelInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MultiChannelInfo extends FlexModelBase<IMultiChannelInfoBridge> implements IMultiChannelInfoBridge, InterfaceC2508409lX, C07WH {
    public static final C2535909py Companion = new C2535909py();
    public static final InterfaceC21248117ym<MultiChannelInfo> META;
    public static final InterfaceC21252217zR meta_linkmic_infos;
    public static final InterfaceC21252217zR meta_use_multi_channel;

    @SerializedName("linkmic_infos")
    public Map<Long, String> channelMap;

    @SerializedName("use_multi_channel")
    public boolean useMultiChannel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiChannelInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getChannelMap$annotations() {
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge
    public boolean getUseMultiChannel() {
        return ((Boolean) getDataNode().get(meta_use_multi_channel, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge
    public void setChannelMap(Map<Long, String> map) {
        if (map == null) {
            map = null;
        }
        getDataNode().set(meta_linkmic_infos, map);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge
    public void setUseMultiChannel(boolean z) {
        getDataNode().set(meta_use_multi_channel, Boolean.valueOf(z));
    }

    public MultiChannelInfo() {
        super(IMultiChannelInfoBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge
    public Map<Long, String> getChannelMap() {
        Map<Long, String> map = (Map) getDataNode().get(meta_linkmic_infos, new LinkedHashMap());
        if (map == null) {
            return null;
        }
        return map;
    }

    public String toString() {
        String str;
        Set<Long> setKeySet;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiChannelInfo{");
        if (getUseMultiChannel()) {
            str = "";
        } else {
            str = "useMultiChannel=false,";
        }
        sb.append(str);
        sb.append("channels=");
        Map<Long, String> channelMap = getChannelMap();
        if (channelMap != null) {
            setKeySet = channelMap.keySet();
        } else {
            setKeySet = null;
        }
        sb.append(setKeySet);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("use_multi_channel", 1, C260360A2d.LIZJ, null);
        meta_use_multi_channel = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linkmic_infos", 2, new C1607300ror(C0A2Z.LIZJ, C260390A2g.LIZJ), null);
        meta_linkmic_infos = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MultiChannelInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiChannelInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(MultiChannelInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
