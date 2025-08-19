package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.C874120YAt;
import X.C898510Z6o;
import X.C899370Z9w;
import X.C899380Z9x;
import X.InterfaceC887880Ylb;
import X.InterfaceC894640YwV;
import X.InterfaceC898000Z4p;
import X.InterfaceC898080Z4x;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCommentFilterViewHolder extends AbsSearchViewHolder {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f9448m = 0;
    public final TextView h;
    public final TextView i;
    public C899380Z9x j;
    public C874120YAt k;
    public final Lazy l;

    public final void s2() {
        int i;
        C899380Z9x c899380Z9x = this.j;
        if (c899380Z9x != null) {
            i = c899380Z9x.LIZ;
        } else {
            i = 0;
        }
        if (i == 0) {
            TextViewCompat.setTextAppearance(this.h, R.style.__res_0x7f120a90);
            TextViewCompat.setTextAppearance(this.i, R.style.__res_0x7f120a91);
        } else {
            TextViewCompat.setTextAppearance(this.h, R.style.__res_0x7f120a91);
            TextViewCompat.setTextAppearance(this.i, R.style.__res_0x7f120a90);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCommentFilterViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_a_res_0x7f0ab7ee);
        this.h = textView;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_b_res_0x7f0ab7ef);
        this.i = textView2;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 397));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 1862));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 1863));
    }

    public final void t2(int i) {
        C898510Z6o c898510Z6oH;
        CopyOnWriteArrayList<FeedStructModel> children;
        String strLIZJ;
        String asString;
        TreeEditApi treeEditApi;
        Map<String, String> nextPage;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        JsonPrimitive asJsonPrimitive;
        Object next;
        C898510Z6o c898510Z6o;
        C874120YAt c874120YAt;
        Object next2;
        Map<String, String> nextPage2;
        JsonObject asJsonObject2;
        String asString2;
        JsonElement jsonElement2;
        C899380Z9x c899380Z9x = this.j;
        if (c899380Z9x != null && c899380Z9x.LIZ != i) {
            c899380Z9x.LIZ = i;
            s2();
            C899380Z9x c899380Z9x2 = this.j;
            if (c899380Z9x2 != null) {
                C899370Z9w c899370Z9w = c899380Z9x2.LIZIZ;
                String asString3 = null;
                if (c899370Z9w == null) {
                    C874120YAt c874120YAt2 = this.k;
                    if (c874120YAt2 != null) {
                        Iterator<T> it = c874120YAt2.LIZIZ().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof InterfaceC898000Z4p) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (!(next instanceof InterfaceC898000Z4p)) {
                            next = null;
                        }
                        InterfaceC898000Z4p interfaceC898000Z4p = (InterfaceC898000Z4p) next;
                        if (interfaceC898000Z4p != null) {
                            Object data = interfaceC898000Z4p.getData("/aweme/v2/search/general/single/");
                            if ((data instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) data) != null && (c874120YAt = this.k) != null) {
                                Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                        if (next2 instanceof InterfaceC894640YwV) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                if (!(next2 instanceof InterfaceC894640YwV)) {
                                    next2 = null;
                                }
                                InterfaceC894640YwV interfaceC894640YwV = (InterfaceC894640YwV) next2;
                                if (interfaceC894640YwV != null) {
                                    interfaceC894640YwV.LLL(c898510Z6o);
                                    List<FeedStructModel> flatList = c898510Z6o.getFlatList();
                                    BusinessConfig businessConfig = c898510Z6o.c;
                                    if (businessConfig != null) {
                                        nextPage2 = businessConfig.getNextPage();
                                    } else {
                                        nextPage2 = null;
                                    }
                                    JsonObject businessConfigJson = c898510Z6o.getBusinessConfigJson();
                                    if (businessConfigJson != null) {
                                        asJsonObject2 = businessConfigJson.getAsJsonObject("next_page");
                                    } else {
                                        asJsonObject2 = null;
                                    }
                                    JsonObject businessConfigJson2 = c898510Z6o.getBusinessConfigJson();
                                    if (businessConfigJson2 != null && (jsonElement2 = businessConfigJson2.get("backtrace")) != null) {
                                        asString2 = jsonElement2.getAsString();
                                    } else {
                                        asString2 = null;
                                    }
                                    c899370Z9w = new C899370Z9w(flatList, nextPage2, asJsonObject2, asString2);
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) this.l.getValue();
                if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null) {
                    List<FeedStructModel> list = c899370Z9w.LIZ;
                    FeedStructModel struct = c898510Z6oH.getStruct();
                    if (struct != null && (children = struct.getChildren()) != null) {
                        for (int i2 = 0; i2 < children.size(); i2++) {
                            RenderInfoItem renderInfoItem = children.get(i2).getRenderInfoItem();
                            if (renderInfoItem != null) {
                                strLIZJ = renderInfoItem.LIZJ();
                            } else {
                                strLIZJ = null;
                            }
                            if (Intrinsics.areEqual(strLIZJ, "0")) {
                                JsonObject jsonObjectLIZ = renderInfoItem.LIZ();
                                if (jsonObjectLIZ != null && (asJsonPrimitive = jsonObjectLIZ.getAsJsonPrimitive("type")) != null) {
                                    asString = asJsonPrimitive.getAsString();
                                } else {
                                    asString = null;
                                }
                                if (Intrinsics.areEqual(asString, "100018")) {
                                    InterfaceC898080Z4x flatListHelper = c898510Z6oH.getFlatListHelper();
                                    if ((flatListHelper instanceof TreeEditApi) && (treeEditApi = (TreeEditApi) flatListHelper) != null) {
                                        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApi.LIZ(struct);
                                        int i3 = i2 + 1;
                                        int size = children.size();
                                        ArrayList arrayList = new ArrayList();
                                        List<FeedStructModel> listSubList = children.subList(i3, size);
                                        Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                                        arrayList.addAll(listSubList);
                                        if (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LJIIIIZZ(i3, size, list)) {
                                            BusinessConfig businessConfig2 = c898510Z6oH.c;
                                            if (businessConfig2 != null) {
                                                nextPage = businessConfig2.getNextPage();
                                            } else {
                                                nextPage = null;
                                            }
                                            JsonObject businessConfigJson3 = c898510Z6oH.getBusinessConfigJson();
                                            if (businessConfigJson3 != null) {
                                                asJsonObject = businessConfigJson3.getAsJsonObject("next_page");
                                            } else {
                                                asJsonObject = null;
                                            }
                                            JsonObject businessConfigJson4 = c898510Z6oH.getBusinessConfigJson();
                                            if (businessConfigJson4 != null && (jsonElement = businessConfigJson4.get("backtrace")) != null) {
                                                asString3 = jsonElement.getAsString();
                                            }
                                            BusinessConfig businessConfig3 = c898510Z6oH.c;
                                            if (businessConfig3 != null) {
                                                businessConfig3.setNextPage(c899370Z9w.LIZIZ);
                                            }
                                            JsonObject jsonObject = c899370Z9w.LIZJ;
                                            JsonObject businessConfigJson5 = c898510Z6oH.getBusinessConfigJson();
                                            if (businessConfigJson5 != null) {
                                                if (jsonObject == null) {
                                                    businessConfigJson5.remove("next_page");
                                                } else {
                                                    businessConfigJson5.add("next_page", jsonObject);
                                                }
                                            }
                                            String str = c899370Z9w.LIZLLL;
                                            JsonObject businessConfigJson6 = c898510Z6oH.getBusinessConfigJson();
                                            if (businessConfigJson6 != null) {
                                                if (str == null) {
                                                    businessConfigJson6.remove("backtrace");
                                                } else {
                                                    businessConfigJson6.addProperty("backtrace", str);
                                                }
                                            }
                                            c899380Z9x2.LIZIZ = new C899370Z9w(arrayList, nextPage, asJsonObject, asString3);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
