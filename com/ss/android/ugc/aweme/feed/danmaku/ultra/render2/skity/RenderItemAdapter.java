package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity;

import X.C0XBV;
import X.C848550XAk;
import X.C848590XAo;
import X.C848720XBb;
import X.C848910XBu;
import X.InterfaceC848920XBv;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.render.IRenderStrategy;
import com.bytedance.common.ultra.danmaku.render.IRootRenderItem;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Paint;
import com.bytedance.skity.text.TextLine;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes14.dex */
public final class RenderItemAdapter implements IRootRenderItem, IRenderStrategy<Canvas> {
    public static final int LJIIZILJ;
    public static final int LJIJ;
    public static final int LJIJI;
    public static final int LJIJJ;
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
    public final C848720XBb LJIIJ;
    public CoroutineScope LJIIJJI;
    public final C0XBV LJIIL;
    public C848590XAo<Paint> LJIILIIL;
    public final float LJIILJJIL;
    public final TextLine LJIILL;
    public static final Lazy<C848910XBu<InterfaceC848920XBv>> LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(347));
    public static final float LJIJJLI = TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());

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
        C848720XBb c848720XBb = this.LJIIJ;
        if (c848720XBb != null) {
            return c848720XBb.LIZJ;
        }
        return 0;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderItem
    public final int getWidth() {
        int i;
        C848720XBb c848720XBb = this.LJIIJ;
        if (c848720XBb != null) {
            i = c848720XBb.LIZIZ;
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
        C848720XBb c848720XBb = this.LJIIJ;
        if (c848720XBb != null) {
            c848720XBb.LJII();
        }
    }

    static {
        float f = 4;
        LJIIZILJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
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
        C848720XBb c848720XBb = this.LJIIJ;
        if (c848720XBb == null) {
            return;
        }
        c848720XBb.LIZ();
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
                C848720XBb c848720XBb = this.LJIIJ;
                if (c848720XBb != null) {
                    c848720XBb.LIZIZ(R.id.if__res_0x7f0a3a85, rectF);
                    return;
                }
                return;
            }
            if (!((Boolean) this.LJIIL.LIZIZ.getValue()).booleanValue()) {
                C848720XBb c848720XBb2 = this.LJIIJ;
                if (c848720XBb2 != null) {
                    c848720XBb2.LIZIZ(R.id.igg, rectF);
                }
            } else {
                C848720XBb c848720XBb3 = this.LJIIJ;
                if (c848720XBb3 != null) {
                    c848720XBb3.LIZIZ(R.id.igg, rectF);
                }
                RectF rectF2 = new RectF();
                C848720XBb c848720XBb4 = this.LJIIJ;
                if (c848720XBb4 != null) {
                    c848720XBb4.LIZIZ(R.id.if_, rectF2);
                }
                rectF.right = rectF2.right;
                if (this.LIZLLL) {
                    C848720XBb c848720XBb5 = this.LJIIJ;
                    if (c848720XBb5 != null) {
                        c848720XBb5.LIZIZ(R.id.if__res_0x7f0a3a82, rectF2);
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
            C848720XBb c848720XBb6 = this.LJIIJ;
            if (c848720XBb6 != null) {
                c848720XBb6.LIZIZ(R.id.if__res_0x7f0a3a82, rectF);
            }
            RectF rectF3 = new RectF();
            C848720XBb c848720XBb7 = this.LJIIJ;
            if (c848720XBb7 != null) {
                c848720XBb7.LIZIZ(R.id.igg, rectF3);
            }
            rectF.left = rectF3.right;
            rectF.top = 0.0f;
            float fVerticalPadding = this.LJIILIIL.LIZ.verticalPadding();
            rectF.bottom = fVerticalPadding;
            TextLine textLine = this.LJIILL;
            if (textLine == null) {
                return;
            }
            rectF.bottom = fVerticalPadding + textLine.getHeight();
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
        C848720XBb c848720XBb = this.LJIIJ;
        if (c848720XBb != null) {
            C848590XAo<Paint> c848590XAoLIZ = C848550XAk.LJ.LIZ(context.getConfig(), themeMode);
            this.LJIILIIL = c848590XAoLIZ;
            c848720XBb.LJIIIZ(c848590XAoLIZ);
            int iSave = canvas2.save();
            canvas2.translate(f + c848720XBb.LJFF, f2 + c848720XBb.LJI);
            c848720XBb.LJIIIIZZ(canvas2);
            canvas2.restoreToCount(iSave);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RenderItemAdapter(com.bytedance.common.ultra.danmaku.DanmakuContext r18, kotlinx.coroutines.MainCoroutineDispatcher r19, com.bytedance.common.ultra.danmaku.DanmakuConfig r20, java.lang.CharSequence r21, boolean r22, boolean r23, boolean r24, java.lang.String r25, boolean r26, boolean r27, boolean r28, boolean r29, boolean r30, X.C0XBT r31, X.InterfaceC532020Kmz r32, long r33, long r35, long r37) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter.<init>(com.bytedance.common.ultra.danmaku.DanmakuContext, kotlinx.coroutines.MainCoroutineDispatcher, com.bytedance.common.ultra.danmaku.DanmakuConfig, java.lang.CharSequence, boolean, boolean, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, X.0XBT, X.0Kmz, long, long, long):void");
    }
}
