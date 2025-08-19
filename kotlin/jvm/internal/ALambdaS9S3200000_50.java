package kotlin.jvm.internal;

import X.C1527130pjY;
import X.C1802810wuC;
import X.C1F00;
import X.C2062407vn;
import X.C2322441Fol;
import X.C781210Udw;
import X.C786480UmR;
import Y.ARunnableS7S1400000_50;
import android.os.Looper;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility;
import com.bytedance.ies.hunter.ability.TemplateBundleSourceEnum;
import com.bytedance.ies.hunter.base.HunterContext;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS9S3200000_50 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S3200000_50 aLambdaS9S3200000_50, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("resumed_btm_page", aLambdaS9S3200000_50.s1);
        jSONObject.put("resumed_page", aLambdaS9S3200000_50.s2);
        Regex regex = BtmFormatUtils.LIZ;
        jSONObject.put("last_btm", BtmFormatUtils.LJII(aLambdaS9S3200000_50.s0));
        jSONObject.put("finder", C1F00.LIZIZ(((BtmItem) aLambdaS9S3200000_50.l3).getPageFinder()));
        jSONObject.put("enter_page", ((BtmItem) aLambdaS9S3200000_50.l3).getEnterPage());
        jSONObject.put("page_sate", aLambdaS9S3200000_50.l4);
        jSONObject.put("btm", BtmFormatUtils.LJII(((BtmItem) aLambdaS9S3200000_50.l3).getBtm()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS9S3200000_50 r7, java.lang.Object r8) {
        /*
            X.0pjY r8 = (X.C1527130pjY) r8
            java.lang.String r0 = "geckoInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.07vn r6 = new X.07vn
            java.lang.String r1 = r7.s2
            java.lang.String r0 = r7.s0
            r6.<init>(r1, r0)
            java.util.Map<java.lang.String, android.util.LruCache<X.07vn, X.0Udw>> r0 = com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility.e
            java.lang.String r1 = r7.s1
            java.util.Map<java.lang.String, android.util.LruCache<X.07vn, X.0Udw>> r0 = com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility.e
            java.lang.Object r0 = r0.get(r1)
            android.util.LruCache r0 = (android.util.LruCache) r0
            if (r0 == 0) goto L3e
            java.lang.Object r5 = r0.get(r6)
            X.0Udw r5 = (X.C781210Udw) r5
            if (r5 == 0) goto L3e
            long r3 = r5.LIZ
            long r1 = r8.LIZJ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L3e
            java.lang.Object r2 = r7.l4
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            com.lynx.tasm.TemplateBundle r1 = r5.LIZIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r2.invoke(r1, r0)
        L3b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            byte[] r0 = r8.LIZLLL
            com.lynx.tasm.TemplateBundle r3 = X.C2322441Fol.LIZ(r0)
            if (r3 == 0) goto L60
            X.0Udw r2 = new X.0Udw
            long r0 = r8.LIZJ
            r2.<init>(r3, r0)
            java.lang.String r0 = r7.s1
            X.C2322441Fol.LIZLLL(r6, r2, r0)
            java.lang.Object r2 = r7.l4
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            long r0 = r8.LIZJ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.invoke(r3, r0)
            goto L3b
        L60:
            java.lang.Object r2 = r7.l3
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "decodeFromBytes failed"
            r1.<init>(r0)
            r2.invoke(r1)
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS9S3200000_50.invoke$1(kotlin.jvm.internal.ALambdaS9S3200000_50, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S3200000_50 aLambdaS9S3200000_50, Object obj) {
        C1527130pjY geckoInfo = (C1527130pjY) obj;
        Intrinsics.checkNotNullParameter(geckoInfo, "geckoInfo");
        C2062407vn c2062407vn = new C2062407vn(aLambdaS9S3200000_50.s2, aLambdaS9S3200000_50.s0);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            Map<String, LruCache<C2062407vn, C781210Udw>> map = HunterDecodeBundleAbility.e;
            TemplateBundle templateBundleLIZ = C2322441Fol.LIZ(geckoInfo.LIZLLL);
            if (templateBundleLIZ != null) {
                C2322441Fol.LIZLLL(c2062407vn, new C781210Udw(templateBundleLIZ, geckoInfo.LIZJ), aLambdaS9S3200000_50.s1);
            }
            HunterDecodeBundleAbility hunterDecodeBundleAbility = (HunterDecodeBundleAbility) aLambdaS9S3200000_50.l4;
            if (templateBundleLIZ != null) {
                HunterContext hunterContext = hunterDecodeBundleAbility.c;
                if (hunterContext != null) {
                    hunterContext.LJIIIIZZ = "gecko";
                }
                HunterContext hunterContext2 = hunterDecodeBundleAbility.c;
                if (hunterContext2 != null) {
                    hunterContext2.LIZIZ(TemplateBundleSourceEnum.FROM_GECKO);
                }
            } else {
                templateBundleLIZ = null;
            }
            hunterDecodeBundleAbility.b = templateBundleLIZ;
            ((C786480UmR) aLambdaS9S3200000_50.l3).LIZIZ.countDown();
        } else {
            AsyncStackHandler.postAtFrontOfQueue(C1802810wuC.LIZ(), new ARunnableS7S1400000_50(geckoInfo, c2062407vn, aLambdaS9S3200000_50.s1, (HunterDecodeBundleAbility) aLambdaS9S3200000_50.l4, (C786480UmR) aLambdaS9S3200000_50.l3, 0));
        }
        return Unit.INSTANCE;
    }

    public static void lambda$semisugar$invoke$lambda$2$0$0(C1527130pjY geckoInfo, C2062407vn curCacheKey, String businessScope, HunterDecodeBundleAbility this$0, C786480UmR loadSchemaLatch) {
        Intrinsics.checkNotNullParameter(geckoInfo, "$geckoInfo");
        Intrinsics.checkNotNullParameter(curCacheKey, "$curCacheKey");
        Intrinsics.checkNotNullParameter(businessScope, "$businessScope");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(loadSchemaLatch, "$loadSchemaLatch");
        Map<String, LruCache<C2062407vn, C781210Udw>> map = HunterDecodeBundleAbility.e;
        TemplateBundle templateBundleLIZ = C2322441Fol.LIZ(geckoInfo.LIZLLL);
        if (templateBundleLIZ != null) {
            C2322441Fol.LIZLLL(curCacheKey, new C781210Udw(templateBundleLIZ, geckoInfo.LIZJ), businessScope);
        }
        HunterContext hunterContext = this$0.c;
        if (hunterContext != null) {
            hunterContext.LJIIIIZZ = "cdn";
        }
        HunterContext hunterContext2 = this$0.c;
        if (hunterContext2 != null) {
            hunterContext2.LIZIZ(TemplateBundleSourceEnum.FROM_CDN);
        }
        this$0.b = templateBundleLIZ;
        loadSchemaLatch.LIZIZ.countDown();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S3200000_50(String str, String str2, String str3, HunterDecodeBundleAbility hunterDecodeBundleAbility, C786480UmR c786480UmR, int i) {
        super(1);
        this.$t = i;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l4 = hunterDecodeBundleAbility;
        this.l3 = c786480UmR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S3200000_50(String str, String str2, String str3, String str4, Function2<? super TemplateBundle, ? super Long, Unit> function2, Function1<? super Throwable, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l4 = str4;
        this.l3 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S3200000_50(String str, String str2, String str3, BtmItem btmItem, Object obj, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
        this.l3 = btmItem;
        this.l4 = obj;
    }
}
