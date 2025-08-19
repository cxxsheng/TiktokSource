package kotlin.jvm.internal;

import X.C0GOW;
import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import X.InterfaceC679930Qey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageChecker;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS1S1510000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public boolean z6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1510000_9 aLambdaS1S1510000_9) {
        int i;
        Object objCreateFailure;
        boolean z;
        String msg;
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLocalCheck: real check, e = ");
        sb.append((Exception) aLambdaS1S1510000_9.l3);
        sb.append(", errorCode = ");
        sb.append(((DetectError) aLambdaS1S1510000_9.l2).getCode());
        C1G59.LJII(c418110GKw, "AILoraImageChecker", StringBuilderCache.release(sb));
        if (((InterfaceC679930Qey) aLambdaS1S1510000_9.l5).isShowing()) {
            ((InterfaceC679930Qey) aLambdaS1S1510000_9.l5).dismiss();
            ((InterfaceC679930Qey) aLambdaS1S1510000_9.l5).T1(0);
        }
        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
        long jCurrentTimeMillis = System.currentTimeMillis() - AICreationLoraImageChecker.LIZ;
        int size = ((List) aLambdaS1S1510000_9.l4).size();
        List list = (List) aLambdaS1S1510000_9.l4;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                try {
                    if (!FileUtils.LIZJ((String) it.next())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objCreateFailure = Boolean.valueOf(z);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.lor.AICreationLoraImageChecker$checkImages$1$onFailed$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    objCreateFailure = Boolean.TRUE;
                }
                if (((Boolean) objCreateFailure).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        Integer numValueOf = Integer.valueOf(((DetectError) aLambdaS1S1510000_9.l2).getCode());
        String str = aLambdaS1S1510000_9.s0;
        boolean z2 = aLambdaS1S1510000_9.z6;
        DetectError detectError = (DetectError) aLambdaS1S1510000_9.l2;
        if (detectError != null) {
            msg = detectError.getMsg();
        } else {
            msg = null;
        }
        iAIGCMobServiceLJJLIIIJJIZ.LJIIIIZZ(false, jCurrentTimeMillis, numValueOf, size, 0, i, str, z2, "original_image", msg);
        ((C0GOW) aLambdaS1S1510000_9.l1).onError((Exception) aLambdaS1S1510000_9.l3, Integer.valueOf(((DetectError) aLambdaS1S1510000_9.l2).getCode()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1510000_9 aLambdaS1S1510000_9) {
        int i;
        Object objCreateFailure;
        boolean z;
        String message;
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLocalCheck: real check, e = ");
        sb.append((Exception) aLambdaS1S1510000_9.l2);
        sb.append(", errorCode = ");
        sb.append((Integer) aLambdaS1S1510000_9.l3);
        C1G59.LJII(c418110GKw, "AILoraImageChecker", StringBuilderCache.release(sb));
        if (((InterfaceC679930Qey) aLambdaS1S1510000_9.l5).isShowing()) {
            ((InterfaceC679930Qey) aLambdaS1S1510000_9.l5).dismiss();
            ((InterfaceC679930Qey) aLambdaS1S1510000_9.l5).T1(0);
        }
        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
        long jCurrentTimeMillis = System.currentTimeMillis() - AICreationLoraImageChecker.LIZ;
        int size = ((List) aLambdaS1S1510000_9.l4).size();
        List list = (List) aLambdaS1S1510000_9.l4;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                try {
                    if (!FileUtils.LIZJ((String) it.next())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objCreateFailure = Boolean.valueOf(z);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.lor.AICreationLoraImageChecker$checkImages$realCheckListener$1$onError$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    objCreateFailure = Boolean.TRUE;
                }
                if (((Boolean) objCreateFailure).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        Integer num = (Integer) aLambdaS1S1510000_9.l3;
        String str = aLambdaS1S1510000_9.s0;
        boolean z2 = aLambdaS1S1510000_9.z6;
        Exception exc = (Exception) aLambdaS1S1510000_9.l2;
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        iAIGCMobServiceLJJLIIIJJIZ.LJIIIIZZ(false, jCurrentTimeMillis, num, size, 0, i, str, z2, "original_image", message);
        ((C0GOW) aLambdaS1S1510000_9.l1).onError((Exception) aLambdaS1S1510000_9.l2, (Integer) aLambdaS1S1510000_9.l3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1510000_9(Exception exc, Exception exc2, Integer num, InterfaceC679930Qey interfaceC679930Qey, List<String> list, String str, boolean z, C0GOW<List<AICreationLoraImageCheckResult>> c0gow) {
        super(0);
        this.$t = c0gow;
        this.l2 = exc;
        this.l3 = exc2;
        this.l5 = num;
        this.l4 = interfaceC679930Qey;
        this.s0 = list;
        this.z6 = str;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1510000_9(Exception exc, Exception exc2, DetectError detectError, InterfaceC679930Qey interfaceC679930Qey, List<String> list, String str, boolean z, C0GOW<List<AICreationLoraImageCheckResult>> c0gow) {
        super(0);
        this.$t = c0gow;
        this.l3 = exc;
        this.l2 = exc2;
        this.l5 = detectError;
        this.l4 = interfaceC679930Qey;
        this.s0 = list;
        this.z6 = str;
        this.l1 = z;
    }
}
