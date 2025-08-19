package com.ss.android.ugc.aweme.im.feedguide.unreadshare;

import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.AbstractC1055540dSv;
import X.AbstractC816780VuD;
import X.C1073850dwS;
import X.C1075730dzU;
import X.C1655810t56;
import X.C19452010wl;
import X.C412060Fyz;
import X.C471180ISz;
import X.C816770VuC;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS254S0100000_24;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.HintConfig;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.experiment.CollectExposeUISizeSetting;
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
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.view.CommentEmojiBar;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import defpackage.v2;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS1010S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class CommentBottomInputPresenter extends AbstractC816780VuD implements IFeedBottomBtnPresenter {
    public static float B = 48.0f;
    public boolean A;
    public final String n;
    public final IFeedBottomBtnAbility o;
    public long p;
    public View q;
    public MentionEditText r;
    public AvatarImageView s;

    /* renamed from: t, reason: collision with root package name */
    public CommentEmojiBar f10586t;
    public ICommentInputManager u;
    public float v;
    public int w;
    public final boolean x = true;
    public CommentEmoji y;
    public LinearLayout z;

    @Override // X.C818380Vwn
    public final boolean U() {
        return true;
    }

    public void V(CommentEmoji commentEmoji) {
        Intrinsics.checkNotNullParameter(commentEmoji, "commentEmoji");
    }

    public String X() {
        return UGCMonitor.EVENT_COMMENT;
    }

    public void Z(AvatarImageView avatarImageView) {
    }

    public boolean a0() {
        return false;
    }

    public void c0() {
    }

    public void d0() {
    }

    public void e0(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.InterfaceC816740Vu9
    public boolean shouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        return IFeedBottomBtnPresenter.DefaultImpls.provideShowTrackParams(this);
    }

    @Override // X.C818380Vwn
    public void unBind() {
        ICommentInputManager iCommentInputManager;
        if (this.x && (iCommentInputManager = this.u) != null) {
            iCommentInputManager.destroy();
        }
        View view = this.q;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void tryMobFeedButtonClick() {
        if (a0()) {
            IFeedBottomBtnAbility iFeedBottomBtnAbility = this.o;
            if (iFeedBottomBtnAbility != null) {
                iFeedBottomBtnAbility.LIZJ(false, BtnUnitType.CUSTOM, null);
                return;
            }
            return;
        }
        String str = this.n;
        if (str == null) {
            return;
        }
        Lazy lazy = BottomActionTracker.LIZ;
        BottomActionTracker.LIZIZ(str, this.j, this.h, null, null, null, false, false, null);
    }

    public final void Y() {
        String aid;
        View view = this.q;
        if (view != null && view.getVisibility() == 8) {
            IFeedBottomBtnAbility iFeedBottomBtnAbility = this.o;
            if (iFeedBottomBtnAbility != null) {
                iFeedBottomBtnAbility.LIZIZ();
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(this, 32));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.q, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.play(valueAnimatorOfFloat).with(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0dzR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.q;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = this.a.q;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                View view4 = this.a.q;
                if (view4 != null) {
                    layoutParams = view4.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = (int) this.a.v;
                    }
                } else {
                    layoutParams = null;
                }
                View view5 = this.a.q;
                if (view5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams);
                }
                IFeedBottomBtnAbility iFeedBottomBtnAbility2 = this.a.o;
                if (iFeedBottomBtnAbility2 != null) {
                    iFeedBottomBtnAbility2.LIZIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.q;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = this.a.q;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                View view4 = this.a.q;
                if (view4 != null) {
                    layoutParams = view4.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = (int) this.a.v;
                    }
                } else {
                    layoutParams = null;
                }
                View view5 = this.a.q;
                if (view5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams);
                }
                IFeedBottomBtnAbility iFeedBottomBtnAbility2 = this.a.o;
                if (iFeedBottomBtnAbility2 != null) {
                    iFeedBottomBtnAbility2.LIZIZ();
                }
            }
        });
        animatorSet.start();
        String str = this.h;
        Aweme aweme = this.j;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.k;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        C412060Fyz.LIZIZ(1, str, aid, aid2);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVirtualAvatarChange(C1075730dzU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Z(this.s);
    }

    @Override // X.AbstractC816780VuD, X.InterfaceC816740Vu9
    public final void setModuleVisibility(int i) {
        if (a0()) {
            handleModuleVisibility(0);
        } else {
            C816770VuC.LIZJ(this, 0);
        }
    }

    public static String W(Aweme aweme) {
        List<IMShareRecordStruct> list;
        if (aweme == null) {
            return "";
        }
        IMShareStruct iMShareStruct = aweme.imShare;
        if (iMShareStruct == null || (list = iMShareStruct.shareRecords) == null || list.size() <= 0 || list.get(0) == null) {
            return null;
        }
        return list.get(0).shareId;
    }

    public final void tryMobFeedButtonShow(boolean z) {
        View view;
        if (!a0() && this.n != null && this.A && hasBind()) {
            if (!z || ((view = this.q) != null && view.getVisibility() == 0)) {
                this.A = false;
                Lazy lazy = BottomActionTracker.LIZ;
                BottomActionTracker.LIZLLL(this.n, this.j, this.h, null, null, false, null);
            }
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public void observeVM(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        e0(fragment);
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData3 = feedItemFragmentVM2.s) != null) {
            qLiveData3.observe(fragment, new AObserverS254S0100000_24(this, 29));
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData2 = c1655810t56.f3556m) != null) {
            qLiveData2.observe(fragment, new AObserverS254S0100000_24(this, 30));
        }
        if (this.n != null && (feedItemFragmentVM = this.e) != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS254S0100000_24(this, 28));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFollowStatusUpdate(FollowStatus status) {
        View view;
        Intrinsics.checkNotNullParameter(status, "status");
        Aweme aweme = this.j;
        if (aweme != null && TextUtils.equals(status.getUserId(), aweme.getAuthorUid()) && status.isFollowSuccess() && C816770VuC.LIZIZ(this.q)) {
            User author = aweme.getAuthor();
            if (author != null) {
                author.setFollowStatus(status.getFollowStatus());
            }
            if (status.getFollowStatus() == 0 && RelationService.INSTANCE.feedService().LIZIZ(aweme, this.h) && (view = this.q) != null) {
                view.setVisibility(8);
            }
        }
    }

    @Override // X.C818380Vwn
    public void bind(VideoItemParams videoItemParams) {
        String aid;
        HashMap<String, Integer> map;
        Integer num;
        if ((!(this instanceof UnreadShareIMReplyPresenter)) && a0()) {
            String str = this.h;
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (str != null && aid != null && (map = C412060Fyz.LIZ.get(str)) != null && map.containsKey(aid) && (num = map.get(aid)) != null && num.intValue() == 0) {
                IFeedBottomBtnAbility iFeedBottomBtnAbility = this.o;
                if (iFeedBottomBtnAbility != null) {
                    iFeedBottomBtnAbility.showBtn(AFLambdaS382S0000000_24.get$arr$(92));
                }
                View view = this.q;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
        }
        if (this.x) {
            Fragment fragment = this.c;
            if (fragment != null) {
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                fragment.hashCode();
                CommentInputManager commentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, new AbstractC1055390dSg() { // from class: X.0dxU
                    @Override // X.AbstractC1055390dSg
                    public final InterfaceC1052840dOZ LIZ() {
                        return new InterfaceC1052840dOZ(this.LIZ) { // from class: X.0dxT
                            @Override // X.InterfaceC1052840dOZ
                            public final void h() {
                            }

                            @Override // X.InterfaceC1052840dOZ
                            public final void seek(float f) {
                            }

                            @Override // X.InterfaceC1052840dOZ
                            public final boolean LLIL() {
                                return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                            }

                            @Override // X.InterfaceC1052840dOZ
                            public final boolean LLILLIZIL(C1053950dQM c1053950dQM) {
                                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                                return true;
                            }

                            @Override // X.InterfaceC1052840dOZ
                            public final boolean B(C1053950dQM c1053950dQM) {
                                if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                                    return true;
                                }
                                return false;
                            }

                            {
                                VideoItemParams videoItemParams2;
                                InterfaceC1659530tB6 interfaceC1659530tB6;
                                FeedPlayerContext feedPlayerContext;
                                final PublishSubject publishSubjectCreate = PublishSubject.create();
                                Fragment fragment2 = commentBottomInputPresenter.c;
                                if (fragment2 != null && (videoItemParams2 = commentBottomInputPresenter.videoItemParams) != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                                    feedPlayerContext.observer(fragment2, new FeedPlayContextObserver() { // from class: X.0mMC
                                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                        public final void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
                                        }

                                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                        public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
                                        }

                                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                                        public final long getFeedPlayerContextFlags() {
                                            return FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.F0;
                                        }

                                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                        public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                                            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                                        }

                                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                        public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                                            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                                        }

                                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                        public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                                            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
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
                                        public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                                            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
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
                                        public final void LI(FeedPausePlayParam param) {
                                            Intrinsics.checkNotNullParameter(param, "param");
                                            publishSubjectCreate.onNext(0);
                                        }

                                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                        public final void Na(FeedResumePlayParam param) {
                                            Intrinsics.checkNotNullParameter(param, "param");
                                            publishSubjectCreate.onNext(2);
                                        }

                                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                        public final void ip(FeedPlayCompletedParam param) {
                                            Intrinsics.checkNotNullParameter(param, "param");
                                            publishSubjectCreate.onNext(3);
                                        }

                                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                        public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str2) {
                                            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str2);
                                        }

                                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                        public final void Xu(FeedPlayProgressParam param, String str2, boolean z) {
                                            Intrinsics.checkNotNullParameter(param, "param");
                                        }
                                    });
                                }
                                Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "also(...)");
                            }
                        };
                    }

                    @Override // X.AbstractC1055390dSg
                    public final Aweme LIZIZ() {
                        return this.LIZ.j;
                    }

                    @Override // X.AbstractC1055390dSg
                    public final Integer LIZJ() {
                        return 8;
                    }

                    @Override // X.AbstractC1055390dSg
                    public final String LJ() {
                        return this.LIZ.h;
                    }
                }, CommentPublishScene.COMMENT_QUICKLY, null);
                this.u = commentInputManagerLLJLLIL;
                if (commentInputManagerLLJLLIL != null) {
                    commentInputManagerLLJLLIL.LJIILJJIL();
                    commentInputManagerLLJLLIL.LJIIJ(this.r, "commentInputManager_edit");
                    commentInputManagerLLJLLIL.LJIILL(new ICmtInputManagerParam() { // from class: X.0djr
                        @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                        public final void updateParam(CommentInputParam commentInputParam) {
                            if (commentInputParam != null) {
                                C1054510dRG c1054510dRG = commentInputParam.LJFF;
                                if (c1054510dRG != null) {
                                    c1054510dRG.LIZ = this.LIZ.h;
                                }
                                C1054510dRG c1054510dRG2 = commentInputParam.LJFF;
                                if (c1054510dRG2 != null) {
                                    c1054510dRG2.LIZIZ = this.LIZ.i;
                                }
                                HintConfig hintConfig = commentInputParam.LJI;
                                if (hintConfig != null) {
                                    this.LIZ.getClass();
                                    hintConfig.customAllHint("评论...");
                                }
                            }
                        }
                    });
                    commentInputManagerLLJLLIL.build();
                }
                ICommentInputManager iCommentInputManager = this.u;
                if (iCommentInputManager != null) {
                    iCommentInputManager.LIZJ(new OnKeyBoardService() { // from class: X.0deF
                        @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                        public final void LJ(boolean z, CommentMobParameters commentMobParameters) {
                            Integer numValueOf;
                            User author;
                            if (commentMobParameters != null) {
                                Aweme aweme2 = this.LIZ.j;
                                if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                                    numValueOf = Integer.valueOf(author.getFollowStatus());
                                } else {
                                    numValueOf = null;
                                }
                                commentMobParameters.setRelationTag(String.valueOf(numValueOf));
                            }
                            this.LIZ.getClass();
                            CommentService.LIZ.getClass();
                            CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                            CommentBottomInputPresenter commentBottomInputPresenter = this.LIZ;
                            commentServiceLLLL2.LJJZZIII(commentBottomInputPresenter.h, commentBottomInputPresenter.j, "original", "detail", commentMobParameters);
                        }
                    });
                }
                ICommentInputManager iCommentInputManager2 = this.u;
                if (iCommentInputManager2 != null) {
                    iCommentInputManager2.LIZJ(new AbstractC1054300dQv() { // from class: X.0dwN
                        @Override // X.AbstractC1054300dQv
                        public final void LJ(Comment comment) {
                            StoryGroupStruct storyGroup;
                            ICommentInputManager iCommentInputManager3 = this.LIZ.u;
                            if (iCommentInputManager3 != null) {
                                iCommentInputManager3.LJ();
                            }
                            if (comment != null && comment.getContainsFakeVideo()) {
                                Aweme aweme2 = this.LIZ.k;
                                if (aweme2 == null || (storyGroup = aweme2.getStoryGroup()) == null || storyGroup.getTotal() < 2) {
                                    this.LIZ.Y();
                                }
                            }
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LIZIZ(PublishMobParam param) {
                            Integer numValueOf;
                            User author;
                            User author2;
                            Intrinsics.checkNotNullParameter(param, "param");
                            CommentBottomInputPresenter commentBottomInputPresenter = this.LIZ;
                            commentBottomInputPresenter.getClass();
                            param.LJ = commentBottomInputPresenter.j;
                            param.LJIIJJI = commentBottomInputPresenter.h;
                            if (!param.LIZLLL) {
                                param.LJJLIIIJ = "click_comment_box";
                                param.LJJZ.put("fast_reply_type", "text");
                            } else {
                                param.LJJLIIIJ = "click_emoji";
                                param.LJJZ.put("fast_reply_type", "outer_emoji");
                            }
                            Map<String, String> map2 = param.LJJZ;
                            Aweme aweme2 = commentBottomInputPresenter.j;
                            Integer numValueOf2 = null;
                            if (aweme2 != null && (author2 = aweme2.getAuthor()) != null) {
                                numValueOf = Integer.valueOf(author2.getFollowStatus());
                            } else {
                                numValueOf = null;
                            }
                            map2.put("relation_tag", String.valueOf(numValueOf));
                            Map<String, String> map3 = param.LJJZ;
                            Aweme aweme3 = commentBottomInputPresenter.j;
                            if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
                                numValueOf2 = Integer.valueOf(author.getFollowStatus());
                            }
                            map3.put("relation_tag_author", String.valueOf(numValueOf2));
                            String str2 = new C1073850dwS(0).LIZ;
                            if (str2.length() > 0) {
                                param.LJJLIIIJ = str2;
                            }
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LJFF(CommentResponse commentResponse) {
                            String awemeId;
                            String text;
                            String strLIZIZ;
                            C1655810t56 c1655810t56;
                            QLiveData<Pair<Integer, CommentEmoji>> qLiveData;
                            StoryGroupStruct storyGroup;
                            Emoji emoji;
                            CommentBottomInputPresenter commentBottomInputPresenter = this.LIZ;
                            CommentService.LIZ.getClass();
                            CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                            Context context = commentBottomInputPresenter.a;
                            if (context == null) {
                                return;
                            }
                            commentServiceLLLL2.LJJIIZ(context, commentResponse);
                            Comment comment = commentResponse.comment;
                            CommentService commentServiceLLLL3 = CommentServiceImpl.LLLL();
                            Context context2 = commentBottomInputPresenter.a;
                            if (comment != null) {
                                awemeId = comment.getAwemeId();
                            } else {
                                awemeId = null;
                            }
                            if (!commentServiceLLLL3.LJJJJJ(context2, awemeId) && (comment == null || (emoji = comment.getEmoji()) == null || emoji.getStickerType() != 15)) {
                                DmtToast.makeNeutralToast(commentBottomInputPresenter.a, "评论成功").show();
                            }
                            Aweme aweme2 = commentBottomInputPresenter.k;
                            if (aweme2 == null || (storyGroup = aweme2.getStoryGroup()) == null || storyGroup.getTotal() < 2) {
                                commentBottomInputPresenter.Y();
                            }
                            if (comment != null) {
                                text = comment.getText();
                            } else {
                                text = null;
                            }
                            CommentEmoji commentEmoji = commentBottomInputPresenter.y;
                            if (commentEmoji != null) {
                                strLIZIZ = commentEmoji.LIZIZ();
                            } else {
                                strLIZIZ = null;
                            }
                            if (TextUtils.equals(text, strLIZIZ) && (c1655810t56 = commentBottomInputPresenter.f) != null && (qLiveData = c1655810t56.j) != null) {
                                qLiveData.setValue(TuplesKt.to(Integer.valueOf(commentBottomInputPresenter.w), commentBottomInputPresenter.y));
                            }
                            commentBottomInputPresenter.y = null;
                            commentBottomInputPresenter.w = 0;
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LIZLLL(Exception exc, int i, Comment comment) {
                            int i2;
                            if (i == 3) {
                                i2 = R.string.__res_0x7f113306;
                            } else {
                                i2 = R.string.__res_0x7f11169d;
                            }
                            CommentService.LIZ.getClass();
                            CommentServiceImpl.LLLL().LJIIZILJ(this.LIZ.a, exc, i2, true);
                            CommentBottomInputPresenter commentBottomInputPresenter = this.LIZ;
                            commentBottomInputPresenter.y = null;
                            commentBottomInputPresenter.w = 0;
                        }
                    });
                }
                ICommentInputManager iCommentInputManager3 = this.u;
                if (iCommentInputManager3 != null) {
                    iCommentInputManager3.LIZJ(new AbstractC1055540dSv() { // from class: X.0dww
                        @Override // X.AbstractC1055540dSv
                        public final void LIZ() {
                            this.LIZ.c0();
                            this.LIZ.tryMobFeedButtonClick();
                        }
                    });
                }
                ICommentInputManager iCommentInputManager4 = this.u;
                if (iCommentInputManager4 != null) {
                    AvatarImageView avatarImageView = this.s;
                    if (avatarImageView != null) {
                        iCommentInputManager4.LJI(new ACListenerS40S0100000_2(this, 2557), avatarImageView);
                    } else {
                        return;
                    }
                }
            }
            d0();
        }
    }

    @Override // X.C818380Vwn
    public void initView(View rootView) {
        float fIntValue;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (a0()) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.setMarginEnd(0);
                    marginLayoutParams.rightMargin = 0;
                    marginLayoutParams2 = marginLayoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams2);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.z = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ecd);
        this.v = UIUtils.dip2Px(this.a, B);
        AvatarImageView avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m6__res_0x7f0a5868);
        this.s = avatarImageView;
        Z(avatarImageView);
        MentionEditText mentionEditText = (MentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d_r);
        this.r = mentionEditText;
        if (mentionEditText != null) {
            mentionEditText.setFocusable(false);
        }
        MentionEditText mentionEditText2 = this.r;
        if (mentionEditText2 != null) {
            mentionEditText2.setTextSize(1, 15.0f);
        }
        CommentEmojiBar commentEmojiBar = (CommentEmojiBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d_w);
        this.f10586t = commentEmojiBar;
        if (commentEmojiBar != null) {
            commentEmojiBar.setOnEmojiClickListener(new ALambdaS1010S0100000_24(this, 14));
        }
        CommentEmojiBar commentEmojiBar2 = this.f10586t;
        if (commentEmojiBar2 != null) {
            commentEmojiBar2.setEnterFrom(this.h);
        }
        LinearLayout linearLayout = this.z;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: X.04jP
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1221204jP.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1221204jP viewOnClickListenerC1221204jP, View view) {
                    String simpleName;
                    viewOnClickListenerC1221204jP.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1221204jP.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fee40.unr.CommentBottomInputPresenter$initView$3", "com_ss_android_ugc_aweme_im_feedguide_unreadshare_CommentBottomInputPresenter$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (C471180ISz.LIZIZ() == 0) {
            if (C471180ISz.LIZ(UIUtils.px2dip(getQContext().context(), UIUtils.getScreenHeight(r1))) != CollectExposeUISizeSetting.ScreenSize.SMALL) {
                float fDip2Px = UIUtils.dip2Px(getQContext().context(), 44.0f);
                B = fDip2Px;
                this.v = fDip2Px;
                getQuery().find(R.id.content).view().getLayoutParams().height = (int) this.v;
                ViewGroup.LayoutParams layoutParams2 = getQuery().find(R.id.m6__res_0x7f0a5868).view().getLayoutParams();
                int iDip2Px = (int) UIUtils.dip2Px(getQContext().context(), 36.0f);
                layoutParams2.width = iDip2Px;
                layoutParams2.height = iDip2Px;
                if (!(this instanceof UnreadShareIMReplyPresenter)) {
                    C19452010wl c19452010wl = C19452010wl.LIZIZ;
                    if (c19452010wl.LIZ().LIZ()) {
                        Integer numLJ = c19452010wl.LIZ().LJ(Integer.valueOf((int) UIUtils.dip2Px(getQContext().context(), 44.0f)));
                        if (numLJ != null) {
                            fIntValue = numLJ.intValue();
                        } else {
                            fIntValue = B;
                        }
                        B = fIntValue;
                        this.v = fIntValue;
                        getQuery().find(R.id.content).view().getLayoutParams().height = (int) this.v;
                        ViewGroup.LayoutParams layoutParams3 = getQuery().find(R.id.m6__res_0x7f0a5868).view().getLayoutParams();
                        int iDip2Px2 = (int) UIUtils.dip2Px(getQContext().context(), 36.0f);
                        Integer numLJ2 = c19452010wl.LIZ().LJ(Integer.valueOf(iDip2Px2));
                        if (numLJ2 != null) {
                            iDip2Px2 = numLJ2.intValue();
                        }
                        layoutParams3.width = iDip2Px2;
                        layoutParams3.height = iDip2Px2;
                        TextView textView = (TextView) getQuery().find(R.id.d_r).view();
                        if (textView != null) {
                            int iDip2Px3 = (int) UIUtils.dip2Px(getQContext().context(), 13.0f);
                            Integer numLJ3 = c19452010wl.LIZ().LJ(Integer.valueOf(iDip2Px3));
                            if (numLJ3 != null) {
                                iDip2Px3 = numLJ3.intValue();
                            }
                            textView.setTextSize(0, iDip2Px3);
                        }
                    }
                }
            }
        }
    }

    public CommentBottomInputPresenter(String str, IFeedBottomBtnAbility iFeedBottomBtnAbility) {
        this.n = str;
        this.o = iFeedBottomBtnAbility;
    }

    public final void b0(String eventType, CommentEmoji commentEmoji) {
        String str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Aweme aweme = this.j;
        if (aweme != null) {
            HashMap map = new HashMap();
            map.put("enter_from", this.h);
            map.put("previous_page", this.i);
            map.put("author_id", aweme.getAuthorUid());
            String aid = aweme.getAid();
            String str2 = "";
            if (aid == null) {
                aid = "";
            }
            map.put("group_id", aid);
            map.put("section_type", X());
            map.put("event_type", eventType);
            String strW = W(aweme);
            if (strW != null) {
                str2 = strW;
            }
            map.put("share_id", str2);
            StorySourceType.Companion.getClass();
            int type = StorySourceType.BIRTHDAY_STORY.getType();
            Integer num = aweme.storySourceType;
            String str3 = ProfileManager.VERSION;
            if (num != null && type == num.intValue()) {
                map.put("is_birthday", ProfileManager.VERSION);
            }
            String strLJ = null;
            if (commentEmoji != null) {
                if (commentEmoji.LIZ() != null) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                    if (commentEmoji.LIZLLL() != null) {
                        Emoji emojiLIZLLL = commentEmoji.LIZLLL();
                        if (emojiLIZLLL != null) {
                            strLJ = emojiLIZLLL.getDisplayName();
                        }
                    } else {
                        strLJ = commentEmoji.LJ();
                        str3 = "0";
                    }
                }
                map.put("is_avatar_emoji", str3);
                if (strLJ != null) {
                    map.put("emoji_name", strLJ);
                }
                map.put("is_preview_pic", str);
            }
            String str4 = new C1073850dwS(0).LIZ;
            if (str4.length() > 0) {
                map.put("enter_method", str4);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_interaction_section_click", map, "com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter", "com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter", "logBottomInputClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/CommentEmoji;)V", "0");
        }
    }
}
