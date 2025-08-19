package com.ss.android.ugc.aweme.profile.tab.adapter;

import X.C2217251BjU;
import X.C2252481CzD;
import X.C2262311DZy;
import X.InterfaceC2213241Bd1;
import android.view.ViewStub;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class HotsoonDraftEntranceManager {
    public static final Lazy<HotsoonDraftEntranceManager> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(505));
    public final Map<C2262311DZy, C2252481CzD> LIZ = new LinkedHashMap();

    public static void LIZIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_page", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("draft_note_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.HotsoonDraftEntranceManager", "com.ss.android.ugc.aweme.profile.tab.adapter.HotsoonDraftEntranceManager", "reportHotsoonEntranceShow", "()V", "0");
    }

    public final void LIZJ(C2262311DZy tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        C2252481CzD c2252481CzD = (C2252481CzD) ((LinkedHashMap) this.LIZ).get(tab);
        if (c2252481CzD != null && c2252481CzD.LJ) {
            LIZIZ();
        }
    }

    public final void LIZLLL(C2262311DZy postTab) {
        Intrinsics.checkNotNullParameter(postTab, "postTab");
        C2252481CzD c2252481CzDRemove = this.LIZ.remove(postTab);
        if (c2252481CzDRemove != null) {
            InterfaceC2213241Bd1 interfaceC2213241Bd1 = c2252481CzDRemove.LIZLLL;
            if (interfaceC2213241Bd1 != null) {
                C2217251BjU.LIZIZ.getDataWatcher().LIZ(interfaceC2213241Bd1);
            }
            Disposable disposable = c2252481CzDRemove.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    public final void LIZ(C2262311DZy postTab, ViewStub entranceContainer) {
        Intrinsics.checkNotNullParameter(postTab, "postTab");
        Intrinsics.checkNotNullParameter(entranceContainer, "entranceContainer");
        this.LIZ.put(postTab, new C2252481CzD(entranceContainer));
    }
}
