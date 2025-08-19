package com.bytedance.gamecp.cloudgame_impl.desktop;

import X.AbstractC197420125v;
import X.AnonymousClass1244;
import X.AnonymousClass1258;
import X.C124W;
import X.C197349123c;
import X.C197367123u;
import X.C197381124i;
import X.C197500128x;
import X.C1EWE;
import X.InterfaceC197421125w;
import X.RunnableC648250POa;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.desktop.DesktopHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameToastController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DesktopHelper extends AbstractC197420125v {
    public final String c;
    public boolean d;
    public SingleIconShortcutHolder e;
    public C197500128x f;
    public volatile boolean g;
    public final Lazy h;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        this.e = new SingleIconShortcutHolder(this.a.LJJIIJZLJL);
    }

    public final AnonymousClass1244 LJIIJJI() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AnonymousClass1244) value;
    }

    public final void LJIIJ() {
        Context context;
        SingleIconShortcutHolder singleIconShortcutHolder = this.a.LJIIJ.e;
        if (singleIconShortcutHolder != null) {
            Bitmap bitmap = singleIconShortcutHolder.LIZJ;
            if (bitmap != null && !bitmap.isRecycled()) {
                if (bitmap != null) {
                    InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
                    if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null) {
                        ALambdaS564S0200000_39 aLambdaS564S0200000_39 = new ALambdaS564S0200000_39(this, bitmap, 52);
                        C1EWE.LIZIZ(4, this.c, "add single icon shortcut");
                        C197367123u.LIZ(context, bitmap, this.a, new ALambdaS870S0100000_39((Function0) aLambdaS564S0200000_39, (Function0<Unit>) 188), new ALambdaS564S0200000_39(this, bitmap, 51));
                        CloudGameDialogHelper cloudGameDialogHelper = this.a.LJ;
                        cloudGameDialogHelper.getClass();
                        ThreadUtils.LIZJ(new RunnableC648250POa(cloudGameDialogHelper));
                        return;
                    }
                    return;
                }
            } else {
                singleIconShortcutHolder.LIZJ = null;
                singleIconShortcutHolder.LJ.postValue(null);
                singleIconShortcutHolder.LIZ();
            }
        }
        CloudGameToastController.LJIILIIL(this.a.LJIJJLI, R.string.__res_0x7f113487);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = "DesktopHelper";
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(231));
    }

    @Override // X.AbstractC197420125v
    public final void LJI(boolean z) {
        if (z) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ThreadUtils.LIZ().postDelayed(new Runnable() { // from class: X.125r
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context context;
                    Context context2;
                    boolean z2;
                    Bitmap bitmap;
                    IXPlayApiForLive iXPlayApiForLiveLJJIII;
                    DesktopHelper desktopHelper = this.a;
                    long j = jCurrentTimeMillis;
                    C197500128x c197500128x = desktopHelper.f;
                    if (c197500128x != null) {
                        C1EWE.LIZIZ(4, desktopHelper.c, "checkShortcutAddResult start check");
                        InterfaceC197421125w interfaceC197421125w = desktopHelper.a.LIZ;
                        if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null) {
                            AnonymousClass1258 anonymousClass1258 = desktopHelper.a;
                            Boolean boolLIZIZ = C197367123u.LIZIZ(context, anonymousClass1258.LJJII, anonymousClass1258.LJJIIJ);
                            String str = desktopHelper.c;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkShortcutAddResult single icon shortcut result = ");
                            sb.append(boolLIZIZ);
                            C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
                            if (Intrinsics.areEqual(boolLIZIZ, Boolean.TRUE)) {
                                CloudGameToastController.LJIILIIL(desktopHelper.a.LJIJJLI, R.string.__res_0x7f113488);
                                desktopHelper.LJIILJJIL(c197500128x.LIZ, "success");
                            } else if (Intrinsics.areEqual(boolLIZIZ, Boolean.FALSE)) {
                                desktopHelper.LJIILJJIL(c197500128x.LIZ, "fail");
                                if (c197500128x.LIZJ) {
                                    long j2 = j - c197500128x.LIZIZ;
                                    String str2 = desktopHelper.c;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("tryHandlePermissionFail duration = ");
                                    sb2.append(j2);
                                    C1EWE.LIZIZ(4, str2, StringBuilderCache.release(sb2));
                                    if (j2 < desktopHelper.LJIIJJI().LIZ()) {
                                        InterfaceC197421125w interfaceC197421125w2 = desktopHelper.a.LIZ;
                                        if (interfaceC197421125w2 != null) {
                                            context2 = interfaceC197421125w2.context();
                                        } else {
                                            context2 = null;
                                        }
                                        if ((context2 instanceof FragmentActivity) && context2 != null && (iXPlayApiForLiveLJJIII = HostProxy.getHostService().getCloudGameService().LJJIII()) != null) {
                                            iXPlayApiForLiveLJJIII.showShortcutGuideDialog(context2);
                                        }
                                        Bitmap bitmap2 = c197500128x.LIZLLL;
                                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        String str3 = desktopHelper.c;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("tryHandlePermissionFail needRetryAdd = ");
                                        sb3.append(z2);
                                        C1EWE.LIZIZ(4, str3, StringBuilderCache.release(sb3));
                                        if (z2 && (bitmap = c197500128x.LIZLLL) != null) {
                                            desktopHelper.LJIILL(bitmap, c197500128x.LIZ, null);
                                        }
                                    }
                                }
                            }
                            desktopHelper.f = null;
                            return;
                        }
                        desktopHelper.f = null;
                    }
                }
            }, LJIIJJI().LIZIZ());
        }
    }

    @Override // X.AbstractC197420125v
    public final void LIZIZ(boolean z) {
        Context context;
        String str;
        C124W c124wLIZJ;
        if (!this.d) {
            this.d = true;
            this.e = new SingleIconShortcutHolder(this.a.LJJIIJZLJL);
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null) {
                AnonymousClass1258 anonymousClass1258 = this.a;
                if (Intrinsics.areEqual(C197367123u.LIZIZ(context, anonymousClass1258.LJJII, anonymousClass1258.LJJIIJ), Boolean.TRUE)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
                if (interfaceC197421125w2 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
                    C197381124i c197381124i = c124wLIZJ.i;
                    c197381124i.getClass();
                    C124W c124w = c197381124i.LIZ;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("if_exist_cg_desk", str);
                    linkedHashMap.put("if_exist_micro_desk", "wait_check");
                    c124w.LJL("livesdk_cg_if_exist_desk_entrance", linkedHashMap);
                }
            }
        }
    }

    public final void LJIIL(Bitmap bitmap, String addFrom) {
        Context context;
        IXPlayApiForLive iXPlayApiForLiveLJJIII;
        Intrinsics.checkNotNullParameter(addFrom, "addFrom");
        Integer numLIZLLL = LJIIJJI().LIZLLL();
        if (numLIZLLL != null) {
            boolean z = true;
            if (numLIZLLL.intValue() == 1) {
                String str = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleHuaweiShortcutFail, addFrom = ");
                sb.append(addFrom);
                sb.append(", bitmap is null = ");
                if (bitmap != null) {
                    z = false;
                }
                sb.append(z);
                C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
                InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
                if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null) {
                    C1EWE.LIZIZ(4, this.c, "clearShortcutRequestRecord");
                    this.f = null;
                    LJIILJJIL(addFrom, "fail");
                    if ((context instanceof FragmentActivity) && (iXPlayApiForLiveLJJIII = HostProxy.getHostService().getCloudGameService().LJJIII()) != null) {
                        iXPlayApiForLiveLJJIII.showShortcutGuideDialog(context);
                    }
                    if (bitmap == null) {
                        return;
                    }
                    LJIILL(bitmap, addFrom, new ALambdaS215S1100000_39(this, addFrom, 21));
                }
            }
        }
    }

    public final void LJIILJJIL(String addFrom, String result) {
        C124W c124wLIZJ;
        Intrinsics.checkNotNullParameter(addFrom, "addFrom");
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            C197381124i c197381124i = c124wLIZJ.i;
            c197381124i.getClass();
            c197381124i.LIZ.LJL("livesdk_cg_add_desktop_result", MapsKt__MapsKt.mapOf(TuplesKt.to("add_from", addFrom), TuplesKt.to("result", result), TuplesKt.to("game_type", "cloud_game")));
        }
    }

    public final void LJIILL(final Bitmap bitmap, final String str, final Function0 function0) {
        if (this.g) {
            return;
        }
        this.g = true;
        ThreadUtils.LIZ().postDelayed(new Runnable() { // from class: com.bytedance.gamecp.cloudgame_impl.desktop.DesktopHelper$retryShortcutTask$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context context;
                this.a.g = false;
                InterfaceC197421125w interfaceC197421125w = this.a.a.LIZ;
                if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null && !interfaceC197421125w.LJJLIIIJL() && interfaceC197421125w.isShowing() && !bitmap.isRecycled()) {
                    C1EWE.LIZIZ(4, this.a.c, "retry add single icon shortcut");
                    Bitmap bitmap2 = bitmap;
                    DesktopHelper desktopHelper = this.a;
                    C197367123u.LIZ(context, bitmap2, desktopHelper.a, new ALambdaS215S1100000_39(desktopHelper, str, 22), new ALambdaS870S0100000_39((Function0) function0, (Function0<Unit>) 189));
                }
            }
        }, LJIIJJI().LIZJ());
    }

    public final void LJIILIIL(String addFrom, Bitmap bitmap, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(addFrom, "addFrom");
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordShortcutRequest addFrom = ");
        sb.append(addFrom);
        sb.append(", needHandlePermissionFail = ");
        sb.append(z);
        sb.append(", bitmap is null = ");
        if (bitmap == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
        this.f = new C197500128x(addFrom, System.currentTimeMillis(), z, bitmap);
    }
}
