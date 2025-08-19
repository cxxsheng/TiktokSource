package com.bytedance.ies.ugc.aweme.book.book.detail;

import X.C0M0H;
import X.C1075160dyZ;
import X.C19257010Fh;
import com.bytedance.ies.ugc.aweme.book.model.BookStruct;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LearningBookDetailDataExtension extends CommonDataExtension<DetailFeedParam, Aweme> implements Disposable {
    public static final C19257010Fh Companion = new Object() { // from class: X.10Fh
    };
    public static final Map<Aweme, Triple<BookStruct, String, String>> awemeToBookMap = new LinkedHashMap();
    public static final Map<Aweme, String> awemeToLogPb = new LinkedHashMap();
    public static String fromBookId = "";
    public static String fromItemId = "";
    public int bookOffset;
    public int watchOffset;
    public final /* synthetic */ C1075160dyZ $$delegate_0 = new C1075160dyZ();
    public boolean hasMore = true;
    public String watchBookId = "";
    public final Set<Aweme> requestedAwemeList = new LinkedHashSet();

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.book.book.detail.LearningBookDetailDataExtension", f = "LearningBookDetailDataExtension.kt", i = {0}, l = {BaseNotice.CREATOR}, m = "doRequest", n = {"this"}, s = {"L$0"})
    /* renamed from: com.bytedance.ies.ugc.aweme.book.book.detail.LearningBookDetailDataExtension$doRequest$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LearningBookDetailDataExtension.this.doRequest(false, this);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.$$delegate_0.dispose();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.$$delegate_0.isDisposed();
    }

    public void register(Disposable disposable) {
        this.$$delegate_0.LIZ(disposable);
    }

    public final String getWatchBookId() {
        return this.watchBookId;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore;
    }

    public static final Map<Aweme, Triple<BookStruct, String, String>> getAwemeToBookMap() {
        Companion.getClass();
        return awemeToBookMap;
    }

    public static final Map<Aweme, String> getAwemeToLogPb() {
        Companion.getClass();
        return awemeToLogPb;
    }

    public static final String getFromBookId() {
        Companion.getClass();
        return fromBookId;
    }

    public static final String getFromItemId() {
        Companion.getClass();
        return fromItemId;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZJ = true;
        return c0m0h;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        Aweme injectData = getInjectData();
        if (injectData == null) {
            return null;
        }
        return CollectionsKt__CollectionsKt.mutableListOf(injectData);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        super.onDestroy();
        dispose();
        awemeToBookMap.clear();
        awemeToLogPb.clear();
        fromBookId = "";
        fromItemId = "";
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequest(false, continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequest(true, continuation);
    }

    public final void setWatchBookId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.watchBookId = str;
    }

    public static final void setFromBookId(String str) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        fromBookId = str;
    }

    public static final void setFromItemId(String str) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        fromItemId = str;
    }

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        C1075160dyZ c1075160dyZ = this.$$delegate_0;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad A[Catch: all -> 0x0164, TryCatch #0 {all -> 0x0164, blocks: (B:30:0x0084, B:34:0x00a4, B:36:0x00ad, B:37:0x00b3, B:39:0x00b9, B:41:0x00d1, B:43:0x00d9, B:45:0x00e3, B:47:0x00ef, B:48:0x00f3, B:50:0x00fc, B:51:0x0100, B:54:0x012b, B:56:0x013e, B:57:0x0142, B:60:0x0160, B:29:0x0070), top: B:65:0x0070 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doRequest(boolean r20, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r21) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.book.book.detail.LearningBookDetailDataExtension.doRequest(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
