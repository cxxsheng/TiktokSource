package com.ss.android.ugc.gamora.editor.image.simple;

import X.AbstractC2274651Dts;
import X.AbstractC707590RiU;
import X.C0R1K;
import X.C0R7N;
import X.C0S51;
import X.C0S52;
import X.C0S5B;
import X.C0S5C;
import X.C0S5Y;
import X.C0S7Q;
import X.C0SCU;
import X.C0U5O;
import X.C1373670lk2;
import X.C1894850zIe;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2312821FYf;
import X.C693630R2o;
import X.C719870S5m;
import X.C732490ShY;
import X.C739390Ssg;
import X.C744800T3j;
import X.C759160TjT;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC719860S5l;
import X.InterfaceC719890S5o;
import X.InterfaceC720500S7x;
import Y.ACListenerS46S0100000_9;
import Y.AObjectS155S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.aweme.tools.imagetemplate.CreativeImageTemplateService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.image.mob.CoverEditMobHelper;
import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditItemScene;
import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditRootScene;
import com.ss.android.ugc.gamora.editor.sticker.core.image.ImageEditStickerScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarIconProvider;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class SimpleImageEditRootScene extends AbstractC2274651Dts implements BaseJediView, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public ViewGroup b;
    public C732490ShY c;
    public View d;
    public SimpleImageEditItemScene e;
    public View f;
    public C744800T3j g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13850m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public VideoPublishEditModel s;

    /* renamed from: t, reason: collision with root package name */
    public ImageEditBean f13851t;
    public ImageTemplateParams u;
    public String v;
    public float w;
    public C1894850zIe x;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(this);
        Intrinsics.checkNotNull(objectContainerLJIIIIZZ);
        return objectContainerLJIIIIZZ;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final InterfaceC716300RwX LLJJIJIL() {
        return (InterfaceC716300RwX) this.l.getValue();
    }

    public final C0S5B LLJJJ() {
        return (C0S5B) this.o.getValue();
    }

    public final InterfaceC719860S5l LLJJJIL() {
        return (InterfaceC719860S5l) this.n.getValue();
    }

    public final InterfaceC719890S5o LLJJL() {
        return (InterfaceC719890S5o) this.r.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C1894850zIe c1894850zIe = this.x;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
    }

    public final boolean LLJLIL() {
        VideoPublishEditModel videoPublishEditModel = this.s;
        VideoPublishEditModel videoPublishEditModel2 = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        if (videoPublishEditModel.getImageAlbumData() != null) {
            VideoPublishEditModel videoPublishEditModel3 = this.s;
            if (videoPublishEditModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel3 = null;
            }
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel3.getImageAlbumData().getImageAlbumItems();
            if (imageAlbumItems != null && !imageAlbumItems.isEmpty()) {
                SimpleImageEditItemScene simpleImageEditItemScene = this.e;
                if ((simpleImageEditItemScene != null && simpleImageEditItemScene.oa1()) || C0S51.LIZ) {
                    return true;
                }
                ImageEditBean imageEditBean = this.f13851t;
                VideoPublishEditModel videoPublishEditModel4 = this.s;
                if (videoPublishEditModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                } else {
                    videoPublishEditModel2 = videoPublishEditModel4;
                }
                if (C0S51.LIZIZ(imageEditBean, videoPublishEditModel2.getImageAlbumData().getImageAlbumItems().get(0))) {
                    return true;
                }
                InterfaceC719890S5o interfaceC719890S5oLLJJL = LLJJL();
                if (interfaceC719890S5oLLJJL != null && interfaceC719890S5oLLJJL.rg0()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LLJJIJIIJIL() {
        SimpleImageEditItemScene simpleImageEditItemScene;
        C719870S5m.LIZJ.LJIIJ("clean effect data");
        VideoPublishEditModel videoPublishEditModel = this.s;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        if (videoPublishEditModel.autoEnhanceOn && (simpleImageEditItemScene = this.e) != null) {
            simpleImageEditItemScene.LLJLIL(false);
        }
        VideoPublishEditModel videoPublishEditModel2 = this.s;
        if (videoPublishEditModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel2 = null;
        }
        if (videoPublishEditModel2.getImageAlbumData() != null) {
            VideoPublishEditModel videoPublishEditModel3 = this.s;
            if (videoPublishEditModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel3 = null;
            }
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel3.getImageAlbumData().getImageAlbumItems();
            if (imageAlbumItems != null && !imageAlbumItems.isEmpty()) {
                VideoPublishEditModel videoPublishEditModel4 = this.s;
                if (videoPublishEditModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel4 = null;
                }
                ImageEditBean imageEditBean = videoPublishEditModel4.getImageAlbumData().getImageAlbumItems().get(0);
                imageEditBean.getFilterInfo().setFilterId("");
                imageEditBean.getFilterInfo().setFilterLabel("");
                imageEditBean.setSyntheticData(null);
            }
        }
        SimpleImageEditItemScene simpleImageEditItemScene2 = this.e;
        if (simpleImageEditItemScene2 != null) {
            simpleImageEditItemScene2.e9(false);
        }
        SimpleImageEditItemScene simpleImageEditItemScene3 = ((C0S52) this.j.getValue()).a.e;
        if (simpleImageEditItemScene3 != null) {
            simpleImageEditItemScene3.LLJJL();
        }
    }

    public final void LLJZIJLIL(boolean z) {
        if (z) {
            View view = this.f;
            if (view != null) {
                C759160TjT.LJ(view);
                return;
            }
            return;
        }
        View view2 = this.f;
        if (view2 == null) {
            return;
        }
        C1373670lk2.LIZJ(view2);
    }

    public final boolean LLJLLIL(int i) {
        boolean zBooleanValue;
        Boolean boolH8;
        C0S52 c0s52 = (C0S52) this.j.getValue();
        if (c0s52 != null && (boolH8 = c0s52.h8(i)) != null) {
            zBooleanValue = boolH8.booleanValue();
        } else {
            zBooleanValue = false;
        }
        VideoPublishEditModel videoPublishEditModel = this.s;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        ImageEditBean imageEditBean = videoPublishEditModel.getImageAlbumData().getImageAlbumItems().get(i);
        ArrayList<ImageStickerItemModel> stickers = imageEditBean.getStickerInfo().getStickers();
        if ((stickers != null && !stickers.isEmpty()) || imageEditBean.getFilterInfo().getFilterId().length() != 0 || zBooleanValue) {
            return false;
        }
        return true;
    }

    public SimpleImageEditRootScene(ObjectContainer activityIOCContainer) {
        Intrinsics.checkNotNullParameter(activityIOCContainer, "activityIOCContainer");
        this.a = activityIOCContainer;
        this.g = new C744800T3j(null, 7);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 985));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 974));
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS848S0100000_17(this, 975));
        this.k = GamoraAlsExtKt.LIZ(this, InterfaceC720500S7x.class);
        this.l = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.f13850m = GamoraAlsExtKt.LIZ(this, C0R7N.class);
        this.n = GamoraAlsExtKt.LIZ(this, InterfaceC719860S5l.class);
        this.o = GamoraAlsExtKt.LIZIZ(this, C0S5B.class);
        this.p = GamoraAlsExtKt.LIZIZ(this, C0S5C.class);
        this.q = GamoraAlsExtKt.LIZIZ(this, C0U5O.class);
        this.r = GamoraAlsExtKt.LIZIZ(this, InterfaceC719890S5o.class);
        this.v = "video_post_page";
        this.w = 1.0f;
    }

    public final void LLJLLL(boolean z) {
        VideoPublishEditModel videoPublishEditModel = this.s;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        CoverEditMobHelper.LIZ(videoPublishEditModel, "cover_editor_page", 1, z);
        C0U5O c0u5o = (C0U5O) this.q.getValue();
        if (c0u5o != null) {
            c0u5o.T31();
        }
        C2268221DjV.LIZ().LJJIJIIJI();
        CreativeImageTemplateService.LIZ.LIZLLL();
        if (!z) {
            C719870S5m.LIZJ.LJIIJ("leave cover edit page without edit cover");
            Activity activity = getActivity();
            if (activity != null) {
                activity.setResult(-1);
            }
            Activity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
                return;
            }
            return;
        }
        VideoPublishEditModel videoPublishEditModel2 = this.s;
        if (videoPublishEditModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel2 = null;
        }
        videoPublishEditModel2.setHasCoverChanged(true);
        C719870S5m.LIZJ.LJIIJ("save cover data before leave cover edit page");
        VideoPublishEditModel videoPublishEditModel3 = this.s;
        if (videoPublishEditModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel3 = null;
        }
        if (videoPublishEditModel3.getImageAlbumData() != null) {
            VideoPublishEditModel videoPublishEditModel4 = this.s;
            if (videoPublishEditModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel4 = null;
            }
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel4.getImageAlbumData().getImageAlbumItems();
            if (imageAlbumItems != null && !imageAlbumItems.isEmpty()) {
                VideoPublishEditModel videoPublishEditModel5 = this.s;
                if (videoPublishEditModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel5 = null;
                }
                videoPublishEditModel5.getImageAlbumData().getImageAlbumItems().get(0).setSyntheticData(null);
            }
        }
        InterfaceC719890S5o interfaceC719890S5oLLJJL = LLJJL();
        if (interfaceC719890S5oLLJJL != null) {
            interfaceC719890S5oLLJJL.X81(new ALambdaS901S0100000_17(this, 827));
        }
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [X.0S53] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0S7O] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        String stringExtra;
        Intent intent;
        super.onActivityCreated(bundle);
        Object objLJII = this.a.LJII(null, VideoPublishEditModel.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) objLJII;
        this.s = videoPublishEditModel;
        if (videoPublishEditModel.getImageAlbumData() != null) {
            VideoPublishEditModel videoPublishEditModel2 = this.s;
            if (videoPublishEditModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel2 = null;
            }
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel2.getImageAlbumData().getImageAlbumItems();
            if (imageAlbumItems != null && !imageAlbumItems.isEmpty()) {
                VideoPublishEditModel videoPublishEditModel3 = this.s;
                if (videoPublishEditModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel3 = null;
                }
                this.f13851t = videoPublishEditModel3.getImageAlbumData().getImageAlbumItems().get(0).dCopy();
            }
        }
        VideoPublishEditModel videoPublishEditModel4 = this.s;
        if (videoPublishEditModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel4 = null;
        }
        this.u = C0S51.LIZ(videoPublishEditModel4);
        Activity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
            stringExtra = "video_post_page";
        }
        this.v = stringExtra;
        C0S51.LIZ = false;
        VideoPublishEditModel videoPublishEditModel5 = this.s;
        if (videoPublishEditModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel5 = null;
        }
        CoverEditMobHelper.LIZIZ(videoPublishEditModel5, this.v, true);
        C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 825), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS901S0100000_17(this, 826));
        C732490ShY c732490ShY = this.c;
        if (c732490ShY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureService");
            c732490ShY = null;
        }
        c732490ShY.LJ(new C2312821FYf(0, new AbstractC707590RiU() { // from class: X.0S55
            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Boolean boolValueOf;
                SimpleImageEditItemScene simpleImageEditItemScene;
                Intrinsics.checkNotNullParameter(e, "e");
                SimpleImageEditItemScene simpleImageEditItemScene2 = this.a.e;
                if (simpleImageEditItemScene2 != null) {
                    boolValueOf = Boolean.valueOf(simpleImageEditItemScene2.LJJJJLL());
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && (simpleImageEditItemScene = this.a.e) != null) {
                    simpleImageEditItemScene.LLJLLIL();
                    C0S51.LIZ = true;
                    VideoEditPageMobHelper.LJJJJLL(simpleImageEditItemScene.a, "click_main");
                }
                return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
            }
        }));
        VideoPublishEditModel videoPublishEditModel6 = this.s;
        if (videoPublishEditModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel6 = null;
        }
        InterfaceC720500S7x interfaceC720500S7x = (InterfaceC720500S7x) this.k.getValue();
        C732490ShY c732490ShY2 = this.c;
        if (c732490ShY2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureService");
            c732490ShY2 = null;
        }
        SimpleImageEditItemScene simpleImageEditItemScene = new SimpleImageEditItemScene(videoPublishEditModel6, interfaceC720500S7x, c732490ShY2, new C0SCU() { // from class: X.0S53
            @Override // X.C0SCU
            public final void LIZLLL(ImageEditBean bean) {
                Intrinsics.checkNotNullParameter(bean, "bean");
            }

            @Override // X.C0SCU
            public final void LIZ() {
                this.LIZ.LLJJIJIL().tc(false, false, false);
                this.LIZ.LLJZIJLIL(false);
            }

            @Override // X.C0SCU
            public final void LIZJ() {
                this.LIZ.LLJJIJIL().tc(true, false, true);
                this.LIZ.LLJZIJLIL(true);
            }
        }, new C0S7Q() { // from class: X.0S7O
            @Override // X.C0S7Q
            public final void f7(Function1<? super Boolean, Unit> onFinish) {
                Intrinsics.checkNotNullParameter(onFinish, "onFinish");
                SimpleImageEditItemScene simpleImageEditItemScene2 = this.LIZ.e;
                if (simpleImageEditItemScene2 != null) {
                    simpleImageEditItemScene2.LLLLLZL().LIZJ();
                }
                InterfaceC719890S5o interfaceC719890S5oLLJJL = this.LIZ.LLJJL();
                if (interfaceC719890S5oLLJJL != null) {
                    interfaceC719890S5oLLJJL.f7(onFinish);
                }
            }
        });
        VideoPublishEditModel videoPublishEditModel7 = this.s;
        if (videoPublishEditModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel7 = null;
        }
        ImageEditBean bean = videoPublishEditModel7.getImageAlbumData().getImageAlbumItems().get(0);
        Intrinsics.checkNotNullParameter(bean, "bean");
        simpleImageEditItemScene.i = bean;
        simpleImageEditItemScene.n = 0;
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewGroup = null;
        }
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.md6);
        add(R.id.md6, simpleImageEditItemScene, "ImageEditItemScene");
        show(simpleImageEditItemScene);
        this.e = simpleImageEditItemScene;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.cne);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS46S0100000_9(this, 56));
        ViewGroup viewGroup3 = this.b;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewGroup3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._27z_res_0x7f0abd67);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(((DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).getText());
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnTouchListener() { // from class: X.07j5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1) {
                        view.setAlpha(1.0f);
                        return false;
                    }
                    return false;
                }
                view.setAlpha(0.5f);
                return false;
            }
        });
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.0S59
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Drawable drawable;
                int i;
                int i2;
                Activity activity2;
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
                String absolutePath;
                SimpleImageEditRootScene simpleImageEditRootScene = this.a;
                ((C0R7N) simpleImageEditRootScene.f13850m.getValue()).P31();
                ((InterfaceC720500S7x) simpleImageEditRootScene.k.getValue()).dd1();
                final SimpleImageEditRootScene simpleImageEditRootScene2 = this.a;
                MutableLiveData mutableLiveDataAx = simpleImageEditRootScene2.LLJJIJIL().Ax();
                ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(simpleImageEditRootScene2, 1051);
                Intrinsics.checkNotNullParameter(mutableLiveDataAx, "<this>");
                mutableLiveDataAx.observe(simpleImageEditRootScene2, new C022C(aLambdaS893S0100000_9));
                ((EditToolbarViewModel) simpleImageEditRootScene2.i.getValue()).p.observe(simpleImageEditRootScene2, new C427140GiD(new ALambdaS901S0100000_17(simpleImageEditRootScene2, 824)));
                InterfaceC719860S5l interfaceC719860S5lLLJJJIL = simpleImageEditRootScene2.LLJJJIL();
                VideoPublishEditModel videoPublishEditModel8 = simpleImageEditRootScene2.s;
                VideoPublishEditModel videoPublishEditModel9 = null;
                if (videoPublishEditModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel8 = null;
                }
                if (!VideoPublishEditModelExt.LJJLIIIJ(videoPublishEditModel8)) {
                    interfaceC719860S5lLLJJJIL.hX(1, false);
                }
                simpleImageEditRootScene2.LLJJIJIL().f2().observe(simpleImageEditRootScene2, new AObjectS155S0100000_17(simpleImageEditRootScene2, 112));
                SceneExtensionsKt.LIZJ(simpleImageEditRootScene2, new Runnable() { // from class: X.0S5A
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final SimpleImageEditRootScene simpleImageEditRootScene3 = simpleImageEditRootScene2;
                        simpleImageEditRootScene3.h.getValue().getClass();
                        C0S5B c0s5bLLJJJ = simpleImageEditRootScene3.LLJJJ();
                        if (c0s5bLLJJJ != null) {
                            c0s5bLLJJJ.fc();
                        }
                        C0S5B c0s5bLLJJJ2 = simpleImageEditRootScene3.LLJJJ();
                        if (c0s5bLLJJJ2 != null) {
                            c0s5bLLJJJ2.Nb(new InterfaceC1375510ln0() { // from class: X.0S60
                                @Override // X.InterfaceC1375510ln0
                                public final void LLZILL() {
                                    ((ImageEditStickerScene) simpleImageEditRootScene3.h.getValue()).LLZILL();
                                    simpleImageEditRootScene3.LLJZIJLIL(true);
                                }

                                @Override // X.InterfaceC1375510ln0
                                public final void a2() {
                                    ((ImageEditStickerScene) simpleImageEditRootScene3.h.getValue()).a2();
                                    simpleImageEditRootScene3.LLJZIJLIL(false);
                                }

                                @Override // X.InterfaceC1375510ln0
                                public final void b2(Effect effect, String str, StickerMobParams stickerMobParams) throws NumberFormatException {
                                    ConcurrentHashMap<String, Object> concurrentHashMapLIZ;
                                    Intrinsics.checkNotNullParameter(effect, "effect");
                                    ((ImageEditStickerScene) simpleImageEditRootScene3.h.getValue()).b2(effect, str, stickerMobParams);
                                    if (C739500Ssr.LIZLLL(effect)) {
                                        if (!TextUtils.isEmpty(str) && (concurrentHashMapLIZ = C01ZR.LIZ(str)) != null) {
                                            SimpleImageEditRootScene simpleImageEditRootScene4 = simpleImageEditRootScene3;
                                            SimpleImageEditItemScene simpleImageEditItemScene2 = simpleImageEditRootScene4.e;
                                            if (simpleImageEditItemScene2 != null) {
                                                String effectId = effect.getEffectId();
                                                Object obj = concurrentHashMapLIZ.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                                Object obj2 = concurrentHashMapLIZ.get("width");
                                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                                int i3 = Integer.parseInt((String) obj2);
                                                Object obj3 = concurrentHashMapLIZ.get("height");
                                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                                simpleImageEditItemScene2.LLJJIJIL(effectId, (String) obj, i3, Integer.parseInt((String) obj3), stickerMobParams);
                                            }
                                            C0S5B c0s5bLLJJJ3 = simpleImageEditRootScene4.LLJJJ();
                                            if (c0s5bLLJJJ3 != null) {
                                                c0s5bLLJJJ3.we(true);
                                            }
                                            C0S5B c0s5bLLJJJ4 = simpleImageEditRootScene4.LLJJJ();
                                            if (c0s5bLLJJJ4 != null) {
                                                c0s5bLLJJJ4.lH0();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    SimpleImageEditItemScene simpleImageEditItemScene3 = simpleImageEditRootScene3.e;
                                    if (simpleImageEditItemScene3 != null) {
                                        simpleImageEditItemScene3.LLJJJIL(effect, str, stickerMobParams);
                                    }
                                }

                                @Override // X.InterfaceC1375510ln0
                                public final void l2(Context context, CustomSticker customSticker, String str, StickerMobParams stickerMobParams) {
                                    String id;
                                    int width;
                                    CustomStickerImageModel sticker;
                                    SimpleImageEditItemScene simpleImageEditItemScene2 = simpleImageEditRootScene3.e;
                                    if (simpleImageEditItemScene2 != null) {
                                        String str2 = "";
                                        if (customSticker == null || (id = customSticker.getId()) == null) {
                                            id = "";
                                        }
                                        if (str != null) {
                                            str2 = str;
                                        }
                                        int height = 0;
                                        if (customSticker != null && (sticker = customSticker.getSticker()) != null) {
                                            width = sticker.getWidth();
                                        } else {
                                            width = 0;
                                            if (customSticker != null) {
                                            }
                                            simpleImageEditItemScene2.LLJJIJIL(id, str2, width, height, stickerMobParams);
                                        }
                                        CustomStickerImageModel sticker2 = customSticker.getSticker();
                                        if (sticker2 != null) {
                                            height = sticker2.getHeight();
                                        }
                                        simpleImageEditItemScene2.LLJJIJIL(id, str2, width, height, stickerMobParams);
                                    }
                                }
                            });
                        }
                        simpleImageEditRootScene3.LLJJJIL().hX(4, true);
                        simpleImageEditRootScene3.LLJJJIL().hX(3, true);
                    }
                });
                SimpleImageEditRootScene simpleImageEditRootScene3 = this.a;
                VideoPublishEditModel videoPublishEditModel10 = simpleImageEditRootScene3.s;
                if (videoPublishEditModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel10 = null;
                }
                boolean z = videoPublishEditModel10.autoEnhanceOn;
                InterfaceC719860S5l interfaceC719860S5lLLJJJIL2 = simpleImageEditRootScene3.LLJJJIL();
                if (z) {
                    Activity activity3 = simpleImageEditRootScene3.getActivity();
                    Intrinsics.checkNotNull(activity3);
                    drawable = ContextCompat.getDrawable(activity3, EditToolbarIconProvider.LIZ(9, 1));
                    Intrinsics.checkNotNull(drawable);
                } else {
                    Activity activity4 = simpleImageEditRootScene3.getActivity();
                    Intrinsics.checkNotNull(activity4);
                    drawable = ContextCompat.getDrawable(activity4, EditToolbarIconProvider.LIZ(9, 2));
                    Intrinsics.checkNotNull(drawable);
                }
                interfaceC719860S5lLLJJJIL2.L80(drawable);
                InterfaceC719860S5l interfaceC719860S5lLLJJJIL3 = simpleImageEditRootScene3.LLJJJIL();
                Activity activity5 = simpleImageEditRootScene3.getActivity();
                Intrinsics.checkNotNull(activity5);
                if (z) {
                    i = R.string.__res_0x7f110764;
                } else {
                    i = R.string.__res_0x7f110763;
                }
                String string = activity5.getString(i);
                Intrinsics.checkNotNull(string);
                interfaceC719860S5lLLJJJIL3.Zz(string);
                InterfaceC719860S5l interfaceC719860S5lLLJJJIL4 = simpleImageEditRootScene3.LLJJJIL();
                Activity activity6 = simpleImageEditRootScene3.getActivity();
                Intrinsics.checkNotNull(activity6);
                if (z) {
                    i2 = R.string.__res_0x7f110762;
                } else {
                    i2 = R.string.__res_0x7f110761;
                }
                String string2 = activity6.getString(i2);
                Intrinsics.checkNotNull(string2);
                interfaceC719860S5lLLJJJIL4.jH(string2);
                C0S5C c0s5c = (C0S5C) this.a.p.getValue();
                if (c0s5c != null) {
                    c0s5c.qJ("MagnifierSticker");
                }
                SimpleImageEditRootScene simpleImageEditRootScene4 = this.a;
                simpleImageEditRootScene4.getClass();
                if (C0TRM.LJI()) {
                    VideoPublishEditModel videoPublishEditModel11 = simpleImageEditRootScene4.s;
                    if (videoPublishEditModel11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel11 = null;
                    }
                    if (TextUtils.isEmpty(videoPublishEditModel11.getImageAlbumData().getImageAlbumItems().get(0).getImageUri()) && (activity2 = simpleImageEditRootScene4.getActivity()) != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(activity2)) != null && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath()) != null) {
                        VideoPublishEditModel videoPublishEditModel12 = simpleImageEditRootScene4.s;
                        if (videoPublishEditModel12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        } else {
                            videoPublishEditModel9 = videoPublishEditModel12;
                        }
                        simpleImageEditRootScene4.x = C0SAK.LIZ(absolutePath, videoPublishEditModel9, 1, new ALambdaS901S0100000_17(simpleImageEditRootScene4, 828));
                    }
                }
            }
        });
        Keva repo = Keva.getRepo("repo_image_template");
        if (ABManager.getInstance().getBooleanValue(true, "cover_edit_expand_template_scene_by_default", 31744, false) && this.u != null && !repo.getBoolean("key_auto_show_template", false)) {
            Context activity2 = getActivity();
            if (activity2 == null) {
                activity2 = C2268221DjV.LIZIZ();
            }
            CreativeStyleToastFactory.LIZJ(activity2, C739390Ssg.LIZJ(R.string.__res_0x7f1173e1));
            C719870S5m.LIZJ.LJIIJ("auto show image template panel");
            C2268221DjV.LIZ().LJJIJIIJI();
            CreativeImageTemplateService creativeImageTemplateService = CreativeImageTemplateService.LIZ;
            ImageTemplateParams imageTemplateParams = this.u;
            Intrinsics.checkNotNull(imageTemplateParams);
            creativeImageTemplateService.LJIIJ(imageTemplateParams, null);
            C0U5O c0u5o = (C0U5O) this.q.getValue();
            if (c0u5o != null) {
                c0u5o.show();
            }
            repo.storeBoolean("key_auto_show_template", true);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ea1, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.b = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewGroup = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.hf7);
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.c = C0S5Y.LIZ(context, viewGroup2);
        ViewGroup viewGroup3 = this.b;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            return null;
        }
        return viewGroup3;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
