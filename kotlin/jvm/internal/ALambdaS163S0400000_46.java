package kotlin.jvm.internal;

import X.AbstractC2194381Anh;
import X.C03B7;
import X.C0UVA;
import X.C12Y1;
import X.C13KR;
import X.C14MK;
import X.C1921640zzr;
import X.C1B50;
import X.C1B52;
import X.C1B5U;
import X.C1B5V;
import X.C2181401AIt;
import X.C2191661AjJ;
import X.C2196111AqU;
import X.C2196331Aqq;
import X.C2196351Aqs;
import X.C2196431Ar0;
import X.C2202911B3m;
import X.C2307681FEl;
import X.C853280XSp;
import X.InterfaceC2186311Aag;
import X.InterfaceC2210841BXz;
import X.InterfaceC942300aWH;
import X.InterfaceC945320ab9;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.LongPressVHPresenter;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysButtonTextChange;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodListViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchMusicViewModel;
import com.ss.android.ugc.aweme.dsp.guide.collect.MusicDiversionBannerExportService;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.MainTitleTagStyle;
import com.ss.android.ugc.aweme.favorites.model.PoiCollectListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixListViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.InnerActionInsertDataCreator;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.viewmodel.PoiStreetFeedsViewModel;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.socialnotice.viewmodel.LikeUserListViewModel;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;

/* loaded from: classes42.dex */
public class ALambdaS163S0400000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0400000_46(C2307681FEl c2307681FEl, MPFBottomTabComponent mPFBottomTabComponent, C853280XSp c853280XSp, InterfaceC2210841BXz interfaceC2210841BXz, int i) {
        super(0);
        this.$t = i;
        this.l2 = c2307681FEl;
        this.l3 = mPFBottomTabComponent;
        this.l1 = c853280XSp;
        this.l0 = interfaceC2210841BXz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0400000_46(C2307681FEl c2307681FEl, MFTopTabComponent mFTopTabComponent, C853280XSp c853280XSp, InterfaceC2210841BXz interfaceC2210841BXz, int i) {
        super(0);
        this.$t = i;
        this.l2 = c2307681FEl;
        this.l3 = mFTopTabComponent;
        this.l1 = c853280XSp;
        this.l0 = interfaceC2210841BXz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0400000_46(View view, LongPressVHPresenter longPressVHPresenter, Aweme aweme, C2181401AIt c2181401AIt, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l3 = longPressVHPresenter;
        this.l0 = aweme;
        this.l2 = c2181401AIt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0400000_46(Fragment fragment, Function0 function0, KClass kClass, Function2 function2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fragment;
        this.l1 = function0;
        this.l3 = kClass;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S0400000_46(MusicDiversionBannerExportService musicDiversionBannerExportService, MusicDiversionBannerExportService musicDiversionBannerExportService2, GuideUseLunaScene guideUseLunaScene, C2196111AqU c2196111AqU, HashMap<String, String> map) {
        super(0);
        this.$t = map;
        this.l3 = musicDiversionBannerExportService;
        this.l2 = musicDiversionBannerExportService2;
        this.l1 = guideUseLunaScene;
        this.l0 = c2196111AqU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S0400000_46(Ref.ObjectRef objectRef, Ref.ObjectRef<List<C1921640zzr>> objectRef2, Ref.ObjectRef<List<List<String>>> objectRef3, ProfileNaviEditorViewModel profileNaviEditorViewModel, Integer num) {
        super(0);
        this.$t = num;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l3 = objectRef3;
        this.l0 = profileNaviEditorViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        MusicDiversionBannerExportService musicDiversionBannerExportService = (MusicDiversionBannerExportService) aLambdaS163S0400000_46.l3;
        GuideUseLunaScene guideUseLunaScene = (GuideUseLunaScene) aLambdaS163S0400000_46.l2;
        C2196111AqU c2196111AqU = (C2196111AqU) aLambdaS163S0400000_46.l1;
        HashMap map = (HashMap) aLambdaS163S0400000_46.l0;
        musicDiversionBannerExportService.getClass();
        MusicDiversionBannerExportService.LIZJ(guideUseLunaScene, c2196111AqU, null, map, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        T t2;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS163S0400000_46.l0;
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            t2 = "下载汽水听高清音质版本";
        } else {
            t2 = "去汽水听高清音质版本";
        }
        objectRef.element = t2;
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l2).element = "打开汽水听高清音质版本";
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l1).element = "去听高清音质版";
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l3).element = "去听高清音质版";
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        T t2;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS163S0400000_46.l0;
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            t2 = "下载汽水免费听完整版";
        } else if (DownloadComplianceKeysButtonTextChange.LIZIZ()) {
            t2 = "免费听完整版";
        } else {
            t2 = "去汽水免费听完整版";
        }
        objectRef.element = t2;
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l2).element = "打开汽水免费听完整版";
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l1).element = "免费听完整版";
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l3).element = "免费听完整版";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (Unit) C2191661AjJ.LIZ().LJIIL(new ALambdaS163S0400000_46((Ref.ObjectRef) aLambdaS163S0400000_46.l0, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l2, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l1, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l3, (Ref.ObjectRef<String>) 11), new ALambdaS158S0400000_39((Ref.ObjectRef) aLambdaS163S0400000_46.l0, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l2, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l1, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l3, (Ref.ObjectRef<String>) 9));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l0).element = "去汽水听高清音质版本";
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l2).element = "打开汽水听高清音质版本";
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l1).element = "去听高清音质版";
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l3).element = "去听高清音质版";
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        T t2;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS163S0400000_46.l0;
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            t2 = "下载汽水免费听完整版";
        } else {
            t2 = "去汽水免费听完整版";
        }
        objectRef.element = t2;
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l2).element = "打开汽水免费听完整版";
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l1).element = "免费听完整版";
        ((Ref.ObjectRef) aLambdaS163S0400000_46.l3).element = "免费听完整版";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (Unit) C2191661AjJ.LIZ().LJIIL(new ALambdaS163S0400000_46((Ref.ObjectRef) aLambdaS163S0400000_46.l0, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l2, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l1, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l3, (Ref.ObjectRef<String>) 14), new ALambdaS158S0400000_39((Ref.ObjectRef) aLambdaS163S0400000_46.l0, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l2, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l1, (Ref.ObjectRef<String>) aLambdaS163S0400000_46.l3, (Ref.ObjectRef<String>) 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        ((View) aLambdaS163S0400000_46.l1).getParent().requestDisallowInterceptTouchEvent(true);
        FeedScene scene = ((LongPressVHPresenter) aLambdaS163S0400000_46.l3).f;
        Aweme aweme = (Aweme) aLambdaS163S0400000_46.l0;
        C2181401AIt mobInfo = (C2181401AIt) aLambdaS163S0400000_46.l2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mobInfo, "mobInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C14MK.LIZIZ(eventMapBuilderNewBuilder, scene, aweme);
        eventMapBuilderNewBuilder.appendParam("enter_method", mobInfo.LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_long_press_panel", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobLongPressPanelShow", "(Lcom/bytedance/ies/ugc/aweme/hangout/feed/config/FeedScene;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/bytedance/ies/ugc/aweme/hangout/feed/panel/ui/ActionPanel$MobInfo;)V", "0");
        ((LongPressVHPresenter) aLambdaS163S0400000_46.l3).p.i.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        Fragment fragment = (Fragment) aLambdaS163S0400000_46.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS163S0400000_46.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS163S0400000_46.l3));
        Function2 function2 = (Function2) aLambdaS163S0400000_46.l0;
        Fragment fragment2 = (Fragment) aLambdaS163S0400000_46.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(GoodListViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS515S0200000_42(function2, fragment2, 41));
        return jediViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        int iLJIIZILJ;
        AbstractC2194381Anh abstractC2194381Anh;
        C03B7.LJ((C03B7) aLambdaS163S0400000_46.l1, ((C0UVA) aLambdaS163S0400000_46.l3).LIZ);
        C03B7.LJ((C03B7) aLambdaS163S0400000_46.l1, ((C0UVA) aLambdaS163S0400000_46.l3).LIZIZ);
        C03B7 c03b7 = (C03B7) aLambdaS163S0400000_46.l1;
        WeakReference weakReference = (WeakReference) aLambdaS163S0400000_46.l2;
        if (weakReference != null && (abstractC2194381Anh = (AbstractC2194381Anh) weakReference.get()) != null) {
            iLJIIZILJ = abstractC2194381Anh.LJIIZILJ();
        } else {
            iLJIIZILJ = -1;
        }
        c03b7.LIZJ(Integer.valueOf(iLJIIZILJ), "risk_result", false, "default");
        ((C03B7) aLambdaS163S0400000_46.l1).LIZJ(((Track) aLambdaS163S0400000_46.l0).getId(), "group_id", false, "default");
        ((C03B7) aLambdaS163S0400000_46.l1).LIZJ("dsp_comment", "mini_page", true, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        int iLJIIZILJ;
        AbstractC2194381Anh abstractC2194381Anh;
        C03B7.LJ((C03B7) aLambdaS163S0400000_46.l1, ((C0UVA) aLambdaS163S0400000_46.l3).LIZ);
        C03B7.LJ((C03B7) aLambdaS163S0400000_46.l1, ((C0UVA) aLambdaS163S0400000_46.l3).LIZIZ);
        C03B7 c03b7 = (C03B7) aLambdaS163S0400000_46.l1;
        WeakReference weakReference = (WeakReference) aLambdaS163S0400000_46.l2;
        if (weakReference != null && (abstractC2194381Anh = (AbstractC2194381Anh) weakReference.get()) != null) {
            iLJIIZILJ = abstractC2194381Anh.LJIIZILJ();
        } else {
            iLJIIZILJ = -1;
        }
        c03b7.LIZJ(Integer.valueOf(iLJIIZILJ), "risk_result", false, "default");
        ((C03B7) aLambdaS163S0400000_46.l1).LIZJ(((Video) aLambdaS163S0400000_46.l0).getVideoId(), "group_id", false, "default");
        ((C03B7) aLambdaS163S0400000_46.l1).LIZJ("dsp_comment", "mini_page", true, "default");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) aLambdaS163S0400000_46.l1;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(appCompatActivity, ((ViewModelFactoryOwner) appCompatActivity).getViewModelFactory());
        String name = JvmClassMappingKt.getJavaClass((KClass) aLambdaS163S0400000_46.l3).getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
        ViewModel viewModel = viewModelProviderOf.get(name, (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS163S0400000_46.l2));
        Function2 function2 = (Function2) aLambdaS163S0400000_46.l0;
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) aLambdaS163S0400000_46.l1;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(PoiStreetFeedsViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS518S0200000_46(function2, appCompatActivity2, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        Fragment fragment = (Fragment) aLambdaS163S0400000_46.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS163S0400000_46.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS163S0400000_46.l3));
        Function2 function2 = (Function2) aLambdaS163S0400000_46.l0;
        Fragment fragment2 = (Fragment) aLambdaS163S0400000_46.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(SearchMusicViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS518S0200000_46(function2, fragment2, 32));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) aLambdaS163S0400000_46.l1;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(appCompatActivity, ((ViewModelFactoryOwner) appCompatActivity).getViewModelFactory());
        String name = JvmClassMappingKt.getJavaClass((KClass) aLambdaS163S0400000_46.l3).getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
        ViewModel viewModel = viewModelProviderOf.get(name, (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS163S0400000_46.l2));
        Function2 function2 = (Function2) aLambdaS163S0400000_46.l0;
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) aLambdaS163S0400000_46.l1;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(LikeUserListViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS515S0200000_42(function2, appCompatActivity2, 93));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS163S0400000_46 r7) {
        /*
            java.lang.Object r6 = r7.l3
            com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel r6 = (com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel) r6
            java.lang.Object r0 = r7.l2
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r7.l0
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r5 = r7.l1
            X.1Aag r5 = (X.InterfaceC2186311Aag) r5
            com.bytedance.jedi.arch.State r4 = r6.getState()
            com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState r4 = (com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState) r4
            java.lang.Object r0 = r0.getKey()
            java.lang.String r3 = "emotion"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r2 = 0
            if (r0 == 0) goto L4a
            boolean r0 = com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel.zl1(r1)
            if (r0 == 0) goto L4a
            java.util.List r1 = r4.getHighTabList()
            if (r1 == 0) goto L48
            int r0 = r4.getCurHighTabIndex()
            java.lang.Object r0 = r1.get(r0)
            X.1Ab2 r0 = (X.InterfaceC2186531Ab2) r0
            if (r0 == 0) goto L48
            java.lang.String r0 = r0.getKey()
        L3f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L4a
        L45:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L48:
            r0 = 0
            goto L3f
        L4a:
            r6.Ul1(r2, r5)
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS163S0400000_46.invoke$21(kotlin.jvm.internal.ALambdaS163S0400000_46):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        T t2;
        T t3 = ((Ref.ObjectRef) aLambdaS163S0400000_46.l1).element;
        if (t3 != 0 && (t2 = ((Ref.ObjectRef) aLambdaS163S0400000_46.l2).element) != 0) {
            ProfileNaviEditorViewModel profileNaviEditorViewModel = (ProfileNaviEditorViewModel) aLambdaS163S0400000_46.l3;
            Integer num = (Integer) aLambdaS163S0400000_46.l0;
            List list = (List) t3;
            List list2 = (List) t2;
            profileNaviEditorViewModel.getClass();
            if (num != null) {
                num.intValue();
                if (num.intValue() < list.size()) {
                    Iterator<T> it = ((C1921640zzr) list.get(num.intValue())).LIZ.iterator();
                    while (it.hasNext()) {
                        profileNaviEditorViewModel.setStateImmediate(new ALambdaS518S0200000_46((InterfaceC2186311Aag) it.next(), num, 159));
                    }
                }
                if (num.intValue() < list.size()) {
                    profileNaviEditorViewModel.Il1(list2, false, num);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        Fragment fragment = (Fragment) aLambdaS163S0400000_46.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS163S0400000_46.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS163S0400000_46.l3));
        Function2 function2 = (Function2) aLambdaS163S0400000_46.l0;
        Fragment fragment2 = (Fragment) aLambdaS163S0400000_46.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(PoiCollectListViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS515S0200000_42(function2, fragment2, 48));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        Fragment fragment = (Fragment) aLambdaS163S0400000_46.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS163S0400000_46.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS163S0400000_46.l3));
        Function2 function2 = (Function2) aLambdaS163S0400000_46.l0;
        Fragment fragment2 = (Fragment) aLambdaS163S0400000_46.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(MediaMixAndNewMixListViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS518S0200000_46(function2, fragment2, 98));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        Fragment fragment = (Fragment) aLambdaS163S0400000_46.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS163S0400000_46.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS163S0400000_46.l3));
        Function2 function2 = (Function2) aLambdaS163S0400000_46.l0;
        Fragment fragment2 = (Fragment) aLambdaS163S0400000_46.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(MediaMixListViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS518S0200000_46(function2, fragment2, 99));
        return jediViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        Aweme aweme;
        List list = (List) aLambdaS163S0400000_46.l0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof C13KR) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CardUIUtilsKt.LJFF((C13KR) it.next());
        }
        InnerActionInsertDataCreator innerActionInsertDataCreator = (InnerActionInsertDataCreator) aLambdaS163S0400000_46.l3;
        List<C2Model> list2 = (List) aLambdaS163S0400000_46.l0;
        innerActionInsertDataCreator.getClass();
        for (C2Model c2Model : list2) {
            if (c2Model instanceof MLChannelPlayableCardModel) {
                Aweme aweme2 = ((MLChannelPlayableCardModel) c2Model).a;
                Intrinsics.checkNotNullParameter(aweme2, "<this>");
                aweme2.putOtherParams("IS_FORCE_INSERT_DATA", Boolean.TRUE);
            } else if (c2Model instanceof MLChannelStaticCardModel) {
                Aweme aweme3 = ((MLChannelStaticCardModel) c2Model).a;
                if (aweme3 != null) {
                    aweme3.putOtherParams("IS_FORCE_INSERT_DATA", Boolean.TRUE);
                }
            } else if ((c2Model instanceof InterfaceC945320ab9) && (aweme = ((InterfaceC942300aWH) c2Model).getAweme()) != null) {
                aweme.putOtherParams("IS_FORCE_INSERT_DATA", Boolean.TRUE);
            }
        }
        C2202911B3m c2202911B3m = C1B5V.LJ;
        if (c2202911B3m != null) {
            c2202911B3m.LIZIZ = ((List) aLambdaS163S0400000_46.l0).size();
        }
        ((C1B52) aLambdaS163S0400000_46.l2).wM(new C1B50((C1B5U) aLambdaS163S0400000_46.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        Function0 function0 = (Function0) aLambdaS163S0400000_46.l1;
        if (function0 != null) {
            function0.invoke();
        }
        Integer num = (Integer) aLambdaS163S0400000_46.l0;
        if (num != null && num.intValue() < ((List) aLambdaS163S0400000_46.l2).size()) {
            List<InterfaceC2186311Aag> list = ((C1921640zzr) ((List) aLambdaS163S0400000_46.l2).get(((Integer) aLambdaS163S0400000_46.l0).intValue())).LIZ;
            ProfileNaviEditorViewModel profileNaviEditorViewModel = (ProfileNaviEditorViewModel) aLambdaS163S0400000_46.l3;
            Integer num2 = (Integer) aLambdaS163S0400000_46.l0;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                profileNaviEditorViewModel.Ul1(num2.intValue(), (InterfaceC2186311Aag) it.next());
            }
        } else {
            List list2 = (List) aLambdaS163S0400000_46.l2;
            ProfileNaviEditorViewModel profileNaviEditorViewModel2 = (ProfileNaviEditorViewModel) aLambdaS163S0400000_46.l3;
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Iterator<T> it2 = ((C1921640zzr) obj).LIZ.iterator();
                while (it2.hasNext()) {
                    profileNaviEditorViewModel2.Ul1(i, (InterfaceC2186311Aag) it2.next());
                }
                i = i2;
            }
        }
        ProfileNaviEditorViewModel profileNaviEditorViewModel3 = (ProfileNaviEditorViewModel) aLambdaS163S0400000_46.l3;
        profileNaviEditorViewModel3.Il1(profileNaviEditorViewModel3.ul1().LIZJ(), true, (Integer) aLambdaS163S0400000_46.l0);
        ProfileNaviEditorViewModel profileNaviEditorViewModel4 = (ProfileNaviEditorViewModel) aLambdaS163S0400000_46.l3;
        profileNaviEditorViewModel4.Gl1((Integer) aLambdaS163S0400000_46.l0, profileNaviEditorViewModel4.ul1().LIZ());
        ((ProfileNaviEditorViewModel) aLambdaS163S0400000_46.l3).setStateImmediate(AFLambdaS405S0000000_46.get$arr$(299));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS163S0400000_46 aLambdaS163S0400000_46) {
        C2196351Aqs c2196351Aqs;
        MainTitleTagStyle mainTitleTagStyle;
        T c12y1;
        Object second;
        C2196351Aqs c2196351Aqs2 = (C2196351Aqs) aLambdaS163S0400000_46.l2;
        MainTitleTagStyle mainTitleTagStyle2 = null;
        if (c2196351Aqs2 != null) {
            mainTitleTagStyle2 = c2196351Aqs2.LJIIIZ;
        }
        if (mainTitleTagStyle2 != MainTitleTagStyle.DEFAULT && Intrinsics.areEqual(((C2196331Aqq) aLambdaS163S0400000_46.l1).LIZLLL, NetMediaType.TRACK.getServerValue()) && (c2196351Aqs = (C2196351Aqs) aLambdaS163S0400000_46.l2) != null && (mainTitleTagStyle = c2196351Aqs.LJIIIZ) != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS163S0400000_46.l0;
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS163S0400000_46.l3;
            Pair pair = TuplesKt.to(mainTitleTagStyle.getOldUserText(), mainTitleTagStyle.getNewUserText());
            Object first = pair.getFirst();
            if (first != null && (second = pair.getSecond()) != null) {
                String str = (String) second;
                String str2 = (String) first;
                if (DownloadComplianceKeysButtonTextChange.LIZ()) {
                    int i = C2196431Ar0.LIZ[mainTitleTagStyle.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            c12y1 = new C12Y1(str2, str, 12);
                        } else {
                            MainTitleTagStyle mainTitleTagStyle3 = MainTitleTagStyle.HIGH_QUALITY_AB;
                            c12y1 = new C12Y1(String.valueOf(mainTitleTagStyle3.getOldUserText()), String.valueOf(mainTitleTagStyle3.getNewUserText()), 12);
                        }
                    } else {
                        MainTitleTagStyle mainTitleTagStyle4 = MainTitleTagStyle.VIP_AB;
                        c12y1 = new C12Y1(String.valueOf(mainTitleTagStyle4.getOldUserText()), String.valueOf(mainTitleTagStyle4.getNewUserText()), 12);
                    }
                } else if (DownloadComplianceKeysButtonTextChange.LIZIZ() && C2196431Ar0.LIZ[mainTitleTagStyle.ordinal()] == 1) {
                    MainTitleTagStyle mainTitleTagStyle5 = MainTitleTagStyle.VIP_ANOTHER_AB;
                    c12y1 = new C12Y1(String.valueOf(mainTitleTagStyle5.getOldUserText()), String.valueOf(mainTitleTagStyle5.getNewUserText()), 12);
                } else {
                    c12y1 = new C12Y1(str2, str, 12);
                }
            } else {
                c12y1 = objectRef.element;
            }
            objectRef.element = c12y1;
            String subTitle = mainTitleTagStyle.getSubTitle();
            T t2 = subTitle;
            if (subTitle == null) {
                t2 = objectRef2.element;
            }
            objectRef2.element = t2;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009b  */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS163S0400000_46 r10) {
        /*
            X.1BUJ r2 = X.C1BUJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "call showAnimation with pizza: "
            r1.append(r0)
            java.lang.Object r0 = r10.l2
            X.1FEl r0 = (X.C2307681FEl) r0
            java.lang.String r0 = r0.LIZ
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            java.lang.Object r0 = r10.l2
            X.1FEl r0 = (X.C2307681FEl) r0
            java.lang.String r0 = r0.LIZJ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "MPFBottomTabComponent"
            r2.LIZLLL(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.homepage.experiment.HomeTabLottieDisableAccessPz.LIZ()
            r3 = 1
            if (r0 == 0) goto L52
            java.lang.String r0 = "disable verify"
            r2.LIZLLL(r1, r0)
            java.lang.Object r2 = r10.l3
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r2 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r2
            java.lang.Object r1 = r10.l2
            X.1FEl r1 = (X.C2307681FEl) r1
            java.lang.Object r0 = r10.l1
            X.0XSp r0 = (X.C853280XSp) r0
            r2.showAnimation(r1, r0)
            java.lang.Object r0 = r10.l0
            X.1BXz r0 = (X.InterfaceC2210841BXz) r0
            if (r0 == 0) goto L4f
            r0.onResult(r3)
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            java.lang.Object r2 = r10.l3
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r2 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r2
            boolean r0 = r2.B
            if (r0 != 0) goto L65
            X.1BXv r1 = new X.1BXv
            java.lang.String r0 = "root"
            r1.<init>(r0)
            r2.z = r1
            r2.B = r3
        L65:
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            java.lang.Object r1 = r10.l2
            X.1FEl r1 = (X.C2307681FEl) r1
            java.lang.String r0 = r1.LIZJ
            r9.element = r0
            java.lang.String r4 = r1.LIZ
            r0 = 2
            java.lang.String[] r1 = new java.lang.String[r0]
            r0 = 0
            r1[r0] = r4
            java.lang.String r0 = "bottom_bar"
            r1[r3] = r0
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r1)
            T r0 = r9.element
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L9f
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            X.1BXY r1 = r0.getHomeTabPzAbility()
            if (r1 == 0) goto L9b
            r0 = 3
            java.lang.String r0 = r1.Ho0(r0, r4)
            if (r0 != 0) goto L9d
        L9b:
            java.lang.String r0 = ""
        L9d:
            r9.element = r0
        L9f:
            java.lang.Object r0 = r10.l3
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r0 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r0
            X.1BXv r0 = r0.z
            if (r0 == 0) goto Ldd
            T r1 = r9.element
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "componentId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "locs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.homepage.tab.pztask.LottieTask r5 = new com.ss.android.ugc.aweme.homepage.tab.pztask.LottieTask
            r5.<init>(r4, r1, r2)
        Lbf:
            java.lang.Object r3 = r10.l3
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r3 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r3
            X.1BXv r0 = r3.z
            if (r0 == 0) goto L4f
            X.1BXw r2 = new X.1BXw
            java.lang.Object r6 = r10.l2
            X.1FEl r6 = (X.C2307681FEl) r6
            java.lang.Object r7 = r10.l1
            X.0XSp r7 = (X.C853280XSp) r7
            java.lang.Object r8 = r10.l0
            X.1BXz r8 = (X.InterfaceC2210841BXz) r8
            r2.<init>()
            r0.LJII(r4, r5, r2)
            goto L4f
        Ldd:
            r5 = 0
            goto Lbf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS163S0400000_46.invoke$8(kotlin.jvm.internal.ALambdaS163S0400000_46):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009b  */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS163S0400000_46 r10) {
        /*
            X.1BUJ r2 = X.C1BUJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "call showAnimation with pizza: "
            r1.append(r0)
            java.lang.Object r0 = r10.l2
            X.1FEl r0 = (X.C2307681FEl) r0
            java.lang.String r0 = r0.LIZ
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            java.lang.Object r0 = r10.l2
            X.1FEl r0 = (X.C2307681FEl) r0
            java.lang.String r0 = r0.LIZJ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "MFTopTabComponent"
            r2.LIZLLL(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.homepage.experiment.HomeTabLottieDisableAccessPz.LIZ()
            r3 = 1
            if (r0 == 0) goto L52
            java.lang.String r0 = "disable verify"
            r2.LIZLLL(r1, r0)
            java.lang.Object r2 = r10.l3
            com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent r2 = (com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent) r2
            java.lang.Object r1 = r10.l2
            X.1FEl r1 = (X.C2307681FEl) r1
            java.lang.Object r0 = r10.l1
            X.0XSp r0 = (X.C853280XSp) r0
            r2.showAnimation(r1, r0)
            java.lang.Object r0 = r10.l0
            X.1BXz r0 = (X.InterfaceC2210841BXz) r0
            if (r0 == 0) goto L4f
            r0.onResult(r3)
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            java.lang.Object r2 = r10.l3
            com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent r2 = (com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent) r2
            boolean r0 = r2.z
            if (r0 != 0) goto L65
            X.1BXv r1 = new X.1BXv
            java.lang.String r0 = "homepage_home"
            r1.<init>(r0)
            r2.x = r1
            r2.z = r3
        L65:
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            java.lang.Object r1 = r10.l2
            X.1FEl r1 = (X.C2307681FEl) r1
            java.lang.String r0 = r1.LIZJ
            r9.element = r0
            java.lang.String r4 = r1.LIZ
            r0 = 2
            java.lang.String[] r1 = new java.lang.String[r0]
            r0 = 0
            r1[r0] = r4
            java.lang.String r0 = "top_bar"
            r1[r3] = r0
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r1)
            T r0 = r9.element
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L9f
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            X.1BXY r1 = r0.getHomeTabPzAbility()
            if (r1 == 0) goto L9b
            r0 = 3
            java.lang.String r0 = r1.Ho0(r0, r4)
            if (r0 != 0) goto L9d
        L9b:
            java.lang.String r0 = ""
        L9d:
            r9.element = r0
        L9f:
            java.lang.Object r0 = r10.l3
            com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent r0 = (com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent) r0
            X.1BXv r0 = r0.x
            if (r0 == 0) goto Ldd
            T r1 = r9.element
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "componentId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "locs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.homepage.tab.pztask.LottieTask r5 = new com.ss.android.ugc.aweme.homepage.tab.pztask.LottieTask
            r5.<init>(r4, r1, r2)
        Lbf:
            java.lang.Object r3 = r10.l3
            com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent r3 = (com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent) r3
            X.1BXv r0 = r3.x
            if (r0 == 0) goto L4f
            X.1BXx r2 = new X.1BXx
            java.lang.Object r6 = r10.l2
            X.1FEl r6 = (X.C2307681FEl) r6
            java.lang.Object r7 = r10.l1
            X.0XSp r7 = (X.C853280XSp) r7
            java.lang.Object r8 = r10.l0
            X.1BXz r8 = (X.InterfaceC2210841BXz) r8
            r2.<init>()
            r0.LJII(r4, r5, r2)
            goto L4f
        Ldd:
            r5 = 0
            goto Lbf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS163S0400000_46.invoke$9(kotlin.jvm.internal.ALambdaS163S0400000_46):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S0400000_46(List list, List<? extends C2Model> list2, InnerActionInsertDataCreator innerActionInsertDataCreator, C1B52 c1b52, C1B5U c1b5u) {
        super(0);
        this.$t = c1b5u;
        this.l0 = list;
        this.l3 = list2;
        this.l2 = innerActionInsertDataCreator;
        this.l1 = c1b52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S0400000_46(C2196351Aqs c2196351Aqs, C2196351Aqs c2196351Aqs2, C2196331Aqq c2196331Aqq, Ref.ObjectRef<C12Y1> objectRef, Ref.ObjectRef<String> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l2 = c2196351Aqs;
        this.l1 = c2196351Aqs2;
        this.l0 = c2196331Aqq;
        this.l3 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S0400000_46(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Ref.ObjectRef<String> objectRef4, Ref.ObjectRef<String> objectRef5) {
        super(0);
        this.$t = objectRef5;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = objectRef3;
        this.l3 = objectRef4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S0400000_46(ProfileNaviEditorViewModel profileNaviEditorViewModel, ProfileNaviEditorViewModel profileNaviEditorViewModel2, Map.Entry<String, ? extends InterfaceC2186311Aag> entry, Integer num, InterfaceC2186311Aag interfaceC2186311Aag) {
        super(0);
        this.$t = interfaceC2186311Aag;
        this.l3 = profileNaviEditorViewModel;
        this.l2 = profileNaviEditorViewModel2;
        this.l0 = entry;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0400000_46(AppCompatActivity appCompatActivity, KClass kClass, Function2 function2, KClass kClass2, int i) {
        super(0);
        this.$t = i;
        this.l1 = appCompatActivity;
        this.l2 = kClass;
        this.l0 = function2;
        this.l3 = kClass2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S0400000_46(Function0 function0, Function0<Unit> function02, Integer num, List<C1921640zzr> list, ProfileNaviEditorViewModel profileNaviEditorViewModel) {
        super(0);
        this.$t = profileNaviEditorViewModel;
        this.l1 = function0;
        this.l0 = function02;
        this.l2 = num;
        this.l3 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S0400000_46(C03B7 c03b7, C03B7 c03b72, C0UVA c0uva, WeakReference<AbstractC2194381Anh> weakReference, Video video) {
        super(0);
        this.$t = video;
        this.l1 = c03b7;
        this.l3 = c03b72;
        this.l2 = c0uva;
        this.l0 = weakReference;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S0400000_46(C03B7 c03b7, C03B7 c03b72, C0UVA c0uva, WeakReference<AbstractC2194381Anh> weakReference, Track track) {
        super(0);
        this.$t = track;
        this.l1 = c03b7;
        this.l3 = c03b72;
        this.l2 = c0uva;
        this.l0 = weakReference;
    }
}
