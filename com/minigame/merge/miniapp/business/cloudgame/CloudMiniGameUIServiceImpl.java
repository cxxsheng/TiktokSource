package com.minigame.merge.miniapp.business.cloudgame;

import X.C0JF9;
import X.C0JFA;
import X.C0JFC;
import X.C0JFD;
import Y.ACListenerS16S0200000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.minigame.merge.miniapp.MiniGameCloudSettings;
import com.minigame.merge.miniapp.cloudminigame.view.CloudMiniGameTipDialog;
import com.minigame.merge.miniapp.cloudminigame.view.CloudNetworkLatencyView;
import com.minigame.merge.miniapp.cloudminigame.view.CloudQualitySettingDialog;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class CloudMiniGameUIServiceImpl extends CloudMiniGameUIService {
    public static final C0JFC Companion = new Object() { // from class: X.0JFC
    };
    public final Lazy a;
    public boolean isShowDialog;
    public long lastNetTipDialogCloseTime;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService
    public void showCloudQualitySettingDialog() {
        FragmentActivity fragmentActivity;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            new CloudQualitySettingDialog(getAppContext()).show(fragmentActivity.getSupportFragmentManager(), (String) null);
        } else {
            BdpLogger.e("CloudGameUIServiceImpl", "pop CloudQualitySettingDialog failed, fragment activity is null");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0112  */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showTitleBarAnimation() {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.cloudgame.CloudMiniGameUIServiceImpl.showTitleBarAnimation():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudMiniGameUIServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(321));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService
    public void showNetworkLatencyView(ViewGroup rootView) throws Throwable {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(rootView.getContext()), R.layout.__res_0x7f0d2480, rootView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.minigame.merge.miniapp.cloudminigame.view.CloudNetworkLatencyView");
        CloudNetworkLatencyView cloudNetworkLatencyView = (CloudNetworkLatencyView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        rootView.addView(cloudNetworkLatencyView);
        cloudNetworkLatencyView.LIZ(getAppContext());
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService
    public CloudMiniGameTipDialog createTipDialog(C0JFA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C0JFD c0jfd = CloudMiniGameTipDialog.Companion;
        BdpAppContext appContext = getAppContext();
        c0jfd.getClass();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (TextUtils.isEmpty(config.LIZ) || TextUtils.isEmpty(config.LIZIZ) || (TextUtils.isEmpty(config.LIZJ) && TextUtils.isEmpty(config.LIZLLL))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid config, config=");
            sb.append(config);
            BdpLogger.i("CloudMiniGameTipConfig", StringBuilderCache.release(sb));
            return null;
        }
        return new CloudMiniGameTipDialog(appContext, config);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService
    public void checkNetworkLatency(int i) {
        if (i < 5) {
            if (this.isShowDialog) {
                BdpLogger.d("CloudGameUIServiceImpl", "networkLatency dialog showing");
                return;
            }
            if (System.currentTimeMillis() - this.lastNetTipDialogCloseTime < ((Number) this.a.getValue()).intValue()) {
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("last show networkLatency dialog less than ");
                JSONObject value = MiniGameCloudSettings.LIZ.getValue();
                int iOptInt = 90;
                if (value != null) {
                    iOptInt = value.optInt("network_dialog_frequency_s", 90);
                }
                sb.append(iOptInt);
                sb.append('s');
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.d("CloudGameUIServiceImpl", objArr);
                return;
            }
            this.isShowDialog = true;
            CloudMiniGameTipDialog cloudMiniGameTipDialogCreateTipDialog = createTipDialog(new C0JFA("网络检测较差", "继续游玩可能存在显著卡顿、掉帧，可尝试切换网络", "继续游戏", "退出游戏"));
            if (cloudMiniGameTipDialogCreateTipDialog != null) {
                cloudMiniGameTipDialogCreateTipDialog.setNegativeBtnClickListener(new ACListenerS16S0200000_2(this, cloudMiniGameTipDialogCreateTipDialog, 250));
                cloudMiniGameTipDialogCreateTipDialog.setPositiveBtnClickListener(new ACListenerS16S0200000_2(this, cloudMiniGameTipDialogCreateTipDialog, 251));
                cloudMiniGameTipDialogCreateTipDialog.show();
            }
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService
    public void onResolutionSwitchResult(Integer num, String str) {
        if (num != null && num.intValue() == 0) {
            Function1<? super String, Unit> function1 = C0JF9.LIZJ;
            if (function1 != null) {
                function1.invoke(str);
                return;
            }
            return;
        }
        BdpLogger.i("CloudGameUIServiceImpl", "switch resolution failed");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService
    public void setNetworkLatency(int i, boolean z) {
        Iterator it = ((ArrayList) C0JF9.LIZ).iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).invoke(Integer.valueOf(i), Boolean.valueOf(z));
        }
    }

    public final void hideCloudTitleBarAnimation(final AbsBdpTitleBar absBdpTitleBar, final View view, final TextView textView, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getWidth(), i);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 88));
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i2), Integer.valueOf(i3));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS189S0100000_1(view, 87));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfObject, objectAnimatorOfFloat);
        animatorSet.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0JEY
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                GradientDrawable gradientDrawable;
                textView.setVisibility(8);
                view.getLayoutParams().width = -2;
                Drawable background = view.getBackground();
                if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                    gradientDrawable.setColor(0);
                }
                absBdpTitleBar.getDrawableStyle().commit(absBdpTitleBar.isLightBackground());
                ((MoreGameManager) this.getAppContext().getService(MoreGameManager.class)).updateFixedEntrance(true);
            }
        });
        animatorSet.start();
    }
}
