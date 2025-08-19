package kotlin.jvm.internal;

import X.AbstractC578430Mfe;
import X.AbstractViewOnClickListenerC1702500uIP;
import X.C05I4;
import X.C0LKR;
import X.C0M32;
import X.C1702440uIJ;
import X.C1708400uRv;
import X.C1710570uVQ;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20456814uR;
import X.C575280MaZ;
import X.C581700Mkv;
import X.InterfaceC1710680uVb;
import X.InterfaceC1710700uVd;
import X.InterfaceC1734540v85;
import X.InterfaceC1734660v8H;
import X.InterfaceC1857730yKm;
import X.InterfaceC581890MlE;
import Y.AConsumerS121S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.aweme.im.platform.host.business.creativetools.ImMessageHandleHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ImMsgIndexEvent;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtension;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutTrackManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellComposeAdapter;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEditSaveOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.FormatSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.setting.IMCellBindSettings;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS123S0201000_34 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0201000_34(int i, ViewGroup viewGroup, CellComposeAdapter cellComposeAdapter, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l0 = viewGroup;
        this.l1 = cellComposeAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS123S0201000_34(int i, int i2, CellAdapterController cellAdapterController, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = cellAdapterController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0201000_34(int i, RipsSessionListAdapter ripsSessionListAdapter, ViewGroup viewGroup, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = ripsSessionListAdapter;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0201000_34(C1710570uVQ c1710570uVQ, CellInteract cellInteract, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c1710570uVQ;
        this.l0 = cellInteract;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0201000_34(ChatLinearLayoutTrackManager chatLinearLayoutTrackManager, View view, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = chatLinearLayoutTrackManager;
        this.l0 = view;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0201000_34(AbsContainerUI absContainerUI, InterfaceC581890MlE interfaceC581890MlE, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = absContainerUI;
        this.l0 = interfaceC581890MlE;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0201000_34(FormatSessionViewHolder formatSessionViewHolder, InterfaceC1857730yKm interfaceC1857730yKm, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = formatSessionViewHolder;
        this.l0 = interfaceC1857730yKm;
        this.i2 = i;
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
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        super/*androidx.recyclerview.widget.RecyclerView.LayoutManager*/.addView((View) aLambdaS123S0201000_34.l0, aLambdaS123S0201000_34.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        ((AbsContainerUI) aLambdaS123S0201000_34.l1).onBindState((InterfaceC581890MlE) aLambdaS123S0201000_34.l0, aLambdaS123S0201000_34.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        super/*androidx.recyclerview.widget.RecyclerView.LayoutManager*/.removeAndRecycleViewAt(aLambdaS123S0201000_34.i2, (RecyclerView.Recycler) aLambdaS123S0201000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        AbsCellUI absCellUI = (AbsCellUI) aLambdaS123S0201000_34.l1;
        C05I4 mState = absCellUI.getMState();
        Intrinsics.checkNotNull(mState);
        absCellUI.onBindState(mState, aLambdaS123S0201000_34.i2, (List) aLambdaS123S0201000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        IEmojiChoosePanel iEmojiChoosePanel = ((InputPanelUI) aLambdaS123S0201000_34.l1).emojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.landingToTargetTab(aLambdaS123S0201000_34.i2, (Function1) aLambdaS123S0201000_34.l0);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        AbsCellUI absCellUI = (AbsCellUI) aLambdaS123S0201000_34.l1;
        C05I4 mState = absCellUI.getMState();
        Intrinsics.checkNotNull(mState);
        absCellUI.onBeforeBind(mState, aLambdaS123S0201000_34.i2, (List) aLambdaS123S0201000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.BIND_CELL_STATE, new ALambdaS123S0201000_34((AbsCellUI) aLambdaS123S0201000_34.l1, aLambdaS123S0201000_34.i2, (int) aLambdaS123S0201000_34.l0, (List<? extends Object>) 10), new ALambdaS158S0101000_13((AbsCellUI) aLambdaS123S0201000_34.l1, aLambdaS123S0201000_34.i2, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        if (aLambdaS123S0201000_34.i2 != -1) {
            ((ChatLinearLayoutManager) ((CellAdapterController) aLambdaS123S0201000_34.l1).a.get(ChatLinearLayoutManager.class, null)).loadMoreNow(aLambdaS123S0201000_34.i2);
        }
        ((CellAdapterController) aLambdaS123S0201000_34.l1).l.LLLLL();
        ((CellAdapterController) aLambdaS123S0201000_34.l1).f10486m = false;
        Function0 function0 = (Function0) aLambdaS123S0201000_34.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        if (aLambdaS123S0201000_34.i2 != -1) {
            ((ChatLinearLayoutManager) ((CellAdapterController) aLambdaS123S0201000_34.l1).a.get(ChatLinearLayoutManager.class, null)).loadMoreNow(aLambdaS123S0201000_34.i2);
        }
        ((CellAdapterController) aLambdaS123S0201000_34.l1).l.LLLLL();
        ((CellAdapterController) aLambdaS123S0201000_34.l1).f10486m = false;
        Function0 function0 = (Function0) aLambdaS123S0201000_34.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        List<InterfaceC1710680uVb> list = ((C1710570uVQ) aLambdaS123S0201000_34.l1).f3698m;
        CellInteract cellInteract = (CellInteract) aLambdaS123S0201000_34.l0;
        int i = aLambdaS123S0201000_34.i2;
        Iterator<InterfaceC1710680uVb> it = list.iterator();
        while (it.hasNext()) {
            it.next().beforeBind(cellInteract, i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        List<InterfaceC1710680uVb> list = ((C1710570uVQ) aLambdaS123S0201000_34.l1).f3698m;
        CellInteract cellInteract = (CellInteract) aLambdaS123S0201000_34.l0;
        int i = aLambdaS123S0201000_34.i2;
        Iterator<InterfaceC1710680uVb> it = list.iterator();
        while (it.hasNext()) {
            it.next().bindState(cellInteract, i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create holder type ");
        sb.append(aLambdaS123S0201000_34.i2);
        IMLog.LIZIZ("yyyyyyyyyyyyy_", StringBuilderCache.release(sb));
        List<Long> list = ImDropMonitor.LIZ;
        return (RecyclerView.ViewHolder) ImDropMonitor.LJ(ActionType.TAB_CREATE_HOLDER, new ALambdaS125S0201000_36((RipsSessionListAdapter) aLambdaS123S0201000_34.l1, (ViewGroup) aLambdaS123S0201000_34.l0, aLambdaS123S0201000_34.i2, 4), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        PlatformAbility.LIZIZ.getBullet().LJIIL((RecyclerView) aLambdaS123S0201000_34.l0, aLambdaS123S0201000_34.i2, ((ChatListLogic) aLambdaS123S0201000_34.l1).getSessionInfo(), ((ChatListLogic) aLambdaS123S0201000_34.l1).getMMessageModel().LJIILIIL(), ((ChatListLogic) aLambdaS123S0201000_34.l1).getMAdapterController().LJIJI(AdapterController.TypeEnum.IN_MEMORY), ((ChatListLogic) aLambdaS123S0201000_34.l1).findFirstVisibleAndLastVisibleMsgIndex());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.BEFORE_BIND_CELL_STATE, new ALambdaS123S0201000_34((AbsCellUI) aLambdaS123S0201000_34.l1, aLambdaS123S0201000_34.i2, (int) aLambdaS123S0201000_34.l0, (List<? extends Object>) 8), new ALambdaS158S0101000_13((AbsCellUI) aLambdaS123S0201000_34.l1, aLambdaS123S0201000_34.i2, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((AbsContainerUI) aLambdaS123S0201000_34.l1).setInteract((InterfaceC581890MlE) aLambdaS123S0201000_34.l0);
        ((AbsContainerUI) aLambdaS123S0201000_34.l1).onBeforeBind((InterfaceC581890MlE) aLambdaS123S0201000_34.l0, aLambdaS123S0201000_34.i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position = ");
        sb.append(aLambdaS123S0201000_34.i2);
        sb.append(", time = ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        IMLog.LIZIZ("CellPerf/beforeBind", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        C1708400uRv c1708400uRv = (C1708400uRv) aLambdaS123S0201000_34.l1;
        ViewGroup parent = (ViewGroup) aLambdaS123S0201000_34.l0;
        int i = aLambdaS123S0201000_34.i2;
        c1708400uRv.getClass();
        Intrinsics.checkNotNullParameter(parent, "parent");
        AbstractC578430Mfe abstractC578430MfeLIZJ = C1702440uIJ.LIZ.LIZJ(i, 0);
        if ((abstractC578430MfeLIZJ instanceof AbstractC578430Mfe) && abstractC578430MfeLIZJ != null) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AbstractViewOnClickListenerC1702500uIP abstractViewOnClickListenerC1702500uIPLIZIZ = abstractC578430MfeLIZJ.LIZIZ(context, parent);
            if (abstractViewOnClickListenerC1702500uIPLIZIZ != null) {
                return abstractViewOnClickListenerC1702500uIPLIZIZ;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("my scene ");
        sb.append(0);
        sb.append(" don't find such processor => item = ");
        sb.append((Object) null);
        sb.append(", position = ");
        sb.append((Object) null);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        AbsCellUI absCellUI = (AbsCellUI) aLambdaS123S0201000_34.l1;
        C05I4 mState = absCellUI.getMState();
        Intrinsics.checkNotNull(mState);
        absCellUI.onAfterBind(mState, aLambdaS123S0201000_34.i2, (List) aLambdaS123S0201000_34.l0);
        AbsCellUI absCellUI2 = (AbsCellUI) aLambdaS123S0201000_34.l1;
        int i = absCellUI2.bindStateCount + 1;
        absCellUI2.bindStateCount = i;
        if (i > ((Number) IMCellBindSettings.LIZ.getValue()).intValue()) {
            AbsCellUI absCellUI3 = (AbsCellUI) aLambdaS123S0201000_34.l1;
            if (!absCellUI3.hasMobErrorCount) {
                absCellUI3.hasMobErrorCount = true;
                C1866710yZG.LJFF("im_refresh", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cell_bind_count", absCellUI3.getCellType())));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        CellInteract cellInteract = (CellInteract) aLambdaS123S0201000_34.l0;
        int i = aLambdaS123S0201000_34.i2;
        List payloads = (List) aLambdaS123S0201000_34.l1;
        cellInteract.getClass();
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (C1748690vUu.LIZIZ(payloads)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : payloads) {
                if (obj instanceof C581700Mkv) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C581700Mkv) it.next()).LIZ);
            }
            Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
            List<InterfaceC1710700uVd<?>> list = cellInteract.c;
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (set.contains(((InterfaceC1710700uVd) next).getStateReference().LIZ.getClass())) {
                    arrayList3.add(next);
                }
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                InterfaceC1710700uVd interfaceC1710700uVd = (InterfaceC1710700uVd) it3.next();
                List<Long> list2 = ImDropMonitor.LIZ;
                ImDropMonitor.LJFF(ActionType.BEFORE_BIND, new ALambdaS69S0301000_34(i, (int) interfaceC1710700uVd, (InterfaceC1710700uVd<?>) cellInteract, (BasicCellInteract) payloads, (List<Object>) 4), new ALambdaS178S0101000_34(interfaceC1710700uVd, (InterfaceC1710700uVd<?>) i, 5));
            }
        } else {
            Iterator it4 = ((ArrayList) cellInteract.c).iterator();
            while (it4.hasNext()) {
                InterfaceC1710700uVd interfaceC1710700uVd2 = (InterfaceC1710700uVd) it4.next();
                List<Long> list3 = ImDropMonitor.LIZ;
                ImDropMonitor.LJFF(ActionType.BEFORE_BIND, new ALambdaS69S0301000_34(i, (int) interfaceC1710700uVd2, (InterfaceC1710700uVd<?>) cellInteract, (BasicCellInteract) payloads, (List<Object>) 6), new ALambdaS178S0101000_34(interfaceC1710700uVd2, (InterfaceC1710700uVd<?>) i, 6));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPanelChange curPanelType = ");
        sb.append(((InputPanelUI) aLambdaS123S0201000_34.l1).curPanelType);
        sb.append(" panelType = ");
        sb.append(aLambdaS123S0201000_34.i2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((InputPanelUI) aLambdaS123S0201000_34.l1).setCurPanelType(aLambdaS123S0201000_34.i2);
        if (aLambdaS123S0201000_34.i2 == 2) {
            InterfaceC1734540v85 interfaceC1734540v85 = ((InputPanelUI) aLambdaS123S0201000_34.l1).multiTypeInputPanel;
            if (interfaceC1734540v85 != null) {
                interfaceC1734540v85.LJ();
            }
            if (!((InputPanelUI) aLambdaS123S0201000_34.l1).mSessionInfo.getFromHalfScreen()) {
                ((InputPanelUI) aLambdaS123S0201000_34.l1).notifyMultiPanelChange();
            }
        } else {
            InterfaceC1734540v85 interfaceC1734540v852 = ((InputPanelUI) aLambdaS123S0201000_34.l1).multiTypeInputPanel;
            if (interfaceC1734540v852 != null) {
                interfaceC1734540v852.onPanelClose();
            }
        }
        ((InputPanelUI) aLambdaS123S0201000_34.l1).setEmojiChoosePanel(aLambdaS123S0201000_34.i2);
        List<InterfaceC1734660v8H> list = ((InputPanelUI) aLambdaS123S0201000_34.l1).panelChangeListeners;
        int i = aLambdaS123S0201000_34.i2;
        View view = (View) aLambdaS123S0201000_34.l0;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC1734660v8H) it.next()).onPanelChange(i, view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        String entrance;
        ChatRoomEnterType chatRoomEnterType;
        List<Integer> list = C575280MaZ.LIZ;
        Message messageLIZJ = C575280MaZ.LIZJ((Aweme) aLambdaS123S0201000_34.l1, false);
        if (messageLIZJ == null) {
            IIMAwemeIdProvider iIMAwemeIdProvider = C0M32.LIZ;
            if (iIMAwemeIdProvider != null) {
                messageLIZJ = iIMAwemeIdProvider.LJIIL((Aweme) aLambdaS123S0201000_34.l1);
            } else {
                messageLIZJ = null;
            }
        }
        Aweme aweme = (Aweme) aLambdaS123S0201000_34.l1;
        if (aweme != null) {
            entrance = AwemeExtension.LIZ(aweme);
        } else {
            entrance = "";
        }
        if (messageLIZJ != null) {
            int i = aLambdaS123S0201000_34.i2;
            Activity activity = (Activity) aLambdaS123S0201000_34.l0;
            Aweme aweme2 = (Aweme) aLambdaS123S0201000_34.l1;
            if (i != 1) {
                if (i == 2) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(entrance, "entrance");
                    String strValueOf = String.valueOf(messageLIZJ.getMsgType());
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("enter_from", entrance);
                    c1849320y7D.LJJIFFI("msg_type", strValueOf);
                    C1866710yZG.LJFF("im_media_msg_index", c1849320y7D.builder());
                    if (ImEditSaveOptExperiment.LIZIZ() && Intrinsics.areEqual("edit_media_detail", entrance)) {
                        if (ActivityStack.getTopActivity() != null) {
                            activity.finish();
                            EventBusWrapper.post(new ImMsgIndexEvent(messageLIZJ));
                        }
                    } else {
                        if (C20456814uR.LIZIZ(messageLIZJ)) {
                            chatRoomEnterType = ChatRoomEnterType.TypeGroup;
                        } else {
                            chatRoomEnterType = ChatRoomEnterType.TypeFriend;
                        }
                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                        C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
                        c0lkr.LIZLLL = messageLIZJ.getConversationId();
                        c0lkr.LJI = entrance;
                        c0lkr.LJII = entrance;
                        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                        businessExtra.setEnterFromEnum(40);
                        businessExtra.setNeedHalfScreen(false);
                        businessExtra.setTargetMsgOrderIndex(messageLIZJ.getOrderIndex());
                        c0lkr.LJIIIIZZ = businessExtra;
                        iChatRoomServiceLIZIZ.LJJLIIIJJI(activity, c0lkr.LIZ(), null);
                    }
                }
            } else {
                ImMessageHandleHelper.LIZ(activity, messageLIZJ, null, entrance, aweme2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS123S0201000_34 r18) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS123S0201000_34.invoke$14(kotlin.jvm.internal.ALambdaS123S0201000_34):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS123S0201000_34 aLambdaS123S0201000_34) {
        Map<String, String> localExt;
        FormatSessionViewHolder formatSessionViewHolder = (FormatSessionViewHolder) aLambdaS123S0201000_34.l1;
        formatSessionViewHolder.L0 = 0L;
        formatSessionViewHolder.P0 = 0L;
        String str = "";
        formatSessionViewHolder.b1 = "";
        String str2 = null;
        formatSessionViewHolder.g1 = null;
        formatSessionViewHolder.p1 = 0;
        super/*com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder*/.h2((InterfaceC1857730yKm) aLambdaS123S0201000_34.l0, aLambdaS123S0201000_34.i2);
        ((FormatSessionViewHolder) aLambdaS123S0201000_34.l1).V0 = new CompositeDisposable();
        ((FormatSessionViewHolder) aLambdaS123S0201000_34.l1).u1.setVisibility(0);
        ((FormatSessionViewHolder) aLambdaS123S0201000_34.l1).v1.setVisibility(0);
        try {
            FormatSessionViewHolder formatSessionViewHolder2 = (FormatSessionViewHolder) aLambdaS123S0201000_34.l1;
            InterfaceC1857730yKm interfaceC1857730yKm = (InterfaceC1857730yKm) aLambdaS123S0201000_34.l0;
            formatSessionViewHolder2.g1 = interfaceC1857730yKm;
            String id = interfaceC1857730yKm.getId();
            if (id != null) {
                str = id;
            }
            formatSessionViewHolder2.b1 = str;
            ((FormatSessionViewHolder) aLambdaS123S0201000_34.l1).p1 = aLambdaS123S0201000_34.i2;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((InterfaceC1857730yKm) aLambdaS123S0201000_34.l0).getId());
            FormatSessionViewHolder formatSessionViewHolder3 = (FormatSessionViewHolder) aLambdaS123S0201000_34.l1;
            formatSessionViewHolder3.L0 = Long.valueOf(C1754620veT.LJ(formatSessionViewHolder3.b1));
            ((FormatSessionViewHolder) aLambdaS123S0201000_34.l1).V0.add(C1754270vdu.LJ().getFormatIdFromBotId(((FormatSessionViewHolder) aLambdaS123S0201000_34.l1).b1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS507S0200000_34((FormatSessionViewHolder) aLambdaS123S0201000_34.l1, conversationLJII, 112), 102), new AConsumerS121S0100000_34(AFLambdaS381S0000000_23.get$arr$(236), 102)));
            if (conversationLJII != null && (localExt = conversationLJII.getLocalExt()) != null) {
                str2 = localExt.get("format_owner_id");
            }
            if (TextUtils.isEmpty(str2)) {
                SingleAIDoubleHelper.LIZJ(String.valueOf(((FormatSessionViewHolder) aLambdaS123S0201000_34.l1).L0), new ALambdaS918S0100000_34(conversationLJII, 844));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.lis.vh.FormatSessionViewHolder$bind$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get formatId fail: message: ");
            sb.append(e.getMessage());
            IMLog.e("FormatSessionViewHolder", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS123S0201000_34(CellInteract cellInteract, CellInteract cellInteract2, int i, List<Object> list) {
        super(0);
        this.$t = list;
        this.l0 = cellInteract;
        this.i2 = cellInteract2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0201000_34(RecyclerView recyclerView, int i, ChatListLogic chatListLogic, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = recyclerView;
        this.i2 = i;
        this.l1 = chatListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS123S0201000_34(InputPanelUI inputPanelUI, InputPanelUI inputPanelUI2, int i, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = inputPanelUI;
        this.i2 = inputPanelUI2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS123S0201000_34(AbsCellUI absCellUI, AbsCellUI<S> absCellUI2, int i, List<? extends Object> list) {
        super(0);
        this.$t = list;
        this.l1 = absCellUI;
        this.i2 = absCellUI2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0201000_34(Aweme aweme, int i, Activity activity, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = aweme;
        this.i2 = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0201000_34(ChatLinearLayoutTrackManager chatLinearLayoutTrackManager, int i, RecyclerView.Recycler recycler, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = chatLinearLayoutTrackManager;
        this.i2 = i;
        this.l0 = recycler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0201000_34(InputPanelUI inputPanelUI, int i, View view, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = inputPanelUI;
        this.i2 = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0201000_34(C1708400uRv c1708400uRv, ViewGroup viewGroup, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c1708400uRv;
        this.l0 = viewGroup;
        this.i2 = i;
    }
}
