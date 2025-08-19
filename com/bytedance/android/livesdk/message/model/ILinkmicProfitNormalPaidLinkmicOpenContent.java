package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicProfitNormalPaidLinkmicOpenContent extends FlexModel<ILinkmicProfitNormalPaidLinkmicOpenContent> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    INormalPaidLinkmicInfo getNormalPaidLinkmicInfo();

    int getOpenSource();

    Boolean getWaitingUserNeedLeave();

    String getWaitingUserToast();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247817yj LJFF;

        public static C21247817yj LIZ() {
            return LJFF;
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("normal_paid_linkmic_info", 1, new C21247617yh("webcast.data.NormalPaidLinkmicInfo"), AFLambdaS301S0000000_5.get$arr$(1560));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("waiting_user_need_leave", 2, C260360A2d.LIZJ, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("waiting_user_toast", 3, C260390A2g.LIZJ, null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("source", 4, C260330A2a.LIZJ, null);
            LJ = c21247917yk4;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicProfitNormalPaidLinkmicOpenContentFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicProfitNormalPaidLinkmicOpenContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            LJFF = new C21247817yj(ILinkmicProfitNormalPaidLinkmicOpenContentFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
