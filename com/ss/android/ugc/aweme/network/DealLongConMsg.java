package com.ss.android.ugc.aweme.network;

import X.C011C;
import X.C10RI;
import X.C19282510Pc;
import X.C19282610Pd;
import X.C19282810Pf;
import X.C19282910Pg;
import X.C2226908hE;
import X.C415230G9u;
import X.C853780XUn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.collection.CollectCategoryViewModel;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectDotDataCenter;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.FollowCollectFoldersDataCenter;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class DealLongConMsg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C19282810Pf c19282810Pf) {
        String str;
        if (c19282810Pf == null) {
            return;
        }
        try {
            Lazy lazy = FollowCollectFoldersDataCenter.LIZ;
            FollowCollectFoldersDataCenter.LIZ(c19282810Pf.LJ());
            if (c19282810Pf.LIZJ()) {
                str = "bubble";
            } else {
                str = "point";
            }
            C19282510Pc c19282510Pc = new C19282510Pc();
            c19282510Pc.LIZ = CollectionType.FavoriteFollowedCollectionType.getClientType();
            c19282510Pc.LIZIZ = c19282810Pf.LIZJ();
            c19282510Pc.LIZLLL = c19282810Pf.LIZLLL();
            LIZLLL(new ALambdaS869S0100000_38(new C853780XUn(str, 0, c19282810Pf.LIZ(), c19282810Pf.LIZIZ(), c19282510Pc, 18), 454));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.n.dea", "hcol1dotlonms", "java/lang/Throwable", ProfileManager.VERSION);
            C10RI.LIZIZ(th);
        }
    }

    public static void LIZJ(String str) {
        String str2;
        if (str == null) {
            return;
        }
        try {
            C19282910Pg c19282910Pg = (C19282910Pg) GsonUtil.fromJson(str, C19282910Pg.class);
            if (c19282910Pg.LIZJ()) {
                str2 = "bubble";
            } else {
                str2 = "point";
            }
            C19282510Pc c19282510Pc = new C19282510Pc();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("收藏红点的长链接触发了更新 data=");
            sb.append(str);
            C415230G9u.LIZ(StringBuilderCache.release(sb));
            c19282510Pc.LIZ = CollectionType.MixCollectionType.getClientType();
            c19282510Pc.LIZIZ = false;
            c19282510Pc.LJ = false;
            LIZLLL(new ALambdaS869S0100000_38(new C853780XUn(str2, 0, c19282910Pg.LIZ(), c19282910Pg.LIZIZ(), c19282510Pc, 18), 455));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.n.dea", "hcom27dotlonms", "java/lang/Throwable", ProfileManager.VERSION);
            C10RI.LIZIZ(th);
        }
    }

    public static void LIZLLL(Function0 function0) {
        boolean z;
        C011C.LIZ.getClass();
        if (C011C.LIZIZ) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Keva repo = Keva.getRepo("profile_collect_category_data_cache");
            Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
            String string = repo.getString(curUserId, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (string.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预检查 缓存数据是否有=");
            sb.append(z);
            sb.append(' ');
            C415230G9u.LIZ(StringBuilderCache.release(sb));
            if (!z) {
                CollectCategoryViewModel.Companion companion = CollectCategoryViewModel.b;
                ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(function0, (Function0<Unit>) 596);
                companion.getClass();
                CollectCategoryViewModel.Companion.LIZLLL(aLambdaS888S0100000_4);
                return;
            }
        }
        function0.invoke();
    }

    public static void LIZIZ(C19282610Pd c19282610Pd) {
        Object objOpt;
        try {
            Lazy lazy = CollectDotDataCenter.LIZ;
            JSONObject jSONObject = (JSONObject) CollectDotDataCenter.LIZ(c19282610Pd.LIZ.getClientType());
            int clientType = c19282610Pd.LIZ.getClientType();
            String str = "bubble";
            C19282610Pd c19282610Pd2 = null;
            if (jSONObject == null) {
                objOpt = null;
            } else {
                objOpt = jSONObject.opt("bubble");
            }
            if (objOpt instanceof C19282610Pd) {
                c19282610Pd2 = (C19282610Pd) objOpt;
            }
            JSONObject jSONObjectLIZ = c19282610Pd.LIZ(c19282610Pd2);
            Lazy lazy2 = CollectDotDataCenter.LIZ;
            ((Map) lazy2.getValue()).clear();
            ((Map) lazy2.getValue()).put(Integer.valueOf(clientType), jSONObjectLIZ);
            if (!c19282610Pd.LJIIIZ()) {
                str = "point";
            }
            C19282510Pc c19282510Pc = new C19282510Pc();
            c19282510Pc.LIZ = c19282610Pd.LIZ.getClientType();
            c19282510Pc.LIZIZ = c19282610Pd.LJIIIZ();
            c19282510Pc.LIZJ = c19282610Pd.LJIIJ();
            if (UrlUtils.isValidUrl(c19282610Pd.LIZJ())) {
                c19282510Pc.LJFF = new C2226908hE("", CollectionsKt__CollectionsJVMKt.listOf(c19282610Pd.LIZJ()));
            }
            c19282510Pc.LIZLLL = c19282610Pd.LJIIJ();
            LIZLLL(new ALambdaS563S0200000_38(c19282610Pd, new C853780XUn(str, 0, c19282610Pd.LJ(), c19282610Pd.LJII(), c19282510Pc, 18), 64));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.n.dea", "hcol1dotlonms", "java/lang/Throwable", ProfileManager.VERSION);
            C10RI.LIZIZ(th);
        }
    }
}
