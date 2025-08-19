package com.ss.android.ugc.aweme.privacy;

import X.C0G0S;
import X.C20454914u8;
import X.C20463014vR;
import X.C20463114vS;
import X.C2255081D8d;
import X.C2255091D8e;
import X.C2255381D9h;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.privacy.model.PartSeeListBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS140S0101000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class VideoPermissionChangeHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final C20463014vR changeToPartSeeData) {
        int i;
        int i2;
        User curUser;
        Intrinsics.checkNotNullParameter(changeToPartSeeData, "changeToPartSeeData");
        final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        C2255381D9h c2255381D9h = new C2255381D9h(applicationContext) { // from class: X.1D8c
            @Override // X.C2255381D9h, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n                权限变更成功：");
                sb.append(changeToPartSeeData.LIZIZ.LIZLLL);
                sb.append("\n            ");
                CrashlyticsWrapper.log("PrivacyPermissionLog", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
                if (changeToPartSeeData.LIZIZ.LIZLLL == 3) {
                    this.h = true;
                }
                super.onSuccess();
                Function0<Unit> function0 = changeToPartSeeData.LIZLLL;
                if (function0 != null) {
                    function0.invoke();
                }
                C20463014vR c20463014vR = changeToPartSeeData;
                C2255091D8e c2255091D8e = c20463014vR.LIZIZ;
                if (c2255091D8e.LIZLLL == 3) {
                    if (c2255091D8e.LIZJ) {
                        String strLIZ = C1389590m9i.LIZ("request_success_change_helper_cf", c20463014vR.LIZ, 5);
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        Context applicationContext2 = appContextManager.getApplicationContext();
                        if (strLIZ == null) {
                            strLIZ = appContextManager.getApplicationContext().getString(R.string.__res_0x7f116c13);
                            Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
                        }
                        DmtToast.makeNegativeToast(applicationContext2, strLIZ).show();
                        return;
                    }
                    String strLIZ2 = C1389590m9i.LIZ("request_success_change_helper", c20463014vR.LIZ, 4);
                    AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                    Context applicationContext3 = appContextManager2.getApplicationContext();
                    if (strLIZ2 == null) {
                        strLIZ2 = appContextManager2.getApplicationContext().getString(R.string.__res_0x7f116c15);
                        Intrinsics.checkNotNullExpressionValue(strLIZ2, "getString(...)");
                    }
                    DmtToast.makeNegativeToast(applicationContext3, strLIZ2).show();
                }
            }

            @Override // X.C2255381D9h, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception e) throws JSONException {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onFailed(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n                权限变更失败updateType：");
                sb.append(changeToPartSeeData.LIZIZ.LIZLLL);
                sb.append(' ');
                sb.append(e);
                sb.append("\n            ");
                CrashlyticsWrapper.log("PrivacyPermissionLog", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
                Throwable thLIZIZ = C819590Vyk.LIZIZ(e);
                if (thLIZIZ instanceof ApiServerException) {
                    C20463014vR c20463014vR = changeToPartSeeData;
                    ApiServerException apiServerException = (ApiServerException) thLIZIZ;
                    Function1<Integer, Unit> function1 = c20463014vR.LJ;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(apiServerException.getErrorCode()));
                    } else if (apiServerException.getErrorCode() == 3002119) {
                        Function1<Integer, Unit> function12 = c20463014vR.LIZJ;
                        if (function12 != null) {
                            function12.invoke(Integer.valueOf(apiServerException.getErrorCode()));
                        }
                    } else if (apiServerException.getErrorCode() == 13) {
                        Function0<Unit> function0 = c20463014vR.LIZLLL;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    } else {
                        Intrinsics.checkNotNull(apiServerException, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                        if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), apiServerException.getErrorMsg()).show();
                        }
                    }
                    EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                    eventJsonBuilderNewBuilder.addValuePair("type", Integer.valueOf(c20463014vR.LIZIZ.LIZLLL));
                    eventJsonBuilderNewBuilder.addValuePair("type", Integer.valueOf(apiServerException.getErrorCode()));
                    ApmAgent.monitorStatusAndEvent("part_see_authorize_failed", 1, eventJsonBuilderNewBuilder.build(), null, null);
                    return;
                }
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), "当前网络不佳，请稍后重试").show();
            }
        };
        c2255381D9h.bindModel(new C0G0S());
        if (changeToPartSeeData.LIZIZ.LIZJ) {
            c2255381D9h.LJJJJL(5, changeToPartSeeData.LIZ);
        } else {
            c2255381D9h.LJJJJL(4, changeToPartSeeData.LIZ);
        }
        if (changeToPartSeeData.LIZIZ.LIZJ) {
            i = 5;
        } else {
            i = 4;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                发起网络请求type：");
        sb.append(i);
        sb.append("\n            ");
        CrashlyticsWrapper.log("PrivacyPermissionLog", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        Object[] objArr = new Object[6];
        objArr[0] = changeToPartSeeData.LIZ.getAid();
        objArr[1] = Integer.valueOf(i);
        C2255091D8e c2255091D8e = changeToPartSeeData.LIZIZ;
        objArr[2] = c2255091D8e.LIZ;
        objArr[3] = c2255091D8e.LIZIZ;
        objArr[4] = Integer.valueOf(c2255091D8e.LIZLLL);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && curUser.canChangedXGPermission()) {
            i2 = changeToPartSeeData.LJFF;
        } else {
            i2 = -1;
        }
        objArr[5] = Integer.valueOf(i2);
        c2255381D9h.sendRequest(objArr);
    }

    public static void LIZ(Aweme aweme, int i, Function0 function0) {
        if (aweme == null) {
            return;
        }
        C2255091D8e c2255091D8e = new C2255091D8e();
        c2255091D8e.LIZ = "";
        c2255091D8e.LIZIZ = "";
        c2255091D8e.LIZJ = true;
        c2255091D8e.LIZLLL = 3;
        LIZIZ(C20463114vS.LIZ(aweme, c2255091D8e, new ALambdaS140S0101000_41(function0, (Function0<Unit>) i, 3)));
    }

    public static void LIZJ(Aweme aweme, PartSeeListBean partSeeListBean, Function0 function0, int i) {
        ArrayList arrayList;
        boolean z;
        String json;
        ArrayList arrayList2;
        if (aweme != null) {
            List<User> userList = partSeeListBean.getUserList();
            if (userList != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userList, 10));
                Iterator<T> it = userList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((User) it.next()).getUid());
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            String json2 = "";
            if (z) {
                json = "";
            } else {
                json = GsonUtil.toJson(arrayList);
            }
            List<C20454914u8> listLJJLIIIJLJLI = partSeeListBean.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIJLJLI, 10));
                for (C20454914u8 c20454914u8 : listLJJLIIIJLJLI) {
                    C2255081D8d c2255081D8d = new C2255081D8d();
                    c2255081D8d.LIZ(String.valueOf(c20454914u8.LIZ()));
                    List<User> listLIZIZ = c20454914u8.LIZIZ();
                    if (listLIZIZ != null) {
                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                        Iterator<T> it2 = listLIZIZ.iterator();
                        while (it2.hasNext()) {
                            String uid = ((User) it2.next()).getUid();
                            if (uid == null) {
                                uid = "";
                            }
                            arrayList2.add(uid);
                        }
                    } else {
                        arrayList2 = null;
                    }
                    c2255081D8d.LIZIZ(arrayList2);
                    arrayList3.add(c2255081D8d);
                }
                if (!arrayList3.isEmpty()) {
                    json2 = GsonUtil.toJson(arrayList3);
                }
            }
            C2255091D8e c2255091D8e = new C2255091D8e();
            Intrinsics.checkNotNull(json);
            Intrinsics.checkNotNullParameter(json, "<set-?>");
            c2255091D8e.LIZ = json;
            Intrinsics.checkNotNull(json2);
            Intrinsics.checkNotNullParameter(json2, "<set-?>");
            c2255091D8e.LIZIZ = json2;
            c2255091D8e.LIZLLL = 3;
            LIZIZ(C20463114vS.LIZ(aweme, c2255091D8e, new ALambdaS140S0101000_41(function0, (Function0<Unit>) i, 4)));
        }
    }
}
