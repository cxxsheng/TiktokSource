package com.ss.android.ugc.campaign.coin.bubble;

import X.C1039703vE;
import X.C1107580eor;
import X.InterfaceC1036180cxh;
import X.InterfaceC1039503vC;
import X.InterfaceC1107450eoe;
import android.app.Activity;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class CoinBubbleManager implements InterfaceC1036180cxh, DuxPopover.OnBubbleDismissListener, DuxPopover.OnBubbleClickListener {
    public DuxPopover LIZ;
    public C1107580eor LIZIZ;
    public volatile boolean LIZJ;
    public final InterfaceC1107450eoe LIZLLL;

    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
    public final void bubbleDismiss() {
        this.LIZJ = false;
        this.LIZ = null;
    }

    @Override // X.InterfaceC1036180cxh
    public final void bubbleShow() {
        Function0<Unit> function0;
        this.LIZJ = true;
        C1107580eor c1107580eor = this.LIZIZ;
        if (c1107580eor != null && (function0 = c1107580eor.LJIIIIZZ) != null) {
            function0.invoke();
        }
    }

    public final void LIZ() {
        InterfaceC1107450eoe interfaceC1107450eoe = this.LIZLLL;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25(this, 395));
        }
    }

    public final void LIZIZ() {
        InterfaceC1107450eoe interfaceC1107450eoe = this.LIZLLL;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25(this, 396));
        }
    }

    public final void LIZLLL() {
        InterfaceC1107450eoe interfaceC1107450eoe = this.LIZLLL;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25(this, 397));
        }
    }

    public CoinBubbleManager() {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        this.LIZLLL = (InterfaceC1107450eoe) (obj instanceof InterfaceC1107450eoe ? obj : null);
    }

    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
    public final void clickBubble() {
        Activity activity;
        Function0<Unit> function0;
        C1107580eor c1107580eor = this.LIZIZ;
        Object obj = null;
        if (c1107580eor != null) {
            if (c1107580eor.LJII != null) {
                if (c1107580eor != null && (function0 = c1107580eor.LJII) != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            if (c1107580eor == null || (activity = c1107580eor.LIZ) == null) {
                return;
            }
            C1039703vE.LIZ.getClass();
            Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            if (obj2 instanceof InterfaceC1039503vC) {
                obj = obj2;
            }
            InterfaceC1039503vC interfaceC1039503vC = (InterfaceC1039503vC) obj;
            if (interfaceC1039503vC == null) {
                return;
            }
            interfaceC1039503vC.LIZ(activity, "", "coin_bubble", null, null);
        }
    }

    public final void LIZJ(C1107580eor c1107580eor) {
        String str;
        this.LIZIZ = c1107580eor;
        if (c1107580eor.LIZ != null && c1107580eor.LIZIZ != null && (str = c1107580eor.LJFF) != null && str.length() != 0 && c1107580eor.LJI > 0) {
            InterfaceC1107450eoe interfaceC1107450eoe = this.LIZLLL;
            if (interfaceC1107450eoe != null) {
                interfaceC1107450eoe.LIZJ(0L, new ALambdaS550S0200000_25(this, c1107580eor, 69));
                return;
            }
            return;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bubble is not show: activity: ");
        sb.append(c1107580eor.LIZ);
        sb.append(", anchorView: ");
        sb.append(c1107580eor.LIZIZ);
        sb.append(", text: ");
        sb.append(c1107580eor.LJFF);
        sb.append(", dissmissMills: ");
        sb.append(Long.valueOf(c1107580eor.LJI));
        campaignLogger.w("CoinBubbleManager", StringBuilderCache.release(sb));
    }
}
