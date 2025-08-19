package com.bytedance.ies.xbridge.ui.model;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes26.dex */
public final class XShowModalMethodResultModel extends XBaseResultModel {
    public static final /* synthetic */ int LIZIZ = 0;
    public String LIZ;

    public enum Action {
        CONFIRM,
        CANCEL,
        MASK
    }

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsJVMKt.listOf("action");
    }
}
