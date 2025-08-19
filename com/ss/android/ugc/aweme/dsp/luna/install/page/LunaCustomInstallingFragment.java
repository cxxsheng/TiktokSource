package com.ss.android.ugc.aweme.dsp.luna.install.page;

import X.C12PU;
import X.C684750Qmk;
import Y.AConsumerS115S0100000_28;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LunaCustomInstallingFragment extends C12PU {
    public ValueAnimator p;
    public ProgressBar q;
    public View r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public int f9597t;
    public long u;
    public DuxPopover v;

    @Override // X.C12PU
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1fd6;
    }

    @Override // X.C12PU, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/luna/install/page/LunaCustomInstallingFragment";
    }

    @Override // X.C12PU, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LunaCustomInstallingFragment";
    }

    @Override // X.C12PU
    public final String uV() {
        return "installing";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        DuxPopover duxPopover = this.v;
        if (duxPopover != null) {
            duxPopover.LJFF();
        }
        this.v = null;
    }

    @Override // X.C12PU, androidx.fragment.app.Fragment
    public final void onPause() {
        ValueAnimator valueAnimator;
        super.onPause();
        ValueAnimator valueAnimator2 = this.p;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.p) != null) {
            valueAnimator.pause();
        }
    }

    @Override // X.C12PU, androidx.fragment.app.Fragment
    public final void onResume() {
        ValueAnimator valueAnimator;
        super.onResume();
        ValueAnimator valueAnimator2 = this.p;
        if (valueAnimator2 != null && !valueAnimator2.isStarted()) {
            ValueAnimator valueAnimator3 = this.p;
            if (valueAnimator3 != null) {
                valueAnimator3.start();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator4 = this.p;
        if (valueAnimator4 != null && valueAnimator4.isPaused() && (valueAnimator = this.p) != null) {
            valueAnimator.resume();
        }
    }

    @Override // X.C12PU
    public final void initView(View contentView) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.initView(contentView);
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2hl_res_0x7f0ab93a);
        if (textView != null) {
            textView.setText(getResources().getString(R.string.__res_0x7f117aeb));
        }
        this.q = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.u2a);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.q3_);
        ProgressBar progressBar = this.q;
        if (progressBar != null) {
            progressBar.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.ss.android.ugc.aweme.dsp.luna.install.page.LunaCustomInstallingFragment.initView.2
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(final View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Handler handler = v.getHandler();
                    if (handler != null) {
                        final LunaCustomInstallingFragment lunaCustomInstallingFragment = LunaCustomInstallingFragment.this;
                        handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.dsp.luna.install.page.LunaCustomInstallingFragment$initView$2$onViewAttachedToWindow$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                lunaCustomInstallingFragment.vV(v);
                                LunaCustomInstallingFragment lunaCustomInstallingFragment2 = lunaCustomInstallingFragment;
                                Observable<Long> observableInterval = Observable.interval(2400L, TimeUnit.MILLISECONDS);
                                Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(...)");
                                lunaCustomInstallingFragment2.s = RxExtKt.io2main(observableInterval).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS512S0200000_39(lunaCustomInstallingFragment, v, 176), 36), new AConsumerS115S0100000_28((Function1) new ALambdaS923S0100000_39(lunaCustomInstallingFragment, 472), 36));
                            }
                        }, 160L);
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    LunaCustomInstallingFragment lunaCustomInstallingFragment = LunaCustomInstallingFragment.this;
                    DuxPopover duxPopover = lunaCustomInstallingFragment.v;
                    if (duxPopover != null) {
                        duxPopover.LJFF();
                    }
                    lunaCustomInstallingFragment.v = null;
                    LunaCustomInstallingFragment lunaCustomInstallingFragment2 = LunaCustomInstallingFragment.this;
                    Disposable disposable = lunaCustomInstallingFragment2.s;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    lunaCustomInstallingFragment2.s = null;
                }
            });
        }
        ProgressBar progressBar2 = this.q;
        int screenWidth = ScreenUtils.getScreenWidth();
        int screenHeight = ScreenUtils.getScreenHeight();
        if (screenWidth > screenHeight) {
            screenWidth = screenHeight;
        }
        float f = screenWidth;
        if (screenHeight / f < 1.5555556f && f > UIUtils.dip2Px(getContext(), 375.0f) && progressBar2 != null && (layoutParams = progressBar2.getLayoutParams()) != null) {
            layoutParams.width = (int) UIUtils.dip2Px(getContext(), 255.0f);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 900);
        valueAnimatorOfInt.setDuration(20000L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.11f3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Integer num;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                    int iIntValue = num.intValue();
                    if (24 <= Build.VERSION.SDK_INT) {
                        ProgressBar progressBar3 = this.a.q;
                        if (progressBar3 != null) {
                            progressBar3.setProgress(iIntValue, false);
                            return;
                        }
                        return;
                    }
                    ProgressBar progressBar4 = this.a.q;
                    if (progressBar4 == null) {
                        return;
                    }
                    progressBar4.setProgress(iIntValue);
                }
            }
        });
        valueAnimatorOfInt.setInterpolator(new TimeInterpolator() { // from class: X.120a
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f2) {
                return ((float) Math.log10((100 * f2) + 1)) / 2;
            }
        });
        this.p = valueAnimatorOfInt;
    }

    public final void vV(View view) {
        String str;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            builder.LJFF = true;
            builder.setNeedShadow(true);
            builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14363A43");
            builder.LJJIII = 8.0f;
            builder.LJJIIZI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14161823");
            builder.LJJIIZ = 1;
            try {
                str = C684750Qmk.LIZ().LIZLLL().get(this.f9597t);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.ins.pag.lun14", "gben", "java/lang/Exception", ProfileManager.VERSION);
                str = "超高音质，极致体验";
            }
            if (this.f9597t < r7.size() - 2) {
                this.f9597t++;
            } else {
                this.f9597t = 0;
            }
            builder.setBubbleText(str);
            builder.setOutSideTouchable(false);
            builder.setYOffset(-22);
            builder.setTextSize(13.0f);
            builder.getClass();
            builder.setAutoDismissDelayMillis(2000L);
            DuxPopover duxPopoverBuild = builder.build();
            this.v = duxPopoverBuild;
            if (duxPopoverBuild != null) {
                duxPopoverBuild.show(view, 48, true);
            }
        }
    }
}
