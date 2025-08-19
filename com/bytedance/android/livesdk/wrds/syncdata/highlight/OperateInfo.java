package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C09PY;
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
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.OperateInfo")
/* loaded from: classes51.dex */
public final class OperateInfo implements InterfaceC2508409lX {
    public static final C09PY Companion = new C09PY();
    public static final InterfaceC21248117ym<OperateInfo> META;
    public static final InterfaceC21252217zR meta_creator_open_uid;
    public static final InterfaceC21252217zR meta_creator_text;
    public static final InterfaceC21252217zR meta_creator_uid;

    @SerializedName("creator_uid")
    public Long __creator;

    @SerializedName("creator_open_uid")
    public String __creatorOpenUid;

    @SerializedName("creator_text")
    public Text _creatorText;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final Text getCreatorText() {
        return this._creatorText;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Long get__creator() {
        return this.__creator;
    }

    public final String get__creatorOpenUid() {
        return this.__creatorOpenUid;
    }

    public final Long get_creator() {
        return this.__creator;
    }

    public final String get_creatorOpenUid() {
        return this.__creatorOpenUid;
    }

    public final Text get_creatorText() {
        return this._creatorText;
    }

    public final void setCreatorText(Text text) {
        this._creatorText = text;
    }

    public final void set__creator(Long l) {
        this.__creator = l;
    }

    public final void set__creatorOpenUid(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.__creatorOpenUid = value;
    }

    public final void set_creator(Long l) {
        this.__creator = l;
    }

    public final void set_creatorText(Text text) {
        this._creatorText = text;
    }

    public OperateInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this.__creatorOpenUid = "";
    }

    public final String getCreator() {
        return UserIdCompat.Companion.userId(get_creator(), get_creatorOpenUid());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("creator_text", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2393));
        meta_creator_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("creator_uid", 2, C0A2Z.LIZJ, null);
        meta_creator_uid = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("creator_open_uid", 5000, C260390A2g.LIZJ, null);
        meta_creator_open_uid = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OperateInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.OperateInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(OperateInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OperateInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this.__creatorOpenUid = "";
        getDataNode().initWith(reader, META);
    }
}
