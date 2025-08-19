package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2519609nL;
import X.C2565609ul;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class KtvChorusMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi j;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public long b;

    @SerializedName("chorus_midi_rank_content")
    public ChorusMidiRankContent c;

    @SerializedName("chorus_finish_content")
    public C2565609ul d;

    @SerializedName("chorus_user_changed_content")
    public ChorusUserChangedContent e;

    @SerializedName("chorus_cdn_singers_only_content")
    public ChorusCDNSingersOnlyContent f;

    @SerializedName("chorus_accompaniment_info_content")
    public ChorusAccompanimentInfoContent g;

    @SerializedName("chorus_leader_setting_content")
    public C2519609nL h;

    @SerializedName("chorus_info")
    public RTChorusInfo i;

    public final RTChorusInfo getChorusInfo() {
        return this.i;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final ChorusMidiRankContent getMidiRankContent() {
        return this.c;
    }

    public final long getMsgType() {
        return this.b;
    }

    public KtvChorusMessage() {
        this.type = MessageType.REAL_TIME_CHORUS_MESSAGE;
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("chorus_midi_rank_content", 3, new C21247617yh("webcast.im.ChorusMidiRankContent"), AFLambdaS301S0000000_5.get$arr$(1616));
        C21247917yk c21247917yk3 = new C21247917yk("chorus_finish_content", 4, new C21247617yh("webcast.im.ChorusFinishContent"), AFLambdaS301S0000000_5.get$arr$(1613));
        C21247917yk c21247917yk4 = new C21247917yk("chorus_user_changed_content", 5, new C21247617yh("webcast.im.ChorusUserChangedContent"), AFLambdaS301S0000000_5.get$arr$(1617));
        C21247917yk c21247917yk5 = new C21247917yk("chorus_cdn_singers_only_content", 6, new C21247617yh("webcast.im.ChorusCDNSingersOnlyContent"), AFLambdaS301S0000000_5.get$arr$(1612));
        C21247917yk c21247917yk6 = new C21247917yk("chorus_accompaniment_info_content", 7, new C21247617yh("webcast.im.ChorusAccompanimentInfoContent"), AFLambdaS301S0000000_5.get$arr$(1611));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("chorus_leader_setting_content", 8, new C21247617yh("webcast.im.ChorusLeaderSettingContent"), AFLambdaS301S0000000_5.get$arr$(1615)), c21247917yk3, c21247917yk6, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1618)), c21247917yk4, c21247917yk, new C21247917yk("chorus_info", 101, new C21247617yh("webcast.data.RealTimeChorusInfo"), AFLambdaS301S0000000_5.get$arr$(1614)), c21247917yk5, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvChorusMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvChorusMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        j = new C21247717yi(KtvChorusMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvChorusMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.REAL_TIME_CHORUS_MESSAGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }
}
