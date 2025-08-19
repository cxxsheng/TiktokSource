package com.ss.android.ugc.aweme.feed.api;

import X.C013B;
import X.C018Z;
import X.C1023330ccy;
import X.C1023340ccz;
import X.C1023860cdp;
import X.C1294110jfi;
import X.C19343610fH;
import X.C19929112rW;
import X.C383860Eub;
import X.C399680Ff1;
import X.C786302vS;
import X.C818920Vxf;
import bytekn.foundation.concurrent.CurrentThreadKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.constants.CommonConstants;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationFirstRefresh;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationFirstRefreshDelayMillis;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarFeedApi {
    public static final IFamiliarFeedApi LIZ;
    public static final Lazy LIZIZ;
    public static String LIZJ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IFamiliarFeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (IFamiliarFeedApi) objCreate;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(484));
        LIZJ = "";
    }

    public static FamiliarFeedList LJ(C1023860cdp param) {
        Intrinsics.checkNotNullParameter(param, "param");
        try {
            if (((Boolean) FamiliarFeedDeteriorationFirstRefresh.LIZ.getValue()).booleanValue() && param.LIZ == 0) {
                CurrentThreadKt.sleep(((Number) FamiliarFeedDeteriorationFirstRefreshDelayMillis.LIZ.getValue()).longValue());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LIZIZ(param, linkedHashMap);
            LIZ(param, linkedHashMap);
            LIZJ(param, linkedHashMap);
            FamiliarFeedList familiarFeedList = LIZ.getFamiliarFeedList(linkedHashMap).get();
            Intrinsics.checkNotNull(familiarFeedList);
            return familiarFeedList;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.fam14", "getFamiliarFeedListOpt", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw RetrofitService.createIRetrofitServicebyMonsterPlugin(false).propagateCompatibleException(e);
        }
    }

    @Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "getFamiliarFeedListOpt", imports = {}))
    public static FamiliarFeedList LIZLLL(C1023860cdp param) {
        long jLongValue;
        Integer numValueOf;
        Integer num;
        int i;
        Integer numValueOf2;
        String str;
        Integer num2;
        String strJoinToString$default;
        int i2;
        String strLIZIZ;
        int i3;
        int size;
        int i4;
        Intrinsics.checkNotNullParameter(param, "param");
        try {
            if (param.LJIIZILJ) {
                jLongValue = System.currentTimeMillis();
            } else {
                jLongValue = ((Number) LIZIZ.getValue()).longValue();
            }
            if (param.LJIIZILJ && (i4 = C013B.LIZ) > 0) {
                numValueOf = Integer.valueOf(i4);
            } else {
                numValueOf = null;
            }
            if (param.LJIIZILJ) {
                num = 1;
            } else {
                num = null;
            }
            if (FamiliarTabService.INSTANCE.baseService().LLILZIL()) {
                i = 0;
            } else {
                i = 1;
            }
            List listLJI = VideoRecordDataSource.LJI(true, true);
            String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(listLJI, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            String strLJFF = LJFF(param.LIZLLL, param.LJ);
            String str2 = param.LJIILJJIL;
            Pair pairLIZ = C383860Eub.LIZ(param, listLJI);
            boolean zLIZ = C786302vS.LIZ();
            if (zLIZ) {
                List<FamiliarFeed> list = param.LIZLLL;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                numValueOf2 = Integer.valueOf(size);
            } else {
                numValueOf2 = null;
            }
            int i5 = param.LIZ;
            if (i5 == 0 || 100 == i5) {
                LIZJ = String.valueOf(System.currentTimeMillis());
            }
            if (GoldInteractionDowngradeImpl.LIZ().getFamiliarFromTaskPage()) {
                str = "task_page";
            } else {
                str = "";
            }
            PortraitCenterService.LJIIJ.getClass();
            String strLIZJ = C19929112rW.LIZ().LIZJ("m_gender_3");
            if (Intrinsics.areEqual(strLIZJ, "male")) {
                num2 = 1;
            } else if (Intrinsics.areEqual(strLIZJ, "female")) {
                num2 = 2;
            } else {
                num2 = null;
            }
            if (((Boolean) FamiliarFeedDeteriorationFirstRefresh.LIZ.getValue()).booleanValue() && ((i3 = param.LIZ) == 0 || i3 == 100)) {
                CurrentThreadKt.sleep(((Number) FamiliarFeedDeteriorationFirstRefreshDelayMillis.LIZ.getValue()).longValue());
            }
            IFamiliarFeedApi iFamiliarFeedApi = LIZ;
            long j = param.LIZIZ;
            int i6 = param.LIZJ;
            int i7 = param.LIZ;
            int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
            int iLIZIZ2 = C1294110jfi.LIZIZ();
            String str3 = param.LJFF;
            String str4 = param.LJI;
            int i8 = C018Z.LIZ;
            String strLJII = VideoRecordDataSource.LJII(i8);
            String strLJFF2 = VideoRecordDataSource.LJFF(i8);
            RelationService.INSTANCE.recUserLegacyService().LIZ();
            String strLIZJ2 = C818920Vxf.LIZ.LIZJ();
            int i9 = param.LJII;
            int i10 = param.LJIIIIZZ;
            Boolean boolValueOf = Boolean.valueOf(SimpleLocationHelper.Companion.isLocationEnabled());
            Set set = (Set) pairLIZ.getFirst();
            if (set != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(set, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            int iIntValue = ((Number) pairLIZ.getSecond()).intValue();
            String str5 = param.LJIIJJI;
            if (Intrinsics.areEqual(param.LJIIL, Boolean.TRUE)) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            String str6 = param.LJIILIIL;
            String strLIZ = C1023330ccy.LIZ();
            String str7 = LIZJ;
            Integer num3 = param.LJIILL;
            Integer numValueOf3 = Integer.valueOf(i);
            Boolean boolValueOf2 = Boolean.valueOf(zLIZ);
            Map<String, String> map = param.LJIILLIIL;
            if (map != null) {
                strLIZIZ = C399680Ff1.LIZIZ(map);
            } else {
                strLIZIZ = null;
            }
            FamiliarFeedList familiarFeedList = iFamiliarFeedApi.getFamiliarFeedList(j, i6, i7, iLIZIZ, iLIZIZ2, str3, str4, strJoinToString$default2, strLJII, strLJFF2, "", strLJFF, jLongValue, strLIZJ2, i9, i10, boolValueOf, null, strJoinToString$default, iIntValue, str, null, str5, i2, str6, str2, strLIZ, str7, num2, num3, numValueOf3, num, numValueOf, boolValueOf2, numValueOf2, strLIZIZ).get();
            Intrinsics.checkNotNullExpressionValue(familiarFeedList, "get(...)");
            return familiarFeedList;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.fam14", "gfamfeli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw RetrofitService.createIRetrofitServicebyMonsterPlugin(false).propagateCompatibleException(e);
        }
    }

    public static void LIZ(C1023860cdp c1023860cdp, Map map) {
        Map<String, String> map2 = c1023860cdp.LJIJ;
        if (map2 == null) {
            return;
        }
        Iterator<T> it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (map.containsKey(entry.getKey())) {
                C1023340ccz.LJII((String) entry.getKey(), "FamiliarFeedApi.addBizParams");
            } else {
                C1023340ccz.LJIIIIZZ((String) entry.getKey(), (String) entry.getValue(), map);
            }
        }
    }

    public static void LIZJ(C1023860cdp c1023860cdp, Map map) {
        Map<String, String> map2 = c1023860cdp.LJIJI;
        if (map2 == null) {
            return;
        }
        Iterator<T> it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (map.containsKey(entry.getKey())) {
                C1023340ccz.LJII((String) entry.getKey(), "FamiliarFeedApi.addSchemaParams");
            } else {
                C1023340ccz.LJIIIIZZ((String) entry.getKey(), (String) entry.getValue(), map);
            }
        }
    }

    public static void LIZIZ(C1023860cdp c1023860cdp, Map map) {
        String strJoinToString$default;
        int i = !FamiliarTabService.INSTANCE.baseService().LLILZIL() ? 1 : 0;
        List listLJI = VideoRecordDataSource.LJI(true, true);
        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(listLJI, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        String strLJFF = LJFF(c1023860cdp.LIZLLL, c1023860cdp.LJ);
        String str = c1023860cdp.LJIILJJIL;
        Pair pairLIZ = C383860Eub.LIZ(c1023860cdp, listLJI);
        if (c1023860cdp.LIZ == 0) {
            LIZJ = String.valueOf(System.currentTimeMillis());
        }
        boolean zAreEqual = Intrinsics.areEqual(c1023860cdp.LJIIL, Boolean.TRUE);
        C1023340ccz.LJIIIIZZ("cursor", String.valueOf(c1023860cdp.LIZIZ), map);
        C1023340ccz.LJIIIIZZ("level", String.valueOf(c1023860cdp.LIZJ), map);
        C1023340ccz.LJIIIIZZ("pull_type", String.valueOf(c1023860cdp.LIZ), map);
        C1023340ccz.LJIIIIZZ("address_book_access", String.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ()), map);
        C1023340ccz.LJIIIIZZ("gps_access", String.valueOf(C1294110jfi.LIZIZ()), map);
        C1023340ccz.LJIIIIZZ("aweme_ids", c1023860cdp.LJFF, map);
        C1023340ccz.LJIIIIZZ("push_params", c1023860cdp.LJI, map);
        C1023340ccz.LJIIIIZZ("recent_gids", strJoinToString$default2, map);
        C1023340ccz.LJIIIIZZ("client_unread_gids", strLJFF, map);
        C1023340ccz.LJIIIIZZ("auto_pull_count", String.valueOf(c1023860cdp.LJIIIIZZ), map);
        C1023340ccz.LJIIIIZZ("location_permission", String.valueOf(SimpleLocationHelper.Companion.isLocationEnabled()), map);
        Set set = (Set) pairLIZ.getFirst();
        if (set != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(set, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        C1023340ccz.LJIIIIZZ("yellow_point_gids", strJoinToString$default, map);
        C1023340ccz.LJIIIIZZ("yellow_point_count", String.valueOf(((Number) pairLIZ.getSecond()).intValue()), map);
        C1023340ccz.LJIIIIZZ("from_push", String.valueOf(zAreEqual ? 1 : 0), map);
        C1023340ccz.LJIIIIZZ(Scene.SCENE_SERVICE, c1023860cdp.LJIILIIL, map);
        C1023340ccz.LJIIIIZZ("familiar_count_context", str, map);
        C1023340ccz.LJIIIIZZ("refresh_id", LIZJ, map);
        C1023340ccz.LJIIIIZZ("familiar_tab_position", String.valueOf(i), map);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJFF(java.util.List r19, java.util.Set r20) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.api.FamiliarFeedApi.LJFF(java.util.List, java.util.Set):java.lang.String");
    }
}
