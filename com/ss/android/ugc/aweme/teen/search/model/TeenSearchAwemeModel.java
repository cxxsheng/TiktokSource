package com.ss.android.ugc.aweme.teen.search.model;

import X.AbstractC1313310kAg;
import X.C01NW;
import X.C10K4;
import X.C1313320kAh;
import X.C821360W3v;
import Y.AActionS589S0100000_28;
import Y.AConsumerS115S0100000_28;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.search.api.TeenSearchApi;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS3S0310100_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes22.dex */
public final class TeenSearchAwemeModel extends AbstractC1313310kAg<Aweme, TeenSearchMix> {
    public final int e = 10;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        TeenSearchMix teenSearchMix = (TeenSearchMix) this.mData;
        if (teenSearchMix != null) {
            return teenSearchMix.getHasMore();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        HashMap<String, String> map;
        long cursor;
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
        C1313320kAh c1313320kAh = new C1313320kAh(teenSearchRequestParam);
        if (isDataEmpty()) {
            cursor = 0;
        } else {
            cursor = ((TeenSearchMix) this.mData).getCursor();
        }
        c1313320kAh.LIZIZ = cursor;
        String str = this.d;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1313320kAh.LJI = str;
        String strLJJLIIIJLJLI = ((TeenSearchMix) this.mData).LJJLIIIJLJLI();
        Intrinsics.checkNotNullParameter(strLJJLIIIJLJLI, "<set-?>");
        c1313320kAh.LJIIIIZZ = strLJJLIIIJLJLI;
        c1313320kAh.LJFF = 1;
        c1313320kAh.LJII = 2;
        LJIJJ(c1313320kAh, map, true);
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
        C1313320kAh c1313320kAh = new C1313320kAh(teenSearchRequestParam);
        c1313320kAh.LIZIZ = 0L;
        c1313320kAh.LJI = "";
        c1313320kAh.LJFF = 0;
        if (!this.c) {
            i = 1;
        }
        c1313320kAh.LJIIIZ = i;
        LJIJJ(c1313320kAh, map, false);
        this.c = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchApiResult, com.ss.android.ugc.aweme.teen.search.model.TeenSearchMix] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<Aweme> awemeList;
        ?? r10 = (TeenSearchMix) obj;
        LJIILIIL(r10);
        if (r10 != 0) {
            awemeList = r10.getAwemeList();
        } else {
            awemeList = null;
        }
        boolean z = false;
        List<Aweme> listLIZ = C01NW.LIZ(awemeList, false);
        if (r10 != 0 && !listLIZ.isEmpty()) {
            ArrayList arrayList = new ArrayList(listLIZ.size());
            int i = 0;
            for (Object obj2 : listLIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj2;
                aweme.setRequestId(this.d);
                aweme.setAwemePosition(i);
                arrayList.add(aweme);
                i = i2;
            }
            C821360W3v.LIZ("search_video_tab", listLIZ);
            r10.setAwemeList(arrayList);
            int i3 = this.mListQueryType;
            if (i3 != 1) {
                if (i3 == 4) {
                    if (!arrayList.isEmpty()) {
                        ((ArrayList) this.b).addAll(arrayList);
                    }
                    TeenSearchMix teenSearchMix = (TeenSearchMix) this.mData;
                    if (r10.getHasMore() && ((TeenSearchMix) this.mData).getHasMore()) {
                        z = true;
                    }
                    teenSearchMix.setHasMore(z);
                    ((TeenSearchMix) this.mData).setCursor(r10.getCursor());
                    return;
                }
                return;
            }
            this.mData = r10;
            LJIILL(arrayList);
            return;
        }
        if (this.mListQueryType == 1) {
            this.mData = r10;
            LJIIJJI();
        }
        T t2 = this.mData;
        if (t2 != 0) {
            ((TeenSearchMix) t2).setHasMore(false);
        }
    }

    public final void LJIJJ(C1313320kAh c1313320kAh, HashMap<String, String> map, boolean z) {
        String strRelease;
        String strRelease2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (StringsKt__StringsJVMKt.endsWith$default(c1313320kAh.LJ, "teenager", false, 2, null)) {
            strRelease = c1313320kAh.LJ;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1313320kAh.LJ);
            sb.append("_teenager");
            strRelease = StringBuilderCache.release(sb);
        }
        TeenSearchApi.ITeenSearchApi iTeenSearchApiLIZ = TeenSearchApi.LIZ();
        String keyword = c1313320kAh.LIZ.getKeyword();
        long j = c1313320kAh.LIZIZ;
        int i = this.e;
        String str = c1313320kAh.LIZJ;
        String str2 = c1313320kAh.LIZLLL;
        int i2 = c1313320kAh.LJFF;
        String str3 = c1313320kAh.LJI;
        int i3 = c1313320kAh.LJII;
        String enterMethod = c1313320kAh.LIZ.getEnterMethod();
        String str4 = c1313320kAh.LJIIIIZZ;
        int[] iArrLIZ = C10K4.LIZ(100);
        String strRelease3 = "";
        if (iArrLIZ == null) {
            strRelease2 = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iArrLIZ[0]);
            sb2.append('_');
            sb2.append(iArrLIZ[1]);
            strRelease2 = StringBuilderCache.release(sb2);
        }
        int[] iArrLIZ2 = C10K4.LIZ(201);
        if (iArrLIZ2 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(iArrLIZ2[0]);
            sb3.append('_');
            sb3.append(iArrLIZ2[1]);
            strRelease3 = StringBuilderCache.release(sb3);
        }
        this.a = iTeenSearchApiLIZ.requestSearchVideoList(keyword, j, i, str, str2, strRelease, i2, 0, str3, 0, i3, 0, 0, enterMethod, str4, strRelease2, strRelease3, c1313320kAh.LJIIIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS589S0100000_28(this, 7)).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS3S0310100_28(this, (TeenSearchAwemeModel) z, (boolean) c1313320kAh, (C1313320kAh) jCurrentTimeMillis, (long) map, (HashMap<String, String>) 2), 126), new AConsumerS115S0100000_28((Function1) new ALambdaS3S0310100_28(this, (TeenSearchAwemeModel) z, (boolean) c1313320kAh, (C1313320kAh) jCurrentTimeMillis, (long) map, (HashMap<String, String>) 3), 126));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIZILJ(com.ss.android.ugc.aweme.teen.search.model.TeenSearchAwemeModel r8, X.C1313320kAh r9, com.ss.android.ugc.aweme.teen.search.model.TeenSearchMix r10, java.lang.Throwable r11, long r12, java.util.HashMap r14, int r15) {
        /*
            r0 = r15 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r10 = r1
        L6:
            r0 = r15 & 4
            if (r0 != 0) goto Lb
            r1 = r11
        Lb:
            r8.getClass()
            if (r1 != 0) goto L16
            r6 = 1
        L11:
            java.lang.String r3 = "1"
            if (r10 == 0) goto L18
            goto L1a
        L16:
            r6 = 0
            goto L11
        L18:
            r0 = 1
            goto L24
        L1a:
            java.util.List r0 = r10.getAwemeList()     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto L18
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Exception -> L8f
        L24:
            r5 = r0 ^ 1
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()     // Catch: java.lang.Exception -> L8f
            java.lang.String r7 = "log_pb"
            X.0Ycn r2 = X.C1972707hK.LIZ     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = r8.d     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = r2.LIZIZ(r0)     // Catch: java.lang.Exception -> L8f
            r4.appendParam(r7, r0)     // Catch: java.lang.Exception -> L8f
            java.lang.String r2 = "impr_id"
            java.lang.String r0 = r8.d     // Catch: java.lang.Exception -> L8f
            r4.appendParam(r2, r0)     // Catch: java.lang.Exception -> L8f
            java.lang.String r2 = "search_keyword"
            com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam r0 = r9.LIZ     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = r0.getKeyword()     // Catch: java.lang.Exception -> L8f
            r4.appendParam(r2, r0)     // Catch: java.lang.Exception -> L8f
            java.lang.String r2 = "enter_method"
            com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam r0 = r9.LIZ     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = r0.getEnterMethod()     // Catch: java.lang.Exception -> L8f
            r4.appendParam(r2, r0)     // Catch: java.lang.Exception -> L8f
            java.lang.String r2 = "search_type"
            java.lang.String r0 = "video"
            r4.appendParam(r2, r0)     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = "duration"
            r4.appendParam(r0, r12)     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = "is_success"
            r4.appendParam(r0, r6)     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = "if_any_search_result"
            r4.appendParam(r0, r5)     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = "is_teen_mode"
            r4.appendParam(r0, r3)     // Catch: java.lang.Exception -> L8f
            r4.appendParam(r14)     // Catch: java.lang.Exception -> L8f
            java.util.Map r5 = r4.builder()     // Catch: java.lang.Exception -> L8f
            java.lang.String r4 = "search"
            java.lang.String r6 = "com.ss.android.ugc.aweme.teen.search.model.TeenSearchAwemeModel"
            java.lang.String r7 = "com.ss.android.ugc.aweme.teen.search.model.TeenSearchAwemeModel"
            java.lang.String r8 = "mobSearch"
            java.lang.String r9 = "(Lcom/ss/android/ugc/aweme/teen/search/model/TeenSearchRealRequestParam;Lcom/ss/android/ugc/aweme/teen/search/model/TeenSearchMix;Ljava/lang/Throwable;JLjava/util/HashMap;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L8f
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.exceptions.ApiException     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r1     // Catch: java.lang.Exception -> L8f
            r1.getErrorCode()     // Catch: java.lang.Exception -> L8f
            return
        L8f:
            r4 = move-exception
            java.lang.String r2 = "c.s.a.u.aw.te.sea.mo.tee82"
            java.lang.String r1 = "msea"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r2, r1, r0, r3)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.model.TeenSearchAwemeModel.LJIIZILJ(com.ss.android.ugc.aweme.teen.search.model.TeenSearchAwemeModel, X.0kAh, com.ss.android.ugc.aweme.teen.search.model.TeenSearchMix, java.lang.Throwable, long, java.util.HashMap, int):void");
    }
}
