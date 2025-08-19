package kotlin.jvm.internal;

import X.C0M4M;
import X.C1685230tqY;
import X.C1686390tsQ;
import X.C1ADK;
import X.C21331418Td;
import X.C2180481AFf;
import X.C2180501AFh;
import X.C972920bJf;
import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.event.DislikePanelShowComponent;
import com.ss.android.ugc.aweme.ml.video.channel.event.DislikePanelShowComponent$onViewCreated$1$dislikeContext$1;
import com.ss.android.ugc.aweme.ml.video.channel.mob.SmallWindowMobHelper;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.DislikeComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.DislikeComponent$onViewCreated$2$dislikeContext$1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes42.dex */
public class ALambdaS355S0300000_46 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS355S0300000_46 aLambdaS355S0300000_46, Object obj, Object obj2) {
        Function2 function2;
        Boolean bool;
        List events = (List) obj;
        Intrinsics.checkNotNullParameter(events, "events");
        boolean z = true;
        if (Intrinsics.areEqual(obj2, ((C2180481AFf) aLambdaS355S0300000_46.l1).LIZIZ) && (!((C1ADK) aLambdaS355S0300000_46.l0).LJ.isSuccess() || ((function2 = (Function2) aLambdaS355S0300000_46.l2) != null && (bool = (Boolean) function2.invoke(events, obj2)) != null && !bool.booleanValue()))) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS355S0300000_46 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            r4 = r8
            X.0wc7 r7 = (X.C1791600wc7) r7
            X.0wb4 r4 = (X.InterfaceC1790950wb4) r4
            java.lang.String r0 = "verifyResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7.LJ()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r0 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r0
            java.lang.Object r2 = r6.l1
            java.lang.Integer r2 = (java.lang.Integer) r2
            r0.getClass()
            boolean r1 = r7.LIZ()
            r0 = 1
            r3 = 0
            if (r1 != r0) goto L4c
            if (r2 == 0) goto L40
            int r0 = r2.intValue()
            if (r0 <= 0) goto L4c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
        L2f:
            if (r0 == 0) goto L37
            int r0 = r0.intValue()
            if (r0 > 0) goto L40
        L37:
            if (r2 == 0) goto L40
            int r0 = r2.intValue()
            if (r0 <= 0) goto L40
            r3 = 3
        L40:
            java.lang.Object r2 = r6.l0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1 = 0
            r0 = 4
            X.C2210231BVq.LIZIZ(r2, r3, r4, r1, r0)
        L49:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4c:
            r0 = r2
            goto L2f
        L4e:
            int r3 = X.C2210231BVq.LIZJ(r7, r4)
            java.lang.Object r2 = r6.l0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r5 = 0
            r8 = 28
            r6 = r5
            r7 = r5
            X.C2210231BVq.LIZ(r2, r3, r4, r5, r6, r7, r8)
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS355S0300000_46.invoke$1(kotlin.jvm.internal.ALambdaS355S0300000_46, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS355S0300000_46 aLambdaS355S0300000_46, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        String aid = aweme.getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch, dislike delete action, isDeleted = true, aid = ");
        sb.append(aid);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (aid != null) {
            MapModeKtxKt.runOnUiThread((DislikeComponent$onViewCreated$2$dislikeContext$1) aLambdaS355S0300000_46.l1, 0L, new ALambdaS835S0100000_4((View) aLambdaS355S0300000_46.l0, 580));
            ((DislikeComponent) aLambdaS355S0300000_46.l2).LJJIIJZLJL(aweme);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS355S0300000_46 aLambdaS355S0300000_46, Object obj, Object obj2) {
        QArchLiveData<Boolean> qArchLiveData;
        Boolean value;
        QArchLiveData<Boolean> qArchLiveData2;
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        String aid = aweme.getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch, dislike delete action, isDeleted = true, aid = ");
        sb.append(aid);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (aid != null) {
            MapModeKtxKt.runOnUiThread((DislikePanelShowComponent$onViewCreated$1$dislikeContext$1) aLambdaS355S0300000_46.l1, 0L, new ALambdaS877S0100000_46((Context) aLambdaS355S0300000_46.l0, 902));
            ((DislikePanelShowComponent) aLambdaS355S0300000_46.l2).LJIIIIZZ().wM(new C0M4M(((DislikePanelShowComponent$onViewCreated$1$dislikeContext$1) aLambdaS355S0300000_46.l1).LIZ.LJFF, aid, true));
            C1686390tsQ c1686390tsQLIZJ = ((DislikePanelShowComponent) aLambdaS355S0300000_46.l2).LIZJ();
            if (c1686390tsQLIZJ != null && (qArchLiveData = c1686390tsQLIZJ.c) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
                C1686390tsQ c1686390tsQLIZJ2 = ((DislikePanelShowComponent) aLambdaS355S0300000_46.l2).LIZJ();
                if (c1686390tsQLIZJ2 != null && (qArchLiveData2 = c1686390tsQLIZJ2.d) != null) {
                    value = qArchLiveData2.getValue();
                } else {
                    value = null;
                }
                SmallWindowMobHelper.LIZIZ(aweme, value, "dislike");
                ((DislikePanelShowComponent) aLambdaS355S0300000_46.l2).LJIIIIZZ().Ej0(new C1685230tqY(aid), false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS355S0300000_46(C2180481AFf c2180481AFf, C2180481AFf<Item, Response, RequestParam> c2180481AFf2, C1ADK<RequestParam> c1adk, Function2<? super List<? extends C2180501AFh<Item>>, Object, Boolean> function2) {
        super(2);
        this.$t = function2;
        this.l1 = c2180481AFf;
        this.l0 = c2180481AFf2;
        this.l2 = c1adk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS355S0300000_46(DislikeComponent$onViewCreated$2$dislikeContext$1 dislikeComponent$onViewCreated$2$dislikeContext$1, DislikeComponent dislikeComponent, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = dislikeComponent$onViewCreated$2$dislikeContext$1;
        this.l2 = dislikeComponent;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS355S0300000_46(MPFBottomTabComponent mPFBottomTabComponent, MPFBottomTabComponent mPFBottomTabComponent2, Integer num, Function1<? super C972920bJf, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = mPFBottomTabComponent;
        this.l1 = mPFBottomTabComponent2;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS355S0300000_46(DislikePanelShowComponent$onViewCreated$1$dislikeContext$1 dislikePanelShowComponent$onViewCreated$1$dislikeContext$1, DislikePanelShowComponent dislikePanelShowComponent, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = dislikePanelShowComponent$onViewCreated$1$dislikeContext$1;
        this.l2 = dislikePanelShowComponent;
        this.l0 = context;
    }
}
