package com.ss.android.ugc.aweme.livenoticesticker.controler;

import X.AbstractC743440SzD;
import X.C0RBV;
import X.C742870SyI;
import X.C743070Syc;
import X.C743580SzR;
import X.InterfaceC743720Szf;
import android.R;
import android.app.Activity;
import android.graphics.PointF;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.livenoticesticker.widget.stickerpanel.LiveNoticeStickerLayout;
import com.ss.android.ugc.aweme.shortvideo.livenotice.RealLiveNoticeStickerView;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.math.BigDecimal;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS593S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class LiveNoticeStickerController extends AbstractC743440SzD {

    /* renamed from: m, reason: collision with root package name */
    public LiveNoticeStruct f11077m;
    public LiveNoticeStickerLayout n;
    public C0RBV o;

    public final void LIZLLL() {
        float x;
        LiveNoticeStickerLayout liveNoticeStickerLayout;
        FrameLayout frameLayout = this.a;
        if (frameLayout != null && (liveNoticeStickerLayout = this.n) != null) {
            float height = frameLayout.getHeight();
            float top = frameLayout.getTop();
            PointF pointF = liveNoticeStickerLayout.q;
            pointF.x = height;
            pointF.y = top;
        }
        C742870SyI c742870SyI = this.f;
        if (c742870SyI != null) {
            c742870SyI.LJ(false);
        }
        C742870SyI c742870SyI2 = this.f;
        if (c742870SyI2 instanceof C743070Syc) {
            Intrinsics.checkNotNull(c742870SyI2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.stickerpanel.LiveNoticeStickerView");
            final RealLiveNoticeStickerView realLiveNoticeStickerView = ((C743070Syc) c742870SyI2).getRealLiveNoticeStickerView();
            C742870SyI c742870SyI3 = this.f;
            Intrinsics.checkNotNull(c742870SyI3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.stickerpanel.LiveNoticeStickerView");
            C743070Syc c743070Syc = (C743070Syc) c742870SyI3;
            RealLiveNoticeStickerView realLiveNoticeStickerView2 = c743070Syc.getRealLiveNoticeStickerView();
            if (realLiveNoticeStickerView2 != null) {
                realLiveNoticeStickerView2.setAlpha(1.0f);
            }
            c743070Syc.K = c743070Syc.g.getMeasuredHeight();
            float y = 0.0f;
            final C743580SzR c743580SzR = new C743580SzR(0.0f, 0.0f, 63);
            c743580SzR.LJFF = 0;
            c743580SzR.LIZJ = new BigDecimal(c743070Syc.getRotateAngle()).setScale(4, 1).floatValue();
            c743580SzR.LIZ = c743070Syc.getContentView().getScaleX();
            c743580SzR.LIZIZ = c743070Syc.getContentView().getScaleY();
            float x2 = c743070Syc.getContentView().getX();
            FrameLayout frameLayout2 = this.a;
            if (frameLayout2 != null) {
                x = frameLayout2.getX();
            } else {
                x = 0.0f;
            }
            c743580SzR.LIZLLL = x2 + x;
            float y2 = c743070Syc.getContentView().getY();
            FrameLayout frameLayout3 = this.a;
            if (frameLayout3 != null) {
                y = frameLayout3.getY();
            }
            c743580SzR.LJ = y2 + y;
            LiveNoticeStickerLayout liveNoticeStickerLayout2 = this.n;
            if (liveNoticeStickerLayout2 != null) {
                TimonTransmit.android_view_View_post(liveNoticeStickerLayout2, new Runnable() { // from class: X.0Sza
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveNoticeStickerLayout liveNoticeStickerLayout3 = this.a.n;
                        if (liveNoticeStickerLayout3 != null) {
                            liveNoticeStickerLayout3.LJIIJ(realLiveNoticeStickerView, c743580SzR);
                        }
                    }
                });
            }
        }
    }

    @Override // X.AbstractC743440SzD
    public final boolean LIZIZ(C742870SyI c742870SyI) {
        if (c742870SyI instanceof C743070Syc) {
            if (c742870SyI != null && (c742870SyI.getParent() == null || c742870SyI.getParent() == this.a)) {
                FrameLayout frameLayout = this.a;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, c742870SyI);
                }
                this.f = null;
                InterfaceC743720Szf interfaceC743720Szf = this.h;
                if (interfaceC743720Szf != null) {
                    interfaceC743720Szf.onDelete();
                }
                ((ArrayList) this.g).remove(c742870SyI);
            }
            this.f11077m = null;
            return true;
        }
        return false;
    }

    public final void LIZJ(Activity activity, LiveNoticeStickerLayout liveNoticeLayout) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(liveNoticeLayout, "liveNoticeLayout");
        this.n = liveNoticeLayout;
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        liveNoticeLayout.p = (FrameLayout) viewFindViewById;
        LiveNoticeStickerLayout liveNoticeStickerLayout = this.n;
        if (liveNoticeStickerLayout != null) {
            liveNoticeStickerLayout.setOnCompleteListener(new ALambdaS593S0200000_17(this, activity, 0));
        }
        LiveNoticeStickerLayout liveNoticeStickerLayout2 = this.n;
        if (liveNoticeStickerLayout2 != null) {
            liveNoticeStickerLayout2.setBeforeChangeListener(new ALambdaS901S0100000_17(this, 87));
        }
    }
}
