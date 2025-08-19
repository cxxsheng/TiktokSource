package com.bytedance.android.livesdk.message.model;

import X.C09V7;
import X.C09V8;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.ChatMatchGroupInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicChatMatchMessage")
/* loaded from: classes51.dex */
public final class LinkmicChatMatchMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("msg_type")
    public Integer b;

    @SerializedName("chat_match_user_join_content")
    public LinkmicChatMatchUserJoinContent c;

    @SerializedName("chat_match_user_leave_content")
    public LinkmicChatMatchUserLeaveContent d;

    @SerializedName("chat_match_finish_group_content")
    public C09V8 e;

    @SerializedName("chat_match_result_content")
    public LinkmicChatMatchResultContent f;

    @SerializedName("chat_match_start_count_down_content")
    public C09V7 g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    @ProtoMessage("webcast.im.LinkmicChatMatchResultContent")
    public static final class LinkmicChatMatchResultContent implements InterfaceC2508409lX {
        public static final C21247717yi c;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("group_info")
        public ChatMatchGroupInfo b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicChatMatchResultContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, c);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public LinkmicChatMatchResultContent() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("group_info", 1, new C21247617yh("webcast.data.ChatMatchGroupInfo"), AFLambdaS301S0000000_5.get$arr$(1881))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicChatMatchResultContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicChatMatchResultContent");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            c = new C21247717yi(LinkmicChatMatchResultContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.LinkmicChatMatchUserJoinContent")
    public static final class LinkmicChatMatchUserJoinContent implements InterfaceC2508409lX {
        public static final C21247717yi c;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("group_info")
        public ChatMatchGroupInfo b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicChatMatchUserJoinContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, c);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public LinkmicChatMatchUserJoinContent() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("group_info", 1, new C21247617yh("webcast.data.ChatMatchGroupInfo"), AFLambdaS301S0000000_5.get$arr$(1882))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicChatMatchUserJoinContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicChatMatchUserJoinContent");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            c = new C21247717yi(LinkmicChatMatchUserJoinContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.LinkmicChatMatchUserLeaveContent")
    public static final class LinkmicChatMatchUserLeaveContent implements InterfaceC2508409lX {
        public static final C21247717yi e;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("group_info")
        public ChatMatchGroupInfo b;

        @SerializedName("user_id")
        public String c;

        @SerializedName("device_id")
        public String d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicChatMatchUserLeaveContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, e);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public LinkmicChatMatchUserLeaveContent() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("group_info", 1, new C21247617yh("webcast.data.ChatMatchGroupInfo"), AFLambdaS301S0000000_5.get$arr$(1883));
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("device_id", 3, c260390A2g, null), new C21247917yk("user_id", 2, c260390A2g, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicChatMatchUserLeaveContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicChatMatchUserLeaveContent");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            e = new C21247717yi(LinkmicChatMatchUserLeaveContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public LinkmicChatMatchMessage() {
        this.type = MessageType.CHAT_MATCH_MESSAGE;
        this.a = new ReflectiveFlexDataNode(this);
        this.b = 0;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("chat_match_user_join_content", 21, new C21247617yh("webcast.im.LinkmicChatMatchUserJoinContent"), AFLambdaS301S0000000_5.get$arr$(1878));
        C21247917yk c21247917yk3 = new C21247917yk("chat_match_user_leave_content", 22, new C21247617yh("webcast.im.LinkmicChatMatchUserLeaveContent"), AFLambdaS301S0000000_5.get$arr$(1879));
        C21247917yk c21247917yk4 = new C21247917yk("chat_match_finish_group_content", 23, new C21247617yh("webcast.im.LinkmicChatMatchFinishGroupContent"), AFLambdaS301S0000000_5.get$arr$(1875));
        C21247917yk c21247917yk5 = new C21247917yk("chat_match_result_content", 24, new C21247617yh("webcast.im.LinkmicChatMatchResultContent"), AFLambdaS301S0000000_5.get$arr$(1876));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1880)), c21247917yk3, c21247917yk2, c21247917yk, new C21247917yk("chat_match_start_count_down_content", 25, new C21247617yh("webcast.im.LinkmicChatMatchStartCountDownContent"), AFLambdaS301S0000000_5.get$arr$(1877)), c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicChatMatchMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicChatMatchMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        h = new C21247717yi(LinkmicChatMatchMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicChatMatchMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.CHAT_MATCH_MESSAGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = 0;
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
