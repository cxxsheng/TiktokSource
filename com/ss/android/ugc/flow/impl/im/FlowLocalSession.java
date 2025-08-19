package com.ss.android.ugc.flow.impl.im;

import X.C1867390yaM;
import X.C222600mj;
import android.os.Bundle;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.flow.impl.model.FlowBizCellModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class FlowLocalSession {
    public final Function2<? super BaseCellModel.ClickActionModel, ? super Integer, Unit> LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(828));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(827));

    public final Keva LJ() {
        return (Keva) this.LIZIZ.getValue();
    }

    public final boolean LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flow_session_service_is_mute");
        sb.append(LIZLLL());
        sb.append("default");
        return LJ().getBoolean(StringBuilderCache.release(sb), false);
    }

    public final boolean LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flow_session_service_is_top");
        sb.append(LIZLLL());
        sb.append("default");
        String strRelease = StringBuilderCache.release(sb);
        if (!LJ().contains(strRelease)) {
            LJII(C222600mj.LIZ);
        }
        return LJ().getBoolean(strRelease, false);
    }

    public final String LIZLLL() {
        Keva kevaLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_doubao_uid");
        sb.append(AccountProxyService.userService().getCurUserId());
        String string = kevaLJ.getString(StringBuilderCache.release(sb), "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public final boolean LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flow_session_service_is_not_display");
        sb.append(LIZLLL());
        sb.append("default");
        return LJ().getBoolean(StringBuilderCache.release(sb), false);
    }

    public FlowLocalSession(Function2<? super BaseCellModel.ClickActionModel, ? super Integer, Unit> function2) {
        this.LIZ = function2;
    }

    public final void LIZ(FlowBizCellModel flowBizCellModel) {
        flowBizCellModel.setTop(Boolean.valueOf(LIZJ()));
        flowBizCellModel.setMute(Boolean.valueOf(LIZIZ()));
        flowBizCellModel.setClickConfig(new BaseCellModel.ClickConfig(true, true, false, false, true, 8, null));
        flowBizCellModel.buildObserver(new C1867390yaM(this, flowBizCellModel));
    }

    public final void LJII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flow_session_service_is_top");
        sb.append(LIZLLL());
        sb.append("default");
        LJ().storeBoolean(StringBuilderCache.release(sb), z);
    }

    public static void LJI(String str, Bundle bundle) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flow_".concat(str), bundle, "com.ss.android.ugc.flow.impl.im.FlowLocalSession", "com.ss.android.ugc.flow.impl.im.FlowLocalSession", "reportEvent", "(Ljava/lang/String;Landroid/os/Bundle;)V", "0");
    }
}
