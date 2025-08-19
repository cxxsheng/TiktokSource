package com.ss.android.ugc.aweme.im.service.share;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast;
import com.ss.android.ugc.aweme.im.service.share.IBottomToast;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public interface IBottomToast {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static WeakReference<IBottomToast> LIZIZ;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class SlideDirection {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ SlideDirection[] $VALUES;
            public static final SlideDirection DOWN_SLIDE;
            public static final SlideDirection LEFT_SLIDE;
            public static final SlideDirection NO_SLIDE;
            public static final SlideDirection RIGHT_SLIDE;
            public static final SlideDirection UP_SLIDE;
            public final int value;

            public static EnumEntries<SlideDirection> getEntries() {
                return $ENTRIES;
            }

            public final int getValue() {
                return this.value;
            }

            public static SlideDirection[] values() {
                return (SlideDirection[]) $VALUES.clone();
            }

            static {
                SlideDirection slideDirection = new SlideDirection("NO_SLIDE", 0, 0);
                NO_SLIDE = slideDirection;
                SlideDirection slideDirection2 = new SlideDirection("LEFT_SLIDE", 1, 1);
                LEFT_SLIDE = slideDirection2;
                SlideDirection slideDirection3 = new SlideDirection("RIGHT_SLIDE", 2, 2);
                RIGHT_SLIDE = slideDirection3;
                SlideDirection slideDirection4 = new SlideDirection("UP_SLIDE", 3, 4);
                UP_SLIDE = slideDirection4;
                SlideDirection slideDirection5 = new SlideDirection("DOWN_SLIDE", 4, 8);
                DOWN_SLIDE = slideDirection5;
                SlideDirection[] slideDirectionArr = {slideDirection, slideDirection2, slideDirection3, slideDirection4, slideDirection5};
                $VALUES = slideDirectionArr;
                $ENTRIES = EnumEntriesKt.enumEntries(slideDirectionArr);
            }

            public static SlideDirection valueOf(String str) {
                return (SlideDirection) Enum.valueOf(SlideDirection.class, str);
            }

            public SlideDirection(String str, int i, int i2) {
                this.value = i2;
            }
        }

        public static void LIZIZ() {
            IBottomToast iBottomToast;
            if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                WeakReference<IBottomToast> weakReference = LIZIZ;
                if (weakReference != null && (iBottomToast = weakReference.get()) != null) {
                    iBottomToast.dismiss(false);
                }
                LIZIZ = null;
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "IBottomToast$Companion_dismissToast");
            transmitHandler.post(new Runnable() { // from class: X.0y2O
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IBottomToast iBottomToast2;
                    WeakReference<IBottomToast> weakReference2 = IBottomToast.Companion.LIZIZ;
                    if (weakReference2 != null && (iBottomToast2 = weakReference2.get()) != null) {
                        iBottomToast2.dismiss(false);
                    }
                    IBottomToast.Companion.LIZIZ = null;
                }
            });
        }

        public static void LIZ(final Activity activity, final IBottomToast iBottomToast) {
            if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                LIZIZ();
                if (iBottomToast != null) {
                    LIZIZ = new WeakReference<>(iBottomToast);
                    return;
                }
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "IBottomToast$Companion_addToastToRef");
            transmitHandler.post(new Runnable(activity, iBottomToast) { // from class: X.0y2N
                public CallbackRunnable _d_p;
                public final /* synthetic */ IBottomToast a;

                {
                    this.a = iBottomToast;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    IBottomToast.Companion.LIZIZ();
                    if (this.a != null) {
                        IBottomToast.Companion.LIZIZ = new WeakReference<>(this.a);
                    }
                }
            });
        }
    }

    public interface IBottomToastBuilder {
        BottomToast.BottomToastBuilder LIZ(Map map);

        IBottomToastBuilder setAutoDismissTime(int i);

        IBottomToastBuilder setEnterAnimator(ShareFloatingAnimator shareFloatingAnimator);

        IBottomToastBuilder setExitAnimator(ShareFloatingAnimator shareFloatingAnimator);

        IBottomToastBuilder setIsCustomBottomMargin(boolean z);

        IBottomToastBuilder setMarginBottomTop(int i);

        IBottomToastBuilder setRootView(View view);

        IBottomToastBuilder setSlideDirection(int i);

        IBottomToastBuilder setSlideVanishDirection(int i);

        IBottomToast show();
    }

    void dismiss(boolean z);

    public static final class ShareFloatingAnimator {
        public long LIZ = 300;
        public float LIZIZ = 1.0f;
        public float LIZJ = 1.0f;
        public TimeInterpolator LIZLLL;
        public float LJ;
        public float LJFF;
        public int LJI;
        public int LJII;

        public final void setAlphaEnd(float f) {
            this.LIZJ = f;
        }

        public final void setAlphaStart(float f) {
            this.LIZIZ = f;
        }

        public final void setDuration(long j) {
            this.LIZ = j;
        }

        public final void setInterpolator(TimeInterpolator timeInterpolator) {
            this.LIZLLL = timeInterpolator;
        }

        public final void setMarginBottomYEnd(int i) {
            this.LJII = i;
        }

        public final void setMarginBottomYStart(int i) {
            this.LJI = i;
        }

        public final void setTransitionYEnd(float f) {
            this.LJFF = f;
        }

        public final void setTransitionYStart(float f) {
            this.LJ = f;
        }
    }
}
