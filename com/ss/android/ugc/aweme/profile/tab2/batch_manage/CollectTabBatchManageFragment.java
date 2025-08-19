package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.C10GB;
import X.C10GE;
import X.C10GF;
import X.C10H8;
import X.C10J7;
import X.C10J9;
import X.C10JB;
import X.C10JD;
import X.C10JL;
import X.C1341050ktQ;
import X.C1341480ku7;
import X.C19253310Dw;
import X.C19292310Sw;
import X.C2018807ol;
import X.C21629419e5;
import X.C2262441DaB;
import X.C414301cY;
import X.C546840LPz;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.favorites.event.FavoriteFolderRefreshEvent;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxRevisitLayoutStyleExp;
import com.ss.android.ugc.aweme.platform.collect.api.ICollectService;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.func.CollectServiceImp;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCoverDiggTintExp;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS609S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class CollectTabBatchManageFragment extends BaseBatchManageFragment {
    public static final C10J7 Companion = new Object() { // from class: X.10J7
    };
    public static String TAB_NAME = C19292310Sw.LIZIZ(16);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final C10JD adapter = new C10JD(16, this);
    public boolean shouldRefreshCollectData;
    public C10JL viewModel;

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab2/batch_manage/CollectTabBatchManageFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CollectTabBatchManageFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment, X.InterfaceC1477705jg
    public /* bridge */ /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment, X.InterfaceC1477705jg
    public /* bridge */ /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment
    public /* bridge */ /* synthetic */ void onLongPress() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment
    public C10JD getAdapter() {
        return this.adapter;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment
    public C10JL getViewModel() {
        return this.viewModel;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment
    public boolean enableWaterfallLayout() {
        String string;
        if (JxRevisitLayoutStyleExp.LIZ()) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("enter_from");
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "douyinselect_homepage_my_tab")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.shouldRefreshCollectData) {
            this.shouldRefreshCollectData = false;
            C10JL viewModel = getViewModel();
            if (viewModel != null) {
                viewModel.LJJIIJZLJL();
            }
        }
    }

    public final void removeVideo() {
        List<Aweme> listLLLZIIL = getAdapter().LLLZIIL();
        String TAB_NAME2 = TAB_NAME;
        Intrinsics.checkNotNullExpressionValue(TAB_NAME2, "TAB_NAME");
        mobBatchOperationClick(TAB_NAME2, listLLLZIIL.size(), "delete");
        Context context = getContext();
        if (context != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title("确认删除吗？");
            duxAlertDialogBuilder.message("确认删除后，选中的视频将从你收藏的视频和对应的收藏夹中移除");
            duxAlertDialogBuilder.positiveButton("确认删除", new ALambdaS609S0200000_33(this, (CollectTabBatchManageFragment) listLLLZIIL, (List<? extends Aweme>) 13));
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
        }
    }

    public final void tryMoveVideosTo() {
        List<Aweme> listLLLZIIL = getAdapter().LLLZIIL();
        String TAB_NAME2 = TAB_NAME;
        Intrinsics.checkNotNullExpressionValue(TAB_NAME2, "TAB_NAME");
        mobBatchOperationClick(TAB_NAME2, listLLLZIIL.size(), "add_to_folder");
        List<String> listLIZ = C414301cY.LIZ(listLLLZIIL);
        StepChooseFavorites stepChooseFavorites = StepChooseFavorites.LJFF;
        FavoritesExternalKt.LIZ(stepChooseFavorites, new ALambdaS563S0200000_38(this, (CollectTabBatchManageFragment) listLIZ, (List<String>) 86), AFLambdaS336S0000000_38.get$arr$(591), new ALambdaS563S0200000_38(this, (CollectTabBatchManageFragment) listLIZ, (List<String>) 88), AFLambdaS336S0000000_38.get$arr$(593));
        C10GE c10ge = C19253310Dw.LIZ;
        C10GE c10geLIZ = C10GF.LIZ();
        c10geLIZ.LIZIZ = "personal_homepage";
        c10geLIZ.LJIJI = "batch_management";
        c10geLIZ.LIZJ = "personal_homepage";
        c10geLIZ.LJJ = TAB_NAME;
        Intrinsics.checkNotNullParameter(listLIZ, "<set-?>");
        c10geLIZ.LIZLLL = listLIZ;
        c10geLIZ.LJ = listLLLZIIL;
        c10geLIZ.LJIILIIL = true;
        c10geLIZ.LJIILLIIL = true;
        Intrinsics.checkNotNullParameter(stepChooseFavorites, "<set-?>");
        c10geLIZ.LIZ = stepChooseFavorites;
        C19253310Dw.LIZ = c10geLIZ;
        c10geLIZ.LIZ.LJ();
    }

    private final void initView() {
        AppCompatTextView appCompatTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vze), new ACListenerS40S0100000_2(this, 3524));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._6u_res_0x7f0a0575), new ACListenerS40S0100000_2(this, 3525));
        mobGuideShow("collection");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.right_btn);
        if (view_$_findCachedViewById != null) {
            ViewExtensionsKt.makeGone(view_$_findCachedViewById);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.title);
        if (view_$_findCachedViewById2 != null) {
            ViewExtensionsKt.makeGone(view_$_findCachedViewById2);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.r7z);
        if ((view_$_findCachedViewById3 instanceof DuxTextView) && (appCompatTextView = (AppCompatTextView) view_$_findCachedViewById3) != null) {
            ViewExtensionsKt.LJIIIIZZ(appCompatTextView);
            ProfileLargeFontModeUtil.LIZ.getClass();
            appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, new ACListenerS40S0100000_2(this, 3526));
        }
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            if (ProfileLargeFontModeUtil.LJIJJ() > 1.0f) {
                View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.back_btn);
                if (view_$_findCachedViewById4 != null) {
                    PandaViewUtils.LJIILIIL(view_$_findCachedViewById4, ProfileLargeFontModeUtil.LJIIZILJ(20));
                }
                View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.back_btn);
                if (view_$_findCachedViewById5 != null) {
                    IndicatorExternalsKt.LIZ(view_$_findCachedViewById5, ProfileLargeFontModeUtil.LJIIZILJ(20));
                }
                ImageView imageView = (ImageView) _$_findCachedViewById(R.id.back_btn);
                if (imageView != null) {
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                }
                View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.right_btn);
                if (view_$_findCachedViewById6 != null) {
                    PandaViewUtils.LJIILIIL(view_$_findCachedViewById6, ProfileLargeFontModeUtil.LJIIZILJ(20));
                }
                View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.right_btn);
                if (view_$_findCachedViewById7 != null) {
                    IndicatorExternalsKt.LIZ(view_$_findCachedViewById7, ProfileLargeFontModeUtil.LJIIZILJ(20));
                }
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.right_btn);
                if (imageView2 != null) {
                    imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
                }
            }
        }
    }

    @Subscribe
    public final void onUserCollectEvent(C1341480ku7 c1341480ku7) {
        this.shouldRefreshCollectData = true;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment
    public void setViewModel(C10JL c10jl) {
        this.viewModel = c10jl;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            setViewModel((C10JL) ViewModelProviders.of(fragmentActivity).get(C546840LPz.class));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectEventManager, com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectEventManager] */
    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment
    public void onRemoveFail(List<? extends Aweme> list) {
        ?? LIZ;
        ?? EmptyList;
        super.onRemoveFail(list);
        ICollectService iCollectServiceLIZJ = CollectServiceImp.LIZJ();
        if (iCollectServiceLIZJ != null && (LIZ = iCollectServiceLIZJ.LIZ()) != 0) {
            if (list != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    EmptyList.add(new C1341050ktQ((Aweme) it.next()));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            LIZ.LIZLLL(EmptyList, ICollectEventManager.CollectEventReason.UN_COLLECT_FAIL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectEventManager, com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectEventManager] */
    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment
    public void onRemoveSuccess(List<? extends Aweme> list) {
        ?? LIZ;
        ?? EmptyList;
        super.onRemoveSuccess(list);
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iAwemeServiceLJIJI.LJIILIIL((Aweme) it.next());
            }
        }
        ICollectService iCollectServiceLIZJ = CollectServiceImp.LIZJ();
        if (iCollectServiceLIZJ != null && (LIZ = iCollectServiceLIZJ.LIZ()) != 0) {
            if (list != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    EmptyList.add(new C1341050ktQ((Aweme) it2.next()));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            LIZ.LIZLLL(EmptyList, ICollectEventManager.CollectEventReason.UN_COLLECT_SUCCESS);
        }
        EventBusWrapper.post(new Object() { // from class: X.10J8
        });
        EventBusWrapper.post(new FavoriteFolderRefreshEvent());
    }

    @Subscribe(sticky = true)
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (ProfileCoverDiggTintExp.LIZ() && event.LIZ == 13) {
            Object obj = event.LIZIZ;
            if ((obj instanceof String) && obj != null) {
                Iterator it = ((ArrayList) getAdapter().getItems()).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getAid(), obj)) {
                        if (next != null) {
                            getAdapter().notifyItemChanged(((ArrayList) getAdapter().getItems()).indexOf(next), 101);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    public final void onVideoMovedSuccess(long j, FavoritesFolderInfo favoritesFolderInfo) {
        String name;
        if (favoritesFolderInfo != null) {
            C10H8.LJIIIIZZ(j, favoritesFolderInfo);
        }
        C10JD adapter = getAdapter();
        Collection collection = adapter.mItems;
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((C10JB) it.next()).LIZIZ = false;
            }
        }
        C10J9 c10j9 = adapter.B;
        if (c10j9 != null) {
            c10j9.LIZ(adapter.LLLZIIL());
        }
        adapter.notifyDataSetChanged();
        EventBusWrapper.post(new FavoriteFolderRefreshEvent());
        Context context = getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已收藏到\"");
        Long id = null;
        if (favoritesFolderInfo != null) {
            name = favoritesFolderInfo.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append('\"');
        DmtToast.makeNeutralToast(context, StringBuilderCache.release(sb)).show();
        String TAB_NAME2 = TAB_NAME;
        Intrinsics.checkNotNullExpressionValue(TAB_NAME2, "TAB_NAME");
        BaseBatchManageFragment.mobBatchAddToFavorite$default(this, TAB_NAME2, "personal_homepage", null, 4, null);
        C2018807ol c2018807olLIZ = C10GB.LIZ(this);
        if (c2018807olLIZ != null) {
            if (favoritesFolderInfo != null) {
                id = favoritesFolderInfo.getId();
            }
            c2018807olLIZ.Yk1(id, ActionsOnFavoritesVideos.ACTION_MANAGE_IN_BATCH);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment, X.InterfaceC1477705jg
    public void onClick(View view, Aweme aweme, String str) {
        String aid;
        C546840LPz c546840LPz;
        C2262441DaB c2262441DaB;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(activity);
            DetailFeedParam detailFeedParam = new DetailFeedParam();
            detailFeedParam.setEnterFrom("personal_homepage");
            detailFeedParam.setEnterMethodValue("batch_management");
            detailFeedParam.setEventRefer("personal_homepage");
            detailFeedParam.setFrom("from_profile_self");
            detailFeedParam.setTabName(TAB_NAME);
            C2262441DaB c2262441DaB2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            detailFeedParam.setAid(aid);
            C10JL viewModel = getViewModel();
            if ((viewModel instanceof C546840LPz) && (c546840LPz = (C546840LPz) viewModel) != null && (c2262441DaB = c546840LPz.e) != null) {
                c2262441DaB2 = new C2262441DaB(c2262441DaB.d, c2262441DaB.e, c2262441DaB.f);
                c2262441DaB2.mData = ((FeedItemList) c2262441DaB.mData).m841clone();
            }
            detailFeedRouterBuildRoute.feedParam(detailFeedParam);
            detailFeedRouterBuildRoute.dataExtension(CollectBatchManageDetailDataExtension.class, c2262441DaB2);
            detailFeedRouterBuildRoute.open();
        }
    }
}
