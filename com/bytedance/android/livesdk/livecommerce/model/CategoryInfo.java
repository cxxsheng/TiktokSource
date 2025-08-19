package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C260690A3k;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.CategoryRefreshMessage.CategoryInfo")
/* loaded from: classes51.dex */
public final class CategoryInfo implements InterfaceC2508409lX {
    public static final C260690A3k Companion = new Object() { // from class: X.0A3k
    };
    public static final InterfaceC21248117ym<CategoryInfo> META;
    public static final InterfaceC21252217zR meta_category_id;
    public static final InterfaceC21252217zR meta_category_type;
    public static final InterfaceC21252217zR meta_disable_append;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_need_reload;
    public static final InterfaceC21252217zR meta_unique_index;

    @SerializedName("category_type")
    public long categoryType;
    public transient FlexDataNode dataNode;

    @SerializedName("disable_append")
    public boolean disableAppend;

    @SerializedName("category_id")
    public long id;

    @SerializedName("name")
    public String name;

    @SerializedName("need_reload")
    public boolean needReload;

    @SerializedName("unique_index")
    public String uniqueIndex;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public CategoryInfo() {
        this.uniqueIndex = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3k] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("unique_index", 1, c260390A2g, null);
        meta_unique_index = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("category_id", 3, c0a2z, null);
        meta_category_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("category_type", 4, c0a2z, null);
        meta_category_type = c21247917yk4;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("need_reload", 5, c260360A2d, null);
        meta_need_reload = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("disable_append", 6, c260360A2d, null);
        meta_disable_append = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CategoryInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.CategoryRefreshMessage.CategoryInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(CategoryInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CategoryInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.uniqueIndex = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
