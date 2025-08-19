package com.ss.android.ugc.aweme.profile.cardentry.component;

import X.C1036120cxb;
import X.C19408110pg;
import X.C19409410pt;
import X.C19409510pu;
import X.C19410010pz;
import X.C19411410qD;
import X.C871403Lx;
import X.InterfaceC19408910po;
import X.InterfaceC19413910qc;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.cardentry.Event;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.Page;
import com.ss.android.ugc.aweme.profile.cardentry.Scene;
import com.ss.android.ugc.aweme.profile.experiment.CardEntryAbility;
import com.ss.android.ugc.aweme.profile.experiment.CardEntryAbilityControlWhiteList;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CardEntryNoticeAbility extends C1036120cxb {
    public final List<CardEntry> LIZLLL() {
        int i;
        List<? extends CardEntry> list;
        List<? extends CardEntry> list2;
        Page page = LIZ().LIZ;
        if (page == null) {
            i = -1;
        } else {
            i = C19410010pz.LIZ[page.ordinal()];
        }
        ArrayList arrayList = null;
        if (i != 1) {
            if (i == 2) {
                arrayList = new ArrayList();
                Map<Scene, ? extends List<? extends CardEntry>> map = LIZ().LJ;
                if (map != null && (list2 = map.get(Scene.ALL_FUNCTION_LAYOUT_DISPLAY)) != null) {
                    arrayList.addAll(list2);
                }
                Map<Scene, ? extends List<? extends CardEntry>> map2 = LIZ().LJ;
                if (map2 != null && (list = map2.get(Scene.ALL_FUNCTION_LAYOUT_NOT_DISPLAY)) != null) {
                    arrayList.addAll(list);
                }
            }
        } else {
            Map<Scene, ? extends List<? extends CardEntry>> map3 = LIZ().LJ;
            if (map3 != null) {
                return (List) map3.get(Scene.FIXED_LAYOUT);
            }
        }
        return arrayList;
    }

    @Override // X.C1036120cxb
    public final void LIZJ() {
        Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView> pair;
        IProfileCardEntryView iProfileCardEntryView;
        C19408110pg c19408110pg;
        InterfaceC19408910po first;
        Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView> pair2;
        IProfileCardEntryView iProfileCardEntryView2;
        InterfaceC19413910qc interfaceC19413910qc;
        InterfaceC19408910po first2;
        C19409510pu c19409510pu;
        Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView> pair3;
        List<CardEntry> listLIZLLL = LIZLLL();
        if (listLIZLLL != null) {
            int size = listLIZLLL.size();
            int i = 0;
            while (true) {
                IProfileCardEntryView second = null;
                if (i >= size) {
                    break;
                }
                Map<Integer, ? extends Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView>> map = LIZ().LJIIIIZZ;
                if (map != null && (pair3 = map.get(Integer.valueOf(listLIZLLL.get(i).type))) != null) {
                    second = pair3.getSecond();
                }
                if ((second instanceof C19409510pu) && (c19409510pu = (C19409510pu) second) != null && c19409510pu.v == 1) {
                    DmtTextView dmtTextView = c19409510pu.o;
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(8);
                    }
                    SmartImageView smartImageView = c19409510pu.n;
                    if (smartImageView != null) {
                        smartImageView.setVisibility(8);
                    }
                    SmartImageView smartImageView2 = c19409510pu.l;
                    if (smartImageView2 != null) {
                        smartImageView2.setVisibility(0);
                    }
                    DmtTextView dmtTextView2 = c19409510pu.k;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(0);
                    }
                    c19409510pu.v = 0;
                }
                i++;
            }
            int size2 = listLIZLLL.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int i3 = listLIZLLL.get(i2).type;
                C19411410qD c19411410qD = new C19411410qD();
                Map<Integer, ? extends Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView>> map2 = LIZ().LJIIIIZZ;
                if (map2 != null) {
                    pair2 = map2.get(Integer.valueOf(listLIZLLL.get(i2).type));
                    if (pair2 != null && (first2 = pair2.getFirst()) != null) {
                        first2.LJ(LIZ().LIZ(i3), c19411410qD);
                    }
                } else {
                    pair2 = null;
                }
                if (c19411410qD.LIZ != null && c19411410qD.LIZIZ != null) {
                    Runnable runnable = c19411410qD.LIZJ;
                    if (pair2 != null) {
                        iProfileCardEntryView2 = (IProfileCardEntryView) pair2.getSecond();
                    } else {
                        iProfileCardEntryView2 = null;
                    }
                    CardEntryAbility cardEntryAbility = CardEntryAbility.DYNAMIC_ICON;
                    if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, i3, null, null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CardID = ");
                        sb.append(i3);
                        sb.append(" 能力");
                        sb.append(cardEntryAbility);
                        sb.append("被管控了");
                        StringBuilderCache.release(sb);
                        Lazy lazy = PandaLog.LIZ;
                    } else if (c19411410qD.LIZ != null && c19411410qD.LIZIZ != null && iProfileCardEntryView2 != null && (iProfileCardEntryView2 instanceof InterfaceC19413910qc) && (interfaceC19413910qc = (InterfaceC19413910qc) iProfileCardEntryView2) != null) {
                        interfaceC19413910qc.LJFF(c19411410qD, runnable);
                    }
                }
            }
            int size3 = listLIZLLL.size();
            for (int i4 = 0; i4 < size3; i4++) {
                int i5 = listLIZLLL.get(i4).type;
                C19411410qD c19411410qD2 = new C19411410qD();
                Map<Integer, ? extends Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView>> map3 = LIZ().LJIIIIZZ;
                if (map3 != null) {
                    pair = map3.get(Integer.valueOf(listLIZLLL.get(i4).type));
                    if (pair != null && (first = pair.getFirst()) != null) {
                        first.LJI(LIZ().LIZ(i5), c19411410qD2);
                    }
                } else {
                    pair = null;
                }
                UrlModel urlModel = c19411410qD2.LIZ;
                if (urlModel != null || c19411410qD2.LIZIZ != null) {
                    String str = c19411410qD2.LIZIZ;
                    Runnable runnable2 = c19411410qD2.LIZJ;
                    if (pair != null) {
                        iProfileCardEntryView = (IProfileCardEntryView) pair.getSecond();
                    } else {
                        iProfileCardEntryView = null;
                    }
                    if ((urlModel != null || str != null) && iProfileCardEntryView != null && (iProfileCardEntryView instanceof C19408110pg) && (c19408110pg = (C19408110pg) iProfileCardEntryView) != null) {
                        c19408110pg.LJJIIJ(urlModel, str, runnable2);
                    }
                }
            }
        }
    }

    @Override // X.C1036120cxb
    public final void LIZIZ(C19409410pt context) {
        LiveData<Pair<Event, Map<String, Object>>> liveData;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZIZ(context);
        FragmentActivity fragmentActivity = context.LIZIZ;
        if (fragmentActivity != null && (liveData = context.LJIIJ) != null) {
            liveData.observe(fragmentActivity, new C871403Lx(new ALambdaS511S0200000_38(this, context, 107)));
        }
    }
}
