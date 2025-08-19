package com.ss.android.ugc.aweme.longervideo.landscape.split.module;

import X.C09B0;
import X.C1052903xM;
import X.C1B7V;
import X.C202515145u;
import X.C2296408sR;
import X.InterfaceC2386409Gp;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.time.Time;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.mix.service.MixInternalService;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class SpiltRelatedVideoListPresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b;
    public final Lazy c;
    public C2Feed d;
    public final InterfaceC2386409Gp<C202515145u, FeedItemList> e;
    public LandscapeFeedItem f;
    public C1052903xM g;
    public final AObjectS142S0100000_2 h;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C09B0<Integer> c09b0;
        super.onUnBind();
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) this.c.getValue();
        if (landscapeActivityVM != null && (c09b0 = landscapeActivityVM.V0) != null) {
            c09b0.removeObserver(this.h);
        }
    }

    public SpiltRelatedVideoListPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 436));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 435));
        this.e = IRelatedVideoService.Companion.get().LJIILLIIL(10);
        this.h = new AObjectS142S0100000_2(this, 86);
    }

    public final void U(LandscapeFeedItem landscapeFeedItem) {
        Aweme aweme;
        String aid;
        if (landscapeFeedItem == null || (aweme = landscapeFeedItem.getAweme()) == null || (aid = aweme.getAid()) == null) {
            return;
        }
        LifecycleOwnerKt.getLifecycleScope(getQContext().lifecycleOwner()).launchWhenResumed(new SpiltRelatedVideoListPresenter$requestRelatedVideoList$1(this, aid, landscapeFeedItem, aweme, null));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.03xM, android.view.View] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        C09B0<Integer> c09b0;
        View view;
        ViewGroup viewGroup;
        View view2;
        final AttributeSet attributeSet = null;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        this.f = landscapeFeedItem;
        C2Feed.Companion companion = C2Feed.Companion;
        View view3 = getView();
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
        this.d = companion.withConfig((ViewGroup) view3, AFLambdaS405S0000000_46.get$arr$(188));
        final Context context = getQContext().context();
        ?? r2 = new ConstraintLayout(context, attributeSet) { // from class: X.03xM
            public final void setOnBtnClick(View.OnClickListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yt0), listener);
            }

            @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.LandscapeStatusView", "com_ss_android_ugc_aweme_longervideo_landscape_view_LandscapeStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet);
                Intrinsics.checkNotNullParameter(context, "context");
                ViewGroup.inflate(context, R.layout.__res_0x7f0d2330, this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
            }
        };
        r2.setOnBtnClick(new ACListenerS40S0100000_2(this, 3085));
        r2.setVisibility(8);
        this.g = r2;
        C2Feed c2Feed = this.d;
        if (c2Feed != null && (view2 = c2Feed.c) != null) {
            view2.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        C2Feed c2Feed2 = this.d;
        if (c2Feed2 != null && (view = c2Feed2.c) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cvx)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, new FrameLayout.LayoutParams(-1, -1, 17));
            viewGroup.addView(this.g);
        }
        C2Feed c2Feed3 = this.d;
        if (c2Feed3 != null) {
            final C2296408sR c2296408sR = (C2296408sR) this.b.getValue();
            c2Feed3.addCard(new AbsCard(c2296408sR) { // from class: X.09CA
                public final C2296408sR d;

                @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final float getVisiblePercentThrottle() {
                    return 0.01f;
                }

                @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                public final boolean isMeetCondition(C2Model c2Model) {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                public final int layoutId() {
                    return R.layout.__res_0x7f0d2332;
                }

                {
                    Intrinsics.checkNotNullParameter(c2296408sR, "vm");
                    this.d = c2296408sR;
                }

                @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
                public final void onClick(C2Model c2Model, C2ItemViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onClick(c2Model, holder);
                    MutableLiveData<LandscapeFeedItem> mutableLiveData = this.d.a;
                    Intrinsics.checkNotNull(c2Model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
                    mutableLiveData.setValue(c2Model);
                }

                @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
                public final void onCardGone(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
                    C2Model mCurrentData;
                    LandscapeFeedItem landscapeFeedItem2;
                    Intrinsics.checkNotNullParameter(contextState, "contextState");
                    String desc = null;
                    if (c2ItemViewHolder != null) {
                        mCurrentData = c2ItemViewHolder.getMCurrentData();
                    } else {
                        mCurrentData = null;
                    }
                    if ((mCurrentData instanceof LandscapeFeedItem) && (landscapeFeedItem2 = (LandscapeFeedItem) mCurrentData) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("gone = ");
                        Aweme aweme = landscapeFeedItem2.getAweme();
                        if (aweme != null) {
                            desc = aweme.getDesc();
                        }
                        sb.append(desc);
                        StringBuilderCache.release(sb);
                    }
                }

                @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
                public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
                    C2Model mCurrentData;
                    LandscapeFeedItem landscapeFeedItem2;
                    String desc;
                    Intrinsics.checkNotNullParameter(contextState, "contextState");
                    String aid = null;
                    if (c2ItemViewHolder != null) {
                        mCurrentData = c2ItemViewHolder.getMCurrentData();
                    } else {
                        mCurrentData = null;
                    }
                    if ((mCurrentData instanceof LandscapeFeedItem) && (landscapeFeedItem2 = (LandscapeFeedItem) mCurrentData) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("display = ");
                        Aweme aweme = landscapeFeedItem2.getAweme();
                        if (aweme != null) {
                            desc = aweme.getDesc();
                        } else {
                            desc = null;
                        }
                        sb.append(desc);
                        StringBuilderCache.release(sb);
                        Aweme aweme2 = landscapeFeedItem2.getAweme();
                        String str = this.d.b;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", str);
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_more_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logLandscapeMorePageShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
                    }
                }

                @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
                    LandscapeFeedItem landscapeFeedItem2;
                    Aweme aweme;
                    long diggCount;
                    UrlModel cover;
                    int duration;
                    String nickname = null;
                    if ((c2Model instanceof LandscapeFeedItem) && (landscapeFeedItem2 = (LandscapeFeedItem) c2Model) != null && (aweme = landscapeFeedItem2.getAweme()) != null && c2ItemViewHolder != null) {
                        TextView textView = (TextView) c2ItemViewHolder.getView(R.id._4jm_res_0x7f0ac62d);
                        if (textView != null) {
                            AhaUtil.Companion.getClass();
                            Time time = Time.LIZ;
                            Video video = aweme.getVideo();
                            if (video != null) {
                                duration = video.getDuration();
                            } else {
                                duration = 0;
                            }
                            time.getClass();
                            textView.setText(C568660MBx.LIZ(C568660MBx.LJ(duration)));
                            ViewExtensionsKt.LJIIIIZZ(textView);
                        }
                        View view4 = c2ItemViewHolder.getView(R.id.p5w);
                        if (view4 != null) {
                            ViewExtensionsKt.makeGone(view4);
                        }
                        SmartImageView smartImageView = (SmartImageView) c2ItemViewHolder.getView(R.id.zd_);
                        if (smartImageView != null) {
                            Video video2 = aweme.getVideo();
                            if (video2 != null) {
                                cover = video2.getCover();
                            } else {
                                cover = null;
                            }
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                        TextView textView2 = (TextView) c2ItemViewHolder.getView(R.id.zc5);
                        if (textView2 != null) {
                            textView2.setText(landscapeFeedItem2.getAwemeDesc());
                            if (C2315108vS.LJFF(aweme)) {
                                MixInternalService.LJIIIIZZ().LIZ(aweme, textView2, false);
                            }
                        }
                        TextView textView3 = (TextView) c2ItemViewHolder.getView(R.id.f6u);
                        if (textView3 != null) {
                            AwemeStatistics statistics = aweme.getStatistics();
                            if (statistics != null) {
                                diggCount = statistics.getDiggCount();
                            } else {
                                diggCount = 0;
                            }
                            textView3.setText(C1HGI.LIZIZ(diggCount));
                        }
                        TextView textView4 = (TextView) c2ItemViewHolder.getView(R.id._4ch_res_0x7f0ac50d);
                        if (textView4 != null) {
                            User author = aweme.getAuthor();
                            if (author != null) {
                                nickname = author.getNickname();
                            }
                            textView4.setText(nickname);
                        }
                    }
                }
            });
        }
        LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) this.c.getValue();
        if (landscapeActivityVM != null && (c09b0 = landscapeActivityVM.V0) != null) {
            c09b0.observe(getQContext().lifecycleOwner(), this.h, true);
        }
    }

    public final void T(LandscapeFeedItem landscapeFeedItem, boolean z, List<LandscapeFeedItem> list) {
        String id;
        SmartRefreshLayout smartRefreshLayout;
        View view;
        C1B7V c1b7v;
        View view2;
        SmartRefreshLayout smartRefreshLayout2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestFinish = ");
        sb.append(landscapeFeedItem.getId());
        sb.append(", current = ");
        LandscapeFeedItem landscapeFeedItem2 = this.f;
        String id2 = null;
        if (landscapeFeedItem2 != null) {
            id = landscapeFeedItem2.getId();
        } else {
            id = null;
        }
        sb.append(id);
        sb.append(", success = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        String id3 = landscapeFeedItem.getId();
        LandscapeFeedItem landscapeFeedItem3 = this.f;
        if (landscapeFeedItem3 != null) {
            id2 = landscapeFeedItem3.getId();
        }
        if (!Intrinsics.areEqual(id3, id2)) {
            return;
        }
        if (z) {
            C2Feed c2Feed = this.d;
            if (c2Feed != null) {
                C2Feed.feed$default(c2Feed, list, false, false, false, 0, 28, null);
            }
            C2Feed c2Feed2 = this.d;
            if (c2Feed2 != null && (smartRefreshLayout2 = c2Feed2.f) != null) {
                smartRefreshLayout2.setVisibility(0);
            }
            C2Feed c2Feed3 = this.d;
            if (c2Feed3 != null && (view2 = c2Feed3.j) != null) {
                view2.setVisibility(8);
            }
            C1052903xM c1052903xM = this.g;
            if (c1052903xM != null) {
                c1052903xM.setVisibility(8);
                return;
            }
            return;
        }
        C2Feed c2Feed4 = this.d;
        if (c2Feed4 != null && (c1b7v = c2Feed4.q) != null) {
            c1b7v.LIZ();
        }
        C1052903xM c1052903xM2 = this.g;
        if (c1052903xM2 != null) {
            c1052903xM2.setVisibility(0);
        }
        C2Feed c2Feed5 = this.d;
        if (c2Feed5 != null && (view = c2Feed5.j) != null) {
            view.setVisibility(8);
        }
        C2Feed c2Feed6 = this.d;
        if (c2Feed6 == null || (smartRefreshLayout = c2Feed6.f) == null) {
            return;
        }
        smartRefreshLayout.setVisibility(8);
    }
}
