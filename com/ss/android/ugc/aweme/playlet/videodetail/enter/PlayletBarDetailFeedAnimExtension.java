package com.ss.android.ugc.aweme.playlet.videodetail.enter;

import X.AnonymousClass1463;
import X.C0Y1L;
import X.C1696930u9Q;
import X.C1698460uBt;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.playlet.videodetail.enter.PlayletBarDetailFeedAnimExtension;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes28.dex */
public final class PlayletBarDetailFeedAnimExtension extends DetailFeedAnimExtension<FeedParam> {
    public static final C1698460uBt Companion = new Object() { // from class: X.0uBt
    };
    public boolean fragmentInitialized;
    public IPlayerManager playerManager;

    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customExitingAnim() {
        C1696930u9Q.LIZ();
        return false;
    }

    private final void initPlayerManager() {
        this.playerManager = C0Y1L.LIZIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customEnteringAnim() {
        try {
            boolean zDoTransfer = doTransfer();
            C1696930u9Q.LIZ();
            return zDoTransfer;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.vid20.ent8.pla109", "cusent9ani1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public final void initFragmentIfNeeded() {
        final FragmentManager supportFragmentManager;
        final AnonymousClass1463 anonymousClass1463;
        if (this.fragmentInitialized || getActivity() == null || getActivity().getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || (supportFragmentManager = getActivity().getSupportFragmentManager()) == null) {
            return;
        }
        KeyEventDispatcher.Component activity = getActivity();
        if ((activity instanceof AnonymousClass1463) && (anonymousClass1463 = (AnonymousClass1463) activity) != null) {
            log("init fragment");
            if (!supportFragmentManager.isStateSaved()) {
                if (((Boolean) PlayletBottomBarEnterOptExperiment.LIZJ.getValue()).booleanValue()) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0LiL
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C490510J5i.LIZ(this.a.getActivity());
                            final PlayletBarDetailFeedAnimExtension playletBarDetailFeedAnimExtension = this.a;
                            final FragmentManager fragmentManager = supportFragmentManager;
                            final AnonymousClass1463 anonymousClass14632 = anonymousClass1463;
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0LiJ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (playletBarDetailFeedAnimExtension.getActivity().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED && !fragmentManager.isStateSaved()) {
                                        anonymousClass14632.LLLLIILL(playletBarDetailFeedAnimExtension.getDetailFeedContext().LJJIL());
                                    }
                                }
                            });
                        }
                    });
                } else {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0LiK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (this.a.getActivity().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED && !supportFragmentManager.isStateSaved()) {
                                anonymousClass1463.LLLLIILL(this.a.getDetailFeedContext().LJJIL());
                            }
                        }
                    });
                }
            } else {
                getActivity().finish();
            }
            this.fragmentInitialized = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0085 A[PHI: r10
      0x0085: PHI (r10v3 com.ss.android.ugc.aweme.feed.model.Aweme) = (r10v2 com.ss.android.ugc.aweme.feed.model.Aweme), (r10v4 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:32:0x0057, B:42:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v60, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean doTransfer() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.videodetail.enter.PlayletBarDetailFeedAnimExtension.doTransfer():boolean");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    public final void log(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" aid = ");
        sb.append(getFeedParam().getAid());
        sb.append("  previous page = ");
        sb.append(getFeedParam().getPreviousPage());
        ALog.i("PlayletBarEnter", StringBuilderCache.release(sb));
    }
}
