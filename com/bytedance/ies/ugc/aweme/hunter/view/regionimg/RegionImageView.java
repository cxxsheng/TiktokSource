package com.bytedance.ies.ugc.aweme.hunter.view.regionimg;

import X.AbstractC542220L8f;
import X.C0XNL;
import X.C1804430wwo;
import X.InterfaceC1804360wwh;
import X.InterfaceC1804440wwp;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.view.regionimg.RegionBitmapManager;
import com.bytedance.ies.ugc.aweme.hunter.view.regionimg.RegionImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.io.File;
import java.io.IOException;
import java.lang.ref.SoftReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RegionImageView extends AppCompatImageView {
    public final Lazy a;
    public ImageBitmapMode b;
    public InterfaceC1804360wwh c;
    public final Lazy d;

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ImageBitmapMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ImageBitmapMode[] $VALUES;
        public static final ImageBitmapMode NORMAL;
        public static final ImageBitmapMode PLACE_HOLDER;

        public static EnumEntries<ImageBitmapMode> getEntries() {
            return $ENTRIES;
        }

        public static ImageBitmapMode[] values() {
            return (ImageBitmapMode[]) $VALUES.clone();
        }

        static {
            ImageBitmapMode imageBitmapMode = new ImageBitmapMode("PLACE_HOLDER", 0);
            PLACE_HOLDER = imageBitmapMode;
            ImageBitmapMode imageBitmapMode2 = new ImageBitmapMode("NORMAL", 1);
            NORMAL = imageBitmapMode2;
            ImageBitmapMode[] imageBitmapModeArr = {imageBitmapMode, imageBitmapMode2};
            $VALUES = imageBitmapModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(imageBitmapModeArr);
        }

        public static ImageBitmapMode valueOf(String str) {
            return (ImageBitmapMode) Enum.valueOf(ImageBitmapMode.class, str);
        }

        public ImageBitmapMode(String str, int i) {
        }
    }

    private final Path getPath() {
        return (Path) this.d.getValue();
    }

    private final ColorDrawable getPlaceHolderDrawable() {
        return (ColorDrawable) this.a.getValue();
    }

    public final void setImageLoaderCallback(InterfaceC1804360wwh regionBitmapCallback) {
        Intrinsics.checkNotNullParameter(regionBitmapCallback, "regionBitmapCallback");
        this.c = regionBitmapCallback;
    }

    public final void setPlaceHolder(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Lighten.load(url).loadBitmap(new DummyImageLoadListener() { // from class: X.0V9b
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap != null) {
                    RegionImageView regionImageView = this.a;
                    if (regionImageView.b != RegionImageView.ImageBitmapMode.NORMAL) {
                        regionImageView.setImageBitmap(bitmap);
                        this.a.b = RegionImageView.ImageBitmapMode.PLACE_HOLDER;
                    }
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegionImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS333S0000000_35.get$arr$(65));
        this.b = ImageBitmapMode.PLACE_HOLDER;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(64));
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Drawable drawable = getDrawable();
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null && bitmap.isRecycled()) {
            setImageDrawable(getPlaceHolderDrawable());
        } else {
            getDrawable();
            super.onDraw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.v.reg11.RegionImageView", "com_bytedance_ies_ugc_aweme_hunter_view_regionimg_RegionImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0wwl] */
    public final void LIZJ(final String url, final Rect rect) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(rect, "rect");
        String strLIZ = RegionBitmapManager.LIZ(url, rect);
        Object tag = getTag(R.id.kwk);
        if (tag != null && !Intrinsics.areEqual(tag, strLIZ)) {
            setImageDrawable(getPlaceHolderDrawable());
            this.b = ImageBitmapMode.PLACE_HOLDER;
        }
        setTag(R.id.kwk, strLIZ);
        final ?? r4 = new InterfaceC1804440wwp() { // from class: X.0wwl
            @Override // X.InterfaceC1804440wwp
            public final void onFailed(Throwable th) {
                InterfaceC1804360wwh interfaceC1804360wwh = this.LIZ.c;
                if (interfaceC1804360wwh != null) {
                    interfaceC1804360wwh.LIZ(url, rect, th);
                }
            }

            @Override // X.InterfaceC1804440wwp
            public final void LIZ(Bitmap bitmap, String regionKey) {
                Intrinsics.checkNotNullParameter(regionKey, "regionKey");
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Object tag2 = this.LIZ.getTag(R.id.kwk);
                if (!(tag2 instanceof String)) {
                    tag2 = null;
                }
                if (Intrinsics.areEqual(regionKey, tag2)) {
                    try {
                        this.LIZ.setImageBitmap(bitmap);
                        RegionImageView regionImageView = this.LIZ;
                        regionImageView.b = RegionImageView.ImageBitmapMode.NORMAL;
                        InterfaceC1804360wwh interfaceC1804360wwh = regionImageView.c;
                        if (interfaceC1804360wwh != null) {
                            interfaceC1804360wwh.onLoadSuccess();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.v.reg11.RegionImageView$setImageInfo$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        InterfaceC1804360wwh interfaceC1804360wwh2 = this.LIZ.c;
                        if (interfaceC1804360wwh2 != null) {
                            interfaceC1804360wwh2.LIZ(url, rect, e);
                        }
                    }
                }
            }
        };
        String regionKey = RegionBitmapManager.LIZ(url, rect);
        C1804430wwo c1804430wwo = (C1804430wwo) RegionBitmapManager.LIZIZ.getValue();
        c1804430wwo.getClass();
        Intrinsics.checkNotNullParameter(regionKey, "regionKey");
        SoftReference<Bitmap> softReference = c1804430wwo.LIZIZ.get(regionKey);
        if (softReference != null) {
            Bitmap bitmap = softReference.get();
            if (bitmap != null && !bitmap.isRecycled()) {
                r4.LIZ(bitmap, regionKey);
                return;
            }
            c1804430wwo.LIZIZ.remove(regionKey);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
        lightenImageRequestBuilderLoad.LJJIIZI = ThreadPoolHelper.getBackgroundExecutor();
        lightenImageRequestBuilderLoad.download(new AbstractC542220L8f() { // from class: X.0wwm
            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onFailed(Throwable th) {
                r4.onFailed(th);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCompleted(File file) throws IOException {
                String absolutePath;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load onCompleted: key ");
                Lazy lazy = RegionBitmapManager.LIZ;
                sb.append(RegionBitmapManager.LIZ(url, rect));
                sb.append("  ");
                if (file != null) {
                    absolutePath = file.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                sb.append(absolutePath);
                StringBuilderCache.release(sb);
                if (file == null) {
                    r4.onFailed(new IllegalStateException("download file is null"));
                    return;
                }
                String str = url;
                Rect rect2 = rect;
                final InterfaceC1804440wwp interfaceC1804440wwp = r4;
                BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(file.getAbsolutePath(), false);
                Intrinsics.checkNotNullExpressionValue(bitmapRegionDecoderNewInstance, "newInstance(...)");
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                Lazy lazy2 = RegionBitmapManager.LIZIZ;
                C1804430wwo c1804430wwo2 = (C1804430wwo) lazy2.getValue();
                int iWidth = rect2.width();
                int iHeight = rect2.height();
                c1804430wwo2.getClass();
                options.inMutable = true;
                Bitmap bitmapLIZ = c1804430wwo2.LIZ.LIZ(iWidth, iHeight, options);
                if (bitmapLIZ != null) {
                    options.inBitmap = bitmapLIZ;
                }
                final Bitmap bitmap2 = bitmapRegionDecoderNewInstance.decodeRegion(rect2, options);
                final String regionKey2 = RegionBitmapManager.LIZ(str, rect2);
                C1804430wwo c1804430wwo3 = (C1804430wwo) lazy2.getValue();
                Intrinsics.checkNotNull(bitmap2);
                c1804430wwo3.getClass();
                Intrinsics.checkNotNullParameter(regionKey2, "regionKey");
                Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
                c1804430wwo3.LIZIZ.put(regionKey2, new SoftReference(bitmap2));
                ((Handler) RegionBitmapManager.LIZ.getValue()).post(new Runnable() { // from class: X.0wwn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1804440wwp interfaceC1804440wwp2 = interfaceC1804440wwp;
                        String str2 = regionKey2;
                        Bitmap bitmap3 = bitmap2;
                        Intrinsics.checkNotNull(bitmap3);
                        interfaceC1804440wwp2.LIZ(bitmap3, str2);
                    }
                });
            }
        });
    }
}
