package kotlin.jvm.internal;

import X.AbstractC1860840yPn;
import X.C1821260xNx;
import X.C1857660yKf;
import X.InterfaceC1857730yKm;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.xr.fusion.view.FeedShareDisplayDelegate;
import com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ALambdaS26S0401000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S0401000_36 aLambdaS26S0401000_36) {
        if (!((FeedShareDisplayDelegate) aLambdaS26S0401000_36.l3).f.invoke().booleanValue()) {
            ((FeedShareDisplayDelegate) aLambdaS26S0401000_36.l3).LIZLLL(aLambdaS26S0401000_36.i4, false, null, null);
        }
        View view = (View) aLambdaS26S0401000_36.l1;
        ((FeedShareMemberInfoDisplayView) view).LJIJ((C1821260xNx) aLambdaS26S0401000_36.l0, new ALambdaS70S0301000_36((FeedShareDisplayDelegate) aLambdaS26S0401000_36.l3, (FeedShareDisplayDelegate) view, (View) aLambdaS26S0401000_36.i4, (int) aLambdaS26S0401000_36.l2, (Function0<Unit>) 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0401000_36 aLambdaS26S0401000_36) {
        boolean z;
        BaseSessionViewHolder baseSessionViewHolder;
        String string;
        FastMediaState.Type typeLIZ;
        BaseSessionViewHolder baseSessionViewHolder2;
        C1857660yKf c1857660yKf;
        FastMediaState fastMediaStateLJII;
        if (((List) aLambdaS26S0401000_36.l3) != null && (!r0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((Ref.ObjectRef) aLambdaS26S0401000_36.l2).element = ProfileManager.VERSION;
            IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("position", Integer.valueOf(aLambdaS26S0401000_36.i4));
            pairArr[1] = TuplesKt.to(MiPushMessage.KEY_TITLE, ((InterfaceC1857730yKm) aLambdaS26S0401000_36.l0).getTitle());
            UnreadState unreadStateLIZIZ = ((InterfaceC1857730yKm) aLambdaS26S0401000_36.l0).LIZIZ();
            if (unreadStateLIZIZ != null) {
                string = unreadStateLIZIZ.toString();
            } else {
                string = null;
            }
            pairArr[2] = TuplesKt.to("unreadState", string);
            InterfaceC1857730yKm interfaceC1857730yKm = (InterfaceC1857730yKm) aLambdaS26S0401000_36.l0;
            if ((interfaceC1857730yKm instanceof C1857660yKf) && (c1857660yKf = (C1857660yKf) interfaceC1857730yKm) != null && (fastMediaStateLJII = c1857660yKf.LJII()) != null) {
                typeLIZ = fastMediaStateLJII.LIZ();
            } else {
                typeLIZ = null;
            }
            pairArr[3] = TuplesKt.to("fastMedia", typeLIZ);
            pairArr[4] = TuplesKt.to("cid", ((InterfaceC1857730yKm) aLambdaS26S0401000_36.l0).getId());
            IMLog2.LJIIJ(iMModuleTag, "RipsSessionListAdapter_onBindViewHolder bindWithPayload", MapsKt__MapsKt.mapOf(pairArr));
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aLambdaS26S0401000_36.l1;
            if (!(viewHolder instanceof BaseSessionViewHolder) || (baseSessionViewHolder2 = (BaseSessionViewHolder) viewHolder) == null) {
                return null;
            }
            baseSessionViewHolder2.o2((InterfaceC1857730yKm) aLambdaS26S0401000_36.l0, aLambdaS26S0401000_36.i4, (List) aLambdaS26S0401000_36.l3);
            return Unit.INSTANCE;
        }
        ((Ref.ObjectRef) aLambdaS26S0401000_36.l2).element = "2";
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "RipsSessionListAdapter_onBindViewHolder bindBaseAttribute", MapsKt__MapsKt.mapOf(TuplesKt.to("position", Integer.valueOf(aLambdaS26S0401000_36.i4)), TuplesKt.to(MiPushMessage.KEY_TITLE, ((InterfaceC1857730yKm) aLambdaS26S0401000_36.l0).getTitle())));
        RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) aLambdaS26S0401000_36.l1;
        if (!(viewHolder2 instanceof BaseSessionViewHolder) || (baseSessionViewHolder = (BaseSessionViewHolder) viewHolder2) == null) {
            return null;
        }
        baseSessionViewHolder.j2((InterfaceC1857730yKm) aLambdaS26S0401000_36.l0, aLambdaS26S0401000_36.i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S0401000_36(List list, List<? extends AbstractC1860840yPn> list2, Ref.ObjectRef<String> objectRef, int i, InterfaceC1857730yKm interfaceC1857730yKm, RecyclerView.ViewHolder viewHolder) {
        super(0);
        this.$t = viewHolder;
        this.l3 = list;
        this.l2 = list2;
        this.i4 = objectRef;
        this.l0 = i;
        this.l1 = interfaceC1857730yKm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S0401000_36(FeedShareDisplayDelegate feedShareDisplayDelegate, FeedShareDisplayDelegate feedShareDisplayDelegate2, int i, View view, C1821260xNx c1821260xNx, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = feedShareDisplayDelegate;
        this.i4 = feedShareDisplayDelegate2;
        this.l1 = i;
        this.l0 = view;
        this.l2 = c1821260xNx;
    }
}
