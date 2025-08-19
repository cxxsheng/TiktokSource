package com.ss.android.ugc.aweme.im.sdk.module.session.view;

import X.C1371805Ij;
import X.C1371905Ik;
import X.C1848800y6N;
import X.C1848820y6P;
import X.C1866710yZG;
import X.C555440Ljf;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.RecomFoldGroupsResponse;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes23.dex */
public final class ColdLaunchGuideDialog extends BottomSheetDialogFragment {
    public static final C1371905Ik Companion = new Object() { // from class: X.05Ik
    };
    public Map<Integer, View> _$_findViewCache;
    public FoldGuideAdapter adapter;
    public Set<Long> checkedGroup;
    public final C1371805Ij dialogInfo;

    public final C1371805Ij getDialogInfo() {
        return this.dialogInfo;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void resetClick() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zjx), null);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        super.onStart();
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
    }

    public final void initEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_close), new ACListenerS40S0100000_2(this, 2809));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zjx), new ACListenerS40S0100000_2(this, 2810));
    }

    private final void initData() {
        long jLongValue;
        Long longOrNull;
        if (Intrinsics.areEqual(this.dialogInfo.LIZ, "fold_group")) {
            BaseResponse baseResponse = this.dialogInfo.LIZIZ;
            if (baseResponse != null) {
                Intrinsics.checkNotNull(baseResponse, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.RecomFoldGroupsResponse");
                RecomFoldGroupsResponse recomFoldGroupsResponse = (RecomFoldGroupsResponse) baseResponse;
                List<C1848820y6P> listLJJLIIJ = recomFoldGroupsResponse.LJJLIIJ();
                if (listLJJLIIJ != null) {
                    for (C1848820y6P c1848820y6P : listLJJLIIJ) {
                        Set<Long> set = this.checkedGroup;
                        String strLIZIZ = c1848820y6P.LIZIZ();
                        if (strLIZIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZIZ)) != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        set.add(Long.valueOf(jLongValue));
                    }
                }
                RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.ja__res_0x7f0a4001);
                List<C1848820y6P> listLJJLIIJ2 = recomFoldGroupsResponse.LJJLIIJ();
                Intrinsics.checkNotNull(listLJJLIIJ2);
                FoldGuideAdapter foldGuideAdapter = new FoldGuideAdapter(listLJJLIIJ2, this.checkedGroup, new ALambdaS833S0100000_2(this, 313));
                this.adapter = foldGuideAdapter;
                recyclerView.setAdapter(foldGuideAdapter);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
                linearLayoutManager.setOrientation(1);
                recyclerView.setLayoutManager(linearLayoutManager);
            }
            C555440Ljf c555440Ljf = new C555440Ljf((ImageView) _$_findCachedViewById(R.id.j7v));
            c555440Ljf.LIZ("cause_ColdLaunchGuideDialog");
            BaseResponse baseResponse2 = this.dialogInfo.LIZIZ;
            Intrinsics.checkNotNull(baseResponse2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.RecomFoldGroupsResponse");
            String strLJJLIIIJLJLI = ((RecomFoldGroupsResponse) baseResponse2).LJJLIIIJLJLI();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = strLJJLIIIJLJLI;
            ImFrescoHelper.loadFresco(frescoLoadParams);
            logFoldGroupRemind("show");
        }
    }

    public ColdLaunchGuideDialog(C1371805Ij dialogInfo) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        this.dialogInfo = dialogInfo;
        this._$_findViewCache = new LinkedHashMap();
        this.checkedGroup = new LinkedHashSet();
    }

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

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            viewFindViewById.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2811));
        }
    }

    public final void logFoldGroupRemind(String actionType) {
        int size;
        BaseResponse baseResponse = this.dialogInfo.LIZIZ;
        Intrinsics.checkNotNull(baseResponse, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.RecomFoldGroupsResponse");
        List<C1848820y6P> listLJJLIIJ = ((RecomFoldGroupsResponse) baseResponse).LJJLIIJ();
        if (listLJJLIIJ != null) {
            size = listLJJLIIJ.size();
        } else {
            size = 0;
        }
        int size2 = this.checkedGroup.size();
        String str = C1848800y6N.LIZ;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "message"), TuplesKt.to("action_type", actionType), TuplesKt.to("rec_group_num", String.valueOf(size)));
        if (Intrinsics.areEqual(actionType, "confirm")) {
            mapMutableMapOf.put("selected_group_num", String.valueOf(size2));
        }
        C1866710yZG.LJFF("fold_group_remind", mapMutableMapOf);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        _$_findCachedViewById(R.id.iv_close).setContentDescription("关闭");
        initEvent();
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1776, viewGroup, false);
    }
}
