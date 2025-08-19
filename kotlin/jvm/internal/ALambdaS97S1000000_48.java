package kotlin.jvm.internal;

import X.C1D04;
import X.C1D0C;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStatusState;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS97S1000000_48 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S1000000_48(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS97S1000000_48 aLambdaS97S1000000_48, Object obj) {
        ICastService iCastService = CastDataHelper.LIZ;
        String str = aLambdaS97S1000000_48.s0;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        CastDataHelper.LJFF = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS97S1000000_48 aLambdaS97S1000000_48, Object obj) {
        CastSettingHelper.LIZ.put(aLambdaS97S1000000_48.s0, (String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS97S1000000_48 aLambdaS97S1000000_48, Object obj) {
        CastSettingHelper.LIZ.put(aLambdaS97S1000000_48.s0, (String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS97S1000000_48 aLambdaS97S1000000_48, Object obj) {
        LiveStatusState setState = (LiveStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new LiveStatusState(LiveStatus.PAID_LIVE, null, aLambdaS97S1000000_48.s0, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS97S1000000_48 aLambdaS97S1000000_48, Object obj) {
        EventJsonBuilder builder = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.addValuePair("risk_type", (Integer) 1);
        String str = aLambdaS97S1000000_48.s0;
        if (str != null) {
            builder.addValuePair("click_position", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS97S1000000_48 aLambdaS97S1000000_48, Object obj) {
        C1D0C it = (C1D0C) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1D04 c1d04 = it.LIZJ;
        boolean z = true;
        if (c1d04 == null || !Intrinsics.areEqual(c1d04.LIZ, aLambdaS97S1000000_48.s0)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS97S1000000_48 aLambdaS97S1000000_48, Object obj) {
        C1D04 it = (C1D04) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZ, aLambdaS97S1000000_48.s0));
    }
}
