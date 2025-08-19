package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C263680AEx;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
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

@ProtoMessage("webcast.data.EmojiDetail")
/* loaded from: classes51.dex */
public final class EmojiDetail implements InterfaceC2508409lX {
    public static final C263680AEx Companion = new C263680AEx();
    public static final InterfaceC21248117ym<EmojiDetail> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_id;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public ImageModel _content;

    @SerializedName("id")
    public long _id;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiDetail(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final ImageModel getContent() {
        return this._content;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final long getId() {
        return this._id;
    }

    public final ImageModel get_content() {
        return this._content;
    }

    public final long get_id() {
        return this._id;
    }

    public final void setContent(ImageModel imageModel) {
        this._content = imageModel;
    }

    public final void setId(long j) {
        this._id = j;
    }

    public final void set_content(ImageModel imageModel) {
        this._content = imageModel;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public EmojiDetail() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("id", 1, C0A2Z.LIZJ, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2545));
        meta_content = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EmojiDetail.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EmojiDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(EmojiDetail.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
