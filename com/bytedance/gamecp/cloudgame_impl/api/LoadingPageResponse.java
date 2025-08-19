package com.bytedance.gamecp.cloudgame_impl.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gameplay.cloudgaming.GetLoadingPageResponse.Data")
/* loaded from: classes51.dex */
public final class LoadingPageResponse implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("guide_text_list")
    public List<String> a;

    @SerializedName("background_image_url")
    public String b;

    @SerializedName("gift_package")
    public GiftPackage c;
    public final transient ReflectiveFlexDataNode d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadingPageResponse)) {
            return false;
        }
        LoadingPageResponse loadingPageResponse = (LoadingPageResponse) obj;
        return Intrinsics.areEqual(this.a, loadingPageResponse.a) && Intrinsics.areEqual(this.b, loadingPageResponse.b) && Intrinsics.areEqual(this.c, loadingPageResponse.c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final int hashCode() {
        List<String> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        GiftPackage giftPackage = this.c;
        return iHashCode2 + (giftPackage != null ? giftPackage.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadingPageResponse(guideTextList=");
        sb.append(this.a);
        sb.append(", backGroundImageUrl=");
        sb.append(this.b);
        sb.append(", giftPackage=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public LoadingPageResponse() {
        this(null, null, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("background_image_url", 2, c260390A2g, null), new C21247917yk("gift_package", 3, new C21247617yh("webcast.gamecp.api.GiftPackage"), AFLambdaS301S0000000_5.get$arr$(3207)), new C21247917yk("guide_text_list", 1, new C1607280rop(c260390A2g), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LoadingPageResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.cloudgaming.GetLoadingPageResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(LoadingPageResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingPageResponse(ProtoReader reader) {
        this(null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public LoadingPageResponse(List<String> list, String str, GiftPackage giftPackage) {
        this.a = list;
        this.b = str;
        this.c = giftPackage;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
