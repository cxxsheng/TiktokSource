package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.lunamusic;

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
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LunaMusicParseSlice implements ParserSliceFactory<DspMusicContent> {
    public static volatile LunaMusicParseSlice LIZ;

    public static LunaMusicParseSlice LJ() {
        if (LIZ == null) {
            synchronized (LunaMusicParseSlice.class) {
                if (LIZ == null) {
                    LIZ = new LunaMusicParseSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<DspMusicContent>> LIZLLL() {
        return new MonitorPipeLine<SharePackage, C579520MhP<DspMusicContent>>() { // from class: X.0MhN
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<DspMusicContent>> LIZLLL(SharePackage sharePackage, C1847130y3g shareContext) {
                SharePackage input = sharePackage;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                DspMusicContent dspMusicContentFromLunaSharePackage = DspMusicContent.Companion.fromLunaSharePackage(input);
                C579520MhP c579520MhP = new C579520MhP(dspMusicContentFromLunaSharePackage, MapsKt__MapsKt.hashMapOf(TuplesKt.to("a:invisible_app", "2")), (List) null, 12);
                Map<String, String> localExt = dspMusicContentFromLunaSharePackage.getLocalExt();
                if (localExt != null) {
                    c579520MhP.LIZJ.putAll(localExt);
                }
                Observable<C579520MhP<DspMusicContent>> observableJust = Observable.just(c579520MhP);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (!TextUtils.equals("luna_page", input.getItemType()) && !TextUtils.equals("music_card", input.getItemType())) {
            return false;
        }
        return true;
    }
}
