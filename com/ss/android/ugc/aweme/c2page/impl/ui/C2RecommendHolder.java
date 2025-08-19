package com.ss.android.ugc.aweme.c2page.impl.ui;

import X.C0MEN;
import X.C0VSS;
import X.C1B9D;
import X.C1BC6;
import X.C1BCY;
import X.C2204371B9c;
import X.C2204461B9l;
import X.C2204931BBg;
import X.InterfaceC2205021BBp;
import X.InterpolatorC836940Wld;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.c2page.impl.dislike.LPPresenter;
import com.ss.android.ugc.aweme.c2page.impl.viewmodel.DislikeVM;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2CoverInfoListener;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class C2RecommendHolder extends C2ItemViewHolder implements LifecycleOwner, C1BCY {
    public final C2204931BBg h;
    public final InterfaceC2205021BBp i;
    public C2RecBaseCard j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8823m;
    public int n;
    public LPPresenter o;
    public ObjectAnimator p;
    public ObjectAnimator q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f8824t;
    public long u;
    public boolean v;

    public void r2() {
    }

    @Override // X.C1BCS
    public final int J0() {
        return this.n;
    }

    @Override // X.C1BCS
    public final InterfaceC2205021BBp LJIILIIL() {
        return this.i;
    }

    @Override // X.C1BCS
    public final long f0() {
        return this.g;
    }

    @Override // X.C1BCS
    public final int LLZLLIL() {
        return getAdapterPosition();
    }

    @Override // X.C1BCS
    public final int x() {
        return getLayoutPosition();
    }

    @Override // X.C1BCS
    public final C2204461B9l LLLF() {
        IC2CoverInfoListener iC2CoverInfoListener = this.f;
        if (iC2CoverInfoListener != null) {
            return iC2CoverInfoListener.getCoverCutInfo(getAweme());
        }
        return null;
    }

    @Override // X.C1BCY
    public final String W0() {
        C2RecBaseCard c2RecBaseCard = this.j;
        if (c2RecBaseCard != null) {
            return c2RecBaseCard.LJIIZILJ();
        }
        return null;
    }

    @Override // X.C1BCY
    public final Aweme getAweme() {
        C1B9D model = getModel();
        if (model != null) {
            return model.b;
        }
        return null;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
        return lifecycleRegistry;
    }

    @Override // X.C1BCY
    public final C1B9D getModel() {
        C2Model mCurrentData = getMCurrentData();
        if (mCurrentData instanceof C1B9D) {
            return (C1B9D) mCurrentData;
        }
        return null;
    }

    public final DislikeVM k2() {
        return (DislikeVM) this.f8823m.getValue();
    }

    public final C0MEN m2() {
        return (C0MEN) this.l.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public void i2() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        this.b = null;
        this.j = null;
    }

    public final int j2() {
        TextView textView = (TextView) getView(R.id.cxk);
        if (textView != null) {
            return textView.getLineCount();
        }
        return 0;
    }

    public final void u2() {
        int userDigg;
        C1B9D c1b9d;
        C2Model mCurrentData = getMCurrentData();
        Aweme aweme = null;
        if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null) {
            aweme = c1b9d.b;
        }
        boolean z = false;
        if (aweme != null) {
            userDigg = aweme.getUserDigg();
        } else {
            userDigg = 0;
        }
        this.f8824t = userDigg;
        this.u = l2(aweme);
        if (this.f8824t == 1) {
            z = true;
        }
        v2(z);
    }

    public final void q2() {
        C1B9D c1b9d;
        Aweme aweme;
        boolean z;
        C1B9D c1b9d2;
        C2Model mCurrentData = getMCurrentData();
        final Aweme aweme2 = null;
        if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null && (aweme = c1b9d.b) != null) {
            if (!NetworkUtils.isNetworkAvailable(UGFileUtilsKt.getContext())) {
                DmtToast.makeNeutralToast(UGFileUtilsKt.getContext(), R.string.network_unavailable).show();
                return;
            }
            final String str = "click_like";
            final AccountProxyService.OnLoginCallback onLoginCallback = new AccountProxyService.OnLoginCallback() { // from class: X.05OZ
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.q2();
                }
            };
            C2Model mCurrentData2 = getMCurrentData();
            if ((mCurrentData2 instanceof C1B9D) && (c1b9d2 = (C1B9D) mCurrentData2) != null) {
                aweme2 = c1b9d2.b;
            }
            final Context context = this.itemView.getContext();
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder$checkIsLogin$action$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    String aid;
                    Context context2 = context;
                    String eventType = this.i.getEventType();
                    String str2 = str;
                    C0VSS c0vss = new C0VSS();
                    Aweme aweme3 = aweme2;
                    if (aweme3 != null) {
                        aid = aweme3.getAid();
                    } else {
                        aid = null;
                    }
                    c0vss.LIZ.putString("group_id", aid);
                    AccountProxyService.showLogin(context2, eventType, str2, c0vss.LIZ, onLoginCallback);
                    return Unit.INSTANCE;
                }
            };
            boolean z2 = false;
            if (Intrinsics.areEqual("click_like", "click_like")) {
                if (DiggNotCheckLoginExperiment.LJFF()) {
                    function0.invoke();
                    return;
                }
            } else if (!AccountProxyService.userService().isLogin()) {
                function0.invoke();
                return;
            }
            if (aweme.getUserDigg() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!this.v) {
                if (z) {
                    if (aweme.isCanPlay() && !aweme.isDelete()) {
                        if (PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                            DmtToast.makeNeutralToast(UGFileUtilsKt.getContext(), R.string.__res_0x7f116c94).show();
                            return;
                        }
                        v2(true);
                        DislikeVM dislikeVMK2 = k2();
                        if (dislikeVMK2 != null) {
                            dislikeVMK2.Yk1(this, new C1BC6(this.i.getEventType(), aweme, 1));
                            return;
                        }
                        return;
                    }
                    DmtToast.makeNeutralToast(UGFileUtilsKt.getContext(), R.string.__res_0x7f113023).show();
                    return;
                }
            } else if (!z) {
                v2(false);
                DislikeVM dislikeVMK22 = k2();
                if (dislikeVMK22 != null) {
                    dislikeVMK22.Yk1(this, new C1BC6(this.i.getEventType(), aweme, 0));
                    return;
                }
                return;
            }
            if (aweme.getUserDigg() == 1) {
                z2 = true;
            }
            this.v = z2;
            v2(z2);
        }
    }

    public long l2(Aweme aweme) {
        AwemeStatistics statistics;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            return statistics.getDiggCount();
        }
        return 0L;
    }

    public void o2(boolean z) {
        if (this.h.LJFF) {
            return;
        }
        s2(z);
    }

    public final void t2(int i) {
        TextView textView = (TextView) getView(R.id.cxk);
        if (textView != null) {
            textView.setMinLines(i);
            if (textView != null && textView.getVisibility() == 8 && i > 0) {
                textView.setVisibility(0);
            }
        }
    }

    private final void v2(boolean z) {
        this.v = z;
        AppCompatImageView appCompatImageView = (AppCompatImageView) getView(R.id.ory);
        TextView textView = (TextView) getView(R.id.oa__res_0x7f0a5ff4);
        boolean z2 = false;
        if (z) {
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f081eab);
                DrawableCompat.setTint(appCompatImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.__res_0x7f060156));
            }
            long j = this.u;
            if (this.f8824t == 0) {
                z2 = true;
            }
            Lazy lazy = UtilsKt.LIZ;
            if (z2) {
                j++;
            }
            if (textView != null) {
                textView.setText(StringsKt__StringsJVMKt.replace$default(C2204371B9c.LIZ(j, "赞"), "w", "万", false, 4, (Object) null));
                return;
            }
            return;
        }
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f081eac);
            DrawableCompat.setTint(appCompatImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(appCompatImageView.getResources(), R.color.__res_0x7f060631));
        }
        long j2 = this.u;
        if (this.f8824t == 1) {
            z2 = true;
        }
        Lazy lazy2 = UtilsKt.LIZ;
        if (z2) {
            j2--;
        }
        if (textView == null) {
            return;
        }
        textView.setText(StringsKt__StringsJVMKt.replace$default(C2204371B9c.LIZ(j2, "赞"), "w", "万", false, 4, (Object) null));
    }

    public final void s2(boolean z) {
        if (z) {
            final View view = getView(R.id.cxd);
            if (view == null) {
                ViewStub viewStub = (ViewStub) getView(R.id.cxe);
                if (viewStub != null) {
                    view = viewStub.inflate();
                } else {
                    view = null;
                }
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            this.p = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f));
            }
            ObjectAnimator objectAnimator = this.p;
            if (objectAnimator != null) {
                objectAnimator.setDuration(200L);
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            this.q = objectAnimatorOfFloat2;
            if (objectAnimatorOfFloat2 != null) {
                objectAnimatorOfFloat2.setInterpolator(new InterpolatorC836940Wld(0.3f, 0.0f, 0.9f, 0.6f));
            }
            ObjectAnimator objectAnimator2 = this.q;
            if (objectAnimator2 != null) {
                objectAnimator2.setDuration(120L);
            }
            ObjectAnimator objectAnimator3 = this.q;
            if (objectAnimator3 != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator3, new Animator.AnimatorListener() { // from class: X.07ur
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        View view2 = view;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    }
                });
            }
            ObjectAnimator objectAnimator4 = this.q;
            if (objectAnimator4 != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator4, new Animator.AnimatorListener() { // from class: X.07uq
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        View view2 = view;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    }
                });
            }
            View view2 = getView(R.id.vya);
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1526));
            }
            View view3 = getView(R.id.cxd);
            if (view3 != null) {
                view3.setVisibility(0);
            }
            ObjectAnimator objectAnimator5 = this.q;
            if (objectAnimator5 != null) {
                objectAnimator5.cancel();
            }
            ObjectAnimator objectAnimator6 = this.p;
            if (objectAnimator6 != null) {
                objectAnimator6.start();
                return;
            }
            return;
        }
        ObjectAnimator objectAnimator7 = this.p;
        if (objectAnimator7 != null) {
            objectAnimator7.cancel();
        }
        ObjectAnimator objectAnimator8 = this.q;
        if (objectAnimator8 == null) {
            return;
        }
        objectAnimator8.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011a  */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void p2(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder.p2(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2RecommendHolder(View itemView, IC2DisplayListener mDisplayListener, C2204931BBg c2CardConfiguration, InterfaceC2205021BBp c2Context) {
        super(itemView, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(c2CardConfiguration, "c2CardConfiguration");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.h = c2CardConfiguration;
        this.i = c2Context;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 254));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 257));
        this.f8823m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 255));
        this.n = -1;
        this.r = 1;
    }
}
