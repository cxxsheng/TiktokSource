package kotlin.jvm.internal;

import X.C1372560liF;
import X.C1771900w6L;
import X.C730400SeB;
import X.C940680aTf;
import X.C942780aX3;
import X.InterfaceC1771070w50;
import X.InterfaceC940690aTg;
import com.ss.android.ugc.aweme.services.camera.CanvasBgMode;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.closefriends.camera.MomentCameraFragment;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS116S1200000_35 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS116S1200000_35 aLambdaS116S1200000_35, Object obj) {
        MomentShootInfo shootInfo = (MomentShootInfo) obj;
        Intrinsics.checkNotNullParameter(shootInfo, "shootInfo");
        if (((MomentCameraFragment) aLambdaS116S1200000_35.l2).isAdded() && ((MomentCameraFragment) aLambdaS116S1200000_35.l2).getContext() != null) {
            MomentCameraFragment.AV((MomentCameraFragment) aLambdaS116S1200000_35.l2, 3, 0, 4);
            InterfaceC1771070w50 interfaceC1771070w50 = ((MomentCameraFragment) aLambdaS116S1200000_35.l2).l;
            if (interfaceC1771070w50 != null) {
                interfaceC1771070w50.LJI(false, shootInfo);
            }
            C730400SeB c730400SeB = (C730400SeB) aLambdaS116S1200000_35.l1;
            c730400SeB.LJIIIZ = true;
            c730400SeB.LJIIIIZZ = aLambdaS116S1200000_35.s0;
            C1372560liF c1372560liF = ((MomentCameraFragment) aLambdaS116S1200000_35.l2).n;
            if (c1372560liF != null) {
                c1372560liF.a.LIZJ(c730400SeB);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS116S1200000_35 aLambdaS116S1200000_35, Object obj) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        String str;
        MomentShootInfo shootInfo = (MomentShootInfo) obj;
        Intrinsics.checkNotNullParameter(shootInfo, "shootInfo");
        InterfaceC1771070w50 interfaceC1771070w50 = ((MomentCameraFragment) aLambdaS116S1200000_35.l2).l;
        if (interfaceC1771070w50 != null) {
            interfaceC1771070w50.LJI(false, shootInfo);
        }
        ((Function1) aLambdaS116S1200000_35.l1).invoke(aLambdaS116S1200000_35.s0);
        MomentPublishViewModel momentPublishViewModelVV = ((MomentCameraFragment) aLambdaS116S1200000_35.l2).vV();
        if (momentPublishViewModelVV != null) {
            CanvasBgResManager canvasBgResManager = CanvasBgResManager.a;
            if (CanvasBgResManager.LIZ() && (copyOnWriteArrayList = CanvasBgResManager.b) != null) {
                int size = copyOnWriteArrayList.size();
                if (momentPublishViewModelVV.n == CanvasBgMode.TEXT) {
                    str = (String) CollectionsKt___CollectionsKt.getOrNull(MomentPublishViewModel.r, momentPublishViewModelVV.f13779m % size);
                } else {
                    str = (String) CollectionsKt___CollectionsKt.getOrNull(MomentPublishViewModel.q, momentPublishViewModelVV.f13779m % size);
                }
                if (str != null) {
                    String frame = ((MomentCameraFragment) aLambdaS116S1200000_35.l2).wV().bl1().getMobDesc();
                    Intrinsics.checkNotNullParameter(frame, "frame");
                    C942780aX3 c942780aX3 = new C942780aX3();
                    C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
                    c942780aX3.LJ("color_type", str, c940680aTf);
                    c942780aX3.LJ("moment_type", "text", c940680aTf);
                    c942780aX3.LJ("pic_frame", frame, c940680aTf);
                    c942780aX3.LJ("shoot_way", "close_friends_moment", c940680aTf);
                    C1771900w6L.LIZ("change_backgroud_color", c942780aX3.LIZ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS116S1200000_35(MomentCameraFragment momentCameraFragment, MomentCameraFragment momentCameraFragment2, Function1<? super String, Unit> function1, String str) {
        super(1);
        this.$t = str;
        this.l2 = momentCameraFragment;
        this.l1 = momentCameraFragment2;
        this.s0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S1200000_35(MomentCameraFragment momentCameraFragment, C730400SeB c730400SeB, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = momentCameraFragment;
        this.l1 = c730400SeB;
        this.s0 = str;
    }
}
