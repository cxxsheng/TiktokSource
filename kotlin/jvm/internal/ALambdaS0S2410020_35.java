package kotlin.jvm.internal;

import android.graphics.Bitmap;
import com.bytedance.bdp.app.miniapp.anniex.component.map.BdpLynxMap;
import com.bytedance.bdp.app.miniapp.anniex.component.map.LynxMap;
import com.bytedance.bdp.service.plug.map.model.BdpGroundOverlayOptions;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.service.plug.map.model.BdpLatLngBounds;
import com.bytedance.bdp.service.plug.map.model.BdpMap;
import com.lynx.react.bridge.Callback;
import com.tt.miniapp.component.nativeview.map.MapUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS0S2410020_35 extends Lambda implements Function0 {
    public final int $t;
    public double d7;
    public double d8;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public boolean z6;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2410020_35 aLambdaS0S2410020_35) {
        LynxMap lynxMap = ((BdpLynxMap) aLambdaS0S2410020_35.l5).lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        BdpMap mapContext = lynxMap.getMapContext();
        Bitmap miniAppImagePath = MapUtil.parseMiniAppImagePath(((BdpLynxMap) aLambdaS0S2410020_35.l5).bdpAppContext, aLambdaS0S2410020_35.s1, null, 0, 0);
        if (miniAppImagePath == null) {
            ((Callback) aLambdaS0S2410020_35.l2).invoke(1, "src is invalid");
        } else {
            String id = aLambdaS0S2410020_35.s0;
            Intrinsics.checkNotNullExpressionValue(id, "id");
            BdpGroundOverlayOptions.Builder builder = new BdpGroundOverlayOptions.Builder(id, miniAppImagePath, new BdpLatLngBounds((BdpLatLng) aLambdaS0S2410020_35.l4, (BdpLatLng) aLambdaS0S2410020_35.l3), true, 1.0d, 1.0d);
            builder.visible(aLambdaS0S2410020_35.z6);
            builder.zIndex(aLambdaS0S2410020_35.d8);
            builder.opacity(aLambdaS0S2410020_35.d7);
            if (mapContext.addGroundOverlay(builder.build())) {
                ((Callback) aLambdaS0S2410020_35.l2).invoke(0);
            } else {
                ((Callback) aLambdaS0S2410020_35.l2).invoke(1, "already have ground overlay");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2410020_35 aLambdaS0S2410020_35) {
        LynxMap lynxMap = ((BdpLynxMap) aLambdaS0S2410020_35.l5).lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        BdpMap mapContext = lynxMap.getMapContext();
        Bitmap miniAppImagePath = MapUtil.parseMiniAppImagePath(((BdpLynxMap) aLambdaS0S2410020_35.l5).bdpAppContext, aLambdaS0S2410020_35.s1, null, 0, 0);
        if (miniAppImagePath == null) {
            ((Callback) aLambdaS0S2410020_35.l2).invoke(1, "src is invalid");
        } else {
            String id = aLambdaS0S2410020_35.s0;
            Intrinsics.checkNotNullExpressionValue(id, "id");
            BdpGroundOverlayOptions.Builder builder = new BdpGroundOverlayOptions.Builder(id, miniAppImagePath, new BdpLatLngBounds((BdpLatLng) aLambdaS0S2410020_35.l4, (BdpLatLng) aLambdaS0S2410020_35.l3), true, 1.0d, 1.0d);
            builder.visible(aLambdaS0S2410020_35.z6);
            builder.zIndex(aLambdaS0S2410020_35.d8);
            builder.opacity(aLambdaS0S2410020_35.d7);
            if (mapContext.updateGroundOverlay(builder.build())) {
                ((Callback) aLambdaS0S2410020_35.l2).invoke(0);
            } else {
                ((Callback) aLambdaS0S2410020_35.l2).invoke(1, "already have ground overlay");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2410020_35(BdpLynxMap bdpLynxMap, String str, Callback callback, String str2, BdpLatLng bdpLatLng, BdpLatLng bdpLatLng2, boolean z, double d, double d2, int i) {
        super(0);
        this.$t = i;
        this.l5 = bdpLynxMap;
        this.s1 = str;
        this.l2 = callback;
        this.s0 = str2;
        this.l4 = bdpLatLng;
        this.l3 = bdpLatLng2;
        this.z6 = z;
        this.d8 = d;
        this.d7 = d2;
    }
}
