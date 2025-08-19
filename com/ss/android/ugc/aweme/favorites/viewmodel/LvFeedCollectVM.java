package com.ss.android.ugc.aweme.favorites.viewmodel;

import X.C1030960cpH;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;

/* loaded from: classes33.dex */
public final class LvFeedCollectVM extends ViewModel {
    public ArrayList<C1030960cpH> a;
    public final ArrayList<Aweme> b;
    public long c;
    public boolean d;
    public boolean e;

    public LvFeedCollectVM() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new instance LvFeedCollectVM: ");
        sb.append(hashCode());
        Log.i("LvFeedCollectVM", StringBuilderCache.release(sb));
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
        new QLiveData();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
        this.b.clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear LvFeedCollectVM instance: ");
        sb.append(hashCode());
        Log.i("LvFeedCollectVM", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Yk1(java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r14) {
        /*
            r11 = this;
            r3 = r14
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM$loadMore$1
            if (r0 == 0) goto L69
            r10 = r3
            com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM$loadMore$1 r10 = (com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM$loadMore$1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L69
            int r2 = r2 - r1
            r10.label = r2
        L13:
            java.lang.Object r6 = r10.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r3 = 1
            if (r0 == 0) goto L4f
            if (r0 != r3) goto Ld5
            java.lang.Object r7 = r10.L$0
            com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM r7 = (com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM) r7
            kotlin.ResultKt.throwOnFailure(r6)
        L27:
            X.10xk r6 = (X.C19458110xk) r6
            java.util.ArrayList r0 = r6.LJ()
            if (r0 == 0) goto L4d
            java.util.Iterator r2 = r0.iterator()
        L33:
            r5 = 0
            if (r2 == 0) goto L6f
            boolean r0 = r2.hasNext()
            if (r0 != r3) goto L6f
            java.lang.Object r0 = r2.next()
            X.0cpH r0 = (X.C1030960cpH) r0
            int r1 = r0.LIZJ()
            r0 = 2
            if (r1 != r0) goto L33
            r2.remove()
            goto L33
        L4d:
            r2 = 0
            goto L33
        L4f:
            kotlin.ResultKt.throwOnFailure(r6)
            com.ss.android.ugc.aweme.favorites.api.MediumApi$MediumDataApi r0 = com.ss.android.ugc.aweme.favorites.api.MediumApi.LIZ
            long r7 = r11.c
            r10.L$0 = r11
            r10.label = r3
            com.ss.android.ugc.aweme.favorites.api.MediumApi$MediumDataApi r4 = com.ss.android.ugc.aweme.favorites.api.MediumApi.LIZ
            r9 = 10
            r6 = r13
            r5 = r12
            java.lang.Object r6 = r4.getMediumFeedList(r5, r6, r7, r9, r10)
            if (r6 != r1) goto L67
            return r1
        L67:
            r7 = r11
            goto L27
        L69:
            com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM$loadMore$1 r10 = new com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM$loadMore$1
            r10.<init>(r11, r3)
            goto L13
        L6f:
            java.util.ArrayList<X.0cpH> r1 = r7.a
            java.util.ArrayList r0 = r6.LJ()
            if (r0 != 0) goto L7b
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L7b:
            r1.addAll(r0)
            java.util.ArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r8 = r7.b
            java.util.List r1 = r6.LIZ()
            if (r1 == 0) goto La6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r4 = r1.iterator()
        L8f:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Laa
            java.lang.Object r2 = r4.next()
            r1 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            boolean r1 = r1.isCopyRightLongVideo()
            if (r1 == 0) goto L8f
            r0.add(r2)
            goto L8f
        La6:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        Laa:
            r8.addAll(r0)
            java.lang.Long r0 = r6.LIZIZ()
            if (r0 == 0) goto Ld2
            long r0 = r0.longValue()
        Lb7:
            r7.c = r0
            java.lang.Boolean r0 = r6.LIZJ()
            if (r0 == 0) goto Lc3
            boolean r5 = r0.booleanValue()
        Lc3:
            r7.d = r5
            r7.e = r3
            java.util.List r0 = r6.LIZ()
            if (r0 != 0) goto Ld1
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        Ld1:
            return r0
        Ld2:
            r0 = 0
            goto Lb7
        Ld5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM.Yk1(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
