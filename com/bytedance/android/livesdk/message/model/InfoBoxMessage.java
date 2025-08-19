package com.bytedance.android.livesdk.message.model;

import X.C09OO;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.InfoBoxMessage")
/* loaded from: classes51.dex */
public final class InfoBoxMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C09OO Companion = new C09OO();
    public static final InterfaceC21248117ym<InfoBoxMessage> META;
    public static final InterfaceC21252217zR meta_background;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_delay;
    public static final InterfaceC21252217zR meta_drag_type;
    public static final InterfaceC21252217zR meta_fold_title;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_sub_scene;
    public static final InterfaceC21252217zR meta_title;

    @SerializedName("msg_type")
    public Long action;

    @SerializedName("background")
    public InfoBoxBackGroundImMessage background;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public Text content;
    public transient FlexDataNode dataNode;

    @SerializedName("delay")
    public Long delay;

    @SerializedName("drag_type")
    public Long dragType;

    @SerializedName("fold_title")
    public Text foldTitle;

    @SerializedName(Scene.SCENE_SERVICE)
    public Long scene;

    @SerializedName("sub_scene")
    public String subScene;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public Text title;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public InfoBoxMessage() {
        this.type = MessageType.INFO_BOX_MESSAGE;
        this.scene = 0L;
        this.subScene = "";
        this.action = 0L;
        this.delay = 0L;
        this.dragType = 0L;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 2, c0a2z, null);
        meta_scene = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sub_scene", 3, C260390A2g.LIZJ, null);
        meta_sub_scene = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("msg_type", 4, c0a2z, null);
        meta_msg_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("delay", 5, c0a2z, null);
        meta_delay = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_TITLE, 6, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1575));
        meta_title = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("fold_title", 7, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1574));
        meta_fold_title = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_CONTENT, 8, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1573));
        meta_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("drag_type", 9, c0a2z, null);
        meta_drag_type = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("background", 10, new C21247617yh("webcast.im.InfoBoxMessageBackGround"), AFLambdaS301S0000000_5.get$arr$(1571));
        meta_background = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1572));
        meta_common = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk10, c21247917yk9, c21247917yk6, c21247917yk8, c21247917yk3, c21247917yk5, c21247917yk7, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InfoBoxMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InfoBoxMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(InfoBoxMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfoBoxMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.INFO_BOX_MESSAGE;
        this.scene = 0L;
        this.subScene = "";
        this.action = 0L;
        this.delay = 0L;
        this.dragType = 0L;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
