package com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate;

import X.C0XE4;
import X.C1051100dLl;
import X.C1056150dTu;
import X.C1056500dUT;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C788130Up6;
import X.InterfaceC1056550dUY;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CustomExtensionConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.EvaluationContentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.EvaluationExtraConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ExtConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.FastEmojiConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ImagesPreviewConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.InputAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.QuestionConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RatingBarConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RichEditorConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.WordCountConfig;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitEvaluationKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.EvaluationKeyboardHelper;
import com.ss.android.ugc.aweme.comment.model.EvaluationContent;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel;
import com.ss.android.ugc.aweme.keyboard.KeyboardTag;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class EvaluationKeyboardActivity extends C0XE4 {
    public BravoInputConfig a;
    public BravoConfig<?> b;
    public C1056150dTu c;
    public String d;
    public ICommentInputManager e;
    public PortraitEvaluationKeyboardFragmentPanel f;
    public final C1056500dUT g = new JsEventSubscriber() { // from class: X.0dUT
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            this.a.finish();
        }
    };

    @Override // X.C0XE4
    public final int getDayBackgroundRes() {
        return R.color.BGPrimary;
    }

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d0427;
    }

    @Override // X.C0XE4
    public final int getNightBackgroundRes() {
        return R.color.BGPrimary;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return R.color.BGPrimary;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        String str = this.d;
        if (str != null) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIJ(InterfaceC1056550dUY.class, str);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        EvaluationContent content;
        super.finish();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "EvaluationKeyboardActivity_finish");
        transmitHandler.post(new Runnable() { // from class: X.0dTr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EvaluationContent content2;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("subEventType", 1);
                PortraitEvaluationKeyboardFragmentPanel portraitEvaluationKeyboardFragmentPanel = this.a.f;
                if (portraitEvaluationKeyboardFragmentPanel != null) {
                    content2 = portraitEvaluationKeyboardFragmentPanel.getContent();
                } else {
                    content2 = null;
                }
                pairArr[1] = TuplesKt.to("evaluation_data", EvaluationKeyboardHelper.LIZJ(content2));
                EvaluationKeyboardHelper.LIZLLL(5, MapsKt__MapsKt.mapOf(pairArr));
            }
        });
        PortraitEvaluationKeyboardFragmentPanel portraitEvaluationKeyboardFragmentPanel = this.f;
        if (portraitEvaluationKeyboardFragmentPanel != null) {
            content = portraitEvaluationKeyboardFragmentPanel.getContent();
        } else {
            content = null;
        }
        EventBusWrapper.post(new C1051100dLl(18, content));
        C1272600j71.LIZ(this);
        EventCenter.unregisterJsEventSubscriber("commentEvaluationPageClose", this.g);
        PortraitEvaluationKeyboardFragmentPanel portraitEvaluationKeyboardFragmentPanel2 = this.f;
        if (portraitEvaluationKeyboardFragmentPanel2 != null) {
            portraitEvaluationKeyboardFragmentPanel2.hideKeyBoard();
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ke.re.eva.EvaluationKeyboardActivity", "com_ss_android_ugc_aweme_comment_keyboard_refactor_evaluate_EvaluationKeyboardActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com4.ke.re.eva.EvaluationKeyboardActivity", "com_ss_android_ugc_aweme_comment_keyboard_refactor_evaluate_EvaluationKeyboardActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        List listEmptyList;
        FastEmojiConfig fastEmojiConfig;
        List listEmptyList2;
        List listEmptyList3;
        ExtConfig extConfig;
        ViewGroup.LayoutParams layoutParams;
        String name = EvaluationKeyboardActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.status_bar);
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(this);
        }
        this.a = (BravoInputConfig) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) this, "bravo_input_config", 11)).getValue();
        this.b = (BravoConfig) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) this, "bravo_config", 12)).getValue();
        this.c = (C1056150dTu) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) this, "keyboard_observer", 13)).getValue();
        this.d = getIntent().getStringExtra("content_ability_key");
        if ((this.b == null || this.a == null) && Intrinsics.areEqual(getIntent().getStringExtra("type"), "3")) {
            this.b = new BravoConfig<>("0", "0", "schema", null, null, null, null, 120);
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            boolean zAreEqual = Intrinsics.areEqual(intent.getStringExtra("enableTitleElement"), ProfileManager.VERSION);
            boolean zAreEqual2 = Intrinsics.areEqual(intent.getStringExtra("enableRatingElement"), ProfileManager.VERSION);
            QuestionConfig questionConfig = new QuestionConfig(intent.getStringExtra("titlePlaceholder"), intent.getIntExtra("titleMinCount", 0), intent.getIntExtra("titleMaxCount", 25), intent.getStringExtra("titleMinCountToast"), !Intrinsics.areEqual(intent.getStringExtra("titleDisableEdit"), ProfileManager.VERSION), null, null);
            String stringExtra = intent.getStringExtra("ratingPointDes");
            if (stringExtra == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) stringExtra, new char[]{','}, false, 0, 6, (Object) null)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String stringExtra2 = intent.getStringExtra("ratingTitle");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            RatingBarConfig ratingBarConfig = new RatingBarConfig(stringExtra2, Intrinsics.areEqual(intent.getStringExtra("ratingDisablePan"), ProfileManager.VERSION), Intrinsics.areEqual(intent.getStringExtra("ratingDisableHalfPoint"), ProfileManager.VERSION), listEmptyList);
            if (Intrinsics.areEqual(intent.getStringExtra("enableEmoji"), ProfileManager.VERSION)) {
                fastEmojiConfig = new FastEmojiConfig(CollectionsKt__CollectionsKt.emptyList(), false);
            } else {
                fastEmojiConfig = null;
            }
            boolean zAreEqual3 = Intrinsics.areEqual(intent.getStringExtra("enableExpandElement"), ProfileManager.VERSION);
            String stringExtra3 = intent.getStringExtra("expandTitle");
            if (stringExtra3 == null || (listEmptyList2 = StringsKt__StringsKt.split$default((CharSequence) stringExtra3, new char[]{','}, false, 0, 6, (Object) null)) == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            String stringExtra4 = intent.getStringExtra("expandSelected");
            if (stringExtra4 == null || (listEmptyList3 = StringsKt__StringsKt.split$default((CharSequence) stringExtra4, new char[]{','}, false, 0, 6, (Object) null)) == null) {
                listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (listEmptyList2.size() == listEmptyList3.size()) {
                int size = listEmptyList2.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(new CustomExtensionConfig((String) listEmptyList2.get(i), Intrinsics.areEqual(listEmptyList3.get(i), ProfileManager.VERSION)));
                }
            }
            String stringExtra5 = intent.getStringExtra("textSendButtonText");
            InputAreaConfig inputAreaConfig = new InputAreaConfig(true, intent.getStringExtra("textPlaceholder"), intent.getIntExtra("textMaxLength", LivePhotoEditExperiments.DEFAULT), null);
            RichEditorConfig richEditorConfig = new RichEditorConfig(true, false, false, Intrinsics.areEqual(intent.getStringExtra("enableImage"), ProfileManager.VERSION), false, Intrinsics.areEqual(intent.getStringExtra("enableAt"), ProfileManager.VERSION), Intrinsics.areEqual(intent.getStringExtra("enableEmoji"), ProfileManager.VERSION), Intrinsics.areEqual(intent.getStringExtra("textEnableGif"), ProfileManager.VERSION), true, true, null, new ArrayList(), false);
            ImagesPreviewConfig imagesPreviewConfig = new ImagesPreviewConfig(intent.getIntExtra("previewImageCount", 3));
            EvaluationContentConfig evaluationContentConfig = new EvaluationContentConfig(EvaluationKeyboardHelper.LIZ(zAreEqual2, zAreEqual), ratingBarConfig, questionConfig);
            String stringExtra6 = intent.getStringExtra("navigationTitle");
            WordCountConfig wordCountConfig = new WordCountConfig(true, intent.getIntExtra("textOverMaxStyle", 0), false);
            if (!arrayList.isEmpty()) {
                extConfig = new ExtConfig(false, false, zAreEqual3, true, false, arrayList);
            } else {
                extConfig = null;
            }
            this.a = new BravoInputConfig(CommentPublishScene.HYBRID, stringExtra5, inputAreaConfig, richEditorConfig, fastEmojiConfig, extConfig, wordCountConfig, imagesPreviewConfig, stringExtra6, evaluationContentConfig, new EvaluationExtraConfig(intent.getStringExtra("textEmptyToast"), intent.getIntExtra("textSendStyle", 0), null), null, false, null, new CompatConfig(null, true, null, null, 32));
        }
        GlobalApiKt.ifNotNull(this.b, this.a, new ALambdaS961S0100000_24(this, 18));
        ICommentInputManager iCommentInputManager = this.e;
        if (iCommentInputManager != null) {
            PortraitEvaluationKeyboardFragmentPanel portraitEvaluationKeyboardFragmentPanel = null;
            KeyboardFragment keyboardFragmentLJIIIIZZ = iCommentInputManager.LJIIIIZZ(null, false);
            if (keyboardFragmentLJIIIIZZ != null) {
                KeyboardFragmentPanel keyboardFragmentPanel = keyboardFragmentLJIIIIZZ.k;
                if (keyboardFragmentPanel instanceof PortraitEvaluationKeyboardFragmentPanel) {
                    portraitEvaluationKeyboardFragmentPanel = (PortraitEvaluationKeyboardFragmentPanel) keyboardFragmentPanel;
                }
                this.f = portraitEvaluationKeyboardFragmentPanel;
                Window window = getWindow();
                if (window != null) {
                    window.setSoftInputMode(48);
                }
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.replace(R.id.ox1, keyboardFragmentLJIIIIZZ, KeyboardTag.EVALUATE.toString());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                EvaluationKeyboardHelper.LIZLLL(5, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("subEventType", 0)));
                EventBusWrapper.post(new C1051100dLl(18, 0));
            }
        }
        String str = this.d;
        if (str != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            InterfaceC1056550dUY interfaceC1056550dUY = new InterfaceC1056550dUY() { // from class: X.0dUV
            };
            c788130Up6.getClass();
            C788130Up6.LIZIZ(InterfaceC1056550dUY.class, interfaceC1056550dUY, str);
        }
        EventCenter.registerJsEventSubscriber("commentEvaluationPageClose", this.g);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EvaluationKeyboardActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
