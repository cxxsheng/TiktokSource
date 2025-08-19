package com.ss.android.ugc.aweme.feed.widget.activities.luckybag;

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
import com.bytedance.android.livesdkapi.depend.message.wrds.LuckyBag;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesLuckyBagController implements InterfaceC924260a3B {
    public static final /* synthetic */ int LJII = 0;
    public final PreviewActivitiesLuckyBagConfig LIZ;
    public Disposable LIZIZ;
    public PreviewPromotionSyncData LIZJ;
    public Disposable LIZLLL;
    public final InterfaceC924290a3E LJ;
    public boolean LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC924260a3B
    public final void LIZ() {
    }

    @Override // X.InterfaceC924260a3B
    public final void LJI() {
    }

    @Override // X.InterfaceC924260a3B
    public final boolean LJII() {
        return true;
    }

    @Override // X.InterfaceC924260a3B
    public final void onBind() {
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZIZ() {
        clear();
    }

    @Override // X.InterfaceC924260a3B
    public final void clear() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = null;
        Disposable disposable2 = this.LIZLLL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC924260a3B
    public final void unBind() {
        this.LJ.je(this.LIZ, false);
        clear();
        this.LIZJ = null;
        this.LJFF = false;
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZLLL() {
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C920700ZxR c920700ZxR2;
        C924170a32 c924170a322;
        C922050Zzc c922050ZzcC3 = this.LJ.C3();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
            previewViewShowingStatus = c924170a322.LJFF;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            LJIIIZ();
            this.LJ.je(this.LIZ, true);
            C922050Zzc c922050ZzcC32 = this.LJ.C3();
            if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
                c924170a32.LIZLLL(PreviewViewShowingStatus.SHOWED);
            }
        }
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIILLIIL() {
        VHPreviewContext vHPreviewContextTc;
        int i = BottomGuideWidget.B;
        Aweme aweme = this.LJ.getAweme();
        InterfaceC924290a3E interfaceC924290a3E = this.LJ;
        if (interfaceC924290a3E != null) {
            vHPreviewContextTc = interfaceC924290a3E.Tc();
        } else {
            vHPreviewContextTc = null;
        }
        C916540Zqj.LIZJ(aweme, vHPreviewContextTc, 2, MapsKt__MapsKt.hashMapOf(TuplesKt.to("click_type", "lottery")));
        this.LJFF = true;
        EnterRoomManager enterRoomManager = this.LJ.Tc().q;
        enterRoomManager.getClass();
        EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
        executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a3L
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "luckybag_enter";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                long jLongValue;
                LuckyBag luckyBag;
                Long lotteryId;
                Intrinsics.checkNotNullParameter(params, "params");
                PreviewPromotionSyncData previewPromotionSyncData = this.LIZ.LIZJ;
                if (previewPromotionSyncData != null && previewPromotionSyncData.getLuckyBag() != null) {
                    params.putBoolean("click_lottery_from_preview", true);
                    PreviewPromotionSyncData previewPromotionSyncData2 = this.LIZ.LIZJ;
                    if (previewPromotionSyncData2 != null && (luckyBag = previewPromotionSyncData2.getLuckyBag()) != null && (lotteryId = luckyBag.getLotteryId()) != null) {
                        jLongValue = lotteryId.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    params.putLong("preview_lottery_id", jLongValue);
                    List<String> list = C909400ZfD.LIZ;
                    C909400ZfD.LIZJ(params, TuplesKt.to("is_preview_guide", ProfileManager.VERSION));
                    Bundle bundle = new Bundle();
                    bundle.putString("click_method", "lottery");
                    C909400ZfD.LIZ(params, bundle);
                    ((Keva) this.LIZ.LJI.getValue()).storeInt("PREVIEW_LUCK_BAG_NOT_CLICK_TIME", 0);
                    C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", "点击福袋进房  清空频控");
                    Disposable disposable = this.LIZ.LIZLLL;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.LIZ.LIZLLL = null;
                }
            }
        });
        executeManager.LIZ(null);
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZJ() {
        PreviewViewShowingStatus previewViewShowingStatus;
        PreviewViewShowingStatus previewViewShowingStatus2;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C920700ZxR c920700ZxR2;
        C924170a32 c924170a322;
        C920700ZxR c920700ZxR3;
        C924170a32 c924170a323;
        C922050Zzc c922050ZzcC3 = this.LJ.C3();
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR3 = (C920700ZxR) c922050ZzcC3) != null && (c924170a323 = c920700ZxR3.LJIL) != null) {
            previewViewShowingStatus = c924170a323.LJFF;
        } else {
            previewViewShowingStatus = null;
        }
        PreviewViewShowingStatus previewViewShowingStatus3 = PreviewViewShowingStatus.SHOWED;
        if (previewViewShowingStatus == previewViewShowingStatus3) {
            return;
        }
        C922050Zzc c922050ZzcC32 = this.LJ.C3();
        if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC32) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
            previewViewShowingStatus2 = c924170a322.LJFF;
        } else {
            previewViewShowingStatus2 = null;
        }
        if (previewViewShowingStatus2 == PreviewViewShowingStatus.NOT_SHOW) {
            if (!LJIIJ(true)) {
                return;
            }
            Disposable disposable = this.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZIZ = null;
            this.LIZIZ = Observable.timer(C924430a3S.LIZ().LJII(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 457), 169), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(188), 169));
            return;
        }
        if (!LJIIJ(false)) {
            this.LJ.je(this.LIZ, true);
            C922050Zzc c922050ZzcC33 = this.LJ.C3();
            if ((c922050ZzcC33 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC33) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
                c924170a32.LIZLLL(previewViewShowingStatus3);
                return;
            }
            return;
        }
        Disposable disposable2 = this.LIZLLL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LIZLLL = null;
        this.LIZLLL = Observable.timer(C924430a3S.LIZ().LJI(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 458), 169));
    }

    @Override // X.InterfaceC924260a3B
    public final void LJFF() {
        String aid;
        VHPreviewContext vHPreviewContextTc;
        String str;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        this.LJ.Tc().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a3P
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "PreviewActivitiesLuckyBagController";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                C920700ZxR c920700ZxR2;
                C924170a32 c924170a322;
                Intrinsics.checkNotNullParameter(params, "params");
                List<String> list = C909400ZfD.LIZ;
                Bundle bundle = new Bundle();
                C922050Zzc c922050ZzcC3 = this.LIZ.LJ.C3();
                PreviewViewShowingStatus previewViewShowingStatus = null;
                if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
                    previewViewShowingStatus = c924170a322.LJFF;
                }
                if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
                    bundle.putString("guide_type", "lottery");
                }
                C909400ZfD.LIZ(params, bundle);
            }
        });
        C0BH7 c0bh7LJ = this.LIZ.LJ();
        if (c0bh7LJ != null) {
            c0bh7LJ.LIZ(this.LIZJ);
        }
        C922050Zzc c922050ZzcC3 = this.LJ.C3();
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
            c924170a32.LIZLLL(PreviewViewShowingStatus.SHOWING);
        }
        HashMap<String, String> map = PreviewActivitiesLuckyBagConfig.LJ;
        Aweme aweme = this.LJ.getAweme();
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        VHPreviewContext vHPreviewContextTc2 = this.LJ.Tc();
        if (vHPreviewContextTc2 != null && (str = vHPreviewContextTc2.j) != null) {
            str2 = str;
        }
        map.put(aid, str2);
        int i = BottomGuideWidget.B;
        Aweme aweme2 = this.LJ.getAweme();
        InterfaceC924290a3E interfaceC924290a3E = this.LJ;
        if (interfaceC924290a3E != null) {
            vHPreviewContextTc = interfaceC924290a3E.Tc();
        } else {
            vHPreviewContextTc = null;
        }
        C916540Zqj.LIZJ(aweme2, vHPreviewContextTc, 1, MapsKt__MapsKt.hashMapOf(TuplesKt.to("guide_type", "lottery")));
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = null;
        this.LIZLLL = Observable.timer(C924430a3S.LIZ().LJI(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 456), 169));
    }

    public final void LJIIIZ() {
        long jLongValue;
        int i = 0;
        int i2 = ((Keva) this.LJI.getValue()).getInt("PREVIEW_LUCK_BAG_NOT_CLICK_TIME", 0) + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("福袋未点击次数加一  当前为");
        sb.append(i2);
        C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb));
        long j = i2;
        Long lLJ = C924430a3S.LIZ().LJ();
        long jLongValue2 = 4;
        if (lLJ != null) {
            jLongValue = lLJ.longValue();
        } else {
            jLongValue = 4;
        }
        if (j >= jLongValue) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("福袋未点击达到");
            Long lLJ2 = C924430a3S.LIZ().LJ();
            if (lLJ2 != null) {
                jLongValue2 = lLJ2.longValue();
            }
            sb2.append(jLongValue2);
            sb2.append("  触发频控");
            C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb2));
            ((Keva) this.LJI.getValue()).storeLong("PREVIEW_LUCK_BAG_DOT_SHOW_DAYS", System.currentTimeMillis());
        } else {
            i = i2;
        }
        ((Keva) this.LJI.getValue()).storeInt("PREVIEW_LUCK_BAG_NOT_CLICK_TIME", i);
    }

    public PreviewActivitiesLuckyBagController(PreviewActivitiesLuckyBagConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LJ = config.LIZ;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(856));
    }

    @Override // X.InterfaceC924260a3B
    public final void LJ(PreviewPromotionSyncData newData) {
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C920700ZxR c920700ZxR2;
        C924170a32 c924170a322;
        Intrinsics.checkNotNullParameter(newData, "newData");
        C922050Zzc c922050ZzcC3 = this.LJ.C3();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
            previewViewShowingStatus = c924170a322.LJFF;
        }
        if (previewViewShowingStatus != PreviewViewShowingStatus.NOT_SHOW || this.LJ.ya() != null) {
            return;
        }
        this.LIZJ = newData;
        C922050Zzc c922050ZzcC32 = this.LJ.C3();
        if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null && (c924170a32 = c920700ZxR.LJIL) != null && c924170a32.LIZ) {
            this.LJ.K4(this.LIZ, false);
        } else {
            this.LJ.T1(this.LIZ);
        }
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIIIIZZ(AbstractC924270a3C abstractC924270a3C) {
        PreviewViewShowingStatus previewViewShowingStatus;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C920700ZxR c920700ZxR2;
        C924170a32 c924170a322;
        C922050Zzc c922050ZzcC3 = this.LJ.C3();
        PreviewActivitiesConfigType previewActivitiesConfigTypeLIZLLL = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
            previewViewShowingStatus = c924170a322.LJFF;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING && !this.LJFF && Intrinsics.areEqual(C924430a3S.LIZ().LIZIZ(), Boolean.TRUE)) {
            LJIIIZ();
        }
        C922050Zzc c922050ZzcC32 = this.LJ.C3();
        if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
            c924170a32.LIZLLL(PreviewViewShowingStatus.SHOWED);
        }
        if (abstractC924270a3C != null) {
            previewActivitiesConfigTypeLIZLLL = abstractC924270a3C.LIZLLL();
        }
        if (previewActivitiesConfigTypeLIZLLL == PreviewActivitiesConfigType.LUCKY_BAG) {
            this.LJ.je(this.LIZ, true);
        }
    }

    public final boolean LJIIJ(boolean z) {
        long jLongValue;
        LuckyBag luckyBag;
        Long drawAt;
        if (this.LIZJ == null) {
            return z;
        }
        long jLIZ = C924430a3S.LIZ().LIZ() + C924430a3S.LIZ().LJI();
        if (z) {
            jLIZ += C924430a3S.LIZ().LJII();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        PreviewPromotionSyncData previewPromotionSyncData = this.LIZJ;
        if (previewPromotionSyncData != null && (luckyBag = previewPromotionSyncData.getLuckyBag()) != null && (drawAt = luckyBag.getDrawAt()) != null) {
            jLongValue = drawAt.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue - jLIZ < jCurrentTimeMillis) {
            return false;
        }
        return true;
    }
}
