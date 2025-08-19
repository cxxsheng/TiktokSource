package com.ss.android.ugc.aweme.account.business.subaccount;

import X.C012E;
import X.C0VIY;
import X.C0VL1;
import X.C0X1W;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1515905pq;
import X.C400101aG;
import X.C793460Uxh;
import X.C800340VKz;
import X.InterfaceC539680KzL;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CreateSubAccountFinishActivity extends AmeSSActivity implements InterfaceC539680KzL {
    public Map<Integer, View> a = new LinkedHashMap();
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = "";
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 332));

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(String str) {
    }

    public final void X3() {
        a4(this.d);
        DuxToast.showText(this, "头像或昵称更新失败，为你分配默认资料");
        AccountLog.LIZJ("CreateSubAccountFinishActivity", "commit user info failed");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            List<C0VL1> list = C0VIY.LIZ;
            C800340VKz.LIZ(extras);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.sub5.CreateSubAccountFinishActivity", "com_ss_android_ugc_aweme_account_business_subaccount_CreateSubAccountFinishActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.sub5.CreateSubAccountFinishActivity", "com_ss_android_ugc_aweme_account_business_subaccount_CreateSubAccountFinishActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        String str;
        AccountCommitSubAccountMsgApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(AccountCommitSubAccountMsgApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        AccountCommitSubAccountMsgApi accountCommitSubAccountMsgApi = (AccountCommitSubAccountMsgApi) objCreate;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("uid", AccountProxyService.userService().getCurUserId());
        pairArr[1] = TuplesKt.to("nickname", this.c);
        AccountProxyService.vcdService().getClass();
        if (C400101aG.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("is_vcd", str);
        accountCommitSubAccountMsgApi.uploadSubAccountUserInfo(MapsKt__MapsKt.mapOf(pairArr)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 304), 90), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 305), 90));
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception exc) {
        AccountLog.LIZJ("CreateSubAccountFinishActivity", "upload avatar failed");
        Y3();
    }

    public final void Z3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Fresco.getImagePipeline().evictFromCache(uri);
        FrescoHelper.bindImage((RemoteImageView) _$_findCachedViewById(R.id.iv_avatar), uri.toString());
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

    public final void a4(String str) {
        TextView textView;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.fe5);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        if (!TextUtils.isEmpty(str) && (textView = (TextView) _$_findCachedViewById(R.id.fe5)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Hi~ ");
            sb.append(str);
            sb.append("，新账号创建成功");
            textView.setText(StringBuilderCache.release(sb));
        }
        if (!TextUtils.isEmpty(this.e) && !TextUtils.isEmpty(this.f)) {
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.fe4);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(0);
            }
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.fe4);
            if (textView2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("后续可通过 ");
                sb2.append(this.e);
                sb2.append(" 绑定的手机号 ");
                sb2.append(this.f);
                sb2.append(" 来登录");
                textView2.setText(StringBuilderCache.release(sb2));
            }
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.wiw);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(8);
        }
        C0X1W.LIZ((Dialog) this.g.getValue());
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LJFF.LIZLLL("create_sub_account_finish");
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
        String uri;
        String str;
        AccountLog.LIZJ("CreateSubAccountFinishActivity", "upload avatar success");
        AccountCommitSubAccountMsgApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(AccountCommitSubAccountMsgApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        AccountCommitSubAccountMsgApi accountCommitSubAccountMsgApi = (AccountCommitSubAccountMsgApi) objCreate;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("uid", AccountProxyService.userService().getCurUserId());
        if (avatarUri != null) {
            uri = avatarUri.getUri();
        } else {
            uri = null;
        }
        pairArr[1] = TuplesKt.to("avatar_uri", String.valueOf(uri));
        pairArr[2] = TuplesKt.to("nickname", this.c);
        AccountProxyService.vcdService().getClass();
        if (C400101aG.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("is_vcd", str);
        accountCommitSubAccountMsgApi.uploadSubAccountUserInfo(MapsKt__MapsKt.mapOf(pairArr)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 302), 90), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 303), 90));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        int i;
        String string5;
        GenericDraweeHierarchy genericDraweeHierarchy;
        String name = CreateSubAccountFinishActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d037b);
        getWindow().setStatusBarColor(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow())) ^ 8192);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), -1);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.wiw);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.root_view);
        if (view_$_findCachedViewById2 != null) {
            ViewExtensionsKt.LJIIIIZZ(view_$_findCachedViewById2);
        }
        C0X1W.LIZJ((Dialog) this.g.getValue());
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._2_q_res_0x7f0abdd6);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(4);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.user_name_container);
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setVisibility(4);
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.uom);
        if (view_$_findCachedViewById5 != null) {
            view_$_findCachedViewById5.setVisibility(8);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.header_view);
        if (view_$_findCachedViewById6 != null) {
            view_$_findCachedViewById6.setVisibility(4);
            ViewGroup.LayoutParams layoutParams = view_$_findCachedViewById6.getLayoutParams();
            layoutParams.height = UnitUtils.dp2px(44.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById6, layoutParams);
        }
        DraweeView draweeView = (DraweeView) _$_findCachedViewById(R.id.iv_avatar);
        if (draweeView != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
            genericDraweeHierarchy.setPlaceholderImage(R.drawable.__res_0x7f080764);
        }
        Bundle extras = getIntent().getExtras();
        String str = "";
        if (extras == null || (string = extras.getString("sub_account_avatar_path")) == null) {
            string = "";
        }
        this.b = string;
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            extras2.getString("sub_account_default_avatar_url");
        }
        Bundle extras3 = getIntent().getExtras();
        if (extras3 == null || (string2 = extras3.getString("sub_account_nick_name")) == null) {
            string2 = "";
        }
        this.c = string2;
        Bundle extras4 = getIntent().getExtras();
        if (extras4 == null || (string3 = extras4.getString("sub_account_default_name")) == null) {
            string3 = "";
        }
        this.d = string3;
        Bundle extras5 = getIntent().getExtras();
        if (extras5 == null || (string4 = extras5.getString("cur_account_nick_name")) == null) {
            string4 = "";
        }
        this.e = string4;
        Bundle extras6 = getIntent().getExtras();
        if (extras6 != null && (string5 = extras6.getString("cur_account_mask_phone")) != null) {
            str = string5;
        }
        this.f = str;
        if (TextUtils.isEmpty(this.b)) {
            Y3();
        } else {
            C1515905pq c1515905pq = new C1515905pq();
            c1515905pq.LIZ.bindView(this);
            c1515905pq.LIZ.initHeadUploadHelper(this, null);
            c1515905pq.LIZ.uploadAvatar(this.b, null);
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.bgz);
        if (duxAccountActionButton != null) {
            if (C012E.LIZ) {
                i = R.string.__res_0x7f1130a6;
            } else {
                i = R.string.__res_0x7f11085f;
            }
            DuxAccountActionButton.LJFF(duxAccountActionButton, Integer.valueOf(i), null, null, 6);
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.bgz);
        if (view_$_findCachedViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById7, new ACListenerS40S0100000_2(this, 1323));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CreateSubAccountFinishActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
