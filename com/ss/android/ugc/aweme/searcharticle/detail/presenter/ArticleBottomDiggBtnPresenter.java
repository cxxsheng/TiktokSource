package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import X.C1068830doM;
import X.C1074310dxC;
import X.C1074330dxE;
import X.C2177108Yc;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS74S0201000_24;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ArticleBottomDiggBtnPresenter extends AbstractC2377509De {
    public boolean b;
    public boolean c;
    public long d;
    public int e;
    public ImageView f;
    public View g;
    public TextView h;

    @Override // X.AbstractC2377409Dd, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        EventBusWrapper.unregister(this);
        super.onUnBind();
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        Aweme aweme;
        long diggCount;
        EventBusWrapper.register(this);
        this.g = T(R.id.a4v);
        this.f = (ImageView) T(R.id.a4u);
        this.h = (TextView) T(R.id.a4w);
        View view = this.g;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggContainer");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(view, this, 318));
        C2177108Yc c2177108Yc = this.a;
        if (c2177108Yc != null && (aweme = c2177108Yc.b) != null) {
            this.e = aweme.getUserDigg();
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            this.d = diggCount;
            boolean z = true;
            if (this.e != 1) {
                z = false;
            }
            Y(z);
        }
    }

    public final void Y(boolean z) {
        long j;
        boolean z2;
        int i;
        boolean z3;
        this.c = z;
        ImageView imageView = this.f;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggIconView");
            imageView = null;
        }
        imageView.setSelected(z);
        if (z) {
            j = this.d;
            if (this.e == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                j++;
            }
        } else {
            j = this.d;
            if (this.e == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                j--;
            }
        }
        TextView textView2 = this.h;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNumbersText");
            textView2 = null;
        }
        textView2.setText(CommonUtilsKt.LJFF(Long.valueOf(j), AFLambdaS322S0000000_24.get$arr$(588)));
        if (this.c) {
            i = R.string.__res_0x7f110dc7;
        } else {
            i = R.string.__res_0x7f110dc9;
        }
        View view = this.g;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggContainer");
            view = null;
        }
        Context context = getQContext().context();
        Object[] objArr = new Object[1];
        TextView textView3 = this.h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNumbersText");
        } else {
            textView = textView3;
        }
        objArr[0] = textView.getText();
        view.setContentDescription(context.getString(i, objArr));
    }

    public final void X(int i, boolean z) {
        Aweme aweme;
        ArticleDetailParams articleDetailParams;
        String str;
        String enterFrom;
        String str2;
        this.b = true;
        C2177108Yc c2177108Yc = this.a;
        if (c2177108Yc != null && (aweme = c2177108Yc.b) != null) {
            C1074330dxE.LIZ(getQContext().context(), new C1074310dxC(aweme, i), new ALambdaS74S0201000_24(this, i, c2177108Yc.a, 4), new ALambdaS888S0100000_4(this, 677));
            C2177108Yc c2177108Yc2 = this.a;
            Aweme aweme2 = null;
            if (c2177108Yc2 != null) {
                articleDetailParams = c2177108Yc2.a;
                aweme2 = c2177108Yc2.b;
            } else {
                articleDetailParams = null;
            }
            if (i == 1) {
                str = "like";
            } else {
                str = "like_cancel";
            }
            LikeVideoEvent likeVideoEvent = new LikeVideoEvent(str);
            likeVideoEvent.LJJJJIZL(aweme2);
            if (articleDetailParams == null || (enterFrom = articleDetailParams.getEnterFrom()) == null) {
                enterFrom = "";
            }
            likeVideoEvent.LIZJ = enterFrom;
            likeVideoEvent.LJJJZ = "long_graphic";
            if (z) {
                str2 = "click_double_like";
            } else {
                str2 = "click_like";
            }
            likeVideoEvent.LJJLIIIJ = str2;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C1068830doM.LIZ(eventMapBuilderNewBuilder, articleDetailParams, aweme2, "c367018.d0");
            likeVideoEvent.LJIIIZ(eventMapBuilderNewBuilder.builder());
            likeVideoEvent.post();
        }
    }
}
