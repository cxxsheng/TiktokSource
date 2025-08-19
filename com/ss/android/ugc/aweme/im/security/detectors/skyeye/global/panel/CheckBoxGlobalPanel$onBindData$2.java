package com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.panel;

import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes38.dex */
public /* synthetic */ class CheckBoxGlobalPanel$onBindData$2 extends FunctionReferenceImpl implements Function1<SkyEyeParam, Unit> {
    public CheckBoxGlobalPanel$onBindData$2(Object obj) {
        super(1, obj, CheckBoxGlobalPanel.class, "handleLinkClick", "handleLinkClick(Lcom/ss/android/ugc/aweme/im/security/detectors/skyeye/model/SkyEyeParam;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SkyEyeParam skyEyeParam) throws JSONException {
        invoke2(skyEyeParam);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SkyEyeParam p0) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((BaseGlobalPanel) this.receiver).LJFF(p0);
    }
}
