package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import X.C1068460dnl;
import X.C1068830doM;
import X.C1226630hus;
import X.C2177108Yc;
import X.C511200JuV;
import Y.AConsumerS113S0100000_26;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ArticleDurationPresenter extends AbstractC2377509De {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1159));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1158));
    public Disposable d;
    public long e;
    public long f;
    public boolean g;
    public boolean h;

    public final C1068460dnl X() {
        return (C1068460dnl) this.b.getValue();
    }

    @Override // X.AbstractC2377409Dd, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        onBind(this.a);
    }

    public final void Y() {
        if (!this.g) {
            this.e = System.currentTimeMillis();
            this.g = true;
        }
        if (Intrinsics.areEqual(X().e.getValue(), Boolean.TRUE) && !this.h && this.g) {
            this.f = System.currentTimeMillis();
            this.h = true;
        }
    }

    public final void a0() {
        ArticleDetailParams articleDetailParams;
        if (this.g) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
            this.g = false;
            C2177108Yc c2177108Yc = this.a;
            Aweme aweme = null;
            if (c2177108Yc != null) {
                articleDetailParams = c2177108Yc.a;
                aweme = c2177108Yc.b;
            } else {
                articleDetailParams = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C1068830doM.LIZ(eventMapBuilderNewBuilder, articleDetailParams, aweme, "a1128.b94652");
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("long_graphic_detail_playtime", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.searcharticle.detail.utils.ArticleMob", "com.ss.android.ugc.aweme.searcharticle.detail.utils.ArticleMob", "leavePage", "(Lcom/ss/android/ugc/aweme/article/ArticleDetailParams;Lcom/ss/android/ugc/aweme/feed/model/Aweme;J)V", "0");
        }
    }

    public final void Z() {
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        ArticleDetailParams articleDetailParams;
        if (this.h) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f;
            this.h = false;
            ViewGroup viewGroup = (ViewGroup) T(R.id.a4r);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0.0f;
            } else if (viewGroup.getHeight() == viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight()) {
                fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 1.0f;
            } else {
                fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewGroup) / (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() - viewGroup.getHeight());
            }
            C2177108Yc c2177108Yc = this.a;
            Aweme aweme = null;
            if (c2177108Yc != null) {
                articleDetailParams = c2177108Yc.a;
                aweme = c2177108Yc.b;
            } else {
                articleDetailParams = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C1068830doM.LIZ(eventMapBuilderNewBuilder, articleDetailParams, aweme, "a1128.b94652");
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("reading_progress", Float.valueOf(fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("long_graphic_detail_staytime", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.searcharticle.detail.utils.ArticleMob", "com.ss.android.ugc.aweme.searcharticle.detail.utils.ArticleMob", "leaveContent", "(Lcom/ss/android/ugc/aweme/article/ArticleDetailParams;Lcom/ss/android/ugc/aweme/feed/model/Aweme;JF)V", "0");
        }
    }

    @Override // X.AbstractC2377409Dd
    public final void V() {
        this.d = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 680), 54));
        ((C1226630hus) this.c.getValue()).a.observe(getFragment(), new C511200JuV(new ALambdaS910S0100000_26(this, 681)));
        X().f.observe(getFragment(), new C511200JuV(new ALambdaS910S0100000_26(this, 682)));
        X().g.observe(getFragment(), new C511200JuV(new ALambdaS910S0100000_26(this, 683)));
        X().e.observe(getFragment(), new C511200JuV(new ALambdaS910S0100000_26(this, 684)));
    }
}
