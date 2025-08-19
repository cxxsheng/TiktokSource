package org.eclipse.mat.snapshot;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes48.dex */
public final class ExcludedReferencesDescriptor {
    public Set<String> fields;
    public int[] objectIds;

    public Set<String> getFields() {
        return this.fields;
    }

    public int[] getObjectIds() {
        return this.objectIds;
    }

    public boolean contains(int i) {
        if (Arrays.binarySearch(this.objectIds, i) >= 0) {
            return true;
        }
        return false;
    }

    public ExcludedReferencesDescriptor(int[] iArr, String... strArr) {
        this(iArr, new HashSet(Arrays.asList(strArr)));
    }

    public ExcludedReferencesDescriptor(int[] iArr, Set<String> set) {
        this.fields = set;
        this.objectIds = iArr;
        Arrays.sort(iArr);
    }
}
