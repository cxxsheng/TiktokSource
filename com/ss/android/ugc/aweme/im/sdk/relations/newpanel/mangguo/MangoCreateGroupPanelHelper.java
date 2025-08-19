package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.AbstractC1838200xpH;
import X.C1838240xpL;
import X.C1838280xpP;
import X.C1839420xrF;
import X.C1839430xrG;
import X.C1839570xrU;
import X.C1839590xrW;
import X.C1839600xrX;
import X.C1839610xrY;
import X.C1840390xso;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C575850MbU;
import X.InterfaceC1838970xqW;
import X.InterfaceC1840180xsT;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.newshareconfig.BaseShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.relations.header.F2fCreateGroupEntrance;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.CreateGroupTipsEntrance;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.CreateTopEntrance;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1021S0100000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class MangoCreateGroupPanelHelper {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final C575850MbU LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final InterfaceC1838970xqW LJFF;
    public final Function2<AbstractC1838200xpH, InterfaceC1838970xqW, Unit> LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public View LJIIIZ;

    public final void LIZIZ() {
        final FragmentActivity fragmentActivity;
        int iIntValue;
        CreateTopEntrance createTopEntrance;
        Activity activityLIZ = ContextExtKt.LIZ(this.LIZ);
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
            ContactParams.Builder builder = new ContactParams.Builder();
            Integer num = this.LIZJ.LIZ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                DuxWindowAdaptManager.INSTANCE.getClass();
                iIntValue = (int) (DuxWindowAdaptManager.LJI(null).LIZLLL * 0.825f);
            }
            builder.LIZ.LIZ = new C1839570xrU(null, Integer.valueOf(iIntValue), false, false, false, false, false, 253);
            C1839600xrX c1839600xrX = new C1839600xrX();
            c1839600xrX.LIZ = ContextCompat.getDrawable(this.LIZ, R.drawable.im_mango_select_contact_bg);
            C1839610xrY backgroundParams = c1839600xrX.LIZ();
            Intrinsics.checkNotNullParameter(backgroundParams, "backgroundParams");
            builder.LIZ.LIZIZ = backgroundParams;
            if (this.LIZLLL) {
                createTopEntrance = new CreateTopEntrance();
            } else {
                createTopEntrance = null;
            }
            builder.LIZ.LJFF = createTopEntrance;
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            if (this.LJ) {
                listCreateListBuilder.add(new CreateGroupTipsEntrance(this.LIZJ, new ALambdaS920S0100000_36(this, 398)));
            }
            listCreateListBuilder.add(new F2fCreateGroupEntrance(null, null, true, new ALambdaS1021S0100000_36(this, 9)));
            builder.LIZ.LJIIIIZZ = new EntranceParams(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), null, true, 2, null);
            SearchParams.Builder builder2 = new SearchParams.Builder();
            builder2.searchHeightType(SearchHeightType.SHORT);
            builder.LIZ.LJI = builder2.build();
            RelationFilterParams relationFilterParams = new RelationFilterParams(2, true);
            relationFilterParams.LJI = true;
            relationFilterParams.LJFF = true;
            relationFilterParams.LJIIIIZZ = true;
            relationFilterParams.LJIJ = true;
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            ICellInterceptorPanelEventListener iCellInterceptorPanelEventListener = new ICellInterceptorPanelEventListener() { // from class: X.0xrH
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
                public final void LIZJ(boolean z) {
                    View view;
                    if (!z && (view = this.LJIIIZ) != null) {
                        view.setVisibility(8);
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LJ(PanelEvent panelEvent) {
                    Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                    View view = this.LJIIIZ;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (!booleanRef2.element) {
                        booleanRef2.element = true;
                        this.LIZ("click_pick_user");
                    }
                    if (!Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, Boolean.TRUE)) {
                        List<IMContact> list = panelEventBeforeInterceptor.LJFF;
                        if (list != null) {
                            numValueOf = Integer.valueOf(list.size());
                        } else {
                            numValueOf = null;
                        }
                        if (C0G0D.LJI(numValueOf) >= 10) {
                            Context context = this.LIZ;
                            DuxToast.showText(context, context.getString(R.string.__res_0x7f114926, 10));
                            return true;
                        }
                    }
                    return false;
                }
            };
            ListParams.Builder builder3 = new ListParams.Builder();
            builder3.chooseMode(C1839590xrW.LIZIZ);
            builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
            builder3.contactListConfig(BaseShareConfigRepo.LIZ(relationFilterParams, null, null));
            builder3.cellInterceptor(iCellInterceptorPanelEventListener);
            builder.LIZIZ(builder3.build());
            C1838280xpP c1838280xpPLIZ = C1838240xpL.LIZ(CreateGroupParams.Companion);
            c1838280xpPLIZ.LJ = UUID.randomUUID().toString();
            c1838280xpPLIZ.LIZIZ(0);
            c1838280xpPLIZ.LIZ = "2025mango";
            c1838280xpPLIZ.LJIIJJI = true;
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", this.LJII.getValue()), TuplesKt.to("enter_method", this.LJIIIIZZ.getValue()));
            Map<String, String> map = this.LIZJ.LJII;
            if (map != null) {
                mapHashMapOf.putAll(map);
                mapHashMapOf.put("params_for_activity", "2025mango");
            }
            c1838280xpPLIZ.LJI = mapHashMapOf;
            HashMap mapHashMapOf2 = MapsKt__MapsKt.hashMapOf(TuplesKt.to("call_from", "Mango_2025"), TuplesKt.to("enter_from", this.LJII.getValue()), TuplesKt.to("enter_method", this.LJIIIIZZ.getValue()));
            Map<String, String> map2 = this.LIZJ.LJII;
            if (map2 != null) {
                mapHashMapOf2.putAll(map2);
                mapHashMapOf2.put("params_for_activity", "2025mango");
            }
            c1838280xpPLIZ.LJII = mapHashMapOf2;
            CreateGroupParams createGroupParams = c1838280xpPLIZ.LIZ();
            InterfaceC1840180xsT interfaceC1840180xsT = new InterfaceC1840180xsT() { // from class: X.0xrI
                @Override // X.InterfaceC1840180xsT
                public final void onAttach() {
                }

                @Override // X.InterfaceC1840180xsT, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                public void onPanelEvent(PanelEvent panelEvent) {
                    Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                }

                @Override // X.InterfaceC1840180xsT
                public final void onShow(BottomSheetDialog bottomSheetDialog) {
                }

                @Override // X.InterfaceC1840180xsT
                public final boolean LIZIZ(TextView view, List selectedList, BottomSheetDialog bottomSheetDialog) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(selectedList, "selectedList");
                    if (selectedList.size() > 1) {
                        this.LIZ.LIZ("click_create_group");
                        return false;
                    }
                    return false;
                }
            };
            C1839420xrF c1839420xrF = new C1839420xrF();
            ALambdaS973S0100000_36 aLambdaS973S0100000_36 = new ALambdaS973S0100000_36(this, 35);
            Intrinsics.checkNotNullParameter(createGroupParams, "createGroupParams");
            c1839420xrF.LJ = true;
            c1839420xrF.LJFF = createGroupParams;
            c1839420xrF.LJII = aLambdaS973S0100000_36;
            c1839420xrF.LIZLLL = interfaceC1840180xsT;
            c1839420xrF.LIZJ = true;
            c1839420xrF.LIZ = this.LIZJ.LJ;
            C1839430xrG mainBtnParams = c1839420xrF.LIZ();
            Intrinsics.checkNotNullParameter(mainBtnParams, "mainBtnParams");
            builder.LIZ.LJIILL = mainBtnParams;
            builder.LIZ.LJIILIIL = new IContactSelectFragmentDismissListener() { // from class: X.0xrd
                @Override // com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener
                public final void LIZ(RelationPanelData relationPanelData, List<? extends IMContact> chooseModeBtnClickList, List<? extends IMContact> chooseModeSelectedList, C1840810xtU contactUIData) {
                    Intrinsics.checkNotNullParameter(relationPanelData, "relationPanelData");
                    Intrinsics.checkNotNullParameter(chooseModeBtnClickList, "chooseModeBtnClickList");
                    Intrinsics.checkNotNullParameter(chooseModeSelectedList, "chooseModeSelectedList");
                    Intrinsics.checkNotNullParameter(contactUIData, "contactUIData");
                    if (this.LIZ.LIZIZ) {
                        fragmentActivity.finish();
                    }
                }
            };
            builder.LIZJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", this.LJII.getValue()), TuplesKt.to("enter_method", this.LJIIIIZZ.getValue())));
            ContactParams contactParamsBuild = builder.build();
            int i = ContactSelectFragment.L1;
            C1840390xso.LIZ(fragmentActivity, contactParamsBuild);
            LIZ("show");
        }
    }

    public final void LIZ(String actionType) {
        String str = C1848800y6N.LIZ;
        String enterFrom = (String) this.LJII.getValue();
        String enterMethod = (String) this.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("enter_method", enterMethod);
        c1849320y7D.LJJIFFI("action_type", actionType);
        C1866710yZG.LJFF("activity_group_create_panel", c1849320y7D.builder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MangoCreateGroupPanelHelper(Context context, boolean z, C575850MbU params, boolean z2, boolean z3, InterfaceC1838970xqW interfaceC1838970xqW, Function2<? super AbstractC1838200xpH, ? super InterfaceC1838970xqW, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = context;
        this.LIZIZ = z;
        this.LIZJ = params;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = interfaceC1838970xqW;
        this.LJI = function2;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 716));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 717));
    }
}
