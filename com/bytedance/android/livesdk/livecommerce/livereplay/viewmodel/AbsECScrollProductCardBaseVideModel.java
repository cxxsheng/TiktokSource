package com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel;

import X.C0OGA;
import X.C0OGQ;
import X.C0OHI;
import X.C620830OGo;
import X.InterfaceC620740OGf;
import X.InterfaceC620860OGr;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class AbsECScrollProductCardBaseVideModel extends QStateViewModel<C0OHI> implements InterfaceC620860OGr, InterfaceC620740OGf, C0OGQ {
    public final /* synthetic */ C0OGA d;
    public final ILiveRoomInfo e;
    public final IBTMInfo f;
    public final JSONObject g;
    public final int h;
    public final int i;
    public final String j;
    public final IECLiveReplayParams k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final long f6822m;
    public final ECEventHistoryMap n;
    public final Lazy o;

    @Override // X.InterfaceC620740OGf
    public void DX0(ECUIPromotion eCUIPromotion, ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, List<ExplainReplaySubTitle> list) {
    }

    @Override // X.C0OGQ
    public final void LJLLILLLL() {
        this.d.LJLLILLLL();
    }

    public abstract void Zk1();

    @Override // X.C0OGQ
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.d.add(disposable);
        return disposable;
    }

    public abstract JSONObject al1();

    public abstract LiveData<PagedList<C620830OGo>> bl1();

    public abstract void cl1(Context context);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsECScrollProductCardBaseVideModel(ILiveRoomInfo roomInfo, IBTMInfo btmInfo, JSONObject entranceInfo, int i, int i2, String ecomSceneId, IECLiveReplayParams params, String replayId, long j) {
        super(new C0OHI(0));
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        this.d = new C0OGA();
        this.e = roomInfo;
        this.f = btmInfo;
        this.g = entranceInfo;
        this.h = i;
        this.i = i2;
        this.j = ecomSceneId;
        this.k = params;
        this.l = replayId;
        this.f6822m = j;
        this.n = new ECEventHistoryMap();
        this.o = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS845S0100000_14(this, 131));
    }
}
