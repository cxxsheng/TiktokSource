package com.ss.android.ugc.gamora.editor.image.simple;

import X.C0S53;
import X.C0S7O;
import X.C0S7Q;
import X.C0SD6;
import X.C0SD9;
import X.C0SDY;
import X.C1G59;
import X.C20845416av;
import X.C2312821FYf;
import X.C719870S5m;
import X.C732490ShY;
import X.C735980SnB;
import X.InterfaceC719890S5o;
import X.InterfaceC720500S7x;
import X.InterfaceC721820SCz;
import X.InterfaceC734820SlJ;
import X.InterfaceC736600SoB;
import android.graphics.RectF;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.ies.nleimage.jni.ResourceHandler;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.image.ImageEditItemScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SimpleImageEditItemScene extends ImageEditItemScene implements InterfaceC721820SCz {
    public final Lazy H0;
    public final Lazy L0;
    public final Lazy P0;
    public final Lazy V0;

    /* renamed from: X, reason: collision with root package name */
    public final C0S7Q f13848X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f13849Y;
    public final Lazy Z;
    public final Lazy b1;

    public final C735980SnB LLLLLZL() {
        return (C735980SnB) this.L0.getValue();
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene, X.InterfaceC1777660wFd
    public final void LJFF() {
        InterfaceC719890S5o interfaceC719890S5o = (InterfaceC719890S5o) this.H0.getValue();
        if (interfaceC719890S5o != null && interfaceC719890S5o.yJ()) {
            LLLJL(false);
        } else {
            LLLJL(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final List<InterfaceC734820SlJ> LLJJJ() {
        List<InterfaceC734820SlJ> listLLJJJ = super.LLJJJ();
        List<InterfaceC734820SlJ> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.V0.getValue());
        listMutableListOf.addAll(listLLJJJ);
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final void LLLIZZ() {
        super.LLLIZZ();
        this.c.LJ((C2312821FYf) this.P0.getValue());
        LLLFF().LJI(new InterfaceC736600SoB() { // from class: X.0SCn
            @Override // X.InterfaceC736600SoB
            public final void LJZL(int i, BaseSticker baseSticker, String packUuid) {
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
            }

            @Override // X.InterfaceC736600SoB
            public final void LJLLLLLL() {
                this.a.LLLLLZL().LIZJ();
            }

            @Override // X.InterfaceC736600SoB
            public final void LLJLIL(BaseSticker baseSticker, String str) {
                C721720SCp.LIZJ(baseSticker, str);
            }

            @Override // X.InterfaceC736600SoB
            public final void LLLLLJIL(BaseSticker baseSticker, String str) {
                C721720SCp.LIZIZ(baseSticker, str);
            }
        });
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final C0SD9 LLLLIILL() {
        C0SD6 c0sd6 = new C0SD6();
        c0sd6.LJII = true;
        c0sd6.LJI = true;
        ResourceHandler handler = (ResourceHandler) this.Z.getValue();
        Intrinsics.checkNotNullParameter(handler, "handler");
        c0sd6.LJIIIZ = handler;
        return c0sd6.LIZ();
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene, X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.LIZ((C2312821FYf) this.P0.getValue());
    }

    @Override // X.InterfaceC721820SCz
    public final void LJJJZ() {
        if (getSceneContext() != null) {
            ImageEditItemScene.ScaleType scaleType = ImageEditItemScene.ScaleType.FIT_WIDTH;
            RectF rectF = this.f13833t;
            if (rectF == null) {
                Intrinsics.throwUninitializedPropertyAccessException("surfaceVisibleRect");
                rectF = null;
            }
            LLLLLLZZ(scaleType, rectF);
            C0SD9 c0sd9 = this.R;
            if (c0sd9 != null) {
                c0sd9.LJJIZ();
            }
        }
        C719870S5m.LIZJ.LIZ("[ImageEditItemScene:onSurfaceRecreate]");
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final void LLLJIL(C0SD9 c0sd9) {
        if (c0sd9 != null) {
            c0sd9.destory();
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final void LLLLLL(boolean z) {
        if (!this.f13849Y) {
            C1G59.LJIILIIL(C20845416av.LIZIZ, "restore image template");
            this.f13848X.f7(new ALambdaS901S0100000_17(this, 823));
            this.f13849Y = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleImageEditItemScene(VideoPublishEditModel model, InterfaceC720500S7x editFilterIndicatorApi, C732490ShY gestureService, C0S53 editCallback, C0S7O templateCallBack) {
        super(model, editFilterIndicatorApi, gestureService, editCallback);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(editFilterIndicatorApi, "editFilterIndicatorApi");
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        Intrinsics.checkNotNullParameter(templateCallBack, "templateCallBack");
        this.f13848X = templateCallBack;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.Z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS315S0000000_17.get$arr$(368));
        this.H0 = GamoraAlsExtKt.LIZIZ(this, InterfaceC719890S5o.class);
        this.L0 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 973));
        this.P0 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 972));
        this.V0 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 971));
        this.b1 = GamoraAlsExtKt.LIZIZ(this, C0SDY.class);
    }
}
