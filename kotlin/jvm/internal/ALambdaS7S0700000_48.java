package kotlin.jvm.internal;

import X.InterfaceC19288210Rh;
import X.InterfaceC19501011Bd;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.profile.model.MediaMixList;
import com.ss.android.ugc.aweme.profile.model.MediaPlayletList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabMixComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabSeriesComponent;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public class ALambdaS7S0700000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0700000_48 aLambdaS7S0700000_48, Object obj) {
        boolean z;
        InterfaceC19501011Bd interfaceC19501011Bd;
        Integer num;
        DmtStatusView dmtStatusView;
        Triple triple = (Triple) obj;
        Intrinsics.checkNotNullParameter(triple, "<destruct>");
        MediaMixList mediaMixList = (MediaMixList) triple.getFirst();
        MediaPlayletList mediaPlayletList = (MediaPlayletList) triple.getSecond();
        MediaPlayletList mediaPlayletList2 = (MediaPlayletList) triple.getThird();
        InterfaceC19501011Bd interfaceC19501011Bd2 = (InterfaceC19501011Bd) ((PostTabMixComponent) aLambdaS7S0700000_48.l6).LIZJ(InterfaceC19501011Bd.class);
        if (interfaceC19501011Bd2 != null) {
            interfaceC19501011Bd2.Qy0();
        }
        PostAwemeAdapter postAwemeAdapter = (PostAwemeAdapter) ((Ref.ObjectRef) aLambdaS7S0700000_48.l1).element;
        if (postAwemeAdapter != null) {
            postAwemeAdapter.n(mediaMixList, mediaPlayletList, mediaPlayletList2, (User) ((Ref.ObjectRef) aLambdaS7S0700000_48.l3).element);
        }
        PostAwemeAdapter postAwemeAdapter2 = (PostAwemeAdapter) ((Ref.ObjectRef) aLambdaS7S0700000_48.l1).element;
        if (postAwemeAdapter2 != null && postAwemeAdapter2.LLZ() && (((num = (Integer) ((Ref.ObjectRef) aLambdaS7S0700000_48.l0).element) == null || num.intValue() != -1) && (dmtStatusView = (DmtStatusView) ((Ref.ObjectRef) aLambdaS7S0700000_48.l2).element) != null)) {
            dmtStatusView.reset(true);
        }
        if (((Ref.BooleanRef) aLambdaS7S0700000_48.l4).element && (interfaceC19501011Bd = (InterfaceC19501011Bd) ((PostTabMixComponent) aLambdaS7S0700000_48.l6).LIZJ(InterfaceC19501011Bd.class)) != null) {
            interfaceC19501011Bd.Xh();
        }
        InterfaceC19288210Rh interfaceC19288210Rh = (InterfaceC19288210Rh) ((Ref.ObjectRef) aLambdaS7S0700000_48.l5).element;
        if (interfaceC19288210Rh != null) {
            PostAwemeAdapter postAwemeAdapter3 = (PostAwemeAdapter) ((Ref.ObjectRef) aLambdaS7S0700000_48.l1).element;
            if (postAwemeAdapter3 != null && postAwemeAdapter3.LLZZJLIL()) {
                z = true;
            } else {
                z = false;
            }
            interfaceC19288210Rh.LJ(0, 4, true ^ z);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS7S0700000_48 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S0700000_48.invoke$1(kotlin.jvm.internal.ALambdaS7S0700000_48, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S0700000_48(PostTabMixComponent postTabMixComponent, PostTabMixComponent postTabMixComponent2, Ref.ObjectRef<PostAwemeAdapter> objectRef, Ref.ObjectRef<User> objectRef2, Ref.ObjectRef<Integer> objectRef3, Ref.ObjectRef<DmtStatusView> objectRef4, Ref.BooleanRef booleanRef, Ref.ObjectRef<InterfaceC19288210Rh> objectRef5) {
        super(1);
        this.$t = objectRef5;
        this.l6 = postTabMixComponent;
        this.l1 = postTabMixComponent2;
        this.l3 = objectRef;
        this.l0 = objectRef2;
        this.l2 = objectRef3;
        this.l4 = objectRef4;
        this.l5 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S0700000_48(PostTabSeriesComponent postTabSeriesComponent, PostTabSeriesComponent postTabSeriesComponent2, Ref.ObjectRef<PostAwemeAdapter> objectRef, Boolean bool, Ref.BooleanRef booleanRef, Ref.ObjectRef<Object> objectRef2, Ref.ObjectRef<DmtStatusView> objectRef3, Ref.ObjectRef<InterfaceC19288210Rh> objectRef4) {
        super(1);
        this.$t = objectRef4;
        this.l6 = postTabSeriesComponent;
        this.l2 = postTabSeriesComponent2;
        this.l0 = objectRef;
        this.l4 = bool;
        this.l1 = booleanRef;
        this.l3 = objectRef2;
        this.l5 = objectRef3;
    }
}
