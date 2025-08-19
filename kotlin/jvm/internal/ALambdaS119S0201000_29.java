package kotlin.jvm.internal;

import X.AbstractC737950SqM;
import X.C1375770lnQ;
import X.C734060Sk5;
import X.InterfaceC1360630lP0;
import X.InterfaceC1375780lnR;
import X.InterfaceC1377840lql;
import X.InterfaceC1378110lrC;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.template_panel.fragment.CutSameRootFragment;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarScene;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.tools.infini.erase.logic.SplitResultManager;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* loaded from: classes24.dex */
public class ALambdaS119S0201000_29 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS119S0201000_29 aLambdaS119S0201000_29) {
        return BottomBarScene.LLJJIJIIJIL(aLambdaS119S0201000_29.i2, (LayoutInflater) aLambdaS119S0201000_29.l1, (ViewGroup) aLambdaS119S0201000_29.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS119S0201000_29 aLambdaS119S0201000_29) {
        return BottomBarScene.LLJJIJIIJIL(aLambdaS119S0201000_29.i2, (LayoutInflater) aLambdaS119S0201000_29.l1, (ViewGroup) aLambdaS119S0201000_29.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS119S0201000_29 aLambdaS119S0201000_29) {
        SplitResultManager splitResultManager = (SplitResultManager) aLambdaS119S0201000_29.l1;
        String str = ((C1375770lnQ) aLambdaS119S0201000_29.l0).LIZIZ;
        int i = aLambdaS119S0201000_29.i2;
        ArrayList<InterfaceC1375780lnR> arrayList = splitResultManager.LIZIZ().get(str);
        if (arrayList != null) {
            Iterator<InterfaceC1375780lnR> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().LJLJLLL(i, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS119S0201000_29 aLambdaS119S0201000_29) {
        ((MyStickerListView.MyStickerRecyclerViewAdapter) aLambdaS119S0201000_29.l0).d = !r1.d;
        ((MyStickerListView) aLambdaS119S0201000_29.l1).getUiAction().LJ.invoke();
        ((MyStickerListView.MyStickerRecyclerViewAdapter) aLambdaS119S0201000_29.l0).notifyItemChanged(aLambdaS119S0201000_29.i2);
        MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = (MyStickerListView.MyStickerRecyclerViewAdapter) aLambdaS119S0201000_29.l0;
        myStickerRecyclerViewAdapter.notifyItemRangeChanged(aLambdaS119S0201000_29.i2 + 9, myStickerRecyclerViewAdapter.LLLLIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS119S0201000_29 aLambdaS119S0201000_29) {
        ((MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) aLambdaS119S0201000_29.l0).d = !r1.d;
        EditStickerPanelMobHelperKt.LJIIIZ("我的", "导入的贴纸", ((MyStickerRecyclerViewContainer) aLambdaS119S0201000_29.l1).c, false);
        ((MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) aLambdaS119S0201000_29.l0).notifyItemChanged(aLambdaS119S0201000_29.i2);
        MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = (MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) aLambdaS119S0201000_29.l0;
        myStickerRecyclerViewAdapter.notifyItemRangeChanged(aLambdaS119S0201000_29.i2 + 9, myStickerRecyclerViewAdapter.LLLLIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS119S0201000_29 aLambdaS119S0201000_29) {
        AbstractC737950SqM abstractC737950SqM;
        int i;
        ((TextStickerInputLayoutV3) aLambdaS119S0201000_29.l0).LJIJ();
        int iIntValue = ((TextStickerInputLayoutV3.AlignGroup) aLambdaS119S0201000_29.l1).LJII[aLambdaS119S0201000_29.i2].intValue();
        TextStickerInputLayoutV3.AlignGroup alignGroup = (TextStickerInputLayoutV3.AlignGroup) aLambdaS119S0201000_29.l1;
        if (iIntValue != alignGroup.LIZIZ) {
            alignGroup.LIZLLL(alignGroup.LJII[aLambdaS119S0201000_29.i2].intValue());
            TextStickerInputLayoutV3.Template template = ((TextStickerInputLayoutV3) aLambdaS119S0201000_29.l0).getTemplate();
            if (template != null && (abstractC737950SqM = template.LIZ) != null) {
                TextStickerInputLayoutV3.Template template2 = ((TextStickerInputLayoutV3) aLambdaS119S0201000_29.l0).getTemplate();
                if (template2 != null) {
                    i = template2.LJFF;
                } else {
                    i = 0;
                }
                abstractC737950SqM.LJIIL(i, null, null, Integer.valueOf(aLambdaS119S0201000_29.i2), null);
            }
            ((TextStickerInputLayoutV3.AlignGroup) aLambdaS119S0201000_29.l1).LIZJ();
            InterfaceC1360630lP0 interfaceC1360630lP0 = ((TextStickerInputLayoutV3.AlignGroup) aLambdaS119S0201000_29.l1).LIZJ;
            if (interfaceC1360630lP0 != null) {
                interfaceC1360630lP0.LIZ();
            }
            ((TextStickerInputLayoutV3.AlignGroup) aLambdaS119S0201000_29.l1).LIZLLL = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS119S0201000_29 aLambdaS119S0201000_29) {
        AbstractC737950SqM abstractC737950SqM;
        int i;
        ((TextStickerInputLayoutV3) aLambdaS119S0201000_29.l0).LJIJ();
        TextStickerInputLayoutV3.ShadeGroup shadeGroup = (TextStickerInputLayoutV3.ShadeGroup) aLambdaS119S0201000_29.l1;
        TextStickerEditText.FillMode fillMode = shadeGroup.LJI[aLambdaS119S0201000_29.i2];
        if (fillMode != shadeGroup.LIZ) {
            Intrinsics.checkNotNullParameter(fillMode, "<set-?>");
            shadeGroup.LIZ = fillMode;
            TextStickerInputLayoutV3.ShadeGroup shadeGroup2 = (TextStickerInputLayoutV3.ShadeGroup) aLambdaS119S0201000_29.l1;
            shadeGroup2.LIZJ = true;
            shadeGroup2.LIZIZ();
            TextStickerInputLayoutV3.Template template = ((TextStickerInputLayoutV3) aLambdaS119S0201000_29.l0).getTemplate();
            if (template != null && (abstractC737950SqM = template.LIZ) != null) {
                TextStickerInputLayoutV3.Template template2 = ((TextStickerInputLayoutV3) aLambdaS119S0201000_29.l0).getTemplate();
                if (template2 != null) {
                    i = template2.LJFF;
                } else {
                    i = 0;
                }
                abstractC737950SqM.LJIIL(i, Integer.valueOf(aLambdaS119S0201000_29.i2), null, null, null);
            }
            ((TextStickerInputLayoutV3.ShadeGroup) aLambdaS119S0201000_29.l1).LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS119S0201000_29 aLambdaS119S0201000_29) {
        String title;
        EpTemplateWrapper next;
        EpTemplate epTemplate;
        InterfaceC1377840lql interfaceC1377840lql = ((CutSameRootFragment) aLambdaS119S0201000_29.l1).wV().d;
        if (interfaceC1377840lql != null) {
            interfaceC1377840lql.LJFF(aLambdaS119S0201000_29.i2, (Long) aLambdaS119S0201000_29.l0);
        }
        CutSameRootFragment cutSameRootFragment = (CutSameRootFragment) aLambdaS119S0201000_29.l1;
        CutSameTemplateViewModel cutSameTemplateViewModelXV = cutSameRootFragment.xV();
        cutSameTemplateViewModelXV.o = System.currentTimeMillis();
        Iterator<EpTemplateWrapper> it = cutSameTemplateViewModelXV.r.iterator();
        while (true) {
            title = null;
            if (it.hasNext()) {
                next = it.next();
                if (next.getId() == cutSameTemplateViewModelXV.f) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        EpTemplateWrapper epTemplateWrapper = next;
        cutSameTemplateViewModelXV.i = epTemplateWrapper;
        cutSameTemplateViewModelXV.fl1(epTemplateWrapper);
        if (cutSameTemplateViewModelXV.f == -1) {
            cutSameTemplateViewModelXV.K.setValue(Boolean.TRUE);
        } else {
            Function1<? super EpTemplate, Boolean> function1 = cutSameRootFragment.xV().w;
            EpTemplateWrapper epTemplateWrapper2 = cutSameTemplateViewModelXV.i;
            if (epTemplateWrapper2 != null) {
                epTemplate = epTemplateWrapper2.getEpTemplate();
            } else {
                epTemplate = null;
            }
            boolean zBooleanValue = function1.invoke(epTemplate).booleanValue();
            InterfaceC1378110lrC interfaceC1378110lrC = cutSameTemplateViewModelXV.c;
            if (interfaceC1378110lrC != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resetPlayer, name = ");
                EpTemplateWrapper epTemplateWrapper3 = cutSameTemplateViewModelXV.i;
                if (epTemplateWrapper3 != null) {
                    title = epTemplateWrapper3.getTitle();
                }
                sb.append(title);
                sb.append(", is nle = ");
                sb.append(zBooleanValue);
                interfaceC1378110lrC.i("CutSameAccess", StringBuilderCache.release(sb));
            }
            if (zBooleanValue) {
                cutSameTemplateViewModelXV.cl1(cutSameTemplateViewModelXV.k, 0);
            } else {
                cutSameTemplateViewModelXV.dl1(cutSameTemplateViewModelXV.j, 0);
            }
        }
        cutSameTemplateViewModelXV.M.setValue(Boolean.TRUE);
        ((CutSameRootFragment) aLambdaS119S0201000_29.l1).hide();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS119S0201000_29 aLambdaS119S0201000_29) {
        NewInfiniSubtitleScene newInfiniSubtitleScene = (NewInfiniSubtitleScene) aLambdaS119S0201000_29.l1;
        int i = aLambdaS119S0201000_29.i2;
        LinearLayout linearLayout = (LinearLayout) aLambdaS119S0201000_29.l0;
        C734060Sk5 c734060Sk5Invoke = newInfiniSubtitleScene.getUiActions().LJIIJ.invoke();
        TextStickerEditText.FillMode fillMode = NewInfiniSubtitleScene.y2[i];
        Integer num = c734060Sk5Invoke.LIZIZ;
        int flag = fillMode.getFlag();
        if ((num == null || num.intValue() != flag) && (c734060Sk5Invoke.LIZIZ != null || fillMode.getFlag() != TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag())) {
            newInfiniSubtitleScene.getUiActions().LJJJ.invoke();
            if (i == 0) {
                Function4<Integer, Integer, String, Integer, Unit> function4 = newInfiniSubtitleScene.getUiActions().LJIIIZ;
                TextStickerEditText.FillMode fillMode2 = TextStickerEditText.FillMode.MODE_TEXT_NONE;
                function4.invoke(null, Integer.valueOf(fillMode2.getFlag()), null, 2);
                newInfiniSubtitleScene.getUiActions().LJJJLL.invoke(Integer.valueOf(fillMode2.getFlag()));
            } else {
                newInfiniSubtitleScene.getUiActions().LJIIIZ.invoke(null, Integer.valueOf(fillMode.getFlag()), null, 0);
                newInfiniSubtitleScene.getUiActions().LJJJLL.invoke(Integer.valueOf(fillMode.getFlag()));
            }
            newInfiniSubtitleScene.LLLLZIL(i, fillMode, linearLayout);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0201000_29(MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter, MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = myStickerRecyclerViewAdapter;
        this.l1 = myStickerRecyclerViewContainer;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0201000_29(SplitResultManager splitResultManager, C1375770lnQ c1375770lnQ, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = splitResultManager;
        this.l0 = c1375770lnQ;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0201000_29(CutSameRootFragment cutSameRootFragment, Long l, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = cutSameRootFragment;
        this.l0 = l;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0201000_29(MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter, MyStickerListView myStickerListView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = myStickerRecyclerViewAdapter;
        this.l1 = myStickerListView;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0201000_29(TextStickerInputLayoutV3 textStickerInputLayoutV3, TextStickerInputLayoutV3.ShadeGroup shadeGroup, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = textStickerInputLayoutV3;
        this.l1 = shadeGroup;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0201000_29(TextStickerInputLayoutV3 textStickerInputLayoutV3, TextStickerInputLayoutV3.AlignGroup alignGroup, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = textStickerInputLayoutV3;
        this.l1 = alignGroup;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0201000_29(NewInfiniSubtitleScene newInfiniSubtitleScene, int i, LinearLayout linearLayout, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = newInfiniSubtitleScene;
        this.i2 = i;
        this.l0 = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0201000_29(int i, LayoutInflater layoutInflater, ViewGroup viewGroup, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = layoutInflater;
        this.l0 = viewGroup;
    }
}
