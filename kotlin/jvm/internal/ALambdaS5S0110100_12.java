package kotlin.jvm.internal;

import X.C2201271Ayo;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import io.reactivex.ObservableEmitter;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ALambdaS5S0110100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0110100_12 aLambdaS5S0110100_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS5S0110100_12.l0;
        final long j = aLambdaS5S0110100_12.j2;
        final boolean z = aLambdaS5S0110100_12.z1;
        execute.asyncServiceWithActivity(activity, "shortcut", new SimpleServiceLoadCallback() { // from class: X.0krk
            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j2) {
                Intrinsics.checkNotNullParameter(service, "service");
                RecordConfig.Builder builder = new RecordConfig.Builder();
                builder.enterFrom("shortcut");
                builder.startRecordTime(j);
                if (z) {
                    builder.showEffectPanel(true);
                    builder.shootWay("prop_shortcut");
                } else {
                    builder.shootWay("shortcut");
                }
                service.uiService().recordService().startRecord(activity, builder.build());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0110100_12 aLambdaS5S0110100_12, Object obj) {
        String str;
        String str2;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decryptPic, pic = ");
        sb.append(it);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (it.length() > 0) {
            ((ObservableEmitter) aLambdaS5S0110100_12.l0).onNext(it);
            ((ObservableEmitter) aLambdaS5S0110100_12.l0).onComplete();
        } else {
            ((ObservableEmitter) aLambdaS5S0110100_12.l0).onError(new IllegalArgumentException("decryptPic error"));
        }
        if (aLambdaS5S0110100_12.z1) {
            str = "image_decrypt_main";
        } else {
            str = "image_decrypt_sense";
        }
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
        if (it.length() > 0) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        C2201271Ayo.LIZJ(str, "before_answering", str2, null, null, Long.valueOf(System.currentTimeMillis() - aLambdaS5S0110100_12.j2), 24);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS5S0110100_12) (LINE:67239936) kotlin.jvm.internal.ALambdaS5S0110100_12.$t int, block:B:2:0x0000 */
    public ALambdaS5S0110100_12(ObservableEmitter observableEmitter, ObservableEmitter<String> observableEmitter2, boolean z, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = observableEmitter;
        this.z1 = observableEmitter2;
        this.j2 = z ? 1L : 0L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0110100_12(Activity activity, long j, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.j2 = j;
        this.z1 = z;
    }
}
