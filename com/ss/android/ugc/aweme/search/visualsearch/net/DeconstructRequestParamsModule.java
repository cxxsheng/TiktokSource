package com.ss.android.ugc.aweme.search.visualsearch.net;

import X.C0YSH;
import X.C0Z14;
import X.C0ZHL;
import X.C1183710gne;
import X.C1189990gxm;
import X.C1195720h71;
import X.C899580ZAr;
import X.C899600ZAt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsConfig;
import com.ss.android.ugc.aweme.keyword.SearchEditTextViewModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.visualsearch.model.BBox;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import com.ss.android.ugc.aweme.search.visualsearch.model.MobParams;
import com.ss.android.ugc.aweme.search.visualsearch.model.ResultPageConfig;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextSearchEnterParams;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class DeconstructRequestParamsModule extends C1183710gne {
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12210m;
    public final Lazy n;

    public final C1189990gxm K0() {
        return (C1189990gxm) this.f12210m.getValue();
    }

    public DeconstructRequestParamsModule(RequestParamsConfig requestParamsConfig) {
        super(requestParamsConfig);
        this.f12210m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1049));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1048));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1183710gne, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsModule, X.C0Z4L
    public final void LLLLLZL(RequestType requestType, ResponseType responseType, Map<String, Object> params) throws JSONException {
        boolean z;
        String searchFrom;
        VisualTextSearchEnterParams visualTextSearchEnterParams;
        MobParams mobParams;
        String groupId;
        String authorId;
        Fragment fragment;
        DeconstructEntity deconstructEntityYk1;
        VisualTextSearchEnterParams visualTextSearchEnterParams2;
        ResultPageConfig resultPageConfig;
        Map<String, String> requestPassThroughParams;
        Set<Map.Entry<String, String>> setEntrySet;
        Object obj;
        String string;
        FragmentActivity fragmentActivity;
        String query;
        Fragment fragment2;
        SearchResultParam searchResultParam;
        SearchResultParam searchResultParam2;
        String str;
        String string2;
        VisualTextSearchEnterParams visualTextSearchEnterParams3;
        MobParams mobParams2;
        VisualTextSearchEnterParams visualTextSearchEnterParams4;
        MobParams mobParams3;
        String str2;
        String enterFromSecond;
        VisualTextSearchEnterParams visualTextSearchEnterParams5;
        MobParams mobParams4;
        String str3;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LLLLLZL(requestType, responseType, params);
        params.put("search_channel", "aweme_general");
        params.put("need_chunk", 0);
        Object obj2 = params.get("enter_from_second");
        if ((obj2 instanceof String) && (str3 = (String) obj2) != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str4 = "";
        if (z) {
            C1189990gxm c1189990gxmK0 = K0();
            if (c1189990gxmK0 == null || (visualTextSearchEnterParams5 = c1189990gxmK0.a) == null || (mobParams4 = visualTextSearchEnterParams5.getMobParams()) == null || (enterFromSecond = mobParams4.getEnterFromSecond()) == null) {
                enterFromSecond = "";
            }
            params.put("enter_from_second", enterFromSecond);
        }
        Object obj3 = params.get("search_source");
        if (!(obj3 instanceof String) || (str2 = (String) obj3) == null || str2.length() == 0 || Intrinsics.areEqual(params.get("search_source"), "switch_tab")) {
            C1189990gxm c1189990gxmK02 = K0();
            if (c1189990gxmK02 == null || (visualTextSearchEnterParams = c1189990gxmK02.a) == null || (mobParams = visualTextSearchEnterParams.getMobParams()) == null || (searchFrom = mobParams.getSearchFrom()) == null) {
                searchFrom = "";
            }
            params.put("search_source", searchFrom);
        }
        C1189990gxm c1189990gxmK03 = K0();
        if (c1189990gxmK03 == null || (visualTextSearchEnterParams4 = c1189990gxmK03.a) == null || (mobParams3 = visualTextSearchEnterParams4.getMobParams()) == null || (groupId = mobParams3.getGroupId()) == null) {
            groupId = "";
        }
        params.put("from_group_id", groupId);
        C1189990gxm c1189990gxmK04 = K0();
        if (c1189990gxmK04 == null || (visualTextSearchEnterParams3 = c1189990gxmK04.a) == null || (mobParams2 = visualTextSearchEnterParams3.getMobParams()) == null || (authorId = mobParams2.getAuthorId()) == null) {
            authorId = "";
        }
        params.put("from_author_id", authorId);
        params.put("query_correct_type", 0);
        RequestType requestType2 = RequestType.REFRESH;
        if (requestType == requestType2) {
            Object obj4 = params.get("search_source");
            if (obj4 != null) {
                string2 = obj4.toString();
            } else {
                string2 = null;
            }
            this.l = string2;
        } else {
            String str5 = this.l;
            if (str5 != null) {
                params.put("search_source", str5);
            }
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ != null && (searchResultParam2 = c0z14LIZ.a) != null) {
            Object obj5 = params.get("search_source");
            if (obj5 instanceof String) {
                str = (String) obj5;
            } else {
                str = null;
            }
            searchResultParam2.setSearchFrom(str);
        }
        C1189990gxm c1189990gxmK05 = K0();
        if (c1189990gxmK05 != null) {
            deconstructEntityYk1 = c1189990gxmK05.Yk1();
        } else {
            deconstructEntityYk1 = null;
        }
        if (deconstructEntityYk1 != null && (query = deconstructEntityYk1.getQuery()) != null) {
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                fragment2 = c0zhlB02.LIZIZ;
            } else {
                fragment2 = null;
            }
            C0Z14 c0z14LIZ2 = C0YSH.LIZ(fragment2);
            if (c0z14LIZ2 != null && (searchResultParam = c0z14LIZ2.a) != null) {
                searchResultParam.setKeyword(query);
            }
            params.put("keyword", query);
            String searchChannel = deconstructEntityYk1.getSearchChannel();
            if (searchChannel == null) {
                searchChannel = "";
            }
            params.put("search_channel", searchChannel);
            String imageUrl = deconstructEntityYk1.getImageUrl();
            if (imageUrl == null) {
                imageUrl = "";
            }
            params.put("image_url", imageUrl);
            if (deconstructEntityYk1.getBbox() == null) {
                params.put("detection", "");
            } else {
                BBox bbox = deconstructEntityYk1.getBbox();
                if (bbox != null) {
                    params.put("detection", C1195720h71.LIZLLL(C1195720h71.LIZIZ(bbox)));
                }
            }
            JSONObject jSONObject = new JSONObject();
            String entity = deconstructEntityYk1.getEntity();
            if (entity == null) {
                entity = "";
            }
            jSONObject.put("entity", entity);
            String reason = deconstructEntityYk1.getReason();
            if (reason == null) {
                reason = "";
            }
            jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
            String extra = deconstructEntityYk1.getExtra();
            if (extra != null) {
                str4 = extra;
            }
            jSONObject.put(MiPushMessage.KEY_EXTRA, str4);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C1189990gxm c1189990gxmK06 = K0();
            if (c1189990gxmK06 != null) {
                c1189990gxmK06.l = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            params.put("client_engine_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        if (requestType == requestType2 && (obj = params.get("keyword")) != null && (string = obj.toString()) != null) {
            C899600ZAt c899600ZAt = (C899600ZAt) this.n.getValue();
            if (c899600ZAt != null) {
                c899600ZAt.LIZ(new C899580ZAr(string, null, null, 6));
            }
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null && (fragmentActivity = c0zhlB03.LIZJ) != null) {
                ((SearchEditTextViewModel) ViewModelProviders.of(fragmentActivity).get(SearchEditTextViewModel.class)).Yk1().setValue(string);
            }
        }
        C1189990gxm c1189990gxmK07 = K0();
        if (c1189990gxmK07 != null && (visualTextSearchEnterParams2 = c1189990gxmK07.a) != null && (resultPageConfig = visualTextSearchEnterParams2.getResultPageConfig()) != null && (requestPassThroughParams = resultPageConfig.getRequestPassThroughParams()) != null && (setEntrySet = requestPassThroughParams.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object value = entry.getValue();
                if (value != null) {
                    params.put(entry.getKey(), value);
                }
            }
        }
    }
}
