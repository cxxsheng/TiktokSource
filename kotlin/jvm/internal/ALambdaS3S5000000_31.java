package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.trade.goods.utils.GoodsBizCodeUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public class ALambdaS3S5000000_31 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S5000000_31 aLambdaS3S5000000_31, Object obj) {
        GoodsBizCodeUtil.LIZIZ(aLambdaS3S5000000_31.s1, aLambdaS3S5000000_31.s0, aLambdaS3S5000000_31.s2, aLambdaS3S5000000_31.s3, ProfileManager.VERSION, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request for product biz code failed, productId = ");
        sb.append(aLambdaS3S5000000_31.s4);
        ALogService.LIZ("GoodsBizCodeUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S5000000_31 aLambdaS3S5000000_31, Object obj) {
        String str;
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("jsb_name", aLambdaS3S5000000_31.s2);
        it.addValuePair("url", aLambdaS3S5000000_31.s4);
        it.addValuePair("config_client_key", aLambdaS3S5000000_31.s0);
        it.addValuePair("jsb_client_key", aLambdaS3S5000000_31.s1);
        if (Intrinsics.areEqual(aLambdaS3S5000000_31.s1, aLambdaS3S5000000_31.s0)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        it.addValuePair("jsb_security_hole", str);
        it.addValuePair("jsb_source", aLambdaS3S5000000_31.s3);
        it.addValuePair("source_version", AppContextManager.INSTANCE.getVersionName());
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS3S5000000_31(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8) {
        /*
            r2 = this;
            r2.$t = r8
            if (r8 == 0) goto L14
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r1.s2 = r5
            r1.s3 = r6
            r1.s4 = r7
            r0 = 1
        L10:
            r1.<init>(r0)
            return
        L14:
            r1 = r2
            r1.s2 = r3
            r1.s4 = r4
            r1.s0 = r5
            r1.s1 = r6
            r1.s3 = r7
            r0 = 1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S5000000_31.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
