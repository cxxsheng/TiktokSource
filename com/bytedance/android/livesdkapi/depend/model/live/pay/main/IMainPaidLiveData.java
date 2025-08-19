package com.bytedance.android.livesdkapi.depend.model.live.pay.main;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2556109tE;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidProductData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public interface IMainPaidLiveData extends InterfaceC21248217yn<IPaidLiveData>, IPaidLiveData {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    AsyncAuthData getAsyncAuthData();

    int getDelivery();

    long getDuration();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getMaxViewDuration();

    int getPaidLiveAnchorRight();

    Map<String, C2556109tE> getPrivilegeInfo();

    PaidProductData getProductsData();

    /* renamed from: getShowDeliveryTip */
    boolean mo329getShowDeliveryTip();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    TicketData getTicketSession();

    void setAsyncAuthData(AsyncAuthData asyncAuthData);

    void setDelivery(int i);

    void setDuration(long j);

    void setMaxViewDuration(long j);

    void setPaidLiveAnchorRight(int i);

    void setPrivilegeInfo(Map<String, C2556109tE> map);

    void setProductsData(PaidProductData paidProductData);

    void setShowDeliveryTip(boolean z);

    void setTicketSession(TicketData ticketData);

    /* loaded from: classes51.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247917yk LJIIIIZZ;
        public static final C21247917yk LJIIIZ;
        public static final C21247817yj LJIIJ;

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("duration", 3, c0a2z, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("max_preview_duration", 14, c0a2z, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("ticket_session", 4, new C21247617yh("webcast.data.TicketData"), AFLambdaS301S0000000_5.get$arr$(3159));
            LIZLLL = c21247917yk3;
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("delivery", 6, c260330A2a, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("need_delivery_notice", 7, C260360A2d.LIZJ, null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("anchor_right", 8, c260330A2a, null);
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("privilege_info_map", 11, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.data.PrivilegeInfo")), AFLambdaS301S0000000_5.get$arr$(3157));
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("async_auth_data", 12, new C21247617yh("webcast.data.AsyncAuthData"), AFLambdaS301S0000000_5.get$arr$(3156));
            LJIIIIZZ = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("products_data", 13, new C21247617yh("webcast.data.ProductsData"), AFLambdaS301S0000000_5.get$arr$(3158));
            LJIIIZ = c21247917yk9;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk8, c21247917yk9, c21247917yk7};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainPaidLiveDataExtensionImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.PaidLiveData");
            ArrayList arrayList = new ArrayList();
            Class cls = new Class[]{IPaidLiveData.class}[0];
            if (cls instanceof Class) {
                arrayList.add(cls);
            }
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 9);
            LJIIJ = new C21247817yj(IMainPaidLiveDataExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
