package kotlin.jvm.internal;

import X.C426490GhA;
import X.C429090GlM;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TextTemplateRestoreHandlerV2$downloadResource$result$1;
import io.reactivex.SingleEmitter;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS39S1400000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S1400000_18 aLambdaS39S1400000_18) {
        TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ((TextTemplateRestoreHandlerV2) aLambdaS39S1400000_18.l4, (C426490GhA) aLambdaS39S1400000_18.l3, (AtomicInteger) aLambdaS39S1400000_18.l1, (SingleEmitter) aLambdaS39S1400000_18.l2, aLambdaS39S1400000_18.s0, true, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S1400000_18 aLambdaS39S1400000_18) {
        TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ((TextTemplateRestoreHandlerV2) aLambdaS39S1400000_18.l4, (C426490GhA) aLambdaS39S1400000_18.l3, (AtomicInteger) aLambdaS39S1400000_18.l1, (SingleEmitter) aLambdaS39S1400000_18.l2, aLambdaS39S1400000_18.s0, true, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS39S1400000_18 aLambdaS39S1400000_18) {
        TextTemplateRestoreHandlerV2$downloadResource$result$1.LIZ((TextTemplateRestoreHandlerV2) aLambdaS39S1400000_18.l4, (C426490GhA) aLambdaS39S1400000_18.l3, (AtomicInteger) aLambdaS39S1400000_18.l1, (SingleEmitter) aLambdaS39S1400000_18.l2, aLambdaS39S1400000_18.s0, true, null, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS39S1400000_18 r19) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS39S1400000_18.invoke$0(kotlin.jvm.internal.ALambdaS39S1400000_18):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S1400000_18(FragmentActivity fragmentActivity, Intent intent, CreationData creationData, IAVPublishService.QuickPublishFrom quickPublishFrom, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = fragmentActivity;
        this.l2 = intent;
        this.l1 = creationData;
        this.l4 = quickPublishFrom;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S1400000_18(String str, String str2, TextTemplateRestoreHandlerV2 textTemplateRestoreHandlerV2, C426490GhA c426490GhA, AtomicInteger atomicInteger, SingleEmitter<C429090GlM> singleEmitter) {
        super(0);
        this.$t = singleEmitter;
        this.s0 = str;
        this.l4 = str2;
        this.l3 = textTemplateRestoreHandlerV2;
        this.l1 = c426490GhA;
        this.l2 = atomicInteger;
    }
}
