package kotlin.jvm.internal;

import X.C0GF1;
import X.C528980Ki5;
import android.app.Activity;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.story.shootvideo.IMShootUtils$launchStoryRecordActivityNew$1$1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS0S1210100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1210100_12 aLambdaS0S1210100_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Activity activity = (Activity) aLambdaS0S1210100_12.l1;
        execute.asyncService(activity, "im", new IMShootUtils$launchStoryRecordActivityNew$1$1(execute, aLambdaS0S1210100_12.z3, activity, (Creation) aLambdaS0S1210100_12.l2, aLambdaS0S1210100_12.s0, aLambdaS0S1210100_12.j4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1210100_12 aLambdaS0S1210100_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isEmpty()) {
            Function1 function1 = (Function1) aLambdaS0S1210100_12.l1;
            ((MediaCheckHelper) aLambdaS0S1210100_12.l2).getClass();
            function1.invoke(new C528980Ki5(-6, System.currentTimeMillis() - aLambdaS0S1210100_12.j4, false, aLambdaS0S1210100_12.s0));
        } else {
            ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, String.valueOf(it.get(0)));
            if (!((C0GF1) it.get(0)).LIZLLL) {
                MediaCheckHelper mediaCheckHelper = (MediaCheckHelper) aLambdaS0S1210100_12.l2;
                boolean z = aLambdaS0S1210100_12.z3;
                ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(mediaCheckHelper, 45);
                mediaCheckHelper.getClass();
                MediaCheckHelper.LJII(aLambdaS843S0100000_12, z);
                Function1 function12 = (Function1) aLambdaS0S1210100_12.l1;
                ((MediaCheckHelper) aLambdaS0S1210100_12.l2).getClass();
                function12.invoke(new C528980Ki5(-6, System.currentTimeMillis() - aLambdaS0S1210100_12.j4, false, aLambdaS0S1210100_12.s0));
            } else {
                Function1 function13 = (Function1) aLambdaS0S1210100_12.l1;
                ((MediaCheckHelper) aLambdaS0S1210100_12.l2).getClass();
                function13.invoke(new C528980Ki5(0, System.currentTimeMillis() - aLambdaS0S1210100_12.j4, true, aLambdaS0S1210100_12.s0));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS0S1210100_12) (LINE:100859913) kotlin.jvm.internal.ALambdaS0S1210100_12.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS0S1210100_12(Function1 function1, Function1<? super C528980Ki5, Unit> function12, MediaCheckHelper mediaCheckHelper, long j, String str, boolean z) {
        String str2;
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = function1;
        this.l2 = function12;
        this.j4 = mediaCheckHelper;
        this.s0 = str2;
        this.z3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1210100_12(Activity activity, boolean z, Creation creation, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.z3 = z;
        this.l2 = creation;
        this.s0 = str;
        this.j4 = j;
    }
}
