package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import com.ss.android.ugc.aweme.sticker.generic.extension.GenericEffectDataManagerExtKt;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class OneClickFilmPanelComponent$_sceneActions$2$13 extends FunctionReferenceImpl implements Function1<GenericEffectPanelModel, Boolean> {
    public OneClickFilmPanelComponent$_sceneActions$2$13(Object obj) {
        super(1, obj, OneClickFilmPanelComponent.class, "isUseCurrentData", "isUseCurrentData(Lcom/ss/android/ugc/aweme/sticker/generic/model/GenericEffectPanelModel;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(GenericEffectPanelModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(GenericEffectDataManagerExtKt.LIZ(p0, ((OneClickFilmPanelComponent) this.receiver).z0()));
    }
}
