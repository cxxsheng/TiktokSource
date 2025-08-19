package kotlin.jvm.internal;

import com.bytedance.jedi.arch.JediTripeEvent;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarState;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS6S3000000_29 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S3000000_29 aLambdaS6S3000000_29, Object obj) {
        MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = (MomentPageEnterParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
        MomentPageEnterParamsBuilder.setEnterFrom(aLambdaS6S3000000_29.s0);
        MomentPageEnterParamsBuilder.setNeedFrameHolder(Boolean.TRUE);
        MomentPageEnterParamsBuilder.setEnterType(aLambdaS6S3000000_29.s1);
        MomentPageEnterParamsBuilder.setPreviousPage(aLambdaS6S3000000_29.s2);
        MomentPageEnterParamsBuilder.setShowShareAnimExit(true);
        MomentPageEnterParamsBuilder.setShowDefaultEnterAnim(false);
        MomentPageEnterParamsBuilder.setClickEntryTimeStamp(System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S3000000_29 aLambdaS6S3000000_29, Object obj) {
        KeyBoardToolbarState setState = (KeyBoardToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, new JediTripeEvent<>(new Triple(aLambdaS6S3000000_29.s0, aLambdaS6S3000000_29.s2, aLambdaS6S3000000_29.s1)), setState.toolbarVisible, setState.showInteractView, setState.hideInteractView, setState.enableSetShowInProfile, setState.showInProfile, setState.bgData);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS6S3000000_29(java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.s0 = r3
            r1.s2 = r4
            r1.s1 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r1.s2 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS6S3000000_29.<init>(java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
