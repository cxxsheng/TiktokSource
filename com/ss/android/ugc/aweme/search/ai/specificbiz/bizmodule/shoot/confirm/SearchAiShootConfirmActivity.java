package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shoot.confirm;

import X.C1202790hIQ;
import X.C1202800hIR;
import X.C1218180hhF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1262404q3;
import X.C938603ev;
import X.C942103fU;
import Y.ACListenerS42S0100000_4;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiShootConfirmHighFrequencyWordsShowExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings.SearchAiPictureHighFrequencyKeywordsSettings;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public final class SearchAiShootConfirmActivity extends FragmentActivity {
    public ImageView a;
    public Button b;
    public Button c;
    public RecyclerView d;
    public C1262404q3 e;
    public String[] f = {"这是什么", "给我建议", "帮我解题", "提取文字", "翻译", "图片配文"};
    public Bitmap g;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.bi.sho34.con82.SearchAiShootConfirmActivity", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_shoot_confirm_SearchAiShootConfirmActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ai.specificbiz.bi.sho34.con82.SearchAiShootConfirmActivity", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_shoot_confirm_SearchAiShootConfirmActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final String stringExtra;
        final String stringExtra2;
        Integer numValueOf;
        Integer numValueOf2;
        String name = SearchAiShootConfirmActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        Integer numValueOf3 = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("image_path");
        } else {
            stringExtra = null;
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            stringExtra2 = intent2.getStringExtra("picture_source");
        } else {
            stringExtra2 = null;
        }
        if (stringExtra != null && stringExtra.length() != 0) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2ed4);
            Lazy lazy = SearchAiPictureHighFrequencyKeywordsSettings.LIZIZ;
            if (((String[]) lazy.getValue()).length != 0) {
                this.f = (String[]) lazy.getValue();
            }
            this.a = (ImageView) findViewById(R.id.w2x);
            this.b = (Button) findViewById(R.id.w2v);
            this.c = (Button) findViewById(R.id.w2z);
            this.d = (RecyclerView) findViewById(R.id.w22);
            Button button = this.b;
            if (button != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: X.08Mh
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC2146408Mh.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC2146408Mh viewOnClickListenerC2146408Mh, View view) {
                        String simpleName = null;
                        viewOnClickListenerC2146408Mh.a.W3(stringExtra, stringExtra2, null);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c178758");
                        eventMapBuilderNewBuilder.appendParam("shoot_way", "ai_chat");
                        eventMapBuilderNewBuilder.appendParam("enter_from", "ai_chat");
                        eventMapBuilderNewBuilder.appendParam("button_type", "click_confirm");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ai_enter_confirm_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shoot.confirm.SearchAiShootConfirmActivity", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shoot.confirm.SearchAiShootConfirmActivity$onCreate$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_shoot_confirm_SearchAiShootConfirmActivity$onCreate$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC2146408Mh.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.sho34.con82.SearchAiShootConfirmActivity$onCreate$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_shoot_confirm_SearchAiShootConfirmActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            Button button2 = this.c;
            if (button2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS42S0100000_4(this, 496));
            }
            RecyclerView recyclerView = this.d;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
            }
            if (((Boolean) SearchAiShootConfirmHighFrequencyWordsShowExperiment.LIZ.getValue()).booleanValue()) {
                this.e = new C1262404q3(this, this.f, new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shoot.confirm.SearchAiShootConfirmActivity.onCreate.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                        num.intValue();
                        String highFrequencyWord = str;
                        Intrinsics.checkNotNullParameter(highFrequencyWord, "highFrequencyWord");
                        SearchAiShootConfirmActivity.this.W3(stringExtra, stringExtra2, highFrequencyWord);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c178758");
                        eventMapBuilderNewBuilder.appendParam("shoot_way", "ai_chat");
                        eventMapBuilderNewBuilder.appendParam("enter_from", "ai_chat");
                        eventMapBuilderNewBuilder.appendParam("button_type", "click_high_frequency_word");
                        eventMapBuilderNewBuilder.appendParam("click_detail", highFrequencyWord);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ai_enter_confirm_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shoot.confirm.SearchAiShootConfirmActivity", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shoot.confirm.SearchAiShootConfirmActivity$onCreate$3", "invoke", "(ILjava/lang/String;)V", "0");
                        return Unit.INSTANCE;
                    }
                });
                RecyclerView recyclerView2 = this.d;
                if (recyclerView2 != null) {
                    recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.099U
                        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                            Intrinsics.checkNotNullParameter(outRect, "outRect");
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(state, "state");
                            int childAdapterPosition = parent.getChildAdapterPosition(view);
                            if (childAdapterPosition > 0) {
                                outRect.left = (int) C938603ev.LIZ(12);
                            }
                            if (childAdapterPosition == this.a.f.length - 1) {
                                outRect.right = (int) C938603ev.LIZ(16);
                            }
                        }
                    });
                }
                RecyclerView recyclerView3 = this.d;
                if (recyclerView3 != null) {
                    C1262404q3 c1262404q3 = this.e;
                    if (c1262404q3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("highFrequencyWordRecyclerViewAdapter");
                        c1262404q3 = null;
                    }
                    recyclerView3.setAdapter(c1262404q3);
                }
                RecyclerView recyclerView4 = this.d;
                if (recyclerView4 != null) {
                    recyclerView4.setVisibility(0);
                }
            }
            Window window = getWindow();
            if (window != null) {
                window.setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f061809));
            }
            this.g = C1218180hhF.LJII(Uri.parse(stringExtra));
            int screenHeight = UIUtils.getScreenHeight(this);
            int statusBarHeight = UIUtils.getStatusBarHeight(this);
            int iLIZ = (int) C938603ev.LIZ(34);
            int screenWidth = UIUtils.getScreenWidth(this);
            if (StringsKt__StringsJVMKt.equals$default(stringExtra2, "album", false, 2, null)) {
                Bitmap bitmap = this.g;
                if (bitmap != null) {
                    numValueOf3 = Integer.valueOf(bitmap.getWidth());
                }
                Bitmap bitmap2 = this.g;
                if (bitmap2 != null && (numValueOf = Integer.valueOf(bitmap2.getHeight())) != null) {
                    int iIntValue = numValueOf.intValue();
                    if (numValueOf3 != null && (numValueOf2 = Integer.valueOf(numValueOf3.intValue() / iIntValue)) != null) {
                        if (numValueOf2.intValue() >= 1.0d) {
                            ImageView imageView = this.a;
                            if (imageView != null) {
                                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            }
                        } else {
                            ImageView imageView2 = this.a;
                            if (imageView2 != null) {
                                imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            }
                        }
                    }
                }
                ImageView imageView3 = this.a;
                if (imageView3 != null) {
                    imageView3.setImageBitmap(this.g);
                    return;
                }
                return;
            }
            int i = (screenHeight - statusBarHeight) - iLIZ;
            Bitmap bitmap3 = this.g;
            if (bitmap3 == null) {
                return;
            }
            Intrinsics.checkNotNull(bitmap3);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap3, screenWidth, i, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            ImageView imageView4 = this.a;
            if (imageView4 == null) {
                return;
            }
            imageView4.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
            return;
        }
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SearchAiShootConfirmActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void W3(String str, String str2, String str3) {
        Serializable serializableExtra;
        PublishNoLandingStack publishNoLandingStack;
        Intent intent = getIntent();
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("publish_no_landing_stack");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof PublishNoLandingStack) {
            publishNoLandingStack = (PublishNoLandingStack) serializableExtra;
        } else {
            publishNoLandingStack = null;
        }
        boolean z = C942103fU.LIZ;
        if (!C942103fU.LIZ) {
            EventBusWrapper.post(new C1202800hIR(str, new SoftReference(this.g), str2, str3));
        } else {
            EventBusWrapper.post(new C1202790hIQ(str, new SoftReference(this.g), str2, str3));
        }
        if (publishNoLandingStack != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS377S0000000_19.get$arr$(448));
        }
    }
}
