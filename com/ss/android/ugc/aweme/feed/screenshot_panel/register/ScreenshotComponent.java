package com.ss.android.ugc.aweme.feed.screenshot_panel.register;

import X.C1671850tUy;
import X.C1690660tzJ;
import X.C1994307ko;
import X.C562730LvQ;
import X.C778880UaB;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ScreenshotComponent extends AbsFeedComponent {
    public Lifecycle.Event j;
    public Function0<Unit> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10076m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ScreenshotComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        this.j = Lifecycle.Event.ON_DESTROY;
        ((IPoiService) this.l.getValue()).LJJIJ((C1671850tUy) this.f10076m.getValue());
        Function0<Unit> function0 = this.k;
        if (function0 != null) {
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).removeUserAgreePrivacyCallback(function0);
        }
        this.k = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = Lifecycle.Event.ON_DESTROY;
        this.l = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(402));
        this.f10076m = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(this, feedContext, 36));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        this.j = Lifecycle.Event.ON_PAUSE;
        String eventType = getEventType();
        if (eventType.length() == 0) {
            C562730LvQ c562730LvQ = C1994307ko.b;
            FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            c562730LvQ.getClass();
            eventType = C562730LvQ.LIZ(fragmentActivityLJJLIIJ).getEventType();
        }
        Set<String> set = C778880UaB.LIZ;
        if (eventType == null) {
            eventType = "";
        }
        set.remove(eventType);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        this.j = Lifecycle.Event.ON_RESUME;
        String eventType = getEventType();
        if (eventType.length() == 0) {
            C562730LvQ c562730LvQ = C1994307ko.b;
            FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            c562730LvQ.getClass();
            eventType = C562730LvQ.LIZ(fragmentActivityLJJLIIJ).getEventType();
        }
        Set<String> set = C778880UaB.LIZ;
        if (eventType == null) {
            eventType = "";
        }
        set.add(eventType);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewCreated: ");
            sb.append(getEventType());
            sb.append(", user not agree privacy policy");
            CrashlyticsWrapper.log(5, "SSPanelComponent", StringBuilderCache.release(sb));
            this.k = new ALambdaS864S0100000_33(this, 437);
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).addUserAgreePrivacyListener(this.k);
            return;
        }
        ((IPoiService) this.l.getValue()).LJJJI((C1671850tUy) this.f10076m.getValue());
    }
}
