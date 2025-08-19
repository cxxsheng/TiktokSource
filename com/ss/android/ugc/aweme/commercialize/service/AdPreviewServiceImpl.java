package com.ss.android.ugc.aweme.commercialize.service;

import X.C04DA;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdPreviewServiceImpl implements IAdPreviewService {
    public static volatile AdPreviewServiceImpl LIZ;

    public static AdPreviewServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (AdPreviewServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdPreviewServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdPreviewService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdPreviewService.class, false);
        if (serviceFromMap != null) {
            return (IAdPreviewService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreviewService
    public final void LIZ(ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(rootView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._8i_res_0x7f0a05b9));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreviewService
    public final void LIZIZ(final Context context, ViewGroup rootView, final C04DA c04da) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Drawable drawable = new Drawable(c04da, context) { // from class: X.04D9
            public final String LIZ;
            public final int LIZIZ;
            public final float LIZJ;
            public final float LIZLLL;
            public final int LJ;
            public final int LJFF;
            public final Paint LJI;

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i) {
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                this.LJI.setColor(this.LIZIZ);
                this.LJI.setTextSize(this.LIZJ);
                this.LJI.setAntiAlias(true);
                float f = getBounds().right;
                float f2 = getBounds().bottom;
                float fMeasureText = this.LJI.measureText(this.LIZ);
                canvas.drawColor(0);
                int i = this.LJFF;
                float f3 = 0.0f;
                for (int i2 = 0; i2 < i; i2++) {
                    float f4 = (-fMeasureText) / 2;
                    int i3 = this.LJ;
                    for (int i4 = 0; i4 < i3; i4++) {
                        canvas.save();
                        canvas.translate(f4, f3);
                        canvas.rotate(this.LIZLLL);
                        canvas.drawText(this.LIZ, 0.0f, 0.0f, this.LJI);
                        canvas.restore();
                        f4 += f / (this.LJ - 1);
                    }
                    f3 += f2 / this.LJFF;
                }
                canvas.save();
                canvas.restore();
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = c04da.LIZ;
                if (string == null) {
                    string = context.getString(R.string.__res_0x7f110316);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                this.LIZ = string;
                this.LIZIZ = c04da.LIZIZ;
                this.LIZJ = c04da.LIZJ;
                this.LIZLLL = c04da.LIZLLL;
                this.LJ = c04da.LJ;
                this.LJFF = c04da.LJFF;
                this.LJI = new Paint();
            }
        };
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id._8i_res_0x7f0a05b9);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.commercialize.waterwark.AdsPreviewWaterMark$Companion.show()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setBackground(drawable);
        rootView.addView(frameLayout);
    }
}
