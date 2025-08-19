package com.ss.android.ugc.gamora.editor.cutsame.scene;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2317371Fga;
import Y.ACListenerS62S0100000_25;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.view.JsonRecyclerView;
import io.reactivex.Single;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MultipartBody;
import retrofit2.http.Body;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

/* loaded from: classes19.dex */
public final class SmartVideoTestActivity extends AppCompatActivity {
    public static final /* synthetic */ int f = 0;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(563));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(662));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(663));
    public EpTemplateWrapper e;

    public interface NetApi {
        @POST("/faas/services/tt41066dui1tz32x31/invoke/sendMessageToUser")
        Single<Object> sendMessageToUser(@Body SendMessageToUserBean sendMessageToUserBean);

        @POST("/uploadfiletocdn")
        @Multipart
        Single<UploadFileResponse> upload(@Part MultipartBody.Part part);
    }

    public static final class UploadFileResponse {
        public final List<String> data;
        public final String result;

        public final List<String> getData() {
            return this.data;
        }

        public final String getResult() {
            return this.result;
        }

        public UploadFileResponse() {
            this(null, null);
        }

        public UploadFileResponse(List<String> list, String str) {
            this.data = list;
            this.result = str;
        }
    }

    public static final class SendMessageToUserBean {
        public final String email;
        public final String msg;

        @SerializedName("msg_title")
        public final String msgTitle;

        public SendMessageToUserBean() {
            this(null, null, null);
        }

        public SendMessageToUserBean(String str, String str2, String str3) {
            this.email = str;
            this.msg = str2;
            this.msgTitle = str3;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.cut1.sce.SmartVideoTestActivity", "com_ss_android_ugc_gamora_editor_cutsame_scene_SmartVideoTestActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.ga.ed.cut1.sce.SmartVideoTestActivity", "com_ss_android_ugc_gamora_editor_cutsame_scene_SmartVideoTestActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        String name = SmartVideoTestActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0164);
        Parcelable parcelableExtra = getIntent().getParcelableExtra("TEMPLATE_INFO");
        Intrinsics.checkNotNull(parcelableExtra);
        EpTemplateWrapper epTemplateWrapper = (EpTemplateWrapper) parcelableExtra;
        this.e = epTemplateWrapper;
        Gson gson = C2317371Fga.LIZIZ;
        if (epTemplateWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            epTemplateWrapper = null;
        }
        String json = GsonProtectorUtils.toJson(gson, epTemplateWrapper);
        if (json != null && json.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ((JsonRecyclerView) _$_findCachedViewById(R.id.nvn)).LJIJJLI(json);
        }
        ((JsonRecyclerView) _$_findCachedViewById(R.id.nvn)).setScaleEnable(true);
        ((TextView) _$_findCachedViewById(R.id.hyl)).setText(((Keva) this.b.getValue()).getString("email", ""));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.bko), new ACListenerS62S0100000_25(this, 33));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SmartVideoTestActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
