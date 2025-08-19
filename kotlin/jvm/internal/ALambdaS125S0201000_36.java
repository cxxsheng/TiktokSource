package kotlin.jvm.internal;

import X.AbstractC1860710yPa;
import X.C06S0;
import X.C0FF8;
import X.C0FX1;
import X.C0ISB;
import X.C1243704n2;
import X.C1747030vSE;
import X.C1754220vdp;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1754740vef;
import X.C1857660yKf;
import X.C1857950yL8;
import X.C1858930yMi;
import X.C1859740yO1;
import X.C1859830yOA;
import X.C1862280yS7;
import X.C783600Uhn;
import X.InterfaceC1857730yKm;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.fusion.view.FeedShareDisplayDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.FoldGroupBox;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.CirclePieChartView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.BusinessSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.FoldGroupBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.StrangerBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.FormatSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.GroupChatViewHolder;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.IMSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.InteractiveNoticeViewHolder;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.SearchHeadListViewV2;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact;
import com.ss.android.ugc.aweme.im.sdk.view.NotDisplayConfirmBottomSheetDialog;
import com.ss.android.ugc.aweme.im.sdk.widget.SessionStatusImageView;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.EnableIMLiveShowLogRefactor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS37S1201000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ALambdaS125S0201000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0201000_36(Context context, int i, FoldGroupBoxSessionInteract foldGroupBoxSessionInteract, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = context;
        this.i2 = i;
        this.l1 = foldGroupBoxSessionInteract;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0201000_36(Conversation conversation, int i, FoldGroupBox foldGroupBox, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = conversation;
        this.i2 = i;
        this.l1 = foldGroupBox;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS125S0201000_36(List list, List<? extends IMContact> list2, int i, SearchHeadListViewV2 searchHeadListViewV2) {
        super(0);
        this.$t = searchHeadListViewV2;
        this.l0 = list;
        this.i2 = list2;
        this.l1 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        ((BaseSessionViewHolder) aLambdaS125S0201000_36.l1).j2((InterfaceC1857730yKm) aLambdaS125S0201000_36.l0, aLambdaS125S0201000_36.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        ((BaseSessionViewHolder) aLambdaS125S0201000_36.l1).m2((InterfaceC1857730yKm) aLambdaS125S0201000_36.l0, aLambdaS125S0201000_36.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
        Conversation conversation = (Conversation) aLambdaS125S0201000_36.l0;
        int i = aLambdaS125S0201000_36.i2;
        FoldGroupBoxSessionInteract foldGroupBoxSessionInteract = new FoldGroupBoxSessionInteract((FoldGroupBox) aLambdaS125S0201000_36.l1, null);
        c1859830yOALJIIIIZZ.getClass();
        C1859830yOA.LJIIJJI(conversation, i, foldGroupBoxSessionInteract);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        C1859740yO1 c1859740yO1 = NotDisplayConfirmBottomSheetDialog.Companion;
        final Context context = (Context) aLambdaS125S0201000_36.l0;
        final int i = aLambdaS125S0201000_36.i2;
        final FoldGroupBoxSessionInteract foldGroupBoxSessionInteract = (FoldGroupBoxSessionInteract) aLambdaS125S0201000_36.l1;
        C06S0 c06s0 = new C06S0() { // from class: X.0yNx
            @Override // X.C06S0
            public final void LIZIZ(NotDisplayConfirmBottomSheetDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismiss();
            }

            @Override // X.C06S0
            public final void LIZ(NotDisplayConfirmBottomSheetDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append(":actionType hit long_click,and click for:5");
                C1858930yMi.LIZIZ(StringBuilderCache.release(sb));
                foldGroupBoxSessionInteract.LJIJJLI(context, false);
                dialog.dismiss();
            }
        };
        c1859740yO1.getClass();
        C1859740yO1.LIZ(context, c06s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        if (((FeedShareDisplayDelegate) aLambdaS125S0201000_36.l1).f.invoke().booleanValue()) {
            ((FeedShareDisplayDelegate) aLambdaS125S0201000_36.l1).LIZLLL(aLambdaS125S0201000_36.i2, false, Boolean.FALSE, null);
        } else {
            ((FeedShareDisplayDelegate) aLambdaS125S0201000_36.l1).LIZLLL(aLambdaS125S0201000_36.i2, false, null, null);
        }
        Function0 function0 = (Function0) aLambdaS125S0201000_36.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        if (((FeedShareDisplayDelegate) aLambdaS125S0201000_36.l1).f.invoke().booleanValue()) {
            ((FeedShareDisplayDelegate) aLambdaS125S0201000_36.l1).LIZLLL(aLambdaS125S0201000_36.i2, false, Boolean.FALSE, null);
        } else {
            ((FeedShareDisplayDelegate) aLambdaS125S0201000_36.l1).LIZLLL(aLambdaS125S0201000_36.i2, false, null, null);
        }
        Function0 function0 = (Function0) aLambdaS125S0201000_36.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        if (!C1862280yS7.LJFF) {
            NewRipsSessionViewHolder newRipsSessionViewHolder = (NewRipsSessionViewHolder) aLambdaS125S0201000_36.l1;
            String id = ((C1857660yKf) ((InterfaceC1857730yKm) aLambdaS125S0201000_36.l0)).getId();
            int i = aLambdaS125S0201000_36.i2;
            C1857660yKf c1857660yKf = (C1857660yKf) ((InterfaceC1857730yKm) aLambdaS125S0201000_36.l0);
            int i2 = NewRipsSessionViewHolder.Z;
            c1857660yKf.getClass();
            newRipsSessionViewHolder.getClass();
            if (!C1862280yS7.LJFF) {
                NewRipsSessionViewHolder.G2(newRipsSessionViewHolder, id, i, c1857660yKf);
            } else {
                newRipsSessionViewHolder.U2();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        int size;
        SearchHeadListViewV2 searchHeadListViewV2;
        RecyclerView recyclerView;
        List list = (List) aLambdaS125S0201000_36.l0;
        int size2 = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size > aLambdaS125S0201000_36.i2 && (recyclerView = (searchHeadListViewV2 = (SearchHeadListViewV2) aLambdaS125S0201000_36.l1).b) != null) {
            if (!searchHeadListViewV2.i) {
                List list2 = (List) aLambdaS125S0201000_36.l0;
                if (list2 != null) {
                    size2 = list2.size();
                }
                size2--;
            }
            recyclerView.scrollToPosition(size2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        RelationFilterParams relationFilterParams = new RelationFilterParams(1, false);
        relationFilterParams.LJFF = false;
        relationFilterParams.LJI = true;
        relationFilterParams.LJII = true;
        relationFilterParams.LIZJ = true;
        relationFilterParams.LJJI = true;
        final Function1 function1 = (Function1) aLambdaS125S0201000_36.l1;
        final int i = aLambdaS125S0201000_36.i2;
        final Function1 function12 = (Function1) aLambdaS125S0201000_36.l0;
        SimpleRecommendIMContact.LIZIZ("FeedImShareRelationModel-querySharePanel", relationFilterParams, new IImContactService.ILoadCallback() { // from class: X.0y05
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                function12.invoke(t2);
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                Function1<List<FastShareTarget>, Unit> function13 = function1;
                List listTake = CollectionsKt___CollectionsKt.take(list, i);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
                Iterator it = listTake.iterator();
                while (it.hasNext()) {
                    arrayList.add(C1846160y27.LIZ((IMContact) it.next()));
                }
                function13.invoke(arrayList);
            }
        }, i, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        RelationFilterParams relationFilterParams = new RelationFilterParams(1, false);
        relationFilterParams.LJFF = false;
        relationFilterParams.LJI = true;
        relationFilterParams.LJII = true;
        relationFilterParams.LIZJ = true;
        relationFilterParams.LJJI = true;
        final Function1 function1 = (Function1) aLambdaS125S0201000_36.l1;
        final int i = aLambdaS125S0201000_36.i2;
        final Function1 function12 = (Function1) aLambdaS125S0201000_36.l0;
        SimpleRecommendIMContact.LIZIZ("FeedImShareRelationModel-querySharePanel", relationFilterParams, new IImContactService.ILoadCallback() { // from class: X.0y06
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                function12.invoke(t2);
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                Function1<List<FastShareTarget>, Unit> function13 = function1;
                List listTake = CollectionsKt___CollectionsKt.take(list, i);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
                Iterator it = listTake.iterator();
                while (it.hasNext()) {
                    arrayList.add(C1846160y27.LIZ((IMContact) it.next()));
                }
                function13.invoke(arrayList);
            }
        }, i, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        BaseCellModel.IClickAction action;
        BaseCellModel.ABSItemObserver observer = ((BusinessSessionInteract) aLambdaS125S0201000_36.l1).h.getObserver();
        if (observer != null && (action = observer.getAction()) != null) {
            action.onClickAction(new BaseCellModel.ClickActionModel(((View) aLambdaS125S0201000_36.l0).getContext(), Integer.valueOf(aLambdaS125S0201000_36.i2), 60), 5);
        }
        ((BusinessSessionInteract) aLambdaS125S0201000_36.l1).LJIJJLI("chat_delete_click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS125S0201000_36.i2);
        sb.append(":actionType hit long_click,and click for:5");
        C1858930yMi.LIZIZ(StringBuilderCache.release(sb));
        StrangerBoxSessionInteract strangerBoxSessionInteract = (StrangerBoxSessionInteract) aLambdaS125S0201000_36.l1;
        Context context = (Context) aLambdaS125S0201000_36.l0;
        strangerBoxSessionInteract.getClass();
        C1754740vef c1754740vef = C1754740vef.LIZ;
        ALambdaS67S0010000_36 aLambdaS67S0010000_36 = new ALambdaS67S0010000_36(false, 3);
        c1754740vef.getClass();
        C1754740vef.LIZLLL(context, null, null, 2, aLambdaS67S0010000_36);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS125S0201000_36 aLambdaS125S0201000_36) {
        Conversation conversation = ((FoldGroupBox) aLambdaS125S0201000_36.l1).LIZ;
        if (conversation != null) {
            Message lastMessage = conversation.getLastMessage();
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(lastMessage, true);
            if (baseContentLJLIL == null) {
                IMLog.LIZIZ("Api", "baseContent == null");
                if (IMClearMsgExp.LIZ()) {
                    NoticeSessionUtilsKt.runOnMain(FoldGroupBoxSessionInteract.s, new ALambdaS125S0201000_36((Conversation) aLambdaS125S0201000_36.l0, aLambdaS125S0201000_36.i2, (FoldGroupBox) aLambdaS125S0201000_36.l1, 6));
                }
            } else {
                final String strLJ = C1747030vSE.LJ(lastMessage, baseContentLJLIL, false, false, false);
                if (strLJ == null) {
                    strLJ = "";
                }
                String strLJIJ = ConversationExtKt.LJIJ(conversation);
                if (TextUtils.isEmpty(strLJIJ)) {
                    strLJIJ = lastMessage.getSecSender();
                }
                long jLJ = C1754620veT.LJ(conversation.getConversationId());
                if (!IMUserRepository.LJJII(String.valueOf(jLJ), strLJIJ)) {
                    C0FF8 c0ff8 = new C0FF8();
                    String strValueOf = String.valueOf(jLJ);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LIZ = strValueOf;
                    userRequestParam.LIZIZ = strLJIJ;
                    c0ff8.LIZ.LJ = "FoldGroupBoxSessionInteract";
                    c0ff8.LIZIZ(UserRequestParam.Scene.NET);
                    UserRequestParam userRequestParam2 = c0ff8.LIZ;
                    final Conversation conversation2 = (Conversation) aLambdaS125S0201000_36.l0;
                    final int i = aLambdaS125S0201000_36.i2;
                    final FoldGroupBox foldGroupBox = (FoldGroupBox) aLambdaS125S0201000_36.l1;
                    IMUserRepository.LJIILJJIL(userRequestParam2, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.FoldGroupBoxSessionInteract$Companion$updateSessionData$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(IMUser iMUser) {
                            NoticeSessionUtilsKt.runOnMain(FoldGroupBoxSessionInteract.s, new ALambdaS37S1201000_36(conversation2, i, foldGroupBox, strLJ, 0));
                            return Unit.INSTANCE;
                        }
                    });
                }
                NoticeSessionUtilsKt.runOnMain(FoldGroupBoxSessionInteract.s, new ALambdaS37S1201000_36((Conversation) aLambdaS125S0201000_36.l0, aLambdaS125S0201000_36.i2, (FoldGroupBox) aLambdaS125S0201000_36.l1, strLJ, 1));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS125S0201000_36 aLambdaS125S0201000_36) throws Throwable {
        RecyclerView.ViewHolder groupChatViewHolder;
        Integer numValueOf;
        ViewGroup viewGroup;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue;
        Integer num;
        RipsSessionListAdapter ripsSessionListAdapter = (RipsSessionListAdapter) aLambdaS125S0201000_36.l1;
        ViewGroup viewGroup2 = (ViewGroup) aLambdaS125S0201000_36.l0;
        int i = aLambdaS125S0201000_36.i2;
        ripsSessionListAdapter.getClass();
        long jNanoTime = System.nanoTime();
        int i2 = R.layout.__res_0x7f0d1a48;
        Integer numValueOf2 = null;
        if (i == 51) {
            if (!ripsSessionListAdapter.P.isEmpty()) {
                IMLog iMLog = IMLog.LIZ;
                groupChatViewHolder = ripsSessionListAdapter.P.removeFirst();
            } else {
                IMLog iMLog2 = IMLog.LIZ;
                if (IMMessageTabBigFontOpt.LIZ()) {
                    i2 = R.layout.__res_0x7f0d1a46;
                } else if (!IMMsgTabUIOptExp.LIZ()) {
                    i2 = R.layout.__res_0x7f0d1a47;
                }
                View viewLLLLZLL = ripsSessionListAdapter.LLLLZLL(i2, viewGroup2);
                long jNanoTime2 = System.nanoTime();
                NewRipsSessionViewHolder newRipsSessionViewHolder = new NewRipsSessionViewHolder(viewLLLLZLL, ripsSessionListAdapter.F, ripsSessionListAdapter.G);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ImLog_Perf create holder cost = ");
                sb.append((System.nanoTime() - jNanoTime2) / 100000);
                IMLog.LIZ(StringBuilderCache.release(sb));
                groupChatViewHolder = newRipsSessionViewHolder;
                if (!C0ISB.LIZIZ.LJ()) {
                    groupChatViewHolder = newRipsSessionViewHolder;
                    if (!EnableIMLiveShowLogRefactor.LIZ()) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        RecyclerView recyclerView = ripsSessionListAdapter.E;
                        if (recyclerView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            recyclerView = null;
                        }
                        PageFinder pageFinderVia = PageFinder.via((View) recyclerView);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        newRipsSessionViewHolder.z2(btmSDK.createReportParams("", pageFinderVia));
                        groupChatViewHolder = newRipsSessionViewHolder;
                    }
                }
            }
        } else if (i == 0) {
            final View viewLLLLZLL2 = ripsSessionListAdapter.LLLLZLL(R.layout.__res_0x7f0d1a45, viewGroup2);
            final String str = ripsSessionListAdapter.F;
            final String str2 = ripsSessionListAdapter.G;
            groupChatViewHolder = new IMSessionViewHolder(viewLLLLZLL2, str, str2) { // from class: X.0yKo
                public final ImageView H;
                public final C1704930uMK I;

                static {
                    UnitUtils.dp2px(2.0d);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
                public final void i2(InterfaceC1857730yKm sessionState) {
                    Intrinsics.checkNotNullParameter(sessionState, "sessionState");
                    AvatarImageView avatarImageView = this.g;
                    AppImageUri avatar = sessionState.getAvatar();
                    String title = sessionState.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    ImFrescoHelper.LJIIL(avatarImageView, avatar, title, R.drawable.im_ic_img_signin_defaultavatar);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.IMSessionViewHolder
                public final void J2(AvatarImageView avatarView) {
                    Intrinsics.checkNotNullParameter(avatarView, "avatarView");
                    RoundingParams roundingParams = avatarView.getHierarchy().getRoundingParams();
                    if (roundingParams != null) {
                        roundingParams.setBorderWidth(0.5f);
                    }
                    RoundingParams roundingParams2 = avatarView.getHierarchy().getRoundingParams();
                    if (roundingParams2 != null) {
                        roundingParams2.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(avatarView.getContext(), R.color.__res_0x7f0600f2));
                    }
                    C1749930vWu.LIZ(avatarView, false);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.IMSessionViewHolder, X.AbstractC1860710yPa, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
                public final void h2(InterfaceC1857730yKm sessionState, int i3) {
                    C1857620yKb c1857620yKb;
                    Intrinsics.checkNotNullParameter(sessionState, "sessionState");
                    super.h2(sessionState, i3);
                    String strLJIL = null;
                    if ((sessionState instanceof C1857620yKb) && (c1857620yKb = (C1857620yKb) sessionState) != null) {
                        if (c1857620yKb.LJIIZILJ() != null) {
                            this.I.LIZJ(c1857620yKb.LJIIZILJ());
                        } else {
                            this.I.setVisibility(8);
                        }
                        ImageView imageView = this.H;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                            if (this.w.getVisibility() != 0) {
                                if (c1857620yKb.LJIJI()) {
                                    this.H.setImageResource(R.drawable.im_common_feed_enterprise_verify_blue_icon);
                                    this.H.setVisibility(0);
                                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1857620yKb.getId());
                                    if (conversationLJII != null) {
                                        strLJIL = ConversationExtKt.LJIL(conversationLJII);
                                    }
                                    C1709920uUN.LIZIZ(strLJIL, "blue_v");
                                    return;
                                }
                                if (!c1857620yKb.LJIJJ()) {
                                    return;
                                }
                                this.H.setImageResource(R.drawable.im_ic_verifiy);
                                this.H.setVisibility(0);
                                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(c1857620yKb.getId());
                                if (conversationLJII2 != null) {
                                    strLJIL = ConversationExtKt.LJIL(conversationLJII2);
                                }
                                C1709920uUN.LIZIZ(strLJIL, "yellow_v");
                            }
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewLLLLZLL2, str, str2);
                    Intrinsics.checkNotNullParameter(viewLLLLZLL2, "itemView");
                    this.H = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLLLZLL2, R.id._30t_res_0x7f0ac296);
                    this.I = new C1704930uMK((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLLLZLL2, R.id.lbw));
                    Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLLLZLL2, R.id.lbt), "findViewById(...)");
                    Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLLLZLL2, R.id.weo), "findViewById(...)");
                }
            };
        } else if (i == 57) {
            if (IMMessageTabBigFontOpt.LIZ()) {
                i2 = R.layout.__res_0x7f0d1a46;
            } else if (!IMMsgTabUIOptExp.LIZ()) {
                i2 = R.layout.__res_0x7f0d1a47;
            }
            groupChatViewHolder = new FormatSessionViewHolder(ripsSessionListAdapter.LLLLZLL(i2, viewGroup2), ripsSessionListAdapter.F, ripsSessionListAdapter.G);
        } else if (i != 20 && i != 50) {
            if (i == 27) {
                groupChatViewHolder = new InteractiveNoticeViewHolder(ripsSessionListAdapter.LLLLZLL(C1857950yL8.LIZ(), viewGroup2), ripsSessionListAdapter.F, ripsSessionListAdapter.G);
            } else if (i != 2000 && i != 49 && i != 1000 && i != 23 && i != 2 && i != 32 && i != -1 && i != 44 && i != 45 && i != 33 && i != 58) {
                if (i == 42) {
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup2.getContext()), R.layout.__res_0x7f0d1a37, viewGroup2, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    final ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsSessionListAdapter, 579);
                    groupChatViewHolder = new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, aLambdaS867S0100000_36) { // from class: X.04mv
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(aLambdaS867S0100000_36, 4637));
                        }
                    };
                } else if (i == 52) {
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup2.getContext()), R.layout.__res_0x7f0d1a38, viewGroup2, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    final String str3 = ripsSessionListAdapter.F;
                    final String str4 = ripsSessionListAdapter.G;
                    groupChatViewHolder = new BaseSessionViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, str3, str4) { // from class: X.0yNf
                        public final View s;

                        /* renamed from: t, reason: collision with root package name */
                        public final RemoteImageView f3834t;
                        public final View u;

                        @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
                        public final void i2(InterfaceC1857730yKm sessionState) {
                            Intrinsics.checkNotNullParameter(sessionState, "sessionState");
                            ImFrescoHelper.LJJIIZ(this.f3834t, sessionState.getAvatar(), "GeneralNoticeMigrationViewHolder");
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
                        public final void h2(InterfaceC1857730yKm sessionState, int i3) {
                            View view;
                            Intrinsics.checkNotNullParameter(sessionState, "sessionState");
                            super.h2(sessionState, i3);
                            View view2 = this.u;
                            if (view2 != null) {
                                view2.setVisibility(0);
                            }
                            boolean z = C1858890yMe.LIZ;
                            if (C1858890yMe.LIZ && (view = this.u) != null) {
                                view.setVisibility(8);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, str3, str4);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                            View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.iv_close);
                            AhaUtil.Companion.getClass();
                            Intrinsics.checkNotNull(view);
                            float f = 6;
                            int i3 = -((int) DuxUnitExtensionKt.LJFF(f));
                            int i4 = -((int) DuxUnitExtensionKt.LJFF(f));
                            int iLJFF = (int) DuxUnitExtensionKt.LJFF(f);
                            int iLJFF2 = (int) DuxUnitExtensionKt.LJFF(f);
                            Intrinsics.checkNotNullParameter(view, "view");
                            UIUtils.expandClickRegion(view, i3, i4, iLJFF, iLJFF2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, 712));
                            this.s = view;
                            this.f3834t = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.mly);
                            if (C1720520ulT.LIZJ) {
                                C1511405p7.LIZ(R.drawable.im_bg_high_priority_cell_ripple_new_v1, this.k);
                            } else {
                                C1511405p7.LIZ(R.drawable.im_bg_high_priority_cell_ripple, this.k);
                            }
                            this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.divider);
                        }
                    };
                } else if (i == 10102) {
                    final View view = new View(viewGroup2.getContext());
                    DefaultMessageTabFlavorService.LJIJI().LJ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RecyclerView.LayoutParams(-1, 1));
                    groupChatViewHolder = new RecyclerView.ViewHolder(view) { // from class: X.0yQR
                    };
                } else if (i == 10104) {
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup2.getContext()), R.layout.__res_0x7f0d1a35, viewGroup2, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    final ALambdaS867S0100000_36 aLambdaS867S0100000_362 = new ALambdaS867S0100000_36(ripsSessionListAdapter, 580);
                    groupChatViewHolder = new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, aLambdaS867S0100000_362) { // from class: X.04ms
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "itemView");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id._0ou_res_0x7f0aadba);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.dx2);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.05IE
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        ViewEventTracker.onViewClick(view2);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view2);
                                        } else {
                                            OperateMonitor.onClick(view2, C05IE.class.getName());
                                            LIZ(this, view2);
                                        }
                                    }

                                    public static void LIZ(C05IE c05ie, View view2) {
                                        String simpleName;
                                        c05ie.getClass();
                                        C1726060uuP.LIZIZ("https://leads.oceanengine.com/mobile/cs-intention-desc?hide_nav_bar=1&should_full_screen=1&disableBounces=1", "high_intention_recommend_rules");
                                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                        c1849320y7D.LJJIFFI("tab_name", "highly_prospective_client");
                                        c1849320y7D.LJJIFFI("status_version", "企业版");
                                        c1849320y7D.LJJIFFI("click_type", "open_introduce");
                                        C1866710yZG.LJFF("click_recommend_message_module", c1849320y7D.builder());
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append(System.currentTimeMillis());
                                                sb2.append(",2,");
                                                sb2.append(c05ie.toString());
                                                sb2.append(',');
                                                if (view2 == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view2.getClass().getSimpleName();
                                                }
                                                sb2.append(simpleName);
                                                sb2.append(',');
                                                sb2.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb2.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.vie.RecommendDataTitleViewHolder$1", "com_ss_android_ugc_aweme_im_sdk_module_session_viewholder_RecommendDataTitleViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(aLambdaS867S0100000_362, 4638));
                            }
                        }
                    };
                } else if (i == 10105) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup2.getContext()), R.layout.__res_0x7f0d1a36, viewGroup2, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                    groupChatViewHolder = new C0FX1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, new ALambdaS920S0100000_36(ripsSessionListAdapter, 284));
                } else if (i == 10106) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup2.getContext()), R.layout.__res_0x7f0d1a3d, viewGroup2, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                    groupChatViewHolder = new C1243704n2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, new ALambdaS867S0100000_36(ripsSessionListAdapter, 581));
                } else if (i == 10107) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup2.getContext()), R.layout.__res_0x7f0d191a, viewGroup2, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                    groupChatViewHolder = new C783600Uhn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("bad type in onCreateBasicViewHolder ");
                    sb2.append(i);
                    throw new RuntimeException(StringBuilderCache.release(sb2));
                }
            } else {
                final View viewLLLLZLL3 = ripsSessionListAdapter.LLLLZLL(R.layout.__res_0x7f0d1a42, viewGroup2);
                final String str5 = ripsSessionListAdapter.F;
                final String str6 = ripsSessionListAdapter.G;
                groupChatViewHolder = new AbstractC1860710yPa(viewLLLLZLL3, str5, str6) { // from class: X.0yPb
                    public final ViewStub A;
                    public final ViewStub w;
                    public DmtTextView x;
                    public final C1859450yNY y;
                    public ImImageView z;

                    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
                    public final void i2(InterfaceC1857730yKm sessionState) {
                        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
                        ImFrescoHelper.LJJIIZ(this.g, sessionState.getAvatar(), "GeneralNoticeViewHolder");
                    }

                    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
                    public final void D2(InterfaceC1857730yKm interfaceC1857730yKm) {
                        ViewStub viewStub;
                        if (interfaceC1857730yKm.getType() != 2000) {
                            return;
                        }
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                        if (this.z == null && (viewStub = this.A) != null && viewStub.getParent() != null) {
                            View viewInflate = this.A.inflate();
                            if (!(viewInflate instanceof ImImageView)) {
                                return;
                            } else {
                                this.z = (ImImageView) viewInflate;
                            }
                        }
                        UnreadState unreadStateLIZIZ = interfaceC1857730yKm.LIZIZ();
                        if (unreadStateLIZIZ != null && unreadStateLIZIZ.LIZLLL() > 0) {
                            ImImageView imImageView = this.z;
                            if (imImageView != null) {
                                imImageView.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        ImImageView imImageView2 = this.z;
                        if (imImageView2 == null) {
                            return;
                        }
                        imImageView2.setVisibility(0);
                    }

                    public final void F2(C1860780yPh c1860780yPh) {
                        String strLJ;
                        int iLIZIZ;
                        View viewInflate;
                        SessionStatusImageView sessionStatusImageView;
                        String strLJ2;
                        View viewInflate2;
                        TextView textView;
                        String strLIZ = null;
                        if (c1860780yPh != null) {
                            strLJ = c1860780yPh.LJ();
                        } else {
                            strLJ = null;
                        }
                        if (!TextUtils.isEmpty(strLJ)) {
                            C1859450yNY c1859450yNY = this.y;
                            if (c1859450yNY.LJFF == null) {
                                ViewStub viewStub = c1859450yNY.LIZJ;
                                if (viewStub != null) {
                                    viewInflate2 = viewStub.inflate();
                                } else {
                                    viewInflate2 = null;
                                }
                                if (viewInflate2 instanceof TextView) {
                                    textView = (TextView) viewInflate2;
                                } else {
                                    textView = null;
                                }
                                c1859450yNY.LJFF = textView;
                            }
                            TextView textView2 = this.y.LJFF;
                            if (textView2 != null) {
                                if (c1860780yPh != null) {
                                    strLJ2 = c1860780yPh.LJ();
                                } else {
                                    strLJ2 = null;
                                }
                                textView2.setText(strLJ2);
                            }
                            TextView textView3 = this.y.LJFF;
                            if (textView3 != null) {
                                textView3.setVisibility(0);
                            }
                        } else {
                            TextView textView4 = this.y.LJFF;
                            if (textView4 != null) {
                                textView4.setVisibility(8);
                            }
                        }
                        if (c1860780yPh != null && (iLIZIZ = c1860780yPh.LIZIZ()) != 0) {
                            C1859450yNY c1859450yNY2 = this.y;
                            if (c1859450yNY2.LIZLLL == null) {
                                ViewStub viewStub2 = c1859450yNY2.LIZIZ;
                                if (viewStub2 != null) {
                                    viewInflate = viewStub2.inflate();
                                } else {
                                    viewInflate = null;
                                }
                                if (viewInflate instanceof SessionStatusImageView) {
                                    sessionStatusImageView = (SessionStatusImageView) viewInflate;
                                } else {
                                    sessionStatusImageView = null;
                                }
                                c1859450yNY2.LIZLLL = sessionStatusImageView;
                            }
                            SessionStatusImageView sessionStatusImageView2 = this.y.LIZLLL;
                            if (sessionStatusImageView2 != null) {
                                sessionStatusImageView2.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), iLIZIZ));
                            }
                            SessionStatusImageView sessionStatusImageView3 = this.y.LIZLLL;
                            if (c1860780yPh != null) {
                                strLIZ = c1860780yPh.LIZ();
                            }
                            C1474605jB.LIZIZ(sessionStatusImageView3, strLIZ);
                            SessionStatusImageView sessionStatusImageView4 = this.y.LIZLLL;
                            if (sessionStatusImageView4 != null) {
                                sessionStatusImageView4.setVisibility(0);
                            }
                        } else {
                            SessionStatusImageView sessionStatusImageView5 = this.y.LIZLLL;
                            if (sessionStatusImageView5 != null) {
                                sessionStatusImageView5.setVisibility(8);
                            }
                        }
                        CirclePieChartView circlePieChartView = this.y.LJ;
                        if (circlePieChartView != null) {
                            circlePieChartView.setVisibility(8);
                        }
                    }

                    @Override // X.AbstractC1860710yPa, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
                    public final void h2(InterfaceC1857730yKm sessionState, int i3) {
                        ViewStub viewStub;
                        C1857700yKj c1857700yKj;
                        C1857690yKi c1857690yKi;
                        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
                        super.h2(sessionState, i3);
                        String strLJII = null;
                        if ((sessionState instanceof C1857690yKi) && (c1857690yKi = (C1857690yKi) sessionState) != null) {
                            strLJII = c1857690yKi.LJIIIIZZ();
                        }
                        if ((sessionState instanceof C1857700yKj) && (c1857700yKj = (C1857700yKj) sessionState) != null) {
                            strLJII = c1857700yKj.LJII();
                            F2(c1857700yKj.LJIIIIZZ());
                        }
                        D2(sessionState);
                        if (!TextUtils.isEmpty(strLJII)) {
                            if (this.x == null && (viewStub = this.w) != null && viewStub.getParent() != null) {
                                View viewInflate = this.w.inflate();
                                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                                if (viewInflate instanceof DmtTextView) {
                                    this.x = (DmtTextView) viewInflate;
                                }
                            }
                            DmtTextView dmtTextView = this.x;
                            if (dmtTextView != null) {
                                dmtTextView.setText(strLJII);
                            }
                            DmtTextView dmtTextView2 = this.x;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        DmtTextView dmtTextView3 = this.x;
                        if (dmtTextView3 == null) {
                            return;
                        }
                        dmtTextView3.setVisibility(8);
                    }

                    @Override // X.AbstractC1860710yPa, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
                    public final void o2(InterfaceC1857730yKm sessionState, int i3, List<? extends AbstractC1860840yPn> payloads) {
                        C1857700yKj c1857700yKj;
                        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.o2(sessionState, i3, payloads);
                        if (payloads.contains(C1861170yQK.LIZ)) {
                            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with service's readState");
                            if ((sessionState instanceof C1857700yKj) && (c1857700yKj = (C1857700yKj) sessionState) != null) {
                                F2(c1857700yKj.LJIIIIZZ());
                            }
                        }
                        if (payloads.contains(C1861230yQQ.LIZ)) {
                            D2(sessionState);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewLLLLZLL3, str5, str6);
                        Intrinsics.checkNotNullParameter(viewLLLLZLL3, "itemView");
                        this.w = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLLLZLL3, R.id.k_9_res_0x7f0a4c62);
                        C1859450yNY c1859450yNY = new C1859450yNY();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lbu);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                            c1859450yNY.LIZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_8_res_0x7f0a4c61);
                            c1859450yNY.LIZIZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_a);
                            c1859450yNY.LIZJ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k___res_0x7f0a4c66);
                        }
                        this.y = c1859450yNY;
                        this.A = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLLLZLL3, R.id.k_7_res_0x7f0a4c60);
                    }
                };
            }
        } else {
            groupChatViewHolder = new GroupChatViewHolder(ripsSessionListAdapter.LLLLZLL(R.layout.__res_0x7f0d1a45, viewGroup2), ripsSessionListAdapter.F, ripsSessionListAdapter.G);
        }
        long jNanoTime3 = System.nanoTime();
        MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
        SessionListLogicApi sessionListLogicApiLLLLZLLIL = ripsSessionListAdapter.LLLLZLLIL();
        if (sessionListLogicApiLLLLZLLIL != null) {
            numValueOf = Integer.valueOf(sessionListLogicApiLLLLZLLIL.getTag());
        } else {
            numValueOf = null;
        }
        if (MessageListPerfMonitor.LJFF(numValueOf)) {
            Object tag = groupChatViewHolder.itemView.getTag(R.id.le9);
            if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            C1754220vdp c1754220vdp = new C1754220vdp(groupChatViewHolder.hashCode(), (((int) (jNanoTime3 - jNanoTime)) / 1000) / 1000, iIntValue);
            SessionListLogicApi sessionListLogicApiLLLLZLLIL2 = ripsSessionListAdapter.LLLLZLLIL();
            if (sessionListLogicApiLLLLZLLIL2 != null) {
                numValueOf2 = Integer.valueOf(sessionListLogicApiLLLLZLLIL2.getTag());
            }
            MessageListPerfMonitor.LJIIIIZZ(c1754220vdp, numValueOf2);
        }
        if (((Boolean) ripsSessionListAdapter.Q.getValue()).booleanValue()) {
            DmtTextView dmtTextView = new DmtTextView(groupChatViewHolder.itemView.getContext());
            dmtTextView.setId(R.id.lbr);
            SceneContextHookUtil.setViewInvokePoint(dmtTextView, "com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter.addDebugView()");
            dmtTextView.setTextColor(-65536);
            dmtTextView.setTextSize(12.0f);
            View view2 = groupChatViewHolder.itemView;
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    marginLayoutParams = layoutParams;
                } else if (viewGroup instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams2.addRule(15);
                    marginLayoutParams = layoutParams2;
                } else if (viewGroup instanceof ConstraintLayout) {
                    ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
                    layoutParams3.topToTop = 0;
                    layoutParams3.bottomToBottom = 0;
                    layoutParams3.verticalBias = 0.5f;
                    marginLayoutParams = layoutParams3;
                } else if (viewGroup instanceof LinearLayout) {
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams4.gravity = 16;
                    marginLayoutParams = layoutParams4;
                } else {
                    marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams);
                viewGroup.addView(dmtTextView);
                dmtTextView.setTag(R.id.lep, Long.valueOf(jNanoTime3 - jNanoTime));
            }
        }
        return groupChatViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0201000_36(BaseSessionViewHolder baseSessionViewHolder, InterfaceC1857730yKm interfaceC1857730yKm, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = baseSessionViewHolder;
        this.l0 = interfaceC1857730yKm;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS125S0201000_36(FeedShareDisplayDelegate feedShareDisplayDelegate, FeedShareDisplayDelegate feedShareDisplayDelegate2, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = feedShareDisplayDelegate;
        this.i2 = feedShareDisplayDelegate2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0201000_36(RipsSessionListAdapter ripsSessionListAdapter, ViewGroup viewGroup, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = ripsSessionListAdapter;
        this.l0 = viewGroup;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0201000_36(FoldGroupBox foldGroupBox, Conversation conversation, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = foldGroupBox;
        this.l0 = conversation;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0201000_36(BusinessSessionInteract businessSessionInteract, View view, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = businessSessionInteract;
        this.l0 = view;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0201000_36(NewRipsSessionViewHolder newRipsSessionViewHolder, InterfaceC1857730yKm interfaceC1857730yKm, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = newRipsSessionViewHolder;
        this.l0 = interfaceC1857730yKm;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0201000_36(int i, StrangerBoxSessionInteract strangerBoxSessionInteract, Context context, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = strangerBoxSessionInteract;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS125S0201000_36(int i, int i2, Function1<? super List<FastShareTarget>, Unit> function1, Function1<? super Throwable, Unit> function12) {
        super(0);
        this.$t = function12;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = function1;
    }
}
