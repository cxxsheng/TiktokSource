package com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager;

import X.C0S1H;
import X.C0U0Y;
import X.C2268221DjV;
import X.C676260QXt;
import X.C677850Qbc;
import X.C677860Qbd;
import X.C769420U0b;
import X.InterfaceC744470T2c;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.property.CoverAutoCutFrameExp;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.PickFrameScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS100S1200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AutoCutManager {
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static Bitmap LJIIIIZZ;
    public static WeakReference<PickFrameScene> LJIIJ;
    public static AutoCutManager$triggerAutoCut$3 LJIILJJIL;
    public static final AutoCutManager LIZ = new AutoCutManager();
    public static float LIZIZ = -1.0f;
    public static RectF LJFF = new RectF();
    public static float LJI = -1.0f;
    public static final RectF LJII = new RectF();
    public static final RectF LJIIIZ = new RectF();
    public static final InterfaceC744470T2c LJIIJJI = C2268221DjV.LIZ().LJIIZILJ();
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(407));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(259));
    public static String LJIILL = "";

    public static PreviewApiComponent LIZJ() {
        PickFrameScene pickFrameScene;
        WeakReference<PickFrameScene> weakReference = LJIIJ;
        if (weakReference != null && (pickFrameScene = weakReference.get()) != null) {
            return pickFrameScene.LLJZIJLIL();
        }
        return null;
    }

    public static void LJI(RectF box) {
        Intrinsics.checkNotNullParameter(box, "box");
        EventBusWrapper.post(new C769420U0b(true));
        LJ = false;
        LIZLLL = true;
        LIZJ = true;
    }

    public final void LJFF(float f) {
        float f2 = LIZIZ;
        if (f2 > 0.0f && f != f2) {
            LJFF.setEmpty();
            LJII.setEmpty();
            ((HashMap) LJIIL.getValue()).clear();
            boolean z = LIZJ;
            if (!z) {
                LIZLLL = false;
            }
            LIZIZ = f;
            if (z && LIZLLL) {
                LIZ(this, false, 3);
                return;
            }
            Lazy lazy = CoverAutoCutFrameExp.LIZ;
            if (((Number) lazy.getValue()).intValue() == 1) {
                LIZ(this, false, 3);
                EventBusWrapper.post(new C769420U0b(true));
                return;
            } else {
                if (((Number) lazy.getValue()).intValue() != 2) {
                    return;
                }
                EventBusWrapper.post(new C769420U0b(false));
                return;
            }
        }
        LIZIZ = f;
    }

    public static void LIZIZ(RectF rectF, RectF rectF2) {
        if (!rectF.isEmpty() && !rectF2.isEmpty() && Math.abs(rectF.left - rectF2.left) <= 0.005f && Math.abs(rectF.right - rectF2.right) <= 0.005f && Math.abs(rectF.top - rectF2.top) <= 0.005f && Math.abs(rectF.bottom - rectF2.bottom) <= 0.005f) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
            C677850Qbc c677850Qbc = new C677850Qbc();
            C677860Qbd c677860Qbd = c677850Qbc.LIZ;
            c677860Qbd.LIZ = "已在最优选区";
            c677860Qbd.LJI = true;
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(validTopActivity, c677850Qbc).show();
        }
    }

    public static void LIZLLL(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (!bitmap.isRecycled()) {
            LIZJ = false;
            LJIIIIZZ = bitmap;
            if (((Number) CoverAutoCutFrameExp.LIZ.getValue()).intValue() == 2) {
                EventBusWrapper.post(new C769420U0b(false));
                LIZLLL = false;
            }
            if (z) {
                RectF rectF = LJIIIZ;
                if (!rectF.isEmpty()) {
                    PreviewApiComponent previewApiComponentLIZJ = LIZJ();
                    if (previewApiComponentLIZJ != null) {
                        previewApiComponentLIZJ.O30(rectF, false);
                    }
                    EventBusWrapper.post(new C769420U0b(true));
                    LIZLLL = true;
                    return;
                }
            }
            LJIIJJI.LJIIIIZZ(CollectionsKt__CollectionsJVMKt.listOf(bitmap), LIZIZ, AFLambdaS375S0000000_18.get$arr$(51));
        }
    }

    public static void LJ(String path, String creationId, Function1 callback) {
        AspectRatio aspectRatio;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.isRecycled()) {
            InterfaceC744470T2c interfaceC744470T2c = LJIIJJI;
            List<Bitmap> listListOf = CollectionsKt__CollectionsJVMKt.listOf(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() > bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight()) {
                aspectRatio = AspectRatio.Ratio16_10.INSTANCE;
            } else {
                aspectRatio = AspectRatio.Ratio3_4.INSTANCE;
            }
            interfaceC744470T2c.LJIIIIZZ(listListOf, aspectRatio.getValue(), new ALambdaS100S1200000_18(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, (Bitmap) creationId, (String) callback, (Function1<? super String, Unit>) 0));
            return;
        }
        callback.invoke("");
    }

    public static void LIZ(AutoCutManager autoCutManager, boolean z, int i) {
        float f;
        PickFrameScene pickFrameScene;
        C0S1H c0s1h;
        int iYm0;
        PickFrameScene pickFrameScene2;
        if ((i & 1) != 0) {
            f = LJI;
        } else {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        autoCutManager.getClass();
        if (f >= 0.0f) {
            WeakReference<PickFrameScene> weakReference = LJIIJ;
            if (weakReference != null && (pickFrameScene2 = weakReference.get()) != null && pickFrameScene2.f12455J) {
                RectF rectF = LJII;
                if (rectF.bottom > 0.0f) {
                    PreviewApiComponent previewApiComponentLIZJ = LIZJ();
                    if (previewApiComponentLIZJ != null) {
                        previewApiComponentLIZJ.O30(rectF, true);
                    }
                    if (z) {
                        LIZIZ(LJFF, rectF);
                    }
                } else {
                    EventBusWrapper.post(new C769420U0b(false));
                    LIZLLL = false;
                    Bitmap bitmap = LJIIIIZZ;
                    if (bitmap == null) {
                        return;
                    }
                    LJIIJJI.LJIIIIZZ(CollectionsKt__CollectionsJVMKt.listOf(bitmap), LIZIZ, AFLambdaS375S0000000_18.get$arr$(50));
                    return;
                }
            } else {
                RectF rectF2 = (RectF) ((HashMap) LJIIL.getValue()).get(Integer.valueOf((int) (100 * f)));
                if (rectF2 != null) {
                    PreviewApiComponent previewApiComponentLIZJ2 = LIZJ();
                    if (previewApiComponentLIZJ2 != null) {
                        previewApiComponentLIZJ2.O30(rectF2, true);
                    }
                    if (z) {
                        LIZIZ(LJFF, rectF2);
                    }
                } else {
                    EventBusWrapper.post(new C769420U0b(false));
                    LIZLLL = false;
                    WeakReference<PickFrameScene> weakReference2 = LJIIJ;
                    if (weakReference2 == null || (pickFrameScene = weakReference2.get()) == null || (c0s1h = pickFrameScene.D) == null) {
                        return;
                    }
                    PreviewApiComponent previewApiComponentLIZJ3 = LIZJ();
                    if (previewApiComponentLIZJ3 != null) {
                        iYm0 = previewApiComponentLIZJ3.Ym0();
                    } else {
                        iYm0 = 1000;
                    }
                    Bitmap bitmapLJJIFFI = c0s1h.LJJIFFI(iYm0);
                    if (bitmapLJJIFFI == null) {
                        return;
                    }
                    LIZ.LJII(bitmapLJJIFFI, LJI, true, false, false, true, "", null);
                    return;
                }
            }
            EventBusWrapper.post(new C769420U0b(true));
            LIZLLL = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager$triggerAutoCut$3, java.lang.Runnable] */
    public final void LJII(final Bitmap bitmap, final float f, final boolean z, boolean z2, boolean z3, final boolean z4, String requestId, final Function2<? super String, ? super RectF, Unit> function2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (!CoverAutoCutFrameExp.LIZ()) {
            return;
        }
        LJIILL = requestId;
        AutoCutManager$triggerAutoCut$3 autoCutManager$triggerAutoCut$3 = LJIILJJIL;
        if (autoCutManager$triggerAutoCut$3 != null) {
            QmiHandler.removeCallbacks2((Handler) LJIILIIL.getValue(), autoCutManager$triggerAutoCut$3);
        }
        LJI = f;
        if (!z2 && !z3) {
            EventBusWrapper.post(new C769420U0b(false));
            LIZLLL = false;
        }
        if (z4) {
            Lazy lazy = LJIIL;
            int i = (int) (100 * f);
            if (((HashMap) lazy.getValue()).containsKey(Integer.valueOf(i))) {
                EventBusWrapper.post(new C0U0Y(0));
                if (z) {
                    LJ = false;
                    LIZ(this, false, 3);
                    Object obj = ((HashMap) lazy.getValue()).get(Integer.valueOf(i));
                    if (obj != 0 && function2 != null) {
                        function2.invoke(LJIILL, obj);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        ?? r4 = new Runnable() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager$triggerAutoCut$3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC744470T2c interfaceC744470T2c = AutoCutManager.LJIIJJI;
                List<Bitmap> listListOf = CollectionsKt__CollectionsJVMKt.listOf(bitmap);
                AutoCutManager autoCutManager = AutoCutManager.LIZ;
                float f2 = AutoCutManager.LIZIZ;
                final boolean z5 = z4;
                final float f3 = f;
                final Function2<String, RectF, Unit> function22 = function2;
                final boolean z6 = z;
                interfaceC744470T2c.LJIIIIZZ(listListOf, f2, new Function1<RectF, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager$triggerAutoCut$3.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(RectF rectF) {
                        RectF it = rectF;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (it.bottom < 0.0f) {
                            EventBusWrapper.post(new C0U0Y(0));
                        } else {
                            float f4 = it.left;
                            float f5 = it.top;
                            RectF rectF2 = new RectF(f4, f5, it.right + f4, it.bottom + f5);
                            if (z5) {
                                AutoCutManager autoCutManager2 = AutoCutManager.LIZ;
                                ((HashMap) AutoCutManager.LJIIL.getValue()).put(Integer.valueOf((int) (f3 * 100)), rectF2);
                            }
                            Function2<String, RectF, Unit> function23 = function22;
                            if (function23 != null) {
                                function23.invoke(AutoCutManager.LJIILL, rectF2);
                            }
                            EventBusWrapper.post(new C0U0Y(0));
                            if (z6) {
                                AutoCutManager autoCutManager3 = AutoCutManager.LIZ;
                                AutoCutManager.LJ = false;
                                AutoCutManager.LIZ(autoCutManager3, false, 3);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        };
        LJIILJJIL = r4;
        ((Handler) LJIILIIL.getValue()).postDelayed(r4, 100L);
    }
}
