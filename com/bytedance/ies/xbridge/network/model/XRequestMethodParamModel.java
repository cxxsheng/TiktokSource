package com.bytedance.ies.xbridge.network.model;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class XRequestMethodParamModel extends XBaseParamModel {
    public static final /* synthetic */ int LJII = 0;
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ = true;
    public Object LIZLLL;
    public String LJ;
    public XReadableMap LJFF;
    public XReadableMap LJI;

    public final String LIZ() {
        String str = this.LIZIZ;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("method");
        return null;
    }

    public final String getUrl() {
        String str = this.LIZ;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("url");
        return null;
    }

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "addCommonParams", "method", "body", "params", "header", "bodyType"});
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }
}
