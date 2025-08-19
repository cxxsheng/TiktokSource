package com.ss.android.ugc.aweme.feed.widget;

import X.C06OY;
import X.C295250Bay;
import X.C920120ZwV;
import X.C921650Zyy;
import X.InterfaceC1162204Zt;
import Y.AConsumerS109S0100000_22;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class DetailPreviewInfoWidget extends VHWidget {
    public Aweme o;
    public C06OY p;
    public long q;
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 680));

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "DetailPreviewInfoWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.uip;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        vi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        this.q = 0L;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        super.Wh();
        C06OY c06oy = (C06OY) Nh(C06OY.class);
        this.p = c06oy;
        if (c06oy != null && (interfaceC1162204ZtZk1 = c06oy.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 375), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    public final String ui() {
        String str = Eh().k;
        FeedParam feedParam = (FeedParam) this.r.getValue();
        boolean z = false;
        if (feedParam != null && feedParam.isHotSpot()) {
            z = true;
        }
        if (z) {
            str = "draw";
        }
        if (!TextUtils.equals(str, "click")) {
            return "draw";
        }
        return str;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Aweme aweme;
        super.gi();
        C06OY c06oy = this.p;
        if (c06oy != null && (interfaceC1162204ZtZk1 = c06oy.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue() && (aweme = this.o) != null) {
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy c921650Zyy = C921650Zyy.LIZ;
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
            liveLogParamLJFF.LIZ = CommonAdDataBaseUtils.LJJIII(this.o, Eh().j);
            liveLogParamLJFF.LIZIZ = "live_cell";
            liveLogParamLJFF.LJ = ui();
            liveLogParamLJFF.LIZJ("scene_id", "1017");
            liveLogParamLJFF.LIZJ("is_from_ad", String.valueOf(CommonAdDataBaseUtils.LJIIIZ(this.o)));
            liveLogParamLJFF.LIZJ("search_type", Eh().j);
            C295250Bay.LIZ(AwemeUtilsKt.LIZ(aweme), liveLogParamLJFF);
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ == null || roomLIZ.getLiveRoomMode() != 5) {
                c921650Zyy.LIZJ(liveLogParamLJFF);
            }
        }
        this.q = System.currentTimeMillis();
    }

    public final void vi() {
        Aweme aweme = this.o;
        if (aweme != null && this.q > 0) {
            Integer numValueOf = null;
            if (1 != 0) {
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy c921650Zyy = C921650Zyy.LIZ;
                LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                liveLogParamLJFF.LIZ = CommonAdDataBaseUtils.LJJIII(this.o, Eh().j);
                liveLogParamLJFF.LIZIZ = "live_cell";
                liveLogParamLJFF.LJ = ui();
                liveLogParamLJFF.LIZJ("scene_id", "1017");
                liveLogParamLJFF.LIZJ("is_from_ad", String.valueOf(CommonAdDataBaseUtils.LJIIIZ(this.o)));
                liveLogParamLJFF.LIZIZ(Long.valueOf(System.currentTimeMillis() - this.q), "duration");
                liveLogParamLJFF.LIZJ("search_type", Eh().j);
                Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ != null) {
                    numValueOf = Integer.valueOf(roomLIZ.getVRType());
                }
                liveLogParamLJFF.LIZ(numValueOf, "vr_type");
                Room roomLIZ2 = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ2 == null || roomLIZ2.getLiveRoomMode() != 5) {
                    c921650Zyy.LIZIZ("livesdk_live_window_duration_v2", liveLogParamLJFF);
                }
                this.q = 0L;
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        super.Sh(i);
        vi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.o = aweme;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            C06OY c06oy = this.p;
            int i = 0;
            if (c06oy == null || (interfaceC1162204ZtZk1 = c06oy.Zk1()) == null || !interfaceC1162204ZtZk1.getValue().booleanValue()) {
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
    }
}
