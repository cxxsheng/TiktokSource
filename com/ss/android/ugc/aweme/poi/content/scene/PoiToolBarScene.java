package com.ss.android.ugc.aweme.poi.content.scene;

import X.C0R1K;
import X.C0R1Y;
import X.C680150QfK;
import X.C680170QfM;
import X.C693240R1b;
import X.C693630R2o;
import X.C706770RhA;
import X.C709450RlU;
import X.C870603Lp;
import X.InterfaceC680210QfQ;
import X.InterfaceC693250R1c;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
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
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.images.AsyncTask;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.poi.content.scene.PoiImageEditingRootScene;
import com.ss.android.ugc.aweme.poi.content.viewmodel.ImageAdjustConfig;
import com.ss.android.ugc.aweme.poi.content.viewmodel.PoiToolBarViewModel;
import com.ss.android.ugc.aweme.poi.content.viewmodel.SettingConfig;
import com.ss.android.ugc.aweme.privewedit.PreviewImageItemScene;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes9.dex */
public final class PoiToolBarScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public static final int g;
    public static final int h;
    public final ObjectContainer a;
    public RecyclerView b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Lazy e;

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

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PoiToolBarScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PoiToolBarScene.class, "poiModel", "getPoiModel()Lcom/ss/android/ugc/aweme/poi/content/model/PoiImageEditModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        g = UnitUtils.dp2px(24.0d);
        h = UnitUtils.dp2px(62.0d);
    }

    public PoiToolBarScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.d = C680170QfM.LIZ(diContainer, C709450RlU.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PoiToolBarViewModel.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS290S0300000_16(this, orCreateKotlinClass, orCreateKotlinClass, 15));
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        float f2;
        int i;
        super.onActivityCreated(bundle);
        RecyclerView recyclerView = null;
        if (this.b != null) {
            final Context contextRequireSceneContext = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            RecyclerView recyclerView2 = this.b;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
                recyclerView2 = null;
            }
            recyclerView2.setLayoutManager(new LinearLayoutManager(contextRequireSceneContext, 1, false));
            RecyclerView recyclerView3 = this.b;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
                recyclerView3 = null;
            }
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration(contextRequireSceneContext) { // from class: X.05U0
                public final int a;

                {
                    this.a = (int) UIUtils.dip2Px(contextRequireSceneContext, 4.0f);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int i2 = this.a;
                    outRect.top = i2;
                    outRect.bottom = i2;
                }
            });
            RecyclerView recyclerView4 = this.b;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
                recyclerView4 = null;
            }
            C0R1Y c0r1y = new C0R1Y();
            C693240R1b[] c693240R1bArr = new C693240R1b[5];
            c693240R1bArr[0] = new C693240R1b(0, R.string.__res_0x7f1107bc, R.drawable.__res_0x7f08337f, new ImageAdjustConfig(this.a, getParentScene()));
            final ObjectContainer objectContainer = this.a;
            getParentScene();
            c693240R1bArr[1] = new C693240R1b(1, R.string.__res_0x7f11b8d3, R.drawable.__res_0x7f08268c, new InterfaceC693250R1c(objectContainer) { // from class: X.0Qbb
                public static final /* synthetic */ KProperty<Object>[] d;
                public final ObjectContainer a;
                public final Lazy b;
                public final C680150QfK c;

                @Override // X.InterfaceC680210QfQ
                public final ObjectContainer getDiContainer() {
                    return this.a;
                }

                static {
                    PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C677840Qbb.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
                    Reflection.property1(propertyReference1Impl);
                    d = new KProperty[]{propertyReference1Impl};
                }

                {
                    Intrinsics.checkNotNullParameter(objectContainer, "diContainer");
                    this.a = objectContainer;
                    this.b = GamoraAlsExtKt.LIZ(this, C0S5Q.class);
                    this.c = C680170QfM.LIZ(objectContainer, VideoPublishEditModel.class);
                }

                @Override // X.InterfaceC693250R1c
                public final void onClick(View view) {
                    PreviewImageItemScene currentScene = ((C0S5Q) this.b.getValue()).getCurrentScene();
                    if (currentScene != null) {
                        currentScene.LLJJL();
                    }
                    VideoEditPageMobHelper.LJJJJLL((VideoPublishEditModel) this.c.getValue(this, d[0]), "click_button");
                }
            });
            final ObjectContainer objectContainer2 = this.a;
            getParentScene();
            c693240R1bArr[2] = new C693240R1b(2, R.string.__res_0x7f1185e8, R.drawable.__res_0x7f0826a2, new InterfaceC693250R1c(objectContainer2) { // from class: X.0Qba
                public static final /* synthetic */ KProperty<Object>[] e;
                public final ObjectContainer a;
                public final Lazy b;
                public final Lazy c;
                public final C680150QfK d;

                @Override // X.InterfaceC680210QfQ
                public final ObjectContainer getDiContainer() {
                    return this.a;
                }

                public final VideoPublishEditModel LIZ() {
                    return (VideoPublishEditModel) this.d.getValue(this, e[0]);
                }

                static {
                    PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C677830Qba.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
                    Reflection.property1(propertyReference1Impl);
                    e = new KProperty[]{propertyReference1Impl};
                }

                {
                    Intrinsics.checkNotNullParameter(objectContainer2, "diContainer");
                    this.a = objectContainer2;
                    this.b = GamoraAlsExtKt.LIZIZ(this, C0S5B.class);
                    this.c = GamoraAlsExtKt.LIZ(this, C0S5Q.class);
                    this.d = C680170QfM.LIZ(objectContainer2, VideoPublishEditModel.class);
                }

                @Override // X.InterfaceC693250R1c
                public final void onClick(View view) {
                    String str;
                    C0S5B c0s5b = (C0S5B) this.b.getValue();
                    if (c0s5b != null) {
                        c0s5b.LJJLIIJ("shoot_icon", true);
                    }
                    ((C0S5Q) this.c.getValue()).d11();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("creation_id", LIZ().getEditContextModel().getCreationId());
                    eventMapBuilderNewBuilder.appendParam("shoot_way", LIZ().getEditReportModel().getShootWay());
                    eventMapBuilderNewBuilder.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ(LIZ()));
                    eventMapBuilderNewBuilder.appendParam("content_source", VideoEditPageMobHelper.LJII(LIZ()));
                    if (LIZ().isInCoverEditPage()) {
                        str = "cover_editor_page";
                    } else {
                        str = "video_edit_page";
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    eventMapBuilderNewBuilder.appendParam("scene_id", "1004");
                    eventMapBuilderNewBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(LIZ()));
                    MobUtilsKt.LJJIJLIJ(LIZ(), eventMapBuilderNewBuilder);
                    MobUtilsKt.LJJJI(LIZ(), eventMapBuilderNewBuilder);
                    C677720QbP.LIZ(eventMapBuilderNewBuilder, LIZ(), "sticker");
                }
            });
            final ObjectContainer objectContainer3 = this.a;
            final Scene parentScene = getParentScene();
            c693240R1bArr[3] = new C693240R1b(3, R.string.__res_0x7f113083, R.drawable.__res_0x7f08328d, new InterfaceC693250R1c(objectContainer3, parentScene) { // from class: X.0R7I
                public static final /* synthetic */ KProperty<Object>[] g;
                public final ObjectContainer a;
                public final Scene b;
                public final C680150QfK c;
                public final Lazy d;
                public final Lazy e;
                public final C680150QfK f;

                @Override // X.InterfaceC680210QfQ
                public final ObjectContainer getDiContainer() {
                    return this.a;
                }

                static {
                    PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0R7I.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
                    Reflection.property1(propertyReference1Impl);
                    PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0R7I.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
                    Reflection.property1(propertyReference1Impl2);
                    g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
                }

                @Override // X.InterfaceC693250R1c
                public final void onClick(View view) {
                    int i2;
                    PoiImageEditingRootScene poiImageEditingRootScene;
                    C680150QfK c680150QfK = this.c;
                    KProperty<?>[] kPropertyArr = g;
                    VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) c680150QfK.getValue(this, kPropertyArr[0]);
                    InterfaceC1368210lbE interfaceC1368210lbELJI = C2268221DjV.LIZ().LJJZZI().LJI();
                    Scene scene = this.b;
                    if ((scene instanceof PoiImageEditingRootScene) && (poiImageEditingRootScene = (PoiImageEditingRootScene) scene) != null) {
                        i2 = poiImageEditingRootScene.z;
                    } else {
                        i2 = 0;
                    }
                    ((C0R7N) this.d.getValue()).y81(VideoPublishEditModelExtKt.LJIILIIL(videoPublishEditModel, interfaceC1368210lbELJI, i2), false, true, (Context) this.f.getValue(this, kPropertyArr[1]));
                    ((C0R7N) this.d.getValue()).gj1();
                    ((C0S5Q) this.e.getValue()).d11();
                    VideoEditPageMobHelper.LJJJIL((VideoPublishEditModel) this.c.getValue(this, kPropertyArr[0]));
                }

                {
                    Intrinsics.checkNotNullParameter(objectContainer3, "diContainer");
                    this.a = objectContainer3;
                    this.b = parentScene;
                    this.c = C680170QfM.LIZ(objectContainer3, VideoPublishEditModel.class);
                    this.d = GamoraAlsExtKt.LIZ(this, C0R7N.class);
                    this.e = GamoraAlsExtKt.LIZ(this, C0S5Q.class);
                    this.f = C680170QfM.LIZ(objectContainer3, FragmentActivity.class);
                }
            });
            C680150QfK c680150QfK = this.c;
            KProperty<?>[] kPropertyArr = f;
            if (((VideoPublishEditModel) c680150QfK.getValue(this, kPropertyArr[0])).autoEnhanceOn) {
                i = R.drawable.__res_0x7f083316;
            } else {
                i = R.drawable.__res_0x7f083314;
            }
            final ObjectContainer objectContainer4 = this.a;
            getParentScene();
            c693240R1bArr[4] = new C693240R1b(4, R.string.__res_0x7f110760, i, new InterfaceC693250R1c(objectContainer4) { // from class: X.0S5O
                public static final /* synthetic */ KProperty<Object>[] f;
                public final ObjectContainer a;
                public final Lazy b;
                public final Lazy c;
                public final C680150QfK d;
                public final Lazy e;

                @Override // X.InterfaceC680210QfQ
                public final ObjectContainer getDiContainer() {
                    return this.a;
                }

                public final List<ImageEditBean> LIZ() {
                    return LIZIZ().getImageAlbumData().getImageAlbumItems();
                }

                public final VideoPublishEditModel LIZIZ() {
                    return (VideoPublishEditModel) this.d.getValue(this, f[0]);
                }

                static {
                    PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S5O.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
                    Reflection.property1(propertyReference1Impl);
                    f = new KProperty[]{propertyReference1Impl};
                }

                {
                    Intrinsics.checkNotNullParameter(objectContainer4, "diContainer");
                    this.a = objectContainer4;
                    this.b = GamoraAlsExtKt.LIZ(this, C0S7H.class);
                    this.c = GamoraAlsExtKt.LIZ(this, C0S5Q.class);
                    this.d = C680170QfM.LIZ(objectContainer4, VideoPublishEditModel.class);
                    this.e = GamoraAlsExtKt.LIZ(this, InterfaceC693650R2q.class);
                }

                @Override // X.InterfaceC693250R1c
                public final void onClick(View view) {
                    int i2;
                    int i3;
                    boolean z = !LIZIZ().autoEnhanceOn;
                    if (view != null) {
                        Context context = view.getContext();
                        if (z) {
                            i3 = R.string.__res_0x7f110762;
                        } else {
                            i3 = R.string.__res_0x7f110761;
                        }
                        C1473905j4.LIZ(view, context.getString(i3));
                    }
                    LIZIZ().autoEnhanceOn = z;
                    ((InterfaceC693650R2q) this.e.getValue()).Ut(z);
                    PreviewImageItemScene currentScene = ((C0S5Q) this.c.getValue()).getCurrentScene();
                    if (currentScene != null) {
                        i2 = currentScene.e;
                    } else {
                        i2 = -2;
                    }
                    int i4 = 0;
                    for (Object obj : LIZ()) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ImageEditBean imageEditBean = (ImageEditBean) obj;
                        imageEditBean.getHdrInfo().setEnableHDRNet(!imageEditBean.getHdrInfo().getEnableHDRNet());
                        if (i4 != i2) {
                            imageEditBean.getPreviewInfo().setAsyncTask(AsyncTask.PREVIEW_TO_FILE);
                        }
                        i4 = i5;
                    }
                    ((C0S7H) this.b.getValue()).g8(true);
                    VideoEditPageMobHelper.LJJIJIIJI(LIZIZ());
                    ((C0S5Q) this.c.getValue()).be0();
                    if (i2 > 0) {
                        ((C0S5Q) this.c.getValue()).p80(LIZ().get(i2 - 1));
                    } else if (i2 < -1) {
                        return;
                    }
                    if (i2 < LIZ().size() - 1) {
                        ((C0S5Q) this.c.getValue()).p80(LIZ().get(i2 + 1));
                    }
                }
            });
            List toolList = CollectionsKt__CollectionsKt.mutableListOf(c693240R1bArr);
            if (((C709450RlU) this.d.getValue(this, kPropertyArr[1])).LIZJ) {
                toolList.add(0, new C693240R1b(5, R.string.__res_0x7f117b18, R.drawable.__res_0x7f083324, new SettingConfig(this.a, getParentScene())));
            }
            Intrinsics.checkNotNullParameter(toolList, "toolList");
            c0r1y.a = new ArrayList(toolList);
            c0r1y.notifyDataSetChanged();
            recyclerView4.setAdapter(c0r1y);
        }
        Context contextRequireSceneContext2 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
        if (UIUtils.px2dip(contextRequireSceneContext2, C706770RhA.LJIIIZ(contextRequireSceneContext2)) <= 360) {
            f2 = 8.0f;
        } else {
            f2 = 16.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(contextRequireSceneContext2, f2);
        int i2 = h;
        int i3 = g;
        RecyclerView recyclerView5 = this.b;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
            recyclerView5 = null;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView5.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.rightMargin = iDip2Px;
        marginLayoutParams.bottomMargin = i2;
        marginLayoutParams.topMargin = i3 + C706770RhA.LJIILIIL(requireSceneContext());
        RecyclerView recyclerView6 = this.b;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRecyclerView");
        } else {
            recyclerView = recyclerView6;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams);
        ((PoiToolBarViewModel) this.e.getValue()).c.observe(this, new C870603Lp(new ALambdaS900S0100000_16(this, 344)));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e62, container, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vqr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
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
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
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
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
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
