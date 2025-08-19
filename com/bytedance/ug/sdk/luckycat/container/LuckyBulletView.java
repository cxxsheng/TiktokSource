package com.bytedance.ug.sdk.luckycat.container;

import X.C0WDG;
import X.C0XNL;
import X.C1154750g2w;
import X.C1155470g46;
import X.C1158130g8O;
import X.C1158140g8P;
import X.C1160410gC4;
import X.C823050WAi;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.monitor.BulletTracert;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import defpackage.v2;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LuckyBulletView extends BulletContainerView {
    public final String a;

    public /* synthetic */ LuckyBulletView(Context context) {
        this(context, null, 0);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.LuckyBulletView", "com_bytedance_ug_sdk_luckycat_container_LuckyBulletView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static Uri LJJIFFI(Context context, Uri uri) {
        BulletSdk.INSTANCE.ensureDefaultBidReady(context);
        if (!TextUtils.isEmpty(uri.getQueryParameter("__x_session_id"))) {
            return uri;
        }
        String string = uri.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "uri.toString()");
        String strInitTimeline = BulletTracert.INSTANCE.initTimeline(string, "ug", "lucky");
        if (!TextUtils.isEmpty(strInitTimeline)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("__x_session_id=");
            sb.append(strInitTimeline);
            string = C1155470g46.LIZIZ(string, StringBuilderCache.release(sb));
            Intrinsics.checkExpressionValueIsNotNull(string, "UriUtils.appendParam(sch…_SESSION_ID}=$sessionID\")");
        }
        Uri uri2 = Uri.parse(string);
        Intrinsics.checkExpressionValueIsNotNull(uri2, "Uri.parse(schema)");
        return uri2;
    }

    public LuckyBulletView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = "LuckyBulletView";
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void loadUri(Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
        IViewService iViewService = (IViewService) ServiceCenter.Companion.instance().get("BDUG_BID", IViewService.class);
        if (iViewService != null) {
            setLoadingView(iViewService);
            setErrorView(iViewService, AFLambdaS323S0000000_25.get$arr$(126), new ALambdaS856S0100000_25(this, 80));
        }
        LuckyCatConfigManager.getInstance().secReport();
        C1154750g2w c1154750g2w = C0WDG.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(c1154750g2w, "LuckyCatManager.getInstance()");
        if (c1154750g2w.LIZIZ) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            super.loadUri(LJJIFFI(context, uri), bundle, iBulletLifeCycle);
            return;
        }
        C1160410gC4.LIZJ(this.a, "sdk not init");
        C1158130g8O c1158130g8O = new C1158130g8O(this, uri, bundle, iBulletLifeCycle);
        if (c1154750g2w.LIZJ) {
            c1158130g8O.onSuccess();
            return;
        }
        if (c1154750g2w.LIZLLL == null) {
            c1154750g2w.LIZLLL = new CopyOnWriteArrayList<>();
        }
        c1154750g2w.LIZLLL.add(c1158130g8O);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView
    public final void loadUri(Uri uri, Bundle bundle, BulletContext bulletContext, ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle) {
        IViewService iViewService = (IViewService) ServiceCenter.Companion.instance().get("BDUG_BID", IViewService.class);
        if (iViewService != null) {
            setLoadingView(iViewService);
            setErrorView(iViewService, AFLambdaS323S0000000_25.get$arr$(NitaOptAB.OPEN_ALL), new ALambdaS856S0100000_25(this, 81));
        }
        LuckyCatConfigManager.getInstance().secReport();
        C1154750g2w c1154750g2w = C0WDG.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(c1154750g2w, "LuckyCatManager.getInstance()");
        if (c1154750g2w.LIZIZ) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            if (luckyCatConfigManager.isDebug() && Intrinsics.areEqual(uri.getQueryParameter("enable_lucky_start_memory_collect"), ProfileManager.VERSION)) {
                LuckyCatConfigManager.getInstance().startMemoryCollect();
            }
            C823050WAi.LIZ(uri);
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            super.loadUri(LJJIFFI(context, uri), bundle, bulletContext, contextProviderFactory, iBulletLifeCycle);
            return;
        }
        C1160410gC4.LIZJ(this.a, "sdk not init");
        C1158140g8P c1158140g8P = new C1158140g8P(this, uri, bundle, bulletContext, contextProviderFactory, iBulletLifeCycle);
        if (c1154750g2w.LIZJ) {
            c1158140g8P.onSuccess();
            return;
        }
        if (c1154750g2w.LIZLLL == null) {
            c1154750g2w.LIZLLL = new CopyOnWriteArrayList<>();
        }
        c1154750g2w.LIZLLL.add(c1158140g8P);
    }
}
