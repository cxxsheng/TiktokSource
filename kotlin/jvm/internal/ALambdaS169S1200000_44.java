package kotlin.jvm.internal;

import X.AnonymousClass1962;
import X.C19AO;
import X.C21344018Xz;
import X.C21399618i7;
import X.C215361199w;
import X.C541550L5q;
import X.C787810Uoa;
import X.C792400Uvz;
import X.C929060aAv;
import X.RunnableC215360199v;
import Y.ARunnableS175S0200000_44;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.similaradvert.AdSimilarAdvertView;
import com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert.AdMultiMaterialComponent;
import com.ss.android.ugc.aweme.commercialize.depend.AdSimilarTypeDependImpl;
import com.ss.android.ugc.aweme.commercialize.depend.IAdSimilarTypeDepend;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.manager.FeedBottomBtnManagerPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnBizModuleContainer;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.rewarded_ad.feed.nonad.FeedRewardComponent;
import com.ss.android.ugc.aweme.rewarded_ad.feed.nonad.RewardVideoDualWidgetInfo;
import com.ss.android.ugc.aweme.rewarded_ad.utils.FifoMap;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes40.dex */
public class ALambdaS169S1200000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS169S1200000_44 aLambdaS169S1200000_44) {
        AnonymousClass1962 anonymousClass1962 = (AnonymousClass1962) aLambdaS169S1200000_44.l2;
        if (anonymousClass1962 != null) {
            anonymousClass1962.LIZ((Bundle) aLambdaS169S1200000_44.l1, aLambdaS169S1200000_44.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS169S1200000_44 aLambdaS169S1200000_44) {
        FeedBottomBtnManagerPresenter feedBottomBtnManagerPresenter = (FeedBottomBtnManagerPresenter) aLambdaS169S1200000_44.l2;
        return new FeedBottomBtnBizModuleContainer(feedBottomBtnManagerPresenter.a, feedBottomBtnManagerPresenter.n.invoke(aLambdaS169S1200000_44.s0), ((IFeedBottomBtnFactory) aLambdaS169S1200000_44.l1).createModule());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.08cG, android.view.View$OnLayoutChangeListener] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS169S1200000_44 aLambdaS169S1200000_44) {
        final TextView textView;
        AsyncQuery asyncQuery = (AsyncQuery) aLambdaS169S1200000_44.l1;
        if (asyncQuery != null) {
            textView = (TextView) asyncQuery.LJIIJ(R.id.content).LJJIJL();
        } else {
            textView = 0;
        }
        final String str = aLambdaS169S1200000_44.s0;
        final FeedSearchBaseBarPresenter feedSearchBaseBarPresenter = (FeedSearchBaseBarPresenter) aLambdaS169S1200000_44.l2;
        final ?? r2 = new View.OnLayoutChangeListener() { // from class: X.08cG
            /* JADX WARN: Removed duplicated region for block: B:53:0x00e1  */
            @Override // android.view.View.OnLayoutChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onLayoutChange(android.view.View r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17) {
                /*
                    r8 = this;
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "onAsyncBind: onLayoutChange right="
                    r1.append(r0)
                    r1.append(r12)
                    java.lang.String r0 = ", width="
                    r1.append(r0)
                    android.widget.TextView r0 = r1
                    r6 = 0
                    if (r0 == 0) goto Lec
                    int r0 = r0.getWidth()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                L1e:
                    r1.append(r0)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                    android.widget.TextView r0 = r1
                    r1 = 1
                    r5 = 0
                    if (r0 == 0) goto L31
                    int r0 = r0.getWidth()
                    if (r0 != 0) goto L31
                L30:
                    return
                L31:
                    android.widget.TextView r0 = r1
                    if (r0 == 0) goto L38
                    r0.removeOnLayoutChangeListener(r8)
                L38:
                    android.widget.TextView r0 = r1
                    if (r0 == 0) goto L49
                    android.text.Layout r0 = r0.getLayout()
                    if (r0 == 0) goto L49
                    int r0 = r0.getEllipsisCount(r1)
                    if (r0 != 0) goto L49
                    return
                L49:
                    android.widget.TextView r0 = r1
                    r7 = 0
                    if (r0 == 0) goto Le9
                    int r0 = r0.getWidth()
                    float r4 = (float) r0
                L53:
                    android.widget.TextView r0 = r1
                    if (r0 == 0) goto Le6
                    android.text.TextPaint r1 = r0.getPaint()
                    if (r1 == 0) goto Le6
                    java.lang.String r0 = r2
                    float r0 = r1.measureText(r0)
                L63:
                    float r4 = r4 - r0
                    com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter r0 = r3
                    X.19Qq r0 = r0.s
                    if (r0 == 0) goto Le4
                    java.lang.String r3 = r0.getWordOfOneWord()
                L6e:
                    android.widget.TextView r0 = r1
                    if (r0 == 0) goto L76
                    android.text.TextPaint r6 = r0.getPaint()
                L76:
                    java.lang.String r2 = "…"
                    if (r3 == 0) goto Le1
                    if (r6 == 0) goto L8e
                    boolean r0 = kotlin.text.StringsKt.isBlank(r3)
                    if (r0 != 0) goto Le1
                    int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                    if (r0 <= 0) goto L8e
                    float r0 = r6.measureText(r3)
                    int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                    if (r0 > 0) goto La6
                L8e:
                    android.widget.TextView r2 = r1
                    if (r2 == 0) goto L30
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r3)
                    java.lang.String r0 = r2
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.setText(r0)
                    return
                La6:
                    int r0 = r3.length()
                    r1 = 2
                    if (r0 < r1) goto Ld2
                    java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0.append(r3)
                    r0.append(r2)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                    float r0 = r6.measureText(r0)
                    int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                    if (r0 <= 0) goto Ld2
                    int r0 = r3.length()
                    int r0 = r0 - r1
                    java.lang.String r3 = r3.substring(r5, r0)
                    java.lang.String r0 = "substring(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                    goto La6
                Ld2:
                    java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0.append(r3)
                    r0.append(r2)
                    java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                    goto L8e
                Le1:
                    java.lang.String r3 = ""
                    goto L8e
                Le4:
                    r3 = r6
                    goto L6e
                Le6:
                    r0 = 0
                    goto L63
                Le9:
                    r4 = 0
                    goto L53
                Lec:
                    r0 = r6
                    goto L1e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnLayoutChangeListenerC2196108cG.onLayoutChange(android.view.View, int, int, int, int, int, int, int, int):void");
            }
        };
        if (textView != 0) {
            textView.addOnLayoutChangeListener(r2);
            if (!ViewCompat.isAttachedToWindow(textView)) {
                textView.removeOnLayoutChangeListener(r2);
            } else {
                textView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.19Qp
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view) {
                        textView.removeOnAttachStateChangeListener(this);
                        textView.removeOnLayoutChangeListener(r2);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS169S1200000_44 aLambdaS169S1200000_44) {
        C21344018Xz c21344018Xz = (C21344018Xz) aLambdaS169S1200000_44.l2;
        if (c21344018Xz.LIZ) {
            if (c21344018Xz.LIZIZ) {
                if (c21344018Xz.LIZJ) {
                    return new C21399618i7((Context) aLambdaS169S1200000_44.l1, aLambdaS169S1200000_44.s0);
                }
                if (!c21344018Xz.LIZLLL.getBoolean("key_has_cleared_sp")) {
                    C21399618i7 c21399618i7 = new C21399618i7((Context) aLambdaS169S1200000_44.l1, aLambdaS169S1200000_44.s0);
                    C21344018Xz c21344018Xz2 = (C21344018Xz) aLambdaS169S1200000_44.l2;
                    c21344018Xz2.LJ.execute(new ARunnableS175S0200000_44(c21399618i7, c21344018Xz2, 5));
                    return null;
                }
                return null;
            }
            return new C792400Uvz((Context) aLambdaS169S1200000_44.l1, aLambdaS169S1200000_44.s0, true);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS169S1200000_44 aLambdaS169S1200000_44) {
        AdMultiMaterialComponent adMultiMaterialComponent = (AdMultiMaterialComponent) aLambdaS169S1200000_44.l2;
        adMultiMaterialComponent.D = true;
        AdSimilarAdvertView adSimilarAdvertView = adMultiMaterialComponent.A;
        if (adSimilarAdvertView != null) {
            adSimilarAdvertView.LIZIZ((C215361199w) aLambdaS169S1200000_44.l1, aLambdaS169S1200000_44.s0);
        }
        AdMultiMaterialComponent adMultiMaterialComponent2 = (AdMultiMaterialComponent) aLambdaS169S1200000_44.l2;
        Context context = adMultiMaterialComponent2.a.getContext();
        if (context != null) {
            View view = adMultiMaterialComponent2.f4494J;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            IAdSimilarTypeDepend iAdSimilarTypeDependLIZ = AdSimilarTypeDependImpl.LIZ();
            if (iAdSimilarTypeDependLIZ != null) {
                marginLayoutParams.width = (int) C541550L5q.LIZ(context);
                marginLayoutParams.height = (int) ((C541550L5q.LIZ(context) * 0.6f) + UIUtils.dip2Px(context, 10.0f));
                marginLayoutParams.bottomMargin = iAdSimilarTypeDependLIZ.LJFF(context) + iAdSimilarTypeDependLIZ.LJ(context, adMultiMaterialComponent2.a.getAweme());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
        RunnableC215360199v runnableC215360199v = ((AdMultiMaterialComponent) aLambdaS169S1200000_44.l2).Q;
        if (runnableC215360199v != null) {
            runnableC215360199v.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS169S1200000_44 aLambdaS169S1200000_44) {
        RewardVideoDualWidgetInfo rewardVideoDualWidgetInfo;
        long jLongValue;
        long jMin;
        Long lValueOf;
        FifoMap<String, RewardedAdTimer> fifoMap;
        FifoMap<String, RewardedAdTimer> fifoMap2;
        FeedRewardComponent feedRewardComponent = (FeedRewardComponent) aLambdaS169S1200000_44.l2;
        Aweme aweme = (Aweme) aLambdaS169S1200000_44.l1;
        String str = aLambdaS169S1200000_44.s0;
        C19AO c19aoLJJLIIIJL = feedRewardComponent.LJJLIIIJL();
        RewardedAdTimer rewardedAdTimer = null;
        if (c19aoLJJLIIIJL != null) {
            rewardVideoDualWidgetInfo = c19aoLJJLIIIJL.d;
        } else {
            rewardVideoDualWidgetInfo = null;
        }
        if (rewardVideoDualWidgetInfo != null) {
            C19AO c19aoLJJLIIIJL2 = feedRewardComponent.LJJLIIIJL();
            if (c19aoLJJLIIIJL2 != null && (fifoMap2 = c19aoLJJLIIIJL2.g) != null) {
                rewardedAdTimer = fifoMap2.get(str);
            }
            feedRewardComponent.A = rewardedAdTimer;
            if (rewardedAdTimer == null) {
                if (aweme.isLive()) {
                    jMin = TimeUnit.SECONDS.toMillis(rewardVideoDualWidgetInfo.getBenefitLiveTime());
                } else {
                    long millis = TimeUnit.SECONDS.toMillis(rewardVideoDualWidgetInfo.getBenefitTime());
                    Integer num = aweme.duration;
                    if (num != null && num.intValue() > 0 && (lValueOf = Long.valueOf((num.intValue() * rewardVideoDualWidgetInfo.getBenefitItemPercent()) / 100)) != null) {
                        jLongValue = lValueOf.longValue();
                    } else {
                        jLongValue = millis;
                    }
                    jMin = Math.min(millis, jLongValue);
                }
                RewardedAdTimer rewardedAdTimer2 = new RewardedAdTimer(jMin);
                C19AO c19aoLJJLIIIJL3 = feedRewardComponent.LJJLIIIJL();
                if (c19aoLJJLIIIJL3 != null && (fifoMap = c19aoLJJLIIIJL3.g) != null) {
                    fifoMap.put(str, rewardedAdTimer2);
                }
                feedRewardComponent.A = rewardedAdTimer2;
            }
            RewardedAdTimer rewardedAdTimer3 = feedRewardComponent.A;
            if (rewardedAdTimer3 != null) {
                rewardedAdTimer3.LJ(1000L);
                rewardedAdTimer3.LIZJ(feedRewardComponent);
            }
        }
        if (((Aweme) aLambdaS169S1200000_44.l1).isLive()) {
            FeedRewardComponent feedRewardComponent2 = (FeedRewardComponent) aLambdaS169S1200000_44.l2;
            Fragment fragment = feedRewardComponent2.a.getFragment();
            if (fragment != null) {
                ((C929060aAv) ViewModelProviders.of(fragment).get(C929060aAv.class)).c.observe(fragment, feedRewardComponent2.D, false);
            }
            C787810Uoa.LJFF(feedRewardComponent2.C, CollectionsKt__CollectionsJVMKt.listOf(ConvertPageType.LIVE_PAGE));
        }
        return Unit.INSTANCE;
    }

    public static void lambda$semisugar$invoke$lambda$1$lambda$0$0$0(C21399618i7 this_apply, C21344018Xz this$0) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_apply.LIZIZ.clear();
        this_apply.apply();
        this$0.LIZLLL.LIZJ("key_has_cleared_sp", true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1200000_44(AdMultiMaterialComponent adMultiMaterialComponent, C215361199w c215361199w, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = adMultiMaterialComponent;
        this.l1 = c215361199w;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1200000_44(AnonymousClass1962 anonymousClass1962, String str, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = anonymousClass1962;
        this.s0 = str;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1200000_44(FeedBottomBtnManagerPresenter feedBottomBtnManagerPresenter, String str, IFeedBottomBtnFactory iFeedBottomBtnFactory, int i) {
        super(0);
        this.$t = i;
        this.l2 = feedBottomBtnManagerPresenter;
        this.s0 = str;
        this.l1 = iFeedBottomBtnFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1200000_44(FeedRewardComponent feedRewardComponent, Aweme aweme, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = feedRewardComponent;
        this.l1 = aweme;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1200000_44(C21344018Xz c21344018Xz, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = c21344018Xz;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1200000_44(AsyncQuery asyncQuery, String str, FeedSearchBaseBarPresenter feedSearchBaseBarPresenter, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.s0 = str;
        this.l2 = feedSearchBaseBarPresenter;
    }
}
