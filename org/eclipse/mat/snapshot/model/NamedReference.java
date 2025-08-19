package org.eclipse.mat.snapshot.model;

import org.eclipse.mat.snapshot.ISnapshot;

/* loaded from: classes49.dex */
public class NamedReference extends ObjectReference {
    public static final long serialVersionUID = 1;
    public String name;

    public String getName() {
        return this.name;
    }

    public NamedReference(ISnapshot iSnapshot, long j, String str) {
        super(iSnapshot, j);
        this.name = str;
    }
}
