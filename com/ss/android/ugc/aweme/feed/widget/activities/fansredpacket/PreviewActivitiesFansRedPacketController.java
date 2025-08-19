package com.ss.android.ugc.aweme.feed.widget.activities.fansredpacket;

import X.AbstractC924270a3C;
import X.C0BH7;
import X.C920700ZxR;
import X.C922050Zzc;
import X.C922370a08;
import X.C924170a32;
import X.InterfaceC921980ZzV;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.message.wrds.FansRedPacket;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ab.LivePreviewFansRedPacketExp;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import com.ss.android.ugc.aweme.live.FansRedPacketLogUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes16.dex */
public final class PreviewActivitiesFansRedPacketController implements InterfaceC924260a3B {
    public final PreviewActivitiesFansRedPacketConfig LIZ;
    public Disposable LIZIZ;
    public Disposable LIZJ;
    public final InterfaceC924290a3E LIZLLL;
    public PreviewPromotionSyncData LJ;
    public boolean LJFF;

    @Override // X.InterfaceC924260a3B
    public final void LIZ() {
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZIZ() {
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
    public final void unBind() {
        C922370a08.LIZ("unBind, clear");
        clear();
        this.LJ = null;
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZLLL() {
        PreviewViewShowingStatus previewViewShowingStatus;
        C924170a32 c924170a32LJIIJ = LJIIJ();
        if (c924170a32LJIIJ != null) {
            previewViewShowingStatus = c924170a32LJIIJ.LJIIIZ;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            LJIIJJI(false);
            clear();
            C922370a08.LIZ("unselect, hide view and clear");
        }
    }

    public final C924170a32 LJIIJ() {
        C920700ZxR c920700ZxR;
        C922050Zzc c922050ZzcC3 = this.LIZ.LIZ.C3();
        if (!(c922050ZzcC3 instanceof C920700ZxR) || (c920700ZxR = (C920700ZxR) c922050ZzcC3) == null) {
            return null;
        }
        return c920700ZxR.LJIL;
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIILLIIL() {
        String id;
        FansRedPacket fansRedPacket;
        C922370a08.LIZ("click! start enter room");
        int i = BottomGuideWidget.B;
        VHPreviewContext vHPreviewContextTc = this.LIZLLL.Tc();
        PreviewPromotionSyncData previewPromotionSyncData = this.LJ;
        if (previewPromotionSyncData == null || (fansRedPacket = previewPromotionSyncData.getFansRedPacket()) == null || (id = fansRedPacket.getId()) == null) {
            id = "";
        }
        C922370a08.LIZIZ(2, vHPreviewContextTc, id);
        EnterRoomManager enterRoomManager = this.LIZLLL.Tc().q;
        enterRoomManager.getClass();
        EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
        executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a07
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "fans_red_packet";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                Intrinsics.checkNotNullParameter(params, "params");
                PreviewPromotionSyncData previewPromotionSyncData2 = this.LIZ.LJ;
                if (previewPromotionSyncData2 != null && previewPromotionSyncData2.getFansRedPacket() != null) {
                    params.putString("enter_component", "cjrp");
                    C922350a06 c922350a06LIZ = LivePreviewFansRedPacketExp.LIZ();
                    FansRedPacketLogUtils.TeaSourceType teaSourceType = FansRedPacketLogUtils.TeaSourceType.WINDOW_BOTTOM_BUTTON;
                    if (c922350a06LIZ.LIZ(teaSourceType)) {
                        C922370a08.LIZ("Click! add params to bundle");
                        params.putBoolean("click_fans_red_packet_from_preview", true);
                        params.putString("click_fans_red_packet_from_preview_schema", FansRedPacketLogUtils.LIZIZ(teaSourceType));
                    }
                }
            }
        });
        executeManager.LIZ(null);
    }

    @Override // X.InterfaceC924260a3B
    public final void clear() {
        if (this.LJFF) {
            C0BH7 c0bh7LJ = this.LIZ.LJ();
            if (c0bh7LJ != null) {
                c0bh7LJ.LIZIZ();
            }
            this.LJFF = false;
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
    public final void LIZJ() {
        PreviewViewShowingStatus previewViewShowingStatus;
        C924170a32 c924170a32LJIIJ = LJIIJ();
        if (c924170a32LJIIJ != null) {
            previewViewShowingStatus = c924170a32LJIIJ.LJI;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus != PreviewViewShowingStatus.SHOWING) {
            Disposable disposable = this.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposableSubscribe = Observable.timer(LivePreviewFansRedPacketExp.LIZ().LJI(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 455), 168));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LIZJ = disposableSubscribe;
            return;
        }
        C0BH7 c0bh7LJ = this.LIZ.LJ();
        if (c0bh7LJ != null) {
            c0bh7LJ.LIZ(this.LJ);
        }
        Disposable disposable2 = this.LIZIZ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LIZIZ = LJIIIZ();
    }

    @Override // X.InterfaceC924260a3B
    public final void LJFF() {
        String id;
        FansRedPacket fansRedPacket;
        C922370a08.LIZ("start show");
        int i = BottomGuideWidget.B;
        VHPreviewContext vHPreviewContextTc = this.LIZLLL.Tc();
        PreviewPromotionSyncData previewPromotionSyncData = this.LJ;
        if (previewPromotionSyncData == null || (fansRedPacket = previewPromotionSyncData.getFansRedPacket()) == null || (id = fansRedPacket.getId()) == null) {
            id = "";
        }
        C922370a08.LIZIZ(1, vHPreviewContextTc, id);
        this.LJFF = true;
        FansRedPacketLogUtils.LIZ = true;
        C0BH7 c0bh7LJ = this.LIZ.LJ();
        if (c0bh7LJ != null) {
            c0bh7LJ.LIZ(this.LJ);
        }
        C924170a32 c924170a32LJIIJ = LJIIJ();
        if (c924170a32LJIIJ != null) {
            PreviewViewShowingStatus previewViewShowingStatus = PreviewViewShowingStatus.SHOWING;
            Intrinsics.checkNotNullParameter(previewViewShowingStatus, "<set-?>");
            c924170a32LJIIJ.LJIIIZ = previewViewShowingStatus;
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = LJIIIZ();
    }

    public final Disposable LJIIIZ() {
        long expireTime;
        FansRedPacket fansRedPacket;
        long jLJFF = LivePreviewFansRedPacketExp.LIZ().LJFF();
        PreviewPromotionSyncData previewPromotionSyncData = this.LJ;
        if (previewPromotionSyncData != null && (fansRedPacket = previewPromotionSyncData.getFansRedPacket()) != null) {
            expireTime = fansRedPacket.getExpireTime();
        } else {
            expireTime = Long.MAX_VALUE;
        }
        long jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(jLJFF, (expireTime - (System.currentTimeMillis() / 1000)) - LivePreviewFansRedPacketExp.LIZ().LIZIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismiss time: ");
        sb.append(jCoerceAtMost);
        C922370a08.LIZ(StringBuilderCache.release(sb));
        Disposable disposableSubscribe = Observable.timer(jCoerceAtMost, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 454), 168));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public PreviewActivitiesFansRedPacketController(PreviewActivitiesFansRedPacketConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZLLL = config.LIZ;
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIIIIZZ(AbstractC924270a3C abstractC924270a3C) {
        LJIIJJI(false);
        clear();
        C922370a08.LIZ("onEnterRoom, hide view and clear");
    }

    public final void LJIIJJI(boolean z) {
        PreviewViewShowingStatus previewViewShowingStatus;
        C924170a32 c924170a32LJIIJ;
        if (z) {
            this.LIZLLL.K4(this.LIZ, false);
            return;
        }
        C924170a32 c924170a32LJIIJ2 = LJIIJ();
        if (c924170a32LJIIJ2 != null) {
            previewViewShowingStatus = c924170a32LJIIJ2.LJIIIZ;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING && (c924170a32LJIIJ = LJIIJ()) != null) {
            PreviewViewShowingStatus previewViewShowingStatus2 = PreviewViewShowingStatus.SHOWED;
            Intrinsics.checkNotNullParameter(previewViewShowingStatus2, "<set-?>");
            c924170a32LJIIJ.LJIIIZ = previewViewShowingStatus2;
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL.je(this.LIZ, true);
        FansRedPacketLogUtils.LIZ = false;
    }

    @Override // X.InterfaceC924260a3B
    public final void LJ(PreviewPromotionSyncData newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        FansRedPacket fansRedPacket = newData.getFansRedPacket();
        if (fansRedPacket != null && fansRedPacket.getStatus() == 1) {
            this.LJ = newData;
            C922370a08.LIZ("fans red packet data valid, try show!");
            C924170a32 c924170a32LJIIJ = LJIIJ();
            if (c924170a32LJIIJ != null && c924170a32LJIIJ.LJ) {
                C0BH7 c0bh7LJ = this.LIZ.LJ();
                if (c0bh7LJ != null) {
                    c0bh7LJ.LIZ(this.LJ);
                }
                LJIIJJI(true);
                return;
            }
            this.LIZLLL.T1(this.LIZ);
            return;
        }
        C922370a08.LIZ("fans red packet invalid! clear");
        LJIIJJI(false);
        this.LJ = null;
        clear();
    }
}
