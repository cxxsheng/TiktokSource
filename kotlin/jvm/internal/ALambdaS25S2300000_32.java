package kotlin.jvm.internal;

import X.C1486500og1;
import X.C1615240s1f;
import X.C1626930sKW;
import X.C1627140sKr;
import X.InterfaceC1614920s19;
import X.InterfaceC1627130sKq;
import android.view.View;
import com.bytedance.android.live.core.activity.ActivityHybridMonitor$ContainerType;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ALambdaS25S2300000_32 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0sKc] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S2300000_32 aLambdaS25S2300000_32) {
        C1615240s1f c1615240s1f = ((C1626930sKW) aLambdaS25S2300000_32.l4).q;
        if (c1615240s1f != null) {
            c1615240s1f.LIZLLL("LOAD_URL_START");
        }
        final C1626930sKW c1626930sKW = (C1626930sKW) aLambdaS25S2300000_32.l4;
        final String str = aLambdaS25S2300000_32.s1;
        final String str2 = aLambdaS25S2300000_32.s0;
        final InterfaceC1627130sKq interfaceC1627130sKq = (InterfaceC1627130sKq) aLambdaS25S2300000_32.l2;
        ?? r4 = new C1486500og1() { // from class: X.0sKc
            @Override // X.C1486500og1
            public final void LIZ() {
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "CommonIconModel$loadHybridComponent$1$lynxCallback$1_onFallback");
                final C1626930sKW c1626930sKW2 = c1626930sKW;
                final String str3 = str2;
                final InterfaceC1627130sKq interfaceC1627130sKq2 = interfaceC1627130sKq;
                transmitHandler.post(new Runnable() { // from class: X.0sKj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c1626930sKW2.LJJIJL(str3, interfaceC1627130sKq2);
                        C944770aaG.LIZ(ActivityMonitor.ActivityStatusCode.SUCCESS.getCode(), Integer.valueOf(c1626930sKW2.g), String.valueOf(c1626930sKW2.u), str3);
                    }
                });
                int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
                ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType = ActivityHybridMonitor$ContainerType.LYNX;
                C1626930sKW c1626930sKW3 = c1626930sKW;
                C944770aaG.LIZIZ(code, "onFallback", activityHybridMonitor$ContainerType, GeckoXAdapter.INVALID_BUCKET_ID, c1626930sKW3.g, String.valueOf(c1626930sKW3.u), str, null, 0L);
            }

            @Override // X.C1486500og1
            public final void LJFF(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                interfaceC1627130sKq.onLoadSuccess();
                c1626930sKW.LJJJI(true);
                C1615240s1f c1615240s1f2 = c1626930sKW.q;
                if (c1615240s1f2 != null) {
                    c1615240s1f2.LIZLLL("ON_PAGE_FINISHED");
                    if (c1615240s1f2.LIZLLL == 2) {
                        c1615240s1f2.LJI();
                    }
                }
            }
        };
        if (C1627140sKr.LIZ.getValue().booleanValue()) {
            InterfaceC1614920s19 interfaceC1614920s19 = (InterfaceC1614920s19) aLambdaS25S2300000_32.l3;
            String str3 = aLambdaS25S2300000_32.s1;
            C1626930sKW c1626930sKW2 = (C1626930sKW) aLambdaS25S2300000_32.l4;
            interfaceC1614920s19.LJ(str3, c1626930sKW2.LJJJJ(c1626930sKW2.j), r4);
        } else {
            ((InterfaceC1614920s19) aLambdaS25S2300000_32.l3).LJFF(r4, aLambdaS25S2300000_32.s1);
        }
        C1615240s1f c1615240s1f2 = ((C1626930sKW) aLambdaS25S2300000_32.l4).q;
        if (c1615240s1f2 != null) {
            c1615240s1f2.LIZLLL("LOAD_URL_END");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S2300000_32 aLambdaS25S2300000_32) {
        C1615240s1f c1615240s1f = ((C1626930sKW) aLambdaS25S2300000_32.l4).q;
        if (c1615240s1f != null) {
            c1615240s1f.LIZLLL("LOAD_URL_START");
        }
        if (((InterfaceC1614920s19) aLambdaS25S2300000_32.l3) != null) {
            if (C1627140sKr.LIZ.getValue().booleanValue()) {
                InterfaceC1614920s19 interfaceC1614920s19 = (InterfaceC1614920s19) aLambdaS25S2300000_32.l3;
                String str = aLambdaS25S2300000_32.s1;
                C1626930sKW c1626930sKW = (C1626930sKW) aLambdaS25S2300000_32.l4;
                interfaceC1614920s19.LJI(str, c1626930sKW.LJJJJ(c1626930sKW.j));
            } else {
                ((InterfaceC1614920s19) aLambdaS25S2300000_32.l3).loadUrl(aLambdaS25S2300000_32.s1);
            }
            C1615240s1f c1615240s1f2 = ((C1626930sKW) aLambdaS25S2300000_32.l4).q;
            if (c1615240s1f2 != null) {
                c1615240s1f2.LIZLLL("LOAD_URL_END");
            }
            ((InterfaceC1627130sKq) aLambdaS25S2300000_32.l2).LIZIZ((InterfaceC1614920s19) aLambdaS25S2300000_32.l3);
        } else {
            ((C1626930sKW) aLambdaS25S2300000_32.l4).LJJIJL(aLambdaS25S2300000_32.s0, (InterfaceC1627130sKq) aLambdaS25S2300000_32.l2);
        }
        C1615240s1f c1615240s1f3 = ((C1626930sKW) aLambdaS25S2300000_32.l4).q;
        if (c1615240s1f3 != null) {
            c1615240s1f3.LIZLLL("LOAD_URL_END");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S2300000_32(C1626930sKW c1626930sKW, InterfaceC1614920s19 interfaceC1614920s19, String str, InterfaceC1627130sKq interfaceC1627130sKq, String str2, int i) {
        super(0);
        this.$t = i;
        this.l4 = c1626930sKW;
        this.l3 = interfaceC1614920s19;
        this.s1 = str;
        this.l2 = interfaceC1627130sKq;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S2300000_32(C1626930sKW c1626930sKW, InterfaceC1614920s19 interfaceC1614920s19, String str, String str2, InterfaceC1627130sKq interfaceC1627130sKq, int i) {
        super(0);
        this.$t = i;
        this.l4 = c1626930sKW;
        this.l3 = interfaceC1614920s19;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = interfaceC1627130sKq;
    }
}
