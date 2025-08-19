package com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg;

import X.AnonymousClass1586;
import X.C0XF5;
import X.C205081156m;
import X.C205083156o;
import X.C849520XEd;
import X.C851220XKr;
import X.C853200XSh;
import X.C853640XTz;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import Y.AObjectS157S0100000_19;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachSideBarEntranceServiceImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public final class NoticeEntranceComponent extends BaseSideBarEntranceComponent {
    public boolean f;
    public final Lazy g;
    public final AObjectS157S0100000_19 h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIZILJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final boolean LIZIZ() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIIIZZ() {
        LJIJJLI();
        IMLog.i("Home-SideBar-NoticeEntrance component hide");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIJ() {
        LJIJJLI();
        IMLog.i("Home-SideBar-NoticeEntrance component show");
    }

    public final boolean LJIJJ() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "";
        }
        return HomeSideBarServiceProxy.INSTANCE.disableEntranceBadgeShow(strCurrentShowTab);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILL() {
        EventBusWrapper.unregister(this);
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL = LIZLLL();
        if (interfaceC829820Wa9LIZLLL != null) {
            interfaceC829820Wa9LIZLLL.LJJJJZ((InterfaceC565180LzN) this.g.getValue());
        }
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL2 = LIZLLL();
        if (interfaceC829820Wa9LIZLLL2 != null) {
            interfaceC829820Wa9LIZLLL2.LJJJJLL(this.h);
        }
        C853200XSh c853200XSh = IMsgReachSideBarEntranceService.LIZ;
        if (c853200XSh.Y()) {
            c853200XSh.LJFF((C853640XTz) this.i.getValue());
            c853200XSh.LJIIJ(hashCode());
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILJJIL() {
        IMsgReachSideBarEntranceService iMsgReachSideBarEntranceServiceLJIILIIL;
        IMLog.i("Home-SideBar-NoticeEntrance sidebar notice oncreate");
        EventBusWrapper.register(this);
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL = LIZLLL();
        if (interfaceC829820Wa9LIZLLL != null) {
            interfaceC829820Wa9LIZLLL.LJLJJLL((InterfaceC565180LzN) this.g.getValue());
        }
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL2 = LIZLLL();
        if (interfaceC829820Wa9LIZLLL2 != null) {
            interfaceC829820Wa9LIZLLL2.LJLIL(this.h);
        }
        C0XF5 c0xf5LJ = LJ();
        if (c0xf5LJ != null) {
            c0xf5LJ.LJIIIIZZ();
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMsgReachSideBarEntranceService.class, false);
        if (serviceFromMap != null) {
            iMsgReachSideBarEntranceServiceLJIILIIL = (IMsgReachSideBarEntranceService) serviceFromMap;
        } else {
            iMsgReachSideBarEntranceServiceLJIILIIL = MsgReachSideBarEntranceServiceImpl.LJIILIIL();
        }
        if (IMsgReachSideBarEntranceService.LIZ.Y()) {
            iMsgReachSideBarEntranceServiceLJIILIIL.LJI((C853640XTz) this.i.getValue());
            iMsgReachSideBarEntranceServiceLJIILIIL.LJIIIIZZ(hashCode());
        }
    }

    public final void LJIJJLI() {
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL;
        if (IMsgReachSideBarEntranceService.LIZ.Y()) {
            IMLog.i("Home-SideBar-NoticeEntrance updateUnreadCountUI block because of MsgReachLeftSideBarEnable");
            return;
        }
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL2 = LIZLLL();
        if (interfaceC829820Wa9LIZLLL2 != null && interfaceC829820Wa9LIZLLL2.LJIILIIL() && !LJIJJ()) {
            C851220XKr.LIZIZ.LJIJJ();
        }
        C851220XKr c851220XKr = C851220XKr.LIZIZ;
        Pair<Integer, Integer> pairLJIIL = c851220XKr.LJIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Home-SideBar-NoticeEntrance dot info: ");
        sb.append(pairLJIIL);
        IMLog.i(StringBuilderCache.release(sb));
        if (pairLJIIL.getFirst().intValue() == 2) {
            int iIntValue = pairLJIIL.getSecond().intValue();
            if (this.f && c851220XKr.LJIJ().getFirst().intValue() == 2) {
                iIntValue -= c851220XKr.LJIJ().getSecond().intValue();
            }
            C0XF5 c0xf5LJ = LJ();
            if (c0xf5LJ != null) {
                c0xf5LJ.updateNumberDotTips("notification_module", iIntValue, null, null, null, null, null);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Home-SideBar-NoticeEntrance show number ");
            sb2.append(iIntValue);
            IMLog.i(StringBuilderCache.release(sb2));
            return;
        }
        C0XF5 c0xf5LJ2 = LJ();
        if (c0xf5LJ2 != null) {
            c0xf5LJ2.updateNumberDotTips("notification_module", 0, null, null, null, null, null);
        }
        if (pairLJIIL.getFirst().intValue() == 1 && (((interfaceC829820Wa9LIZLLL = LIZLLL()) != null && !interfaceC829820Wa9LIZLLL.LJIILIIL()) || LJIJJ())) {
            IMLog.i("Home-SideBar-NoticeEntrance show dot");
            C0XF5 c0xf5LJ3 = LJ();
            if (c0xf5LJ3 != null) {
                c0xf5LJ3.showDotTips("notification_module", null, null, null);
                return;
            }
            return;
        }
        C0XF5 c0xf5LJ4 = LJ();
        if (c0xf5LJ4 != null) {
            c0xf5LJ4.hideDotTips("notification_module", 1);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSideBarNoticeUpdateEvent(AnonymousClass1586 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("Home-SideBar-NoticeEntrance receive count_v2 event");
        LJIJJLI();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNoticeCountClearEvent(C205081156m event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("Home-SideBar-NoticeEntrance receive clear=1 event");
        this.f = false;
        LJIJJLI();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSideBarNoticeUpdateEvent(C205083156o event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("Home-SideBar-NoticeEntrance receive long push event");
        this.f = false;
        LJIJJLI();
        C851220XKr.LIZIZ.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeEntranceComponent(C849520XEd context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 757));
        this.h = new AObjectS157S0100000_19(this, 91);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 756));
    }
}
