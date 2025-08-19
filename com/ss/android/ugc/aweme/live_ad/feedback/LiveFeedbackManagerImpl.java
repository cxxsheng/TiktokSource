package com.ss.android.ugc.aweme.live_ad.feedback;

import X.C1478005jj;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveFeedbackManager;
import com.bytedance.android.livehostapi.business.depend.livead.model.LiveFeedbackParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.live_ad.ab.LiveFeedbackOptionsViewAB;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public final class LiveFeedbackManagerImpl implements ILiveFeedbackManager {
    public static final Gson LJI = GsonProvider.CC.get().getGson();
    public final LiveFeedbackParams LIZ;
    public ViewGroup LIZIZ;
    public ViewGroup LIZJ;
    public List<AdFeedbackTag> LIZLLL;
    public DmtTextView LJ;
    public C1478005jj LJFF;

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveFeedbackManager
    public final boolean enableOptionsStyle() {
        return ((Boolean) LiveFeedbackOptionsViewAB.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveFeedbackManager
    public final void showFeedbackView() {
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.LIZJ;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
    }

    public LiveFeedbackManagerImpl(LiveFeedbackParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveFeedbackManager
    public final boolean addFeedbackView(View view, ViewGroup optionsParent, List<View> optionsShouldShowViews, JSONArray jSONArray, JSONArray jSONArray2, ILiveFeedbackManager.Callback callback) throws Throwable {
        Unit unit;
        Unit unit2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        Intrinsics.checkNotNullParameter(optionsParent, "optionsParent");
        Intrinsics.checkNotNullParameter(optionsShouldShowViews, "optionsShouldShowViews");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (view == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (jSONArray != null) {
            try {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                    AdFeedbackTag adFeedbackTag = (AdFeedbackTag) LJI.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), AdFeedbackTag.class);
                    Intrinsics.checkNotNull(adFeedbackTag);
                    arrayList2.add(adFeedbackTag);
                }
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.fee2.liv262", "gelivfeetag1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            unit = null;
        }
        Result.m1866constructorimpl(unit);
        if (jSONArray2 != null) {
            try {
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i2);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "this.getJSONObject(i)");
                    AdFeedbackTag adFeedbackTag2 = (AdFeedbackTag) LJI.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), AdFeedbackTag.class);
                    Intrinsics.checkNotNull(adFeedbackTag2);
                    arrayList.add(adFeedbackTag2);
                }
                unit2 = Unit.INSTANCE;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.liv9.fee2.liv262", "gelivfeetag1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        } else {
            unit2 = null;
        }
        Result.m1866constructorimpl(unit2);
        ArrayList arrayList3 = new ArrayList();
        if (!arrayList2.isEmpty()) {
            AdFeedbackTag adFeedbackTag3 = new AdFeedbackTag();
            adFeedbackTag3.setName("我不喜欢");
            arrayList3.add(adFeedbackTag3);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(it.next());
            }
        }
        if (!arrayList.isEmpty()) {
            AdFeedbackTag adFeedbackTag4 = new AdFeedbackTag();
            adFeedbackTag4.setName("我要反馈");
            arrayList3.add(adFeedbackTag4);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(it2.next());
            }
        }
        this.LIZLLL = arrayList3;
        if (arrayList3.isEmpty()) {
            return false;
        }
        Context context = optionsParent.getContext();
        DmtTextView dmtTextView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0919, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            viewGroup = null;
        }
        this.LIZIZ = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0918, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        } else {
            viewGroup2 = null;
        }
        this.LIZJ = viewGroup2;
        ViewGroup viewGroup4 = this.LIZIZ;
        if (viewGroup4 == null || viewGroup2 == null) {
            return false;
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.oz__res_0x7f0a63eb);
        ViewGroup viewGroup5 = this.LIZJ;
        if (viewGroup5 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.o0a);
        }
        this.LJ = dmtTextView;
        C1478005jj c1478005jj = new C1478005jj();
        this.LJFF = c1478005jj;
        List<AdFeedbackTag> list = this.LIZLLL;
        Intrinsics.checkNotNull(list);
        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(this, 287);
        Intrinsics.checkNotNullParameter(list, "list");
        c1478005jj.b = list;
        c1478005jj.c.clear();
        c1478005jj.a = aLambdaS886S0100000_2;
        c1478005jj.notifyDataSetChanged();
        if (recyclerView != null) {
            recyclerView.setAdapter(this.LJFF);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 2, 1, false);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.05jY
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i3) {
                    Integer numValueOf;
                    C1478005jj c1478005jj2 = this.LIZ.LJFF;
                    if (c1478005jj2 != null && (numValueOf = Integer.valueOf(c1478005jj2.getItemViewType(i3))) != null) {
                        if (numValueOf.intValue() == 0) {
                            return 2;
                        }
                        numValueOf.intValue();
                        return 1;
                    }
                    return 1;
                }
            });
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        DmtTextView dmtTextView2 = this.LJ;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS16S0200000_2(this, callback, 740));
        }
        ViewGroup viewGroup6 = this.LIZIZ;
        if (viewGroup6 != null) {
            viewGroup6.setVisibility(8);
        }
        ViewGroup viewGroup7 = this.LIZJ;
        if (viewGroup7 != null) {
            viewGroup7.setVisibility(8);
        }
        ViewGroup viewGroup8 = this.LIZIZ;
        if (viewGroup8 != null) {
            optionsParent.addView(viewGroup8);
            optionsShouldShowViews.add(viewGroup8);
        }
        ViewGroup viewGroup9 = this.LIZJ;
        if (viewGroup9 != null && (view instanceof ViewGroup) && (viewGroup3 = (ViewGroup) view) != null) {
            viewGroup3.addView(viewGroup9);
        }
        return true;
    }
}
