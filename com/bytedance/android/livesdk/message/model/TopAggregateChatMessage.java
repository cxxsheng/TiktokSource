package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C21248617yr;
import X.C260390A2g;
import X.InterfaceC1587830rJS;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.TopAggregateChatMessage")
/* loaded from: classes51.dex */
public final class TopAggregateChatMessage extends BaseLiveMessage implements InterfaceC1587830rJS, InterfaceC2508409lX {
    public static final C21247717yi h;
    public boolean a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("user")
    public IBaseUser c;

    @SerializedName("public_area_common")
    public IPublicAreaCommon d;

    @SerializedName("count")
    public long e;

    @SerializedName("max_count")
    public long f;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String g;

    @Override // X.InterfaceC1587830rJS
    public final String getContent() {
        return this.g;
    }

    @Override // X.InterfaceC1587830rJS
    public final long getCount() {
        return this.e;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    @Override // X.InterfaceC1587830rJS
    public final long getMaxCount() {
        return this.f;
    }

    @Override // X.InterfaceC1587830rJS
    public final IBaseUser getUser() {
        return this.c;
    }

    @Override // X.InterfaceC1587830rJS
    public final boolean getAgree() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return this.c;
    }

    @Override // X.InterfaceC1587830rJS
    public final void LJII() {
        this.a = true;
        this.e++;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        if (this.c != null && !TextUtils.isEmpty(this.g)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        IPublicAreaCommon iPublicAreaCommon = this.d;
        if (iPublicAreaCommon == null) {
            IPublicAreaCommon iPublicAreaCommon2 = (IPublicAreaCommon) C21248617yr.LIZLLL(IPublicAreaCommon.class);
            this.d = iPublicAreaCommon2;
            return iPublicAreaCommon2;
        }
        return iPublicAreaCommon;
    }

    public TopAggregateChatMessage() {
        this.type = MessageType.LIVE_TOP_AGGREGATE_CHAT_MSG;
        this.b = new ReflectiveFlexDataNode(this);
        this.f = 999L;
        this.g = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 3, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2251));
        C21247917yk c21247917yk2 = new C21247917yk("public_area_common", 2, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2250));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("count", 4, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("max_count", 6, c0a2z, null), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2249)), c21247917yk3, c21247917yk, c21247917yk2, new C21247917yk(MiPushMessage.KEY_CONTENT, 5, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TopAggregateChatMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TopAggregateChatMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(TopAggregateChatMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TopAggregateChatMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LIVE_TOP_AGGREGATE_CHAT_MSG;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        this.f = 999L;
        this.g = "";
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
