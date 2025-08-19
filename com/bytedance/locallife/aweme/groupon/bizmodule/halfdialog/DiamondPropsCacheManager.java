package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C1002590c5W;
import X.C1006140cBF;
import X.C547560LSt;
import X.C972830bJW;
import X.C987810bhg;
import X.C989900bl3;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfOptSetting;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DiamondPropsCacheManager {
    public static final C972830bJW<DiamondPropsCacheManager> LJFF = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(54));
    public final NearbyPageType LIZ;
    public final Keva LIZIZ;
    public ArrayList<GroupDataWrapper> LIZJ;
    public String LIZLLL;
    public boolean LJ;

    public DiamondPropsCacheManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = C1002590c5W.LIZJ(pageType, "nearby_half_dialog_diamond_cache");
    }

    public final synchronized void LIZJ(List cacheDatas) {
        ArrayList<GroupDataWrapper> arrayList;
        Unit unit;
        Intrinsics.checkNotNullParameter(cacheDatas, "cacheDatas");
        if (C1006140cBF.LJIIJ(this.LIZ) == null && C1006140cBF.LIZIZ(this.LIZ) != null && !C989900bl3.LJIILJJIL(this.LIZ)) {
            boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
            String curUserId = AccountProxyService.userService().getCurUserId();
            String strLIZJ = C1006140cBF.LIZJ();
            try {
                String string = this.LIZIZ.getString("key_dual_cache_data", "");
                if (!StringUtilsKt.isNonNullOrEmpty(string) || (arrayList = (ArrayList) GsonUtil.getGson().fromJson(string, new TypeToken<ArrayList<GroupDataWrapper>>() { // from class: X.01W4
                }.getType())) == null) {
                    arrayList = new ArrayList<>();
                }
                this.LIZJ = arrayList;
                Iterator it = cacheDatas.iterator();
                while (it.hasNext()) {
                    DiamondPropsCacheData diamondPropsCacheData = (DiamondPropsCacheData) it.next();
                    diamondPropsCacheData.setCacheTime(System.currentTimeMillis());
                    diamondPropsCacheData.setPermission(zIsLocationEnabled);
                    diamondPropsCacheData.setAccount(curUserId);
                    diamondPropsCacheData.setCityCode(strLIZJ);
                    ArrayList<GroupDataWrapper> arrayList2 = this.LIZJ;
                    Intrinsics.checkNotNull(arrayList2);
                    LIZ(arrayList2, diamondPropsCacheData);
                }
                String json = GsonUtil.getGson().toJson(this.LIZJ);
                if (json != null) {
                    this.LIZIZ.storeString("key_dual_cache_data", json);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.dia9", "cadli", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LIZ(ArrayList arrayList, DiamondPropsCacheData diamondPropsCacheData) {
        LinkedList linkedList;
        Iterator it = arrayList.iterator();
        List<DiamondPropsCacheData> cacheDatas = null;
        GroupDataWrapper groupDataWrapper = null;
        while (it.hasNext()) {
            GroupDataWrapper groupDataWrapper2 = (GroupDataWrapper) it.next();
            if (Intrinsics.areEqual(groupDataWrapper2.getGroupId(), diamondPropsCacheData.getGroupId())) {
                cacheDatas = groupDataWrapper2.getCacheDatas();
                groupDataWrapper = groupDataWrapper2;
            }
        }
        if (cacheDatas != null && !cacheDatas.isEmpty()) {
            Intrinsics.checkNotNull(cacheDatas);
            linkedList = new LinkedList(cacheDatas);
        } else {
            linkedList = new LinkedList();
        }
        Iterator it2 = linkedList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (Intrinsics.areEqual(((DiamondPropsCacheData) it2.next()).getViewId(), diamondPropsCacheData.getViewId())) {
                it2.remove();
                break;
            }
        }
        linkedList.add(diamondPropsCacheData);
        if (groupDataWrapper == null) {
            arrayList.add(new GroupDataWrapper(diamondPropsCacheData.getGroupId(), linkedList));
        } else {
            groupDataWrapper.setCacheDatas(linkedList);
        }
    }

    public final synchronized void LIZIZ(DiamondPropsCacheData cacheData, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(cacheData, "cacheData");
        if (C1006140cBF.LJIIJ(this.LIZ) == null && C1006140cBF.LIZIZ(this.LIZ) != null && !C989900bl3.LJIILJJIL(this.LIZ)) {
            boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
            String curUserId = AccountProxyService.userService().getCurUserId();
            String strLIZJ = C1006140cBF.LIZJ();
            if (z) {
                str = "key_full_cache_data";
            } else {
                str = "key_dual_cache_data";
            }
            cacheData.setCacheTime(System.currentTimeMillis());
            cacheData.setPermission(zIsLocationEnabled);
            cacheData.setAccount(curUserId);
            cacheData.setCityCode(strLIZJ);
            String string = this.LIZIZ.getString(str, "");
            if (StringUtilsKt.isNonNullOrEmpty(string)) {
                try {
                    ArrayList<GroupDataWrapper> arrayList = (ArrayList) GsonUtil.getGson().fromJson(string, new TypeToken<ArrayList<GroupDataWrapper>>() { // from class: X.01W2
                    }.getType());
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    this.LIZJ = arrayList;
                    Intrinsics.checkNotNull(arrayList);
                    LIZ(arrayList, cacheData);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.dia9", "cad", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                ArrayList<GroupDataWrapper> arrayList2 = new ArrayList<>();
                this.LIZJ = arrayList2;
                Intrinsics.checkNotNull(arrayList2);
                LIZ(arrayList2, cacheData);
            }
            String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), this.LIZJ);
            if (json != null) {
                this.LIZIZ.storeString(str, json);
            }
        }
    }

    public final Pair<DiamondPropsCacheData, Boolean> LIZLLL(String viewId, String groupId, boolean z) {
        String str;
        String str2;
        Object obj;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        DiamondPropsCacheData diamondPropsCacheData = null;
        this.LIZLLL = null;
        if (z) {
            str = "key_full_cache_data";
        } else {
            str = "key_dual_cache_data";
        }
        boolean z2 = false;
        if (this.LIZJ == null) {
            String string = this.LIZIZ.getString(str, "");
            if (StringUtilsKt.isNonNullOrEmpty(string)) {
                try {
                    ArrayList<GroupDataWrapper> arrayList = (ArrayList) GsonUtil.getGson().fromJson(string, new TypeToken<ArrayList<GroupDataWrapper>>() { // from class: X.01W3
                    }.getType());
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    this.LIZJ = arrayList;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.dia9", "gcad", "java/lang/Exception", ProfileManager.VERSION);
                    C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.LIZ);
                    if (nearbyHalfDialogMobHelperLIZ != null) {
                        nearbyHalfDialogMobHelperLIZ.LJIIIZ(null, "parse_fail", false);
                    }
                    return null;
                }
            }
        }
        ArrayList<GroupDataWrapper> arrayList2 = this.LIZJ;
        if (arrayList2 != null) {
            Iterator<GroupDataWrapper> it = arrayList2.iterator();
            while (it.hasNext()) {
                GroupDataWrapper next = it.next();
                if (Intrinsics.areEqual(next.getGroupId(), groupId)) {
                    List<DiamondPropsCacheData> cacheDatas = next.getCacheDatas();
                    if (cacheDatas != null) {
                        long cacheTime = 0;
                        for (DiamondPropsCacheData diamondPropsCacheData2 : cacheDatas) {
                            if (diamondPropsCacheData2 != null) {
                                if (!TextUtils.equals(C1006140cBF.LIZJ(), diamondPropsCacheData2.getCityCode())) {
                                    this.LIZLLL = "city_change";
                                } else if (diamondPropsCacheData2.getPermission() != SimpleLocationHelper.Companion.isLocationEnabled()) {
                                    this.LIZLLL = "location_permission";
                                } else if (!TextUtils.equals(AccountProxyService.userService().getCurUserId(), diamondPropsCacheData2.getAccount())) {
                                    this.LIZLLL = "account_change";
                                } else if (System.currentTimeMillis() > diamondPropsCacheData2.getCacheTime() + (C547560LSt.LIZJ(0L, NearbyHalfOptSetting.LIZ().getExpirationTime()) * 3600000)) {
                                    this.LIZLLL = "expiration";
                                } else {
                                    if (Intrinsics.areEqual(diamondPropsCacheData2.getViewId(), viewId)) {
                                        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW2 = NearbyHalfDialogMobHelper.LIZJ;
                                        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.LIZ);
                                        if (nearbyHalfDialogMobHelperLIZ2 != null) {
                                            nearbyHalfDialogMobHelperLIZ2.LJIIIZ("target_view", null, true);
                                        }
                                        return new Pair<>(diamondPropsCacheData2, Boolean.valueOf(this.LJ));
                                    }
                                    if (diamondPropsCacheData2.getCacheTime() > cacheTime) {
                                        cacheTime = diamondPropsCacheData2.getCacheTime();
                                        diamondPropsCacheData = diamondPropsCacheData2;
                                    }
                                }
                            }
                            z2 = false;
                        }
                    }
                    C972830bJW<NearbyHalfDialogMobHelper> c972830bJW3 = NearbyHalfDialogMobHelper.LIZJ;
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ3 = C987810bhg.LIZ(this.LIZ);
                    if (nearbyHalfDialogMobHelperLIZ3 != null) {
                        if (diamondPropsCacheData != null) {
                            z2 = true;
                        }
                        nearbyHalfDialogMobHelperLIZ3.LJIIIZ("same_group", this.LIZLLL, z2);
                    }
                    if (diamondPropsCacheData != null) {
                        diamondPropsCacheData.setViewId(viewId);
                    }
                    return new Pair<>(diamondPropsCacheData, Boolean.valueOf(this.LJ));
                }
            }
        }
        ArrayList<GroupDataWrapper> arrayList3 = this.LIZJ;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            str2 = this.LIZLLL;
        } else {
            str2 = "no_cache";
        }
        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW4 = NearbyHalfDialogMobHelper.LIZJ;
        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ4 = C987810bhg.LIZ(this.LIZ);
        if (nearbyHalfDialogMobHelperLIZ4 != null) {
            obj = null;
            nearbyHalfDialogMobHelperLIZ4.LJIIIZ(null, str2, false);
        } else {
            obj = null;
        }
        return new Pair<>(obj, Boolean.valueOf(this.LJ));
    }
}
