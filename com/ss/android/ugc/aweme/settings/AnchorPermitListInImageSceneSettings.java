package com.ss.android.ugc.aweme.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("anchor_permit_list_in_image_publish_scene")
/* loaded from: classes18.dex */
public final class AnchorPermitListInImageSceneSettings {
    public static final AnchorPermitListInImageSceneSettings LIZ = new AnchorPermitListInImageSceneSettings();

    @Group(isDefault = true, value = "默认白名单")
    public static final ArrayList<Integer> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(AnchorBusinessType.SHOP.getTYPE()), Integer.valueOf(AnchorBusinessType.MICRO_APP.getTYPE()), Integer.valueOf(AnchorBusinessType.ARTICLE.getTYPE()), 11002, Integer.valueOf(AnchorBusinessType.EC_MALL_ANCHOR.getTYPE()), Integer.valueOf(AnchorBusinessType.EC_STORE_ANCHOR.getTYPE()), Integer.valueOf(AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE()), Integer.valueOf(AnchorBusinessType.EC_BOOK_ANCHOR.getTYPE()), Integer.valueOf(AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()), 13034);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((AnchorPermitListInImageSceneSettings$permitList$2) new Function0<List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.settings.AnchorPermitListInImageSceneSettings$permitList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
            boolean z;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                ArrayList<Integer> arrayList = AnchorPermitListInImageSceneSettings.LIZIZ;
                ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("anchor_permit_list_in_image_publish_scene", ArrayList.class, arrayList);
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (!(arrayList2.get(0) instanceof Integer)) {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(Integer.valueOf(((Number) it.next()).intValue()));
                        }
                        return arrayList3;
                    }
                    return arrayList2;
                }
                AnchorPermitListInImageSceneSettings.LIZ.getClass();
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.AnchorPermitListInImageSceneSettings$permitList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                AnchorPermitListInImageSceneSettings.LIZ.getClass();
                return AnchorPermitListInImageSceneSettings.LIZIZ;
            }
        }
    });
}
