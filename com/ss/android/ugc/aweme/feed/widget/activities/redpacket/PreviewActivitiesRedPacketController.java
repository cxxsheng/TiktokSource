package com.ss.android.ugc.aweme.feed.widget.activities.redpacket;

import X.AbstractC924270a3C;
import X.C0BH7;
import X.C0UMC;
import X.C916620Zqr;
import X.C920700ZxR;
import X.C922050Zzc;
import X.C924170a32;
import X.C924180a33;
import X.InterfaceC921980ZzV;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.android.livesdkapi.depend.message.wrds.RedPacket;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewRedPacketExp;
import com.ss.android.ugc.aweme.feed.widget.activities.redpacket.PreviewActivitiesRedPacketController;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesRedPacketController implements InterfaceC924260a3B {
    public final PreviewActivitiesRedPacketConfig LIZ;
    public Disposable LIZIZ;
    public Disposable LIZJ;
    public boolean LIZLLL;
    public final InterfaceC924290a3E LJ;
    public PreviewPromotionSyncData LJFF;
    public boolean LJI;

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

    public final VHPreviewContext LJIIJ() {
        return this.LJ.Tc();
    }

    @Override // X.InterfaceC924260a3B
    public final void unBind() {
        clear();
        this.LJFF = null;
    }

    public final C924170a32 LJIIJJI() {
        C920700ZxR c920700ZxR;
        C922050Zzc c922050ZzcC3 = this.LIZ.LIZ.C3();
        if (!(c922050ZzcC3 instanceof C920700ZxR) || (c920700ZxR = (C920700ZxR) c922050ZzcC3) == null) {
            return null;
        }
        return c920700ZxR.LJIL;
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZIZ() {
        PreviewViewShowingStatus previewViewShowingStatus;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopPreview status: ");
        C924170a32 c924170a32LJIIJJI = LJIIJJI();
        if (c924170a32LJIIJJI != null) {
            previewViewShowingStatus = c924170a32LJIIJJI.LJI;
        } else {
            previewViewShowingStatus = null;
        }
        sb.append(previewViewShowingStatus);
        C916620Zqr.LIZ(StringBuilderCache.release(sb));
        clear();
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZLLL() {
        PreviewViewShowingStatus previewViewShowingStatus;
        C924170a32 c924170a32LJIIJJI = LJIIJJI();
        if (c924170a32LJIIJJI != null) {
            previewViewShowingStatus = c924170a32LJIIJJI.LJI;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            LJIIL(false);
            C924170a32 c924170a32LJIIJJI2 = LJIIJJI();
            if (c924170a32LJIIJJI2 != null) {
                PreviewViewShowingStatus previewViewShowingStatus2 = PreviewViewShowingStatus.SHOWED;
                Intrinsics.checkNotNullParameter(previewViewShowingStatus2, "<set-?>");
                c924170a32LJIIJJI2.LJI = previewViewShowingStatus2;
            }
            C924180a33.LIZ("unselect");
        }
    }

    public final Disposable LJIIIZ() {
        Disposable disposableSubscribe = Observable.timer(LivePreviewRedPacketExp.LIZ().LJFF(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS906S0100000_22(this, 462), 140));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIILLIIL() {
        Keva keva = C924180a33.LIZ;
        C916620Zqr.LIZ("onClick");
        Keva keva2 = C924180a33.LIZ;
        keva2.storeLong("key_live_preview_no_click_times", 0L);
        keva2.storeLong("key_live_preview_freq_control_time", 0L);
        int i = BottomGuideWidget.B;
        C916620Zqr.LIZIZ(2, LJIIJ());
        this.LIZLLL = true;
        EnterRoomManager enterRoomManager = LJIIJ().q;
        enterRoomManager.getClass();
        EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
        executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a34
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "red_packet";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                RedPacket redPacket;
                long jLongValue;
                Intrinsics.checkNotNullParameter(params, "params");
                PreviewPromotionSyncData previewPromotionSyncData = this.LIZ.LJFF;
                if (previewPromotionSyncData != null && (redPacket = previewPromotionSyncData.getRedPacket()) != null) {
                    PreviewActivitiesRedPacketController previewActivitiesRedPacketController = this.LIZ;
                    params.putBoolean("click_red_packet_from_preview", true);
                    Long id = redPacket.getId();
                    if (id != null) {
                        jLongValue = id.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    params.putLong("click_red_packet_from_preview_id", jLongValue);
                    List<String> list = C909400ZfD.LIZ;
                    Bundle bundle = new Bundle();
                    bundle.putString("guide_type", "luckymoney");
                    C909400ZfD.LIZ(params, bundle);
                    previewActivitiesRedPacketController.clear();
                }
            }
        });
        executeManager.LIZ(null);
    }

    @Override // X.InterfaceC924260a3B
    public final void clear() {
        C916620Zqr.LIZ("clear");
        if (this.LJI) {
            C0BH7 c0bh7LJ = this.LIZ.LJ();
            if (c0bh7LJ != null) {
                c0bh7LJ.LIZIZ();
            }
            this.LJI = false;
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = null;
        Disposable disposable2 = this.LIZJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LIZJ = null;
    }

    @Override // X.InterfaceC924260a3B
    public final void LJFF() {
        C916620Zqr.LIZ("start show");
        int i = BottomGuideWidget.B;
        C916620Zqr.LIZIZ(1, LJIIJ());
        this.LJI = true;
        C0BH7 c0bh7LJ = this.LIZ.LJ();
        if (c0bh7LJ != null) {
            c0bh7LJ.LIZ(this.LJFF);
        }
        Keva keva = C924180a33.LIZ;
        VHPreviewContext previewContext = LJIIJ();
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        Long l = previewContext.b;
        if (l != null) {
            C924180a33.LIZIZ.put(Long.valueOf(l.longValue()), previewContext.j);
        }
        C924170a32 c924170a32LJIIJJI = LJIIJJI();
        if (c924170a32LJIIJJI != null) {
            PreviewViewShowingStatus previewViewShowingStatus = PreviewViewShowingStatus.SHOWING;
            Intrinsics.checkNotNullParameter(previewViewShowingStatus, "<set-?>");
            c924170a32LJIIJJI.LJI = previewViewShowingStatus;
        }
        LJIIJ().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a36
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "PreviewActivitiesRedPacketController";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                PreviewViewShowingStatus previewViewShowingStatus2;
                Intrinsics.checkNotNullParameter(params, "params");
                C924170a32 c924170a32LJIIJJI2 = this.LIZ.LJIIJJI();
                if (c924170a32LJIIJJI2 != null) {
                    previewViewShowingStatus2 = c924170a32LJIIJJI2.LJI;
                } else {
                    previewViewShowingStatus2 = null;
                }
                if (previewViewShowingStatus2 == PreviewViewShowingStatus.SHOWING) {
                    List<String> list = C909400ZfD.LIZ;
                    Bundle bundle = new Bundle();
                    bundle.putString("guide_type", "luckymoney");
                    C909400ZfD.LIZ(params, bundle);
                }
            }
        });
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = LJIIIZ();
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZJ() {
        PreviewViewShowingStatus previewViewShowingStatus;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartPreview status: ");
        C924170a32 c924170a32LJIIJJI = LJIIJJI();
        PreviewViewShowingStatus previewViewShowingStatus2 = null;
        if (c924170a32LJIIJJI != null) {
            previewViewShowingStatus2 = c924170a32LJIIJJI.LJI;
        }
        sb.append(previewViewShowingStatus2);
        C916620Zqr.LIZ(StringBuilderCache.release(sb));
        C924170a32 c924170a32LJIIJJI2 = LJIIJJI();
        if (c924170a32LJIIJJI2 != null && (previewViewShowingStatus = c924170a32LJIIJJI2.LJI) != null) {
            int i = C0UMC.LIZ[previewViewShowingStatus.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Disposable disposable = this.LIZJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    Disposable disposableSubscribe = Observable.timer(LivePreviewRedPacketExp.LIZ().LJII(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS906S0100000_22(this, 463), 140));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    this.LIZJ = disposableSubscribe;
                    return;
                }
            } else {
                return;
            }
        }
        C0BH7 c0bh7LJ = this.LIZ.LJ();
        if (c0bh7LJ != null) {
            c0bh7LJ.LIZ(this.LJFF);
        }
        Disposable disposable2 = this.LIZIZ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LIZIZ = LJIIIZ();
    }

    public PreviewActivitiesRedPacketController(PreviewActivitiesRedPacketConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LJ = config.LIZ;
    }

    public final void LJIIL(boolean z) {
        if (z) {
            this.LJ.K4(this.LIZ, false);
            return;
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ.je(this.LIZ, true);
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIIIIZZ(AbstractC924270a3C abstractC924270a3C) {
        PreviewViewShowingStatus previewViewShowingStatus;
        C924170a32 c924170a32LJIIJJI = LJIIJJI();
        if (c924170a32LJIIJJI != null) {
            previewViewShowingStatus = c924170a32LJIIJJI.LJI;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING && !this.LIZLLL) {
            C924180a33.LIZ("enter room not click btn");
        }
        this.LIZLLL = false;
        C924170a32 c924170a32LJIIJJI2 = LJIIJJI();
        if (c924170a32LJIIJJI2 != null) {
            PreviewViewShowingStatus previewViewShowingStatus2 = PreviewViewShowingStatus.SHOWED;
            Intrinsics.checkNotNullParameter(previewViewShowingStatus2, "<set-?>");
            c924170a32LJIIJJI2.LJI = previewViewShowingStatus2;
        }
        if (Intrinsics.areEqual(abstractC924270a3C, this.LIZ)) {
            LJIIL(false);
        }
    }

    @Override // X.InterfaceC924260a3B
    public final void LJ(PreviewPromotionSyncData newData) {
        PreviewViewShowingStatus previewViewShowingStatus;
        PreviewViewShowingStatus previewViewShowingStatus2;
        PreviewActivitiesConfigType previewActivitiesConfigTypeLIZLLL;
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (this.LJ.ya() != null) {
            AbstractC924270a3C abstractC924270a3CYa = this.LJ.ya();
            if (abstractC924270a3CYa != null) {
                previewActivitiesConfigTypeLIZLLL = abstractC924270a3CYa.LIZLLL();
            } else {
                previewActivitiesConfigTypeLIZLLL = null;
            }
            this.LIZ.getClass();
            if (previewActivitiesConfigTypeLIZLLL != PreviewActivitiesConfigType.RED_PACKET) {
                return;
            }
        }
        C924170a32 c924170a32LJIIJJI = LJIIJJI();
        if (c924170a32LJIIJJI != null) {
            previewViewShowingStatus = c924170a32LJIIJJI.LJI;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus != PreviewViewShowingStatus.SHOWING) {
            C924170a32 c924170a32LJIIJJI2 = LJIIJJI();
            if (c924170a32LJIIJJI2 != null) {
                previewViewShowingStatus2 = c924170a32LJIIJJI2.LJI;
            } else {
                previewViewShowingStatus2 = null;
            }
            if (previewViewShowingStatus2 != PreviewViewShowingStatus.SHOWED) {
                RedPacket redPacket = newData.getRedPacket();
                if (redPacket != null && redPacket.getStatus() == 1) {
                    this.LJFF = newData;
                    C916620Zqr.LIZ("red packet data valid, try show!");
                    C924170a32 c924170a32LJIIJJI3 = LJIIJJI();
                    if (c924170a32LJIIJJI3 != null && c924170a32LJIIJJI3.LIZJ) {
                        LJIIL(true);
                        return;
                    } else {
                        this.LJ.T1(this.LIZ);
                        return;
                    }
                }
                C916620Zqr.LIZ("red packet invalid! clear");
                this.LJFF = null;
                clear();
            }
        }
    }
}
