package kotlin.jvm.internal;

import X.AbstractC1820110xM6;
import X.C1855560yHH;
import X.InterfaceC1814730xDQ;
import android.app.Dialog;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.xr.business.incoming.MultiRingManager;
import com.bytedance.android.xr.business.incoming.SingleRingManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.business.InteractState;
import com.bytedance.android.xr.fusion.business.XrGameScenePreview;
import com.bytedance.android.xr.fusion.presenter.AVCallPresenter;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block;
import com.ss.android.ugc.aweme.im.sdk.group.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS180S0101000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0101000_36(int i, XrGameScenePreview xrGameScenePreview, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = xrGameScenePreview;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0101000_36(SingleRingManager singleRingManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = singleRingManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0101000_36(RipsSessionListAdapter ripsSessionListAdapter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = ripsSessionListAdapter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS180S0101000_36(Set set, Set<String> set2, int i) {
        super(0);
        this.$t = i;
        this.l0 = set;
        this.i1 = set2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        ((RipsSessionListAdapter) aLambdaS180S0101000_36.l0).LLLLZIL(aLambdaS180S0101000_36.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        ((SessionListLogic) aLambdaS180S0101000_36.l0).autoLoadMore(aLambdaS180S0101000_36.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        ((XrGameScenePreview) aLambdaS180S0101000_36.l0).LJI(Integer.valueOf(aLambdaS180S0101000_36.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        InterfaceC1814730xDQ interfaceC1814730xDQ = ((AVCallPresenter) aLambdaS180S0101000_36.l0).i;
        if (interfaceC1814730xDQ != null) {
            interfaceC1814730xDQ.LIZ(aLambdaS180S0101000_36.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        return ((Block) aLambdaS180S0101000_36.l0).LJIIL(aLambdaS180S0101000_36.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        return ViewExtentionKt.LIZ(aLambdaS180S0101000_36.i1, (Fragment) aLambdaS180S0101000_36.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        return ((Dialog) aLambdaS180S0101000_36.l0).findViewById(aLambdaS180S0101000_36.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        C1855560yHH.LIZLLL(-1, "NetCircleGroupDataDataSource", CollectionsKt___CollectionsKt.toList((Set) aLambdaS180S0101000_36.l0), new ALambdaS49S0001000_36(aLambdaS180S0101000_36.i1, 0), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) aLambdaS180S0101000_36.l0;
        if (layoutParams != null) {
            layoutParams.width = aLambdaS180S0101000_36.i1;
            layoutParams.height = aLambdaS180S0101000_36.i1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        boolean z;
        AbstractC1820110xM6 abstractC1820110xM6 = ((MultiRingManager) aLambdaS180S0101000_36.l0).LJIJI;
        if (abstractC1820110xM6 != null) {
            abstractC1820110xM6.LJJI(aLambdaS180S0101000_36.i1);
        }
        AbstractC1820110xM6 abstractC1820110xM62 = ((MultiRingManager) aLambdaS180S0101000_36.l0).LJIJI;
        if (abstractC1820110xM62 != null) {
            if (aLambdaS180S0101000_36.i1 != InteractState.FEED_SHARE.getValue() && aLambdaS180S0101000_36.i1 != InteractState.EFFECT_GAME.getValue()) {
                z = true;
            } else {
                z = false;
            }
            abstractC1820110xM62.LJIJJLI(z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        boolean z;
        AbstractC1820110xM6 abstractC1820110xM6 = ((SingleRingManager) aLambdaS180S0101000_36.l0).LJIJJ;
        if (abstractC1820110xM6 != null) {
            abstractC1820110xM6.LJJI(aLambdaS180S0101000_36.i1);
        }
        AbstractC1820110xM6 abstractC1820110xM62 = ((SingleRingManager) aLambdaS180S0101000_36.l0).LJIJJ;
        if (abstractC1820110xM62 != null) {
            if (aLambdaS180S0101000_36.i1 != InteractState.FEED_SHARE.getValue() && aLambdaS180S0101000_36.i1 != InteractState.EFFECT_GAME.getValue()) {
                z = true;
            } else {
                z = false;
            }
            abstractC1820110xM62.LJIJJLI(z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS180S0101000_36 aLambdaS180S0101000_36) {
        String roomId;
        int i = aLambdaS180S0101000_36.i1;
        if (i == 251 || i == 250) {
            XrToast xrToast = XrToast.a;
            ServerRoom serverRoom = ((XrGameScenePreview) aLambdaS180S0101000_36.l0).LIZIZ.LIZJ;
            if (serverRoom != null) {
                roomId = serverRoom.getRoomId();
            } else {
                roomId = null;
            }
            XrToast.LIZLLL(xrToast, roomId, R.string.__res_0x7f117703, ToastType.TYPE_NORMAL, null, 8);
        }
        ((XrGameScenePreview) aLambdaS180S0101000_36.l0).LJI(Integer.valueOf(aLambdaS180S0101000_36.i1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0101000_36(AVCallPresenter aVCallPresenter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = aVCallPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0101000_36(Dialog dialog, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = dialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0101000_36(MultiRingManager multiRingManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = multiRingManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0101000_36(Fragment fragment, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = fragment;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0101000_36(LinearLayout.LayoutParams layoutParams, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = layoutParams;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS180S0101000_36(Block block, Block<T> block2, int i) {
        super(0);
        this.$t = i;
        this.l0 = block;
        this.i1 = block2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0101000_36(SessionListLogic sessionListLogic, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = sessionListLogic;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0101000_36(XrGameScenePreview xrGameScenePreview, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = xrGameScenePreview;
        this.i1 = i;
    }
}
