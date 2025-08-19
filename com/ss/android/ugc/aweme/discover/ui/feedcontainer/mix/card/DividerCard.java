package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card;

import X.C0Z8X;
import X.C0ZHL;
import X.C240600pd;
import X.C884240Yfj;
import X.C884250Yfk;
import X.C887630YlC;
import X.C887680YlH;
import X.C887690YlI;
import X.C888050Yls;
import X.C888060Ylt;
import X.C898510Z6o;
import X.InterfaceC212100l2;
import X.InterfaceC885870YiM;
import X.InterfaceC887440Ykt;
import X.InterfaceC887640YlD;
import X.InterfaceC887880Ylb;
import X.InterfaceC900500ZEf;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettingsModal;
import com.ss.android.ugc.aweme.discover.helper.ColorParseException;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchCardsWithDividerSettings;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public class DividerCard implements InterfaceC887440Ykt, InterfaceC887640YlD {
    public final C0ZHL LIZ;
    public Object LIZIZ;
    public Integer LIZJ;
    public final Lazy<C887630YlC> LIZLLL;

    @Override // X.InterfaceC887440Ykt
    public String getViewTag() {
        return "card_divider";
    }

    @Override // X.InterfaceC887640YlD
    public final boolean LIZJ() {
        Object obj = this.LIZIZ;
        if (obj == null || !(obj instanceof SearchMixFeed)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed");
        SearchCardUiInfo searchCardUiInfo = ((SearchMixFeed) obj).uiInfo;
        if (searchCardUiInfo == null || searchCardUiInfo.getActivityCardBottom() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC887440Ykt
    public final void LIZLLL() {
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL.getValue().setVisibility(8);
    }

    @Override // X.InterfaceC887640YlD
    public final int LJFF() {
        Object obj = this.LIZIZ;
        if (obj == null) {
            return -1;
        }
        if (obj instanceof SearchMixFeed) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed");
            return LJIIJ(((SearchMixFeed) obj).uiInfo);
        }
        if (!(obj instanceof DynamicCardData)) {
            return -1;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData");
        return LJIIJ(((DynamicCardData) obj).getUiInfo());
    }

    @Override // X.InterfaceC887640YlD
    public final boolean LJI() {
        Object obj = this.LIZIZ;
        if (obj == null) {
            return false;
        }
        if (obj instanceof SearchMixFeed) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed");
            return ((SearchMixFeed) obj).isNeedDivider();
        }
        if (!(obj instanceof DynamicCardData)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData");
        return C887690YlI.LIZ((DynamicCardData) obj);
    }

    @Override // X.InterfaceC887640YlD
    public final boolean LJ(int i) {
        return LJI();
    }

    public DividerCard(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.LIZ = moduleContext;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 599));
    }

    public final int LJIIJ(SearchCardUiInfo searchCardUiInfo) {
        Object next;
        if (searchCardUiInfo == null) {
            return -1;
        }
        SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
        if (!SearchAmbientOptimizeSettings.LIZLLL && searchCardUiInfo.getActivityCardBottom() == 1 && searchCardUiInfo.getDividerTransparentNeedClear() != 1) {
            Iterator<T> it = this.LIZ.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC900500ZEf) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC900500ZEf)) {
                next = null;
            }
            InterfaceC900500ZEf interfaceC900500ZEf = (InterfaceC900500ZEf) next;
            if (interfaceC900500ZEf != null && interfaceC900500ZEf.LLLZIL() != null) {
                return 0;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC887440Ykt
    public final View LIZIZ(Object data, int i, FeedStructModel feedStructModel) {
        SearchMixFeed searchMixFeed;
        SearchCardUiInfo searchCardUiInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(feedStructModel, "feedStructModel");
        this.LIZIZ = data;
        this.LIZJ = Integer.valueOf(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createCard: ");
        Integer hideDivider = null;
        if ((data instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) data) != null && (searchCardUiInfo = searchMixFeed.uiInfo) != null) {
            hideDivider = searchCardUiInfo.getHideDivider();
        }
        sb.append(hideDivider);
        sb.append(" position=");
        sb.append(i);
        StringBuilderCache.release(sb);
        return this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC887440Ykt
    public boolean LJII(Object data, int i, FeedStructModel feedStructModel) {
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        String asString;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(feedStructModel, "feedStructModel");
        Integer layoutType = feedStructModel.getLayoutType();
        if (layoutType == null || layoutType.intValue() != 1) {
            return false;
        }
        if (data instanceof SearchMixFeed) {
            return ((SearchMixFeed) data).isNeedDivider();
        }
        if (data instanceof DynamicCardData) {
            return C887690YlI.LIZ((DynamicCardData) data);
        }
        RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
        if (renderInfoItem == null || (jsonObjectLIZ = renderInfoItem.LIZ()) == null || (jsonElement = jsonObjectLIZ.get("type")) == null || (asString = jsonElement.getAsString()) == null || !((ArrayList) SearchCardsWithDividerSettings.LIZIZ.getValue()).contains(asString)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC887440Ykt
    public void LJIIIIZZ(View view, Object data, int i, FeedStructModel feedStructModel) {
        SearchMixFeed searchMixFeed;
        SearchCardUiInfo searchCardUiInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(feedStructModel, "feedStructModel");
        this.LIZIZ = data;
        this.LIZJ = Integer.valueOf(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindCard: ");
        Integer hideDivider = null;
        if ((data instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) data) != null && (searchCardUiInfo = searchMixFeed.uiInfo) != null) {
            hideDivider = searchCardUiInfo.getHideDivider();
        }
        sb.append(hideDivider);
        sb.append(" position=");
        sb.append(i);
        StringBuilderCache.release(sb);
        if (view instanceof C887630YlC) {
            LJIIIZ((C887630YlC) view, i, this.LIZ.LIZ, this);
        }
    }

    public final void LJIIIZ(C887630YlC c887630YlC, int i, Context context, InterfaceC887640YlD dividerConsultant) {
        float f;
        int iLIZ;
        String str;
        String asString;
        Object next;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        FeedStructModel feedStructModel;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonPrimitive asJsonPrimitive;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dividerConsultant, "dividerConsultant");
        if (DoubleColumnExperienceOptimize.LIZJ()) {
            f = 4.0f;
        } else {
            f = InterfaceC885870YiM.LIZ;
        }
        if ((this instanceof C884240Yfj) && C884250Yfk.LIZ()) {
            Iterator<T> it = this.LIZ.LIZLLL.LIZIZ().iterator();
            while (true) {
                asString = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC887880Ylb) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC887880Ylb)) {
                next = null;
            }
            InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (flatList = c898510Z6oH.getFlatList()) != null && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList, i - 1)) != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (asJsonPrimitive = jsonObjectLIZ.getAsJsonPrimitive("type")) != null) {
                asString = asJsonPrimitive.getAsString();
            }
            if (Intrinsics.areEqual(asString, "798393")) {
                f = 12.0f;
            }
        }
        int i2 = InterfaceC212100l2.LIZ;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0600f2);
        if (f > 0.0f) {
            try {
                if (C0Z8X.LIZ(context)) {
                    str = C888050Yls.LIZ;
                } else {
                    str = C888060Ylt.LIZ;
                }
                int iLIZ2 = C887680YlH.LIZ(str);
                iLIZ = C887680YlH.LIZ(C240600pd.LIZ);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = iLIZ2;
            } catch (ColorParseException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.car.div2", "bidiv1v", "com/ss/android/ugc/aweme/discover/helper/ColorParseException", ProfileManager.VERSION);
                f = 10.0f;
                iLIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                i2 = 0;
            }
        } else {
            iLIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        }
        if (f <= 0.0f) {
            f = 0.5f;
        }
        if (c887630YlC != null) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c887630YlC.c = i;
            c887630YlC.d = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
            c887630YlC.e = iLIZ;
            c887630YlC.f = iRoundToInt2;
            c887630YlC.b = dividerConsultant;
            c887630YlC.setVisibility(0);
            c887630YlC.invalidate();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c887630YlC, new LinearLayout.LayoutParams(-1, iRoundToInt));
        }
    }
}
