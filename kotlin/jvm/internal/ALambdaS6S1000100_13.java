package kotlin.jvm.internal;

import X.C0MG7;
import X.C1750190vXK;
import X.C398700FdR;
import X.InterfaceC393770FPg;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupPhotoConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.IMAIGroupPhotoSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS6S1000100_13 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S1000100_13 aLambdaS6S1000100_13, Object obj) {
        Object rawResponse;
        BaseResponse baseResponse;
        Integer numValueOf;
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        C0MG7.LIZIZ = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        Integer numValueOf2 = null;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            rawResponse = apiServerException.getRawResponse();
        } else {
            rawResponse = null;
        }
        if (rawResponse instanceof BaseResponse) {
            baseResponse = (BaseResponse) rawResponse;
        } else {
            baseResponse = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS6S1000100_13.j1;
        List<InterfaceC393770FPg> list = C398700FdR.LIZ;
        if (baseResponse != null) {
            numValueOf = Integer.valueOf(baseResponse.error_code);
            numValueOf2 = Integer.valueOf(baseResponse.status_code);
        } else {
            numValueOf = null;
        }
        C398700FdR.LIZ("im/group_v2/mix_photo_style/get", "pull_template_list", false, aLambdaS6S1000100_13.s0, numValueOf, numValueOf2, Long.valueOf(jCurrentTimeMillis), null);
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get loadAIPhotoTemplateData error: ");
        sb.append(th.getMessage());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S1000100_13 aLambdaS6S1000100_13, Object obj) {
        Integer numValueOf;
        Integer numValueOf2;
        AIGroupPhotoConfig aIGroupPhotoConfig = (AIGroupPhotoConfig) obj;
        C0MG7.LIZIZ = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS6S1000100_13.j1;
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadAIPhotoTemplateData success, cost=");
        sb.append(jCurrentTimeMillis);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (aIGroupPhotoConfig != null && aIGroupPhotoConfig.LJJLL()) {
            List<InterfaceC393770FPg> list = C398700FdR.LIZ;
            C398700FdR.LIZ("im/group_v2/mix_photo_style/get", "pull_template_list", true, aLambdaS6S1000100_13.s0, null, null, Long.valueOf(jCurrentTimeMillis), null);
            C0MG7.LIZ = aIGroupPhotoConfig;
            AIGroupPhotoConfig aIGroupPhotoConfig2 = C0MG7.LIZ;
            if (aIGroupPhotoConfig2 != null) {
                aIGroupPhotoConfig2.LJJLJLI();
            }
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().storeAIPhotoTemplateData(GsonUtil.LJIIJJI(aIGroupPhotoConfig));
            C1750190vXK.LIZ().storeGetAIPhotoTemplateDataTime(System.currentTimeMillis());
            C1750190vXK.LIZ().storeGetAIPhotoTemplateDataVersion(((AIGroupPhotoConfig) IMAIGroupPhotoSettings.LIZIZ.getValue()).getVersion());
            C1750190vXK.LIZ().storeGetAIPhotoTemplateDataRequestInterval(aIGroupPhotoConfig.LJJLJ());
        } else {
            List<InterfaceC393770FPg> list2 = C398700FdR.LIZ;
            if (aIGroupPhotoConfig != null) {
                numValueOf = Integer.valueOf(aIGroupPhotoConfig.error_code);
                numValueOf2 = Integer.valueOf(aIGroupPhotoConfig.status_code);
            } else {
                numValueOf = null;
                numValueOf2 = null;
            }
            C398700FdR.LIZ("im/group_v2/mix_photo_style/get", "pull_template_list", false, aLambdaS6S1000100_13.s0, numValueOf, numValueOf2, Long.valueOf(jCurrentTimeMillis), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadAIPhotoTemplateData invalid: ");
            sb2.append(GsonUtil.LJIIIZ(aIGroupPhotoConfig));
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1000100_13(long j, String str, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.s0 = str;
    }
}
