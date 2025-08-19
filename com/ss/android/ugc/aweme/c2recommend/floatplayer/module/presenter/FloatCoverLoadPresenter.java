package com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter;

import android.view.View;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.FloatCoverLoadPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FloatCoverLoadPresenter extends AbsFloatWindowPresenter {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 169));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 170));

    public final View Y() {
        return (View) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ((SimpleDraweeView) this.f.getValue()).setImageRequest(null);
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void V() {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        Y().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0tmd
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = i3 - i;
                Ref.IntRef intRef3 = intRef;
                if (i9 != intRef3.element || i4 - i2 != intRef2.element) {
                    intRef3.element = i9;
                    intRef2.element = i4 - i2;
                    View view2 = (View) this.f.getValue();
                    final FloatCoverLoadPresenter floatCoverLoadPresenter = this;
                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0tme
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            floatCoverLoadPresenter.Z();
                        }
                    });
                }
            }
        });
    }

    public final void Z() {
        Video video;
        UrlModel cover;
        ScaleType scaleType;
        Aweme aweme = this.b;
        if (aweme != null && (video = aweme.getVideo()) != null && (cover = video.getCover()) != null) {
            float fIntValue = cover.getWidth().intValue();
            Integer height = cover.getHeight();
            Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
            float fFloatValue = fIntValue / height.floatValue();
            int height2 = Y().getHeight();
            int width = Y().getWidth();
            float f = 10000;
            if (Math.abs(((int) (fFloatValue * f)) - ((int) (f * 0.5625f))) <= 10) {
                width = (int) (Y().getHeight() * fFloatValue);
                if (width <= Y().getWidth()) {
                    width = Y().getWidth();
                }
                scaleType = ScaleType.CENTER_CROP;
            } else {
                height2 = (int) (Y().getWidth() / fFloatValue);
                scaleType = ScaleType.FIT_CENTER;
            }
            ((SmartImageView) this.f.getValue()).setActualImageScaleType(scaleType);
            ViewExKt.updateLayout((View) this.f.getValue(), width, height2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(X.C1682640tmN r5) {
        /*
            r4 = this;
            java.lang.String r0 = "awemeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4.Z()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r5.LIZ
            boolean r0 = r3.isLive()
            if (r0 == 0) goto L4d
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r3.getLiveRoom()
            if (r0 == 0) goto L79
            com.bytedance.android.live.api.IImageModel r0 = r0.getCover()
            if (r0 == 0) goto L79
            X.08hE r1 = new X.08hE
            java.lang.String r2 = r0.getUri()
            java.util.List r0 = r0.getUrls()
            r1.<init>(r2, r0)
        L29:
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
            java.lang.String r0 = "float_cover"
            r1.callerId(r0)
            int r0 = com.ss.android.ugc.aweme.o.c2feed.core.exp.C2CoverFadeDurationExp.LIZ()
            if (r0 < 0) goto L3e
            int r0 = com.ss.android.ugc.aweme.o.c2feed.core.exp.C2CoverFadeDurationExp.LIZ()
            r1.LJIILLIIL = r0
        L3e:
            kotlin.Lazy r0 = r4.f
            java.lang.Object r0 = r0.getValue()
            com.bytedance.lighten.loader.SmartImageView r0 = (com.bytedance.lighten.loader.SmartImageView) r0
            r1.into(r0)
            r1.display()
            return
        L4d:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r3.getVideo()
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto L79
            java.util.List r2 = r0.getUrlList()
            if (r2 == 0) goto L79
            X.08hE r1 = new X.08hE
            com.ss.android.ugc.aweme.feed.model.Video r0 = r3.getVideo()
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.getUri()
            if (r0 != 0) goto L75
        L73:
            java.lang.String r0 = ""
        L75:
            r1.<init>(r0, r2)
            goto L29
        L79:
            r1 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.FloatCoverLoadPresenter.X(X.0tmN):void");
    }
}
