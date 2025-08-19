package kotlin.jvm.internal;

import X.C1128360fMN;
import X.C1139710feg;
import X.C464620I3t;
import X.C779860Ubl;
import android.widget.RemoteViews;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.incentive_social.experiment.UGSocialBigFontExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS39S0001000_25 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0001000_25(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S0001000_25 aLambdaS39S0001000_25, Object obj) {
        RemoteViews views = (RemoteViews) obj;
        Intrinsics.checkNotNullParameter(views, "views");
        C464620I3t.LJ(aLambdaS39S0001000_25.i0, views, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S0001000_25 aLambdaS39S0001000_25, Object obj) {
        RemoteViews views = (RemoteViews) obj;
        Intrinsics.checkNotNullParameter(views, "views");
        C464620I3t.LJ(aLambdaS39S0001000_25.i0, views, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS39S0001000_25 aLambdaS39S0001000_25, Object obj) {
        boolean z;
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        int i = aLambdaS39S0001000_25.i0;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        send.LIZJ = z;
        send.LJII = i;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S0001000_25 aLambdaS39S0001000_25, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportSocialTask exitType:");
        sb.append(aLambdaS39S0001000_25.i0);
        sb.append(" errorNumber:");
        sb.append(c1139710feg.LIZIZ());
        sb.append(" err_tips:");
        sb.append(c1139710feg.LIZJ());
        C779860Ubl.LIZIZ("SocialGoldExitRules", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS39S0001000_25 aLambdaS39S0001000_25, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportSocialTask exitType:");
        sb.append(aLambdaS39S0001000_25.i0);
        sb.append(" error:");
        sb.append((Throwable) obj);
        C779860Ubl.LIZIZ("SocialGoldExitRules", StringBuilderCache.release(sb));
        if (UGSocialBigFontExperiment.LIZIZ()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试", null, null, 0, true, null, false, 220, null);
        } else {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
        }
        return Unit.INSTANCE;
    }
}
