package com.ss.android.ugc.aweme.feed.danmaku.view;

import X.C0B6H;
import X.C0X93;
import X.C0X96;
import X.C0X9C;
import X.C0X9F;
import X.C847820X7p;
import Y.AUListenerS205S0100000_20;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.BgColorParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuInputUtils;
import com.ss.android.ugc.aweme.feed.danmaku.widget.DanmakuAuthorCheckView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanmakuPortraitFragment extends DanmakuInputFragmentNew {
    public static final C0X93 Companion = new Object() { // from class: X.0X93
    };
    public int colorMode;
    public ValueAnimator sendButtonAnimator;
    public final String mDanmakuConfigType = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS318S0000000_20.get$arr$(368), AFLambdaS318S0000000_20.get$arr$(369));
    public int mLastScreenOrientation = 1;
    public final Lazy jxDanmakuSwitchClickListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 385));
    public final Lazy defaultDanSwitchClickListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 384));

    public static /* synthetic */ void getColorMode$annotations() {
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew
    public long getButtonUpdateDuration() {
        return 200L;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew, com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/danmaku/view/DanmakuPortraitFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew, com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DanmakuPortraitFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew
    public void switchToCustomKeyboard() {
        super.switchToCustomKeyboard();
        tintEmojiButton();
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew
    public void switchToSystemKeyboard() {
        super.switchToSystemKeyboard();
        tintEmojiButton();
    }

    private final Function1<View, Unit> getDefaultDanSwitchClickListener() {
        return (Function1) this.defaultDanSwitchClickListener$delegate.getValue();
    }

    private final Function1<View, Unit> getJxDanmakuSwitchClickListener() {
        return (Function1) this.jxDanmakuSwitchClickListener$delegate.getValue();
    }

    private final void tintEmojiButton() {
        Query queryFind;
        ImageView imageView;
        Query query = getQuery();
        if (query != null && (queryFind = query.find(R.id.fm0)) != null && (imageView = (ImageView) queryFind.viewNullable()) != null) {
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawable = imageView.getDrawable();
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            DrawableCompat.setTint(drawable, C0X9F.LIZ(R.color.TextPrimary, this.colorMode, context));
        }
    }

    public final void showGuidance() {
        C0X96 c0x96;
        Aweme aweme;
        C0X9C params = getParams();
        if (params != null && (c0x96 = params.LJIILJJIL) != null) {
            C0X9C params2 = getParams();
            String str = null;
            if (params2 != null) {
                aweme = params2.LIZ;
            } else {
                aweme = null;
            }
            C0X9C params3 = getParams();
            if (params3 != null) {
                str = params3.LJIILL;
            }
            c0x96.LIZ(aweme, str);
        }
    }

    private final void initViewColor() {
        DanmakuAuthorCheckView danmakuAuthorCheckView;
        int iLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ImageView imageView;
        TextView textView;
        int iLIZ2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Context context = getContext();
        if (context == null) {
            return;
        }
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fm6)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(C0X9F.LIZ(R.color.__res_0x7f060004, this.colorMode, context));
        }
        View view2 = getView();
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fm7)) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(UtilsKt.LIZ(20.0f));
            gradientDrawable.setColor(C0X9F.LIZ(R.color.__res_0x7f060116, this.colorMode, context));
            textView.setBackground(gradientDrawable);
            textView.setTextColor(C0X9F.LIZ(R.color.TextPrimary, this.colorMode, context));
            if (this.colorMode == 1) {
                iLIZ2 = C847820X7p.LIZJ(R.color.__res_0x7f060198, context);
            } else {
                iLIZ2 = C847820X7p.LIZ(R.color.TextReverse3, context);
            }
            textView.setHintTextColor(iLIZ2);
        }
        View view3 = getView();
        if (view3 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.fm0)) != null) {
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Drawable drawable = imageView.getDrawable();
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            DrawableCompat.setTint(drawable, C0X9F.LIZ(R.color.TextPrimary, this.colorMode, context2));
        }
        View view4 = getView();
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.fm__res_0x7f0a28c8)) != null) {
            Context context3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(new ColorDrawable(C0X9F.LIZ(R.color.__res_0x7f060004, this.colorMode, context3)));
        }
        View view5 = getView();
        if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.fmr)) != null) {
            Context context4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new ColorDrawable(C0X9F.LIZ(R.color.__res_0x7f060004, this.colorMode, context4)));
        }
        View view6 = getView();
        if (view6 != null && (danmakuAuthorCheckView = (DanmakuAuthorCheckView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.fmq)) != null) {
            Context context5 = danmakuAuthorCheckView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            if (this.colorMode == 1) {
                iLIZ = C847820X7p.LIZJ(R.color.TextPrimary, context5);
            } else {
                iLIZ = C847820X7p.LIZ(R.color.__res_0x7f06094a, context5);
            }
            danmakuAuthorCheckView.setTextColor(iLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew, com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getParams();
        this.colorMode = 0;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i = this.mLastScreenOrientation;
        int i2 = newConfig.orientation;
        if (i != i2) {
            this.mLastScreenOrientation = i2;
            resetKeyboardListener();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew
    public void initEmojiChooseParams(EmojiChooseParams emojiChooseParams) {
        Intrinsics.checkNotNullParameter(emojiChooseParams, "emojiChooseParams");
        Context context = getContext();
        if (context == null) {
            return;
        }
        int i = this.colorMode;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        emojiChooseParams.lightDarkMode = z;
        emojiChooseParams.customBgColor = new BgColorParams(false, true, false, 0, C0X9F.LIZ(R.color.__res_0x7f060004, i, context));
    }

    private final void initAuthorInput(View view) throws Resources.NotFoundException {
        String string;
        DanmakuAuthorCheckView danmakuAuthorCheckView = (DanmakuAuthorCheckView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fmq);
        if (danmakuAuthorCheckView != null) {
            if (canShowAuthorSend()) {
                danmakuAuthorCheckView.setVisibility(0);
                try {
                    string = danmakuAuthorCheckView.getContext().getResources().getString(R.string.__res_0x7f112fb4);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.v.dan26", "inaut2inp", "java/lang/Exception", ProfileManager.VERSION);
                    string = "";
                }
                Intrinsics.checkNotNull(string);
                danmakuAuthorCheckView.setText(string);
                danmakuAuthorCheckView.setOnCheckedChangeListener(new C0B6H() { // from class: X.0X9E
                    @Override // X.C0B6H
                    public final void LIZ(boolean z) {
                        this.LIZ.showAuthorTag(z);
                        ((Keva) DanmakuInputUtils.LIZ.getValue()).storeBoolean("enabled", z);
                    }
                });
                LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new DanmakuPortraitFragment$initAuthorInput$1$2(danmakuAuthorCheckView, null));
                return;
            }
            danmakuAuthorCheckView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew
    public void updateSendButton(boolean z) {
        int i;
        final TextView textView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        int editMargin;
        Query queryFind;
        View viewViewNullable;
        Query queryFind2;
        super.updateSendButton(z);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        Query query = getQuery();
        ViewGroup.LayoutParams layoutParams = null;
        if (query != null && (queryFind2 = query.find(R.id.fno)) != null) {
            textView = (TextView) queryFind2.viewNullable();
        } else {
            textView = null;
        }
        if (textView != null) {
            if (textView.getVisibility() == i) {
                return;
            }
            Animation animation = textView.getAnimation();
            if (animation != null) {
                animation.cancel();
            }
        }
        if (z) {
            if (textView != null) {
                ViewExtensionsKt.LJIIIIZZ(textView);
                textView.setEnabled(true);
                textView.setAlpha(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorAnimate2 = textView.animate();
                if (viewPropertyAnimatorAnimate2 != null) {
                    viewPropertyAnimatorAnimate2.setStartDelay(0L);
                    viewPropertyAnimatorAnimate2.setDuration(200L);
                    viewPropertyAnimatorAnimate2.alpha(1.0f);
                    viewPropertyAnimatorAnimate2.start();
                }
            }
        } else if (textView != null && (viewPropertyAnimatorAnimate = textView.animate()) != null) {
            viewPropertyAnimatorAnimate.setStartDelay(0L);
            viewPropertyAnimatorAnimate.setDuration(200L);
            viewPropertyAnimatorAnimate.alpha(0.0f);
            viewPropertyAnimatorAnimate.withEndAction(new Runnable() { // from class: X.0Ugm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView2 = textView;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    TextView textView3 = textView;
                    if (textView3 != null) {
                        textView3.setEnabled(false);
                    }
                }
            });
            viewPropertyAnimatorAnimate.start();
        }
        Query query2 = getQuery();
        if (query2 != null && (queryFind = query2.find(R.id.fm7)) != null && (viewViewNullable = queryFind.viewNullable()) != null) {
            layoutParams = viewViewNullable.getLayoutParams();
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i2 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        if (z) {
            editMargin = getEditMarginHasSend();
        } else {
            editMargin = getEditMargin();
        }
        ValueAnimator valueAnimator = this.sendButtonAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, editMargin);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS205S0100000_20(this, 57));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
        this.sendButtonAnimator = valueAnimatorOfInt;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew, com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0X9C c0x9c = getDanmakuVM().a;
        if (c0x9c == null) {
            return;
        }
        if ((!c0x9c.LJIIZILJ || FeedPinchService.INSTANCE.isPinchStableView(getActivity(), c0x9c.LJIILL)) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.danmaku_input_switch)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        initViewColor();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.view.LayoutInflater r7, android.view.ViewGroup r8, android.os.Bundle r9) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.content.Context r0 = r6.getContext()
            r5 = 1
            if (r0 == 0) goto L83
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L83
            android.content.res.Configuration r0 = r0.getConfiguration()
            if (r0 == 0) goto L83
            int r0 = r0.orientation
        L1a:
            r6.mLastScreenOrientation = r0
            android.view.View r4 = super.onCreateView(r7, r8, r9)
            if (r4 == 0) goto L25
            r6.initAuthorInput(r4)
        L25:
            com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService r0 = com.ss.android.ugc.aweme.feed.danmaku.DanmakuService.LIZ()
            java.lang.String r1 = "getService(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r0 = r0.n0()
            if (r0 == 0) goto L80
            if (r4 == 0) goto L7a
            r0 = 2131372229(0x7f0a28c5, float:1.8364515E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            if (r2 == 0) goto L55
            com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService r0 = com.ss.android.ugc.aweme.feed.danmaku.DanmakuService.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = r0.a0()
            android.content.Context r0 = r7.getContext()
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r0, r1)
            r2.setBackground(r0)
        L55:
            r0 = 2131372228(0x7f0a28c4, float:1.8364513E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            if (r3 == 0) goto L7a
            r0 = 0
            r3.setVisibility(r0)
            X.0X9C r0 = r6.getParams()
            if (r0 == 0) goto L7b
            boolean r0 = r0.LJJ
            if (r0 != r5) goto L7b
            kotlin.jvm.functions.Function1 r2 = r6.getJxDanmakuSwitchClickListener()
        L70:
            Y.ACListenerS16S0200000_2 r1 = new Y.ACListenerS16S0200000_2
            r0 = 516(0x204, float:7.23E-43)
            r1.<init>(r3, r2, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r1)
        L7a:
            return r4
        L7b:
            kotlin.jvm.functions.Function1 r2 = r6.getDefaultDanSwitchClickListener()
            goto L70
        L80:
            if (r4 == 0) goto L7a
            goto L55
        L83:
            r0 = 1
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuPortraitFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
