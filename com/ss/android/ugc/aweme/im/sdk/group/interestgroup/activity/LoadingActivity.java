package com.ss.android.ugc.aweme.im.sdk.group.interestgroup.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1726060uuP;
import X.C1745020vOz;
import X.C1750380vXd;
import X.C1831510xeU;
import X.C1866710yZG;
import X.C559630LqQ;
import X.InterfaceC1847080y3b;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.interestgroup.activity.LoadingActivity;
import com.ss.android.ugc.aweme.im.sdk.group.model.GetJumpResourceRequestBody;
import com.ss.android.ugc.aweme.im.sdk.group.model.GetJumpResourceResponse;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class LoadingActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int j = 0;
    public ImTextTitleBar d;
    public DmtStatusView e;
    public Bundle f;
    public Long g;
    public Long h;
    public Long i;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "LoadingActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivityInOutAnimation() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.int39.act.loa17", "com_ss_android_ugc_aweme_im_sdk_group_interestgroup_activity_LoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.gr.int39.act.loa17", "com_ss_android_ugc_aweme_im_sdk_group_interestgroup_activity_LoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(String str) throws Resources.NotFoundException {
        if (str == null || str.length() == 0) {
            Resources resources = getResources();
            if (resources != null) {
                str = resources.getString(R.string.__res_0x7f1145f0);
            } else {
                str = null;
            }
        }
        C1745020vOz.LJIIIIZZ(this, str, 0, 12);
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView != null) {
            dmtStatusView.showError();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Long longOrNull;
        Long longOrNull2;
        String string;
        String string2;
        String string3;
        String name = LoadingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1657);
        this.d = (ImTextTitleBar) findViewById(R.id.lec);
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.ldi);
        this.e = dmtStatusView;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.title(R.string.__res_0x7f11455a);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4571));
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), MiPushMessage.KEY_EXTRA);
        this.f = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        Long longOrNull3 = null;
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null && (string3 = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("type")) != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string3);
        } else {
            longOrNull = null;
        }
        this.g = longOrNull;
        Bundle bundle2 = this.f;
        if (bundle2 != null && (string2 = bundle2.getString("rule")) != null) {
            longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(string2);
        } else {
            longOrNull2 = null;
        }
        this.i = longOrNull2;
        Bundle bundle3 = this.f;
        if (bundle3 != null && (string = bundle3.getString("source")) != null) {
            longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(string);
        }
        this.h = longOrNull3;
        ImTextTitleBar imTextTitleBar = this.d;
        if (imTextTitleBar != null) {
            imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xg9
                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    this.LIZ.finish();
                }
            });
        }
        Z3(this, this.f);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LoadingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void Y3(Conversation conversation, String str) {
        String str2;
        Uri uri;
        String queryParameter;
        String queryParameter2;
        if (!isFinishing() && !isDestroyed()) {
            overridePendingTransition(0, 0);
            C1726060uuP.LIZJ(str, "custom_schema_redirect", "smart_router");
            String str3 = "";
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            try {
                uri = Uri.parse(str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.int39.act.loa17", "lred1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                uri = null;
            }
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "aweme://im/group/BadMembersManagement", false, 2, (Object) null) && conversation != null) {
                if (uri == null || (queryParameter = uri.getQueryParameter("enter_from")) == null) {
                    queryParameter = "";
                }
                if (uri != null && (queryParameter2 = uri.getQueryParameter("schema_link")) != null) {
                    str3 = queryParameter2;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("group_type", ConversationExtKt.LJJJLZIJ(conversation));
                linkedHashMap.put("enter_from", queryParameter);
                linkedHashMap.put("schema_link", str3);
                C1866710yZG.LJFF("group_manage_member_click", linkedHashMap);
            }
            finish();
        }
    }

    public final void Z3(final Context context, Bundle bundle) {
        String string;
        if (bundle == null) {
            return;
        }
        GetJumpResourceRequestBody getJumpResourceRequestBody = new GetJumpResourceRequestBody();
        getJumpResourceRequestBody.setJumpTargetType(this.g);
        getJumpResourceRequestBody.setSource(this.h);
        getJumpResourceRequestBody.setConvRuleType(this.i);
        HashMap map = new HashMap();
        Set<String> setKeySet = bundle.keySet();
        if (setKeySet != null) {
            for (String str : setKeySet) {
                if (!Intrinsics.areEqual(str, "type") && !Intrinsics.areEqual(str, "source") && !Intrinsics.areEqual(str, "rule") && !Intrinsics.areEqual(str, "transfer_with_loading_page") && (string = bundle.getString(str)) != null) {
                    map.put(str, string);
                }
            }
        }
        getJumpResourceRequestBody.setExt(map);
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        C1831510xeU.LIZJ(C1750380vXd.LIZ.platformResourceJumpGet(getJumpResourceRequestBody), new ApiObserver<GetJumpResourceResponse>(context, this) { // from class: X.0xg6
            public final /* synthetic */ LoadingActivity d;

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) throws Resources.NotFoundException {
                ApiServerException apiServerException;
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                String errorMsg = null;
                if ((e instanceof ApiServerException) && (apiServerException = (ApiServerException) e) != null) {
                    errorMsg = apiServerException.getErrorMsg();
                }
                this.d.X3(errorMsg);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(GetJumpResourceResponse getJumpResourceResponse) throws Resources.NotFoundException {
                String strLJJLIIIJLLLLLLLZ;
                String strRemove;
                final String string2;
                GetJumpResourceResponse getJumpResourceResponse2 = getJumpResourceResponse;
                String str2 = null;
                if (getJumpResourceResponse2 != null && (strLJJLIIIJLLLLLLLZ = getJumpResourceResponse2.LJJLIIIJLLLLLLLZ()) != null && strLJJLIIIJLLLLLLLZ.length() != 0) {
                    String strLJJLIIIJLLLLLLLZ2 = getJumpResourceResponse2.LJJLIIIJLLLLLLLZ();
                    Map<String, String> mapLJJLIIIJLJLI = getJumpResourceResponse2.LJJLIIIJLJLI();
                    if (mapLJJLIIIJLJLI != null) {
                        strRemove = mapLJJLIIIJLJLI.remove("conversation_id");
                    } else {
                        strRemove = null;
                    }
                    Map<String, String> mapLJJLIIIJLJLI2 = getJumpResourceResponse2.LJJLIIIJLJLI();
                    LoadingActivity loadingActivity = this.d;
                    Intrinsics.checkNotNull(strLJJLIIIJLLLLLLLZ2);
                    loadingActivity.getClass();
                    try {
                        Uri.Builder builderBuildUpon = Uri.parse(strLJJLIIIJLLLLLLLZ2).buildUpon();
                        if (mapLJJLIIIJLJLI2 != null) {
                            for (Map.Entry<String, String> entry : mapLJJLIIIJLJLI2.entrySet()) {
                                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                            }
                        }
                        builderBuildUpon.appendQueryParameter("need_out_animation", "4");
                        builderBuildUpon.appendQueryParameter("not_in_need_out", ProfileManager.VERSION);
                        if (StringsKt__StringsKt.contains$default((CharSequence) strLJJLIIIJLLLLLLLZ2, (CharSequence) "//chatting/message", false, 2, (Object) null)) {
                            builderBuildUpon.appendQueryParameter("version", "v2");
                        }
                        string2 = builderBuildUpon.build().toString();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.int39.act.loa17", "appar", "java/lang/Throwable", ProfileManager.VERSION);
                        C559630LqQ.LJI(th, false, false, 14);
                        string2 = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("schema is ");
                    sb.append(string2);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (strRemove != null && strRemove.length() != 0) {
                        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                        final LoadingActivity loadingActivity2 = this.d;
                        c20433414qfLIZ.LJIIIIZZ(strRemove, new IRequestListener<Conversation>() { // from class: X.0xg5
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) throws Resources.NotFoundException {
                                loadingActivity2.X3(null);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation) {
                                loadingActivity2.Y3(conversation, string2);
                            }
                        });
                        return;
                    }
                    this.d.Y3(null, string2);
                    return;
                }
                LoadingActivity loadingActivity3 = this.d;
                if (getJumpResourceResponse2 != null) {
                    str2 = getJumpResourceResponse2.status_msg;
                }
                loadingActivity3.X3(str2);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                FragmentActivity fragmentActivity;
                this.d = this;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                super(fragmentActivity);
            }
        }, null);
    }
}
