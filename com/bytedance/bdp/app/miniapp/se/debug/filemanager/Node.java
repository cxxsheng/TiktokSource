package com.bytedance.bdp.app.miniapp.se.debug.filemanager;

import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class Node {
    public final File LIZ;
    public final int LIZIZ;
    public final Node LIZJ;
    public final int LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public final Lazy LJI;

    public final List<Node> LIZIZ() {
        return (List) this.LJ.getValue();
    }

    public final String LIZJ() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-name>(...)");
        return (String) value;
    }

    public final boolean LIZLLL() {
        if (!this.LIZ.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = this.LIZ.listFiles();
        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "mContent.listFiles()");
        if (fileArrListFiles.length != 0) {
            return false;
        }
        return true;
    }

    public final void LIZ() {
        Node node;
        File[] fileArrListFiles = this.LIZ.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    node = new Node(file, this.LIZIZ + 1, this, 0);
                } else {
                    node = new Node(file, this.LIZIZ + 1, this, 1);
                }
                LIZIZ().add(node);
            }
        }
    }

    public Node(File mContent, int i, Node node, int i2) {
        Intrinsics.checkNotNullParameter(mContent, "mContent");
        this.LIZ = mContent;
        this.LIZIZ = i;
        this.LIZJ = node;
        this.LIZLLL = i2;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(48));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 112));
    }
}
