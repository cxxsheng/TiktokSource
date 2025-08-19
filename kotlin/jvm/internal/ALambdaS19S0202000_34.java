package kotlin.jvm.internal;

import X.C1716390ueo;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutTrackManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS19S0202000_34 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S0202000_34 aLambdaS19S0202000_34) {
        super/*androidx.recyclerview.widget.RecyclerView.LayoutManager*/.measureChildWithMargins((View) aLambdaS19S0202000_34.l0, aLambdaS19S0202000_34.i3, aLambdaS19S0202000_34.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S0202000_34 aLambdaS19S0202000_34) {
        ListLogicApi listLogicApiLJJ;
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("250");
        ((CellAdapterController) aLambdaS19S0202000_34.l1).l.notifyItemRangeChanged(aLambdaS19S0202000_34.i3, aLambdaS19S0202000_34.i2);
        if (((Boolean) aLambdaS19S0202000_34.l0) != null && (listLogicApiLJJ = ((CellAdapterController) aLambdaS19S0202000_34.l1).LJJ()) != null) {
            listLogicApiLJJ.scrollToBottomWhenInserted(((Boolean) aLambdaS19S0202000_34.l0).booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS19S0202000_34 aLambdaS19S0202000_34) {
        ListLogicApi listLogicApiLJJ;
        ((CellAdapterController) aLambdaS19S0202000_34.l1).l.notifyItemRangeChanged(aLambdaS19S0202000_34.i3, aLambdaS19S0202000_34.i2);
        if (((Boolean) aLambdaS19S0202000_34.l0) != null && (listLogicApiLJJ = ((CellAdapterController) aLambdaS19S0202000_34.l1).LJJ()) != null) {
            listLogicApiLJJ.scrollToBottomWhenInserted(((Boolean) aLambdaS19S0202000_34.l0).booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS19S0202000_34 aLambdaS19S0202000_34) {
        ListLogicApi listLogicApiLJJ;
        if (((Boolean) aLambdaS19S0202000_34.l0) != null && (listLogicApiLJJ = ((CellAdapterController) aLambdaS19S0202000_34.l1).LJJ()) != null) {
            listLogicApiLJJ.setStackFromEnd(((Boolean) aLambdaS19S0202000_34.l0).booleanValue());
        }
        ((CellAdapterController) aLambdaS19S0202000_34.l1).l.LLLLLILLIL(aLambdaS19S0202000_34.i3, aLambdaS19S0202000_34.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS19S0202000_34 aLambdaS19S0202000_34) {
        ListLogicApi listLogicApiLJJ;
        if (((Boolean) aLambdaS19S0202000_34.l0) != null && (listLogicApiLJJ = ((CellAdapterController) aLambdaS19S0202000_34.l1).LJJ()) != null) {
            listLogicApiLJJ.setStackFromEnd(((Boolean) aLambdaS19S0202000_34.l0).booleanValue());
        }
        ((CellAdapterController) aLambdaS19S0202000_34.l1).l.LLLLLILLIL(aLambdaS19S0202000_34.i3, aLambdaS19S0202000_34.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S0202000_34 aLambdaS19S0202000_34) {
        C1716390ueo state;
        C1716390ueo state2;
        IMModuleTag iMModuleTag = IMModuleTag.NewMsgTip;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chatList:inBottom=");
        sb.append(((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getMListLogicApi().getInBottom());
        sb.append(" ,canScrollDown=");
        sb.append(((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getMListApi().canScrollDown());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getMListLogicApi().getInBottom()) {
            ((NewMsgTipLogic) aLambdaS19S0202000_34.l1).resetTotalDy();
        }
        NewMsgTipLogic newMsgTipLogic = (NewMsgTipLogic) aLambdaS19S0202000_34.l1;
        if (newMsgTipLogic.hasBottomed) {
            newMsgTipLogic.setTotalDy(newMsgTipLogic.getTotalDy() + aLambdaS19S0202000_34.i3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("one screen height ");
            sb2.append(((RecyclerView) aLambdaS19S0202000_34.l0).getHeight());
            sb2.append(' ');
            sb2.append(aLambdaS19S0202000_34.i2);
            sb2.append(' ');
            sb2.append(aLambdaS19S0202000_34.i3);
            sb2.append(" totalDy = ");
            sb2.append(((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getTotalDy());
            sb2.append(' ');
            sb2.append(((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getMListLogicApi().getInBottom());
            sb2.append(' ');
            sb2.append(((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getMListLogicApi().hasMoreMessage());
            sb2.append(' ');
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
            if (((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getTotalDy() <= (-((RecyclerView) aLambdaS19S0202000_34.l0).getHeight())) {
                if (((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getMListApi().canScrollDown()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("chatList:inBottom=");
                    sb3.append(((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getMListLogicApi().getInBottom());
                    sb3.append(" ,canScrollDown=");
                    sb3.append(((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getMListApi().canScrollDown());
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb3), null);
                    ((NewMsgTipLogic) aLambdaS19S0202000_34.l1).showNewMsgTips();
                }
            } else {
                C1716390ueo state3 = ((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getState();
                if (state3 != null && state3.LIZIZ()) {
                    ((NewMsgTipLogic) aLambdaS19S0202000_34.l1).hideMessageTips();
                }
            }
        } else if (!newMsgTipLogic.scrollBottoming && ((aLambdaS19S0202000_34.i3 > 0 || (state2 = newMsgTipLogic.getState()) == null || !state2.LIZIZ()) && (aLambdaS19S0202000_34.i3 <= 0 || (state = ((NewMsgTipLogic) aLambdaS19S0202000_34.l1).getState()) == null || state.LIZIZ()))) {
            ((NewMsgTipLogic) aLambdaS19S0202000_34.l1).calNotInScreenUISizeAndAction(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0202000_34(NewMsgTipLogic newMsgTipLogic, int i, RecyclerView recyclerView, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = newMsgTipLogic;
        this.i3 = i;
        this.l0 = recyclerView;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0202000_34(ChatLinearLayoutTrackManager chatLinearLayoutTrackManager, View view, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = chatLinearLayoutTrackManager;
        this.l0 = view;
        this.i3 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0202000_34(Boolean bool, CellAdapterController cellAdapterController, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = bool;
        this.l1 = cellAdapterController;
        this.i3 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0202000_34(CellAdapterController cellAdapterController, int i, int i2, Boolean bool, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = cellAdapterController;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = bool;
    }
}
