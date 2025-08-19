package com.bytedance.android.livesdk.message.model;

import X.C0AE7;
import X.C0AE9;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ILiveMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ICommonCardAreaMessage extends FlexModel<ICommonCardAreaMessage>, ILiveMessage {
    public static final ActionType ActionType = ActionType.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getAction();

    BizPinArea getBizPinArea();

    C0AE9 getBottomRightCardData();

    C0AE7 getCommonCard();

    void setAction(int i);

    void setBizPinArea(BizPinArea bizPinArea);

    void setBottomRightCardData(C0AE9 c0ae9);

    void setCommonCard(C0AE7 c0ae7);

    public static final class ActionType {
        public static final /* synthetic */ ActionType LIZ = new ActionType();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247817yj LJI;

        public static C21247817yj LIZ() {
            return LJI;
        }

        static {
            C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, C260330A2a.LIZJ, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("bottom_right_card_data", 3, new C21247617yh("webcast.data.BottomRightCardArea"), AFLambdaS301S0000000_5.get$arr$(1548));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("biz_pin_area", 4, new C21247617yh("webcast.data.BizPinArea"), AFLambdaS301S0000000_5.get$arr$(1547));
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("common_card_area", 5, new C21247617yh("webcast.data.CommonCardArea"), AFLambdaS301S0000000_5.get$arr$(1550));
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1549));
            LJFF = c21247917yk5;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ICommonCardAreaMessageFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.CommonCardAreaMessage");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            LJI = new C21247817yj(ICommonCardAreaMessageFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
