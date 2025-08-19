package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2511109ly;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessWaitingBattleContent;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleProcessWaitingBattleContent extends FlexModelBase<IRoomBattleProcessWaitingBattleContent> implements IRoomBattleProcessWaitingBattleContent, InterfaceC2508409lX, C07WH {
    public static final C2511109ly Companion = new C2511109ly();
    public static final InterfaceC21248117ym<RoomBattleProcessWaitingBattleContent> META;
    public static final InterfaceC21252217zR meta_select_guests_waiting_sec;
    public static final InterfaceC21252217zR meta_toast;

    @SerializedName("select_guests_waiting_sec")
    public long selectGuestsWaitingSec;

    @SerializedName("toast")
    public String toast;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleProcessWaitingBattleContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessWaitingBattleContent
    public long getSelectGuestsWaitingSec() {
        return ((Long) getDataNode().get(meta_select_guests_waiting_sec, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessWaitingBattleContent
    public String getToast() {
        return (String) getDataNode().get(meta_toast, null);
    }

    public void setSelectGuestsWaitingSec(long j) {
        getDataNode().set(meta_select_guests_waiting_sec, Long.valueOf(j));
    }

    public void setToast(String str) {
        getDataNode().set(meta_toast, str);
    }

    public RoomBattleProcessWaitingBattleContent() {
        super(IRoomBattleProcessWaitingBattleContent.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("toast", 1, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("select_guests_waiting_sec", 2, C0A2Z.LIZJ, null);
        meta_select_guests_waiting_sec = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleProcessWaitingBattleContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomBattleProcessWaitingBattleContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(RoomBattleProcessWaitingBattleContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
