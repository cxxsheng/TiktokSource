package com.ss.android.ugc.aweme.share.config;

import java.io.Serializable;

/* loaded from: classes38.dex */
public abstract class QrCodeMessage implements Serializable {
    public final String objectId;
    public int schemaType;

    public final String getObjectId() {
        return this.objectId;
    }

    public final int getSchemaType() {
        return this.schemaType;
    }

    public final void setSchemaType(int i) {
        this.schemaType = i;
    }

    public QrCodeMessage(int i, String str) {
        this.schemaType = i;
        this.objectId = str;
    }
}
