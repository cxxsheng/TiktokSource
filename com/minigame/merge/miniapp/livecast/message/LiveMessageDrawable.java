package com.minigame.merge.miniapp.livecast.message;

import X.C1774210wA4;
import X.C1774220wA5;
import X.C496360JRv;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LiveMessageDrawable extends BitmapDrawable {
    public final Context LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final float LJFF;
    public volatile Drawable LJI;

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Drawable drawable = this.LJI;
        if (drawable == null) {
            return;
        }
        canvas.save();
        float f = this.LJ;
        canvas.translate(f / 2, f);
        float f2 = this.LJFF;
        canvas.scale(f2, f2);
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void LIZIZ(Drawable drawable, TextView textView) {
        this.LJI = drawable;
        int i = this.LIZJ;
        setBounds(0, 0, i, i);
        int i2 = this.LIZLLL;
        drawable.setBounds(0, 0, i2, i2);
        BdpPool.runOnMain(new ALambdaS866S0100000_35(textView, 213));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMessageDrawable(Context ctx, Drawable drawable, int i, int i2) {
        super(ctx.getResources(), (Bitmap) null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = "LiveMessageDrawable";
        int iLIZIZ = (int) C496360JRv.LIZIZ(1.0f);
        int iMax = Math.max(i, i2);
        this.LIZJ = iMax;
        int iMin = Math.min(i, i2);
        this.LIZLLL = iMin;
        this.LJI = drawable;
        setBounds(0, 0, 0, 0);
        Drawable drawable2 = this.LJI;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, 0, 0);
        }
        this.LJ = (r3 - iMin) / 2.0f;
        this.LJFF = (iMax - (iLIZIZ * 2)) / iMin;
    }

    public final void LIZ(TextView textView, String path, int i, int i2, boolean z) {
        InputStream realStream = null;
        BdpResponseBody body = BdpNetworkManager.Companion.with(this.LIZ).get(null, path, BdpFromSource.merge).getBody();
        if (body != null) {
            realStream = body.getRealStream();
        }
        if (realStream != null && realStream.available() > 0) {
            try {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.LIZ.getResources(), realStream);
                C1774210wA4 c1774210wA4 = C1774220wA5.LIZ;
                Intrinsics.checkNotNullParameter(path, "path");
                C1774220wA5.LIZIZ.put(path, new SoftReference<>(bitmapDrawable));
                BdpLogger.d(this.LIZIZ, "NetworkImage loaded：" + this.LJI);
                LIZIZ(bitmapDrawable, textView);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.liv7.mes.liv352", "fetim", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e(this.LIZIZ, "NetworkImage load error", th);
                return;
            }
        }
        if (!z) {
            BdpLogger.w(this.LIZIZ, "NetworkImage failed trigger reload");
            LIZ(textView, path, i, i2, true);
            return;
        }
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetworkImage failed：");
        sb.append(this.LJI);
        BdpLogger.e(str, StringBuilderCache.release(sb));
    }
}
