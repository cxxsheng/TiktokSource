package com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter;

import X.C09CJ;
import X.C1240920iHv;
import X.C792950Uws;
import X.C818150VwQ;
import X.InterfaceC818090VwK;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS144S0100000_4;
import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideoplus.highlights.HighlightListDialogFragment;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoHighlightTagPresenter extends C818150VwQ {
    public boolean a;
    public HighlightListDialogFragment b;
    public long c;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.a = false;
        HighlightListDialogFragment highlightListDialogFragment = this.b;
        if (highlightListDialogFragment != null) {
            highlightListDialogFragment.release();
        }
        this.b = null;
    }

    public final void T() {
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        if (fragmentActivityActivity != null) {
            HighlightListDialogFragment highlightListDialogFragment = this.b;
            if (highlightListDialogFragment != null) {
                try {
                    if (!highlightListDialogFragment.isAdded() && fragmentActivityActivity.getSupportFragmentManager() != null) {
                        highlightListDialogFragment.showNow(fragmentActivityActivity.getSupportFragmentManager(), "HighlightListDialogFragment");
                        return;
                    }
                    return;
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.f.mod1.pre.LongVideoHighlightTagPresenter", "showHighlightDialog", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show dialog error = ");
                    sb.append(e.getMessage());
                    ALog.e("HighlightListDialogFragment", StringBuilderCache.release(sb));
                    return;
                }
            }
            HighlightListDialogFragment.Companion companion = HighlightListDialogFragment.Companion;
            FragmentManager supportFragmentManager = fragmentActivityActivity.getSupportFragmentManager();
            ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(this, 538);
            VideoItemParams videoItemParams = this.videoItemParams;
            companion.getClass();
            this.b = HighlightListDialogFragment.Companion.LIZ(supportFragmentManager, aLambdaS888S0100000_4, videoItemParams);
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        this.b = null;
        Query queryFind = getQuery().find(R.id.p4__res_0x7f0a6af6);
        queryFind.text("精彩看点");
        queryFind.clickListener(new ACListenerS42S0100000_4(this, 408));
        this.a = false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter, X.InterfaceC791860Uv7, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onLifecycleEvent(event);
        if (event == FluxComponentLifecycle.Event.ON_CREATE) {
            InterfaceC818090VwK componentContext = getComponentContext();
            if (componentContext != null && (view = componentContext.getView()) != null) {
                C09CJ.LIZ(view);
            } else {
                C1240920iHv.LIZJ("LongVideoHighlightTagModule view is null", null);
            }
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJJJJIZL(fragment, new AObjectS144S0100000_4(this, 195));
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            C792950Uws.LIZIZ(qLiveData, getQContext().lifecycleOwner(), getComponentContext(), new AObserverS238S0100000_4(this, 72));
        }
    }
}
