package org.eclipse.mat.snapshot.model;

import java.io.Serializable;
import java.util.List;
import org.eclipse.mat.snapshot.ISnapshot;

/* loaded from: classes49.dex */
public interface IObject extends Serializable {

    public interface Type {
    }

    String getClassSpecificName();

    IClass getClazz();

    String getDisplayName();

    GCRootInfo[] getGCRootInfo();

    long getObjectAddress();

    int getObjectId();

    List<NamedReference> getOutboundReferences();

    long getRetainedHeapSize();

    ISnapshot getSnapshot();

    String getTechnicalName();

    int getUsedHeapSize();

    Object resolveValue(String str);
}
