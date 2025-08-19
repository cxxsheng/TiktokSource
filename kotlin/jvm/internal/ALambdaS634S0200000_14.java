package kotlin.jvm.internal;

import X.C0NJI;
import X.C0NQ2;
import X.C597640NPj;
import X.C597660NPl;
import X.C597800NPz;
import X.C606570Njw;
import X.C606840NkN;
import X.C622230OLy;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.window.shop.holder.footer.FooterStatus;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowHybridTabPresenter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.ToolBarView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class ALambdaS634S0200000_14 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS634S0200000_14(C597660NPl c597660NPl, BaseViewHolder baseViewHolder, int i) {
        super(3);
        this.$t = i;
        this.l1 = c597660NPl;
        this.l0 = baseViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS634S0200000_14(ECWindowHybridTabPresenter eCWindowHybridTabPresenter, ToolBarView toolBarView, int i) {
        super(3);
        this.$t = i;
        this.l1 = eCWindowHybridTabPresenter;
        this.l0 = toolBarView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS634S0200000_14(ECMallFragment eCMallFragment, ECMallFragment eCMallFragment2, Function1<? super Boolean, Unit> function1) {
        super(3);
        this.$t = function1;
        this.l1 = eCMallFragment;
        this.l0 = eCMallFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS634S0200000_14(Ref.BooleanRef booleanRef, C622230OLy c622230OLy, int i) {
        super(3);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = c622230OLy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS634S0200000_14 aLambdaS634S0200000_14, Object obj, Object obj2, Object obj3) {
        final String eventName = (String) obj;
        final Map eventParams = (Map) obj2;
        final String str = (String) obj3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        ((Ref.BooleanRef) aLambdaS634S0200000_14.l0).element = true;
        if (!TextUtils.isEmpty(eventName)) {
            final C622230OLy c622230OLy = (C622230OLy) aLambdaS634S0200000_14.l1;
            AsyncTaskKt.asyncEvent(new Runnable() { // from class: X.0OMF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PageParams pageParams = (PageParams) c622230OLy.LIZIZ.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
                    String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
                    if ((strTakeIfNotEmpty != null || (pageParams != null && (strTakeIfNotEmpty = pageParams.getBtm()) != null)) && pageParams != null && pageParams.getBtmPageId() != null) {
                        C625110OXa.LIZLLL(eventName, strTakeIfNotEmpty, PageFinder.via(pageParams.getBtmPageId()), eventParams);
                    } else {
                        C625110OXa.LJ(eventName, eventParams);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS634S0200000_14 aLambdaS634S0200000_14, Object obj, Object obj2, Object obj3) {
        final String eventName = (String) obj;
        final Map eventParams = (Map) obj2;
        final String str = (String) obj3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        ((Ref.BooleanRef) aLambdaS634S0200000_14.l0).element = true;
        if (!TextUtils.isEmpty(eventName)) {
            final C622230OLy c622230OLy = (C622230OLy) aLambdaS634S0200000_14.l1;
            AsyncTaskKt.asyncEvent(new Runnable() { // from class: X.0OMG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PageParams pageParams = (PageParams) c622230OLy.LIZIZ.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
                    String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
                    if ((strTakeIfNotEmpty != null || (pageParams != null && (strTakeIfNotEmpty = pageParams.getBtm()) != null)) && pageParams != null && pageParams.getBtmPageId() != null) {
                        C625110OXa.LIZLLL(eventName, strTakeIfNotEmpty, PageFinder.via(pageParams.getBtmPageId()), eventParams);
                    } else {
                        C625110OXa.LJ(eventName, eventParams);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS634S0200000_14 aLambdaS634S0200000_14, Object obj, Object obj2, Object obj3) throws JSONException {
        String apiKey = (String) obj;
        Throwable t2 = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(t2, "t");
        ((ECMallFragment) aLambdaS634S0200000_14.l1).BV(apiKey, t2, (Function1) aLambdaS634S0200000_14.l0);
        DataEngineWrapper dataEngineWrapper = ((ECMallFragment) aLambdaS634S0200000_14.l1).b1;
        if (dataEngineWrapper != null) {
            dataEngineWrapper.LJJJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS634S0200000_14 aLambdaS634S0200000_14, Object obj, Object obj2, Object obj3) {
        ECHybridListItemVO itemData;
        Integer itemType;
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        Map<String, String> map = (Map) obj3;
        C597640NPj c597640NPj = ((C597660NPl) aLambdaS634S0200000_14.l1).LIZIZ.get((BaseViewHolder) aLambdaS634S0200000_14.l0);
        if (c597640NPj != null) {
            c597640NPj.LIZIZ = jLongValue;
        }
        C597640NPj c597640NPj2 = ((C597660NPl) aLambdaS634S0200000_14.l1).LIZIZ.get((BaseViewHolder) aLambdaS634S0200000_14.l0);
        if (c597640NPj2 != null) {
            c597640NPj2.LJI = jLongValue2;
        }
        C597640NPj c597640NPj3 = ((C597660NPl) aLambdaS634S0200000_14.l1).LIZIZ.get((BaseViewHolder) aLambdaS634S0200000_14.l0);
        if (c597640NPj3 != null) {
            c597640NPj3.LIZLLL = map;
        }
        if (jLongValue2 != -1) {
            C597660NPl c597660NPl = (C597660NPl) aLambdaS634S0200000_14.l1;
            BaseViewHolder baseViewHolder = (BaseViewHolder) aLambdaS634S0200000_14.l0;
            c597660NPl.getClass();
            if ((baseViewHolder instanceof ECLynxCardHolder) && (itemData = baseViewHolder.getItemData()) != null && (itemType = itemData.getItemType()) != null) {
                int iIntValue = itemType.intValue();
                C597640NPj c597640NPj4 = c597660NPl.LIZIZ.get(baseViewHolder);
                if (c597640NPj4 != null) {
                    c597640NPj4.LJFF = true;
                }
                ((ArrayList) c597660NPl.LIZJ).add(Integer.valueOf(iIntValue));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS634S0200000_14 aLambdaS634S0200000_14, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList;
        String str;
        ArrayList<ECHybridListSectionVO> sections;
        long jLongValue = ((Number) obj).longValue();
        final Boolean bool = (Boolean) obj2;
        final String title = (String) obj3;
        Intrinsics.checkNotNullParameter(title, "title");
        ECHybridListVO data = ((ECWindowHybridTabPresenter) aLambdaS634S0200000_14.l1).LLJL().getData();
        if (data != null) {
            ((ECWindowHybridTabPresenter) aLambdaS634S0200000_14.l1).LLJZIJLIL().el1().onNewEvent(new C0NQ2(bool, title) { // from class: X.0NQ3
                public final Boolean LIZJ;
                public final String LIZLLL;

                @Override // X.AbstractC597700NPp
                public final Map<String, Object> LIZ() {
                    Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sort_name", this.LIZLLL));
                    Boolean bool2 = this.LIZJ;
                    if (bool2 != null) {
                        mapMutableMapOf.put("sort_type", Integer.valueOf(bool2.booleanValue() ? 1 : 0));
                    }
                    return mapMutableMapOf;
                }

                {
                    Intrinsics.checkNotNullParameter(title, "name");
                    this.LIZJ = bool;
                    this.LIZLLL = title;
                }
            });
            ((ECWindowHybridTabPresenter) aLambdaS634S0200000_14.l1).LLJZ().LIZIZ(C606570Njw.LIZ);
            C597800NPz c597800NPz = ((ECWindowHybridTabPresenter) aLambdaS634S0200000_14.l1).d;
            if (c597800NPz != null) {
                c597800NPz.l2(FooterStatus.LOADING);
            }
            ECHybridListEngine eCHybridListEngineLLJL = ((ECWindowHybridTabPresenter) aLambdaS634S0200000_14.l1).LLJL();
            ECHybridListVO data2 = ((ECWindowHybridTabPresenter) aLambdaS634S0200000_14.l1).LLJL().getData();
            C606840NkN c606840NkN = null;
            if (data2 != null && (sections = data2.getSections()) != null) {
                arrayList = new ArrayList();
                Iterator<ECHybridListSectionVO> it = sections.iterator();
                while (it.hasNext()) {
                    ECHybridListSectionVO next = it.next();
                    if (Intrinsics.areEqual(next.getSectionId(), "tool_bar")) {
                        arrayList.add(next);
                    }
                }
            } else {
                arrayList = null;
            }
            eCHybridListEngineLLJL.setData(C0NJI.LJI(data, arrayList), false, "default");
            WindowHybridTabViewModel windowHybridTabViewModelLLJZIJLIL = ((ECWindowHybridTabPresenter) aLambdaS634S0200000_14.l1).LLJZIJLIL();
            Long lValueOf = Long.valueOf(jLongValue);
            C606840NkN c606840NkN2 = ((ToolBarView) aLambdaS634S0200000_14.l0).j;
            if (c606840NkN2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolBarVO");
            } else {
                c606840NkN = c606840NkN2;
            }
            WindowLayoutType layoutType = c606840NkN.k;
            if (layoutType == null) {
                layoutType = WindowLayoutType.SINGLECOLUMN;
            }
            windowHybridTabViewModelLLJZIJLIL.getClass();
            Intrinsics.checkNotNullParameter(layoutType, "layoutType");
            WindowHybridTabViewModel.il1(windowHybridTabViewModelLLJZIJLIL, lValueOf, bool, windowHybridTabViewModelLLJZIJLIL.g, layoutType, null);
            View view = ((ECWindowHybridTabPresenter) aLambdaS634S0200000_14.l1).getView();
            ECWindowViewModel eCWindowViewModelLLJLLL = ((ECWindowHybridTabPresenter) aLambdaS634S0200000_14.l1).LLJLLL();
            ECWindowParam eCWindowParam = ((ECWindowHybridTabPresenter) aLambdaS634S0200000_14.l1).LLJLLL().i;
            ((ECWindowHybridTabPresenter) aLambdaS634S0200000_14.l1).getClass();
            if (bool != null) {
                if (bool.booleanValue()) {
                    str = "升序";
                } else {
                    str = "降序";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(title);
                sb.append(str);
                title = StringBuilderCache.release(sb);
            }
            WindowTabEventReporter.LIZLLL(view, eCWindowViewModelLLJLLL, eCWindowParam, title);
        }
        return Unit.INSTANCE;
    }
}
