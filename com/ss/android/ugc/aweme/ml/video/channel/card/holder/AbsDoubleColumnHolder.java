package com.ss.android.ugc.aweme.ml.video.channel.card.holder;

import X.AnonymousClass0976;
import X.C09HB;
import X.C0M4N;
import X.C0YXC;
import X.C10731041m;
import X.C15O1;
import X.C1686390tsQ;
import X.C1686890ttE;
import X.C1687780tuf;
import X.C1687790tug;
import X.C1687810tui;
import X.C1687820tuj;
import X.C1687960tux;
import X.C1687970tuy;
import X.C1688600tvz;
import X.C1B6F;
import X.C1BCM;
import X.C21331418Td;
import X.C2200971AyK;
import X.C2226908hE;
import X.C2384211IEu;
import X.C510200Jst;
import X.C942350aWM;
import Y.ACListenerS14S0300000_13;
import Y.ATListenerS453S0200000_33;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitABV2;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedPerfOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPlacerRevisitVideoExp;
import com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTask;
import com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire.DoubleColumnQuestionnaire;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.router.MLChannelSmallCardSharePlayer;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelKevaHelper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.QuestionnaireStruct;
import com.ss.ugc.aweme.RecallReasonStruct;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public abstract class AbsDoubleColumnHolder extends C2ItemViewHolder implements IC2ClickListener, LifecycleOwner, C15O1 {
    public final C0M4N h;
    public final Fragment i;
    public final Lazy j;
    public final Lazy k;
    public MLChannelStaticCardModel l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11328m;
    public DoubleColumnQuestionnaire n;
    public final Lazy o;

    public abstract SmartImageView getCoverView();

    public abstract String m2(Aweme aweme);

    public abstract C2226908hE q2(Aweme aweme);

    public abstract void r2(MLChannelStaticCardModel mLChannelStaticCardModel, View view, int i);

    public void t2() {
    }

    @Override // X.C15O1
    public final View getItemView() {
        return this.itemView;
    }

    @Override // X.C15O1
    public final Aweme LJJLIIIJJI() {
        MLChannelStaticCardModel mLChannelStaticCardModel = this.l;
        if (mLChannelStaticCardModel != null) {
            return mLChannelStaticCardModel.a;
        }
        return null;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
        return lifecycleRegistry;
    }

    public final C1686390tsQ p2() {
        return (C1686390tsQ) this.o.getValue();
    }

    @Override // X.C15O1
    public final boolean isResumed() {
        Lifecycle.Event value;
        QArchLiveData<Lifecycle.Event> qArchLiveData;
        C1686390tsQ c1686390tsQP2 = p2();
        if (c1686390tsQP2 != null && (qArchLiveData = c1686390tsQP2.o) != null) {
            value = qArchLiveData.getValue();
        } else {
            value = null;
        }
        if (value == Lifecycle.Event.ON_RESUME) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public void i2() {
        ViewGroup viewGroup;
        MLChannelStaticCardModel mLChannelStaticCardModel = this.l;
        if (mLChannelStaticCardModel != null && mLChannelStaticCardModel.e) {
            CardClickGuideTask cardClickGuideTask = CardClickGuideTask.b;
            View view = this.itemView;
            Aweme aweme = null;
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (mLChannelStaticCardModel != null) {
                aweme = mLChannelStaticCardModel.a;
            }
            cardClickGuideTask.getClass();
            CardClickGuideTask.LJI(viewGroup, aweme);
        }
        EventBusWrapper.unregister(this);
    }

    public final void w2(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        C21331418Td.LIZIZ("removeDeletedMaskLayer");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rgc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    @Subscribe
    public final void onDismissClickGuide(C1687820tuj event) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(event, "event");
        MLChannelStaticCardModel mLChannelStaticCardModel = this.l;
        if (mLChannelStaticCardModel != null && mLChannelStaticCardModel.e) {
            CardClickGuideTask cardClickGuideTask = CardClickGuideTask.b;
            View view = this.itemView;
            Aweme aweme = null;
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (mLChannelStaticCardModel != null) {
                aweme = mLChannelStaticCardModel.a;
            }
            cardClickGuideTask.getClass();
            CardClickGuideTask.LJI(viewGroup, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        String value;
        String aid;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DoubleColumnQuestionnaire doubleColumnQuestionnaire;
        QuestionnaireStruct questionnaireStruct;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        QArchLiveData<String> qArchLiveData;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState);
        CardContextState.TriggerReason triggerReason = contextState.LIZIZ;
        if (triggerReason == CardContextState.TriggerReason.SCROLL || triggerReason == CardContextState.TriggerReason.DETACH) {
            C1686390tsQ c1686390tsQP2 = p2();
            Aweme aweme4 = null;
            if (c1686390tsQP2 != null && (qArchLiveData = c1686390tsQP2.f3644m) != null) {
                value = qArchLiveData.getValue();
            } else {
                value = null;
            }
            MLChannelStaticCardModel mLChannelStaticCardModel = this.l;
            if (mLChannelStaticCardModel != null && (aweme3 = mLChannelStaticCardModel.a) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            if (StringExtKt.LIZIZ(value, aid) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kwc)) != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) && (doubleColumnQuestionnaire = this.n) != null) {
                MLChannelStaticCardModel mLChannelStaticCardModel2 = this.l;
                if (mLChannelStaticCardModel2 != null && (aweme2 = mLChannelStaticCardModel2.a) != null) {
                    questionnaireStruct = aweme2.questionnaire;
                } else {
                    questionnaireStruct = null;
                    if (mLChannelStaticCardModel2 == null) {
                        aweme = null;
                    }
                    doubleColumnQuestionnaire.LIZJ("survey_quit", questionnaireStruct, aweme, "slide");
                }
                aweme = mLChannelStaticCardModel2.a;
                doubleColumnQuestionnaire.LIZJ("survey_quit", questionnaireStruct, aweme, "slide");
            }
            MLChannelStaticCardModel mLChannelStaticCardModel3 = this.l;
            if (mLChannelStaticCardModel3 != null && mLChannelStaticCardModel3.e) {
                CardClickGuideTask cardClickGuideTask = CardClickGuideTask.b;
                View view = this.itemView;
                if (view instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view;
                } else {
                    viewGroup = null;
                }
                if (mLChannelStaticCardModel3 != null) {
                    aweme4 = mLChannelStaticCardModel3.a;
                }
                cardClickGuideTask.getClass();
                CardClickGuideTask.LJI(viewGroup, aweme4);
            }
        }
    }

    public void j2(View itemView, MLChannelStaticCardModel model) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(model, "model");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rgc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qjw);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C10731041m c10731041m = new C10731041m(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10731041m, R.id.cm9), new ACListenerS14S0300000_13(this, model, itemView, 15));
        C21331418Td.LIZIZ("addDeletedMaskLayer");
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
            viewGroup.addView(c10731041m, new ViewGroup.LayoutParams(-1, -1));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kwc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        Aweme aweme = model.a;
        if (aweme != null) {
            aweme.setHasDislike(true);
        }
        Aweme aweme2 = model.a;
        if (aweme2 != null) {
            aweme2.update(aweme2);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final boolean onLongClick(C2Model c2Model, C2ItemViewHolder holder) {
        MLChannelStaticCardModel mLChannelStaticCardModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (c2Model instanceof MLChannelStaticCardModel) {
            mLChannelStaticCardModel = (MLChannelStaticCardModel) c2Model;
        } else {
            mLChannelStaticCardModel = null;
        }
        if (mLChannelStaticCardModel == null || mLChannelStaticCardModel.c) {
            return false;
        }
        Aweme aweme = mLChannelStaticCardModel.a;
        if (aweme != null) {
            Rect rect = new Rect();
            View view = this.i.getView();
            if (view != null) {
                view.getGlobalVisibleRect(rect);
            }
            C0M4N c0m4n = this.h;
            if (c0m4n != null) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                c0m4n.Ej0(new C2200971AyK(aweme, itemView, getAdapterPosition(), (Point) this.k.getValue(), rect, this.i, null, 1, 64), false);
                return true;
            }
            return true;
        }
        return true;
    }

    public void l2(View itemView, MLChannelStaticCardModel model) {
        Video video;
        C0M4N c0m4n;
        RecallReasonStruct recallReasonStruct;
        ChanFeedVideoStruct chanFeedVideoStruct;
        RecallReasonStruct recallReasonStruct2;
        Video video2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(model, "model");
        int i = 0;
        if (MLChannelPerfOpt1.LIZ().LJFF() == 1) {
            Aweme aweme = model.a;
            if (aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null && (recallReasonStruct2 = chanFeedVideoStruct.recallReason) != null && ((int) recallReasonStruct2.playProgress) > 0) {
                AppCompatSeekBar appCompatSeekBar = new AppCompatSeekBar(itemView.getContext());
                appCompatSeekBar.setId(R.id.c5v);
                SceneContextHookUtil.setViewInvokePoint(appCompatSeekBar, "com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder.bindSeekBar()");
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.koy);
                if (viewGroup != null) {
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams.bottomToBottom = R.id.c5b;
                    layoutParams.startToStart = 0;
                    layoutParams.endToEnd = 0;
                    viewGroup.addView(appCompatSeekBar, layoutParams);
                    appCompatSeekBar.setPadding(0, 0, 0, 0);
                    appCompatSeekBar.setProgressDrawable(ContextCompat.getDrawable(itemView.getContext(), R.drawable.__res_0x7f0848e8));
                    ViewExtensionsKt.makeGone(appCompatSeekBar);
                }
                Aweme aweme2 = model.a;
                if (aweme2 != null && (video2 = aweme2.getVideo()) != null) {
                    int duration = video2.getDuration();
                    ViewExtensionsKt.LJII(appCompatSeekBar);
                    appCompatSeekBar.setThumb(null);
                    appCompatSeekBar.setEnabled(false);
                    appCompatSeekBar.setMax(duration);
                    int i2 = model.b;
                    ProgressBar progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5v);
                    if (progressBar != null) {
                        progressBar.setProgress(i2);
                    }
                    ViewExtensionsKt.LJIIIIZZ(appCompatSeekBar);
                    return;
                }
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5v);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        AbsSeekBar absSeekBar = (AbsSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5v);
        Aweme aweme3 = model.a;
        if (aweme3 == null || (video = aweme3.getVideo()) == null) {
            return;
        }
        int duration2 = video.getDuration();
        if (absSeekBar != null) {
            ViewExtensionsKt.LJII(absSeekBar);
            absSeekBar.setThumb(null);
            absSeekBar.setEnabled(false);
            absSeekBar.setMax(duration2);
        }
        ChanFeedVideoStruct chanFeedVideoStruct2 = model.a.chanFeedVideo;
        if (chanFeedVideoStruct2 != null && (recallReasonStruct = chanFeedVideoStruct2.recallReason) != null && (i = (int) recallReasonStruct.playProgress) > 0 && absSeekBar != null) {
            ViewExtensionsKt.LJIIIIZZ(absSeekBar);
        }
        String aid = model.a.getAid();
        if (aid == null || (c0m4n = this.h) == null) {
            return;
        }
        c0m4n.wM(new C1686890ttE(aid, i));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        String value;
        String aid;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DoubleColumnQuestionnaire doubleColumnQuestionnaire;
        QuestionnaireStruct questionnaireStruct;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        QArchLiveData<String> qArchLiveData;
        String str;
        Aweme aweme4;
        ChanFeedVideoStruct chanFeedVideoStruct;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        super.onCardDisplay(contextState, cardCallback);
        if (!this.f11328m && MLChannelPlacerRevisitVideoExp.LIZ()) {
            this.f11328m = true;
            MLChannelStaticCardModel mLChannelStaticCardModel = this.l;
            if (mLChannelStaticCardModel != null && (aweme4 = mLChannelStaticCardModel.a) != null && (chanFeedVideoStruct = aweme4.chanFeedVideo) != null) {
                str = chanFeedVideoStruct.source;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "placer_revisit_video")) {
                MLChannelKevaHelper.LJ(MLChannelKevaHelper.LIZIZ() + 1);
                MLChannelKevaHelper.LJFF(System.currentTimeMillis());
            }
        }
        CardContextState.TriggerReason triggerReason = contextState.LIZIZ;
        if (triggerReason == CardContextState.TriggerReason.SCROLL || triggerReason == CardContextState.TriggerReason.DETACH) {
            C1686390tsQ c1686390tsQLIZIZ = C0YXC.LIZIZ(this.i.getActivity());
            if (c1686390tsQLIZIZ != null && (qArchLiveData = c1686390tsQLIZIZ.f3644m) != null) {
                value = qArchLiveData.getValue();
            } else {
                value = null;
            }
            MLChannelStaticCardModel mLChannelStaticCardModel2 = this.l;
            if (mLChannelStaticCardModel2 != null && (aweme3 = mLChannelStaticCardModel2.a) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            if (StringExtKt.LIZIZ(value, aid) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kwc)) != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) && (doubleColumnQuestionnaire = this.n) != null) {
                MLChannelStaticCardModel mLChannelStaticCardModel3 = this.l;
                if (mLChannelStaticCardModel3 != null && (aweme2 = mLChannelStaticCardModel3.a) != null) {
                    questionnaireStruct = aweme2.questionnaire;
                } else {
                    questionnaireStruct = null;
                    if (mLChannelStaticCardModel3 == null) {
                        aweme = null;
                    }
                    doubleColumnQuestionnaire.LIZJ("survey_try_show", questionnaireStruct, aweme, null);
                }
                aweme = mLChannelStaticCardModel3.a;
                doubleColumnQuestionnaire.LIZJ("survey_try_show", questionnaireStruct, aweme, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final void onClick(C2Model c2Model, C2ItemViewHolder holder) {
        MLChannelStaticCardModel mLChannelStaticCardModel;
        String str;
        ViewGroup viewGroup;
        View coverView;
        boolean z;
        Aweme aweme;
        ChanFeedVideoStruct chanFeedVideoStruct;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((c2Model instanceof MLChannelStaticCardModel) && (mLChannelStaticCardModel = (MLChannelStaticCardModel) c2Model) != null) {
            MLChannelStaticCardModel mLChannelStaticCardModel2 = (MLChannelStaticCardModel) c2Model;
            if (mLChannelStaticCardModel2 != null && (aweme = mLChannelStaticCardModel2.a) != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                str = chanFeedVideoStruct.source;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "placer_revisit_video") && MLChannelPlacerRevisitVideoExp.LIZ()) {
                MLChannelKevaHelper.LJ(0);
                MLChannelKevaHelper.LJFF(System.currentTimeMillis());
            }
            PageMonitor.LJJJZ = 4;
            C0M4N c0m4n = this.h;
            if (c0m4n != null) {
                c0m4n.Ej0(C1687810tui.LIZ, false);
            }
            int adapterPosition = getAdapterPosition();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MLVideoChannelCacheManager.LIZ.getClass();
            MLVideoChannelCacheManager.LJII = adapterPosition;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("进内流了, gotoDetailPage into inner page: ");
            sb.append(adapterPosition);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            Aweme aweme2 = mLChannelStaticCardModel.a;
            if (aweme2 != null) {
                if (DetailDragExitABV2.LIZ().LJI()) {
                    coverView = this.itemView;
                } else {
                    coverView = getCoverView();
                }
                C0M4N c0m4n2 = this.h;
                if (c0m4n2 != null) {
                    Integer numValueOf = Integer.valueOf(adapterPosition);
                    if (((Boolean) MLChannelSmallCardSharePlayer.LIZ.getValue()).booleanValue() && !C1BCM.LJI(aweme2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c0m4n2.Ej0(new C1688600tvz(aweme2, numValueOf, context, null, coverView, z, null, 144), false);
                }
            }
            CardClickGuideTask.b.getClass();
            CardClickGuideTask.LJFF().storeBoolean("ml_channel_card_click_guide_already_click", true);
            if (mLChannelStaticCardModel.e) {
                View view = this.itemView;
                if (view instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view;
                } else {
                    viewGroup = null;
                }
                CardClickGuideTask.LJI(viewGroup, mLChannelStaticCardModel2.a);
            }
        }
    }

    public final void s2(MLChannelStaticCardModel model, View itemView) {
        String value;
        String aid;
        QArchLiveData<Unit> qArchLiveData;
        QArchLiveData<String> qArchLiveData2;
        QArchLiveData<String> qArchLiveData3;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        EventBusWrapper.register(this);
        if (model.c) {
            j2(itemView, model);
        } else {
            w2(itemView);
        }
        C1686390tsQ c1686390tsQP2 = p2();
        if (c1686390tsQP2 != null && (qArchLiveData3 = c1686390tsQP2.f3644m) != null) {
            value = qArchLiveData3.getValue();
        } else {
            value = null;
        }
        Aweme aweme = model.a;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (StringExtKt.LIZIZ(value, aid)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kwc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.koy);
                if (viewGroup != null) {
                    this.n = new DoubleColumnQuestionnaire(viewGroup);
                    DoubleColumnQuestionnaire doubleColumnQuestionnaire = this.n;
                    if (doubleColumnQuestionnaire != null) {
                        doubleColumnQuestionnaire.LIZ(model.a, null);
                    }
                }
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kwc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
        }
        C1686390tsQ c1686390tsQP22 = p2();
        if (c1686390tsQP22 != null && (qArchLiveData2 = c1686390tsQP22.f3644m) != null) {
            qArchLiveData2.observe(this.i, new C510200Jst(new ALambdaS256S0300000_33(model, itemView, this, 16)));
        }
        String strM2 = m2(model.a);
        if (strM2 != null) {
            itemView.setContentDescription(strM2);
        }
        C1686390tsQ c1686390tsQP23 = p2();
        if (c1686390tsQP23 != null && (qArchLiveData = c1686390tsQP23.p) != null) {
            qArchLiveData.observe(this.i, new C510200Jst(new ALambdaS256S0300000_33(this, itemView, model, 17)));
        }
    }

    public final void k2(SmartImageView smartImageView, MLChannelStaticCardModel model) {
        Pair<Integer, Integer> pairLIZLLL;
        boolean z;
        String str;
        String str2;
        ImagePiplinePriority imagePiplinePriority;
        ImagePiplinePriority imagePiplinePriority2;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str3;
        AlbumInfoStruct albumInfoStruct;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.a;
        if (aweme == null) {
            return;
        }
        if (C2384211IEu.LIZIZ.LJIJI()) {
            pairLIZLLL = new Pair<>(-1, -1);
        } else {
            pairLIZLLL = AnonymousClass0976.LIZLLL(aweme);
        }
        if (!C942350aWM.LJI(aweme) && !C942350aWM.LJFF(aweme) && !C942350aWM.LIZLLL(aweme)) {
            z = false;
        } else {
            z = true;
        }
        Pair[] pairArr = new Pair[4];
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        String str4 = "";
        if (lVideoBriefStruct == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("album_id", str);
        LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
        if (lVideoBriefStruct2 != null && (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) != null && (str3 = episodeInfoStructNew.episodeId) != null) {
            str4 = str3;
        }
        pairArr[1] = TuplesKt.to("episode_id", str4);
        pairArr[2] = TuplesKt.to("enter_method", "static");
        if (z) {
            str2 = "live_small_card";
        } else {
            str2 = "small_card";
        }
        pairArr[3] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        ALambdaS558S0200000_33 aLambdaS558S0200000_33 = new ALambdaS558S0200000_33(model, this, 61);
        if (pairLIZLLL != null) {
            if (smartImageView != null) {
                ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = pairLIZLLL.getSecond().intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(q2(aweme));
                lightenImageRequestBuilderLoad.LJJJ = true;
                if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
                    imagePiplinePriority2 = ImagePiplinePriority.HIGH;
                } else {
                    imagePiplinePriority2 = ImagePiplinePriority.MEDIUM;
                }
                lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority2;
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.callerId("ml_video_channel");
                lightenImageRequestBuilderLoad.into(smartImageView);
                if (!MLChannelFeedPerfOpt.LIZ().LJFF()) {
                    lightenImageRequestBuilderLoad.resize(pairLIZLLL.getFirst().intValue(), pairLIZLLL.getSecond().intValue());
                }
                C1B6F.LIZ(lightenImageRequestBuilderLoad, smartImageView, this.itemView, mapMapOf, aweme, null, AFLambdaS331S0000000_33.get$arr$(509), null, aLambdaS558S0200000_33, null, Integer.valueOf(getAdapterPosition()));
                return;
            }
            return;
        }
        if (smartImageView == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(q2(aweme));
        if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
            imagePiplinePriority = ImagePiplinePriority.HIGH;
        } else {
            imagePiplinePriority = ImagePiplinePriority.MEDIUM;
        }
        lightenImageRequestBuilderLoad2.LJJIIJZLJL = imagePiplinePriority;
        lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad2.LJJJ = true;
        lightenImageRequestBuilderLoad2.callerId("ml_video_channel");
        lightenImageRequestBuilderLoad2.into(smartImageView);
        C1B6F.LIZ(lightenImageRequestBuilderLoad2, smartImageView, this.itemView, mapMapOf, aweme, null, AFLambdaS331S0000000_33.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), null, aLambdaS558S0200000_33, null, Integer.valueOf(getAdapterPosition()));
    }

    public final void u2(MLChannelStaticCardModel model, View itemView, C2FeedPayloads payloads) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        payloads.LIZ(C1687790tug.LIZ, new ALambdaS506S0200000_33(itemView, model, 56));
        payloads.LIZ(C1687780tuf.LIZ, new ALambdaS256S0300000_33(model, this, itemView, 18));
    }

    public static void v2(View itemView, Aweme aweme, Function1 shouldShowVideoInfo) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(shouldShowVideoInfo, "shouldShowVideoInfo");
        boolean zLIZ = C1687970tuy.LIZ(aweme);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5r);
        if (zLIZ) {
            if (itemView instanceof ViewGroup) {
                Context context = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1687960tux c1687960tux = new C1687960tux(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.addView(c1687960tux);
                AnonymousClass0976.LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), c1687960tux);
                c1687960tux.LIZ(aweme, null);
                Intrinsics.checkNotNull(viewGroup);
                ViewExtensionsKt.LJIIIIZZ(viewGroup);
            }
            shouldShowVideoInfo.invoke(Boolean.FALSE);
            return;
        }
        Intrinsics.checkNotNull(viewGroup);
        ViewExtensionsKt.makeGone(viewGroup);
        shouldShowVideoInfo.invoke(Boolean.TRUE);
    }

    public void o2(MLChannelStaticCardModel model, View itemView, C2FeedPayloads c2FeedPayloads, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.l = model;
        if (c2FeedPayloads != null) {
            u2(model, itemView, c2FeedPayloads);
            return;
        }
        r2(model, itemView, i);
        s2(model, itemView);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS453S0200000_33(model, this, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsDoubleColumnHolder(View itemView, Fragment fragment, C0M4N c0m4n, IC2DisplayListener mDisplayListener) {
        super(itemView, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = c0m4n;
        this.i = fragment;
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS331S0000000_33.get$arr$(512));
        this.o = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 603));
    }
}
