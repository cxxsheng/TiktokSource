package kotlin.jvm.internal;

import X.C1334710kjC;
import X.C1341360ktv;
import X.C817760Vvn;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.flow.impl.FlowBizServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS54S0100100_28 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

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
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS54S0100100_28 aLambdaS54S0100100_28, Object obj) {
        long jLongValue;
        CharSequence text;
        DmtTextView dmtTextView;
        Long l = (Long) obj;
        CertificationFragment certificationFragment = (CertificationFragment) aLambdaS54S0100100_28.l0;
        int i = certificationFragment.u;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = aLambdaS54S0100100_28.j1;
        }
        String string = certificationFragment.getString(i, CertificationFragment.wV(jLongValue));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DmtTextView dmtTextView2 = certificationFragment.g;
        if (dmtTextView2 != null) {
            text = dmtTextView2.getText();
        } else {
            text = null;
        }
        if (!Intrinsics.areEqual(text, string) && (dmtTextView = certificationFragment.g) != null) {
            dmtTextView.setText(string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS54S0100100_28 aLambdaS54S0100100_28, Object obj) {
        String strLJFF;
        Aweme aweme = (Aweme) obj;
        if (aweme != null && aweme.filterDetail != null) {
            if (TextUtils.isEmpty(aweme.filterDetail.notice)) {
                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113405);
            } else {
                strLJFF = aweme.filterDetail.notice;
            }
            ((IMiddlewareHostBusiness.AwemeQueryCallBack) aLambdaS54S0100100_28.l0).onFailure(aweme.filterDetail.filterReason, strLJFF, null);
        } else {
            ((IMiddlewareHostBusiness.AwemeQueryCallBack) aLambdaS54S0100100_28.l0).onSuccess(aweme, aLambdaS54S0100100_28.j1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS54S0100100_28 aLambdaS54S0100100_28, Object obj) {
        C1334710kjC it = (C1334710kjC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ = 1;
        it.LIZJ = C1341360ktv.LIZIZ((Throwable) aLambdaS54S0100100_28.l0);
        it.LIZIZ = C1341360ktv.LIZ((Throwable) aLambdaS54S0100100_28.l0);
        it.LIZLLL = C1341360ktv.LIZJ((Throwable) aLambdaS54S0100100_28.l0);
        it.LJFF = aLambdaS54S0100100_28.j1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS54S0100100_28 aLambdaS54S0100100_28, Object obj) {
        String imprId;
        C1334710kjC it = (C1334710kjC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LogPbBean logPb = ((MusicDetail) aLambdaS54S0100100_28.l0).getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        it.LJI = imprId;
        boolean z = false;
        it.LIZ = 0;
        it.LJFF = aLambdaS54S0100100_28.j1;
        String useSameAction = ((MusicDetail) aLambdaS54S0100100_28.l0).getUseSameAction();
        if (useSameAction == null || useSameAction.length() == 0) {
            z = true;
        }
        it.LJ = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS54S0100100_28 aLambdaS54S0100100_28, Object obj) {
        C1334710kjC it = (C1334710kjC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ = 1;
        it.LIZIZ = C1341360ktv.LIZ((Throwable) aLambdaS54S0100100_28.l0);
        it.LIZJ = C1341360ktv.LIZIZ((Throwable) aLambdaS54S0100100_28.l0);
        it.LIZLLL = C1341360ktv.LIZJ((Throwable) aLambdaS54S0100100_28.l0);
        it.LJFF = aLambdaS54S0100100_28.j1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS54S0100100_28 aLambdaS54S0100100_28, Object obj) {
        FlowBizServiceImpl flowBizServiceImpl = (FlowBizServiceImpl) aLambdaS54S0100100_28.l0;
        flowBizServiceImpl.LJFF = false;
        flowBizServiceImpl.LJIIIZ = SystemClock.elapsedRealtime() - aLambdaS54S0100100_28.j1;
        ((FlowBizServiceImpl) aLambdaS54S0100100_28.l0).LJI = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[activeLoadFlowPlugin] totalMs = ");
        sb.append(((FlowBizServiceImpl) aLambdaS54S0100100_28.l0).LJIIIZ);
        ALog.i("FlowBizServiceImpl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0100100_28(IMiddlewareHostBusiness.AwemeQueryCallBack awemeQueryCallBack, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = awemeQueryCallBack;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0100100_28(FlowBizServiceImpl flowBizServiceImpl, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = flowBizServiceImpl;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0100100_28(Throwable th, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = th;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0100100_28(CertificationFragment certificationFragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = certificationFragment;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0100100_28(MusicDetail musicDetail, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicDetail;
        this.j1 = j;
    }
}
