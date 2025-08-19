package com.ss.android.ugc.aweme.im.group.impl.common.util;

import X.C041R;
import X.C1839570xrU;
import X.C1839610xrY;
import X.C1839730xrk;
import X.C1839740xrl;
import X.C1839750xrm;
import X.C1839780xrp;
import X.C1839890xs0;
import X.C1839930xs4;
import X.C1840060xsH;
import X.C1840630xtC;
import X.C1841200xu7;
import X.C817760Vvn;
import X.C961410b16;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMVerticalSharePanelDisallowExpandSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.SelectionPanelMaxSelectCountSettings;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.FilterData;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.SheetAnimate;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupContactLaunchHelper {
    public static final GroupContactLaunchHelper LIZ = new GroupContactLaunchHelper();

    public static void LIZ(final Context context, boolean z, C1839610xrY c1839610xrY, Integer num, SharePackage sharePackage, List oldFilterList, List defaultSharedSelectedList, C961410b16 c961410b16, IContactSelectFragmentDismissListener dismssListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oldFilterList, "oldFilterList");
        Intrinsics.checkNotNullParameter(defaultSharedSelectedList, "defaultSharedSelectedList");
        Intrinsics.checkNotNullParameter(dismssListener, "dismssListener");
        ContactParams.Builder builder = new ContactParams.Builder();
        if (c1839610xrY != null) {
            builder.LIZ.LIZIZ = c1839610xrY;
        }
        C1839890xs0 c1839890xs0 = new C1839890xs0();
        c1839890xs0.LIZIZ(R.drawable.im_title_bar_left_back_icon);
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114a4a);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        c1839890xs0.LIZJ = strLJFF;
        builder.LIZ.LJ = c1839890xs0.LIZ();
        C1839740xrl c1839740xrl = new C1839740xrl();
        FilterData.Key key = FilterData.Key.MY_ALL_GROUP;
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f114511);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        FilterData.Key key2 = FilterData.Key.MY_OWNED_GROUP;
        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f114512);
        Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
        c1839740xrl.LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new FilterData[]{new FilterData(key, strLJFF2, "all"), new FilterData(key2, strLJFF3, "group_as_owner")});
        ArrayList arrayList = new ArrayList();
        IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
        List<C1839780xrp> list = iMContactSelectDataConfig.LIZ;
        C1839780xrp c1839780xrp = new C1839780xrp();
        c1839780xrp.LIZ.add(new C1841200xu7("my_all_group", 0, 0, null, oldFilterList, null, 0, 238));
        list.add(c1839780xrp);
        arrayList.add(new C1839750xrm(key, iMContactSelectDataConfig));
        IMContactSelectDataConfig iMContactSelectDataConfig2 = new IMContactSelectDataConfig();
        List<C1839780xrp> list2 = iMContactSelectDataConfig2.LIZ;
        C1839780xrp c1839780xrp2 = new C1839780xrp();
        c1839780xrp2.LIZ.add(new C1841200xu7("my_owned_group", 0, 0, null, oldFilterList, null, 0, 238));
        list2.add(c1839780xrp2);
        arrayList.add(new C1839750xrm(key2, iMContactSelectDataConfig2));
        c1839740xrl.LIZIZ = arrayList;
        AFLambdaS394S0000000_36 listener = AFLambdaS394S0000000_36.get$arr$(64);
        Intrinsics.checkNotNullParameter(listener, "listener");
        c1839740xrl.LIZLLL = listener;
        AFLambdaS394S0000000_36 listener2 = AFLambdaS394S0000000_36.get$arr$(66);
        Intrinsics.checkNotNullParameter(listener2, "listener");
        c1839740xrl.LIZJ = listener2;
        C1839730xrk c1839730xrk = new C1839730xrk();
        c1839730xrk.LIZ = c1839740xrl.LIZ;
        c1839730xrk.LIZIZ = c1839740xrl.LIZIZ;
        c1839730xrk.LIZJ = listener2;
        c1839730xrk.LIZLLL = c1839740xrl.LIZLLL;
        builder.LIZ.LJII = c1839730xrk;
        SearchParams.Builder builder2 = new SearchParams.Builder();
        builder2.LJIIIZ = false;
        builder.LIZ.LJI = builder2.build();
        ListParams.Builder builder3 = new ListParams.Builder();
        builder3.LJIJI = true;
        String strLJFF4 = C817760Vvn.LJFF(R.string.__res_0x7f113d87);
        Intrinsics.checkNotNullExpressionValue(strLJFF4, "getString(...)");
        builder3.LJIJ = new C041R(context, strLJFF4);
        builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        builder3.chatIconLocation("my_group_pannel");
        C1840060xsH c1840060xsH = new C1840060xsH(true, SettingsManager.getInstance().getIntValue("im_my_group_pannel_page_size", 20));
        builder3.getClass();
        builder3.LJJIJ = c1840060xsH;
        C1839930xs4.LJII(builder3, !z, false);
        builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xrn
            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LIZJ(boolean z2) {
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

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
            public void onPanelEvent(PanelEvent panelEvent) {
                String str;
                String singleId;
                Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                FilterData filterData = panelEvent.LIZLLL;
                if (filterData != null) {
                    if (Intrinsics.areEqual(panelEvent.LJ, Boolean.TRUE)) {
                        str = "select";
                    } else {
                        str = "deselect";
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("filter_type", filterData.LIZJ);
                    c1849320y7D.LJJIFFI("select_type", str);
                    IMContact imContact = panelEvent.getImContact();
                    if (imContact != null) {
                        singleId = imContact.getSingleId();
                    } else {
                        singleId = null;
                    }
                    c1849320y7D.LJJIFFI("conversation_id", singleId);
                    C561100Lsn.LIZ(c1849320y7D, "select_share_to_group_candidate");
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                if (!Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, Boolean.TRUE)) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    List<IMContact> list3 = panelEventBeforeInterceptor.LJFF;
                    if (list3 != null) {
                        linkedHashSet.addAll(list3);
                    }
                    if (linkedHashSet.size() + 1 > SelectionPanelMaxSelectCountSettings.LIZ()) {
                        C1745020vOz.LJIIIIZZ(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, Integer.valueOf(SelectionPanelMaxSelectCountSettings.LIZ())), 0, 12);
                        return true;
                    }
                }
                return false;
            }
        });
        builder3.getClass();
        builder3.LJFF = defaultSharedSelectedList;
        builder.LIZIZ(builder3.build());
        builder.LIZ.LJIILIIL = dismssListener;
        SheetAnimate sheetAnimate = SheetAnimate.RightInOut;
        builder.LIZ.LIZ = new C1839570xrU(sheetAnimate, num, false, false, false, false, !((Boolean) IMVerticalSharePanelDisallowExpandSettings.LIZ.getValue()).booleanValue(), 124);
        C1840630xtC c1840630xtC = new C1840630xtC(false, null, false, c961410b16, 14);
        ContactParams contactParams = builder.LIZ;
        contactParams.LJIILLIIL = c1840630xtC;
        contactParams.LJIIZILJ = sharePackage;
        if (z) {
            C1839930xs4.LIZ(builder, R.color.__res_0x7f060f8d, sheetAnimate, context);
        }
        FragmentActivity fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(context);
        if (fragmentActivityAsFragmentActivity != null) {
            IMInternalProxy.get().getContactSelectPanelService().startContactSelectPanel(fragmentActivityAsFragmentActivity, builder.build());
        }
    }
}
