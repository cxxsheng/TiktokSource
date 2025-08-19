package org.eclipse.mat.parser.model;

import java.util.Date;
import org.eclipse.mat.snapshot.SnapshotInfo;

/* loaded from: classes49.dex */
public final class XSnapshotInfo extends SnapshotInfo {
    public static final long serialVersionUID = 3;

    public XSnapshotInfo() {
        super(null, null, null, 0, null, 0, 0, 0, 0, 0L);
    }

    public void setIdentifierSize(int i) {
        this.identifierSize = i;
    }

    public void setJvmInfo(String str) {
        this.jvmInfo = str;
    }

    public void setNumberOfClassLoaders(int i) {
        this.numberOfClassLoaders = i;
    }

    public void setNumberOfClasses(int i) {
        this.numberOfClasses = i;
    }

    public void setNumberOfGCRoots(int i) {
        this.numberOfGCRoots = i;
    }

    public void setNumberOfObjects(int i) {
        this.numberOfObjects = i;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setPrefix(String str) {
        this.prefix = str;
    }

    public void setUsedHeapSize(long j) {
        this.usedHeapSize = j;
    }

    public void setCreationDate(Date date) {
        this.creationDate = new Date(date.getTime());
    }
}
