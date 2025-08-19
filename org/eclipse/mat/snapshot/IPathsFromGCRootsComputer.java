package org.eclipse.mat.snapshot;

import java.util.Collection;

/* loaded from: classes49.dex */
public interface IPathsFromGCRootsComputer {
    int[] getNextShortestPath();

    PathsFromGCRootsTree getTree(Collection<int[]> collection);
}
