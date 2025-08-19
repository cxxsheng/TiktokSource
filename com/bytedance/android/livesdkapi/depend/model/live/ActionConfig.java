package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C263670AEw;
import X.C445510HSg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PreviewExposeData.PreviewExtendArea.ActionConfig")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
@IgnoreProtoFieldCheck
/* loaded from: classes51.dex */
public final class ActionConfig extends FlexModelBase<IActionConfig> implements IActionConfig, InterfaceC2508409lX, C07WH, Parcelable {
    public static final Parcelable.Creator<ActionConfig> CREATOR = new C445510HSg(ActionConfig.class);
    public static final C263670AEw Companion = new C263670AEw();
    public static final InterfaceC21248117ym<ActionConfig> META;
    public static final InterfaceC21252217zR meta_actionPrams;
    public static final InterfaceC21252217zR meta_areaAction;

    @SerializedName("actionPrams")
    public Map<String, String> actionParam;

    @SerializedName("areaAction")
    public Integer areaAction;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionConfig(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IActionConfig
    public Map<String, String> getActionParam() {
        return (Map) getDataNode().get(meta_actionPrams, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IActionConfig
    public Integer getAreaAction() {
        return (Integer) getDataNode().get(meta_areaAction, 0);
    }

    public void setActionParam(Map<String, String> map) {
        getDataNode().set(meta_actionPrams, map);
    }

    public void setAreaAction(Integer num) {
        getDataNode().set(meta_areaAction, num);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.areaAction == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.areaAction.intValue());
        }
        parcel.writeMap(this.actionParam);
    }

    public ActionConfig() {
        super(IActionConfig.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("areaAction", 1, C260330A2a.LIZJ, null);
        meta_areaAction = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("actionPrams", 2, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_actionPrams = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ActionConfig.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.PreviewExtendArea.ActionConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(ActionConfig.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public ActionConfig(Parcel parcel) {
        Integer numValueOf;
        super(IActionConfig.class);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.areaAction = numValueOf;
        this.actionParam = parcel.readHashMap(ActionConfig.class.getClassLoader());
    }
}
