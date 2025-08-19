package kotlin.jvm.internal;

import X.C2268221DjV;
import X.C429090GlM;
import android.app.Application;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CutSameRestoreTemplateHandler;
import io.reactivex.SingleEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public class ALambdaS184S1200000_18 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS184S1200000_18 aLambdaS184S1200000_18, Object obj, Object obj2) {
        String url = (String) obj;
        String md5 = (String) obj2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(md5, "md5");
        CutSameRestoreTemplateHandler cutSameRestoreTemplateHandler = (CutSameRestoreTemplateHandler) aLambdaS184S1200000_18.l2;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        String str = aLambdaS184S1200000_18.s0;
        SingleEmitter<C429090GlM> singleEmitter = (SingleEmitter) aLambdaS184S1200000_18.l1;
        Intrinsics.checkNotNull(singleEmitter);
        cutSameRestoreTemplateHandler.LJFF(applicationLIZIZ, url, md5, str, singleEmitter);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS184S1200000_18 aLambdaS184S1200000_18, Object obj, Object obj2) {
        String url = (String) obj;
        String md5 = (String) obj2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(md5, "md5");
        CutSameRestoreTemplateHandler cutSameRestoreTemplateHandler = (CutSameRestoreTemplateHandler) aLambdaS184S1200000_18.l2;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        String str = aLambdaS184S1200000_18.s0;
        SingleEmitter<C429090GlM> singleEmitter = (SingleEmitter) aLambdaS184S1200000_18.l1;
        Intrinsics.checkNotNull(singleEmitter);
        cutSameRestoreTemplateHandler.LJI(applicationLIZIZ, url, md5, str, singleEmitter);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS184S1200000_18(CutSameRestoreTemplateHandler cutSameRestoreTemplateHandler, CutSameRestoreTemplateHandler cutSameRestoreTemplateHandler2, String str, SingleEmitter<C429090GlM> singleEmitter) {
        super(2);
        this.$t = singleEmitter;
        this.l2 = cutSameRestoreTemplateHandler;
        this.s0 = cutSameRestoreTemplateHandler2;
        this.l1 = str;
    }
}
