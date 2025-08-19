package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1320800kMl;
import X.C2249061Cth;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.service.models.ProductBottomBarExtra;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.SimilarProductEntranceInfo;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.ugc.aweme.StandardBarInfoStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class FeedBottomGoodsListPresenter extends FeedBottomBasePresenter {
    public StandardBarInfoStruct s;

    /* renamed from: t, reason: collision with root package name */
    public ProductBottomBarExtra f10020t;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f060095;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final String LJJJJLI() {
        return BottomBarName.GOODS_LIST.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIJ() {
        String aid;
        Long l;
        String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) getQuery().LJIIJ(R.id.kk0).LJJIJIL());
        String str = this.h;
        if (str == null) {
            str = "";
        }
        String strLJJJJLI = LJJJJLI();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
            aid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            l = awemeLJJIJLIJ2.authorUserId;
        } else {
            l = null;
        }
        C1320800kMl.LIZJ(str, strLJJJJLI, aid, String.valueOf(l), null, new ALambdaS153S1100000_28(strLIZLLL, this, 4));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIJILLIZJL() {
        String aid;
        Long l;
        String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) getQuery().LJIIJ(R.id.kk0).LJJIJIL());
        String str = this.h;
        if (str == null) {
            str = "";
        }
        String strLJJJJLI = LJJJJLI();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
            aid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            l = awemeLJJIJLIJ2.authorUserId;
        } else {
            l = null;
        }
        C1320800kMl.LJ(str, strLJJJJLI, aid, String.valueOf(l), strLIZLLL, "", null, new ALambdaS912S0100000_28(this, 122));
    }

    public final void LJJLIIIJLJLI(EventMapBuilder eventMapBuilder) {
        Integer tagLevel;
        String tagName;
        String tagName2;
        String tagName3;
        HashMap<? extends String, ? extends String> map = new HashMap<>();
        String str = "";
        map.put("product_label", "");
        map.put("topic_label", "");
        map.put("ugc_label", "");
        ProductBottomBarExtra productBottomBarExtra = this.f10020t;
        if (productBottomBarExtra != null && (tagLevel = productBottomBarExtra.getTagLevel()) != null) {
            if (tagLevel.intValue() != 0 && tagLevel.intValue() != 1) {
                if (tagLevel.intValue() == 3) {
                    ProductBottomBarExtra productBottomBarExtra2 = this.f10020t;
                    if (productBottomBarExtra2 != null && (tagName3 = productBottomBarExtra2.getTagName()) != null) {
                        str = tagName3;
                    }
                    map.put("topic_label", str);
                } else if (tagLevel.intValue() == 2) {
                    ProductBottomBarExtra productBottomBarExtra3 = this.f10020t;
                    if (productBottomBarExtra3 != null && (tagName2 = productBottomBarExtra3.getTagName()) != null) {
                        str = tagName2;
                    }
                    map.put("ugc_label", str);
                }
            } else {
                ProductBottomBarExtra productBottomBarExtra4 = this.f10020t;
                if (productBottomBarExtra4 != null && (tagName = productBottomBarExtra4.getTagName()) != null) {
                    str = tagName;
                }
                map.put("product_label", str);
            }
        }
        eventMapBuilder.appendParam(map);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIIJ(View view) throws JSONException {
        Aweme awemeLJJIJLIJ;
        SimilarProductEntranceInfo similarProductEntranceInfo;
        Integer tagLevel;
        String tagName;
        String tagName2;
        String tagName3;
        StandardBarInfoStruct standardBarInfoStruct = this.s;
        if (standardBarInfoStruct != null) {
            JSONObject jSONObject = new JSONObject();
            String str = "";
            jSONObject.put("product_label", "");
            jSONObject.put("ugc_label", "");
            jSONObject.put("topic_label", "");
            ProductBottomBarExtra productBottomBarExtra = this.f10020t;
            String labelName = null;
            if (productBottomBarExtra != null && (tagLevel = productBottomBarExtra.getTagLevel()) != null) {
                if (tagLevel.intValue() != 0 && tagLevel.intValue() != 1) {
                    if (tagLevel.intValue() == 3) {
                        ProductBottomBarExtra productBottomBarExtra2 = this.f10020t;
                        if (productBottomBarExtra2 != null && (tagName3 = productBottomBarExtra2.getTagName()) != null) {
                            str = tagName3;
                        }
                        jSONObject.put("topic_label", str);
                    } else if (tagLevel.intValue() == 2) {
                        ProductBottomBarExtra productBottomBarExtra3 = this.f10020t;
                        if (productBottomBarExtra3 != null && (tagName2 = productBottomBarExtra3.getTagName()) != null) {
                            str = tagName2;
                        }
                        jSONObject.put("ugc_label", str);
                    }
                } else {
                    ProductBottomBarExtra productBottomBarExtra4 = this.f10020t;
                    if (productBottomBarExtra4 != null && (tagName = productBottomBarExtra4.getTagName()) != null) {
                        str = tagName;
                    }
                    jSONObject.put("product_label", str);
                }
            }
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && awemeLJJIJLIJ2.getSimilarProductEntranceInfo() != null && (awemeLJJIJLIJ = LJJIJLIJ()) != null && (similarProductEntranceInfo = awemeLJJIJLIJ.getSimilarProductEntranceInfo()) != null) {
                similarProductEntranceInfo.setHasClickedBottomBar(Boolean.TRUE);
            }
            Uri.Builder builderBuildUpon = Uri.parse(standardBarInfoStruct.appletSchema).buildUpon();
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("enter_from", this.h);
            ProductBottomBarExtra productBottomBarExtra5 = this.f10020t;
            if (productBottomBarExtra5 != null) {
                labelName = productBottomBarExtra5.getLabelName();
            }
            builderAppendQueryParameter.appendQueryParameter("label_name", labelName).appendQueryParameter("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJIIIZ(builderBuildUpon.build().toString());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        StandardBarInfoStruct standardBarInfoStruct;
        String str;
        List<StandardBarInfoStruct> list;
        Object next;
        Intrinsics.checkNotNullParameter(view, "view");
        if (LJJIJLIJ() == null) {
            return;
        }
        super.LJJJIL(view, qModel);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str2 = null;
        if (awemeLJJIJLIJ != null && (list = awemeLJJIJLIJ.standardBarInfoList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    StandardBarInfoStruct standardBarInfoStruct2 = (StandardBarInfoStruct) next;
                    if (standardBarInfoStruct2.standardBarId == 1 && standardBarInfoStruct2.bizScene == 7) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            standardBarInfoStruct = (StandardBarInfoStruct) next;
        } else {
            standardBarInfoStruct = null;
        }
        this.s = standardBarInfoStruct;
        try {
            Gson gson = new Gson();
            StandardBarInfoStruct standardBarInfoStruct3 = this.s;
            if (standardBarInfoStruct3 == null || (str = standardBarInfoStruct3.extra) == null) {
                str = "";
            }
            this.f10020t = (ProductBottomBarExtra) gson.fromJson(str, ProductBottomBarExtra.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee367", "oasbi", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e.toString());
        }
        getQuery().LJIL(R.id.kj8, new ALambdaS912S0100000_28(this, BuildConfig.VERSION_CODE));
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
        StandardBarInfoStruct standardBarInfoStruct4 = this.s;
        if (standardBarInfoStruct4 != null) {
            str2 = standardBarInfoStruct4.title;
        }
        asyncQueryLJIIJ.LJJIII(str2);
        getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
    }
}
