package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom;

import X.C05F3;
import X.C07JX;
import X.C1704906fE;
import X.InterfaceC1616790s4A;
import X.InterfaceC1784806s7;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.MultiCameraLinkerRoomTagView;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiCameraLinkedRoomTabsEntrance extends LiveRecyclableWidget {
    public MultiCameraLinkerRoomTagView a;
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e79;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        MultiCameraLinkerRoomTagView multiCameraLinkerRoomTagView = this.a;
        if (multiCameraLinkerRoomTagView != null) {
            multiCameraLinkerRoomTagView.i.clear();
        }
        this.b.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (MultiCameraLinkerRoomTagView) findViewById(R.id.qk3);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (!LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && FoldScreenUtils.LJFF() && VSSettingKeys.LIVE_MATCHROOM_MULITITAB_FOLDSCREEN_ENABLE.getValue().booleanValue()) {
            C1704906fE.LJIIIIZZ().LIZ();
            MultiTabManagerImpl multiTabManagerImpl = MultiTabManagerImpl.LIZ;
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            multiTabManagerImpl.LIZIZ(contentView, newConfig);
        }
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Context context;
        Resources resources;
        InterfaceC1616790s4A<Object> interfaceC1616790s4ABE;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        Disposable disposableLIZIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (disposableLIZIZ = DataCenterExtensionsKt.LIZIZ(dataCenter, new ALambdaS834S0100000_3(this, 378))) != null) {
            RxUtilKt.LIZIZ(disposableLIZIZ, this.b);
        }
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 866)));
        }
        InterfaceC1784806s7 interfaceC1784806s7LIZ = C07JX.LIZ(this.dataCenter);
        if (interfaceC1784806s7LIZ != null && (interfaceC1616790s4ABE = interfaceC1784806s7LIZ.bE()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABE.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3(this, 571))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.b);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            DataCenterExtensionsKt.LJFF(dataCenter2, new ALambdaS834S0100000_3(this, 379));
        }
        if (!LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && (context = this.context) != null && (resources = context.getResources()) != null && resources.getConfiguration() != null && FoldScreenUtils.LJFF() && VSSettingKeys.LIVE_MATCHROOM_MULITITAB_FOLDSCREEN_ENABLE.getValue().booleanValue()) {
            C1704906fE.LJIIIIZZ().LIZ();
            MultiTabManagerImpl multiTabManagerImpl = MultiTabManagerImpl.LIZ;
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            Configuration configuration = this.context.getResources().getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
            multiTabManagerImpl.LIZIZ(contentView, configuration);
        }
    }
}
