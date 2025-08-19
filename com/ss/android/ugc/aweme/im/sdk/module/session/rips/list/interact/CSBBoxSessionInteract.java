package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact;

import X.AbstractC1861480yQp;
import X.AnonymousClass1591;
import X.C1740710vI2;
import X.C1750190vXK;
import X.C1857660yKf;
import X.C1859550yNi;
import X.C1859600yNn;
import X.C1859610yNo;
import X.C1859620yNp;
import X.C1859830yOA;
import X.C1859880yOF;
import X.C1860180yOj;
import X.C1860220yOn;
import X.C1860780yPh;
import X.C1866560yZ1;
import X.C1919350zwA;
import X.InterfaceC1857730yKm;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import com.ss.android.ugc.aweme.im.sdk.csbbox.CSBBoxHelper;
import com.ss.android.ugc.aweme.im.sdk.csbbox.CSBBoxInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.csbbox.ICSBBoxApi;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BizStickTopCommonAbility;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS93S0210000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CSBBoxSessionInteract extends AbstractC1861480yQp {
    public static final /* synthetic */ int o = 0;
    public final CSBBox l;

    /* renamed from: m, reason: collision with root package name */
    public UnreadState f10753m;
    public final Lazy n;

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final InterfaceC1857730yKm LJII() {
        boolean z;
        String str = this.a;
        int i = this.b;
        String strLIZIZ = CSBBoxInfoSetting.LIZIZ();
        AppImageUri appImageUriLJ = AppImageUri.LJ(CSBBoxInfoSetting.LIZ());
        ContentState contentState = (ContentState) this.n.getValue();
        String strLJI = C1859550yNi.LJI(this.h, ((ContentState) this.n.getValue()).LIZIZ());
        UnreadState unreadState = this.f10753m;
        C1860780yPh c1860780yPh = new C1860780yPh("", 0, 0.0f, "");
        if (this.i > 0) {
            z = true;
        } else {
            z = false;
        }
        return new C1857660yKf(str, i, strLIZIZ, appImageUriLJ, contentState, strLJI, unreadState, C1859550yNi.LJII(z), null, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.CSBBoxSessionInteract$buildUIState$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                int i2;
                int i3;
                int iLIZLLL;
                View itemView = view;
                View view3 = view2;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                Map<String, ? extends String> extraParam = map;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(extraParam, "extraParam");
                boolean z2 = true;
                if (iIntValue2 != 0) {
                    if (iIntValue2 == 1 || iIntValue2 == 2) {
                        CSBBoxSessionInteract cSBBoxSessionInteract = this.this$0;
                        AnonymousClass1591 anonymousClass1591 = cSBBoxSessionInteract.j;
                        if (anonymousClass1591 != null) {
                            UnreadState unreadStateLIZIZ = cSBBoxSessionInteract.LJIIJ().LIZIZ();
                            if (unreadStateLIZIZ != null) {
                                iLIZLLL = unreadStateLIZIZ.LIZLLL();
                            } else {
                                iLIZLLL = 0;
                            }
                            anonymousClass1591.LIZJ(new C1859600yNn((String) null, -1, iIntValue, (String) null, (String) null, iLIZLLL, "csb_box", false, "0", (String) null, this.this$0.LJIIIZ(), this.this$0.LJIJI(), (String) null, (String) null, (Map) extraParam, (String) null, 91264));
                        }
                        String strLIZJ = ((C1919350zwA) CSBBoxInfoSetting.LIZIZ.getValue()).LIZJ();
                        if (TextUtils.isEmpty(strLIZJ)) {
                            IMLog2.LIZJ(IMModuleTag.CSBBox, "csb box schema is empty, can not goto");
                        } else {
                            SmartRouter.buildRoute(C1740710vI2.LJ(), strLIZJ).open();
                            IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
                            IMLog2.LJIIJ(iMModuleTag, "csb box schema goto", null);
                            if (IMCSBBoxExp.getClickClearRead()) {
                                IMKevaConfig.Companion.getClass();
                                IMLog2.LJIIJ(iMModuleTag, "enter ecom page from cell, check last unread time", MapsKt__MapsKt.mapOf(TuplesKt.to("lastUnreadTime", Long.valueOf(C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime())), TuplesKt.to("boxLastUnreadTime", Long.valueOf(this.this$0.l.LJFF()))));
                                long lastClearCSBBoxUnreadTime = C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime();
                                C1750190vXK.LIZ().setLastClearCSBBoxUnreadTime(Math.max(C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime(), this.this$0.l.LJFF()));
                                if (lastClearCSBBoxUnreadTime != C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime()) {
                                    IMLog2.LJIIJ(iMModuleTag, "enter ecom page from cell, need check and clear dot", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lastUnreadTime", Long.valueOf(C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime()))));
                                    C1859880yOF.LIZ();
                                }
                            }
                        }
                    }
                } else {
                    CSBBoxSessionInteract cSBBoxSessionInteract2 = this.this$0;
                    Context context = view3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (cSBBoxSessionInteract2.i <= 0) {
                        z2 = false;
                    }
                    C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                    if (z2) {
                        i2 = R.drawable.__res_0x7f08285a;
                        i3 = R.string.__res_0x7f113bf7;
                    } else {
                        i2 = R.drawable.__res_0x7f082858;
                        i3 = R.string.__res_0x7f114b3a;
                    }
                    String string = context.getString(i3);
                    ALambdaS147S0110000_36 aLambdaS147S0110000_36 = new ALambdaS147S0110000_36(z2, cSBBoxSessionInteract2, 17);
                    c1866560yZ1.getClass();
                    C1866560yZ1.LIZ(i2, string, false, aLambdaS147S0110000_36);
                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082856, context.getString(R.string.__res_0x7f11465f), false, new ALambdaS561S0200000_36(context, cSBBoxSessionInteract2, 119));
                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, context.getString(R.string.__res_0x7f113e57), true, new ALambdaS93S0210000_36(context, z2, cSBBoxSessionInteract2, 6));
                    C1866560yZ1.LJI(ActivityStack.getTopActivity());
                    C1859610yNo.LIZJ(new C1859620yNp("chat_cell_quick_access_toolbar", "long_press", "csb_box", "", "客服消息", "message", "", false, true, 1536));
                }
                return Unit.INSTANCE;
            }
        }, "", "", c1860780yPh, false, false, false, new C1860180yOj(0, 0, (String) null, (String) null, 31), -1, null, false, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILLIIL(C1860220yOn mobContext) {
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        UnreadState unreadStateLIZIZ = LJIIJ().LIZIZ();
        if (unreadStateLIZIZ != null) {
            iLIZLLL = unreadStateLIZIZ.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        mobContext.LIZJ.LIZIZ(new C1859600yNn((String) null, -1, this.g, (String) null, this.a, iLIZLLL, "csb_box", false, (String) null, (String) null, LJIIIZ(), mobContext.LIZLLL, mobContext.LJ, (String) null, (Map) null, (String) null, 116224));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CSBBoxSessionInteract(CSBBox csbBox) {
        int i;
        Intrinsics.checkNotNullParameter(csbBox, "csbBox");
        ICSBBoxApi iCSBBoxApi = CSBBoxHelper.LIZ;
        if (BizStickTopCommonAbility.LIZIZ("pigeon_csb", false)) {
            i = 50;
        } else {
            i = 0;
        }
        super("csb_box", 58, 0L, i, 4);
        this.l = csbBox;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 599));
        long jLJ = csbBox.LJ();
        this.h = jLJ < 10000000000L ? jLJ * 1000 : jLJ;
        this.f10753m = CSBBoxHelper.LIZJ(csbBox);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parse get unreadCount = ");
        sb.append(this.f10753m);
        NoticeSessionUtilsKt.LIZLLL("ripsSession/CSBBox", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1861480yQp
    public final void LJIJJ(boolean z) {
        if (!IMCSBBoxExp.isEnable()) {
            return;
        }
        ICSBBoxApi iCSBBoxApi = CSBBoxHelper.LIZ;
        int i = 0;
        if (BizStickTopCommonAbility.LIZIZ("pigeon_csb", false)) {
            i = 50;
        }
        this.i = i;
        if (!CSBBoxHelper.LJ(this.l.LJIIIIZZ()) && !CSBBoxHelper.LJFF(this.l.LJIIIIZZ())) {
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("CSBBoxSessionInteract_updateStatus", true);
            C1859830yOA.LJIIIIZZ().getClass();
            C1859830yOA.LJIIL(this, traceLog);
            return;
        }
        C1859880yOF.LIZIZ("CSBBoxSessionInteract_updateStatus_delete");
    }
}
