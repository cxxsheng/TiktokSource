package com.ss.android.ugc.aweme.im.sdk.feed;

import X.AnonymousClass1463;
import X.C08ES;
import X.C0LMC;
import X.C1231970i3U;
import X.C191900hm;
import X.C21621719cq;
import X.C927620a8b;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes45.dex */
public final class FeedHalfChatRoomCompenent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedHalfChatRoomCompenent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedHalfChatRoomCompenent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    public final void LJJZ(C08ES c08es) {
        int i = c08es.LIZ;
        if (i == 0) {
            if (c08es.LIZIZ) {
                this.a.feedPlayerContext().LIZIZ.handlePause(false);
                C927620a8b.LIZ().LIZJ();
                return;
            }
            return;
        }
        if (i != 3 || !c08es.LIZJ) {
            return;
        }
        this.a.feedPlayerContext().LJJIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Boolean] */
    @Subscribe
    public final void onHalfChatEvent(C08ES c08es) {
        if (c08es == null) {
            return;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if (interfaceC1659530tB6 instanceof C1231970i3U) {
            if (interfaceC1659530tB6.getActivityP() == AppMonitor.INSTANCE.getCurrentActivity()) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                if (((Boolean) callScope.getCallResult().value).booleanValue() && C191900hm.LIZ) {
                    IMLog.i("onHalfChatEvent intercept in dylite task show");
                    return;
                } else {
                    LJJZ(c08es);
                    return;
                }
            }
            return;
        }
        if (interfaceC1659530tB6 instanceof C0LMC) {
            if (C21621719cq.LJIILJJIL(interfaceC1659530tB6.getCurrentViewHolderP()) && (this.a.getActivityP() instanceof AnonymousClass1463)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHalfChatEvent ");
            sb.append(c08es.LIZ);
            IMLog.i(StringBuilderCache.release(sb));
            LJJZ(c08es);
            return;
        }
        LJJZ(c08es);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }
}
