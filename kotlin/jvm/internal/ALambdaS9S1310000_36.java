package kotlin.jvm.internal;

import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.ringtone.XrRingToneLocalCenter;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.android.xrsdk.api.host.IXrFeedShareService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ALambdaS9S1310000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S1310000_36 aLambdaS9S1310000_36) {
        IXrAudioPlayerAbility audioPlayerAbility;
        if (!aLambdaS9S1310000_36.z4) {
            IXRLiveCore iXRLiveCore = (IXRLiveCore) aLambdaS9S1310000_36.l2;
            if (iXRLiveCore != null && (audioPlayerAbility = iXRLiveCore.getAudioPlayerAbility()) != null) {
                audioPlayerAbility.preloadEffect(AVNoticeManager.LIZ, AVNoticeManager.LIZIZ);
            }
        } else if (!((Ref.BooleanRef) aLambdaS9S1310000_36.l1).element) {
            int i = XrRingToneLocalCenter.LIZ;
            XrRingToneLocalCenter.LJ((RingToneInfoData) aLambdaS9S1310000_36.l3);
        }
        AVNoticeManager.LJ(AVNoticeManager.LIZ, (IXRLiveCore) aLambdaS9S1310000_36.l2, aLambdaS9S1310000_36.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S1310000_36 aLambdaS9S1310000_36) {
        boolean z;
        XrEvnModel xrEvnModel;
        IXrFeedShareService iXrFeedShareService = XrFeedShareSceneManager.f7389m;
        if (iXrFeedShareService != null) {
            String str = aLambdaS9S1310000_36.s0;
            Integer num = (Integer) aLambdaS9S1310000_36.l1;
            Integer num2 = (Integer) aLambdaS9S1310000_36.l3;
            ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36((Function0) aLambdaS9S1310000_36.l2, (Function0<Unit>) 35);
            boolean z2 = false;
            if (aLambdaS9S1310000_36.s0 != null) {
                z = true;
            } else {
                z = false;
            }
            boolean z3 = aLambdaS9S1310000_36.z4;
            XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
            if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && !xrEvnModel.isFeedShareFloatWindow()) {
                z2 = true;
            }
            iXrFeedShareService.LJIJJLI(num, num2, str, aLambdaS920S0100000_36, z, z3, z2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1310000_36(boolean z, IXRLiveCore iXRLiveCore, Ref.BooleanRef booleanRef, RingToneInfoData ringToneInfoData, String str, int i) {
        super(0);
        this.$t = i;
        this.z4 = z;
        this.l2 = iXRLiveCore;
        this.l1 = booleanRef;
        this.l3 = ringToneInfoData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S1310000_36(String str, String str2, Integer num, Integer num2, boolean z, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
        this.l3 = num;
        this.z4 = num2;
        this.l2 = z;
    }
}
