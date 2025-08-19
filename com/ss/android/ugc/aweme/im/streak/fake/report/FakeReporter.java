package com.ss.android.ugc.aweme.im.streak.fake.report;

import X.C20568815Tv;
import X.C20583715Zo;
import X.C805702ya;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes38.dex */
public final class FakeReporter {
    public static final FakeReporter LIZ = new FakeReporter();
    public static final C20583715Zo LIZIZ = new CommonFakeStore<C805702ya>() { // from class: X.15Zo
        public final String LIZIZ = "im_consecutive_chat_fake_report_store";
        public final C20584015Zr LIZJ = new TypeToken<C805702ya>() { // from class: X.15Zr
        };

        @Override // com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore
        public final String LIZIZ() {
            return this.LIZIZ;
        }

        @Override // com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore
        public final TypeToken<C805702ya> LIZJ() {
            return this.LIZJ;
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FakeCleanSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FakeCleanSource[] $VALUES;
        public static final FakeCleanSource EXPIRE;
        public static final FakeCleanSource EXT;
        public static final FakeCleanSource MONITOR;
        public static final FakeCleanSource SERVER;
        public static final FakeCleanSource SETTINGS;
        public final String value;

        public static EnumEntries<FakeCleanSource> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static FakeCleanSource[] values() {
            return (FakeCleanSource[]) $VALUES.clone();
        }

        static {
            FakeCleanSource fakeCleanSource = new FakeCleanSource("MONITOR", 0, "monitor");
            MONITOR = fakeCleanSource;
            FakeCleanSource fakeCleanSource2 = new FakeCleanSource("SETTINGS", 1, "settings");
            SETTINGS = fakeCleanSource2;
            FakeCleanSource fakeCleanSource3 = new FakeCleanSource("SERVER", 2, "server");
            SERVER = fakeCleanSource3;
            FakeCleanSource fakeCleanSource4 = new FakeCleanSource("EXPIRE", 3, "expire");
            EXPIRE = fakeCleanSource4;
            FakeCleanSource fakeCleanSource5 = new FakeCleanSource("EXT", 4, "ext");
            EXT = fakeCleanSource5;
            FakeCleanSource[] fakeCleanSourceArr = {fakeCleanSource, fakeCleanSource2, fakeCleanSource3, fakeCleanSource4, fakeCleanSource5};
            $VALUES = fakeCleanSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fakeCleanSourceArr);
        }

        public static FakeCleanSource valueOf(String str) {
            return (FakeCleanSource) Enum.valueOf(FakeCleanSource.class, str);
        }

        public FakeCleanSource(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(int... r5) {
        /*
            int r4 = r5.length
            r3 = 0
            r2 = 0
        L3:
            if (r2 >= r4) goto L15
            r1 = r5[r2]
            com.ss.android.ugc.aweme.im.streak.constant.StreakState r0 = com.ss.android.ugc.aweme.im.streak.constant.StreakState.LIGHT_DOWN
            int r0 = r0.getState()
            if (r1 == r0) goto L17
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            if (r0 != 0) goto L16
        L15:
            r3 = 1
        L16:
            return r3
        L17:
            int r2 = r2 + 1
            goto L3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter.LJFF(int[]):boolean");
    }

    public static boolean LIZ(int i, Map map) {
        long jLIZ = C20568815Tv.LIZ();
        Long l = (Long) map.get(Integer.valueOf(i));
        if (l != null && l.longValue() == jLIZ) {
            return false;
        }
        map.put(Integer.valueOf(i), Long.valueOf(jLIZ));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.AbstractC20583915Zq r8, long r9, java.lang.String r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws org.json.JSONException {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportCompensateApi$1
            if (r0 == 0) goto L6f
            r4 = r12
            com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportCompensateApi$1 r4 = (com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportCompensateApi$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r6 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 1
            if (r0 == 0) goto L30
            if (r0 != r5) goto L75
            java.lang.Object r1 = r4.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r4.L$0
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            kotlin.ResultKt.throwOnFailure(r6)
        L2a:
            X.C1866710yZG.LJI(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.Integer r1 = r8.LIZ
            java.lang.String r0 = "status_code"
            r2.put(r0, r1)
            java.lang.String r1 = r8.LIZIZ
            java.lang.String r0 = "message"
            r2.put(r0, r1)
            java.lang.String r0 = "cost"
            r2.put(r0, r9)
            java.lang.String r0 = "conversation_id"
            r2.put(r0, r11)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "im_streak_fake_compensate_api_result:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.L$0 = r2
            java.lang.String r1 = "im_streak_fake_compensate_api_result"
            r4.L$1 = r1
            r4.label = r5
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZ(r0, r4)
            if (r0 != r3) goto L2a
            return r3
        L6f:
            com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportCompensateApi$1 r4 = new com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportCompensateApi$1
            r4.<init>(r7, r12)
            goto L12
        L75:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter.LIZIZ(X.15Zq, long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r9, java.util.List<X.C15NO> r10, java.util.List<X.C15NO> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws org.json.JSONException {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportCoverage$1
            if (r0 == 0) goto L90
            r4 = r12
            com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportCoverage$1 r4 = (com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportCoverage$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L90
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r6 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 1
            if (r0 == 0) goto L30
            if (r0 != r5) goto L97
            java.lang.Object r1 = r4.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r4.L$0
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            kotlin.ResultKt.throwOnFailure(r6)
        L2a:
            X.C1866710yZG.LJI(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            X.15Zb r7 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZJ(r10)
            X.15Zb r6 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZJ(r11)
            r0 = 2
            int[] r2 = new int[r0]
            int r1 = r7.a
            r0 = 0
            r2[r0] = r1
            int r0 = r6.a
            r2[r5] = r0
            boolean r0 = LJFF(r2)
            if (r0 == 0) goto L50
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L50:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "conversation_id"
            r2.put(r0, r9)
            java.lang.String r0 = "same"
            r2.put(r0, r1)
            int r1 = r7.a
            java.lang.String r0 = "server_state"
            r2.put(r0, r1)
            int r1 = r6.a
            java.lang.String r0 = "fake_state"
            r2.put(r0, r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "im_streak_fake_coverage: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.L$0 = r2
            java.lang.String r1 = "im_streak_fake_coverage"
            r4.L$1 = r1
            r4.label = r5
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZ(r0, r4)
            if (r0 != r3) goto L2a
            return r3
        L90:
            com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportCoverage$1 r4 = new com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportCoverage$1
            r4.<init>(r8, r12)
            goto L12
        L97:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter.LIZJ(java.lang.String, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r22, java.util.List<X.C15NO> r23, java.util.List<X.C15NO> r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter.LJ(java.lang.String, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0140 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(java.lang.String r17, boolean r18, int r19, int r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter.LJI(java.lang.String, boolean, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String r8, com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter.FakeCleanSource r9, long r10, int r12, int r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws org.json.JSONException {
        /*
            r7 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportFakeClean$1
            if (r0 == 0) goto L85
            r4 = r14
            com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportFakeClean$1 r4 = (com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportFakeClean$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L85
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r6 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 1
            if (r0 == 0) goto L30
            if (r0 != r5) goto L8b
            java.lang.Object r1 = r4.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r4.L$0
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            kotlin.ResultKt.throwOnFailure(r6)
        L2a:
            X.C1866710yZG.LJI(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            r0 = 2
            int[] r1 = new int[r0]
            r0 = 0
            r1[r0] = r12
            r1[r5] = r13
            boolean r0 = LJFF(r1)
            if (r0 == 0) goto L44
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L44:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "source"
            java.lang.String r0 = r9.getValue()
            r2.put(r1, r0)
            java.lang.String r0 = "duration"
            r2.put(r0, r10)
            java.lang.String r0 = "conversation_id"
            r2.put(r0, r8)
            java.lang.String r0 = "server_state"
            r2.put(r0, r12)
            java.lang.String r0 = "fake_state"
            r2.put(r0, r13)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "im_streak_fake_clean:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.L$0 = r2
            java.lang.String r1 = "im_streak_fake_clean"
            r4.L$1 = r1
            r4.label = r5
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZ(r0, r4)
            if (r0 != r3) goto L2a
            return r3
        L85:
            com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportFakeClean$1 r4 = new com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$reportFakeClean$1
            r4.<init>(r7, r14)
            goto L12
        L8b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter.LIZLLL(java.lang.String, com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$FakeCleanSource, long, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
