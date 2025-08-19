package com.ss.android.ugc.aweme.notice;

import X.AnonymousClass1562;
import X.C0G0G;
import X.C158S;
import X.C15AU;
import X.C20460614v3;
import X.C205087156s;
import X.C205137158q;
import X.InterfaceC1056670dUk;
import X.InterfaceC20463214vT;
import X.InterfaceC20463314vU;
import X.InterfaceC205121158a;
import X.InterfaceC205127158g;
import Y.AConsumerS128S0100000_41;
import android.app.Activity;
import android.content.Context;
import androidx.activity.result.ActivityResultCaller;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.Callback;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notice.api.list.NoticeListService;
import com.ss.android.ugc.aweme.notice.utils.NoticeRecallHelper$register$1;
import com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeDetailResponse;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class NoticeListServiceImpl implements NoticeListService {
    public static volatile NoticeListServiceImpl LIZ;

    public static NoticeListServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (NoticeListServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NoticeListServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.list.NoticeListService
    public final void fetchGameHelperNotice() {
    }

    @Override // com.ss.android.ugc.aweme.notice.api.list.NoticeListService
    public final InterfaceC205121158a getSessionManager() {
        return AnonymousClass1562.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.list.NoticeListService
    public final InterfaceC205127158g getNewsPresenter() {
        return new C205087156s();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.list.NoticeListService
    public final InterfaceC1056670dUk register() {
        NoticeRecallHelper$register$1 noticeRecallHelper$register$1 = new InterfaceC1056670dUk() { // from class: com.ss.android.ugc.aweme.notice.utils.NoticeRecallHelper$register$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1056670dUk
            public final void LLJJJJJIL(BusinessType businessType, String str) {
                List list;
                String strLIZLLL;
                ArrayList arrayList = new ArrayList();
                Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof InterfaceC20463314vU) {
                        arrayList.add(next);
                    }
                }
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    try {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        jSONObject.optString("groupId");
                        String strOptString = jSONObject.optString("noticeId");
                        String strOptString2 = jSONObject.optString("noticeMessage");
                        jSONObject.optString("noticeTitle");
                        jSONObject.optString("newNoticeMessage");
                        Iterator it2 = arrayList.iterator();
                        boolean z = false;
                        while (it2.hasNext()) {
                            Activity activity = (Activity) it2.next();
                            if ((activity instanceof InterfaceC20463314vU) && (((InterfaceC20463314vU) activity).getFragment() instanceof InterfaceC20463214vT)) {
                                ActivityResultCaller fragment = ((InterfaceC20463314vU) activity).getFragment();
                                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.notification.IGeneralNotificationFragment");
                                C15AU adapter = ((InterfaceC20463214vT) fragment).getAdapter();
                                if (adapter != null) {
                                    list = adapter.mItems;
                                    if (list != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj : list) {
                                            BaseNotice baseNotice = (BaseNotice) obj;
                                            Intrinsics.checkNotNull(strOptString);
                                            String nid = baseNotice.getNid();
                                            C205137158q generalNoticeStruct = baseNotice.getGeneralNoticeStruct();
                                            if (generalNoticeStruct != null) {
                                                strLIZLLL = generalNoticeStruct.LIZLLL();
                                            } else {
                                                strLIZLLL = null;
                                            }
                                            Intrinsics.checkNotNull(strOptString2);
                                            if (!Intrinsics.areEqual(strOptString, nid)) {
                                                if (Intrinsics.areEqual(strOptString, "") && strLIZLLL != null) {
                                                    try {
                                                        if (StringsKt__StringsKt.contains$default((CharSequence) strLIZLLL, (CharSequence) strOptString2, false, 2, (Object) null)) {
                                                        }
                                                    } catch (JSONException e) {
                                                        e = e;
                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not.ut.NoticeRecallHelper$register$1", "ocal1", "org/json/JSONException", ProfileManager.VERSION);
                                                        CrashlyticsWrapper.catchException(e);
                                                    }
                                                }
                                            }
                                            arrayList2.add(obj);
                                        }
                                        Iterator it3 = arrayList2.iterator();
                                        while (it3.hasNext()) {
                                            list.remove(it3.next());
                                            z = true;
                                        }
                                    }
                                } else {
                                    list = null;
                                }
                                if (z) {
                                    ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41(activity, (Activity) list, (List<BaseNotice>) 74);
                                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler, "NoticeRecallHelper_runOnUIThread_uiHandler");
                                    if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                                        aLambdaS566S0200000_41.invoke();
                                    } else {
                                        transmitHandler.post(new Runnable(aLambdaS566S0200000_41) { // from class: X.14Pz
                                            public CallbackRunnable _d_p;
                                            public final /* synthetic */ Function0 a;

                                            {
                                                Intrinsics.checkNotNullParameter(aLambdaS566S0200000_41, "function");
                                                this.a = aLambdaS566S0200000_41;
                                            }

                                            @Override // java.lang.Runnable
                                            public final /* synthetic */ void run() {
                                                this.a.invoke();
                                            }
                                        });
                                    }
                                }
                            }
                        }
                    } catch (JSONException e2) {
                        e = e2;
                    }
                }
            }
        };
        Intrinsics.checkNotNull(noticeRecallHelper$register$1, "null cannot be cast to non-null type com.bytedance.mt.dataguard.cacheinvalidate.ICacheInvalidateCallback");
        return noticeRecallHelper$register$1;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.list.NoticeListService
    public final Observable<NoticeDetailResponse> getNoticeObserver(long j) {
        Observable<NoticeDetailResponse> observableLIZJ = C158S.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(new C0G0G(j, 0, null)));
        Intrinsics.checkNotNullExpressionValue(observableLIZJ, "getNoticeDetail(...)");
        return observableLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.list.NoticeListService
    public final void showFoldGuideDialog(Context context, Callback<Boolean> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C158S.b.getNoticeFoldGuide().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS509S0200000_36((Callback) callback, (Callback<Boolean>) context, (Context) 87), 45), new AConsumerS128S0100000_41((Function1) AFLambdaS377S0000000_19.get$arr$(404), 45));
    }

    @Override // com.ss.android.ugc.aweme.notice.api.list.NoticeListService
    public final void maybeSyncLatestSessionWithRefreshList(List<? extends BaseNotice> list, int i, boolean z, String str) {
        NoticeSessionProcessor noticeSessionProcessor = C20460614v3.a;
        C20460614v3.LIZLLL(list, i, z, str);
    }
}
