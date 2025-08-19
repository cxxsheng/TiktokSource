package com.ss.android.ugc.aweme.album.als.search;

import X.C0QU4;
import X.C0QU5;
import X.C1250304o6;
import X.C1868270ybm;
import X.C2274291DtI;
import X.C23608096t;
import X.C2386709Gs;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC526240Kdf;
import X.InterfaceC526250Kdg;
import X.InterfaceC680210QfQ;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceComponent;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityFragment;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanRepo;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.property.AlbumSearchConfig;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModelKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes9.dex */
public final class AlbumSearchEntranceComponent extends UISlotComponent<InterfaceC526240Kdf, AlbumSearchEntranceScene, C0QU5, C1250304o6> implements InterfaceC526240Kdf, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Ref.ObjectRef<Job> d;
    public final Lazy e;
    public final Function0<AlbumSearchEntranceScene> f;
    public final Function0<C0QU5> g;
    public final Function0<C1250304o6> h;
    public final Lazy i;
    public final C694510R5y<Unit> j;
    public final C694510R5y k;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QU5> getDefaultStates() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1250304o6> getSceneActions() {
        return this.h;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<AlbumSearchEntranceScene> getSceneInstance() {
        return this.f;
    }

    @Override // X.InterfaceC526240Kdf
    public final C694510R5y tz() {
        return this.k;
    }

    @Override // X.InterfaceC526240Kdf
    public final void QF() {
        setState(new ALambdaS31S0001000_16(0, 7));
    }

    public final C0QU4 u0() {
        return (C0QU4) this.i.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.d.element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AlbumSearchEntranceComponent.class, "albumSearchApi", "getAlbumSearchApi()Lcom/ss/android/ugc/aweme/album/als/search/AlbumSearchApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AlbumSearchEntranceComponent.class, "chooseMediaViewModel", "getChooseMediaViewModel()Lcom/ss/android/ugc/aweme/album/model/ChooseMediaViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2, null);
        ((ChooseMediaViewModel) this.c.getValue(this, l[1])).p.observe(this, new C23608096t(new ALambdaS888S0100000_4(this, 131)));
        AvAlbumMobUtilsKt.LJIIJJI(u0().LIZ.invoke(), "album_page");
        ILAScanRepo.LIZIZ().storeBoolean("key_album_search_bar_show", true);
        C1868270ybm.LIZJ.LJIIJJI("ila_scan_repo", "[storeAlbumSearchBarShow] true");
    }

    public final String t0() {
        String tagText;
        AlbumSearchTagModel albumSearchTagModel = u0().LIZ.invoke().g5;
        if (AlbumSearchTagModelKt.LIZ(albumSearchTagModel)) {
            String tagText2 = null;
            if (albumSearchTagModel != null) {
                String searchBarHint = albumSearchTagModel.getSearchBarHint();
                if (searchBarHint != null && !StringsKt__StringsKt.isBlank(searchBarHint)) {
                    if (albumSearchTagModel != null) {
                        tagText2 = albumSearchTagModel.getSearchBarHint();
                    }
                    Intrinsics.checkNotNull(tagText2);
                    return tagText2;
                }
                if (albumSearchTagModel != null && (tagText = albumSearchTagModel.getTagText()) != null && !StringsKt__StringsKt.isBlank(tagText)) {
                    if (albumSearchTagModel != null) {
                        tagText2 = albumSearchTagModel.getTagText();
                    }
                    Intrinsics.checkNotNull(tagText2);
                    return tagText2;
                }
            }
        }
        String strLJIIIZ = AlbumSearchConfig.LIZ().LJIIIZ();
        if (strLJIIIZ == null || strLJIIIZ.length() == 0) {
            return "搜索美食、自拍、风景";
        }
        return strLJIIIZ;
    }

    @Override // X.InterfaceC526240Kdf
    public final void CN0(int i) {
        setState(new ALambdaS31S0001000_16(i, 6));
    }

    @Override // X.InterfaceC526240Kdf
    public final void Cd1(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setState(new ALambdaS67S1000000_16(text, 0));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceComponent$onCreate$1", f = "AlbumSearchEntranceComponent.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceComponent$onCreate$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumSearchEntranceComponent.this.new AnonymousClass1(continuation);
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
                final AlbumSearchEntranceComponent albumSearchEntranceComponent = AlbumSearchEntranceComponent.this;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.096s
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        ((Boolean) obj2).booleanValue();
                        AlbumSearchEntranceComponent albumSearchEntranceComponent2 = albumSearchEntranceComponent;
                        albumSearchEntranceComponent2.setState(new ALambdaS900S0100000_16(albumSearchEntranceComponent2, 87));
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchEntranceComponent(MvChoosePhotoScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC526250Kdg.class);
        this.c = C680170QfM.LIZ(diContainer, ChooseMediaViewModel.class);
        this.d = new Ref.ObjectRef<>();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 135));
        this.f = new ALambdaS847S0100000_16(this, 138);
        this.g = new ALambdaS847S0100000_16(this, 134);
        this.h = new ALambdaS847S0100000_16(this, 136);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 137));
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.j = c694510R5y;
        this.k = c694510R5y;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlinx.coroutines.Job] */
    public static void s0(AlbumSearchEntranceComponent albumSearchEntranceComponent, String str, String str2, int i) {
        String str3;
        String str4 = str2;
        String str5 = str;
        if ((i & 1) != 0) {
            str5 = null;
        }
        if ((i & 2) != 0) {
            str4 = null;
        }
        albumSearchEntranceComponent.j.LJI(Unit.INSTANCE);
        boolean zLIZ = AlbumAuthorityDataCenter.LIZ();
        if ((str5 == null || StringsKt__StringsKt.isBlank(str5)) && (str4 == null || StringsKt__StringsKt.isBlank(str4))) {
            AvAlbumMobUtilsKt.LJIIJ(albumSearchEntranceComponent.u0().LIZ.invoke(), "album_page", zLIZ);
        } else {
            AvAlbumModel avAlbumModelInvoke = albumSearchEntranceComponent.u0().LIZ.invoke();
            if (str4 == null) {
                if (str5 == null) {
                    str3 = "";
                } else {
                    str3 = str5;
                }
            } else {
                str3 = str4;
            }
            AvAlbumMobUtilsKt.LJIIL(avAlbumModelInvoke, str3, "recommend_related_picture_album");
        }
        if (zLIZ) {
            ((InterfaceC526250Kdg) albumSearchEntranceComponent.b.getValue(albumSearchEntranceComponent, l[0])).fQ0(str5, str4);
            return;
        }
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(C2274291DtI.LJ(albumSearchEntranceComponent));
        if (fragmentActivityTryAsFragmentActivity == null) {
            return;
        }
        C2386709Gs c2386709Gs = AlbumAuthorityFragment.Companion;
        AvAlbumModel avAlbumModelInvoke2 = albumSearchEntranceComponent.u0().LIZ.invoke();
        c2386709Gs.getClass();
        C2386709Gs.LIZ(fragmentActivityTryAsFragmentActivity, avAlbumModelInvoke2);
        Job job = albumSearchEntranceComponent.d.element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        albumSearchEntranceComponent.d.element = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(albumSearchEntranceComponent), Dispatchers.getMain().getImmediate(), null, new AlbumSearchEntranceComponent$checkCanShowSearchPage$1(albumSearchEntranceComponent, fragmentActivityTryAsFragmentActivity, str5, str4, null), 2, null);
        ThreadExtensionKt.postOnUIThread(32L, new ALambdaS529S0200000_4(fragmentActivityTryAsFragmentActivity, albumSearchEntranceComponent, 17));
    }
}
