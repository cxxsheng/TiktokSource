package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2486109hw;
import X.C2486309hy;
import X.C2486609i1;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class RadioGiftCommentMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("msg_type")
    public Integer a;

    @SerializedName("meta_content")
    public C2486609i1 b;

    @SerializedName("wall_content")
    public GiftCommentWallContent c;

    @SerializedName("audit_content")
    public C2486109hw d;

    @SerializedName("comment_list_content")
    public C2486309hy e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public static final class GiftCommentWallContent implements InterfaceC2508409lX {
        public static final C21247717yi d;

        @SerializedName("exist_comment_on_wall")
        public Boolean a;

        @SerializedName(UGCMonitor.EVENT_COMMENT)
        public RadioGiftComment b;
        public final transient ReflectiveFlexDataNode c;

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.c;
        }

        public GiftCommentWallContent() {
            this.a = Boolean.FALSE;
            this.c = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("exist_comment_on_wall", 1, C260360A2d.LIZJ, null), new C21247917yk(UGCMonitor.EVENT_COMMENT, 2, new C21247617yh("webcast.data.GiftComment"), AFLambdaS301S0000000_5.get$arr$(2086))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftCommentWallContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftCommentWallContent");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            d = new C21247717yi(GiftCommentWallContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public GiftCommentWallContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.a = Boolean.FALSE;
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.c = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, d);
        }
    }

    public RadioGiftCommentMessage() {
        this.type = MessageType.GIFT_COMMENT_MESSAGE;
        this.a = 0;
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("meta_content", 50, new C21247617yh("webcast.im.GiftCommentMetaContent"), AFLambdaS301S0000000_5.get$arr$(2084));
        C21247917yk c21247917yk3 = new C21247917yk("wall_content", 51, new C21247617yh("webcast.im.GiftCommentWallContent"), AFLambdaS301S0000000_5.get$arr$(2085));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("audit_content", 52, new C21247617yh("webcast.im.GiftCommentAuditContent"), AFLambdaS301S0000000_5.get$arr$(2081)), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2083)), c21247917yk2, new C21247917yk("comment_list_content", 53, new C21247617yh("webcast.im.GiftCommentCommentListContent"), AFLambdaS301S0000000_5.get$arr$(2082)), c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RadioGiftCommentMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftCommentMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        g = new C21247717yi(RadioGiftCommentMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadioGiftCommentMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.GIFT_COMMENT_MESSAGE;
        this.a = 0;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
