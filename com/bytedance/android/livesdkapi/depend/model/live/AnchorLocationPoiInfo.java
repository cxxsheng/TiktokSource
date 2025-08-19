package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C264540AIf;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class AnchorLocationPoiInfo implements InterfaceC2508409lX {
    public static final C264540AIf Companion = new C264540AIf();
    public static final InterfaceC21248117ym<AnchorLocationPoiInfo> META;
    public static final InterfaceC21252217zR meta_enabled;
    public static final InterfaceC21252217zR meta_poi_id;
    public static final InterfaceC21252217zR meta_poi_id_str;
    public static final InterfaceC21252217zR meta_text;

    @SerializedName("enabled")
    public boolean _enabled;

    @SerializedName("poi_id")
    public long _poiId;

    @SerializedName("poi_id_str")
    public String _poiIdStr;

    @SerializedName("text")
    public String _text;
    public transient FlexDataNode dataNode;

    @IgnoreProtoFieldCheck
    public boolean isLocalSet;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorLocationPoiInfo(ProtoReader reader) {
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

    public final boolean getEnabled() {
        return this._enabled;
    }

    public final long getPoiId() {
        return this._poiId;
    }

    public final String getPoiIdStr() {
        return this._poiIdStr;
    }

    public final String getText() {
        return this._text;
    }

    public final boolean get_enabled() {
        return this._enabled;
    }

    public final long get_poiId() {
        return this._poiId;
    }

    public final String get_poiIdStr() {
        return this._poiIdStr;
    }

    public final String get_text() {
        return this._text;
    }

    public final void setEnabled(boolean z) {
        this._enabled = z;
    }

    public final void setPoiId(long j) {
        this._poiId = j;
    }

    public final void setPoiIdStr(String str) {
        this._poiIdStr = str;
    }

    public final void setText(String str) {
        this._text = str;
    }

    public final void set_enabled(boolean z) {
        this._enabled = z;
    }

    public final void set_poiId(long j) {
        this._poiId = j;
    }

    public final void set_poiIdStr(String str) {
        this._poiIdStr = str;
    }

    public final void set_text(String str) {
        this._text = str;
    }

    public final boolean isLocalSet() {
        return this.isLocalSet;
    }

    public AnchorLocationPoiInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("enabled", 1, C260360A2d.LIZJ, null);
        meta_enabled = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("poi_id", 2, C0A2Z.LIZJ, null);
        meta_poi_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("poi_id_str", 3, c260390A2g, null);
        meta_poi_id_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("text", 4, c260390A2g, null);
        meta_text = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorLocationPoiInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorLocationPoiInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(AnchorLocationPoiInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorLocationPoiInfo(enabled=");
        sb.append(getEnabled());
        sb.append(", poiId=");
        sb.append(getPoiId());
        sb.append(", poiIdStr=");
        sb.append(getPoiIdStr());
        sb.append(", text=");
        sb.append(getText());
        sb.append(", isLocalSet=");
        sb.append(this.isLocalSet);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setLocalSet(boolean z) {
        this.isLocalSet = z;
    }
}
