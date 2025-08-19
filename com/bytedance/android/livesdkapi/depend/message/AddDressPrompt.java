package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2578409wp;
import X.C260360A2d;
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
public final class AddDressPrompt implements InterfaceC2508409lX {
    public static final C2578409wp Companion = new C2578409wp();
    public static final InterfaceC21248117ym<AddDressPrompt> META;
    public static final InterfaceC21252217zR meta_add_dress_version;
    public static final InterfaceC21252217zR meta_has_add_dress;

    @SerializedName("add_dress_version")
    public Long addDressVersion;
    public transient FlexDataNode dataNode;

    @SerializedName("has_add_dress")
    public boolean hasAddDress;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public AddDressPrompt() {
        this.addDressVersion = 0L;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("has_add_dress", 1, C260360A2d.LIZJ, null);
        meta_has_add_dress = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("add_dress_version", 2, C0A2Z.LIZJ, null);
        meta_add_dress_version = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AddDressPrompt.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AddDressPrompt");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(AddDressPrompt.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddDressPrompt(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.addDressVersion = 0L;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
