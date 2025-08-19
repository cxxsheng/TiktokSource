package com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract;

import X.C1025120cfr;
import X.C16EO;
import X.C1972707hK;
import X.C1994307ko;
import X.C562730LvQ;
import X.C863280Xn1;
import Y.AObjectS128S0300000_24;
import Y.AObjectS162S0100000_24;
import Y.AObjectS27S0301000_19;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.ui.ImmerseBackButtonWrapper;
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
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public abstract class BaseFeedVideoAbstractPresenter extends FeedKtAsyncPresenter {
    public Context q;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public DmtToast f10058t;
    public FeedPlayContextObserver v;
    public AObjectS27S0301000_19 w;
    public AObjectS128S0300000_24 x;
    public AObjectS162S0100000_24 y;
    public final ImmerseBackButtonWrapper r = new ImmerseBackButtonWrapper();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 473));
    public int z = 1;

    public void LJJJLIIL(FeedPlayProgressParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        getQuery().LJJ(new ALambdaS855S0100000_24(this, 542));
    }

    public final FeedItemFragmentVM LJJJJLI() {
        C1025120cfr c1025120cfr = LJJIZ().feedItemFragment;
        if (c1025120cfr != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
            return (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
        }
        return null;
    }

    public final void LJJJJLL(String action) {
        String aid;
        String searchId;
        String searchResultId;
        VideoAbstract videoAbstract;
        Intrinsics.checkNotNullParameter(action, "action");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aweme_type", "video_abstract");
        eventMapBuilderNewBuilder.appendParam("action_type", action);
        eventMapBuilderNewBuilder.appendParam("fold_row", this.z);
        eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Context context = this.q;
        Integer numValueOf = null;
        if (context != null) {
            C1994307ko.b.getClass();
            searchId = C562730LvQ.LIZ(context).getSearchId();
        } else {
            searchId = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_id", searchId);
        Context context2 = this.q;
        if (context2 != null) {
            C1994307ko.b.getClass();
            searchResultId = C562730LvQ.LIZ(context2).getSearchResultId();
        } else {
            searchResultId = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", searchResultId);
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", ProfileManager.VERSION);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (videoAbstract = awemeLJJIJLIJ2.videoAbstract) != null) {
            numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
        }
        eventMapBuilderNewBuilder.appendParam("has_part", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter", "mobFeedVideoAbstractAction", "(Ljava/lang/String;)V", "0");
    }

    public final void LJJJJZ(String str) {
        ShortAnswer shortAnswer;
        String aid;
        String answerText;
        int i;
        int i2;
        String searchId;
        String searchId2;
        String searchKeyword;
        String aid2;
        VideoAbstract videoAbstract;
        String contentText;
        VideoAbstract videoAbstract2;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        Integer numValueOf = null;
        if (awemeLJJIJLIJ != null && (videoAbstract2 = awemeLJJIJLIJ.videoAbstract) != null) {
            shortAnswer = videoAbstract2.getShortAnswer();
        } else {
            shortAnswer = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("return_type", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            aid = awemeLJJIJLIJ2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("has_abstract", ProfileManager.VERSION);
        if (shortAnswer != null) {
            answerText = shortAnswer.getAnswerText();
        } else {
            answerText = null;
        }
        int i3 = 0;
        if (answerText != null && answerText.length() != 0) {
            i = 0;
        } else {
            i = 1;
        }
        eventMapBuilderNewBuilder.appendParam("has_summary_answer", String.valueOf(i ^ 1));
        if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        eventMapBuilderNewBuilder.appendParam("has_topic_sentence", String.valueOf(i2 ^ 1));
        if (shortAnswer != null) {
            i3 = 1;
        }
        eventMapBuilderNewBuilder.appendParam("is_search_selected", String.valueOf(i3));
        Context context = this.q;
        if (context != null) {
            C1994307ko.b.getClass();
            searchId = C562730LvQ.LIZ(context).getSearchId();
        } else {
            searchId = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", searchId);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LJFF(C16EO.LJJIIZ(LJJIZ().getPageType(), LJJIJLIJ())));
        Context context2 = this.q;
        if (context2 != null) {
            C1994307ko.b.getClass();
            searchId2 = C562730LvQ.LIZ(context2).getSearchId();
        } else {
            searchId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_id", searchId2);
        Context context3 = this.q;
        if (context3 != null) {
            C1994307ko.b.getClass();
            searchKeyword = C562730LvQ.LIZ(context3).getSearchKeyword();
        } else {
            searchKeyword = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_keyword", searchKeyword);
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            aid2 = awemeLJJIJLIJ3.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", aid2);
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null && (videoAbstract = awemeLJJIJLIJ4.videoAbstract) != null) {
            numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
        }
        eventMapBuilderNewBuilder.appendParam("has_part", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("full_screen_back", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter", "mobFullScreenBack", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJIL(final View view, QModel qModel) {
        Fragment fragment;
        final int iIntValue;
        int intExtra;
        boolean z;
        int doubleExtra;
        Intrinsics.checkNotNullParameter(view, "view");
        final Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (fragment = LJJIZ().fragment) != null && !fragment.isDetached() && fragment.isAdded()) {
            Integer num = awemeLJJIJLIJ.duration;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (this.v == null) {
                this.v = new FeedPlayContextObserver() { // from class: X.0mMP
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                    public final long getFeedPlayerContextFlags() {
                        return FeedPlayContextObserver.C0;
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
                    public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void wm(FeedResumeParam feedResumeParam) {
                        FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void yF(boolean z2) {
                        FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z2);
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
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                        if (Intrinsics.areEqual(param.LIZJ(), awemeLJJIJLIJ.getAid()) && ViewExtensionsKt.isVisibile(view)) {
                            this.LJJJLIIL(param);
                            C0VXN c0vxn = new C0VXN();
                            c0vxn.LIZIZ = 1;
                            String aid = awemeLJJIJLIJ.getAid();
                            if (aid == null) {
                                aid = "";
                            }
                            c0vxn.LIZ = aid;
                            long jLJ = param.LJ();
                            c0vxn.LIZJ = jLJ;
                            if (jLJ == 0) {
                                c0vxn.LIZJ = (long) ((param.LJFF() / 100.0d) * iIntValue);
                            }
                            CommentService.LIZ.getClass();
                            CommentServiceImpl.LLLL().LJLLLL(c0vxn);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Xu(FeedPlayProgressParam param, String str, boolean z2) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }
                };
            }
            if (this.w == null) {
                this.w = new AObjectS27S0301000_19(iIntValue, view, awemeLJJIJLIJ, this, 1);
            }
            getQuery().LJJ(new ALambdaS549S0200000_24(fragment, this, 73));
            if (C863280Xn1.LIZ) {
                Intent intent = getQContext().activity().getIntent();
                if (intent != null && intent.getIntExtra("showVisualSpeechStyle", 0) == 1) {
                    getQuery().LJJ(new ALambdaS549S0200000_24(this, awemeLJJIJLIJ, 72));
                    Intent intent2 = getQContext().activity().getIntent();
                    if (intent2 != null) {
                        intent2.putExtra("showVisualSpeechStyle", 0);
                        return;
                    }
                    return;
                }
                return;
            }
            Intent intent3 = getQContext().activity().getIntent();
            if (intent3 != null) {
                Intent intent4 = getQContext().activity().getIntent();
                if (intent4 != null) {
                    doubleExtra = (int) intent4.getDoubleExtra("showInnerCommentStyle", 0.0d);
                } else {
                    doubleExtra = 0;
                }
                intExtra = intent3.getIntExtra("showInnerCommentStyle", doubleExtra);
            } else {
                intExtra = 0;
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (intExtra == 1) {
                z = true;
            } else {
                z = false;
            }
            booleanRef.element = z;
            if (this.x == null) {
                this.x = new AObjectS128S0300000_24(this, awemeLJJIJLIJ, booleanRef, 1);
            }
            getQuery().LJJ(new ALambdaS855S0100000_24(this, 541));
            if (intExtra != 1) {
                return;
            }
            Intent intent5 = getQContext().activity().getIntent();
            if (intent5 != null) {
                intent5.putExtra("showInnerCommentStyle", 0);
            }
            getQuery().LJJ(new ALambdaS850S0100000_19(this, 472));
        }
    }
}
