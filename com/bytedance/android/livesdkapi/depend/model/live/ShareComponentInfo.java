package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0ACI;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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

@ProtoMessage("webcast.data.ShareComponentInfo")
/* loaded from: classes51.dex */
public final class ShareComponentInfo implements InterfaceC2508409lX {
    public static final C0ACI Companion = new C0ACI();
    public static final InterfaceC21248117ym<ShareComponentInfo> META;
    public static final InterfaceC21252217zR meta_share_count;

    @SerializedName("share_count")
    public long _shareCount;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareComponentInfo(ProtoReader reader) {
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

    public final long getShareCount() {
        return this._shareCount;
    }

    public final long get_shareCount() {
        return this._shareCount;
    }

    public final void setShareCount(long j) {
        this._shareCount = j;
    }

    public final void set_shareCount(long j) {
        this._shareCount = j;
    }

    public ShareComponentInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("share_count", 1, C0A2Z.LIZJ, null);
        meta_share_count = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShareComponentInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShareComponentInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ShareComponentInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
