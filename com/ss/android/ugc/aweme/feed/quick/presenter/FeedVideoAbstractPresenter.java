package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C0W41;
import X.C1025120cfr;
import X.C1069000dod;
import X.C16EO;
import X.C1972707hK;
import X.C1994307ko;
import X.C562730LvQ;
import X.C792870Uwk;
import X.C863280Xn1;
import Y.ACListenerS4S0500000_19;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.desc.ui.ImmerseBackButtonWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoAbstractPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes18.dex */
public final class FeedVideoAbstractPresenter extends FeedKtAsyncPresenter {
    public Context q;
    public TextView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public String f10050t;
    public int u;
    public C1069000dod v;
    public AObjectS162S0100000_24 w;
    public boolean z;
    public int x = 2;
    public final ImmerseBackButtonWrapper y = new ImmerseBackButtonWrapper();
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 467));

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        this.x = 2;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        getQuery().LJJ(new ALambdaS855S0100000_24(this, 538));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        if (C0W41.LIZ(LJJIZ().getAweme())) {
            getQuery().LJJ(new ALambdaS835S0100000_4(this, 284));
        }
    }

    public final FeedItemFragmentVM LJJJJLI() {
        C1025120cfr c1025120cfr = LJJIZ().feedItemFragment;
        if (c1025120cfr != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
            return (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
        }
        return null;
    }

    public final void LJJJJLL(String str) {
        String aid;
        String searchId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aweme_type", "video_abstract");
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("fold_row", this.x);
        eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Context context = this.q;
        String searchResultId = null;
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
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", searchResultId);
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoAbstractPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoAbstractPresenter", "mobFeedVideoAbstractAction", "(Ljava/lang/String;)V", "0");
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
        String contentText;
        VideoAbstract videoAbstract;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String aid2 = null;
        if (awemeLJJIJLIJ != null && (videoAbstract = awemeLJJIJLIJ.videoAbstract) != null) {
            shortAnswer = videoAbstract.getShortAnswer();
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
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", aid2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("full_screen_back", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoAbstractPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoAbstractPresenter", "mobFullScreenBack", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [X.0dod] */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        VideoItemParams videoItemParams;
        final Aweme aweme;
        int duration;
        int intExtra;
        boolean z;
        int doubleExtra;
        Intrinsics.checkNotNullParameter(view, "view");
        final FeedVideoAbstractPresenter feedVideoAbstractPresenter = this;
        feedVideoAbstractPresenter.q = feedVideoAbstractPresenter.getQContext().context();
        String strReplace$default = null;
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null) {
            return;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Ref.IntRef intRef = new Ref.IntRef();
        feedVideoAbstractPresenter.x = 2;
        feedVideoAbstractPresenter.r = (TextView) feedVideoAbstractPresenter.getQuery().LJIIJ(R.id._3jj_res_0x7f0abfdb).LJJIJL();
        feedVideoAbstractPresenter.getQuery().LJJ(new ALambdaS835S0100000_4(feedVideoAbstractPresenter, 285));
        feedVideoAbstractPresenter.s = (ImageView) feedVideoAbstractPresenter.getQuery().LJIIJ(R.id.ntj).LJJIJL();
        VideoAbstract videoAbstract = aweme.videoAbstract;
        if (videoAbstract != null) {
            if (duration > 0 && videoAbstract.getJumpTime() < duration) {
                intRef.element = (int) videoAbstract.getJumpTime();
                floatRef.element = (videoAbstract.getJumpTime() * 100.0f) / duration;
            }
            String strLIZ = C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) videoAbstract.getJumpTime()), false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append((Object) view.getContext().getResources().getText(R.string.__res_0x7f11b697));
            String strRelease = StringBuilderCache.release(sb);
            feedVideoAbstractPresenter.u = strRelease.length();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            String contentText = videoAbstract.getContentText();
            if (contentText != null) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(contentText, "\n", " ", false, 4, (Object) null);
            }
            sb2.append(strReplace$default);
            feedVideoAbstractPresenter.f10050t = StringBuilderCache.release(sb2);
        }
        feedVideoAbstractPresenter.getQuery().LJIIJ(R.id._4by_res_0x7f0ac4f6).LJFF(new ACListenerS4S0500000_19(feedVideoAbstractPresenter, videoItemParams, aweme, intRef, floatRef, 1));
        if (C863280Xn1.LIZ) {
            Intent intent = feedVideoAbstractPresenter.getQContext().activity().getIntent();
            if (intent != null && intent.getIntExtra("showVisualSpeechStyle", 0) == 1) {
                feedVideoAbstractPresenter.getQuery().LJJ(new ALambdaS549S0200000_24(feedVideoAbstractPresenter, aweme, 71));
                Intent intent2 = feedVideoAbstractPresenter.getQContext().activity().getIntent();
                if (intent2 != null) {
                    intent2.putExtra("showVisualSpeechStyle", 0);
                    return;
                }
                return;
            }
            return;
        }
        final float f = floatRef.element;
        final int i = intRef.element;
        Intent intent3 = feedVideoAbstractPresenter.getQContext().activity().getIntent();
        if (intent3 != null) {
            Intent intent4 = feedVideoAbstractPresenter.getQContext().activity().getIntent();
            if (intent4 != null) {
                doubleExtra = (int) intent4.getDoubleExtra("showInnerCommentStyle", 0.0d);
            } else {
                doubleExtra = 0;
            }
            intExtra = intent3.getIntExtra("showInnerCommentStyle", doubleExtra);
        } else {
            intExtra = 0;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (intExtra == 1) {
            z = true;
        } else {
            z = false;
        }
        booleanRef.element = z;
        if (feedVideoAbstractPresenter.v == null) {
            feedVideoAbstractPresenter = feedVideoAbstractPresenter;
            feedVideoAbstractPresenter.v = new Observer() { // from class: X.0dod
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    FeedItemFragmentVM feedItemFragmentVMLJJJJLI;
                    MutableLiveData<VideoScalingParams> mutableLiveData;
                    String aid;
                    String searchId;
                    FeedPlayerContext feedPlayerContext;
                    NextLiveData<Boolean> nextLiveData;
                    CommentListState commentListState = (CommentListState) obj;
                    Intrinsics.checkNotNullParameter(commentListState, "commentListState");
                    C1025120cfr c1025120cfr = this.a.LJJIZ().feedItemFragment;
                    if (c1025120cfr != null) {
                        String str = commentListState.LJI.get("search_show_comment_style");
                        if (Intrinsics.areEqual(commentListState.LIZJ, aweme.getAid())) {
                            int i2 = commentListState.LIZ;
                            if (i2 == 0) {
                                FeedVideoAbstractPresenter feedVideoAbstractPresenter2 = this.a;
                                feedVideoAbstractPresenter2.z = false;
                                Aweme aweme2 = aweme;
                                float f2 = f;
                                int i3 = i;
                                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                                if (commentListState.LJ == 101) {
                                    commentListState.LJ = 100;
                                    C809490ViS c809490ViS = (C809490ViS) feedVideoAbstractPresenter2.A.getValue();
                                    if (c809490ViS != null && (nextLiveData = c809490ViS.a) != null) {
                                        nextLiveData.setValue(Boolean.TRUE);
                                    }
                                    InterfaceC1659530tB6 interfaceC1659530tB6 = feedVideoAbstractPresenter2.LJJIZ().mFeedContext;
                                    if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                                        feedPlayerContext.seek(aweme2, f2);
                                        feedPlayerContext.LJJIL(aweme2);
                                    }
                                    feedVideoAbstractPresenter2.LJJJJLL("time_jump");
                                    C039F.LIZJ(aweme2);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append((Object) feedVideoAbstractPresenter2.getView().getContext().getResources().getText(R.string.__res_0x7f111c79));
                                    sb3.append(C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ(i3), false));
                                    StringBuilderCache.release(sb3);
                                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), feedVideoAbstractPresenter2.getView().getContext().getResources().getText(R.string.__res_0x7f111c78));
                                }
                                this.a.y.LIZIZ(c1025120cfr.getActivity());
                                return;
                            }
                            if (i2 == 2 && Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                                FeedVideoAbstractPresenter feedVideoAbstractPresenter3 = this.a;
                                if (feedVideoAbstractPresenter3.z) {
                                    feedVideoAbstractPresenter3.z = false;
                                    String str2 = commentListState.LJFF;
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("aweme_type", "video_abstract");
                                    eventMapBuilderNewBuilder.appendParam("action_type", str2);
                                    eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
                                    Aweme awemeLJJIJLIJ = feedVideoAbstractPresenter3.LJJIJLIJ();
                                    if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                                        aid = "";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                                    Context context = feedVideoAbstractPresenter3.q;
                                    String searchResultId = null;
                                    if (context != null) {
                                        C1994307ko.b.getClass();
                                        searchId = C562730LvQ.LIZ(context).getSearchId();
                                    } else {
                                        searchId = null;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("search_id", searchId);
                                    Context context2 = feedVideoAbstractPresenter3.q;
                                    if (context2 != null) {
                                        C1994307ko.b.getClass();
                                        searchResultId = C562730LvQ.LIZ(context2).getSearchResultId();
                                    }
                                    eventMapBuilderNewBuilder.appendParam("search_result_id", searchResultId);
                                    eventMapBuilderNewBuilder.appendParam("is_fullscreen", ProfileManager.VERSION);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoAbstractPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoAbstractPresenter", "mobVideoAbstractCommentHide", "(Ljava/lang/String;)V", "0");
                                    Ref.BooleanRef booleanRef2 = booleanRef;
                                    if (!booleanRef2.element) {
                                        return;
                                    }
                                    booleanRef2.element = false;
                                    FeedVideoAbstractPresenter feedVideoAbstractPresenter4 = this.a;
                                    ImmerseBackButtonWrapper immerseBackButtonWrapper = feedVideoAbstractPresenter4.y;
                                    QContext qContext = feedVideoAbstractPresenter4.getQContext();
                                    ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this.a, 535);
                                    immerseBackButtonWrapper.getClass();
                                    ImmerseBackButtonWrapper.LIZJ(commentListState, qContext, aLambdaS855S0100000_24);
                                    return;
                                }
                            }
                            if (commentListState.LIZ != 1 || !booleanRef.element) {
                                return;
                            }
                            this.a.y.LIZ(c1025120cfr.getActivity(), this.a.getQContext(), new ALambdaS855S0100000_24(this.a, 536));
                            FeedVideoAbstractPresenter feedVideoAbstractPresenter5 = this.a;
                            if (feedVideoAbstractPresenter5.w == null) {
                                feedVideoAbstractPresenter5.w = new AObjectS162S0100000_24(feedVideoAbstractPresenter5, 70);
                            }
                            AObjectS162S0100000_24 aObjectS162S0100000_24 = feedVideoAbstractPresenter5.w;
                            if (aObjectS162S0100000_24 == null || (feedItemFragmentVMLJJJJLI = feedVideoAbstractPresenter5.LJJJJLI()) == null || (mutableLiveData = feedItemFragmentVMLJJJJLI.d5) == null) {
                                return;
                            }
                            mutableLiveData.observe(c1025120cfr, aObjectS162S0100000_24);
                        }
                    }
                }
            };
        }
        feedVideoAbstractPresenter.getQuery().LJJ(new ALambdaS855S0100000_24(feedVideoAbstractPresenter, 537));
        if (intExtra != 1) {
            return;
        }
        Intent intent5 = feedVideoAbstractPresenter.getQContext().activity().getIntent();
        if (intent5 != null) {
            intent5.putExtra("showInnerCommentStyle", 0);
        }
        feedVideoAbstractPresenter.getQuery().LJJ(new ALambdaS850S0100000_19(feedVideoAbstractPresenter, 466));
    }
}
