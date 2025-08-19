package com.ss.ugc.android.editor.components.base.fullscreen;

import X.C0LYT;
import X.C0SNR;
import X.C0STD;
import X.C0STI;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C501510Jes;
import X.C726000STb;
import X.C818860VxZ;
import X.HandlerC729200ScF;
import X.InterfaceC1898360zOJ;
import X.InterfaceC727780SZx;
import X.InterfaceC728950Sbq;
import X.InterfaceC729300ScP;
import X.InterpolatorC729360ScV;
import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.editor.components.base.fullscreen.FullScreenDialog;
import com.ss.ugc.android.editor.components.base.fullscreen.transition.DavinciTransitionController;
import com.ss.ugc.android.editor.components.base.fullscreen.transition.DavinciViewPositionRect;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import com.ss.ugc.android.editor.track.frame.RefreshFrom;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import com.ss.ugc.android.editor.track.holder.VideoTrackHolder;
import com.ss.ugc.android.editor.track.widget.FrameScroller;
import com.ss.ugc.android.editor.track.widget.HorizontalScrollContainer;
import com.ss.ugc.android.editor.track.widget.MultiCustomTrackLayout;
import com.ss.ugc.android.editor.track.widget.ScrollState;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes10.dex */
public final class FullScreenDialog extends Dialog implements CoroutineScope {
    public final CoroutineContext coroutineContext;
    public final Lazy cusTomHandler$delegate;
    public DavinciTransitionController davinciTransitionController;
    public long defaultCurrentPosition;
    public boolean dismissing;
    public boolean entering;
    public FrameScroller frameScroller;
    public CommonGestureLayout gestureLayout;
    public HorizontalScrollContainer horizontalScrollContainer;
    public final INLEListenerCommon infoListener;
    public boolean isDrag;
    public boolean isVideoPlaying;
    public ImageView ivCover;
    public ImageView ivFullScreen;
    public ImageView ivPlay;
    public View ivTime;
    public int lastCacheRefreshScrollX;
    public INLEMediaSession mediaSession;
    public MultiCustomTrackLayout multiTrackLayout;
    public final Function1<Integer, Unit> mustUpdateScrollXListener;
    public NLEModel nleModel;
    public InterfaceC729300ScP onFullScreenDialogAnimationListener;
    public C0SNR onFullScreenDialogControlBarActionListener;
    public DavinciViewPositionRect originRect;
    public PopupWindow popupWindow;
    public View root;
    public final Function2<Integer, Integer, Unit> scrollChangeListener;
    public ViewParent surfaceParent;
    public SurfaceView surfaceView;
    public final Lazy videoFrameCache$delegate;

    public void com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final INLEListenerCommon getInfoListener() {
        return this.infoListener;
    }

    public final InterfaceC729300ScP getOnFullScreenDialogAnimationListener() {
        return this.onFullScreenDialogAnimationListener;
    }

    public final C0SNR getOnFullScreenDialogControlBarActionListener() {
        return this.onFullScreenDialogControlBarActionListener;
    }

    public final PopupWindow getPopupWindow() {
        return this.popupWindow;
    }

    public final Function2<Integer, Integer, Unit> getScrollChangeListener() {
        return this.scrollChangeListener;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final HandlerC729200ScF getCusTomHandler() {
        return (HandlerC729200ScF) this.cusTomHandler$delegate.getValue();
    }

    public final VideoFrameCache getVideoFrameCache() {
        return (VideoFrameCache) this.videoFrameCache$delegate.getValue();
    }

    public final void play() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEMediaSession iNLEMediaSession = this.mediaSession;
        if (iNLEMediaSession != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSession.LJIIIIZZ()) != null) {
            iNLEPlayerLJIIIIZZ.play();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        this.entering = false;
        this.dismissing = false;
        INLEMediaSession iNLEMediaSession = this.mediaSession;
        if (iNLEMediaSession != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSession.LJIIIIZZ()) != null) {
            iNLEPlayerLJIIIIZZ.L0(this.infoListener);
        }
        FrameScroller frameScroller = this.frameScroller;
        if (frameScroller != null) {
            frameScroller.setScrollChangeListener(null);
        }
        FrameScroller frameScroller2 = this.frameScroller;
        if (frameScroller2 != null) {
            frameScroller2.setMustUpdateScrollXListener(null);
        }
        DavinciTransitionController davinciTransitionController = this.davinciTransitionController;
        if (davinciTransitionController != null) {
            davinciTransitionController.LIZLLL();
        }
        QmiHandler.removeCallbacksAndMessages2(getCusTomHandler(), null);
        hidePopup();
        super.dismiss();
    }

    public final void initListener() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEMediaSession iNLEMediaSession = this.mediaSession;
        if (iNLEMediaSession != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSession.LJIIIIZZ()) != null) {
            iNLEPlayerLJIIIIZZ.P0(this.infoListener);
        }
        FrameScroller frameScroller = this.frameScroller;
        if (frameScroller != null) {
            frameScroller.setScrollChangeListener(this.scrollChangeListener);
        }
        FrameScroller frameScroller2 = this.frameScroller;
        if (frameScroller2 != null) {
            frameScroller2.setMustUpdateScrollXListener(this.mustUpdateScrollXListener);
        }
    }

    public final void reCoverBeforeDismiss() {
        long currentPosition;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEPlayer iNLEPlayerLJIIIIZZ2;
        ViewParent viewParent = this.surfaceParent;
        if (viewParent != null) {
            Intrinsics.checkNotNull(viewParent, "null cannot be cast to non-null type android.widget.FrameLayout");
            ((ViewGroup) viewParent).addView(this.surfaceView);
        }
        INLEMediaSession iNLEMediaSession = this.mediaSession;
        if (iNLEMediaSession != null && (iNLEPlayerLJIIIIZZ2 = iNLEMediaSession.LJIIIIZZ()) != null) {
            iNLEPlayerLJIIIIZZ2.pause();
        }
        INLEMediaSession iNLEMediaSession2 = this.mediaSession;
        if (iNLEMediaSession2 != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSession2.LJIIIIZZ()) != null) {
            currentPosition = iNLEPlayerLJIIIIZZ.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        seek(currentPosition, new INLEListenerSeek() { // from class: X.0SO3
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
            public final void LIZ(int i) {
                INLEPlayer iNLEPlayerLJIIIIZZ3;
                INLEPlayer iNLEPlayerLJIIIIZZ4;
                if (this.LIZ.isVideoPlaying) {
                    C724590SNq.LIZIZ.LIZ("key_mainViewModel").postValue(1);
                    INLEMediaSession iNLEMediaSession3 = this.LIZ.mediaSession;
                    if (iNLEMediaSession3 != null && (iNLEPlayerLJIIIIZZ4 = iNLEMediaSession3.LJIIIIZZ()) != null) {
                        iNLEPlayerLJIIIIZZ4.play();
                        return;
                    }
                    return;
                }
                C724590SNq.LIZIZ.LIZ("key_mainViewModel").postValue(3);
                INLEMediaSession iNLEMediaSession4 = this.LIZ.mediaSession;
                if (iNLEMediaSession4 == null || (iNLEPlayerLJIIIIZZ3 = iNLEMediaSession4.LJIIIIZZ()) == null) {
                    return;
                }
                iNLEPlayerLJIIIIZZ3.pause();
            }
        });
    }

    public final void setPopUp() {
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d0f61, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow((int) UIUtils.dip2Px(getContext(), 100.0f), (int) UIUtils.dip2Px(getContext(), 43.0f));
        this.popupWindow = popupWindow;
        popupWindow.setContentView(viewInflate);
    }

    private final void showOrHideBackground() {
        final View viewFindViewById = findViewById(R.id._35e_res_0x7f0ac34f);
        if (this.entering) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setStartOffset(200L);
            alphaAnimation.setDuration(200L);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0ScQ
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    viewFindViewById.setVisibility(0);
                }
            });
            viewFindViewById.startAnimation(alphaAnimation);
            return;
        }
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setFillAfter(true);
        alphaAnimation2.setDuration(200L);
        alphaAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: X.0ScR
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                viewFindViewById.setVisibility(8);
            }
        });
        viewFindViewById.startAnimation(alphaAnimation2);
    }

    private final void showOrHideBottom() {
        if (this.entering) {
            findViewById(R.id.fgb).setVisibility(0);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.2f, 1, 0.0f);
            translateAnimation.setDuration(200L);
            translateAnimation.setStartOffset(200L);
            translateAnimation.setFillAfter(true);
            translateAnimation.setInterpolator(new InterpolatorC729360ScV());
            findViewById(R.id.fgb).startAnimation(translateAnimation);
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0ScN
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    this.a.findViewById(R.id.fgb).setVisibility(0);
                }
            });
            return;
        }
        if (!this.dismissing) {
            return;
        }
        TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.2f);
        translateAnimation2.setDuration(200L);
        translateAnimation2.setFillAfter(true);
        translateAnimation2.setInterpolator(new InterpolatorC729360ScV());
        findViewById(R.id.fgb).startAnimation(translateAnimation2);
        translateAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: X.0ScO
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                this.a.findViewById(R.id.fgb).setVisibility(8);
            }
        });
    }

    public final void hidePopup() {
        PopupWindow popupWindow;
        View contentView;
        PopupWindow popupWindow2 = this.popupWindow;
        if (popupWindow2 != null && popupWindow2.isShowing() && (popupWindow = this.popupWindow) != null && (contentView = popupWindow.getContentView()) != null) {
            contentView.animate().alpha(0.0f).translationYBy(UIUtils.dip2Px(contentView.getContext(), 2.0f)).setDuration(100L).setInterpolator(new InterpolatorC729360ScV()).setListener(new Animator.AnimatorListener() { // from class: X.0ScK
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    PopupWindow popupWindow3 = this.a.getPopupWindow();
                    if (popupWindow3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow3);
                    }
                }
            });
        }
    }

    public final void initFramePanel() {
        NLETrack nLETrackLJJJLL;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        MultiCustomTrackLayout multiCustomTrackLayout = this.multiTrackLayout;
        Intrinsics.checkNotNull(multiCustomTrackLayout);
        C0LYT c0lyt = new C0LYT(multiCustomTrackLayout);
        getVideoFrameCache().LIZIZ(c0lyt);
        HorizontalScrollContainer horizontalScrollContainer = this.horizontalScrollContainer;
        if (horizontalScrollContainer != null) {
            horizontalScrollContainer.setOnScrollStateChangeListener(new InterfaceC727780SZx() { // from class: X.0SZy
                @Override // X.InterfaceC727780SZx
                public final void LIZ(ScrollState state, int i) {
                    Intrinsics.checkNotNullParameter(state, "state");
                }
            });
        }
        HorizontalScrollContainer horizontalScrollContainer2 = this.horizontalScrollContainer;
        if (horizontalScrollContainer2 != null) {
            NLEModel nLEModel = this.nleModel;
            Intrinsics.checkNotNull(nLEModel);
            horizontalScrollContainer2.LJJJLIIL(nLEModel.LJJJLZIJ() / 1000);
        }
        C0STI c0sti = new C0STI() { // from class: X.0ScH
            @Override // X.C0STI
            public final List<Long> LIZIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C0STI
            public final Bitmap LIZ(int i, String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                VideoFrameCache videoFrameCache = this.LIZ.getVideoFrameCache();
                videoFrameCache.getClass();
                return videoFrameCache.LJFF(i, C548350LVu.LIZIZ(path), path);
            }
        };
        MultiCustomTrackLayout multiCustomTrackLayout2 = this.multiTrackLayout;
        if (multiCustomTrackLayout2 != null) {
            multiCustomTrackLayout2.s = null;
            multiCustomTrackLayout2.f14171t = c0sti;
            multiCustomTrackLayout2.setMultiTrackListener(new C0STD() { // from class: X.0SRj
                @Override // X.C0SSA
                public final void H(int i) {
                }

                @Override // X.C0STD
                public final void LIZ() {
                }

                @Override // X.C0STD
                public final void LJJIFFI() {
                }

                @Override // X.C0STD
                public final void LJJIIJ(NLETrackSlot slot, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(slot, "slot");
                }

                @Override // X.C0STD
                public final void LJJJJLL(NLETrackSlot slot, NLETrackSlot nextSlot) {
                    Intrinsics.checkNotNullParameter(slot, "slot");
                    Intrinsics.checkNotNullParameter(nextSlot, "nextSlot");
                }

                @Override // X.C0SSA
                public final void LJJJLIIL(long j) {
                }

                @Override // X.C0STD
                public final void LLIIIILZ() {
                }

                @Override // X.C0STD
                public final void LLIIZ(NLETrackSlot nLETrackSlot, TrackStyle style, boolean z) {
                    Intrinsics.checkNotNullParameter(style, "style");
                }

                @Override // X.C0STD
                public final void LLLFZ(String frameId) {
                    Intrinsics.checkNotNullParameter(frameId, "frameId");
                }

                @Override // X.C0STD
                public final void LLLLILI(long j) {
                }

                @Override // X.C0STD
                public final void b(NLETrackSlot nLETrackSlot, boolean z) {
                }

                @Override // X.C0STD
                public final void o1(NLETrackSlot slot, int i, int i2) {
                    Intrinsics.checkNotNullParameter(slot, "slot");
                }

                @Override // X.C0SSA
                public final void setFingerStopListener(Function1<? super Integer, Unit> listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // X.C0SSA
                public final void setOnBlankClickListener(View.OnClickListener onClickListener) {
                }

                @Override // X.C0SSA
                public final void setOnScrollStateChangeListener(InterfaceC727780SZx interfaceC727780SZx) {
                }

                @Override // X.C0SSA
                public final void setSacleGestureDetector(C2312451FWu c2312451FWu) {
                }

                @Override // X.C0SSA
                public final void setTimelineScale(float f) {
                }

                @Override // X.C0SSA
                public final void w(int i) {
                }

                @Override // X.C0STD
                public final int LJJIIZ() {
                    FrameScroller frameScroller = this.a.frameScroller;
                    Intrinsics.checkNotNull(frameScroller);
                    return frameScroller.getScrollX();
                }

                @Override // X.C0SSA
                public final void LJLL(int i) {
                    HorizontalScrollContainer horizontalScrollContainer3 = this.a.horizontalScrollContainer;
                    if (horizontalScrollContainer3 != null) {
                        horizontalScrollContainer3.LJLL(i);
                    }
                }

                @Override // X.C0SSA
                public final void LJJJ(int i, int i2, boolean z, boolean z2, boolean z3) {
                    HorizontalScrollContainer horizontalScrollContainer3 = this.a.horizontalScrollContainer;
                    if (horizontalScrollContainer3 != null) {
                        horizontalScrollContainer3.LJJJ(i, i2, z, z2, z3);
                    }
                }
            });
        }
        NLEModel nLEModel2 = this.nleModel;
        if (nLEModel2 == null || (nLETrackLJJJLL = nLEModel2.LJJJLL()) == null || (arrayListLJJLIIJ = nLETrackLJJJLL.LJJLIIJ()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new FullScreenDialog$initFramePanel$3$1(this, arrayListLJJLIIJ, null), 2, null);
        c0lyt.c = arrayListLJJLIIJ;
        getVideoFrameCache().LJI(false, RefreshFrom.UNKNOWN);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        NLEPlayerState nLEPlayerStateState;
        boolean z;
        boolean z2;
        INLEMediaSession iNLEMediaSession;
        INLEMediaRuntime iNLEMediaRuntimeLJI;
        Bitmap bitmapLJJI;
        INLEMediaSession iNLEMediaSession2;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEPlayer iNLEPlayerLJIIIIZZ2;
        INLEPlayer iNLEPlayerLJIIIIZZ3;
        if (this.dismissing || this.entering) {
            return;
        }
        this.dismissing = true;
        INLEMediaSession iNLEMediaSession3 = this.mediaSession;
        NLEPlayerState nLEPlayerStateState2 = null;
        if (iNLEMediaSession3 != null && (iNLEPlayerLJIIIIZZ3 = iNLEMediaSession3.LJIIIIZZ()) != null) {
            nLEPlayerStateState = iNLEPlayerLJIIIIZZ3.state();
        } else {
            nLEPlayerStateState = null;
        }
        if (nLEPlayerStateState == NLEPlayerState.PAUSED) {
            z = true;
        } else {
            z = false;
        }
        INLEMediaSession iNLEMediaSession4 = this.mediaSession;
        if (iNLEMediaSession4 != null && (iNLEPlayerLJIIIIZZ2 = iNLEMediaSession4.LJIIIIZZ()) != null) {
            nLEPlayerStateState2 = iNLEPlayerLJIIIIZZ2.state();
        }
        if (nLEPlayerStateState2 == NLEPlayerState.STARTED) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isVideoPlaying = z2;
        if (!z && (iNLEMediaSession2 = this.mediaSession) != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSession2.LJIIIIZZ()) != null) {
            iNLEPlayerLJIIIIZZ.pause();
        }
        ImageView imageView = this.ivCover;
        if ((imageView == null || imageView.getVisibility() != 0) && (iNLEMediaSession = this.mediaSession) != null && (iNLEMediaRuntimeLJI = iNLEMediaSession.LJI()) != null && (bitmapLJJI = iNLEMediaRuntimeLJI.LJJI()) != null) {
            ImageView imageView2 = this.ivCover;
            if (imageView2 != null) {
                imageView2.setImageBitmap(bitmapLJJI);
            }
            ImageView imageView3 = this.ivCover;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
        }
        showOrHideBottom();
        showOrHideBackground();
        DavinciTransitionController davinciTransitionController = this.davinciTransitionController;
        if (davinciTransitionController != null) {
            davinciTransitionController.LIZJ(new InterfaceC1898360zOJ() { // from class: X.0ScC
                @Override // X.InterfaceC1898360zOJ
                public final void LIZIZ(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // X.InterfaceC1898360zOJ
                public final void LIZLLL(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // X.InterfaceC1898360zOJ
                public final void LIZ() {
                    this.LIZ.getVideoFrameCache().LIZJ();
                    this.LIZ.reCoverBeforeDismiss();
                    InterfaceC729300ScP onFullScreenDialogAnimationListener = this.LIZ.getOnFullScreenDialogAnimationListener();
                    if (onFullScreenDialogAnimationListener != null) {
                        onFullScreenDialogAnimationListener.LIZIZ();
                    }
                    this.LIZ.getCusTomHandler().sendEmptyMessageDelayed(600, 50L);
                }

                @Override // X.InterfaceC1898360zOJ
                public final void LIZJ() {
                    this.LIZ.getCusTomHandler().sendEmptyMessage(0);
                    InterfaceC729300ScP onFullScreenDialogAnimationListener = this.LIZ.getOnFullScreenDialogAnimationListener();
                    if (onFullScreenDialogAnimationListener != null) {
                        onFullScreenDialogAnimationListener.LIZLLL();
                    }
                    this.LIZ.changeStatus(true);
                    JobKt__JobKt.cancel$default(this.LIZ.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void show() {
        ViewParent parent;
        if (this.entering || this.mediaSession == null) {
            return;
        }
        INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        INLEMediaSession iNLEMediaSession = this.mediaSession;
        Intrinsics.checkNotNull(iNLEMediaSession);
        Bitmap bitmapLJJI = iNLEMediaSession.LJI().LJJI();
        ImageView imageView = this.ivCover;
        if (imageView != null) {
            imageView.setImageBitmap(bitmapLJJI);
        }
        ImageView imageView2 = this.ivCover;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        SurfaceView surfaceView = this.surfaceView;
        if (surfaceView != null) {
            parent = surfaceView.getParent();
        } else {
            parent = null;
        }
        this.surfaceParent = parent;
        this.entering = true;
        INLEMediaSession iNLEMediaSession2 = this.mediaSession;
        Intrinsics.checkNotNull(iNLEMediaSession2);
        long currentPosition = iNLEMediaSession2.LJIIIIZZ().getCurrentPosition();
        this.defaultCurrentPosition = currentPosition;
        seek(currentPosition, null);
        INLEMediaSession iNLEMediaSession3 = this.mediaSession;
        Intrinsics.checkNotNull(iNLEMediaSession3);
        iNLEMediaSession3.LJIIIIZZ().pause();
        showOrHideBottom();
        showOrHideBackground();
        DavinciViewPositionRect davinciViewPositionRect = this.originRect;
        if (davinciViewPositionRect != null) {
            DavinciTransitionController davinciTransitionController = this.davinciTransitionController;
            if (davinciTransitionController != null) {
                davinciTransitionController.LJFF = true;
                Intrinsics.checkNotNull(davinciViewPositionRect);
                davinciTransitionController.LJ = davinciViewPositionRect;
                davinciTransitionController.LIZIZ(new InterfaceC1898360zOJ() { // from class: X.0ScI
                    @Override // X.InterfaceC1898360zOJ
                    public final void LIZLLL(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // X.InterfaceC1898360zOJ
                    public final void LIZJ() {
                        InterfaceC729300ScP onFullScreenDialogAnimationListener = this.LIZ.getOnFullScreenDialogAnimationListener();
                        if (onFullScreenDialogAnimationListener != null) {
                            onFullScreenDialogAnimationListener.LIZ();
                        }
                    }

                    @Override // X.InterfaceC1898360zOJ
                    public final void LIZ() {
                        SurfaceView surfaceView2 = this.LIZ.surfaceView;
                        if (surfaceView2 != null) {
                            surfaceView2.setVisibility(8);
                        }
                        C501510Jes.LIZ(100L, new ALambdaS848S0100000_17(this.LIZ, 1363));
                    }

                    @Override // X.InterfaceC1898360zOJ
                    public final void LIZIZ(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.LIZ.entering = false;
                    }
                });
            }
        } else {
            this.entering = false;
            InterfaceC729300ScP interfaceC729300ScP = this.onFullScreenDialogAnimationListener;
            if (interfaceC729300ScP != null) {
                interfaceC729300ScP.LIZJ();
            }
            changeStatus(false);
            getCusTomHandler().sendEmptyMessageDelayed(4, 50L);
        }
        HorizontalScrollContainer horizontalScrollContainer = this.horizontalScrollContainer;
        if (horizontalScrollContainer != null) {
            horizontalScrollContainer.H((int) ((this.defaultCurrentPosition / 1000.0f) * C726000STb.LIZIZ()));
        }
        FrameScroller frameScroller = this.frameScroller;
        Intrinsics.checkNotNull(frameScroller);
        updateScrollX$default(this, frameScroller.getScrollX(), false, true, 2, null);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        attributes.height = -1;
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        window2.setAttributes(attributes);
    }

    public final void setOnFullScreenDialogAnimationListener(InterfaceC729300ScP interfaceC729300ScP) {
        this.onFullScreenDialogAnimationListener = interfaceC729300ScP;
    }

    public final void setOnFullScreenDialogControlBarActionListener(C0SNR c0snr) {
        this.onFullScreenDialogControlBarActionListener = c0snr;
    }

    public final void setPopupWindow(PopupWindow popupWindow) {
        this.popupWindow = popupWindow;
    }

    public static void INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(FullScreenDialog fullScreenDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fullScreenDialog, false);
        }
        fullScreenDialog.com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog__hide$___twin___();
    }

    public static void com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(FullScreenDialog fullScreenDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fullScreenDialog, true);
        }
        fullScreenDialog.com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog__onStart$___twin___();
    }

    public static void com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(FullScreenDialog fullScreenDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fullScreenDialog, false);
        }
        fullScreenDialog.com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog__onStop$___twin___();
    }

    public final void setSystemBarColor(int i) {
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
        }
    }

    public static void INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public final void setBottomMargin(int i) {
        View viewFindViewById = findViewById(R.id.fgb);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, marginLayoutParams);
    }

    public static void INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public static void INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_ugc_android_editor_components_base_fullscreen_FullScreenDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    public final void changeStatus(boolean z) {
        ViewParent parent;
        SurfaceView surfaceView = this.surfaceView;
        if (surfaceView != null) {
            parent = surfaceView.getParent();
        } else {
            parent = null;
        }
        if (z) {
            findViewById(R.id.i41).setVisibility(8);
            if (parent != null && (parent instanceof FrameLayout)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.surfaceView);
                return;
            }
            return;
        }
        if (parent != null && (parent instanceof FrameLayout)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.surfaceView);
        }
        ((ViewGroup) findViewById(R.id.i41)).addView(this.surfaceView);
        findViewById(R.id.i41).setVisibility(0);
        CommonGestureLayout commonGestureLayout = this.gestureLayout;
        if (commonGestureLayout != null) {
            commonGestureLayout.setEnableTouchEvent(true);
        }
        CommonGestureLayout commonGestureLayout2 = this.gestureLayout;
        if (commonGestureLayout2 == null) {
            return;
        }
        commonGestureLayout2.setOnGestureListener(new InterfaceC728950Sbq() { // from class: X.0ScB
            @Override // X.InterfaceC728950Sbq
            public final boolean onDoubleClick(MotionEvent motionEvent) {
                return false;
            }

            @Override // X.InterfaceC728950Sbq
            public final void onPointerDown() {
            }

            @Override // X.InterfaceC728950Sbq
            public final void onPointerUp() {
            }

            @Override // X.InterfaceC728950Sbq
            public final void onRotation(float f) {
            }

            @Override // X.InterfaceC728950Sbq
            public final void onScale(float f) {
            }

            @Override // X.InterfaceC728950Sbq
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                return false;
            }

            @Override // X.InterfaceC728950Sbq
            public final void onDown(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // X.InterfaceC728950Sbq
            public final boolean onInterceptTouchEvent(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }

            @Override // X.InterfaceC728950Sbq
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.InterfaceC728950Sbq
            public final void onUp(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                FullScreenDialog fullScreenDialog = this.a;
                if (fullScreenDialog.isDrag) {
                    fullScreenDialog.onBackPressed();
                }
            }

            @Override // X.InterfaceC728950Sbq
            public final boolean LJJIIZ(float f, float f2, int i) {
                NLEPlayerState nLEPlayerStateState;
                INLEMediaSession iNLEMediaSession;
                INLEPlayer iNLEPlayerLJIIIIZZ;
                INLEPlayer iNLEPlayerLJIIIIZZ2;
                FullScreenDialog fullScreenDialog = this.a;
                if (fullScreenDialog.dismissing || fullScreenDialog.entering || i > 1) {
                    return false;
                }
                INLEMediaSession iNLEMediaSession2 = fullScreenDialog.mediaSession;
                if (iNLEMediaSession2 != null && (iNLEPlayerLJIIIIZZ2 = iNLEMediaSession2.LJIIIIZZ()) != null) {
                    nLEPlayerStateState = iNLEPlayerLJIIIIZZ2.state();
                } else {
                    nLEPlayerStateState = null;
                }
                if (nLEPlayerStateState != NLEPlayerState.PAUSED && (iNLEMediaSession = this.a.mediaSession) != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSession.LJIIIIZZ()) != null) {
                    iNLEPlayerLJIIIIZZ.pause();
                }
                FullScreenDialog fullScreenDialog2 = this.a;
                fullScreenDialog2.isDrag = true;
                ImageView imageView = fullScreenDialog2.ivCover;
                if (imageView == null || imageView.getVisibility() != 0) {
                    INLEMediaSession iNLEMediaSession3 = this.a.mediaSession;
                    Intrinsics.checkNotNull(iNLEMediaSession3);
                    Bitmap bitmapLJJI = iNLEMediaSession3.LJI().LJJI();
                    ImageView imageView2 = this.a.ivCover;
                    if (imageView2 != null) {
                        imageView2.setImageBitmap(bitmapLJJI);
                    }
                    ImageView imageView3 = this.a.ivCover;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    this.a.findViewById(R.id.i41).setVisibility(4);
                }
                ImageView imageView4 = this.a.ivCover;
                if (imageView4 != null) {
                    imageView4.setTranslationX(imageView4.getTranslationX() + f);
                    imageView4.setTranslationY(imageView4.getTranslationY() + f2);
                }
                return true;
            }
        });
    }

    public final void showPopUp(long j) {
        TextView textView;
        View contentView;
        View contentView2;
        if (this.mediaSession == null) {
            return;
        }
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null && (contentView2 = popupWindow.getContentView()) != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.tv_content);
        } else {
            textView = null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("mm:ss", Locale.US);
        String str = simpleDateFormat.format(Long.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Intrinsics.checkNotNull(this.mediaSession);
        String str2 = simpleDateFormat.format(Float.valueOf(r0.LJIIIIZZ().getDuration() / 1000.0f));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" / ");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (textView != null) {
            textView.setText(strRelease);
        }
        PopupWindow popupWindow2 = this.popupWindow;
        if (popupWindow2 != null && popupWindow2.isShowing()) {
            getCusTomHandler().sendEmptyMessage(1);
            return;
        }
        PopupWindow popupWindow3 = this.popupWindow;
        if (popupWindow3 != null && (contentView = popupWindow3.getContentView()) != null) {
            contentView.setTranslationY(UIUtils.dip2Px(contentView.getContext(), -2.0f));
            contentView.setAlpha(0.0f);
            contentView.animate().alpha(1.0f).setDuration(300L).setInterpolator(new InterpolatorC729360ScV()).setListener(new Animator.AnimatorListener() { // from class: X.0ScE
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    int[] iArr = new int[2];
                    View view = this.a.ivTime;
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    }
                    PopupWindow popupWindow4 = this.a.getPopupWindow();
                    if (popupWindow4 != null) {
                        View view2 = this.a.ivTime;
                        int i = iArr[0];
                        Intrinsics.checkNotNull(view2);
                        int width = i + (view2.getWidth() / 2);
                        PopupWindow popupWindow5 = this.a.getPopupWindow();
                        Intrinsics.checkNotNull(popupWindow5);
                        int width2 = width - (popupWindow5.getWidth() / 2);
                        int i2 = iArr[1];
                        PopupWindow popupWindow6 = this.a.getPopupWindow();
                        Intrinsics.checkNotNull(popupWindow6);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow4, view2, 0, width2, (i2 - popupWindow6.getHeight()) - C0SW2.LIZ(60.0f));
                    }
                    this.a.getCusTomHandler().sendEmptyMessage(1);
                }
            }).start();
        }
    }

    public final void seek(long j, INLEListenerSeek iNLEListenerSeek) {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        Integer numValueOf;
        INLEMediaSession iNLEMediaSession = this.mediaSession;
        if ((iNLEMediaSession == null || (iNLEPlayerLJIIIIZZ = iNLEMediaSession.LJIIIIZZ()) == null || (numValueOf = Integer.valueOf(iNLEPlayerLJIIIIZZ.R0(j, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, iNLEListenerSeek))) == null || numValueOf.intValue() != 0) && iNLEListenerSeek != null) {
            iNLEListenerSeek.LIZ(-1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cusTomHandler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1361));
        this.coroutineContext = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.videoFrameCache$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1364));
        this.infoListener = new INLEListenerCommon() { // from class: com.ss.ugc.android.editor.components.base.fullscreen.FullScreenDialog$infoListener$1
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
            public final void LLIIIL(int i2, long j, float f, String str) {
                C501510Jes.LIZIZ(0L, new ALambdaS848S0100000_17(this.a, 1362));
                if (i2 == 4133 && j == 0) {
                    FrameScroller frameScroller = this.a.frameScroller;
                    int scrollX = 0;
                    if (frameScroller != null && frameScroller.getScrollX() == ((int) (C726000STb.LIZIZ() * f))) {
                        return;
                    }
                    HorizontalScrollContainer horizontalScrollContainer = this.a.horizontalScrollContainer;
                    if (horizontalScrollContainer != null) {
                        horizontalScrollContainer.H((int) (f * C726000STb.LIZIZ()));
                    }
                    FullScreenDialog fullScreenDialog = this.a;
                    FrameScroller frameScroller2 = fullScreenDialog.frameScroller;
                    if (frameScroller2 != null) {
                        scrollX = frameScroller2.getScrollX();
                    }
                    FullScreenDialog.updateScrollX$default(fullScreenDialog, scrollX, false, false, 6, null);
                }
            }
        };
        this.scrollChangeListener = new ALambdaS954S0100000_17(this, 182);
        this.mustUpdateScrollXListener = new ALambdaS901S0100000_17(this, 984);
    }

    private final void updateScrollX(int i, boolean z, boolean z2) {
        MultiCustomTrackLayout multiCustomTrackLayout = this.multiTrackLayout;
        if (multiCustomTrackLayout != null) {
            multiCustomTrackLayout.LJFF(i);
        }
        if (Math.abs(i - this.lastCacheRefreshScrollX) >= VideoTrackHolder.i || z) {
            getVideoFrameCache().LJI(z2, RefreshFrom.UNKNOWN);
            this.lastCacheRefreshScrollX = i;
        }
    }

    public static /* synthetic */ void updateScrollX$default(FullScreenDialog fullScreenDialog, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        fullScreenDialog.updateScrollX(i, z, z2);
    }
}
