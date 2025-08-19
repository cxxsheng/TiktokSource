package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C1022750cc2;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.json.JSONException;

/* loaded from: classes17.dex */
public final class ActivityCardDataPreloadHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public static final C1022750cc2 Companion = new Object() { // from class: X.0cc2
    };

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    public final boolean isActivityCard(Aweme aweme) {
        String cardType;
        FeedEventCardClientData feedEventCardClientData;
        if (aweme != null) {
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo != null && (feedEventCardClientData = feedEventCardInfo.clientData) != null) {
                cardType = feedEventCardClientData.getCardType();
            } else {
                cardType = null;
            }
            if (Intrinsics.areEqual(cardType, "gaia_activity_card")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[PHI: r3
      0x0041: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String), (r3v3 java.lang.String) binds: [B:14:0x003e, B:7:0x000a, B:9:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void preloadActivityCardResource(com.ss.android.ugc.aweme.feed.model.Aweme r5) throws org.json.JSONException {
        /*
            r4 = this;
            if (r5 == 0) goto L3d
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r5.feedEventCardInfo
            if (r0 == 0) goto L3d
            java.lang.String r3 = r0.schema
        L8:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r5.feedEventCardInfo
            if (r0 == 0) goto L41
            java.lang.String r0 = r0.feData
            if (r0 == 0) goto L41
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
        L15:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "schema"
            r2.put(r0, r3)
            java.lang.String r0 = "fe_data"
            r2.put(r0, r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "活动卡片资源预加载: datasource="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ACardPreload"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            X.C1530330poi.LIZJ(r3, r2)
            return
        L3d:
            r3 = 0
            if (r5 == 0) goto L41
            goto L8
        L41:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.ActivityCardDataPreloadHandler.preloadActivityCardResource(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    private final void preloadActivityCardResource(FeedItemList feedItemList, C1020630cYc c1020630cYc) throws JSONException {
        List<Aweme> items;
        if (feedItemList == null || (items = feedItemList.getItems()) == null || (r2 = items.iterator()) == null) {
            return;
        }
        for (Aweme aweme : items) {
            if (isActivityCard(aweme)) {
                preloadActivityCardResource(aweme);
            }
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) throws JSONException {
        preloadActivityCardResource(interfaceC1020340cY9.request().LIZ, interfaceC1020340cY9.LIZIZ());
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
