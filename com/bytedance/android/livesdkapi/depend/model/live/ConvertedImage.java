package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PicoInfo.VirtualLiveBgImages.ConvertedImage")
/* loaded from: classes51.dex */
public final class ConvertedImage implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public String a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("quality")
    public int c;

    @SerializedName("image")
    public ImageModel d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public ConvertedImage() {
        this(-1, null, "");
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2532)), new C21247917yk("quality", 1, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ConvertedImage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PicoInfo.VirtualLiveBgImages.ConvertedImage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        e = new C21247717yi(ConvertedImage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConvertedImage(ProtoReader reader) {
        this(-1, null, "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public ConvertedImage(int i, ImageModel imageModel, String localPath) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        this.a = localPath;
        this.b = new ReflectiveFlexDataNode(this);
        this.c = i;
        this.d = imageModel;
    }
}
