package kotlin.jvm.internal;

import X.C1458420nwj;
import X.C1458430nwk;
import X.C941030aUE;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGamePromoteView;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS23S1101000_30 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS23S1101000_30 aLambdaS23S1101000_30, Object obj) throws JSONException {
        JSONObject extra = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(extra, "$this$extra");
        if (aLambdaS23S1101000_30.i2 == 1) {
            extra.put("error_code", (Integer) aLambdaS23S1101000_30.l1);
            extra.put("error_msg", aLambdaS23S1101000_30.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS23S1101000_30 aLambdaS23S1101000_30, Object obj) throws JSONException {
        JSONObject extra = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(extra, "$this$extra");
        if (aLambdaS23S1101000_30.i2 == 1) {
            extra.put("error_code", (Integer) aLambdaS23S1101000_30.l1);
            extra.put("error_msg", aLambdaS23S1101000_30.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S1101000_30 aLambdaS23S1101000_30, Object obj) throws JSONException {
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJ(aLambdaS23S1101000_30.i2);
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS23S1101000_30.l1;
        liveGamePromoteView.u = false;
        liveGamePromoteView.setItemIntroducing(aLambdaS23S1101000_30.i2);
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).setGamePromoteStorage(System.currentTimeMillis());
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJFF(aLambdaS23S1101000_30.i2, true);
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJI(((C941030aUE) obj).statusCode, aLambdaS23S1101000_30.s0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S1101000_30 aLambdaS23S1101000_30, Object obj) throws JSONException {
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJ(aLambdaS23S1101000_30.i2);
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS23S1101000_30.l1;
        liveGamePromoteView.u = false;
        liveGamePromoteView.setItemIntroducing(aLambdaS23S1101000_30.i2);
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).setGamePromoteStorage(System.currentTimeMillis());
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJFF(aLambdaS23S1101000_30.i2, true);
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJI(((C941030aUE) obj).statusCode, aLambdaS23S1101000_30.s0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S1101000_30 aLambdaS23S1101000_30, Object obj) throws JSONException {
        C941030aUE c941030aUE = (C941030aUE) obj;
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJ(aLambdaS23S1101000_30.i2);
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS23S1101000_30.l1;
        liveGamePromoteView.u = false;
        ArrayList<C1458430nwk> arrayList = liveGamePromoteView.k;
        int i = aLambdaS23S1101000_30.i2;
        arrayList.set(i, C1458430nwk.LIZ(arrayList.get(i), ProfileManager.VERSION, null, 4087));
        C1458420nwj c1458420nwj = ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).l;
        if (c1458420nwj != null) {
            c1458420nwj.notifyDataSetChanged();
        }
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJFF(aLambdaS23S1101000_30.i2, false);
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJI(c941030aUE.statusCode, aLambdaS23S1101000_30.s0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S1101000_30 aLambdaS23S1101000_30, Object obj) throws JSONException {
        C941030aUE c941030aUE = (C941030aUE) obj;
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJ(aLambdaS23S1101000_30.i2);
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS23S1101000_30.l1;
        liveGamePromoteView.u = false;
        ArrayList<C1458430nwk> arrayList = liveGamePromoteView.k;
        int i = aLambdaS23S1101000_30.i2;
        arrayList.set(i, C1458430nwk.LIZ(arrayList.get(i), ProfileManager.VERSION, null, 4087));
        C1458420nwj c1458420nwj = ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).l;
        if (c1458420nwj != null) {
            c1458420nwj.notifyDataSetChanged();
        }
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJFF(aLambdaS23S1101000_30.i2, false);
        ((LiveGamePromoteView) aLambdaS23S1101000_30.l1).LJI(c941030aUE.statusCode, aLambdaS23S1101000_30.s0, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1101000_30(LiveGamePromoteView liveGamePromoteView, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = liveGamePromoteView;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1101000_30(int i, Integer num, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = num;
        this.s0 = str;
    }
}
