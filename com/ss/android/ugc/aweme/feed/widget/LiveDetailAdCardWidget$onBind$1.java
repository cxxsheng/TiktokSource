package com.ss.android.ugc.aweme.feed.widget;

import X.C931360aEd;
import X.InterfaceC921980ZzV;
import android.os.Bundle;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PreviewEnterLiveEvent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public /* synthetic */ class LiveDetailAdCardWidget$onBind$1 extends FunctionReferenceImpl implements Function1<Pair<? extends String, ? extends String>, Unit> {
    public LiveDetailAdCardWidget$onBind$1(Object obj) {
        super(1, obj, LiveDetailAdCardWidget.class, "enterRoom", "enterRoom(Lkotlin/Pair;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends String> pair) {
        invoke2((Pair<String, String>) pair);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Pair<String, String> p0) {
        String lynxButtonUrl;
        Intrinsics.checkNotNullParameter(p0, "p0");
        LiveDetailAdCardWidget liveDetailAdCardWidget = (LiveDetailAdCardWidget) this.receiver;
        liveDetailAdCardWidget.getClass();
        String first = p0.getFirst();
        String second = p0.getSecond();
        if (C931360aEd.LIZLLL(first)) {
            FeedParam feedParam = (FeedParam) liveDetailAdCardWidget.s.getValue();
            if (feedParam != null) {
                feedParam.setProductId(first);
            }
            FeedParam feedParam2 = (FeedParam) liveDetailAdCardWidget.s.getValue();
            if (feedParam2 != null) {
                feedParam2.setShouldNotShowPanel("0");
            }
            FeedParam feedParam3 = (FeedParam) liveDetailAdCardWidget.s.getValue();
            if (feedParam3 != null) {
                feedParam3.setPoiLiveParam(second);
            }
        }
        FeedParam feedParam4 = (FeedParam) liveDetailAdCardWidget.s.getValue();
        if (feedParam4 != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveDetailAdCardWidget.p);
            boolean z = false;
            if (awemeRawAdLIZIZ != null && (lynxButtonUrl = awemeRawAdLIZIZ.getLynxButtonUrl()) != null && !StringsKt__StringsKt.contains$default((CharSequence) lynxButtonUrl, (CharSequence) "live_talent_card", false, 2, (Object) null)) {
                z = true;
            }
            feedParam4.setEnterDetailFromCardClick(z);
        }
        EnterRoomManager enterRoomManager = liveDetailAdCardWidget.Eh().q;
        enterRoomManager.getClass();
        EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
        executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a0a
            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "ad processor";
            }
        });
        executeManager.LIZ(null);
        EventBusWrapper.post(new PreviewEnterLiveEvent(1));
    }
}
