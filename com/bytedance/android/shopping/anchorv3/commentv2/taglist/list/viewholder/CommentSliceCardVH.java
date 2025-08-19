package com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.viewholder;

import X.C0DMV;
import X.C15PV;
import X.C15SL;
import X.C20565715Sq;
import X.C2141108Kg;
import X.C337800D5z;
import X.C357840Dtj;
import X.InterfaceC20558415Pv;
import X.InterfaceC20565515So;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.template.JsonTemplate;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.commentv2.api.SliceCellData;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes38.dex */
public abstract class CommentSliceCardVH<SliceCardView extends C2141108Kg> extends RecyclerView.ViewHolder {
    public final InterfaceC20565515So a;
    public final C15PV b;
    public final SliceCardView c;
    public C15SL d;
    public Map<String, ? extends Object> e;
    public final Lazy f;

    public final int j2(int i) {
        SlcTemplateContext templateContext;
        SliceCardView slicecardview = this.c;
        if (slicecardview != null) {
            SlcTemplateViewInfo slcTemplateViewInfo = slicecardview.a;
            if (slcTemplateViewInfo != null && (templateContext = slcTemplateViewInfo.getTemplateContext()) != null) {
                return SlcDimensExtensionsKt.slcDp(Integer.valueOf(i), templateContext.getTemplateDisplayMetrics());
            }
            return C357840Dtj.LIZIZ(Integer.valueOf(i));
        }
        return C357840Dtj.LIZIZ(Integer.valueOf(i));
    }

    public final void h2(C15SL c15sl) {
        Map<String, String> mobParams;
        Map<String, Object> data;
        int i;
        int i2;
        int maxFoldLines;
        int i3;
        SliceCellData sliceCellData;
        Map<String, String> extraParams;
        SliceCellData sliceCellData2;
        SliceCellData sliceCellData3;
        String bizData = null;
        if (c15sl != null && (sliceCellData3 = c15sl.a) != null) {
            mobParams = sliceCellData3.getMobParams();
        } else {
            mobParams = null;
        }
        this.e = mobParams;
        SliceCardView slicecardview = this.c;
        if (slicecardview != null) {
            C20565715Sq c20565715Sq = (C20565715Sq) this;
            C15SL c15sl2 = c20565715Sq.d;
            if (c15sl2 != null && (sliceCellData2 = c15sl2.a) != null) {
                bizData = sliceCellData2.getBizData();
            }
            if (bizData != null && bizData.length() != 0) {
                try {
                    List<? extends Object> listLJ = c20565715Sq.n;
                    if (listLJ == null) {
                        listLJ = StringExtensionsKt.LJ(new JSONArray(bizData));
                    }
                    CommentParams commentParamsLJI = c20565715Sq.a.LJI();
                    if (commentParamsLJI == null || !commentParamsLJI.isTagRevisionPlusExpGroup()) {
                        c20565715Sq.m2(listLJ.size());
                    }
                    c20565715Sq.o2(listLJ);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("id", Long.valueOf(c20565715Sq.a.LJJJ().getId()));
                    linkedHashMap.put("tag_type", Long.valueOf(c20565715Sq.a.LJJJ().getTagType()));
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("tabs", listLJ);
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    C15SL c15sl3 = c20565715Sq.d;
                    if (c15sl3 != null && (sliceCellData = c15sl3.a) != null && (extraParams = sliceCellData.getExtraParams()) != null) {
                        linkedHashMap3.putAll(extraParams);
                    }
                    if (c20565715Sq.j) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    linkedHashMap3.put("need_show_fold_expand_btn", Integer.valueOf(i));
                    if (!c20565715Sq.i.LIZ) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    linkedHashMap3.put("expand", Integer.valueOf(i2));
                    CommentParams commentParamsLJI2 = c20565715Sq.a.LJI();
                    if (commentParamsLJI2 != null) {
                        maxFoldLines = commentParamsLJI2.getMaxFoldLines();
                    } else {
                        maxFoldLines = 3;
                    }
                    linkedHashMap3.put("max_fold_lines", Integer.valueOf(maxFoldLines));
                    linkedHashMap3.put("screen_width", Integer.valueOf(ScreenUtils.getScreenWidth2Dp()));
                    String strLJJJJIZL = c20565715Sq.a.LJJJJIZL();
                    if (strLJJJJIZL == null) {
                        strLJJJJIZL = "";
                    }
                    linkedHashMap3.put("sku_params", strLJJJJIZL);
                    InterfaceC20558415Pv interfaceC20558415Pv = c20565715Sq.g;
                    if (interfaceC20558415Pv != null && interfaceC20558415Pv.LJIIJ(c20565715Sq.a.LJJIII())) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    linkedHashMap3.put("is_multi_sku", Integer.valueOf(i3));
                    linkedHashMap2.put("extra_params", linkedHashMap3);
                    linkedHashMap2.put("selected_tab", linkedHashMap);
                    data = JsonTemplate.Companion.buildDataCtx(linkedHashMap2, "data");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.tag1.lis.vie.com105", "bud", "org/json/JSONException", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                    data = new LinkedHashMap<>();
                }
            } else {
                data = new LinkedHashMap<>();
            }
            String uniqueNodeId = c20565715Sq.a.LJJJJIZL();
            if (uniqueNodeId == null || uniqueNodeId.length() == 0) {
                uniqueNodeId = "root_init";
            }
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(uniqueNodeId, "uniqueNodeId");
            SlcTemplateViewInfo slcTemplateViewInfo = slicecardview.a;
            if (slcTemplateViewInfo != null) {
                slcTemplateViewInfo.bindData(data, uniqueNodeId);
            }
        }
        SliceCardView slicecardview2 = this.c;
        if (slicecardview2 != null) {
            ExtensionsKt.visible(slicecardview2);
        }
    }

    public final void i2(String event, Map<?, ?> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        C337800D5z c337800D5z = new C337800D5z(event);
        c337800D5z.a = map;
        c337800D5z.c = this.e;
        c337800D5z.b = (Map) this.f.getValue();
        C0DMV.LIZIZ(c337800D5z, this.itemView.getContext(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentSliceCardVH(InterfaceC20565515So viewModel, C15PV c15pv, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = viewModel;
        this.b = c15pv;
        this.c = (SliceCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yi4);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((CommentSliceCardVH) this, 42));
    }
}
