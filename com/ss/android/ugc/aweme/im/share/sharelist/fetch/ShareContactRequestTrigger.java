package com.ss.android.ugc.aweme.im.share.sharelist.fetch;

import X.C1856690yJ6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes31.dex */
public final class ShareContactRequestTrigger {
    public static final ShareContactRequestTrigger LIZ = new ShareContactRequestTrigger();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes30.dex */
    public static final class TriggerSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TriggerSource[] $VALUES;
        public static final TriggerSource ColdUp;
        public static final TriggerSource Login;
        public static final TriggerSource Retry;
        public static final TriggerSource ShareAction;
        public final String scene;

        public static EnumEntries<TriggerSource> getEntries() {
            return $ENTRIES;
        }

        public final String getScene() {
            return this.scene;
        }

        public static TriggerSource[] values() {
            return (TriggerSource[]) $VALUES.clone();
        }

        static {
            TriggerSource triggerSource = new TriggerSource("ColdUp", 0, "coldup");
            ColdUp = triggerSource;
            TriggerSource triggerSource2 = new TriggerSource("Login", 1, "new_account");
            Login = triggerSource2;
            TriggerSource triggerSource3 = new TriggerSource("ShareAction", 2, "polling");
            ShareAction = triggerSource3;
            TriggerSource triggerSource4 = new TriggerSource("Retry", 3, "retry");
            Retry = triggerSource4;
            TriggerSource[] triggerSourceArr = {triggerSource, triggerSource2, triggerSource3, triggerSource4};
            $VALUES = triggerSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(triggerSourceArr);
        }

        public static TriggerSource valueOf(String str) {
            return (TriggerSource) Enum.valueOf(TriggerSource.class, str);
        }

        public TriggerSource(String str, int i, String str2) {
            this.scene = str2;
        }
    }

    public static void LIZJ(TriggerSource triggerSource) {
        C1856690yJ6.LIZLLL(new ShareContactRequestTrigger$tryRefreshRelationList$1(triggerSource, null, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x007f -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.im.share.sharelist.fetch.GetShareListResponse r11, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger$getRetryList$1
            if (r0 == 0) goto L99
            r6 = r12
            com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger$getRetryList$1 r6 = (com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger$getRetryList$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L99
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r0 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r5 = 1
            if (r1 == 0) goto L84
            if (r1 != r5) goto Lcb
            java.lang.Object r3 = r6.L$3
            java.lang.Object r8 = r6.L$2
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r4 = r6.L$1
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Object r11 = r6.L$0
            com.ss.android.ugc.aweme.im.share.sharelist.fetch.GetShareListResponse r11 = (com.ss.android.ugc.aweme.im.share.sharelist.fetch.GetShareListResponse) r11
            kotlin.ResultKt.throwOnFailure(r0)
        L31:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3c
            r4.add(r3)
        L3c:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r3 = r8.next()
            r9 = r3
            X.0yIq r9 = (X.C1856530yIq) r9
            java.lang.Boolean r0 = r9.LIZIZ()
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 == 0) goto L3c
            java.util.Map r1 = r11.LJJLJLI()
            if (r1 == 0) goto L82
            java.lang.String r0 = r9.LIZLLL()
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareSourceAttr r0 = (com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareSourceAttr) r0
            if (r0 == 0) goto L82
            java.lang.Boolean r0 = r0.LIZ()
        L69:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger r0 = com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger.LIZ
            r6.L$0 = r11
            r6.L$1 = r4
            r6.L$2 = r8
            r6.L$3 = r3
            r6.label = r5
            java.lang.Object r0 = r0.LIZ(r11, r9, r6)
            if (r0 != r7) goto L31
            return r7
        L82:
            r0 = r2
            goto L69
        L84:
            kotlin.ResultKt.throwOnFailure(r0)
            if (r11 == 0) goto Ld3
            java.util.List r0 = r11.LJJLJ()
            if (r0 == 0) goto Ld3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r8 = r0.iterator()
            goto L3c
        L99:
            com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger$getRetryList$1 r6 = new com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger$getRetryList$1
            r6.<init>(r10, r12)
            goto L12
        La0:
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto Ld3
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r4.iterator()
        Lb3:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Ld3
            java.lang.Object r0 = r1.next()
            X.0yIq r0 = (X.C1856530yIq) r0
            java.lang.String r0 = r0.LIZLLL()
            if (r0 != 0) goto Lc7
            java.lang.String r0 = ""
        Lc7:
            r2.add(r0)
            goto Lb3
        Lcb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Ld3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger.LIZIZ(com.ss.android.ugc.aweme.im.share.sharelist.fetch.GetShareListResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.im.share.sharelist.fetch.GetShareListResponse r13, X.C1856530yIq r14, kotlin.coroutines.Continuation<? super java.lang.Boolean> r15) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger.LIZ(com.ss.android.ugc.aweme.im.share.sharelist.fetch.GetShareListResponse, X.0yIq, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
