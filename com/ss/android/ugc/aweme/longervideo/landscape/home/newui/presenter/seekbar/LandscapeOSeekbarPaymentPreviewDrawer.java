package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.seekbar;

import X.C1682050tlQ;
import X.C1692490u2G;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693430u3m;
import X.C1694520u5X;
import X.C555070Lj4;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.List;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeOSeekbarPaymentPreviewDrawer extends AbsSeekBarDrawer {
    public final Paint goldPaint;
    public final Paint paint;
    public PreviewConfig previewInfo;
    public OSeekBar seekbar;
    public final Paint whitePaint;
    public DrawerStyle style = DrawerStyle.NONE;
    public final RectF rect = new RectF();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DrawerStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DrawerStyle[] $VALUES;
        public static final DrawerStyle ADS;
        public static final DrawerStyle NONE;
        public static final DrawerStyle PAYMENT;
        public final int value;

        public static EnumEntries<DrawerStyle> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static DrawerStyle[] values() {
            return (DrawerStyle[]) $VALUES.clone();
        }

        static {
            DrawerStyle drawerStyle = new DrawerStyle("NONE", 0, 0);
            NONE = drawerStyle;
            DrawerStyle drawerStyle2 = new DrawerStyle("PAYMENT", 1, 1);
            PAYMENT = drawerStyle2;
            DrawerStyle drawerStyle3 = new DrawerStyle("ADS", 2, 2);
            ADS = drawerStyle3;
            DrawerStyle[] drawerStyleArr = {drawerStyle, drawerStyle2, drawerStyle3};
            $VALUES = drawerStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(drawerStyleArr);
        }

        public static DrawerStyle valueOf(String str) {
            return (DrawerStyle) Enum.valueOf(DrawerStyle.class, str);
        }

        public DrawerStyle(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public LandscapeOSeekbarPaymentPreviewDrawer() {
        Paint paint = new Paint();
        paint.setColor(16768409);
        this.paint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(C555070Lj4.LIZ(R.color.__res_0x7f061267));
        this.goldPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(C555070Lj4.LIZ(R.color.ConstTextInverse));
        this.whitePaint = paint3;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void attach(OSeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.seekbar = seekBar;
        List<AbsSeekBarDrawer> drawers = seekBar.getDrawers();
        if (drawers != null) {
            drawers.add(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void onDraw(Canvas canvas) {
        PreviewConfig previewConfig;
        OSeekBar oSeekBar;
        long j;
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.previewInfo == null || !getEnable() || (previewConfig = this.previewInfo) == null || !previewConfig.isPreview || (oSeekBar = this.seekbar) == null) {
            return;
        }
        int measuredWidth = (oSeekBar.getMeasuredWidth() - oSeekBar.getPaddingLeft()) - oSeekBar.getPaddingRight();
        float measuredHeight = (oSeekBar.getMeasuredHeight() - oSeekBar.getPaddingTop()) - oSeekBar.getPaddingBottom();
        float f = measuredHeight / 2.0f;
        float paddingTop = (oSeekBar.getPaddingTop() + f) - f;
        PreviewConfig previewConfig2 = this.previewInfo;
        long j2 = -1;
        if (previewConfig2 != null) {
            j = previewConfig2.startTime;
            j2 = previewConfig2.endTime;
        } else {
            j = -1;
        }
        int i = C1682050tlQ.LIZ[this.style.ordinal()];
        if (i == 1 || i != 2) {
            paint = this.goldPaint;
        } else {
            paint = this.whitePaint;
        }
        if (j > 0) {
            float paddingLeft = (oSeekBar.getPaddingLeft() + ((j / oSeekBar.getMax()) * measuredWidth)) - (measuredHeight / 2);
            this.rect.set(paddingLeft, paddingTop, paddingLeft + measuredHeight, paddingTop + measuredHeight);
            canvas.drawRoundRect(this.rect, f, f, paint);
        }
        if (j2 > 0) {
            float paddingLeft2 = (oSeekBar.getPaddingLeft() + ((j2 / oSeekBar.getMax()) * measuredWidth)) - (measuredHeight / 2);
            this.rect.set(paddingLeft2, paddingTop, paddingLeft2 + measuredHeight, measuredHeight + paddingTop);
            canvas.drawRoundRect(this.rect, f, f, paint);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void updateData(OSeekbarBean oSeekbarBean) {
        Aweme aweme;
        if (oSeekbarBean != null && oSeekbarBean.LIZ > 0) {
            PreviewConfig previewConfigLJIJI = null;
            if (oSeekbarBean != null) {
                aweme = oSeekbarBean.LJ;
            } else {
                aweme = null;
            }
            if (C1693090u3E.LJIIIZ(aweme) && C1693080u3D.LIZLLL(aweme)) {
                if (aweme != null) {
                    previewConfigLJIJI = C1693090u3E.LIZIZ(aweme);
                }
                this.previewInfo = previewConfigLJIJI;
                this.style = DrawerStyle.PAYMENT;
                return;
            }
            C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
            if (c1694520u5X.LJIIJJI(aweme) && c1694520u5X.LJIIIIZZ(aweme)) {
                if (aweme != null) {
                    previewConfigLJIJI = C1693090u3E.LIZ(aweme);
                }
                this.previewInfo = previewConfigLJIJI;
                this.style = DrawerStyle.ADS;
                return;
            }
            C1692490u2G c1692490u2G = C1692490u2G.LIZIZ;
            if (c1692490u2G.LJIIIZ(aweme) && c1692490u2G.LJIIJJI(aweme)) {
                if (aweme != null) {
                    previewConfigLJIJI = C1693080u3D.LJIJI(aweme);
                }
                this.previewInfo = previewConfigLJIJI;
                this.style = DrawerStyle.ADS;
                return;
            }
            if (C1693080u3D.LJIILIIL(aweme) && C1693090u3E.LJIJ(aweme)) {
                if (aweme != null) {
                    previewConfigLJIJI = C1693080u3D.LJIJI(aweme);
                }
                this.previewInfo = previewConfigLJIJI;
                this.style = DrawerStyle.PAYMENT;
                return;
            }
            if (!C1693080u3D.LJIIJ(aweme) || C1693090u3E.LIZLLL(aweme) || C1693090u3E.LIZJ(aweme)) {
                return;
            }
            PreviewConfig previewConfig = new PreviewConfig();
            boolean z = false;
            if (aweme != null && C1693090u3E.LJIILLIIL(aweme)) {
                z = true;
            }
            previewConfig.isPreview = z;
            Pair<Long, Long> pairLIZ = C1693430u3m.LIZIZ.LIZ(aweme);
            previewConfig.startTime = pairLIZ.getFirst().longValue();
            previewConfig.endTime = pairLIZ.getSecond().longValue();
            this.previewInfo = previewConfig;
            this.style = DrawerStyle.ADS;
        }
    }
}
