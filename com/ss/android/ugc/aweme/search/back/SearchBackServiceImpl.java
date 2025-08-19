package com.ss.android.ugc.aweme.search.back;

import X.C1181130gjU;
import X.C1230950i1q;
import X.C1361890lR2;
import X.C1361920lR5;
import X.C2146908Mm;
import X.C969510bEA;
import Y.ADListenerS424S0200000_3;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.api.back.ISearchBackService;
import com.ss.android.ugc.aweme.search.api.back.SearchBackData;
import com.ss.android.ugc.aweme.search.api.back.SearchEventData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S1300000_29;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS605S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class SearchBackServiceImpl implements ISearchBackService {
    public static volatile SearchBackServiceImpl LJIIJ;
    public SearchBackData LIZ;
    public SearchEventData LIZIZ;
    public boolean LIZJ;
    public C969510bEA<C1230950i1q> LIZLLL;
    public float LJ;
    public boolean LJI;
    public Integer LJII;
    public C1361920lR5 LJIIIIZZ;
    public final TokenCert LJFF = TokenCert.Companion.with("bpea-search_m_station_back");
    public final C1361890lR2 LJIIIZ = new C1361890lR2(this);

    public static SearchBackServiceImpl LIZLLL() {
        if (LJIIJ == null) {
            synchronized (SearchBackServiceImpl.class) {
                if (LJIIJ == null) {
                    LJIIJ = new SearchBackServiceImpl();
                }
            }
        }
        return LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.back.ISearchBackService
    public final boolean isDataEmpty() {
        if (this.LIZ == null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.api.back.ISearchBackService
    public final boolean isNeedShowBackDialog() {
        SearchBackData searchBackData = this.LIZ;
        if (searchBackData == null || !searchBackData.getEnableBackDialog()) {
            return false;
        }
        return true;
    }

    public static ISearchBackService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchBackService.class, false);
        if (serviceFromMap != null) {
            return (ISearchBackService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.search.api.back.ISearchBackService
    public final Map<String, String> getEventParams() {
        SearchEventData searchEventData = this.LIZIZ;
        if (searchEventData == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String trafficSource = searchEventData.getTrafficSource();
        if (trafficSource != null && trafficSource.length() != 0) {
            String trafficSource2 = searchEventData.getTrafficSource();
            Intrinsics.checkNotNull(trafficSource2);
            linkedHashMap.put("traffic_source", trafficSource2);
        }
        String originalSource = searchEventData.getOriginalSource();
        if (originalSource != null && originalSource.length() != 0) {
            String originalSource2 = searchEventData.getOriginalSource();
            Intrinsics.checkNotNull(originalSource2);
            linkedHashMap.put("original_source", originalSource2);
        }
        String inTfs = searchEventData.getInTfs();
        if (inTfs != null && inTfs.length() != 0) {
            String inTfs2 = searchEventData.getInTfs();
            Intrinsics.checkNotNull(inTfs2);
            linkedHashMap.put("in_tfs", inTfs2);
        }
        String inOgs = searchEventData.getInOgs();
        if (inOgs != null && inOgs.length() != 0) {
            String inOgs2 = searchEventData.getInOgs();
            Intrinsics.checkNotNull(inOgs2);
            linkedHashMap.put("in_ogs", inOgs2);
        }
        String searchId = searchEventData.getSearchId();
        if (searchId != null && searchId.length() != 0) {
            String searchId2 = searchEventData.getSearchId();
            Intrinsics.checkNotNull(searchId2);
            linkedHashMap.put("search_id", searchId2);
        }
        String rawQuery = searchEventData.getRawQuery();
        if (rawQuery != null && rawQuery.length() != 0) {
            String rawQuery2 = searchEventData.getRawQuery();
            Intrinsics.checkNotNull(rawQuery2);
            linkedHashMap.put("raw_query", rawQuery2);
        }
        String queryId = searchEventData.getQueryId();
        if (queryId != null && queryId.length() != 0) {
            String queryId2 = searchEventData.getQueryId();
            Intrinsics.checkNotNull(queryId2);
            linkedHashMap.put("query_id", queryId2);
        }
        String searchEntrance = searchEventData.getSearchEntrance();
        if (searchEntrance != null && searchEntrance.length() != 0) {
            String searchEntrance2 = searchEventData.getSearchEntrance();
            Intrinsics.checkNotNull(searchEntrance2);
            linkedHashMap.put("search_entrance", searchEntrance2);
        }
        String enterFrom = searchEventData.getEnterFrom();
        if (enterFrom != null && enterFrom.length() != 0) {
            String enterFrom2 = searchEventData.getEnterFrom();
            Intrinsics.checkNotNull(enterFrom2);
            linkedHashMap.put("m_station_enter_from", enterFrom2);
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.search.api.back.ISearchBackService
    public final boolean backPressed(Context context) {
        SearchBackData searchBackData;
        SearchBackData searchBackData2;
        String backUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = SearchBackPressExperiment.LIZ;
        if (!((Boolean) SearchBackPressExperiment.LIZ.getValue()).booleanValue() || (searchBackData = this.LIZ) == null || !searchBackData.getEnableBackPress() || !this.LIZJ || (searchBackData2 = this.LIZ) == null || (backUrl = searchBackData2.getBackUrl()) == null || backUrl.length() == 0) {
            return false;
        }
        LIZIZ(context, backUrl);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.api.back.ISearchBackService
    public final boolean LIZ(Activity activity) {
        SearchBackData searchBackData;
        String backUrl;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!((Boolean) SearchBackOneStepEnableExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        int iHashCode = activity.hashCode();
        Integer num = this.LJII;
        if (num == null || iHashCode != num.intValue()) {
            return false;
        }
        this.LJII = null;
        C1361920lR5 c1361920lR5 = this.LJIIIIZZ;
        if (c1361920lR5 != null) {
            c1361920lR5.remove();
        }
        this.LJIIIIZZ = null;
        if (ArraysKt___ArraysKt.contains((String[]) SearchBackOneStepBlockPageSettings.LIZIZ.getValue(), activity.getClass().getName()) || (searchBackData = this.LIZ) == null || (backUrl = searchBackData.getBackUrl()) == null || backUrl.length() == 0) {
            return false;
        }
        LIZIZ(activity, backUrl);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.getClass().getSimpleName());
        sb.append(" has returned to other app");
        C1181130gjU.LJ("SearchBackService", StringBuilderCache.release(sb));
        return true;
    }

    public final void LJ(Uri uri) {
        String queryParameter = uri.getQueryParameter("search_back_log_extra");
        if (queryParameter != null && queryParameter.length() != 0) {
            JSONObject jSONObject = new JSONObject(queryParameter);
            this.LIZIZ = new SearchEventData(jSONObject.optString("traffic_source"), jSONObject.optString("original_source"), jSONObject.optString("in_tfs"), jSONObject.optString("in_ogs"), jSONObject.optString("search_id"), jSONObject.optString("raw_query"), jSONObject.optString("query_id"), jSONObject.optString("search_entrance"), jSONObject.optString("enter_from"));
        }
    }

    public static void LJFF(Activity activity, C1230950i1q c1230950i1q) {
        ViewGroup viewGroup;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null && viewGroup.indexOfChild(c1230950i1q) != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1230950i1q);
            return;
        }
        ViewGroup viewGroupLIZ = C2146908Mm.LIZ(c1230950i1q);
        if (viewGroupLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLIZ, c1230950i1q);
        }
    }

    public final void LIZIZ(Context context, String str) {
        Activity activity;
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        intent.setFlags(268435456);
        AppJumpEntry.startActivity(context, intent, this.LJFF);
        SearchBackData searchBackData = this.LIZ;
        if (searchBackData != null && searchBackData.LJIIIIZZ && (context instanceof Activity) && (activity = (Activity) context) != null) {
            activity.finishAffinity();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.back.ISearchBackService
    public final void parseUri(Context context, Uri uri) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            if (uri.getBooleanQueryParameter("search_back_enable_one_step", false)) {
                this.LJI = true;
            }
            if (!((Boolean) SearchBackExperiment.LIZ.getValue()).booleanValue()) {
                return;
            }
            boolean booleanQueryParameter = uri.getBooleanQueryParameter("search_back_enable_back_view", false);
            boolean booleanQueryParameter2 = uri.getBooleanQueryParameter("search_back_enable_back_dialog", false);
            boolean booleanQueryParameter3 = uri.getBooleanQueryParameter("search_back_enable_back_press", false);
            if (!booleanQueryParameter && !booleanQueryParameter2) {
                return;
            }
            String queryParameter = uri.getQueryParameter("search_back_url");
            if (Intrinsics.areEqual(queryParameter, "__BACKURL__")) {
                queryParameter = uri.getQueryParameter("__BACKURL__");
            }
            String queryParameter2 = uri.getQueryParameter("search_back_btn_name");
            if (Intrinsics.areEqual(queryParameter2, "__BTN_NAME__")) {
                queryParameter2 = uri.getQueryParameter("__BTN_NAME__");
            }
            if (queryParameter != null && queryParameter.length() != 0) {
                Intent intent = new Intent();
                intent.setData(Uri.parse(queryParameter));
                intent.setFlags(268435456);
                if (intent.resolveActivity(context.getPackageManager()) != null) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZJ = z;
                SearchBackData searchBackData = new SearchBackData(queryParameter, queryParameter2, uri.getQueryParameter("search_back_dialog_title"), uri.getQueryParameter("search_back_dialog_stay_btn_name"), uri.getQueryParameter("search_back_dialog_back_btn_name"), booleanQueryParameter, booleanQueryParameter2, booleanQueryParameter3, uri.getBooleanQueryParameter("search_back_enable_finish_activity", false));
                LJ(uri);
                this.LIZ = searchBackData;
                if (booleanQueryParameter) {
                    ALambdaS499S0200000_26 aLambdaS499S0200000_26 = new ALambdaS499S0200000_26(this, searchBackData, 70);
                    C969510bEA<C1230950i1q> c969510bEA = this.LIZLLL;
                    if (c969510bEA == null) {
                        this.LIZLLL = new C969510bEA<>(aLambdaS499S0200000_26);
                    } else {
                        c969510bEA.LIZ = aLambdaS499S0200000_26;
                    }
                    C1361890lR2 c1361890lR2 = this.LJIIIZ;
                    if (!c1361890lR2.a) {
                        c1361890lR2.a = true;
                        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(this.LJIIIZ);
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.bac4.sea402", "pauri", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.back.ISearchBackService
    public final void showBackDialog(Context context, Function1<? super String, Unit> function1) {
        String dialogTitle;
        String dialogStayName;
        String dialogBackName;
        Intrinsics.checkNotNullParameter(context, "context");
        SearchBackData searchBackData = this.LIZ;
        if (searchBackData != null && searchBackData.getEnableBackDialog()) {
            SearchBackData searchBackData2 = this.LIZ;
            String backUrl = null;
            if (searchBackData2 != null) {
                dialogTitle = searchBackData2.getDialogTitle();
            } else {
                dialogTitle = null;
            }
            SearchBackData searchBackData3 = this.LIZ;
            if (searchBackData3 != null) {
                dialogStayName = searchBackData3.getDialogStayName();
            } else {
                dialogStayName = null;
            }
            SearchBackData searchBackData4 = this.LIZ;
            if (searchBackData4 != null) {
                dialogBackName = searchBackData4.getDialogBackName();
            } else {
                dialogBackName = null;
            }
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            if (dialogTitle != null && dialogTitle.length() != 0) {
                duxAlertDialogBuilder.title(dialogTitle);
            } else {
                duxAlertDialogBuilder.title(R.string.__res_0x7f111c1e);
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "unknown";
            ALambdaS605S0200000_29 aLambdaS605S0200000_29 = new ALambdaS605S0200000_29(objectRef, (Ref.ObjectRef<String>) this, (SearchBackServiceImpl) 3);
            if (dialogStayName != null && dialogStayName.length() != 0) {
                duxAlertDialogBuilder.negativeButton(dialogStayName, aLambdaS605S0200000_29);
            } else {
                duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f111c1d, aLambdaS605S0200000_29);
            }
            SearchBackData searchBackData5 = this.LIZ;
            if (searchBackData5 != null) {
                backUrl = searchBackData5.getBackUrl();
            }
            ALambdaS118S1300000_29 aLambdaS118S1300000_29 = new ALambdaS118S1300000_29(backUrl, (String) this, (SearchBackServiceImpl) context, (Context) objectRef, (Ref.ObjectRef<String>) 1);
            if (dialogBackName != null && dialogBackName.length() != 0) {
                duxAlertDialogBuilder.positiveButton(dialogBackName, aLambdaS118S1300000_29);
            } else {
                duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f111c1c, aLambdaS118S1300000_29);
            }
            if (function1 != null) {
                duxAlertDialogBuilder.onDismiss(new ADListenerS424S0200000_3(function1, objectRef, 1));
            }
            duxAlertDialogBuilder.LIZIZ = new DialogInterface.OnShowListener() { // from class: X.0lOG
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    C1361910lR4.LIZ("search_return_window", "show", this.a.LIZIZ);
                }
            };
            duxAlertDialogBuilder.show();
            return;
        }
        if (function1 != null) {
            function1.invoke("no need show dialog");
        }
    }
}
