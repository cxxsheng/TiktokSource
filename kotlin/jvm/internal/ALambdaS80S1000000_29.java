package kotlin.jvm.internal;

import X.C1369910ldy;
import X.C1371800lh1;
import X.C1372030lhO;
import X.C1396220mKP;
import X.C1396230mKQ;
import X.C730400SeB;
import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.MediaListState;
import com.ss.ugc.aweme.creative.FilterModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS80S1000000_29 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S1000000_29(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS80S1000000_29 aLambdaS80S1000000_29, Object obj) {
        C730400SeB data = (C730400SeB) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        data.LJIIIIZZ = aLambdaS80S1000000_29.s0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS80S1000000_29 aLambdaS80S1000000_29, Object obj) {
        C1396230mKQ setState = (C1396230mKQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396230mKQ.LIZ(setState, null, null, null, aLambdaS80S1000000_29.s0, null, 0, 0, false, 0, 0.0f, null, null, null, null, 16375);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS80S1000000_29 aLambdaS80S1000000_29, Object obj) {
        MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = (MomentPageEnterParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
        String str = aLambdaS80S1000000_29.s0;
        if (str == null) {
            str = "online_board";
        }
        MomentPageEnterParamsBuilder.setEnterFrom(str);
        MomentPageEnterParamsBuilder.setEnterType("camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS80S1000000_29 aLambdaS80S1000000_29, Object obj) {
        MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = (MomentPageEnterParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
        MomentPageEnterParamsBuilder.setEnterType("camera");
        MomentPageEnterParamsBuilder.setEnterFrom(aLambdaS80S1000000_29.s0);
        MomentPageEnterParamsBuilder.setPreviousPage(aLambdaS80S1000000_29.s0);
        MomentPageEnterParamsBuilder.setClickEntryTimeStamp(System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS80S1000000_29 aLambdaS80S1000000_29, Object obj) {
        MediaListState setState = (MediaListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.previewOn, setState.stateEvent, setState.navigationEvent, setState.selectCountEvent, setState.showStatus, setState.albumDeleted, setState.exitManageMode, aLambdaS80S1000000_29.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS80S1000000_29 aLambdaS80S1000000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("extra_info", aLambdaS80S1000000_29.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS80S1000000_29 aLambdaS80S1000000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("extra_info", aLambdaS80S1000000_29.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS80S1000000_29 aLambdaS80S1000000_29, Object obj) {
        C1396220mKP setState = (C1396220mKP) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396220mKP.LIZ(setState, null, null, null, aLambdaS80S1000000_29.s0, null, 0, 0, null, null, false, false, null, 32759);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS80S1000000_29 r2, java.lang.Object r3) {
        /*
            X.1Ao1 r3 = (X.C2194581Ao1) r3
            boolean r0 = r3 instanceof X.C2194521Anv
            if (r0 == 0) goto L1f
            r0 = r3
            X.1Anv r0 = (X.C2194521Anv) r0
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r0.LIZ
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.musicdsp.MDMusic r0 = r0.getMusic()
            if (r0 == 0) goto L37
            java.lang.String r1 = r0.getMid()
        L17:
            java.lang.String r0 = r2.s0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2f
        L1f:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource
            if (r0 == 0) goto L35
            java.lang.String r1 = r3.getId()
            java.lang.String r0 = r2.s0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L35
        L2f:
            r0 = 1
        L30:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L35:
            r0 = 0
            goto L30
        L37:
            r1 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS80S1000000_29.invoke$4(kotlin.jvm.internal.ALambdaS80S1000000_29, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS80S1000000_29 aLambdaS80S1000000_29, Object obj) {
        C1369910ldy buildInfiniFilterData = (C1369910ldy) obj;
        Intrinsics.checkNotNullParameter(buildInfiniFilterData, "$this$buildInfiniFilterData");
        List<FilterModel> list = buildInfiniFilterData.LIZIZ;
        String str = aLambdaS80S1000000_29.s0;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((FilterModel) next).getSlotId(), str)) {
                if (next != null) {
                    buildInfiniFilterData.LIZIZ.remove(next);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS80S1000000_29 aLambdaS80S1000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(new C1371800lh1(aLambdaS80S1000000_29.s0)), null, null, false, false, 0, 33030143);
    }
}
