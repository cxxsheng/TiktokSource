package com.ss.android.ugc.aweme.national_task_impl;

import X.C1544500qBZ;
import X.C1801660wsL;
import X.C1801670wsM;
import X.C19E6;
import X.C19X1;
import X.C19X2;
import X.C20283214Hz;
import X.C21594919Wm;
import X.C21595219Wp;
import X.C21595419Wr;
import X.C21595519Ws;
import X.C21595619Wt;
import X.C21596019Wx;
import X.C21596119Wy;
import X.CountDownTimerC21595119Wo;
import Y.ACallableS137S0200000_44;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.flybox.FlyBoxFloatView;
import com.ss.android.ugc.aweme.national_task_impl.flybox.FlyBoxLongLinkManager;
import com.ss.android.ugc.aweme.national_task_impl.presenter.MissionVideoVisitPresenter;
import com.ss.android.ugc.aweme.national_task_impl.retrofit.LightMissionNetApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* loaded from: classes40.dex */
public final class NationalTaskServiceImpl implements ICommerceNationalTaskService {
    public static volatile NationalTaskServiceImpl LIZIZ;
    public C21596119Wy LIZ;

    public static NationalTaskServiceImpl LJJIIZ() {
        if (LIZIZ == null) {
            synchronized (NationalTaskServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new NationalTaskServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJJII() {
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJJIII() {
        FlyBoxLongLinkManager flyBoxLongLinkManager = FlyBoxLongLinkManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final Pair<String, String> LIZLLL() {
        return C21595419Wr.LJ();
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final String LJIILJJIL() {
        return C21595419Wr.LJFF(MiPushMessage.KEY_TOPIC);
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final boolean LJIL() {
        if (C21595419Wr.LIZ != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJIILL() {
        C21596119Wy c21596119Wy = this.LIZ;
        if (c21596119Wy != null) {
            CountDownTimerC21595119Wo countDownTimerC21595119Wo = c21596119Wy.LIZJ;
            if (countDownTimerC21595119Wo != null) {
                countDownTimerC21595119Wo.cancel();
            }
            c21596119Wy.LIZJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void checkLongLinkTask() {
        EventBusWrapper.register(FlyBoxLongLinkManager.LIZ);
        Task.callInBackground(new Callable() { // from class: X.12fI
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (FlyBoxLongLinkManager.LIZIZ == null) {
                    FlyBoxLongLinkManager flyBoxLongLinkManager = FlyBoxLongLinkManager.LIZ;
                    C19853412fJ c19853412fJ = new WsDataReceiveListener() { // from class: X.12fJ
                        /* JADX WARN: Removed duplicated region for block: B:50:0x0105 A[Catch: Exception -> 0x0161, all -> 0x016d, TryCatch #1 {Exception -> 0x0161, blocks: (B:8:0x002f, B:10:0x003e, B:12:0x0044, B:13:0x0048, B:15:0x004e, B:17:0x006f, B:18:0x007e, B:20:0x0087, B:22:0x008d, B:24:0x0093, B:26:0x009f, B:28:0x00a5, B:32:0x00bf, B:34:0x00c5, B:37:0x00d5, B:39:0x00de, B:41:0x00e2, B:44:0x00e8, B:47:0x00f7, B:48:0x00ff, B:50:0x0105, B:52:0x0111, B:54:0x0117, B:56:0x011d, B:58:0x0123, B:60:0x012a, B:62:0x012e, B:66:0x014c, B:68:0x0154, B:63:0x013a, B:65:0x0140, B:31:0x00af), top: B:78:0x002f, outer: #0 }] */
                        @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onReceiveMsg(com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder r18) {
                            /*
                                Method dump skipped, instructions count: 382
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C19853412fJ.onReceiveMsg(com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder):void");
                        }
                    };
                    WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData((PsmIdentifier) FlyBoxLongLinkManager.LIZJ.getValue(), c19853412fJ);
                    FlyBoxLongLinkManager.LIZIZ = c19853412fJ;
                    return null;
                }
                return null;
            }
        });
    }

    public static ICommerceNationalTaskService LJJIIJZLJL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommerceNationalTaskService.class, false);
        if (serviceFromMap != null) {
            return (ICommerceNationalTaskService) serviceFromMap;
        }
        return LJJIIZ();
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJIJJLI() {
        C21596119Wy c21596119Wy = this.LIZ;
        if (c21596119Wy != null) {
            CountDownTimerC21595119Wo countDownTimerC21595119Wo = c21596119Wy.LIZJ;
            if (countDownTimerC21595119Wo != null) {
                countDownTimerC21595119Wo.cancel();
            }
            c21596119Wy.LIZJ = null;
            c21596119Wy.LIZIZ = 100L;
            c21596119Wy.LIZ = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJJ() {
        int iIntValue;
        Integer num = C21595419Wr.LIZLLL;
        if (num != null && (iIntValue = num.intValue()) > 0) {
            if (C21595419Wr.LJ == null) {
                C21595419Wr.LJ = new C21595519Ws(iIntValue);
            }
            C21595519Ws c21595519Ws = C21595419Wr.LJ;
            if (c21595519Ws != null) {
                c21595519Ws.LIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJJIFFI() {
        C21596119Wy c21596119Wy = this.LIZ;
        if (c21596119Wy != null) {
            long j = c21596119Wy.LIZIZ;
            if (!c21596119Wy.LIZ && c21596119Wy.LIZJ == null) {
                CountDownTimerC21595119Wo countDownTimerC21595119Wo = new CountDownTimerC21595119Wo(j, c21596119Wy);
                c21596119Wy.LIZJ = countDownTimerC21595119Wo;
                CallbackContextCarrier.captureAndSet(countDownTimerC21595119Wo);
                countDownTimerC21595119Wo.start();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJI(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C21596019Wx c21596019Wx = C21595419Wr.LIZ;
        C21595419Wr.LIZJ = uid;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final boolean LJIILLIIL(String str) {
        if (!Intrinsics.areEqual("light_mission_detail", str) || C21595419Wr.LIZ == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final boolean LJIIJ(String str) {
        if (C21595419Wr.LIZ != null && !TextUtils.isEmpty(str) && TextUtils.equals(str, C21595419Wr.LIZJ)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJIIJJI(Pair<String, String> pair) {
        C21596019Wx c21596019Wx = C21595419Wr.LIZ;
        if (pair == null) {
            Stack<Pair<String, String>> stack = C21595419Wr.LIZIZ;
            if (!stack.isEmpty()) {
                stack.pop();
                return;
            }
            return;
        }
        C21595419Wr.LIZIZ.push(pair);
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJIILIIL(LifecycleObserver lifecycleObserver) {
        if (lifecycleObserver instanceof C21595619Wt) {
            lifecycleObserver.getClass();
            QmiHandler.removeCallbacks2(C21594919Wm.LIZIZ, C21594919Wm.LIZJ);
            C21595419Wr.LIZ();
            return;
        }
        C21595419Wr.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final String LJIJ(int i) {
        String str;
        if (i != 3) {
            if (i != 5) {
                str = "";
            } else {
                str = MiPushMessage.KEY_TOPIC;
            }
        } else {
            str = "profile";
        }
        return C21595419Wr.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJIJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C21595419Wr.LIZ();
        FlyBoxLongLinkManager flyBoxLongLinkManager = FlyBoxLongLinkManager.LIZ;
        FlyBoxLongLinkManager.LIZ(null, null);
        this.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final boolean LIZJ(String pageType) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C21596019Wx c21596019Wx = C21595419Wr.LIZ;
        if (c21596019Wx != null) {
            numValueOf = Integer.valueOf(c21596019Wx.LIZIZ);
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || ((numValueOf.intValue() != 1 && numValueOf.intValue() != 2) || C21595419Wr.LIZIZ() == null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJII(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C21596119Wy c21596119Wy = this.LIZ;
        if (c21596119Wy != null) {
            CountDownTimerC21595119Wo countDownTimerC21595119Wo = c21596119Wy.LIZJ;
            if (countDownTimerC21595119Wo != null) {
                countDownTimerC21595119Wo.cancel();
            }
            c21596119Wy.LIZJ = null;
            c21596119Wy.LIZIZ = 100L;
            c21596119Wy.LIZ = false;
        }
        if (C21595419Wr.LIZIZ() != null) {
            C21596119Wy c21596119Wy2 = new C21596119Wy();
            c21596119Wy2.LIZLLL = keyword;
            long j = c21596119Wy2.LIZIZ;
            if (!c21596119Wy2.LIZ && c21596119Wy2.LIZJ == null) {
                CountDownTimerC21595119Wo countDownTimerC21595119Wo2 = new CountDownTimerC21595119Wo(j, c21596119Wy2);
                c21596119Wy2.LIZJ = countDownTimerC21595119Wo2;
                CallbackContextCarrier.captureAndSet(countDownTimerC21595119Wo2);
                countDownTimerC21595119Wo2.start();
            }
            this.LIZ = c21596119Wy2;
        }
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJIIL(Map<String, String> map) {
        JSONArray jSONArray;
        if (map != null) {
            try {
                jSONArray = new JSONArray(map.get("requirements"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.nat7.nat9", "oenseatapag", "java/lang/Throwable", ProfileManager.VERSION);
                jSONArray = new JSONArray();
            }
            if (jSONArray.length() != 0) {
                List<C1801670wsM> listLIZ = C1801660wsL.LIZ(jSONArray);
                String str = map.get("mission_id");
                C21596019Wx c21596019Wx = C21595419Wr.LIZ;
                if (str == null) {
                    str = "";
                }
                C21595419Wr.LIZ = new C21596019Wx(str, 3, listLIZ);
            }
        }
        checkLongLinkTask();
        FlyBoxLongLinkManager flyBoxLongLinkManager = FlyBoxLongLinkManager.LIZ;
        FlyBoxLongLinkManager.LIZ(3, "");
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJJIIJ(String paramsSchema) {
        JSONArray jSONArray;
        Integer intOrNull;
        int iIntValue;
        Intrinsics.checkNotNullParameter(paramsSchema, "paramsSchema");
        Uri uri = Uri.parse(paramsSchema);
        try {
            jSONArray = new JSONArray(uri.getQueryParameter("requirements"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.nat7.nat9", "oencha4tapag", "java/lang/Throwable", ProfileManager.VERSION);
            jSONArray = new JSONArray();
        }
        if (C21595419Wr.LIZ != null && C21595419Wr.LJI) {
            return;
        }
        if (jSONArray.length() > 0) {
            String queryParameter = uri.getQueryParameter("mission_id");
            List<C1801670wsM> listLIZ = C1801660wsL.LIZ(jSONArray);
            if (queryParameter == null) {
                queryParameter = "";
            }
            C21595419Wr.LIZ = new C21596019Wx(queryParameter, 2, listLIZ);
        }
        String queryParameter2 = uri.getQueryParameter("idle");
        if (queryParameter2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter2)) != null && (iIntValue = intOrNull.intValue()) > 0) {
            C21595419Wr.LIZLLL = Integer.valueOf(iIntValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void setPageType(Integer num, String str) {
        FlyBoxLongLinkManager flyBoxLongLinkManager = FlyBoxLongLinkManager.LIZ;
        FlyBoxLongLinkManager.LIZ(num, str);
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final C21595619Wt LJIIIIZZ(String pageType, String businessId) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return new C21595619Wt(pageType, businessId);
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final C21595219Wp LJIIIZ(String pageType, String businessId) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return new C21595219Wp(pageType, businessId);
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LIZIZ(String name, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map(name, params);
        }
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJFF(C19E6 videoFinishParam, C20283214Hz callback) {
        Intrinsics.checkNotNullParameter(videoFinishParam, "videoFinishParam");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LightMissionNetApi.LightMissionApi lightMissionApi = LightMissionNetApi.LIZ;
        Task.callInBackground(new ACallableS137S0200000_44(videoFinishParam, callback, 10));
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public void onDispatchTouchEvent(C19X2 c19x2, MotionEvent motionEvent) {
        if (motionEvent != null && c19x2 != null) {
            c19x2.onDispatchTouchEvent(new C19X1(motionEvent.getAction(), motionEvent.getX(), motionEvent.getY()));
        }
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final C21595619Wt LJIJJ(Bundle args, Lifecycle lifecycle) {
        Uri uri;
        String path;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Pair pairLJ = C21595419Wr.LJ();
        if (pairLJ == null || (path = (uri = Uri.parse(args.getString("url"))).getPath()) == null || !StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "live_dynamic", false, 2, (Object) null) || !LJIIJ(uri.getQueryParameter("anchor_id"))) {
            return null;
        }
        C21595619Wt c21595619WtLJIIIIZZ = LJIIIIZZ((String) pairLJ.getFirst(), (String) pairLJ.getSecond());
        lifecycle.addObserver(c21595619WtLJIIIIZZ);
        return c21595619WtLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final FlyBoxFloatView LJ(Context context, String str, String str2) {
        if (context == null) {
            return null;
        }
        FlyBoxFloatView flyBoxFloatView = new FlyBoxFloatView(context);
        flyBoxFloatView.LIZJ(str, str2);
        return flyBoxFloatView;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final MissionVideoVisitPresenter LJIIZILJ(String pageType, String businessId, boolean z) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return new MissionVideoVisitPresenter(pageType, businessId, z);
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService
    public final void LJJI(int i, Intent intent, FragmentActivity activity) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            jSONArray = new JSONArray(intent.getStringExtra("requirements"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.nat7.nat9", "oentapag", "java/lang/Throwable", ProfileManager.VERSION);
            jSONArray = new JSONArray();
        }
        if (jSONArray.length() > 0) {
            String stringExtra = intent.getStringExtra("mission_id");
            List<C1801670wsM> listLIZ = C1801660wsL.LIZ(jSONArray);
            C21596019Wx c21596019Wx = C21595419Wr.LIZ;
            if (stringExtra == null) {
                stringExtra = "";
            }
            C21595419Wr.LIZ = new C21596019Wx(stringExtra, i, listLIZ);
            C21595419Wr.LJI = true;
        }
        int intExtra = intent.getIntExtra("idle", 0);
        if (intExtra > 0) {
            C21596019Wx c21596019Wx2 = C21595419Wr.LIZ;
            C21595419Wr.LIZLLL = Integer.valueOf(intExtra);
        }
        checkLongLinkTask();
    }
}
