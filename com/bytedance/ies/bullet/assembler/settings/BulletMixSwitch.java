package com.bytedance.ies.bullet.assembler.settings;

import X.C1538180q1N;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class BulletMixSwitch {
    public static boolean ANNIEX_ALL_ENABLE;
    public static ArrayList<String> ANNIEX_CARD_ALLOW_LIST;
    public static ArrayList<String> ANNIEX_CARD_BID_ALLOW_LIST;
    public static ArrayList<String> ANNIEX_CARD_BLOCK_LIST;
    public static ArrayList<String> ANNIEX_PAGE_ALLOW_LIST;
    public static ArrayList<String> ANNIEX_PAGE_BLOCK_LIST;
    public static final boolean HDT_ANNIEX_DISENABLE = false;
    public static final boolean HDT_ANNIEX_ENABLE = false;
    public static final BulletMixSwitch INSTANCE = new BulletMixSwitch();
    public static boolean ENABLE_FORCE_RUN_WEBCAST_WITH_SCHEMA = true;

    public enum ContainerType {
        CARD,
        POPUP,
        FULLSCREEN
    }

    public final boolean getANNIEX_ALL_ENABLE() {
        return ANNIEX_ALL_ENABLE;
    }

    public final ArrayList<String> getANNIEX_CARD_ALLOW_LIST() {
        return ANNIEX_CARD_ALLOW_LIST;
    }

    public final ArrayList<String> getANNIEX_CARD_BID_ALLOW_LIST() {
        return ANNIEX_CARD_BID_ALLOW_LIST;
    }

    public final ArrayList<String> getANNIEX_CARD_BLOCK_LIST() {
        return ANNIEX_CARD_BLOCK_LIST;
    }

    public final ArrayList<String> getANNIEX_PAGE_ALLOW_LIST() {
        return ANNIEX_PAGE_ALLOW_LIST;
    }

    public final ArrayList<String> getANNIEX_PAGE_BLOCK_LIST() {
        return ANNIEX_PAGE_BLOCK_LIST;
    }

    public final boolean getENABLE_FORCE_RUN_WEBCAST_WITH_SCHEMA() {
        return ENABLE_FORCE_RUN_WEBCAST_WITH_SCHEMA;
    }

    public final void setANNIEX_ALL_ENABLE(boolean z) {
        ANNIEX_ALL_ENABLE = z;
    }

    public final void setANNIEX_CARD_ALLOW_LIST(ArrayList<String> arrayList) {
        ANNIEX_CARD_ALLOW_LIST = arrayList;
    }

    public final void setANNIEX_CARD_BID_ALLOW_LIST(ArrayList<String> arrayList) {
        ANNIEX_CARD_BID_ALLOW_LIST = arrayList;
    }

    public final void setANNIEX_CARD_BLOCK_LIST(ArrayList<String> arrayList) {
        ANNIEX_CARD_BLOCK_LIST = arrayList;
    }

    public final void setANNIEX_PAGE_ALLOW_LIST(ArrayList<String> arrayList) {
        ANNIEX_PAGE_ALLOW_LIST = arrayList;
    }

    public final void setANNIEX_PAGE_BLOCK_LIST(ArrayList<String> arrayList) {
        ANNIEX_PAGE_BLOCK_LIST = arrayList;
    }

    public final void setENABLE_FORCE_RUN_WEBCAST_WITH_SCHEMA(boolean z) {
        ENABLE_FORCE_RUN_WEBCAST_WITH_SCHEMA = z;
    }

    @JvmStatic
    public static final ContainerType getContainerTypeFromWebcastSchema(Uri schema) {
        Object objCreateFailure;
        String host;
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            host = schema.getHost();
            objCreateFailure = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ass16.set1.bul12", "gcon4tyfweb5sc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (host != null && StringsKt__StringsJVMKt.startsWith$default(host, "webcast_", false, 2, null)) {
            String queryParameter = schema.getQueryParameter("type");
            if (queryParameter != null) {
                int iHashCode = queryParameter.hashCode();
                if (iHashCode != 3046160) {
                    if (iHashCode != 106852524) {
                        if (iHashCode == 110066619 && queryParameter.equals("fullscreen")) {
                            return ContainerType.FULLSCREEN;
                        }
                    } else if (queryParameter.equals("popup")) {
                        return ContainerType.POPUP;
                    }
                } else if (queryParameter.equals("card")) {
                    return ContainerType.CARD;
                }
                return ContainerType.FULLSCREEN;
            }
            Result.m1866constructorimpl(null);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("schema transfer error:");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                hybridLogger.e("BulletMixSwitch", StringBuilderCache.release(sb), null, null);
            }
            return ContainerType.FULLSCREEN;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("当前传入的schema并非直播容器的schema:");
        sb2.append(schema);
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [X.0q1N] */
    public final boolean enableMixLogic(Uri schemaUri, ContainerType type) {
        BulletSettings bulletSettingsProvideBulletSettings;
        C1538180q1N c1538180q1N;
        C1538180q1N c1538180q1N2;
        boolean z;
        boolean zContains;
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        Intrinsics.checkNotNullParameter(type, "type");
        if (HDT_ANNIEX_DISENABLE) {
            return false;
        }
        if (HDT_ANNIEX_ENABLE) {
            return true;
        }
        String queryParameter = schemaUri.getQueryParameter("url");
        if (queryParameter == null) {
            return false;
        }
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null) {
            bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings();
        } else {
            bulletSettingsProvideBulletSettings = null;
        }
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null) {
            c1538180q1N = (C1538180q1N) iBulletSettingsService.obtainSettings(C1538180q1N.class);
        } else {
            c1538180q1N = null;
        }
        if (bulletSettingsProvideBulletSettings != null && bulletSettingsProvideBulletSettings.getUseNewContainer() != null) {
            HybridLogger.INSTANCE.i("BulletMixSwitch", "use host libra settings", null, null);
            ?? r7 = new Object() { // from class: X.0q1N

                @SerializedName("routerBlockList")
                public List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

                @SerializedName("routerAllowList")
                public List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

                public final List<String> LIZ() {
                    return this.LIZIZ;
                }

                public final List<String> LIZIZ() {
                    return this.LIZ;
                }

                public final void LIZJ(List<String> list) {
                    Intrinsics.checkNotNullParameter(list, "<set-?>");
                    this.LIZIZ = list;
                }

                public final void LIZLLL(List<String> list) {
                    Intrinsics.checkNotNullParameter(list, "<set-?>");
                    this.LIZ = list;
                }
            };
            r7.LIZJ(bulletSettingsProvideBulletSettings.getRouterAllowList());
            r7.LIZLLL(bulletSettingsProvideBulletSettings.getRouterBlockList());
            c1538180q1N2 = r7;
        } else {
            HybridLogger.INSTANCE.i("BulletMixSwitch", "use bullet sdk settings", null, null);
            c1538180q1N2 = c1538180q1N;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        ArrayList<String> arrayList = ANNIEX_PAGE_ALLOW_LIST;
        if (arrayList != null) {
            linkedHashSet2.addAll(arrayList);
        }
        ArrayList<String> arrayList2 = ANNIEX_CARD_ALLOW_LIST;
        if (arrayList2 != null) {
            linkedHashSet3.addAll(arrayList2);
        }
        if (c1538180q1N2 != null) {
            linkedHashSet.addAll(c1538180q1N2.LIZ());
        }
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        ArrayList<String> arrayList3 = ANNIEX_PAGE_BLOCK_LIST;
        if (arrayList3 != null) {
            linkedHashSet4.addAll(arrayList3);
        }
        ArrayList<String> arrayList4 = ANNIEX_CARD_BLOCK_LIST;
        if (arrayList4 != null) {
            linkedHashSet4.addAll(arrayList4);
        }
        if (c1538180q1N2 != null) {
            linkedHashSet4.addAll(c1538180q1N2.LIZIZ());
        }
        String queryParameter2 = schemaUri.getQueryParameter("mix_container_type");
        if (queryParameter2 == null || StringsKt__StringsKt.isBlank(queryParameter2)) {
            queryParameter2 = Uri.parse(queryParameter).getQueryParameter("mix_container_type");
        }
        if (!linkedHashSet4.isEmpty()) {
            Iterator it = linkedHashSet4.iterator();
            while (it.hasNext()) {
                try {
                    objCreateFailure2 = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) it.next(), false, 2, (Object) null));
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.ass16.set1.bul12", "enamixlog3", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = bool;
                }
                if (((Boolean) objCreateFailure2).booleanValue()) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        String queryParameter3 = Uri.parse(queryParameter).getQueryParameter("mix_container_bid");
        if (queryParameter3 == null) {
            queryParameter3 = "unknown";
        }
        ArrayList<String> arrayList5 = ANNIEX_CARD_BID_ALLOW_LIST;
        if (arrayList5 != null) {
            zContains = arrayList5.contains(queryParameter3);
        } else {
            zContains = false;
        }
        if (z) {
            HybridLogger.INSTANCE.i("BulletMixSwitch", "match block list:".concat(queryParameter), null, null);
            return false;
        }
        if (Intrinsics.areEqual(queryParameter2, "webcast") && ENABLE_FORCE_RUN_WEBCAST_WITH_SCHEMA) {
            HybridLogger.INSTANCE.i("BulletMixSwitch", "match mixContainerType == webcast :".concat(queryParameter), null, null);
            return false;
        }
        if (Intrinsics.areEqual(queryParameter2, "annie")) {
            HybridLogger.INSTANCE.i("BulletMixSwitch", "match mixContainerType == annie :".concat(queryParameter), null, null);
            return true;
        }
        if (zContains) {
            HybridLogger.INSTANCE.i("BulletMixSwitch", "match containerBid is:" + queryParameter3 + " url is: " + queryParameter, null, null);
            return true;
        }
        if (ANNIEX_ALL_ENABLE) {
            HybridLogger.INSTANCE.i("BulletMixSwitch", "match anniex all enable  url is: ".concat(queryParameter), null, null);
            return true;
        }
        try {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("====newPageAllowList.size:");
            sb.append(linkedHashSet2.size());
            sb.append(" type: ");
            sb.append(type);
            sb.append("  search allow list:");
            sb.append(queryParameter);
            hybridLogger.i("BulletMixSwitch", StringBuilderCache.release(sb), null, null);
            if (!linkedHashSet2.isEmpty()) {
                Iterator it2 = linkedHashSet2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) it2.next(), false, 2, (Object) null)) {
                        if (type == ContainerType.FULLSCREEN || type == ContainerType.POPUP) {
                            HybridLogger.INSTANCE.i("BulletMixSwitch", "match page allow list:" + queryParameter, null, null);
                            return true;
                        }
                    }
                }
            }
            HybridLogger.INSTANCE.i("BulletMixSwitch", "start match card allow list:" + queryParameter, null, null);
            if (!linkedHashSet3.isEmpty()) {
                Iterator it3 = linkedHashSet3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) it3.next(), false, 2, (Object) null)) {
                        if (type == ContainerType.CARD) {
                            HybridLogger.INSTANCE.i("BulletMixSwitch", "match card allow list:" + queryParameter, null, null);
                            return true;
                        }
                    }
                }
            }
            HybridLogger.INSTANCE.i("BulletMixSwitch", "start match router allow list:" + queryParameter, null, null);
            if (!linkedHashSet.isEmpty()) {
                Iterator it4 = linkedHashSet.iterator();
                while (it4.hasNext()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) it4.next(), false, 2, (Object) null)) {
                        HybridLogger.INSTANCE.i("BulletMixSwitch", "match router allow list:" + queryParameter, null, null);
                        return true;
                    }
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ass16.set1.bul12", "enamixlog3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("match failure return default false: ");
            sb2.append(queryParameter);
            hybridLogger2.i("BulletMixSwitch", StringBuilderCache.release(sb2), null, null);
            return false;
        }
        HybridLogger.INSTANCE.i("BulletMixSwitch", "match default false: ".concat(queryParameter), null, null);
        return false;
    }
}
