package kotlin.jvm.internal;

import X.C1759260vlx;
import X.C21432218nN;
import X.C21433118nW;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.reward.RewardOneMoreManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ALambdaS17S0400100_44 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0400100_44 aLambdaS17S0400100_44) throws JSONException {
        AdJs2NativeParams adJs2NativeParams = (AdJs2NativeParams) aLambdaS17S0400100_44.l1;
        ExcitingAdParamsModel adParamsModelPreload = (ExcitingAdParamsModel) aLambdaS17S0400100_44.l0;
        Intrinsics.checkNotNullExpressionValue(adParamsModelPreload, "adParamsModelPreload");
        VideoCacheModel videoCacheModelPreload = (VideoCacheModel) aLambdaS17S0400100_44.l3;
        Intrinsics.checkNotNullExpressionValue(videoCacheModelPreload, "videoCacheModelPreload");
        boolean isFallbackAd = false;
        if (RewardOneMoreManager.LJII(adJs2NativeParams, adParamsModelPreload, videoCacheModelPreload, 0)) {
            AdJs2NativeParams adJs2NativeParams2 = (AdJs2NativeParams) aLambdaS17S0400100_44.l1;
            Intrinsics.checkNotNullParameter(adJs2NativeParams2, "<this>");
            C21433118nW c21433118nWLIZJ = C21432218nN.LIZJ(adJs2NativeParams2);
            if (c21433118nWLIZJ != null) {
                synchronized (c21433118nWLIZJ) {
                    c21433118nWLIZJ.LIZLLL++;
                }
            }
            ExcitingSdkMonitorUtils.monitorNextRewardOpen(((VideoCacheModel) aLambdaS17S0400100_44.l2).getVideoAd(), System.currentTimeMillis() - aLambdaS17S0400100_44.j4, 1);
            VideoAd videoAd = ((VideoCacheModel) aLambdaS17S0400100_44.l2).getVideoAd();
            if (videoAd != null) {
                isFallbackAd = videoAd.getIsFallbackAd();
            }
            C1759260vlx c1759260vlx = new C1759260vlx(isFallbackAd);
            INextRewardListener.IRequestNextInspireCallback iRequestNextInspireCallbackLIZ = C21432218nN.LIZ((AdJs2NativeParams) aLambdaS17S0400100_44.l1, (VideoCacheModel) aLambdaS17S0400100_44.l2);
            if (iRequestNextInspireCallbackLIZ != null) {
                iRequestNextInspireCallbackLIZ.onSuccess(c1759260vlx);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0400100_44 aLambdaS17S0400100_44) throws JSONException {
        AdJs2NativeParams adJs2NativeParams = (AdJs2NativeParams) aLambdaS17S0400100_44.l1;
        ExcitingAdParamsModel adParamsModelPreload = (ExcitingAdParamsModel) aLambdaS17S0400100_44.l0;
        Intrinsics.checkNotNullExpressionValue(adParamsModelPreload, "adParamsModelPreload");
        VideoCacheModel videoCacheModelPreload = (VideoCacheModel) aLambdaS17S0400100_44.l3;
        Intrinsics.checkNotNullExpressionValue(videoCacheModelPreload, "videoCacheModelPreload");
        boolean isFallbackAd = false;
        if (RewardOneMoreManager.LJII(adJs2NativeParams, adParamsModelPreload, videoCacheModelPreload, 0)) {
            AdJs2NativeParams adJs2NativeParams2 = (AdJs2NativeParams) aLambdaS17S0400100_44.l1;
            Intrinsics.checkNotNullParameter(adJs2NativeParams2, "<this>");
            C21433118nW c21433118nWLIZJ = C21432218nN.LIZJ(adJs2NativeParams2);
            if (c21433118nWLIZJ != null) {
                synchronized (c21433118nWLIZJ) {
                    c21433118nWLIZJ.LIZLLL++;
                }
            }
            ExcitingSdkMonitorUtils.monitorNextRewardOpen(((VideoCacheModel) aLambdaS17S0400100_44.l2).getVideoAd(), System.currentTimeMillis() - aLambdaS17S0400100_44.j4, 1);
            VideoAd videoAd = ((VideoCacheModel) aLambdaS17S0400100_44.l2).getVideoAd();
            if (videoAd != null) {
                isFallbackAd = videoAd.getIsFallbackAd();
            }
            C1759260vlx c1759260vlx = new C1759260vlx(isFallbackAd);
            INextRewardListener.IRequestNextInspireCallback iRequestNextInspireCallbackLIZ = C21432218nN.LIZ((AdJs2NativeParams) aLambdaS17S0400100_44.l1, (VideoCacheModel) aLambdaS17S0400100_44.l2);
            if (iRequestNextInspireCallbackLIZ != null) {
                iRequestNextInspireCallbackLIZ.onSuccess(c1759260vlx);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0400100_44(AdJs2NativeParams adJs2NativeParams, ExcitingAdParamsModel excitingAdParamsModel, VideoCacheModel videoCacheModel, VideoCacheModel videoCacheModel2, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = adJs2NativeParams;
        this.l0 = excitingAdParamsModel;
        this.l3 = videoCacheModel;
        this.l2 = videoCacheModel2;
        this.j4 = j;
    }
}
