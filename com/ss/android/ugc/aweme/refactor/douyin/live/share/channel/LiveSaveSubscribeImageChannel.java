package com.ss.android.ugc.aweme.refactor.douyin.live.share.channel;

import X.C0HUO;
import X.C0HUR;
import X.C1295704vQ;
import X.C14NT;
import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import X.C20732615xp;
import Y.AConsumerS129S0100000_42;
import Y.AFunctionS474S0100000_42;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.AbstractChannel;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveSaveSubscribeImageChannel extends AbstractChannel {
    public final C20732615xp a;
    public final View b;
    public final C14NT c;
    public final CompositeDisposable d;

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f08530b;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIIJJI(C20693115rS content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIILIIL(C20693015rR content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean isInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return "generate_image";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "保存至相册";
    }

    public final void LJ(Context context) {
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.15xo
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<Bitmap> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Lighten.load(this.LIZ.a.LIZLLL()).loadBitmap(new ImageLoadListener() { // from class: X.0GIU
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCanceled() {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onProgress(float f) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        C1275970jCS.LIZ(bitmap);
                        if (bitmap == null) {
                            it.onError(new Throwable("bg bitmap empty"));
                        } else {
                            it.onSuccess(bitmap);
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        if (th != null) {
                            it.onError(th);
                        } else {
                            it.onError(new Throwable("bg onFailed"));
                        }
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        this.d.add(singleCreate.subscribeOn(Schedulers.io()).map(new AFunctionS474S0100000_42(new ALambdaS926S0100000_42(this, 473), 29)).map(new AFunctionS474S0100000_42(new ALambdaS926S0100000_42(this, 474), 29)).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(context, this, 79), 87), new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(context, this, 80), 87)));
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, final Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 29 && ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            C0HUO.LIZ(C1295704vQ.LIZ(context), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new C0HUR() { // from class: X.15xn
                @Override // X.C0HUR
                public final void onGranted() {
                    this.LJ(context);
                }

                @Override // X.C0HUR
                public final void onDenied() {
                    DuxToast.showText(context, "保存失败，无存储权限");
                    this.c.LIZ(new Throwable("保存失败，无存储权限"));
                }
            });
            return true;
        }
        LJ(context);
        return true;
    }

    public LiveSaveSubscribeImageChannel(C20732615xp param, View view, C14NT callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = param;
        this.b = view;
        this.c = callback;
        this.d = new CompositeDisposable();
    }
}
