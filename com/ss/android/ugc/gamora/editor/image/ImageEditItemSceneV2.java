package com.ss.android.ugc.gamora.editor.image;

import X.C0SCU;
import X.C0SD9;
import X.C513470JyA;
import X.C548980LYf;
import X.C620802Nn;
import X.C721660SCj;
import X.C721710SCo;
import X.C721750SCs;
import X.C734120SkB;
import X.InterfaceC719780S5d;
import X.InterfaceC720500S7x;
import X.InterfaceC726790SWc;
import X.InterfaceC734140SkD;
import X.InterfaceC737380SpR;
import X.SurfaceHolderCallbackC721610SCe;
import Y.AObjectS151S0100000_13;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.EditPerfMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.gamora.editor.image.ImageEditItemSceneV2;
import com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper;
import com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$attachImageEditor$$inlined$attachLaunch$1;
import com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$detachImageEditor$lambda$8$$inlined$attachLaunch$1;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* loaded from: classes10.dex */
public final class ImageEditItemSceneV2 extends ImageEditItemScene {
    public static final Map<String, C721660SCj> T1 = new LinkedHashMap();
    public Job C1;
    public SurfaceView H0;
    public boolean H1;
    public boolean L0;
    public boolean L1;
    public final Lazy P0;
    public boolean P1;
    public final Lazy V0;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f13835X;

    /* renamed from: Y, reason: collision with root package name */
    public final CoroutineScope f13836Y;
    public ImageEditBean Z;
    public final SurfaceHolderCallbackC721610SCe b1;
    public ImageView g1;
    public ImageEditHelper.Previews.Preview p1;
    public boolean u1;
    public final Lazy v1;
    public final ImageEditItemSceneV2 x1;
    public Job y1;

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene, X.InterfaceC1777640wFb
    public final void LLIIIL() {
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final void LLLILZJ(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final void LLLJIL(C0SD9 c0sd9) {
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene, X.InterfaceC1777640wFb
    public final void onSurfaceChanged(int i, int i2) {
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene, X.InterfaceC1777640wFb
    public final void onSurfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final void LLLILZLLLI() {
        super.LLLILZLLLI();
        this.H1 = false;
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final void LLLIZZ() {
        super.LLLIZZ();
        this.H1 = true;
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final C0SD9 LLLLIILL() {
        "This is not supposed to be invoked any more.".toString();
        throw new IllegalStateException("This is not supposed to be invoked any more.");
    }

    public final ImageEditHelper LLLLZLLIL() {
        return (ImageEditHelper) this.v1.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        super.onStart();
        if (this.f13835X) {
            LLLZ();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        ImageView imageView = this.g1;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewImageView");
            imageView = null;
        }
        imageView.setImageBitmap(null);
        ImageEditHelper.Previews.Preview preview = this.p1;
        if (preview != null) {
            preview.removeObservers(this);
        }
        this.p1 = null;
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final void LLLLLLLLLL() {
        if (this.R != null && this.s) {
            ImageEditBean imageEditBean = this.Z;
            if (imageEditBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bean");
                imageEditBean = null;
            }
            ArrayList<ImageStickerItemModel> stickers = imageEditBean.getStickerInfo().getStickers();
            stickers.clear();
            stickers.addAll(C734120SkB.LIZIZ(LLLFF().LJLLI()));
            int i = C721710SCo.LIZJ;
        }
    }

    public final void LLLZ() {
        if (this.p1 != null) {
            return;
        }
        ImageEditHelper imageEditHelperLLLLZLLIL = LLLLZLLIL();
        ImageEditBean imageBean = this.Z;
        if (imageBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bean");
            imageBean = null;
        }
        imageEditHelperLLLLZLLIL.getClass();
        Intrinsics.checkNotNullParameter(imageBean, "imageBean");
        ImageEditHelper.Previews previews = imageEditHelperLLLLZLLIL.j;
        previews.getClass();
        ImageEditHelper.Previews.Preview previewLIZ = previews.LIZ(imageBean, null);
        int i = C721710SCo.LIZJ;
        previewLIZ.observe(this, new C513470JyA(new ALambdaS901S0100000_17(this, 804)));
        this.p1 = previewLIZ;
    }

    public final void LLLZLZ() {
        int i = C721710SCo.LIZJ;
        if (this.Z != null && this.l > 0 && this.f13832m > 0) {
            LLLZI();
            ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 924);
            if (this.z) {
                aLambdaS848S0100000_17.invoke();
            } else {
                if (this.w || this.R == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(this.f13836Y, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ImageEditItemSceneV2$tryRestoreEditorRender$2(aLambdaS848S0100000_17, null), 2, null);
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemSceneV2#");
        int iHashCode = hashCode();
        CharsKt.checkRadix(36);
        String string = Integer.toString(iHashCode, 36);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        sb.append('[');
        sb.append(this.n);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final void LLLL() {
        if (SceneExtensionsKt.LIZIZ(this)) {
            return;
        }
        LLLLLLZ();
        if (this.F != null) {
            C620802Nn.LIZ(new ALambdaS848S0100000_17((ImageEditItemScene) this, 917));
        }
        if (this.p) {
            LLJZIJLIL().hide();
        }
        LLLFF().LJJIJ(new ALambdaS848S0100000_17(this, 922));
        InterfaceC719780S5d interfaceC719780S5dLLLIIL = LLLIIL();
        if (interfaceC719780S5dLLLIIL != null) {
            interfaceC719780S5dLLLIIL.bV(this);
        }
        InterfaceC719780S5d interfaceC719780S5dLLLIIL2 = LLLIIL();
        if (interfaceC719780S5dLLLIIL2 != null) {
            interfaceC719780S5dLLLIIL2.I90(B6(), true);
        }
        InterfaceC719780S5d interfaceC719780S5dLLLIIL3 = LLLIIL();
        if (interfaceC719780S5dLLLIIL3 != null) {
            interfaceC719780S5dLLLIIL3.LJJIJLIJ();
        }
        this.p = false;
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final C721660SCj LLLLIILLL() {
        C721660SCj c721660SCjLLLLIILLL = super.LLLLIILLL();
        if (c721660SCjLLLLIILLL != null && c721660SCjLLLLIILLL.LJI > 0.0f && c721660SCjLLLLIILLL.LJII > 0.0f) {
            Map<String, C721660SCj> map = T1;
            ImageEditBean imageEditBean = this.Z;
            if (imageEditBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bean");
                imageEditBean = null;
            }
            map.put(imageEditBean.getEditPath(), LLLLZI(c721660SCjLLLLIILLL));
            return c721660SCjLLLLIILLL;
        }
        Map<String, C721660SCj> map2 = T1;
        ImageEditBean imageEditBean2 = this.Z;
        if (imageEditBean2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bean");
            imageEditBean2 = null;
        }
        C721660SCj c721660SCj = (C721660SCj) ((LinkedHashMap) map2).get(imageEditBean2.getEditPath());
        if (c721660SCj == null) {
            return null;
        }
        return LLLLZI(c721660SCj);
    }

    public final void LLLLLZIL() {
        if (this.y1 == null && this.R == null && isVisible() && this.Z != null && this.L0 && this.l > 0 && this.f13832m > 0) {
            int i = C721710SCo.LIZJ;
            ImageEditHelper imageEditHelperLLLLZLLIL = LLLLZLLIL();
            ImageEditItemSceneV2 owner = this.x1;
            ImageEditBean imageBean = this.Z;
            Job job = null;
            if (imageBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bean");
                imageBean = null;
            }
            ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 803);
            imageEditHelperLLLLZLLIL.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(imageBean, "imageBean");
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(imageEditHelperLLLLZLLIL.c, null, null, new ImageEditHelper$attachImageEditor$$inlined$attachLaunch$1(imageEditHelperLLLLZLLIL, null, imageEditHelperLLLLZLLIL, owner, imageBean, aLambdaS901S0100000_17), 3, null);
            if (jobLaunch$default.isActive()) {
                job = jobLaunch$default;
            }
            this.y1 = job;
        }
    }

    public final void LLLLZIL() {
        Job jobLaunch$default;
        int i = C721710SCo.LIZJ;
        JobKt.cancelChildren(this.f13836Y.getCoroutineContext(), new CancellationException("detachImageEditor"));
        Job job = this.y1;
        if (job != null) {
            job.cancel(new CancellationException("detachImageEditor"));
        }
        Job job2 = null;
        this.y1 = null;
        if (this.C1 == null && this.R != null) {
            LLLLLLLLLL();
            C0SD9 c0sd9 = this.R;
            if (c0sd9 != null) {
                c0sd9.LJJJ();
                c0sd9.LJJJJL();
            }
            this.R = null;
            ImageEditHelper imageEditHelperLLLLZLLIL = LLLLZLLIL();
            ImageEditItemSceneV2 owner = this.x1;
            SurfaceView surfaceView = this.H0;
            if (surfaceView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
                surfaceView = null;
            }
            Surface surface = surfaceView.getHolder().getSurface();
            Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
            ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 920);
            imageEditHelperLLLLZLLIL.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            C548980LYf c548980LYf = imageEditHelperLLLLZLLIL.h;
            if (c548980LYf != null && Intrinsics.areEqual(c548980LYf.LIZ, owner) && (jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(imageEditHelperLLLLZLLIL.c, null, null, new ImageEditHelper$detachImageEditor$lambda$8$$inlined$attachLaunch$1(imageEditHelperLLLLZLLIL, null, imageEditHelperLLLLZLLIL, c548980LYf, surface, aLambdaS848S0100000_17), 3, null)) != null) {
                if (jobLaunch$default.isActive()) {
                    job2 = jobLaunch$default;
                }
            } else {
                aLambdaS848S0100000_17.invoke();
            }
            this.C1 = job2;
        }
    }

    public final void LLLZI() {
        if (!this.L1) {
            C721660SCj c721660SCjLLLLIILLL = LLLLIILLL();
            int i = C721710SCo.LIZJ;
            if (c721660SCjLLLLIILLL != null && c721660SCjLLLLIILLL.LJI > 0.0f && c721660SCjLLLLIILLL.LJII > 0.0f) {
                ImageEditBean imageEditBean = this.Z;
                if (imageEditBean == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bean");
                    imageEditBean = null;
                }
                ArrayList<ImageStickerItemModel> stickers = imageEditBean.getStickerInfo().getStickers();
                ArrayList arrayList = new ArrayList();
                Iterator<ImageStickerItemModel> it = stickers.iterator();
                while (it.hasNext()) {
                    ImageStickerItemModel next = it.next();
                    if (next.getType() == 2) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(C734120SkB.LJI((ImageStickerItemModel) it2.next()));
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    TextStickerModel textStickerModel = (TextStickerModel) it3.next();
                    ((InterfaceC737380SpR) this.f13830J.getValue()).tE0(textStickerModel, null, new ALambdaS490S0200000_17(this, textStickerModel, 405));
                }
                LLLLLLLLL();
                int i2 = C721710SCo.LIZJ;
                this.L1 = true;
            }
        }
    }

    public static C721750SCs LLLLLZL(C721750SCs c721750SCs) {
        C721750SCs c721750SCs2 = new C721750SCs();
        c721750SCs2.LIZ = c721750SCs.LIZ;
        c721750SCs2.LIZIZ = c721750SCs.LIZIZ;
        return c721750SCs2;
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene, X.AbstractC2201941Azt
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            LLLLLZIL();
        } else {
            LLLLZIL();
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene
    public final void LLLJL(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.LLLJL(z);
        BuildersKt__Builders_commonKt.launch$default(this.f13836Y, null, null, new ImageEditItemSceneV2$onLayerReady$1(this, jCurrentTimeMillis, System.currentTimeMillis(), null), 3, null);
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene, X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (VideoPublishEditModelExt.LJJLIIIJJI(this.a)) {
            ((InterfaceC734140SkD) this.K.getValue()).C51().observe(this, new AObjectS151S0100000_13(this, 117));
        }
    }

    public static C721660SCj LLLLZI(C721660SCj c721660SCj) {
        C721660SCj c721660SCj2 = new C721660SCj();
        C721750SCs pointlu = c721660SCj.LIZ;
        Intrinsics.checkNotNullExpressionValue(pointlu, "pointlu");
        c721660SCj2.LIZ = LLLLLZL(pointlu);
        C721750SCs pointld = c721660SCj.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(pointld, "pointld");
        c721660SCj2.LIZIZ = LLLLLZL(pointld);
        C721750SCs pointrd = c721660SCj.LIZJ;
        Intrinsics.checkNotNullExpressionValue(pointrd, "pointrd");
        c721660SCj2.LIZJ = LLLLLZL(pointrd);
        C721750SCs pointru = c721660SCj.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(pointru, "pointru");
        c721660SCj2.LIZLLL = LLLLLZL(pointru);
        C721750SCs position = c721660SCj.LJ;
        Intrinsics.checkNotNullExpressionValue(position, "position");
        c721660SCj2.LJ = LLLLLZL(position);
        C721750SCs scaleXY = c721660SCj.LJFF;
        Intrinsics.checkNotNullExpressionValue(scaleXY, "scaleXY");
        c721660SCj2.LJFF = LLLLLZL(scaleXY);
        c721660SCj2.LJI = c721660SCj.LJI;
        c721660SCj2.LJII = c721660SCj.LJII;
        c721660SCj2.LJIIIIZZ = c721660SCj.LJIIIIZZ;
        c721660SCj2.LJIIIZ = c721660SCj.LJIIIZ;
        return c721660SCj2;
    }

    public final void LLLZIL(boolean z) {
        if (this.g1 == null) {
            return;
        }
        ImageView imageView = null;
        if (z) {
            LLLIILIL().setVisibility(4);
            LLJLLL().setVisibility(4);
            ImageView imageView2 = this.g1;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewImageView");
            } else {
                imageView = imageView2;
            }
            imageView.setVisibility(0);
            return;
        }
        LLLLLLZ();
        LLLIILIL().setVisibility(0);
        LLJLLL().setVisibility(0);
        ImageView imageView3 = this.g1;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewImageView");
        } else {
            imageView = imageView3;
        }
        imageView.setVisibility(4);
    }

    public final void LLLZIIL(int i, ImageEditBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.i = bean;
        this.n = i;
        this.Z = bean;
        LLLLLZIL();
    }

    @Override // com.ss.android.ugc.gamora.editor.image.ImageEditItemScene, com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.lfk);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        SurfaceView surfaceView = (SurfaceView) viewRequireViewById;
        SurfaceHolder holder = surfaceView.getHolder();
        SurfaceHolderCallbackC721610SCe surfaceHolderCallbackC721610SCe = this.b1;
        if (surfaceHolderCallbackC721610SCe != null) {
            CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC721610SCe);
        }
        holder.addCallback(surfaceHolderCallbackC721610SCe);
        this.H0 = surfaceView;
        View viewRequireViewById2 = requireViewById(R.id.is2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.g1 = (ImageView) viewRequireViewById2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0SCe] */
    public ImageEditItemSceneV2(final VideoPublishEditModel model, InterfaceC720500S7x editFilterIndicatorApi, InterfaceC726790SWc gestureService, C0SCU callback, boolean z) {
        super(model, editFilterIndicatorApi, gestureService, callback);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(editFilterIndicatorApi, "editFilterIndicatorApi");
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f13835X = z;
        this.f13836Y = CoroutineScopeKt.plus(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate());
        this.P0 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(828));
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 923));
        this.b1 = new SurfaceHolder.Callback() { // from class: X.0SCe
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                ImageEditItemSceneV2 imageEditItemSceneV2 = this.a;
                int i = C721710SCo.LIZJ;
                imageEditItemSceneV2.L0 = false;
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    ImageEditItemSceneV2 imageEditItemSceneV2 = this.a;
                    int i = C721710SCo.LIZJ;
                    imageEditItemSceneV2.L0 = true;
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                ImageEditItemSceneV2 imageEditItemSceneV2 = this.a;
                int i4 = C721710SCo.LIZJ;
                VideoPublishEditModel videoPublishEditModel = model;
                videoPublishEditModel.mVideoCanvasWidth = i2;
                videoPublishEditModel.mVideoCanvasHeight = i3;
                imageEditItemSceneV2.l = i2;
                imageEditItemSceneV2.f13832m = i3;
                if (imageEditItemSceneV2.n == 0 && !videoPublishEditModel.fromDraft() && this.a.LLLLZLLIL().g) {
                    ImageEditBean imageEditBean = this.a.Z;
                    ImageView imageView = null;
                    if (imageEditBean == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bean");
                        imageEditBean = null;
                    }
                    if (!TextUtils.isEmpty(imageEditBean.getOriginalImageInfo().getOriginFilePath())) {
                        final ImageEditItemSceneV2 imageEditItemSceneV22 = this.a;
                        imageEditItemSceneV22.LLLLZLLIL().g = false;
                        imageEditItemSceneV22.LLLZIL(true);
                        ImageEditBean imageEditBean2 = imageEditItemSceneV22.Z;
                        if (imageEditBean2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bean");
                            imageEditBean2 = null;
                        }
                        String originFilePath = imageEditBean2.getOriginalImageInfo().getOriginFilePath();
                        if (originFilePath == null) {
                            ImageEditBean imageEditBean3 = imageEditItemSceneV22.Z;
                            if (imageEditBean3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("bean");
                                imageEditBean3 = null;
                            }
                            originFilePath = imageEditBean3.getOriginalImageInfo().getOriginPath();
                        }
                        if (C0SDU.LJI(originFilePath) != null) {
                            ImageView imageView2 = imageEditItemSceneV22.g1;
                            if (imageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("previewImageView");
                            } else {
                                imageView = imageView2;
                            }
                            imageView.setImageBitmap(C0SDU.LJI(originFilePath));
                        } else {
                            Bitmap bitmapLIZLLL = C0SDU.LIZLLL(((Number) imageEditItemSceneV22.P0.getValue()).intValue(), originFilePath);
                            if (bitmapLIZLLL != null) {
                                ImageView imageView3 = imageEditItemSceneV22.g1;
                                if (imageView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("previewImageView");
                                } else {
                                    imageView = imageView3;
                                }
                                imageView.setImageBitmap(bitmapLIZLLL);
                            }
                        }
                        EditPerfMobHelper.ImageEditPerfMobHelper imageEditPerfMobHelper = (EditPerfMobHelper.ImageEditPerfMobHelper) imageEditItemSceneV22.V0.getValue();
                        if (imageEditPerfMobHelper.f == 0) {
                            imageEditPerfMobHelper.f = System.currentTimeMillis();
                            if (imageEditPerfMobHelper.e != 0) {
                                imageEditPerfMobHelper.LIZJ();
                            }
                        }
                        SceneExtensionsKt.LIZJ(imageEditItemSceneV22, new Runnable() { // from class: X.0SCq
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                imageEditItemSceneV22.LLLLLZIL();
                                imageEditItemSceneV22.LLLZLZ();
                            }
                        });
                        return;
                    }
                }
                this.a.LLLLLZIL();
                this.a.LLLZLZ();
            }
        };
        this.u1 = true;
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 921));
        this.x1 = this;
    }
}
