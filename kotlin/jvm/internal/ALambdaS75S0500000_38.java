package kotlin.jvm.internal;

import X.C102Q;
import X.C1124250fFk;
import X.C1146020for;
import X.C11ET;
import X.C19354910h6;
import X.C19356410hL;
import X.C368260EPd;
import X.C780060Uc5;
import X.C781430UeI;
import X.C964570b6C;
import X.InterfaceC19356210hJ;
import X.InterfaceC2262711Dac;
import X.InterfaceC821140W2z;
import X.RunnableC19509411Ej;
import Y.ACallableS16S1000000_38;
import android.app.Activity;
import android.view.View;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.contact.permission.delegate.ContactPermissionRequestAction;
import com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideStripesHolder;
import com.ss.android.ugc.aweme.utils.permission.PermissionStateReporter;
import io.reactivex.ObservableEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public class ALambdaS75S0500000_38 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS75S0500000_38 aLambdaS75S0500000_38, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        PandaCardEntriesRichExt pandaCardEntriesRichExt = (PandaCardEntriesRichExt) aLambdaS75S0500000_38.l4;
        String strLIZIZ = ((C964570b6C) aLambdaS75S0500000_38.l0).LIZIZ();
        pandaCardEntriesRichExt.getClass();
        Task.call(new ACallableS16S1000000_38(strLIZIZ, 2), MobClickHelper.getExecutorService());
        SmartRouter.buildRoute(((View) aLambdaS75S0500000_38.l3).getContext(), (String) ((Ref.ObjectRef) aLambdaS75S0500000_38.l2).element).open();
        C368260EPd c368260EPdLIZLLL = ((C11ET) aLambdaS75S0500000_38.l1).LIZLLL();
        if (c368260EPdLIZLLL == null || !c368260EPdLIZLLL.LIZIZ()) {
            PandaCardEntriesRichExt pandaCardEntriesRichExt2 = (PandaCardEntriesRichExt) aLambdaS75S0500000_38.l4;
            pandaCardEntriesRichExt2.LJJZZIII(pandaCardEntriesRichExt2.e, false);
        }
        Function2<? super Integer, ? super C11ET, Unit> function2 = ((PandaCardEntriesRichExt) aLambdaS75S0500000_38.l4).j;
        if (function2 != null) {
            function2.invoke(6, (C11ET) aLambdaS75S0500000_38.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS75S0500000_38 aLambdaS75S0500000_38, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        PublishGuideStripesHolder publishGuideStripesHolder = (PublishGuideStripesHolder) aLambdaS75S0500000_38.l4;
        String strLIZIZ = ((C964570b6C) aLambdaS75S0500000_38.l0).LIZIZ();
        publishGuideStripesHolder.getClass();
        Task.call(new ACallableS16S1000000_38(strLIZIZ, 4), MobClickHelper.getExecutorService());
        SmartRouter.buildRoute(((View) aLambdaS75S0500000_38.l3).getContext(), (String) ((Ref.ObjectRef) aLambdaS75S0500000_38.l2).element).open();
        C368260EPd c368260EPdLIZLLL = ((C11ET) aLambdaS75S0500000_38.l1).LIZLLL();
        if (c368260EPdLIZLLL == null || !c368260EPdLIZLLL.LIZIZ()) {
            PublishGuideStripesHolder publishGuideStripesHolder2 = (PublishGuideStripesHolder) aLambdaS75S0500000_38.l4;
            View view = (View) aLambdaS75S0500000_38.l3;
            publishGuideStripesHolder2.b.G2 = false;
            TimonTransmit.android_view_View_postDelayed(view, new RunnableC19509411Ej(publishGuideStripesHolder2), 300L);
        }
        InterfaceC2262711Dac interfaceC2262711Dac = ((PublishGuideStripesHolder) aLambdaS75S0500000_38.l4).a;
        if (interfaceC2262711Dac != null) {
            interfaceC2262711Dac.eV(6, (C11ET) aLambdaS75S0500000_38.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS75S0500000_38 aLambdaS75S0500000_38, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestSystemPermission result=");
        sb.append(zBooleanValue);
        C780060Uc5.LIZ("contacts_permission_v2", StringBuilderCache.release(sb));
        C102Q.LIZ(zBooleanValue);
        if (zBooleanValue) {
            PermissionStateReporter.LIZ().LIZIZ();
            C1124250fFk.LIZ("contact_notify_auth", (C1146020for) aLambdaS75S0500000_38.l2);
        } else {
            ((InterfaceC821140W2z) C781430UeI.LIZ((Activity) aLambdaS75S0500000_38.l0, InterfaceC821140W2z.class)).LIZIZ();
            if (!ActivityCompat.shouldShowRequestPermissionRationale((Activity) aLambdaS75S0500000_38.l0, "android.permission.READ_CONTACTS")) {
                if (!zBooleanValue2 && ((C19354910h6) aLambdaS75S0500000_38.l3).LJFF) {
                    C780060Uc5.LIZ("contacts_permission_v2", "requestSystemPermission showDialog after deny");
                    Activity activity = (Activity) aLambdaS75S0500000_38.l0;
                    C1146020for c1146020for = (C1146020for) aLambdaS75S0500000_38.l2;
                    final ContactPermissionRequestAction contactPermissionRequestAction = (ContactPermissionRequestAction) aLambdaS75S0500000_38.l4;
                    final C19354910h6 c19354910h6 = (C19354910h6) aLambdaS75S0500000_38.l3;
                    C19356410hL.LIZ(activity, c1146020for, new InterfaceC19356210hJ() { // from class: X.10h8
                        @Override // X.InterfaceC19356210hJ
                        public final void onShow() {
                            contactPermissionRequestAction.LIZIZ = true;
                        }

                        @Override // X.InterfaceC19356210hJ
                        public final void LIZ() {
                            C780060Uc5.LIZ("contacts_permission_v2", "onBeforeClickGoSetting");
                            InterfaceC19355810hF interfaceC19355810hF = c19354910h6.LJIIIIZZ;
                            if (interfaceC19355810hF != null) {
                                interfaceC19355810hF.LIZIZ();
                            }
                        }

                        @Override // X.InterfaceC19356210hJ
                        public final void onDismiss() {
                            ContactPermissionRequestAction contactPermissionRequestAction2 = contactPermissionRequestAction;
                            contactPermissionRequestAction2.LIZIZ = false;
                            C780060Uc5.LIZ("contacts_permission_v2", "onFlowFinish");
                            InterfaceC19355810hF interfaceC19355810hF = contactPermissionRequestAction2.LIZ.LJIIIIZZ;
                            if (interfaceC19355810hF != null) {
                                interfaceC19355810hF.LIZ();
                            }
                        }
                    });
                }
            } else if (((C19354910h6) aLambdaS75S0500000_38.l3).LJI) {
                C780060Uc5.LIZ("contacts_permission_v2", "requestSystemPermission showToast after deny");
                C19356410hL.LIZIZ((Activity) aLambdaS75S0500000_38.l0);
            }
        }
        ((ObservableEmitter) aLambdaS75S0500000_38.l1).onNext(Boolean.valueOf(zBooleanValue));
        ((ObservableEmitter) aLambdaS75S0500000_38.l1).onComplete();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS75S0500000_38(C1146020for c1146020for, C1146020for c1146020for2, Activity activity, C19354910h6 c19354910h6, ObservableEmitter<Boolean> observableEmitter, ContactPermissionRequestAction contactPermissionRequestAction) {
        super(2);
        this.$t = contactPermissionRequestAction;
        this.l2 = c1146020for;
        this.l0 = c1146020for2;
        this.l3 = activity;
        this.l1 = c19354910h6;
        this.l4 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS75S0500000_38(PublishGuideStripesHolder publishGuideStripesHolder, PublishGuideStripesHolder publishGuideStripesHolder2, C964570b6C c964570b6C, View view, Ref.ObjectRef<String> objectRef, C11ET c11et) {
        super(2);
        this.$t = c11et;
        this.l4 = publishGuideStripesHolder;
        this.l0 = publishGuideStripesHolder2;
        this.l3 = c964570b6C;
        this.l2 = view;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS75S0500000_38(PandaCardEntriesRichExt pandaCardEntriesRichExt, PandaCardEntriesRichExt pandaCardEntriesRichExt2, C964570b6C c964570b6C, View view, Ref.ObjectRef<String> objectRef, C11ET c11et) {
        super(2);
        this.$t = c11et;
        this.l4 = pandaCardEntriesRichExt;
        this.l0 = pandaCardEntriesRichExt2;
        this.l3 = c964570b6C;
        this.l2 = view;
        this.l1 = objectRef;
    }
}
