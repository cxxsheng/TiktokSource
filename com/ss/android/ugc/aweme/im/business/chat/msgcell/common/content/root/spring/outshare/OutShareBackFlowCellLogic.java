package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.outshare;

import X.C0MT5;
import X.C1704980uMP;
import Y.AObjectS304S0100000_13;
import Y.AObjectS495S0100000_13;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS17S1101000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OutShareBackFlowCellLogic extends AbsCellLogic<BackFlowState, OutShareBackFlowCellUI> {
    public final Function0<Unit> attachListener;
    public final SystemContent content;
    public final Function1<View, Unit> onClickListener;
    public final C1704980uMP<C0MT5> param;

    public final SystemContent getContent() {
        return this.content;
    }

    public final C1704980uMP<C0MT5> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MT5 getSplitData() {
        return (C0MT5) this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        boolean z;
        int i;
        try {
            String localExtValue = getSplitData().LIZ.getLocalExtValue("l:mango_has_join_flag");
            if (localExtValue != null) {
                z = Boolean.parseBoolean(localExtValue);
            } else {
                z = false;
            }
            String buttonBefore = null;
            if (z) {
                SystemContent systemContent = this.content;
                if (systemContent != null) {
                    buttonBefore = systemContent.getButtonAfter();
                }
                i = R.color.__res_0x7f060187;
            } else {
                SystemContent systemContent2 = this.content;
                if (systemContent2 != null) {
                    buttonBefore = systemContent2.getButtonBefore();
                }
                i = R.color.TextPrimary;
            }
            if (getCellInteract().isWallpaperFinalSet()) {
                setState(new ALambdaS17S1101000_13(this, buttonBefore, i, 0));
            } else {
                setState(new ALambdaS17S1101000_13(this, buttonBefore, i, 1));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.spr.out5.OutShareBackFlowCellLogic", "asusta1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.MANGO_CONTACT, "asyncUpdateState error", e);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        if (z) {
            setState(AFLambdaS367S0000000_13.get$arr$(105));
        } else {
            setState(AFLambdaS367S0000000_13.get$arr$(106));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OutShareBackFlowCellLogic(C1704980uMP<C0MT5> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.content = (SystemContent) getSplitData().LIZIZ;
        this.onClickListener = new AObjectS304S0100000_13(this, 1);
        this.attachListener = new AObjectS495S0100000_13(this, 1);
    }
}
