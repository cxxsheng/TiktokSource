package com.example.ug.explore.api.widget.desktopguide;

import X.AbstractC464630I3u;
import X.C1110470etW;
import X.C1116360f31;
import X.C18SQ;
import X.C398180Fcb;
import X.InterfaceC464590I3q;
import Y.ACallableS5S1100000_9;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.WidgetServiceImpl;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.gifview.WidgetUiUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class BaseDesktopWidgetAction extends BaseAppWidgetAction {
    public static final /* synthetic */ int e = 0;
    public C1110470etW c;
    public final C398180Fcb d = new C398180Fcb(this);

    public abstract AppWidgetKey LJJIIZ();

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public InterfaceC464590I3q LJIILL() {
        return this.d;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LJJIIJZLJL(key, bundle, null);
    }

    public void LJJIJ(Bundle bundle, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (C1116360f31.LIZ.contains(LJJIIZ()) && !C1116360f31.LIZIZ) {
            return;
        }
        WidgetServiceImpl.LJIILJJIL().LIZLLL(LJJIIZ(), eventType, bundle);
    }

    public static Bundle LJJIII(Bundle bundle, String str, boolean z) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("is_from_guide", z);
        if (str != null) {
            bundle.putString("install_style_type", str);
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:244:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x076a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x077d  */
    /* JADX WARN: Type inference failed for: r3v66, types: [T, X.0f37] */
    /* JADX WARN: Type inference failed for: r3v94, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC464630I3u> LJJIIJZLJL(final com.example.ug.explore.api.widget.AppWidgetKey r24, final android.os.Bundle r25, final X.InterfaceC1116160f2h r26) {
        /*
            Method dump skipped, instructions count: 1922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction.LJJIIJZLJL(com.example.ug.explore.api.widget.AppWidgetKey, android.os.Bundle, X.0f2h):java.util.List");
    }

    public static Bitmap LJJIIZI(int i, int i2, Context context, RemoteViews remoteViews) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            float f = displayMetrics.density;
            int i3 = (int) (i * f);
            int i4 = (int) (i2 * f);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            displayMetrics2.setTo(displayMetrics);
            Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration);
            contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources().getDisplayMetrics().setTo(displayMetrics2);
            View viewApply = remoteViews.apply(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, null);
            if (viewApply == null) {
                return null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewApply, new ViewGroup.LayoutParams(-2, -2));
            viewApply.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
            viewApply.layout(0, 0, i3, i4);
            viewApply.draw(canvas);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Bitmap LJJIJIL(float f, float f2, float f3, Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(context, "context");
        float f4 = context.getResources().getDisplayMetrics().density;
        int i = (int) (f * f4);
        int i2 = (int) (f2 * f4);
        float f5 = f3 * f4;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, i, i2, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        Rect rect = new Rect(0, 0, i, i2);
        canvas.drawRoundRect(new RectF(rect), f5, f5, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, rect, rect, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public final void LJJIJIIJI(String eventType, String guideType, String clickTarget, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        if (!C1116360f31.LIZIZ) {
            return;
        }
        WidgetServiceImpl.LJIILJJIL().LJIIIZ(LJJIIZ(), eventType, guideType, clickTarget, str, str2, str3);
    }

    public final void LJJIIJ(final Context context, String gifUrl, final float f, final float f2, final float f3, final Integer num, final Function1<? super List<Bitmap>, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gifUrl, "gifUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        WidgetUiUtils widgetUiUtils = WidgetUiUtils.LIZ;
        Function1<InputStream, Unit> function1 = new Function1<InputStream, Unit>() { // from class: com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction$getGifRemoteViewList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InputStream inputStream) {
                int iIntValue;
                InputStream inputStream2 = inputStream;
                try {
                    if (inputStream2 != null) {
                        C18SQ c18sq = new C18SQ();
                        c18sq.LIZIZ(inputStream2);
                        ArrayList arrayList = new ArrayList();
                        int i = c18sq.LJII;
                        for (int i2 = 0; i2 < i; i2++) {
                            BaseDesktopWidgetAction baseDesktopWidgetAction = this.this$0;
                            Bitmap bitmapLIZ = c18sq.LIZ(i2);
                            Intrinsics.checkNotNullExpressionValue(bitmapLIZ, "getFrame(...)");
                            float f4 = f;
                            float f5 = f2;
                            float f6 = f3;
                            Context context2 = context;
                            baseDesktopWidgetAction.getClass();
                            Bitmap bitmapLJJIJIL = BaseDesktopWidgetAction.LJJIJIL(f4, f5, f6, context2, bitmapLIZ);
                            BaseDesktopWidgetAction baseDesktopWidgetAction2 = this.this$0;
                            Integer num2 = num;
                            baseDesktopWidgetAction2.getClass();
                            Iterator it = arrayList.iterator();
                            int byteCount = 0;
                            while (it.hasNext()) {
                                Bitmap bitmap = (Bitmap) it.next();
                                if (bitmap != null) {
                                    byteCount += bitmap.getByteCount();
                                }
                            }
                            if (bitmapLJJIJIL != null) {
                                byteCount += bitmapLJJIJIL.getByteCount();
                            }
                            if (num2 == null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = num2.intValue();
                            }
                            int i3 = byteCount + iIntValue;
                            BaseDesktopWidgetAction baseDesktopWidgetAction3 = this.this$0;
                            Context context3 = context;
                            baseDesktopWidgetAction3.getClass();
                            DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                            if (i3 >= displayMetrics.widthPixels * 6 * displayMetrics.heightPixels) {
                                break;
                            }
                            arrayList.add(bitmapLJJIJIL);
                        }
                        callback.invoke(arrayList);
                    } else {
                        callback.invoke(null);
                    }
                } catch (Exception unused) {
                    callback.invoke(null);
                }
                return Unit.INSTANCE;
            }
        };
        widgetUiUtils.getClass();
        Task.callInBackground(new ACallableS5S1100000_9(function1, gifUrl, 0));
    }
}
