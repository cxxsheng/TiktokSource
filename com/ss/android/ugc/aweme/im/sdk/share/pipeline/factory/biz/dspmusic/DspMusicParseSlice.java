package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.dspmusic;

import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DspMusicParseSlice implements ParserSliceFactory<DspMusicContent> {
    public static volatile DspMusicParseSlice LIZ;

    public static DspMusicParseSlice LJ() {
        if (LIZ == null) {
            synchronized (DspMusicParseSlice.class) {
                if (LIZ == null) {
                    LIZ = new DspMusicParseSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<DspMusicContent>> LIZLLL() {
        return new MonitorPipeLine<SharePackage, C579520MhP<DspMusicContent>>() { // from class: X.0MhM
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<DspMusicContent>> LIZLLL(SharePackage sharePackage, C1847130y3g shareContext) {
                SharePackage input = sharePackage;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                Observable<C579520MhP<DspMusicContent>> observableJust = Observable.just(new C579520MhP(DspMusicContent.Companion.fromSharePackage(input), MapsKt__MapsKt.hashMapOf(TuplesKt.to("a:invisible_app", "2")), (List) null, 12));
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("dsp_music", input.getItemType());
    }
}
