package kotlin.jvm.internal;

import X.C1740710vI2;
import X.C1745020vOz;
import android.app.Activity;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.composer.common.TextExtraDsl;
import com.ss.android.ugc.aweme.socialnotice.session.config.SocialNoticeConfigModel;
import com.ss.ugc.aweme.creation.base.TextExtraType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS3S1002000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1002000_12 aLambdaS3S1002000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(aLambdaS3S1002000_12.i2);
        hashtagMarker.setEnd(aLambdaS3S1002000_12.i1);
        hashtagMarker.setHashtag(aLambdaS3S1002000_12.s0);
        hashtagMarker.setType(TextExtraType.TextExtraTypeHashTag);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1002000_12 aLambdaS3S1002000_12, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        CrashlyticsWrapper.log(String.valueOf(baseResponse));
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            int i = aLambdaS3S1002000_12.i1;
            int i2 = aLambdaS3S1002000_12.i2;
            String str = aLambdaS3S1002000_12.s0;
            if (baseResponse != null && baseResponse.error_code == 0) {
                Keva keva = (Keva) SocialNoticeConfigModel.LIZIZ.getValue();
                Integer numValueOf = Integer.valueOf(i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AccountProxyService.userService().getCurSecUserId());
                sb.append('_');
                sb.append(numValueOf);
                keva.storeInt(StringBuilderCache.release(sb), i2);
                SocialNoticeConfigModel.LIZIZ(i2, str);
            } else {
                C1745020vOz.LJIIIIZZ(activityLJ, "修改失败", 0, 12);
            }
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS3S1002000_12(int r3, int r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.i1 = r3
            r1.i2 = r4
            r1.s0 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.i2 = r3
            r1.i1 = r4
            r1.s0 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S1002000_12.<init>(int, int, java.lang.String, int):void");
    }
}
