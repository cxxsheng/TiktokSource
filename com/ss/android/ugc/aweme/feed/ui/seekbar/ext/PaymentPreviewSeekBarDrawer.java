package com.ss.android.ugc.aweme.feed.ui.seekbar.ext;

import X.AbstractC1681620tkj;
import X.C1679780thl;
import X.C1692470u2E;
import X.C1692850u2q;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1695390u6w;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.ugc.aweme.PreviewConfig;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes28.dex */
public final class PaymentPreviewSeekBarDrawer extends AbstractC1681620tkj {
    public final CustomizedUISeekBar LIZ;
    public PreviewConfig LIZIZ;
    public Float LIZJ;
    public DrawerStyle LIZLLL;
    public final RectF LJ;
    public final Paint LJFF;
    public final Paint LJI;
    public final Lazy LJII;
    public boolean LJIIIIZZ;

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

    @Override // X.AbstractC1681620tkj
    public final boolean LIZIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC1681620tkj
    public final int LIZLLL() {
        return SeekBarDrawerPriority.PAYMENT_PREVIEW.ordinal();
    }

    public final C1679780thl LJ() {
        return (C1679780thl) this.LJII.getValue();
    }

    public static boolean LJFF(Aweme aweme) {
        C1692850u2q c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ();
        if (c1692850u2qLIZ != null && c1692850u2qLIZ.LIZJ() && aweme != null && aweme.isSeriesAweme() && C1693080u3D.LIZLLL(aweme)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PaymentPreviewSeekBarDrawer(com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar r4) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.seekbar.ext.PaymentPreviewSeekBarDrawer.<init>(com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar):void");
    }

    @Override // X.AbstractC1681620tkj
    public final void LIZ(Aweme aweme) {
        Video video;
        MutableLiveData<Pair<Long, Long>> mutableLiveData;
        C1679780thl c1679780thlLJ;
        MutableLiveData<Pair<Long, Long>> mutableLiveData2;
        long j;
        C1679780thl c1679780thlLJ2;
        MutableLiveData<Pair<Long, Long>> mutableLiveData3;
        this.LJIIIIZZ = false;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            float duration = video.getDuration();
            if (LJFF(aweme) && (c1679780thlLJ2 = LJ()) != null && (mutableLiveData3 = c1679780thlLJ2.h) != null) {
                mutableLiveData3.setValue(null);
            }
            if (PaymentStatusUtils.INSTANCE.LJ(aweme) && C1693090u3E.LJIIIZ(aweme)) {
                this.LIZIZ = C1693090u3E.LIZIZ(aweme);
                if (LJFF(aweme) && (c1679780thlLJ = LJ()) != null && (mutableLiveData2 = c1679780thlLJ.h) != null) {
                    PreviewConfig previewConfig = this.LIZIZ;
                    long j2 = -1;
                    if (previewConfig != null) {
                        j = previewConfig.startTime;
                    } else {
                        j = -1;
                    }
                    Long lValueOf = Long.valueOf(j);
                    PreviewConfig previewConfig2 = this.LIZIZ;
                    if (previewConfig2 != null) {
                        j2 = previewConfig2.endTime;
                    }
                    mutableLiveData2.setValue(new Pair<>(lValueOf, Long.valueOf(j2)));
                }
                this.LIZJ = Float.valueOf(duration);
                this.LJIIIIZZ = true;
                this.LIZLLL = DrawerStyle.PAYMENT;
                return;
            }
            if ((C1692470u2E.LJ(aweme) && C1693090u3E.LJ(aweme)) || (C1693090u3E.LJIILLIIL(aweme) && !C1693090u3E.LIZLLL(aweme) && !C1693090u3E.LIZJ(aweme))) {
                this.LIZIZ = C1693090u3E.LIZ(aweme);
                C1679780thl c1679780thlLJ3 = LJ();
                if (c1679780thlLJ3 != null && (mutableLiveData = c1679780thlLJ3.h) != null) {
                    mutableLiveData.setValue(C1695390u6w.LIZJ(aweme));
                }
                this.LIZJ = Float.valueOf(duration);
                this.LJIIIIZZ = true;
                this.LIZLLL = DrawerStyle.ADS;
                return;
            }
            if (C1693080u3D.LJIILL(aweme) && C1693090u3E.LJIL(aweme)) {
                this.LIZIZ = C1693080u3D.LJIJI(aweme);
                this.LIZJ = Float.valueOf(duration);
                this.LJIIIIZZ = true;
                this.LIZLLL = DrawerStyle.PAYMENT;
                return;
            }
            if (C1693080u3D.LJIILJJIL(aweme) && C1693090u3E.LJIJJ(aweme)) {
                this.LIZIZ = C1693080u3D.LJIJI(aweme);
                this.LIZJ = Float.valueOf(duration);
                this.LJIIIIZZ = true;
                this.LIZLLL = DrawerStyle.ADS;
                return;
            }
            if (!C1693080u3D.LJIILIIL(aweme) || !C1693090u3E.LJIJ(aweme)) {
                return;
            }
            this.LIZIZ = C1693080u3D.LJIJI(aweme);
            this.LIZJ = Float.valueOf(duration);
            this.LJIIIIZZ = true;
            this.LIZLLL = DrawerStyle.PAYMENT;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x024a  */
    @Override // X.AbstractC1681620tkj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.seekbar.ext.PaymentPreviewSeekBarDrawer.LIZJ(android.graphics.Canvas):void");
    }
}
