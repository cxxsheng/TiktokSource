package org.eclipse.mat.snapshot;

/* loaded from: classes49.dex */
public class SnapshotFormat {
    public String[] fileExtensions;
    public String name;

    public String[] getFileExtensions() {
        return this.fileExtensions;
    }

    public String getName() {
        return this.name;
    }

    public SnapshotFormat(String str, String[] strArr) {
        this.fileExtensions = strArr;
        this.name = str;
    }
}
