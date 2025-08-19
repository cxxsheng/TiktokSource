package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.items;

import X.AbstractC1390060mAT;
import X.C1390030mAQ;
import X.C501180JeL;
import X.C510020Jsb;
import X.C528780Khl;
import X.C540160L0h;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.ScaleGestureLayout;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.widgetcompat.LineProgressBar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EcPhotoItemPreviewScene extends AbstractC1390060mAT {
    public final long c;
    public final Lazy d;
    public ScaleGestureLayout e;
    public final Lazy f;
    public final Lazy g;

    @Override // X.AbstractC2201941Azt
    public final void setUserVisibleHint(boolean z) {
        ScaleGestureLayout scaleGestureLayout;
        super.setUserVisibleHint(z);
        if (!z && (scaleGestureLayout = this.e) != null) {
            scaleGestureLayout.f11210m.reset();
            scaleGestureLayout.s = null;
            scaleGestureLayout.f11211t = null;
            scaleGestureLayout.LJII();
            scaleGestureLayout.invalidate();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Flower.Builder builder = new Flower.Builder();
        builder.with(getActivity());
        builder.into((SmartImageView) this.f.getValue());
        builder.localPath(this.a.LIZJ());
        builder.remoteUrl(this.a.LIZ.getPreviewUrl());
        builder.actualImageScaleType(ScaleType.FIT_CENTER);
        builder.bitmapConfig(Bitmap.Config.ARGB_8888);
        Context context = ((View) this.f.getValue()).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C528780Khl c528780Khl = this.a;
        builder.descriptor(C540160L0h.LIZIZ(context, c528780Khl.LIZIZ, c528780Khl.LIZ.getPreviewUrl()));
        builder.requestSize(((View) this.f.getValue()).getWidth(), ((View) this.f.getValue()).getHeight());
        builder.displayListener(new DummyImageDisplayListener() { // from class: X.0mJP
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                String message;
                Long lValueOf = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                C528780Khl c528780Khl2 = this.a;
                String str = c528780Khl2.LIZIZ;
                String strLIZIZ = c528780Khl2.LIZIZ();
                Long lValueOf2 = Long.valueOf(this.c);
                String message2 = null;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                EcMob.LJIJJ(-1, lValueOf, str, strLIZIZ, lValueOf2, message);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EcPhotoItemPreviewScene: ");
                sb.append(this.a);
                sb.append(", EcPhotoItemPreviewScene loadImage failed: ");
                if (th != null) {
                    message2 = th.getMessage();
                }
                sb.append(message2);
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                ((LineProgressBar) this.g.getValue()).LIZIZ();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                Integer numValueOf;
                ScaleGestureLayout scaleGestureLayout;
                Long lValueOf = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                C528780Khl c528780Khl2 = this.a;
                EcMob.LJIJJLI(lValueOf, Long.valueOf(this.c), c528780Khl2.LIZIZ, c528780Khl2.LIZIZ());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EcPhotoItemPreviewScene: ");
                sb.append(this.a);
                sb.append(", EcPhotoItemPreviewScene loadImage onComplete width: ");
                Integer numValueOf2 = null;
                if (imageInfo != null) {
                    numValueOf = Integer.valueOf(imageInfo.getWidth());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", height: ");
                if (imageInfo != null) {
                    numValueOf2 = Integer.valueOf(imageInfo.getHeight());
                }
                sb.append(numValueOf2);
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                if (imageInfo != null && (scaleGestureLayout = this.e) != null) {
                    scaleGestureLayout.LJIIIZ(imageInfo.getWidth(), imageInfo.getHeight());
                }
                ((LineProgressBar) this.g.getValue()).LIZIZ();
            }
        });
        Flower flowerBuild = builder.build();
        FlowerLoader.LIZ.getClass();
        FlowerLoader.LIZ(flowerBuild);
        ScaleGestureLayout scaleGestureLayout = (ScaleGestureLayout) requireViewById(R.id.jx0);
        this.e = scaleGestureLayout;
        if (scaleGestureLayout != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EcPhotoItemPreviewScene: ");
            sb.append(this.a);
            sb.append(", gestureLayout?.apply: width: ");
            sb.append(this.a.LJ());
            sb.append(", height: ");
            sb.append(this.a.LIZ());
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            if (this.a.LJ() != 0 && this.a.LIZ() != 0) {
                scaleGestureLayout.LJIIIZ(this.a.LJ(), this.a.LIZ());
            }
        }
        ((LineProgressBar) this.g.getValue()).LIZ();
        ((C1390030mAQ) this.d.getValue()).c.observe(this, new C510020Jsb(new ALambdaS913S0100000_29(this, 392)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcPhotoItemPreviewScene(C528780Khl curModel, long j) {
        super(curModel);
        Intrinsics.checkNotNullParameter(curModel, "curModel");
        this.c = j;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 501));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, LivePhotoEditExperiments.DEFAULT));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 499));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1dc1, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
