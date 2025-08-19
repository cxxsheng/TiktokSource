package com.bytedance.android.ug.legacy.desktopguide.scenestrategy;

import X.AbstractC1674240tYp;
import X.C1110760etz;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class UgDesktopAppFeedCardComponentFactory extends AbsAlienCardFactory {
    public static UgDesktopAppFeedCardComponentFactory LJJ() {
        return new UgDesktopAppFeedCardComponentFactory();
    }

    @Override // X.InterfaceC1677240tdf
    public final BusinessIdModel getBusinessId() {
        BusinessIdModel businessIdModel = C1110760etz.LJII;
        return C1110760etz.LJII;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final AbstractC1674240tYp LJIILLIIL() {
        BusinessIdModel businessIdModel = C1110760etz.LJII;
        final String businessId = C1110760etz.LJII.getBusinessId();
        return new AbstractC1674240tYp(businessId) { // from class: X.03OP
            public final String l;

            /* renamed from: m, reason: collision with root package name */
            public final String f1148m;

            {
                Intrinsics.checkNotNullParameter(businessId, "businessId");
                this.l = businessId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UgDesktopAppFeedCardTemplateCallback_");
                sb.append(businessId);
                this.f1148m = StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIILL(JSONObject optJSONObject) {
                FeedParam feedParamP;
                String eventType;
                C03OO c03oo;
                InterfaceC1110690ets interfaceC1110690ets;
                Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
                String str = this.f1148m;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAction() called with: optJSONObject = ");
                sb.append(optJSONObject);
                ALog.i(str, StringBuilderCache.release(sb));
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
                if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null && (eventType = feedParamP.getEventType()) != null) {
                    ConcurrentMap concurrentMap = (ConcurrentMap) ((ConcurrentHashMap) C03ON.LIZ).get(this.l);
                    if (concurrentMap != null && (c03oo = (C03OO) concurrentMap.get(eventType)) != null && (interfaceC1110690ets = c03oo.LIZJ) != null) {
                        interfaceC1110690ets.LIZ("install");
                        return;
                    }
                    return;
                }
                ALog.e(this.f1148m, "onAction: eventType is null,so don't call onGuideClick");
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIJ(boolean z) {
                FeedParam feedParamP;
                String eventType;
                C03OO c03oo;
                InterfaceC1110690ets interfaceC1110690ets;
                String str = this.f1148m;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCardHide() called with: fromPause = ");
                sb.append(z);
                ALog.i(str, StringBuilderCache.release(sb));
                if (!z) {
                    InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
                    if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null && (eventType = feedParamP.getEventType()) != null) {
                        ConcurrentMap concurrentMap = (ConcurrentMap) ((ConcurrentHashMap) C03ON.LIZ).get(this.l);
                        if (concurrentMap != null && (c03oo = (C03OO) concurrentMap.get(eventType)) != null && (interfaceC1110690ets = c03oo.LIZJ) != null) {
                            interfaceC1110690ets.LIZ("close");
                            return;
                        }
                        return;
                    }
                    ALog.e(this.f1148m, "onCardHide: eventType is null,so don't call onGuideClick");
                }
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIJI(boolean z) {
                FeedParam feedParamP;
                String eventType;
                C03OO c03oo;
                InterfaceC1110690ets interfaceC1110690ets;
                String str = this.f1148m;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCardShow() called with: fromResume = ");
                sb.append(z);
                ALog.i(str, StringBuilderCache.release(sb));
                if (!z) {
                    InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
                    if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null && (eventType = feedParamP.getEventType()) != null) {
                        ConcurrentMap concurrentMap = (ConcurrentMap) ((ConcurrentHashMap) C03ON.LIZ).get(this.l);
                        if (concurrentMap != null && (c03oo = (C03OO) concurrentMap.get(eventType)) != null && (interfaceC1110690ets = c03oo.LIZJ) != null) {
                            interfaceC1110690ets.onGuideShow();
                            return;
                        }
                        return;
                    }
                    ALog.e(this.f1148m, "onCardShow: eventType is null,so don't call onGuideShow");
                }
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIJJ(JSONObject optJSONObject) {
                FeedParam feedParamP;
                String eventType;
                C03OO c03oo;
                C03OO c03oo2;
                InterfaceC1110690ets interfaceC1110690ets;
                Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
                String str = this.f1148m;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDislike() called with: optJSONObject = ");
                sb.append(optJSONObject);
                ALog.i(str, StringBuilderCache.release(sb));
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
                if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null && (eventType = feedParamP.getEventType()) != null) {
                    ConcurrentMap<String, ConcurrentMap<String, C03OO>> concurrentMap = C03ON.LIZ;
                    ConcurrentMap concurrentMap2 = (ConcurrentMap) ((ConcurrentHashMap) concurrentMap).get(this.l);
                    if (concurrentMap2 != null && (c03oo2 = (C03OO) concurrentMap2.get(eventType)) != null && (interfaceC1110690ets = c03oo2.LIZJ) != null) {
                        interfaceC1110690ets.LIZ("cancel");
                    }
                    ConcurrentMap concurrentMap3 = (ConcurrentMap) ((ConcurrentHashMap) concurrentMap).get(this.l);
                    if (concurrentMap3 != null && (c03oo = (C03OO) concurrentMap3.get(eventType)) != null) {
                        c03oo.LIZJ = null;
                        return;
                    }
                    return;
                }
                ALog.e(this.f1148m, "onDislike: eventType is null,so don't call onGuideClick");
            }
        };
    }
}
