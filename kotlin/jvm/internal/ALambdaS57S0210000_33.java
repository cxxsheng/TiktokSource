package kotlin.jvm.internal;

import X.C05DQ;
import X.C1093160eRb;
import X.C1093450eS4;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playlet.service.ActivityStartService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS57S0210000_33 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS57S0210000_33 aLambdaS57S0210000_33, Object obj) {
        QLiveData<String> qLiveData;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AutoPlayViewModel autoPlayViewModelLIZ = C1093450eS4.LIZ((Activity) aLambdaS57S0210000_33.l0);
        if (autoPlayViewModelLIZ != null && (qLiveData = autoPlayViewModelLIZ.c) != null) {
            qLiveData.setValue("trigger guide");
        }
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aLambdaS57S0210000_33.l1).getPopupNoticeDelegate();
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        if (aLambdaS57S0210000_33.z2) {
            C1093160eRb.LIZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS57S0210000_33 aLambdaS57S0210000_33, Object obj) {
        String strRelease;
        String str;
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        ALambdaS57S0210000_33 aLambdaS57S0210000_332 = new ALambdaS57S0210000_33((Activity) aLambdaS57S0210000_33.l0, (DuxPopupNotice.Builder) aLambdaS57S0210000_33.l1, aLambdaS57S0210000_33.z2, 0);
        if (aLambdaS57S0210000_33.z2) {
            StringBuilder sb = StringBuilderCache.get();
            AutoPlayExperiment.LIZ.getClass();
            sb.append(AutoPlayExperiment.LIZIZ().LIZJ());
            sb.append(" 去开启");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "检测到你多次重复操作，长按视频可关闭自动连播功能 去关闭";
        }
        textView.setText(strRelease);
        textView.setTextSize(1, 15.0f);
        if (aLambdaS57S0210000_33.z2) {
            str = "去开启";
        } else {
            str = "去关闭";
        }
        C05DQ.LIZ(textView, str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS57S0210000_33.l0, R.color.__res_0x7f060156), aLambdaS57S0210000_332, aLambdaS57S0210000_332, 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(aLambdaS57S0210000_332, (Function1<? super View, Unit>) 2088));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03b9 A[Catch: Exception -> 0x03be, TRY_LEAVE, TryCatch #1 {Exception -> 0x03be, blocks: (B:202:0x038c, B:203:0x0394, B:209:0x03a0, B:212:0x03a7, B:214:0x03ad, B:216:0x03b3, B:218:0x03b9), top: B:335:0x038c }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS57S0210000_33 r92, java.lang.Object r93) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS57S0210000_33.invoke$2(kotlin.jvm.internal.ALambdaS57S0210000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0210000_33(ActivityStartService activityStartService, Context context, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = activityStartService;
        this.l0 = context;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0210000_33(Activity activity, DuxPopupNotice.Builder builder, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = builder;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0210000_33(boolean z, Activity activity, DuxPopupNotice.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l0 = activity;
        this.l1 = builder;
    }
}
