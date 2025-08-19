package com.ss.android.ugc.aweme.tools.infini.sticker.utils;

import X.C0S4R;
import X.C500380Jd3;
import X.C718260Rzh;
import X.C733480Sj9;
import X.C733600SjL;
import X.C734710Sl8;
import X.C736350Snm;
import X.C741130SvU;
import X.C741150SvW;
import X.C741170SvY;
import X.InterfaceC733950Sju;
import X.InterfaceC738070SqY;
import X.RunnableC741160SvX;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniASVEEditorDelegate;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS49S1300000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerDragPerfHelper {
    public final EditStickerAdaptApi LIZ;
    public final InfiniWindowsPreviewApi LIZIZ;
    public final CreationData LIZJ;
    public final TransmitHandler LIZLLL;
    public final RunnableC741160SvX LJ;
    public C741150SvW LJFF;

    public final void LIZJ() {
        QmiHandler.removeCallbacks2(this.LIZLLL, this.LJ);
        C741150SvW c741150SvW = this.LJFF;
        if (c741150SvW != null && c741150SvW.LIZLLL) {
            AFLambdaS315S0000000_17.get$arr$(322);
            LIZIZ(c741150SvW, null);
            this.LIZLLL.postDelayed(this.LJ, ((Number) StickerDragPerfSpanSetting.LIZ.getValue()).longValue());
        }
    }

    public static BaseSticker LIZLLL(C741170SvY c741170SvY) {
        Object obj;
        BaseSticker baseSticker;
        if (c741170SvY != null) {
            obj = c741170SvY.LIZIZ;
        } else {
            obj = null;
        }
        if (!(obj instanceof BaseSticker) || (baseSticker = (BaseSticker) obj) == null || (!(baseSticker instanceof C733480Sj9) && !(baseSticker instanceof C733600SjL))) {
            return null;
        }
        return baseSticker;
    }

    public final String LIZ(C733600SjL c733600SjL) {
        String uuid;
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        String str = c733600SjL.j;
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = this.LIZIZ;
        c718260Rzh.getClass();
        BaseStickerParams baseStickerParamsLJIJI = C718260Rzh.LIZ(infiniWindowsPreviewApi, str).getEditor().LJIILJJIL().LJIJI(c733600SjL.L.LIZIZ.getUuid());
        if (baseStickerParamsLJIJI != null && (uuid = baseStickerParamsLJIJI.getUuid()) != null) {
            return uuid;
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.ss.android.ugc.tools.sticker.manager.BaseSticker] */
    public final void LJ(C741170SvY c741170SvY) {
        C733600SjL c733600SjLLIZLLL;
        String strLIZ;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        if (!StickerDragPerfSetting.LIZ()) {
            return;
        }
        if (c741170SvY != null) {
            c733600SjLLIZLLL = LIZLLL(c741170SvY);
        } else {
            c733600SjLLIZLLL = null;
        }
        if (c733600SjLLIZLLL instanceof C733480Sj9) {
            strLIZ = ((C733480Sj9) c733600SjLLIZLLL).L.LIZIZ.getStickerUuid();
        } else if (c733600SjLLIZLLL instanceof C733600SjL) {
            strLIZ = LIZ(c733600SjLLIZLLL);
        } else {
            strLIZ = "";
        }
        if (c733600SjLLIZLLL == null || strLIZ.length() == 0 || ((interfaceC738070SqYLJIIIIZZ = this.LIZ.jy().LJIIIIZZ()) != null && interfaceC738070SqYLJIIIIZZ.LIZIZ() && !(interfaceC738070SqYLJIIIIZZ.F9() instanceof C733480Sj9))) {
            QmiHandler.removeCallbacks2(this.LIZLLL, this.LJ);
            return;
        }
        C741150SvW c741150SvW = this.LJFF;
        if (c741150SvW != null) {
            Intrinsics.checkNotNull(c741150SvW);
            if (TextUtils.equals(strLIZ, c741150SvW.LIZIZ)) {
                return;
            }
        }
        this.LJFF = new C741150SvW(this, c733600SjLLIZLLL, strLIZ);
        LIZJ();
    }

    public final void LJFF(C741170SvY c741170SvY) {
        boolean z;
        C741150SvW c741150SvW;
        BaseSticker baseStickerLIZLLL;
        if (!StickerDragPerfSetting.LIZ()) {
            return;
        }
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = this.LIZ.jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null && interfaceC738070SqYLJIIIIZZ.LIZIZ()) {
            z = interfaceC738070SqYLJIIIIZZ.F9() instanceof C733480Sj9;
        } else {
            z = true;
        }
        if (z && (c741150SvW = this.LJFF) != null && c741150SvW.LIZLLL && c741170SvY != null && (baseStickerLIZLLL = LIZLLL(c741170SvY)) != null && (((baseStickerLIZLLL instanceof C733480Sj9) && TextUtils.equals(c741150SvW.LIZIZ, ((C733480Sj9) baseStickerLIZLLL).L.LIZIZ.getStickerUuid())) || ((baseStickerLIZLLL instanceof C733600SjL) && TextUtils.equals(c741150SvW.LIZIZ, c741150SvW.LJ.LIZ((C733600SjL) baseStickerLIZLLL))))) {
            AFLambdaS315S0000000_17.get$arr$(323);
            LIZIZ(c741150SvW, new ALambdaS490S0200000_17(this, c741150SvW, 376));
        }
        if (StickerDragPerfSetting.LIZ()) {
            QmiHandler.removeCallbacks2(this.LIZLLL, this.LJ);
            this.LJFF = null;
        }
    }

    public final void LIZIZ(C741150SvW c741150SvW, Function1<? super Boolean, Unit> function1) {
        StickerContainer container;
        Pair pair;
        C734710Sl8 c734710Sl8LJJIIZI;
        String strLIZ = C500380Jd3.LIZ();
        c741150SvW.LIZJ.put(strLIZ, new C741130SvU());
        String str = c741150SvW.LIZIZ;
        String str2 = c741150SvW.LIZ.j;
        final ALambdaS49S1300000_17 aLambdaS49S1300000_17 = new ALambdaS49S1300000_17(c741150SvW, (C741150SvW) function1, (Function1<? super Boolean, Unit>) strLIZ, (String) this, (StickerDragPerfHelper) 4);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC733950Sju interfaceC733950SjuM6 = this.LIZ.M6(str2);
        if (interfaceC733950SjuM6 != null) {
            container = interfaceC733950SjuM6.getContainer();
        } else {
            container = null;
        }
        if (C0S4R.LIZ()) {
            InterfaceC733950Sju interfaceC733950SjuM62 = this.LIZ.M6(str2);
            if (interfaceC733950SjuM62 != null && (c734710Sl8LJJIIZI = interfaceC733950SjuM62.LJJIIZI()) != null) {
                pair = TuplesKt.to(Integer.valueOf(c734710Sl8LJJIIZI.LIZJ()), Integer.valueOf(c734710Sl8LJJIIZI.LIZ()));
            } else {
                pair = TuplesKt.to(1, 1);
            }
        } else {
            C736350Snm.LIZ.getClass();
            pair = TuplesKt.to(Integer.valueOf(C736350Snm.LJIIJJI(null)), Integer.valueOf(C736350Snm.LJII(null)));
        }
        final int iIntValue = ((Number) pair.getFirst()).intValue();
        final int iIntValue2 = ((Number) pair.getSecond()).intValue();
        C736350Snm.LIZ.getClass();
        final int iLJIILIIL = C736350Snm.LJIILIIL(container);
        final float fLJIIJJI = (C736350Snm.LJIIJJI(container) - iIntValue) / 2;
        this.LIZ.jy().getEditor().LJIIL(str, str2, new Function1<float[], Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.utils.StickerDragPerfHelper$getStickerBoundingBox$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(float[] fArr) {
                final float[] fArr2 = fArr;
                if (fArr2 != null) {
                    float f = fArr2[0];
                    int i = iIntValue;
                    float f2 = fLJIIJJI;
                    fArr2[0] = (f * i) + f2;
                    float f3 = fArr2[1];
                    int i2 = iIntValue2;
                    int i3 = iLJIILIIL;
                    fArr2[1] = (f3 * i2) + i3;
                    fArr2[2] = (fArr2[2] * i) + f2;
                    fArr2[3] = (fArr2[3] * i2) + i3;
                }
                StickerDragPerfHelper stickerDragPerfHelper = this;
                final long j = jElapsedRealtime;
                new Function0<String>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.utils.StickerDragPerfHelper$getStickerBoundingBox$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getStickerBoundingBox: ");
                        sb.append(SystemClock.elapsedRealtime() - j);
                        sb.append("ms, box=");
                        sb.append(fArr2);
                        return StringBuilderCache.release(sb);
                    }
                };
                stickerDragPerfHelper.getClass();
                aLambdaS49S1300000_17.invoke(fArr2);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0SvX] */
    public StickerDragPerfHelper(EditStickerAdaptApi editStickerAdaptApi, InfiniWindowsPreviewApi previewApi, CreationData creationData) {
        Intrinsics.checkNotNullParameter(editStickerAdaptApi, "editStickerAdaptApi");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = editStickerAdaptApi;
        this.LIZIZ = previewApi;
        this.LIZJ = creationData;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StickerDragPerfHelper_<init>_timerHandler");
        this.LIZLLL = transmitHandler;
        this.LJ = new Runnable() { // from class: X.0SvX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ();
            }
        };
    }
}
