package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom;

import X.AnonymousClass0701;
import X.C05F3;
import X.C06ZD;
import X.C07JV;
import X.C07JX;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1883407Jd;
import X.C1883507Je;
import X.C1883907Ji;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC1784806s7;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.MultiCameraLinkerRoomTagView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS128S1100000_2;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class MultiCameraLinkeRoomEntranceWidget extends LiveRecyclableWidget {
    public MultiCameraLinkerRoomTagView a;
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d435b;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.b.clear();
        MultiCameraLinkerRoomTagView multiCameraLinkerRoomTagView = this.a;
        if (multiCameraLinkerRoomTagView != null) {
            multiCameraLinkerRoomTagView.i.clear();
        }
    }

    public final void Jg() {
        DataCenter dataCenter;
        MultiCameraLinkerRoomTagView multiCameraLinkerRoomTagView = this.a;
        if (multiCameraLinkerRoomTagView != null) {
            boolean zLIZIZ = multiCameraLinkerRoomTagView.LIZIZ(this.dataCenter, MultiCameraLinkerRoomTagView.Location.NO_TABS_ENTRANCE);
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                UtilityKotlinExtentionsKt.LJIJJLI(viewGroup, zLIZIZ);
            }
            if (zLIZIZ && (dataCenter = this.dataCenter) != null) {
                DataCenterExtensionsKt.LJFF(dataCenter, new ALambdaS834S0100000_3(this, 376));
            }
        }
    }

    public final void Ig() {
        Integer numValueOf;
        String str;
        Map mapMutableMapOf;
        Map<String, String> mapLIZ;
        DataCenter dataCenter = this.dataCenter;
        IRoom iRoomLJ = null;
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(numValueOf);
        if (c1631206KdLIZ != null) {
            c1631206KdLIZ.LIZIZ(MultiCameraPanelEvent.LIZIZ);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            iRoomLJ = C1883907Ji.LJ(dataCenter2);
        }
        if (RoomKt.LIZ(iRoomLJ)) {
            str = "livesdk_more_machine_icon_click";
        } else {
            str = "livesdk_relevant_live_icon_click";
        }
        if (RoomKt.LIZ(iRoomLJ)) {
            mapMutableMapOf = new LinkedHashMap();
        } else {
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("vs_icon_type", "only_relevant_live"));
        }
        if (C1883907Ji.LIZLLL(iRoomLJ) && (mapLIZ = C1883507Je.LIZ(this.dataCenter)) != null) {
            mapMutableMapOf.putAll(mapLIZ);
        }
        InterfaceC1702406ep<C06ZD> interfaceC1702406epLJIIJJI = AnonymousClass0701.LJIIJJI().LJIIJJI(this.dataCenter);
        if (interfaceC1702406epLJIIJJI != null) {
            interfaceC1702406epLJIIJJI.LIZ(new ALambdaS128S1100000_2(str, (String) mapMutableMapOf, (Map<String, String>) 4));
        }
        C1883407Jd.LIZ(this.dataCenter);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (MultiCameraLinkerRoomTagView) findViewById(R.id.zzv);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtLJJJJJL;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<Object> interfaceC1616790s4ABE;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe2;
        Disposable disposableLIZIZ = DataCenterExtensionsKt.LIZIZ(this.dataCenter, new ALambdaS834S0100000_3(this, 375));
        if (disposableLIZIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZIZ, this.b);
        }
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 861)));
        }
        InterfaceC1784806s7 interfaceC1784806s7LIZ = C07JX.LIZ(this.dataCenter);
        if (interfaceC1784806s7LIZ != null && (interfaceC1616790s4ABE = interfaceC1784806s7LIZ.bE()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABE.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3(this, 569))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.b);
        }
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtLJJJJJL = c07jvLJIJI.LJJJJJL()) != null && (observableOnValueChanged = interfaceC1162204ZtLJJJJJL.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 862), 559))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.b);
        }
    }
}
