package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal;

import X.C0XBT;
import X.C0XBV;
import X.C0XC3;
import X.C0XCK;
import X.C0XCO;
import X.C848560XAl;
import X.C848590XAo;
import X.C848910XBu;
import X.InterfaceC532020Kmz;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.render.IRenderStrategy;
import com.bytedance.common.ultra.danmaku.render.IRootRenderItem;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.BackgroundCell;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.ContentTextCell;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.DiggBinding;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.OfficialIconCell;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.StickerIconCell;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS0S0110002_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes14.dex */
public final class RenderItemAdapter implements IRootRenderItem, IRenderStrategy<Canvas> {
    public static final int LJIILLIIL;
    public static final int LJIIZILJ;
    public static final int LJIJ;
    public static final int LJIJI;
    public final CoroutineContext LIZ;
    public final CharSequence LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final long LJIIIZ;
    public final C0XC3 LJIIJ;
    public CoroutineScope LJIIJJI;
    public final C0XBV LJIIL;
    public C848590XAo<Paint> LJIILIIL;
    public final float LJIILJJIL;
    public static final Lazy<C848910XBu<C0XCO>> LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(332));
    public static final float LJIJJ = TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());

    @Override // com.bytedance.common.ultra.danmaku.render.IRootRenderItem
    public final long getDanmakuShowDuration() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRootRenderItem
    public final long getOriginShowTime() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRootRenderItem
    public final long getRealShowUptimeMills() {
        return this.LJII;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRootRenderItem
    public final boolean getShowDiggCount() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderItem
    public final int getHeight() {
        C0XC3 c0xc3 = this.LJIIJ;
        if (c0xc3 != null) {
            return c0xc3.LIZJ;
        }
        return 0;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderItem
    public final int getWidth() {
        int i;
        C0XC3 c0xc3 = this.LJIIJ;
        if (c0xc3 != null) {
            i = c0xc3.LIZIZ;
        } else {
            i = 0;
        }
        return (int) (i + this.LJIILJJIL);
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.CacheableElement
    public final void releaseCache() {
        IDanmakuALog debugALog;
        CoroutineScopeKt.cancel$default(this.LJIIJJI, null, 1, null);
        DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
        if (danmakuLogInstanceHolder.getLevel() <= 3 && (debugALog = danmakuLogInstanceHolder.getDebugALog()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release cache ");
            sb.append((Object) this.LIZIZ);
            IDanmakuALog.DefaultImpls.log$default(debugALog, "danmaku_render", StringBuilderCache.release(sb), null, 4, null);
        }
        C0XC3 c0xc3 = this.LJIIJ;
        if (c0xc3 != null) {
            c0xc3.LJII();
        }
    }

    static {
        float f = 4;
        LJIILLIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIIZILJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.CacheableElement
    public final void buildCache() {
        IDanmakuALog debugALog;
        DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
        if (danmakuLogInstanceHolder.getLevel() <= 3 && (debugALog = danmakuLogInstanceHolder.getDebugALog()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("build cache ");
            sb.append((Object) this.LIZIZ);
            IDanmakuALog.DefaultImpls.log$default(debugALog, "danmaku_render", StringBuilderCache.release(sb), null, 4, null);
        }
        if (!CoroutineScopeKt.isActive(this.LJIIJJI)) {
            this.LJIIJJI = CoroutineScopeKt.CoroutineScope(this.LIZ);
        }
        C0XC3 c0xc3 = this.LJIIJ;
        if (c0xc3 == null) {
            return;
        }
        c0xc3.LIZ();
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRootRenderItem
    public final void setDanmakuShowDuration(long j) {
        this.LJIIIIZZ = j;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRootRenderItem
    public final void setRealShowUptimeMills(long j) {
        this.LJII = j;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderItem
    public final void capture(RectF rectF, int i) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        if (i != 1) {
            if (i != 2) {
                C0XC3 c0xc3 = this.LJIIJ;
                if (c0xc3 != null) {
                    c0xc3.LIZIZ(R.id.if__res_0x7f0a3a85, rectF);
                    return;
                }
                return;
            }
            if (!((Boolean) this.LJIIL.LIZIZ.getValue()).booleanValue()) {
                C0XC3 c0xc32 = this.LJIIJ;
                if (c0xc32 != null) {
                    c0xc32.LIZIZ(R.id.igg, rectF);
                }
            } else {
                C0XC3 c0xc33 = this.LJIIJ;
                if (c0xc33 != null) {
                    c0xc33.LIZIZ(R.id.igg, rectF);
                }
                RectF rectF2 = new RectF();
                C0XC3 c0xc34 = this.LJIIJ;
                if (c0xc34 != null) {
                    c0xc34.LIZIZ(R.id.if_, rectF2);
                }
                rectF.right = rectF2.right;
                if (this.LIZLLL) {
                    C0XC3 c0xc35 = this.LJIIJ;
                    if (c0xc35 != null) {
                        c0xc35.LIZIZ(R.id.if__res_0x7f0a3a82, rectF2);
                    }
                    rectF.right = rectF2.right;
                }
            }
            float f = 4;
            rectF.top -= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            rectF.bottom += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            rectF.left -= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            rectF.right += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            return;
        }
        if (!((Boolean) this.LJIIL.LIZIZ.getValue()).booleanValue() && this.LIZLLL) {
            C0XC3 c0xc36 = this.LJIIJ;
            if (c0xc36 != null) {
                c0xc36.LIZIZ(R.id.if__res_0x7f0a3a82, rectF);
            }
            RectF rectF3 = new RectF();
            C0XC3 c0xc37 = this.LJIIJ;
            if (c0xc37 != null) {
                c0xc37.LIZIZ(R.id.igg, rectF3);
            }
            rectF.left = rectF3.right;
            rectF.top = 0.0f;
            Paint.FontMetrics fontMetrics = this.LJIILIIL.LIZ(1).getFontMetrics();
            rectF.bottom = (fontMetrics.bottom - fontMetrics.ascent) + this.LJIILIIL.LIZ.verticalPadding();
            return;
        }
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderStrategy
    public final void draw(Canvas canvas, DanmakuContext context, IDanmakuTheme.Mode themeMode, float f, float f2) {
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(themeMode, "themeMode");
        C0XC3 c0xc3 = this.LJIIJ;
        if (c0xc3 != null) {
            C848590XAo<Paint> c848590XAoLIZ = C848560XAl.LJ.LIZ(context.getConfig(), themeMode);
            this.LJIILIIL = c848590XAoLIZ;
            c0xc3.LJIIIZ(c848590XAoLIZ);
            int iSave = canvas2.save();
            canvas2.translate(f + c0xc3.LJFF, f2 + c0xc3.LJI);
            try {
                c0xc3.LJIIIIZZ(canvas2);
            } finally {
                canvas2.restoreToCount(iSave);
            }
        }
    }

    public RenderItemAdapter(DanmakuContext context, MainCoroutineDispatcher coroutineContext, DanmakuConfig config, CharSequence charSequence, boolean z, boolean z2, boolean z3, String str, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, C0XBT c0xbt, InterfaceC532020Kmz interfaceC532020Kmz, long j, long j2, long j3) {
        boolean z9;
        float itemPaddingStart;
        IDanmakuALog debugALog;
        CharSequence charSequence2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = coroutineContext;
        this.LIZIZ = charSequence;
        this.LIZJ = z;
        this.LIZLLL = z3;
        this.LJ = z5;
        this.LJFF = z7;
        this.LJI = z8;
        this.LJII = j;
        this.LJIIIIZZ = j2;
        this.LJIIIZ = j3;
        this.LJIIJJI = CoroutineScopeKt.CoroutineScope(coroutineContext);
        C0XBV c0xbv = new C0XBV();
        this.LJIIL = c0xbv;
        C848910XBu<C0XCO> factoryRegistry = LJIILL.getValue();
        C848590XAo<Paint> c848590XAoLIZ = C848560XAl.LJ.LIZ(config, IDanmakuTheme.Mode.Light);
        this.LJIILIIL = c848590XAoLIZ;
        if (!z4 && !z6 && !z5) {
            z9 = false;
        } else {
            z9 = true;
        }
        Paint paintLIZ = c848590XAoLIZ.LIZ(1);
        Paint.FontMetrics fontMetrics = paintLIZ.getFontMetrics();
        float f = fontMetrics.bottom - fontMetrics.ascent;
        Paint.FontMetrics fontMetrics2 = paintLIZ.getFontMetrics();
        float f2 = fontMetrics2.bottom - fontMetrics2.top;
        if (!z9) {
            itemPaddingStart = this.LJIILIIL.LIZ.getItemPaddingStart();
        } else {
            itemPaddingStart = 0.0f;
        }
        this.LJIILJJIL = itemPaddingStart;
        ALambdaS0S0110002_20 aLambdaS0S0110002_20 = new ALambdaS0S0110002_20(f, f2, this, z9, 1);
        Intrinsics.checkNotNullParameter(factoryRegistry, "factoryRegistry");
        C0XCK c0xck = new C0XCK(factoryRegistry, context);
        aLambdaS0S0110002_20.invoke(c0xck);
        C0XC3 c0xc3 = c0xck.LIZJ;
        if (c0xc3 != null) {
            ContentTextCell contentTextCell = (ContentTextCell) c0xc3.LIZJ(R.id.igg);
            if (contentTextCell != null) {
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence;
                }
                contentTextCell.LJIILIIL = charSequence2;
            }
            BackgroundCell backgroundCell = (BackgroundCell) c0xc3.LIZJ(R.id.if8);
            if (backgroundCell != null) {
                backgroundCell.LJIIL = z4;
                backgroundCell.LJIILIIL = z5;
                backgroundCell.LJIILJJIL = z6;
            }
            StickerIconCell stickerIconCell = (StickerIconCell) c0xc3.LIZJ(R.id.igf);
            if (stickerIconCell != null) {
                stickerIconCell.LJII = c0xbt;
            }
            OfficialIconCell officialIconCell = (OfficialIconCell) c0xc3.LIZJ(R.id.iga);
            if (officialIconCell != null) {
                officialIconCell.LJIIL = interfaceC532020Kmz;
            }
            c0xc3.LJIIIZ(this.LJIILIIL);
            c0xbv.LIZ.setValue(Boolean.valueOf(z2));
            c0xbv.LIZJ.setValue(str != null ? str : "");
            new DiggBinding(c0xbv, c0xc3, z3).LIZ(this.LJIIJJI);
            this.LJIIJ = c0xc3;
            DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder.getLevel() <= 3 && (debugALog = danmakuLogInstanceHolder.getDebugALog()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("measure ");
                sb.append((Object) charSequence);
                IDanmakuALog.DefaultImpls.log$default(debugALog, "danmaku_render", StringBuilderCache.release(sb), null, 4, null);
            }
            c0xc3.LJFF(UserPublishActiveness.INVALID_VALUE, (int) config.getLineHeight());
            c0xc3.LJ(0, (int) Math.ceil(config.getBorderWidth()));
            return;
        }
        throw new IllegalArgumentException("Root element not defined");
    }
}
