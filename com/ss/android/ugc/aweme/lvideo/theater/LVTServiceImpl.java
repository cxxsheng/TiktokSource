package com.ss.android.ugc.aweme.lvideo.theater;

import X.AbstractC942050aVs;
import X.C09HI;
import X.C09I3;
import X.C09JB;
import X.C09JE;
import X.C09L7;
import X.C10CB;
import X.C10CC;
import X.C10CD;
import X.C10D6;
import X.C23479091u;
import X.C242000pr;
import X.C942070aVu;
import X.InterfaceC2392009It;
import X.InterfaceC853900XUz;
import X.InterfaceC880270YYk;
import X.InterfaceC942030aVq;
import X.InterfaceC943460aY9;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterNewPageVersionAB;
import com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterFragment;
import com.ss.android.ugc.aweme.lvideo.filter.utils.RetorfitUtilsKt;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVCardSpanType;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendVideoScene;
import com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService;
import com.ss.android.ugc.aweme.lvideo.theater.collect.LVTCollectViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.entry_guide.LVTEntryGuideBloc;
import com.ss.android.ugc.aweme.lvideo.theater.homepage.LVTheaterEntranceFragment;
import com.ss.android.ugc.aweme.lvideo.theater.homepage.component.MPFTheaterComponent;
import com.ss.android.ugc.aweme.lvideo.theater.model.PreviewLVideo;
import com.ss.android.ugc.aweme.lvideo.theater.newui.player.container.LynxEntMixPlayer;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.pad.PadRecommendVideoVH;
import com.ss.android.ugc.aweme.lvideo.theater.repository.TheaterApiV2;
import com.ss.android.ugc.aweme.lvideo.videotask.down.LVTVideoTaskActivityVM;
import com.ss.android.ugc.aweme.lvideo.web.LVTBulletContainerFragment;
import com.ss.android.ugc.aweme.model.router.LongVideoRelatedParams;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.pad_api.experiment.PadCinemaExperiment;
import com.ss.android.ugc.aweme.theater.TheaterPageConfig;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes33.dex */
public final class LVTServiceImpl implements ILVTService {
    public static volatile LVTServiceImpl LIZIZ;

    public static LVTServiceImpl LJJIFFI() {
        if (LIZIZ == null) {
            synchronized (LVTServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LVTServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final boolean LJIILLIIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Class<?> LJI() {
        return LVTheaterEntranceFragment.class;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final InterfaceC853900XUz LJIILIIL() {
        return LVTEntryGuideBloc.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Object LIZLLL() {
        return new MPFTheaterComponent();
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final String LJ() {
        String str = C242000pr.LIZ;
        return C242000pr.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final List<Behavior> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new Behavior() { // from class: X.0O5Y
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxEntMixPlayer(context);
            }
        });
    }

    public static ILVTService LJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILVTService.class, false);
        if (serviceFromMap != null) {
            return (ILVTService) serviceFromMap;
        }
        return LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Fragment LJIIL() {
        LVTheaterEntranceFragment lVTheaterEntranceFragment = new LVTheaterEntranceFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("theater_page_config", new TheaterPageConfig(false, true, true, true));
        lVTheaterEntranceFragment.setArguments(bundle);
        return lVTheaterEntranceFragment;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final boolean LJIJJ() {
        if (((Number) TheaterNewPageVersionAB.LIZ.getValue()).intValue() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final C09JE LJIL() {
        return new C09I3((TheaterApiV2) RetorfitUtilsKt.LIZ(TheaterApiV2.class).getValue());
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Lazy LJIILL(LandscapeFeedActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LVTVideoTaskActivityVM.Companion.LIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final C10CB LJFF(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C10CB) ViewModelProviders.of(fragment).get(C09HI.class);
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final C09JB LJII(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C09JB) ViewModelProviders.of(fragment).get(LVTCollectViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final C10CC LJIJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C10CC) ViewModelProviders.of(fragment).get(LVTPlayerViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Lazy<InterfaceC880270YYk> LJIIZILJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        try {
            return FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(LVTVideoTaskActivityVM.class), new ALambdaS838S0100000_7(fragment, 1073), null);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.vid4.dow14.lvt3", "glaz", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return LazyKt__LazyKt.lazyOf(new LVTVideoTaskActivityVM());
        }
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Fragment LJIJI(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        LVTBulletContainerFragment lVTBulletContainerFragment = new LVTBulletContainerFragment();
        Bundle bundle = new Bundle();
        bundle.putString("schema", schema);
        bundle.putInt("theater_from", 1);
        bundle.putString("from_page", "lvideo_page");
        lVTBulletContainerFragment.setArguments(bundle);
        return lVTBulletContainerFragment;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final void LJIIIIZZ(InterfaceC943460aY9 interfaceC943460aY9, InterfaceC942030aVq interfaceC942030aVq) {
        AbstractC942050aVs abstractC942050aVs;
        if ((interfaceC943460aY9 instanceof AbstractC942050aVs) && (abstractC942050aVs = (AbstractC942050aVs) interfaceC943460aY9) != null) {
            abstractC942050aVs.a = interfaceC942030aVq;
        }
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Fragment LJIIJ(Fragment outerFragment, String title) {
        Intrinsics.checkNotNullParameter(outerFragment, "outerFragment");
        Intrinsics.checkNotNullParameter(title, "title");
        return new C23479091u(outerFragment, title);
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final InterfaceC943460aY9 LJIIJJI(Object playerData, FrameLayout viewContainer) {
        Intrinsics.checkNotNullParameter(playerData, "playerData");
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        return C942070aVu.LIZ(playerData, viewContainer);
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final C10CD LJIILJJIL(C10CD oldData, boolean z) {
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        if (oldData instanceof PreviewLVideo) {
            PreviewLVideo previewLVideo = (PreviewLVideo) oldData;
            return previewLVideo.copy(previewLVideo.previewInfo, previewLVideo.logPbBean, z);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final void LIZJ(Context context, C10D6 params) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof RelatedVideoEnterParams) {
            RelatedVideoEnterParams params2 = (RelatedVideoEnterParams) params;
            Intrinsics.checkNotNullParameter(params2, "params");
            HashMap map = new HashMap();
            String awemeId = params2.getAwemeId();
            if (awemeId != null && awemeId.length() > 0) {
                map.put("aweme_id", awemeId);
            }
            String strLIZ2 = params2.LIZ();
            if (strLIZ2 != null && strLIZ2.length() > 0) {
                map.put("album_id", strLIZ2);
            }
            String strLJIIIIZZ = params2.LJIIIIZZ();
            if (strLJIIIIZZ != null) {
                map.put("enter_scene", strLJIIIIZZ);
            }
            String strLJ = params2.LJ();
            if (strLJ != null) {
                map.put("previous_page", strLJ);
            }
            String strLIZIZ = params2.LIZIZ();
            if (strLIZIZ != null) {
                map.put("enter_method", strLIZIZ);
            }
            String strLJII = params2.LJII();
            if (strLJII != null) {
                map.put("recommend_previous_page", strLJII);
            }
            LongVideoRelatedParams longVideoRelatedParamsLJFF = params2.LJFF();
            if (longVideoRelatedParamsLJFF != null && (strLIZ = longVideoRelatedParamsLJFF.LIZ()) != null) {
                map.put("episode_id", strLIZ);
            }
            Bundle bundle = new Bundle();
            for (Map.Entry entry : map.entrySet()) {
                FragmentBundleDataDelegateKt.put(bundle, (String) entry.getKey(), entry.getValue());
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://theater/");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
        }
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final InterfaceC2392009It LIZ(final Fragment fragment, final RecommendVideoScene scene, final Function1<? super String, Unit> onFocused) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(onFocused, "onFocused");
        return new InterfaceC2392009It(fragment, onFocused, scene) { // from class: X.09HO
            public final Fragment LIZ;
            public final Function1<String, Unit> LIZIZ;
            public final RecommendVideoScene LIZJ;
            public final C09HN LIZLLL;

            @Override // X.InterfaceC2392009It
            public final LVCardSpanType LIZ() {
                return LVCardSpanType.FULL_SPAN;
            }

            @Override // X.InterfaceC2392009It
            public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
                Intrinsics.checkNotNullParameter(blockBean, "blockBean");
                return this.LIZLLL.LIZIZ(blockBean);
            }

            @Override // X.InterfaceC2392009It
            public final C09L0 createViewHolder(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return LIZJ(parent, null, null);
            }

            @Override // X.InterfaceC2392009It
            public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZLLL.LIZLLL(holder, data, i);
                if (holder instanceof PadRecommendVideoVH) {
                    ((PadRecommendVideoVH) holder).A = i;
                }
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(onFocused, "onFocused");
                Intrinsics.checkNotNullParameter(scene, "scene");
                this.LIZ = fragment;
                this.LIZIZ = onFocused;
                this.LIZJ = scene;
                this.LIZLLL = new C09HN(fragment, onFocused, null);
            }

            @Override // X.InterfaceC2392009It
            public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (C09HP.LIZ[this.LIZJ.ordinal()] == 1) {
                    Fragment fragment2 = this.LIZ;
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    PadRecommendVideoVH padRecommendVideoVH = new PadRecommendVideoVH(fragment2, new C1683170tnE(context, R.layout.__res_0x7f0d238b, null, new RecommendVideoPresenter(this.LIZ), new ViewGroup.MarginLayoutParams(-1, -2), null, null, DPlayerScene.LVT_RECOMMEND, 100), this.LIZIZ);
                    ViewExtensionsKt.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(padRecommendVideoVH.itemView, R.id.sm2));
                    padRecommendVideoVH.z = c10cn;
                    if (PadCinemaExperiment.LIZ()) {
                        padRecommendVideoVH.B = c09h8;
                    }
                    return padRecommendVideoVH;
                }
                return this.LIZLLL.createViewHolder(parent);
            }

            @Override // X.InterfaceC2392009It
            public final void LJ(C09L0 holder, InterfaceC2383809Fp data, int i, List<Object> payloads) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                this.LIZLLL.LJ(holder, data, i, payloads);
                if (holder instanceof PadRecommendVideoVH) {
                    ((PadRecommendVideoVH) holder).A = i;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final void LJIJJLI(FragmentActivity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C09L7 c09l7 = C09L7.LIZ;
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        c09l7.getClass();
        C09L7.LIZJ(activity, str, false, str2);
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Fragment LJIIIZ(String str, String str2, String fromPage) {
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        LVTheaterPageFragmentV2 lVTheaterPageFragmentV2 = new LVTheaterPageFragmentV2();
        Bundle bundle = new Bundle();
        bundle.putString("channel_id", str);
        bundle.putString("page_id", str2);
        bundle.putString("from_page", fromPage);
        bundle.putBoolean("is_feed_share", true);
        bundle.putInt("theater_from", 1);
        bundle.putString("tracker_params", "{\"entrance\":\"co_play_lvideo\",\"lv_play_container\":\"watch_together\"}");
        lVTheaterPageFragmentV2.setArguments(bundle);
        return lVTheaterPageFragmentV2;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Fragment LJJ(String filterPageId, String fromPage, String module) {
        Intrinsics.checkNotNullParameter(filterPageId, "filterPageId");
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        Intrinsics.checkNotNullParameter(module, "module");
        TheaterFilterFragment theaterFilterFragment = new TheaterFilterFragment();
        Bundle bundle = new Bundle();
        bundle.putString("filter_page_id", filterPageId);
        bundle.putString("from_page", fromPage);
        bundle.putString("module", module);
        bundle.putInt("theater_from", 1);
        bundle.putString("tracker_params", "{\"entrance\":\"co_play_lvideo\"}");
        theaterFilterFragment.setArguments(bundle);
        return theaterFilterFragment;
    }
}
