package com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension;

import X.C19O7;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes40.dex */
public final class DrawAdV2ShoppingDataExtension extends AbsDrawAdV2DataExtension {
    public static final C19O7 Companion = new Object() { // from class: X.19O7
    };
    public final AtomicInteger brushTimes = new AtomicInteger(0);

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.DrawAdV2ShoppingDataExtension", f = "DrawAdV2ShoppingDataExtension.kt", i = {0, 0, 0, 0, 0}, l = {26}, m = "requestAweme", n = {"this", "isLoadMore", "pullType", "preSendCount", "beginRequestTime"}, s = {"L$0", "Z$0", "I$0", "I$1", "J$0"})
    /* renamed from: com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.DrawAdV2ShoppingDataExtension$requestAweme$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public long J$0;
        public Object L$0;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DrawAdV2ShoppingDataExtension.this.requestAweme(false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01aa  */
    @Override // com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object requestAweme(boolean r25, kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.DrawAdV2ShoppingDataExtension.requestAweme(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
