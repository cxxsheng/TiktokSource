package com.ss.android.ugc.aweme.payment.ability;

import X.C1684710tpi;
import X.C1695330u6q;
import X.C1695420u6z;
import X.C1CZE;
import X.C1CZX;
import X.C1CZY;
import X.C1CZZ;
import X.C2236641CZf;
import X.C2236651CZg;
import X.C2236691CZk;
import X.C909680Zff;
import X.InterfaceC2236631CZe;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.IPaymentInnerService;
import com.ss.android.ugc.aweme.payment.model.PreviewConfig;
import com.ss.android.ugc.aweme.payment.util.AdsPaymentUIUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS13S0120000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PaymentBlockAbility implements C1CZE {
    public C1695330u6q LIZ;
    public C909680Zff LIZIZ;
    public InterfaceC2236631CZe LIZJ;
    public IPaymentInnerService LIZLLL;
    public Map<String, String> LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public float LJIIIZ;
    public long LJIIJ = -1;

    @Override // X.C1CZL
    public final void LIZ() {
    }

    @Override // X.C1CZL
    public final void LJII() {
    }

    @Override // X.C1CZL
    public final void onShow() {
    }

    @Override // X.C1CZL
    public final void onHide() {
        this.LJII = false;
        this.LJFF = false;
        this.LJI = false;
        this.LJIIJ = -1L;
        this.LJIIIIZZ = false;
    }

    @Override // X.C1CZL
    public final void release() {
        this.LJII = false;
        this.LJFF = false;
        this.LJI = false;
        this.LJIIJ = -1L;
        this.LJIIIIZZ = false;
        this.LJIIIZ = 0.0f;
    }

    @Override // X.C1CZE
    public final C1684710tpi LJIILL() {
        C2236651CZg c2236651CZgLIZ;
        C2236691CZk c2236691CZk;
        PreviewConfig previewConfig;
        C909680Zff c909680Zff = this.LIZIZ;
        C1684710tpi c1684710tpi = null;
        if (c909680Zff != null) {
            c2236651CZgLIZ = c909680Zff.LIZ();
        } else {
            c2236651CZgLIZ = null;
        }
        if ((c2236651CZgLIZ instanceof C2236691CZk) && (c2236691CZk = (C2236691CZk) c2236651CZgLIZ) != null) {
            int i = c2236691CZk.LIZIZ;
            C1695330u6q c1695330u6q = this.LIZ;
            boolean z = false;
            if (c1695330u6q != null && (previewConfig = c1695330u6q.LJFF) != null && !previewConfig.LIZ) {
                z = true;
            }
            c1684710tpi = new C1684710tpi(i, !z, this.LJIIIZ);
        }
        return c1684710tpi;
    }

    public final String LJIJJLI() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentBlockAbility[");
        sb.append(hashCode());
        sb.append("][");
        C1695330u6q c1695330u6q = this.LIZ;
        Integer num = null;
        if (c1695330u6q != null) {
            str = c1695330u6q.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("][");
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null) {
            num = c1695330u6q2.LIZLLL;
        }
        sb.append(num);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1CZL
    public final void LJFF() {
        long jLongValue;
        long jLongValue2;
        boolean z;
        boolean z2;
        boolean z3;
        View viewLJIILLIIL;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        C1695420u6z c1695420u6z;
        Long l;
        C1695420u6z c1695420u6z2;
        Long l2;
        C1695330u6q c1695330u6q;
        C1695420u6z c1695420u6z3;
        Long l3;
        PreviewConfig previewConfig;
        Function0<Long> function0;
        Long lInvoke;
        PreviewConfig previewConfig2;
        Function0<Long> function02;
        Long lInvoke2;
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null && (previewConfig2 = c1695330u6q2.LJFF) != null && (function02 = previewConfig2.LIZJ) != null && (lInvoke2 = function02.invoke()) != null) {
            jLongValue = lInvoke2.longValue();
        } else {
            jLongValue = 0;
        }
        C1695330u6q c1695330u6q3 = this.LIZ;
        if (c1695330u6q3 != null && (previewConfig = c1695330u6q3.LJFF) != null && (function0 = previewConfig.LIZLLL) != null && (lInvoke = function0.invoke()) != null) {
            jLongValue2 = lInvoke.longValue();
        } else {
            jLongValue2 = 0;
        }
        long j = this.LJIIJ;
        if (jLongValue <= j && j <= jLongValue2) {
            z = true;
        } else {
            z = false;
        }
        C1695330u6q c1695330u6q4 = this.LIZ;
        if (c1695330u6q4 != null && (c1695420u6z2 = c1695330u6q4.LJI) != null && (l2 = c1695420u6z2.LJIILL) != null && l2.longValue() == 2 && (c1695330u6q = this.LIZ) != null && (c1695420u6z3 = c1695330u6q.LJI) != null && (l3 = c1695420u6z3.LJIIJ) != null && l3.longValue() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1695330u6q c1695330u6q5 = this.LIZ;
        if (c1695330u6q5 != null && (c1695420u6z = c1695330u6q5.LJI) != null && (l = c1695420u6z.LJIILL) != null && l.longValue() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        InterfaceC2236631CZe interfaceC2236631CZe = this.LIZJ;
        if (interfaceC2236631CZe != null && (viewLJIILLIIL = interfaceC2236631CZe.LJIILLIIL()) != null) {
            if (!z3 && !z && !z2) {
                if (viewLJIILLIIL.getVisibility() != 0) {
                    LJIL(false, z, z2);
                    return;
                }
                Drawable background = viewLJIILLIIL.getBackground();
                if ((background instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) background) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                    AdsPaymentUIUtils.LIZ(new ALambdaS13S0120000_48(this, z, z2, 1), bitmap);
                    return;
                }
                String strLJIJJLI = LJIJJLI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkStatus: blockView background is ");
                sb.append(viewLJIILLIIL.getBackground());
                ALog.i(strLJIJJLI, StringBuilderCache.release(sb));
                return;
            }
            if (viewLJIILLIIL.getVisibility() == 0) {
                if (z || z2) {
                    LJIL(true, z, z2);
                    return;
                }
                return;
            }
            return;
        }
        ALog.i(LJIJJLI(), "checkStatus: blockView is null");
    }

    @Override // X.C1CZL
    public final void LJIIJ(C1CZZ paymentDataProvider) {
        Intrinsics.checkNotNullParameter(paymentDataProvider, "paymentDataProvider");
        this.LIZ = paymentDataProvider.LIZ;
        this.LIZJ = paymentDataProvider.LJ;
        this.LIZIZ = paymentDataProvider.LIZJ;
        this.LJ = paymentDataProvider.LJFF;
        this.LIZLLL = paymentDataProvider.LIZLLL;
    }

    @Override // X.C1CZE
    public final void LJIIIZ(String reason) {
        InterfaceC2236631CZe interfaceC2236631CZe;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LJIIIIZZ && (interfaceC2236631CZe = this.LIZJ) != null) {
            interfaceC2236631CZe.LJIIIIZZ("hide_payment_block_view", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)), null);
        }
        this.LJIIIIZZ = false;
        this.LJFF = false;
    }

    @Override // X.C1CZE
    public final void LJIILIIL(Integer num) {
        boolean z;
        PreviewConfig previewConfig;
        if (num != null) {
            num.intValue();
            this.LJFF = false;
            String strLJIJJLI = LJIJJLI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showBlockView: start, callback=");
            sb.append(this.LIZJ);
            ALog.i(strLJIJJLI, StringBuilderCache.release(sb));
            int iIntValue = num.intValue();
            C1695330u6q c1695330u6q = this.LIZ;
            if (c1695330u6q != null && (previewConfig = c1695330u6q.LJFF) != null && !previewConfig.LIZ) {
                z = true;
            } else {
                z = false;
            }
            C1684710tpi c1684710tpi = new C1684710tpi(iIntValue, !z, this.LJIIIZ);
            InterfaceC2236631CZe interfaceC2236631CZe = this.LIZJ;
            if (interfaceC2236631CZe != null) {
                interfaceC2236631CZe.LJIILIIL(c1684710tpi);
            }
            String strLJIJJLI2 = LJIJJLI();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showBlockView: invoke player stop, callback=");
            sb2.append(this.LIZJ);
            ALog.i(strLJIJJLI2, StringBuilderCache.release(sb2));
            InterfaceC2236631CZe interfaceC2236631CZe2 = this.LIZJ;
            if (interfaceC2236631CZe2 != null) {
                interfaceC2236631CZe2.LJJIIZ();
            }
            if (num.intValue() == 2 && !this.LJII) {
                InterfaceC2236631CZe interfaceC2236631CZe3 = this.LIZJ;
                if (interfaceC2236631CZe3 != null) {
                    interfaceC2236631CZe3.LIZIZ("ce_video_iaaplay_end", this.LJ);
                }
                this.LJII = true;
            }
            if (!this.LJIIIIZZ) {
                InterfaceC2236631CZe interfaceC2236631CZe4 = this.LIZJ;
                if (interfaceC2236631CZe4 != null) {
                    interfaceC2236631CZe4.LJIIIIZZ("show_payment_block_view", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("block_type", num)), null);
                }
                InterfaceC2236631CZe interfaceC2236631CZe5 = this.LIZJ;
                if (interfaceC2236631CZe5 != null) {
                    interfaceC2236631CZe5.LIZIZ("ce_iaa_status_show", null);
                }
                this.LJIIIIZZ = true;
                return;
            }
            return;
        }
        ALog.i(LJIJJLI(), "showBlockView fail cuz blockType is null");
    }

    @Override // X.C1CZL
    public final void LJIIL(float f, long j) {
        C2236651CZg c2236651CZgLIZ;
        long jLongValue;
        C1695330u6q c1695330u6q;
        C1695420u6z c1695420u6z;
        Long l;
        C1695420u6z c1695420u6z2;
        Long l2;
        PreviewConfig previewConfig;
        Function0<Long> function0;
        Long lInvoke;
        PreviewConfig previewConfig2;
        Function0<Long> function02;
        Long lInvoke2;
        C2236651CZg c2236651CZgLIZ2;
        this.LJIIJ = j;
        C909680Zff c909680Zff = this.LIZIZ;
        String str = null;
        if (c909680Zff != null) {
            c2236651CZgLIZ = c909680Zff.LIZ();
        } else {
            c2236651CZgLIZ = null;
        }
        if (!(c2236651CZgLIZ instanceof C2236691CZk)) {
            String strLJIJJLI = LJIJJLI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("progressUpdate: currentPosition=");
            sb.append(j);
            sb.append(", return cuz currentState=");
            C909680Zff c909680Zff2 = this.LIZIZ;
            if (c909680Zff2 != null && (c2236651CZgLIZ2 = c909680Zff2.LIZ()) != null) {
                str = c2236651CZgLIZ2.LIZ;
            }
            sb.append(str);
            ALog.i(strLJIJJLI, StringBuilderCache.release(sb));
            return;
        }
        C1695330u6q c1695330u6q2 = this.LIZ;
        long jLongValue2 = 0;
        if (c1695330u6q2 != null && (previewConfig2 = c1695330u6q2.LJFF) != null && (function02 = previewConfig2.LIZJ) != null && (lInvoke2 = function02.invoke()) != null) {
            jLongValue = lInvoke2.longValue();
        } else {
            jLongValue = 0;
        }
        C1695330u6q c1695330u6q3 = this.LIZ;
        if (c1695330u6q3 != null && (previewConfig = c1695330u6q3.LJFF) != null && (function0 = previewConfig.LIZLLL) != null && (lInvoke = function0.invoke()) != null) {
            jLongValue2 = lInvoke.longValue();
        }
        C1695330u6q c1695330u6q4 = this.LIZ;
        if ((c1695330u6q4 != null && (c1695420u6z2 = c1695330u6q4.LJI) != null && (l2 = c1695420u6z2.LJIILL) != null && l2.longValue() == 2) || ((c1695330u6q = this.LIZ) != null && (c1695420u6z = c1695330u6q.LJI) != null && (l = c1695420u6z.LJIILL) != null && l.longValue() == 1)) {
            C909680Zff c909680Zff3 = this.LIZIZ;
            if (c909680Zff3 != null) {
                C909680Zff.LIZIZ(c909680Zff3, new C1CZY());
            }
        } else {
            String strLJIJJLI2 = LJIJJLI();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("progress update: block state, canPreview is true, currentPosition=");
            sb2.append(j);
            sb2.append(", startPosition=");
            sb2.append(jLongValue);
            sb2.append(", endPosition=");
            sb2.append(jLongValue2);
            ALog.i(strLJIJJLI2, StringBuilderCache.release(sb2));
            if (jLongValue <= j && j <= jLongValue2) {
                C909680Zff c909680Zff4 = this.LIZIZ;
                if (c909680Zff4 != null) {
                    C909680Zff.LIZIZ(c909680Zff4, new C1CZX());
                }
                this.LJIIIIZZ = false;
                this.LJFF = false;
            } else {
                C909680Zff c909680Zff5 = this.LIZIZ;
                if (c909680Zff5 != null) {
                    C909680Zff.LIZIZ(c909680Zff5, new C2236641CZf());
                }
            }
        }
        this.LJIIIZ = f;
    }

    public final void LJIL(boolean z, boolean z2, boolean z3) {
        long jLongValue;
        boolean z4;
        PreviewConfig previewConfig;
        C1695420u6z c1695420u6z;
        Long l;
        if (this.LJI && !this.LJFF) {
            Pair[] pairArr = new Pair[6];
            pairArr[0] = TuplesKt.to("status", 0);
            pairArr[1] = TuplesKt.to("is_block_show", Boolean.valueOf(z));
            pairArr[2] = TuplesKt.to("in_preview", Boolean.valueOf(z2));
            pairArr[3] = TuplesKt.to("in_award_timing", Boolean.valueOf(z3));
            C1695330u6q c1695330u6q = this.LIZ;
            if (c1695330u6q != null && (c1695420u6z = c1695330u6q.LJI) != null && (l = c1695420u6z.LJIIJ) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            pairArr[4] = TuplesKt.to("remain_watch_time", Long.valueOf(jLongValue));
            C1695330u6q c1695330u6q2 = this.LIZ;
            if (c1695330u6q2 != null && (previewConfig = c1695330u6q2.LJFF) != null && previewConfig.LIZ) {
                z4 = true;
            } else {
                z4 = false;
            }
            pairArr[5] = TuplesKt.to("is_preview", Boolean.valueOf(z4));
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            try {
                InterfaceC2236631CZe interfaceC2236631CZe = this.LIZJ;
                if (interfaceC2236631CZe != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, ? extends Object> entry : mapMutableMapOf.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    interfaceC2236631CZe.LJIJJLI("lvideo_iaa_block_status", jSONObject);
                }
                this.LJFF = true;
                this.LJI = false;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.abi.pay25", "moblstaer", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            InterfaceC2236631CZe interfaceC2236631CZe2 = this.LIZJ;
            if (interfaceC2236631CZe2 != null) {
                interfaceC2236631CZe2.LJIIIIZZ("payment_block_status_error", mapMutableMapOf, null);
                return;
            }
            return;
        }
        this.LJI = true;
    }
}
