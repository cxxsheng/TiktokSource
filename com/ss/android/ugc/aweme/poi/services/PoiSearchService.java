package com.ss.android.ugc.aweme.poi.services;

import X.C0OES;
import X.C1298050jm4;
import X.C1419605aJ;
import X.C160X;
import X.C16JT;
import X.C20795816Jd;
import X.C298130Bfc;
import X.InterfaceC20796016Jf;
import Y.ACListenerS54S0200000_42;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.IPoiSearchService;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.POISearchLynxPlatform;
import com.ss.android.ugc.aweme.poi.search.PoiSearchBottomDialog;
import com.ss.android.ugc.aweme.poi.search.PoiSearchDialog;
import com.ss.android.ugc.aweme.poi.search.searchbar.PoiTagSearchBarView;
import com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class PoiSearchService implements IPoiSearchService {
    public static volatile PoiSearchService LIZ;

    public static PoiSearchService LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (PoiSearchService.class) {
                if (LIZ == null) {
                    LIZ = new PoiSearchService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.IPoiSearchService
    public final POISearchLynxPlatform LJI() {
        return new POISearchLynxPlatform();
    }

    public static IPoiSearchService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiSearchService.class, false);
        if (serviceFromMap != null) {
            return (IPoiSearchService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.IPoiSearchService
    public final PoiSearchBottomDialog LIZJ(C298130Bfc c298130Bfc) {
        PoiSearchBottomDialog poiSearchBottomDialog = new PoiSearchBottomDialog();
        poiSearchBottomDialog.buildParams(c298130Bfc, true);
        return poiSearchBottomDialog;
    }

    @Override // com.ss.android.ugc.aweme.poi.IPoiSearchService
    public final PoiSearchBottomDialog LIZLLL(C298130Bfc c298130Bfc) {
        PoiSearchBottomDialog poiSearchBottomDialog = new PoiSearchBottomDialog();
        poiSearchBottomDialog.buildParams(c298130Bfc, false);
        return poiSearchBottomDialog;
    }

    @Override // com.ss.android.ugc.aweme.poi.IPoiSearchService
    public final void LIZIZ(Context context, C1419605aJ c1419605aJ) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(bottomSheetDialog.getWindow(), R.id.ehu);
        if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(new ColorDrawable(0));
        }
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
            }
            window.setAttributes(attributes);
        }
        bottomSheetDialog.setContentView(R.layout.__res_0x7f0d28be);
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.t9__res_0x7f0a84c5);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS54S0200000_42(c1419605aJ, bottomSheetDialog, 53));
        }
        View viewFindViewById2 = bottomSheetDialog.findViewById(R.id.t99);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS54S0200000_42(c1419605aJ, bottomSheetDialog, 54));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
    }

    @Override // com.ss.android.ugc.aweme.poi.IPoiSearchService
    public final PoiSearchDialog LIZ(Activity activity, Bundle bundle, C160X c160x) {
        bundle.putLong("activity_create_start_timestamps", SystemClock.elapsedRealtime());
        PoiSearchDialog poiSearchDialog = new PoiSearchDialog(activity, bundle);
        poiSearchDialog.setOwnerActivity(activity);
        poiSearchDialog.setOnPoiChangeListener(new C16JT(c160x, poiSearchDialog));
        return poiSearchDialog;
    }

    @Override // com.ss.android.ugc.aweme.poi.IPoiSearchService
    public final C20795816Jd LJ(Context context, Function1 function1, InterfaceC20796016Jf interfaceC20796016Jf) throws Resources.NotFoundException {
        int i;
        C20795816Jd c20795816Jd = new C20795816Jd(context, function1);
        c20795816Jd.setOnPoiSelectListener(interfaceC20796016Jf);
        PoiSearchDialogParams poiSearchDialogParams = new PoiSearchDialogParams("", "", "", false, false, false, "", false, "", "", false, null, "", false, "", null, false, false, new LinkedHashMap(), false, false);
        PoiSearchDialogParams params = poiSearchDialogParams.copy(poiSearchDialogParams.candidateLoc, poiSearchDialogParams.topIdsByVideo, poiSearchDialogParams.hashtags, poiSearchDialogParams.isFromLive, poiSearchDialogParams.isFromNewLive, poiSearchDialogParams.isFromLiveSwitch, poiSearchDialogParams.lastSelectPoiId, poiSearchDialogParams.isInRoom, poiSearchDialogParams.awemeId, poiSearchDialogParams.creationId, poiSearchDialogParams.isSimpleStepMode, poiSearchDialogParams.curPoiForSimpleSteps, poiSearchDialogParams.shootWay, poiSearchDialogParams.isShopSearchShown, poiSearchDialogParams.alreadySelectPoiId, poiSearchDialogParams.alreadySelectPoiCpsInfo, true, true, poiSearchDialogParams.liveMobParams, poiSearchDialogParams.isFromPublishView, poiSearchDialogParams.isFromHalfScreenPanel);
        Intrinsics.checkNotNullParameter(params, "params");
        c20795816Jd.f = params;
        ArrayList arrayList = new ArrayList();
        if (params.getEnableGlobalSearch()) {
            String string = c20795816Jd.getContext().getResources().getString(R.string.__res_0x7f116aae);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(new C0OES(string, 0, true));
            String string2 = c20795816Jd.getContext().getResources().getString(R.string.__res_0x7f116aab);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(new C0OES(string2, 2, false));
            String string3 = c20795816Jd.getContext().getResources().getString(R.string.__res_0x7f116aac);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            arrayList.add(new C0OES(string3, 3, false));
        } else {
            arrayList = new ArrayList();
            String string4 = c20795816Jd.getContext().getResources().getString(R.string.__res_0x7f116aae);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            arrayList.add(new C0OES(string4, 0, true));
            String string5 = c20795816Jd.getContext().getResources().getString(R.string.__res_0x7f116aab);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            arrayList.add(new C0OES(string5, 2, false));
        }
        PoiTagSearchBarView poiTagSearchBarView = c20795816Jd.c;
        poiTagSearchBarView.i = arrayList;
        ViewGroup viewGroup = poiTagSearchBarView.b;
        if (!arrayList.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        viewGroup.setVisibility(i);
        c20795816Jd.c.setOnHideImmListener(c20795816Jd);
        c20795816Jd.c.setPoiSearchBarCallback(c20795816Jd);
        if (params.isFromLive()) {
            c20795816Jd.c.setHint(c20795816Jd.getContext().getString(R.string.__res_0x7f1169d4));
        }
        c20795816Jd.LJFF(0);
        return c20795816Jd;
    }

    @Override // com.ss.android.ugc.aweme.poi.IPoiSearchService
    public final void LJFF(Activity activity, HashMap<String, Object> map, boolean z, String str) {
        C1298050jm4.LIZ(activity, map, z, str, "", null);
    }
}
