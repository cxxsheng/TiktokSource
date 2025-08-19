package com.ss.android.ugc.aweme.feed.bottominput;

import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.AbstractC1055540dSv;
import X.C1073940dwb;
import X.C1073960dwd;
import X.C1074000dwh;
import X.C1074020dwj;
import X.C1655810t56;
import X.C2397141Ilx;
import X.C816760VuB;
import X.C816770VuC;
import X.InterfaceC816630Vty;
import X.InterfaceC816740Vu9;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.exceptions.server.TwiceVerifyApiServerException;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.ui.FastCommentEmojiBar;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.bottominput.FollowFeedFastCommentInputPresenter;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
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
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class FollowFeedFastCommentInputPresenter extends C1073940dwb implements InterfaceC816740Vu9 {

    /* renamed from: t, reason: collision with root package name */
    public static final C1074020dwj f9807t = new C1074020dwj();
    public View j;
    public MentionEditText k;
    public AvatarImageView l;

    /* renamed from: m, reason: collision with root package name */
    public FastCommentEmojiBar f9808m;
    public ICommentInputManager n;
    public float o;
    public int p;
    public boolean q;
    public CommentEmoji r;
    public final C816760VuB s = new C816760VuB();

    @Override // X.InterfaceC816740Vu9
    public final C816760VuB getDelegate() {
        return this.s;
    }

    public final int U() {
        C1074020dwj c1074020dwj = f9807t;
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        c1074020dwj.getClass();
        return C1074020dwj.LIZ(videoItemParams);
    }

    @Override // X.C1073940dwb
    public final void unBind() {
        ICommentInputManager iCommentInputManager = this.n;
        View view = null;
        if (iCommentInputManager != null) {
            iCommentInputManager.destroy();
        }
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    public final void V() {
        Aweme aweme = this.h;
        if (aweme != null) {
            C1073960dwd c1073960dwd = C1073960dwd.LIZ;
            int iU = U();
            String eventType = this.g;
            String aid = aweme.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            String authorUid = aweme.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            c1073960dwd.getClass();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            HashMap map = new HashMap();
            map.put("enter_from", eventType);
            map.put("group_id", aid);
            map.put("author_id", authorUid);
            if (iU != 1) {
                if (iU == 2) {
                    str = "comment_box";
                }
            } else {
                str = "emoji_box";
            }
            map.put("show_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_comment_section_show", map, "com.ss.android.ugc.aweme.feed.bottominput.FollowFastCommentMobHelper", "com.ss.android.ugc.aweme.feed.bottominput.FollowFastCommentMobHelper", "logCommentSectionShow", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final void bindModule(InterfaceC816630Vty interfaceC816630Vty) {
        C816770VuC.LIZ(this, interfaceC816630Vty);
    }

    @Override // X.InterfaceC816740Vu9
    public final void setModuleVisibility(int i) {
        C816770VuC.LIZJ(this, 0);
    }

    public final void W(int i) {
        String aid;
        Aweme aweme = this.h;
        if (aweme == null) {
            return;
        }
        C1074000dwh c1074000dwh = C1074000dwh.LIZ;
        String str = this.g;
        String aid2 = aweme.getAid();
        Aweme aweme2 = this.i;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        c1074000dwh.getClass();
        C1074000dwh.LIZLLL(i, str, aid2, aid);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (X.C1074000dwh.LIZJ(r7.g, r4.getAid()) == false) goto L14;
     */
    @Override // X.InterfaceC816740Vu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleModuleVisibility(int r8) {
        /*
            r7 = this;
            r3 = 0
            if (r8 != 0) goto L2f
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r7.h
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r7.i
            r6 = 1
            if (r5 == 0) goto L30
            X.0dwh r2 = X.C1074000dwh.LIZ
            java.lang.String r1 = r7.g
            java.lang.String r0 = r5.getAid()
            r2.getClass()
            boolean r0 = X.C1074000dwh.LIZJ(r1, r0)
            if (r0 != 0) goto L2f
            boolean r0 = r5.isStory()
            if (r0 == 0) goto L30
            if (r4 == 0) goto L30
            java.lang.String r1 = r7.g
            java.lang.String r0 = r4.getAid()
            boolean r0 = X.C1074000dwh.LIZJ(r1, r0)
            if (r0 == 0) goto L30
        L2f:
            return r3
        L30:
            X.0t0s r0 = X.C1653190t0s.LIZIZ
            long r4 = r0.LIZIZ()
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L4b
            bolts.Task r2 = bolts.Task.delay(r4)
            X.0dwU r1 = new X.0dwU
            r1.<init>()
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            r2.continueWith(r1, r0)
            return r6
        L4b:
            android.view.View r0 = r7.j
            r2 = 0
            java.lang.String r1 = "mContentView"
            if (r0 != 0) goto L56
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L56:
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L66
            android.view.View r0 = r7.j
            if (r0 != 0) goto L6d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L63:
            r2.setVisibility(r3)
        L66:
            r7.V()
            r7.W(r3)
            return r6
        L6d:
            r2 = r0
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottominput.FollowFeedFastCommentInputPresenter.handleModuleVisibility(int):boolean");
    }

    @Override // X.C1073940dwb, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<String> qLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData4 = feedItemFragmentVM.k) != null) {
            qLiveData4.observe(fragment, new Observer() { // from class: X.0dwm
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    FollowFeedFastCommentInputPresenter followFeedFastCommentInputPresenter = this.a;
                    VideoItemParams videoItemParams = followFeedFastCommentInputPresenter.videoItemParams;
                    Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-771584782(...)");
                    C816770VuC.LIZLLL(followFeedFastCommentInputPresenter, videoItemParams);
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData3 = feedItemFragmentVM2.b) != null) {
            qLiveData3.observe(fragment, new Observer() { // from class: X.0dwk
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    Boolean bool = (Boolean) obj;
                    FollowFeedFastCommentInputPresenter followFeedFastCommentInputPresenter = this.a;
                    Intrinsics.checkNotNull(bool);
                    followFeedFastCommentInputPresenter.q = bool.booleanValue();
                    if (bool.booleanValue()) {
                        FollowFeedFastCommentInputPresenter followFeedFastCommentInputPresenter2 = this.a;
                        VideoItemParams videoItemParams = followFeedFastCommentInputPresenter2.videoItemParams;
                        Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-771584782(...)");
                        C816770VuC.LIZLLL(followFeedFastCommentInputPresenter2, videoItemParams);
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData2 = feedItemFragmentVM3.s) != null) {
            qLiveData2.observe(fragment, new Observer() { // from class: X.0dwq
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.a.q = true;
                }
            });
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.f3556m) != null) {
            qLiveData.observe(fragment, new Observer() { // from class: X.0dwo
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (((Boolean) obj).booleanValue()) {
                        this.a.q = true;
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    @Override // X.InterfaceC816740Vu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldShow(com.ss.android.ugc.aweme.feed.model.VideoItemParams r8) {
        /*
            r7 = this;
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0dwj r0 = com.ss.android.ugc.aweme.feed.bottominput.FollowFeedFastCommentInputPresenter.f9807t
            r0.getClass()
            java.lang.String r1 = r8.getEventType()
            java.lang.String r0 = "homepage_follow"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            r6 = 1
            if (r0 == 0) goto L5f
            int r0 = X.C1074020dwj.LIZ(r8)
            if (r0 <= 0) goto L5f
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isTeenModeON()
            if (r0 != 0) goto L5f
            r5 = 1
        L28:
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r8.getAweme()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r8.LJJJJI()
            java.lang.String r2 = r8.getEventType()
            if (r4 == 0) goto L5d
            X.0dwh r1 = X.C1074000dwh.LIZ
            java.lang.String r0 = r4.getAid()
            r1.getClass()
            boolean r0 = X.C1074000dwh.LIZIZ(r2, r0)
            if (r0 != 0) goto L57
            boolean r0 = r4.isStory()
            if (r0 == 0) goto L5d
            if (r3 == 0) goto L5d
            java.lang.String r0 = r3.getAid()
            boolean r0 = X.C1074000dwh.LIZIZ(r2, r0)
            if (r0 == 0) goto L5d
        L57:
            r0 = 1
        L58:
            if (r5 == 0) goto L61
            if (r0 != 0) goto L61
            return r6
        L5d:
            r0 = 0
            goto L58
        L5f:
            r5 = 0
            goto L28
        L61:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottominput.FollowFeedFastCommentInputPresenter.shouldShow(com.ss.android.ugc.aweme.feed.model.VideoItemParams):boolean");
    }

    @Override // X.C1073940dwb
    public final void bind(VideoItemParams videoItemParams) {
        Fragment fragment = this.c;
        FastCommentEmojiBar fastCommentEmojiBar = null;
        if (fragment != null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            fragment.hashCode();
            CommentInputManager commentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, new AbstractC1055390dSg() { // from class: X.0dwZ
                @Override // X.AbstractC1055390dSg
                public final InterfaceC1052840dOZ LIZ() {
                    return new InterfaceC1052840dOZ(this.LIZ) { // from class: X.0dwY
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
                            Fragment fragment2 = followFeedFastCommentInputPresenter.c;
                            if (fragment2 != null && (videoItemParams2 = followFeedFastCommentInputPresenter.videoItemParams) != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                                feedPlayerContext.observer(fragment2, new FeedPlayContextObserver() { // from class: X.0mMB
                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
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
                                    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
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
                    return this.LIZ.h;
                }

                @Override // X.AbstractC1055390dSg
                public final String LJ() {
                    return this.LIZ.g;
                }

                @Override // X.AbstractC1055390dSg
                public final Integer LIZJ() {
                    this.LIZ.getClass();
                    return 11;
                }
            }, CommentPublishScene.COMMENT_QUICKLY, null);
            this.n = commentInputManagerLLJLLIL;
            if (commentInputManagerLLJLLIL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                commentInputManagerLLJLLIL = null;
            }
            commentInputManagerLLJLLIL.LJIILJJIL();
            MentionEditText mentionEditText = this.k;
            if (mentionEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFakeEditText");
                mentionEditText = null;
            }
            commentInputManagerLLJLLIL.LJIIJ(mentionEditText, "commentInputManager_edit");
            commentInputManagerLLJLLIL.build();
            ICommentInputManager iCommentInputManager = this.n;
            if (iCommentInputManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                iCommentInputManager = null;
            }
            iCommentInputManager.LJIILL(new ICmtInputManagerParam() { // from class: X.0dln
                @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                public final void updateParam(CommentInputParam commentInputParam) {
                    C1054510dRG c1054510dRG;
                    if (commentInputParam != null && (c1054510dRG = commentInputParam.LJFF) != null) {
                        c1054510dRG.LIZ = this.LIZ.g;
                    }
                }
            });
            ICommentInputManager iCommentInputManager2 = this.n;
            if (iCommentInputManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                iCommentInputManager2 = null;
            }
            iCommentInputManager2.LIZJ(new AbstractC1055540dSv() { // from class: X.0dwi
                @Override // X.AbstractC1055540dSv
                public final void LIZ() {
                    FollowFeedFastCommentInputPresenter followFeedFastCommentInputPresenter = this.LIZ;
                    Aweme aweme = followFeedFastCommentInputPresenter.h;
                    if (aweme != null) {
                        C1073960dwd c1073960dwd = C1073960dwd.LIZ;
                        int iU = followFeedFastCommentInputPresenter.U();
                        String str = followFeedFastCommentInputPresenter.g;
                        String aid = aweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        String authorUid = aweme.getAuthorUid();
                        Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
                        c1073960dwd.getClass();
                        C1073960dwd.LIZ(iU, 0, str, aid, authorUid);
                    }
                }
            });
            ICommentInputManager iCommentInputManager3 = this.n;
            if (iCommentInputManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                iCommentInputManager3 = null;
            }
            iCommentInputManager3.LIZJ(new AbstractC1054300dQv() { // from class: X.0dwP
                @Override // X.AbstractC1054300dQv
                public final void LJ(Comment comment) {
                    ICommentInputManager iCommentInputManager4 = this.LIZ.n;
                    if (iCommentInputManager4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                        iCommentInputManager4 = null;
                    }
                    iCommentInputManager4.LJ();
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZIZ(PublishMobParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FollowFeedFastCommentInputPresenter followFeedFastCommentInputPresenter = this.LIZ;
                    param.LJ = followFeedFastCommentInputPresenter.h;
                    param.LJIIJJI = followFeedFastCommentInputPresenter.g;
                    if (param.LIZLLL) {
                        param.LJJZ.put("fast_reply_type", "outer_emoji");
                        param.LJJLIIIJ = "click_emoji";
                    } else {
                        param.LJJLIIIJ = "click_author_comment_box";
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LJFF(CommentResponse commentResponse) {
                    String awemeId;
                    int total;
                    StoryGroupStruct storyGroup;
                    String text;
                    String strLIZIZ;
                    C1655810t56 c1655810t56;
                    QLiveData<Pair<Integer, CommentEmoji>> qLiveData;
                    Aweme aweme;
                    Aweme aweme2;
                    String aid;
                    final FollowFeedFastCommentInputPresenter followFeedFastCommentInputPresenter = this.LIZ;
                    followFeedFastCommentInputPresenter.getClass();
                    CommentService.LIZ.getClass();
                    CommentServiceImpl.LLLL().LJJIIZ(followFeedFastCommentInputPresenter.T(), commentResponse);
                    Comment comment = commentResponse.comment;
                    CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                    Context contextT = followFeedFastCommentInputPresenter.T();
                    if (comment != null) {
                        awemeId = comment.getAwemeId();
                    } else {
                        awemeId = null;
                    }
                    if (!commentServiceLLLL2.LJJJJJ(contextT, awemeId)) {
                        DmtToast.makeNeutralToast(followFeedFastCommentInputPresenter.T(), R.string.__res_0x7f1116a8).show();
                    }
                    Fragment fragment2 = followFeedFastCommentInputPresenter.c;
                    if (fragment2 != null) {
                        InterfaceC1657860t8P interfaceC1657860t8PLJIIL = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment2, fragment2, followFeedFastCommentInputPresenter.g);
                        Aweme aweme3 = followFeedFastCommentInputPresenter.i;
                        if (aweme3 != null) {
                            aid = aweme3.getAid();
                        } else {
                            aid = null;
                        }
                        total = interfaceC1657860t8PLJIIL.QY(aid);
                    } else {
                        Aweme aweme4 = followFeedFastCommentInputPresenter.i;
                        if (aweme4 != null && (storyGroup = aweme4.getStoryGroup()) != null) {
                            total = storyGroup.getTotal();
                        } else {
                            total = 0;
                        }
                    }
                    if (total < 2) {
                        View view = followFeedFastCommentInputPresenter.j;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                            view = null;
                        }
                        if (view.getVisibility() != 8) {
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            valueAnimatorOfFloat.setDuration(300L);
                            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0dwQ
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    Object animatedValue = it.getAnimatedValue();
                                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    float fFloatValue = ((Float) animatedValue).floatValue();
                                    View view2 = followFeedFastCommentInputPresenter.j;
                                    View view3 = null;
                                    if (view2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                                        view2 = null;
                                    }
                                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                                    FollowFeedFastCommentInputPresenter followFeedFastCommentInputPresenter2 = followFeedFastCommentInputPresenter;
                                    layoutParams.height = (int) (followFeedFastCommentInputPresenter2.o * fFloatValue);
                                    View view4 = followFeedFastCommentInputPresenter2.j;
                                    if (view4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                                    } else {
                                        view3 = view4;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                                }
                            });
                            View view2 = followFeedFastCommentInputPresenter.j;
                            if (view2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                                view2 = null;
                            }
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.setDuration(300L);
                            animatorSet.play(valueAnimatorOfFloat).with(objectAnimatorOfFloat);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0dwR
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    View view3 = followFeedFastCommentInputPresenter.j;
                                    View view4 = null;
                                    if (view3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                                        view3 = null;
                                    }
                                    view3.setVisibility(8);
                                    View view5 = followFeedFastCommentInputPresenter.j;
                                    if (view5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                                        view5 = null;
                                    }
                                    view5.setAlpha(1.0f);
                                    View view6 = followFeedFastCommentInputPresenter.j;
                                    if (view6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                                        view6 = null;
                                    }
                                    ViewGroup.LayoutParams layoutParams = view6.getLayoutParams();
                                    FollowFeedFastCommentInputPresenter followFeedFastCommentInputPresenter2 = followFeedFastCommentInputPresenter;
                                    layoutParams.height = (int) followFeedFastCommentInputPresenter2.o;
                                    View view7 = followFeedFastCommentInputPresenter2.j;
                                    if (view7 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                                    } else {
                                        view4 = view7;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    View view3 = followFeedFastCommentInputPresenter.j;
                                    View view4 = null;
                                    if (view3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                                        view3 = null;
                                    }
                                    view3.setVisibility(8);
                                    View view5 = followFeedFastCommentInputPresenter.j;
                                    if (view5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                                        view5 = null;
                                    }
                                    view5.setAlpha(1.0f);
                                    View view6 = followFeedFastCommentInputPresenter.j;
                                    if (view6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                                        view6 = null;
                                    }
                                    ViewGroup.LayoutParams layoutParams = view6.getLayoutParams();
                                    FollowFeedFastCommentInputPresenter followFeedFastCommentInputPresenter2 = followFeedFastCommentInputPresenter;
                                    layoutParams.height = (int) followFeedFastCommentInputPresenter2.o;
                                    View view7 = followFeedFastCommentInputPresenter2.j;
                                    if (view7 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                                    } else {
                                        view4 = view7;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
                                }
                            });
                            animatorSet.start();
                            followFeedFastCommentInputPresenter.W(1);
                            Aweme aweme5 = followFeedFastCommentInputPresenter.h;
                            if (aweme5 != null && aweme5.isStory() && (aweme = followFeedFastCommentInputPresenter.h) != null) {
                                C1074000dwh c1074000dwh = C1074000dwh.LIZ;
                                String str = followFeedFastCommentInputPresenter.g;
                                Intrinsics.checkNotNull(aweme);
                                String aid2 = aweme.getAid();
                                c1074000dwh.getClass();
                                C1074000dwh.LIZ(str, aid2);
                                Aweme aweme6 = followFeedFastCommentInputPresenter.h;
                                Intrinsics.checkNotNull(aweme6);
                                if (aweme6.isStory() && (aweme2 = followFeedFastCommentInputPresenter.i) != null) {
                                    String str2 = followFeedFastCommentInputPresenter.g;
                                    Intrinsics.checkNotNull(aweme2);
                                    C1074000dwh.LIZ(str2, aweme2.getAid());
                                }
                                Fragment fragment3 = followFeedFastCommentInputPresenter.c;
                                if (fragment3 != null) {
                                    C2397141Ilx c2397141Ilx = C2397141Ilx.LIZIZ;
                                    Intrinsics.checkNotNull(fragment3);
                                    c2397141Ilx.LJIJJLI(fragment3);
                                }
                                VideoItemParams videoItemParams2 = followFeedFastCommentInputPresenter.videoItemParams;
                                if (videoItemParams2 != null) {
                                    videoItemParams2.LJLLJ(null);
                                }
                            }
                        }
                    }
                    if (comment != null) {
                        text = comment.getText();
                    } else {
                        text = null;
                    }
                    CommentEmoji commentEmoji = followFeedFastCommentInputPresenter.r;
                    if (commentEmoji != null) {
                        strLIZIZ = commentEmoji.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    if (TextUtils.equals(text, strLIZIZ) && (c1655810t56 = followFeedFastCommentInputPresenter.f) != null && (qLiveData = c1655810t56.j) != null) {
                        qLiveData.setValue(TuplesKt.to(Integer.valueOf(followFeedFastCommentInputPresenter.p), followFeedFastCommentInputPresenter.r));
                    }
                    followFeedFastCommentInputPresenter.r = null;
                    followFeedFastCommentInputPresenter.p = 0;
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZLLL(Exception exc, int i, Comment comment) {
                    int i2;
                    FollowFeedFastCommentInputPresenter followFeedFastCommentInputPresenter = this.LIZ;
                    followFeedFastCommentInputPresenter.getClass();
                    if (!(exc instanceof TwiceVerifyApiServerException)) {
                        followFeedFastCommentInputPresenter.r = null;
                        if (i == 3) {
                            i2 = R.string.__res_0x7f113306;
                        } else {
                            i2 = R.string.__res_0x7f11169d;
                        }
                        CommentService.LIZ.getClass();
                        CommentServiceImpl.LLLL().LJIIZILJ(followFeedFastCommentInputPresenter.T(), exc, i2, true);
                        followFeedFastCommentInputPresenter.p = 0;
                    }
                }
            });
            ICommentInputManager iCommentInputManager4 = this.n;
            if (iCommentInputManager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                iCommentInputManager4 = null;
            }
            AvatarImageView avatarImageView = this.l;
            if (avatarImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeadIv");
                avatarImageView = null;
            }
            iCommentInputManager4.LJI(null, avatarImageView);
        }
        boolean z = true;
        if (U() != 1) {
            z = false;
        }
        if (z) {
            MentionEditText mentionEditText2 = this.k;
            if (mentionEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFakeEditText");
                mentionEditText2 = null;
            }
            mentionEditText2.setHint("评论...");
            FastCommentEmojiBar fastCommentEmojiBar2 = this.f9808m;
            if (fastCommentEmojiBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommentEmojiBar");
            } else {
                fastCommentEmojiBar = fastCommentEmojiBar2;
            }
            fastCommentEmojiBar.setVisibility(0);
            return;
        }
        MentionEditText mentionEditText3 = this.k;
        if (mentionEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFakeEditText");
            mentionEditText3 = null;
        }
        mentionEditText3.setHint("好机会！发表评论抢前排");
        FastCommentEmojiBar fastCommentEmojiBar3 = this.f9808m;
        if (fastCommentEmojiBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCommentEmojiBar");
        } else {
            fastCommentEmojiBar = fastCommentEmojiBar3;
        }
        fastCommentEmojiBar.setVisibility(8);
    }

    @Override // X.C1073940dwb
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.o = UIUtils.dip2Px(T(), 48.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m6__res_0x7f0a5868);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.l = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d_w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f9808m = (FastCommentEmojiBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        AvatarImageView avatarImageView = this.l;
        FastCommentEmojiBar fastCommentEmojiBar = null;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeadIv");
            avatarImageView = null;
        }
        FrescoHelper.LJIIJJI(AccountProxyService.userService().getCurUser().getAvatarThumb(), avatarImageView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d_r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        MentionEditText mentionEditText = (MentionEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.k = mentionEditText;
        if (mentionEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFakeEditText");
            mentionEditText = null;
        }
        mentionEditText.setFocusable(false);
        FastCommentEmojiBar fastCommentEmojiBar2 = this.f9808m;
        if (fastCommentEmojiBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCommentEmojiBar");
            fastCommentEmojiBar2 = null;
        }
        fastCommentEmojiBar2.setOnEmojiClickListener(new Function3<View, CommentEmoji, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.feed.bottominput.FollowFeedFastCommentInputPresenter.initView.1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(View view, CommentEmoji commentEmoji, Integer num) {
                View view2 = view;
                CommentEmoji commentEmoji2 = commentEmoji;
                int iIntValue = num.intValue();
                Intrinsics.checkNotNullParameter(view2, "view");
                FollowFeedFastCommentInputPresenter followFeedFastCommentInputPresenter = FollowFeedFastCommentInputPresenter.this;
                if (followFeedFastCommentInputPresenter.r == null) {
                    followFeedFastCommentInputPresenter.r = commentEmoji2;
                    followFeedFastCommentInputPresenter.p = iIntValue;
                    if (commentEmoji2 != null) {
                        Aweme aweme = followFeedFastCommentInputPresenter.h;
                        if (aweme != null) {
                            C1073960dwd c1073960dwd = C1073960dwd.LIZ;
                            int iU = followFeedFastCommentInputPresenter.U();
                            String str = followFeedFastCommentInputPresenter.g;
                            String aid = aweme.getAid();
                            if (aid == null) {
                                aid = "";
                            }
                            String authorUid = aweme.getAuthorUid();
                            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
                            c1073960dwd.getClass();
                            C1073960dwd.LIZ(iU, 1, str, aid, authorUid);
                        }
                        String strLIZIZ = commentEmoji2.LIZIZ();
                        if (strLIZIZ != null) {
                            ICommentInputManager iCommentInputManager = followFeedFastCommentInputPresenter.n;
                            if (iCommentInputManager == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                                iCommentInputManager = null;
                            }
                            iCommentInputManager.X9(strLIZIZ, null, null, null);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
        FastCommentEmojiBar fastCommentEmojiBar3 = this.f9808m;
        if (fastCommentEmojiBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCommentEmojiBar");
        } else {
            fastCommentEmojiBar = fastCommentEmojiBar3;
        }
        FastCommentEmojiBar.LIZ(fastCommentEmojiBar, C2397141Ilx.LIZIZ.LJJJZ());
    }

    @Override // X.C1073940dwb, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            this.s.LIZ = shouldShow((VideoItemParams) qModel);
        }
    }
}
