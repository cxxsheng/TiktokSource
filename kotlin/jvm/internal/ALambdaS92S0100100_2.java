package kotlin.jvm.internal;

import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1485280oe3;
import android.util.Base64;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;

/* loaded from: classes23.dex */
public class ALambdaS92S0100100_2 extends Lambda implements Function2 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0100100_2(long j, Double d, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS92S0100100_2 aLambdaS92S0100100_2, Object obj, Object obj2) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ((Number) obj).intValue();
        String imgUri = (String) obj2;
        Intrinsics.checkNotNullParameter(imgUri, "imgUri");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, "porn");
        map.put("duration", String.valueOf(aLambdaS92S0100100_2.j1));
        map.put("score", ((Double) aLambdaS92S0100100_2.l0).toString());
        byte[] bytes = imgUri.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        map.put("uri", Base64.encodeToString(bytes, 2));
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_image_report", map, Room.class, C274780Aj3.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS92S0100100_2 aLambdaS92S0100100_2, Object obj, Object obj2) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ((Number) obj).intValue();
        Throwable error = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(error, "error");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, "porn");
        map.put("duration", String.valueOf(aLambdaS92S0100100_2.j1));
        map.put("score", ((Double) aLambdaS92S0100100_2.l0).toString());
        map.put("error", String.valueOf(error.getMessage()));
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_image_report", map, Room.class, C274780Aj3.class);
        return Unit.INSTANCE;
    }
}
