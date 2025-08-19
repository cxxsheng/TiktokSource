package kotlin.jvm.internal;

import X.C1710880uVv;
import X.C1848990y6g;
import X.C574430MYc;
import X.C574440MYd;
import X.C577040MdP;
import X.InterfaceC568770MCi;
import X.ViewOnTouchListenerC1728920uz1;
import android.content.Context;
import android.os.Message;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.MsgResolveOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OnlySeeOnceServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class ALambdaS14S0600000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0600000_34 aLambdaS14S0600000_34) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C1848990y6g) aLambdaS14S0600000_34.l2);
        final View view = (View) aLambdaS14S0600000_34.l4;
        final OnlySeeOnceServiceLogic onlySeeOnceServiceLogic = (OnlySeeOnceServiceLogic) aLambdaS14S0600000_34.l5;
        final Context context = (Context) aLambdaS14S0600000_34.l0;
        final ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1 = (ViewOnTouchListenerC1728920uz1) aLambdaS14S0600000_34.l3;
        final InterfaceC568770MCi interfaceC568770MCi = (InterfaceC568770MCi) aLambdaS14S0600000_34.l1;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0uhf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                onlySeeOnceServiceLogic.LJIIZILJ(context, view, viewOnTouchListenerC1728920uz1, interfaceC568770MCi);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0600000_34 aLambdaS14S0600000_34) {
        SplitDataEx splitDataExLIZ;
        T t2;
        C577040MdP c577040MdP;
        Message message = StepTaskUtil.LIZ;
        Context context = (Context) aLambdaS14S0600000_34.l5;
        com.bytedance.im.core.model.Message message2 = (com.bytedance.im.core.model.Message) aLambdaS14S0600000_34.l2;
        SessionInfo sessionInfo = (SessionInfo) aLambdaS14S0600000_34.l3;
        if (InjectionViewModelKt.LIZIZ(context, "message_resolve") == null) {
            IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
            splitDataExLIZ = ImPreloadHelper.LIZJ(message2);
            if (splitDataExLIZ == null && (splitDataExLIZ = C574440MYd.LIZJ(message2)) == null) {
                splitDataExLIZ = new C574430MYc(message2);
            }
        } else {
            splitDataExLIZ = MsgResolveOpt.LIZ(message2, null);
        }
        if ((splitDataExLIZ instanceof C577040MdP) && (c577040MdP = (C577040MdP) splitDataExLIZ) != null) {
            c577040MdP.LJI = sessionInfo;
        }
        CellInteract cellInteract = splitDataExLIZ.LJFF;
        if (cellInteract == null || (!C1710880uVv.LIZIZ() && !cellInteract.o.get())) {
            CellInteract cellInteractLJI = splitDataExLIZ.LJI((InjectionAware) aLambdaS14S0600000_34.l0);
            t2 = cellInteractLJI;
            if (cellInteractLJI == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create interact failed...msg = ");
                sb.append((com.bytedance.im.core.model.Message) aLambdaS14S0600000_34.l2);
                sb.append(", baseData = ");
                sb.append(splitDataExLIZ);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        } else {
            ((Ref.BooleanRef) aLambdaS14S0600000_34.l4).element = true;
            t2 = cellInteract;
        }
        ((Ref.ObjectRef) aLambdaS14S0600000_34.l1).element = t2;
        splitDataExLIZ.LJFF = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS14S0600000_34(Context context, Context context2, com.bytedance.im.core.model.Message message, SessionInfo sessionInfo, InjectionAware injectionAware, Ref.BooleanRef booleanRef, Ref.ObjectRef<CellInteract> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l5 = context;
        this.l2 = context2;
        this.l3 = message;
        this.l0 = sessionInfo;
        this.l4 = injectionAware;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0600000_34(C1848990y6g c1848990y6g, View view, OnlySeeOnceServiceLogic onlySeeOnceServiceLogic, Context context, ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1, InterfaceC568770MCi interfaceC568770MCi, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1848990y6g;
        this.l4 = view;
        this.l5 = onlySeeOnceServiceLogic;
        this.l0 = context;
        this.l3 = viewOnTouchListenerC1728920uz1;
        this.l1 = interfaceC568770MCi;
    }
}
