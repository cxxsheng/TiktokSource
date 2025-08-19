package com.ss.android.ugc.aweme.compliance.protection.serviceimpl;

import com.ss.android.ugc.aweme.compliance.api.services.eldermode.IElderModeBusinessService;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.FeedSlideTriggerOptAb;
import com.ss.android.ugc.aweme.compliance.protection.eldermode.lego.AddPageSelectedListenerLegoTask;
import com.ss.android.ugc.aweme.compliance.protection.eldermode.lego.LaunchCountLegoTask;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes.dex */
public final class ElderModeBusinessService implements IElderModeBusinessService {
    public static volatile ElderModeBusinessService LIZ;

    public static ElderModeBusinessService LIZIZ() {
        if (LIZ == null) {
            synchronized (ElderModeBusinessService.class) {
                if (LIZ == null) {
                    LIZ = new ElderModeBusinessService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.eldermode.IElderModeBusinessService
    public final List<LegoComponent> LIZ() {
        boolean z;
        Lazy lazy = FeedSlideTriggerOptAb.LIZ;
        if (((Number) lazy.getValue()).intValue() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (!z && ((Number) lazy.getValue()).intValue() != 2) {
            if (((Number) lazy.getValue()).intValue() == 1) {
                return CollectionsKt__CollectionsJVMKt.listOf(new LaunchCountLegoTask());
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new LegoComponent[]{new LaunchCountLegoTask(), new AddPageSelectedListenerLegoTask()});
    }
}
