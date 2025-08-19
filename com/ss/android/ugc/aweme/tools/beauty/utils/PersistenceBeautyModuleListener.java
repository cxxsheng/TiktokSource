package com.ss.android.ugc.aweme.tools.beauty.utils;

import X.InterfaceC1393770mGS;
import X.InterfaceC690730QwO;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.commentsticker.RecordCommentStickerComponent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.beauty.service.impl.BeautyMobHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PersistenceBeautyModuleListener implements InterfaceC1393770mGS {
    public final ObjectContainer LIZ;
    public final InterfaceC1393770mGS LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC1393770mGS
    public final void LIZ(boolean z) {
        this.LIZIZ.LIZ(z);
    }

    @Override // X.InterfaceC1393770mGS
    public final void LJ(List oldPaths, List newPaths) {
        Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
        Intrinsics.checkNotNullParameter(newPaths, "newPaths");
        this.LIZIZ.LJ(oldPaths, newPaths);
    }

    @Override // X.InterfaceC1393770mGS
    public final void LJFF(List paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        this.LIZIZ.LJFF(paths);
    }

    @Override // X.InterfaceC1393770mGS
    public final int[] checkComposerNodeExclusion(String nodePath, String nodeKey) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
        return this.LIZIZ.checkComposerNodeExclusion(nodePath, nodeKey);
    }

    @Override // X.InterfaceC1393770mGS
    public final void updateComposerNode(String path, String nodeTag, float f) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        this.LIZIZ.updateComposerNode(path, nodeTag, f);
    }

    @Override // X.InterfaceC1393770mGS
    public final void onDismiss() {
        this.LIZIZ.onDismiss();
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.LIZ.LJIILIIL(null, InterfaceC690730QwO.class);
        if (interfaceC690730QwO != null) {
            interfaceC690730QwO.Qb(true);
        }
    }

    @Override // X.InterfaceC1393770mGS
    public final void onShow() {
        this.LIZIZ.onShow();
        RecordCommentStickerComponent recordCommentStickerComponent = (RecordCommentStickerComponent) this.LIZ.LJIILIIL(null, RecordCommentStickerComponent.class);
        if (recordCommentStickerComponent != null) {
            recordCommentStickerComponent.S9();
        }
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.LIZ.LJIILIIL(null, InterfaceC690730QwO.class);
        if (interfaceC690730QwO != null) {
            interfaceC690730QwO.Qb(false);
        }
        ShortVideoContext shortVideoContext = (ShortVideoContext) this.LIZ.LJIILIIL(null, ShortVideoContext.class);
        if (shortVideoContext != null) {
            BeautyMobHelper.LIZIZ(shortVideoContext);
        }
    }

    public PersistenceBeautyModuleListener(ObjectContainer diContainer, InterfaceC1393770mGS listener) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = diContainer;
        this.LIZIZ = listener;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(497));
    }
}
