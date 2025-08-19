package kotlin.jvm.internal;

import X.AbstractC269400AaN;
import X.C0C5F;
import X.C269690Aaq;
import X.C269780Aaz;
import X.C309360Bxj;
import X.C649690PTo;
import X.C650330PWa;
import X.C947450aea;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import Y.AObjectS145S0100000_5;
import android.net.Uri;
import android.os.SystemClock;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.model.live.ECCountDown;
import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.android.ec.model.live.ECElementCountDown;
import com.bytedance.android.ec.model.live.ECUICountDown;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.ToastMessageController;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.LiteInteractionPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.liteinteractonprocesser.RefreshProcessor;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.liteinteractonprocesser.RequestProcessor;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.core.strategey.KtvComponentSingleBroadcastStrategy;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.card.KtvRoomCardWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS836S0100000_5 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(C947450aea c947450aea, int i) {
        super(0);
        this.$t = i;
        this.l0 = c947450aea;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(ECCustomizedElement eCCustomizedElement, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCCustomizedElement;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(RoomContext roomContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = roomContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = ktvComponentOrderSongViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = ktvComponentAnchorLogicWidget;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        return (Fragment) aLambdaS836S0100000_5.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        return (Fragment) aLambdaS836S0100000_5.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        return new AObjectS145S0100000_5((KtvComponentSingleBroadcastStrategy) aLambdaS836S0100000_5.l0, 18);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        final KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy = (KtvComponentSingleBroadcastStrategy) aLambdaS836S0100000_5.l0;
        return new InterfaceC1698806eF() { // from class: X.0Aas
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (num == null || num.intValue() != 1) {
                    ktvComponentSingleBroadcastStrategy.c = false;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        final MultiChorusWidget multiChorusWidget = (MultiChorusWidget) aLambdaS836S0100000_5.l0;
        return new InterfaceC1698806eF() { // from class: X.0Ad8
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Map<String, C271120Ad9> map;
                Map<String, C271120Ad9> map2;
                Integer num = (Integer) obj;
                if (num != null) {
                    if (num.intValue() == 0) {
                        MultiChorusWidget multiChorusWidget2 = multiChorusWidget;
                        multiChorusWidget2.uh(multiChorusWidget2.n);
                        KtvContext.L1.getClass();
                        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
                        if (value != null) {
                            value.M61((C649690PTo) multiChorusWidget.r.getValue());
                            return;
                        }
                        return;
                    }
                    if (num.intValue() != 2) {
                        return;
                    }
                    C298690BgW.f.getClass();
                    C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
                    if (c298690BgWLIZ != null && (map2 = c298690BgWLIZ.c) != null) {
                        for (Map.Entry entry : ((LinkedHashMap) map2).entrySet()) {
                            C271170AdE.LJFF(((C271120Ad9) entry.getValue()).LIZ, ((C271120Ad9) entry.getValue()).LIZIZ, ((C271120Ad9) entry.getValue()).LIZJ);
                        }
                    }
                    C298690BgW.f.getClass();
                    C298690BgW c298690BgWLIZ2 = C271160AdD.LIZ();
                    if (c298690BgWLIZ2 != null && (map = c298690BgWLIZ2.c) != null) {
                        ((LinkedHashMap) map).clear();
                    }
                    KtvContext.L1.getClass();
                    InterfaceC649360PSh value2 = C0PWP.LJI().ol1().getValue();
                    if (value2 != null) {
                        value2.M61((C649690PTo) multiChorusWidget.r.getValue());
                    }
                    InterfaceC649360PSh value3 = C0PWP.LJI().ol1().getValue();
                    if (value3 == null) {
                        return;
                    }
                    value3.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state"), (C649690PTo) multiChorusWidget.r.getValue(), false);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        final MultiChorusWidget multiChorusWidget = (MultiChorusWidget) aLambdaS836S0100000_5.l0;
        return new C649690PTo() { // from class: X.0Ad6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> transition) {
                Intrinsics.checkNotNullParameter(transition, "transition");
                if (C271100Ad7.LIZ(transition)) {
                    STATE state = transition.LIZJ;
                    if (state instanceof C0PWB) {
                        MultiChorusWidget multiChorusWidget2 = multiChorusWidget;
                        long j = multiChorusWidget2.o;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        MultiChorusWidget multiChorusWidget3 = multiChorusWidget;
                        multiChorusWidget2.o = j + (jCurrentTimeMillis - multiChorusWidget3.p);
                        multiChorusWidget3.p = System.currentTimeMillis();
                        return;
                    }
                    if (state instanceof C0PWA) {
                        multiChorusWidget.th(((C0PVZ) state).LIZIZ(), false);
                    } else {
                        MultiChorusWidget multiChorusWidget4 = multiChorusWidget;
                        multiChorusWidget4.uh(multiChorusWidget4.n);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        new ToastMessageController((RoomContext) aLambdaS836S0100000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        final KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel = (KtvComponentOrderSongViewModel) aLambdaS836S0100000_5.l0;
        return new InterfaceC1698806eF() { // from class: X.0Abc
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 2) {
                    ktvComponentOrderSongViewModel.Px0(false);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        return new AObjectS145S0100000_5((KtvComponentOrderSongViewModel) aLambdaS836S0100000_5.l0, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        ((KtvComponentAnchorLogicWidget) aLambdaS836S0100000_5.l0).Ch();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        ((C269690Aaq) aLambdaS836S0100000_5.l0).LJ.accept(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        DataCenter dataCenter = ((KtvRoomCardWidget) aLambdaS836S0100000_5.l0).dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return new KtvGroupViewModel(dataCenter, (KtvRoomCardWidget) aLambdaS836S0100000_5.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        boolean z;
        if (((C947450aea) aLambdaS836S0100000_5.l0).LIZIZ.invoke().getOwner() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        ((KtvComponentAnchorLogicWidget) aLambdaS836S0100000_5.l0).Kg(new C269780Aaz(1, null, "webcast_open_live", null, Boolean.FALSE, "webcast_open_live", null, null, 202));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        try {
            String str = ((MiniAppEntranceCell) aLambdaS836S0100000_5.l0).h;
            if (str == null) {
                str = "";
            }
            return new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.mo.MiniAppEntranceCell$extendExtraJson$2", "inv1", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        ImageModel avatarThumbByRoomAuth;
        List<String> list;
        String str;
        Room room = ((C947450aea) aLambdaS836S0100000_5.l0).LIZIZ.invoke();
        User owner = ((C947450aea) aLambdaS836S0100000_5.l0).LIZIZ.invoke().getOwner();
        Intrinsics.checkNotNullParameter(room, "room");
        RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
        if (owner == null || (avatarThumbByRoomAuth = owner.getAvatarThumbByRoomAuth(roomAuthStatus)) == null || (list = avatarThumbByRoomAuth.mUrls) == null || (str = list.get(0)) == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        RoomViewStats viewStats;
        RoomViewStats viewStats2;
        String displayShort;
        Room room = ((C947450aea) aLambdaS836S0100000_5.l0).LIZIZ.invoke();
        Intrinsics.checkNotNullParameter(room, "room");
        if (room.getViewStats() == null || (((viewStats = room.getViewStats()) != null && viewStats.isHidden()) || (viewStats2 = room.getViewStats()) == null || (displayShort = viewStats2.getDisplayShort()) == null)) {
            return "";
        }
        return displayShort;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        ECCountDown countDown;
        ECElementCountDown elementCountDown;
        int elementType = ((ECCustomizedElement) aLambdaS836S0100000_5.l0).getElementType();
        if (elementType != 5) {
            if (elementType != 22 || (elementCountDown = ((ECCustomizedElement) aLambdaS836S0100000_5.l0).getElementCountDown()) == null) {
                return null;
            }
            countDown = elementCountDown.getCountDown();
        } else {
            countDown = ((ECCustomizedElement) aLambdaS836S0100000_5.l0).LJIIIZ;
        }
        if (countDown == null) {
            return null;
        }
        long j = 1000;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - (countDown.getServerTime() * j);
        return new ECUICountDown((countDown.getStartTime() * j) + jElapsedRealtime, (countDown.getEndTime() * j) + jElapsedRealtime);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054 A[PHI: r0
      0x0054: PHI (r0v9 java.lang.String) = (r0v8 java.lang.String), (r0v13 java.lang.String) binds: [B:27:0x004f, B:17:0x0034] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS836S0100000_5 r2) {
        /*
            java.lang.Object r0 = r2.l0
            X.0aea r0 = (X.C947450aea) r0
            kotlin.jvm.functions.Function0<? extends com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r0.LIZIZ
            java.lang.Object r2 = r0.invoke()
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r2
            if (r2 == 0) goto L52
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r2.getStreamUrl()
            if (r0 == 0) goto L52
            boolean r0 = r0.isEncryptStreamUrl()
        L18:
            java.lang.String r1 = ""
            if (r0 == 0) goto L37
            if (r2 == 0) goto L36
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r2.getStreamUrl()
            if (r0 == 0) goto L36
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData r0 = r0.getLiveCoreSDKData()
            if (r0 == 0) goto L36
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData r0 = r0.getPullData()
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.getStreamData()
            if (r0 != 0) goto L54
        L36:
            return r1
        L37:
            if (r2 == 0) goto L36
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r2.getStreamUrl()
            if (r0 == 0) goto L36
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData r0 = r0.getLiveCoreSDKData()
            if (r0 == 0) goto L36
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData r0 = r0.getPullData()
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.getStreamData()
            if (r0 != 0) goto L54
            return r1
        L52:
            r0 = 0
            goto L18
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS836S0100000_5.invoke$18(kotlin.jvm.internal.ALambdaS836S0100000_5):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        final DataCenter dataCenter = ((LiteInteractionPlugin) aLambdaS836S0100000_5.l0).b;
        List<AbstractC269400AaN> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC269400AaN[]{new RequestProcessor(((LiteInteractionPlugin) aLambdaS836S0100000_5.l0).b), new AbstractC269400AaN() { // from class: X.0AaL
            @Override // X.AbstractC269400AaN
            public final String LIZ() {
                return "ToastProcessor";
            }

            @Override // X.AbstractC269400AaN
            public final boolean LIZIZ(long j) {
                return j == 1;
            }

            @Override // X.AbstractC269400AaN
            public final void LIZJ(C269410AaO event, C2494609jJ actions, CompositeDisposable cd) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(actions, "actions");
                Intrinsics.checkNotNullParameter(cd, "cd");
                String str = actions.c;
                if (str == null) {
                    return;
                }
                ToastUtil.centerToast(str);
            }
        }, new AbstractC269400AaN(dataCenter) { // from class: X.0AaK
            public final DataCenter LIZIZ;

            @Override // X.AbstractC269400AaN
            public final String LIZ() {
                return "MobLogProcessor";
            }

            @Override // X.AbstractC269400AaN
            public final boolean LIZIZ(long j) {
                return j == 3;
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LIZIZ = dataCenter;
            }

            @Override // X.AbstractC269400AaN
            public final void LIZJ(C269410AaO event, C2494609jJ actions, CompositeDisposable cd) {
                String str;
                String string;
                String str2;
                Map<String, String> map;
                Long l;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(actions, "actions");
                Intrinsics.checkNotNullParameter(cd, "cd");
                C2454409cp c2454409cp = actions.e;
                if (c2454409cp != null && (str = c2454409cp.b) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C269390AaM c269390AaM = event.LIZ;
                    if (c269390AaM == null || (l = c269390AaM.LIZ) == null || (string = l.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put("msg_id", string);
                    if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.LIZIZ, false)) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    linkedHashMap.put("is_anchor", str2);
                    C2454409cp c2454409cp2 = actions.e;
                    if (c2454409cp2 != null && (map = c2454409cp2.c) != null) {
                        linkedHashMap.putAll(map);
                    }
                    MiddlewareLiveLogger.inst().sendLog(str, linkedHashMap, C274780Aj3.class, Room.class);
                }
            }
        }, new RefreshProcessor()});
        LiteInteractionPlugin pluginAbility = (LiteInteractionPlugin) aLambdaS836S0100000_5.l0;
        for (AbstractC269400AaN abstractC269400AaN : listListOf) {
            abstractC269400AaN.getClass();
            Intrinsics.checkNotNullParameter(pluginAbility, "pluginAbility");
            abstractC269400AaN.LIZ = pluginAbility;
        }
        return listListOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        String schema;
        List<MultiTab.TabItem> tabs = ((MultiTab) aLambdaS836S0100000_5.l0).getTabs();
        if (tabs != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : tabs) {
                MultiTab.TabItem tabItem = (MultiTab.TabItem) obj;
                String tabName = tabItem.getTabName();
                if (tabName != null && tabName.length() > 0 && (tabItem.getTabType() != 3 || ((schema = tabItem.getSchema()) != null && schema.length() > 0 && !Uri.parse(tabItem.getSchema()).isOpaque()))) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MultiTab.TabItem tabItem2 = (MultiTab.TabItem) it.next();
                if (tabItem2.getTabId() == 0 && tabItem2.getTabType() != 1) {
                    MultiTab.Companion.getClass();
                    tabItem2.setTabId(MultiTab.count.incrementAndGet());
                }
            }
            return arrayList;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS836S0100000_5 aLambdaS836S0100000_5) {
        boolean z;
        InterfaceC1702406ep<C0C5F> interfaceC1702406epEb;
        boolean z2;
        C0C5F value;
        C650330PWa c650330PWa;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value2;
        C0C5F value3;
        InterfaceC1162704Zy<String> interfaceC1162704ZyAl1;
        C650330PWa c650330PWa2 = ((KtvComponentAnchorLogicWidget) aLambdaS836S0100000_5.l0).g;
        if (c650330PWa2 != null && (interfaceC1162704ZyAl1 = c650330PWa2.al1()) != null) {
            interfaceC1162704ZyAl1.setValue("ksong_convenient");
        }
        KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget = (KtvComponentAnchorLogicWidget) aLambdaS836S0100000_5.l0;
        DataCenter dataCenter = ktvComponentAnchorLogicWidget.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        InterfaceC1591810rPs interfaceC1591810rPsLJIIL = C309360Bxj.LJIIL(ktvComponentAnchorLogicWidget, dataCenter);
        if (interfaceC1591810rPsLJIIL != null) {
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtLJJI = C309360Bxj.LJI((KtvComponentAnchorLogicWidget) aLambdaS836S0100000_5.l0).LJJI();
            if (interfaceC1162204ZtLJJI != null && interfaceC1162204ZtLJJI.getValue().intValue() == 10) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC1702406ep<C0C5F> interfaceC1702406epEb2 = interfaceC1591810rPsLJIIL.eb();
            if ((interfaceC1702406epEb2 != null && (value3 = interfaceC1702406epEb2.getValue()) != null && value3.LIZJ == 0) || ((interfaceC1702406epEb = interfaceC1591810rPsLJIIL.eb()) != null && (value = interfaceC1702406epEb.getValue()) != null && value.LIZJ == 5)) {
                z2 = true;
            } else {
                z2 = false;
            }
            KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget2 = (KtvComponentAnchorLogicWidget) aLambdaS836S0100000_5.l0;
            if (!ktvComponentAnchorLogicWidget2.o && (((c650330PWa = ktvComponentAnchorLogicWidget2.g) == null || (interfaceC1162704ZyDl1 = c650330PWa.dl1()) == null || (value2 = interfaceC1162704ZyDl1.getValue()) == null || value2.intValue() != 1) && z2 && z)) {
                ((KtvComponentAnchorLogicWidget) aLambdaS836S0100000_5.l0).Kg(new C269780Aaz(1, null, "ksong_convenient", null, Boolean.FALSE, "ksong_convenient", null, null, 202));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(C269690Aaq c269690Aaq, int i) {
        super(0);
        this.$t = i;
        this.l0 = c269690Aaq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(KtvRoomCardWidget ktvRoomCardWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = ktvRoomCardWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(MultiChorusWidget multiChorusWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = multiChorusWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(LiteInteractionPlugin liteInteractionPlugin, int i) {
        super(0);
        this.$t = i;
        this.l0 = liteInteractionPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(MiniAppEntranceCell miniAppEntranceCell, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppEntranceCell;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(MultiTab multiTab, int i) {
        super(0);
        this.$t = i;
        this.l0 = multiTab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS836S0100000_5(KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy, int i) {
        super(0);
        this.$t = i;
        this.l0 = ktvComponentSingleBroadcastStrategy;
    }
}
