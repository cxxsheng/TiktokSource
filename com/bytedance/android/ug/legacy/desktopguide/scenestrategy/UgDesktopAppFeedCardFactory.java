package com.bytedance.android.ug.legacy.desktopguide.scenestrategy;

import X.AbstractC1676830td0;
import X.C1110760etz;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UgDesktopAppFeedCardFactory implements IAlienCardComponentFactory {
    public static UgDesktopAppFeedCardFactory LIZJ() {
        return new UgDesktopAppFeedCardFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_START;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        BusinessIdModel businessIdModel = C1110760etz.LJII;
        return C1110760etz.LJII;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(final InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BusinessIdModel businessIdModel = C1110760etz.LJII;
        final String businessId = C1110760etz.LJII.getBusinessId();
        return new AbstractC1676830td0(context, businessId) { // from class: X.03OM
            public static boolean e;
            public final InterfaceC1659530tB6 b;
            public final String c;
            public final String d;

            @Override // X.AbstractC1676830td0
            public void onDestroy() {
                C03OO c03oo;
                super.onDestroy();
                ConcurrentMap concurrentMap = (ConcurrentMap) ((ConcurrentHashMap) C03ON.LIZ).get(this.c);
                if (concurrentMap != null && (c03oo = (C03OO) concurrentMap.get(this.b.getFeedParamP().getEventType())) != null) {
                    c03oo.LIZ = null;
                }
            }

            @Override // X.AbstractC1676830td0
            public void onCreate(Bundle bundle) {
                super.onCreate(bundle);
                if (!e) {
                    C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                    if (mPFTabChangeAbility != null) {
                        mPFTabChangeAbility.kf1(C03OR.a);
                    }
                    e = true;
                }
                String str = this.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCreate() called with: savedInstanceState = ");
                sb.append(bundle);
                ALog.i(str, StringBuilderCache.release(sb));
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C03ON.LIZ;
                ConcurrentMap concurrentHashMap2 = (ConcurrentMap) concurrentHashMap.get(this.c);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap();
                    concurrentHashMap.put(this.c, concurrentHashMap2);
                }
                C03OO c03oo = (C03OO) concurrentHashMap2.get(this.b.getFeedParamP().getEventType());
                if (c03oo == null) {
                    c03oo = new C03OO(null);
                    concurrentHashMap2.put(this.b.getFeedParamP().getEventType(), c03oo);
                }
                c03oo.LIZ = this.b;
            }

            {
                Intrinsics.checkNotNullParameter(context, "feedContext");
                Intrinsics.checkNotNullParameter(businessId, "businessId");
                this.b = context;
                this.c = businessId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UgDesktopAppFeedCardComponent_");
                sb.append(context.getFeedParamP().getEventType());
                sb.append('_');
                sb.append(businessId);
                this.d = StringBuilderCache.release(sb);
            }
        };
    }
}
