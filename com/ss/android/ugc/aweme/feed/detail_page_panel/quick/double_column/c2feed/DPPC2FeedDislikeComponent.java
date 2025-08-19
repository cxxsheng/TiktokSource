package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed;

import X.C0ME3;
import X.C1031950cqs;
import X.C1B63;
import X.C1B8J;
import X.C1BBL;
import X.C2291461Eft;
import X.C513920Jyt;
import X.C554160Lhb;
import X.InterfaceC2203121B4h;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dislike.api.DislikeApiImpl;
import com.ss.android.ugc.aweme.dislike.model.DislikeDimension;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.ugc.aweme.DislikeEntityStructOpt;
import com.ss.ugc.aweme.DislikeStructOpt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes20.dex */
public final class DPPC2FeedDislikeComponent extends C1B8J {
    public final DetailPagePanelParams b;
    public boolean c;

    @Override // X.C1B8J
    public final void LJIJ() {
    }

    @Override // X.C1B8J
    public final void LJIL() {
    }

    @Override // X.C1B8J
    public final void onResume() {
        LJJIIJZLJL();
    }

    public final void LJJIIJZLJL() {
        RecyclerView recyclerView;
        if (this.c) {
            this.c = false;
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                new C2291461Eft(recyclerView);
            }
            C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
            if (c1b632 != null) {
                c1b632.LJ();
            }
        }
    }

    public DPPC2FeedDislikeComponent(DetailPagePanelParams dppParams) {
        Intrinsics.checkNotNullParameter(dppParams, "dppParams");
        this.b = dppParams;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        MutableLiveData<List<String>> mutableLiveData;
        QArchLiveData<Unit> qArchLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1BBL.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new Function1<C1BBL, Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed.DPPC2FeedDislikeComponent$onViewCreated$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1BBL c1bbl) {
                ArrayList arrayList;
                String str;
                int i;
                C1BBL event = c1bbl;
                Intrinsics.checkNotNullParameter(event, "event");
                Aweme aweme = event.LIZ.LIZ;
                DPPC2FeedDislikeComponent dPPC2FeedDislikeComponent = this.this$0;
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                InterfaceC2203121B4h dataContext = dPPC2FeedDislikeComponent.LJIILIIL().getDataContext();
                int i2 = -1;
                int i3 = 0;
                for (Aweme aweme2 : dataContext) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(aweme2.getAid(), aid)) {
                        i2 = i3;
                    }
                    i3 = i4;
                }
                if (i2 != -1) {
                    dataContext.remove(i2);
                    dPPC2FeedDislikeComponent.c = true;
                    dPPC2FeedDislikeComponent.LJJIIJZLJL();
                }
                Aweme aweme3 = this.this$0.b.getAweme();
                FragmentActivity activity = this.this$0.b.fragment.getActivity();
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(event.LIZ.LIZIZ.getKey());
                if (activity != null && aweme3 != null) {
                    String aid2 = aweme.getAid();
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    ArrayList arrayList2 = new ArrayList();
                    List<DislikeStructOpt> list = aweme.dislikeDimensionListV2;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            List<DislikeEntityStructOpt> list2 = ((DislikeStructOpt) it.next()).entitys;
                            if (list2 != null) {
                                for (DislikeEntityStructOpt dislikeEntityStructOpt : list2) {
                                    int i5 = dislikeEntityStructOpt.dimensionId;
                                    String str2 = dislikeEntityStructOpt.serverExtra;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    String str3 = dislikeEntityStructOpt.enName;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    arrayList2.add(new DislikeDimension(i5, str2, str3));
                                }
                            }
                        }
                    }
                    C1031950cqs c1031950cqs = new C1031950cqs(activity, aweme3, aid2, "long_press", false, arrayList2, 3840);
                    if (intOrNull != null) {
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(intOrNull);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        if (listListOf != null) {
                            Iterator it2 = listListOf.iterator();
                            while (it2.hasNext()) {
                                int iIntValue = ((Number) it2.next()).intValue();
                                if (!linkedHashMap2.containsKey(Integer.valueOf(c1031950cqs.LJII.get(iIntValue).getDimension_id()))) {
                                    linkedHashMap2.put(Integer.valueOf(c1031950cqs.LJII.get(iIntValue).getDimension_id()), CollectionsKt__CollectionsKt.mutableListOf(c1031950cqs.LJII.get(iIntValue).getServer_extra()));
                                } else {
                                    List list3 = (List) linkedHashMap2.get(Integer.valueOf(c1031950cqs.LJII.get(iIntValue).getDimension_id()));
                                    if (list3 != null) {
                                        list3.add(c1031950cqs.LJII.get(iIntValue).getServer_extra());
                                    }
                                    linkedHashMap2.get(Integer.valueOf(c1031950cqs.LJII.get(iIntValue).getDimension_id()));
                                    if (list3 != null) {
                                        linkedHashMap2.put(Integer.valueOf(c1031950cqs.LJII.get(iIntValue).getDimension_id()), list3);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        for (Map.Entry entry : linkedHashMap2.entrySet()) {
                            int iIntValue2 = ((Number) entry.getKey()).intValue();
                            Object value = entry.getValue();
                            linkedHashMap.put("dimension_id", String.valueOf(iIntValue2));
                            linkedHashMap.put("server_extras", value);
                            String json = Json.INSTANCE.toJson(linkedHashMap);
                            if (json != null) {
                                arrayList.add(json);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    Aweme aweme4 = c1031950cqs.LIZIZ;
                    String str4 = c1031950cqs.LIZLLL;
                    String str5 = c1031950cqs.LJ;
                    if (Intrinsics.areEqual(str5, "click_share_button")) {
                        str = "dislike_button";
                    } else {
                        str = "long_press";
                    }
                    if (Intrinsics.areEqual(c1031950cqs.LJ, "click_share_button")) {
                        i = 5;
                    } else {
                        i = 2;
                    }
                    DislikeApiImpl.LIZ(aweme4, str4, str5, arrayList, str, i, c1031950cqs.LIZIZ());
                    DuxToast.showToast(activity, R.string.__res_0x7f111a5f, (Drawable) null);
                } else {
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "反馈成功");
                }
                return Unit.INSTANCE;
            }
        });
        DetailPagePanelViewModel detailPagePanelViewModelLLIIJI = this.b.LLIIJI();
        if (detailPagePanelViewModelLLIIJI != null && (qArchLiveData = detailPagePanelViewModelLLIIJI.s) != null) {
            qArchLiveData.observe(LJIILIIL().getFragment(), new C513920Jyt(new ALambdaS910S0100000_26(this, 139)));
        }
        C554160Lhb c554160Lhb = (C554160Lhb) this.b.C.getValue();
        if (c554160Lhb != null && (mutableLiveData = c554160Lhb.d) != null) {
            mutableLiveData.observe(LJIILIIL().getFragment(), new C513920Jyt(new ALambdaS897S0100000_13(this, BalanceExecutionNormalLow.ID)));
        }
    }
}
