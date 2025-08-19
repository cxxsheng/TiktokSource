package kotlin.jvm.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NameCellLogic;
import com.ss.android.ugc.aweme.share.LocalQrChannel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public class ALambdaS364S0300000_13 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS364S0300000_13(Function1 function1, Function1<? super Boolean, Unit> function12, Context context, LocalQrChannel localQrChannel) {
        super(3);
        this.$t = localQrChannel;
        this.l1 = function1;
        this.l0 = function12;
        this.l2 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS364S0300000_13(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, NameCellLogic nameCellLogic, Ref.BooleanRef booleanRef) {
        super(3);
        this.$t = booleanRef;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = nameCellLogic;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS364S0300000_13(kotlin.jvm.internal.Ref.FloatRef r3, kotlin.jvm.internal.Ref.FloatRef r4, kotlin.jvm.internal.Ref.FloatRef r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.l2 = r5
            r0 = 3
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l2 = r5
            r0 = 3
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS364S0300000_13.<init>(kotlin.jvm.internal.Ref$FloatRef, kotlin.jvm.internal.Ref$FloatRef, kotlin.jvm.internal.Ref$FloatRef, int):void");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS364S0300000_13 aLambdaS364S0300000_13, Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        float fFloatValue3 = ((Number) obj3).floatValue();
        ((Ref.FloatRef) aLambdaS364S0300000_13.l0).element = fFloatValue;
        ((Ref.FloatRef) aLambdaS364S0300000_13.l1).element = fFloatValue2;
        ((Ref.FloatRef) aLambdaS364S0300000_13.l2).element = Math.max(fFloatValue3, 0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS364S0300000_13 aLambdaS364S0300000_13, Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        float fFloatValue3 = ((Number) obj3).floatValue();
        ((Ref.FloatRef) aLambdaS364S0300000_13.l1).element = fFloatValue;
        ((Ref.FloatRef) aLambdaS364S0300000_13.l0).element = fFloatValue2;
        ((Ref.FloatRef) aLambdaS364S0300000_13.l2).element = Math.max(fFloatValue3, 0.0f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS364S0300000_13 r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r3
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r0 = r4.booleanValue()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r1 = r2.l0
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            if (r0 == 0) goto L26
            if (r3 == 0) goto L18
            java.lang.String r0 = r3.getNickName()
            if (r0 != 0) goto L1a
        L18:
            java.lang.String r0 = ""
        L1a:
            r1.element = r0
            java.lang.Object r1 = r2.l1
            kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref.BooleanRef) r1
            r0 = 1
            r1.element = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            java.lang.Object r0 = r2.l2
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NameCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NameCellLogic) r0
            com.bytedance.im.core.model.Message r0 = r0.getCurrentMessage()
            java.lang.String r0 = X.C577070MdS.LIZLLL(r0)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS364S0300000_13.invoke$2(kotlin.jvm.internal.ALambdaS364S0300000_13, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS364S0300000_13 aLambdaS364S0300000_13, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String path = (String) obj2;
        String url = (String) obj3;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!zBooleanValue) {
            ((Function1) aLambdaS364S0300000_13.l1).invoke(Boolean.FALSE);
        } else {
            Toast toast = DuxToast.lastShownToast.get();
            if (toast != null) {
                toast.cancel();
            }
            Context context = (Context) aLambdaS364S0300000_13.l0;
            String str = ((LocalQrChannel) aLambdaS364S0300000_13.l2).b;
            if (str == null) {
                str = "图片已保存，快去分享吧~";
            }
            DuxToast.showToast(context, str, (Drawable) null);
            ((Function1) aLambdaS364S0300000_13.l1).invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }
}
