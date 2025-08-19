package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2576309wU;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PreviewExposeData.GrowthTask")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GrowthTask extends FlexModelBase<IGrowthTask> implements IGrowthTask, InterfaceC2508409lX, C07WH {
    public static final C2576309wU Companion = new C2576309wU();
    public static final InterfaceC21248117ym<GrowthTask> META;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_main_text;
    public static final InterfaceC21252217zR meta_sub_text;
    public static final InterfaceC21252217zR meta_task_key;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("main_text")
    public String mainText;

    @SerializedName("sub_text")
    public String subText;

    @SerializedName("task_key")
    public String taskKey;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GrowthTask(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IGrowthTask
    public String getMainText() {
        return (String) getDataNode().get(meta_main_text, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IGrowthTask
    public String getSubText() {
        return (String) getDataNode().get(meta_sub_text, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IGrowthTask
    public String getTaskKey() {
        return (String) getDataNode().get(meta_task_key, "");
    }

    public void setExtra(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        getDataNode().set(meta_extra, map);
    }

    public void setMainText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_main_text, str);
    }

    public void setSubText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_sub_text, str);
    }

    public void setTaskKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_task_key, str);
    }

    public GrowthTask() {
        super(IGrowthTask.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IGrowthTask
    public Map<String, String> getExtra() {
        return (Map) getDataNode().get(meta_extra, MapsKt__MapsKt.emptyMap());
    }

    public final int getMaxCoins() {
        String str = getExtra().get("max_num");
        if (str == null) {
            str = "0";
        }
        return Integer.parseInt(str);
    }

    public final int getRemainActionTimes() {
        String str = getExtra().get("remain_action_times");
        if (str == null) {
            str = "0";
        }
        return Integer.parseInt(str);
    }

    public final int getStyle() {
        String str = getExtra().get("style");
        if (str == null) {
            str = ProfileManager.VERSION;
        }
        return Integer.parseInt(str);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("task_key", 1, c260390A2g, null);
        meta_task_key = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("main_text", 2, c260390A2g, null);
        meta_main_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("sub_text", 3, c260390A2g, null);
        meta_sub_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 4, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GrowthTask.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.GrowthTask");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(GrowthTask.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
