package org.eclipse.mat.parser.model;

import org.eclipse.mat.snapshot.model.GCRootInfo;

/* loaded from: classes49.dex */
public final class XGCRootInfo extends GCRootInfo {
    public static final long serialVersionUID = 1;

    public void setContextId(int i) {
        this.contextId = i;
    }

    public void setObjectId(int i) {
        this.objectId = i;
    }

    public XGCRootInfo(long j, long j2, int i) {
        super(j, j2, i);
    }
}
