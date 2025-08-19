package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.widget;

import X.C0UUL;
import X.C1026570ciC;
import X.C1026620ciH;
import X.C1027390cjW;
import X.C1047010dFA;
import X.C368360EPn;
import X.InterfaceC1026950cio;
import Y.AConsumerS111S0100000_24;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaAlgInfo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaGrassInfo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.net.ECVideoMallApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommentWidget implements InterfaceC1026950cio {
    public Aweme LIZ;
    public final Set<String> LIZIZ = new LinkedHashSet();
    public long LIZJ;
    public final ECVideoMallApi LIZLLL;
    public final Gson LJ;

    @Override // X.InterfaceC1026950cio
    public final void LIZLLL(int i) {
    }

    @Override // X.InterfaceC1026950cio
    public final void LJFF() {
    }

    @Override // X.InterfaceC1026950cio
    public final void LJIIIZ(int i, int i2) {
    }

    @Override // X.InterfaceC1026950cio
    public final void onPause() {
    }

    @Override // X.InterfaceC1026950cio
    public final void onResume() {
    }

    @Override // X.InterfaceC1026950cio
    public final void onAttach() {
        EventBus.getDefault().register(this);
    }

    @Override // X.InterfaceC1026950cio
    public final void onDestroy() {
        EventBus.getDefault().unregister(this);
    }

    public CommentWidget() {
        ECVideoMallApi.LIZ.getClass();
        this.LIZLLL = C1047010dFA.LIZ();
        this.LJ = new Gson();
    }

    @Override // X.InterfaceC1026950cio
    public final void LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1026950cio
    public final void LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.InterfaceC1026950cio
    public final void LJ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC1026950cio
    public final void LJI(C1026620ciH event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1026950cio
    public final void LJIIJ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Subscribe
    public final void onSendComment(C0UUL event) throws JSONException {
        final String str;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        final String str2 = event.LIZ;
        if (str2 == null || (str = event.LIZIZ) == null) {
            return;
        }
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str2, aid) && !StringsKt__StringsKt.isBlank(str)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (this.LIZIZ.contains(strRelease) && jCurrentTimeMillis - this.LIZJ <= 100) {
                return;
            }
            this.LIZIZ.add(strRelease);
            this.LIZJ = jCurrentTimeMillis;
            IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trigger_source", UGCMonitor.EVENT_COMMENT);
            jSONObject.put(UGCMonitor.EVENT_COMMENT, str);
            jSONObject.put("group_id", str2);
            core.runTask("ecom_act_after_video", new PTYTaskData(jSONObject), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.widget.CommentWidget$sendCommentToPitaya$2
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                    JSONObject params;
                    Double commentBuzIntentionScore;
                    CommentWidget commentWidget = this.this$0;
                    commentWidget.getClass();
                    if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                        try {
                            PitayaGrassInfo pitayaGrassInfo = (PitayaGrassInfo) commentWidget.LJ.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), PitayaGrassInfo.class);
                            if (pitayaGrassInfo != null) {
                                if (Intrinsics.areEqual(pitayaGrassInfo.getShouldReqBuzIntention(), Boolean.TRUE)) {
                                    final CommentWidget commentWidget2 = this.this$0;
                                    final String str3 = str;
                                    final String str4 = str2;
                                    commentWidget2.LIZLLL.requestCommentType(new C368360EPn(str3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.widget.CommentWidget$requestCommentType$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(String str5) {
                                            try {
                                                JSONObject jSONObjectLJ = C1027390cjW.LJ(str5);
                                                if (jSONObjectLJ != null && jSONObjectLJ.optInt("comment_type") == 1) {
                                                    CommentWidget commentWidget3 = commentWidget2;
                                                    String str6 = str4;
                                                    String str7 = str3;
                                                    commentWidget3.getClass();
                                                    CommentWidget.LIZ(str6, str7);
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.w.CommentWidget$requestCommentType$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                                EnsureManager.ensureNotReachHere(e);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, 29), new AConsumerS111S0100000_24(AFLambdaS382S0000000_24.get$arr$(67), 29));
                                    return;
                                }
                                PitayaAlgInfo pitayaAlgInfo = pitayaGrassInfo.getPitayaAlgInfo();
                                if (pitayaAlgInfo != null && (commentBuzIntentionScore = pitayaAlgInfo.getCommentBuzIntentionScore()) != null && commentBuzIntentionScore.doubleValue() > 0.5d) {
                                    CommentWidget commentWidget3 = this.this$0;
                                    String str5 = str2;
                                    String str6 = str;
                                    commentWidget3.getClass();
                                    CommentWidget.LIZ(str5, str6);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.w.com19", "convertPitayaInfo", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                    }
                }
            });
        }
    }

    public static void LIZ(String str, String str2) {
        Object objCreateFailure;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyCommentResultToPitaya, aid: ");
        sb.append(str);
        sb.append(", text: ");
        sb.append(str2);
        ALog.i("CommentWidget", StringBuilderCache.release(sb));
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pitaya_method", "on_comment_with_purchase_intention");
            jSONObject.put("group_id", str);
            jSONObject.put(MiPushMessage.KEY_CONTENT, str2);
            objCreateFailure = jSONObject.put("purchase_intention", 1);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.f.vid16.w.com19", "notifyCommentResultToPitaya", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        core.runTask("pitaya_analyze_interest_on_good", new PTYTaskData(jSONObject), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.widget.CommentWidget$notifyCommentResultToPitaya$2
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notifyCommentResultToPitaya, success: ");
                sb2.append(z);
                ALog.i("CommentWidget", StringBuilderCache.release(sb2));
            }
        });
    }

    @Override // X.InterfaceC1026950cio
    public final void LJII(Aweme aweme, C1026570ciC c1026570ciC, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = aweme;
    }
}
