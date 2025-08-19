package com.ss.android.ugc.aweme.commerce.sdk.markanchor.anchor.impl;

import Y.AConsumerS111S0100000_24;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.IMarkAnchorService;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.net.ICommentListApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS30S0100100_1;

/* loaded from: classes18.dex */
public final class MarkAnchorServiceImpl implements IMarkAnchorService {
    public static volatile MarkAnchorServiceImpl LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(256));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MarkAnchorServiceImpl$isEnablePreload$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.markanchor.anchor.impl.MarkAnchorServiceImpl$isEnablePreload$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ecom_mark_anchor_enable_preload", 31744, true));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(161));

    public static MarkAnchorServiceImpl LJ() {
        if (LIZLLL == null) {
            synchronized (MarkAnchorServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new MarkAnchorServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    public static IMarkAnchorService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMarkAnchorService.class, false);
        if (serviceFromMap != null) {
            return (IMarkAnchorService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.markanchor.IMarkAnchorService
    public final void LIZIZ(long j) {
        ((MarkAnchorServiceImpl$preLoadMarkPageData$2$1) this.LIZJ.getValue()).remove((Object) Long.valueOf(j));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.markanchor.IMarkAnchorService
    public final void LIZ(long j) {
        Observable<String> observableObserveOn;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("MarkAnchorServiceImpl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preLoadMarkPageData isEnablePreload = ");
        sb.append(((Boolean) this.LIZIZ.getValue()).booleanValue());
        ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
        if (!((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        if (!((MarkAnchorServiceImpl$preLoadMarkPageData$2$1) this.LIZJ.getValue()).containsKey((Object) Long.valueOf(j)) && (observableObserveOn = ((ICommentListApi) this.LIZ.getValue()).queryMarkSpuHomePagePreload(j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS111S0100000_24(new ALambdaS30S0100100_1(this, j, 1), 31), new AConsumerS111S0100000_24((MarkAnchorServiceImpl$preLoadMarkPageData$5) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.markanchor.anchor.impl.MarkAnchorServiceImpl$preLoadMarkPageData$5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("MarkAnchorServiceImpl"), "preLoadMarkPageData error", null, 2, null);
                    return Unit.INSTANCE;
                }
            }, 31));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.markanchor.IMarkAnchorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.content.Context r14, java.lang.String r15, com.ss.android.ugc.aweme.feed.param.FeedParam r16, com.ss.android.ugc.aweme.feed.model.Aweme r17, final com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener r18, java.lang.String r19, java.util.Map<java.lang.String, java.lang.String> r20) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.markanchor.anchor.impl.MarkAnchorServiceImpl.LIZJ(android.content.Context, java.lang.String, com.ss.android.ugc.aweme.feed.param.FeedParam, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener, java.lang.String, java.util.Map):void");
    }
}
