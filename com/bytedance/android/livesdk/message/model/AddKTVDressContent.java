package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2578509wq;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.AddDressPrompt;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class AddKTVDressContent implements InterfaceC2508409lX {
    public static final C2578509wq Companion = new C2578509wq();
    public static final InterfaceC21248117ym<AddKTVDressContent> META;
    public static final InterfaceC21252217zR meta_add_dress_prompt;

    @SerializedName("add_dress_prompt")
    public AddDressPrompt addDressPrompt;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddKTVDressContent(ProtoReader reader) {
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

    public static final Type meta_add_dress_prompt$_anonymous_() {
        AddDressPrompt.Companion.getClass();
        return AddDressPrompt.META;
    }

    public AddKTVDressContent() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("add_dress_prompt", 1, new C21247617yh("webcast.data.AddDressPrompt"), new AObjectS15S0000000_5(260));
        meta_add_dress_prompt = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AddKTVDressContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AddKTVDressContent");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(AddKTVDressContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
