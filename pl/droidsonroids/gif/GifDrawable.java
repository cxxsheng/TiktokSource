package pl.droidsonroids.gif;

import X.AbstractRunnableC2355301H1p;
import X.C2214821BfZ;
import X.C2355281H1n;
import X.C2355321H1r;
import X.HandlerC1239650iFs;
import X.InterfaceC1239660iFt;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.os.SystemClock;
import android.util.TypedValue;
import android.widget.MediaController;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import pl.droidsonroids.gif.GifDrawable;

/* loaded from: classes48.dex */
public class GifDrawable extends Drawable implements Animatable, MediaController.MediaPlayerControl {
    public final ScheduledThreadPoolExecutor a;
    public volatile boolean b;
    public long c;
    public final Rect d;
    public final Paint e;
    public final Bitmap f;
    public final GifInfoHandle g;
    public final ConcurrentLinkedQueue<InterfaceC1239660iFt> h;
    public ColorStateList i;
    public PorterDuffColorFilter j;
    public PorterDuff.Mode k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final HandlerC1239650iFs f14319m;
    public final C2355321H1r n;
    public final Rect o;
    public ScheduledFuture<?> p;
    public final int q;
    public final int r;

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getAudioSessionId() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getBufferPercentage() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.r;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.q;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean isPlaying() {
        return this.b;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.b;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        stop();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.e.getColorFilter();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getCurrentPosition() {
        return this.g.LIZLLL();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getDuration() {
        return this.g.LJ();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekBackward() {
        if (this.g.LJIIIZ() > 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekForward() {
        if (this.g.LJIIIZ() > 1) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.g.LJIIJJI() && this.e.getAlpha() >= 255) {
            return -1;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (!super.isStateful()) {
            ColorStateList colorStateList = this.i;
            if (colorStateList != null && colorStateList.isStateful()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        if (this.l && this.b) {
            long j = this.c;
            if (j != Long.MIN_VALUE) {
                long jMax = Math.max(0L, j - SystemClock.uptimeMillis());
                this.c = Long.MIN_VALUE;
                this.a.remove(this.n);
                this.p = this.a.schedule(this.n, jMax, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        synchronized (this) {
            if (!this.b) {
                return;
            }
            this.b = false;
            ScheduledFuture<?> scheduledFuture = this.p;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            QmiHandler.removeMessages2(this.f14319m, -1);
            this.g.LJIJ();
        }
    }

    public final String toString() {
        return String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, error: %d", Integer.valueOf(this.g.LJIIJ()), Integer.valueOf(this.g.LJFF()), Integer.valueOf(this.g.LJIIIZ()), Integer.valueOf(this.g.LJIIIIZZ()));
    }

    @Override // android.graphics.drawable.Animatable, android.widget.MediaController.MediaPlayerControl
    public final void start() {
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            long jLJIIZILJ = this.g.LJIIZILJ();
            if (this.l) {
                this.c = 0L;
                sendEmptyMessageAtTime(-1, 0L);
                return;
            }
            ScheduledFuture<?> scheduledFuture = this.p;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            QmiHandler.removeMessages2(this.f14319m, -1);
            this.p = this.a.schedule(this.n, Math.max(jLJIIZILJ, 0L), TimeUnit.MILLISECONDS);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.d.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.e.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.e.setColorFilter(colorFilter);
    }

    public GifDrawable(byte[] bArr) {
        this(new GifInfoHandle(bArr));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        this.e.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z) {
        this.e.setFilterBitmap(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.i = colorStateList;
        this.j = LIZ(colorStateList, this.k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.k = mode;
        this.j = LIZ(this.i, mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.i;
        if (colorStateList != null && (mode = this.k) != null) {
            this.j = LIZ(colorStateList, mode);
            return true;
        }
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void seekTo(final int i) {
        if (i >= 0) {
            this.a.execute(new AbstractRunnableC2355301H1p(this) { // from class: X.1H1q
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC2355301H1p
                public final void LIZ() {
                    GifDrawable gifDrawable = this.c;
                    gifDrawable.g.LJIJI(i, gifDrawable.f);
                    sendEmptyMessageAtTime(-1, 0L);
                }
            });
            return;
        }
        throw new IllegalArgumentException("Position is not positive");
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        if (this.j != null && this.e.getColorFilter() == null) {
            this.e.setColorFilter(this.j);
            z = true;
        } else {
            z = false;
        }
        canvas.drawBitmap(this.f, this.o, this.d, this.e);
        if (z) {
            this.e.setColorFilter(null);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.1H1p, X.1H1r] */
    public GifDrawable(GifInfoHandle gifInfoHandle) {
        this.b = true;
        this.c = Long.MIN_VALUE;
        this.d = new Rect();
        this.e = new Paint(6);
        this.h = new ConcurrentLinkedQueue<>();
        ?? r4 = new AbstractRunnableC2355301H1p(this) { // from class: X.1H1r
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC2355301H1p
            public final void LIZ() {
                GifDrawable gifDrawable = this.a;
                long jLJIILL = gifDrawable.g.LJIILL(gifDrawable.f);
                if (jLJIILL >= 0) {
                    this.a.c = SystemClock.uptimeMillis() + jLJIILL;
                    if (this.a.isVisible() && this.a.b) {
                        GifDrawable gifDrawable2 = this.a;
                        if (!gifDrawable2.l) {
                            gifDrawable2.a.remove(this);
                            GifDrawable gifDrawable3 = this.a;
                            gifDrawable3.p = gifDrawable3.a.schedule(this, jLJIILL, TimeUnit.MILLISECONDS);
                        }
                    }
                    if (!this.a.h.isEmpty() && this.a.g.LIZIZ() == this.a.g.LJIIIZ() - 1) {
                        GifDrawable gifDrawable4 = this.a;
                        HandlerC1239650iFs handlerC1239650iFs = gifDrawable4.f14319m;
                        int iLIZJ = gifDrawable4.g.LIZJ();
                        if (iLIZJ != 0 && iLIZJ >= gifDrawable4.g.LJI()) {
                            iLIZJ--;
                        }
                        handlerC1239650iFs.sendEmptyMessageAtTime(iLIZJ, this.a.c);
                    }
                } else {
                    GifDrawable gifDrawable5 = this.a;
                    gifDrawable5.c = Long.MIN_VALUE;
                    gifDrawable5.b = false;
                }
                if (this.a.isVisible() && !QmiHandler.hasMessages2(this.a.f14319m, -1)) {
                    sendEmptyMessageAtTime(-1, 0L);
                }
            }

            {
                super(this);
            }
        };
        this.n = r4;
        this.l = true;
        this.a = C2214821BfZ.LIZ;
        this.g = gifInfoHandle;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(gifInfoHandle.LJIIJ(), gifInfoHandle.LJFF(), Bitmap.Config.ARGB_8888);
        this.f = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.setHasAlpha(true ^ gifInfoHandle.LJIIJJI());
        this.o = new Rect(0, 0, gifInfoHandle.LJIIJ(), gifInfoHandle.LJFF());
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0iFs
            public final WeakReference<GifDrawable> r;

            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                this.r = new WeakReference<>(this);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    GifDrawable gifDrawable = this.r.get();
                    if (gifDrawable != null) {
                        if (message.what == -1) {
                            gifDrawable.invalidateSelf();
                        } else {
                            Iterator<InterfaceC1239660iFt> it = gifDrawable.h.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ();
                            }
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "GifDrawable_<init>_mInvalidationHandler");
        this.f14319m = (HandlerC1239650iFs) transmitHandler;
        r4.LIZ();
        this.q = gifInfoHandle.LJIIJ();
        this.r = gifInfoHandle.LJFF();
    }

    public final PorterDuffColorFilter LIZ(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (!this.l) {
            if (z) {
                if (z2) {
                    this.a.execute(new C2355281H1n(this, this));
                }
                if (visible) {
                    start();
                }
            } else if (visible) {
                stop();
                return visible;
            }
        }
        return visible;
    }

    public GifDrawable(Resources resources, int i) throws Resources.NotFoundException {
        float f;
        this(new GifInfoHandle(resources.openRawResourceFd(i)));
        TypedValue typedValue = new TypedValue();
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.density;
        if (i2 == 0) {
            i2 = BalanceExecutionNormalLow.ID;
        } else if (i2 == 65535) {
            i2 = 0;
        }
        int i3 = resources.getDisplayMetrics().densityDpi;
        if (i2 > 0 && i3 > 0) {
            f = i3 / i2;
        } else {
            f = 1.0f;
        }
        this.r = (int) (this.g.LJFF() * f);
        this.q = (int) (this.g.LJIIJ() * f);
    }
}
