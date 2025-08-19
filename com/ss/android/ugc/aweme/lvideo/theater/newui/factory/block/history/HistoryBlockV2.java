package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history;

import X.C09HI;
import X.C09IE;
import X.C09IG;
import X.C09L0;
import X.C19405010pB;
import X.C2392609Iz;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.EntHistoryInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes45.dex */
public final class HistoryBlockV2 extends C09L0 implements C09IG {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final Fragment e;
    public final LifecycleOwner f;
    public final C2392609Iz g;
    public final HistoryItemAdapterV2 h;
    public OScrollStateHelper i;
    public final RecyclerView j;

    public final C09HI i2() {
        return (C09HI) this.g.LIZIZ(k[0]);
    }

    @Override // X.C09L0
    public final void onDetached() {
        OScrollStateHelper oScrollStateHelper = this.i;
        if (oScrollStateHelper != null) {
            oScrollStateHelper.LJIILIIL();
        }
        this.i = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HistoryBlockV2.class, "trackVM", "getTrackVM()Lcom/ss/android/ugc/aweme/lvideo/theater/LVTTrackFragmentVM;", 0);
        Reflection.property1(propertyReference1Impl);
        k = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C09L0
    public final void LLJILJIL() {
        OScrollStateHelper oScrollStateHelper = new OScrollStateHelper(0, null, this.f, 2);
        RecyclerView mRecyclerView = this.j;
        Intrinsics.checkNotNullExpressionValue(mRecyclerView, "mRecyclerView");
        oScrollStateHelper.LIZJ(mRecyclerView);
        this.i = oScrollStateHelper;
    }

    public final String h2() {
        C09HI c09hiI2;
        String str;
        if (!this.e.isAdded() || (c09hiI2 = i2()) == null || (str = c09hiI2.g) == null) {
            return "lvideo_page";
        }
        return str;
    }

    @Override // X.C09IG
    public final void o1(List<EntItemStruct> previousList, List<EntItemStruct> currentList) {
        String awemeId;
        EntHistoryInfo historyInfo;
        EntHistoryInfo historyInfo2;
        Intrinsics.checkNotNullParameter(previousList, "previousList");
        Intrinsics.checkNotNullParameter(currentList, "currentList");
        if (IPadUIService.LIZ.getInstance().LIZ() && previousList.size() > 0 && currentList.size() > 0 && Integer.valueOf(previousList.size()).equals(Integer.valueOf(currentList.size()))) {
            EntItemStruct entItemStruct = previousList.get(0);
            String awemeId2 = null;
            if (entItemStruct != null && (historyInfo2 = entItemStruct.getHistoryInfo()) != null) {
                awemeId = historyInfo2.getAwemeId();
            } else {
                awemeId = null;
            }
            EntItemStruct entItemStruct2 = currentList.get(0);
            if (entItemStruct2 != null && (historyInfo = entItemStruct2.getHistoryInfo()) != null) {
                awemeId2 = historyInfo.getAwemeId();
            }
            if (awemeId != null && awemeId.equals(awemeId2)) {
                return;
            }
        }
        this.j.scrollToPosition(0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HistoryBlockV2(Fragment fragment, ViewGroup parent, LifecycleOwner rvLifecycleOwner) throws Throwable {
        C09HI c09hiI2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(rvLifecycleOwner, "rvLifecycleOwner");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(C19405010pB.LIZIZ(context)), R.layout.__res_0x7f0d2383, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.e = fragment;
        this.f = rvLifecycleOwner;
        String str = null;
        this.g = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 28));
        HistoryItemAdapterV2 historyItemAdapterV2 = new HistoryItemAdapterV2(fragment, this);
        this.h = historyItemAdapterV2;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_items);
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext(), 0));
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(historyItemAdapterV2);
        this.j = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_arrow_span);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 247));
        }
        HistoryArea historyArea = HistoryArea.TOP_ARROW;
        String strH2 = h2();
        if (fragment.isAdded() && (c09hiI2 = i2()) != null) {
            str = c09hiI2.h;
        }
        C09IE.LIZIZ(historyArea, strH2, str);
    }
}
