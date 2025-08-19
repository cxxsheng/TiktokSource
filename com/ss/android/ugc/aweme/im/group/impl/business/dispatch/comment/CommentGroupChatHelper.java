package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment;

import X.C083M;
import X.C1056600dUd;
import X.C1272604rh;
import X.C1740710vI2;
import X.C1833540xhl;
import X.C1839520xrP;
import X.C1839530xrQ;
import X.C1839570xrU;
import X.C1839580xrV;
import X.C1839600xrX;
import X.C1839610xrY;
import X.C1839780xrp;
import X.C1839890xs0;
import X.C1840060xsH;
import X.C1841200xu7;
import X.C1843550xxu;
import X.InterfaceC1272704ri;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.common.utils.UExKt;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentGroupChatHelper;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentSelectPublicGroupOtherGroupItemView;
import com.ss.android.ugc.aweme.im.group.impl.common.exp.GroupCommentCreateGroupExp;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes31.dex */
public final class CommentGroupChatHelper {
    /* JADX WARN: Type inference failed for: r0v12, types: [X.04rj] */
    public static void LIZ(final C1056600dUd p) {
        FragmentActivity fragmentActivity;
        Context contextLIZ;
        Context contextLIZ2;
        Intrinsics.checkNotNullParameter(p, "p");
        Activity activityLJ = C1740710vI2.LJ();
        if ((activityLJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJ) != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            int screenHeight = p.LIZLLL;
            if (screenHeight <= 0) {
                screenHeight = (int) (ScreenUtils.getScreenHeight(fragmentActivity) * 0.73d);
            }
            if (p.LIZJ) {
                contextLIZ = ThemeHelperKt.LIZ(fragmentActivity);
            } else {
                contextLIZ = fragmentActivity;
            }
            final CommentSelectPublicGroupOtherGroupItemView commentSelectPublicGroupOtherGroupItemView = new CommentSelectPublicGroupOtherGroupItemView(contextLIZ, null, p, 6);
            final C1833540xhl c1833540xhl = new C1833540xhl(contextLIZ, p);
            MutableSharedFlow refresh = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
            final ForceRefreshEvent forceRefreshEvent = new ForceRefreshEvent(refresh);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (((Boolean) GroupCommentCreateGroupExp.LIZ.getValue()).booleanValue()) {
                new CommentGroupChatPanelLauncher(fragmentActivity, c1833540xhl, commentSelectPublicGroupOtherGroupItemView, screenHeight, p, new ALambdaS155S0400000_36(booleanRef, commentSelectPublicGroupOtherGroupItemView, c1833540xhl, forceRefreshEvent, 10), new ALambdaS310S0300000_36(commentSelectPublicGroupOtherGroupItemView, c1833540xhl, forceRefreshEvent, 24), refresh).LJIIIIZZ(fragmentActivity);
                return;
            }
            ContactParams.Builder builder = new ContactParams.Builder();
            new C1839530xrQ();
            C1839520xrP c1839520xrP = new C1839520xrP();
            c1839520xrP.LIZ = false;
            builder.LIZ.LIZLLL = c1839520xrP;
            C1839890xs0 c1839890xs0 = new C1839890xs0();
            if (p.LIZJ) {
                contextLIZ2 = ThemeHelperKt.LIZ(fragmentActivity);
            } else {
                contextLIZ2 = fragmentActivity;
            }
            c1839890xs0.LJ = new C1272604rh(contextLIZ2, new InterfaceC1272704ri() { // from class: X.04rj
                @Override // X.InterfaceC1272704ri
                public final void close() {
                    BottomSheetDialog bottomSheetDialog;
                    WeakReference<BottomSheetDialog> weakReference = objectRef.element;
                    if (weakReference != null && (bottomSheetDialog = weakReference.get()) != null) {
                        bottomSheetDialog.dismiss();
                    }
                }
            });
            builder.LIZ.LJ = c1839890xs0.LIZ();
            C1839600xrX c1839600xrX = new C1839600xrX();
            c1839600xrX.LIZ = contextLIZ.getDrawable(R.drawable.im_bg_comment_group_panel);
            c1839600xrX.LIZJ = contextLIZ.getDrawable(R.drawable.im_bg_comment_group_panel);
            c1839600xrX.LJI = Integer.valueOf(UExKt.LIZIZ(4));
            C1839610xrY backgroundParams = c1839600xrX.LIZ();
            Intrinsics.checkNotNullParameter(backgroundParams, "backgroundParams");
            builder.LIZ.LIZIZ = backgroundParams;
            C1839570xrU c1839570xrU = new C1839570xrU(null, null, false, false, false, false, false, 255);
            c1839570xrU.LIZLLL = p.LIZJ;
            c1839570xrU.LIZIZ = Integer.valueOf(screenHeight);
            c1839570xrU.LJII = false;
            builder.LIZ.LIZ = c1839570xrU;
            SearchParams.Builder builder2 = new SearchParams.Builder();
            builder2.LJIIIZ = false;
            builder.LIZ.LJI = builder2.build();
            ListParams.Builder builder3 = new ListParams.Builder();
            builder3.chooseMode(C1839580xrV.LIZIZ);
            builder3.showType(ShowType.SHORT);
            builder3.getClass();
            builder3.LJIJ = c1833540xhl;
            builder3.showGroupMemberCount(true);
            C1843550xxu c1843550xxu = new C1843550xxu(56, 16, null, 72, null, null, 116);
            builder3.getClass();
            builder3.LJIIL = c1843550xxu;
            builder3.LJIILIIL = new C083M(commentSelectPublicGroupOtherGroupItemView, -2);
            builder3.LJIJI = true;
            builder3.LJJIII = true;
            builder3.LJJIJ = new C1840060xsH(true, 50);
            builder3.LJJIIJZLJL = false;
            Intrinsics.checkNotNullParameter(refresh, "refresh");
            builder3.LJJIIZ = refresh;
            IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
            List<C1839780xrp> list = iMContactSelectDataConfig.LIZ;
            C1839780xrp c1839780xrp = new C1839780xrp();
            c1839780xrp.LIZ.add(new C1841200xu7("my_public_group", 0, 0, null, new ArrayList(), CollectionsKt__CollectionsJVMKt.listOf(""), 0, 206));
            list.add(c1839780xrp);
            builder3.contactListConfig(iMContactSelectDataConfig);
            AFLambdaS449S0000000_36 detailProvider = AFLambdaS449S0000000_36.get$arr$(6);
            builder3.getClass();
            Intrinsics.checkNotNullParameter(detailProvider, "detailProvider");
            builder3.LJIILL = detailProvider;
            builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xrZ
                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                public void onPanelEvent(PanelEvent panelEvent) {
                    ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LIZJ(boolean z) {
                    if (!z) {
                        c1833540xhl.onShow();
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LJ(PanelEvent panelEvent) {
                    Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LIZ(DmtStatusView statusView) {
                    Intrinsics.checkNotNullParameter(statusView, "statusView");
                    if (statusView.isShowingEmpty()) {
                        CommentSelectPublicGroupOtherGroupItemView commentSelectPublicGroupOtherGroupItemView2 = commentSelectPublicGroupOtherGroupItemView;
                        commentSelectPublicGroupOtherGroupItemView2.f = true;
                        commentSelectPublicGroupOtherGroupItemView2.D1();
                    }
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.ref.WeakReference] */
                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void onShow(BottomSheetDialog bottomSheetDialog) {
                    if (bottomSheetDialog != null) {
                        objectRef.element = new WeakReference(bottomSheetDialog);
                        InterfaceC1839630xra interfaceC1839630xra = p.LJ;
                        if (interfaceC1839630xra != null) {
                            interfaceC1839630xra.LIZ(bottomSheetDialog);
                        }
                        CommentGroupChatHelper.LIZIZ(booleanRef, commentSelectPublicGroupOtherGroupItemView, c1833540xhl, forceRefreshEvent);
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                    IMConversation iMConversation;
                    InterfaceC1839630xra interfaceC1839630xra;
                    Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                    IMContact imContact = panelEventBeforeInterceptor.getImContact();
                    if ((imContact instanceof IMConversation) && (iMConversation = (IMConversation) imContact) != null && (interfaceC1839630xra = p.LJ) != null) {
                        String conversationId = iMConversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                        long conversationShortId = iMConversation.getConversationShortId();
                        String strValueOf = String.valueOf(iMConversation.getGroupType());
                        String conversationName = iMConversation.getConversationName();
                        Intrinsics.checkNotNullExpressionValue(conversationName, "getConversationName(...)");
                        interfaceC1839630xra.LIZIZ(new C1055570dSy(conversationId, conversationShortId, strValueOf, conversationName));
                        return true;
                    }
                    return true;
                }
            });
            builder.LIZIZ(builder3.build());
            builder.LIZ.LJIILIIL = new IContactSelectFragmentDismissListener() { // from class: X.0xrb
                @Override // com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener
                public final void LIZ(RelationPanelData relationPanelData, List<? extends IMContact> chooseModeBtnClickList, List<? extends IMContact> chooseModeSelectedList, C1840810xtU contactUIData) {
                    Intrinsics.checkNotNullParameter(relationPanelData, "relationPanelData");
                    Intrinsics.checkNotNullParameter(chooseModeBtnClickList, "chooseModeBtnClickList");
                    Intrinsics.checkNotNullParameter(chooseModeSelectedList, "chooseModeSelectedList");
                    Intrinsics.checkNotNullParameter(contactUIData, "contactUIData");
                    CommentGroupChatHelper.LIZJ(commentSelectPublicGroupOtherGroupItemView, c1833540xhl, forceRefreshEvent);
                    InterfaceC1839630xra interfaceC1839630xra = p.LJ;
                    if (interfaceC1839630xra != null) {
                        interfaceC1839630xra.LIZJ();
                    }
                }
            };
            builder.LIZ.LJIIJJI = new HashMap<>();
            IMInternalProxy.get().getContactSelectPanelService().startContactSelectPanel(fragmentActivity, builder.build());
        }
    }

    public static final void LIZJ(CommentSelectPublicGroupOtherGroupItemView commentSelectPublicGroupOtherGroupItemView, C1833540xhl c1833540xhl, ForceRefreshEvent forceRefreshEvent) {
        commentSelectPublicGroupOtherGroupItemView.getClass();
        EventBusWrapper.unregister(commentSelectPublicGroupOtherGroupItemView);
        CommentSelectPublicGroupOtherGroupItemView commentSelectPublicGroupOtherGroupItemView2 = c1833540xhl.b;
        commentSelectPublicGroupOtherGroupItemView2.getClass();
        EventBusWrapper.unregister(commentSelectPublicGroupOtherGroupItemView2);
        forceRefreshEvent.getClass();
        EventBusWrapper.unregister(forceRefreshEvent);
        IMLog2.LJIIJ(IMModuleTag.COMMENT_GROUP, "openCommentShareGroupChatDialog unregisterListener", null);
    }

    public static final void LIZIZ(Ref.BooleanRef booleanRef, CommentSelectPublicGroupOtherGroupItemView commentSelectPublicGroupOtherGroupItemView, C1833540xhl c1833540xhl, ForceRefreshEvent forceRefreshEvent) {
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        commentSelectPublicGroupOtherGroupItemView.getClass();
        EventBusWrapper.register(commentSelectPublicGroupOtherGroupItemView);
        CommentSelectPublicGroupOtherGroupItemView commentSelectPublicGroupOtherGroupItemView2 = c1833540xhl.b;
        commentSelectPublicGroupOtherGroupItemView2.getClass();
        EventBusWrapper.register(commentSelectPublicGroupOtherGroupItemView2);
        forceRefreshEvent.getClass();
        EventBusWrapper.register(forceRefreshEvent);
        IMLog2.LJIIJ(IMModuleTag.COMMENT_GROUP, "openCommentShareGroupChatDialog registerListener", null);
    }
}
