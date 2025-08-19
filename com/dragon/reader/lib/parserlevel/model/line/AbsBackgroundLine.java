package com.dragon.reader.lib.parserlevel.model.line;

import Y.ACallableS407S0100000_20;
import Y.AConsumerS124S0100000_37;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.model.BreakType;
import com.dragon.reader.lib.parserlevel.model.line.AbsBackgroundLine;
import com.dragon.reader.lib.util.ReaderLog;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes43.dex */
public abstract class AbsBackgroundLine extends AbsDragonLine {

    /* renamed from: t, reason: collision with root package name */
    public static final String f8158t;
    public static final Rect u;
    public static final Rect v;
    public BreakType breakBefore;
    public Disposable p;
    public Bitmap q;
    public Paint r;
    public BreakType s;

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public float getMarkingHeight(ReaderClient readerClient) {
        return 0.0f;
    }

    public abstract Single<Bitmap> loadBitmap(IDragonRenderArgs iDragonRenderArgs, String str);

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public float measuredHeight() {
        return 0.0f;
    }

    public abstract void prepareRender(IDragonRenderArgs iDragonRenderArgs);

    public final BreakType getBreakAfter() {
        return this.s;
    }

    public final BreakType getBreakBefore() {
        return this.breakBefore;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public RectF computerRenderRectF() {
        return getRenderRectF();
    }

    public AbsBackgroundLine() {
        BreakType breakType = BreakType.Auto;
        this.breakBefore = breakType;
        this.s = breakType;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReaderLog");
        sb.append("-render-");
        sb.append("AbsBackgroundLine");
        f8158t = StringBuilderCache.release(sb);
        u = new Rect();
        v = new Rect();
    }

    public final void finalize() {
        if (this.q != null) {
            String str = f8158t;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Finalized without recycle (");
            sb.append(this);
            sb.append(')');
            ReaderLog.error(str, StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public final void recycle() {
        String str = f8158t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" recycle");
        ReaderLog.LIZ(3, str, StringBuilderCache.release(sb), new Object[0]);
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = null;
        this.q = null;
        this.r = null;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{chapterId=");
        sb.append(getParentPage().getChapterId());
        sb.append(", pageIndex=");
        sb.append(getParentPage().getIndex());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setBreakAfter(BreakType breakType) {
        this.s = breakType;
    }

    public final void setBreakBefore(BreakType breakType) {
        this.breakBefore = breakType;
    }

    /* renamed from: com.dragon.reader.lib.parserlevel.model.line.AbsBackgroundLine$asyncLoadBitmap$1, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReference implements Function1<Bitmap, Unit> {
        public AnonymousClass1(AbsBackgroundLine absBackgroundLine) {
            super(1, absBackgroundLine);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "onBitmapLoaded";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(AbsBackgroundLine.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "onBitmapLoaded(Landroid/graphics/Bitmap;)V";
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Bitmap bitmap) {
            ((AbsBackgroundLine) this.receiver).onBitmapLoaded(bitmap);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke2(bitmap);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.dragon.reader.lib.parserlevel.model.line.AbsBackgroundLine$asyncLoadBitmap$4, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass4 extends FunctionReference implements Function1<Bitmap, Unit> {
        public AnonymousClass4(AbsBackgroundLine absBackgroundLine) {
            super(1, absBackgroundLine);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "onBitmapLoaded";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(AbsBackgroundLine.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "onBitmapLoaded(Landroid/graphics/Bitmap;)V";
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Bitmap bitmap) {
            ((AbsBackgroundLine) this.receiver).onBitmapLoaded(bitmap);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke2(bitmap);
            return Unit.INSTANCE;
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public void onDetachToPageView(View view) {
        super.onDetachToPageView(view);
        recycle();
    }

    public final void onBitmapLoaded(Bitmap bitmap) {
        this.q = bitmap;
        Paint paint = new Paint();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setAlpha(204);
        paint.setStyle(Paint.Style.FILL);
        this.r = paint;
        View attachedView = getParentPage().getAttachedView();
        if (attachedView != null) {
            attachedView.invalidate();
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public void onRender(IDragonRenderArgs iDragonRenderArgs) {
        Rect rect;
        IReaderConfig readerConfig;
        Paint paint;
        Bitmap bitmap = this.q;
        if (bitmap != null) {
            IReaderConfig readerConfig2 = iDragonRenderArgs.getReaderClient().getReaderConfig();
            Intrinsics.checkExpressionValueIsNotNull(readerConfig2, "args.readerClient.readerConfig");
            float pageBackgroundClipThreshold = readerConfig2.getPageBackgroundClipThreshold();
            Canvas canvas = iDragonRenderArgs.getCanvas();
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            float width2 = (width * 1.0f) / bitmap.getWidth();
            float height2 = bitmap.getHeight() * width2;
            float f = height;
            if (height2 <= f) {
                v.set(0, 0, width, (int) height2);
            } else {
                float f2 = height2 - f;
                if (f2 > f * pageBackgroundClipThreshold) {
                    int width3 = (width - ((bitmap.getWidth() * height) / bitmap.getHeight())) / 2;
                    v.set(width3, 0, width - width3, height);
                } else {
                    int i = (int) ((f2 / 2) / width2);
                    rect = u;
                    rect.set(0, i, bitmap.getWidth(), bitmap.getHeight() - i);
                    v.set(0, 0, width, height);
                    Rect rect2 = v;
                    canvas.drawBitmap(bitmap, rect, rect2, (Paint) null);
                    readerConfig = iDragonRenderArgs.getReaderClient().getReaderConfig();
                    Intrinsics.checkExpressionValueIsNotNull(readerConfig, "args.readerClient.readerConfig");
                    if (readerConfig.getTheme() != 5 && (paint = this.r) != null) {
                        canvas.drawRect(rect2, paint);
                        return;
                    }
                    return;
                }
            }
            rect = null;
            Rect rect22 = v;
            canvas.drawBitmap(bitmap, rect, rect22, (Paint) null);
            readerConfig = iDragonRenderArgs.getReaderClient().getReaderConfig();
            Intrinsics.checkExpressionValueIsNotNull(readerConfig, "args.readerClient.readerConfig");
            if (readerConfig.getTheme() != 5) {
                return;
            } else {
                return;
            }
        }
        prepareRender(iDragonRenderArgs);
    }

    public final void asyncLoadBitmap(IDragonRenderArgs iDragonRenderArgs, String str) {
        if (str.length() != 0 && this.q == null && this.p == null) {
            this.p = loadBitmap(iDragonRenderArgs, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new AnonymousClass1(this), 30), new Consumer<Throwable>() { // from class: X.1Bi0
                @Override // io.reactivex.functions.Consumer
                public final void accept(Throwable th) {
                    String str2 = AbsBackgroundLine.f8158t;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load bitmap error:");
                    sb.append(Log.getStackTraceString(th));
                    ReaderLog.error(str2, StringBuilderCache.release(sb), new Object[0]);
                }
            });
        }
    }

    public final void asyncLoadBitmap(IDragonRenderArgs iDragonRenderArgs, byte[] bArr) {
        if (bArr != null && this.q == null && this.p == null) {
            this.p = Single.fromCallable(new ACallableS407S0100000_20(bArr, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new AnonymousClass4(this), 30), new Consumer<Throwable>() { // from class: X.1Bi1
                @Override // io.reactivex.functions.Consumer
                public final void accept(Throwable th) {
                    String str = AbsBackgroundLine.f8158t;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load bitmap error:");
                    sb.append(Log.getStackTraceString(th));
                    ReaderLog.error(str, StringBuilderCache.release(sb), new Object[0]);
                }
            });
        }
    }
}
