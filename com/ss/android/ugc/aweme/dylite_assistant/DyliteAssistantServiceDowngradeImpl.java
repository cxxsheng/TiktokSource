package com.ss.android.ugc.aweme.dylite_assistant;

import X.InterfaceC1137960fbr;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DyliteAssistantServiceDowngradeImpl implements IDyliteAssistantService {
    public static volatile DyliteAssistantServiceDowngradeImpl LIZ;

    public static DyliteAssistantServiceDowngradeImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DyliteAssistantServiceDowngradeImpl.class) {
                if (LIZ == null) {
                    LIZ = new DyliteAssistantServiceDowngradeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final boolean anchorBySelf(String str, String str2, JSONObject originEvent, Function2<? super String, ? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(originEvent, "originEvent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final InterfaceC1137960fbr assistantAbility() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final int getDelaySeconds() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final HashMap<String, Object> getLogExtra(boolean z) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final int getMaxShowCounts() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final int getProtectTime() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final int getRequestInterval() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final int getTipsShowCounts() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final boolean isShowingAssistantTips() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final boolean queryIsShowingOnClicked() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final void storeTipsShowCounts() {
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public final List<Integer> getTaskList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static IDyliteAssistantService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDyliteAssistantService.class, false);
        if (serviceFromMap != null) {
            return (IDyliteAssistantService) serviceFromMap;
        }
        return LIZIZ();
    }
}
