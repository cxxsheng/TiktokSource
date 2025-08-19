package com.ss.android.ugc.gamora.recorder.text;

import X.C0S0W;
import X.C0S0X;
import X.C0S0Y;
import X.C2274291DtI;
import X.C701330RWe;
import X.C716270RwU;
import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS130S0110000_17;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public /* synthetic */ class RecordTextInputUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function2<Boolean, View, Unit> {
    public RecordTextInputUIComponent$sceneActions$1$1(Object obj) {
        super(2, obj, RecordTextInputUIComponent.class, "backToRecord", "backToRecord(ZLandroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, View view) throws Resources.NotFoundException {
        invoke(bool.booleanValue(), view);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, com.ss.android.ugc.aweme.view.DuxMultiStylePrompt] */
    public final void invoke(boolean z, View view) throws Resources.NotFoundException {
        RecordTextInputUIComponent recordTextInputUIComponent = (RecordTextInputUIComponent) this.receiver;
        if (recordTextInputUIComponent.getState().LJJIFFI.length() > 0 && !C701330RWe.LJIL(recordTextInputUIComponent.getShortVideoContext())) {
            AFLambdaS315S0000000_17.get$arr$(411);
            ALambdaS130S0110000_17 aLambdaS130S0110000_17 = new ALambdaS130S0110000_17(recordTextInputUIComponent, z, 11);
            ALambdaS130S0110000_17 aLambdaS130S0110000_172 = new ALambdaS130S0110000_17(recordTextInputUIComponent, z, 12);
            DuxMultiStylePrompt.Style style = DuxMultiStylePrompt.Style.POP_OVER;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C0S0X c0s0x = null;
            if (style == DuxMultiStylePrompt.Style.ALERT_DIALOG) {
                c0s0x = new C0S0X(C2274291DtI.LJ(recordTextInputUIComponent).getResources().getString(R.string.__res_0x7f1175d7), null, 14);
            }
            String string = C2274291DtI.LJ(recordTextInputUIComponent).getResources().getString(R.string.__res_0x7f118aed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = C2274291DtI.LJ(recordTextInputUIComponent).getResources().getString(R.string.__res_0x7f118aee);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            C0S0W c0s0w = new C0S0W(CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{new C0S0Y(string, Integer.valueOf(R.drawable.__res_0x7f082594), true, null, new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<DuxMultiStylePrompt>) aLambdaS130S0110000_17, (Function0<Unit>) 405), 8), new C0S0Y(string2, Integer.valueOf(R.drawable.__res_0x7f082598), false, null, new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<DuxMultiStylePrompt>) aLambdaS130S0110000_172, (Function0<Unit>) 406), 12)}), c0s0x);
            Activity activityLJ = C2274291DtI.LJ(recordTextInputUIComponent);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ?? LIZJ = C716270RwU.LIZJ((FragmentActivity) activityLJ, style, c0s0w, view, null);
            objectRef.element = LIZJ;
            LIZJ.LJFF(0, 0);
            return;
        }
        recordTextInputUIComponent.p1(z);
    }
}
