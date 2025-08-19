package kotlin.jvm.internal;

import X.C1822620xQ9;
import X.C1823870xSA;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareEndReason;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS15S0220000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0220000_36 aLambdaS15S0220000_36) {
        C1823870xSA c1823870xSA = ((XrCallingCoreImpl) aLambdaS15S0220000_36.l1).y;
        if (c1823870xSA != null) {
            c1823870xSA.LIZLLL(aLambdaS15S0220000_36.z3, aLambdaS15S0220000_36.z2, false);
        }
        C1822620xQ9.LIZLLL(new ALambdaS867S0100000_36((Function0) aLambdaS15S0220000_36.l0, (Function0<Unit>) 61));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0220000_36 aLambdaS15S0220000_36) {
        XrSceneEnum xrSceneEnum;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
        if (iXrFeedShareEventCallback != null) {
            iXrFeedShareEventCallback.onFeedShareFragmentHide(XrFeedShareSceneManager.c, aLambdaS15S0220000_36.z2, aLambdaS15S0220000_36.z3, null);
        }
        if (((XrFeedShareEndReason) aLambdaS15S0220000_36.l0) != XrFeedShareEndReason.END_REASON_SWITCH_TO_GAME) {
            IXrFeedShareEventCallback iXrFeedShareEventCallback2 = XrFeedShareSceneManager.i;
            if (iXrFeedShareEventCallback2 != null) {
                iXrFeedShareEventCallback2.onSwitchPanel(false);
            }
            XrRoomInfo xrRoomInfo = (XrRoomInfo) aLambdaS15S0220000_36.l1;
            if (xrRoomInfo != null && (xrEvnModel2 = xrRoomInfo.LJI) != null && xrEvnModel2.isFeedShareFloatWindow()) {
                xrSceneEnum = XrSceneEnum.FEED_SHARE_FLOAT_WINDOW;
            } else {
                XrRoomInfo xrRoomInfo2 = (XrRoomInfo) aLambdaS15S0220000_36.l1;
                if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null && xrEvnModel.isFloatWindow()) {
                    xrSceneEnum = XrSceneEnum.CALLING_FLOAT_WINDOW;
                } else {
                    xrSceneEnum = XrSceneEnum.CALLING;
                }
            }
            IXrFeedShareAbility iXrFeedShareAbility = XrFeedShareSceneManager.o;
            if (iXrFeedShareAbility != null) {
                iXrFeedShareAbility.switchScene(xrSceneEnum, XrSceneEnum.INTERACT);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0220000_36(boolean z, boolean z2, XrFeedShareEndReason xrFeedShareEndReason, XrRoomInfo xrRoomInfo, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.z3 = z2;
        this.l0 = xrFeedShareEndReason;
        this.l1 = xrRoomInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S0220000_36(XrCallingCoreImpl xrCallingCoreImpl, XrCallingCoreImpl xrCallingCoreImpl2, boolean z, boolean z2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = xrCallingCoreImpl;
        this.z3 = xrCallingCoreImpl2;
        this.z2 = z;
        this.l0 = z2;
    }
}
