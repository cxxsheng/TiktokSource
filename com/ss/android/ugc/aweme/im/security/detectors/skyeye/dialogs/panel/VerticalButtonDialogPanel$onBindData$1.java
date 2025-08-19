package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel;

import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityConfigParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes38.dex */
public /* synthetic */ class VerticalButtonDialogPanel$onBindData$1 extends FunctionReferenceImpl implements Function1<ImSecurityConfigParam, Unit> {
    public VerticalButtonDialogPanel$onBindData$1(Object obj) {
        super(1, obj, VerticalButtonDialogPanel.class, "handleLinkClick", "handleLinkClick(Lcom/ss/android/ugc/aweme/im/security/detectors/skyeye/bean/ImSecurityConfigParam;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ImSecurityConfigParam imSecurityConfigParam) throws JSONException {
        invoke2(imSecurityConfigParam);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ImSecurityConfigParam p0) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((BaseDialogPanel) this.receiver).LJI(p0);
    }
}
