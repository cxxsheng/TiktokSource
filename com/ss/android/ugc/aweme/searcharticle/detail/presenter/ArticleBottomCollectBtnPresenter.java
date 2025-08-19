package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import X.C1068830doM;
import X.C1EIE;
import X.C1HGI;
import X.C2177108Yc;
import X.C2244551CmQ;
import X.InterfaceC1341470ku6;
import Y.ACListenerS18S0200000_4;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ArticleBottomCollectBtnPresenter extends AbstractC2377509De implements InterfaceC1341470ku6, C1EIE {
    public ImageView b;
    public View c;
    public TextView d;
    public final Lazy e;
    public final Lazy f;
    public Function0<Unit> g;

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
    }

    @Override // X.AbstractC2377409Dd, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Function0<Unit> function0 = this.g;
        if (function0 != null) {
            function0.invoke();
        }
        super.onUnBind();
    }

    public ArticleBottomCollectBtnPresenter() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS322S0000000_24.get$arr$(587));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS326S0000000_28.get$arr$(492));
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        String enterFrom;
        Aweme aweme;
        AwemeStatus status;
        Aweme aweme2;
        ArticleDetailParams articleDetailParams;
        this.b = (ImageView) T(R.id.a4h);
        this.c = T(R.id.a4g);
        this.d = (TextView) T(R.id.a4i);
        CollectActionPresenter collectActionPresenter = (CollectActionPresenter) this.e.getValue();
        C2177108Yc c2177108Yc = this.a;
        View view = null;
        if (c2177108Yc != null && (articleDetailParams = c2177108Yc.a) != null) {
            enterFrom = articleDetailParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        collectActionPresenter.setEnterFrom(enterFrom);
        boolean z = false;
        ((CollectActionPresenter) this.e.getValue()).setShowUnCollectToast(false);
        ((C2244551CmQ) this.e.getValue()).LJJ(this);
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectContainer");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS18S0200000_4(view2, this, 317));
        C2177108Yc c2177108Yc2 = this.a;
        if (c2177108Yc2 != null && (aweme = c2177108Yc2.b) != null) {
            ShareExtService shareExtServiceExtService = ShareProxyService.extService();
            if (shareExtServiceExtService == null || !shareExtServiceExtService.LJJIIJ(aweme) || ((status = aweme.getStatus()) != null && status.isProhibited())) {
                View view3 = this.c;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectContainer");
                } else {
                    view = view3;
                }
                view.setVisibility(8);
                return;
            }
            View view4 = this.c;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectContainer");
            } else {
                view = view4;
            }
            view.setVisibility(0);
            IAwemeCollectEventDispatcher iAwemeCollectEventDispatcher = (IAwemeCollectEventDispatcher) this.f.getValue();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            this.g = iAwemeCollectEventDispatcher.LIZIZ(aid, this, getFragment());
            C2177108Yc c2177108Yc3 = this.a;
            if (c2177108Yc3 != null && (aweme2 = c2177108Yc3.b) != null && aweme2.getCollectStatus() == 1) {
                z = true;
            }
            X(z);
        }
    }

    public final void Y() {
        Aweme aweme;
        int i;
        String aid;
        ArticleDetailParams articleDetailParams;
        String str;
        Aweme aweme2;
        CollectActionPresenter collectActionPresenter = (CollectActionPresenter) this.e.getValue();
        C2177108Yc c2177108Yc = this.a;
        Aweme aweme3 = null;
        if (c2177108Yc != null) {
            aweme = c2177108Yc.b;
        } else {
            aweme = null;
        }
        collectActionPresenter.aweme = aweme;
        ImageView imageView = this.b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectIconView");
            imageView = null;
        }
        boolean zIsSelected = imageView.isSelected();
        if (zIsSelected) {
            i = 0;
        } else if (!zIsSelected) {
            i = 1;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        C2244551CmQ c2244551CmQ = (C2244551CmQ) this.e.getValue();
        Object[] objArr = new Object[3];
        objArr[0] = 2;
        C2177108Yc c2177108Yc2 = this.a;
        if (c2177108Yc2 != null && (aweme2 = c2177108Yc2.b) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        objArr[1] = aid;
        objArr[2] = Integer.valueOf(i);
        c2244551CmQ.sendRequest(objArr);
        ImageView imageView2 = this.b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectIconView");
            imageView2 = null;
        }
        boolean z = !imageView2.isSelected();
        C2177108Yc c2177108Yc3 = this.a;
        if (c2177108Yc3 != null) {
            articleDetailParams = c2177108Yc3.a;
            aweme3 = c2177108Yc3.b;
        } else {
            articleDetailParams = null;
        }
        if (z) {
            str = "favourite_video";
        } else {
            str = "cancel_favourite_video";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1068830doM.LIZ(eventMapBuilderNewBuilder, articleDetailParams, aweme3, "c057793.d0");
        eventMapBuilderNewBuilder.appendParam("enter_method", "favourite_button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.searcharticle.detail.utils.ArticleMob", "com.ss.android.ugc.aweme.searcharticle.detail.utils.ArticleMob", "collectEvent", "(Lcom/ss/android/ugc/aweme/article/ArticleDetailParams;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", "0");
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        Aweme aweme;
        C2177108Yc c2177108Yc = this.a;
        if (c2177108Yc != null && (aweme = c2177108Yc.b) != null) {
            if (aweme.isCollected()) {
                aweme.setCollectStatus(0);
            } else {
                aweme.setCollectStatus(1);
            }
            AwemeService.LJIJI().LJIIJ(aweme.getCollectStatus(), aweme);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.widget.ImageView] */
    public final void X(boolean z) {
        Long lValueOf;
        Aweme aweme;
        AwemeStatistics statistics;
        ImageView imageView = this.b;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectIconView");
            imageView = null;
        }
        imageView.setSelected(z);
        C2177108Yc c2177108Yc = this.a;
        if (c2177108Yc != null && (aweme = c2177108Yc.b) != null && (statistics = aweme.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics.getCollectCount());
        } else {
            lValueOf = null;
        }
        String strLIZIZ = "收藏";
        if (lValueOf != null) {
            TextView textView2 = this.d;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectNumbersText");
            } else {
                textView = textView2;
            }
            long jLongValue = lValueOf.longValue();
            if (ABManager.getInstance().getBooleanValue(true, "collect_expose_show_collect_count", 31744, true) && jLongValue > 0) {
                strLIZIZ = C1HGI.LIZIZ(jLongValue);
                Intrinsics.checkNotNull(strLIZIZ);
            }
            textView.setText(strLIZIZ);
            return;
        }
        TextView textView3 = this.d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectNumbersText");
            textView3 = null;
        }
        ?? r0 = this.b;
        if (r0 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("collectIconView");
        } else {
            textView = r0;
        }
        boolean zIsSelected = textView.isSelected();
        if (zIsSelected) {
            strLIZIZ = "已收藏";
        } else if (zIsSelected) {
            throw new NoWhenBranchMatchedException();
        }
        textView3.setText(strLIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    @Override // X.C1EIE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K(java.lang.String r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "awemeId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.08Yc r0 = r2.a
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.b
            if (r0 == 0) goto L18
            int r1 = r0.getCollectStatus()
            r0 = 1
            if (r1 != r0) goto L18
        L14:
            r2.X(r0)
            return
        L18:
            r0 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleBottomCollectBtnPresenter.K(java.lang.String, boolean):void");
    }
}
