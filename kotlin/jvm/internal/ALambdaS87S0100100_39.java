package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.dsp.luna.install.session.LunaInstallSessionManager;
import com.ss.android.ugc.aweme.teen.search.ui.VoiceInputDialog;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class ALambdaS87S0100100_39 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS87S0100100_39 aLambdaS87S0100100_39) {
        ((VoiceInputDialog) aLambdaS87S0100100_39.l0).mobLottieLoadTime(System.currentTimeMillis() - aLambdaS87S0100100_39.j1, 0L, 1, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS87S0100100_39 aLambdaS87S0100100_39) {
        int i = LunaInstallSessionManager.d;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        LunaInstallSessionManager.a.getClass();
        LunaInstallSessionManager.LJ(LunaInstallSessionManager.c.LIZIZ, transmitThreadPoolExecutor, (File) aLambdaS87S0100100_39.l0, CollectionsKt__CollectionsJVMKt.listOf(new Pair(0L, Integer.valueOf((int) aLambdaS87S0100100_39.j1))));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0100100_39(VoiceInputDialog voiceInputDialog, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = voiceInputDialog;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0100100_39(File file, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = file;
        this.j1 = j;
    }
}
