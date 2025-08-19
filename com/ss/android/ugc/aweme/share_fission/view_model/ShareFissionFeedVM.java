package com.ss.android.ugc.aweme.share_fission.view_model;

import X.C1040003vH;
import X.C1094630eTy;
import X.C1094660eU1;
import X.C1094720eU7;
import X.C1139710feg;
import X.C1140360ffj;
import X.C1141390fhO;
import X.C1141400fhP;
import X.C1141410fhQ;
import X.C412140Fz7;
import X.C992703ne;
import X.C992903ng;
import X.InterfaceC5649022a;
import X.RunnableC972903kS;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.model.ShareRightButtonData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.share_fission.model.PendantAwardData;
import com.ss.android.ugc.aweme.share_fission.request_api.pendant_api.ShareFissionFeedPendantApi;
import com.ss.android.ugc.aweme.share_fission.request_api.share_command_api.ShareCommandApi;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS153S1200000_25;
import kotlin.jvm.internal.ALambdaS34S0200100_25;
import kotlin.jvm.internal.ALambdaS52S0100100_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ShareFissionFeedVM extends QViewModel {
    public static final C992703ne s = new C992703ne();
    public boolean n;
    public String o;
    public long p;
    public RunnableC972903kS q;
    public final QLiveData<Boolean> a = new QLiveData<>();
    public final QLiveData<Boolean> b = new QLiveData<>();
    public final QLiveData<String> c = new QLiveData<>();
    public final QLiveData<String> d = new QLiveData<>();
    public final QLiveData<PendantAwardData> e = new QLiveData<>();
    public final QLiveData<C1141390fhO> f = new QLiveData<>();
    public final QLiveData<String> g = new QLiveData<>();
    public long h = s.LIZ.getLong("share_fission_share_times", 0);
    public final QLiveData<String> i = new QLiveData<>();
    public final QLiveData<String> j = new QLiveData<>();
    public final QLiveData<ShareRightButtonData> k = new QLiveData<>();
    public final QLiveData<String> l = new QLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final QLiveData<Boolean> f12340m = new QLiveData<>();
    public String r = "";

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
    }

    public final void Yk1() {
        C992903ng c992903ngLJIIIIZZ;
        C1141390fhO value = this.f.getValue();
        if (value != null) {
            c992903ngLJIIIIZZ = value.LJIIIIZZ();
        } else {
            c992903ngLJIIIIZZ = null;
        }
        InterfaceC5649022a.LIZ.getClass();
        InterfaceC5649022a interfaceC5649022aLIZ = C1140360ffj.LIZ();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (interfaceC5649022aLIZ != null && c992903ngLJIIIIZZ != null && c992903ngLJIIIIZZ.LIZJ()) {
            interfaceC5649022aLIZ.LIZ("share_fission_status_error", currentActivity, c992903ngLJIIIIZZ.LIZIZ(), c992903ngLJIIIIZZ.LIZ(), null, null, null, null);
        }
    }

    public final void Zk1() {
        C992903ng c992903ngLJ;
        C1141390fhO value = this.f.getValue();
        if (value != null) {
            c992903ngLJ = value.LJ();
        } else {
            c992903ngLJ = null;
        }
        InterfaceC5649022a.LIZ.getClass();
        InterfaceC5649022a interfaceC5649022aLIZ = C1140360ffj.LIZ();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (interfaceC5649022aLIZ != null && c992903ngLJ != null && c992903ngLJ.LIZJ()) {
            interfaceC5649022aLIZ.LIZ("share_fission_task_page", currentActivity, c992903ngLJ.LIZIZ(), c992903ngLJ.LIZ(), null, null, null, null);
        }
    }

    public final void al1(Function1<? super C1139710feg<C1141390fhO>, Unit> function1) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ShareFissionFeedPendantApi.LIZ.getClass();
        C1040003vH.LIZIZ.request().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS34S0200100_25(this, (ShareFissionFeedVM) function1, (Function1<? super C1139710feg<C1141390fhO>, Unit>) jCurrentTimeMillis, 1L), 110), new AConsumerS112S0100000_25((Function1) new ALambdaS52S0100100_25(function1, (Function1<? super C1139710feg<C1141390fhO>, Unit>) jCurrentTimeMillis, 7), 110));
    }

    public final void bl1(final Context context, Aweme aweme, String str) {
        String strLIZJ;
        String aid;
        String string;
        String strLIZ;
        String aid2;
        String aid3;
        String string2;
        String strLIZ2;
        int iIntValue;
        Integer numLJI;
        Integer numLJI2;
        C1141410fhQ c1141410fhQLJII;
        JsonObject jsonObject = new JsonObject();
        C1141390fhO value = this.f.getValue();
        String str2 = "";
        if (value == null || (c1141410fhQLJII = value.LJII()) == null || (strLIZJ = c1141410fhQLJII.LIZJ()) == null) {
            strLIZJ = "";
        }
        jsonObject.addProperty("activity_token", strLIZJ);
        jsonObject.addProperty("share_scene", "share_fission_inner_feed");
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        jsonObject.addProperty("item_id", aid);
        jsonObject.addProperty("author_id", "");
        C1141390fhO value2 = this.f.getValue();
        if (value2 == null || (numLJI2 = value2.LJI()) == null || (string = numLJI2.toString()) == null) {
            string = "";
        }
        jsonObject.addProperty("round_id", string);
        C1141390fhO value3 = this.f.getValue();
        if (value3 == null || (strLIZ = value3.LIZ()) == null) {
            strLIZ = "";
        }
        jsonObject.addProperty("game_type", strLIZ);
        jsonObject.addProperty("activity_name", "fission_video_share");
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        String json = GsonUtil.toJson(jsonObject);
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("activity_name", "fission_video_share");
        if (aweme == null || (aid3 = aweme.getAid()) == null) {
            aid3 = "";
        }
        pairArr[1] = TuplesKt.to("item_id", aid3);
        C1141390fhO value4 = this.f.getValue();
        if (value4 == null || (numLJI = value4.LJI()) == null || (string2 = numLJI.toString()) == null) {
            string2 = "";
        }
        pairArr[2] = TuplesKt.to("round_id", string2);
        C1141390fhO value5 = this.f.getValue();
        if (value5 == null || (strLIZ2 = value5.LIZ()) == null) {
            strLIZ2 = "";
        }
        pairArr[3] = TuplesKt.to("type", strLIZ2);
        C1141400fhP c1141400fhP = new C1141400fhP(1, aid2, "share_fission_inner_feed", json, MapsKt__MapsKt.hashMapOf(pairArr), 16);
        C412140Fz7 c412140Fz7 = ShareCommandApi.LIZ;
        final ALambdaS153S1200000_25 aLambdaS153S1200000_25 = new ALambdaS153S1200000_25(this, aweme, str, 8);
        c412140Fz7.getClass();
        if (context != null) {
            C1094660eU1 c1094660eU1 = new C1094660eU1();
            Integer num = c1141400fhP.LIZ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 1;
            }
            c1094660eU1.LJII = iIntValue;
            String str3 = c1141400fhP.LIZIZ;
            if (str3 == null) {
                str3 = "";
            }
            HashMap<String, String> map = c1141400fhP.LJFF;
            if (map == null) {
                map = new HashMap<>();
            }
            String str4 = c1141400fhP.LIZJ;
            if (str4 == null) {
                str4 = "";
            }
            c1094660eU1.LJIIIIZZ = new CommandMessageV2(str3, map, str4);
            String str5 = c1141400fhP.LIZJ;
            if (str5 == null) {
                str5 = "";
            }
            c1094660eU1.LJIIIZ = str5;
            c1094660eU1.LJFF = true;
            c1094660eU1.LIZLLL = "weixin";
            String str6 = c1141400fhP.LIZLLL;
            if (str6 != null) {
                str2 = str6;
            }
            c1094660eU1.LJIIJJI = str2;
            C1094720eU7 c1094720eU7 = new C1094720eU7(c1094660eU1);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
            if (iShareUtilServiceLJJJLIIL != null) {
                iShareUtilServiceLJJJLIIL.LJJIJIL(c1094720eU7, context, new C1094630eTy() { // from class: X.0fhR
                    @Override // X.C1094630eTy
                    public final void LIZIZ() {
                        ALog.i("ShareCommandApi", "shareCommand, onGo");
                    }

                    @Override // X.C1094630eTy
                    public final void LIZLLL() {
                        ALog.i("ShareCommandApi", "shareCommand, oncancel");
                    }

                    @Override // X.C1094630eTy
                    public final void LIZJ(String desc) {
                        Activity currentActivity;
                        Intrinsics.checkNotNullParameter(desc, "desc");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("shareCommand, onShow, desc=");
                        sb.append(desc);
                        ALog.i("ShareCommandApi", StringBuilderCache.release(sb));
                        C412140Fz7 c412140Fz72 = C412140Fz7.LIZ;
                        final Context context2 = context;
                        C537801wT.LIZIZ(new Runnable() { // from class: X.03hZ
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ String b = "链接已复制，分享给好友看看吧";

                            @Override // java.lang.Runnable
                            public final void run() {
                                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context2, this.b, null, null, 0, true, null, false, 204, null);
                            }
                        });
                        Context context3 = context;
                        if (((context3 instanceof Activity) && (currentActivity = (Activity) context3) != null) || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null || (currentActivity = ActivityStack.getTopActivity()) != null) {
                            Intent intent = new Intent("android.intent.action.MAIN");
                            intent.setFlags(268435456);
                            intent.addCategory("android.intent.category.HOME");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
                        }
                        Function0<Unit> function0 = aLambdaS153S1200000_25;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        C21032085r.LIZ(0, System.currentTimeMillis() - jCurrentTimeMillis, "/aweme/v2/platform/share/command/gen/", "");
                    }

                    @Override // X.C1094630eTy
                    public final void LIZ(C1094720eU7 config, Context context2) {
                        Intrinsics.checkNotNullParameter(config, "config");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        super.LIZ(config, context2);
                        ALog.i("ShareCommandApi", "shareCommand, onFail");
                        C21032085r.LIZ(-1, System.currentTimeMillis() - jCurrentTimeMillis, "/aweme/v2/platform/share/command/gen/", "gen fail");
                    }
                });
                return;
            }
            return;
        }
        ALog.e("ShareCommandApi", "shareCommand, context=null");
    }
}
