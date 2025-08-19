package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.C10JD;
import X.C10JI;
import X.C10JK;
import X.C10JL;
import X.C14C3;
import X.C19292310Sw;
import X.C21629419e5;
import X.C546830LPy;
import X.InterfaceC1067880dmp;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxRevisitLayoutStyleExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfileAlterLikeBatchDeleteConfirmExp;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS609S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class FavTabBatchManageFragment extends BaseBatchManageFragment {
    public static final C10JI Companion = new Object() { // from class: X.10JI
    };
    public static String TAB_NAME = C19292310Sw.LIZIZ(2);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final C10JD adapter = new C10JD(2, this);
    public final Set<String> toBeDeletedSet = new LinkedHashSet();
    public C10JL viewModel;

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab2/batch_manage/FavTabBatchManageFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FavTabBatchManageFragment";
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

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        syncData();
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

    private final void syncData() {
        if (this.toBeDeletedSet.isEmpty()) {
            return;
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) getAdapter().getItems());
        ArrayList arrayList = new ArrayList();
        for (Object obj : mutableList) {
            if (!CollectionsKt___CollectionsKt.contains(this.toBeDeletedSet, ((Aweme) obj).getAid())) {
                arrayList.add(obj);
            }
        }
        if (((ArrayList) getAdapter().getItems()).size() == arrayList.size()) {
            return;
        }
        getAdapter().LLLZLZ(arrayList);
        this.toBeDeletedSet.clear();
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
            duxAlertDialogBuilder.message("确认删除后，选中的视频将从你喜欢的视频中移除");
            duxAlertDialogBuilder.positiveButton("确认删除", new ALambdaS609S0200000_33(this, (FavTabBatchManageFragment) listLLLZIIL, (List<? extends Aweme>) 14));
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
        }
    }

    private final void initView() throws Resources.NotFoundException {
        AppCompatTextView appCompatTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vze), new ACListenerS40S0100000_2(this, 3527));
        ((DuxButton) _$_findCachedViewById(R.id.vze)).LIZ(R.style.__res_0x7f12019a);
        if (((Boolean) ProfileAlterLikeBatchDeleteConfirmExp.LIZ.getValue()).booleanValue()) {
            ((TextView) _$_findCachedViewById(R.id.vze)).setText("取消点赞");
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._6u_res_0x7f0a0575);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        mobGuideShow("like");
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.right_btn);
        if (view_$_findCachedViewById2 != null) {
            ViewExtensionsKt.makeGone(view_$_findCachedViewById2);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.title);
        if (view_$_findCachedViewById3 != null) {
            ViewExtensionsKt.makeGone(view_$_findCachedViewById3);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.r7z);
        if ((view_$_findCachedViewById4 instanceof DuxTextView) && (appCompatTextView = (AppCompatTextView) view_$_findCachedViewById4) != null) {
            ViewExtensionsKt.LJIIIIZZ(appCompatTextView);
            ProfileLargeFontModeUtil.LIZ.getClass();
            appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, new ACListenerS40S0100000_2(this, 3528));
        }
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
            setViewModel((C10JL) ViewModelProviders.of(fragmentActivity).get(C546830LPy.class));
        }
    }

    private final void handleVideoDiggUpdate(String str) {
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById == null && (awemeById = AwemeService.LJIJI().LJIIIIZZ(2, str)) == null) {
            return;
        }
        if (!awemeById.isLike()) {
            onItemDeleted(str, false);
        } else {
            onItemDeleted(str, true);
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

    @Subscribe(sticky = true)
    public final void onVideoEvent(C21629419e5 event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        Object obj = event.LIZIZ;
        if ((obj instanceof String) && (str = (String) obj) != null) {
            if (i != 2) {
                if (i == 13) {
                    handleVideoDiggUpdate(str);
                    return;
                }
                return;
            }
            onItemDeleted(str, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment
    public void onItemSelected(List<? extends Aweme> selectedData) {
        Intrinsics.checkNotNullParameter(selectedData, "selectedData");
        if (!((Boolean) ProfileAlterLikeBatchDeleteConfirmExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        if (selectedData.isEmpty()) {
            ((TextView) _$_findCachedViewById(R.id.vze)).setText("取消点赞");
            return;
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.vze);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("取消点赞 (");
        sb.append(selectedData.size());
        sb.append(')');
        textView.setText(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment
    public void onRemoveSuccess(List<? extends Aweme> list) {
        super.onRemoveSuccess(list);
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                iAwemeServiceLJIJI.LIZJ(0, ((Aweme) it.next()).getAid());
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                String aid = ((Aweme) it2.next()).getAid();
                if (aid == null) {
                    aid = "";
                }
                arrayList.add(aid);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                if (StringExtKt.isNotNullOrEmpty((String) next)) {
                    arrayList2.add(next);
                }
            }
            Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
            WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
            if (set != null) {
                GlobalDiggStateManager.LIZJ.postValue(new C10JK(set));
            }
        }
        EventBusWrapper.post(new Object() { // from class: X.10JJ
        });
    }

    private final void onItemDeleted(String str, boolean z) {
        if (z) {
            this.toBeDeletedSet.remove(str);
        } else {
            this.toBeDeletedSet.add(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d A[PHI: r2
      0x008d: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:29:0x008b, B:27:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment, X.InterfaceC1477705jg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onClick(android.view.View r10, com.ss.android.ugc.aweme.feed.model.Aweme r11, java.lang.String r12) {
        /*
            r9 = this;
            androidx.fragment.app.FragmentActivity r1 = r9.getActivity()
            if (r1 == 0) goto La7
            com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter$Companion r0 = com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter.Companion
            com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter r5 = r0.buildRoute(r1)
            com.ss.android.ugc.aweme.detail.param.DetailFeedParam r4 = new com.ss.android.ugc.aweme.detail.param.DetailFeedParam
            r4.<init>()
            java.lang.String r1 = "personal_homepage"
            r4.setEnterFrom(r1)
            java.lang.String r0 = "batch_management"
            r4.setEnterMethodValue(r0)
            r4.setEventRefer(r1)
            java.lang.String r0 = "from_profile_self"
            r4.setFrom(r0)
            r7 = 0
            if (r11 == 0) goto Ld7
            java.lang.String r0 = r11.getAid()
        L2a:
            r4.setAid(r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavTabBatchManageFragment.TAB_NAME
            r4.setTabName(r0)
            X.10JL r1 = r9.getViewModel()
            boolean r0 = r1 instanceof X.C546830LPy
            if (r0 == 0) goto Lad
            X.0LPy r1 = (X.C546830LPy) r1
            X.1DaY r0 = r1.c
            if (r0 == 0) goto La7
            X.1Dae r0 = r0.LJJJJ()
            if (r0 == 0) goto Lab
            com.ss.android.ugc.aweme.profile.model.User r8 = r0.getUser()
        L4a:
            com.ss.android.ugc.aweme.feed.model.FeedItemList r6 = new com.ss.android.ugc.aweme.feed.model.FeedItemList
            r6.<init>()
            java.util.List r0 = r1.getItems()
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
            r6.setItems(r0)
            X.1DaY r0 = r1.c
            if (r0 == 0) goto L6a
            X.0LQG r0 = r0.LJJJJJL()
            if (r0 == 0) goto L6a
            boolean r0 = r0.LIZLLL
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
        L6a:
            boolean r0 = X.C098S.LIZIZ(r7)
            r6.setHasMore(r0)
            X.1DaY r0 = r1.c
            if (r0 == 0) goto La8
            X.0LQG r0 = r0.LJJJJJL()
            if (r0 == 0) goto La8
            long r0 = r0.LJFF
        L7d:
            r6.setCursor(r0)
            java.lang.String r3 = ""
            if (r8 == 0) goto L8a
            java.lang.String r2 = r8.getUid()
            if (r2 != 0) goto L8d
        L8a:
            r2 = r3
            if (r8 == 0) goto L94
        L8d:
            java.lang.String r0 = r8.getSecUid()
            if (r0 == 0) goto L94
            r3 = r0
        L94:
            com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel r1 = new com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel
            r0 = 1
            r1.<init>(r0, r2, r3)
            r1.mData = r6
            r5.feedParam(r4)
            java.lang.Class<com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavoriteBatchManageDetailDataExtension> r0 = com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavoriteBatchManageDetailDataExtension.class
            r5.dataExtension(r0, r1)
            r5.open()
        La7:
            return
        La8:
            r0 = 0
            goto L7d
        Lab:
            r8 = r7
            goto L4a
        Lad:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavTabVideoManageViewModel
            if (r0 == 0) goto La7
            r5.feedParam(r4)
            java.lang.Class<com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavoriteBatchManageDetailDataExtension> r4 = com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavoriteBatchManageDetailDataExtension.class
            com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavTabVideoManageViewModel r1 = (com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavTabVideoManageViewModel) r1
            com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel r3 = r1.c
            if (r3 == 0) goto Ld0
            com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel r7 = new com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel
            java.lang.String r2 = r3.e
            java.lang.String r1 = r3.f
            r0 = 0
            r7.<init>(r0, r2, r1)
            T r0 = r3.mData
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r0
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = r0.m841clone()
            r7.mData = r0
        Ld0:
            r5.dataExtension(r4, r7)
            r5.open()
            return
        Ld7:
            r0 = r7
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavTabBatchManageFragment.onClick(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }
}
