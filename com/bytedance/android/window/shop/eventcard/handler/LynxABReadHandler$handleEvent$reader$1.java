package com.bytedance.android.window.shop.eventcard.handler;

import X.C026F;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public /* synthetic */ class LynxABReadHandler$handleEvent$reader$1 extends FunctionReferenceImpl implements Function1<String, Object> {
    public LynxABReadHandler$handleEvent$reader$1(Object obj) {
        super(1, obj, C026F.class, "readHostAB", "readHostAB(Ljava/lang/String;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(String p0) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue(p0, "", true)) == null) {
                value2 = "";
            }
            return OptSettingManager.getHostSettings(p0, value2, "");
        }
        IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
        if (iShoppingPerfOptService2 == null || (value = iShoppingPerfOptService2.getValue(p0, "", true)) == null) {
            return "";
        }
        return value;
    }
}
