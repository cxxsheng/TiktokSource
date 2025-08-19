package com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser;

import X.AbstractC1836530xma;
import X.C1839780xrp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class ShareSegmentConfigParser {
    public final C1839780xrp LIZ;
    public final Map<String, AbstractC1836530xma> LIZIZ;
    public final List<IMContact> LIZJ;
    public List<? extends IMContact> LIZLLL;
    public final Map<String, String> LJ;
    public final Map<String, AbstractC1836530xma> LJFF;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;

    public ShareSegmentConfigParser(C1839780xrp config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new ArrayList();
        this.LIZLLL = CollectionsKt__CollectionsKt.emptyList();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = true;
        this.LJII = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC1836530xma LJ(X.C1841200xu7 r5) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser.LJ(X.0xu7):X.0xma");
    }

    public final void LJIIJ(long j, String str) {
        long jLongValue;
        Long longOrNull;
        String str2 = (String) ((LinkedHashMap) this.LJ).get(str);
        if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        this.LJ.put(str, String.valueOf(jLongValue + j));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$doReplace$1
            if (r0 == 0) goto L2d
            r6 = r10
            com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$doReplace$1 r6 = (com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$doReplace$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2d
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r7 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 0
            r3 = 1
            if (r0 == 0) goto L3f
            if (r0 != r3) goto L37
            java.lang.Object r2 = r6.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r9 = r6.L$1
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r1 = r6.L$0
            com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser r1 = (com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser) r1
            goto L33
        L2d:
            com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$doReplace$1 r6 = new com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$doReplace$1
            r6.<init>(r8, r10)
            goto L12
        L33:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L6f
            goto L51
        L37:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3f:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r0 = r8.LJII     // Catch: java.lang.Exception -> L6f
            if (r0 == 0) goto L80
            X.0xrp r0 = r8.LIZ     // Catch: java.lang.Exception -> L6f
            java.util.List<X.0xu7> r0 = r0.LIZJ     // Catch: java.lang.Exception -> L6f
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Exception -> L6f
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L6f
            r1 = r8
        L51:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L6f
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Exception -> L6f
            X.0xu7 r0 = (X.C1841200xu7) r0     // Catch: java.lang.Exception -> L6f
            r6.L$0 = r1     // Catch: java.lang.Exception -> L6f
            r6.L$1 = r9     // Catch: java.lang.Exception -> L6f
            r6.L$2 = r2     // Catch: java.lang.Exception -> L6f
            r6.label = r3     // Catch: java.lang.Exception -> L6f
            java.lang.Object r0 = r1.LJIIIZ(r0, r9, r6)     // Catch: java.lang.Exception -> L6f
            if (r0 != r4) goto L51
            return r4
        L6c:
            r1.LJII = r5     // Catch: java.lang.Exception -> L6f
            goto L80
        L6f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.rel.new11.par.sha6"
            java.lang.String r2 = "dorep"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r0 = 14
            X.C559630LqQ.LJI(r4, r5, r5, r0)
        L80:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser.LIZLLL(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Path cross not found for [B:9:0x0023, B:24:0x008b], limit reached: 90 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00eb A[Catch: Exception -> 0x0184, TryCatch #0 {Exception -> 0x0184, blocks: (B:16:0x0040, B:60:0x0146, B:62:0x014c, B:66:0x0166, B:68:0x016e, B:73:0x0181, B:65:0x0163, B:21:0x006b, B:46:0x0100, B:48:0x0106, B:52:0x0120, B:54:0x0128, B:51:0x011d, B:38:0x00d3, B:39:0x00d6, B:40:0x00e5, B:42:0x00eb, B:44:0x00f8, B:45:0x00fc, B:26:0x0092, B:28:0x009c, B:29:0x00ab, B:31:0x00b1, B:33:0x00bc, B:34:0x00c0, B:59:0x013b), top: B:78:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0106 A[Catch: Exception -> 0x0184, TryCatch #0 {Exception -> 0x0184, blocks: (B:16:0x0040, B:60:0x0146, B:62:0x014c, B:66:0x0166, B:68:0x016e, B:73:0x0181, B:65:0x0163, B:21:0x006b, B:46:0x0100, B:48:0x0106, B:52:0x0120, B:54:0x0128, B:51:0x011d, B:38:0x00d3, B:39:0x00d6, B:40:0x00e5, B:42:0x00eb, B:44:0x00f8, B:45:0x00fc, B:26:0x0092, B:28:0x009c, B:29:0x00ab, B:31:0x00b1, B:33:0x00bc, B:34:0x00c0, B:59:0x013b), top: B:78:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0128 A[Catch: Exception -> 0x0184, TryCatch #0 {Exception -> 0x0184, blocks: (B:16:0x0040, B:60:0x0146, B:62:0x014c, B:66:0x0166, B:68:0x016e, B:73:0x0181, B:65:0x0163, B:21:0x006b, B:46:0x0100, B:48:0x0106, B:52:0x0120, B:54:0x0128, B:51:0x011d, B:38:0x00d3, B:39:0x00d6, B:40:0x00e5, B:42:0x00eb, B:44:0x00f8, B:45:0x00fc, B:26:0x0092, B:28:0x009c, B:29:0x00ab, B:31:0x00b1, B:33:0x00bc, B:34:0x00c0, B:59:0x013b), top: B:78:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014c A[Catch: Exception -> 0x0184, TryCatch #0 {Exception -> 0x0184, blocks: (B:16:0x0040, B:60:0x0146, B:62:0x014c, B:66:0x0166, B:68:0x016e, B:73:0x0181, B:65:0x0163, B:21:0x006b, B:46:0x0100, B:48:0x0106, B:52:0x0120, B:54:0x0128, B:51:0x011d, B:38:0x00d3, B:39:0x00d6, B:40:0x00e5, B:42:0x00eb, B:44:0x00f8, B:45:0x00fc, B:26:0x0092, B:28:0x009c, B:29:0x00ab, B:31:0x00b1, B:33:0x00bc, B:34:0x00c0, B:59:0x013b), top: B:78:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016e A[Catch: Exception -> 0x0184, TryCatch #0 {Exception -> 0x0184, blocks: (B:16:0x0040, B:60:0x0146, B:62:0x014c, B:66:0x0166, B:68:0x016e, B:73:0x0181, B:65:0x0163, B:21:0x006b, B:46:0x0100, B:48:0x0106, B:52:0x0120, B:54:0x0128, B:51:0x011d, B:38:0x00d3, B:39:0x00d6, B:40:0x00e5, B:42:0x00eb, B:44:0x00f8, B:45:0x00fc, B:26:0x0092, B:28:0x009c, B:29:0x00ab, B:31:0x00b1, B:33:0x00bc, B:34:0x00c0, B:59:0x013b), top: B:78:0x0021 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0126 -> B:46:0x0100). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0136 -> B:46:0x0100). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x016c -> B:60:0x0146). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x017c -> B:60:0x0146). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser.LIZIZ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0204 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0205  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00d1 -> B:21:0x008b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(int r21, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r22) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser.LJFF(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.util.List<X.C1841200xu7> r8, java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$combineInsert$1
            if (r0 == 0) goto L5f
            r6 = r10
            com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$combineInsert$1 r6 = (com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$combineInsert$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5f
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 1
            if (r0 == 0) goto L49
            if (r0 != r3) goto L68
            java.lang.Object r2 = r6.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r9 = r6.L$1
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r1 = r6.L$0
            com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser r1 = (com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser) r1
            kotlin.ResultKt.throwOnFailure(r5)
        L2e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r2.next()
            X.0xu7 r0 = (X.C1841200xu7) r0
            r6.L$0 = r1
            r6.L$1 = r9
            r6.L$2 = r2
            r6.label = r3
            java.lang.Object r0 = r1.LJII(r0, r9, r6)
            if (r0 != r4) goto L2e
            return r4
        L49:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L55
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L55:
            java.util.List r0 = kotlin.collections.CollectionsKt.reversed(r8)
            java.util.Iterator r2 = r0.iterator()
            r1 = r7
            goto L2e
        L5f:
            com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$combineInsert$1 r6 = new com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$combineInsert$1
            r6.<init>(r7, r10)
            goto L12
        L65:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser.LIZ(java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(X.C1841200xu7 r10, java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$replaceData$1
            if (r0 == 0) goto L5b
            r3 = r12
            com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$replaceData$1 r3 = (com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$replaceData$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5b
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r2 = r3.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r5 = 1
            if (r0 == 0) goto L3f
            if (r0 != r5) goto Lc7
            java.lang.Object r6 = r3.L$2
            X.0xma r6 = (X.AbstractC1836530xma) r6
            java.lang.Object r11 = r3.L$1
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r10 = r3.L$0
            X.0xu7 r10 = (X.C1841200xu7) r10
            kotlin.ResultKt.throwOnFailure(r2)
        L2e:
            java.util.List r2 = (java.util.List) r2
            if (r2 != 0) goto L36
        L32:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L36:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L61
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3f:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0xma r6 = r9.LJ(r10)
            if (r6 == 0) goto L32
            r6.LIZIZ = r10
            int r0 = r10.LJII
            r3.L$0 = r10
            r3.L$1 = r11
            r3.L$2 = r6
            r3.label = r5
            java.lang.Object r2 = r6.LIZLLL(r0, r3)
            if (r2 != r1) goto L2e
            return r1
        L5b:
            com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$replaceData$1 r3 = new com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser$replaceData$1
            r3.<init>(r9, r12)
            goto L12
        L61:
            int r4 = r10.LJII
            int r0 = r2.size()
            int r1 = java.lang.Math.min(r4, r0)
            r0 = 0
            java.util.List r0 = r2.subList(r0, r1)
            kotlin.jvm.internal.Ref$BooleanRef r7 = new kotlin.jvm.internal.Ref$BooleanRef
            r7.<init>()
            java.util.Iterator r8 = r0.iterator()
            r1 = 0
        L7a:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lc4
            java.lang.Object r3 = r8.next()
            int r2 = r1 + 1
            if (r1 >= 0) goto L8b
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L8b:
            boolean r0 = r6 instanceof X.InterfaceC1841840xv9
            if (r0 == 0) goto Lc2
            r0 = r6
            X.0xv9 r0 = (X.InterfaceC1841840xv9) r0
            if (r0 == 0) goto Lc2
            boolean r0 = r0.LIZ(r11)
            if (r0 != r5) goto Lc2
            int r1 = r11.indexOf(r3)
            if (r1 < 0) goto La4
            int r0 = r4 + (-1)
            if (r1 < r0) goto La6
        La4:
            r7.element = r5
        La6:
            boolean r0 = r7.element
            if (r0 == 0) goto Lc2
            int r0 = r11.size()
            if (r0 >= r4) goto Lba
            boolean r0 = r11.add(r3)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        Lb7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lba:
            int r4 = r4 - r5
            r11.remove(r4)
            r11.add(r4, r3)
            goto Lb7
        Lc2:
            r1 = r2
            goto L7a
        Lc4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser.LJIIIZ(X.0xu7, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[LOOP:0: B:15:0x0042->B:17:0x0048, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(X.C1841200xu7 r14, java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r15, kotlin.coroutines.Continuation<? super java.lang.Boolean> r16) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser.LJI(X.0xu7, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e A[LOOP:0: B:15:0x0048->B:17:0x004e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(X.C1841200xu7 r17, java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser.LJII(X.0xu7, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C1841200xu7 r24, java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser.LIZJ(X.0xu7, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0108 A[LOOP:0: B:47:0x0102->B:49:0x0108, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0126  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(int r10, int r11, java.lang.Long r12, java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r13, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>, ? extends X.AbstractC1836530xma>> r14) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser.LJIIIIZZ(int, int, java.lang.Long, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
