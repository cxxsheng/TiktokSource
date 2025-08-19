package com.ss.android.ugc.aweme.feed.widget.barrage;

import X.AbstractC925730a5Y;
import X.C06K4;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS109S0100000_22;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class PreviewLongPressGuideWidget extends AbstractC925730a5Y {
    public final Keva o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("repo_key_live_preview_long_press_guide_count", 1);
    public ViewGroup p;
    public DuxGuestureGuideLottieAnimationView q;
    public Disposable r;
    public Disposable s;

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2265;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id._0y3_res_0x7f0aaf6a;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        ui();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        vi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        ui();
    }

    public final void ui() {
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        this.r = null;
        Disposable disposable2 = this.s;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.s = null;
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(8);
        }
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, null);
        }
    }

    public final void vi() {
        int i;
        Keva keva = this.o;
        if (keva != null) {
            i = keva.getInt("repo_key_live_preview_long_press_guide_count", 0);
        } else {
            i = 0;
        }
        if (i < C06K4.LIZ().LJII()) {
            Disposable disposable = this.r;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable observableDelay = Observable.just("").delay(3L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.r = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 476), 175), new AConsumerS109S0100000_22((Function1) AFLambdaS378S0000000_20.get$arr$(137), 175));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        ui();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        super.Vh(i);
        vi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        ViewGroup viewGroup;
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.contentView;
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = null;
        if (view2 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kdm);
        } else {
            viewGroup = null;
        }
        this.p = viewGroup;
        View view3 = this.contentView;
        if (view3 != null) {
            duxGuestureGuideLottieAnimationView = (DuxGuestureGuideLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.p8r);
        }
        this.q = duxGuestureGuideLottieAnimationView;
        View view4 = this.contentView;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.kfl);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f A[PHI: r5
      0x009f: PHI (r5v1 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:39:0x009c, B:17:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC925810a5g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r2(com.bytedance.android.livesdkapi.depend.model.live.Room r10, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r11) {
        /*
            r9 = this;
            X.0aVv r0 = X.C06K4.LIZ()
            boolean r4 = r0.LJFF()
            r8 = 0
            if (r11 == 0) goto Laf
            java.lang.String r1 = r11.j
        Ld:
            r3 = 0
            if (r1 != 0) goto La1
            r6 = 0
        L11:
            if (r10 == 0) goto L9b
            boolean r0 = r10.isVsRoom()
            if (r0 != 0) goto L9b
            boolean r0 = r10.isMergeVSRoom()
            if (r0 != 0) goto L9b
            boolean r0 = r10.isMediaRoom()
            if (r0 != 0) goto L9b
            r5 = 1
        L26:
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r10.getRoomAuthStatus()
            if (r0 == 0) goto L9f
            boolean r7 = r0.isEnablePreviewDanmaku()
        L30:
            com.bytedance.keva.Keva r1 = r9.o
            if (r1 == 0) goto L99
            java.lang.String r0 = "repo_key_live_preview_long_press_guide_count"
            int r1 = r1.getInt(r0, r3)
        L3a:
            X.0aVv r0 = X.C06K4.LIZ()
            int r0 = r0.LJII()
            if (r1 >= r0) goto L97
            r2 = 1
        L45:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enterFromMerge: "
            r1.append(r0)
            if (r11 == 0) goto L52
            java.lang.String r8 = r11.j
        L52:
            r1.append(r8)
            java.lang.String r0 = ", isSettingEnable: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", isFeedEnable: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", isRoomEnable: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", isLimitALlow: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", isRoomAuthEnable: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "LivePreviewDanmakuUtil"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            if (r4 == 0) goto L96
            if (r6 == 0) goto L96
            if (r5 == 0) goto L96
            if (r7 == 0) goto L96
            if (r2 == 0) goto L96
            r3 = 1
        L96:
            return r3
        L97:
            r2 = 0
            goto L45
        L99:
            r1 = 0
            goto L3a
        L9b:
            r5 = 0
            if (r10 == 0) goto L9f
            goto L26
        L9f:
            r7 = 1
            goto L30
        La1:
            X.0aVv r0 = X.C06K4.LIZ()
            java.util.List r0 = r0.LJIIIIZZ()
            boolean r6 = r0.contains(r1)
            goto L11
        Laf:
            r1 = r8
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.barrage.PreviewLongPressGuideWidget.r2(com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext):boolean");
    }
}
