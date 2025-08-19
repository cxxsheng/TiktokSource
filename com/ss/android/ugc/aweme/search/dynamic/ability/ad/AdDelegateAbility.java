package com.ss.android.ugc.aweme.search.dynamic.ability.ad;

import X.AbstractC892640YtH;
import X.C874790YDi;
import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.commercialize.delegate.SearchAdBulletDelegate;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class AdDelegateAbility extends AbstractC892640YtH {
    public final SearchAdBulletDelegate c;

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "AdDelegateAbility";
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        this.c.onDestroy();
    }

    public AdDelegateAbility() {
        SearchAdBulletDelegate searchAdBulletDelegate = new SearchAdBulletDelegate();
        this.c = searchAdBulletDelegate;
        searchAdBulletDelegate.LIZ = new ALambdaS958S0100000_21(this, 49);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C893960YvP r11) {
        /*
            r10 = this;
            java.lang.String r0 = "cardData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r10.b = r11
            X.0Yoj r0 = r10.LJIIJ()
            r5 = 0
            if (r0 == 0) goto Lcd
            X.0Ypi r0 = r0.LJII()
            if (r0 == 0) goto Lcd
            com.ss.android.ugc.aweme.commercialize.setting.SearchAdMonitorSetting r0 = com.ss.android.ugc.aweme.commercialize.setting.SearchAdMonitorSetting.INSTANCE
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto La1
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r11.LIZLLL
            if (r0 != 0) goto L25
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L25:
            java.util.Map r4 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)
            r11.LIZLLL = r4
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r6 = X.C889660YoT.LIZIZ(r11)
            com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil r9 = com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil.INSTANCE
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = r9.getLynxAwemeRawAd(r6)
            if (r0 == 0) goto La1
            if (r6 == 0) goto L3a
            goto L3c
        L3a:
            r0 = r5
            goto L88
        L3c:
            java.lang.String r8 = r6.getSchema()     // Catch: java.lang.Throwable -> L8e
            if (r8 == 0) goto L3a
            java.lang.String r3 = "ad_extra_data"
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L8e
            r2.<init>()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r7 = "card_name"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = "3|"
            r1.append(r0)     // Catch: java.lang.Throwable -> L8e
            int r0 = r6.getOriginType()     // Catch: java.lang.Throwable -> L8e
            r1.append(r0)     // Catch: java.lang.Throwable -> L8e
            r0 = 124(0x7c, float:1.74E-43)
            r1.append(r0)     // Catch: java.lang.Throwable -> L8e
            r0 = 0
            java.lang.String r0 = r9.getChannelBundle(r8, r0)     // Catch: java.lang.Throwable -> L8e
            r1.append(r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8e
            r2.put(r7, r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = "search_source"
            java.lang.String r0 = X.C0YOZ.LIZIZ     // Catch: java.lang.Throwable -> L8e
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = "feedback_url"
            com.ss.android.ugc.aweme.discover.model.SearchFeedback r0 = r6.feedback     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L8c
            java.lang.String r0 = r0.getUrl()     // Catch: java.lang.Throwable -> L8e
        L80:
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L8e
            r4.put(r3, r2)     // Catch: java.lang.Throwable -> L8e
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8e
        L88:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L8e
            goto La1
        L8c:
            r0 = r5
            goto L80
        L8e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.dy.abi.ad.add14"
            java.lang.String r2 = "obist"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        La1:
            com.ss.android.ugc.aweme.search.dynamic.api.model.IDynamicServerData r0 = r11.LIZIZ
            java.lang.Object r3 = r0.getBusinessData()
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData
            if (r0 == 0) goto Lcb
            com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r3 = (com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData) r3
        Lad:
            com.ss.android.ugc.aweme.commercialize.delegate.SearchAdBulletDelegate r2 = r10.c
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r1 = X.C889660YoT.LIZIZ(r11)
            X.0Yoj r0 = r10.LJIIJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0Ypi r0 = r0.LJII()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            if (r3 == 0) goto Lc7
            com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo r5 = r3.getUiInfo()
        Lc7:
            r2.LIZIZ(r1, r0, r5)
            return
        Lcb:
            r3 = r5
            goto Lad
        Lcd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.ability.ad.AdDelegateAbility.LJ(X.0YvP):void");
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        this.c.loadSuccess();
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        this.c.LIZ(new Throwable(str));
    }

    @Override // X.AbstractC892640YtH, X.InterfaceC894050YvY
    public final void LIZLLL(String eventType, JSONObject value) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(value, "value");
        super.LIZLLL(eventType, value);
        if (Intrinsics.areEqual(eventType, "hide")) {
            SearchAdBulletDelegate searchAdBulletDelegate = this.c;
            searchAdBulletDelegate.getClass();
            if (Intrinsics.areEqual(C874790YDi.LIZ, searchAdBulletDelegate.LJ)) {
                C874790YDi.LIZ = "";
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(eventType, "show")) {
            return;
        }
        this.c.LJFF(value);
    }
}
