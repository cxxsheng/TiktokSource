package kotlin.jvm.internal;

import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public class ALambdaS2S0501000_3 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0501000_3 aLambdaS2S0501000_3, Object obj) {
        ?? r3 = (Room) obj;
        ((Ref.BooleanRef) aLambdaS2S0501000_3.l1).element = true;
        ((Ref.ObjectRef) aLambdaS2S0501000_3.l2).element = r3;
        if (((Ref.BooleanRef) aLambdaS2S0501000_3.l3).element || aLambdaS2S0501000_3.i5 == 1) {
            String str = LiveByteCastUIManager.LIZ;
            LiveByteCastUIManager.LJI.f = false;
            ((Function2) aLambdaS2S0501000_3.l0).invoke(r3, ((Ref.ObjectRef) aLambdaS2S0501000_3.l4).element);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0501000_3 aLambdaS2S0501000_3, Object obj) {
        ?? r3 = (Room) obj;
        ((Ref.BooleanRef) aLambdaS2S0501000_3.l3).element = true;
        ((Ref.ObjectRef) aLambdaS2S0501000_3.l4).element = r3;
        if (((Ref.BooleanRef) aLambdaS2S0501000_3.l1).element || aLambdaS2S0501000_3.i5 == 2) {
            String str = LiveByteCastUIManager.LIZ;
            LiveByteCastUIManager.LJI.f = false;
            ((Function2) aLambdaS2S0501000_3.l0).invoke(((Ref.ObjectRef) aLambdaS2S0501000_3.l2).element, r3);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS2S0501000_3(kotlin.jvm.internal.Ref.BooleanRef r3, kotlin.jvm.internal.Ref.BooleanRef r4, kotlin.jvm.internal.Ref.ObjectRef<com.bytedance.android.livesdkapi.depend.model.live.Room> r5, kotlin.jvm.internal.Ref.BooleanRef r6, int r7, kotlin.jvm.functions.Function2<? super com.bytedance.android.livesdkapi.depend.model.live.Room, ? super com.bytedance.android.livesdkapi.depend.model.live.Room, kotlin.Unit> r8, kotlin.jvm.internal.Ref.ObjectRef<com.bytedance.android.livesdkapi.depend.model.live.Room> r9) {
        /*
            r2 = this;
            r2.$t = r9
            if (r9 == 0) goto L16
            r1 = r2
            r1.l3 = r3
            r1.l4 = r4
            r1.l1 = r5
            r1.i5 = r6
            r1.l0 = r7
            r1.l2 = r8
            r0 = 1
        L12:
            r1.<init>(r0)
            return
        L16:
            r1 = r2
            r1.l1 = r3
            r1.l2 = r4
            r1.l3 = r5
            r1.i5 = r6
            r1.l0 = r7
            r1.l4 = r8
            r0 = 1
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S0501000_3.<init>(kotlin.jvm.internal.Ref$BooleanRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$BooleanRef, int, kotlin.jvm.functions.Function2, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }
}
