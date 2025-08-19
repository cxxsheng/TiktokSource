package com.ss.android.ugc.aweme.interaction.waterfall.comment;

import X.AbstractC1078480e3v;
import X.C03E4;
import X.C1051100dLl;
import X.C1059750dZi;
import X.C1078470e3u;
import Y.ACListenerS50S0100000_13;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.LayoutParamsExtKt;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.interaction.waterfall.vm.Story2CommentPostViewModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes18.dex */
public final class Story2FeedCommentCountPresenter extends AbstractC1078480e3v {
    public DuxTextView n;
    public long o;
    public Story2CommentPostViewModel p;

    @Override // X.AbstractC1078480e3v
    public final boolean W() {
        return true;
    }

    public final void X() {
        Aweme aweme;
        if (this.o == 0 || ((aweme = this.j) != null && aweme.friendInteraction == 2)) {
            DuxTextView duxTextView = this.n;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
        } else {
            DuxTextView duxTextView2 = this.n;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = this.n;
            if (duxTextView3 != null) {
                duxTextView3.setText("查看全部评论");
            }
        }
        if (this.o == 0) {
            View view = this.e;
            if (view != null) {
                LayoutParamsExtKt.setLayoutMarginBottom(view, DimensUtilKt.LIZIZ(0));
                return;
            }
            return;
        }
        View view2 = this.e;
        if (view2 == null) {
            return;
        }
        LayoutParamsExtKt.setLayoutMarginBottom(view2, DimensUtilKt.LIZIZ(20));
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1y6_res_0x7f0ab5b5);
        this.n = duxTextView;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS50S0100000_13(this, CameraPositionSearchWaitTime.DEFAULT));
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        Long lValueOf;
        AwemeStatistics statistics;
        super.T(c1078470e3u);
        Aweme aweme = this.j;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics.getCommentCount());
        } else {
            lValueOf = null;
        }
        this.o = NullableExtensionsKt.LIZIZ(lValueOf);
        X();
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData<C1059750dZi> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Story2CommentPostViewModel story2CommentPostViewModel = (Story2CommentPostViewModel) ViewModelProviders.of(fragment).get(Story2CommentPostViewModel.class);
        this.p = story2CommentPostViewModel;
        if (story2CommentPostViewModel != null && (mutableLiveData = story2CommentPostViewModel.a) != null) {
            mutableLiveData.observe(fragment, new C03E4(new ALambdaS908S0100000_24(this, 544)));
        }
    }

    @Subscribe
    public final void onCommentEvent(C1051100dLl event) {
        AwemeStatistics statistics;
        AwemeStatistics statistics2;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) obj;
        if (objArr.length != 2) {
            return;
        }
        Object obj2 = objArr[0];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj2;
        Aweme aweme = this.j;
        String aid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        if (!TextUtils.equals(str, aid)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCommentEvent ");
        sb.append(event.LIZ);
        sb.append(' ');
        sb.append(str);
        ALog.d("Story2FeedCommentListPresenter", StringBuilderCache.release(sb));
        int i = event.LIZ;
        if (i != 3) {
            if (i == 4) {
                long j = this.o;
                if (j > 0) {
                    this.o = j - 1;
                }
                Aweme aweme2 = this.j;
                if (aweme2 != null && (statistics2 = aweme2.getStatistics()) != null) {
                    statistics2.setCommentCount(this.o);
                }
                AwemeService.LJIJI().LLIIIZ(this.j);
                X();
                return;
            }
            return;
        }
        if (FamiliarTabService.INSTANCE.baseService().LLIL()) {
            return;
        }
        Object obj3 = objArr[1];
        if ((obj3 instanceof Comment) && obj3 != null) {
            this.o++;
            Aweme aweme3 = this.j;
            if (aweme3 != null && (statistics = aweme3.getStatistics()) != null) {
                statistics.setCommentCount(this.o);
            }
            AwemeService.LJIJI().LLIIIZ(this.j);
            X();
        }
    }
}
