package com.ss.android.ugc.aweme.feed.widget.activities.poke;

import X.AbstractC924270a3C;
import X.C0BH7;
import X.C1EWD;
import X.C916540Zqj;
import X.C920700ZxR;
import X.C922050Zzc;
import X.C924170a32;
import X.C924430a3S;
import X.InterfaceC921980ZzV;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewPokeSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesPokeController implements InterfaceC924260a3B {
    public static final /* synthetic */ int LJII = 0;
    public final PreviewActivitiesPokeConfig LIZ;
    public PreviewPromotionSyncData LIZIZ;
    public Disposable LIZJ;
    public final InterfaceC924290a3E LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC924260a3B
    public final void LIZ() {
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZJ() {
    }

    @Override // X.InterfaceC924260a3B
    public final void LJI() {
    }

    @Override // X.InterfaceC924260a3B
    public final boolean LJII() {
        return true;
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC924260a3B
    public final void onBind() {
    }

    public final Keva LJIIJ() {
        return (Keva) this.LJI.getValue();
    }

    @Override // X.InterfaceC924260a3B
    public final void clear() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = null;
    }

    @Override // X.InterfaceC924260a3B
    public final void unBind() {
        this.LIZLLL.je(this.LIZ, false);
        clear();
        this.LIZIZ = null;
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZLLL() {
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C920700ZxR c920700ZxR2;
        C924170a32 c924170a322;
        C922050Zzc c922050ZzcC3 = this.LIZLLL.C3();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
            previewViewShowingStatus = c924170a322.LJIIJ;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            LJIIIZ();
            this.LIZLLL.je(this.LIZ, true);
            C922050Zzc c922050ZzcC32 = this.LIZLLL.C3();
            if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
                PreviewViewShowingStatus previewViewShowingStatus2 = PreviewViewShowingStatus.SHOWED;
                Intrinsics.checkNotNullParameter(previewViewShowingStatus2, "<set-?>");
                c924170a32.LJIIJ = previewViewShowingStatus2;
            }
            C1EWD.LIZJ(3, this.LJFF, "poke unselect end");
        }
    }

    public final void LJIIIZ() {
        int i = 0;
        int i2 = LJIIJ().getInt("PREVIEW_POKE_NOT_CLICK_COUNT", 0) + 1;
        String str = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("拍一拍未点击次数加一  当前为");
        sb.append(i2);
        C1EWD.LIZJ(3, str, StringBuilderCache.release(sb));
        if (i2 >= LivePreviewPokeSetting.LIZ().LIZLLL()) {
            String str2 = this.LJFF;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("拍一拍未点击达到");
            sb2.append(C924430a3S.LIZ().LJ());
            sb2.append("  触发频控");
            C1EWD.LIZJ(3, str2, StringBuilderCache.release(sb2));
            LJIIJ().storeLong("PREVIEW_POKE_NOT_CLICK_TIME", System.currentTimeMillis());
        } else {
            i = i2;
        }
        LJIIJ().storeInt("PREVIEW_POKE_NOT_CLICK_COUNT", i);
    }

    @Override // X.InterfaceC924260a3B
    public final void LJFF() {
        VHPreviewContext vHPreviewContextTc;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        this.LIZLLL.Tc().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a3M
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "PreviewActivitiesPokeController";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                PreviewViewShowingStatus previewViewShowingStatus;
                C920700ZxR c920700ZxR2;
                C924170a32 c924170a322;
                C920700ZxR c920700ZxR3;
                C924170a32 c924170a323;
                Intrinsics.checkNotNullParameter(params, "params");
                List<String> list = C909400ZfD.LIZ;
                Bundle bundle = new Bundle();
                C922050Zzc c922050ZzcC3 = this.LIZ.LIZLLL.C3();
                PreviewViewShowingStatus previewViewShowingStatus2 = null;
                if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR3 = (C920700ZxR) c922050ZzcC3) != null && (c924170a323 = c920700ZxR3.LJIL) != null) {
                    previewViewShowingStatus = c924170a323.LJIIJ;
                } else {
                    previewViewShowingStatus = null;
                }
                PreviewViewShowingStatus previewViewShowingStatus3 = PreviewViewShowingStatus.SHOWING;
                if (previewViewShowingStatus == previewViewShowingStatus3) {
                    bundle.putString("guide_type", "light_interaction_tap");
                }
                C909400ZfD.LIZ(params, bundle);
                C922050Zzc c922050ZzcC32 = this.LIZ.LIZLLL.C3();
                if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC32) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
                    previewViewShowingStatus2 = c924170a322.LJIIJ;
                }
                if (previewViewShowingStatus2 == previewViewShowingStatus3) {
                    params.putString("enter_component", "poke");
                }
            }
        });
        C0BH7 c0bh7LJ = this.LIZ.LJ();
        if (c0bh7LJ != null) {
            c0bh7LJ.LIZ(this.LIZIZ);
        }
        C922050Zzc c922050ZzcC3 = this.LIZLLL.C3();
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
            PreviewViewShowingStatus previewViewShowingStatus = PreviewViewShowingStatus.SHOWING;
            Intrinsics.checkNotNullParameter(previewViewShowingStatus, "<set-?>");
            c924170a32.LJIIJ = previewViewShowingStatus;
        }
        int i = BottomGuideWidget.B;
        Aweme aweme = this.LIZLLL.getAweme();
        InterfaceC924290a3E interfaceC924290a3E = this.LIZLLL;
        if (interfaceC924290a3E != null) {
            vHPreviewContextTc = interfaceC924290a3E.Tc();
        } else {
            vHPreviewContextTc = null;
        }
        C916540Zqj.LIZJ(aweme, vHPreviewContextTc, 1, MapsKt__MapsKt.hashMapOf(TuplesKt.to("guide_type", "light_interaction_tap")));
        Disposable disposable = this.LIZJ;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.LIZJ = null;
        this.LIZJ = Observable.timer(LivePreviewPokeSetting.LIZ().LIZIZ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 461), 171));
    }

    public PreviewActivitiesPokeController(PreviewActivitiesPokeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZLLL = config.LIZ;
        this.LJ = LivePreviewPokeSetting.LIZ().LIZ() * 24 * 3600 * 1000;
        this.LJFF = "PreviewActivitiesPokeConfig";
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(622));
    }

    @Override // X.InterfaceC924260a3B
    public final void LJ(PreviewPromotionSyncData newData) {
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        Intrinsics.checkNotNullParameter(newData, "newData");
        C922050Zzc c922050ZzcC3 = this.LIZLLL.C3();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
            previewViewShowingStatus = c924170a32.LJIIJ;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            return;
        }
        this.LIZIZ = newData;
        this.LIZLLL.K4(this.LIZ, false);
        String str = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data update, try show info: ");
        sb.append(newData.getTickleUser());
        C1EWD.LIZJ(3, str, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIIIIZZ(AbstractC924270a3C abstractC924270a3C) {
        PreviewActivitiesConfigType previewActivitiesConfigTypeLIZLLL;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        if (abstractC924270a3C != null) {
            previewActivitiesConfigTypeLIZLLL = abstractC924270a3C.LIZLLL();
        } else {
            previewActivitiesConfigTypeLIZLLL = null;
        }
        if (previewActivitiesConfigTypeLIZLLL == PreviewActivitiesConfigType.POKE) {
            Disposable disposable = this.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZJ = null;
            C922050Zzc c922050ZzcC3 = this.LIZLLL.C3();
            if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
                PreviewViewShowingStatus previewViewShowingStatus = PreviewViewShowingStatus.SHOWED;
                Intrinsics.checkNotNullParameter(previewViewShowingStatus, "<set-?>");
                c924170a32.LJIIJ = previewViewShowingStatus;
            }
            this.LIZLLL.je(this.LIZ, true);
            LJIIJ().storeLong("PREVIEW_POKE_NOT_CLICK_TIME", 0L);
            LJIIJ().storeInt("PREVIEW_POKE_NOT_CLICK_COUNT", 0);
        }
    }
}
