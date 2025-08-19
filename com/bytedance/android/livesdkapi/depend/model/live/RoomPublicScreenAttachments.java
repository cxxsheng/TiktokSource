package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C263960AFz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class RoomPublicScreenAttachments implements InterfaceC2508409lX {
    public static final C263960AFz Companion = new C263960AFz();
    public static final InterfaceC21248117ym<RoomPublicScreenAttachments> META;
    public static final InterfaceC21252217zR meta_anchor_cold_message_show_opt;
    public static final InterfaceC21252217zR meta_first_message_show_opt;
    public static final InterfaceC21252217zR meta_height_setting;
    public static final InterfaceC21252217zR meta_hot_message_tray;

    @SerializedName("anchor_cold_message_show_opt")
    public int anchorColdMsgShowOpt;
    public transient FlexDataNode dataNode;

    @SerializedName("first_message_show_opt")
    public int firstMessageShowOpt;

    @SerializedName("height_setting")
    public int heightSetting;

    @SerializedName("hot_message_tray")
    public int hotMessageTray;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomPublicScreenAttachments(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final boolean enableSettingHeight() {
        if (this.heightSetting == 1) {
            return true;
        }
        return false;
    }

    public RoomPublicScreenAttachments() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final boolean canShowHotMsgTray() {
        if (this.hotMessageTray != 2) {
            return true;
        }
        return false;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("hot_message_tray", 1, c0a2z, null);
        meta_hot_message_tray = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("height_setting", 2, c0a2z, null);
        meta_height_setting = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("first_message_show_opt", 3, c0a2z, null);
        meta_first_message_show_opt = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("anchor_cold_message_show_opt", 4, c0a2z, null);
        meta_anchor_cold_message_show_opt = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomPublicScreenAttachments.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomPublicScreenAttachments");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(RoomPublicScreenAttachments.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
