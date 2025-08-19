package kotlin.jvm.internal;

import X.C0S1H;
import X.C0T21;
import X.C0T2U;
import X.C2200071Aws;
import X.C717570Rya;
import X.C717580Ryb;
import X.C733600SjL;
import X.C734390Skc;
import X.C740530SuW;
import X.C740630Sug;
import X.C744450T2a;
import X.C762210ToO;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS63S0301000_17 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS63S0301000_17 aLambdaS63S0301000_17) {
        if (((Ref.BooleanRef) aLambdaS63S0301000_17.l1).element) {
            C0S1H c0s1hE0 = ((C717570Rya) aLambdaS63S0301000_17.l2).E0();
            Intrinsics.checkNotNull(c0s1hE0);
            c0s1hE0.setBackgroundColor(aLambdaS63S0301000_17.i3);
            C2200071Aws c2200071AwsZ0 = ((C717570Rya) aLambdaS63S0301000_17.l2).z0();
            Intrinsics.checkNotNull(c2200071AwsZ0);
            c2200071AwsZ0.LIZJ(false, ((Ref.BooleanRef) aLambdaS63S0301000_17.l0).element);
        } else {
            ((C717570Rya) aLambdaS63S0301000_17.l2).tc(false, false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS63S0301000_17 aLambdaS63S0301000_17) {
        if (((Ref.BooleanRef) aLambdaS63S0301000_17.l1).element) {
            C0S1H c0s1hE0 = ((C717580Ryb) aLambdaS63S0301000_17.l2).E0();
            Intrinsics.checkNotNull(c0s1hE0);
            c0s1hE0.setBackgroundColor(aLambdaS63S0301000_17.i3);
            C2200071Aws c2200071AwsZ0 = ((C717580Ryb) aLambdaS63S0301000_17.l2).z0();
            Intrinsics.checkNotNull(c2200071AwsZ0);
            c2200071AwsZ0.LIZJ(false, ((Ref.BooleanRef) aLambdaS63S0301000_17.l0).element);
        } else {
            ((C717580Ryb) aLambdaS63S0301000_17.l2).tc(false, false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS63S0301000_17 aLambdaS63S0301000_17) {
        TextStickerEditText.FillMode fillMode = C744450T2a.LIZ[aLambdaS63S0301000_17.i3];
        C744450T2a.LIZIZ(fillMode, (LinearLayout) aLambdaS63S0301000_17.l2, (Drawable) aLambdaS63S0301000_17.l0);
        ((Function2) aLambdaS63S0301000_17.l1).invoke(Integer.valueOf(aLambdaS63S0301000_17.i3), fillMode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS63S0301000_17 aLambdaS63S0301000_17) {
        int iIntValue = C744450T2a.LIZIZ[aLambdaS63S0301000_17.i3].intValue();
        C744450T2a.LIZ(iIntValue, (LinearLayout) aLambdaS63S0301000_17.l0, (Drawable) aLambdaS63S0301000_17.l1);
        ((Function2) aLambdaS63S0301000_17.l2).invoke(Integer.valueOf(aLambdaS63S0301000_17.i3), Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS63S0301000_17 aLambdaS63S0301000_17) {
        TextStickerEditText.FillMode fillMode = C0T2U.LIZ[aLambdaS63S0301000_17.i3];
        C0T2U.LIZLLL(fillMode, (LinearLayout) aLambdaS63S0301000_17.l2, (Drawable) aLambdaS63S0301000_17.l1);
        ((Function2) aLambdaS63S0301000_17.l0).invoke(Integer.valueOf(aLambdaS63S0301000_17.i3), fillMode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS63S0301000_17 aLambdaS63S0301000_17) {
        int iIntValue = C0T2U.LIZIZ[aLambdaS63S0301000_17.i3].intValue();
        C0T2U.LIZJ(Integer.valueOf(iIntValue), (LinearLayout) aLambdaS63S0301000_17.l1, (Drawable) aLambdaS63S0301000_17.l0);
        ((Function2) aLambdaS63S0301000_17.l2).invoke(Integer.valueOf(aLambdaS63S0301000_17.i3), Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS63S0301000_17 aLambdaS63S0301000_17) {
        String str;
        int iIntValue = ((Integer[]) aLambdaS63S0301000_17.l0)[aLambdaS63S0301000_17.i3].intValue();
        ADVEditorTextStickerEditorScene aDVEditorTextStickerEditorScene = (ADVEditorTextStickerEditorScene) aLambdaS63S0301000_17.l2;
        C734390Skc c734390Skc = aDVEditorTextStickerEditorScene.s;
        if (iIntValue != c734390Skc.LIZJ) {
            aDVEditorTextStickerEditorScene.s = C734390Skc.LIZ(c734390Skc, null, 0, iIntValue, 11);
            aDVEditorTextStickerEditorScene.LLJJJ();
            LinearLayout linearLayout = ((ADVEditorTextStickerEditorScene) aLambdaS63S0301000_17.l2).f12833m;
            if (linearLayout != null) {
                View view = (View) aLambdaS63S0301000_17.l1;
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setSelected(Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, view));
                }
            }
            ((ADVEditorTextStickerEditorScene) aLambdaS63S0301000_17.l2).u.LIZ();
            C0T21 c0t21 = (C0T21) ((ADVEditorTextStickerEditorScene) aLambdaS63S0301000_17.l2).LLJJIJIL().LIZLLL.getValue();
            int i2 = ((ADVEditorTextStickerEditorScene) aLambdaS63S0301000_17.l2).s.LIZJ;
            if (i2 != 1) {
                if (i2 != 2 && i2 == 3) {
                    str = "right";
                } else {
                    str = "center";
                }
            } else {
                str = "left";
            }
            c0t21.LJIIJJI(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007d A[PHI: r1
      0x007d: PHI (r1v5 int) = (r1v4 int), (r1v6 int) binds: [B:14:0x006f, B:18:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f A[PHI: r0
      0x007f: PHI (r0v20 int) = (r0v19 int), (r0v21 int) binds: [B:12:0x006c, B:16:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS63S0301000_17 r7) {
        /*
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode[] r1 = (com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode[]) r1
            int r0 = r7.i3
            r3 = r1[r0]
            java.lang.Object r2 = r7.l2
            com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene r2 = (com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene) r2
            X.0Skc r1 = r2.s
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r0 = r1.LIZ
            if (r3 == r0) goto L7a
            r0 = 14
            r4 = 0
            X.0Skc r0 = X.C734390Skc.LIZ(r1, r3, r4, r4, r0)
            r2.s = r0
            r2.LLJJJ()
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene r0 = (com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene) r0
            android.widget.LinearLayout r6 = r0.l
            if (r6 == 0) goto L3f
            java.lang.Object r5 = r7.l1
            android.view.View r5 = (android.view.View) r5
            int r3 = r6.getChildCount()
            r2 = 0
        L2f:
            if (r2 >= r3) goto L3f
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r6, r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            r1.setSelected(r0)
            int r2 = r2 + 1
            goto L2f
        L3f:
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene r0 = (com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene) r0
            X.0T2J r0 = r0.u
            r0.LIZ()
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene r0 = (com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene) r0
            com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper r0 = r0.LLJJIJIL()
            kotlin.Lazy r0 = r0.LIZLLL
            java.lang.Object r3 = r0.getValue()
            X.0T21 r3 = (X.C0T21) r3
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene r0 = (com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene) r0
            X.0Skc r0 = r0.s
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r0 = r0.LIZ
            int[] r1 = X.C0T2I.LIZ
            int r0 = r0.ordinal()
            r2 = r1[r0]
            r0 = 1
            if (r2 == r0) goto L77
            r1 = 2
            if (r2 == r1) goto L7f
            r0 = 3
            if (r2 == r0) goto L7d
            r1 = 4
            if (r2 == r1) goto L7f
            r0 = 5
            if (r2 == r0) goto L7d
        L77:
            r3.LIZ(r4)
        L7a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7d:
            r4 = r1
            goto L77
        L7f:
            r4 = r0
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS63S0301000_17.invoke$2(kotlin.jvm.internal.ALambdaS63S0301000_17):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS63S0301000_17 aLambdaS63S0301000_17) {
        List<Effect> list;
        Object next;
        C740630Sug c740630Sug;
        List<Effect> list2;
        int iIndexOf;
        C740630Sug c740630Sug2 = (C740630Sug) aLambdaS63S0301000_17.l1;
        if (c740630Sug2 != null && (list = c740630Sug2.LJ) != null) {
            C733600SjL c733600SjL = (C733600SjL) aLambdaS63S0301000_17.l0;
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Effect) next).getEffectId(), c733600SjL.L.LIZIZ.getEffectID())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Effect effect = (Effect) next;
            if (effect != null && (c740630Sug = (C740630Sug) aLambdaS63S0301000_17.l1) != null && (list2 = c740630Sug.LJ) != null && (iIndexOf = list2.indexOf(effect)) >= 0 && ((InfiniEditTextPanelBottomAreaComponent) aLambdaS63S0301000_17.l2).E == null) {
                Map mapN1 = InfiniEditTextPanelBottomAreaComponent.n1(effect.getUnzipPath(), C762210ToO.LIZ(effect));
                InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent = (InfiniEditTextPanelBottomAreaComponent) aLambdaS63S0301000_17.l2;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                C740630Sug c740630Sug3 = (C740630Sug) aLambdaS63S0301000_17.l1;
                infiniEditTextPanelBottomAreaComponent.E = new C740530SuW(effect, "", arrayList, arrayList2, c740630Sug3.LIZIZ, mapN1, c740630Sug3.LIZ, ((C733600SjL) aLambdaS63S0301000_17.l0).L.LIZIZ.getPresetUUIDs(), ((C733600SjL) aLambdaS63S0301000_17.l0).L.LIZIZ.getTextExtraList());
                ((InfiniEditTextPanelBottomAreaComponent) aLambdaS63S0301000_17.l2).setState(new ALambdaS6S0002000_17(aLambdaS63S0301000_17.i3, iIndexOf, 3));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0301000_17(TextStickerEditText.FillMode[] fillModeArr, int i, ADVEditorTextStickerEditorScene aDVEditorTextStickerEditorScene, View view, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = fillModeArr;
        this.i3 = i;
        this.l2 = aDVEditorTextStickerEditorScene;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0301000_17(Ref.BooleanRef booleanRef, C717570Rya c717570Rya, int i, Ref.BooleanRef booleanRef2, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = booleanRef;
        this.l2 = c717570Rya;
        this.i3 = i;
        this.l0 = booleanRef2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS63S0301000_17(int r3, int r4, android.widget.LinearLayout r5, android.graphics.drawable.Drawable r6, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode, kotlin.Unit> r7) {
        /*
            r2 = this;
            r2.$t = r7
            switch(r7) {
                case 4: goto L29;
                case 5: goto L1e;
                case 6: goto L5;
                case 7: goto L13;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.i3 = r3
            r1.l1 = r4
            r1.l0 = r5
            r1.l2 = r6
            r0 = 0
        Lf:
            r1.<init>(r0)
            return
        L13:
            r1 = r2
            r1.i3 = r3
            r1.l2 = r4
            r1.l1 = r5
            r1.l0 = r6
            r0 = 0
            goto Lf
        L1e:
            r1 = r2
            r1.i3 = r3
            r1.l0 = r4
            r1.l1 = r5
            r1.l2 = r6
            r0 = 0
            goto Lf
        L29:
            r1 = r2
            r1.i3 = r3
            r1.l2 = r4
            r1.l0 = r5
            r1.l1 = r6
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS63S0301000_17.<init>(int, android.widget.LinearLayout, android.graphics.drawable.Drawable, kotlin.jvm.functions.Function2, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0301000_17(Integer[] numArr, int i, ADVEditorTextStickerEditorScene aDVEditorTextStickerEditorScene, View view, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = numArr;
        this.i3 = i;
        this.l2 = aDVEditorTextStickerEditorScene;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0301000_17(Ref.BooleanRef booleanRef, C717580Ryb c717580Ryb, int i, Ref.BooleanRef booleanRef2, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = booleanRef;
        this.l2 = c717580Ryb;
        this.i3 = i;
        this.l0 = booleanRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0301000_17(C740630Sug c740630Sug, InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent, C733600SjL c733600SjL, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c740630Sug;
        this.l2 = infiniEditTextPanelBottomAreaComponent;
        this.l0 = c733600SjL;
        this.i3 = i;
    }
}
