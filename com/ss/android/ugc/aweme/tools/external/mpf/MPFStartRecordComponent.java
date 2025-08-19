package com.ss.android.ugc.aweme.tools.external.mpf;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1147150fqg;
import X.C1339020kq9;
import X.C1339120kqJ;
import X.C1BQH;
import X.C21626919dg;
import X.C788130Up6;
import X.InterfaceC1337340knR;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.recording.ILandingRecordService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tools.external.mpf.startrecord.HomePageStartRecordHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS859S0100000_28;

/* loaded from: classes22.dex */
public final class MPFStartRecordComponent extends BaseComponent<ViewModel> implements InterfaceC1337340knR {
    public static final /* synthetic */ Collection f;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 977));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 978));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 374));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 432));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 373));

    static {
        ArrayList arrayList = new ArrayList(2);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "beforeSuperOnViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFStartRecordComponent";
    }

    @Override // X.InterfaceC1337340knR
    public final void vE(Aweme aweme, String str, String str2) {
        ILandingRecordService iLandingRecordServiceLandingRecordService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iLandingRecordServiceLandingRecordService = orNull.landingRecordService()) != null && iLandingRecordServiceLandingRecordService.needLegoExecutionDegrade()) {
            PageExecutionHelper.INSTANCE.toggle(PageExecutionType.RECORD_PAGE_ENTER);
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PageExecution", "enter record page start degrade");
        }
        HomePageStartRecordHelper.LJIIIZ(str, str2, aweme, getFragment(), (C21626919dg) this.a.getValue(), (C1339020kq9) this.b.getValue(), (AbstractC21647719h2) this.d.getValue(), (C1BQH) this.e.getValue(), (C1147150fqg) this.c.getValue());
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZIZ(InterfaceC1337340knR.class, this, "HomeStartRecordAbility");
        } else if (i == 102) {
            AFLambdaS326S0000000_28 aFLambdaS326S0000000_28 = AFLambdaS326S0000000_28.get$arr$(658);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            aFLambdaS326S0000000_28.invoke();
            callResult.value = Unit.INSTANCE;
            callScope.setHasMatched(true);
            callScope.getCallResult();
        }
    }
}
