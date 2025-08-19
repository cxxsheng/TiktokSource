package com.ss.android.ugc.aweme.profile.guide.flow;

import X.AbstractC1327440kXT;
import X.C112J;
import X.C1323900kRl;
import X.C192374107t;
import X.C856600XcF;
import X.InterfaceC1327330kXI;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ProfileGuideFillFlowTask extends SimpleCustomPopViewTask {
    public final InterfaceC1327330kXI a;
    public final Lazy b;

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public ProfileGuideFillFlowTask(AbstractC1327440kXT mScene) {
        Intrinsics.checkNotNullParameter(mScene, "mScene");
        this.a = mScene;
        this.b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 580));
    }

    public boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowBySync: now=");
        sb.append(System.currentTimeMillis());
        C1323900kRl.LIZ(StringBuilderCache.release(sb));
        if (!this.a.canShowBySync(context)) {
            return false;
        }
        AbsGuideFillFlowManager absGuideFillFlowManager = (AbsGuideFillFlowManager) this.b.getValue();
        absGuideFillFlowManager.getClass();
        if (!AccountProxyService.userService().isLogin()) {
            return false;
        }
        User userLIZIZ = AbsGuideFillFlowManager.LIZIZ();
        if (C192374107t.LIZJ(userLIZIZ) || userLIZIZ.isGovMediaVip() || userLIZIZ.getVerificationType() != 0 || !absGuideFillFlowManager.LJI() || absGuideFillFlowManager.LIZLLL().isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPopView: now=");
        sb.append(System.currentTimeMillis());
        C1323900kRl.LIZ(StringBuilderCache.release(sb));
        Context context2 = context.LIZ;
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            ((AbsGuideFillFlowManager) this.b.getValue()).LJII(supportFragmentManager, new ALambdaS909S0100000_25(wrapper, 168));
            return;
        }
        wrapper.LIZJ();
    }
}
