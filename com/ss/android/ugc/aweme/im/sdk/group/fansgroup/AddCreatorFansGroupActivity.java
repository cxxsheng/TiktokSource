package com.ss.android.ugc.aweme.im.sdk.group.fansgroup;

import X.AbstractActivityC1297010jkO;
import X.C0FQE;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1358480lLX;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1831230xe2;
import X.C1831510xeU;
import X.C1832910xgk;
import X.C1832960xgp;
import X.C1835810xlQ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C397450FbQ;
import X.C555440Ljf;
import X.InterfaceC1833140xh7;
import X.InterfaceC1847080y3b;
import X.InterfaceC2201251Aym;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import Y.ACListenerS73S0100000_36;
import Y.AObjectS173S0100000_36;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.GroupDetailApi;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsMenuResponse;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.AddCreatorFansGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupSettingItem;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.SwitchType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class AddCreatorFansGroupActivity extends AbstractActivityC1297010jkO implements InterfaceC2201251Aym, WeakHandler.IHandler {
    public static final /* synthetic */ int I = 0;
    public boolean A;
    public Fragment B;
    public String F;
    public int H;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10710t;
    public boolean u;
    public String v;
    public AvatarUri w;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 485));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 481));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 483));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 484));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 471));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 476));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 480));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 478));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 479));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 473));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 474));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10709m = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 472));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(534));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 470));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 477));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 487));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 486));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 482));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 475));
    public boolean z = true;
    public boolean C = true;
    public final String D = "";
    public int E = -1;
    public String G = "";

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
    }

    @Override // X.InterfaceC2201251Aym
    public final void onUploadAvatar() {
        a4().LJJIJ();
    }

    public final AvatarImageView Y3() {
        return (AvatarImageView) this.o.getValue();
    }

    public final DmtEditText Z3() {
        return (DmtEditText) this.f10709m.getValue();
    }

    public final InterfaceC1833140xh7 a4() {
        return (InterfaceC1833140xh7) this.r.getValue();
    }

    public final C1831230xe2 c4() {
        return (C1831230xe2) this.q.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        EventBusWrapper.post(new Object() { // from class: X.0LmU
        });
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.fan.add11", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_AddCreatorFansGroupActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.gr.fan.add11", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_AddCreatorFansGroupActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return X3(motionEvent);
        }
        boolean zX3 = X3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zX3;
    }

    @Override // X.InterfaceC2201251Aym
    public final void onChooseAvatar(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the filePath local is ");
        sb.append(str);
        IMLog.i("AddCreatorFansGroup", StringBuilderCache.release(sb));
        this.v = str;
        a4().LJJIII(str);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i));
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

    public final CheckMsgInfo h4(C1835810xlQ c1835810xlQ) {
        Integer statusCode;
        if (c1835810xlQ != null) {
            CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, c1835810xlQ.LJ);
            if (checkMsgInfo != null && ((statusCode = checkMsgInfo.getStatusCode()) == null || statusCode.intValue() != 7867)) {
                C1745020vOz.LJIIIIZZ(this, String.valueOf(checkMsgInfo.getStatusMsg()), 0, 12);
            }
            return checkMsgInfo;
        }
        return null;
    }

    public final boolean X3(MotionEvent event) {
        View currentFocus;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0 && (currentFocus = getCurrentFocus()) != null && (currentFocus instanceof DmtEditText)) {
            int[] iArr = {0, 0};
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(currentFocus, iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int height = currentFocus.getHeight() + i2;
            int width = currentFocus.getWidth() + i;
            if (event.getX() <= i || event.getX() >= width || event.getY() <= i2 || event.getY() >= height) {
                Intrinsics.checkNotNull(currentFocus);
                IBinder windowToken = currentFocus.getWindowToken();
                if (windowToken != null) {
                    Object systemService = getSystemService("input_method");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 2);
                }
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        String str;
        List<String> urlList;
        Object obj2 = null;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if (obj instanceof AvatarUri) {
            a4().dismissProgressDialog();
            ((ImImageView) this.g.getValue()).setVisibility(8);
            Y3().clearColorFilter();
            Object obj3 = message.obj;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
            AvatarUri avatarUri = (AvatarUri) obj3;
            this.w = avatarUri;
            if (avatarUri == null || (urlList = avatarUri.getUrlList()) == null || urlList.size() <= 0 || (str = urlList.get(0)) == null) {
                str = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("avatarFilePathLocal value is ");
            sb.append(this.v);
            IMLog.i("AddCreatorFansGroup", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("url cdn is ");
            sb2.append(str);
            IMLog.i("AddCreatorFansGroup", StringBuilderCache.release(sb2));
            C555440Ljf c555440Ljf = new C555440Ljf(Y3());
            c555440Ljf.LIZ("cause_AddCreatorFansGroupActivity");
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = str;
            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            return;
        }
        if (message != null) {
            obj2 = message.obj;
        }
        if (!(obj2 instanceof Exception)) {
            return;
        }
        a4().dismissProgressDialog();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("upload avatar fail errorMsg: ");
        Object obj4 = message.obj;
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type java.lang.Exception");
        sb3.append(((Throwable) obj4).getMessage());
        IMLog.e("AddCreatorFansGroup", StringBuilderCache.release(sb3));
        C1745020vOz.LJII(this, R.string.__res_0x7f113f32, 0, 12);
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Integer numValueOf;
        boolean z;
        boolean z2;
        boolean z3;
        Boolean boolValueOf;
        Integer numValueOf2;
        List<String> urlList;
        UrlModel avatarThumb;
        String stringExtra;
        Integer numValueOf3;
        String nickname;
        String string;
        String string2;
        String strSubstring;
        UrlModel avatarThumb2;
        String strLJJLIIIJLLLLLLLZ;
        Long lSafeToLong;
        String name = AddCreatorFansGroupActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d163c);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.zco);
        String stringExtra2 = null;
        viewGroup.addView(View.inflate(this, R.layout.__res_0x7f0d1a9b, null));
        View.inflate(this, R.layout.__res_0x7f0d1a9a, viewGroup);
        ((ImTextTitleBar) this.b.getValue()).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xh9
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
        Intent intent = getIntent();
        int intExtra = 0;
        if (intent != null) {
            numValueOf = Integer.valueOf(intent.getIntExtra("key_remain_fans_group_count", 0));
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() >= 0) {
            ((TextView) this.d.getValue()).setText(getString(R.string.__res_0x7f113f6d, numValueOf.toString()));
        }
        if (C0FQE.LIZIZ().isSecret()) {
            this.f10710t = false;
            this.s = false;
        } else {
            Intent intent2 = getIntent();
            if (intent2 != null && intent2.getIntExtra("key_live_auto_sync", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            this.s = z;
            Intent intent3 = getIntent();
            if (intent3 != null && intent3.getIntExtra("key_item_auto_sync", 0) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f10710t = z2;
        }
        Intent intent4 = getIntent();
        if (intent4 != null && intent4.getIntExtra("key_entry_need_review_default", 0) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.u = z3;
        Intent intent5 = getIntent();
        if (intent5 != null) {
            boolValueOf = Boolean.valueOf(intent5.getBooleanExtra("key_can_set_on_profile", true));
        } else {
            boolValueOf = null;
        }
        GroupSettingItem groupSettingItem = (GroupSettingItem) this.e.getValue();
        Boolean bool = Boolean.TRUE;
        groupSettingItem.setIsChecked(Intrinsics.areEqual(boolValueOf, bool));
        ((GroupSettingItem) this.e.getValue()).setOnSwitchChangeListener(new ALambdaS492S0200000_19(boolValueOf, this, 89));
        final C1831230xe2 c1831230xe2C4 = c4();
        c1831230xe2C4.a.setValue(bool);
        final long j = 0;
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(0L);
        if (conversationLJI != null && (strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJI)) != null && (lSafeToLong = IMExtKt.safeToLong(strLJJLIIIJLLLLLLLZ)) != null) {
            numValueOf2 = Integer.valueOf((int) lSafeToLong.longValue());
        } else {
            numValueOf2 = null;
        }
        GroupDetailApi.LIZ.getClass();
        C1831510xeU.LIZJ(GroupDetailApi.Companion.LIZIZ.getValue().getGroupSettingsMenuResponse(0L, 5, numValueOf2).retryWhen(new C1358480lLX()), new ApiObserver<GroupSettingsMenuResponse>() { // from class: X.0xgo
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                c1831230xe2C4.a.setValue(Boolean.FALSE);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(GroupSettingsMenuResponse groupSettingsMenuResponse) {
                List<C1832960xgp> menuList;
                boolean z4;
                GroupSettingsMenuResponse groupSettingsMenuResponse2 = groupSettingsMenuResponse;
                c1831230xe2C4.getClass();
                Conversation conversationLJI2 = C1723450uqC.LIZ().LJI(Long.valueOf(j));
                long j2 = j;
                ArrayList arrayList = new ArrayList();
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                boolean z5 = false;
                if (GroupConfigsManager.LLFF(conversationLJI2)) {
                    C1832970xgq c1832970xgq = new C1832970xgq();
                    C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                    String strValueOf = String.valueOf(j2);
                    Keva keva = c1754050vdYLJ.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("key_disable_adv_join");
                    sb.append(strValueOf);
                    if (keva.getInt(StringBuilderCache.release(sb), -1) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    c1832970xgq.LJFF = z4;
                    c1832970xgq.LIZLLL(C0FEA.LIZ(R.string.__res_0x7f1140f2));
                    c1832970xgq.LJI = SwitchType.DISABLE_ADV;
                    arrayList.add(c1832970xgq);
                }
                if (GroupConfigsManager.LLFFF(conversationLJI2)) {
                    C1832970xgq c1832970xgq2 = new C1832970xgq();
                    C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                    String strValueOf2 = String.valueOf(j2);
                    Keva keva2 = c1754050vdYLJ2.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("key_disable_hufen_join");
                    sb2.append(strValueOf2);
                    if (keva2.getInt(StringBuilderCache.release(sb2), -1) == 0) {
                        z5 = true;
                    }
                    c1832970xgq2.LJFF = z5;
                    c1832970xgq2.LIZLLL(C0FEA.LIZ(R.string.__res_0x7f1140f3));
                    String strLIZ = C0FEA.LIZ(R.string.__res_0x7f1140f4);
                    Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
                    c1832970xgq2.LJ = strLIZ;
                    c1832970xgq2.LJI = SwitchType.DISABLE_HUFEN;
                    arrayList.add(c1832970xgq2);
                }
                if (!arrayList.isEmpty()) {
                    if (groupSettingsMenuResponse2 != null) {
                        menuList = groupSettingsMenuResponse2.getMenuList();
                    } else {
                        menuList = null;
                    }
                    Intrinsics.checkNotNull(menuList, "null cannot be cast to non-null type java.util.ArrayList<com.ss.android.ugc.aweme.im.sdk.chatprofile.model.MenuGroup>");
                    C1832960xgp c1832960xgp = new C1832960xgp();
                    c1832960xgp.LJIIZILJ(arrayList);
                    c1832960xgp.LJIILLIIL();
                    c1832960xgp.LJIILL(C0FEA.LIZ(R.string.__res_0x7f1140f5));
                    ((ArrayList) menuList).add(c1832960xgp);
                }
                c1831230xe2C4.b.setValue(groupSettingsMenuResponse2);
                c1831230xe2C4.a.setValue(Boolean.FALSE);
            }
        }, null);
        c4().b.observe(this, new AObjectS173S0100000_36(this, 28));
        Z3().addTextChangedListener(new TextWatcher() { // from class: X.0xe0
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable != null && editable.length() == 0) {
                    this.a.Z3().setGravity(3);
                    ((ImImageView) this.a.p.getValue()).setVisibility(0);
                } else {
                    this.a.Z3().setGravity(17);
                    ((ImImageView) this.a.p.getValue()).setVisibility(8);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.a.Z3().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.Z3().getContext(), R.color.TextPrimary));
            }
        });
        Z3().setMaxWidth((int) (UIUtils.getScreenWidth(this) * 0.7f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.f.getValue(), new ACListenerS73S0100000_36(this, 43));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener((CompoundButton) this.x.getValue(), new CompoundButton.OnCheckedChangeListener() { // from class: X.0xh8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                this.a.z = z4;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Y3(), new ACListenerS45S0100000_8(this, 54));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.y.getValue(), new ACListenerS40S0100000_2(this, 2761));
        AvatarUri avatarUri = new AvatarUri();
        this.w = avatarUri;
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null && (avatarThumb2 = userLIZIZ.getAvatarThumb()) != null) {
            urlList = avatarThumb2.getUrlList();
        } else {
            urlList = null;
        }
        avatarUri.setUrlList(urlList);
        AvatarImageView avatarImageViewY3 = Y3();
        User userLIZIZ2 = C0FQE.LIZIZ();
        if (userLIZIZ2 != null) {
            avatarThumb = userLIZIZ2.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImFrescoHelper.LIZ(avatarImageViewY3, avatarThumb, "AddCreatorFansGroupActivity");
        Y3().setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
        Intent intent6 = getIntent();
        if (intent6 != null && (numValueOf3 = Integer.valueOf(intent6.getIntExtra("key_group_max_limt_count", 0))) != null && numValueOf != null) {
            int iIntValue = (numValueOf3.intValue() - numValueOf.intValue()) + 1;
            User userLIZIZ3 = C0FQE.LIZIZ();
            if (userLIZIZ3 != null) {
                nickname = userLIZIZ3.getNickname();
            } else {
                nickname = null;
            }
            if (iIntValue >= 1) {
                string = getString(R.string.__res_0x7f113f3a, nickname, String.valueOf(iIntValue));
            } else {
                string = getString(R.string.__res_0x7f113f3d, nickname);
            }
            Intrinsics.checkNotNull(string);
            if (string.length() > 20) {
                if (iIntValue >= 1) {
                    string2 = getString(R.string.__res_0x7f113f3b, String.valueOf(iIntValue));
                } else {
                    string2 = getString(R.string.__res_0x7f113f3c);
                }
                Intrinsics.checkNotNull(string2);
                if (nickname != null) {
                    strSubstring = nickname.substring(0, 20 - string2.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring);
                sb.append(string2);
                string = StringBuilderCache.release(sb);
            }
            Z3().setText(string);
            Z3().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060198));
            Z3().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0xdz
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z4) {
                    AddCreatorFansGroupActivity addCreatorFansGroupActivity = this.a;
                    if (addCreatorFansGroupActivity.C) {
                        DmtEditText dmtEditTextZ3 = addCreatorFansGroupActivity.Z3();
                        final AddCreatorFansGroupActivity addCreatorFansGroupActivity2 = this.a;
                        TimonTransmit.android_view_View_post(dmtEditTextZ3, new Runnable() { // from class: X.0xdy
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AddCreatorFansGroupActivity addCreatorFansGroupActivity3 = addCreatorFansGroupActivity2;
                                addCreatorFansGroupActivity3.C = false;
                                addCreatorFansGroupActivity3.Z3().setSelection(String.valueOf(addCreatorFansGroupActivity2.Z3().getText()).length());
                            }
                        });
                    }
                    if (!z4) {
                        this.a.Z3().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060198));
                        ((ImImageView) this.a.p.getValue()).setVisibility(0);
                    } else {
                        this.a.Z3().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextPrimary));
                        ((ImImageView) this.a.p.getValue()).setVisibility(8);
                    }
                }
            });
            ((ImImageView) this.p.getValue()).setVisibility(0);
        }
        ((View) this.h.getValue()).setVisibility(8);
        ViewGroup.LayoutParams layoutParams = ((View) this.i.getValue()).getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, (int) UIUtils.dip2Px(this, 40.0f), 0, (int) UIUtils.dip2Px(this, 16.0f));
        }
        ViewGroup.LayoutParams layoutParams2 = ((View) this.j.getValue()).getLayoutParams();
        if (layoutParams2 instanceof LinearLayout.LayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins((int) UIUtils.dip2Px(this, 16.0f), 0, (int) UIUtils.dip2Px(this, 16.0f), (int) UIUtils.dip2Px(this, 40.0f));
        }
        ((View) this.b.getValue()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.transparent));
        Intent intent7 = getIntent();
        if (intent7 != null) {
            stringExtra2 = intent7.getStringExtra("key_enter_from");
        }
        this.F = stringExtra2;
        Intent intent8 = getIntent();
        if (intent8 == null || (stringExtra = intent8.getStringExtra("key_group_type")) == null) {
            stringExtra = "";
        }
        this.G = stringExtra;
        Intent intent9 = getIntent();
        if (intent9 != null) {
            intExtra = intent9.getIntExtra("key_group_cnt", 0);
        }
        this.H = intExtra;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AddCreatorFansGroupActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        Integer numValueOf;
        List<String> urlList;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("AddCreatorFansGroupActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            if (i2 == 0) {
                String str = null;
                if (intent != null) {
                    stringExtra = intent.getStringExtra("key_avatra_url");
                } else {
                    stringExtra = null;
                }
                if (stringExtra != null) {
                    AvatarUri avatarUri = (AvatarUri) GsonUtil.LJ(AvatarUri.class, stringExtra);
                    if (avatarUri != null && (urlList = avatarUri.getUrlList()) != null && urlList.size() > 0) {
                        AvatarImageView avatarImageViewY3 = Y3();
                        List<String> urlList2 = avatarUri.getUrlList();
                        if (urlList2 != null) {
                            str = urlList2.get(0);
                        }
                        ImFrescoHelper.LIZIZ(avatarImageViewY3, str, "AddCreatorFansGroupActivity");
                        this.w = avatarUri;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("result value string is ");
                        sb.append(stringExtra);
                        IMLog.e("AddCreatorFansGroup", StringBuilderCache.release(sb));
                    }
                    ((ImImageView) this.g.getValue()).setVisibility(8);
                    Y3().clearColorFilter();
                } else {
                    IMLog.e("AddCreatorFansGroup", "result value string is null");
                }
                if (intent != null && (numValueOf = Integer.valueOf(intent.getIntExtra("key_image_source", -1))) != null && numValueOf.intValue() != -1) {
                    this.E = numValueOf.intValue();
                }
            }
            SceneContextTracker.pop(zPush);
        }
        if (i == 10017 || i == 10018) {
            this.E = i;
        }
        a4().onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public final void d4(int i, int i2, int i3, String str) {
        Integer numValueOf;
        int size;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        List<C1832960xgp> list;
        String strLIZIZ;
        List<C1832960xgp> list2;
        Intent intent = getIntent();
        int iIntValue = 0;
        if (intent != null) {
            numValueOf = Integer.valueOf(intent.getIntExtra("key_remain_fans_group_count", 0));
            if (numValueOf != null && i == 1) {
                numValueOf = Integer.valueOf(numValueOf.intValue() - 1);
            }
        } else {
            numValueOf = null;
        }
        boolean zIsChecked = ((GroupSettingItem) this.e.getValue()).getSwitch().isChecked();
        StringBuilder sb = new StringBuilder();
        GroupSettingsMenuResponse value = c4().b.getValue();
        if (value != null && (list2 = value.b) != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        GroupSettingsMenuResponse value2 = c4().b.getValue();
        if (value2 != null && (list = value2.b) != null) {
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1832960xgp c1832960xgp = (C1832960xgp) obj;
                sb.append(c1832960xgp.LJI());
                C397450FbQ c397450FbQLIZ = C1832910xgk.LIZ(c1832960xgp);
                if (c397450FbQLIZ != null) {
                    strLIZIZ = c397450FbQLIZ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                sb.append(strLIZIZ);
                if (i4 != size - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i4 = i5;
            }
        }
        int i6 = this.E;
        String str7 = "";
        if (i6 != 10017) {
            if (i6 != 10018) {
                str2 = "";
            } else {
                str2 = "camera";
            }
        } else {
            str2 = "album";
        }
        if (str != null) {
            str7 = str;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        }
        boolean z = this.s;
        boolean z2 = this.f10710t;
        boolean z3 = this.u;
        String string = sb.toString();
        if (TextUtils.isEmpty(this.D)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        String str8 = this.F;
        String str9 = this.G;
        int i7 = this.H;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "status");
        c1849320y7D.LJIL(i2, "error_code");
        c1849320y7D.LJIL(iIntValue, "remain_count");
        c1849320y7D.LJIL(i3, "status_code");
        String str10 = "on";
        if (zIsChecked) {
            str4 = "on";
        } else {
            str4 = "off";
        }
        c1849320y7D.LJJIFFI("homepage_display", str4);
        if (z3) {
            str5 = "on";
        } else {
            str5 = "off";
        }
        c1849320y7D.LJJIFFI("admin_approval", str5);
        if (z) {
            str6 = "on";
        } else {
            str6 = "off";
        }
        c1849320y7D.LJJIFFI("live_auto_sync", str6);
        if (!z2) {
            str10 = "off";
        }
        c1849320y7D.LJJIFFI("item_auto_sync", str10);
        c1849320y7D.LJJIFFI("join_allowance", string);
        c1849320y7D.LJJIFFI("image_source", str2);
        c1849320y7D.LJJIFFI("group_type", str9);
        c1849320y7D.LJIL(i7, "group_cnt");
        c1849320y7D.LJJIFFI("chat_intro", str3);
        c1849320y7D.LJJIFFI("enter_from", str8);
        Map<String, String> mapBuilder = c1849320y7D.builder();
        mapBuilder.put("fail_reason", str7);
        C1866710yZG.LJFF("create_fan_group_submit", mapBuilder);
    }
}
