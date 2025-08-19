package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2583609xf;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GroupLiveData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GroupLiveData extends FlexModelBase<IGroupLiveData> implements IGroupLiveData, InterfaceC2508409lX, C07WH {
    public static final C2583609xf Companion = new C2583609xf();
    public static final InterfaceC21248117ym<GroupLiveData> META;
    public static final InterfaceC21252217zR meta_group_live_mode;
    public static final InterfaceC21252217zR meta_is_group_live;

    @SerializedName("group_live_mode")
    public int groupLiveMode;

    @SerializedName("is_group_live")
    public int isGroupLive;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupLiveData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public final int getGroupLiveMode() {
        return ((Integer) getDataNode().get(meta_group_live_mode, 0)).intValue();
    }

    public final int isGroupLive() {
        Long l = (Long) getDataNode().get(meta_is_group_live, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    public final void setGroupLive(int i) {
        getDataNode().set(meta_is_group_live, Long.valueOf(i));
    }

    public final void setGroupLiveMode(int i) {
        getDataNode().set(meta_group_live_mode, Integer.valueOf(i));
    }

    public GroupLiveData() {
        super(IGroupLiveData.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData
    public int getCurrentGroupLiveMode() {
        return getGroupLiveMode();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData
    public int getIsGroupLive() {
        return isGroupLive();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData
    /* renamed from: isGroupLive, reason: collision with other method in class */
    public boolean mo323isGroupLive() {
        if (isGroupLive() == 1) {
            return true;
        }
        return false;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("is_group_live", 1, C0A2Z.LIZJ, null);
        meta_is_group_live = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("group_live_mode", 2, C260330A2a.LIZJ, null);
        meta_group_live_mode = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GroupLiveData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GroupLiveData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(GroupLiveData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
