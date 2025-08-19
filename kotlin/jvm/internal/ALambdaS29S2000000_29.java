package kotlin.jvm.internal;

import com.bytedance.jedi.arch.JediPairEvent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.gamora.editor.text.content.TextContentState;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS29S2000000_29 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S2000000_29 aLambdaS29S2000000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("link_status", aLambdaS29S2000000_29.s0);
        creativeMobEvent.appendParam("link_type", aLambdaS29S2000000_29.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S2000000_29 aLambdaS29S2000000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("popup_type", aLambdaS29S2000000_29.s1);
        creativeMobEvent.appendParam("link_type", aLambdaS29S2000000_29.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS29S2000000_29 aLambdaS29S2000000_29, Object obj) {
        TextContentState setState = (TextContentState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, new JediPairEvent<>(new Pair(aLambdaS29S2000000_29.s0, aLambdaS29S2000000_29.s1)), setState.focusToWebView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S2000000_29 aLambdaS29S2000000_29, Object obj) {
        MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = (MomentPageEnterParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
        MomentPageEnterParamsBuilder.setEnterFrom(aLambdaS29S2000000_29.s0);
        MomentPageEnterParamsBuilder.setNeedFrameHolder(Boolean.TRUE);
        MomentPageEnterParamsBuilder.setEnterType("feed");
        MomentPageEnterParamsBuilder.setPreviousPage(aLambdaS29S2000000_29.s1);
        MomentPageEnterParamsBuilder.setClickEntryTimeStamp(System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS29S2000000_29(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto L5;
                case 3: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS29S2000000_29.<init>(java.lang.String, java.lang.String, int):void");
    }
}
