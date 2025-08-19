package kotlin.jvm.internal;

import X.C0D43;
import X.C676260QXt;
import X.C677850Qbc;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.LigoEventProcessPluginV3;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecg.BBoxEcgDialog;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.FeedIMGreetCardSingleUserPagerView;
import com.ss.android.ugc.aweme.promotion.campaign.router.SnackBarRoute;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class ALambdaS222S1100000_48 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS222S1100000_48 aLambdaS222S1100000_48) {
        ((BaseCommonJavaMethod.IReturn) aLambdaS222S1100000_48.l1).onFailed(0, aLambdaS222S1100000_48.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS222S1100000_48 aLambdaS222S1100000_48) {
        RelationService.INSTANCE.recommendService().LJIIJ(((FeedIMGreetCardSingleUserPagerView) aLambdaS222S1100000_48.l1).getMEventType(), aLambdaS222S1100000_48.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS222S1100000_48 aLambdaS222S1100000_48) {
        RelationService.INSTANCE.recommendService().LJIIJ(((FeedIMGreetCardSingleUserPagerView) aLambdaS222S1100000_48.l1).getMEventType(), aLambdaS222S1100000_48.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS222S1100000_48 aLambdaS222S1100000_48) {
        Activity mActivity = ((SnackBarRoute) aLambdaS222S1100000_48.l1).getMActivity();
        if (mActivity != null) {
            SmartRouter.buildRoute(mActivity, aLambdaS222S1100000_48.s0).open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS222S1100000_48 aLambdaS222S1100000_48) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receiveEvent: ");
        sb.append(aLambdaS222S1100000_48.s0);
        sb.append(" & within restrict, from rule[");
        sb.append(((LigoEventProcessPluginV3) aLambdaS222S1100000_48.l1).LIZ);
        sb.append("], current record list=");
        sb.append(((LigoEventProcessPluginV3) aLambdaS222S1100000_48.l1).LJIILIIL);
        sb.append(", current occur times=");
        sb.append(((LigoEventProcessPluginV3) aLambdaS222S1100000_48.l1).LJIILJJIL);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS222S1100000_48 aLambdaS222S1100000_48) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receiveEvent: ");
        sb.append(aLambdaS222S1100000_48.s0);
        sb.append(" & without restrict, from rule[");
        sb.append(((LigoEventProcessPluginV3) aLambdaS222S1100000_48.l1).LIZ);
        sb.append("], current record list cleared");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS222S1100000_48 aLambdaS222S1100000_48) {
        ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere((Throwable) aLambdaS222S1100000_48.l1, aLambdaS222S1100000_48.s0);
        ECExceptionMonitor.INSTANCE.getClass();
        if (C0D43.LIZ() == 1) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECExceptionMonitor");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS222S1100000_48.s0);
            sb.append(",Throwable message: ");
            sb.append((Throwable) aLambdaS222S1100000_48.l1);
            sb.append(".message");
            ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS222S1100000_48 aLambdaS222S1100000_48) {
        BBoxEcgDialog bBoxEcgDialog = (BBoxEcgDialog) aLambdaS222S1100000_48.l1;
        bBoxEcgDialog.isSending = false;
        TextView textView = bBoxEcgDialog.sendText;
        if (textView != null) {
            textView.setText("send");
        }
        View view = ((BBoxEcgDialog) aLambdaS222S1100000_48.l1).sendBg;
        if (view != null) {
            view.setBackgroundResource(R.drawable.__res_0x7f082641);
        }
        Context context = ((BBoxEcgDialog) aLambdaS222S1100000_48.l1).getContext();
        if (context != null) {
            String str = aLambdaS222S1100000_48.s0;
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = String.valueOf(str);
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS222S1100000_48(SnackBarRoute snackBarRoute, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = snackBarRoute;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS222S1100000_48(String str, LigoEventProcessPluginV3 ligoEventProcessPluginV3, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = ligoEventProcessPluginV3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS222S1100000_48(BaseCommonJavaMethod.IReturn iReturn, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = iReturn;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS222S1100000_48(Throwable th, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = th;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS222S1100000_48(BBoxEcgDialog bBoxEcgDialog, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = bBoxEcgDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS222S1100000_48(FeedIMGreetCardSingleUserPagerView feedIMGreetCardSingleUserPagerView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedIMGreetCardSingleUserPagerView;
        this.s0 = str;
    }
}
