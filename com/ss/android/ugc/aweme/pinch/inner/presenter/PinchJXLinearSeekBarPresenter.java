package com.ss.android.ugc.aweme.pinch.inner.presenter;

import X.C1366190lXy;
import X.C1399400mPX;
import X.C1655810t56;
import X.C1658050t8i;
import X.C1658270t94;
import X.C2337208z1;
import X.C2337708z6;
import X.InterfaceC1681710tks;
import X.InterfaceC1681720tkt;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarChapterEnhanceAB;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxSeekBarBrandColorAdaptExp;
import com.ss.android.ugc.aweme.o.oseekbar.model.BackgroundConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfigHolder;
import com.ss.android.ugc.aweme.o.oseekbar.model.ProgressConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.ThumbConfig;
import com.ss.android.ugc.aweme.o.oseekbar.uni.UniOSeekBar;
import com.ss.android.ugc.aweme.o.oseekbar.util.OSeekbarConfigCalcFloor;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class PinchJXLinearSeekBarPresenter extends C1658050t8i implements InterfaceC1681710tks, InterfaceC1681720tkt {
    public final Rect A;

    /* renamed from: t, reason: collision with root package name */
    public final ViewGroup f11562t;
    public final int u;
    public final int v;
    public C1655810t56 w;
    public final PinchJXLinearSeekBarPresenter$chapterDrawer$1 x;
    public final Context y;
    public final Rect z;

    @Override // X.InterfaceC1681710tks
    public final boolean LIZJ(int i, int i2) {
        return false;
    }

    @Override // X.InterfaceC1681710tks
    public final InterfaceC1681720tkt LIZLLL() {
        return this;
    }

    @Override // X.InterfaceC1681720tkt
    public final void LJ() {
    }

    @Override // X.InterfaceC1681710tks
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // X.InterfaceC1681710tks
    public final boolean enableLongPress() {
        return false;
    }

    @Override // X.InterfaceC1681710tks
    public final Context LIZIZ() {
        return this.y;
    }

    @Override // X.InterfaceC1681710tks
    public final Rect LJFF() {
        return this.z;
    }

    @Override // X.InterfaceC1681710tks
    public final Rect LJII() {
        return this.A;
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILLIIL() {
        this.f11562t.setAlpha(1.0f);
    }

    @Override // X.InterfaceC1681710tks
    public final Aweme getCurrentAweme() {
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null) {
            return c1658270t94.LJII;
        }
        return null;
    }

    @Override // X.InterfaceC1681710tks
    public final String getEventType() {
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null) {
            return c1658270t94.LJ;
        }
        return null;
    }

    @Override // X.InterfaceC1681720tkt
    public final void LJIIIIZZ() {
        C2337208z1 vm;
        NextLiveData<C1366190lXy> nextLiveData;
        IPlayerManager iPlayerManagerLJIIJ;
        int currentPosition;
        FeedPlayerContext feedPlayerContext;
        UniOSeekBar uniOSeekBar = this.f3568m;
        if (uniOSeekBar != null && (vm = uniOSeekBar.getVM()) != null && (nextLiveData = vm.d) != null) {
            C1366190lXy c1366190lXy = new C1366190lXy();
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null && (feedPlayerContext = c1658270t94.LJIILLIIL) != null) {
                iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ();
            } else {
                iPlayerManagerLJIIJ = null;
            }
            if (iPlayerManagerLJIIJ != null) {
                currentPosition = (int) iPlayerManagerLJIIJ.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            c1366190lXy.LIZ = currentPosition;
            c1366190lXy.LIZIZ = false;
            nextLiveData.setValue(c1366190lXy);
        }
    }

    @Override // X.InterfaceC1681710tks
    public final Rect getDelegateBound() {
        return new Rect(0, this.f11562t.getBottom() - (this.u * 2), this.f11562t.getWidth(), (this.f11562t.getBottom() - this.u) + this.v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dc  */
    @Override // X.AbstractC1072510duI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.inner.presenter.PinchJXLinearSeekBarPresenter.LJIILJJIL():void");
    }

    @Override // X.InterfaceC1681720tkt
    public final boolean LIZ(String enterMethod, MotionEvent motionEvent) {
        C2337208z1 vm;
        NextLiveData<C2337708z6> nextLiveData;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (motionEvent == null) {
            return false;
        }
        UniOSeekBar uniOSeekBar = this.f3568m;
        if (uniOSeekBar != null && (vm = uniOSeekBar.getVM()) != null && (nextLiveData = vm.e) != null) {
            C2337708z6 c2337708z6 = new C2337708z6(null);
            c2337708z6.LIZ = motionEvent;
            nextLiveData.setValue(c2337708z6);
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.ss.android.ugc.aweme.pinch.inner.presenter.PinchJXLinearSeekBarPresenter$chapterDrawer$1] */
    public PinchJXLinearSeekBarPresenter(View rootView, ViewGroup parentView) {
        super(rootView, parentView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.f11562t = parentView;
        this.u = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.v = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Lazy lazy = OSeekbarConfigHolder.LIZ;
        OSeekbarConfigHolder.LIZIZ = ((Boolean) OSeekbarConfigCalcFloor.LIZ.getValue()).booleanValue();
        this.x = new AbsSeekBarDrawer() { // from class: com.ss.android.ugc.aweme.pinch.inner.presenter.PinchJXLinearSeekBarPresenter$chapterDrawer$1
            public String mEventType;
            public final Paint paint;
            public OSeekBar seekbar;
            public List<Float> chapterPosition = new ArrayList();
            public final RectF rect = new RectF();

            public final String getMEventType() {
                return this.mEventType;
            }

            {
                Paint paint = new Paint();
                paint.setColor(-1);
                this.paint = paint;
                this.mEventType = "";
            }

            public final void setMEventType(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.mEventType = str;
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
            public void attach(OSeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                this.seekbar = seekBar;
                if (!seekBar.getDrawers().contains(this)) {
                    seekBar.getDrawers().add(this);
                }
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
            public void updateData(OSeekbarBean oSeekbarBean) {
                List<? extends ChapterInfo> list;
                if (oSeekbarBean != null) {
                    long j = oSeekbarBean.LIZ;
                    if (j > 0) {
                        this.chapterPosition.clear();
                        if (oSeekbarBean != null && (list = oSeekbarBean.LIZIZ) != null) {
                            List<Float> list2 = this.chapterPosition;
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                list2.add(Float.valueOf(((ChapterInfo) it.next()).timestamp / j));
                            }
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
            public void onDraw(Canvas canvas) {
                float fDp2px;
                float fDp2px2;
                int i;
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                OSeekBar oSeekBar = this.seekbar;
                if (oSeekBar != null && getEnable() && !this.chapterPosition.isEmpty()) {
                    if (SeekBarChapterEnhanceAB.LIZ()) {
                        int measuredWidth = (oSeekBar.getMeasuredWidth() - oSeekBar.getPaddingLeft()) - oSeekBar.getPaddingRight();
                        int measuredHeight = (oSeekBar.getMeasuredHeight() - oSeekBar.getPaddingTop()) - oSeekBar.getPaddingBottom();
                        float fDp2px3 = DuxUnitExtensionKt.dp2px(2.0f);
                        int i2 = C1399400mPX.LIZ[oSeekBar.getState().ordinal()];
                        if (i2 != 1) {
                            if (i2 != 2) {
                                fDp2px2 = DuxUnitExtensionKt.dp2px(2.0f);
                            } else {
                                fDp2px2 = DuxUnitExtensionKt.dp2px(4.0f);
                            }
                        } else {
                            fDp2px2 = DuxUnitExtensionKt.dp2px(8.0f);
                        }
                        float paddingTop = (oSeekBar.getPaddingTop() + (measuredHeight / 2.0f)) - (fDp2px2 / 2.0f);
                        float progress = oSeekBar.getProgress() / oSeekBar.getMax();
                        Iterator<T> it = this.chapterPosition.iterator();
                        while (it.hasNext()) {
                            float fFloatValue = ((Number) it.next()).floatValue();
                            if (fFloatValue > 0.0f) {
                                Paint paint = this.paint;
                                if (fFloatValue < progress) {
                                    i = 255;
                                } else {
                                    i = NitaOptAB.OPEN_ALL;
                                }
                                paint.setAlpha(i);
                                float paddingLeft = (oSeekBar.getPaddingLeft() + (fFloatValue * measuredWidth)) - (fDp2px3 / 2);
                                this.rect.set(paddingLeft, paddingTop, paddingLeft + fDp2px3, paddingTop + fDp2px2);
                                canvas.drawRoundRect(this.rect, 0.0f, 0.0f, this.paint);
                            }
                        }
                        return;
                    }
                    int measuredWidth2 = (oSeekBar.getMeasuredWidth() - oSeekBar.getPaddingLeft()) - oSeekBar.getPaddingRight();
                    int measuredHeight2 = (oSeekBar.getMeasuredHeight() - oSeekBar.getPaddingTop()) - oSeekBar.getPaddingBottom();
                    float fDp2px4 = DuxUnitExtensionKt.dp2px(2.0f);
                    int i3 = C1399400mPX.LIZ[oSeekBar.getState().ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            fDp2px = DuxUnitExtensionKt.dp2px(2.0f);
                        } else {
                            fDp2px = DuxUnitExtensionKt.dp2px(4.0f);
                        }
                    } else {
                        fDp2px = DuxUnitExtensionKt.dp2px(8.0f);
                    }
                    float paddingTop2 = (oSeekBar.getPaddingTop() + (measuredHeight2 / 2.0f)) - (fDp2px / 2.0f);
                    oSeekBar.getProgress();
                    oSeekBar.getMax();
                    Iterator<T> it2 = this.chapterPosition.iterator();
                    while (it2.hasNext()) {
                        float fFloatValue2 = ((Number) it2.next()).floatValue();
                        if (fFloatValue2 > 0.0f) {
                            this.paint.setAlpha(60);
                            float paddingLeft2 = (oSeekBar.getPaddingLeft() + (fFloatValue2 * measuredWidth2)) - (fDp2px4 / 2);
                            this.rect.set(paddingLeft2, paddingTop2, paddingLeft2 + fDp2px4, paddingTop2 + fDp2px);
                            canvas.drawRoundRect(this.rect, 0.0f, 0.0f, this.paint);
                        }
                    }
                }
            }
        };
        this.y = this.e;
        this.z = new Rect();
        this.A = new Rect();
    }

    public static void LJIJJ(SeekbarConfig seekbarConfig, SeekBarAnimateState seekBarAnimateState) {
        int i;
        GradientDrawable gradientDrawable;
        int i2;
        seekbarConfig.LJIIIIZZ = seekBarAnimateState.LJFF;
        seekbarConfig.LJIIIZ = seekBarAnimateState.LJI;
        ThumbConfig thumbConfig = seekbarConfig.getThumbConfig();
        float f = seekBarAnimateState.LIZJ;
        if (f >= 1.0f) {
            i = seekBarAnimateState.LJIIL;
        } else {
            i = (int) (f * 255);
        }
        thumbConfig.setAlpha(i);
        thumbConfig.setColor((int) seekBarAnimateState.LJIIJJI);
        thumbConfig.LIZJ = (int) seekBarAnimateState.LJIILL;
        thumbConfig.LIZ = seekBarAnimateState.LJIILIIL;
        thumbConfig.LIZIZ = seekBarAnimateState.LJIILJJIL;
        BackgroundConfig backgroundConfig = seekbarConfig.getBackgroundConfig();
        Drawable drawable = seekbarConfig.getBackgroundConfig().LIZLLL;
        Drawable drawable2 = null;
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            gradientDrawable.setColor(seekBarAnimateState.LJIIJ);
            if (seekBarAnimateState.LJIIZILJ) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            gradientDrawable.setStroke(i2, 352321535);
            float f2 = seekBarAnimateState.LIZJ;
            if (f2 < 1.0f) {
                gradientDrawable.setAlpha((int) (255 * f2));
            }
        } else {
            gradientDrawable = null;
        }
        backgroundConfig.LIZLLL = gradientDrawable;
        ProgressConfig progressConfig = seekbarConfig.getProgressConfig();
        Drawable drawable3 = seekbarConfig.getProgressConfig().LIZJ;
        if (drawable3 != null) {
            drawable3.setAlpha(seekBarAnimateState.LJIIIZ);
            long j = seekBarAnimateState.LJIJI;
            if (JxSeekBarBrandColorAdaptExp.LIZ()) {
                drawable3.setTint((int) j);
            }
            float f3 = seekBarAnimateState.LIZJ;
            if (f3 < 1.0f) {
                drawable3.setAlpha((int) (255 * f3));
            }
            drawable2 = drawable3;
        }
        progressConfig.LIZJ = drawable2;
    }
}
