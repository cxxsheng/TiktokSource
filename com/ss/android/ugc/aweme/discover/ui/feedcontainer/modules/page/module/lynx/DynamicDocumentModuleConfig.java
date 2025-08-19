package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.lynx;

import X.C893280YuJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DynamicDocumentModuleConfig implements Serializable {
    public final boolean ensureLynxInitializedWhileCreate;
    public final Boolean flatListHelperUseTransactionV2;
    public final Function1<C893280YuJ, DynamicDocument> getDynagtmicDocument;
    public final boolean registerLynxDataCenter;
    public final String scene;
    public final boolean skipAB;
    public final boolean useServerRank;

    public final DynamicDocumentModuleConfig copy(boolean z, boolean z2, Function1<? super C893280YuJ, DynamicDocument> function1, String str, Boolean bool, boolean z3, boolean z4) {
        return new DynamicDocumentModuleConfig(z, z2, function1, str, bool, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicDocumentModuleConfig)) {
            return false;
        }
        DynamicDocumentModuleConfig dynamicDocumentModuleConfig = (DynamicDocumentModuleConfig) obj;
        return this.registerLynxDataCenter == dynamicDocumentModuleConfig.registerLynxDataCenter && this.skipAB == dynamicDocumentModuleConfig.skipAB && Intrinsics.areEqual(this.getDynagtmicDocument, dynamicDocumentModuleConfig.getDynagtmicDocument) && Intrinsics.areEqual(this.scene, dynamicDocumentModuleConfig.scene) && Intrinsics.areEqual(this.flatListHelperUseTransactionV2, dynamicDocumentModuleConfig.flatListHelperUseTransactionV2) && this.useServerRank == dynamicDocumentModuleConfig.useServerRank && this.ensureLynxInitializedWhileCreate == dynamicDocumentModuleConfig.ensureLynxInitializedWhileCreate;
    }

    public int hashCode() {
        int i = (((this.registerLynxDataCenter ? 1231 : 1237) * 31) + (this.skipAB ? 1231 : 1237)) * 31;
        Function1<C893280YuJ, DynamicDocument> function1 = this.getDynagtmicDocument;
        int iHashCode = (i + (function1 == null ? 0 : function1.hashCode())) * 31;
        String str = this.scene;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.flatListHelperUseTransactionV2;
        return ((((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.useServerRank ? 1231 : 1237)) * 31) + (this.ensureLynxInitializedWhileCreate ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicDocumentModuleConfig(registerLynxDataCenter=");
        sb.append(this.registerLynxDataCenter);
        sb.append(", skipAB=");
        sb.append(this.skipAB);
        sb.append(", getDynagtmicDocument=");
        sb.append(this.getDynagtmicDocument);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(", flatListHelperUseTransactionV2=");
        sb.append(this.flatListHelperUseTransactionV2);
        sb.append(", useServerRank=");
        sb.append(this.useServerRank);
        sb.append(", ensureLynxInitializedWhileCreate=");
        sb.append(this.ensureLynxInitializedWhileCreate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnsureLynxInitializedWhileCreate() {
        return this.ensureLynxInitializedWhileCreate;
    }

    public final Boolean getFlatListHelperUseTransactionV2() {
        return this.flatListHelperUseTransactionV2;
    }

    public final Function1<C893280YuJ, DynamicDocument> getGetDynagtmicDocument() {
        return this.getDynagtmicDocument;
    }

    public final boolean getRegisterLynxDataCenter() {
        return this.registerLynxDataCenter;
    }

    public final String getScene() {
        return this.scene;
    }

    public final boolean getSkipAB() {
        return this.skipAB;
    }

    public final boolean getUseServerRank() {
        return this.useServerRank;
    }

    public DynamicDocumentModuleConfig() {
        this(false, false, null, null, null, false, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicDocumentModuleConfig(boolean z, boolean z2, Function1<? super C893280YuJ, DynamicDocument> function1, String str, Boolean bool, boolean z3, boolean z4) {
        this.registerLynxDataCenter = z;
        this.skipAB = z2;
        this.getDynagtmicDocument = function1;
        this.scene = str;
        this.flatListHelperUseTransactionV2 = bool;
        this.useServerRank = z3;
        this.ensureLynxInitializedWhileCreate = z4;
    }
}
