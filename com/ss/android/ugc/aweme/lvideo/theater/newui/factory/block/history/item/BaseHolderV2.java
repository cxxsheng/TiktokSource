package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item;

import X.C09HB;
import X.C09HI;
import X.C2392609Iz;
import X.C829960WaN;
import android.util.Range;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes45.dex */
public class BaseHolderV2 extends RecyclerView.ViewHolder implements OIDisplayListener {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final Fragment a;
    public final C2392609Iz b;
    public final TrackUtils.Module c;
    public EntItemStruct d;
    public int e;

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentB() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentL() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentR() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentT() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return 0.01f;
    }

    public void h2(EntItemStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void l2(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
    }

    public void m2(EntItemStruct data, View view) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final C09HI k2() {
        return (C09HI) this.b.LIZIZ(f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BaseHolderV2.class, "trackVM", "getTrackVM()Lcom/ss/android/ugc/aweme/lvideo/theater/LVTTrackFragmentVM;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    public String getDisplayItemKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("history_");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final String i2() {
        C09HI c09hiK2;
        String str;
        if (!this.a.isAdded() || (c09hiK2 = k2()) == null || (str = c09hiK2.g) == null) {
            return "lvideo_page";
        }
        return str;
    }

    public final String j2() {
        C09HI c09hiK2;
        String str;
        if (!this.a.isAdded() || (c09hiK2 = k2()) == null || (str = c09hiK2.h) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState cardContextState, Range<Float> range) {
        C829960WaN.LIZJ(cardContextState, range);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f2) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f2) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHolderV2(Fragment fragment, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = fragment;
        this.b = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 30));
        this.c = TrackUtils.Module.MAIN_HISTORY_V2;
        TrackUtils.Module module = TrackUtils.Module.Banner;
        this.e = -1;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        if (this.d == null) {
            return;
        }
        String displayItemKey = getDisplayItemKey();
        C09HI c09hiK2 = k2();
        if (c09hiK2 != null && !c09hiK2.al1(displayItemKey)) {
            return;
        }
        C09HI c09hiK22 = k2();
        if (c09hiK22 != null) {
            c09hiK22.bl1(displayItemKey);
        }
        l2(contextState, cardCallback);
    }
}
