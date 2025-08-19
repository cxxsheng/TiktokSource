package kotlin.jvm.internal;

import X.C2310271FOk;
import android.view.ViewGroup;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes47.dex */
public class ALambdaS195S1200000_50 extends Lambda implements Function2 {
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
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS195S1200000_50 aLambdaS195S1200000_50, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String path = (String) obj2;
        Intrinsics.checkNotNullParameter(path, "path");
        if (zBooleanValue) {
            ((C2310271FOk) aLambdaS195S1200000_50.l2).LIZ(path, aLambdaS195S1200000_50.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS195S1200000_50 aLambdaS195S1200000_50, Object obj, Object obj2) {
        String e = (String) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(e, "e");
        Disposable disposableRemove = ((TextTemplateEffectHelper) aLambdaS195S1200000_50.l2).LJ.remove(aLambdaS195S1200000_50.s0);
        if (disposableRemove != null) {
            disposableRemove.dispose();
        }
        Function1 function1 = (Function1) aLambdaS195S1200000_50.l1;
        if (function1 != null) {
            function1.invoke(e);
        }
        TextTemplateEffectHelper textTemplateEffectHelper = (TextTemplateEffectHelper) aLambdaS195S1200000_50.l2;
        String str = aLambdaS195S1200000_50.s0;
        long jCurrentTimeMillis = System.currentTimeMillis() - ((TextTemplateEffectHelper) aLambdaS195S1200000_50.l2).LIZLLL;
        textTemplateEffectHelper.getClass();
        TextTemplateEffectHelper.LJIIJ(jCurrentTimeMillis, e, str, "text_template_download_res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS195S1200000_50 aLambdaS195S1200000_50, Object obj, Object obj2) {
        String e = (String) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(e, "e");
        Disposable disposableRemove = ((TextTemplateEffectHelper) aLambdaS195S1200000_50.l2).LJ.remove(aLambdaS195S1200000_50.s0);
        if (disposableRemove != null) {
            disposableRemove.dispose();
        }
        Function1 function1 = (Function1) aLambdaS195S1200000_50.l1;
        if (function1 != null) {
            function1.invoke(e);
        }
        TextTemplateEffectHelper textTemplateEffectHelper = (TextTemplateEffectHelper) aLambdaS195S1200000_50.l2;
        String str = aLambdaS195S1200000_50.s0;
        long jCurrentTimeMillis = System.currentTimeMillis() - ((TextTemplateEffectHelper) aLambdaS195S1200000_50.l2).LIZLLL;
        textTemplateEffectHelper.getClass();
        TextTemplateEffectHelper.LJIIJ(jCurrentTimeMillis, e, str, "text_template_download_res");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S1200000_50(C2310271FOk c2310271FOk, ViewGroup viewGroup, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = c2310271FOk;
        this.l1 = viewGroup;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS195S1200000_50(TextTemplateEffectHelper textTemplateEffectHelper, TextTemplateEffectHelper textTemplateEffectHelper2, String str, Function1<? super String, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = textTemplateEffectHelper;
        this.s0 = textTemplateEffectHelper2;
        this.l1 = str;
    }
}
