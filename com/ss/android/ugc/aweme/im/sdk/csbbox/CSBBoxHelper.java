package com.ss.android.ugc.aweme.im.sdk.csbbox;

import X.C1859940yOL;
import Y.AConsumerS123S0100000_36;
import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BizStickTopCommonAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class CSBBoxHelper {
    public static final ICSBBoxApi LIZ = (ICSBBoxApi) PlatformAbility.LIZIZ.getNetwork().LIZ(ICSBBoxApi.class, "https://aweme.snssdk.com");

    public static void LIZ() {
        CSBBox cSBBoxLIZ = C1859940yOL.LIZ().LIZ();
        if (cSBBoxLIZ == null || !LJ(cSBBoxLIZ.LJIIIIZZ())) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel delete box: ");
        sb.append(cSBBoxLIZ.LJIIIIZZ());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        PlatformAbility.LIZIZ.getAwemeNotice().LJIIZILJ(-1L);
        BizStickTopCommonAbility.LIZLLL(-1L);
    }

    public static void LIZLLL(long j) {
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = j;
        if (j > 10000000000L) {
            longRef.element = j / 1000;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide box, time: ");
        sb.append(longRef.element);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LIZ.setItem("hide_group_59", 1).doOnNext(new AConsumerS123S0100000_36((Function1) new ALambdaS896S0100000_12(longRef, 430), 45)).doOnError(new AConsumerS123S0100000_36((Function1) AFLambdaS356S0000000_4.get$arr$(377), 45)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
    }

    public static boolean LJ(long j) {
        long jLongValue;
        if (j > 10000000000L) {
            j /= 1000;
        }
        boolean z = BizStickTopCommonAbility.a;
        Long l = BizStickTopCommonAbility.g.get("pigeon_csb");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        boolean zLJIJJ = PlatformAbility.LIZIZ.getAwemeNotice().LJIJJ(j);
        IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBoxDeleted: toDeleteTime=");
        sb.append(j);
        sb.append(", localTime=");
        sb.append(jLongValue);
        sb.append(", noticeDeleted=");
        sb.append(zLJIJJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (j > jLongValue && !zLJIJJ) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(long j) {
        long jLongValue;
        if (j > 10000000000L) {
            j /= 1000;
        }
        boolean z = BizStickTopCommonAbility.a;
        Long l = BizStickTopCommonAbility.h.get("pigeon_csb");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBoxHidden: toHideTime=");
        sb.append(j);
        sb.append(", localTime=");
        sb.append(jLongValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (j <= jLongValue) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.service.rips.UnreadState LIZJ(com.bytedance.im.core.model.csbbox.CSBBox r7) {
        /*
            java.lang.String r0 = "csbBox"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            long r0 = r7.LJIIIIZZ()
            boolean r0 = LJ(r0)
            r6 = 0
            if (r0 != 0) goto Le3
            long r0 = r7.LJIIIIZZ()
            boolean r0 = LJFF(r0)
            if (r0 != 0) goto Le3
            int r0 = r7.LIZLLL()
            if (r0 <= 0) goto Lba
            int r3 = r7.LIZLLL()
        L24:
            int r0 = r7.LIZLLL()
            if (r0 <= 0) goto Lb7
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.module.session.DemoteExpiredSessionHelper.LIZIZ
            long r0 = r7.LJ()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.module.session.DemoteExpiredSessionHelper.LIZIZ(r0)
            if (r0 != 0) goto Lb7
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0yQl r1 = r0.getAwemeNotice()
            r0 = 99201(0x18381, float:1.3901E-40)
            boolean r0 = r1.LJJIJIIJIL(r0)
            if (r0 != 0) goto Lb7
            com.ss.android.ugc.aweme.im.service.rips.UnreadState$UnreadStyle r2 = com.ss.android.ugc.aweme.im.service.rips.UnreadState.UnreadStyle.Number
        L47:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r4 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CSBBox
            r0 = 5
            kotlin.Pair[] r5 = new kotlin.Pair[r0]
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            long r0 = r0.getLastClearCSBBoxUnreadTime()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "lastClearCSBBoxUnreadTime"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r5[r6] = r0
            long r0 = r7.LJFF()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "boxLastUnreadTime"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 1
            r5[r0] = r1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.module.session.DemoteExpiredSessionHelper.LIZIZ
            long r0 = r7.LJ()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.module.session.DemoteExpiredSessionHelper.LIZIZ(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "needDemote"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r5[r0] = r1
            java.lang.String r1 = r2.name()
            java.lang.String r0 = "style"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r5[r0] = r1
            java.lang.String r1 = "count"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 4
            r5[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r5)
            java.lang.String r0 = "getUnreadState"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r4, r0, r1)
            com.ss.android.ugc.aweme.im.service.rips.UnreadState r1 = new com.ss.android.ugc.aweme.im.service.rips.UnreadState
            r0 = 0
            r1.<init>(r3, r2, r0, r0)
            return r1
        Lb7:
            com.ss.android.ugc.aweme.im.service.rips.UnreadState$UnreadStyle r2 = com.ss.android.ugc.aweme.im.service.rips.UnreadState.UnreadStyle.Dot
            goto L47
        Lba:
            int r0 = r7.LJII()
            if (r0 <= 0) goto Le3
            boolean r0 = com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp.getClickClearRead()
            if (r0 == 0) goto Le6
            long r3 = r7.LJFF()
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            long r1 = r0.getLastClearCSBBoxUnreadTime()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto Le6
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CSBBox
            r1 = 0
            java.lang.String r0 = "in click unimportant unread exp, dot count is 0"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r1)
        Le3:
            r3 = 0
            goto L24
        Le6:
            int r3 = r7.LJII()
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.csbbox.CSBBoxHelper.LIZJ(com.bytedance.im.core.model.csbbox.CSBBox):com.ss.android.ugc.aweme.im.service.rips.UnreadState");
    }

    public static void LJI(Function0 function0, boolean z) {
        int i;
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        LIZ.setItem("pin_group_59", i).doOnNext(new AConsumerS123S0100000_36((Function1) new ALambdaS82S0110000_12(z, (boolean) function0, (Function0<Unit>) 12), 45)).doOnError(new AConsumerS123S0100000_36((Function1) AFLambdaS356S0000000_4.get$arr$(378), 45)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
    }

    public static void LIZIZ(long j, boolean z) {
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = j;
        if (j > 10000000000L) {
            longRef.element = j / 1000;
        }
        if (z) {
            LIZ.setItem("pin_group_59", 0).doOnNext(new AConsumerS123S0100000_36((Function1) AFLambdaS365S0000000_12.get$arr$(409), 45)).doOnError(new AConsumerS123S0100000_36((Function1) AFLambdaS356S0000000_4.get$arr$(375), 45)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
        }
        LIZ.setItem("delete_group_59", 1).doOnNext(new AConsumerS123S0100000_36((Function1) new ALambdaS896S0100000_12(longRef, 429), 45)).doOnError(new AConsumerS123S0100000_36((Function1) AFLambdaS356S0000000_4.get$arr$(376), 45)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
    }
}
