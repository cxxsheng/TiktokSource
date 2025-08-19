package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.C1036190cxi;
import X.C21577819Px;
import X.C2195508cA;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedBottomPoiCommentModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomPoiCommentModule";
    }

    public FeedBottomPoiCommentModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C2195508cA();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LIZLLL;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (PoiServiceImpl.LLJJJJLIIL().LJJIZ(aweme, eventType)) {
            PoiStruct poiStruct = aweme.getPoiStruct();
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            if (!C1036190cxi.LIZIZ(str)) {
                return 0;
            }
            return 8;
        }
        return 8;
    }
}
