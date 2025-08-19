package kotlin.jvm.internal;

import X.AbstractC1826340xW9;
import X.AnonymousClass1561;
import X.C1476405jT;
import X.C1824910xTq;
import X.C1826210xVw;
import X.C1826420xWH;
import X.C1841300xuH;
import X.C205137158q;
import X.C693630R2o;
import X.InterfaceC1836620xmj;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupLogic;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.FansPromptResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.OtherPublicGroupViewModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget;
import com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.SharePanelHeadAdapter;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.search.view.SearchGenericEffectViewContainer;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS135S0101000_36 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0101000_36(int i, AbstractGenericEffectView abstractGenericEffectView, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = abstractGenericEffectView;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS135S0101000_36 aLambdaS135S0101000_36, Object obj) {
        FansPromptResponse fansPromptResponse = (FansPromptResponse) obj;
        OtherPublicGroupViewModel otherPublicGroupViewModelA4 = ((OtherPublicGroupActivity) aLambdaS135S0101000_36.l0).a4();
        int i = aLambdaS135S0101000_36.i1;
        InterfaceC1836620xmj interfaceC1836620xmj = otherPublicGroupViewModelA4.a;
        if (interfaceC1836620xmj != null) {
            interfaceC1836620xmj.LLFF(fansPromptResponse, i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS135S0101000_36 aLambdaS135S0101000_36, Object obj) {
        RecyclerView.Adapter runSafely = (RecyclerView.Adapter) obj;
        Intrinsics.checkNotNullParameter(runSafely, "$this$runSafely");
        runSafely.onBindViewHolder((RecyclerView.ViewHolder) aLambdaS135S0101000_36.l0, aLambdaS135S0101000_36.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS135S0101000_36 aLambdaS135S0101000_36, Object obj) {
        RecyclerView.Adapter runSafely = (RecyclerView.Adapter) obj;
        Intrinsics.checkNotNullParameter(runSafely, "$this$runSafely");
        runSafely.onBindViewHolder((RecyclerView.ViewHolder) aLambdaS135S0101000_36.l0, aLambdaS135S0101000_36.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS135S0101000_36 aLambdaS135S0101000_36, Object obj) {
        C1826210xVw setState = (C1826210xVw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1826210xVw.LIZ(setState, new C693630R2o((GenericEffectCategoryModel) aLambdaS135S0101000_36.l0), null, null, Integer.valueOf(aLambdaS135S0101000_36.i1), null, 46);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS135S0101000_36 aLambdaS135S0101000_36, Object obj) {
        String string;
        C1841300xuH setState = (C1841300xuH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        IncentiveRecGroupLogic incentiveRecGroupLogic = (IncentiveRecGroupLogic) aLambdaS135S0101000_36.l0;
        setState.LIZJ = incentiveRecGroupLogic.LIZIZ;
        if (incentiveRecGroupLogic.LJIIIZ) {
            string = incentiveRecGroupLogic.LIZ.getContext().getString(R.string.__res_0x7f11410f, String.valueOf(aLambdaS135S0101000_36.i1));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (aLambdaS135S0101000_36.i1 > 0) {
            string = incentiveRecGroupLogic.LIZ.getContext().getString(R.string.__res_0x7f11410e, String.valueOf(aLambdaS135S0101000_36.i1));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = incentiveRecGroupLogic.LIZ.getContext().getString(R.string.__res_0x7f11410d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        setState.LIZ = string;
        setState.LIZIZ = ((IncentiveRecGroupLogic) aLambdaS135S0101000_36.l0).LJIIIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS135S0101000_36 aLambdaS135S0101000_36, Object obj) throws Throwable {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(it.getContext()), R.layout.__res_0x7f0d1e8f, it, false);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mem)).setText(it.getContext().getString(aLambdaS135S0101000_36.i1));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        BaseStickerViewHolder baseStickerViewHolder = new BaseStickerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        baseStickerViewHolder.setLoadIconCallback(((C1824910xTq) aLambdaS135S0101000_36.l0).n);
        return baseStickerViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS135S0101000_36 aLambdaS135S0101000_36, Object obj) {
        List list = (List) obj;
        if (list != null) {
            SharePanelWidget sharePanelWidget = (SharePanelWidget) aLambdaS135S0101000_36.l0;
            int i = aLambdaS135S0101000_36.i1;
            SharePanelHeadAdapter sharePanelHeadAdapter = sharePanelWidget.h;
            if (sharePanelHeadAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headAdapter");
                sharePanelHeadAdapter = null;
            }
            sharePanelHeadAdapter.LLLLJI(CollectionsKt___CollectionsKt.toMutableList((Collection) list));
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                SharePanelViewModel sharePanelViewModel = sharePanelWidget.f;
                if (sharePanelViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    sharePanelViewModel = null;
                }
                if (true ^ sharePanelViewModel.LIZJ().contains(obj2)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sharePanelWidget.LJIIJJI((IMContact) it.next(), true, i);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS135S0101000_36 aLambdaS135S0101000_36, Object obj) {
        BaseNotice baseNotice;
        String string;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        C205137158q generalNoticeStruct = ((GeneralNoticeSessionInteract) aLambdaS135S0101000_36.l0).f3839m.getGeneralNoticeStruct();
        if (generalNoticeStruct != null) {
            int i = aLambdaS135S0101000_36.i1;
            GeneralNoticeSessionInteract generalNoticeSessionInteract = (GeneralNoticeSessionInteract) aLambdaS135S0101000_36.l0;
            String strLJIILLIIL = generalNoticeStruct.LJIILLIIL();
            String str = "";
            if (strLJIILLIIL == null) {
                strLJIILLIIL = "";
            }
            map.put("last_type", strLJIILLIIL);
            map.put("last_message_id", generalNoticeStruct.LJIJ());
            map.put("group_id", String.valueOf(i));
            List<BaseNotice> listLJIIL = generalNoticeSessionInteract.p.LJIIL();
            if (listLJIIL != null && (baseNotice = listLJIIL.get(0)) != null && (string = Integer.valueOf(baseNotice.getType()).toString()) != null) {
                str = string;
            }
            map.put("last_type_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS135S0101000_36 aLambdaS135S0101000_36, Object obj) {
        List<BaseNotice> listLJIIL;
        BaseNotice baseNotice;
        String string;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        C205137158q generalNoticeStruct = ((GeneralNoticeSessionInteract) aLambdaS135S0101000_36.l0).f3839m.getGeneralNoticeStruct();
        if (generalNoticeStruct != null) {
            int i = aLambdaS135S0101000_36.i1;
            GeneralNoticeSessionInteract generalNoticeSessionInteract = (GeneralNoticeSessionInteract) aLambdaS135S0101000_36.l0;
            String strLJIILLIIL = generalNoticeStruct.LJIILLIIL();
            String str = "";
            if (strLJIILLIIL == null) {
                strLJIILLIIL = "";
            }
            map.put("last_type", strLJIILLIIL);
            map.put("last_message_id", generalNoticeStruct.LJIJ());
            map.put("group_id", String.valueOf(i));
            AnonymousClass1561 anonymousClass1561 = generalNoticeSessionInteract.p;
            if (anonymousClass1561 != null && (listLJIIL = anonymousClass1561.LJIIL()) != null && (baseNotice = listLJIIL.get(0)) != null && (string = Integer.valueOf(baseNotice.getType()).toString()) != null) {
                str = string;
            }
            map.put("last_type_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS135S0101000_36 aLambdaS135S0101000_36, Object obj) {
        Pair pair = (Pair) obj;
        C1826420xWH c1826420xWH = null;
        if (((Number) pair.getFirst()).intValue() == aLambdaS135S0101000_36.i1) {
            AbstractGenericEffectView abstractGenericEffectView = (AbstractGenericEffectView) aLambdaS135S0101000_36.l0;
            if (abstractGenericEffectView.v != null) {
                C1826420xWH c1826420xWH2 = abstractGenericEffectView.x;
                if (c1826420xWH2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
                } else {
                    c1826420xWH = c1826420xWH2;
                }
                c1826420xWH.rb(false);
            }
            C1476405jT.LIZ.LIZ();
        } else if (((Number) pair.getSecond()).intValue() == aLambdaS135S0101000_36.i1) {
            SearchGenericEffectViewContainer searchGenericEffectViewContainer = ((AbstractGenericEffectView) aLambdaS135S0101000_36.l0).v;
            if (searchGenericEffectViewContainer != null && !searchGenericEffectViewContainer.LJJIJ(null)) {
                C1826420xWH c1826420xWH3 = ((AbstractGenericEffectView) aLambdaS135S0101000_36.l0).x;
                if (c1826420xWH3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
                } else {
                    c1826420xWH = c1826420xWH3;
                }
                c1826420xWH.rb(true);
            } else {
                C1826420xWH c1826420xWH4 = ((AbstractGenericEffectView) aLambdaS135S0101000_36.l0).x;
                if (c1826420xWH4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
                } else {
                    c1826420xWH = c1826420xWH4;
                }
                c1826420xWH.rb(false);
            }
            C1476405jT.LIZ.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS135S0101000_36 aLambdaS135S0101000_36, Object obj) {
        Pair pair = (Pair) obj;
        ((AbstractC1826340xW9) aLambdaS135S0101000_36.l0).y = ((Number) pair.getSecond()).intValue();
        C1826420xWH c1826420xWH = null;
        if (((Number) pair.getFirst()).intValue() == aLambdaS135S0101000_36.i1) {
            AbstractC1826340xW9 abstractC1826340xW9 = (AbstractC1826340xW9) aLambdaS135S0101000_36.l0;
            if (abstractC1826340xW9.w != null) {
                C1826420xWH c1826420xWH2 = abstractC1826340xW9.x;
                if (c1826420xWH2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
                } else {
                    c1826420xWH = c1826420xWH2;
                }
                c1826420xWH.rb(false);
            }
            C1476405jT.LIZ.LIZ();
        } else if (((Number) pair.getSecond()).intValue() == aLambdaS135S0101000_36.i1) {
            if (((AbstractC1826340xW9) aLambdaS135S0101000_36.l0).w != null) {
                C1826420xWH c1826420xWH3 = ((AbstractC1826340xW9) aLambdaS135S0101000_36.l0).x;
                if (c1826420xWH3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
                } else {
                    c1826420xWH = c1826420xWH3;
                }
                c1826420xWH.rb(true);
            } else {
                C1826420xWH c1826420xWH4 = ((AbstractC1826340xW9) aLambdaS135S0101000_36.l0).x;
                if (c1826420xWH4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
                } else {
                    c1826420xWH = c1826420xWH4;
                }
                c1826420xWH.rb(false);
            }
            C1476405jT.LIZ.LIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0101000_36(GeneralNoticeSessionInteract generalNoticeSessionInteract, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = generalNoticeSessionInteract;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0101000_36(SharePanelWidget sharePanelWidget, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = sharePanelWidget;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0101000_36(OtherPublicGroupActivity otherPublicGroupActivity, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = otherPublicGroupActivity;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0101000_36(IncentiveRecGroupLogic incentiveRecGroupLogic, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = incentiveRecGroupLogic;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0101000_36(GenericEffectCategoryModel genericEffectCategoryModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = genericEffectCategoryModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0101000_36(AbstractC1826340xW9 abstractC1826340xW9, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = abstractC1826340xW9;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0101000_36(RecyclerView.ViewHolder viewHolder, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = viewHolder;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0101000_36(int i, C1824910xTq c1824910xTq, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c1824910xTq;
    }
}
