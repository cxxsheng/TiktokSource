package com.ss.android.ugc.aweme.basic.component.mainfragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1004750c90;
import X.C1004930c9I;
import X.C1005650cAS;
import X.C1006140cBF;
import X.C565630M0g;
import X.C994500bsT;
import X.C998760bzL;
import X.InterfaceC1003990c7m;
import X.InterfaceC1005790cAg;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.notmaintenance.offline.NearbyMallStateManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes17.dex */
public final class MFNearbyMallComponent extends BaseComponent<ViewModel> implements InterfaceC1005790cAg<LifeMallMessageStruct> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // X.InterfaceC1005790cAg
    public final String getTag() {
        return "bubble";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFNearbyMallComponent";
    }

    public static Map LLFZ(LifeNoticeStruct lifeNoticeStruct) {
        boolean z;
        String bubbleCacheTrigger;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String bubbleCacheTrigger2 = null;
        if (lifeNoticeStruct != null && (bubbleCacheTrigger = lifeNoticeStruct.getBubbleCacheTrigger()) != null && bubbleCacheTrigger.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            linkedHashMap.put("is_from_cache", "0");
            return linkedHashMap;
        }
        linkedHashMap.put("is_from_cache", ProfileManager.VERSION);
        if (lifeNoticeStruct != null) {
            bubbleCacheTrigger2 = lifeNoticeStruct.getBubbleCacheTrigger();
        }
        if (bubbleCacheTrigger2 == null) {
            bubbleCacheTrigger2 = "";
        }
        linkedHashMap.put("trigger_scene", bubbleCacheTrigger2);
        return linkedHashMap;
    }

    public final boolean LLII(LifeMallMessageStruct lifeMallMessageStruct, LifeNoticeStruct lifeNoticeStruct) {
        IMFPageAbility iMFPageAbility;
        boolean z;
        boolean z2;
        NearbyBubbleStruct nearbyTabBubble;
        NearbyBubbleStruct nearbyTabBubble2;
        NearbyBubbleStruct nearbyTabBubble3;
        NearbyBubbleStruct nearbyTabBubble4;
        NearbyBubbleStruct nearbyTabBubble5;
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IMFPageAbility iMFPageAbility2 = ezHomePage.getIMFPageAbility();
        if ((iMFPageAbility2 != null && iMFPageAbility2.z70()) || ((iMFPageAbility = ezHomePage.getIMFPageAbility()) != null && iMFPageAbility.F80())) {
            z = true;
        } else {
            z = false;
        }
        if (C1006140cBF.LJIIIZ() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (lifeNoticeStruct.getNoticeType() == 1 && ((nearbyTabBubble5 = lifeMallMessageStruct.getNearbyTabBubble()) == null || nearbyTabBubble5.getTypeSafety() != 4)) {
                if (z) {
                    C998760bzL.LJ(1, "is_roam");
                } else {
                    C998760bzL.LJFF("is_roam");
                }
            }
            CrashlyticsWrapper.log(4, "MFNearbyMallComponent", "no refresh: select city");
            return false;
        }
        if (C994500bsT.LIZ()) {
            if (lifeNoticeStruct.getNoticeType() == 1 && ((nearbyTabBubble4 = lifeMallMessageStruct.getNearbyTabBubble()) == null || nearbyTabBubble4.getTypeSafety() != 4)) {
                if (z) {
                    C998760bzL.LJ(1, "is_not_full_screen");
                } else {
                    C998760bzL.LJFF("is_not_full_screen");
                }
            }
            CrashlyticsWrapper.log(4, "MFNearbyMallComponent", "no refresh: is not full");
            return false;
        }
        if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
            CrashlyticsWrapper.log(4, "MFNearbyMallComponent", "no refresh: location disable");
            return false;
        }
        if (z) {
            if (lifeNoticeStruct.getNoticeType() == 1 && ((nearbyTabBubble3 = lifeMallMessageStruct.getNearbyTabBubble()) == null || nearbyTabBubble3.getTypeSafety() != 4)) {
                C998760bzL.LJ(1, "in_nearby");
            }
            CrashlyticsWrapper.log(4, "MFNearbyMallComponent", "no refresh: in nearby");
            return false;
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        InterfaceC1003990c7m interfaceC1003990c7m = C565630M0g.LIZ(activity).p;
        if (interfaceC1003990c7m != null) {
            interfaceC1003990c7m.LIZ();
        }
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            if (lifeNoticeStruct.getNoticeType() == 1 && ((nearbyTabBubble2 = lifeMallMessageStruct.getNearbyTabBubble()) == null || nearbyTabBubble2.getTypeSafety() != 4)) {
                C998760bzL.LJFF("personal_recommend_off");
            }
            CrashlyticsWrapper.log(4, "MFNearbyMallComponent", "no refresh, personal recommend off");
            return false;
        }
        if (!ComplianceServiceProvider.businessService().isGuestMode()) {
            return true;
        }
        if (lifeNoticeStruct.getNoticeType() == 1 && ((nearbyTabBubble = lifeMallMessageStruct.getNearbyTabBubble()) == null || nearbyTabBubble.getTypeSafety() != 4)) {
            C998760bzL.LJFF("guest_mode");
        }
        CrashlyticsWrapper.log(4, "MFNearbyMallComponent", "no refresh, guest mode");
        return false;
    }

    public static void LLI(int i, NearbyBubbleStruct nearbyBubbleStruct, String str) {
        if (i != 1 && i != 2) {
            return;
        }
        C1004930c9I c1004930c9I = new C1004930c9I();
        c1004930c9I.LIZ = nearbyBubbleStruct.getTypeSafety();
        c1004930c9I.LIZIZ = false;
        c1004930c9I.LIZJ = str;
        c1004930c9I.LJFF = Integer.valueOf(nearbyBubbleStruct.getAttributeSafety());
        c1004930c9I.LJIIIZ = nearbyBubbleStruct.nearbyGeneralBubbleStruct;
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (BaseMainPageExperimentHelper.LIZJ()) {
                NearbyMallStateManager nearbyMallStateManager = NearbyMallStateManager.LIZ;
                CopyOnWriteArrayList<InterfaceC1005790cAg<LifeMallMessageStruct>> copyOnWriteArrayList = NearbyMallStateManager.LJFF;
                if (!copyOnWriteArrayList.contains(this)) {
                    copyOnWriteArrayList.add(this);
                    C1005650cAS c1005650cAS = (C1005650cAS) NearbyMallStateManager.LJIIJ.getValue();
                    if (c1005650cAS != null) {
                        c1005650cAS.LIZ(this);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == 102 && BaseMainPageExperimentHelper.LIZJ()) {
            NearbyMallStateManager nearbyMallStateManager2 = NearbyMallStateManager.LIZ;
            CopyOnWriteArrayList<InterfaceC1005790cAg<LifeMallMessageStruct>> copyOnWriteArrayList2 = NearbyMallStateManager.LJFF;
            if (copyOnWriteArrayList2.contains(this)) {
                copyOnWriteArrayList2.remove(this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    @Override // X.InterfaceC1005790cAg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIL(int r22, int r23, com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct r24, com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData r25, com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct r26) {
        /*
            Method dump skipped, instructions count: 1061
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basic.component.mainfragment.MFNearbyMallComponent.LJLIIL(int, int, java.lang.Object, com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData, com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct):void");
    }
}
