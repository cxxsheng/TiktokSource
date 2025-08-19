package com.bytedance.ies.ugc.aweme.photos.detail.flow.repo;

import X.C1068860doP;
import X.C1072310dty;
import X.C1664970tJs;
import X.C1972707hK;
import X.InterfaceC1072220dtp;
import X.InterfaceC1075020dyL;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.FlowDataResponse;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class FlowDataRepository {
    public final C1068860doP LIZ;
    public final Context LIZIZ;
    public final Aweme LIZJ;
    public final int LIZLLL;
    public final Function1<Aweme, Boolean> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public final void LIZIZ(Function1<? super InterfaceC1075020dyL, Unit> function1) {
        Iterator it = ((List) this.LJII.getValue()).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public final List<InterfaceC1072220dtp> LIZ(FlowDataResponse flowDataResponse) {
        Aweme awemeLLIIIZ;
        int position;
        List<Aweme> feedList = flowDataResponse.getFeedList();
        if (feedList == null) {
            return null;
        }
        LIZIZ(new ALambdaS908S0100000_24(flowDataResponse, 92));
        ArrayList arrayList = new ArrayList();
        String requestId = flowDataResponse.getRequestId();
        int i = 0;
        for (Object obj : feedList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme = (Aweme) obj;
            aweme.setRequestId(requestId);
            String aid = aweme.getAid();
            if (aid != null && !StringsKt__StringsKt.isBlank(aid) && this.LJ.invoke(aweme).booleanValue() && (awemeLLIIIZ = ((IAwemeService) this.LJFF.getValue()).LLIIIZ(aweme)) != null) {
                PhotosService.LIZIZ.LJJIIJZLJL(this.LIZIZ, awemeLLIIIZ);
                C1072310dty c1072310dty = new C1072310dty(awemeLLIIIZ);
                if (Intrinsics.areEqual(awemeLLIIIZ.getAid(), this.LIZJ.getAid())) {
                    position = this.LIZ.LIZ.getPosition();
                } else {
                    position = 0;
                }
                c1072310dty.LIZLLL = position;
                c1072310dty.LJ = !C1664970tJs.LIZ(awemeLLIIIZ);
                Intrinsics.areEqual(aid, this.LIZJ.getAid());
                LIZIZ(new ALambdaS497S0200000_24(flowDataResponse, c1072310dty, 5));
                arrayList.add(c1072310dty);
                if (!StringsKt__StringsKt.isBlank(requestId)) {
                    IRequestIdService iRequestIdService = (IRequestIdService) this.LJI.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aid);
                    sb.append(this.LIZLLL);
                    iRequestIdService.LIZJ(i, StringBuilderCache.release(sb), requestId);
                }
            }
            i = i2;
        }
        C1972707hK.LIZ.LJII(flowDataResponse.getLogPb(), requestId);
        return arrayList;
    }

    public FlowDataRepository(C1068860doP pageData, Context context) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = pageData;
        this.LIZIZ = context;
        this.LIZJ = pageData.LIZIZ;
        this.LIZLLL = pageData.LIZ.getPageType();
        this.LJ = AFLambdaS353S0000000_1.get$arr$(35);
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(30));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(37));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 164));
    }
}
