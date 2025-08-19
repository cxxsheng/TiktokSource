package kotlin.jvm.internal;

import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.MainThreadExecutor;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.ies.ugc.aweme.poi.toolkit.res.ResLoader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public class ALambdaS55S0210000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS55S0210000_31 aLambdaS55S0210000_31, Object obj) {
        final Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MainThreadExecutor mainThreadExecutor = ThreadUtils.LIZ;
        final ResLoader resLoader = (ResLoader) aLambdaS55S0210000_31.l1;
        final boolean z = aLambdaS55S0210000_31.z2;
        final Function1 function1 = (Function1) aLambdaS55S0210000_31.l0;
        ThreadUtils.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.poi.toolkit.res.ResLoader$readFileFromLocalAsync$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                it.provideBytes();
                ResLoader.LJ(it, resLoader.LIZIZ);
                if (z) {
                    MainThreadExecutor mainThreadExecutor2 = ThreadUtils.LIZ;
                    final Function1<Response, Unit> function12 = function1;
                    final Response response = it;
                    ThreadUtils.LIZLLL(new Runnable() { // from class: X.0pnd
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function12.invoke(response);
                        }
                    });
                } else {
                    function1.invoke(it);
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS55S0210000_31 aLambdaS55S0210000_31, Object obj) {
        final Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ResLoader.LJ(it, ((ResLoader) aLambdaS55S0210000_31.l1).LIZIZ);
        if (aLambdaS55S0210000_31.z2) {
            MainThreadExecutor mainThreadExecutor = ThreadUtils.LIZ;
            final Function1 function1 = (Function1) aLambdaS55S0210000_31.l0;
            ThreadUtils.LIZLLL(new Runnable() { // from class: X.0pnc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function1.invoke(it);
                }
            });
        } else {
            ((Function1) aLambdaS55S0210000_31.l0).invoke(it);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS55S0210000_31(ResLoader resLoader, ResLoader resLoader2, boolean z, Function1<? super Response, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = resLoader;
        this.z2 = resLoader2;
        this.l0 = z;
    }
}
