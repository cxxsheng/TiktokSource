package kotlin.jvm.internal;

import X.AbstractC335230CyM;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.feed.ProductFeedStarter;
import io.reactivex.ObservableEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class ALambdaS6S0410000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0410000_7 aLambdaS6S0410000_7, Object obj) {
        T t2;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS6S0410000_7.l2;
        if (((Boolean) obj).booleanValue()) {
            ViewTreeObserver viewTreeObserver = ((View) aLambdaS6S0410000_7.l3).getViewTreeObserver();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, (ViewTreeObserver.OnGlobalLayoutListener) aLambdaS6S0410000_7.l1);
            t2 = viewTreeObserver;
        } else {
            ViewTreeObserver viewTreeObserver2 = (ViewTreeObserver) ((Ref.ObjectRef) aLambdaS6S0410000_7.l2).element;
            if (viewTreeObserver2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, (ViewTreeObserver.OnGlobalLayoutListener) aLambdaS6S0410000_7.l1);
            }
            if (aLambdaS6S0410000_7.z4) {
                ((ObservableEmitter) aLambdaS6S0410000_7.l0).onComplete();
            }
            t2 = 0;
        }
        objectRef.element = t2;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS6S0410000_7 r37, java.lang.Object r38) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS6S0410000_7.invoke$1(kotlin.jvm.internal.ALambdaS6S0410000_7, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0410000_7(Ref.ObjectRef objectRef, Ref.ObjectRef<Dialog> objectRef2, ProductFeedStarter productFeedStarter, boolean z, Activity activity, AbstractC335230CyM abstractC335230CyM) {
        super(1);
        this.$t = abstractC335230CyM;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.z4 = productFeedStarter;
        this.l0 = z;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0410000_7(Ref.ObjectRef objectRef, Ref.ObjectRef<ViewTreeObserver> objectRef2, View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, boolean z, ObservableEmitter<Unit> observableEmitter) {
        super(1);
        this.$t = observableEmitter;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.l1 = view;
        this.z4 = onGlobalLayoutListener;
        this.l0 = z;
    }
}
