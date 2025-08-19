package com.ss.android.ugc.aweme.feed.ui.masklayer2;

import X.AbstractC1083370eBo;
import X.C07MI;
import X.C07MJ;
import X.C1092470eQU;
import X.C1092490eQW;
import X.C1092540eQb;
import X.C1092560eQd;
import X.C1092860eR7;
import X.C1092870eR8;
import X.C1621630sBy;
import X.C1803806vB;
import X.C1803906vC;
import X.C2253641D2p;
import X.InterfaceC1079200e55;
import Y.ADListenerS431S0200000_24;
import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import com.bytedance.android.live.base.model.longpresspanel.LiveLongPressItemType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.ILiveLongPressPanelService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LiveLongPressItemConverter {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(C07MI liveLongPressPanelParams, LongPressPanelParams longPressPanelParams) {
        Intrinsics.checkNotNullParameter(liveLongPressPanelParams, "liveLongPressPanelParams");
        Intrinsics.checkNotNullParameter(longPressPanelParams, "longPressPanelParams");
        ArrayList arrayList = new ArrayList();
        List<C07MJ> list = liveLongPressPanelParams.LIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C07MJ c07mj = (C07MJ) it.next();
                C1092860eR7 c1092860eR7 = new C1092860eR7();
                c1092860eR7.LIZJ = c07mj.LIZJ;
                String string = c07mj.LIZ.toString();
                Intrinsics.checkNotNullParameter(string, "<set-?>");
                c1092860eR7.LIZ = string;
                c1092860eR7.LJ = c07mj.LJFF;
                c1092860eR7.LJFF = c07mj.LJI;
                c1092860eR7.LIZLLL = c07mj.LJ;
                c1092860eR7.LIZIZ = c07mj.LIZIZ;
                c1092860eR7.LJII = c07mj.LJIIIIZZ;
                c1092860eR7.LJI = c07mj.LJII;
                c1092860eR7.LJIIIZ = c07mj.LJIIJ;
                c1092860eR7.LJIIIIZZ = c07mj.LJIIIZ;
                arrayList.add(c1092860eR7);
            }
        }
        longPressPanelParams.H = liveLongPressPanelParams.LIZIZ;
        longPressPanelParams.k = new ALambdaS497S0200000_24((Function1) longPressPanelParams.k, (Function1<? super InterfaceC1079200e55, Unit>) liveLongPressPanelParams, (C07MI) 107);
        longPressPanelParams.l = new ADListenerS431S0200000_24(longPressPanelParams.l, liveLongPressPanelParams, 3);
        longPressPanelParams.F = arrayList;
        longPressPanelParams.G = Boolean.valueOf(liveLongPressPanelParams.LJII);
    }

    public static void LIZJ(ItemIdentity item, Room room, Function0 action) {
        String string;
        String strIsEcomCart;
        String anchorId;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(action, "action");
        ILiveLongPressPanelService iLiveLongPressPanelService = (ILiveLongPressPanelService) ServiceManager.LJIIJ(ILiveLongPressPanelService.class);
        C1803906vC c1803906vCEntranceBuilder = item.entranceBuilder();
        String str = "";
        if (room == null || (string = Long.valueOf(room.getRoomId()).toString()) == null) {
            string = "";
        }
        c1803906vCEntranceBuilder.LIZ("room_id_live", string);
        if (room != null && (anchorId = room.getAnchorId()) != null) {
            str = anchorId;
        }
        c1803906vCEntranceBuilder.LIZ("anchor_id_live", str);
        if (room == null || (strIsEcomCart = room.isEcomCart()) == null) {
            strIsEcomCart = "0";
        }
        c1803906vCEntranceBuilder.LIZ("is_ecom_live", strIsEcomCart);
        if (!iLiveLongPressPanelService.needLogin(new C1803806vB(c1803906vCEntranceBuilder))) {
            action.invoke();
        }
    }

    @JvmStatic
    public static final C07MI LIZ(List<AbstractC1083370eBo> items, boolean z, Room room) {
        long roomId;
        int i;
        Intrinsics.checkNotNullParameter(items, "items");
        C07MI c07mi = new C07MI();
        for (AbstractC1083370eBo abstractC1083370eBo : items) {
            C07MJ c07mj = new C07MJ();
            if (abstractC1083370eBo instanceof C1092490eQW) {
                c07mj.LIZLLL = LiveLongPressItemType.NORMAL.getValue();
                c07mj.LIZ(((C1092490eQW) abstractC1083370eBo).c);
                abstractC1083370eBo.getClass();
                c07mj.LJIIIIZZ = new ALambdaS497S0200000_24(abstractC1083370eBo, room, 104);
                c07mj.LJIIJ = new ALambdaS908S0100000_24(abstractC1083370eBo, 485);
                c07mj.LJIIIZ = new ALambdaS855S0100000_24(abstractC1083370eBo, 551);
            } else if (abstractC1083370eBo instanceof C1092560eQd) {
                c07mj.LIZLLL = LiveLongPressItemType.NORMAL.getValue();
                C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                if (room != null) {
                    roomId = room.getRoomId();
                } else {
                    roomId = 0;
                }
                if (c2253641D2p.LJJLIIIIJ(roomId)) {
                    i = R.string.__res_0x7f1173d6;
                } else {
                    i = R.string.__res_0x7f1173d7;
                }
                c07mj.LJII = C1621630sBy.LJJIII(i);
                c07mj.LIZ(((C1092560eQd) abstractC1083370eBo).b);
                abstractC1083370eBo.getClass();
                c07mj.LJIIIIZZ = new ALambdaS908S0100000_24(abstractC1083370eBo, 486);
                c07mj.LJIIJ = new ALambdaS908S0100000_24(abstractC1083370eBo, 487);
                c07mj.LJIIIZ = new ALambdaS855S0100000_24(abstractC1083370eBo, 552);
            } else if (abstractC1083370eBo instanceof C1092470eQU) {
                c07mj.LIZLLL = LiveLongPressItemType.NORMAL.getValue();
                c07mj.LIZ(((C1092470eQU) abstractC1083370eBo).c);
                abstractC1083370eBo.getClass();
                c07mj.LJIIIIZZ = new ALambdaS497S0200000_24(abstractC1083370eBo, room, 105);
                c07mj.LJIIJ = new ALambdaS908S0100000_24(abstractC1083370eBo, 488);
                c07mj.LJIIIZ = new ALambdaS855S0100000_24(abstractC1083370eBo, 553);
            } else if (abstractC1083370eBo instanceof C1092540eQb) {
                c07mj.LIZLLL = LiveLongPressItemType.NORMAL.getValue();
                c07mj.LIZ(((C1092490eQW) abstractC1083370eBo).c);
                abstractC1083370eBo.getClass();
                c07mj.LJIIIIZZ = new ALambdaS497S0200000_24(abstractC1083370eBo, room, 106);
                c07mj.LJIIJ = new ALambdaS908S0100000_24(abstractC1083370eBo, 489);
                c07mj.LJIIIZ = new ALambdaS855S0100000_24(abstractC1083370eBo, 554);
            } else if (abstractC1083370eBo instanceof C1092870eR8) {
                abstractC1083370eBo.getClass();
                throw null;
            }
            ((ArrayList) c07mi.LIZ).add(c07mj);
        }
        c07mi.LJII = z;
        return c07mi;
    }
}
