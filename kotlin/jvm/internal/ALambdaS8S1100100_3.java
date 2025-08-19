package kotlin.jvm.internal;

import X.AbstractC1959207f9;
import X.AnonymousClass0701;
import X.C1621630sBy;
import X.C1623170sES;
import X.C1888507Lc;
import Y.ACListenerS1S1200000_3;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIEventHelper;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.ui.record.LandscapeQuickRecordWindow;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarReasonTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ALambdaS8S1100100_3 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S1100100_3 aLambdaS8S1100100_3, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        ALogger.e("LiveByteCastUIHelper", ((Room) aLambdaS8S1100100_3.l1).toString());
        Lazy lazy = LiveByteCastUIEventHelper.LIZ;
        long jUptimeMillis = SystemClock.uptimeMillis() - aLambdaS8S1100100_3.j2;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        LiveByteCastUIEventHelper.LIZIZ("ui_settings", false, jUptimeMillis, -4, message, null, aLambdaS8S1100100_3.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S1100100_3 aLambdaS8S1100100_3, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1623170sES.LIZ(((C1888507Lc) aLambdaS8S1100100_3.l1).LIZ, ToolbarReasonTag.COMPONENT, it);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop action ");
        sb.append(aLambdaS8S1100100_3.s0);
        sb.append(' ');
        sb.append((C1888507Lc) aLambdaS8S1100100_3.l1);
        sb.append(" - ");
        sb.append(aLambdaS8S1100100_3.j2);
        sb.append(", reason: ");
        sb.append(it);
        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S1100100_3 aLambdaS8S1100100_3, Object obj) {
        final Activity activity;
        final VideoViewParams videoViewParams;
        final Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            final AbstractC1959207f9 abstractC1959207f9 = (AbstractC1959207f9) aLambdaS8S1100100_3.l1;
            if (!abstractC1959207f9.j) {
                Context context = abstractC1959207f9.a;
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    long j = aLambdaS8S1100100_3.j2;
                    final String str = aLambdaS8S1100100_3.s0;
                    AnonymousClass0701.LJIIL().logQuickRecordShareDialogShow(j, abstractC1959207f9.i);
                    final float fLIZIZ = C1621630sBy.LIZIZ(100.0f);
                    final float fLIZIZ2 = C1621630sBy.LIZIZ(32.0f);
                    DataCenter dataCenter = abstractC1959207f9.b;
                    if (dataCenter == null || (videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null)) == null) {
                        videoViewParams = new VideoViewParams(0, 0, 0, 0.0f);
                    }
                    final int iLIZJ = (int) (((r2 / 2) + (((fLIZIZ / videoViewParams.a) * videoViewParams.b) / 2)) - C1621630sBy.LIZJ(12.0f));
                    int iLJIJ = C1621630sBy.LJIJ();
                    int i = videoViewParams.a;
                    final float fLIZJ = (((i + ((iLJIJ - i) / 2)) - C1621630sBy.LIZJ(16.0f)) - fLIZIZ) - C1621630sBy.LIZJ(8.0f);
                    View view = abstractC1959207f9.c;
                    if (view != null) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07fA
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Activity activity2 = activity;
                                Bitmap bitmap2 = bitmap;
                                int i2 = (int) fLIZJ;
                                int i3 = iLIZJ;
                                float f = fLIZIZ;
                                float f2 = fLIZIZ2;
                                VideoViewParams videoViewParams2 = videoViewParams;
                                AbstractC1959207f9 abstractC1959207f92 = abstractC1959207f9;
                                LandscapeQuickRecordWindow landscapeQuickRecordWindow = new LandscapeQuickRecordWindow(activity2, bitmap2, i2, i3, f, f2, videoViewParams2, new ACListenerS1S1200000_3(videoViewParams2, abstractC1959207f92, str, 1), abstractC1959207f92.d);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(landscapeQuickRecordWindow, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), 0, 0, videoViewParams.c);
                                final AbstractC1959207f9 abstractC1959207f93 = abstractC1959207f9;
                                landscapeQuickRecordWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.07fF
                                    @Override // android.widget.PopupWindow.OnDismissListener
                                    public final void onDismiss() {
                                        abstractC1959207f93.e.ff();
                                        abstractC1959207f93.e.k();
                                    }
                                });
                                abstractC1959207f9.e.f();
                            }
                        });
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S1100100_3(C1888507Lc c1888507Lc, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1888507Lc;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S1100100_3(AbstractC1959207f9 abstractC1959207f9, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC1959207f9;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S1100100_3(Room room, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = room;
        this.j2 = j;
        this.s0 = str;
    }
}
