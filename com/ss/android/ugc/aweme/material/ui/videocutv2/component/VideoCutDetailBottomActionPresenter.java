package com.ss.android.ugc.aweme.material.ui.videocutv2.component;

import X.C03GQ;
import X.C1324980kTV;
import X.C1324990kTW;
import X.C1325190kTq;
import X.C1325200kTr;
import X.C1325270kTy;
import X.C1325320kU3;
import X.C1325540kUP;
import X.C1325590kUU;
import X.C13385055o;
import X.C1355705Ce;
import X.C555070Lj4;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;
import com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class VideoCutDetailBottomActionPresenter extends C13385055o {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 411));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 410));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 408));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 409));
    public boolean e;
    public boolean f;

    @Override // X.C13385055o, X.AbstractC2239808jJ, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC2239808jJ
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    public final void a0() {
        b0().setVisibility(8);
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        VideoCutDetailUtils.LJFF();
    }

    public final C1325270kTy d0() {
        return (C1325270kTy) this.a.getValue();
    }

    @Override // X.C13385055o, X.AbstractC2239808jJ
    public final void U() {
        super.U();
        LargeFontModeService.LIZ().getCurrentFontScale();
        V().setVisibility(8);
        c0().setVisibility(8);
        EventBusWrapper.register(this);
    }

    public final FrameLayout b0() {
        return (FrameLayout) getQuery().find(R.id.iv__res_0x7f0a3cff).view();
    }

    public final ImageView c0() {
        return (ImageView) getQuery().find(R.id.m36).view();
    }

    public final void m0() {
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        if (VideoCutDetailUtils.LIZJ()) {
            b0().setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(b0(), new ACListenerS40S0100000_2(this, 3112));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0() {
        Integer num = (Integer) ((C1355705Ce) this.d.getValue()).f.getValue();
        if (num != null && num.intValue() == 1) {
            V().setVisibility(0);
        }
    }

    @Override // X.AbstractC2239808jJ
    public final void T() {
        d0().b.observe(getQContext().lifecycleOwner(), new C03GQ(new ALambdaS912S0100000_28(this, 208)));
        ((C1325200kTr) this.c.getValue()).p.observe(getQContext().lifecycleOwner(), new C03GQ(new ALambdaS912S0100000_28(this, 209)));
        ((C1355705Ce) this.d.getValue()).f.observe(getQContext().lifecycleOwner(), new C03GQ(new ALambdaS912S0100000_28(this, 210)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1324980kTV Z() throws JSONException {
        String trendsPassThroughJson;
        String strSafeGetQueryParameter;
        String uid;
        Intent intent;
        String stringExtra;
        Intent intent2;
        String stringExtra2;
        User userLIZ;
        String strLJIILLIIL;
        Unit unit;
        String queryParameter;
        String queryParameter2;
        Intent intent3 = getQContext().activity().getIntent();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mv_source", "page_anchor");
        Object value = d0().f.getValue();
        String str = "";
        if (value == null) {
            value = "";
        }
        jSONObject.put("videocut_group_id", value);
        Object value2 = d0().q.getValue();
        if (value2 == null) {
            value2 = "";
        }
        jSONObject.put("activity_mob_json", value2);
        FollowShotDetailParam followShotDetailParam = d0().s;
        if (followShotDetailParam != null) {
            trendsPassThroughJson = followShotDetailParam.getTrendsPassThroughJson();
        } else {
            trendsPassThroughJson = null;
        }
        jSONObject.putOpt("pass_through_mob_params", trendsPassThroughJson);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        Uri data = intent3.getData();
        if (data != null) {
            strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(data, "server_jump_lv_schema");
        } else {
            strSafeGetQueryParameter = null;
        }
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        String strValueOf = String.valueOf(d0().d.getValue());
        String str2 = (String) d0().f.getValue();
        String str3 = (String) d0().o.getValue();
        String stringExtra3 = intent3.getStringExtra("enter_from");
        if (!Intrinsics.areEqual(stringExtra3, "lv_general_search")) {
            stringExtra3 = null;
        }
        Intent intent4 = getQContext().activity().getIntent();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (AccountProxyService.userService().isLogin()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            linkedHashMap.put("aweme_user_id", curUserId);
        }
        try {
            Uri data2 = intent4.getData();
            if (data2 != null && (queryParameter2 = data2.getQueryParameter("server_jump_lv_params")) != null) {
                linkedHashMap.putAll(PrefetchConfigKt.toStringMap(new JSONObject(queryParameter2)));
            }
            Uri data3 = intent4.getData();
            if (data3 != null && (queryParameter = data3.getQueryParameter("jump_videocut_params")) != null) {
                linkedHashMap.putAll(PrefetchConfigKt.toStringMap(new JSONObject(queryParameter)));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.ui.vid42.com3.vid154", "cjutvicutexi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1325190kTq c1325190kTq = (C1325190kTq) d0().b.getValue();
        if (c1325190kTq != null) {
            Integer numValueOf = Integer.valueOf(c1325190kTq.LJIIIIZZ());
            if (numValueOf.intValue() != -1) {
                linkedHashMap.put("free_paid_template", String.valueOf(numValueOf.intValue()));
            }
        }
        C1325190kTq c1325190kTq2 = (C1325190kTq) d0().b.getValue();
        if (c1325190kTq2 != null && (strLJIILLIIL = c1325190kTq2.LJIILLIIL()) != null && strLJIILLIIL.length() > 0) {
            linkedHashMap.put("prefetch_json", strLJIILLIIL);
        }
        C1325190kTq c1325190kTq3 = (C1325190kTq) ((VideoCutDetailPageViewModel) this.b.getValue()).c.getValue();
        if (c1325190kTq3 == null || (userLIZ = c1325190kTq3.LIZ()) == null || (uid = userLIZ.getUid()) == null) {
            uid = "";
        }
        linkedHashMap.put("author_id", uid);
        Intent intent5 = getQContext().activity().getIntent();
        if ((intent5 == null || (stringExtra = intent5.getStringExtra("from_entrance")) == null) && ((intent = getQContext().activity().getIntent()) == null || (stringExtra = intent.getStringExtra("enter_from")) == null)) {
            stringExtra = "";
        }
        linkedHashMap.put("from_entrance", stringExtra);
        Intent intent6 = getQContext().activity().getIntent();
        if ((intent6 != null && (stringExtra2 = intent6.getStringExtra("diversion_enter_from")) != null) || ((intent2 = getQContext().activity().getIntent()) != null && (stringExtra2 = intent2.getStringExtra("enter_from")) != null)) {
            str = stringExtra2;
        }
        linkedHashMap.put("diversion_enter_from", str);
        return new C1324980kTV(strSafeGetQueryParameter, fragmentActivityActivity, strValueOf, str2, str3, "aweme_template", stringExtra3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C13385055o
    public final void Y() {
        int i;
        long jLongValue;
        String uid;
        String strSafeGetQueryParameter;
        Uri data;
        Integer numValueOf;
        User userLIZ;
        String str;
        long jLongValue2;
        String uid2;
        User userLIZ2;
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        String str2 = "";
        String trendsPassThroughJson = null;
        int i2 = 0;
        if (VideoCutDetailUtils.LJIIIZ(getQContext().activity())) {
            IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_lv_publish");
            eventMapBuilderNewBuilder.appendParam("group_id", (String) d0().f.getValue());
            eventMapBuilderNewBuilder.appendParam("jianying_mv_id", d0().d.getValue());
            eventMapBuilderNewBuilder.appendParam("shoot_way", "lv_sync");
            eventMapBuilderNewBuilder.appendParam("enter_from", "jianying_mv_h5");
            eventMapBuilderNewBuilder.appendParam("content_type", "jianying_mv");
            FollowShotDetailParam followShotDetailParam = d0().s;
            if (followShotDetailParam != null) {
                trendsPassThroughJson = followShotDetailParam.getTrendsPassThroughJson();
            }
            CommonUtilsKt.LIZ(eventMapBuilderNewBuilder, trendsPassThroughJson);
            boolean zAreEqual = Intrinsics.areEqual(getQContext().activity().getIntent().getStringExtra("enter_from"), "lv_general_search");
            if (zAreEqual) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("if_lv_search", str);
            if (zAreEqual) {
                eventMapBuilderNewBuilder.appendParam("shoot_way", "lv_general_search");
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            String str3 = (String) d0().q.getValue();
            if (str3 != null && str3.length() != 0) {
                try {
                    for (Map.Entry<String, Object> entry : BtmExtKt.toMap(new JSONObject(str3)).entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            eventMapBuilderNewBuilder.appendParam(key, (String) value);
                        } else {
                            eventMapBuilderNewBuilder.appendParam(key, value);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat.ui.vid42.com3.vid256", "maccon2", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilderNewBuilder.builder());
            Lazy lazy2 = VideoCutDetailUtils.LIZIZ;
            C1325190kTq c1325190kTq = (C1325190kTq) d0().b.getValue();
            if (c1325190kTq != null && c1325190kTq.LJIIJ() == 1) {
                i2 = 1;
            }
            int i3 = i2 ^ 1;
            Long l = (Long) d0().d.getValue();
            if (l != null) {
                jLongValue2 = l.longValue();
            } else {
                jLongValue2 = 0;
            }
            C1325190kTq c1325190kTq2 = (C1325190kTq) d0().b.getValue();
            if (c1325190kTq2 == null || (userLIZ2 = c1325190kTq2.LIZ()) == null || (uid2 = userLIZ2.getUid()) == null) {
                uid2 = "";
            }
            String str4 = (String) d0().f.getValue();
            if (str4 != null) {
                str2 = str4;
            }
            VideoCutDetailUtils.LJIIJ("button", 1, i3, jLongValue2, uid2, str2, "template_collection_page", C1325320kU3.LIZLLL(getQContext().activity()), getQContext().activity().getIntent().getStringExtra("lv_log_extra"));
            VideoCutDetailUtils.LJIILJJIL(Z());
        } else {
            C1325190kTq c1325190kTq3 = (C1325190kTq) d0().b.getValue();
            if (c1325190kTq3 != null && c1325190kTq3.LJIIJ() == 1) {
                i = 1;
            } else {
                i = 0;
            }
            int i4 = i ^ 1;
            Long l2 = (Long) d0().d.getValue();
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            C1325190kTq c1325190kTq4 = (C1325190kTq) d0().b.getValue();
            if (c1325190kTq4 == null || (userLIZ = c1325190kTq4.LIZ()) == null || (uid = userLIZ.getUid()) == null) {
                uid = "";
            }
            String str5 = (String) d0().f.getValue();
            if (str5 != null) {
                str2 = str5;
            }
            VideoCutDetailUtils.LJIIJ("download", 0, i4, jLongValue, uid, str2, "template_collection_page", C1325320kU3.LIZLLL(getQContext().activity()), getQContext().activity().getIntent().getStringExtra("lv_log_extra"));
            Intent intent = getQContext().activity().getIntent();
            Long l3 = (Long) d0().d.getValue();
            String str6 = (String) d0().f.getValue();
            String str7 = (String) d0().k.getValue();
            String str8 = (String) d0().f3177m.getValue();
            if (str8 != null && str8.length() > 0) {
                strSafeGetQueryParameter = (String) d0().f3177m.getValue();
            } else if (intent != null && (data = intent.getData()) != null) {
                strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(data, "server_jump_lv_schema");
            } else {
                strSafeGetQueryParameter = null;
            }
            VideoCutDetailUtils.LJIJI(new C1324990kTW(l3, str6, null, null, null, str7, strSafeGetQueryParameter, Z(), 28));
            FragmentActivity fragmentActivityActivity = getQContext().activity();
            String stringExtra = getQContext().activity().getIntent().getStringExtra("download_url");
            if (stringExtra == null || stringExtra.length() <= 0) {
                C1325190kTq c1325190kTq5 = (C1325190kTq) d0().b.getValue();
                if (c1325190kTq5 != null) {
                    numValueOf = Integer.valueOf(c1325190kTq5.LJIIJ());
                } else {
                    numValueOf = null;
                }
                stringExtra = VideoCutDetailUtils.LJII(numValueOf, (String) d0().f.getValue(), (String) d0().k.getValue());
            }
            C1325540kUP.LIZ(fragmentActivityActivity, stringExtra, null);
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("shoot_way", "lv_sync");
        eventMapBuilderNewBuilder2.appendParam("content_type", "jianying");
        eventMapBuilderNewBuilder2.appendParam("jianying_mv_id", d0().d.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_upload_tab", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBottomActionPresenter", "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBottomActionPresenter", "onBottomButtonClicked", "(Landroid/view/View;)V", "0");
    }

    public final void i0(int i) {
        c0().setVisibility(0);
        Drawable drawable = c0().getDrawable();
        if ((drawable instanceof ClipDrawable) && drawable != null) {
            drawable.setLevel(i * 100);
        }
    }

    public final void f0(boolean z) {
        String string;
        DmtTextView dmtTextViewX = X();
        if (z) {
            string = C555070Lj4.LIZIZ(R.string.__res_0x7f112dae);
        } else {
            string = ResUtilKt.getString(R.string.__res_0x7f112db4);
        }
        dmtTextViewX.setText(string);
        W().setVisibility(0);
        i0(100);
    }

    @Subscribe
    public final void onVideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoCutDownloadStatusChangeEvent, ");
        sb.append(event);
        CrashlyticsWrapper.log("VideoCutDetailBottomActionPresenter", StringBuilderCache.release(sb));
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        boolean zLJIIIZ = VideoCutDetailUtils.LJIIIZ(getQContext().activity());
        if (zLJIIIZ) {
            C1325200kTr c1325200kTr = (C1325200kTr) getQContext().vmOfActivity(C1325200kTr.class);
            Boolean bool = Boolean.TRUE;
            MutableLiveData<Boolean> mutableLiveData = c1325200kTr.f3174m;
            if (bool != null) {
                mutableLiveData.setValue(bool);
            }
        } else {
            C1325200kTr c1325200kTr2 = (C1325200kTr) getQContext().vmOfActivity(C1325200kTr.class);
            Boolean bool2 = Boolean.FALSE;
            MutableLiveData<Boolean> mutableLiveData2 = c1325200kTr2.f3174m;
            if (bool2 != null) {
                mutableLiveData2.setValue(bool2);
            }
        }
        switch (C1325590kUU.LIZ[event.LIZ.ordinal()]) {
            case 1:
                e0("download_start", event);
                break;
            case 2:
                i0(event.LIZJ);
                X().setText(getQContext().context().getResources().getString(R.string.__res_0x7f112db5, Integer.valueOf(event.LIZJ)));
                W().setVisibility(8);
                m0();
                VideoCutDetailUtils.LJFF();
                break;
            case 3:
                i0(event.LIZJ);
                X().setText(getQContext().context().getResources().getString(R.string.__res_0x7f112db3, Integer.valueOf(event.LIZJ)));
                W().setVisibility(8);
                m0();
                e0("download_suspend", event);
                break;
            case 4:
                f0(zLJIIIZ);
                a0();
                e0("download_finish", event);
                break;
            case 5:
                f0(zLJIIIZ);
                a0();
                break;
            case 6:
                a0();
                if (W().getVisibility() == 8) {
                    e0("download_cancel", event);
                }
                f0(zLJIIIZ);
                break;
            default:
                f0(zLJIIIZ);
                a0();
                break;
        }
        if (this.e) {
            k0();
        }
        this.f = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0(String str, VideoCutDownloadStatusChangeEvent videoCutDownloadStatusChangeEvent) {
        Long lValueOf;
        long jLongValue;
        String uid;
        User userLIZ;
        String str2;
        HashMap<String, String> map = videoCutDownloadStatusChangeEvent.LIZLLL;
        int i = 0;
        if (map != null && map.containsKey("template_id")) {
            HashMap<String, String> map2 = videoCutDownloadStatusChangeEvent.LIZLLL;
            if (map2 != null && (str2 = map2.get("template_id")) != null) {
                lValueOf = Long.valueOf(Long.parseLong(str2));
            } else {
                lValueOf = null;
            }
        } else {
            lValueOf = (Long) d0().d.getValue();
        }
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        boolean zLJIIIZ = VideoCutDetailUtils.LJIIIZ(getQContext().context());
        C1325190kTq c1325190kTq = (C1325190kTq) d0().b.getValue();
        if (c1325190kTq != null && c1325190kTq.LJIIJ() == 1) {
            i = 1;
        }
        int i2 = i ^ 1;
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        C1325190kTq c1325190kTq2 = (C1325190kTq) d0().b.getValue();
        String str3 = "";
        if (c1325190kTq2 == null || (userLIZ = c1325190kTq2.LIZ()) == null || (uid = userLIZ.getUid()) == null) {
            uid = "";
        }
        String str4 = (String) d0().f.getValue();
        if (str4 != null) {
            str3 = str4;
        }
        VideoCutDetailUtils.LJIIL(str, zLJIIIZ ? 1 : 0, i2, jLongValue, uid, str3, null, videoCutDownloadStatusChangeEvent.LIZLLL, getQContext().activity().getIntent().getStringExtra("lv_log_extra"), 64);
    }
}
