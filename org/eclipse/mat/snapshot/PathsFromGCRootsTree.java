package org.eclipse.mat.snapshot;

import java.util.HashMap;

/* loaded from: classes37.dex */
public final class PathsFromGCRootsTree {
    public int[] objectIds;
    public HashMap<Integer, PathsFromGCRootsTree> objectInboundReferers;
    public int ownId;

    public int[] getObjectIds() {
        return this.objectIds;
    }

    public int getOwnId() {
        return this.ownId;
    }

    public PathsFromGCRootsTree getBranch(int i) {
        return this.objectInboundReferers.get(Integer.valueOf(i));
    }

    public PathsFromGCRootsTree(int i, HashMap<Integer, PathsFromGCRootsTree> map, int[] iArr) {
        this.ownId = i;
        this.objectInboundReferers = map;
        this.objectIds = iArr;
    }
}
