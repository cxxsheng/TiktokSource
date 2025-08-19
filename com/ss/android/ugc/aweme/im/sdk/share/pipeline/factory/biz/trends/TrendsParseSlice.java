package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.trends;

import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTrendsContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TrendsParseSlice implements ParserSliceFactory<ShareTrendsContent> {
    public static volatile TrendsParseSlice LIZ;

    public static TrendsParseSlice LJ() {
        if (LIZ == null) {
            synchronized (TrendsParseSlice.class) {
                if (LIZ == null) {
                    LIZ = new TrendsParseSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<ShareTrendsContent>> LIZLLL() {
        return new MonitorPipeLine<SharePackage, C579520MhP<ShareTrendsContent>>() { // from class: X.0Mgn
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<ShareTrendsContent>> LIZLLL(SharePackage sharePackage, C1847130y3g shareContext) {
                SharePackage input = sharePackage;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                Observable<C579520MhP<ShareTrendsContent>> observableJust = Observable.just(new C579520MhP(ShareTrendsContent.Companion.fromSharePackage(input), (Map) null, (List) null, 14));
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("trends", input.getItemType());
    }
}
