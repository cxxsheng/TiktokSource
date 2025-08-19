package kotlin.jvm.internal;

import X.C1823570xRg;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.ss.android.ugc.aweme.im.sdk.relations.TopOnlineUserListController;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.message2.onlinelist.OnlineListMonitor;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes31.dex */
public class ALambdaS25S1101000_36 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S1101000_36 aLambdaS25S1101000_36, Object obj) {
        Boolean boolValueOf;
        if (((Boolean) obj).booleanValue()) {
            C1823570xRg value = ((XrCollectDeviceManager) aLambdaS25S1101000_36.l1).LJI.getValue();
            if (value != null) {
                boolValueOf = Boolean.valueOf(value.LIZ);
            } else {
                boolValueOf = null;
            }
            ((XrCollectDeviceManager) aLambdaS25S1101000_36.l1).LJI.setValue(new C1823570xRg(aLambdaS25S1101000_36.i2, boolValueOf, aLambdaS25S1101000_36.s0, true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S1101000_36 aLambdaS25S1101000_36, Object obj) {
        Boolean boolValueOf;
        if (((Boolean) obj).booleanValue()) {
            C1823570xRg value = ((XrCollectDeviceManager) aLambdaS25S1101000_36.l1).LIZLLL.getValue();
            if (value != null) {
                boolValueOf = Boolean.valueOf(value.LIZ);
            } else {
                boolValueOf = null;
            }
            ((XrCollectDeviceManager) aLambdaS25S1101000_36.l1).LIZLLL.setValue(new C1823570xRg(aLambdaS25S1101000_36.i2, boolValueOf, aLambdaS25S1101000_36.s0, true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S1101000_36 aLambdaS25S1101000_36, Object obj) {
        String str;
        List list = (List) obj;
        String str2 = aLambdaS25S1101000_36.s0;
        if (str2 != null && StringsKt__StringsJVMKt.startsWith$default(str2, "request-", false, 2, null)) {
            OnlineListMonitor.LIZ(1, aLambdaS25S1101000_36.s0);
        }
        TopOnlineUserListController topOnlineUserListController = (TopOnlineUserListController) aLambdaS25S1101000_36.l1;
        Intrinsics.checkNotNull(list);
        TopOnlineUserListController topOnlineUserListController2 = (TopOnlineUserListController) aLambdaS25S1101000_36.l1;
        String str3 = aLambdaS25S1101000_36.s0;
        topOnlineUserListController2.getClass();
        switch (str3.hashCode()) {
            case -1471312687:
                str = "close_virtual_entrance";
                break;
            case -994904728:
                str = "onUserActiveStatusChangeEvent";
                break;
            case 96911958:
                str = "onChallengeClickEvent";
                break;
            case 434049351:
                str = "close_friends_action";
                break;
            default:
                topOnlineUserListController.getClass();
                throw null;
        }
        str3.equals(str);
        topOnlineUserListController.getClass();
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS25S1101000_36 aLambdaS25S1101000_36, Object obj) {
        List<BaseInfo> list = (List) obj;
        String str = aLambdaS25S1101000_36.s0;
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "request-", false, 2, null)) {
            OnlineListMonitor.LIZ(1, aLambdaS25S1101000_36.s0);
        }
        TopOnlineLogic topOnlineLogic = (TopOnlineLogic) aLambdaS25S1101000_36.l1;
        Intrinsics.checkNotNull(list);
        topOnlineLogic.postStateToRefreshList(list, ((TopOnlineLogic) aLambdaS25S1101000_36.l1).enableForceScrollToTop(aLambdaS25S1101000_36.s0), aLambdaS25S1101000_36.i2, aLambdaS25S1101000_36.s0, false);
        if (Intrinsics.areEqual(aLambdaS25S1101000_36.s0, "fake_data_action")) {
            TopOnlineLogic.Companion.getClass();
            TopOnlineLogic.isRefreshScrollToTop = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1101000_36(XrCollectDeviceManager xrCollectDeviceManager, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = xrCollectDeviceManager;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1101000_36(String str, TopOnlineLogic topOnlineLogic, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = topOnlineLogic;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1101000_36(String str, TopOnlineUserListController topOnlineUserListController, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = topOnlineUserListController;
        this.i2 = i;
    }
}
