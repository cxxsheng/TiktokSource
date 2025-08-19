package com.ss.android.ugc.aweme.album.als.search;

import X.AbstractC2274651Dts;
import X.C099G;
import X.C0M8Y;
import X.C0QLK;
import X.C0QLP;
import X.C0QNY;
import X.C0QRP;
import X.C0QRQ;
import X.C0QRW;
import X.C0QU6;
import X.C0QUA;
import X.C0QUF;
import X.C0QUG;
import X.C0QUU;
import X.C2274291DtI;
import X.C23558094v;
import X.C505060Jkb;
import X.C526040KdL;
import X.C526060KdN;
import X.C526220Kdd;
import X.C673730QOa;
import X.C675390QUk;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680400Qfj;
import X.InterfaceC526240Kdf;
import X.InterfaceC526250Kdg;
import X.InterfaceC526260Kdh;
import X.InterfaceC676910Qa6;
import X.InterfaceC676920Qa7;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.util.LongSparseArray;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.FirstFrameState;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.album.repo.QueryMediaTypes;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.album.utils.MediaModelObjectPool;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.property.AlbumSearchConfig;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModelKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes9.dex */
public final class AlbumSearchComponent extends UISlotComponent<InterfaceC526250Kdg, AlbumSearchScene, C0QUF, C0QU6> implements InterfaceC526250Kdg, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] D;
    public final Function0<C0QU6> A;
    public final Function0<C0QRW> B;
    public final MyMediaModel C;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final QueryMediaTypes c;
    public final Function0<C673730QOa> d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final Ref.ObjectRef<Job> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8555m;
    public final Lazy n;
    public final MutableSharedFlow<C0QUA> o;
    public final Lazy p;
    public final C680160QfL q;
    public final LongSparseArray<MyMediaModel> r;
    public InterfaceC679930Qey s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8556t;
    public volatile boolean u;
    public volatile boolean v;
    public volatile boolean w;
    public final Lazy x;
    public final Function0<AlbumSearchScene> y;
    public final Function0<C0QUF> z;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QUF> getDefaultStates() {
        return this.z;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QU6> getSceneActions() {
        return this.A;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<AlbumSearchScene> getSceneInstance() {
        return this.y;
    }

    public final InterfaceC526260Kdh<C0QUU> B0() {
        return (InterfaceC526260Kdh) this.x.getValue();
    }

    public final void D0() {
        InterfaceC679930Qey interfaceC679930Qey = this.s;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        this.s = null;
    }

    public final C0QRP x0() {
        return (C0QRP) this.g.getValue(this, D[2]);
    }

    public final AvAlbumModel z0() {
        return (AvAlbumModel) this.k.getValue(this, D[6]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.l.element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        B0().destroy();
    }

    public final void E0() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus((CoroutineContext) AlbumExecutors.LIZLLL.getValue()), null, new AlbumSearchComponent$initRecData$1(this, null), 2, null);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        C680150QfK c680150QfK = this.j;
        KProperty<?>[] kPropertyArr = D;
        C0QLK c0qlk = (C0QLK) c680150QfK.getValue(this, kPropertyArr[5]);
        Object callback = this.n.getValue();
        c0qlk.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) c0qlk.LIZIZ).remove(callback);
        ((InterfaceC676920Qa7) this.f.getValue(this, kPropertyArr[1])).pA0().LIZIZ((InterfaceC676910Qa6) this.f8555m.getValue());
        super.hide();
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = D;
        ((InterfaceC676920Qa7) c680150QfK.getValue(this, kPropertyArr[1])).pA0().LIZ((InterfaceC676910Qa6) this.f8555m.getValue());
        C0QLK c0qlk = (C0QLK) this.j.getValue(this, kPropertyArr[5]);
        Object callback = this.n.getValue();
        c0qlk.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) c0qlk.LIZIZ).add(callback);
        super.show();
    }

    public final void u0() {
        if (getState().LIZIZ != SearchPageStatus.DEFAULT_STATUS_PAGE && !Intrinsics.areEqual(getState().LJIJI, Boolean.TRUE)) {
            D0();
            setState(AFLambdaS371S0000000_16.get$arr$(23));
        } else {
            D0();
            setState(AFLambdaS371S0000000_16.get$arr$(26));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AlbumSearchComponent.class, "hostLifecycleProvider", "getHostLifecycleProvider()Lcom/ss/android/ugc/aweme/album/api/HostLifecycleOwnerProvider;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AlbumSearchComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/album/als/eventDispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AlbumSearchComponent.class, "albumEventApi", "getAlbumEventApi()Lcom/ss/android/ugc/aweme/album/als/eventDispatch/AlbumEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AlbumSearchComponent.class, "albumSearchEntranceApi", "getAlbumSearchEntranceApi()Lcom/ss/android/ugc/aweme/album/als/search/AlbumSearchEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AlbumSearchComponent.class, "videoImageMixedController", "getVideoImageMixedController()Lcom/ss/android/ugc/aweme/album/api/IVideoImageMixedControllerProvider;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AlbumSearchComponent.class, "mediaChooseListener", "getMediaChooseListener()Lcom/ss/android/ugc/aweme/album/mediachoose/listener/ExtraMediaChooseListener;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AlbumSearchComponent.class, "avAlbumModel", "getAvAlbumModel()Lcom/ss/android/ugc/aweme/album/model/AvAlbumModel;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AlbumSearchComponent.class, "albumFolderViewModel", "getAlbumFolderViewModel()Lcom/ss/android/ugc/aweme/album/ui/fragment/folder/AlbumFolderViewModel;", 0);
        Reflection.property1(propertyReference1Impl8);
        D = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final ChooseMediaViewModel A0() {
        LifecycleOwner lifecycleOwnerLIZ;
        Scene scene;
        ComponentActivity componentActivity;
        C0QLP c0qlp = (C0QLP) this.b.LJIILIIL(null, C0QLP.class);
        if (c0qlp != null) {
            lifecycleOwnerLIZ = c0qlp.LIZ();
        } else {
            lifecycleOwnerLIZ = null;
        }
        if (lifecycleOwnerLIZ instanceof Scene) {
            scene = (Scene) lifecycleOwnerLIZ;
        } else {
            scene = null;
        }
        if (scene != null && scene.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            AbstractC2274651Dts abstractC2274651Dts = this.a;
            if ((abstractC2274651Dts instanceof MvChoosePhotoScene) && Intrinsics.areEqual(((MvChoosePhotoScene) abstractC2274651Dts).getChooseMediaViewModelTag(), "choose_media_view_model_lite")) {
                return (ChooseMediaViewModel) C680400Qfj.LIZIZ(scene, scene, SceneExtensionsKt.LJ(scene)).LIZIZ(ChooseMediaViewModel.class, "choose_media_view_model_lite");
            }
            return (ChooseMediaViewModel) C680400Qfj.LIZIZ(scene, scene, SceneExtensionsKt.LJ(scene)).LIZ(ChooseMediaViewModel.class);
        }
        Activity activityLJ = C2274291DtI.LJ(this);
        if (!(activityLJ instanceof FragmentActivity) || (componentActivity = (ComponentActivity) activityLJ) == null) {
            return null;
        }
        AbstractC2274651Dts abstractC2274651Dts2 = this.a;
        if ((abstractC2274651Dts2 instanceof MvChoosePhotoScene) && Intrinsics.areEqual(((MvChoosePhotoScene) abstractC2274651Dts2).getChooseMediaViewModelTag(), "choose_media_view_model_lite")) {
            AbstractC2274651Dts abstractC2274651Dts3 = this.a;
            return (ChooseMediaViewModel) C680400Qfj.LIZIZ(abstractC2274651Dts3, componentActivity, SceneExtensionsKt.LJ(abstractC2274651Dts3)).LIZIZ(ChooseMediaViewModel.class, "choose_media_view_model_lite");
        }
        AbstractC2274651Dts abstractC2274651Dts4 = this.a;
        return (ChooseMediaViewModel) C680400Qfj.LIZIZ(abstractC2274651Dts4, componentActivity, SceneExtensionsKt.LJ(abstractC2274651Dts4)).LIZ(ChooseMediaViewModel.class);
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [T, kotlinx.coroutines.Job] */
    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        MutableLiveData<C526060KdN> mutableLiveData;
        MutableSharedFlow<List<C099G>> mutableSharedFlow;
        ChooseMediaViewModel chooseMediaViewModelA0;
        MutableLiveData<FirstFrameState> mutableLiveData2;
        super.onCreate();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        C673730QOa c673730QOaInvoke = this.d.invoke();
        int i = C0M8Y.LIZ[this.c.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    booleanRef.element = c673730QOaInvoke.LIZ;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                booleanRef.element = c673730QOaInvoke.LIZIZ;
            }
        } else {
            booleanRef.element = c673730QOaInvoke.LIZJ;
        }
        setState(new ALambdaS900S0100000_16(booleanRef, 78));
        C0QRQ c0qrq = new C0QRQ() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$createAlbumEventListener$1
            @Override // X.C0QRQ, X.InterfaceC673000QLf
            public void onAlbumFolderPageVisibilityEvent(boolean z) {
            }

            @Override // X.InterfaceC526010KdI
            public final void onFinish() {
            }

            @Override // X.InterfaceC676910Qa6
            public final void getPriority() {
            }

            @Override // X.C0QRV
            public final void LJJLL() {
                this.a.setState(new ALambdaS26S0010000_16(false, 4));
            }

            @Override // X.C0QRT
            public final void LLJLL() {
                this.a.setState(AFLambdaS371S0000000_16.get$arr$(24));
            }

            @Override // X.C0QRT
            public final void c0() {
                this.a.setState(AFLambdaS371S0000000_16.get$arr$(25));
            }

            @Override // X.C0QRS
            public final void LLILL(boolean z) {
                this.a.setState(new ALambdaS26S0010000_16(z, 5));
            }

            @Override // X.C0QRS
            public final void LLJLLL(boolean z) {
                this.a.setState(new ALambdaS26S0010000_16(z, 7));
            }

            @Override // X.C0QRQ, X.C0QRU
            public void onBottomTabMixedViewShowHideEvent(boolean z) {
                this.a.setState(new ALambdaS26S0010000_16(z, 6));
            }

            @Override // X.InterfaceC673010QLg
            public final boolean u(int i2) {
                Object value = this.a.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$createAlbumEventListener$1$onScrollToTargetPosition$curState$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0QUF) obj).LIZIZ;
                    }
                }).getValue();
                if (value != SearchPageStatus.SEARCH_RESULT_PAGE && value != SearchPageStatus.SEARCH_TAG_RESULT_PAGE) {
                    return false;
                }
                this.a.setState(new ALambdaS31S0001000_16(i2, 4));
                return true;
            }

            @Override // X.C0QRR
            public final void LLLZZ(MyMediaModel myMediaModel, boolean z) {
                if (myMediaModel != null) {
                    this.a.setState(new ALambdaS86S0110000_16(myMediaModel, z, 1));
                }
            }

            @Override // X.C0QRR
            public final void LJJJZ(MyMediaModel myMediaModel, MvImageChooseAdapter.ClickFrom clickFrom) {
                AlbumSearchComponent albumSearchComponent = this.a;
                if (albumSearchComponent.a.isShowing((Scene) albumSearchComponent.p.getValue()) && myMediaModel != null && clickFrom != null) {
                    this.a.setState(new ALambdaS489S0200000_16(myMediaModel, clickFrom, 19));
                }
            }
        };
        x0().N50().LIZ(c0qrq);
        x0().cx0().LIZ(c0qrq);
        x0().UB0().LIZ(c0qrq);
        x0().X90().LIZ(c0qrq);
        x0().S61().LIZ(c0qrq);
        x0().qI0().LIZ(c0qrq);
        if (((Boolean) this.f8556t.getValue()).booleanValue() && (chooseMediaViewModelA0 = A0()) != null && (mutableLiveData2 = chooseMediaViewModelA0.q) != null) {
            mutableLiveData2.observe(this, new C23558094v(new ALambdaS900S0100000_16(this, 79)));
        }
        ChooseMediaViewModel chooseMediaViewModelA02 = A0();
        if ((chooseMediaViewModelA02 == null || (mutableSharedFlow = chooseMediaViewModelA02.f) == null || BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AlbumSearchComponent$onCreate$3$1(mutableSharedFlow, this, null), 2, null) == null) && !((Boolean) this.f8556t.getValue()).booleanValue()) {
            E0();
        }
        this.l.element = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass5(null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass6(null), 2, null);
        ChooseMediaViewModel chooseMediaViewModelA03 = A0();
        if (chooseMediaViewModelA03 != null && (mutableLiveData = chooseMediaViewModelA03.p) != null) {
            mutableLiveData.observe(this, new C23558094v(new ALambdaS888S0100000_4(this, 130)));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC526250Kdg
    public final void Jn() {
        List<C0QUG> list;
        String searchPageShowTagTitle;
        MutableLiveData<C526060KdN> mutableLiveData;
        C526060KdN value;
        Map<String, C526220Kdd> map;
        HashMap map2;
        String searchPageShowTagTitle2;
        AvAlbumModel avAlbumModelZ0 = z0();
        AlbumSearchTagModel albumSearchTagModel = null;
        if (avAlbumModelZ0 != null) {
            albumSearchTagModel = avAlbumModelZ0.g5;
        }
        if (AlbumSearchTagModelKt.LIZ(albumSearchTagModel)) {
            if (albumSearchTagModel != null && Intrinsics.areEqual(albumSearchTagModel.getSearchPageShowTag(), Boolean.TRUE) && (list = (List) getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$updateCategoryTagRecDataIfNeeded$currRecData$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0QUF) obj).LIZJ;
                }
            }).getValue()) != null && !list.isEmpty()) {
                AlbumSearchTagModel albumSearchTagModel2 = z0().g5;
                String str = "相关搜索";
                if (albumSearchTagModel2 == null || (searchPageShowTagTitle = albumSearchTagModel2.getSearchPageShowTagTitle()) == null) {
                    searchPageShowTagTitle = "相关搜索";
                }
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (searchPageShowTagTitle.equals(((C0QUG) it.next()).LIZ)) {
                            return;
                        }
                    }
                }
                ChooseMediaViewModel chooseMediaViewModelA0 = A0();
                if (chooseMediaViewModelA0 != null && (mutableLiveData = chooseMediaViewModelA0.p) != null && (value = mutableLiveData.getValue()) != null && (map = value.LIZLLL) != null && !map.isEmpty() && C505060Jkb.LIZ(map)) {
                    int iLIZ = AlbumSearchConfig.LIZ().LIZ();
                    AlbumSearchTagModel albumSearchTagModel3 = z0().g5;
                    if (albumSearchTagModel3 != null && (searchPageShowTagTitle2 = albumSearchTagModel3.getSearchPageShowTagTitle()) != null) {
                        str = searchPageShowTagTitle2;
                    }
                    Set<Map.Entry<String, C526220Kdd>> setEntrySet = map.entrySet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : setEntrySet) {
                        if (!Intrinsics.areEqual(((Map.Entry) obj).getKey(), "全部")) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        Object objFirstOrNull = ((C526220Kdd) entry.getValue()).LIZIZ;
                        if (objFirstOrNull != null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C526220Kdd) entry.getValue()).LIZJ)) != null) {
                            arrayList2.add(objFirstOrNull);
                        }
                    }
                    C0QUG c0qug = new C0QUG(str, CollectionsKt___CollectionsKt.take(arrayList2, iLIZ), 2);
                    ArrayList<String> arrayList3 = c0qug.LJ;
                    Set<String> setKeySet = map.keySet();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : setKeySet) {
                        if (!Intrinsics.areEqual(obj2, "全部")) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList3.addAll(arrayList4);
                    ArrayList<MyMediaModel> arrayList5 = c0qug.LJFF;
                    Set<Map.Entry<String, C526220Kdd>> setEntrySet2 = map.entrySet();
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj3 : setEntrySet2) {
                        if (!Intrinsics.areEqual(((Map.Entry) obj3).getKey(), "全部")) {
                            arrayList6.add(obj3);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it3 = arrayList6.iterator();
                    while (it3.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it3.next();
                        Object objFirstOrNull2 = ((C526220Kdd) entry2.getValue()).LIZIZ;
                        if (objFirstOrNull2 != null || (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C526220Kdd) entry2.getValue()).LIZJ)) != null) {
                            arrayList7.add(objFirstOrNull2);
                        }
                    }
                    arrayList5.addAll(arrayList7);
                    Object value2 = getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$updateCategoryTagRecDataIfNeeded$resultMap$1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj4) {
                            return ((C0QUF) obj4).LJ;
                        }
                    }).getValue();
                    if ((value2 instanceof HashMap) && (map2 = (HashMap) value2) != null && !map2.isEmpty()) {
                        HashMap map3 = new HashMap(5);
                        map3.put("outer_tag", c0qug);
                        for (C0QUG c0qug2 : list) {
                            String str2 = c0qug2.LIZ;
                            switch (str2.hashCode()) {
                                case 654063:
                                    if (str2.equals("人物")) {
                                        map3.put("people", c0qug2);
                                        break;
                                    } else {
                                        break;
                                    }
                                case 682805:
                                    if (str2.equals("分类")) {
                                        map3.put("category", c0qug2);
                                        break;
                                    } else {
                                        break;
                                    }
                                case 720777:
                                    if (str2.equals("地点")) {
                                        map3.put("location", c0qug2);
                                        break;
                                    } else {
                                        break;
                                    }
                                case 847550:
                                    if (str2.equals("时间")) {
                                        map3.put("time", c0qug2);
                                        break;
                                    } else {
                                        break;
                                    }
                            }
                        }
                        ArrayList arrayList8 = new ArrayList(5);
                        String[] strArrLJII = AlbumSearchConfig.LIZ().LJII();
                        if (strArrLJII == null) {
                            strArrLJII = AlbumSearchConfig.LIZJ;
                        }
                        for (String str3 : strArrLJII) {
                            Object obj4 = map3.get(str3);
                            if (obj4 != null) {
                                arrayList8.add(obj4);
                            }
                        }
                        D0();
                        setState(new ALambdaS900S0100000_16(arrayList8, (ArrayList<C0QUG>) 85));
                        if (!this.v) {
                            postState(new ALambdaS900S0100000_16(arrayList8, (ArrayList<C0QUG>) 86));
                            this.v = true;
                        }
                    }
                }
            }
        }
    }

    public final MyMediaModel F0(long j) {
        MyMediaModel myMediaModelLIZLLL = MediaModelObjectPool.a.LIZLLL(j);
        if (myMediaModelLIZLLL == null) {
            return this.r.get(j);
        }
        return myMediaModelLIZLLL;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$onCreate$5", f = "AlbumSearchComponent.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$onCreate$5, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumSearchComponent.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<Boolean> mutableSharedFlow = AlbumAuthorityDataCenter.LIZ;
                MutableSharedFlow<Boolean> mutableSharedFlow2 = AlbumAuthorityDataCenter.LIZ;
                final AlbumSearchComponent albumSearchComponent = AlbumSearchComponent.this;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.094u
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        if (!((Boolean) obj2).booleanValue()) {
                            AlbumSearchComponent albumSearchComponent2 = albumSearchComponent;
                            albumSearchComponent2.D0();
                            albumSearchComponent2.setState(AFLambdaS371S0000000_16.get$arr$(26));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableSharedFlow2.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$onCreate$6", f = "AlbumSearchComponent.kt", i = {}, l = {304}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$onCreate$6, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumSearchComponent.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Flow flowDebounce = FlowKt.debounce(AlbumSearchComponent.this.o, 200L);
                final AlbumSearchComponent albumSearchComponent = AlbumSearchComponent.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.094w
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Object objS0 = albumSearchComponent.s0((C0QUA) obj2, continuation);
                        if (objS0 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return Unit.INSTANCE;
                        }
                        return objS0;
                    }
                };
                this.label = 1;
                if (flowDebounce.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final List<MyMediaModel> N0(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MyMediaModel myMediaModelF0 = F0(DataTransferHelperKt.LJFF((String) it.next()));
            if (myMediaModelF0 != null) {
                arrayList.add(myMediaModelF0);
            }
        }
        return arrayList;
    }

    public final boolean t0(String str) {
        AlbumSearchTagModel albumSearchTagModel;
        ChooseMediaViewModel chooseMediaViewModelA0;
        MutableLiveData<C526060KdN> mutableLiveData;
        C526060KdN value;
        Map<String, C526220Kdd> map;
        C526220Kdd c526220Kdd;
        MutableLiveData<List<C099G>> mutableLiveData2;
        List<C099G> value2;
        if (str == null) {
            return false;
        }
        AvAlbumModel avAlbumModelZ0 = z0();
        C099G c099g = null;
        Object next = null;
        c099g = null;
        c099g = null;
        if (avAlbumModelZ0 != null) {
            albumSearchTagModel = avAlbumModelZ0.g5;
        } else {
            albumSearchTagModel = null;
        }
        if (!AlbumSearchTagModelKt.LIZ(albumSearchTagModel) || (chooseMediaViewModelA0 = A0()) == null || (mutableLiveData = chooseMediaViewModelA0.p) == null || (value = mutableLiveData.getValue()) == null || (map = value.LIZLLL) == null || (c526220Kdd = map.get(str)) == null) {
            return false;
        }
        setState(new ALambdaS141S1100000_16(c526220Kdd, str, 2));
        if (!this.u) {
            postState(new ALambdaS141S1100000_16(c526220Kdd, str, 3));
            this.u = true;
        }
        AvAlbumModel avAlbumModelZ02 = z0();
        int size = c526220Kdd.LIZJ.size();
        C526040KdL c526040KdL = (C526040KdL) this.q.getValue(this, D[7]);
        if (c526040KdL != null && (mutableLiveData2 = c526040KdL.a) != null && (value2 = mutableLiveData2.getValue()) != null) {
            Iterator<T> it = value2.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int size2 = ((ArrayList) ((C099G) next).LIZIZ).size();
                    do {
                        Object next2 = it.next();
                        int size3 = ((ArrayList) ((C099G) next2).LIZIZ).size();
                        if (size2 < size3) {
                            next = next2;
                            size2 = size3;
                        }
                    } while (it.hasNext());
                }
            }
            c099g = (C099G) next;
        }
        AvAlbumMobUtilsKt.LJIILJJIL(avAlbumModelZ02, size, 1, str, null, c099g);
        return true;
    }

    public final <T> void I0(MutableSharedFlow<T> mutableSharedFlow, T t2) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), Dispatchers.getMain().getImmediate(), null, new AlbumSearchComponent$sendValue$1(mutableSharedFlow, t2, null), 2, null);
    }

    @Override // X.InterfaceC526250Kdg
    public final void fQ0(String str, String str2) {
        boolean z;
        C675390QUk c675390QUk = ((AlbumSearchScene) this.p.getValue()).u;
        c675390QUk.getClass();
        c675390QUk.d = System.currentTimeMillis();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            I0(this.o, new C0QUA(str, ProfileManager.VERSION, Boolean.TRUE, str));
            show();
            D0();
        } else if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            I0(this.o, new C0QUA(str2, ProfileManager.VERSION, Boolean.TRUE, null));
            show();
            D0();
        } else {
            show();
            D0();
            setState(AFLambdaS371S0000000_16.get$arr$(29));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s0(X.C0QUA r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent.s0(X.0QUA, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchComponent(MvChoosePhotoScene parentScene, ObjectContainer diContainer, QueryMediaTypes queryMediaTypes, Function0 multiSelectStateProvider) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(queryMediaTypes, "queryMediaTypes");
        Intrinsics.checkNotNullParameter(multiSelectStateProvider, "multiSelectStateProvider");
        this.a = parentScene;
        this.b = diContainer;
        this.c = queryMediaTypes;
        this.d = multiSelectStateProvider;
        this.e = C680170QfM.LIZ(diContainer, C0QLP.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC676920Qa7.class);
        this.g = C680170QfM.LIZ(diContainer, C0QRP.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC526240Kdf.class);
        this.i = C680170QfM.LIZ(diContainer, C0QNY.class);
        this.j = C680170QfM.LIZ(diContainer, C0QLK.class);
        this.k = C680170QfM.LIZ(diContainer, AvAlbumModel.class);
        this.l = new Ref.ObjectRef<>();
        this.f8555m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 126));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 125));
        this.o = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5, null);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 129));
        this.q = C680170QfM.LIZIZ(diContainer, C526040KdL.class);
        this.r = new LongSparseArray<>();
        this.f8556t = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(61));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 128));
        this.y = new ALambdaS847S0100000_16(this, 133);
        this.z = new ALambdaS847S0100000_16(this, NitaOptAB.OPEN_ALL);
        this.A = new ALambdaS847S0100000_16(this, 131);
        this.B = new ALambdaS847S0100000_16(this, 132);
        this.C = new MyMediaModel(-1L);
    }
}
