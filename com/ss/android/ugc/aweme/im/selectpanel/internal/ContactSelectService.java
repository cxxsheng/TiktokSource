package com.ss.android.ugc.aweme.im.selectpanel.internal;

import X.AbstractC1839390xrC;
import X.C1839420xrF;
import X.C1839430xrG;
import X.C1839590xrW;
import X.InterfaceC1840010xsC;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.internal.IContactSelectService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ContactSelectService implements IContactSelectService {
    public static volatile ContactSelectService LIZ;

    public static ContactSelectService LIZ() {
        if (LIZ == null) {
            synchronized (ContactSelectService.class) {
                if (LIZ == null) {
                    LIZ = new ContactSelectService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IContactSelectService
    public final void showMultiChoosePanel(final FragmentActivity activity, final Function1<? super List<String>, Unit> chooseCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(chooseCallback, "chooseCallback");
        IIMContactSelectPanelService contactSelectPanelService = IMInternalProxy.get().getContactSelectPanelService();
        ContactParams.Builder builder = new ContactParams.Builder();
        SearchParams.Builder builder2 = new SearchParams.Builder();
        builder2.searchHeightType(SearchHeightType.SHORT);
        builder.LIZ.LJI = builder2.build();
        builder.LIZ.LJIIIIZZ = new EntranceParams(null, null, false, 4, null);
        C1839420xrF c1839420xrF = new C1839420xrF();
        c1839420xrF.LIZ = "发送";
        c1839420xrF.LIZLLL = new AbstractC1839390xrC() { // from class: X.0vWt
            @Override // X.AbstractC1839390xrC, X.InterfaceC1840180xsT
            public final boolean LIZIZ(TextView view, List selectedList, BottomSheetDialog bottomSheetDialog) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(selectedList, "selectedList");
                List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C1748520vUd.LJFF((IMContact[]) selectedList.toArray(new IMContact[0])));
                if (bottomSheetDialog != null) {
                    C1451405fR.LIZIZ(bottomSheetDialog);
                }
                chooseCallback.invoke(mutableList);
                return true;
            }
        };
        C1839430xrG mainBtnParams = c1839420xrF.LIZ();
        Intrinsics.checkNotNullParameter(mainBtnParams, "mainBtnParams");
        builder.LIZ.LJIILL = mainBtnParams;
        ListParams.Builder builder3 = new ListParams.Builder();
        builder3.chooseMode(C1839590xrW.LIZIZ);
        AFLambdaS365S0000000_12 dataCallBack = AFLambdaS365S0000000_12.get$arr$(446);
        builder3.getClass();
        Intrinsics.checkNotNullParameter(dataCallBack, "dataCallBack");
        builder3.LJIILLIIL = dataCallBack;
        builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        builder3.contactListConfig(IMInternalProxy.get().getContactSelectPanelService().getRecentAndFollow());
        builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xm8
            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LIZJ(boolean z) {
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
                List<IMContact> list;
                Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                if (Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, Boolean.TRUE) || (list = panelEventBeforeInterceptor.LJFF) == null || list.size() < 10) {
                    return false;
                }
                DuxToast.showText(activity, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, 10));
                return true;
            }
        });
        builder.LIZIZ(builder3.build());
        builder.LIZJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "inspire_chat"), TuplesKt.to("enter_method", "inspire_chat")));
        contactSelectPanelService.startContactSelectPanel(activity, builder.build());
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IContactSelectService
    public final void enterChooseContactForFeedMore(Context context, SharePackage sharePackage, IImShareCallback iImShareCallback, String str, String str2, Callback callback, String str3, ShowType showType, ChooseMode chooseMode, boolean z, boolean z2, List list, EnterRelationParams.GroupTypeFilter groupTypeFilter, LinkedHashSet linkedHashSet, boolean z3, boolean z4, ChatEnterParams chatEnterParams, boolean z5, InterfaceC1840010xsC interfaceC1840010xsC, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chooseMode, "chooseMode");
        IMInternalProxy.get().getContactSelectPanelService().enterChooseContactForFeedMore(context, sharePackage, iImShareCallback, str, str2, callback, str3, showType, chooseMode, z, z2, list, groupTypeFilter, linkedHashSet, z3, z4, chatEnterParams, z5, interfaceC1840010xsC, z6, z7);
    }
}
