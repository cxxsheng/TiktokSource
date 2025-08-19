package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view;

import X.AbstractC2182261AMb;
import X.C05GO;
import X.C08NF;
import X.C0XNL;
import X.C1369710lde;
import X.C1374850llw;
import X.C1AMI;
import X.C1AO8;
import X.C1AOG;
import X.C1AOH;
import X.C1AQ2;
import X.C2268221DjV;
import X.InterfaceC1367050lZM;
import X.InterfaceC744600T2p;
import Y.ACListenerS22S0200000_9;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view.StickPointMultiMusicView;
import com.ss.android.ugc.aweme.tools.music.proxy.CollectMusicItemAdapterProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS143S0101000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class StickPointMultiMusicView extends FrameLayout implements C1AMI {
    public View a;
    public StyleTabLayout b;
    public RecyclerView c;
    public RecyclerView d;
    public View e;
    public View f;
    public TextView g;
    public View h;
    public DmtStatusView i;
    public C1AO8 j;
    public C1AOG k;
    public C05GO l;

    /* renamed from: m, reason: collision with root package name */
    public int f12387m;
    public final C1AOH n;

    @Override // X.C1AMI
    public final void LIZIZ() {
    }

    @Override // X.C1AMI
    public final void LIZJ() {
    }

    @Override // X.C1AMI
    public final View asView() {
        return this;
    }

    @Override // X.C1AMI
    public final void showLoadingView() {
    }

    @Override // X.C1AMI
    public void setCollectMusicCallback(C1AOG callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.k = callback;
    }

    @Override // X.C1AMI
    public void setStickPointMusicListener(C05GO listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
    }

    @Override // X.C1AMI
    public void setButtonClickable(boolean z) {
        View view = this.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChangeVideoSegment");
            view = null;
        }
        view.setClickable(z);
    }

    @Override // X.C1AMI
    public void setRecyclerViewAdapter(AbstractC2182261AMb musicItemAdapter) {
        Intrinsics.checkNotNullParameter(musicItemAdapter, "musicItemAdapter");
        RecyclerView recyclerView = this.c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecommendRecyclerView");
            recyclerView = null;
        }
        recyclerView.setAdapter(musicItemAdapter);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.v.StickPointMultiMusicView", "com_ss_android_ugc_aweme_shortvideo_cut_stickingpoint_view_StickPointMultiMusicView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1AMI
    public final void LIZ(int i) {
        int i2 = this.f12387m;
        RecyclerView recyclerView = null;
        if (i2 != 0) {
            if (i2 == 1) {
                C1AO8 c1ao8 = this.j;
                if (c1ao8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                    c1ao8 = null;
                }
                C1AO8 c1ao82 = this.j;
                if (c1ao82 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                    c1ao82 = null;
                }
                c1ao8.LJJJJLL(c1ao82.LJJL());
                RecyclerView recyclerView2 = this.d;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFavoriteRecyclerView");
                } else {
                    recyclerView = recyclerView2;
                }
                recyclerView.smoothScrollToPosition(i - 1);
                return;
            }
            return;
        }
        C1AO8 c1ao83 = this.j;
        if (c1ao83 != null) {
            c1ao83.LJJJJZI();
            C1AO8 c1ao84 = this.j;
            if (c1ao84 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                c1ao84 = null;
            }
            c1ao84.LJJJJLL(-1);
        }
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecommendRecyclerView");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.smoothScrollToPosition(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.1AOE] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1AO7] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1AOC] */
    public final void LIZLLL(int i) {
        if (this.f12387m == i) {
            return;
        }
        C1AOG c1aog = this.k;
        if (c1aog != null) {
            c1aog.O(i);
        }
        View view = null;
        C1AO8 c1ao8 = null;
        if (i != 0) {
            if (i == 1) {
                View view2 = this.e;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecommendContainer");
                    view2 = null;
                }
                view2.setVisibility(8);
                View view3 = this.f;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFavoriteContainer");
                    view3 = null;
                }
                view3.setVisibility(0);
                if (this.j == null) {
                    CollectMusicItemAdapterProxy collectMusicItemAdapterProxyLJJJ = this.n.LJJJ(new C08NF() { // from class: X.1AOE
                        @Override // X.C08NF
                        public final void LIZ(int i2, View view4) {
                            Intrinsics.checkNotNullParameter(view4, "view");
                            C1AO8 c1ao82 = this.a.j;
                            C1AO8 c1ao83 = null;
                            if (c1ao82 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                c1ao82 = null;
                            }
                            if (c1ao82.LJJJJZ(i2) == null) {
                                return;
                            }
                            C1AO8 c1ao84 = this.a.j;
                            if (c1ao84 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                c1ao84 = null;
                            }
                            c1ao84.LJJJLIIL(i2);
                            C1AO8 c1ao85 = this.a.j;
                            if (c1ao85 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                            } else {
                                c1ao83 = c1ao85;
                            }
                            c1ao83.LJJJZ(i2, new ALambdaS143S0101000_46(this.a, i2, 8));
                        }
                    });
                    this.j = collectMusicItemAdapterProxyLJJJ;
                    CollectMusicItemAdapterProxy collectMusicItemAdapterProxy = collectMusicItemAdapterProxyLJJJ;
                    if (collectMusicItemAdapterProxyLJJJ == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                        collectMusicItemAdapterProxy = 0;
                    }
                    collectMusicItemAdapterProxy.LIZ(new InterfaceC1367050lZM() { // from class: X.1AO7
                        @Override // X.InterfaceC1367050lZM
                        public final void loadMore() {
                            C1AO8 c1ao82 = this.a.j;
                            if (c1ao82 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                c1ao82 = null;
                            }
                            c1ao82.showLoadMoreLoading();
                            this.a.n.LJIIIZ();
                        }
                    });
                    RecyclerView recyclerView = this.d;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteRecyclerView");
                        recyclerView = null;
                    }
                    C1AO8 c1ao82 = this.j;
                    if (c1ao82 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                    } else {
                        c1ao8 = c1ao82;
                    }
                    recyclerView.setAdapter(c1ao8.LJJJLL());
                    this.n.LJJIIJ(new C1AQ2() { // from class: X.1AOC
                        @Override // X.C1AQ2
                        public final void q() {
                            final StickPointMultiMusicView stickPointMultiMusicView = this.LIZ;
                            TimonTransmit.android_view_View_post(stickPointMultiMusicView, new Runnable() { // from class: X.1AOB
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1AO8 c1ao83 = stickPointMultiMusicView.j;
                                    TextView textView = null;
                                    if (c1ao83 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                        c1ao83 = null;
                                    }
                                    c1ao83.LJJLI();
                                    RecyclerView recyclerView2 = stickPointMultiMusicView.d;
                                    if (recyclerView2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteRecyclerView");
                                        recyclerView2 = null;
                                    }
                                    recyclerView2.setVisibility(4);
                                    TextView textView2 = stickPointMultiMusicView.g;
                                    if (textView2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteEmptyView");
                                        textView2 = null;
                                    }
                                    textView2.setVisibility(0);
                                    TextView textView3 = stickPointMultiMusicView.g;
                                    if (textView3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteEmptyView");
                                    } else {
                                        textView = textView3;
                                    }
                                    textView.setText(stickPointMultiMusicView.getContext().getString(R.string.__res_0x7f111593));
                                }
                            });
                        }

                        @Override // X.C1AQ2
                        public final void r() {
                            final StickPointMultiMusicView stickPointMultiMusicView = this.LIZ;
                            TimonTransmit.android_view_View_post(stickPointMultiMusicView, new Runnable() { // from class: X.1AOA
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1AO8 c1ao83 = stickPointMultiMusicView.j;
                                    TextView textView = null;
                                    if (c1ao83 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                        c1ao83 = null;
                                    }
                                    c1ao83.LJJLI();
                                    RecyclerView recyclerView2 = stickPointMultiMusicView.d;
                                    if (recyclerView2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteRecyclerView");
                                        recyclerView2 = null;
                                    }
                                    recyclerView2.setVisibility(4);
                                    TextView textView2 = stickPointMultiMusicView.g;
                                    if (textView2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteEmptyView");
                                        textView2 = null;
                                    }
                                    textView2.setVisibility(0);
                                    TextView textView3 = stickPointMultiMusicView.g;
                                    if (textView3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteEmptyView");
                                        textView3 = null;
                                    }
                                    textView3.setText(stickPointMultiMusicView.getContext().getString(R.string.__res_0x7f112c36));
                                    TextView textView4 = stickPointMultiMusicView.g;
                                    if (textView4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteEmptyView");
                                    } else {
                                        textView = textView4;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(stickPointMultiMusicView, 3892));
                                }
                            });
                        }

                        @Override // X.C1AQ2
                        public final void s() {
                            final StickPointMultiMusicView stickPointMultiMusicView = this.LIZ;
                            TimonTransmit.android_view_View_post(stickPointMultiMusicView, new Runnable() { // from class: X.1AOD
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    RecyclerView recyclerView2 = stickPointMultiMusicView.d;
                                    C1AO8 c1ao83 = null;
                                    if (recyclerView2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteRecyclerView");
                                        recyclerView2 = null;
                                    }
                                    recyclerView2.setVisibility(0);
                                    C1AO8 c1ao84 = stickPointMultiMusicView.j;
                                    if (c1ao84 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                    } else {
                                        c1ao83 = c1ao84;
                                    }
                                    c1ao83.LJJJLZIJ();
                                }
                            });
                        }

                        @Override // X.C1AQ2
                        public final void onRefreshResult(final List<? extends AVMusic> musicList, final boolean z) {
                            Intrinsics.checkNotNullParameter(musicList, "musicList");
                            final StickPointMultiMusicView stickPointMultiMusicView = this.LIZ;
                            TimonTransmit.android_view_View_post(stickPointMultiMusicView, new Runnable() { // from class: X.1AO9
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    RecyclerView recyclerView2 = stickPointMultiMusicView.d;
                                    C1AO8 c1ao83 = null;
                                    if (recyclerView2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteRecyclerView");
                                        recyclerView2 = null;
                                    }
                                    recyclerView2.setVisibility(0);
                                    TextView textView = stickPointMultiMusicView.g;
                                    if (textView == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteEmptyView");
                                        textView = null;
                                    }
                                    textView.setVisibility(8);
                                    C1AO8 c1ao84 = stickPointMultiMusicView.j;
                                    if (c1ao84 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                        c1ao84 = null;
                                    }
                                    c1ao84.LJJLI();
                                    C1AO8 c1ao85 = stickPointMultiMusicView.j;
                                    if (c1ao85 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                        c1ao85 = null;
                                    }
                                    c1ao85.setData(musicList);
                                    C1AO8 c1ao86 = stickPointMultiMusicView.j;
                                    if (c1ao86 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                        c1ao86 = null;
                                    }
                                    c1ao86.LJJJJJL(true);
                                    if (!z) {
                                        C1AO8 c1ao87 = stickPointMultiMusicView.j;
                                        if (c1ao87 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                            c1ao87 = null;
                                        }
                                        c1ao87.LJJJJL();
                                        C1AO8 c1ao88 = stickPointMultiMusicView.j;
                                        if (c1ao88 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                        } else {
                                            c1ao83 = c1ao88;
                                        }
                                        c1ao83.LJJJJJL(false);
                                        return;
                                    }
                                    C1AO8 c1ao89 = stickPointMultiMusicView.j;
                                    if (c1ao89 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mCollectMusicAdapter");
                                    } else {
                                        c1ao83 = c1ao89;
                                    }
                                    c1ao83.LJJJJLI();
                                }
                            });
                        }
                    });
                }
                this.n.LJI();
            }
        } else {
            View view4 = this.e;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecommendContainer");
                view4 = null;
            }
            view4.setVisibility(0);
            View view5 = this.f;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFavoriteContainer");
            } else {
                view = view5;
            }
            view.setVisibility(8);
        }
        this.f12387m = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickPointMultiMusicView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = C2268221DjV.LIZ().LJLJLLL();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2118, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        StyleTabLayout styleTabLayout = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wn6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (StyleTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.a;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContentView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vk__res_0x7f0a8d90);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.a;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContentView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ibu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view3 = this.a;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContentView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.vmp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.c = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view4 = this.a;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContentView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ibw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.d = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View view5 = this.a;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContentView");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.gk9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View view6 = this.a;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContentView");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.db1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View view7 = this.a;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContentView");
            view7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        RecyclerView recyclerView = this.c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecommendRecyclerView");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: X.1AOL
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void smoothScrollToPosition(RecyclerView recyclerView2, RecyclerView.State state, int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                final Context context2 = recyclerView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context2) { // from class: X.1AON
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2);
                        Intrinsics.checkNotNullParameter(context2, "context");
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                        Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                        return 150.0f / displayMetrics.densityDpi;
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                        return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
                    }
                };
                linearSmoothScroller.setTargetPosition(i);
                startSmoothScroll(linearSmoothScroller);
            }
        };
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFavoriteRecyclerView");
            recyclerView2 = null;
        }
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(context) { // from class: X.1AOL
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void smoothScrollToPosition(RecyclerView recyclerView22, RecyclerView.State state, int i) {
                Intrinsics.checkNotNullParameter(recyclerView22, "recyclerView");
                final Context context2 = recyclerView22.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context2) { // from class: X.1AON
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2);
                        Intrinsics.checkNotNullParameter(context2, "context");
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                        Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                        return 150.0f / displayMetrics.densityDpi;
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                        return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
                    }
                };
                linearSmoothScroller.setTargetPosition(i);
                startSmoothScroll(linearSmoothScroller);
            }
        };
        linearLayoutManager2.setOrientation(0);
        recyclerView2.setLayoutManager(linearLayoutManager2);
        View view8 = this.a;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContentView");
            view8 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.db1), new ACListenerS40S0100000_2(this, 3893));
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        StyleTabLayout styleTabLayout2 = this.b;
        if (styleTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            styleTabLayout2 = null;
        }
        styleTabLayout2.setVisibility(0);
        StyleTabLayout styleTabLayout3 = this.b;
        if (styleTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
        } else {
            styleTabLayout = styleTabLayout3;
        }
        C1374850llw c1374850llwNewTab = styleTabLayout.newTab();
        Context context2 = styleTabLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1369710lde c1369710lde = new C1369710lde(context2, 0);
        c1369710lde.setText(c1369710lde.getContext().getResources().getString(R.string.__res_0x7f118202));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde, new ACListenerS22S0200000_9(this, styleTabLayout, 19));
        c1374850llwNewTab.LJ = c1369710lde;
        c1374850llwNewTab.LIZJ();
        styleTabLayout.addTab(c1374850llwNewTab);
        C1374850llw c1374850llwNewTab2 = styleTabLayout.newTab();
        Context context3 = styleTabLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C1369710lde c1369710lde2 = new C1369710lde(context3, 0);
        c1369710lde2.setText(c1369710lde2.getContext().getResources().getString(R.string.__res_0x7f118201));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde2, new ACListenerS22S0200000_9(this, styleTabLayout, 20));
        c1374850llwNewTab2.LJ = c1369710lde2;
        c1374850llwNewTab2.LIZJ();
        styleTabLayout.addTab(c1374850llwNewTab2);
        styleTabLayout.a = new InterfaceC744600T2p() { // from class: X.1AOF
            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw tab, boolean z) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                int i = tab.LIZLLL;
                if (i == 0) {
                    StickPointMobEventHelper.LJFF("recommend");
                } else {
                    if (i != 1) {
                        return;
                    }
                    StickPointMobEventHelper.LJFF("favorite");
                }
            }
        };
        styleTabLayout.selectTab(styleTabLayout.getTabAt(0));
    }
}
