package com.ss.android.ugc.aweme.enterprise.challenge;

import X.C05K2;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19512111Fk;
import X.InterfaceC817150Vuo;
import Y.ACListenerS16S0200000_2;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.commerce.CommerceInfo;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ChallengeListActivity extends AmeSSActivity implements WeakHandler.IHandler {
    public static final /* synthetic */ int d = 0;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Set<Integer> b = new LinkedHashSet();
    public final WeakHandler c;

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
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

    public ChallengeListActivity() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "ChallengeListActivity_<init>_handler");
        this.c = weakHandler;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.cha2.ChallengeListActivity", "com_ss_android_ugc_aweme_enterprise_challenge_ChallengeListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.en.cha2.ChallengeListActivity", "com_ss_android_ugc_aweme_enterprise_challenge_ChallengeListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        final List<Challenge> challengeList;
        EnterpriseUserInfo enterpriseUserInfo;
        CommerceInfo commerceInfo;
        if (message != null && (obj = message.obj) != null && (obj instanceof UserResponse)) {
            User user = ((UserResponse) obj).getUser();
            if (user != null && (enterpriseUserInfo = user.getEnterpriseUserInfo()) != null && (commerceInfo = enterpriseUserInfo.getCommerceInfo()) != null) {
                challengeList = commerceInfo.getChallengeList();
            } else {
                challengeList = null;
            }
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.hr4);
            final ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(user, 272);
            final ALambdaS588S0200000_12 aLambdaS588S0200000_12 = new ALambdaS588S0200000_12(this, user, 4);
            recyclerView.setAdapter(new RecyclerView.Adapter<C05K2>(challengeList, aLambdaS896S0100000_12, aLambdaS588S0200000_12) { // from class: X.05K9
                public final List<? extends Challenge> a;
                public final Function1<Challenge, Unit> b;
                public final Function2<Challenge, Integer, Unit> c;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    List<? extends Challenge> list = this.a;
                    if (list != null) {
                        return list.size();
                    }
                    return 0;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fb5, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C05K2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    String str;
                    C05K2 holder = (C05K2) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    List<? extends Challenge> list = this.a;
                    if (list != null) {
                        Challenge challenge = list.get(i);
                        holder.getClass();
                        Intrinsics.checkNotNullParameter(challenge, "challenge");
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.hs__res_0x7f0a3645);
                        String string = ResUtilKt.getString(R.string.__res_0x7f112b8d);
                        Object[] objArr = new Object[1];
                        String challengeName = challenge.getChallengeName();
                        if (challengeName == null) {
                            challengeName = "";
                        }
                        objArr[0] = challengeName;
                        String str2 = String.format(string, Arrays.copyOf(objArr, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        textView.setText(str2);
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.hs4);
                        if (challenge.getViewCount() >= 0) {
                            str = String.format(ResUtilKt.getString(R.string.__res_0x7f112bd2), Arrays.copyOf(new Object[]{C1HGI.LIZ(challenge.getViewCount())}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = String.format(ResUtilKt.getString(R.string.__res_0x7f112bc9), Arrays.copyOf(new Object[]{C1HGI.LIZ(challenge.getUserCount())}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        }
                        textView2.setText(str);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) challenge.getChallengeProfileUrl());
                        lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.hr__res_0x7f0a3620));
                        lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f081c70);
                        lightenImageRequestBuilderLoad.display();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(holder, challenge, 463));
                        Function2<Challenge, Integer, Unit> function2 = holder.b;
                        if (function2 != null) {
                            function2.invoke(challenge, Integer.valueOf(i));
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = challengeList;
                    this.b = aLambdaS896S0100000_12;
                    this.c = aLambdaS588S0200000_12;
                }
            });
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ChallengeListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0fa3);
        ((TextTitleBar) _$_findCachedViewById(R.id.hsv)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0L1k
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.finish();
            }
        });
        C19512111Fk.LIZIZ.queryProfileResponseWithDoubleId(this.c, getIntent().getStringExtra("uid"), getIntent().getStringExtra("sec_uid"), null, 0, -1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChallengeListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
