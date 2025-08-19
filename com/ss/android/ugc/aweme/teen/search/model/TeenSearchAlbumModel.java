package com.ss.android.ugc.aweme.teen.search.model;

import X.AbstractC1313310kAg;
import X.C1300240jpb;
import X.C1313330kAi;
import X.C1972707hK;
import Y.AActionS589S0100000_28;
import Y.AConsumerS115S0100000_28;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.teen.search.api.TeenSearchApi;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS3S0310100_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSearchAlbumModel extends AbstractC1313310kAg<TeenSearchAlbumPair, TeenSearchAlbumResponse> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        TeenSearchAlbumResponse teenSearchAlbumResponse = (TeenSearchAlbumResponse) this.mData;
        if (teenSearchAlbumResponse != null) {
            return teenSearchAlbumResponse.getHasMore();
        }
        return false;
    }

    public TeenSearchAlbumModel(C1300240jpb albumViewModel) {
        Intrinsics.checkNotNullParameter(albumViewModel, "albumViewModel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        HashMap<String, String> map;
        int cursor;
        TeenSearchAlbumResponse teenSearchAlbumResponse;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.a != null) {
            return;
        }
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam");
        TeenSearchRequestParam teenSearchRequestParam = (TeenSearchRequestParam) obj;
        Object obj2 = params[2];
        if (!(obj2 instanceof HashMap) || (map = (HashMap) obj2) == null) {
            map = new HashMap<>();
        }
        C1313330kAi c1313330kAi = new C1313330kAi(teenSearchRequestParam);
        if (!isDataEmpty() && (teenSearchAlbumResponse = (TeenSearchAlbumResponse) this.mData) != null) {
            cursor = teenSearchAlbumResponse.getCursor();
        } else {
            cursor = 0;
        }
        c1313330kAi.LIZIZ = cursor;
        String str = this.d;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1313330kAi.LIZLLL = str;
        c1313330kAi.LJ = 2;
        LJIJJ(c1313330kAi, map, true);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(params, "params");
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = "";
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam");
        TeenSearchRequestParam teenSearchRequestParam = (TeenSearchRequestParam) obj;
        int i = 2;
        Object obj2 = params[2];
        if (!(obj2 instanceof HashMap) || (map = (HashMap) obj2) == null) {
            map = new HashMap<>();
        }
        C1313330kAi c1313330kAi = new C1313330kAi(teenSearchRequestParam);
        c1313330kAi.LIZIZ = 0;
        c1313330kAi.LIZLLL = "";
        if (!this.c) {
            i = 1;
        }
        c1313330kAi.LJ = i;
        LJIJJ(c1313330kAi, map, false);
        this.c = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchApiResult, com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(java.lang.Object r11) {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse r11 = (com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse) r11
            r10.LJIILIIL(r11)
            r9 = 1
            r2 = 0
            if (r11 == 0) goto Lcb
            java.util.List r0 = r11.getSearchAlbumList()
            if (r0 == 0) goto L4e
            boolean r0 = r0.isEmpty()
            if (r0 != r9) goto L4e
            int r0 = r10.mListQueryType
            if (r0 != r9) goto L53
            r11.setHasMore(r2)
            java.util.List r1 = r11.getBackupAlbumList()
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L2f:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r5 = r1.next()
            com.ss.android.ugc.aweme.teen.TeenAlbumInfo r5 = (com.ss.android.ugc.aweme.teen.TeenAlbumInfo) r5
            com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumPair r4 = new com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumPair
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.String r7 = r11.getSearchId()
            r8 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            r3.add(r4)
            goto L2f
        L4e:
            java.util.List r3 = r11.getSearchAlbumList()
            goto L56
        L53:
            r3 = 0
            if (r11 == 0) goto Lcb
        L56:
            if (r3 == 0) goto Lcb
        L58:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto Lcb
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r3.iterator()
            r3 = 0
        L68:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r2 = r4.next()
            int r1 = r3 + 1
            if (r3 >= 0) goto L79
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L79:
            com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumPair r2 = (com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumPair) r2
            if (r2 == 0) goto L87
            java.lang.String r0 = r11.getSearchId()
            r2.setSearchId(r0)
            r5.add(r2)
        L87:
            r3 = r1
            goto L68
        L89:
            r11.setSearchAlbumList(r5)
            int r1 = r10.mListQueryType
            if (r1 == r9) goto Lc5
            r0 = 4
            if (r1 != r0) goto Ldd
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto La0
            java.util.List<T> r0 = r10.b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r5)
        La0:
            T r1 = r10.mData
            com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse r1 = (com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse) r1
            boolean r0 = r11.getHasMore()
            if (r0 == 0) goto Lc3
            T r0 = r10.mData
            com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse r0 = (com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse) r0
            boolean r0 = r0.getHasMore()
            if (r0 == 0) goto Lc3
        Lb4:
            r1.setHasMore(r9)
            T r1 = r10.mData
            com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse r1 = (com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse) r1
            int r0 = r11.getCursor()
            r1.setCursor(r0)
            return
        Lc3:
            r9 = 0
            goto Lb4
        Lc5:
            r10.mData = r11
            r10.LJIILL(r5)
            return
        Lcb:
            int r0 = r10.mListQueryType
            if (r0 != r9) goto Ld4
            r10.mData = r11
            r10.LJIIJJI()
        Ld4:
            T r0 = r10.mData
            if (r0 == 0) goto Ldd
            com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse r0 = (com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse) r0
            r0.setHasMore(r2)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumModel.handleData(java.lang.Object):void");
    }

    public final void LJIJJ(C1313330kAi c1313330kAi, HashMap<String, String> map, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = TeenSearchApi.LIZ().requestSearchAlbumList(c1313330kAi.LIZ.getKeyword(), c1313330kAi.LIZIZ, c1313330kAi.LIZJ, c1313330kAi.LIZLLL, c1313330kAi.LJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS589S0100000_28(this, 6)).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS3S0310100_28(this, (TeenSearchAlbumModel) z, (boolean) c1313330kAi, (C1313330kAi) jCurrentTimeMillis, (long) map, (HashMap<String, String>) 0), 125), new AConsumerS115S0100000_28((Function1) new ALambdaS3S0310100_28(this, (TeenSearchAlbumModel) z, (boolean) c1313330kAi, (C1313330kAi) jCurrentTimeMillis, (long) map, (HashMap<String, String>) 1), 125));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public static void LJIIZILJ(TeenSearchAlbumModel teenSearchAlbumModel, C1313330kAi c1313330kAi, TeenSearchAlbumResponse teenSearchAlbumResponse, Throwable th, long j, HashMap map, int i) {
        int i2;
        Throwable th2 = null;
        if ((i & 2) != 0) {
            teenSearchAlbumResponse = null;
        }
        if ((i & 4) == 0) {
            th2 = th;
        }
        teenSearchAlbumModel.getClass();
        ?? IfAnySearchResult = 0;
        if (th2 == null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (teenSearchAlbumResponse != null) {
            try {
                IfAnySearchResult = teenSearchAlbumResponse.ifAnySearchResult();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.mo.tee56", "msea", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        ?? NewBuilder = EventMapBuilder.newBuilder();
        NewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(teenSearchAlbumModel.d));
        NewBuilder.appendParam("impr_id", teenSearchAlbumModel.d);
        NewBuilder.appendParam("search_keyword", c1313330kAi.LIZ.getKeyword());
        NewBuilder.appendParam("enter_method", c1313330kAi.LIZ.getEnterMethod());
        NewBuilder.appendParam("search_type", "compilation");
        NewBuilder.appendParam("duration", j);
        NewBuilder.appendParam("is_success", i2);
        NewBuilder.appendParam("if_any_search_result", IfAnySearchResult);
        NewBuilder.appendParam(map);
        NewBuilder.appendParam("is_teen_mode", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search", NewBuilder.builder(), "com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumModel", "com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumModel", "mobSearch", "(Lcom/ss/android/ugc/aweme/teen/search/model/TeenSearchAlbumRequestParam;Lcom/ss/android/ugc/aweme/teen/search/model/TeenSearchAlbumResponse;Ljava/lang/Throwable;JLjava/util/HashMap;)V", "0");
        if (th2 instanceof ApiException) {
            ((ApiException) th2).getErrorCode();
        }
    }
}
