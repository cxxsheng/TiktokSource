package com.ss.android.ugc.aweme.school.model;

import X.AnonymousClass0335;
import X.C0Z3G;
import X.C1080620e7N;
import X.C859430Xgo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.school.api.SchoolApi;
import com.ss.android.ugc.aweme.school.report.ReportableObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SchoolAwemeModel extends C0Z3G<Aweme, FeedSchoolResponse> {
    public boolean a;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        FeedSchoolResponse feedSchoolResponse = (FeedSchoolResponse) this.mData;
        if (feedSchoolResponse != null) {
            return feedSchoolResponse.LJJLIIIJLJLI();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        long cursor;
        Intrinsics.checkNotNullParameter(params, "params");
        this.mListQueryType = 4;
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        FeedSchoolResponse feedSchoolResponse = (FeedSchoolResponse) this.mData;
        if (feedSchoolResponse != null) {
            cursor = feedSchoolResponse.getCursor();
        } else {
            cursor = 0;
        }
        LJIIZILJ(new C859430Xgo(str, 0, PullType.LOAD_MORE, cursor, 12, 224));
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mListQueryType = 1;
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        LJIIZILJ(new C859430Xgo((String) obj, 0, PullType.REFRESH, 0L, 18, 232));
    }

    public final void LJIIZILJ(C859430Xgo feedSchoolRequest) {
        final ALambdaS493S0200000_20 aLambdaS493S0200000_20 = new ALambdaS493S0200000_20(this, feedSchoolRequest, 81);
        final ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(this, 289);
        ReportableObserver<FeedSchoolResponse> reportableObserver = new ReportableObserver<FeedSchoolResponse>(aLambdaS493S0200000_20, aLambdaS904S0100000_20) { // from class: X.0Xgq
        };
        SchoolApi schoolApi = C1080620e7N.LIZ;
        Intrinsics.checkNotNullParameter(feedSchoolRequest, "feedSchoolRequest");
        Observable<FeedSchoolResponse> observableObserveOn = C1080620e7N.LIZ.getSchoolFeedList(feedSchoolRequest.LIZ, feedSchoolRequest.LIZLLL, feedSchoolRequest.LIZJ.getType(), feedSchoolRequest.LJ, feedSchoolRequest.LIZIZ, feedSchoolRequest.LJFF, feedSchoolRequest.LJI, feedSchoolRequest.LJII).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(reportableObserver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, com.ss.android.ugc.aweme.school.model.FeedSchoolResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        long cursor;
        List<AnonymousClass0335> listLJJLIIIJLLLLLLLZ;
        FeedSchoolResponse feedSchoolResponse;
        List<AnonymousClass0335> listLJJLIIIJLLLLLLLZ2;
        List<AnonymousClass0335> listLJJLIIIJLLLLLLLZ3;
        String aid;
        String imprId;
        ?? r7 = (FeedSchoolResponse) obj;
        if (this.mListQueryType == 1) {
            if (r7 != 0 && (listLJJLIIIJLLLLLLLZ3 = r7.LJJLIIIJLLLLLLLZ()) != null) {
                int size = listLJJLIIIJLLLLLLLZ3.size();
                for (int i = 0; i < size; i++) {
                    listLJJLIIIJLLLLLLLZ3.get(i).LIZIZ(AwemeService.LJIJI().LLIIIZ(listLJJLIIIJLLLLLLLZ3.get(i).LIZ()));
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    Aweme awemeLIZ = listLJJLIIIJLLLLLLLZ3.get(i).LIZ();
                    if (awemeLIZ != null) {
                        aid = awemeLIZ.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append("26000");
                    String strRelease = StringBuilderCache.release(sb);
                    LogPbBean logPB = r7.getLogPB();
                    if (logPB == null || (imprId = logPB.getImprId()) == null) {
                        imprId = "";
                    }
                    iRequestIdServiceLJ.LIZJ(i, strRelease, imprId);
                }
            }
            this.mData = r7;
            return;
        }
        if (r7 != 0 && (listLJJLIIIJLLLLLLLZ = r7.LJJLIIIJLLLLLLLZ()) != null && (feedSchoolResponse = (FeedSchoolResponse) this.mData) != null && (listLJJLIIIJLLLLLLLZ2 = feedSchoolResponse.LJJLIIIJLLLLLLLZ()) != null) {
            listLJJLIIIJLLLLLLLZ2.addAll(listLJJLIIIJLLLLLLLZ);
        }
        FeedSchoolResponse feedSchoolResponse2 = (FeedSchoolResponse) this.mData;
        if (feedSchoolResponse2 != null) {
            if (r7 != 0) {
                cursor = r7.getCursor();
            } else {
                cursor = 0;
            }
            feedSchoolResponse2.setCursor(cursor);
        }
    }
}
