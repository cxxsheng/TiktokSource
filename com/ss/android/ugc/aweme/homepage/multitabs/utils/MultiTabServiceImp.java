package com.ss.android.ugc.aweme.homepage.multitabs.utils;

import X.C1BTA;
import X.C1FJ4;
import X.C21637619fP;
import X.C2208361BOl;
import X.C2208411BOq;
import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.api.IMultiTabService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MultiTabServiceImp implements IMultiTabService {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static volatile MultiTabServiceImp LIZIZ;

    public static MultiTabServiceImp LJIIIIZZ() {
        if (LIZIZ == null) {
            synchronized (MultiTabServiceImp.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MultiTabServiceImp();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final boolean LIZ() {
        List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
        return true;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final boolean LJI() {
        List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
        return C1BTA.LIZIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final boolean LIZIZ(Fragment fragment) {
        return C21637619fP.LIZ.LIZIZ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    @Deprecated(message = "废弃")
    public final C2208411BOq LJ(String str) {
        return C2208361BOl.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final boolean LIZJ(String str) {
        List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
        return C1BTA.LIZIZ.LJIJJ(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final int LIZLLL(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
        return C1BTA.LIZIZ.getTabPosition(tabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final void LJII(Fragment curFragment) {
        Intrinsics.checkNotNullParameter(curFragment, "curFragment");
        C21637619fP.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final boolean LJFF(boolean z) {
        if (z) {
            return LIZ.getAndSet(false);
        }
        return LIZ.get();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final void onConfigurationChanged(Configuration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (C1FJ4.LIZ.W3()) {
            LIZ.set(true);
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.refreshTabContainer();
                return;
            }
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
