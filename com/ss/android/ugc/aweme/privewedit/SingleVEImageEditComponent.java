package com.ss.android.ugc.aweme.privewedit;

import X.AbstractC2274651Dts;
import X.AbstractRunnableC721740SCr;
import X.C0S7H;
import X.C0S7I;
import X.C0SD9;
import X.C0SZX;
import X.C2268221DjV;
import X.C706770RhA;
import X.C721660SCj;
import X.C721670SCk;
import X.C732490ShY;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC726790SWc;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.graphics.ScaleRectF;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.privewedit.task.ImageEditingPreviewTask;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SingleVEImageEditComponent extends LogicComponent<C0S7H> implements C0S7H, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final VideoPublishEditModel d;
    public final InterfaceC726790SWc e;
    public final SingleVEImageEditScene f;
    public final Lazy g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0S7H
    public final ScaleRectF B6() {
        return this.f.B6();
    }

    @Override // X.C0S7H
    public final C0SD9 uo0() {
        return this.f.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.b.add(this.c, this.f, SingleVEImageEditScene.class.getName());
    }

    @Override // X.C0S7H
    public final void s80() {
        String filterFolder;
        C0SD9 c0sd9;
        SingleVEImageEditScene singleVEImageEditScene = this.f;
        FilterBean filterBean = singleVEImageEditScene.r;
        if (filterBean != null && (filterFolder = filterBean.getFilterFolder()) != null && (c0sd9 = singleVEImageEditScene.e) != null) {
            c0sd9.LJJIJIL(filterFolder);
        }
        singleVEImageEditScene.r = null;
        C0SD9 c0sd92 = singleVEImageEditScene.e;
        if (c0sd92 != null) {
            c0sd92.LJJIJIIJI(null, false);
        }
    }

    @Override // X.C0S7H
    public final C721670SCk mv0() {
        SingleVEImageEditScene singleVEImageEditScene = this.f;
        singleVEImageEditScene.getClass();
        int i = singleVEImageEditScene.k;
        int i2 = singleVEImageEditScene.l;
        int i3 = (i2 - singleVEImageEditScene.j) / 2;
        C721670SCk c721670SCk = new C721670SCk(i, i2, i3, i3, 12);
        C721660SCj c721660SCjLLJJJ = singleVEImageEditScene.LLJJJ();
        if (c721660SCjLLJJJ != null) {
            c721670SCk.LIZLLL = (int) c721660SCjLLJJJ.LJII;
            c721670SCk.LIZJ = (int) c721660SCjLLJJJ.LJI;
        }
        return c721670SCk;
    }

    @Override // X.C0S7H
    public final int zR0() {
        int i;
        C721660SCj c721660SCjLJJJJJL;
        SingleVEImageEditScene singleVEImageEditScene = this.f;
        singleVEImageEditScene.getClass();
        int iLJIIIZ = C706770RhA.LJIIIZ(C2268221DjV.LIZIZ());
        C0SD9 c0sd9 = singleVEImageEditScene.e;
        if (c0sd9 != null && (c721660SCjLJJJJJL = c0sd9.LJJJJJL(false, false)) != null) {
            i = (int) c721660SCjLJJJJJL.LJI;
        } else {
            i = 0;
        }
        if (i > 0 && iLJIIIZ > 0 && iLJIIIZ >= i) {
            int i2 = (iLJIIIZ - i) / 2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Image ContainerDeltaX: ");
            sb.append(i2);
            sb.append(" ScreenWidth: ");
            sb.append(iLJIIIZ);
            sb.append(" SurfaceWidth: ");
            sb.append(i);
            ToolsLogUtil.LIZ(StringBuilderCache.release(sb));
            return i2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Image ScreenWidth: ");
        sb2.append(iLJIIIZ);
        sb2.append(" SurfaceWidth: ");
        sb2.append(i);
        ToolsLogUtil.LIZ(StringBuilderCache.release(sb2));
        return 0;
    }

    @Override // X.C0S7H
    public final void g8(boolean z) {
        this.f.g8(true);
    }

    @Override // X.C0S7H
    public final void Xx0(float f) {
        SingleVEImageEditScene singleVEImageEditScene = this.f;
        FilterBean filterBean = singleVEImageEditScene.r;
        if (filterBean != null) {
            singleVEImageEditScene.Cu0(filterBean, true, f);
        }
    }

    @Override // X.C0S7H
    public final void m30(int i) {
        C0SD9 c0sd9 = this.f.e;
        if (c0sd9 != null) {
            c0sd9.LIZ(i);
            c0sd9.LJJJI(null, false);
        }
    }

    @Override // X.C0S7H
    public final float[] pB(int i) {
        C0SD9 c0sd9 = this.f.e;
        if (c0sd9 != null) {
            return c0sd9.LJIJJ(i, true);
        }
        return null;
    }

    @Override // X.C0S7H
    public final Bitmap fn0(Bitmap bitmap) {
        int[] iArrLJJIJ;
        Integer numLJJI;
        SingleVEImageEditScene singleVEImageEditScene = this.f;
        C0SD9 c0sd9 = singleVEImageEditScene.e;
        if (c0sd9 == null || (iArrLJJIJ = c0sd9.LJJIJ()) == null) {
            return null;
        }
        for (int i : iArrLJJIJ) {
            if (i == 0) {
                return null;
            }
        }
        if (bitmap != null) {
            C0SD9 c0sd92 = singleVEImageEditScene.e;
            if (c0sd92 != null && (numLJJI = c0sd92.LJJI(-1, -1, bitmap)) != null && numLJJI.intValue() == 0) {
                return bitmap;
            }
            C0SD9 c0sd93 = singleVEImageEditScene.e;
            if (c0sd93 == null) {
                return null;
            }
            return c0sd93.LJIILL();
        }
        C0SD9 c0sd94 = singleVEImageEditScene.e;
        if (c0sd94 == null) {
            return null;
        }
        return c0sd94.LJIILL();
    }

    @Override // X.C0S7H
    public final float[] pj1(int i) {
        float[] fArrLJIJJ;
        C0SD9 c0sd9 = this.f.e;
        if (c0sd9 == null || (fArrLJIJJ = c0sd9.LJIJJ(i, true)) == null) {
            return null;
        }
        float f = fArrLJIJJ[2];
        float f2 = fArrLJIJJ[1];
        float f3 = fArrLJIJJ[3];
        return new float[]{f - fArrLJIJJ[0], f2 - f3, (f + fArrLJIJJ[0]) * 0.5f, (fArrLJIJJ[1] + f3) * 0.5f};
    }

    @Override // X.C0S7H
    public final void Dw0(float f, int i) {
        C0SD9 c0sd9 = this.f.e;
        if (c0sd9 != null) {
            c0sd9.LJ(i, f);
        }
    }

    @Override // X.C0S7H
    public final void sq(float f, int i) {
        C0SD9 c0sd9 = this.f.e;
        if (c0sd9 != null) {
            c0sd9.LJJIIJ(i, f);
        }
    }

    @Override // X.C0S7H
    public final void Cu0(FilterBean filter, boolean z, float f) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.f.Cu0(filter, true, f);
    }

    @Override // X.C0S7H
    public final void gx(float f, float f2, int i) {
        C0SD9 c0sd9 = this.f.e;
        if (c0sd9 != null) {
            c0sd9.LJIL(i, f, f2);
            c0sd9.LJJJI(null, false);
        }
    }

    @Override // X.C0S7H
    public final void MB0(Pair<Integer, ImageEditBean> editInfo, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(editInfo, "editInfo");
        this.f.LLJJL(editInfo.getSecond(), editInfo.getFirst().intValue(), z, function0);
    }

    @Override // X.C0S7H
    public final void Gr0(ImageEditBean imageEditBean, boolean z, Function1<? super Bitmap, Unit> exportSuccess) {
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        Intrinsics.checkNotNullParameter(exportSuccess, "exportSuccess");
        C0SZX c0szx = (C0SZX) this.g.getValue();
        ImageEditingPreviewTask imageEditingPreviewTask = new ImageEditingPreviewTask(this.d, z, imageEditBean, (C0SZX) this.g.getValue(), new ALambdaS886S0100000_2(exportSuccess, (Function1<? super Bitmap, Unit>) 330));
        c0szx.getClass();
        synchronized (c0szx) {
            ArrayList arrayList = new ArrayList();
            Iterator<Runnable> it = c0szx.LIZJ.iterator();
            while (it.hasNext()) {
                Runnable next = it.next();
                if (Intrinsics.areEqual(next.getClass(), ImageEditingPreviewTask.class)) {
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.image.task.BaseTask");
                    if (Intrinsics.areEqual(((AbstractRunnableC721740SCr) next).LIZ(), imageEditingPreviewTask.f)) {
                        arrayList.add(next);
                    }
                }
            }
            c0szx.LIZJ.removeAll(arrayList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add BaseTask: ");
            sb.append(imageEditingPreviewTask.f);
            sb.append(' ');
            StringBuilderCache.release(sb);
            c0szx.LIZJ.add(imageEditingPreviewTask);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("readyAsyncCalls size ");
            sb2.append(c0szx.LIZJ.size());
            StringBuilderCache.release(sb2);
        }
        c0szx.LIZJ();
    }

    public SingleVEImageEditComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, VideoPublishEditModel editModel, C732490ShY gestureService, C0S7I config) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.i85;
        this.d = editModel;
        this.e = gestureService;
        this.f = new SingleVEImageEditScene(editModel, gestureService, diContainer, config);
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(72));
    }
}
