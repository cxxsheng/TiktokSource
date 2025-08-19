package com.ss.android.ugc.aweme.feed.widget.extendarea.presenter;

import X.C0UT8;
import X.C1EWF;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.abmock.ABManager;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AutoFetchExtendPresenter {
    public Disposable LIZ;
    public Disposable LIZIZ;
    public Room LJ;
    public final int LJI;
    public final int LJII;
    public Function1<? super PreviewExtendArea, Boolean> LIZJ = AFLambdaS380S0000000_22.get$arr$(201);
    public Function0<Unit> LIZLLL = AFLambdaS320S0000000_22.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE);
    public final String LJFF = "AutoFatchExtendPresenter";

    public final void LIZ() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LIZ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LIZIZ = null;
        this.LIZ = null;
    }

    public AutoFetchExtendPresenter() {
        C0UT8.LIZ.getClass();
        this.LJI = C0UT8.LIZ().LIZ();
        this.LJII = C0UT8.LIZ().LIZIZ();
    }

    public final void LIZIZ() {
        PreviewExposeData previewExposeData;
        PreviewExtendArea previewExtend;
        Room room;
        PreviewExposeData previewExposeData2;
        PreviewExtendArea previewExtend2;
        if (this.LJ == null) {
            return;
        }
        if (ABManager.getInstance().getBooleanValue(true, "live_preview_extend_ecom_bugfix", 31744, false) && (room = this.LJ) != null && (previewExposeData2 = room.exposeData) != null && (previewExtend2 = previewExposeData2.getPreviewExtend()) != null && previewExtend2.getExtendType() == 1) {
            return;
        }
        Room room2 = this.LJ;
        if ((room2 == null || (previewExposeData = room2.exposeData) == null || (previewExtend = previewExposeData.getPreviewExtend()) == null || !Intrinsics.areEqual(previewExtend.getNoNeedPoll(), Boolean.TRUE)) && this.LIZIZ == null) {
            C1EWF.LIZIZ(3, this.LJFF, "startFetchData");
            this.LIZIZ = Observable.interval(this.LJI, this.LJII, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 523), 196), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(202), 196));
        }
    }
}
