package com.ss.android.ugc.aweme.payment.adcharge;

import X.C1695420u6z;
import X.InterfaceC21456618rJ;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.adcharge.ADCenter;
import com.ss.android.ugc.aweme.payment.experiment.PlayletIAAPreloadExp;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ADCenter {
    public static final boolean LIZ = PlayletIAAPreloadExp.LIZ().LIZJ();
    public static final boolean LIZIZ = PlayletIAAPreloadExp.LIZ().LIZ();
    public static final boolean LIZJ = PlayletIAAPreloadExp.LIZ().LIZIZ();
    public static String LIZLLL;
    public static String LJ;
    public static InterfaceC21456618rJ LJFF;
    public static String LJI;
    public static String LJII;
    public static String LJIIIIZZ;
    public static String LJIIIZ;
    public static Map<String, String> LJIIJ;
    public static Disposable LJIIJJI;

    public static void LIZLLL() {
        LIZLLL = null;
        LJI = null;
        Disposable disposable = LJIIJJI;
        if (disposable != null) {
            disposable.dispose();
        }
        LJIIJJI = null;
    }

    public static String LIZJ(C1695420u6z c1695420u6z) {
        Long l;
        if (c1695420u6z != null) {
            String str = c1695420u6z.LJI;
            if (str == null) {
                l = c1695420u6z.LJFF;
            } else {
                return str;
            }
        } else {
            l = null;
        }
        return String.valueOf(l);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f A[PHI: r2
      0x004f: PHI (r2v1 boolean) = (r2v3 boolean), (r2v3 boolean), (r2v4 boolean) binds: [B:10:0x001e, B:11:0x0020, B:8:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "adFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "creatorId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r4 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r7)
            boolean r1 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LIZ
            r3 = 1
            if (r1 == 0) goto L37
            boolean r0 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LIZIZ
            if (r0 != 0) goto L51
            if (r4 == 0) goto L51
            r2 = 0
            if (r1 == 0) goto L4f
        L1c:
            boolean r0 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LIZJ
            if (r0 == 0) goto L4f
            if (r4 == 0) goto L4f
            r1 = 1
        L23:
            if (r2 == 0) goto L29
            java.lang.String r0 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LJ
            if (r0 != 0) goto L4e
        L29:
            if (r1 == 0) goto L37
            java.lang.String r0 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LJIIIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L37
            java.lang.String r0 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LJ
            if (r0 != 0) goto L4e
        L37:
            java.lang.String r1 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LJ
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4e
            r3 = 0
        L4e:
            return r3
        L4f:
            r1 = 0
            goto L23
        L51:
            r2 = 1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LIZ(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f A[PHI: r2
      0x004f: PHI (r2v1 boolean) = (r2v3 boolean), (r2v3 boolean), (r2v4 boolean) binds: [B:10:0x001e, B:11:0x0020, B:8:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "adFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "creatorId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r4 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r7)
            boolean r1 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LIZ
            r3 = 1
            if (r1 == 0) goto L37
            boolean r0 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LIZIZ
            if (r0 != 0) goto L51
            if (r4 == 0) goto L51
            r2 = 0
            if (r1 == 0) goto L4f
        L1c:
            boolean r0 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LIZJ
            if (r0 == 0) goto L4f
            if (r4 == 0) goto L4f
            r1 = 1
        L23:
            if (r2 == 0) goto L29
            java.lang.String r0 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LIZLLL
            if (r0 != 0) goto L4e
        L29:
            if (r1 == 0) goto L37
            java.lang.String r0 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L37
            java.lang.String r0 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LIZLLL
            if (r0 != 0) goto L4e
        L37:
            java.lang.String r1 = com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LIZLLL
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4e
            r3 = 0
        L4e:
            return r3
        L4f:
            r1 = 0
            goto L23
        L51:
            r2 = 1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.adcharge.ADCenter.LIZIZ(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static void LJ(final Activity activity, final String adFrom, final String creatorId, final int i, final InterfaceC21456618rJ adLoadListener, final JSONObject businessExtraData, final boolean z, final Function1 preloadListener, final String str, final Map map, final int i2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adFrom, "adFrom");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        Intrinsics.checkNotNullParameter(adLoadListener, "adLoadListener");
        Intrinsics.checkNotNullParameter(businessExtraData, "businessExtraData");
        Intrinsics.checkNotNullParameter(preloadListener, "preloadListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(adFrom);
        sb.append(creatorId);
        final String strRelease = StringBuilderCache.release(sb);
        if (LIZ(adFrom, creatorId, str)) {
            if (!z) {
                adLoadListener.onSuccess();
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sdkLoadAD fail: already loaded ");
            sb2.append(LJ);
            String msg = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.i("ADCenter", msg);
            preloadListener.invoke("already_loaded");
            return;
        }
        if (LIZIZ(adFrom, creatorId, str)) {
            if (!z) {
                LJFF = adLoadListener;
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sdkLoadAD fail: already loading ");
            sb3.append(LIZLLL);
            String msg2 = StringBuilderCache.release(sb3);
            Intrinsics.checkNotNullParameter(msg2, "msg");
            ALog.i("ADCenter", msg2);
            preloadListener.invoke("isLoading");
            return;
        }
        LIZLLL = strRelease;
        LJI = str;
        if (LJIIJJI == null) {
            LJIIJJI = Observable.timer(10L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(112), 69), new AConsumerS135S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(113), 69));
        }
        RewardedAdSdkService.LIZ().loadRewardVideoAdV2(activity, adFrom, creatorId, i, null, new InterfaceC21456618rJ() { // from class: X.1Cau
            @Override // X.InterfaceC21456618rJ
            public final void onSuccess() {
                boolean z2 = ADCenter.LIZ;
                ADCenter.LJ = strRelease;
                ADCenter.LJII = adFrom;
                ADCenter.LJIIIIZZ = creatorId;
                ADCenter.LJIIIZ = str;
                ADCenter.LJIIJ = map;
                boolean z3 = ADCenter.LIZ;
                ADCenter.LIZLLL();
                adLoadListener.onSuccess();
                InterfaceC21456618rJ interfaceC21456618rJ = ADCenter.LJFF;
                if (interfaceC21456618rJ != null) {
                    interfaceC21456618rJ.onSuccess();
                }
                ADCenter.LJFF = null;
            }

            @Override // X.InterfaceC21456618rJ
            public final void onError(int i3, String str2, JSONObject jSONObject) {
                boolean z2 = ADCenter.LIZ;
                ADCenter.LIZLLL();
                int i4 = i2;
                if (i4 > 0) {
                    ADCenter.LJ(activity, adFrom, creatorId, i, adLoadListener, businessExtraData, z, preloadListener, str, map, i4 - 1);
                    return;
                }
                adLoadListener.onError(i3, str2, jSONObject);
                InterfaceC21456618rJ interfaceC21456618rJ = ADCenter.LJFF;
                if (interfaceC21456618rJ != null) {
                    interfaceC21456618rJ.onError(i3, str2, jSONObject);
                }
                ADCenter.LJFF = null;
            }
        }, businessExtraData, null);
    }
}
