package com.ss.android.ugc.aweme.tools.infini.core.transfer;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public abstract class OperationTransferScene {
    public final String LIZ;

    public static final class Any extends OperationTransferScene {
        public static final Any LIZIZ = new Any();

        public Any() {
            super("任意场景");
        }
    }

    public static final class HDPhotoScene extends OperationTransferScene {
        public static final HDPhotoScene LIZIZ = new HDPhotoScene();

        public HDPhotoScene() {
            super("高清拍照");
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(')');
        sb.append(getClass().getSimpleName());
        return StringBuilderCache.release(sb);
    }

    public OperationTransferScene(String str) {
        this.LIZ = str;
    }
}
