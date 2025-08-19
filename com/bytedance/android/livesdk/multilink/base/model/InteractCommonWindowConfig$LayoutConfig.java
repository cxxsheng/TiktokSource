package com.bytedance.android.livesdk.multilink.base.model;

import X.C0A2N;
import X.C0A2O;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface InteractCommonWindowConfig$LayoutConfig extends FlexModel<InteractCommonWindowConfig$LayoutConfig> {
    public static final Companion Companion = Companion.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface Canvas extends FlexModel<Canvas> {
        public static final C0A2N Companion = C0A2N.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        int getHeight();

        int getWidth();

        void setHeight(int i);

        void setWidth(int i);
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface Slot extends FlexModel<Slot> {
        public static final C0A2O Companion = C0A2O.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        double getH();

        float getH(Integer num);

        boolean getNeed_UI();

        int getP();

        double getW();

        float getW(Integer num);

        double getX();

        float getX(Integer num);

        double getY();

        float getY(Integer num);

        void setH(double d);

        void setNeed_UI(boolean z);

        void setP(int i);

        void setW(double d);

        void setX(double d);

        void setY(double d);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Canvas getCanvas();

    List<Slot> getSlots();

    void setCanvas(Canvas canvas);

    void setSlots(List<Slot> list);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247817yj LIZLLL;

        static {
            C21247917yk c21247917yk = new C21247917yk("canvas", 1, new C21247617yh("webcast.api.linkmic_audience.GetLayoutConfigResponse.Canvas"), AFLambdaS301S0000000_5.get$arr$(2337));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("slots", 2, new C1607280rop(new C21247617yh("webcast.api.linkmic_audience.GetLayoutConfigResponse.Slot")), AFLambdaS301S0000000_5.get$arr$(2338));
            LIZJ = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractCommonWindowConfig_LayoutConfigFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetLayoutConfigResponse.LayoutConfig");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            LIZLLL = new C21247817yj(InteractCommonWindowConfig_LayoutConfigFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
