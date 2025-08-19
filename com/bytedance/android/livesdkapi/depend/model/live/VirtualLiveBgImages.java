package com.bytedance.android.livesdkapi.depend.model.live;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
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
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PicoInfo.VirtualLiveBgImages")
/* loaded from: classes51.dex */
public final class VirtualLiveBgImages implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("original_image")
    public ImageModel b;

    @SerializedName("original_digest")
    public String c;

    @SerializedName("is_upright")
    public boolean d;

    @SerializedName("converted_images")
    public List<? extends ImageModel> e;

    @SerializedName("converted_list")
    public List<ConvertedImage> f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public VirtualLiveBgImages() {
        this(null, UUID.randomUUID().toString(), false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("original_image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2819));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("is_upright", 3, C260360A2d.LIZJ, null), new C21247917yk("original_digest", 2, C260390A2g.LIZJ, null), new C21247917yk("converted_images", 4, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(2817)), c21247917yk, new C21247917yk("converted_list", 5, new C1607280rop(new C21247617yh("webcast.data.PicoInfo.VirtualLiveBgImages.ConvertedImage")), AFLambdaS301S0000000_5.get$arr$(2818))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VirtualLiveBgImages.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PicoInfo.VirtualLiveBgImages");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(VirtualLiveBgImages.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VirtualLiveBgImages(ProtoReader reader) {
        this(null, UUID.randomUUID().toString(), false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    public VirtualLiveBgImages(ImageModel imageModel, String originalDigest, boolean z, List<? extends ImageModel> convertedImages, List<ConvertedImage> convertedList) {
        Intrinsics.checkNotNullParameter(originalDigest, "originalDigest");
        Intrinsics.checkNotNullParameter(convertedImages, "convertedImages");
        Intrinsics.checkNotNullParameter(convertedList, "convertedList");
        this.a = new ReflectiveFlexDataNode(this);
        this.b = imageModel;
        this.c = originalDigest;
        this.d = z;
        this.e = convertedImages;
        this.f = convertedList;
    }
}
