package com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model;

import X.C1717080ufv;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MsgRefInfoWrapper implements Serializable {
    public static final C1717080ufv Companion = new C1717080ufv();
    public ExternalRefInfo externalRef;
    public ReferenceInfo msgRef;

    public MsgRefInfoWrapper() {
    }

    public final ExternalRefInfo extractExternalRef() {
        return this.externalRef;
    }

    public final ReferenceInfo extractMsgRef() {
        return this.msgRef;
    }

    public final boolean isExternalRef() {
        if (this.externalRef != null) {
            return true;
        }
        return false;
    }

    public MsgRefInfoWrapper(ReferenceInfo referenceInfo) {
        Intrinsics.checkNotNullParameter(referenceInfo, "referenceInfo");
        this.msgRef = referenceInfo;
    }

    public MsgRefInfoWrapper(ExternalRefInfo externalRefInfo) {
        Intrinsics.checkNotNullParameter(externalRefInfo, "externalRefInfo");
        this.externalRef = externalRefInfo;
    }
}
