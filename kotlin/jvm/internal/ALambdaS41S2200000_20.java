package kotlin.jvm.internal;

import X.AnonymousClass1502;
import X.C0XF5;
import X.C0XUX;
import X.C0XUZ;
import X.C0XV2;
import Y.ACListenerS33S0200000_20;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ug.sdk.luckydog.task.pendant.LuckyDogPendantManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS41S2200000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S2200000_20 aLambdaS41S2200000_20) throws Throwable {
        FrameLayout frameLayoutLJIJ = LuckyDogPendantManager.p.LJIJ((Activity) aLambdaS41S2200000_20.l3);
        if (frameLayoutLJIJ != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Activity) aLambdaS41S2200000_20.l3), R.layout.__res_0x7f0d00c4, frameLayoutLJIJ, false);
            frameLayoutLJIJ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (FrameLayout.LayoutParams) aLambdaS41S2200000_20.l2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS33S0200000_20(aLambdaS41S2200000_20, frameLayoutLJIJ, 23));
            AnonymousClass1502 anonymousClass1502 = AnonymousClass1502.LIZ;
            String str = aLambdaS41S2200000_20.s0;
            if (str == null) {
                str = "";
            }
            anonymousClass1502.onReturnWidgetShowEvent(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S2200000_20 aLambdaS41S2200000_20) {
        String str = aLambdaS41S2200000_20.s0;
        String strLJIIJJI = ((C0XV2) aLambdaS41S2200000_20.l2).LJIIJJI();
        if (strLJIIJJI == null) {
            strLJIIJJI = "";
        }
        C0XUZ c0xuz = new C0XUZ(str, strLJIIJJI, null, ((C0XV2) aLambdaS41S2200000_20.l2).LJIIIZ(), ((C0XV2) aLambdaS41S2200000_20.l2).LJI(), false, ((C0XV2) aLambdaS41S2200000_20.l2).LJIIJ(), false, null, null, 932);
        C0XF5 sideBarEntranceAbility = HomeSideBarServiceProxy.INSTANCE.getSideBarEntranceAbility(AppMonitor.INSTANCE.getCurrentActivity());
        if (sideBarEntranceAbility == null) {
            return null;
        }
        sideBarEntranceAbility.showCaption(aLambdaS41S2200000_20.s1, c0xuz, (C0XUX) aLambdaS41S2200000_20.l3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S2200000_20(String str, C0XV2 c0xv2, String str2, C0XUX c0xux, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = c0xv2;
        this.s1 = str2;
        this.l3 = c0xux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S2200000_20(Activity activity, FrameLayout.LayoutParams layoutParams, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = activity;
        this.l2 = layoutParams;
        this.s1 = str;
        this.s0 = str2;
    }
}
