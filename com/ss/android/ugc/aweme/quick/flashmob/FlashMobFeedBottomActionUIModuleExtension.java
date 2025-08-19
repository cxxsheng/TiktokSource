package com.ss.android.ugc.aweme.quick.flashmob;

import X.C419801dR;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension;
import com.ss.android.ugc.aweme.setting.FlashMobFeedExperiment;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class FlashMobFeedBottomActionUIModuleExtension implements IExtendBottomActionUIModuleExtension {
    public static volatile FlashMobFeedBottomActionUIModuleExtension LIZ;

    public static FlashMobFeedBottomActionUIModuleExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (FlashMobFeedBottomActionUIModuleExtension.class) {
                if (LIZ == null) {
                    LIZ = new FlashMobFeedBottomActionUIModuleExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZ(String str) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZIZ(String str) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZJ(String str) {
        ArrayList arrayList = new ArrayList();
        if (!C419801dR.LIZ(5, str)) {
            arrayList.add(new FeedBottomFlashMobModule());
        }
        if (ABManager.getInstance().getBooleanValue(true, "flash_mob_feed_button_without_flash", 31744, true) && FlashMobFeedExperiment.enable() && !C419801dR.LIZ(6, str)) {
            arrayList.add(new FeedBottomFlashMob4ServerModule());
        }
        return arrayList;
    }
}
