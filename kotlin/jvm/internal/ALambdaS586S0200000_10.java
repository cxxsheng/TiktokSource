package kotlin.jvm.internal;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ALambdaS586S0200000_10 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS586S0200000_10(View view, View view2, Ref.ObjectRef<Bitmap> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l1 = view;
        this.l0 = view2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS586S0200000_10(kotlin.jvm.internal.Ref.ObjectRef r3, kotlin.jvm.internal.Ref.ObjectRef<java.lang.Throwable> r4, java.util.concurrent.CountDownLatch r5) {
        /*
            r2 = this;
            r2.$t = r5
            if (r5 == 0) goto Le
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 2
        La:
            r1.<init>(r0)
            return
        Le:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 2
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS586S0200000_10.<init>(kotlin.jvm.internal.Ref$ObjectRef, java.util.concurrent.CountDownLatch, int):void");
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS586S0200000_10 aLambdaS586S0200000_10, Object obj, Object obj2) {
        ?? it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.ObjectRef) aLambdaS586S0200000_10.l0).element = it;
        ((CountDownLatch) aLambdaS586S0200000_10.l1).countDown();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS586S0200000_10 aLambdaS586S0200000_10, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((View) aLambdaS586S0200000_10.l1).draw(new Canvas((Bitmap) ((Ref.ObjectRef) aLambdaS586S0200000_10.l0).element));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, org.json.JSONObject] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS586S0200000_10 aLambdaS586S0200000_10, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ?? r5 = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (r5 != 0) {
            BdpLogger.e("_MG_MGBoxFileIPCUtil", "request recommend data succeed");
            ((Ref.ObjectRef) aLambdaS586S0200000_10.l1).element = r5;
        }
        ((CountDownLatch) aLambdaS586S0200000_10.l0).countDown();
        return Unit.INSTANCE;
    }
}
