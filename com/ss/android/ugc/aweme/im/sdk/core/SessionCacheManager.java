package com.ss.android.ugc.aweme.im.sdk.core;

import X.AbstractC1860600yPP;
import X.C1703260uJd;
import X.C1740710vI2;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1844970y0C;
import X.C1851220yAH;
import X.C1853530yE0;
import X.C1857650yKe;
import X.C503630JiI;
import X.C555440Ljf;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMRecommendCellSupportSnapshotSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFrescoPreloadControlExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.SessionCacheExperiment;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SnapshotInteract;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class SessionCacheManager {
    public static volatile Pair<? extends List<? extends AbstractC1860600yPP>, Boolean> LIZIZ;
    public static volatile List<BaseInfo> LIZJ;
    public static volatile RecommendUserResponse LIZLLL;
    public static final SessionCacheManager LIZ = new SessionCacheManager();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(526));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(527));

    public static List LJIILIIL() {
        if (SessionCacheExperiment.LIZ() && LIZJ != null) {
            LJIIJJI();
            return LIZJ;
        }
        LIZJ = LJIIIIZZ();
        LJIIJJI();
        return LIZJ;
    }

    public static void LJIILJJIL() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new SessionCacheManager$tryLoadMultiTabSession$1(null), 3, null);
    }

    public static List LJI() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = ((Number) LJ.getValue()).intValue();
        if (iIntValue >= 0) {
            int i = 0;
            while (true) {
                RecommendFriendsInfo recommendFriendsInfo = new RecommendFriendsInfo();
                recommendFriendsInfo.f10812t = true;
                arrayList.add(recommendFriendsInfo);
                if (i == iIntValue) {
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    public static List LJII() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = ((Number) LJ.getValue()).intValue();
        if (iIntValue >= 0) {
            int i = 0;
            while (true) {
                RecommendFriendsInfo recommendFriendsInfo = new RecommendFriendsInfo();
                recommendFriendsInfo.f10812t = true;
                arrayList.add(recommendFriendsInfo);
                if (i == iIntValue) {
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    public static List LJIIIIZZ() {
        ArrayList arrayList = new ArrayList();
        if (Math.abs(System.currentTimeMillis() - C1754050vdY.LJ().LIZ.getLong("key_top_window_friend_list_cache_time", 0L)) < 259200000) {
            List<RecommendFriendsInfo> listLIZJ = C1853530yE0.LIZJ();
            if (listLIZJ != null) {
                for (RecommendFriendsInfo recommendFriendsInfo : listLIZJ) {
                    recommendFriendsInfo.u = true;
                    Intrinsics.checkNotNull(recommendFriendsInfo);
                    arrayList.add(recommendFriendsInfo);
                }
                return arrayList;
            }
            return LJI();
        }
        return LJI();
    }

    public static RecommendUserResponse LJFF() {
        RecommendUserResponse recommendUserResponse;
        ArrayList arrayList;
        long j = C1754050vdY.LJ().LIZ.getLong("key_top_window_friend_list_cache_time", 0L);
        if (Math.abs(System.currentTimeMillis() - j) < 259200000) {
            try {
                recommendUserResponse = (RecommendUserResponse) IMKevaConfig.get().readByParcel("key_top_window_all_cache", RecommendUserResponse.class, true);
                if (recommendUserResponse == null) {
                    RecommendUserResponse recommendUserResponse2 = new RecommendUserResponse();
                    LIZ.getClass();
                    recommendUserResponse2.LJJZ(LJII());
                    return recommendUserResponse2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.com8.mes6", "gtopwicaal", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e("TopWindowCacheFriendList error:", th);
                recommendUserResponse = new RecommendUserResponse();
            }
            List<IconInfo> listLJJLIIIJLLLLLLLZ = recommendUserResponse.LJJLIIIJLLLLLLLZ();
            if ((listLJJLIIIJLLLLLLLZ instanceof ArrayList) && (arrayList = (ArrayList) listLJJLIIIJLLLLLLLZ) != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((IconInfo) it.next()).z = true;
                }
            }
            List<IconInfo> listLJJLIIIJLLLLLLLZ2 = recommendUserResponse.LJJLIIIJLLLLLLLZ();
            if ((listLJJLIIIJLLLLLLLZ2 instanceof ArrayList) && listLJJLIIIJLLLLLLLZ2 != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) listLJJLIIIJLLLLLLLZ2, (Function1) AFLambdaS394S0000000_36.get$arr$(89));
            }
            List<RecommendFriendsInfo> friends = recommendUserResponse.getFriends();
            if (friends != null) {
                for (RecommendFriendsInfo recommendFriendsInfo : friends) {
                    recommendFriendsInfo.u = true;
                    recommendFriendsInfo.LJJIJIIJIL();
                    C1851220yAH.LIZ.getClass();
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(11, 0);
                    calendar.set(13, 0);
                    calendar.set(12, 0);
                    calendar.set(14, 0);
                    long timeInMillis = calendar.getTimeInMillis();
                    if (timeInMillis >= j || j - timeInMillis >= 86400000) {
                        recommendFriendsInfo.LJJIII();
                    }
                }
                return recommendUserResponse;
            }
            return recommendUserResponse;
        }
        RecommendUserResponse recommendUserResponse3 = new RecommendUserResponse();
        LIZ.getClass();
        recommendUserResponse3.LJJZ(LJII());
        return recommendUserResponse3;
    }

    public static void LJIIJJI() {
        int iIntValue;
        if (!SessionCacheExperiment.LIZ()) {
            return;
        }
        if (ImFrescoPreloadControlExp.LIZ()) {
            iIntValue = ((Number) LJFF.getValue()).intValue();
        } else {
            iIntValue = ((Number) LJ.getValue()).intValue();
        }
        List<BaseInfo> list = LIZJ;
        if (list != null) {
            int i = 0;
            for (BaseInfo baseInfo : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                BaseInfo baseInfo2 = baseInfo;
                if (i < iIntValue && (baseInfo2 instanceof RecommendFriendsInfo)) {
                    RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) baseInfo2;
                    if (!TextUtils.isEmpty(recommendFriendsInfo.LJIIZILJ())) {
                        if (SettingsManager.getInstance().getBooleanValue("im_fresco_skylight_params_opt_url_model", false)) {
                            ImFrescoHelper.LIZ.getClass();
                            C555440Ljf c555440LjfLJIJI = ImFrescoHelper.LJIJI(null);
                            c555440LjfLJIJI.LIZ("cause_SessionCacheManager.preLoadAvatar");
                            C555440Ljf c555440LjfLIZ = C1703260uJd.LIZ(c555440LjfLJIJI, recommendFriendsInfo);
                            Intrinsics.checkNotNullParameter(c555440LjfLIZ, "<this>");
                            ImFrescoHelper.loadFresco(c555440LjfLIZ.LIZ);
                        } else {
                            ImFrescoHelper.LIZ.getClass();
                            C555440Ljf c555440LjfLJIJI2 = ImFrescoHelper.LJIJI(null);
                            c555440LjfLJIJI2.LIZ("cause_SessionCacheManager.preLoadAvatar");
                            String strLJIIZILJ = recommendFriendsInfo.LJIIZILJ();
                            FrescoLoadParams frescoLoadParams = c555440LjfLJIJI2.LIZ;
                            frescoLoadParams.LIZLLL = strLJIIZILJ;
                            frescoLoadParams.LJIIZILJ = true;
                            c555440LjfLJIJI2.LIZ.LJFF = (int) UExKt.dp(56);
                            c555440LjfLJIJI2.LIZ.LJI = (int) UExKt.dp(56);
                            ImFrescoHelper.loadFresco(c555440LjfLJIJI2.LIZ);
                        }
                    }
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL() {
        /*
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            com.bytedance.keva.Keva r1 = r0.getUidKeva()
            java.lang.String r5 = "session_clean_version"
            java.lang.String r0 = ""
            java.lang.String r0 = r1.getString(r5, r0)
            java.lang.String r4 = X.C1740710vI2.LJIIIIZZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L10d
            java.io.File r6 = new java.io.File
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            java.io.File r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r0)
            X.0vdY r2 = X.C1754050vdY.LJ()
            r2.getClass()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "keva/repo/"
            r1.append(r0)
            com.bytedance.keva.Keva r0 = r2.LIZ
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.<init>(r3, r0)
            boolean r0 = r6.exists()
            if (r0 == 0) goto L10d
            boolean r0 = r6.isDirectory()
            if (r0 == 0) goto L10d
            java.io.File[] r8 = r6.listFiles()
            if (r8 == 0) goto Lfd
            int r7 = r8.length
            r6 = 0
            r3 = 0
        L5e:
            if (r3 >= r7) goto Lfd
            r2 = r8[r3]
            java.lang.String r1 = r2.getName()
            java.lang.String r12 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r12)
            com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager r0 = com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager.LIZ
            r0.getClass()
            java.lang.String r0 = LIZIZ(r6)
            r11 = 2
            r10 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r6, r11, r10)
            if (r0 != 0) goto Lf0
            java.lang.String r1 = r2.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r12)
            r9 = 1
            java.lang.String r0 = LIZIZ(r9)
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r6, r11, r10)
            if (r0 != 0) goto Lf0
            java.lang.String r1 = r2.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r12)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r13 = "im_session_cache_"
            r0.append(r13)
            r0.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r6, r11, r10)
            if (r0 != 0) goto Lf4
            java.lang.String r1 = r2.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r12)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r13)
            r0.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r6, r11, r10)
            if (r0 != 0) goto Lf4
            java.lang.String r1 = r2.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r12)
            java.lang.String r0 = LIZJ(r6)
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r6, r11, r10)
            if (r0 != 0) goto Le8
            java.lang.String r1 = r2.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r12)
            java.lang.String r0 = LIZJ(r9)
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r6, r11, r10)
            if (r0 == 0) goto Lf0
        Le8:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r0 = "rips"
            LJ(r2, r0)
        Lf0:
            int r3 = r3 + 1
            goto L5e
        Lf4:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r0 = "old"
            LJ(r2, r0)
            goto Lf0
        Lfd:
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            com.bytedance.keva.Keva r0 = r0.getUidKeva()
            r0.storeString(r5, r4)
        L10d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager.LIZLLL():void");
    }

    public static String LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ(i));
        sb.append(C1740710vI2.LJIIIIZZ());
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rips_im_session_cache_");
        sb.append(i);
        sb.append('_');
        return StringBuilderCache.release(sb);
    }

    public static RecommendUserResponse LJIIL(boolean z) {
        if (z) {
            if (SessionCacheExperiment.LIZ()) {
                C503630JiI.LIZIZ("SessionCacheManager_tryLoadInitAllData", AFLambdaS334S0000000_36.get$arr$(528));
                return null;
            }
            return null;
        }
        if (SessionCacheExperiment.LIZ() && LIZLLL != null) {
            LJIIJJI();
            return LIZLLL;
        }
        LIZLLL = LJFF();
        LJIIJJI();
        return LIZLLL;
    }

    public static void LIZ(List uiData) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : uiData) {
            if (!(obj instanceof SnapshotInteract) && (!(obj instanceof C1844970y0C) || ((Number) IMRecommendCellSupportSnapshotSetting.LIZ.getValue()).intValue() == 1)) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            SessionInteract sessionInteract = (SessionInteract) it.next();
            arrayList.add(new C1857650yKe(sessionInteract.a, sessionInteract.b, sessionInteract.c, sessionInteract.LJIIJ()));
        }
        C503630JiI.LIZIZ("SessionCacheManager_addCacheRips", new ALambdaS212S1100000_36((List) arrayList, (List<C1857650yKe>) LIZIZ(0), (String) 25));
    }

    public static List LJIIIZ(String str) {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject2 = (JSONObject) GsonUtil.LJ(JSONObject.class, str);
            if (jSONObject2 != null && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, MiPushMessage.KEY_CONTENT)) != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("hint_types")) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.ses1", "getHintTypes", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0331 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJIIJ(java.lang.String[] r59) {
        /*
            Method dump skipped, instructions count: 994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager.LJIIJ(java.lang.String[]):java.util.List");
    }

    public static void LJ(File file, String str) {
        String name = file.getName();
        Intrinsics.checkNotNull(name);
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) name, ".", 0, false, 6, (Object) null);
        if (iLastIndexOf$default != -1) {
            name = name.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(name, "substring(...)");
        }
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().getUidKeva().erase(name);
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete ");
        sb.append(str);
        sb.append(" success = ");
        sb.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
        sb.append(" key = ");
        sb.append(name);
        sb.append(" name = ");
        sb.append(file.getName());
        sb.append(" exists = ");
        sb.append(file.exists());
        IMLog.i("SessionCacheManager", StringBuilderCache.release(sb));
    }
}
