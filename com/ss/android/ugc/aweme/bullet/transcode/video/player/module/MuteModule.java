package com.ss.android.ugc.aweme.bullet.transcode.video.player.module;

import X.C850710XIs;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.transcode.video.viewmodel.VideoStatusViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MuteModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MuteModule";
    }

    public MuteModule() {
        super(R.id.q11);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new BaseVideoPlayerPresenter() { // from class: X.08rZ
            public final AObjectS144S0100000_4 c = new AObjectS144S0100000_4(this, 24);

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                C09B3<Boolean> c09b3Yk1;
                super.onUnBind();
                VideoStatusViewModel videoStatusViewModelT = T();
                if (videoStatusViewModelT != null && (c09b3Yk1 = videoStatusViewModelT.Yk1()) != null) {
                    c09b3Yk1.removeObserver(this.c);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
            @Override // com.ss.android.ugc.aweme.bullet.transcode.video.player.module.BaseVideoPlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r4) {
                /*
                    r3 = this;
                    super.onBind(r4)
                    com.ss.android.ugc.aweme.bullet.transcode.video.viewmodel.VideoStatusViewModel r0 = r3.T()
                    if (r0 == 0) goto L1c
                    X.09B3 r2 = r0.Yk1()
                    if (r2 == 0) goto L1c
                    com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r3.getQContext()
                    androidx.fragment.app.FragmentActivity r1 = r0.activity()
                    Y.AObjectS144S0100000_4 r0 = r3.c
                    r2.observe(r1, r0)
                L1c:
                    com.ss.android.ugc.aweme.bullet.transcode.video.viewmodel.VideoStatusViewModel r0 = r3.T()
                    if (r0 == 0) goto L40
                    X.09B3 r2 = r0.Yk1()
                    if (r2 == 0) goto L40
                    X.0tow r0 = r3.a
                    if (r0 == 0) goto L4f
                    X.09DR r0 = r0.getPlayer()
                    if (r0 == 0) goto L4f
                    boolean r1 = r0.isMute()
                    r0 = 1
                    if (r1 != r0) goto L4f
                L39:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r2.setValue(r0)
                L40:
                    android.view.View r2 = r3.getView()
                    Y.ACListenerS42S0100000_4 r1 = new Y.ACListenerS42S0100000_4
                    r0 = 162(0xa2, float:2.27E-43)
                    r1.<init>(r3, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
                    return
                L4f:
                    r0 = 0
                    goto L39
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2291008rZ.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        ImageView imageView = new ImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams((int) C850710XIs.LIZIZ(20), (int) C850710XIs.LIZIZ(20)));
        imageView.setImageResource(R.drawable.__res_0x7f082ee2);
        imageView.setColorFilter(colorMatrixColorFilter);
        return imageView;
    }
}
