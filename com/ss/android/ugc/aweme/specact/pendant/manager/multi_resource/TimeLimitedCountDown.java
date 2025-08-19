package com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource;

import X.C1149970fvE;
import X.C1FQQ;
import X.C1FQS;
import X.C2310561FPn;
import X.C2310641FPv;
import X.C2310681FPz;
import Y.AActionS608S0100000_50;
import Y.AConsumerS137S0100000_50;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.global.config.settings.pojo.CapsuleContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.Countdown;
import com.ss.android.ugc.aweme.global.config.settings.pojo.LottieStruct;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class TimeLimitedCountDown extends C1FQS {
    public final long LIZLLL;
    public final C1FQQ LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeLimitedCountDown-> ");
        sb.append(this.LIZ);
        sb.append(",  leftTime = ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1FQS
    public final void LIZ() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeLimitedCountDown-> onFinish: ");
        sb.append(this.LIZ);
        campaignLogger.d("MultiState", StringBuilderCache.release(sb));
        MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
        C2310641FPv.LIZLLL.clear();
        campaignLogger.d("MultiState", "TimeLimitedCountDown-> onFinish,开始播放lottie动效");
        this.LIZ.setCountdownTime(0L);
        final ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 283);
        if (!AppMonitor.INSTANCE.isAppBackground()) {
            this.LIZJ.LJJIIJZLJL(this.LIZ, new C2310561FPn() { // from class: X.1FQX
                @Override // X.C2310561FPn
                public final LottieStruct LIZ(ResourceMaterial resourceMaterial) {
                    Intrinsics.checkNotNullParameter(resourceMaterial, "resourceMaterial");
                    return resourceMaterial.getCapsuleChangeLottie();
                }
            }, new Runnable() { // from class: X.0egP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CampaignLogger.INSTANCE.d("MultiState", "TimeLimitedCountDown-> onFinish，应用在前台，播放完转场动画，设置为TimeLimitedNormal状态");
                    aLambdaS881S0100000_50.invoke();
                }
            });
        } else {
            campaignLogger.d("MultiState", "TimeLimitedCountDown-> onFinish, 应用在后台，不播放转场动画，直接切换状态");
            aLambdaS881S0100000_50.invoke();
        }
    }

    @Override // X.C1FQS
    public final void LIZIZ() {
        ResourceMaterial resourceMaterial;
        CapsuleContent capsuleContent;
        Countdown countdown;
        String firstShowBubbleText;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeLimitedCountDown-> onStart, leftTime = ");
        sb.append(this.LIZLLL);
        sb.append(": ");
        sb.append(this.LIZ);
        campaignLogger.d("MultiState", StringBuilderCache.release(sb));
        if (this.LIZLLL <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TimeLimitedCountDown-> onStart, count down exception: leftTime = ");
            sb2.append(this.LIZLLL);
            campaignLogger.d("MultiState", StringBuilderCache.release(sb2));
            MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
            C2310641FPv.LIZLLL(new C2310681FPz(this.LIZ, this.LIZIZ, this.LIZJ));
            return;
        }
        String activityId = this.LIZIZ;
        Keva keva = C1149970fvE.LIZ;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Keva keva2 = C1149970fvE.LIZ;
        if ((!keva2.getBoolean(C1149970fvE.LIZIZ(activityId, "first_countdown"), false)) && (resourceMaterial = this.LIZ) != null && (capsuleContent = resourceMaterial.getCapsuleContent()) != null && (countdown = capsuleContent.getCountdown()) != null && (firstShowBubbleText = countdown.getFirstShowBubbleText()) != null) {
            this.LJ.LIZIZ(firstShowBubbleText);
            String activityId2 = this.LIZIZ;
            Intrinsics.checkNotNullParameter(activityId2, "activityId");
            keva2.storeBoolean(C1149970fvE.LIZIZ(activityId2, "first_countdown"), true);
        }
        Disposable disposableSubscribe = Flowable.LJIJJLI(1L, this.LIZLLL, 1L, TimeUnit.SECONDS).LJJI().observeOn(AndroidSchedulers.mainThread()).LJIIL(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 232), 46)).LJIIJ(new AActionS608S0100000_50(this, 5)).subscribe(new AConsumerS137S0100000_50((Function1) AFLambdaS383S0000000_25.get$arr$(540), 46), new AConsumerS137S0100000_50((Function1) AFLambdaS383S0000000_25.get$arr$(541), 46));
        C2310641FPv.LIZLLL.clear();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        C2310641FPv.LIZLLL = compositeDisposable;
        compositeDisposable.add(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeLimitedCountDown(ResourceMaterial resourceMaterial, String activityId, long j, C1FQQ listener) {
        super(resourceMaterial, activityId, listener);
        Intrinsics.checkNotNullParameter(resourceMaterial, "resourceMaterial");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = j;
        this.LJ = listener;
    }
}
