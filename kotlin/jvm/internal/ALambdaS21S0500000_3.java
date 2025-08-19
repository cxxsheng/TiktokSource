package kotlin.jvm.internal;

import X.C1718006hL;
import X.InterfaceC1162204Zt;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.widgetdescriptor.delegate.Portrait6thDelegate;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ALambdaS21S0500000_3 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0500000_3 aLambdaS21S0500000_3, Object obj) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        DataCenter dataCenter = (DataCenter) aLambdaS21S0500000_3.l1;
        RoomContext roomContext = (RoomContext) aLambdaS21S0500000_3.l3;
        Portrait6thDelegate portrait6thDelegate = (Portrait6thDelegate) aLambdaS21S0500000_3.l4;
        C1718006hL c1718006hL = (C1718006hL) aLambdaS21S0500000_3.l2;
        boolean z = false;
        if (c1718006hL != null && (interfaceC1162204ZtQl1 = c1718006hL.ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
            z = true;
        }
        Portrait6thDelegate.LJIILIIL(dataCenter, roomContext, portrait6thDelegate, z, (ViewGroup) aLambdaS21S0500000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0500000_3 aLambdaS21S0500000_3, Object obj) {
        View selfView;
        int[] iArr;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            IRenderView renderView = ((ILivePlayerClient) aLambdaS21S0500000_3.l2).getRenderView();
            if (renderView != null) {
                selfView = renderView.getSelfView();
            } else {
                selfView = null;
            }
            if (selfView != null) {
                iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(selfView, iArr);
            } else {
                iArr = new int[]{0, 0};
            }
            int i = iArr[0];
            ((Canvas) aLambdaS21S0500000_3.l1).drawBitmap(bitmap, (Rect) null, new Rect(i, iArr[1], bitmap.getWidth() + i, iArr[1] + bitmap.getHeight()), (Paint) null);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView((Window) aLambdaS21S0500000_3.l4).getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView((Window) aLambdaS21S0500000_3.l4).getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView((Window) aLambdaS21S0500000_3.l4).draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            ((Canvas) aLambdaS21S0500000_3.l1).drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, 0.0f, (Paint) null);
        } else {
            ALogger.d("ScreenShotUtils", "直播画面不存在");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView((Window) aLambdaS21S0500000_3.l4).draw((Canvas) aLambdaS21S0500000_3.l1);
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView((Window) aLambdaS21S0500000_3.l4);
        final Function1 function1 = (Function1) aLambdaS21S0500000_3.l0;
        final Bitmap bitmap2 = (Bitmap) aLambdaS21S0500000_3.l3;
        TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.024t
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function1.invoke(bitmap2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0500000_3(ILivePlayerClient iLivePlayerClient, ILivePlayerClient iLivePlayerClient2, Canvas canvas, Window window, Function1<? super Bitmap, Unit> function1, Bitmap bitmap) {
        super(1);
        this.$t = bitmap;
        this.l2 = iLivePlayerClient;
        this.l1 = iLivePlayerClient2;
        this.l4 = canvas;
        this.l0 = window;
        this.l3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0500000_3(C1718006hL c1718006hL, ViewGroup viewGroup, DataCenter dataCenter, RoomContext roomContext, Portrait6thDelegate portrait6thDelegate, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1718006hL;
        this.l0 = viewGroup;
        this.l1 = dataCenter;
        this.l3 = roomContext;
        this.l4 = portrait6thDelegate;
    }
}
