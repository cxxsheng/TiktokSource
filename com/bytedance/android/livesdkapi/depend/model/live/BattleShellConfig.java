package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2578309wo;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.bridge.IBattleShellConfigBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.BattleShellConfig")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class BattleShellConfig extends FlexModelBase<IBattleShellConfigBridge> implements IBattleShellConfigBridge, InterfaceC2508409lX, C07WH {
    public static final C2578309wo Companion = new C2578309wo();
    public static final InterfaceC21248117ym<BattleShellConfig> META;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_shell_type;

    @SerializedName("name")
    public final String name;

    @SerializedName("shell_type")
    public final long type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BattleShellConfig(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleShellConfigBridge
    public String getName() {
        return (String) getDataNode().get(meta_name, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleShellConfigBridge
    public long getType() {
        return ((Long) getDataNode().get(meta_shell_type, 0L)).longValue();
    }

    public BattleShellConfig() {
        super(IBattleShellConfigBridge.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("shell_type", 1, C0A2Z.LIZJ, null);
        meta_shell_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, C260390A2g.LIZJ, null);
        meta_name = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BattleShellConfig.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleShellConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(BattleShellConfig.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
