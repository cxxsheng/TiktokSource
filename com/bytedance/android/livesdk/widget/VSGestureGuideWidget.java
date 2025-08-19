package com.bytedance.android.livesdk.widget;

import X.C289910BHu;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;

/* loaded from: classes34.dex */
public final class VSGestureGuideWidget extends LiveWidget implements View.OnTouchListener {
    public Disposable a;
    public HSImageView b;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43b2;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.a;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.a;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.a = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r4 = this;
            super.onCreate()
            android.view.View r1 = r4.contentView
            r0 = 2131379821(0x7f0a466d, float:1.8379913E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.android.live.core.widget.HSImageView r0 = (com.bytedance.android.live.core.widget.HSImageView) r0
            r4.b = r0
            android.view.View r0 = r4.contentView
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r0, r4)
            java.lang.Class<com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService> r0 = com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService r1 = (com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService) r1
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.dataCenter
            X.06XK r0 = r1.provideVSPlayerViewControlService(r0)
            if (r0 == 0) goto L5f
            X.06YB r0 = r0.provideContext()
            if (r0 == 0) goto L5f
            X.04Zt r0 = r0.cl1()
            if (r0 == 0) goto L5f
            io.reactivex.Observable r2 = r0.onValueChanged()
            if (r2 == 0) goto L5f
            r0 = 88
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r1 = kotlin.jvm.internal.AFLambdaS354S0000000_2.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r1 = (kotlin.jvm.internal.AFLambdaS354S0000000_2) r1
            X.06B9 r0 = new X.06B9
            r0.<init>(r1)
            io.reactivex.Observable r3 = r2.filter(r0)
            if (r3 == 0) goto L5f
            kotlin.jvm.internal.ALambdaS887S0100000_3 r2 = new kotlin.jvm.internal.ALambdaS887S0100000_3
            r0 = 966(0x3c6, float:1.354E-42)
            r2.<init>(r4, r0)
            Y.AConsumerS91S0100000_3 r1 = new Y.AConsumerS91S0100000_3
            r0 = 627(0x273, float:8.79E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
        L5c:
            r4.a = r0
            return
        L5f:
            r0 = 0
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.VSGestureGuideWidget.onCreate():void");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.contentView.getVisibility() == 0) {
            this.contentView.setVisibility(8);
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.VS_SHOW_GESTURE_GUIDE;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            return false;
        }
        return false;
    }
}
