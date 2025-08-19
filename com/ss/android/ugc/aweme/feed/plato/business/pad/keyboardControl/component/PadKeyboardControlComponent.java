package com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.component;

import X.AnonymousClass1463;
import X.C1093670eSQ;
import X.C112J;
import X.C112K;
import X.C1656390t62;
import X.C1690660tzJ;
import X.C16EO;
import X.C21625919dW;
import X.C21626019dX;
import X.C21626119dY;
import X.C21626319da;
import X.C871930Y2i;
import X.InterfaceC1659530tB6;
import X.InterfaceC1965107g6;
import X.RunnableC21625819dV;
import android.app.Activity;
import android.app.Instrumentation;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.keva.KeyboardControlKeva;
import com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.popview.ShowKeyboardControllerGuideTrigger;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class PadKeyboardControlComponent extends AbsFeedComponent {
    public Toast j;
    public float k;
    public C1656390t62 l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9987m;
    public final Lazy n;
    public PthreadTimer o;
    public C21626319da p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PadKeyboardControlComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:292:0x05c8 A[PHI: r13
      0x05c8: PHI (r13v13 java.lang.String) = (r13v12 java.lang.String), (r13v14 java.lang.String) binds: [B:291:0x05c6, B:288:0x05bf] A[DONT_GENERATE, DONT_INLINE]] */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEventPadKeyEvent(X.C1348680l5j r23) {
        /*
            Method dump skipped, instructions count: 2054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.component.PadKeyboardControlComponent.onEventPadKeyEvent(X.0l5j):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        LJLJI("onCurrentPageDataChange");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBus.getDefault().unregister(this);
    }

    public final void LJJZ() {
        Integer num;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (num = currentAweme.duration) != null) {
            float fIntValue = this.k - (500000.0f / num.intValue());
            if (fIntValue < 0.0f) {
                fIntValue = 0.0f;
            }
            this.a.feedPlayerContext().seek(getCurrentAweme(), fIntValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        LJLJI("onPageSelected");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadKeyboardControlComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 335));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        LJLIL(4, "handlePauseP");
        if (LJJLIIJ() instanceof AnonymousClass1463) {
            C21625919dW.LIZJ = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        LJLJI("handleResumeP");
        if (LJJLIIJ() instanceof AnonymousClass1463) {
            C21625919dW.LIZJ = true;
        }
    }

    @Subscribe
    public final void hideKeyboardControllerGuide(C21626019dX c21626019dX) {
        View view;
        C21626319da c21626319da = this.p;
        if (c21626319da != null && (view = c21626319da.f) != null && view.getVisibility() == 0) {
            View view2 = c21626319da.f;
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, new RunnableC21625819dV(view2), 100L);
            }
            this.p = null;
        }
    }

    public final void LJLJI(String str) {
        String strLIZIZ = C16EO.LIZIZ(getCurrentAweme());
        C21625919dW.LIZ = strLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", save current aid: ");
        sb.append(strLIZIZ);
        LJLIL(4, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onConfigurationChanged(Configuration configuration) {
        if (configuration != null && configuration.keyboard == 2) {
            LJLIL(4, "current link keyboard");
            TrackerAttributionWrapper.LIZLLL("pad_keyboard_concat", "com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.mob.PadKeyboardControlMobUtils", "com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.mob.PadKeyboardControlMobUtils", "onKeyboardConcat", "()V", "0");
            EventBus.getDefault().post(new Object() { // from class: X.19dY
            });
        }
    }

    public final void LJL(boolean z) {
        if (this.a.getDialogControllerP().LJII()) {
            C1093670eSQ dialogControllerP = this.a.getDialogControllerP();
            if (dialogControllerP.LJII()) {
                dialogControllerP.k.dismiss();
            }
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LLJZ(getContext())) {
            if (z) {
                CommentServiceImpl.LLLL().LJJLL(getContext());
                return;
            } else {
                CommentServiceImpl.LLLL().LJIIJJI(getContext());
                return;
            }
        }
        Context context = getContext();
        if (context != null && DialogShowingManager.Companion.getInstance(context).isLongPressLayerShowing(true)) {
            Task.callInBackground(new Callable() { // from class: X.0XfQ
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    new Instrumentation().sendKeyDownUpSync(4);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        C1656390t62 c1656390t62;
        super.onCreate(bundle);
        EventBus.getDefault().register(this);
        Activity activityIfNecessary = ActivityUtil.getActivityIfNecessary(getContext());
        if (activityIfNecessary != null && (activityIfNecessary instanceof FragmentActivity)) {
            c1656390t62 = (C1656390t62) ViewModelProviders.of((FragmentActivity) activityIfNecessary).get(C1656390t62.class);
        } else {
            c1656390t62 = null;
        }
        this.l = c1656390t62;
        Activity activityP = this.a.getActivityP();
        if (activityP != null) {
            this.a.feedPlayerContext().observer((ComponentActivity) activityP, new FeedPlayContextObserver() { // from class: X.0mND
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.C0 | FeedPlayContextObserver.E0;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam feedResumePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    this.a.k = param.LJFF();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    this.a.LJLJI("onPlayPrepare");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
    }

    @Subscribe
    public final void onVideoPlayerEvent(C871930Y2i status) {
        String aid;
        PopupToast popupToast;
        Intrinsics.checkNotNullParameter(status, "status");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPlayerEvent, aid: ");
        sb.append(status.LJFF);
        sb.append(" ,status: ");
        sb.append(status.LIZJ);
        LJLIL(4, StringBuilderCache.release(sb));
        String str = status.LJFF;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str, aid)) {
            return;
        }
        int i = status.LIZJ;
        if ((i != 2 && i != 5) || (popupToast = (PopupToast) this.n.getValue()) == null) {
            return;
        }
        popupToast.hidePopupToast();
    }

    @Subscribe
    public final void showKeyboardControllerGuide(C21626119dY event) {
        final ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(event, "event");
        final VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
        if (!(verticalViewPagerLJFF instanceof InterfaceC1965107g6)) {
            return;
        }
        Fragment fragment = getFragment();
        View view = null;
        if (fragment != null) {
            view = fragment.getView();
        }
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && verticalViewPagerLJFF.getChildCount() != 0) {
            Object value = KeyboardControlKeva.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (!((Keva) value).getBoolean("key_is_show_guide", false)) {
                Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.component.PadKeyboardControlComponent.showKeyboardControllerGuide.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String currentAwemeId;
                        ViewGroup viewGroup2 = viewGroup;
                        InterfaceC1965107g6 interfaceC1965107g6 = (InterfaceC1965107g6) verticalViewPagerLJFF;
                        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
                        if (interfaceC1659530tB6 instanceof BaseListFragmentPanel) {
                            currentAwemeId = ((BaseListFragmentPanel) interfaceC1659530tB6).getCurrentAwemeId();
                            Intrinsics.checkNotNullExpressionValue(currentAwemeId, "getCurrentAwemeId(...)");
                        } else {
                            currentAwemeId = "getCurrentAwemeId error";
                        }
                        C21626319da c21626319da = new C21626319da(viewGroup2, interfaceC1965107g6, currentAwemeId, this.getEventType());
                        PadKeyboardControlComponent padKeyboardControlComponent = this;
                        padKeyboardControlComponent.p = c21626319da;
                        Fragment fragment2 = padKeyboardControlComponent.getFragment();
                        View view2 = c21626319da.f;
                        if ((view2 != null && view2.getVisibility() == 0) || fragment2 == null || this.LJJLIIJ() == null) {
                            return;
                        }
                        PopViewManager.LJIIIIZZ(fragment2, new String[]{"KeyboardControllerGuidePopViewRegistry"}, new ALambdaS875S0100000_44(c21626319da, 337));
                        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, this.LJJLIIJ(), fragment2), ShowKeyboardControllerGuideTrigger.LIZ);
                    }
                };
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
                if (interfaceC1659530tB6 instanceof BaseListFragmentPanel) {
                    ((BaseListFragmentPanel) interfaceC1659530tB6).postDelayed(runnable, 300L);
                }
            }
        }
    }

    public final void LJLIL(int i, String str) {
        CrashlyticsWrapper.log(i, FunctoolsKt.LIZIZ(this), str);
    }

    public static void LJLJJLL(PadKeyboardControlComponent padKeyboardControlComponent, Context context, int i) {
        Toast toast;
        Toast toast2 = padKeyboardControlComponent.j;
        if (toast2 != null) {
            toast2.cancel();
        }
        if (i != 0) {
            DuxToast.showText(context, i);
        }
        WeakReference<Toast> weakReference = DuxToast.lastShownToast;
        if (weakReference != null) {
            toast = weakReference.get();
        } else {
            toast = null;
        }
        padKeyboardControlComponent.j = toast;
    }
}
