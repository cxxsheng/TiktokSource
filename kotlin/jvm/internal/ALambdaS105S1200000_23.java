package kotlin.jvm.internal;

import X.C547560LSt;
import X.C990350blm;
import X.C994220bs1;
import X.C995440btz;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.TextView;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.NearbyDiamondCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.DiamondCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class ALambdaS105S1200000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS105S1200000_23 aLambdaS105S1200000_23, Object obj) {
        final Map bitmaps = (Map) obj;
        Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
        final TextView textView = (TextView) aLambdaS105S1200000_23.l2;
        final Context context = (Context) aLambdaS105S1200000_23.l1;
        final String str = aLambdaS105S1200000_23.s0;
        TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0c46
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1001700c45 c1001700c45 = C1001700c45.LIZ;
                    Context context2 = context;
                    String str2 = str;
                    TextView textView2 = textView;
                    Map<String, Bitmap> map = bitmaps;
                    c1001700c45.getClass();
                    C1001700c45.LIZIZ(context2, str2, textView2, map);
                } catch (Exception unused) {
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS105S1200000_23 aLambdaS105S1200000_23, Object obj) {
        DiamondCache diamondCache = (DiamondCache) obj;
        if (((LinkedHashMap) ((NearbyDiamondCacheManager) aLambdaS105S1200000_23.l2).LIZJ).get(aLambdaS105S1200000_23.s0) == null) {
            ((NearbyDiamondCacheManager) aLambdaS105S1200000_23.l2).LIZLLL((C990350blm) aLambdaS105S1200000_23.l1, diamondCache);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS105S1200000_23 aLambdaS105S1200000_23, Object obj) {
        Integer style;
        Integer numValueOf;
        NearbyHalfScreenStruct halfScreen;
        NearbyHalfScreenStruct halfScreen2;
        NearbyHalfScreenStruct halfScreen3;
        C995440btz build = (C995440btz) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZIZ = 1;
        NearbyBottomDialogStruct nearbyBottomDialogStruct = (NearbyBottomDialogStruct) aLambdaS105S1200000_23.l2;
        Boolean boolValueOf = null;
        if (nearbyBottomDialogStruct != null && (halfScreen3 = nearbyBottomDialogStruct.getHalfScreen()) != null) {
            style = halfScreen3.getStyle();
        } else {
            style = null;
        }
        build.LIZJ = C547560LSt.LIZIZ(0, style);
        String str = aLambdaS105S1200000_23.s0;
        if (str == null) {
            str = "";
        }
        build.LIZLLL = str;
        NearbyBottomDialogStruct nearbyBottomDialogStruct2 = ((C994220bs1) aLambdaS105S1200000_23.l1).LJFF;
        if (nearbyBottomDialogStruct2 != null && (halfScreen2 = nearbyBottomDialogStruct2.getHalfScreen()) != null) {
            numValueOf = Integer.valueOf(halfScreen2.getDataFrom());
        } else {
            numValueOf = null;
        }
        build.LJ = numValueOf;
        NearbyBottomDialogStruct nearbyBottomDialogStruct3 = ((C994220bs1) aLambdaS105S1200000_23.l1).LJFF;
        if (nearbyBottomDialogStruct3 != null && (halfScreen = nearbyBottomDialogStruct3.getHalfScreen()) != null) {
            boolValueOf = Boolean.valueOf(halfScreen.isColdStart());
        }
        build.LJFF = Boolean.valueOf(C547560LSt.LIZLLL(boolValueOf, false));
        build.LJI = Boolean.valueOf(((C994220bs1) aLambdaS105S1200000_23.l1).LJIIIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S1200000_23(NearbyDiamondCacheManager nearbyDiamondCacheManager, String str, C990350blm c990350blm, int i) {
        super(1);
        this.$t = i;
        this.l2 = nearbyDiamondCacheManager;
        this.s0 = str;
        this.l1 = c990350blm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S1200000_23(NearbyBottomDialogStruct nearbyBottomDialogStruct, String str, C994220bs1 c994220bs1, int i) {
        super(1);
        this.$t = i;
        this.l2 = nearbyBottomDialogStruct;
        this.s0 = str;
        this.l1 = c994220bs1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S1200000_23(TextView textView, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = textView;
        this.l1 = context;
        this.s0 = str;
    }
}
