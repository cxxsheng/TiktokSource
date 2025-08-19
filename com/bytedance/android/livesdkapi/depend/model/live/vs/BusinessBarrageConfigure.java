package com.bytedance.android.livesdkapi.depend.model.live.vs;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.graphics.Bitmap;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class BusinessBarrageConfigure implements InterfaceC2508409lX {
    public static final C21247717yi p;
    public Bitmap a;
    public boolean b;
    public Bitmap c;
    public boolean d;
    public Bitmap e;
    public boolean f;
    public final transient ReflectiveFlexDataNode g;

    @SerializedName("Logo")
    public IImageModel h;

    @SerializedName("Text")
    public String i;

    @SerializedName("AtomsBGColor")
    public String j;

    @SerializedName("AtomsFrame")
    public String k;

    @SerializedName("AtomsText")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("Image")
    public IImageModel f6982m;

    @SerializedName("schema")
    public String n;

    @SerializedName("jump_icon")
    public IImageModel o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BusinessBarrageConfigure(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, p);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public final IImageModel getJumpIcon() {
        return this.o;
    }

    public final String getSchema() {
        return this.n;
    }

    public final Bitmap getJumpIconBitmap() {
        return this.e;
    }

    public final boolean isJumpIconReady() {
        return this.f;
    }

    public BusinessBarrageConfigure() {
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("Logo", 1, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(427));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("Text", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("AtomsBGColor", 3, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("schema", 7, c260390A2g, null), new C21247917yk("AtomsFrame", 4, c260390A2g, null), new C21247917yk("AtomsText", 5, c260390A2g, null), c21247917yk2, c21247917yk3, new C21247917yk("jump_icon", 8, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(428)), new C21247917yk("Image", 6, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(426)), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BusinessBarrageConfigure.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BarrageConfigure");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        p = new C21247717yi(BusinessBarrageConfigure.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setJumpIconBitmap(Bitmap bitmap) {
        this.e = bitmap;
    }

    public final void setJumpIconReady(boolean z) {
        this.f = z;
    }
}
