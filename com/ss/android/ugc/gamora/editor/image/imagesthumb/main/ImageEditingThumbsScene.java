package com.ss.android.ugc.gamora.editor.image.imagesthumb.main;

import X.C0R1K;
import X.C0SC6;
import X.C0SC9;
import X.C0SCA;
import X.C0SCC;
import X.C0SCF;
import X.C428340Gk9;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C694510R5y;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC716520Rwt;
import X.InterfaceC716750RxG;
import X.InterfaceC719760S5b;
import X.InterfaceC719780S5d;
import X.InterfaceC733950Sju;
import Y.ACListenerS22S0200000_9;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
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
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImagesBizModel;
import com.ss.android.ugc.aweme.images.mob.ImageThumbsMobHelper;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.main.ImageEditingThumbsScene;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui.ImageEditingThumbnailContainer;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui.ImagesThumbnailRecyclerView;
import com.ss.android.ugc.tools.utils.UIUtils;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class ImageEditingThumbsScene extends Scene implements BaseJediView, InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13845m;
    public final ObjectContainer a;
    public final Function0<InterfaceC733950Sju> b;
    public final Lazy c;
    public final C680150QfK d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public ImageEditingThumbnailContainer i;
    public SmartImageView j;
    public boolean k;
    public final Lazy l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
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

    public final ImageEditingThumbsViewModel LLJJIJIL() {
        return (ImageEditingThumbsViewModel) this.c.getValue();
    }

    public final InterfaceC719760S5b LLJJJ() {
        return (InterfaceC719760S5b) this.f.getValue();
    }

    public final VideoPublishEditModel LLJJJIL() {
        return (VideoPublishEditModel) this.d.getValue(this, f13845m[0]);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImageEditingThumbsScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        f13845m = new KProperty[]{propertyReference1Impl};
    }

    public final int LLJJL() {
        ImageEditingRootScene imageEditingRootScene;
        Scene parentScene = getParentScene();
        if ((parentScene instanceof ImageEditingRootScene) && (imageEditingRootScene = (ImageEditingRootScene) parentScene) != null) {
            return imageEditingRootScene.C;
        }
        return 0;
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        InterfaceC719760S5b interfaceC719760S5bLLJJJ;
        super.onResume();
        if (!this.k && (interfaceC719760S5bLLJJJ = LLJJJ()) != null) {
            interfaceC719760S5bLLJJJ.GZ0(4);
        }
        LLJJIJIL().fJ0(LLJJL());
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        ((InterfaceC716520Rwt) this.g.getValue()).tc(true, false, true);
        InterfaceC719760S5b interfaceC719760S5bLLJJJ = LLJJJ();
        if (interfaceC719760S5bLLJJJ != null) {
            interfaceC719760S5bLLJJJ.GZ0(0);
        }
    }

    public final void LLJLIL(int i) {
        C694510R5y<Integer> c694510R5yQa;
        InterfaceC719760S5b interfaceC719760S5bLLJJJ = LLJJJ();
        if (interfaceC719760S5bLLJJJ != null) {
            interfaceC719760S5bLLJJJ.J7(1.0f, i);
        }
        InterfaceC719760S5b interfaceC719760S5bLLJJJ2 = LLJJJ();
        if (interfaceC719760S5bLLJJJ2 != null && (c694510R5yQa = interfaceC719760S5bLLJJJ2.qa()) != null) {
            c694510R5yQa.LJI(Integer.valueOf(i));
        }
    }

    public static MusicEditMobParams LLJJIJIIJIL(VideoPublishEditModel model) {
        MusicEditMobParams.Builder builder = new MusicEditMobParams.Builder();
        Intrinsics.checkNotNullParameter(model, "model");
        String source = VideoPublishEditModelExtKt.LJIJJ(model);
        Intrinsics.checkNotNullParameter(source, "source");
        builder.LIZIZ = source;
        builder.LIZIZ(VideoPublishEditModelExtKt.LJIL(model));
        String creationId = model.getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        builder.LIZ = creationId;
        String shootWay = model.getEditReportModel().getShootWay();
        if (shootWay != null) {
            str = shootWay;
        }
        builder.LIZJ = str;
        builder.LJ = new ALambdaS848S0100000_17(model, 968);
        String source2 = model.getEditReportModel().getPhotoSource();
        Intrinsics.checkNotNullParameter(source2, "source");
        builder.LJII = source2;
        return builder.LIZ();
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        LLJJIJIL().a.observe(this, new C428340Gk9(new ALambdaS901S0100000_17(this, 819)));
        LLJJIJIL().b.observe(this, new C428340Gk9(new ALambdaS901S0100000_17(this, 820)));
        MutableLiveData mutableLiveDataQO = ((InterfaceC716520Rwt) this.g.getValue()).qO();
        Scene parentScene = getParentScene();
        Intrinsics.checkNotNull(parentScene, "null cannot be cast to non-null type com.bytedance.scene.group.GroupScene");
        mutableLiveDataQO.observe(parentScene, new C428340Gk9(new ALambdaS893S0100000_9(this, 1047)));
        LLJJIJIL().c.observe(this, new C428340Gk9(new ALambdaS901S0100000_17(this, 821)));
        LLJJIJIL().d.observe(this, new C428340Gk9(new ALambdaS901S0100000_17(this, 822)));
        ImageEditingThumbnailContainer imageEditingThumbnailContainer = this.i;
        SmartImageView smartImageView = null;
        if (imageEditingThumbnailContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer = null;
        }
        imageEditingThumbnailContainer.setOnItemSwapListener(new C0SCF() { // from class: X.0SBz
            @Override // X.C0SCF
            public final void LIZIZ() {
            }

            @Override // X.C0SCF
            public final void LIZ(int i, int i2) {
                ImageEditingRootScene imageEditingRootScene;
                ImageEditingRootScene imageEditingRootScene2;
                int size = this.LIZ.LLJJJIL().getImageAlbumData().getImageAlbumItems().size();
                if (i < size && i2 < size) {
                    if (i != i2) {
                        Scene parentScene2 = this.LIZ.getParentScene();
                        if (parentScene2 instanceof ImageEditingRootScene) {
                            imageEditingRootScene = (ImageEditingRootScene) parentScene2;
                        } else {
                            imageEditingRootScene = null;
                        }
                        if (imageEditingRootScene != null) {
                            imageEditingRootScene.LLLL(null, false);
                        }
                        VideoPublishEditModel videoPublishEditModelLLJJJIL = this.LIZ.LLJJJIL();
                        ImageAlbumData imageAlbumData = this.LIZ.LLJJJIL().getImageAlbumData();
                        Intrinsics.checkNotNullExpressionValue(imageAlbumData, "getImageAlbumData(...)");
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) imageAlbumData.getImageAlbumItems());
                        mutableList.add(i2, mutableList.remove(i));
                        videoPublishEditModelLLJJJIL.setImageAlbumData(new ImageAlbumData(mutableList, imageAlbumData.getExtraUploadText(), imageAlbumData.getExtraUploadFrames(), imageAlbumData.getBizModel()));
                        int imageCurrentIndex = this.LIZ.LLJJJIL().getCoverPublishModel().getImageCurrentIndex();
                        if ((i <= imageCurrentIndex && imageCurrentIndex <= i2) || (i2 <= imageCurrentIndex && imageCurrentIndex <= i)) {
                            if (i == this.LIZ.LLJJJIL().getCoverPublishModel().getImageCurrentIndex()) {
                                this.LIZ.LLJJJIL().getCoverPublishModel().setImageCurrentIndex(i2);
                            } else if (i < i2) {
                                this.LIZ.LLJJJIL().getCoverPublishModel().setImageCurrentIndex(this.LIZ.LLJJJIL().getCoverPublishModel().getImageCurrentIndex() - 1);
                            } else if (i > i2) {
                                this.LIZ.LLJJJIL().getCoverPublishModel().setImageCurrentIndex(this.LIZ.LLJJJIL().getCoverPublishModel().getImageCurrentIndex() + 1);
                            }
                        }
                        if (this.LIZ.LLJJJIL().getCoverPublishModel().getImageCurrentIndex() != 0) {
                            this.LIZ.LLJJJIL().getCoverPublishModel().getEffectTextModel().reset();
                            this.LIZ.LLJJJIL().getCoverPublishModel().setImageCurrentIndex(0);
                            this.LIZ.LLJJJIL().setVideoCoverPath("");
                        }
                        InterfaceC719780S5d interfaceC719780S5d = (InterfaceC719780S5d) this.LIZ.e.getValue();
                        if (interfaceC719780S5d != null) {
                            interfaceC719780S5d.cW0(i, i2);
                        }
                        Scene parentScene3 = this.LIZ.getParentScene();
                        if ((parentScene3 instanceof ImageEditingRootScene) && (imageEditingRootScene2 = (ImageEditingRootScene) parentScene3) != null) {
                            imageEditingRootScene2.LLJJIJIIJIL(this.LIZ.LLJJJIL());
                        }
                    }
                    this.LIZ.LLJLIL(i2);
                    ImageThumbsMobHelper.LJ(i2, "video_edit_page", this.LIZ.LLJJJIL(), i);
                }
            }
        });
        ImageEditingThumbnailContainer imageEditingThumbnailContainer2 = this.i;
        if (imageEditingThumbnailContainer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer2 = null;
        }
        imageEditingThumbnailContainer2.setOnImageItemDeletedListener(new C0SC9() { // from class: X.0SC0
            @Override // X.C0SC9
            public final void LIZ(int i) {
                ImageEditingRootScene imageEditingRootScene;
                ImageEditingRootScene imageEditingRootScene2;
                InterfaceC719760S5b interfaceC719760S5bLLJJJ;
                Scene parentScene2 = this.LIZ.getParentScene();
                ImageEditingThumbnailContainer imageEditingThumbnailContainer3 = null;
                if (parentScene2 instanceof ImageEditingRootScene) {
                    imageEditingRootScene = (ImageEditingRootScene) parentScene2;
                } else {
                    imageEditingRootScene = null;
                }
                if (imageEditingRootScene != null) {
                    imageEditingRootScene.LLLL(null, false);
                }
                int imageCurrentIndex = this.LIZ.LLJJJIL().getCoverPublishModel().getImageCurrentIndex();
                if (imageCurrentIndex == i && imageCurrentIndex != 0) {
                    this.LIZ.LLJJJIL().getCoverPublishModel().setImageCurrentIndex(imageCurrentIndex - 1);
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZ.LLJJJIL().getImageAlbumData().getImageAlbumItems());
                mutableList.remove(i);
                InterfaceC719780S5d interfaceC719780S5d = (InterfaceC719780S5d) this.LIZ.e.getValue();
                if (interfaceC719780S5d != null) {
                    interfaceC719780S5d.CF(i);
                }
                this.LIZ.LLJJJIL().setImageAlbumData(new ImageAlbumData(mutableList, this.LIZ.LLJJJIL().getImageAlbumData().getExtraUploadText(), this.LIZ.LLJJJIL().getImageAlbumData().getExtraUploadFrames(), this.LIZ.LLJJJIL().getImageAlbumData().getBizModel()));
                if (mutableList.size() <= 1 && (interfaceC719760S5bLLJJJ = this.LIZ.LLJJJ()) != null) {
                    interfaceC719760S5bLLJJJ.hide();
                }
                InterfaceC719760S5b interfaceC719760S5bLLJJJ2 = this.LIZ.LLJJJ();
                if (interfaceC719760S5bLLJJJ2 != null) {
                    interfaceC719760S5bLLJJJ2.se(this.LIZ.LLJJJIL().getImageAlbumData().getImageAlbumItems().size(), false);
                }
                Scene parentScene3 = this.LIZ.getParentScene();
                if ((parentScene3 instanceof ImageEditingRootScene) && (imageEditingRootScene2 = (ImageEditingRootScene) parentScene3) != null) {
                    imageEditingRootScene2.LLJJIJIIJIL(this.LIZ.LLJJJIL());
                }
                ImageEditingThumbsScene imageEditingThumbsScene = this.LIZ;
                ImageEditingThumbnailContainer imageEditingThumbnailContainer4 = imageEditingThumbsScene.i;
                if (imageEditingThumbnailContainer4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
                } else {
                    imageEditingThumbnailContainer3 = imageEditingThumbnailContainer4;
                }
                imageEditingThumbsScene.LLJLIL(imageEditingThumbnailContainer3.getCurItemPosition());
                ImageThumbsMobHelper.LIZIZ(this.LIZ.LLJJJIL(), i, "video_edit_page");
                ((InterfaceC716750RxG) this.LIZ.h.getValue()).kv0(ImageEditingThumbsScene.LLJJIJIIJIL(this.LIZ.LLJJJIL()));
            }
        });
        ImageEditingThumbnailContainer imageEditingThumbnailContainer3 = this.i;
        if (imageEditingThumbnailContainer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer3 = null;
        }
        imageEditingThumbnailContainer3.setOnActionCallback(new C0SCC() { // from class: X.0SC5
            @Override // X.C0SCC
            public final void action() {
                InterfaceC719760S5b interfaceC719760S5bLLJJJ = this.LIZ.LLJJJ();
                if (interfaceC719760S5bLLJJJ != null) {
                    interfaceC719760S5bLLJJJ.pause(true);
                }
            }
        });
        ImageEditingThumbnailContainer imageEditingThumbnailContainer4 = this.i;
        if (imageEditingThumbnailContainer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer4 = null;
        }
        imageEditingThumbnailContainer4.setThumbsExpandAndCollapseListener(new C0SC6() { // from class: X.0SC4
            @Override // X.C0SC6
            public final void LIZ(boolean z) {
                if (z) {
                    ImageEditingThumbsScene imageEditingThumbsScene = this.LIZ;
                    imageEditingThumbsScene.k = true;
                    InterfaceC719760S5b interfaceC719760S5bLLJJJ = imageEditingThumbsScene.LLJJJ();
                    if (interfaceC719760S5bLLJJJ != null) {
                        interfaceC719760S5bLLJJJ.GZ0(0);
                        return;
                    }
                    return;
                }
                ImageEditingThumbsScene imageEditingThumbsScene2 = this.LIZ;
                imageEditingThumbsScene2.k = false;
                InterfaceC719760S5b interfaceC719760S5bLLJJJ2 = imageEditingThumbsScene2.LLJJJ();
                if (interfaceC719760S5bLLJJJ2 == null) {
                    return;
                }
                interfaceC719760S5bLLJJJ2.GZ0(4);
            }
        });
        ImageEditingThumbnailContainer imageEditingThumbnailContainer5 = this.i;
        if (imageEditingThumbnailContainer5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer5 = null;
        }
        imageEditingThumbnailContainer5.setOnItemClickListener(new C0SCA() { // from class: X.0SC3
            @Override // X.C0SCA
            public final void LIZ(SimpleDraweeView view, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.LLJLIL(i);
                ImageThumbsMobHelper.LIZ(this.LIZ.LLJJJIL(), i);
            }
        });
        SmartImageView smartImageView2 = this.j;
        if (smartImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openPhotoSelectPage");
        } else {
            smartImageView = smartImageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS22S0200000_9(smartImageView, this, 32));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImageEditingThumbsScene(ObjectContainer diContainer, Function0<? extends InterfaceC733950Sju> stickerService) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(stickerService, "stickerService");
        this.a = diContainer;
        this.b = stickerService;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ImageEditingThumbsViewModel.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 37));
        this.d = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.e = GamoraAlsExtKt.LIZIZ(this, InterfaceC719780S5d.class);
        this.f = GamoraAlsExtKt.LIZIZ(this, InterfaceC719760S5b.class);
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.h = GamoraAlsExtKt.LIZ(this, InterfaceC716750RxG.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 969));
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

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Boolean boolValueOf;
        ImagesBizModel bizModel;
        ImagesBizModel bizModel2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d028b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lh6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (ImageEditingThumbnailContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.skz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0805f2);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        SmartImageView smartImageView = this.j;
        ImageEditingThumbnailContainer imageEditingThumbnailContainer = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openPhotoSelectPage");
            smartImageView = null;
        }
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        ImageAlbumData imageAlbumData = LLJJJIL().getImageAlbumData();
        if (imageAlbumData != null && (bizModel2 = imageAlbumData.getBizModel()) != null && bizModel2.getDisableAddImages()) {
            SmartImageView smartImageView2 = this.j;
            if (smartImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openPhotoSelectPage");
                smartImageView2 = null;
            }
            smartImageView2.setVisibility(8);
        }
        ImageEditingThumbnailContainer imageEditingThumbnailContainer2 = this.i;
        if (imageEditingThumbnailContainer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer2 = null;
        }
        ImageAlbumData imageAlbumData2 = LLJJJIL().getImageAlbumData();
        if (imageAlbumData2 != null && (bizModel = imageAlbumData2.getBizModel()) != null) {
            boolValueOf = Boolean.valueOf(bizModel.getDisableAddImages());
        } else {
            boolValueOf = null;
        }
        imageEditingThumbnailContainer2.setDisableAddImages(boolValueOf);
        ImageEditingThumbnailContainer imageEditingThumbnailContainer3 = this.i;
        if (imageEditingThumbnailContainer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer3 = null;
        }
        imageEditingThumbnailContainer3.setFakeItemViewContainer((FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h69));
        ImageEditingThumbnailContainer imageEditingThumbnailContainer4 = this.i;
        if (imageEditingThumbnailContainer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer4 = null;
        }
        imageEditingThumbnailContainer4.setDeleteView((FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fvn));
        ImageEditingThumbnailContainer imageEditingThumbnailContainer5 = this.i;
        if (imageEditingThumbnailContainer5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer5 = null;
        }
        imageEditingThumbnailContainer5.setImageEditingThumbsViewModel(LLJJIJIL());
        ImageEditingThumbnailContainer imageEditingThumbnailContainer6 = this.i;
        if (imageEditingThumbnailContainer6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer6 = null;
        }
        imageEditingThumbnailContainer6.setVibrator((Vibrator) this.l.getValue());
        ImageEditingThumbnailContainer imageEditingThumbnailContainer7 = this.i;
        if (imageEditingThumbnailContainer7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer7 = null;
        }
        imageEditingThumbnailContainer7.setStickerService(this.b);
        if (LLJJJIL().getImageAlbumData().getImageAlbumItems().size() == 1) {
            ImageEditingThumbnailContainer imageEditingThumbnailContainer8 = this.i;
            if (imageEditingThumbnailContainer8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
                imageEditingThumbnailContainer8 = null;
            }
            imageEditingThumbnailContainer8.setMinItemCount(1);
        }
        ImageEditingThumbnailContainer imageEditingThumbnailContainer9 = this.i;
        if (imageEditingThumbnailContainer9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer9 = null;
        }
        imageEditingThumbnailContainer9.k = true;
        this.k = true;
        if (!LLJJJIL().getEditContextModel().getEditingThumbnailOpen()) {
            ImageEditingThumbnailContainer imageEditingThumbnailContainer10 = this.i;
            if (imageEditingThumbnailContainer10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
                imageEditingThumbnailContainer10 = null;
            }
            C0SC6 c0sc6 = imageEditingThumbnailContainer10.f13847t;
            if (c0sc6 != null) {
                c0sc6.LIZ(true);
            }
            LinearLayout linearLayout = imageEditingThumbnailContainer10.e;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
                linearLayout = null;
            }
            linearLayout.setAlpha(0.0f);
            LinearLayout linearLayout2 = imageEditingThumbnailContainer10.e;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
                linearLayout2 = null;
            }
            linearLayout2.setTranslationY(UIUtils.dip2Px(imageEditingThumbnailContainer10.r));
            LinearLayout linearLayout3 = imageEditingThumbnailContainer10.e;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(4);
        } else {
            this.k = false;
            InterfaceC719760S5b interfaceC719760S5bLLJJJ = LLJJJ();
            if (interfaceC719760S5bLLJJJ != null) {
                interfaceC719760S5bLLJJJ.GZ0(4);
            }
        }
        ImageEditingThumbnailContainer imageEditingThumbnailContainer11 = this.i;
        if (imageEditingThumbnailContainer11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            imageEditingThumbnailContainer11 = null;
        }
        ItemTouchHelper itemTouchHelper = imageEditingThumbnailContainer11.z;
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView = imageEditingThumbnailContainer11.b;
        if (imagesThumbnailRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            imagesThumbnailRecyclerView = null;
        }
        itemTouchHelper.attachToRecyclerView(imagesThumbnailRecyclerView);
        ImageEditingThumbnailContainer imageEditingThumbnailContainer12 = this.i;
        if (imageEditingThumbnailContainer12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
        } else {
            imageEditingThumbnailContainer = imageEditingThumbnailContainer12;
        }
        imageEditingThumbnailContainer.l = true;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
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
