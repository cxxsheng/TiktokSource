package com.ss.android.ugc.aweme.im.sdk.utils.report;

import X.AbstractC1859050yMu;
import X.AbstractC1859570yNk;
import X.AbstractC1859580yNl;
import X.C1723450uqC;
import X.C1738740vEr;
import X.C1740710vI2;
import X.C1754790vek;
import X.C1849320y7D;
import X.C1861740yRF;
import X.C1861990yRe;
import X.C1866710yZG;
import X.C1867080yZr;
import X.C20433614qh;
import X.InterfaceC1738710vEo;
import X.InterfaceC1867210ya4;
import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUIApi;
import com.ss.android.ugc.aweme.im.sdk.setting.UnreadCountReportDetailSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RedPointReporter implements WeakHandler.IHandler, InterfaceC1738710vEo {
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static int j;
    public static int k;
    public static final RedPointReporter a = new RedPointReporter();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(729));
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static final AtomicBoolean g = new AtomicBoolean(false);
    public static final AtomicBoolean h = new AtomicBoolean(true);
    public static final ConcurrentHashMap<String, C1738740vEr> i = new ConcurrentHashMap<>();

    public static void LJ() {
        if (e) {
            return;
        }
        e = true;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("im_red_point_check_type", "type_red_point_check");
        C1866710yZG.LJFF("im_red_point_check_error", c1849320y7D.builder());
    }

    public static boolean LIZ() {
        Collection<C1738740vEr> collectionValues = i.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C1738740vEr c1738740vEr : collectionValues) {
            if (Intrinsics.areEqual(c1738740vEr.LIZLLL, Boolean.FALSE)) {
                IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_allSessionBind not all session bind, skip check", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("info", c1738740vEr.toString())));
                return false;
            }
        }
        return true;
    }

    public final void LIZLLL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_removeSessionCount", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sessionId", String.valueOf(sessionId))));
        List<InterfaceC1867210ya4> list = C1867080yZr.LIZ;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C1867080yZr.LIZIZ;
        if (concurrentHashMap.containsKey(sessionId)) {
            concurrentHashMap.remove(sessionId);
        }
        i.remove(sessionId);
        LJII("removeSessionCount");
        PlatformAbility.LIZIZ.getAwemeMain().c1();
    }

    public static int LIZIZ(List list) {
        int iIntValue;
        Collection<C1738740vEr> collectionValues = i.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            C1738740vEr c1738740vEr = (C1738740vEr) obj;
            if (Intrinsics.areEqual(c1738740vEr.LIZLLL, Boolean.TRUE) && (list == null || list.isEmpty() || list.contains(c1738740vEr.LIZ))) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Integer num = ((C1738740vEr) it.next()).LIZIZ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            i2 += iIntValue;
        }
        return i2;
    }

    public static int LIZJ(List list) {
        int iIntValue;
        Collection<C1738740vEr> collectionValues = i.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            C1738740vEr c1738740vEr = (C1738740vEr) obj;
            if (Intrinsics.areEqual(c1738740vEr.LIZLLL, Boolean.TRUE) && (list == null || list.isEmpty() || list.contains(c1738740vEr.LIZ))) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Integer num = ((C1738740vEr) it.next()).LIZJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            i2 += iIntValue;
        }
        return Math.min(i2, 99);
    }

    public final void LJII(String str) {
        if (!g.get()) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_startCheckUnread cancel:not init", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from", str)));
            return;
        }
        if (c) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_startCheckUnread cancel: hasReport", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from", str)));
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_startCheckUnread begin delay 5000", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from", str)));
        Lazy lazy = b;
        QmiHandler.removeMessages2((Handler) lazy.getValue(), 2);
        ((Handler) lazy.getValue()).sendEmptyMessageDelayed(2, 5000L);
    }

    @Override // X.InterfaceC1738710vEo
    public final void refreshUnReadCount(int i2) {
        if (i2 == k) {
            return;
        }
        k = i2;
        j = Math.min(i2, 99);
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_refreshUnReadCount", MapsKt__MapsKt.mapOf(TuplesKt.to("bottomShowCount", Integer.valueOf(j)), TuplesKt.to("bottomRealCount", Integer.valueOf(k))));
        LJII("refreshUnReadCount");
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        boolean z;
        C1861740yRF c1861740yRFLIZ;
        if (message == null) {
            return;
        }
        int i2 = message.what;
        if (i2 != 1) {
            if (i2 != 2 || !h.get()) {
                return;
            }
            C1861740yRF c1861740yRFLIZ2 = null;
            if (!f.get()) {
                int iLIZJ = LIZJ(null);
                if (j < iLIZJ) {
                    List<InterfaceC1867210ya4> list = C1867080yZr.LIZ;
                    if (((Boolean) UnreadCountReportDetailSetting.LIZ.getValue()).booleanValue()) {
                        c1861740yRFLIZ2 = C1867080yZr.LIZ(false);
                    }
                    LJ();
                    LJI(1, c1861740yRFLIZ2);
                    LJFF(1, c1861740yRFLIZ2);
                    return;
                }
                IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_checkUnRead notLoadAll check noError1", MapsKt__MapsKt.mapOf(TuplesKt.to("bottomShowCount", Integer.valueOf(j)), TuplesKt.to("bottomRealCount", Integer.valueOf(k)), TuplesKt.to("listShowCount", Integer.valueOf(iLIZJ))));
                return;
            }
            LJ();
            if (!LIZ()) {
                return;
            }
            int iLIZJ2 = LIZJ(null);
            if (iLIZJ2 != j) {
                List<InterfaceC1867210ya4> list2 = C1867080yZr.LIZ;
                if (((Boolean) UnreadCountReportDetailSetting.LIZ.getValue()).booleanValue()) {
                    c1861740yRFLIZ = C1867080yZr.LIZ(true);
                } else {
                    c1861740yRFLIZ = null;
                }
                LJI(2, c1861740yRFLIZ);
                z = false;
            } else {
                z = true;
            }
            int iLIZIZ = LIZIZ(null);
            if (iLIZIZ != k) {
                List<InterfaceC1867210ya4> list3 = C1867080yZr.LIZ;
                if (((Boolean) UnreadCountReportDetailSetting.LIZ.getValue()).booleanValue()) {
                    c1861740yRFLIZ2 = C1867080yZr.LIZ(true);
                }
                LJFF(2, c1861740yRFLIZ2);
                return;
            }
            if (z) {
                IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_checkUnRead loadAll check noError2", MapsKt__MapsKt.mapOf(TuplesKt.to("bottomShowCount", Integer.valueOf(j)), TuplesKt.to("bottomRealCount", Integer.valueOf(k)), TuplesKt.to("listShowCount", Integer.valueOf(iLIZJ2)), TuplesKt.to("listRealCount", Integer.valueOf(iLIZIZ))));
                return;
            }
            return;
        }
        g.set(true);
        LJII("MESSAGE_INIT_CHECKER");
    }

    public static void LJFF(int i2, C1861740yRF c1861740yRF) {
        List<String> sessionIdList;
        String str;
        String str2;
        Integer num;
        String string;
        SessionListUIApi sessionListUIApi;
        if (d) {
            return;
        }
        d = true;
        Activity activityLJ = C1740710vI2.LJ();
        String string2 = null;
        if (activityLJ != null && (sessionListUIApi = (SessionListUIApi) RipsDslKt.getRipsService(activityLJ, SessionListUIApi.class, RipsScene.SessionList)) != null) {
            sessionIdList = sessionListUIApi.getSessionIdList();
        } else {
            sessionIdList = null;
        }
        int iLIZIZ = LIZIZ(sessionIdList);
        if (iLIZIZ == k) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("im_red_point_check_type", "type_red_point_error");
        c1849320y7D.LJIL(i2, MiPushCommandMessage.KEY_REASON);
        c1849320y7D.LJIL(k, "bottom_tab_show_unread_count");
        c1849320y7D.LJIL(2, "unread_count_error_type");
        c1849320y7D.LJJIFFI("is_rips", ProfileManager.VERSION);
        c1849320y7D.LJIL(iLIZIZ, "message_list_show_unread_count");
        if (c1861740yRF == null || (str = c1861740yRF.LIZ) == null) {
            str = "none";
        }
        c1849320y7D.LJJIFFI("module", str);
        String str3 = "";
        if (c1861740yRF == null || (str2 = c1861740yRF.LIZLLL) == null) {
            str2 = "";
        }
        c1849320y7D.LJJIFFI("groups", str2);
        if (c1861740yRF != null && (string = c1861740yRF.toString()) != null) {
            str3 = string;
        }
        c1849320y7D.LJJIFFI("detail", str3);
        c1849320y7D.LJI(Boolean.valueOf(ActivityStack.isAppBackGround()), "is_background");
        C1866710yZG.LJFF("im_red_point_check_2", c1849320y7D.builder());
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("mHasLoadAll", String.valueOf(f.get()));
        pairArr[1] = TuplesKt.to("isBackground", Boolean.valueOf(ActivityStack.isAppBackGround()));
        pairArr[2] = TuplesKt.to("bottomRealCount", String.valueOf(k));
        pairArr[3] = TuplesKt.to("listUnreadCount", String.valueOf(iLIZIZ));
        Collection<C1738740vEr> collectionValues = i.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            C1738740vEr c1738740vEr = (C1738740vEr) obj;
            Integer num2 = c1738740vEr.LIZJ;
            if (num2 == null || num2.intValue() != 0 || (num = c1738740vEr.LIZIZ) == null || num.intValue() != 0) {
                arrayList.add(obj);
            }
        }
        pairArr[4] = TuplesKt.to("sessions", String.valueOf(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS394S0000000_36.get$arr$(142), 30, null)));
        if (c1861740yRF != null) {
            string2 = c1861740yRF.toString();
        }
        pairArr[5] = TuplesKt.to("moduleInfo", String.valueOf(string2));
        IMLog2.LJIIJ(iMModuleTag, "RedPointReporter_reportCountErrorByReal 真实未读数不一致", MapsKt__MapsKt.mapOf(pairArr));
    }

    public static void LJI(int i2, C1861740yRF c1861740yRF) {
        List<String> sessionIdList;
        String str;
        String str2;
        String string;
        Integer num;
        String string2;
        SessionListUIApi sessionListUIApi;
        c = true;
        Activity activityLJ = C1740710vI2.LJ();
        String string3 = null;
        if (activityLJ != null && (sessionListUIApi = (SessionListUIApi) RipsDslKt.getRipsService(activityLJ, SessionListUIApi.class, RipsScene.SessionList)) != null) {
            sessionIdList = sessionListUIApi.getSessionIdList();
        } else {
            sessionIdList = null;
        }
        int iLIZJ = LIZJ(sessionIdList);
        int iD0 = PlatformAbility.LIZIZ.getAwemeMain().D0();
        if (iLIZJ != j && iLIZJ != iD0) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("im_red_point_check_type", "type_red_point_error");
            c1849320y7D.LJIL(i2, MiPushCommandMessage.KEY_REASON);
            c1849320y7D.LJIL(j, "bottom_tab_show_unread_count");
            c1849320y7D.LJIL(1, "unread_count_error_type");
            c1849320y7D.LJJIFFI("is_rips", ProfileManager.VERSION);
            c1849320y7D.LJI(Boolean.valueOf(ActivityStack.isAppBackGround()), "is_background");
            c1849320y7D.LJIL(iLIZJ, "message_list_show_unread_count");
            if (c1861740yRF == null || (str = c1861740yRF.LIZ) == null) {
                str = "none";
            }
            c1849320y7D.LJJIFFI("module", str);
            String str3 = "";
            if (c1861740yRF == null || (str2 = c1861740yRF.LIZLLL) == null) {
                str2 = "";
            }
            c1849320y7D.LJJIFFI("groups", str2);
            if (c1861740yRF != null && (string2 = c1861740yRF.toString()) != null) {
                str3 = string2;
            }
            c1849320y7D.LJJIFFI("detail", str3);
            C1866710yZG.LJFF("im_red_point_check_2", c1849320y7D.builder());
            NoticeManager.LIZJ().printAllUnreadInfo();
            C1861990yRe c1861990yReLJFF = C1861990yRe.LJFF();
            c1861990yReLJFF.getClass();
            HashMap map = new HashMap();
            map.put("mUnreadCount", Integer.valueOf(c1861990yReLJFF.LIZ));
            map.put("mConsultBoxUnreadCount", Integer.valueOf(c1861990yReLJFF.LIZJ));
            map.put("mStaffBoxUnreadCount", Integer.valueOf(c1861990yReLJFF.LIZLLL));
            map.put("mBusinessUnreadCount", Integer.valueOf(c1861990yReLJFF.LJI));
            map.put("mWorkBenchUnreadCount", Integer.valueOf(c1861990yReLJFF.LJ));
            map.put("mUnReadDmLikeDotShow", Boolean.valueOf(c1861990yReLJFF.LIZIZ));
            IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
            IMLog2.LJIIJ(iMModuleTag, "IMSessionUnreadManager_printAllUnreadInfo", map);
            C1723450uqC.LIZ().getClass();
            C20433614qh.LJ().printAllUnreadInfo();
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("mHasLoadAll", String.valueOf(f.get()));
            pairArr[1] = TuplesKt.to("bottomShowCount", String.valueOf(j));
            pairArr[2] = TuplesKt.to("bottomShowCountFromView", String.valueOf(iD0));
            pairArr[3] = TuplesKt.to("isBackground", Boolean.valueOf(ActivityStack.isAppBackGround()));
            pairArr[4] = TuplesKt.to("listUnreadCount", String.valueOf(iLIZJ));
            Collection<C1738740vEr> collectionValues = i.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                C1738740vEr c1738740vEr = (C1738740vEr) obj;
                Integer num2 = c1738740vEr.LIZJ;
                if (num2 == null || num2.intValue() != 0 || (num = c1738740vEr.LIZIZ) == null || num.intValue() != 0) {
                    arrayList.add(obj);
                }
            }
            pairArr[5] = TuplesKt.to("sessions", String.valueOf(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS394S0000000_36.get$arr$(143), 30, null)));
            if (c1861740yRF != null) {
                string = c1861740yRF.toString();
            } else {
                string = null;
            }
            pairArr[6] = TuplesKt.to("moduleInfo", String.valueOf(string));
            if (sessionIdList != null) {
                string3 = sessionIdList.toString();
            }
            pairArr[7] = TuplesKt.to("sessionIdsFromView", String.valueOf(string3));
            IMLog2.LJIIJ(iMModuleTag, "RedPointReporter_reportCountErrorByShow 显示未读数不一致", MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    public final void LJIIIIZZ(AbstractC1859050yMu session, int i2) {
        Integer numValueOf;
        C1738740vEr c1738740vEr;
        Integer num;
        C1738740vEr c1738740vEr2;
        Intrinsics.checkNotNullParameter(session, "session");
        List listMutableListOf = null;
        if (session.LJJ() == 1 && (session instanceof C1754790vek)) {
            IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("session ");
            sb.append(session.LJIIZILJ());
            sb.append(" is stranger_session, return");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        ConcurrentHashMap<String, C1738740vEr> concurrentHashMap = i;
        if (concurrentHashMap.get(session.LJIIZILJ()) != null && (c1738740vEr = concurrentHashMap.get(session.LJIIZILJ())) != null && (num = c1738740vEr.LIZIZ) != null && i2 == num.intValue() && (c1738740vEr2 = concurrentHashMap.get(session.LJIIZILJ())) != null && Intrinsics.areEqual(Boolean.TRUE, c1738740vEr2.LIZLLL)) {
            return;
        }
        if (session instanceof AbstractC1859570yNk) {
            numValueOf = ((AbstractC1859570yNk) session).LJJJJZ();
        } else if (session instanceof AbstractC1859580yNl) {
            numValueOf = Integer.valueOf(((AbstractC1859580yNl) session).LJJJJZI());
        } else {
            numValueOf = null;
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_updateSessionCount2", MapsKt__MapsKt.mapOf(TuplesKt.to("sessionId", String.valueOf(session.LJIIZILJ())), TuplesKt.to("count", String.valueOf(i2)), TuplesKt.to("bind", String.valueOf(true)), TuplesKt.to("group", numValueOf)));
            String strLJIIZILJ = session.LJIIZILJ();
            String strLJIIZILJ2 = session.LJIIZILJ();
            Intrinsics.checkNotNullExpressionValue(strLJIIZILJ2, "getSessionID(...)");
            concurrentHashMap.put(strLJIIZILJ, new C1738740vEr(strLJIIZILJ2, Integer.valueOf(i2), Integer.valueOf(Math.min(i2, 99)), Boolean.TRUE, listMutableListOf, 16));
            LJII("updateSessionCount");
            PlatformAbility.LIZIZ.getAwemeMain().c1();
        }
        if (numValueOf != null && numValueOf.intValue() != 0) {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(numValueOf);
        }
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_updateSessionCount2", MapsKt__MapsKt.mapOf(TuplesKt.to("sessionId", String.valueOf(session.LJIIZILJ())), TuplesKt.to("count", String.valueOf(i2)), TuplesKt.to("bind", String.valueOf(true)), TuplesKt.to("group", numValueOf)));
        String strLJIIZILJ3 = session.LJIIZILJ();
        String strLJIIZILJ22 = session.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ22, "getSessionID(...)");
        concurrentHashMap.put(strLJIIZILJ3, new C1738740vEr(strLJIIZILJ22, Integer.valueOf(i2), Integer.valueOf(Math.min(i2, 99)), Boolean.TRUE, listMutableListOf, 16));
        LJII("updateSessionCount");
        PlatformAbility.LIZIZ.getAwemeMain().c1();
    }

    public final void LJIIIZ(String sessionId, int i2, boolean z, int i3, Integer num) {
        List listMutableListOf;
        C1738740vEr c1738740vEr;
        Integer num2;
        C1738740vEr c1738740vEr2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (num != null && num.intValue() != 0) {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(num);
        } else {
            listMutableListOf = null;
        }
        C1867080yZr.LIZJ(i2, i3, sessionId, z, listMutableListOf);
        ConcurrentHashMap<String, C1738740vEr> concurrentHashMap = i;
        if (concurrentHashMap.get(sessionId) != null && (c1738740vEr = concurrentHashMap.get(sessionId)) != null && (num2 = c1738740vEr.LIZIZ) != null && i2 == num2.intValue() && (c1738740vEr2 = concurrentHashMap.get(sessionId)) != null && Intrinsics.areEqual(Boolean.valueOf(z), c1738740vEr2.LIZLLL)) {
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_updateSessionCount3", MapsKt__MapsKt.mapOf(TuplesKt.to("sessionId", sessionId), TuplesKt.to("count", String.valueOf(i2)), TuplesKt.to("bind", String.valueOf(z)), TuplesKt.to("sessionType", Integer.valueOf(i3)), TuplesKt.to("group", num)));
        concurrentHashMap.put(sessionId, new C1738740vEr(sessionId, Integer.valueOf(i2), Integer.valueOf(Math.min(i2, 99)), Boolean.valueOf(z), i3, (List<Integer>) listMutableListOf));
        if (z) {
            LJII("updateSessionCountRips");
            PlatformAbility.LIZIZ.getAwemeMain().c1();
        }
    }
}
