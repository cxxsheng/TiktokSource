package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.C095Q;
import X.C0HHR;
import X.C1383460lzp;
import X.C16EO;
import X.C1832206zl;
import X.C2297808sf;
import X.C2307808uH;
import X.C817760Vvn;
import X.InterfaceC831630Wd4;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import Y.AObserverS212S0300000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiConsumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ODanmakuEntrancePresenter2 extends LandscapeFragmentBasePresenter {
    public GradientDrawable A;
    public boolean u;
    public LandscapeFeedItem v;
    public final Lazy w;
    public C095Q x;
    public boolean y;
    public int z;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ODanmakuEntrancePresenter2(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Keva.getRepo("repo_danmaku");
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 361));
        this.z = -1;
    }

    public final void LLLIL(Aweme aweme) {
        if (aweme != null) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            Single<? extends BaseResponse> singleObserveOn = iDanmakuServiceLIZ.w0(aweme).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(this, 63);
            singleObserveOn.subscribe(new BiConsumer(aLambdaS941S0100000_4) { // from class: X.08zI
                public final /* synthetic */ Function2 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS941S0100000_4, "function");
                    this.a = aLambdaS941S0100000_4;
                }

                @Override // io.reactivex.functions.BiConsumer
                public final /* synthetic */ void accept(Object obj, Object obj2) {
                    this.a.invoke(obj, obj2);
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowEvent(FollowStatus followStatus) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        LandscapeFeedItem landscapeFeedItem = this.v;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            if (iDanmakuServiceLIZ.c0(aweme) && TextUtils.equals(C16EO.LIZJ(aweme), followStatus.getUserId())) {
                final ALambdaS835S0100000_4 aLambdaS835S0100000_4 = new ALambdaS835S0100000_4(this, 362);
                User author = aweme.getAuthor();
                if (author != null && author.getFollowStatus() == followStatus.getFollowStatus()) {
                    aLambdaS835S0100000_4.invoke();
                } else {
                    LLLFF().post(new Runnable(aLambdaS835S0100000_4) { // from class: X.08zH
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0 a;

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS835S0100000_4, "function");
                            this.a = aLambdaS835S0100000_4;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.a.invoke();
                        }
                    });
                }
            }
        }
    }

    public void LLLIILIL(final boolean z) {
        final TextView textView = (TextView) getQuery().find(R.id.fm__res_0x7f0a28c9).view();
        final View view = getQuery().find(R.id.awm).view();
        ViewExtensionsKt.LJIIJJI(view, true);
        if (TextUtils.isEmpty(textView.getText())) {
            return;
        }
        view.measure(0, 0);
        int measuredWidth = view.getMeasuredWidth();
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 30.599998f;
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        floatRef2.element = 7.6499996f;
        final Ref.FloatRef floatRef3 = new Ref.FloatRef();
        floatRef3.element = 0.75f;
        final Ref.FloatRef floatRef4 = new Ref.FloatRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = measuredWidth;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        if (z) {
            floatRef.element = 7.6499996f;
            floatRef2.element = 30.599998f;
            floatRef3.element = 0.0f;
            floatRef4.element = 0.75f;
            intRef.element = 0;
            intRef2.element = measuredWidth;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new C1383460lzp());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.06zk
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                float f = floatRef.element;
                int i = (int) (f + ((floatRef2.element - f) * fFloatValue));
                float f2 = floatRef3.element;
                float f3 = f2 + ((floatRef4.element - f2) * fFloatValue);
                int i2 = (int) (intRef.element + ((intRef2.element - r2) * fFloatValue));
                int iRed = Color.red(-1);
                int iGreen = Color.green(-1);
                int iBlue = Color.blue(-1);
                GradientDrawable gradientDrawable = this.A;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(Color.argb(i, iRed, iGreen, iBlue));
                }
                textView.setAlpha(f3);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = i2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08zG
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
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (!z) {
                    ViewExtensionsKt.LJIIJJI(view, false);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (z) {
                    ViewExtensionsKt.LJIIJJI(view, true);
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLILZJ(com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService r1 = com.ss.android.ugc.aweme.feed.danmaku.DanmakuService.LIZ()
            java.lang.String r0 = "getService(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3 = 0
            if (r5 == 0) goto L6f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
        L10:
            java.lang.CharSequence r2 = r1.P(r0)
            r1 = 1
            if (r5 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L5c
            com.ss.ugc.aweme.DanmakuControlStruct r0 = r0.danmakuControl
            if (r0 == 0) goto L5c
            boolean r0 = r0.isPostDenied
            if (r0 != r1) goto L5c
        L25:
            r0 = 1
        L26:
            r1 = 2131372233(0x7f0a28c9, float:1.8364523E38)
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r4.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.find(r1)
            if (r5 == 0) goto L59
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r0.getVideoControl()
            if (r0 == 0) goto L4b
            int r0 = r0.timerStatus
            if (r0 != 0) goto L4b
            java.lang.String r0 = "作品未发布，无法发弹幕"
        L47:
            r1.text(r0)
            return
        L4b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L59
            com.ss.ugc.aweme.DanmakuControlStruct r0 = r0.danmakuControl
            if (r0 == 0) goto L59
            java.lang.String r0 = r0.postDeniedReason
            if (r0 != 0) goto L47
        L59:
            java.lang.String r0 = "该视频禁止发送弹幕"
            goto L47
        L5c:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r0.getVideoControl()
            if (r0 == 0) goto L6d
            int r0 = r0.timerStatus
            if (r0 != 0) goto L6d
            goto L25
        L6d:
            r0 = 0
            goto L26
        L6f:
            r0 = r3
            goto L10
        L71:
            com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService r0 = com.ss.android.ugc.aweme.feed.danmaku.DanmakuService.LIZ()
            if (r5 == 0) goto L7b
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r5.getAweme()
        L7b:
            boolean r0 = r0.W(r3)
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r4.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.find(r1)
            r0 = 2131842341(0x7f115525, float:1.9318016E38)
            r1.text(r0)
            return
        L90:
            if (r2 == 0) goto L9e
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r4.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.find(r1)
            r0.text(r2)
            return
        L9e:
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r4.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.find(r1)
            r0 = 2131842342(0x7f115526, float:1.9318018E38)
            r1.text(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2.LLLILZJ(com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem):void");
    }

    public void LLLILZ(boolean z) {
        boolean z2 = this.y;
        this.y = false;
        if (this.z == z) {
            return;
        }
        this.z = z ? 1 : 0;
        int iRed = Color.red(-1);
        int iGreen = Color.green(-1);
        int iBlue = Color.blue(-1);
        if (z2) {
            LLLIILIL(z);
        } else if (z) {
            View view = getQuery().find(R.id.awm).view();
            TextView textView = (TextView) getQuery().find(R.id.fm__res_0x7f0a28c9).view();
            ViewExtensionsKt.LJIIJJI(view, true);
            textView.setAlpha(0.75f);
            getQuery().find(R.id.awm).visible();
            if (!TextUtils.isEmpty(textView.getText())) {
                view.measure(0, 0);
                int measuredWidth = view.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = measuredWidth;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            GradientDrawable gradientDrawable = this.A;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(Color.argb(30, iRed, iGreen, iBlue));
            }
        } else {
            getQuery().find(R.id.awm).gone();
            GradientDrawable gradientDrawable2 = this.A;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setColor(Color.argb(7, iRed, iGreen, iBlue));
            }
        }
        if (z) {
            Query queryFind = getQuery().find(R.id.fnb);
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            queryFind.image(iDanmakuServiceLIZ.o0(true));
            View viewViewNullable = getQuery().find(R.id.fm1).viewNullable();
            if (viewViewNullable != null) {
                LayoutParamExtensionsKt.LJ(viewViewNullable, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View view2 = getQuery().find(R.id.fnb).view();
            AhaUtil.Companion.getClass();
            C0HHR.LIZ(view2, C817760Vvn.LJFF(R.string.__res_0x7f115522));
            return;
        }
        Query queryFind2 = getQuery().find(R.id.fnb);
        IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
        queryFind2.image(iDanmakuServiceLIZ2.o0(false));
        View viewViewNullable2 = getQuery().find(R.id.fm1).viewNullable();
        if (viewViewNullable2 != null) {
            LayoutParamExtensionsKt.LJ(viewViewNullable2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View view3 = getQuery().find(R.id.fnb).view();
        AhaUtil.Companion.getClass();
        C0HHR.LIZ(view3, C817760Vvn.LJFF(R.string.__res_0x7f115523));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.v = landscapeFeedItem;
            Drawable drawable = ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f084456);
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            this.A = (GradientDrawable) drawable;
            getQuery().find(R.id.fm1).view().setBackground(this.A);
            GradientDrawable gradientDrawable = this.A;
            if (gradientDrawable != null) {
                gradientDrawable.mutate();
            }
            getQuery().find(R.id.fna).gone();
            LLJZIJLIL().C.observe(getQContext().lifecycleOwner(), new C1832206zl(new ALambdaS888S0100000_4(this, 336)));
            LLJZIJLIL().D.observe(getQContext().lifecycleOwner(), new C1832206zl(new ALambdaS888S0100000_4(this, 337)));
            View view2 = getQuery().find(R.id.fm__res_0x7f0a28c9).view();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS6S0300000_4(view2, this, landscapeFeedItem, 43));
            LLLILZJ(landscapeFeedItem);
            getQuery().find(R.id.fnb).clickListener(new ACListenerS18S0200000_4(this, landscapeFeedItem, 218));
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            InterfaceC831630Wd4 interfaceC831630Wd4B0 = iDanmakuServiceLIZ.b0("landscape");
            if (interfaceC831630Wd4B0 != null) {
                interfaceC831630Wd4B0.LJIIIZ(getQContext().lifecycleOwner(), new AObserverS212S0300000_4(interfaceC831630Wd4B0, landscapeFeedItem, this, 1), true);
            } else {
                LLLILZ(false);
            }
            IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
            if (iDanmakuServiceLIZ2.c0(landscapeFeedItem.getAweme())) {
                EventBusWrapper.register(this);
                IDanmakuService iDanmakuServiceLIZ3 = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ3, "getService(...)");
                if (iDanmakuServiceLIZ3.G(landscapeFeedItem.getAweme())) {
                    LLLIL(landscapeFeedItem.getAweme());
                }
            }
            C2307808uH.LIZ(getQuery().find(R.id.fnb), C2297808sf.LJIIJ);
            Query queryFind = getQuery().find(R.id.fm__res_0x7f0a28c9);
            int i = C2297808sf.LJIIJJI;
            queryFind.expandTouchSize(0, i, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), i);
            LLJZIJLIL().Z.observe(getQContext().lifecycleOwner(), new C1832206zl(new ALambdaS477S0200000_4(this, landscapeFeedItem, 49)));
        }
    }
}
