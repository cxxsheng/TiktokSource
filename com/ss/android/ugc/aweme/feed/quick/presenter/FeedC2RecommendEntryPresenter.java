package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C098S;
import X.C0CYH;
import X.C1516505pw;
import X.C1BLU;
import X.C1BM6;
import X.C1BN0;
import X.C2207471BLa;
import X.C2207481BLb;
import X.C2207501BLd;
import X.C2285008qb;
import X.InterfaceC1234520i7b;
import Y.AObserverS273S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryEasyQuitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryReturnStrongExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryRoundQuitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2NewEntryDefaultIconResourceReplaceExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntryHotZoneExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntryNoZoomExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntrySinglePanelEditExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntryWeakAB;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.feed.experiment.C2RecommendEntryLongPressPanelSettingExp;
import com.ss.android.ugc.aweme.feed.experiment.C2RecommendEntrySettingSwitch;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.C2LongClickFrameLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class FeedC2RecommendEntryPresenter extends FeedKtAsyncPresenter {
    public static boolean I = true;
    public boolean A;
    public FeedItemFragmentVM B;
    public final Lazy C = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(300));
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 455));
    public final Lazy E = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 397));
    public final Lazy F = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 396));
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 454));
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 398));
    public C2LongClickFrameLayout q;
    public LinearLayout r;
    public SmartImageView s;

    /* renamed from: t, reason: collision with root package name */
    public SmartImageView f10033t;
    public DuxTextView u;
    public SmartImageView v;
    public View w;
    public volatile int x;
    public int y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        EventBusWrapper.unregister(this);
    }

    public final C2AcViewModel LJJJJLL() {
        return (C2AcViewModel) this.F.getValue();
    }

    public final void LJJJJLI() {
        int i;
        String strLIZIZ;
        if (C2RecommendFeedNewEntryExp.LJIIIZ()) {
            i = R.drawable.__res_0x7f08135d;
        } else {
            i = R.drawable.__res_0x7f08135e;
        }
        SmartImageView smartImageView = this.v;
        if (smartImageView != null) {
            C0CYH c0cyhLIZJ = C2RecommendEntryWeakAB.LIZJ();
            if (c0cyhLIZJ == null || (strLIZIZ = c0cyhLIZJ.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZIZ);
            lightenImageRequestBuilderLoad.LJIJI = i;
            lightenImageRequestBuilderLoad.placeholder(i);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        LJJLIIIJ();
    }

    public final void LJJLI() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("smoothScroll", false);
            bundle.putString("enterType", EnterMethod.CLICK_INTERACTED_BUTTON.getMethod());
            bundle.putString("parentTabId", "homepage_hot_container");
            bundle.putString("enter_from", this.h);
            bundle.putString("route_cid", "FeedC2RecommendEntryPresenter_switchToC2Feed");
            topTabAbility.switchToTab("homepage_square", bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        Boolean value;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        if (!C2EntryEasyQuitExp.LIZ() && !C2EntryRoundQuitExp.LIZ() && !C2RecommendNewEntryLongPressDragExp.LIZJ() && C1516505pw.LIZ()) {
            C2AcViewModel c2AcViewModelLJJJJLL = LJJJJLL();
            if (c2AcViewModelLJJJJLL != null && (qLiveData2 = c2AcViewModelLJJJJLL.n) != null) {
                value = qLiveData2.getValue();
            } else {
                value = null;
            }
            if (!C098S.LIZIZ(value)) {
                C2207481BLb.LJ("cold_launch", null, false);
                C2AcViewModel c2AcViewModelLJJJJLL2 = LJJJJLL();
                if (c2AcViewModelLJJJJLL2 != null && (qLiveData = c2AcViewModelLJJJJLL2.n) != null) {
                    qLiveData.postValue(Boolean.TRUE);
                }
            }
        }
    }

    public final void LJJJJZ() {
        String string;
        int i;
        Object obj = ((Map) this.C.getValue()).get("icon");
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        if (C2RecommendFeedNewEntryExp.LJIIIZ()) {
            SmartImageView smartImageView = this.s;
            if (smartImageView != null) {
                if (((Boolean) C2NewEntryDefaultIconResourceReplaceExp.LIZ.getValue()).booleanValue()) {
                    i = R.drawable.__res_0x7f081361;
                } else {
                    i = R.drawable.__res_0x7f081360;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(string);
                lightenImageRequestBuilderLoad.LJIJI = i;
                lightenImageRequestBuilderLoad.placeholder(i);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
        } else {
            SmartImageView smartImageView2 = this.f10033t;
            if (smartImageView2 != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(string);
                lightenImageRequestBuilderLoad2.LJIJI = R.drawable.__res_0x7f08135c;
                lightenImageRequestBuilderLoad2.placeholder(R.drawable.__res_0x7f08135c);
                lightenImageRequestBuilderLoad2.into(smartImageView2);
                lightenImageRequestBuilderLoad2.display();
            }
        }
        LJJLIIIJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.B
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r0 = r0.o4
            if (r0 == 0) goto L9e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.feed.ui.C2LongClickFrameLayout r2 = r5.q
            if (r2 == 0) goto L97
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.B
            if (r0 == 0) goto L25
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.o4
            if (r1 == 0) goto L25
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.postValue(r0)
        L25:
            com.bytedance.keva.Keva r0 = X.C1BM6.LIZ
            float r2 = r2.getTranslationY()
            com.bytedance.keva.Keva r1 = X.C1BM6.LIZ
            if (r1 == 0) goto L34
            java.lang.String r0 = "drag_translateY"
            r1.storeFloat(r0, r2)
        L34:
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp.LIZ()
            r4 = 0
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.B
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus> r0 = r0.p4
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r0.getValue()
        L47:
            com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus r3 = com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus.REAL_LEFT_SLIDE
            if (r0 != r3) goto L9c
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.B
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.r4
            if (r1 == 0) goto L58
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
        L58:
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp.LIZIZ()
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.B
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.c2recommend.helper.RightSlideStatus> r0 = r0.q4
            if (r0 == 0) goto L98
            java.lang.Object r1 = r0.getValue()
        L6a:
            com.ss.android.ugc.aweme.c2recommend.helper.RightSlideStatus r0 = com.ss.android.ugc.aweme.c2recommend.helper.RightSlideStatus.REAL_RIGHT_SLIDE
            if (r1 != r0) goto L7b
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.B
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.s4
            if (r1 == 0) goto L7b
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
        L7b:
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel r0 = r5.LJJJJLL()
            if (r0 == 0) goto L97
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.String, com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus>> r2 = r0.r
            if (r2 == 0) goto L97
            kotlin.Pair r1 = new kotlin.Pair
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJJIJLIJ()
            if (r0 == 0) goto L91
            java.lang.String r4 = r0.getAid()
        L91:
            r1.<init>(r4, r3)
            r2.setValue(r1)
        L97:
            return
        L98:
            r1 = r4
            goto L6a
        L9a:
            r0 = r4
            goto L47
        L9c:
            r3 = r4
            goto L58
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter.LJJJLIIL():void");
    }

    public final void LJJLIIIIJ() {
        MutableLiveData<String> mutableLiveData;
        String aid;
        Keva keva = C2207481BLb.LIZ;
        C2207481BLb.LIZ(true);
        C2207471BLa.LIZ.getClass();
        Keva keva2 = C2207471BLa.LIZJ;
        if (keva2 != null) {
            keva2.storeBoolean("c2_keep_strong_status", false);
        }
        C2207501BLd c2207501BLd = C2207501BLd.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c2207501BLd.getClass();
        Keva keva3 = C2207501BLd.LIZJ;
        if (keva3 != null) {
            keva3.storeLong("c2_weak_start_time", jCurrentTimeMillis);
        }
        if (C2EntryReturnStrongExp.LIZ()) {
            C2207501BLd.LIZJ();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1BLZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.z = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.z = true;
            }
        });
        animatorSet.playSequentially(LJJL(200L), LJJJZ(200L, new ALambdaS877S0100000_46(this, 456)));
        animatorSet.start();
        C2AcViewModel c2AcViewModelLJJJJLL = LJJJJLL();
        if (c2AcViewModelLJJJJLL != null && (mutableLiveData = c2AcViewModelLJJJJLL.p) != null) {
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                aid = awemeLJJIJLIJ.getAid();
            } else {
                aid = null;
            }
            mutableLiveData.setValue(aid);
        }
        Keva keva4 = C1BM6.LIZ;
        C2207481BLb.LJ("slide_weaken", C1BM6.LIZLLL(this.q), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0172 A[Catch: Exception -> 0x01b0, TryCatch #0 {Exception -> 0x01b0, blocks: (B:78:0x011a, B:80:0x0124, B:82:0x012a, B:92:0x015b, B:93:0x0162, B:95:0x0172, B:97:0x0178, B:98:0x0183, B:99:0x01a6, B:91:0x014f, B:83:0x012f, B:85:0x013f), top: B:104:0x011a }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a6 A[Catch: Exception -> 0x01b0, TRY_LEAVE, TryCatch #0 {Exception -> 0x01b0, blocks: (B:78:0x011a, B:80:0x0124, B:82:0x012a, B:92:0x015b, B:93:0x0162, B:95:0x0172, B:97:0x0178, B:98:0x0183, B:99:0x01a6, B:91:0x014f, B:83:0x012f, B:85:0x013f), top: B:104:0x011a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJ() {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter.LJJLIIIJ():void");
    }

    public static void LJJJLL(View view) {
        NoZoomStrategy noZoomStrategy;
        if (LargeFontModeService.LIZ().isLargeFontMode() && !((Boolean) C2RecommendEntryNoZoomExp.LIZ.getValue()).booleanValue()) {
            if (view instanceof TextView) {
                noZoomStrategy = NoZoomStrategy.NO_FONT_SCALE;
            } else {
                noZoomStrategy = NoZoomStrategy.NO_VIEW_ZOOM;
            }
            ViewZoomApiKt.LIZJ(view, 1.15f, 1.15f, noZoomStrategy, true, 8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        if (C2RecommendEntryWeakAB.LIZ() && C2RecommendEntryWeakAB.LIZIZ().LIZ() > 0) {
            Keva keva = C2207481BLb.LIZ;
            Keva keva2 = C2207481BLb.LIZ;
            if (keva2 == null || keva2.getLong("c2_last_enter_time", 0L) == 0) {
                C2207481BLb.LJII(1L);
            }
        }
    }

    public final Animator LJJL(long j) {
        final int width;
        C2LongClickFrameLayout c2LongClickFrameLayout = this.q;
        if (c2LongClickFrameLayout != null) {
            width = c2LongClickFrameLayout.getWidth();
        } else {
            width = 0;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1BLX
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FeedC2RecommendEntryPresenter feedC2RecommendEntryPresenter = this.a;
                int i = width;
                C2LongClickFrameLayout c2LongClickFrameLayout2 = feedC2RecommendEntryPresenter.q;
                if (c2LongClickFrameLayout2 != null) {
                    float f = i;
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    c2LongClickFrameLayout2.setTranslationX(0 + (f * ((Float) animatedValue).floatValue()));
                }
            }
        });
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    @Subscribe
    public final void onFeedC2EntryRecommendEntryEvent(C1BLU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C2RecommendEntrySettingSwitch.LIZ() && !C2RecommendEntryLongPressPanelSettingExp.LIZ() && !C2RecommendEntrySinglePanelEditExp.LIZ()) {
            return;
        }
        getQuery().LJJ(new ALambdaS571S0200000_46(event, this, 52));
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, X.1BLV] */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        MutableLiveData<Boolean> mutableLiveDataYk1;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        FeedItemFragmentVM feedItemFragmentVM2;
        QLiveData<String> qLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.B = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (C2RecommendNewEntryLongPressDragExp.LIZJ() && (feedItemFragmentVM2 = this.B) != null && (qLiveData3 = feedItemFragmentVM2.a5) != null) {
            qLiveData3.observe(fragment, new AObserverS273S0100000_46(this, 19));
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (C2RecommendEntryWeakAB.LIZ()) {
            C2AcViewModel c2AcViewModelLJJJJLL = LJJJJLL();
            if (c2AcViewModelLJJJJLL != null && (mutableLiveData2 = c2AcViewModelLJJJJLL.q) != null) {
                mutableLiveData2.observe(fragment, new C2285008qb(new ALambdaS930S0100000_46(this, 422)));
            }
            C2AcViewModel c2AcViewModelLJJJJLL2 = LJJJJLL();
            if (c2AcViewModelLJJJJLL2 != null && (mutableLiveData = c2AcViewModelLJJJJLL2.p) != null) {
                mutableLiveData.observe(fragment, new C2285008qb(new ALambdaS917S0100000_33(this, 296)));
            }
            objectRef.element = new InterfaceC1234520i7b() { // from class: X.1BLV
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    String aid;
                    String aid2;
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    Aweme awemeAl1 = C2002107m4.al1(this.a.getQContext().activity());
                    if (awemeAl1 == null || (aid = awemeAl1.getAid()) == null) {
                        aid = "";
                    }
                    String aid3 = null;
                    if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                        Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                        if (awemeLJJIJLIJ != null) {
                            aid2 = awemeLJJIJLIJ.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (Intrinsics.areEqual(aid, aid2)) {
                            Keva keva = C2207481BLb.LIZ;
                            boolean zLJIIIIZZ = C2207481BLb.LJIIIIZZ();
                            FeedC2RecommendEntryPresenter feedC2RecommendEntryPresenter = this.a;
                            if (zLJIIIIZZ != feedC2RecommendEntryPresenter.A) {
                                Keva keva2 = C1BM6.LIZ;
                                C2207481BLb.LJ("back_from_square", C1BM6.LIZLLL(feedC2RecommendEntryPresenter.q), false);
                                return;
                            }
                            return;
                        }
                    }
                    if (!Intrinsics.areEqual(tabId, "homepage_square") || !Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot")) {
                        return;
                    }
                    Aweme awemeLJJIJLIJ2 = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null) {
                        aid3 = awemeLJJIJLIJ2.getAid();
                    }
                    if (!Intrinsics.areEqual(aid, aid3)) {
                        return;
                    }
                    FeedC2RecommendEntryPresenter feedC2RecommendEntryPresenter2 = this.a;
                    Keva keva3 = C2207481BLb.LIZ;
                    feedC2RecommendEntryPresenter2.A = C2207481BLb.LJIIIIZZ();
                }
            };
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV((InterfaceC1234520i7b) objectRef.element, "homepage_hot_container");
            }
        }
        if (C2RecommendNewEntryLongPressDragExp.LIZIZ()) {
            FeedItemFragmentVM feedItemFragmentVM3 = this.B;
            if (feedItemFragmentVM3 != null && (qLiveData2 = feedItemFragmentVM3.s4) != null) {
                qLiveData2.observe(fragment, new AObserverS273S0100000_46(this, 20));
            }
            if (C2RecommendEntrySinglePanelEditExp.LIZ() && (feedItemFragmentVM = this.B) != null && (qLiveData = feedItemFragmentVM.v4) != null) {
                qLiveData.observe(fragment, new AObserverS273S0100000_46(this, 21));
            }
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.B;
        if (feedItemFragmentVM4 != null && (mutableLiveDataYk1 = feedItemFragmentVM4.Yk1()) != null) {
            mutableLiveDataYk1.observe(fragment, new C2285008qb(new ALambdaS885S0100000_1(objectRef, (Ref.ObjectRef<Effect>) 167)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS877S0100000_46(this, 457));
    }

    public final ValueAnimator LJJJZ(long j, final Function0<Unit> function0) {
        boolean z;
        int iRoundToInt;
        int iRoundToInt2;
        if (LargeFontModeService.LIZ().isLargeFontMode() && !((Boolean) C2RecommendEntryNoZoomExp.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (C2RecommendEntryHotZoneExp.LIZJ().LIZIZ() == 1) {
            iRoundToInt = C2RecommendEntryHotZoneExp.LIZJ().LIZJ() + C2RecommendEntryHotZoneExp.LIZJ().LJI();
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (z) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 48.3d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        final int i = iRoundToInt + iRoundToInt2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1BLW
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C2LongClickFrameLayout c2LongClickFrameLayout = this.a.q;
                if (c2LongClickFrameLayout != null) {
                    float f = i;
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    c2LongClickFrameLayout.setTranslationX(f + (((Float) animatedValue).floatValue() * i));
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1BLY
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                this.LJJLIIIJ();
            }
        });
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
