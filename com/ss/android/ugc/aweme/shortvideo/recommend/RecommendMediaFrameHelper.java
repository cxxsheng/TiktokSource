package com.ss.android.ugc.aweme.shortvideo.recommend;

import X.C0SHE;
import X.C1879630yu6;
import X.C1880060yun;
import X.C709520Rlb;
import X.C731170SfQ;
import X.C756160Ted;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class RecommendMediaFrameHelper {
    public static final RecommendMediaFrameHelper LIZ = new RecommendMediaFrameHelper();

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int[] LIZ(int r7, int r8) {
        /*
            int r6 = r8 - r7
            X.0ynU r2 = X.C1875520ynT.LIZ()
            r5 = 0
            r4 = 1
            r1 = 16
            if (r4 > r6) goto L2b
            if (r6 >= r1) goto L17
            int r3 = r2.LIZLLL()
        L12:
            r2 = 2
            if (r3 >= r2) goto L30
            r0 = 0
            return r0
        L17:
            r0 = 31
            if (r1 > r6) goto L2b
            if (r6 >= r0) goto L22
            int r3 = r2.LIZ()
            goto L12
        L22:
            r0 = 61
            if (r6 >= r0) goto L2b
            int r3 = r2.LIZIZ()
            goto L12
        L2b:
            int r3 = r2.LIZJ()
            goto L12
        L30:
            int r0 = r3 + (-1)
            int r6 = r6 / r0
            int[] r1 = new int[r3]
            r1[r5] = r7
            r1[r0] = r8
            int r3 = r3 - r2
            if (r4 > r3) goto L49
        L3c:
            int r0 = r4 * r6
            if (r0 <= r8) goto L41
            r0 = r8
        L41:
            int r0 = r0 + r7
            r1[r4] = r0
            if (r4 == r3) goto L49
            int r4 = r4 + 1
            goto L3c
        L49:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendMediaFrameHelper.LIZ(int, int):int[]");
    }

    public static List LIZJ(List tarotModels, C0SHE paramsRecommend) {
        long jLongValue;
        String str;
        int i;
        Intrinsics.checkNotNullParameter(tarotModels, "tarotModels");
        Intrinsics.checkNotNullParameter(paramsRecommend, "paramsRecommend");
        int[] iArrLIZ = LIZ((int) paramsRecommend.LIZIZ, (int) paramsRecommend.LIZJ);
        ArrayList arrayList = new ArrayList();
        Iterator it = tarotModels.iterator();
        while (it.hasNext()) {
            C1879630yu6 c1879630yu6 = (C1879630yu6) it.next();
            C756160Ted c756160Ted = c1879630yu6.LIZIZ;
            if (c756160Ted.LJIIL) {
                C709520Rlb c709520Rlb = paramsRecommend.LIZLLL;
                if (c709520Rlb != null) {
                    str = c709520Rlb.LIZ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "slides")) {
                    i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                } else {
                    i = 3000;
                }
                c756160Ted.LJFF = i;
                c1879630yu6.LIZJ().get(0).LIZ = Long.valueOf(c1879630yu6.LIZIZ.LJFF / 2);
            }
        }
        if (iArrLIZ != null) {
            for (int i2 : iArrLIZ) {
                int size = tarotModels.size();
                int i3 = UserPublishActiveness.INVALID_VALUE;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < size; i7++) {
                    if (i2 > ((C1879630yu6) tarotModels.get(i7)).LIZIZ.LJFF + i6) {
                        i6 += ((C1879630yu6) tarotModels.get(i7)).LIZIZ.LJFF;
                    } else {
                        int i8 = i2 - i6;
                        int size2 = ((C1879630yu6) tarotModels.get(i7)).LIZJ().size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            long j = i8;
                            Long l = ((C1879630yu6) tarotModels.get(i7)).LIZJ().get(i9).LIZ;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            int iAbs = (int) Math.abs(j - jLongValue);
                            if (iAbs < i3) {
                                i3 = iAbs;
                                i4 = i7;
                                i5 = i9;
                            }
                        }
                    }
                }
                C1880060yun c1880060yun = ((C1879630yu6) tarotModels.get(i4)).LIZJ().get(i5);
                if (arrayList.contains(c1880060yun)) {
                    C1880060yun c1880060yun2 = new C1880060yun();
                    c1880060yun2.LIZ = c1880060yun.LIZ;
                    String strValueOf = String.valueOf(c1880060yun.LIZIZ);
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = strValueOf.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) strValueOf, ".", 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("_copy.jpg");
                    String strRelease = StringBuilderCache.release(sb);
                    c1880060yun2.LIZIZ = strRelease;
                    FileUtils.LJFF(strValueOf, strRelease);
                    String str2 = c1880060yun2.LIZIZ;
                    Intrinsics.checkNotNull(str2);
                    Long l2 = c1880060yun2.LIZ;
                    Intrinsics.checkNotNull(l2);
                    c1880060yun2.LIZJ = new C731170SfQ(str2, l2.longValue());
                    arrayList.add(c1880060yun2);
                } else {
                    arrayList.add(c1880060yun);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x003e, code lost:
    
        if (r8 != r10) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0118 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<X.C715470RvC> r23, long r24, long r26, kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.shortvideo.model.FrameItem>> r28) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendMediaFrameHelper.LIZIZ(java.util.List, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
