package com.ss.android.ugc.aweme.tools.imagetemplate.templatelist;

import X.C0GR3;
import X.C0GX3;
import X.C0R66;
import X.C0S7R;
import X.C0U34;
import X.C0U52;
import X.C0U5C;
import X.C0U5E;
import X.C0U5M;
import X.C0U5N;
import X.C0U5O;
import X.C0U5V;
import X.C0U5Y;
import X.C0UBI;
import X.C0XNL;
import X.C1343790kxq;
import X.C544310LGg;
import X.C680150QfK;
import X.C680170QfM;
import X.C762000To3;
import X.C770730U5c;
import X.C770760U5f;
import X.C770820U5l;
import X.C770840U5n;
import X.InterfaceC1678006at;
import X.InterfaceC680210QfQ;
import X.InterfaceC770810U5k;
import Y.ACListenerS3S0112000_18;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;
import com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.api.TemplatePanelApi;
import com.ss.android.ugc.aweme.tools.imagetemplate.setting.ImageTemplateSettingAPI;
import com.ss.android.ugc.aweme.tools.imagetemplate.templatelist.TemplateListScene;
import com.ss.android.ugc.aweme.tools.imagetemplate.templatelist.TemplateListViewModel;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.CustomIconAlertDialog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class TemplateListScene extends Scene implements InterfaceC680210QfQ, InterfaceC1678006at, View.OnClickListener {
    public static final C770820U5l x;
    public static final /* synthetic */ KProperty<Object>[] y;
    public static final float z;
    public final ObjectContainer a;
    public TemplateListCallback b;
    public final TemplateListViewModel c;
    public final C680150QfK d;
    public ViewGroup e;
    public StyleTabLayout f;
    public RecyclerView g;
    public RelativeLayout h;
    public View i;
    public DmtStatusView j;
    public View k;
    public StyleImageView l;

    /* renamed from: m, reason: collision with root package name */
    public Button f13125m;
    public View n;
    public TextView o;
    public AvatarImageWithVerify p;
    public SimpleDraweeView q;
    public View r;
    public C0GX3 s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13126t;
    public final HashSet<Integer> u;
    public final Lazy v;
    public final C770730U5c w;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final FrameLayout LLJJIJIL() {
        return (FrameLayout) this.v.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        RecyclerView.RecycledViewPool recycledViewPool;
        super.onDestroyView();
        RecyclerView recyclerView = this.g;
        if (recyclerView != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
            recycledViewPool.clear();
        }
        C0GX3 c0gx3 = this.s;
        if (c0gx3 != null) {
            c0gx3.LJJIJIIJIL(this.w);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0U5l] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TemplateListScene.class, "mTemplateListApi", "getMTemplateListApi()Lcom/ss/android/ugc/aweme/imgtemplate/TemplateListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        y = new KProperty[]{propertyReference1Impl};
        x = new Object() { // from class: X.0U5l
        };
        z = UIUtils.dip2Px(16.0f);
    }

    public final void Eb0() {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        LLJLLIL();
        RecyclerView recyclerView2 = this.g;
        if (recyclerView2 != null && (adapter = recyclerView2.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        this.c.getClass();
        if (TemplateListViewModel.LJ() && (recyclerView = this.g) != null) {
            this.c.getClass();
            recyclerView.scrollToPosition(C0U5M.LJ);
        }
        LLJJJIL();
    }

    public final void LLJLLIL() {
        ViewGroup viewGroup = this.e;
        View view = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateContent");
            viewGroup = null;
        }
        viewGroup.setVisibility(0);
        View view2 = this.k;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            view2 = null;
        }
        view2.setVisibility(8);
        View view3 = this.i;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            view = view3;
        }
        view.setVisibility(8);
    }

    public final void LLJJJIL() {
        this.c.getClass();
        if (TemplateListViewModel.LJ()) {
            this.c.getClass();
            int size = C0U5M.LIZJ.size();
            for (int i = 0; i < size; i++) {
                this.c.getClass();
                int i2 = C0U5M.LJ;
                this.c.getClass();
                if (i2 < C0U5M.LIZJ.get(i).intValue()) {
                    StyleTabLayout styleTabLayout = null;
                    if (i == 0) {
                        StyleTabLayout styleTabLayout2 = this.f;
                        if (styleTabLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            styleTabLayout2 = null;
                        }
                        StyleTabLayout styleTabLayout3 = this.f;
                        if (styleTabLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        } else {
                            styleTabLayout = styleTabLayout3;
                        }
                        styleTabLayout2.selectTab(styleTabLayout.getTabAt(i));
                        return;
                    }
                    StyleTabLayout styleTabLayout4 = this.f;
                    if (styleTabLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        styleTabLayout4 = null;
                    }
                    StyleTabLayout styleTabLayout5 = this.f;
                    if (styleTabLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    } else {
                        styleTabLayout = styleTabLayout5;
                    }
                    styleTabLayout4.selectTab(styleTabLayout.getTabAt(i - 1));
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.widget.RelativeLayout] */
    public final void LLJLLL() {
        Integer numLJ;
        int iIntValue;
        String strLIZIZ;
        C770840U5n c770840U5nLIZJ;
        C1343790kxq c1343790kxqLIZ;
        this.c.getClass();
        TextView textView = null;
        if (TemplateListViewModel.LJ()) {
            StyleImageView styleImageView = this.l;
            if (styleImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clearTemplateBtn");
                styleImageView = null;
            }
            styleImageView.setImageResource(R.drawable.__res_0x7f083180);
            RelativeLayout relativeLayout = this.h;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabListFootView");
                relativeLayout = null;
            }
            relativeLayout.setVisibility(0);
            this.c.getClass();
            C0U52 c0u52 = C0U5M.LIZLLL;
            if (c0u52 != null) {
                numLJ = c0u52.LJ();
            } else {
                numLJ = null;
            }
            Lazy lazy = ImageTemplateSettingAPI.LIZ;
            if (numLJ != null) {
                iIntValue = numLJ.intValue();
            } else {
                iIntValue = -1;
            }
            C770760U5f c770760U5fLIZ = ImageTemplateSettingAPI.LIZ(iIntValue);
            if (c770760U5fLIZ != null && !TextUtils.isEmpty(c770760U5fLIZ.LIZJ())) {
                SimpleDraweeView simpleDraweeView = this.q;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("templateActorPlatformIcon");
                    simpleDraweeView = null;
                }
                AVFrescoHelper.bindImage(simpleDraweeView, c770760U5fLIZ.LIZJ());
            }
            TextView textView2 = this.o;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateActorName");
            } else {
                textView = textView2;
            }
            this.c.getClass();
            C0U52 c0u522 = C0U5M.LIZLLL;
            if (c0u522 == null || (c770840U5nLIZJ = c0u522.LIZJ()) == null || (c1343790kxqLIZ = c770840U5nLIZJ.LIZ()) == null || (strLIZIZ = c1343790kxqLIZ.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            textView.setText(strLIZIZ);
            return;
        }
        StyleImageView styleImageView2 = this.l;
        if (styleImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearTemplateBtn");
            styleImageView2 = null;
        }
        styleImageView2.setImageResource(R.drawable.__res_0x7f083179);
        ?? r0 = this.h;
        if (r0 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("tabListFootView");
        } else {
            textView = r0;
        }
        textView.setVisibility(8);
    }

    public final void LLJJJ() throws NumberFormatException {
        View view = this.i;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view = null;
        }
        int i = 0;
        view.setVisibility(0);
        DmtStatusView dmtStatusView = this.j;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIconView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builder = new DmtStatusView.Builder(onGetSceneContext());
        builder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builder);
        DmtStatusView dmtStatusView2 = this.j;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIconView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.showLoading();
        ViewGroup viewGroup = this.e;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateContent");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        View view3 = this.k;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
        } else {
            view2 = view3;
        }
        view2.setVisibility(8);
        final TemplateListViewModel templateListViewModel = this.c;
        templateListViewModel.getClass();
        templateListViewModel.g = new C0U5N();
        String imgTemplateId = templateListViewModel.b.getImgTemplateId();
        if (imgTemplateId == null) {
            imgTemplateId = "";
        }
        if (!C0U5M.LIZ.isEmpty() && !C0U5M.LIZIZ.isEmpty() && !C0U5M.LIZJ.isEmpty()) {
            if (!TextUtils.isEmpty(imgTemplateId)) {
                Iterator<C0U52> it = C0U5M.LIZIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C0U52 next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C0U52 c0u52 = next;
                    Long lLJFF = c0u52.LJFF();
                    long j = Long.parseLong(imgTemplateId);
                    if (lLJFF != null && lLJFF.longValue() == j) {
                        C0U5M.LJ = i;
                        C0U5M.LIZLLL = c0u52;
                        break;
                    }
                    i = i2;
                }
            }
            templateListViewModel.LIZJ().F21();
            templateListViewModel.LIZJ().Eb0();
            templateListViewModel.LIZIZ(true, templateListViewModel.b.getScene());
            return;
        }
        if (TextUtils.isEmpty(imgTemplateId)) {
            C0U5N c0u5n = new C0U5N();
            Lazy lazy = TemplatePanelApi.LIZ;
            ImageTemplateScene scene = templateListViewModel.b.getScene();
            String strNLEImage_getMaxVersion = NLEImageSwigJNI.NLEImage_getMaxVersion();
            Intrinsics.checkNotNullExpressionValue(strNLEImage_getMaxVersion, "getMaxVersion(...)");
            templateListViewModel.d = TemplatePanelApi.LJII(scene, strNLEImage_getMaxVersion, C762000To3.LIZ(templateListViewModel.b)).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(c0u5n, templateListViewModel, 120), 45), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(templateListViewModel, 435), 45));
            return;
        }
        final C0U5N c0u5n2 = new C0U5N();
        Lazy lazy2 = TemplatePanelApi.LIZ;
        ImageTemplateScene scene2 = templateListViewModel.b.getScene();
        String strNLEImage_getMaxVersion2 = NLEImageSwigJNI.NLEImage_getMaxVersion();
        Intrinsics.checkNotNullExpressionValue(strNLEImage_getMaxVersion2, "getMaxVersion(...)");
        templateListViewModel.d = Observable.zip(TemplatePanelApi.LIZJ(imgTemplateId).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())), TemplatePanelApi.LJII(scene2, strNLEImage_getMaxVersion2, C762000To3.LIZ(templateListViewModel.b)).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())), new BiFunction<C0U34, C0U5E, String>() { // from class: X.0U5K
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.functions.BiFunction
            public final String apply(C0U34 c0u34, C0U5E c0u5e) {
                C0U5A c0u5aLIZIZ;
                List<C0U52> listLIZ;
                List<C0U5C> listLIZ2;
                Object objLIZ;
                C0U34 t1 = c0u34;
                C0U5E t2 = c0u5e;
                Intrinsics.checkNotNullParameter(t1, "t1");
                Intrinsics.checkNotNullParameter(t2, "t2");
                if (t2.getStatus_code() == 2005) {
                    Keva keva = C0U5P.LIZ;
                    if (t2 instanceof Integer) {
                        objLIZ = (C0U5E) Integer.valueOf(C0U5P.LIZ.getInt("ImageTempaltePannel", 0));
                    } else if (t2 instanceof Boolean) {
                        objLIZ = (C0U5E) Boolean.valueOf(C0U5P.LIZ.getBoolean("ImageTempaltePannel", false));
                    } else if (t2 instanceof String) {
                        Object string = C0U5P.LIZ.getString("ImageTempaltePannel", "");
                        if (string != null) {
                            objLIZ = (C0U5E) string;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.imagetemplate.api.TemplatesPanelResp");
                        }
                    } else {
                        objLIZ = C2325508x8.LIZ(C0U5P.LIZ.getString("ImageTempaltePannel", C2325508x8.LIZJ(t2)), C0U5E.class);
                    }
                    t2 = (C0U5E) objLIZ;
                }
                if (t2.LIZ() != null) {
                    C0U5L c0u5lLIZ = t2.LIZ();
                    Intrinsics.checkNotNull(c0u5lLIZ);
                    if (c0u5lLIZ.LIZ() != null) {
                        if (t1.LIZIZ() == null) {
                            templateListViewModel.d = null;
                            return "";
                        }
                        MobHelper.LIZ.LJIJJLI(c0u5n2.LIZ(), templateListViewModel.b.getScene());
                        TemplateListViewModel templateListViewModel2 = templateListViewModel;
                        C0U5G c0u5gLIZIZ = t1.LIZIZ();
                        Intrinsics.checkNotNull(c0u5gLIZIZ);
                        C0U5M.LIZLLL = templateListViewModel2.LIZ(c0u5gLIZIZ);
                        C0U5M.LJ = 0;
                        ArrayList<C0U52> arrayList = C0U5M.LIZIZ;
                        C0U52 c0u522 = C0U5M.LIZLLL;
                        Intrinsics.checkNotNull(c0u522);
                        arrayList.add(c0u522);
                        C0U5L c0u5lLIZ2 = t2.LIZ();
                        if (c0u5lLIZ2 != null && (listLIZ2 = c0u5lLIZ2.LIZ()) != null) {
                            C0U5M.LIZ.addAll(listLIZ2);
                        }
                        C0U5L c0u5lLIZ3 = t2.LIZ();
                        if (c0u5lLIZ3 != null && (c0u5aLIZIZ = c0u5lLIZ3.LIZIZ()) != null && (listLIZ = c0u5aLIZIZ.LIZ()) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : listLIZ) {
                                Long lLJFF2 = ((C0U52) obj).LJFF();
                                C0U52 c0u523 = C0U5M.LIZLLL;
                                Intrinsics.checkNotNull(c0u523);
                                if (true ^ Intrinsics.areEqual(lLJFF2, c0u523.LJFF())) {
                                    arrayList2.add(obj);
                                }
                            }
                            arrayList.addAll(1, arrayList2);
                        }
                        C0U5M.LIZJ.add(0);
                        Keva keva2 = C0U5P.LIZ;
                        String json = GsonUtil.toJson(t2);
                        if (json instanceof Integer) {
                            C0U5P.LIZ.storeInt("ImageTempaltePannel", ((Number) json).intValue());
                        } else if (json instanceof Boolean) {
                            C0U5P.LIZ.storeBoolean("ImageTempaltePannel", ((Boolean) json).booleanValue());
                        } else if (json instanceof String) {
                            C0U5P.LIZ.storeString("ImageTempaltePannel", json);
                        } else {
                            C0U5P.LIZ.storeString("ImageTempaltePannel", C2325508x8.LIZJ(json));
                        }
                        ArrayList<C0U5C> arrayList3 = C0U5M.LIZ;
                        ArrayList arrayList4 = new ArrayList();
                        Iterator<C0U5C> it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            C0U5C next2 = it2.next();
                            if (Intrinsics.areEqual(next2.LIZJ(), Boolean.FALSE)) {
                                arrayList4.add(next2);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                        Iterator it3 = arrayList4.iterator();
                        while (it3.hasNext()) {
                            arrayList5.add(((C0U5C) it3.next()).LIZ());
                        }
                        String json2 = GsonUtil.toJson(arrayList5);
                        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                        return json2;
                    }
                }
                templateListViewModel.d = null;
                return "";
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(templateListViewModel, 436), 45), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(templateListViewModel, 437), 45));
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C0GX3 c0gx3 = this.s;
        if (c0gx3 != null) {
            c0gx3.LJJLIL(this.w);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, TemplateListScene.class.getName());
            LLJJIJIIJIL(this, view);
        }
    }

    public final void LLJLIL(int i) {
        this.c.getClass();
        C0U5M.LJ = i;
        TemplateListViewModel templateListViewModel = this.c;
        C0U52 c0u52 = null;
        if (i != -1) {
            templateListViewModel.getClass();
            ArrayList<C0U52> arrayList = C0U5M.LIZIZ;
            if (arrayList.size() > i) {
                this.c.getClass();
                c0u52 = arrayList.get(i);
            }
        }
        templateListViewModel.getClass();
        C0U5M.LIZLLL = c0u52;
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.imagetemplate.templatelist.TemplateListScene.TemplateListAdapter");
            ((C0U5V) adapter).c = i;
        }
    }

    @Override // X.InterfaceC1678006at
    public final void LLJ(C0U5Y holder, int i) {
        C0U52 c0u52;
        Long lLJFF;
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            if (!this.u.contains(Integer.valueOf(i))) {
                this.u.add(Integer.valueOf(i));
                ImageTemplateParams imageTemplateParams = this.c.b;
                ArrayList<C0U5C> arrayList = C0U5M.LIZ;
                StyleTabLayout styleTabLayout = this.f;
                if (styleTabLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    styleTabLayout = null;
                }
                String strLIZIZ = arrayList.get(styleTabLayout.getSelectedTabPosition()).LIZIZ();
                String str = "";
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                this.c.getClass();
                ArrayList<C0U52> arrayList2 = C0U5M.LIZIZ;
                if (arrayList2 != null && (c0u52 = arrayList2.get(i)) != null && (lLJFF = c0u52.LJFF()) != null && (string = lLJFF.toString()) != null) {
                    str = string;
                }
                MobHelper.LJJII(imageTemplateParams, strLIZIZ, str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ima1.tem3.TemplateListScene", "obivhol", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LLJJIJIIJIL(TemplateListScene templateListScene, View view) throws NumberFormatException {
        Integer numLJ;
        String strLIZ;
        String strLIZIZ;
        templateListScene.getClass();
        String simpleName = null;
        if (view != null) {
            int id = view.getId();
            if (id == R.id.z_x_res_0x7f0aab36) {
                templateListScene.LLJJJ();
            } else {
                int iIntValue = -1;
                if (id == R.id.z___res_0x7f0aab1d) {
                    templateListScene.c.getClass();
                    if (C0U5M.LJ != -1) {
                        TemplateListCallback templateListCallback = templateListScene.b;
                        if (templateListCallback != null) {
                            templateListCallback.LIZJ(new ALambdaS902S0100000_18(templateListScene, 433));
                        }
                        MobHelper.LJJIFFI(templateListScene.c.b);
                    }
                } else if (id == R.id.z_0) {
                    templateListScene.c.getClass();
                    C0U52 c0u52 = C0U5M.LIZLLL;
                    if (c0u52 != null) {
                        numLJ = c0u52.LJ();
                    } else {
                        numLJ = null;
                    }
                    Lazy lazy = ImageTemplateSettingAPI.LIZ;
                    if (numLJ != null) {
                        iIntValue = numLJ.intValue();
                    }
                    C770760U5f c770760U5fLIZ = ImageTemplateSettingAPI.LIZ(iIntValue);
                    Activity activity = templateListScene.getActivity();
                    Intrinsics.checkNotNull(activity);
                    if (c770760U5fLIZ == null || (strLIZ = c770760U5fLIZ.LIZ()) == null) {
                        strLIZ = "如果模板侵犯了您的任何权益，可以通过抖音App-意见反馈与我们取得联系。";
                    }
                    if (c770760U5fLIZ != null) {
                        strLIZIZ = c770760U5fLIZ.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CustomIconAlertDialog(activity, strLIZ, strLIZIZ, "知道了", AFLambdaS316S0000000_18.get$arr$(515), false));
                } else if (id == R.id._4ou_res_0x7f0ac6fd) {
                    ((C0U5O) templateListScene.d.getValue(templateListScene, y[0])).hide();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(templateListScene.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.tem3.TemplateListScene", "com_ss_android_ugc_aweme_tools_imagetemplate_templatelist_TemplateListScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1678006at
    public final void LLFFF(int i, View view) {
        C1343790kxq c1343790kxqLIZ;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[TemplateListScene:onRecyclerViewItemClick] position:");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        imageTemplateUtils.getClass();
        ImageTemplateUtils.LJI(strRelease);
        C0UBI c0ubi = ImageTemplateUtils.LIZIZ;
        c0ubi.LIZ = System.currentTimeMillis();
        c0ubi.getClass();
        this.c.getClass();
        if (C0U5M.LJ != i && (recyclerView = this.g) != null) {
            recyclerView.scrollToPosition(i);
        }
        this.c.getClass();
        if (i == C0U5M.LJ) {
            this.c.getClass();
            if (C0U5M.LJ != -1) {
                TemplateListCallback templateListCallback = this.b;
                if (templateListCallback != null) {
                    templateListCallback.LIZJ(new ALambdaS122S0101000_18(this, i, 6));
                    return;
                }
                return;
            }
        }
        LLJJL(i, false);
        this.c.getClass();
        ArrayList<C0U52> arrayList = C0U5M.LIZIZ;
        Long lLJFF = null;
        if (arrayList.size() > i) {
            this.c.getClass();
            C770840U5n c770840U5nLIZJ = arrayList.get(i).LIZJ();
            if (c770840U5nLIZJ != null && (c1343790kxqLIZ = c770840U5nLIZJ.LIZ()) != null && c1343790kxqLIZ.LIZ() != null) {
                return;
            }
        }
        TemplateListViewModel templateListViewModel = this.c;
        templateListViewModel.getClass();
        C0U52 c0u52 = arrayList.get(i);
        if (c0u52 != null) {
            lLJFF = c0u52.LJFF();
        }
        String templateId = String.valueOf(lLJFF);
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Lazy lazy = TemplatePanelApi.LIZ;
        templateListViewModel.f = TemplatePanelApi.LIZJ(templateId).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(templateListViewModel, 438), 45), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(templateListViewModel, 439), 45));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0U5X] */
    public final void LLJJL(final int i, final boolean z2) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2;
        String strLIZIZ;
        this.c.getClass();
        if (i != C0U5M.LJ || z2) {
            this.c.getClass();
            ArrayList<C0U52> arrayList = C0U5M.LIZIZ;
            if (arrayList.size() > i) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                this.c.getClass();
                final int i2 = C0U5M.LJ;
                ?? r4 = new C0S7R() { // from class: X.0U5X
                    @Override // X.C0S7R
                    public final void LIZ(TemplateListCallback.TemplateResult result) {
                        String strLIZIZ2;
                        String strLIZIZ3;
                        RecyclerView.Adapter adapter;
                        Intrinsics.checkNotNullParameter(result, "result");
                        int i3 = C770710U5a.LIZ[result.ordinal()];
                        StyleTabLayout styleTabLayout = null;
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    this.LIZ.LLJLIL(i2);
                                    this.LIZ.LLJLLL();
                                    this.LIZ.LLJJJIL();
                                    RecyclerView recyclerView = this.LIZ.g;
                                    if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                                        adapter.notifyDataSetChanged();
                                        return;
                                    }
                                    return;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            if (this.LIZ.getActivity() == null) {
                                return;
                            }
                            Activity activity = this.LIZ.getActivity();
                            Intrinsics.checkNotNull(activity);
                            if (activity.isFinishing()) {
                                return;
                            }
                            Activity activity2 = this.LIZ.getActivity();
                            Intrinsics.checkNotNull(activity2);
                            C1DRD c1drd = new C1DRD();
                            final TemplateListScene templateListScene = this.LIZ;
                            final int i4 = i2;
                            int i5 = i;
                            boolean z3 = z2;
                            c1drd.LIZ.LIZ = "添加模板失败";
                            c1drd.LIZIZ("继续", new ACListenerS3S0112000_18(templateListScene, i4, i5, z3, 1));
                            c1drd.LIZ("取消", new DialogInterface.OnClickListener() { // from class: X.0U5d
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i6) {
                                    RecyclerView.Adapter adapter2;
                                    templateListScene.LLJLIL(i4);
                                    templateListScene.LLJLLL();
                                    templateListScene.LLJJJIL();
                                    RecyclerView recyclerView2 = templateListScene.g;
                                    if (recyclerView2 != null && (adapter2 = recyclerView2.getAdapter()) != null) {
                                        adapter2.notifyDataSetChanged();
                                    }
                                }
                            });
                            CreativeStyleDialogFactory.LIZ(activity2, 1306, c1drd).show();
                            try {
                                TemplateListScene templateListScene2 = this.LIZ;
                                ImageTemplateParams imageTemplateParams = templateListScene2.c.b;
                                ArrayList<C0U5C> arrayList2 = C0U5M.LIZ;
                                StyleTabLayout styleTabLayout2 = templateListScene2.f;
                                if (styleTabLayout2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                } else {
                                    styleTabLayout = styleTabLayout2;
                                }
                                C0U5C c0u5c = arrayList2.get(styleTabLayout.getSelectedTabPosition());
                                if (c0u5c == null || (strLIZIZ3 = c0u5c.LIZIZ()) == null) {
                                    strLIZIZ3 = "";
                                }
                                this.LIZ.c.getClass();
                                MobHelper.LJJI(imageTemplateParams, strLIZIZ3, String.valueOf(C0U5M.LIZIZ.get(i).LJFF()), System.currentTimeMillis() - jCurrentTimeMillis, false);
                                return;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ima1.tem3.TemplateListScene$selectListItem$templateResultCallback$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                                C544310LGg.LIZJ.LJII(th);
                                return;
                            }
                        }
                        try {
                            TemplateListScene templateListScene3 = this.LIZ;
                            ImageTemplateParams imageTemplateParams2 = templateListScene3.c.b;
                            ArrayList<C0U5C> arrayList3 = C0U5M.LIZ;
                            StyleTabLayout styleTabLayout3 = templateListScene3.f;
                            if (styleTabLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            } else {
                                styleTabLayout = styleTabLayout3;
                            }
                            C0U5C c0u5c2 = arrayList3.get(styleTabLayout.getSelectedTabPosition());
                            if (c0u5c2 == null || (strLIZIZ2 = c0u5c2.LIZIZ()) == null) {
                                strLIZIZ2 = "";
                            }
                            this.LIZ.c.getClass();
                            MobHelper.LJJI(imageTemplateParams2, strLIZIZ2, String.valueOf(C0U5M.LIZIZ.get(i).LJFF()), System.currentTimeMillis() - jCurrentTimeMillis, true);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.ima1.tem3.TemplateListScene$selectListItem$templateResultCallback$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                            C544310LGg.LIZJ.LJII(th2);
                        }
                    }
                };
                TemplateListCallback templateListCallback = this.b;
                if (templateListCallback != 0) {
                    this.c.getClass();
                    C0U52 c0u52 = arrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(c0u52, "get(...)");
                    templateListCallback.LIZIZ(c0u52, r4);
                }
                this.c.getClass();
                int i3 = C0U5M.LJ;
                LLJLIL(i);
                LLJLLL();
                LLJJJIL();
                RecyclerView recyclerView = this.g;
                StyleTabLayout styleTabLayout = null;
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i3);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if (viewHolderFindViewHolderForAdapterPosition instanceof C0U5Y) {
                    ((C0U5Y) viewHolderFindViewHolderForAdapterPosition).c.setVisibility(8);
                }
                RecyclerView recyclerView2 = this.g;
                if (recyclerView2 != null) {
                    viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(i);
                } else {
                    viewHolderFindViewHolderForAdapterPosition2 = null;
                }
                int selectedTabPosition = 0;
                if (viewHolderFindViewHolderForAdapterPosition2 instanceof C0U5Y) {
                    ((C0U5Y) viewHolderFindViewHolderForAdapterPosition2).c.setVisibility(0);
                }
                try {
                    StyleTabLayout styleTabLayout2 = this.f;
                    if (styleTabLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        styleTabLayout2 = null;
                    }
                    if (styleTabLayout2.getSelectedTabPosition() > 0) {
                        StyleTabLayout styleTabLayout3 = this.f;
                        if (styleTabLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        } else {
                            styleTabLayout = styleTabLayout3;
                        }
                        selectedTabPosition = styleTabLayout.getSelectedTabPosition();
                    }
                    this.c.getClass();
                    if (selectedTabPosition < C0U5M.LIZJ.size()) {
                        ImageTemplateParams imageTemplateParams = this.c.b;
                        C0U5C c0u5c = C0U5M.LIZ.get(selectedTabPosition);
                        if (c0u5c == null || (strLIZIZ = c0u5c.LIZIZ()) == null) {
                            strLIZIZ = "";
                        }
                        this.c.getClass();
                        MobHelper.LJJ(imageTemplateParams, strLIZIZ, String.valueOf(arrayList.get(i).LJFF()));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ima1.tem3.TemplateListScene", "selliit", "java/lang/Throwable", ProfileManager.VERSION);
                    C544310LGg.LIZJ.LJII(th);
                }
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws NumberFormatException {
        C0GX3 c0gx3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ComponentCallbacks2 activity = getActivity();
        View view2 = null;
        if (activity instanceof C0GX3) {
            c0gx3 = (C0GX3) activity;
        } else {
            c0gx3 = null;
        }
        this.s = c0gx3;
        FrameLayout frameLayoutLLJJIJIL = LLJJIJIL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayoutLLJJIJIL, this);
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayoutLLJJIJIL);
        bottomSheetBehaviorFrom.setHideable(true);
        bottomSheetBehaviorFrom.setPeekHeight(0);
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0U5e
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 4 && i != 5) {
                    return;
                }
                TemplateListScene templateListScene = this.LIZ;
                ((C0U5O) templateListScene.d.getValue(templateListScene, TemplateListScene.y[0])).hide();
            }
        });
        View viewRequireViewById = requireViewById(R.id.z_p_res_0x7f0aab2e);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.e = (ViewGroup) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.z_y_res_0x7f0aab37);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.f = (StyleTabLayout) viewRequireViewById2;
        this.g = (RecyclerView) requireViewById(R.id.z_v_res_0x7f0aab34);
        View viewRequireViewById3 = requireViewById(R.id.z_i_res_0x7f0aab27);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.h = (RelativeLayout) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.z_s_res_0x7f0aab31);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.i = viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.z_u_res_0x7f0aab33);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.j = (DmtStatusView) viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.z_r_res_0x7f0aab30);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.k = viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.z_x_res_0x7f0aab36);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.f13125m = (Button) viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.z___res_0x7f0aab1d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.l = (StyleImageView) viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id.z_0);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.n = viewRequireViewById9;
        View viewRequireViewById10 = requireViewById(R.id.z_1);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.o = (TextView) viewRequireViewById10;
        View viewRequireViewById11 = requireViewById(R.id.z_z);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        this.p = (AvatarImageWithVerify) viewRequireViewById11;
        View viewRequireViewById12 = requireViewById(R.id.z_2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById12, "requireViewById(...)");
        this.q = (SimpleDraweeView) viewRequireViewById12;
        View viewRequireViewById13 = requireViewById(R.id._4ou_res_0x7f0ac6fd);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById13, "requireViewById(...)");
        this.r = viewRequireViewById13;
        Button button = this.f13125m;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
            button = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, this);
        StyleImageView styleImageView = this.l;
        if (styleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearTemplateBtn");
            styleImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView, this);
        View view3 = this.n;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateActorInfo");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, this);
        View view4 = this.r;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templatePhcaeHolder");
        } else {
            view2 = view4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this);
        LLJJJ();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0U5c] */
    public TemplateListScene(ObjectContainer diContainer, ImageTemplateParams params, TemplateListCallback templateListCallback) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = diContainer;
        this.b = templateListCallback;
        this.c = new TemplateListViewModel(diContainer, params);
        this.d = C680170QfM.LIZ(diContainer, C0U5O.class);
        this.u = new HashSet<>();
        this.v = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS849S0100000_18(this, 396));
        this.w = new C0GR3() { // from class: X.0U5c
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i != 4 || !this.a.isVisible()) {
                    return false;
                }
                TemplateListScene templateListScene = this.a;
                ((C0U5O) templateListScene.d.getValue(templateListScene, TemplateListScene.y[0])).hide();
                return true;
            }
        };
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        C0R66.LJIIIZ(this, (ComponentActivity) activity).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0U5T
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                TemplateListViewModel templateListViewModel = this.a.c;
                if (templateListViewModel != null) {
                    Disposable disposable = templateListViewModel.d;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    templateListViewModel.d = null;
                    Disposable disposable2 = templateListViewModel.e;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    templateListViewModel.e = null;
                    Disposable disposable3 = templateListViewModel.f;
                    if (disposable3 != null) {
                        disposable3.dispose();
                    }
                    templateListViewModel.f = null;
                }
            }
        });
        if (this.b == null) {
            this.b = ((InterfaceC770810U5k) this.a.LJII(null, InterfaceC770810U5k.class)).ne0();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2eab, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
