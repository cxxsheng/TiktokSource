package com.ss.android.ugc.push.permission_dialog.pushnotification;

import X.C0X1P;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.core.content.ContextCompat;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class BasePushNotification<D> {
    public final Context context;
    public final AtomicBoolean isFirstShow;
    public Disposable timeoutDis;

    public boolean analysisParams(D d, String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        return true;
    }

    public boolean isCanShow() {
        return true;
    }

    public abstract void preShowNotification(D d, String str);

    public abstract void showNotification(D d, BitmapDrawable bitmapDrawable, String str);

    public final Context getContext() {
        return this.context;
    }

    public final AtomicBoolean isFirstShow() {
        return this.isFirstShow;
    }

    public BasePushNotification(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.isFirstShow = new AtomicBoolean(true);
    }

    public void downloadIconAndShow(String imageUrl, final Function1<? super Bitmap, Unit> function1) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imageUrl);
        lightenImageRequestBuilderLoad.with(this.context);
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08ZU
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                Function1<Bitmap, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(bitmap);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                Function1<Bitmap, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(null);
                }
            }
        });
    }

    public void showPushNotification(D d, String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        if (d != null && isCanShow() && analysisParams(d, taskName)) {
            preShowNotification(d, taskName);
        }
    }

    public final void setDownloadTimeout(long j, Function0<Unit> onTimeout) {
        Intrinsics.checkNotNullParameter(onTimeout, "onTimeout");
        Disposable disposable = this.timeoutDis;
        if (disposable != null) {
            disposable.dispose();
        }
        this.timeoutDis = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, onTimeout, (Function0<Unit>) 87), 174), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(651), 174));
    }

    public C0X1P buildChevronDuxPush(String title, String subTitle, String schema, BitmapDrawable bitmapDrawable) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(schema, "schema");
        C0X1P c0x1p = new C0X1P(this.context);
        c0x1p.LJ(title, subTitle);
        c0x1p.LJFF = 1;
        if (bitmapDrawable != null) {
            c0x1p.LJ = bitmapDrawable;
        }
        c0x1p.LJIIIZ = true;
        c0x1p.LJIIJJI = false;
        return c0x1p;
    }

    public static /* synthetic */ void setDownloadTimeout$default(BasePushNotification basePushNotification, long j, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                j = 1;
            }
            basePushNotification.setDownloadTimeout(j, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDownloadTimeout");
    }

    public C0X1P buildDuxPush(String title, String subTitle, String button, String schema, BitmapDrawable bitmapDrawable) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(schema, "schema");
        C0X1P c0x1p = new C0X1P(this.context);
        c0x1p.LJ(title, subTitle);
        c0x1p.LJFF = 2;
        if (bitmapDrawable != null) {
            c0x1p.LJ = bitmapDrawable;
        } else {
            c0x1p.LJ = ContextCompat.getDrawable(c0x1p.LIZ, R.drawable.__res_0x7f0851c8);
        }
        c0x1p.LJI = button;
        c0x1p.LJIIIZ = true;
        c0x1p.LJIIJJI = false;
        c0x1p.LIZJ(new ALambdaS150S1100000_25(schema, c0x1p, 17));
        return c0x1p;
    }
}
