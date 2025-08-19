package kotlin.jvm.internal;

import X.C191S;
import X.C191X;
import X.C191Y;
import X.C19UQ;
import android.view.ViewGroup;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.video.VideoController;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AdPTYFeedComponent;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.related.ChapterListAdapter;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaAsyncPresenter;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ttvideoengine.TTVideoEngine;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes40.dex */
public class ALambdaS131S0201000_44 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS131S0201000_44 aLambdaS131S0201000_44) {
        ((VideoController) aLambdaS131S0201000_44.l1).onLoadStateChangedMainThread((TTVideoEngine) aLambdaS131S0201000_44.l0, aLambdaS131S0201000_44.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS131S0201000_44 aLambdaS131S0201000_44) {
        ((ChapterListAdapter) aLambdaS131S0201000_44.l1).LLLLIL(aLambdaS131S0201000_44.i2, (C19UQ) aLambdaS131S0201000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS131S0201000_44 aLambdaS131S0201000_44) {
        ((ChapterListAdapter) aLambdaS131S0201000_44.l1).LLLLIL(aLambdaS131S0201000_44.i2, (C19UQ) aLambdaS131S0201000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS131S0201000_44 aLambdaS131S0201000_44) {
        SHLogger sHLogger = SHLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playAnimation End，index: ");
        sb.append(aLambdaS131S0201000_44.i2);
        sb.append(", to: ");
        sb.append(aLambdaS131S0201000_44.l0);
        sHLogger.alogI(StringBuilderCache.release(sb));
        ((SHComponent) aLambdaS131S0201000_44.l1).updateProperty(aLambdaS131S0201000_44.i2, aLambdaS131S0201000_44.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS131S0201000_44 aLambdaS131S0201000_44) {
        AdPTYFeedComponent adPTYFeedComponent = (AdPTYFeedComponent) aLambdaS131S0201000_44.l1;
        Aweme aweme = (Aweme) aLambdaS131S0201000_44.l0;
        int i = aLambdaS131S0201000_44.i2;
        adPTYFeedComponent.getClass();
        C191X c191xLIZJ = C191S.LIZJ(aweme);
        if (c191xLIZJ.LIZ > 0 && C191S.LJFF(aweme)) {
            int i2 = c191xLIZJ.LIZ - i;
            if (!adPTYFeedComponent.f && i2 > 0) {
                C191Y c191y = adPTYFeedComponent.A;
                if (c191y != null) {
                    c191y.e = c191xLIZJ;
                }
                C191Y c191y2 = adPTYFeedComponent.A;
                if (c191y2 != null) {
                    c191y2.c = i2;
                    c191y2.d = false;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS131S0201000_44 aLambdaS131S0201000_44) {
        ViewGroup viewGroup = (ViewGroup) aLambdaS131S0201000_44.l0;
        if (viewGroup != null) {
            viewGroup.setVisibility(aLambdaS131S0201000_44.i2);
        }
        if (((ViewGroup) aLambdaS131S0201000_44.l0) == null && aLambdaS131S0201000_44.i2 == 8) {
            MensaParams mensaParams = ((MensaAsyncPresenter) aLambdaS131S0201000_44.l1).u;
            MensaParams mensaParams2 = null;
            if (mensaParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                mensaParams = null;
            }
            ViewGroup viewGroup2 = mensaParams.LIZIZ.LIZLLL;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(aLambdaS131S0201000_44.i2);
            }
            MensaParams mensaParams3 = ((MensaAsyncPresenter) aLambdaS131S0201000_44.l1).u;
            if (mensaParams3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
            } else {
                mensaParams2 = mensaParams3;
            }
            ViewGroup viewGroup3 = mensaParams2.LIZIZ.LJII;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(aLambdaS131S0201000_44.i2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0201000_44(AdPTYFeedComponent adPTYFeedComponent, Aweme aweme, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = adPTYFeedComponent;
        this.l0 = aweme;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0201000_44(ChapterListAdapter chapterListAdapter, int i, C19UQ c19uq, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = chapterListAdapter;
        this.i2 = i;
        this.l0 = c19uq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0201000_44(ViewGroup viewGroup, int i, MensaAsyncPresenter mensaAsyncPresenter, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = viewGroup;
        this.i2 = i;
        this.l1 = mensaAsyncPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0201000_44(VideoController videoController, TTVideoEngine tTVideoEngine, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = videoController;
        this.l0 = tTVideoEngine;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S0201000_44(int i, int i2, Object obj, SHComponent<T> sHComponent) {
        super(0);
        this.$t = sHComponent;
        this.i2 = i;
        this.l0 = i2;
        this.l1 = obj;
    }
}
