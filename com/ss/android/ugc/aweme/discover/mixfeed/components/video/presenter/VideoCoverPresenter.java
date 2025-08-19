package com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter;

import X.AbstractC870630Xys;
import X.C1184770gpM;
import X.C1227850hwq;
import X.C1883260yzx;
import X.C1I11;
import X.C866660XsT;
import X.C866680XsV;
import X.C868200Xux;
import X.C870650Xyu;
import X.InterfaceC1297170jke;
import X.InterfaceC864550Xp4;
import Y.AObjectS159S0100000_21;
import android.graphics.drawable.Animatable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoCoverPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel.VideoPlayState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoCoverPresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;
    public final Lazy e;
    public final AObjectS159S0100000_21 f;
    public Observer<C1I11> g;
    public final C870650Xyu h;

    public final RemoteImageView W() {
        return (RemoteImageView) this.e.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X() {
        String aid;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showVideoCover, aid=");
        C866660XsT c866660XsT = (C866660XsT) this.b;
        if (c866660XsT != null && (aweme = c866660XsT.a) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        RemoteImageView remoteImageViewW = W();
        if (remoteImageViewW != null) {
            remoteImageViewW.setVisibility(0);
        }
    }

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1184770gpM<VideoPlayState> c1184770gpM;
        super.onUnBind();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.g;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
        C866680XsV c866680XsV = (C866680XsV) this.d.getValue();
        if (c866680XsV != null && (c1184770gpM = c866680XsV.b) != null) {
            c1184770gpM.removeObserver(this.f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Xyu] */
    public VideoCoverPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 350));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 351));
        this.f = new AObjectS159S0100000_21(this, 178);
        this.h = new InterfaceC1297170jke(this) { // from class: X.0Xyu
            public final /* synthetic */ VideoCoverPresenter<S> LIZ;

            {
                this.LIZ = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1297170jke
            public final void onChange(C1I11 windowSizeUpdate) {
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                VideoCoverPresenter<S> videoCoverPresenter = this.LIZ;
                videoCoverPresenter.V((C866660XsT) videoCoverPresenter.b, windowSizeUpdate.LIZIZ);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT moduleModel) {
        View view;
        C1184770gpM<VideoPlayState> c1184770gpM;
        Aweme aweme;
        Video video;
        Video video2;
        UrlModel originCover;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        Fragment fragment = QPresenterKt.getFragment(this);
        if (fragment != null) {
            view = fragment.getView();
        } else {
            view = null;
        }
        C1227850hwq c1227850hwq = new C1227850hwq(view);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        C870650Xyu c870650Xyu = this.h;
        duxWindowAdaptManager.getClass();
        this.g = DuxWindowAdaptManager.LJ(c1227850hwq, true, c870650Xyu);
        C866660XsT c866660XsT = (C866660XsT) this.b;
        if (c866660XsT != null && (aweme = c866660XsT.a) != null && (((video = aweme.getVideo()) == null || video.getResetCover() == null) && (video2 = aweme.getVideo()) != null && (originCover = video2.getOriginCover()) != null)) {
            RemoteImageView remoteImageViewW = W();
            RemoteImageView remoteImageViewW2 = W();
            Intrinsics.checkNotNull(remoteImageViewW2);
            int width = remoteImageViewW2.getWidth();
            RemoteImageView remoteImageViewW3 = W();
            Intrinsics.checkNotNull(remoteImageViewW3);
            C1883260yzx.LIZ(remoteImageViewW, originCover, width, remoteImageViewW3.getHeight(), null, new ControllerListener<ImageInfo>() { // from class: X.0Qda
                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String id, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageFailed(String id, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String id) {
                    Intrinsics.checkNotNullParameter(id, "id");
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String id, Object callerContext) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(callerContext, "callerContext");
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageSet(String id, ImageInfo imageInfo) {
                    Intrinsics.checkNotNullParameter(id, "id");
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String id, ImageInfo imageInfo, Animatable animatable) {
                    Intrinsics.checkNotNullParameter(id, "id");
                }
            }, "search_ai_video");
        }
        V((C866660XsT) this.b, null);
        X();
        C866680XsV c866680XsV = (C866680XsV) this.d.getValue();
        if (c866680XsV != null && (c1184770gpM = c866680XsV.b) != null) {
            c1184770gpM.observe(getQContext().lifecycleOwner(), this.f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(X.C866660XsT r5, com.bytedance.dux.window.bean.AvailableWindowSize r6) {
        /*
            r4 = this;
            T r0 = r4.b
            X.0XsT r0 = (X.C866660XsT) r0
            r3 = 0
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.a
        L9:
            if (r5 == 0) goto L7e
            if (r1 == 0) goto L7e
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r4.W()
            if (r0 == 0) goto L17
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
        L17:
            X.0Xsa r0 = r5.h
            android.util.Size r2 = r0.LIZIZ(r1, r6)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[updateVideoContainerSize] width="
            r1.append(r0)
            int r0 = r2.getWidth()
            r1.append(r0)
            java.lang.String r0 = ", height="
            r1.append(r0)
            int r0 = r2.getHeight()
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "VIDEO_COVER"
            X.C868200Xux.LIZ(r0, r1)
            if (r3 == 0) goto L55
            int r0 = r2.getWidth()
            r3.width = r0
            int r0 = r2.getHeight()
            r3.height = r0
        L55:
            boolean r0 = r3 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L75
            r2 = r3
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            if (r2 == 0) goto L75
            com.ss.android.ugc.aweme.discover.mixfeed.components.video.model.MediaAlignPosition r0 = r5.g
            if (r0 == 0) goto L83
            int[] r1 = X.C0ULB.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L7f
            r0 = 2
            if (r1 != r0) goto L83
            r0 = 8388613(0x800005, float:1.175495E-38)
        L73:
            r2.gravity = r0
        L75:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r4.W()
            if (r0 == 0) goto L7e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r3)
        L7e:
            return
        L7f:
            r0 = 8388611(0x800003, float:1.1754948E-38)
            goto L73
        L83:
            r0 = 17
            goto L73
        L86:
            r1 = r3
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoCoverPresenter.V(X.0XsT, com.bytedance.dux.window.bean.AvailableWindowSize):void");
    }
}
