package com.ss.android.ugc.closefriends.camera.ui;

import X.C1770800w4Z;
import X.C1771850w6G;
import X.C1772870w7u;
import X.C1795780wir;
import Y.AConsumerS122S0100000_35;
import Y.AFunctionS467S0100000_35;
import android.R;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.closefriends.camera.utils.CloseUtils;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentCameraOpenFrameWidget implements ByteXGenericLifecycleObserver {
    public final FrameLayout a;
    public final LifecycleOwner b;
    public final ImageView c;
    public Disposable d;
    public Bitmap e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final void LIZIZ() {
        Bitmap bitmap = this.e;
        if (bitmap != null) {
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setImageResource(R.color.transparent);
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        this.e = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LIZIZ();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b.getLifecycle().removeObserver(this);
    }

    public final void LIZ() {
        boolean z;
        if (C1795780wir.LIZ().LJIIIIZZ().LJIIL() && CloseUtils.LIZLLL(CukaieManifest.LIZ())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1771850w6G.LJI("moment_pull", "enter frame, bind widget and show");
            Keva keva = C1770800w4Z.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show frame, preload=");
            sb.append(false);
            C1771850w6G.LJII(StringBuilderCache.release(sb));
            String strLIZ = C1770800w4Z.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("show frame, framePath=");
            sb2.append(strLIZ);
            C1771850w6G.LJII(StringBuilderCache.release(sb2));
            ImageView imageView = this.c;
            if (imageView != null && strLIZ.length() > 0) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File(strLIZ));
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.display();
            }
            Disposable disposable = this.d;
            if (disposable != null) {
                disposable.dispose();
            }
            this.d = Observable.fromCallable(new Callable() { // from class: X.0maf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    boolean z2 = false;
                    if (C1771910w6M.LIZ.getInt("selected_filter", 0) != 0) {
                        z2 = true;
                    }
                    return Boolean.valueOf(z2);
                }
            }).flatMap(new AFunctionS467S0100000_35(AFLambdaS393S0000000_35.get$arr$(73), 8)).subscribeOn(Schedulers.io()).onErrorReturnItem(Unit.INSTANCE).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 183), 30), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(645), 30));
            return;
        }
        C1771850w6G.LJI("moment_pull", "enter frame, bind widget, not show");
        C1772870w7u.LJIIIIZZ(this.a);
    }

    public MomentCameraOpenFrameWidget(FrameLayout parent, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = parent;
        this.b = lifecycleOwner;
        ImageView imageView = new ImageView(parent.getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        parent.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        this.c = imageView;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
