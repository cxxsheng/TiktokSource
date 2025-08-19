package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C0FQE;
import X.C1740710vI2;
import X.C1838240xpL;
import X.C1838280xpP;
import X.C1838770xqC;
import X.C1838840xqJ;
import X.C1839420xrF;
import X.C1839430xrG;
import X.C1839470xrK;
import X.C1839480xrL;
import X.C1839490xrM;
import X.C1839500xrN;
import X.C1839510xrO;
import X.C1839520xrP;
import X.C1839530xrQ;
import X.C1839570xrU;
import X.C1839590xrW;
import X.C1839600xrX;
import X.C1839610xrY;
import X.C1839780xrp;
import X.C1839890xs0;
import X.C1840390xso;
import X.C1840710xtK;
import X.C1840940xth;
import X.C1841200xu7;
import X.C1848800y6N;
import X.C1865600yXT;
import X.C817760Vvn;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.group.api.exp.CreateGroupPanelDataConfigModel;
import com.ss.android.ugc.aweme.im.group.api.exp.IMCreateGroupFullPanelExp;
import com.ss.android.ugc.aweme.im.group.api.exp.IMCreateGroupPanelDataConfigExp;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.create.topEntrance.TopEntrance;
import com.ss.android.ugc.aweme.im.newshareconfig.BaseShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.abtest.ContactSelectNightModeColorFix;
import com.ss.android.ugc.aweme.im.sdk.relations.header.F2fCreateGroupEntrance;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.EnteredGroupListEntrance;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.EnteredGroupListEntranceV2;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.F2fCreateGroupEntranceV2;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.MyFansGroupListEntrance;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.PublicGroupCreateEntrance;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.SearchAnimateType;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.TitleParams;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class OpenRelationSelectActivityRoute extends BaseActionbarRoute {
    public String enterFrom;
    public String enterMethod;
    public String groupCreateSource;
    public String groupCreateType;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(final Context context, String url, Bundle bundle) {
        boolean z;
        boolean z2;
        Integer intOrNull;
        FragmentActivity fragmentActivity;
        List listMutableListOf;
        IMContactSelectDataConfig iMContactSelectDataConfigLIZ;
        Drawable drawable;
        int i;
        TopEntrance topEntranceLJI;
        C1839500xrN c1839500xrN;
        C1839470xrK c1839470xrK;
        Integer numValueOf;
        SearchHeightType searchHeightType;
        C1839470xrK c1839470xrK2;
        String strLJFF;
        Integer numValueOf2;
        Integer numValueOf3;
        TitleParams titleParamsLIZ;
        Integer numValueOf4;
        int i2;
        Integer numValueOf5;
        C1840710xtK c1840710xtK;
        Integer intOrNull2;
        FragmentActivity fragmentActivity2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        this.enterFrom = getParam("enter_from");
        this.enterMethod = getParam("enter_method");
        this.groupCreateType = getParam("group_create_type");
        this.groupCreateSource = getParam("group_create_source");
        String str = "list";
        if ((Intrinsics.areEqual(this.enterFrom, "message") && Intrinsics.areEqual(this.enterMethod, "homepage_left_sidebar")) || ((Intrinsics.areEqual(this.enterFrom, "message") && Intrinsics.areEqual(this.enterMethod, "plus_panel")) || ((Intrinsics.areEqual(this.enterFrom, "message") && Intrinsics.areEqual(this.enterMethod, "list")) || (Intrinsics.areEqual(this.enterFrom, "homepage_familiar") && Intrinsics.areEqual(this.enterMethod, "plus_panel"))))) {
            z = true;
        } else {
            z = false;
        }
        boolean zAreEqual = Intrinsics.areEqual(getParam("enter_chat_float"), ProfileManager.VERSION);
        boolean zAreEqual2 = Intrinsics.areEqual(getParam("not_mob"), ProfileManager.VERSION);
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("enter_from", String.valueOf(this.enterFrom));
        String str2 = this.enterMethod;
        if (str2 == null) {
            str2 = "list";
        }
        pairArr[1] = TuplesKt.to("enter_method", str2);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (!zAreEqual2) {
            C1865600yXT.LIZLLL(this.enterMethod, this.enterFrom);
            String str3 = C1848800y6N.LIZ;
            C1848800y6N.LJJIJIIJI(this.enterMethod);
        }
        if (IMInternalProxy.get() != null) {
            String str4 = "";
            if (z) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Activity activityLIZ = ContextExtKt.LIZ(context);
                if ((activityLIZ instanceof FragmentActivity) && activityLIZ != null) {
                    RelationFilterParams relationFilterParams = new RelationFilterParams(2, true);
                    relationFilterParams.LJI = true;
                    relationFilterParams.LJFF = true;
                    relationFilterParams.LJIIIIZZ = true;
                    relationFilterParams.LJIJ = true;
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new EnteredGroupListEntranceV2(), new F2fCreateGroupEntranceV2(), new PublicGroupCreateEntrance());
                    } else {
                        listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new EnteredGroupListEntrance());
                    }
                    Integer createGroupPanelRecentConvTop = ((CreateGroupPanelDataConfigModel) IMCreateGroupPanelDataConfigExp.LIZIZ.getValue()).getCreateGroupPanelRecentConvTop();
                    if (createGroupPanelRecentConvTop != null && createGroupPanelRecentConvTop.intValue() == 1) {
                        List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(new C1840940xth("filter_group", null), new C1840940xth("filter_no_friend", null), new C1840940xth("filter_block", null), new C1840940xth("filter_self", null), new C1840940xth("filter_common", null));
                        C1839780xrp c1839780xrp = new C1839780xrp();
                        List<C1841200xu7> list = c1839780xrp.LIZ;
                        list.add(new C1841200xu7("recent", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_time"), listMutableListOf2, null, 0, 228));
                        list.add(new C1841200xu7("recommend", 3, 0, null, listMutableListOf2, null, 0, 236));
                        list.add(new C1841200xu7("recent_one_day", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_time"), listMutableListOf2, null, 0, 228));
                        list.add(new C1841200xu7("recommend", 30000, 0, null, listMutableListOf2, null, 0, 236));
                        c1839780xrp.LIZ(CollectionsKt__CollectionsJVMKt.listOf("placed_rear_sort"));
                        c1839780xrp.LJ = 25;
                        C1839780xrp c1839780xrp2 = new C1839780xrp();
                        c1839780xrp2.LIZ.add(new C1841200xu7("user_friend", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("user_db_sort_weight"), listMutableListOf2, null, 0, 228));
                        c1839780xrp2.LJII = true;
                        c1839780xrp2.LIZ(CollectionsKt__CollectionsJVMKt.listOf("placed_rear_sort"));
                        c1839780xrp2.LJI = true;
                        iMContactSelectDataConfigLIZ = new IMContactSelectDataConfig();
                        iMContactSelectDataConfigLIZ.LIZ.add(c1839780xrp);
                        iMContactSelectDataConfigLIZ.LIZ.add(c1839780xrp2);
                        iMContactSelectDataConfigLIZ.LIZIZ = "getCreateGroupV2";
                    } else {
                        iMContactSelectDataConfigLIZ = BaseShareConfigRepo.LIZ(relationFilterParams, null, null);
                    }
                    ContactParams.Builder builder = new ContactParams.Builder();
                    C1839600xrX c1839600xrX = new C1839600xrX();
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        drawable = null;
                    } else if (ContactSelectNightModeColorFix.LIZ()) {
                        drawable = AppCompatResources.getDrawable(context, R.drawable.im_bg_create_group_panel);
                    } else {
                        drawable = ResUtilKt.getDrawable(R.drawable.im_bg_create_group_panel);
                    }
                    c1839600xrX.LIZ = drawable;
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        i = R.color.__res_0x7f060004;
                    } else {
                        i = R.drawable.im_bg_create_group_panel_inner;
                    }
                    c1839600xrX.LIZLLL = Integer.valueOf(i);
                    c1839600xrX.LJ = !IMCreateGroupFullPanelExp.LIZ();
                    C1839610xrY backgroundParams = c1839600xrX.LIZ();
                    Intrinsics.checkNotNullParameter(backgroundParams, "backgroundParams");
                    builder.LIZ.LIZIZ = backgroundParams;
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        topEntranceLJI = null;
                    } else {
                        topEntranceLJI = C1838840xqJ.LIZIZ.create().LJI(C0FQE.LIZIZ().getCanCreatePublicGroup());
                    }
                    builder.LIZ.LJFF = topEntranceLJI;
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        new C1839510xrO();
                        Integer numValueOf6 = Integer.valueOf(R.color.__res_0x7f060004);
                        c1839500xrN = new C1839500xrN();
                        c1839500xrN.LIZ = numValueOf6;
                    } else {
                        c1839500xrN = null;
                    }
                    builder.LIZ.LIZJ = c1839500xrN;
                    C1839490xrM c1839490xrM = new C1839490xrM();
                    c1839490xrM.LIZ = false;
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        new Object() { // from class: X.0xrR
                        };
                        Integer numValueOf7 = Integer.valueOf(R.drawable.__res_0x7f083487);
                        float f = 80;
                        Integer numValueOf8 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        Integer numValueOf9 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        c1839470xrK = new C1839470xrK();
                        c1839470xrK.LIZ = numValueOf7;
                        c1839470xrK.LIZIZ = numValueOf9;
                        c1839470xrK.LIZJ = numValueOf8;
                    } else {
                        c1839470xrK = null;
                    }
                    c1839490xrM.LIZIZ = c1839470xrK;
                    C1839480xrL c1839480xrL = new C1839480xrL();
                    c1839480xrL.LIZ = c1839490xrM.LIZ;
                    c1839480xrL.LIZIZ = c1839470xrK;
                    builder.LIZ.LJIIJ = c1839480xrL;
                    builder.LIZ.LJIL = IMCreateGroupFullPanelExp.LIZ();
                    C1839570xrU c1839570xrU = new C1839570xrU(null, null, false, false, false, false, false, 255);
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf((int) (UIUtils.getScreenHeight(context) * 0.9f));
                    }
                    c1839570xrU.LIZIZ = numValueOf;
                    c1839570xrU.LJ = ImSafeGroupBigFontSetting.LIZ();
                    c1839570xrU.LJI = IMCreateGroupFullPanelExp.LIZ();
                    builder.LIZ.LIZ = c1839570xrU;
                    builder.LIZ.LJIIIIZZ = new EntranceParams(listMutableListOf, null, true, 2, null);
                    SearchParams.Builder builder2 = new SearchParams.Builder();
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        searchHeightType = SearchHeightType.SHORT;
                    } else {
                        searchHeightType = SearchHeightType.EXACT_51;
                    }
                    builder2.searchHeightType(searchHeightType);
                    builder2.LJII = true;
                    SearchAnimateType type = SearchAnimateType.IN_PANEL;
                    Intrinsics.checkNotNullParameter(type, "type");
                    builder2.LJFF = type;
                    builder2.LJI = Boolean.valueOf(!IMCreateGroupFullPanelExp.LIZ());
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        new Object() { // from class: X.0xrR
                        };
                        Integer numValueOf10 = Integer.valueOf(R.drawable.__res_0x7f08347c);
                        float f2 = 80;
                        Integer numValueOf11 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        Integer numValueOf12 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        c1839470xrK2 = new C1839470xrK();
                        c1839470xrK2.LIZ = numValueOf10;
                        c1839470xrK2.LIZIZ = numValueOf12;
                        c1839470xrK2.LIZJ = numValueOf11;
                    } else {
                        c1839470xrK2 = null;
                    }
                    builder2.LJIIL = c1839470xrK2;
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113c6e);
                    } else {
                        strLJFF = null;
                    }
                    builder2.LJ = strLJFF;
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        numValueOf2 = null;
                    } else {
                        numValueOf2 = Integer.valueOf(R.drawable.im_search_bg_radius_2_trans);
                    }
                    builder2.LIZJ = numValueOf2;
                    builder2.LJIILIIL = IMCreateGroupFullPanelExp.LIZ();
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        numValueOf3 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        numValueOf3 = null;
                    }
                    builder2.LJIIJ = numValueOf3;
                    builder.LIZ.LJI = builder2.build();
                    new C1839530xrQ();
                    boolean z3 = !IMCreateGroupFullPanelExp.LIZ();
                    C1839520xrP c1839520xrP = new C1839520xrP();
                    c1839520xrP.LIZ = z3;
                    builder.LIZ.LIZLLL = c1839520xrP;
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        C1839890xs0 c1839890xs0 = new C1839890xs0();
                        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f111246);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        c1839890xs0.LIZJ = string2;
                        c1839890xs0.LIZIZ(R.drawable.im_ic_titlebar_close);
                        c1839890xs0.LIZIZ = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        c1839890xs0.LJI = Integer.valueOf(R.color.__res_0x7f060004);
                        titleParamsLIZ = c1839890xs0.LIZ();
                    } else {
                        titleParamsLIZ = null;
                    }
                    builder.LIZ.LJ = titleParamsLIZ;
                    ListParams.Builder builder3 = new ListParams.Builder();
                    builder3.chooseMode(C1839590xrW.LIZIZ);
                    builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
                    builder3.contactListConfig(iMContactSelectDataConfigLIZ);
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        numValueOf4 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        numValueOf4 = null;
                    }
                    builder3.LJJIJIIJI = numValueOf4;
                    builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xmC
                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void LIZJ(boolean z4) {
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                        public void onPanelEvent(PanelEvent panelEvent) {
                            ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void onShow(BottomSheetDialog bottomSheetDialog) {
                            ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void LIZ(DmtStatusView statusView) {
                            Intrinsics.checkNotNullParameter(statusView, "statusView");
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void LJ(PanelEvent panelEvent) {
                            Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                            List<IMContact> list2;
                            Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                            if (Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, Boolean.TRUE) || (list2 = panelEventBeforeInterceptor.LJFF) == null || list2.size() < 10) {
                                return false;
                            }
                            DuxToast.showText(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, 10));
                            return true;
                        }
                    });
                    builder.LIZIZ(builder3.build());
                    C1839420xrF c1839420xrF = new C1839420xrF();
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        i2 = R.string.__res_0x7f11447e;
                    } else {
                        i2 = R.string.__res_0x7f1140c8;
                    }
                    c1839420xrF.LIZ = C817760Vvn.LJFF(i2);
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        numValueOf5 = null;
                    } else {
                        numValueOf5 = Integer.valueOf(R.color.__res_0x7f060f8e);
                    }
                    c1839420xrF.LIZIZ = numValueOf5;
                    if (IMCreateGroupFullPanelExp.LIZ()) {
                        float f3 = 16;
                        c1840710xtK = new C1840710xtK(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    } else {
                        c1840710xtK = null;
                    }
                    c1839420xrF.LJIIL = c1840710xtK;
                    C1838280xpP c1838280xpPLIZ = C1838240xpL.LIZ(CreateGroupParams.Companion);
                    c1838280xpPLIZ.LJ = string;
                    String str5 = this.groupCreateType;
                    if (str5 != null) {
                        intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str5);
                    } else {
                        intOrNull2 = null;
                    }
                    c1838280xpPLIZ.LIZIZ(intOrNull2);
                    c1838280xpPLIZ.LIZ = this.groupCreateSource;
                    Pair[] pairArr2 = new Pair[2];
                    String str6 = this.enterFrom;
                    if (str6 == null) {
                        str6 = "";
                    }
                    pairArr2[0] = TuplesKt.to("enter_from", str6);
                    String str7 = this.enterMethod;
                    if (str7 == null) {
                        str7 = "list";
                    }
                    pairArr2[1] = TuplesKt.to("enter_method", str7);
                    c1838280xpPLIZ.LJI = MapsKt__MapsKt.hashMapOf(pairArr2);
                    Pair[] pairArr3 = new Pair[3];
                    pairArr3[0] = TuplesKt.to("call_from", "OpenRelationSelectActivityRoute");
                    String str8 = this.enterFrom;
                    if (str8 != null) {
                        str4 = str8;
                    }
                    pairArr3[1] = TuplesKt.to("enter_from", str4);
                    String str9 = this.enterMethod;
                    if (str9 != null) {
                        str = str9;
                    }
                    pairArr3[2] = TuplesKt.to("enter_method", str);
                    c1838280xpPLIZ.LJII = MapsKt__MapsKt.hashMapOf(pairArr3);
                    c1839420xrF.LIZIZ(c1838280xpPLIZ.LIZ(), null);
                    ChatEnterParams chatEnterParams = new ChatEnterParams();
                    chatEnterParams.setEnterChatWithFloatMode(zAreEqual);
                    c1839420xrF.LJIIJ = true;
                    c1839420xrF.LJIIJJI = chatEnterParams;
                    C1839430xrG mainBtnParams = c1839420xrF.LIZ();
                    Intrinsics.checkNotNullParameter(mainBtnParams, "mainBtnParams");
                    builder.LIZ.LJIILL = mainBtnParams;
                    builder.LIZJ(mapHashMapOf);
                    ContactParams contactParamsBuild = builder.build();
                    Activity activityLIZ2 = ContextExtKt.LIZ(context);
                    if ((activityLIZ2 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) activityLIZ2) != null) {
                        int i3 = ContactSelectFragment.L1;
                        C1840390xso.LIZ(fragmentActivity2, contactParamsBuild);
                    }
                }
            } else {
                String string3 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                if (C1838770xqC.LIZ() && Intrinsics.areEqual(this.enterMethod, "list")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                List listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(C1838840xqJ.LIZIZ.create().LIZJ(null, null, true, true), new EnteredGroupListEntrance(), new F2fCreateGroupEntrance(null, null, false, null));
                listMutableListOf3.remove(0);
                if (z2) {
                    listMutableListOf3 = CollectionsKt___CollectionsKt.toMutableList((Collection) listMutableListOf3);
                    listMutableListOf3.add(2, new MyFansGroupListEntrance(null));
                }
                Activity activityLIZ3 = ContextExtKt.LIZ(context);
                if ((activityLIZ3 instanceof FragmentActivity) && activityLIZ3 != null) {
                    RelationFilterParams relationFilterParams2 = new RelationFilterParams(2, true);
                    relationFilterParams2.LJI = true;
                    relationFilterParams2.LJFF = true;
                    relationFilterParams2.LJIIIIZZ = true;
                    relationFilterParams2.LJIJ = true;
                    ContactParams.Builder builder4 = new ContactParams.Builder();
                    builder4.LIZ.LIZ = new C1839570xrU(null, null, false, false, true, false, false, 239);
                    builder4.LIZ.LJIIIIZZ = new EntranceParams(listMutableListOf3, null, false, 6, null);
                    SearchParams.Builder builder5 = new SearchParams.Builder();
                    builder5.searchHeightType(SearchHeightType.SHORT);
                    builder4.LIZ.LJI = builder5.build();
                    ListParams.Builder builder6 = new ListParams.Builder();
                    builder6.chooseMode(C1839590xrW.LIZIZ);
                    builder6.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
                    builder6.contactListConfig(BaseShareConfigRepo.LIZ(relationFilterParams2, null, null));
                    builder6.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xmD
                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void LIZJ(boolean z4) {
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                        public void onPanelEvent(PanelEvent panelEvent) {
                            ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void onShow(BottomSheetDialog bottomSheetDialog) {
                            ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void LIZ(DmtStatusView statusView) {
                            Intrinsics.checkNotNullParameter(statusView, "statusView");
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void LJ(PanelEvent panelEvent) {
                            Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                            List<IMContact> list2;
                            Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                            if (Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, Boolean.TRUE) || (list2 = panelEventBeforeInterceptor.LJFF) == null || list2.size() < 10) {
                                return false;
                            }
                            DuxToast.showText(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, 10));
                            return true;
                        }
                    });
                    builder4.LIZIZ(builder6.build());
                    C1839420xrF c1839420xrF2 = new C1839420xrF();
                    C1838280xpP c1838280xpPLIZ2 = C1838240xpL.LIZ(CreateGroupParams.Companion);
                    c1838280xpPLIZ2.LJ = string3;
                    String str10 = this.groupCreateType;
                    if (str10 != null) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str10);
                    } else {
                        intOrNull = null;
                    }
                    c1838280xpPLIZ2.LIZIZ(intOrNull);
                    c1838280xpPLIZ2.LIZ = this.groupCreateSource;
                    Pair[] pairArr4 = new Pair[2];
                    String str11 = this.enterFrom;
                    if (str11 == null) {
                        str11 = "";
                    }
                    pairArr4[0] = TuplesKt.to("enter_from", str11);
                    String str12 = this.enterMethod;
                    if (str12 == null) {
                        str12 = "list";
                    }
                    pairArr4[1] = TuplesKt.to("enter_method", str12);
                    c1838280xpPLIZ2.LJI = MapsKt__MapsKt.hashMapOf(pairArr4);
                    Pair[] pairArr5 = new Pair[3];
                    pairArr5[0] = TuplesKt.to("call_from", "OpenRelationSelectActivityRoute");
                    String str13 = this.enterFrom;
                    if (str13 != null) {
                        str4 = str13;
                    }
                    pairArr5[1] = TuplesKt.to("enter_from", str4);
                    String str14 = this.enterMethod;
                    if (str14 != null) {
                        str = str14;
                    }
                    pairArr5[2] = TuplesKt.to("enter_method", str);
                    c1838280xpPLIZ2.LJII = MapsKt__MapsKt.hashMapOf(pairArr5);
                    c1839420xrF2.LIZIZ(c1838280xpPLIZ2.LIZ(), null);
                    ChatEnterParams chatEnterParams2 = new ChatEnterParams();
                    chatEnterParams2.setEnterChatWithFloatMode(zAreEqual);
                    c1839420xrF2.LJIIJ = true;
                    c1839420xrF2.LJIIJJI = chatEnterParams2;
                    C1839430xrG mainBtnParams2 = c1839420xrF2.LIZ();
                    Intrinsics.checkNotNullParameter(mainBtnParams2, "mainBtnParams");
                    builder4.LIZ.LJIILL = mainBtnParams2;
                    builder4.LIZJ(mapHashMapOf);
                    ContactParams contactParamsBuild2 = builder4.build();
                    Activity activityLIZ4 = ContextExtKt.LIZ(context);
                    if ((activityLIZ4 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ4) != null) {
                        int i4 = ContactSelectFragment.L1;
                        C1840390xso.LIZ(fragmentActivity, contactParamsBuild2);
                    }
                }
            }
        }
        return Boolean.TRUE;
    }
}
