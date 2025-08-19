package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.saleticket;

import X.AbstractC1128204Mr;
import X.C04YG;
import X.C078W;
import X.C07NN;
import X.C07NY;
import X.C07NZ;
import X.C07PA;
import X.C07U5;
import X.C0XNL;
import X.C1637570sbg;
import X.C1704906fE;
import X.C1756906nc;
import X.C1884107Jk;
import X.C1888507Lc;
import X.C1893507Na;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C929640aBr;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC1876707Go;
import X.InterfaceC1910407Tn;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ToolbarTicketSaleBehavior implements C078W {
    public final Context a;
    public final DataCenter b;
    public C1893507Na c;
    public final RoomContext d;
    public CompositeDisposable e;
    public long f;
    public View g;
    public final String h;

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final String LIZIZ() {
        if (C07NN.LIZLLL(this.b).ch()) {
            C1893507Na c1893507Na = this.c;
            if (c1893507Na != null && c1893507Na.LJ) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public final String LIZJ() {
        Long lValueOf = null;
        if (C07NN.LIZLLL(this.b).ch()) {
            TicketData ticketInfo = DataCenterExtensionsKt.room(this.b).getTicketInfo();
            if (ticketInfo != null) {
                lValueOf = Long.valueOf(ticketInfo.ticketId);
            }
            return String.valueOf(lValueOf);
        }
        C1893507Na c1893507Na = this.c;
        if (c1893507Na != null) {
            lValueOf = Long.valueOf(c1893507Na.LIZ);
        }
        return String.valueOf(lValueOf);
    }

    public final boolean LIZLLL() {
        C1893507Na c1893507Na;
        String str;
        if (!C07NN.LIZLLL(this.b).ch()) {
            String ownerUserIdString = DataCenterExtensionsKt.room(this.b).getOwnerUserIdString();
            C1893507Na c1893507Na2 = this.c;
            if (c1893507Na2 != null) {
                str = c1893507Na2.LIZIZ;
            } else {
                str = null;
            }
            return Intrinsics.areEqual(ownerUserIdString, str);
        }
        if (!C07NN.LIZLLL(this.b).Hg(PaidSceneEnum.ALL) || (c1893507Na = this.c) == null || !c1893507Na.LJ) {
            return true;
        }
        return false;
    }

    public final void LJII() {
        long id;
        String strName;
        long id2;
        String strName2;
        Object obj;
        String str;
        String str2;
        Map<String, String> map;
        String ticketCategoryLogStr;
        Map<String, String> map2;
        Map<String, String> map3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        InterfaceC1910407Tn interfaceC1910407Tn;
        PaidSceneEnum sceneEnum;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1910407Tn interfaceC1910407Tn2;
        PaidSceneViewEntry paidSceneViewEntryPv0;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        C929640aBr c929640aBr = C929640aBr.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TuplesKt.to("visible", "true");
        RoomContext roomContext = this.d;
        if (roomContext != null && (room2 = roomContext.getRoom()) != null && (value2 = room2.getValue()) != null) {
            id = value2.getId();
        } else {
            id = 0;
        }
        Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZ(id, null).Bg());
        if (entryLIZIZ != null && (interfaceC1910407Tn2 = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (paidSceneViewEntryPv0 = interfaceC1910407Tn2.Pv0()) != null) {
            strName = paidSceneViewEntryPv0.name();
        } else {
            strName = null;
        }
        RoomContext roomContext2 = this.d;
        if (roomContext2 != null && (room = roomContext2.getRoom()) != null && (value = room.getValue()) != null) {
            id2 = value.getId();
        } else {
            id2 = 0;
        }
        Map.Entry entryLIZIZ2 = KotlinUtilsKt.LIZIZ(C07NN.LIZ(id2, null).Bg());
        if (entryLIZIZ2 != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ2.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
            strName2 = sceneEnum.name();
        } else {
            strName2 = null;
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_TOOLBAR_SHOW_STATUS, linkedHashMap, null, strName, strName2, 4, null);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[14];
        pairArr[0] = TuplesKt.to("ticket_id", LIZJ());
        boolean zLIZLLL = LIZLLL();
        String str3 = ProfileManager.VERSION;
        if (!zLIZLLL) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("is_creator_anchor", obj);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1162204ZtLJI = roomContextLIZLLL.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) {
            str3 = "0";
        }
        pairArr[2] = TuplesKt.to("if_clear_mode", str3);
        pairArr[3] = TuplesKt.to("buyticket_module_form", "paidlive_live_bottom_buyticket_icon");
        pairArr[4] = TuplesKt.to("ticket_entrance", "paidlive_live_bottom_buyticket_icon");
        String str4 = "";
        if (filter == null || (map3 = filter.getMap()) == null || (str = map3.get("room_id")) == null) {
            str = "";
        }
        pairArr[5] = TuplesKt.to("from_content_id", str);
        if (filter == null || (map2 = filter.getMap()) == null || (str2 = map2.get("anchor_id")) == null) {
            str2 = "";
        }
        pairArr[6] = TuplesKt.to("from_author_id", str2);
        pairArr[7] = TuplesKt.to("from_content_type", "live");
        pairArr[8] = TuplesKt.to("is_carry_paidlive", LIZIZ());
        pairArr[9] = TuplesKt.to("paidcontent_type", "content_list");
        pairArr[10] = TuplesKt.to("paidcontent_id", "content_list");
        pairArr[11] = TuplesKt.to("paidcontent_author_id", "content_list");
        pairArr[12] = TuplesKt.to("spu_id", "content_list");
        pairArr[13] = TuplesKt.to("spu_name", "content_list");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C07NN.LIZLLL(this.b).ch()) {
            TicketData ticketInfo = DataCenterExtensionsKt.room(this.b).getTicketInfo();
            if (ticketInfo != null && (ticketCategoryLogStr = ticketInfo.getTicketCategoryLogStr()) != null) {
                str4 = ticketCategoryLogStr;
            }
            mapMutableMapOf.put("ticket_type", str4);
        }
        C1704906fE.LJI().LJJ(this.b, mapMutableMapOf);
        C07U5 c07u5Rg = C07NN.LIZLLL(this.b).rg(PaidSceneEnum.PAID_ROOM);
        if (c07u5Rg != null && (map = c07u5Rg.f1259t) != null) {
            mapMutableMapOf.putAll(map);
        }
        iLiveLoggerLIZLLL.sendLog("livesdk_paidlive_buyticket_module_show", mapMutableMapOf, Room.class, C274780Aj3.class, LiveAdLog.class);
        LJI("othershow", this.c);
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        if (!C07NN.LIZLLL(this.b).ch()) {
            return;
        }
        LJII();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarTicketSaleBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public final void LJ(Map<String, String> map) {
        Object obj;
        String str;
        String str2;
        Map<String, String> map2;
        String ticketCategoryLogStr;
        Map<String, String> map3;
        Map<String, String> map4;
        InterfaceC1162204Zt<Integer> cleanMode;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[14];
        pairArr[0] = TuplesKt.to("ticket_id", LIZJ());
        boolean zLIZLLL = LIZLLL();
        String str3 = ProfileManager.VERSION;
        if (!zLIZLLL) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("is_creator_anchor", obj);
        RoomContext roomContext = this.d;
        if (roomContext == null || (cleanMode = roomContext.getCleanMode()) == null || cleanMode.getValue().intValue() != 3) {
            str3 = "0";
        }
        pairArr[2] = TuplesKt.to("if_clear_mode", str3);
        pairArr[3] = TuplesKt.to("buyticket_module_form", "paidlive_live_bottom_buyticket_icon");
        pairArr[4] = TuplesKt.to("ticket_entrance", "paidlive_live_bottom_buyticket_icon");
        String str4 = "";
        if (filter == null || (map4 = filter.getMap()) == null || (str = map4.get("room_id")) == null) {
            str = "";
        }
        pairArr[5] = TuplesKt.to("from_content_id", str);
        if (filter == null || (map3 = filter.getMap()) == null || (str2 = map3.get("anchor_id")) == null) {
            str2 = "";
        }
        pairArr[6] = TuplesKt.to("from_author_id", str2);
        pairArr[7] = TuplesKt.to("from_content_type", "live");
        pairArr[8] = TuplesKt.to("is_carry_paidlive", LIZIZ());
        pairArr[9] = TuplesKt.to("paidcontent_type", "content_list");
        pairArr[10] = TuplesKt.to("paidcontent_id", "content_list");
        pairArr[11] = TuplesKt.to("paidcontent_author_id", "content_list");
        pairArr[12] = TuplesKt.to("spu_id", "content_list");
        pairArr[13] = TuplesKt.to("spu_name", "content_list");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C07NN.LIZLLL(this.b).ch()) {
            TicketData ticketInfo = DataCenterExtensionsKt.room(this.b).getTicketInfo();
            if (ticketInfo != null && (ticketCategoryLogStr = ticketInfo.getTicketCategoryLogStr()) != null) {
                str4 = ticketCategoryLogStr;
            }
            mapMutableMapOf.put("ticket_type", str4);
        }
        C1704906fE.LJI().LJJ(this.b, mapMutableMapOf);
        mapMutableMapOf.putAll(map);
        C07U5 c07u5Rg = C07NN.LIZLLL(this.b).rg(PaidSceneEnum.PAID_ROOM);
        if (c07u5Rg != null && (map2 = c07u5Rg.f1259t) != null) {
            mapMutableMapOf.putAll(map2);
        }
        iLiveLoggerLIZLLL.sendLog("livesdk_paidlive_buyticket_module_click", mapMutableMapOf, Room.class, C274780Aj3.class, LiveAdLog.class);
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_TOOLBAR_CLICK, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ticket_id", LIZJ())), map, null, null, 24, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(long r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.saleticket.ToolbarTicketSaleBehavior.LJFF(long):void");
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        CompositeDisposable compositeDisposable = this.e;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public ToolbarTicketSaleBehavior(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = context;
        this.b = dataCenter;
        this.d = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarTicketSaleBehavior[");
        sb.append(hashCode());
        sb.append(']');
        this.h = StringBuilderCache.release(sb);
    }

    public final void LJI(String str, C1893507Na c1893507Na) throws JSONException {
        String idStr;
        InterfaceC1162204Zt<Room> room;
        Room value;
        IUser iUserAuthor;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        String creativeId = LiveAdLog.inst().getCreativeId();
        if (creativeId != null && creativeId.length() != 0) {
            HashMap map = new HashMap();
            map.put("value", LiveAdLog.inst().getCreativeId());
            map.put("log_extra", LiveAdLog.inst().getLogExtra());
            JSONObject jSONObject = new JSONObject();
            RoomContext roomContext = this.d;
            String idString = null;
            if (roomContext != null && (room2 = roomContext.getRoom()) != null && (value2 = room2.getValue()) != null) {
                idStr = value2.getIdStr();
            } else {
                idStr = null;
            }
            jSONObject.put("room_id", idStr);
            RoomContext roomContext2 = this.d;
            if (roomContext2 != null && (room = roomContext2.getRoom()) != null && (value = room.getValue()) != null && (iUserAuthor = value.author()) != null) {
                idString = iUserAuthor.getIdString();
            }
            jSONObject.put("anchor_id", idString);
            if (c1893507Na != null) {
                jSONObject.put("ticket_session_id", c1893507Na.LIZ);
            }
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.put("refer", "ticket_icon");
            extraObtain.putAdExtra(jSONObject);
            extraObtain.putAll(map);
            iLiveDouPlusService.logEvent(true, "live_ad", str, extraObtain.map());
        }
    }

    public static void LIZ(ToolbarTicketSaleBehavior toolbarTicketSaleBehavior, View view) throws JSONException {
        String simpleName;
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI;
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI2;
        toolbarTicketSaleBehavior.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - toolbarTicketSaleBehavior.f;
        if (j >= C07NZ.LIZ.getValue().longValue()) {
            toolbarTicketSaleBehavior.f = jCurrentTimeMillis;
            if (!C07NN.LIZLLL(toolbarTicketSaleBehavior.b).ch() && !C1884107Jk.LIZJ(DataCenterExtensionsKt.room(toolbarTicketSaleBehavior.b))) {
                toolbarTicketSaleBehavior.LJFF(j);
            } else {
                ALogger.i(toolbarTicketSaleBehavior.h, "openPanelForPaidRoom");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("ticket_entrance", "paidlive_live_bottom_buyticket_icon");
                linkedHashMap.put("is_carry_paidlive", toolbarTicketSaleBehavior.LIZIZ());
                C07PA c07paLIZLLL = C07NN.LIZLLL(toolbarTicketSaleBehavior.b);
                PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_ROOM;
                if (!c07paLIZLLL.Hg(paidSceneEnum) && (((interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI()) != null && !interfaceC1876707GoLJIIJJI.LIZ(toolbarTicketSaleBehavior.b)) || ((interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI()) != null && interfaceC1876707GoLJIIJJI2.LIZ(toolbarTicketSaleBehavior.b) && !C1704906fE.LJI().LJFF(toolbarTicketSaleBehavior.b)))) {
                    C07NN.LIZLLL(toolbarTicketSaleBehavior.b).yg(paidSceneEnum, linkedHashMap, false, null);
                } else if (C1704906fE.LJI().LJFF(toolbarTicketSaleBehavior.b)) {
                    C07NN.LIZLLL(toolbarTicketSaleBehavior.b).yg(PaidSceneEnum.PAID_CAMERA, linkedHashMap, false, null);
                } else {
                    C07PA c07paLIZLLL2 = C07NN.LIZLLL(toolbarTicketSaleBehavior.b);
                    PaidSceneEnum paidSceneEnum2 = PaidSceneEnum.PAID_PRIVILEGE_CAMERA;
                    if (!c07paLIZLLL2.Hg(paidSceneEnum2)) {
                        C07PA c07paLIZLLL3 = C07NN.LIZLLL(toolbarTicketSaleBehavior.b);
                        if (!C1704906fE.LJI().LIZ(toolbarTicketSaleBehavior.b)) {
                            linkedHashMap.put("paid_live_type", "0");
                        }
                        c07paLIZLLL3.yg(paidSceneEnum2, linkedHashMap, false, null);
                    } else {
                        C1893507Na c1893507Na = toolbarTicketSaleBehavior.c;
                        if (c1893507Na != null && c1893507Na.LJ) {
                            toolbarTicketSaleBehavior.LJFF(j);
                        } else {
                            C07NN.LIZLLL(toolbarTicketSaleBehavior.b).yg(paidSceneEnum, linkedHashMap, false, null);
                        }
                    }
                }
                toolbarTicketSaleBehavior.LJ(MapsKt__MapsKt.emptyMap());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarTicketSaleBehavior.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.saleticket.ToolbarTicketSaleBehavior", "com_bytedance_android_livesdk_vscore_impl_paidlive_ablity_saleticket_ToolbarTicketSaleBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        LiveToolbarData liveToolbarData;
        List<IToolbarComponentData> toolbarDataList;
        Object next;
        IImageModel icon;
        Drawable background;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epOm1;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.e = new CompositeDisposable();
        RoomContext roomContext = this.d;
        if (roomContext != null && (interfaceC1702406epOm1 = roomContext.om1()) != null) {
            interfaceC1702406epOm1.LIZ(new ALambdaS887S0100000_3(this, 925));
        }
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        RoomContext roomContext2 = this.d;
        if (roomContext2 != null && (room = roomContext2.getRoom()) != null && (value = room.getValue()) != null && (liveToolbarData = value.toolbarData) != null && (toolbarDataList = liveToolbarData.getToolbarDataList()) != null) {
            Iterator<T> it = toolbarDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((IToolbarComponentData) next).getId() == 8) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IToolbarComponentData iToolbarComponentData = (IToolbarComponentData) next;
            if (iToolbarComponentData != null && (icon = iToolbarComponentData.getIcon()) != null) {
                View view2 = this.g;
                if (view2 != null) {
                    background = view2.getBackground();
                } else {
                    background = null;
                }
                View view3 = this.g;
                if (view3 != null) {
                    view3.setBackground(null);
                }
                C07NY c07ny = C07NY.LIZ;
                if (c07ny.getValue().booleanValue()) {
                    c07ny.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C07NY.LIZIZ);
                    sb.append("live_toolbar_ic_v2_ticketsale_static.png");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C07NY.LIZJ);
                    sb2.append("live_toolbar_ic_v2_ticketsale_static.png");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(C07NY.LIZLLL);
                    sb3.append("live_toolbar_ic_v2_ticketsale_static.png");
                    icon = IImageModel.CC.genBy("", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3)}));
                    Intrinsics.checkNotNullExpressionValue(icon, "genBy(...)");
                }
                Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(icon);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, view, NitaOptAB.OPEN_ALL), 605), new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, background, 128), 605));
            }
        }
    }
}
