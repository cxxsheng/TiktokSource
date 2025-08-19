package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C262120A8x;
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
public final class BasketballStage implements InterfaceC2508409lX {
    public static final C262120A8x Companion = new Object() { // from class: X.0A8x
    };
    public static final InterfaceC21248117ym<BasketballStage> META;
    public static final InterfaceC21252217zR meta_current_stage;
    public static final InterfaceC21252217zR meta_final_stage;

    @SerializedName("current_stage")
    public int _currentStage;

    @SerializedName("final_stage")
    public int _finalStage;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BasketballStage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final int getCurrentStage() {
        return this._currentStage;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final int getFinalStage() {
        return this._finalStage;
    }

    public final int get_currentStage() {
        return this._currentStage;
    }

    public final int get_finalStage() {
        return this._finalStage;
    }

    public final void setCurrentStage(int i) {
        this._currentStage = i;
    }

    public final void setFinalStage(int i) {
        this._finalStage = i;
    }

    public final void set_currentStage(int i) {
        this._currentStage = i;
    }

    public final void set_finalStage(int i) {
        this._finalStage = i;
    }

    public BasketballStage() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A8x] */
    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("current_stage", 1, c260330A2a, null);
        meta_current_stage = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("final_stage", 2, c260330A2a, null);
        meta_final_stage = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BasketballStage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BasketballStage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(BasketballStage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
