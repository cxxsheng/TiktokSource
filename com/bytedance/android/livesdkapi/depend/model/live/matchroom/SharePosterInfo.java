package com.bytedance.android.livesdkapi.depend.model.live.matchroom;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2508909lc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class SharePosterInfo implements InterfaceC2508409lX {
    public static final C2508909lc Companion = new C2508909lc();
    public static final InterfaceC21248117ym<SharePosterInfo> META;
    public static final InterfaceC21252217zR meta_data;

    @SerializedName("data")
    public PosterData _posterData;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharePosterInfo(ProtoReader reader) {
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

    public final PosterData getPosterData() {
        return this._posterData;
    }

    public final PosterData get_posterData() {
        return this._posterData;
    }

    public final void setPosterData(PosterData posterData) {
        this._posterData = posterData;
    }

    public final void set_posterData(PosterData posterData) {
        this._posterData = posterData;
    }

    public static final class PosterData implements InterfaceC2508409lX {
        public static final C21247717yi d;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("poster")
        public List<? extends IImageModel> b;

        @SerializedName("decorator")
        public List<? extends IImageModel> c;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public PosterData(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, d);
            if (this.b == null) {
                this.b = new ArrayList();
            }
            if (this.c == null) {
                this.c = new ArrayList();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public PosterData() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("decorator", 2, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(3094)), new C21247917yk("poster", 1, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(3095))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PosterData.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.SharePosterInfo.PosterData");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            d = new C21247717yi(PosterData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public SharePosterInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("data", 1, new C21247617yh("webcast.data.SharePosterInfo.PosterData"), AFLambdaS301S0000000_5.get$arr$(3093));
        meta_data = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SharePosterInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SharePosterInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(SharePosterInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
