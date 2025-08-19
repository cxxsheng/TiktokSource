package kotlin.jvm.internal;

import X.AbstractC20274714Es;
import X.C083V;
import X.C20275014Ev;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.data.FeedDataOperation;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire.LongVideoQuestionCacheComponent;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes36.dex */
public class ALambdaS121S1200000_40 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS121S1200000_40 aLambdaS121S1200000_40, Object obj) throws JSONException {
        Disposable disposable = (Disposable) obj;
        Map<String, Disposable> map = ((AbstractC20274714Es) aLambdaS121S1200000_40.l2).LIZ;
        String str = aLambdaS121S1200000_40.s0;
        Intrinsics.checkNotNull(disposable);
        Disposable disposable2 = (Disposable) ((ConcurrentHashMap) map).put(str, disposable);
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C20275014Ev c20275014Ev = C20275014Ev.LIZIZ;
        String strLIZIZ = ((AbstractC20274714Es) aLambdaS121S1200000_40.l2).LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("New task for ");
        sb.append(aLambdaS121S1200000_40.l1);
        sb.append(" started");
        c20275014Ev.LJ(strLIZIZ, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS121S1200000_40 aLambdaS121S1200000_40, Object obj) {
        String string;
        FeedDataOperation feedDataOperation = (FeedDataOperation) obj;
        C083V c083vLIZ = ((FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS121S1200000_40.l2).LIZIZ.LIZ((DeleteParams) aLambdaS121S1200000_40.l1, aLambdaS121S1200000_40.s0);
        DeleteParams deleteParams = (DeleteParams) aLambdaS121S1200000_40.l1;
        if (feedDataOperation != null) {
            if (c083vLIZ == null || (string = Integer.valueOf(c083vLIZ.LIZJ).toString()) == null) {
                string = "-999";
            }
            feedDataOperation.appendParam("status_code", string);
            feedDataOperation.appendParam("aid", CollectionsKt___CollectionsKt.joinToString$default(new ArrayList(deleteParams.LJFF), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        return c083vLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x003c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0017 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS121S1200000_40 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS121S1200000_40.invoke$2(kotlin.jvm.internal.ALambdaS121S1200000_40, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS121S1200000_40(AbstractC20274714Es abstractC20274714Es, AbstractC20274714Es<Object, Object> abstractC20274714Es2, String str, Object obj) {
        super(1);
        this.$t = obj;
        this.l2 = abstractC20274714Es;
        this.s0 = abstractC20274714Es2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S1200000_40(String str, QuestionCache questionCache, LongVideoQuestionCacheComponent longVideoQuestionCacheComponent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = questionCache;
        this.l2 = longVideoQuestionCacheComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S1200000_40(FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate, DeleteParams deleteParams, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = iFeedDataContextDelegate;
        this.l1 = deleteParams;
        this.s0 = str;
    }
}
