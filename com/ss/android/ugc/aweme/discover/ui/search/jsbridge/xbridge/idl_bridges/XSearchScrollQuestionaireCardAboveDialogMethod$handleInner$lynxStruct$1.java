package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.C892410Ysu;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes15.dex */
public final /* synthetic */ class XSearchScrollQuestionaireCardAboveDialogMethod$handleInner$lynxStruct$1 extends FunctionReferenceImpl implements Function2<Object, Long, Boolean> {
    public XSearchScrollQuestionaireCardAboveDialogMethod$handleInner$lynxStruct$1(Object obj) {
        super(2, obj, C892410Ysu.class, "compareDocId", "compareDocId(Ljava/lang/Object;J)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Object obj, Long l) {
        return invoke(obj, l.longValue());
    }

    public final Boolean invoke(Object obj, long j) {
        DynamicCardData dynamicCardData;
        this.receiver.getClass();
        boolean z = false;
        if ((obj instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) obj) != null && dynamicCardData.getProviderDocId() == j) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
