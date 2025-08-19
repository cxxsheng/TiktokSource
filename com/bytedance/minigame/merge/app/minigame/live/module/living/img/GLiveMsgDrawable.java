package com.bytedance.minigame.merge.app.minigame.live.module.living.img;

import X.C496360JRv;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.ALambdaS154S0400000_35;
import kotlin.jvm.internal.ALambdaS2S1202000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GLiveMsgDrawable extends BitmapDrawable {
    public final Context ctx;
    public volatile Drawable mDrawable;
    public final float mScale;
    public final float mTranslate;
    public final GameLiveServiceImpl service;
    public final int sizMargin;
    public final int sizMax;
    public final int sizMin;

    public final Context getCtx() {
        return this.ctx;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Drawable drawable = this.mDrawable;
        if (drawable == null) {
            return;
        }
        canvas.save();
        float f = this.mTranslate;
        canvas.translate(f / 2, -f);
        float f2 = this.mScale;
        canvas.scale(f2, f2);
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void updateDrawable2Show(Drawable drawable, TextView textView) {
        this.mDrawable = drawable;
        setBounds(0, 0, this.sizMax, this.sizMin);
        int i = this.sizMin;
        drawable.setBounds(0, 0, i, i);
        BdpPool.runOnMain(new ALambdaS866S0100000_35(textView, 196));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GLiveMsgDrawable(GameLiveServiceImpl service, TextView view, Drawable res, int i, int i2) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(res, "res");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        this(service, context, res, i, i2);
        updateDrawable2Show(res, view);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResImage updated：");
        sb.append(res);
        BdpLogger.d("GLive.client.m.living.ui.img", StringBuilderCache.release(sb));
    }

    public final void fetchImage(TextView textView, String str, int i, int i2, boolean z) {
        InputStream realStream = null;
        BdpResponseBody body = BdpNetworkManager.Companion.with(this.ctx).get(null, str, BdpFromSource.merge).getBody();
        if (body != null) {
            realStream = body.getRealStream();
        }
        if (realStream != null && realStream.available() > 0) {
            try {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.ctx.getResources(), realStream);
                this.service.getMUIHelper$minigame_ext_live_stream_release().getMMsgBitmapPool$minigame_ext_live_stream_release().put(str, new SoftReference<>(bitmapDrawable));
                BdpLogger.d("GLive.client.m.living.ui.img", "NetworkImage loaded：" + this.mDrawable);
                updateDrawable2Show(bitmapDrawable, textView);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.mi.l.mod.liv114.img.gli4", "fetim", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("GLive.client.m.living.ui.img", "NetworkImage load error", th);
                return;
            }
        }
        if (!z) {
            BdpLogger.w("GLive.client.m.living.ui.img", "NetworkImage failed trigger reload");
            fetchImage(textView, str, i, i2, true);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetworkImage failed：");
            sb.append(this.mDrawable);
            BdpLogger.e("GLive.client.m.living.ui.img", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLiveMsgDrawable(GameLiveServiceImpl service, Context ctx, Drawable drawable, int i, int i2) {
        super(ctx.getResources(), (Bitmap) null);
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.service = service;
        this.ctx = ctx;
        int iLIZIZ = (int) C496360JRv.LIZIZ(1.0f);
        this.sizMargin = iLIZIZ;
        int iMax = Math.max(i, i2);
        this.sizMax = iMax;
        int iMin = Math.min(i, i2);
        this.sizMin = iMin;
        this.mDrawable = drawable;
        setBounds(0, 0, 0, 0);
        Drawable drawable2 = this.mDrawable;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, 0, 0);
        }
        this.mTranslate = (r3 - iMin) / 2.0f;
        this.mScale = (iMax - (iLIZIZ * 2)) / iMin;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GLiveMsgDrawable(GameLiveServiceImpl service, TextView view, Drawable drawable, int i, int i2, String url) {
        Drawable drawable2;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        this(service, context, drawable, i, i2);
        SoftReference<Drawable> softReference = service.getMUIHelper$minigame_ext_live_stream_release().getMMsgBitmapPool$minigame_ext_live_stream_release().get(url);
        if (softReference != null && (drawable2 = softReference.get()) != null) {
            updateDrawable2Show(drawable2, view);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetworkImage reused：");
            sb.append(url);
            BdpLogger.d("GLive.client.m.living.ui.img", StringBuilderCache.release(sb));
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS2S1202000_35(this, view, url, i, i2, 0));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GLiveMsgDrawable(GameLiveServiceImpl service, TextView view, Drawable drawable, int i, int i2, File file) {
        Drawable drawable2;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(file, "file");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        this(service, context, drawable, i, i2);
        SoftReference<Drawable> softReference = service.getMUIHelper$minigame_ext_live_stream_release().getMMsgBitmapPool$minigame_ext_live_stream_release().get(file.getAbsolutePath());
        if (softReference != null && (drawable2 = softReference.get()) != null) {
            updateDrawable2Show(drawable2, view);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FileImage reused：");
            sb.append(file.getAbsolutePath());
            BdpLogger.d("GLive.client.m.living.ui.img", StringBuilderCache.release(sb));
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS154S0400000_35(this, file, service, view, 1));
    }
}
