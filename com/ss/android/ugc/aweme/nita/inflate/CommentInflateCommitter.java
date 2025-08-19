package com.ss.android.ugc.aweme.nita.inflate;

import X.C0UR4;
import X.C1268490j0O;
import X.C1672450tVw;
import X.C1680320tid;
import X.C1BGI;
import X.C783360UhP;
import X.C934170aJA;
import X.InterfaceC1276650jDY;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.CommentNitaInflateConfigOpt;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.experiment.NPreCreateV2AB;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.nita.inflate.CommentInflateCommitter;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS440S0000000_27;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class CommentInflateCommitter {
    public static final TransmitHandler LIZ;
    public static InterfaceC1276650jDY LIZIZ;
    public static final Map<String, Function2<Activity, Integer, Object>> LIZJ;

    static {
        new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0dIy
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message msg) {
                Runnable runnable;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Object obj = msg.obj;
                    if ((obj instanceof Runnable) && (runnable = (Runnable) obj) != null) {
                        runnable.run();
                    }
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "CommentInflateCommitter_<clinit>_handler");
        LIZ = transmitHandler;
        LIZJ = MapsKt__MapsKt.mapOf(new Pair("page", AFLambdaS446S0000000_33.get$arr$(41)), new Pair("list", AFLambdaS446S0000000_33.get$arr$(42)), new Pair("input_bar", AFLambdaS446S0000000_33.get$arr$(43)), new Pair("item", AFLambdaS446S0000000_33.get$arr$(44)), new Pair("item_status", AFLambdaS446S0000000_33.get$arr$(45)), new Pair("bg_degrade", AFLambdaS440S0000000_27.get$arr$(7)));
    }

    public static boolean LIZJ(Activity activity) {
        if (activity.isFinishing()) {
            return true;
        }
        return activity.isDestroyed();
    }

    public static boolean LIZ(Context context, String nitaTag) {
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        if (NPreCreateV2AB.LIZIZ() && context != null) {
            if (Nita.INSTANCE.hasNitaView(nitaTag)) {
                return true;
            }
            if (Intrinsics.areEqual(nitaTag, "comment_list") || Intrinsics.areEqual(nitaTag, "comment_page")) {
                QmiHandler.removeMessages2(LIZ, context.hashCode());
                return false;
            }
            return false;
        }
        return false;
    }

    public static View LIZIZ(int i, Activity activity) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (i == R.layout.__res_0x7f0d0443) {
            str = "comment_page";
        } else if (i == R.layout.__res_0x7f0d0442) {
            str = "comment_list";
        } else if (i == R.layout.__res_0x7f0d0461) {
            str = "comment_item_first";
        } else if (i == R.layout.__res_0x7f0d0463) {
            str = "comment_item_reply";
        } else if (i == R.layout.__res_0x7f0d0465) {
            str = "comment_item_reply_button";
        } else if (i == R.layout.__res_0x7f0d0414) {
            str = "comment_list_input_bar";
        } else {
            if (i != R.layout.__res_0x7f0d0441 && i != R.layout.__res_0x7f0d0423 && i != R.layout.__res_0x7f0d0422 && i != R.layout.__res_0x7f0d048c) {
                return new View(activity);
            }
            str = "comment_item_status";
        }
        INitaView nitaView = Nita.INSTANCE.getNitaView(str);
        nitaView.getClass();
        return C1680320tid.LIZ(nitaView, i, activity, true);
    }

    public static boolean LIZLLL(final Activity activity, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (activity == null || !NPreCreateV2AB.LIZIZ()) {
            return false;
        }
        InterfaceC1276650jDY interfaceC1276650jDY = LIZIZ;
        if (interfaceC1276650jDY != null) {
            Intrinsics.checkNotNull(interfaceC1276650jDY);
            interfaceC1276650jDY.LIZLLL(activity, action);
        } else {
            C1268490j0O.LIZ.getClass();
            Object objLIZIZ = C1268490j0O.LIZIZ("CommentScenario");
            if (objLIZIZ instanceof InterfaceC1276650jDY) {
                LIZIZ = (InterfaceC1276650jDY) objLIZIZ;
            }
        }
        if (((Boolean) CommentNitaInflateConfigOpt.LIZJ.getValue()).booleanValue()) {
            List<C783360UhP> listLIZ = ((C0UR4) CommentNitaInflateConfigOpt.LIZIZ.getValue()).LIZ();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                if (((C783360UhP) obj).LJFF(activity, action)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final C783360UhP c783360UhP = (C783360UhP) it.next();
                for (Object obj2 : StringsKt__StringsKt.split$default((CharSequence) c783360UhP.LJ(), new String[]{"#"}, false, 0, 6, (Object) null)) {
                    final Function2<Activity, Integer, Object> function2 = LIZJ.get(obj2);
                    int iHash = Objects.hash(activity, obj2, Integer.valueOf(c783360UhP.LIZIZ()));
                    if (c783360UhP.LIZ() == 0) {
                        if (function2 != null) {
                            function2.invoke(activity, Integer.valueOf(c783360UhP.LIZJ()));
                        }
                    } else if (c783360UhP.LIZ() > 0) {
                        TransmitHandler transmitHandler = LIZ;
                        QmiHandler.removeMessages2(transmitHandler, iHash);
                        transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(iHash, new Runnable() { // from class: X.0JZE
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function2<Activity, Integer, Object> function22 = function2;
                                if (function22 != null) {
                                    function22.invoke(activity, Integer.valueOf(c783360UhP.LIZJ()));
                                }
                            }
                        }), c783360UhP.LIZ());
                    }
                }
            }
            return true;
        }
        int iHashCode = action.hashCode();
        long j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        if (iHashCode != -653577653) {
            if (iHashCode != 3202370) {
                if (iHashCode == 94750088 && action.equals("click")) {
                    if (!LIZJ(activity)) {
                        Nita.INSTANCE.getClass();
                        if (Nita.LIZIZ("comment_list", R.layout.__res_0x7f0d0442, activity) <= 0) {
                            TransmitHandler transmitHandler2 = LIZ;
                            QmiHandler.removeMessages2(transmitHandler2, activity.hashCode());
                            QmiHandler.removeMessages2(transmitHandler2, 1);
                            C1672450tVw c1672450tVw = new C1672450tVw("comment_list", C1BGI.LIZ(C934170aJA.LIZ), NitaSchdulerType.AT_ONCE);
                            c1672450tVw.b = activity;
                            c1672450tVw.c = 1;
                            c1672450tVw.LIZIZ(R.layout.__res_0x7f0d0442);
                            c1672450tVw.LIZ();
                        }
                    }
                    if (!LIZJ(activity)) {
                        Nita.INSTANCE.getClass();
                        if (Nita.LIZIZ("comment_list_input_bar", R.layout.__res_0x7f0d0414, activity) <= 0) {
                            TransmitHandler transmitHandler3 = LIZ;
                            QmiHandler.removeMessages2(transmitHandler3, activity.hashCode());
                            QmiHandler.removeMessages2(transmitHandler3, 1);
                            C1672450tVw c1672450tVw2 = new C1672450tVw("comment_list_input_bar", C1BGI.LIZ(C934170aJA.LIZ), NitaSchdulerType.AT_ONCE);
                            c1672450tVw2.b = activity;
                            c1672450tVw2.c = 1;
                            c1672450tVw2.LIZIZ(R.layout.__res_0x7f0d0414);
                            c1672450tVw2.LIZ();
                        }
                    }
                }
            } else if (action.equals("hide") && !LIZJ(activity)) {
                Nita.INSTANCE.getClass();
                final int iLIZIZ = Nita.LIZIZ("comment_item_first", R.layout.__res_0x7f0d0461, activity);
                if (iLIZIZ < 5) {
                    Runnable runnable = new Runnable() { // from class: X.0tVm
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ boolean a = true;
                        public final /* synthetic */ boolean c = true;
                        public final /* synthetic */ int d = 5;
                        public final /* synthetic */ int f = R.layout.__res_0x7f0d0461;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (this.a) {
                                Activity activity2 = activity;
                                if (activity2 != null && !CommentInflateCommitter.LIZJ(activity2)) {
                                    if (this.c && iLIZIZ >= this.d) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                            Nita nita = Nita.INSTANCE;
                            NitaViewFactory nitaViewFactoryLIZ = C1BGI.LIZ(C1300930jqi.LIZ);
                            NitaSchdulerType nitaSchdulerType = NitaSchdulerType.IDEL;
                            nita.getClass();
                            C1672450tVw c1672450tVw3 = new C1672450tVw("comment_item_first", nitaViewFactoryLIZ, nitaSchdulerType);
                            c1672450tVw3.b = activity;
                            c1672450tVw3.c = this.d - iLIZIZ;
                            c1672450tVw3.LIZIZ(this.f);
                            c1672450tVw3.LIZ();
                        }
                    };
                    if (!(activity instanceof IMainActivity)) {
                        j = 6000;
                    }
                    TransmitHandler transmitHandler4 = LIZ;
                    QmiHandler.removeMessages2(transmitHandler4, 1);
                    transmitHandler4.sendMessageDelayed(transmitHandler4.obtainMessage(1, runnable), j);
                    return true;
                }
            }
        } else if (action.equals("page_selected") && !LIZJ(activity)) {
            Runnable runnable2 = new Runnable() { // from class: X.0tVn
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean a = true;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity2;
                    if (this.a && ((activity2 = activity) == null || CommentInflateCommitter.LIZJ(activity2))) {
                        return;
                    }
                    Nita nita = Nita.INSTANCE;
                    C1300930jqi c1300930jqi = C1300930jqi.LIZ;
                    NitaSchdulerType nitaSchdulerType = NitaSchdulerType.IDEL;
                    nita.getClass();
                    C1672450tVw c1672450tVw3 = new C1672450tVw("comment_page", c1300930jqi, nitaSchdulerType);
                    c1672450tVw3.b = activity;
                    c1672450tVw3.c = 1;
                    c1672450tVw3.LIZIZ(R.layout.__res_0x7f0d0443);
                    c1672450tVw3.LIZ();
                    C934170aJA c934170aJA = C934170aJA.LIZ;
                    C1672450tVw c1672450tVw4 = new C1672450tVw("comment_list", C1BGI.LIZ(c934170aJA), nitaSchdulerType);
                    c1672450tVw4.b = activity;
                    c1672450tVw4.c = 1;
                    c1672450tVw4.LIZIZ(R.layout.__res_0x7f0d0442);
                    c1672450tVw4.LIZ();
                    C1672450tVw c1672450tVw5 = new C1672450tVw("comment_list_input_bar", C1BGI.LIZ(c934170aJA), nitaSchdulerType);
                    c1672450tVw5.b = activity;
                    c1672450tVw5.c = 1;
                    c1672450tVw5.LIZIZ(R.layout.__res_0x7f0d0414);
                    c1672450tVw5.LIZ();
                    if (CommentListQualityOptExp.LIZJ() && !nita.hasNitaView("comment_item_status")) {
                        C1672450tVw c1672450tVw6 = new C1672450tVw("comment_item_status", c1300930jqi, NitaSchdulerType.AT_ONCE);
                        c1672450tVw6.b = activity;
                        c1672450tVw6.c = 1;
                        c1672450tVw6.LIZIZ(R.layout.__res_0x7f0d0441);
                        c1672450tVw6.LIZIZ(R.layout.__res_0x7f0d048c);
                        c1672450tVw6.LIZ();
                    }
                }
            };
            if (!(activity instanceof IMainActivity)) {
                j = 6000;
            }
            TransmitHandler transmitHandler5 = LIZ;
            QmiHandler.removeMessages2(transmitHandler5, activity.hashCode());
            transmitHandler5.sendMessageDelayed(transmitHandler5.obtainMessage(activity.hashCode(), runnable2), j);
            return true;
        }
        return true;
    }
}
