package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C1826230xVy;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$14 extends FunctionReferenceImpl implements Function1<GenericEffectPanelModel, Boolean> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$14(Object obj) {
        super(1, obj, C1826230xVy.class, "isUseCurrentData", "isUseCurrentData(Lcom/ss/android/ugc/aweme/sticker/generic/model/GenericEffectPanelModel;)Z", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean invoke(com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r6) {
        /*
            r5 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r2 = r5.receiver
            X.0xVy r2 = (X.C1826230xVy) r2
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r2.A0()
            boolean r1 = com.ss.android.ugc.aweme.sticker.generic.extension.GenericEffectDataManagerExtKt.LIZ(r6, r0)
            r0 = 0
            if (r1 == 0) goto L39
            java.lang.String r0 = r6.LJII
            if (r0 == 0) goto L61
            int r0 = r0.length()
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r2.A0()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r3 = r0.getCurrentEffect()
            r4 = 0
            if (r3 == 0) goto L3e
            java.lang.String r1 = r3.LJII
            if (r1 == 0) goto L3e
            int r0 = r1.length()
            if (r0 == 0) goto L3e
            java.lang.String r0 = r6.LJII
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L39:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L3e:
            kotlin.Lazy r0 = r2.N
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewModel r0 = (com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewModel) r0
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel>> r0 = r0.s
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L54
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L54:
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L63
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L63
        L61:
            r0 = 1
            goto L39
        L63:
            java.util.Iterator r2 = r1.iterator()
        L67:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r0 = (com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel) r0
            java.lang.String r1 = r0.getEffectId()
            if (r3 == 0) goto L8c
            java.lang.String r0 = r3.getEffectId()
        L7d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L67
            java.lang.String r1 = r6.LJII
            java.lang.String r0 = "used"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            goto L39
        L8c:
            r0 = r4
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.panel.InfiniGenericEffectPanelComponent$_sceneActions$2$14.invoke(com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel):java.lang.Boolean");
    }
}
