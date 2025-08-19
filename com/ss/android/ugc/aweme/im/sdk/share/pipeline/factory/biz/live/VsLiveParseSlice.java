package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.live;

import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VsLiveParseSlice implements ParserSliceFactory<ShareVsLiveContent> {
    public static volatile VsLiveParseSlice LIZ;

    public static VsLiveParseSlice LJ() {
        if (LIZ == null) {
            synchronized (VsLiveParseSlice.class) {
                if (LIZ == null) {
                    LIZ = new VsLiveParseSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<ShareVsLiveContent>> LIZLLL() {
        return new MonitorPipeLine<SharePackage, C579520MhP<ShareVsLiveContent>>() { // from class: X.0MhL
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<ShareVsLiveContent>> LIZLLL(SharePackage sharePackage, C1847130y3g shareContext) {
                SharePackage input = sharePackage;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                ShareVsLiveContent shareVsLiveContentFromSharePackage = ShareVsLiveContent.Companion.fromSharePackage(input);
                if (shareVsLiveContentFromSharePackage == null) {
                    Observable<C579520MhP<ShareVsLiveContent>> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }
                Observable<C579520MhP<ShareVsLiveContent>> observableJust = Observable.just(new C579520MhP(shareVsLiveContentFromSharePackage, MapsKt__MapsKt.hashMapOf(TuplesKt.to("a:invisible_app", "2")), (List) null, 12));
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("live_episode", input.getItemType());
    }
}
