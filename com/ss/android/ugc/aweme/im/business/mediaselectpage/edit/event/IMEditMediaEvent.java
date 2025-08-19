package com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMEditMediaEvent {
    public final String conversationId;
    public final long id;
    public final Object obj;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.id), this.obj, this.conversationId};
    }

    public final IMEditMediaEvent copy(long j, Object obj, String conversationId) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new IMEditMediaEvent(j, obj, conversationId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMEditMediaEvent) {
            return CheckNpe.checkEqual(((IMEditMediaEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IMEditMediaEvent:%s,%s,%s", getObjects());
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final long getId() {
        return this.id;
    }

    public final Object getObj() {
        return this.obj;
    }

    public IMEditMediaEvent(long j, Object obj, String conversationId) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.id = j;
        this.obj = obj;
        this.conversationId = conversationId;
    }
}
