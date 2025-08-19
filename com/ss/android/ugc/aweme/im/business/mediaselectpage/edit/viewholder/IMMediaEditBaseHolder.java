package com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder;

import X.C0M21;
import X.C0M23;
import X.C0M24;
import X.C0M26;
import X.C0M29;
import X.C574150MXa;
import X.C838640WoN;
import X.InterfaceC2312281FWd;
import X.InterfaceC560570Lrw;
import X.InterpolatorC827910WTa;
import Y.AObjectS146S0100000_6;
import Y.AObjectS151S0100000_13;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumGestureExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditViewModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.gesture.ScaleGestureLayout;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.gesture.ScaleGestureLayout$animateAppear$1;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS126S0110000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public abstract class IMMediaEditBaseHolder extends C574150MXa<MediaModel> {
    public final IMMediaEditViewModel a;
    public MediaModel b;
    public int c;
    public int d;
    public ScaleGestureLayout e;
    public C0M23 f;
    public final AObjectS146S0100000_6 g;
    public final AObjectS151S0100000_13 h;

    @Override // X.C574150MXa
    public void j2() {
    }

    public void q2() {
    }

    public void r2() {
    }

    public void onDetachedFromWindow() {
        ((LiveData) this.a.D.getValue()).removeObserver(this.g);
        ((LiveData) this.a.I.getValue()).removeObserver(this.h);
    }

    public void onAttachedToWindow() {
        FragmentActivity fragmentActivityI2 = i2();
        if (fragmentActivityI2 != null) {
            ((LiveData) this.a.D.getValue()).observe(fragmentActivityI2, this.g);
        }
        FragmentActivity fragmentActivityI22 = i2();
        if (fragmentActivityI22 != null) {
            ((LiveData) this.a.I.getValue()).observe(fragmentActivityI22, this.h);
        }
    }

    public static C0M21 o2() {
        C0M21 c0m21 = new C0M21();
        c0m21.LJ = 220L;
        c0m21.LJFF = 220L;
        c0m21.LJI = 220L;
        c0m21.LJII = 220L;
        Pair<PointF, PointF> pair = C0M26.LIZ;
        c0m21.LIZ = new InterpolatorC827910WTa(pair.getFirst(), pair.getSecond());
        c0m21.LIZIZ = new InterpolatorC827910WTa(pair.getFirst(), pair.getSecond());
        c0m21.LIZJ = new InterpolatorC827910WTa(pair.getFirst(), pair.getSecond());
        c0m21.LIZLLL = new InterpolatorC827910WTa(pair.getFirst(), pair.getSecond());
        return c0m21;
    }

    public final void p2(boolean z) {
        MediaModel mediaModelLIZIZ;
        Long lValueOf;
        Long lValueOf2;
        if (!ImAlbumGestureExp.LIZJ) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_ALBUM;
        Rect rect = null;
        IMLog2.LJIIJ(iMModuleTag, "exit start ", null);
        InterfaceC560570Lrw interfaceC560570Lrw = this.a.B;
        if (interfaceC560570Lrw != null) {
            mediaModelLIZIZ = interfaceC560570Lrw.LIZIZ();
        } else {
            mediaModelLIZIZ = null;
        }
        C0M23 c0m23 = this.f;
        if (c0m23 != null) {
            MediaModel mediaModel = this.b;
            if (mediaModel != null) {
                lValueOf = Long.valueOf(mediaModel.getId());
            } else {
                lValueOf = null;
            }
            if (mediaModelLIZIZ != null) {
                lValueOf2 = Long.valueOf(mediaModelLIZIZ.getId());
            } else {
                lValueOf2 = null;
            }
            final View viewG3 = c0m23.g3(Intrinsics.areEqual(lValueOf, lValueOf2));
            if (viewG3 != null) {
                C0M29 c0m29 = new C0M29() { // from class: X.0M28
                    @Override // X.C0M29
                    public final View LIZ() {
                        return viewG3;
                    }
                };
                IMLog2.LJIIJ(iMModuleTag, "gestureLayout?.animateDisappear start", null);
                ScaleGestureLayout scaleGestureLayout = this.e;
                if (scaleGestureLayout != null) {
                    Rect rectLIZIZ = c0m29.LIZIZ();
                    View viewLIZ = c0m29.LIZ();
                    if (viewLIZ != null && ViewCompat.isAttachedToWindow(viewLIZ)) {
                        rect = new Rect();
                        viewLIZ.getGlobalVisibleRect(rect);
                    }
                    scaleGestureLayout.LIZJ(rectLIZIZ, rect, new C838640WoN(), o2(), new ALambdaS126S0110000_13(this, z, 0));
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
        }
        C0M23 c0m232 = this.f;
        if (c0m232 != null) {
            c0m232.kQ(z);
        }
    }

    public void l2(MediaModel mediaModel) {
        MediaModel mediaModelLIZIZ;
        Long lValueOf;
        Long lValueOf2;
        final View viewG3;
        ScaleGestureLayout$animateAppear$1 scaleGestureLayout$animateAppear$1;
        Integer numValueOf;
        Integer numValueOf2;
        int width;
        int height;
        this.b = mediaModel;
        if (mediaModel != null && mediaModel.getEdited()) {
            return;
        }
        final ScaleGestureLayout scaleGestureLayout = this.e;
        Rect rect = null;
        if (scaleGestureLayout != null) {
            C0M24 c0m24 = new C0M24();
            scaleGestureLayout.setMaxScaleValue(c0m24.LIZIZ);
            scaleGestureLayout.setMinScaleValue(c0m24.LIZ);
            scaleGestureLayout.setDoubleClickScaleValue(c0m24.LIZJ);
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_ALBUM;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gestureLayout width ");
            MediaModel mediaModel2 = this.b;
            if (mediaModel2 != null) {
                numValueOf = Integer.valueOf(mediaModel2.getWidth());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" height ");
            MediaModel mediaModel3 = this.b;
            if (mediaModel3 != null) {
                numValueOf2 = Integer.valueOf(mediaModel3.getHeight());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            MediaModel mediaModel4 = this.b;
            if (mediaModel4 != null) {
                width = mediaModel4.getWidth();
            } else {
                width = 1920;
            }
            MediaModel mediaModel5 = this.b;
            if (mediaModel5 != null) {
                height = mediaModel5.getHeight();
            } else {
                height = 1080;
            }
            scaleGestureLayout.o = new Rect(0, 0, width, height);
            TimonTransmit.android_view_View_post(scaleGestureLayout, new Runnable() { // from class: X.0M20
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float f;
                    ScaleGestureLayout scaleGestureLayout2 = scaleGestureLayout;
                    float width2 = scaleGestureLayout2.getWidth();
                    float height2 = scaleGestureLayout.getHeight();
                    Rect rect2 = scaleGestureLayout2.o;
                    if (rect2 != null) {
                        float fWidth = rect2.width();
                        Rect rect3 = scaleGestureLayout2.o;
                        if (rect3 != null) {
                            float fHeight = rect3.height();
                            float f2 = fWidth / fHeight;
                            float f3 = width2 / height2;
                            float f4 = 0.0f;
                            if (f2 > f3) {
                                float f5 = (fHeight * width2) / fWidth;
                                float f6 = (height2 - f5) / 2;
                                f = f6;
                                height2 = f6 + f5;
                            } else if (f2 < f3) {
                                float f7 = (fWidth * height2) / fHeight;
                                float f8 = (width2 - f7) / 2;
                                f = 0.0f;
                                f4 = f8;
                                width2 = f8 + f7;
                                height2 = scaleGestureLayout2.getHeight();
                            } else {
                                f = 0.0f;
                            }
                            scaleGestureLayout2.n = new RectF(f4, f, width2, height2);
                        }
                    }
                }
            });
            scaleGestureLayout.setZoomListener(new InterfaceC2312281FWd() { // from class: X.0M22
                @Override // X.InterfaceC2312281FWd
                public final void LJJJLZIJ() {
                }

                @Override // X.InterfaceC2312281FWd
                public final void onLongPress() {
                }

                @Override // X.InterfaceC2312281FWd
                public final void onExit() {
                    this.LIZ.p2(false);
                }

                @Override // X.InterfaceC2312281FWd
                public final void LIZIZ() {
                    C0M23 c0m23 = this.LIZ.f;
                    if (c0m23 != null) {
                        c0m23.LIZIZ();
                    }
                }

                @Override // X.InterfaceC2312281FWd
                public final void onClick() {
                    C0M23 c0m23 = this.LIZ.f;
                    if (c0m23 != null) {
                        c0m23.LLLIIII();
                    }
                }

                @Override // X.InterfaceC2312281FWd
                public final void LIZ(float f) {
                    C0M23 c0m23 = this.LIZ.f;
                    if (c0m23 != null) {
                        c0m23.LLZLL(f);
                    }
                }

                @Override // X.InterfaceC2312281FWd
                public final void onScaleEnd(float f) {
                    C0M23 c0m23 = this.LIZ.f;
                    if (c0m23 != null) {
                        c0m23.W1(f, true);
                    }
                }
            });
        }
        if (!ImAlbumGestureExp.LIZJ) {
            return;
        }
        InterfaceC560570Lrw interfaceC560570Lrw = this.a.B;
        if (interfaceC560570Lrw != null) {
            mediaModelLIZIZ = interfaceC560570Lrw.LIZIZ();
        } else {
            mediaModelLIZIZ = null;
        }
        MediaModel mediaModel6 = this.b;
        if (mediaModel6 != null) {
            lValueOf = Long.valueOf(mediaModel6.getId());
        } else {
            lValueOf = null;
        }
        if (mediaModelLIZIZ != null) {
            lValueOf2 = Long.valueOf(mediaModelLIZIZ.getId());
        } else {
            lValueOf2 = null;
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA_ALBUM, "not anchorMedia, no Animation", null);
            return;
        }
        C0M23 c0m23 = this.f;
        if (c0m23 == null || (viewG3 = c0m23.g3(true)) == null) {
            return;
        }
        C0M29 c0m29 = new C0M29() { // from class: X.0M2A
            @Override // X.C0M29
            public final View LIZ() {
                return viewG3;
            }
        };
        ScaleGestureLayout scaleGestureLayout2 = this.e;
        if (scaleGestureLayout2 == null) {
            return;
        }
        Rect rectLIZIZ = c0m29.LIZIZ();
        View viewLIZ = c0m29.LIZ();
        if (viewLIZ != null && ViewCompat.isAttachedToWindow(viewLIZ)) {
            rect = new Rect();
            viewLIZ.getGlobalVisibleRect(rect);
        }
        C838640WoN c838640WoN = new C838640WoN();
        C0M21 animationConfiguration = o2();
        Intrinsics.checkNotNullParameter(animationConfiguration, "animationConfiguration");
        scaleGestureLayout2.v = new ScaleGestureLayout$animateAppear$1(scaleGestureLayout2, rectLIZIZ, rect, c838640WoN, animationConfiguration);
        if (scaleGestureLayout2.o == null || scaleGestureLayout2.getWidth() <= 0 || scaleGestureLayout2.getHeight() <= 0 || (scaleGestureLayout$animateAppear$1 = scaleGestureLayout2.v) == null) {
            return;
        }
        scaleGestureLayout$animateAppear$1.run();
    }

    public void m2(MediaModel data, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        l2(data);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMediaEditBaseHolder(View itemView, IMMediaEditViewModel viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.c = -1;
        this.d = -1;
        this.g = new AObjectS146S0100000_6(this, 123);
        this.h = new AObjectS151S0100000_13(this, 91);
    }

    public final Pair s2(int i, int i2, View toResizeView) {
        WindowManager windowManager;
        Display defaultDisplay;
        Intrinsics.checkNotNullParameter(toResizeView, "toResizeView");
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        if (this.c <= 0 || this.d <= 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            FragmentActivity fragmentActivityI2 = i2();
            if (fragmentActivityI2 != null && (windowManager = fragmentActivityI2.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            int i3 = displayMetrics.widthPixels;
            this.c = i3;
            int i4 = displayMetrics.heightPixels;
            this.d = i4;
            if (i3 <= 0 || i4 <= 0) {
                return null;
            }
        }
        float f = i2 / i;
        int i5 = this.d;
        float f2 = i5;
        int i6 = this.c;
        float f3 = i6;
        if (f > f2 / f3) {
            i6 = (int) (f2 / f);
        } else {
            i5 = (int) (f3 * f);
        }
        ViewGroup.LayoutParams layoutParams = toResizeView.getLayoutParams();
        layoutParams.height = i5;
        layoutParams.width = i6;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(toResizeView, layoutParams);
        return new Pair(Integer.valueOf(i6), Integer.valueOf(i5));
    }
}
