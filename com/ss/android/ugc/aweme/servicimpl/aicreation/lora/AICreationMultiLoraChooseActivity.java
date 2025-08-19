package com.ss.android.ugc.aweme.servicimpl.aicreation.lora;

import X.C0GHO;
import X.C0GIJ;
import X.C0GJP;
import X.C0GRR;
import X.C0GRS;
import X.C0GRV;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C408350Ft0;
import X.C418540GMn;
import X.C419720GRb;
import X.C419730GRc;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS22S0200000_9;
import Y.AObjectS142S0100000_2;
import Y.AObjectS149S0100000_9;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateList;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.multilora.SelectActionType;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes2.dex */
public final class AICreationMultiLoraChooseActivity extends BaseAICreationActivity {
    public C0GRR b;
    public C419720GRb c;
    public C419730GRc d;
    public BottomSheetBehavior<?> e;
    public View f;
    public int g;
    public final int h = DuxUnitExtensionKt.dp2px(310);
    public final int i = DuxUnitExtensionKt.dp2px(112);
    public final int j = DuxUnitExtensionKt.dp2px(12);
    public final int k = DuxUnitExtensionKt.dp2px(35);
    public final float l = 1.33f;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        BottomSheetBehavior<?> bottomSheetBehavior = this.e;
        if (bottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
            bottomSheetBehavior = null;
        }
        if (bottomSheetBehavior.getState() == 3) {
            X3(new C0GRS());
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.lor.AICreationMultiLoraChooseActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_AICreationMultiLoraChooseActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser1.aic.lor.AICreationMultiLoraChooseActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_AICreationMultiLoraChooseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void init() {
        C0GRR c0grr = this.b;
        if (c0grr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0grr = null;
        }
        c0grr.a.observe(this, new AObjectS149S0100000_9(this, 7));
        C0GRR c0grr2 = this.b;
        if (c0grr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0grr2 = null;
        }
        c0grr2.c.observe(this, new AObjectS149S0100000_9(this, 8));
        C0GRR c0grr3 = this.b;
        if (c0grr3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0grr3 = null;
        }
        c0grr3.e.observe(this, new AObjectS149S0100000_9(this, 9));
        C0GRR c0grr4 = this.b;
        if (c0grr4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0grr4 = null;
        }
        c0grr4.d.observe(this, new AObjectS149S0100000_9(this, 10));
        C0GRR c0grr5 = this.b;
        if (c0grr5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0grr5 = null;
        }
        c0grr5.r.observe(this, new AObjectS142S0100000_2(this, 98));
        C0GRR c0grr6 = this.b;
        if (c0grr6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0grr6 = null;
        }
        c0grr6.q.observe(this, new AObjectS149S0100000_9(this, 11));
        View viewFindViewById = findViewById(R.id.rxf);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        C0GRR c0grr7 = this.b;
        if (c0grr7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0grr7 = null;
        }
        C419720GRb c419720GRb = new C419720GRb(c0grr7);
        this.c = c419720GRb;
        recyclerView.setAdapter(c419720GRb);
        View viewFindViewById2 = findViewById(R.id.xqe);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewFindViewById2;
        recyclerView2.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerView2.setItemAnimator(null);
        C0GRR c0grr8 = this.b;
        if (c0grr8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0grr8 = null;
        }
        C419730GRc c419730GRc = new C419730GRc(c0grr8, this);
        this.d = c419730GRc;
        recyclerView2.setAdapter(c419730GRc);
        View viewFindViewById3 = findViewById(R.id.ev__res_0x7f0a23e8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS22S0200000_9(viewFindViewById3, this, 5));
        View viewFindViewById4 = findViewById(R.id.ilh);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS16S0200000_2(viewFindViewById4, this, 963));
        View viewFindViewById5 = findViewById(R.id.jxg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById5, new ACListenerS22S0200000_9(viewFindViewById5, this, 6));
        View viewFindViewById6 = findViewById(R.id.back_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, new ACListenerS16S0200000_2(viewFindViewById6, this, 964));
        View viewFindViewById7 = findViewById(R.id._4c_res_0x7f0a0513);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.f = viewFindViewById7;
        viewFindViewById7.setVisibility(8);
        View viewFindViewById8 = findViewById(R.id.rxg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById8, new ACListenerS16S0200000_2(viewFindViewById8, this, 965));
        ViewGroup.LayoutParams layoutParams = viewFindViewById8.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(new BottomSheetBehavior());
        BottomSheetBehavior<?> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById8);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        this.e = bottomSheetBehaviorFrom;
        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0GRU
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                View view = null;
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            View view2 = this.LIZ.f;
                            if (view2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
                            } else {
                                view = view2;
                            }
                            view.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    View view3 = this.LIZ.f;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
                    } else {
                        view = view3;
                    }
                    view.setVisibility(8);
                    return;
                }
                View view4 = this.LIZ.f;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
                } else {
                    view = view4;
                }
                view.setVisibility(0);
            }
        });
        bottomSheetBehaviorFrom.setHideable(true);
        bottomSheetBehaviorFrom.setState(5);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        Serializable serializable;
        Object obj;
        Object obj2;
        Object obj3;
        Boolean boolValueOf;
        String string;
        String string2;
        String modeIdImpl;
        C0GRV c0grvBl1;
        Effect effect;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C0GRR c0grr = this.b;
        String aiEntrance = null;
        if (c0grr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0grr = null;
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        c0grr.getClass();
        if (!c0grr.j) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                serializable = extras.getSerializable("ai_creation_model");
            } else {
                serializable = null;
            }
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                obj = extras2.get("short_video_context");
            } else {
                obj = null;
            }
            Bundle extras3 = intent.getExtras();
            if (extras3 != null) {
                obj2 = extras3.get("preview_images");
            } else {
                obj2 = null;
            }
            Bundle extras4 = intent.getExtras();
            if (extras4 != null) {
                obj3 = extras4.get("model_list_response");
            } else {
                obj3 = null;
            }
            Bundle extras5 = intent.getExtras();
            if (extras5 != null) {
                boolValueOf = Boolean.valueOf(extras5.getBoolean("is_dark_mode", true));
            } else {
                boolValueOf = null;
            }
            c0grr.f1570m = boolValueOf;
            Bundle extras6 = intent.getExtras();
            if (extras6 != null) {
                string = extras6.getString("enter_from");
            } else {
                string = null;
            }
            c0grr.n = string;
            Bundle extras7 = intent.getExtras();
            if (extras7 != null) {
                string2 = extras7.getString("tab_name");
            } else {
                string2 = null;
            }
            c0grr.o = string2;
            if (serializable instanceof AICreationModel) {
                AICreationModel aICreationModel = (AICreationModel) serializable;
                c0grr.g = aICreationModel;
                if (aICreationModel != null && (effect = aICreationModel.getEffect()) != null) {
                    MultiLoraTemplateList multiLoraTemplateListLJIL = C418540GMn.LJIL(effect);
                    c0grr.k = 2;
                    c0grr.l = 2;
                    if (multiLoraTemplateListLJIL != null) {
                        c0grr.k = multiLoraTemplateListLJIL.b;
                        c0grr.l = multiLoraTemplateListLJIL.c;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (multiLoraTemplateListLJIL != null) {
                        for (MultiLoraTemplateItem multiLoraTemplateItem : multiLoraTemplateListLJIL.a) {
                            List<String> list = multiLoraTemplateItem.c;
                            if (list != null && (!list.isEmpty())) {
                                for (String str : list) {
                                    ImageUrlStruct imageUrlStruct = new ImageUrlStruct();
                                    imageUrlStruct.uri = str;
                                    imageUrlStruct.urlList = CollectionsKt__CollectionsJVMKt.listOf(str);
                                    arrayList.add(imageUrlStruct);
                                }
                            } else {
                                String str2 = multiLoraTemplateItem.b;
                                ImageUrlStruct imageUrlStruct2 = new ImageUrlStruct();
                                imageUrlStruct2.uri = str2;
                                imageUrlStruct2.urlList = CollectionsKt__CollectionsJVMKt.listOf(str2);
                                arrayList.add(imageUrlStruct2);
                            }
                        }
                    } else if (obj2 != null) {
                        for (Object obj4 : (List) obj2) {
                            if (obj4 instanceof ImageUrlStruct) {
                                arrayList.add(obj4);
                            }
                        }
                    }
                    c0grr.d.setValue(new C408350Ft0(c0grr.k, c0grr.l, arrayList));
                    c0grr.j = true;
                }
                if (obj3 instanceof AiPortraitModelListResponse) {
                    AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) obj3;
                    c0grr.i = aiPortraitModelListResponse;
                    List<AiPortraitModelStruct> listLIZJ = C0GHO.LIZJ(aiPortraitModelListResponse);
                    if (listLIZJ != null) {
                        c0grr.al1(listLIZJ, false);
                        ArrayList<C0GRV> arrayList2 = c0grr.f;
                        ArrayList arrayList3 = new ArrayList();
                        String strLJ = C0GJP.LJ();
                        if (strLJ != null && (c0grvBl1 = C0GRR.bl1(strLJ, arrayList2)) != null) {
                            arrayList3.add(c0grvBl1);
                        }
                        if (arrayList3.isEmpty()) {
                            try {
                                List<String> list2 = (List) GsonUtil.fromJson(C0GIJ.LIZ.getString("joined_model_list", null), new TypeToken<List<? extends String>>() { // from class: X.01mL
                                }.getType());
                                if (list2 != null && !list2.isEmpty()) {
                                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(c0grr.l, list2.size());
                                    int i = 0;
                                    for (String str3 : list2) {
                                        if (i >= iCoerceAtMost) {
                                            break;
                                        }
                                        C0GRV c0grvBl12 = C0GRR.bl1(str3, arrayList2);
                                        if (c0grvBl12 != null) {
                                            String str4 = c0grvBl12.LIZIZ;
                                            AiPortraitModelStruct aiPortraitModelStruct = c0grvBl12.LIZJ;
                                            arrayList3.add(new C0GRV(true, str4, aiPortraitModelStruct.copy(aiPortraitModelStruct.modelId, aiPortraitModelStruct.cover, aiPortraitModelStruct.taskStatus, aiPortraitModelStruct.createTime, aiPortraitModelStruct.waitingMinutes, aiPortraitModelStruct.originalImages, aiPortraitModelStruct.enableReset, aiPortraitModelStruct.enableDelete, aiPortraitModelStruct.taskId, aiPortraitModelStruct.downloadAddr, aiPortraitModelStruct.waitingTimeTip, aiPortraitModelStruct.modelUserType, aiPortraitModelStruct.isDefault, aiPortraitModelStruct.userId, aiPortraitModelStruct.retryDetail, aiPortraitModelStruct.retryInfo, aiPortraitModelStruct.codeInfo, aiPortraitModelStruct.enableRetry)));
                                            i++;
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.lor.aic16", "gjoimodli", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            Iterator<C0GRV> it = c0grr.f.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                C0GRV next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                C0GRV c0grv = next;
                                if (c0grv.LIZJ.getIsDefaultImpl() && (modeIdImpl = c0grv.LIZJ.getModeIdImpl()) != null && modeIdImpl.length() != 0) {
                                    String str5 = c0grv.LIZIZ;
                                    AiPortraitModelStruct aiPortraitModelStruct2 = c0grv.LIZJ;
                                    arrayList3.add(new C0GRV(true, str5, aiPortraitModelStruct2.copy(aiPortraitModelStruct2.modelId, aiPortraitModelStruct2.cover, aiPortraitModelStruct2.taskStatus, aiPortraitModelStruct2.createTime, aiPortraitModelStruct2.waitingMinutes, aiPortraitModelStruct2.originalImages, aiPortraitModelStruct2.enableReset, aiPortraitModelStruct2.enableDelete, aiPortraitModelStruct2.taskId, aiPortraitModelStruct2.downloadAddr, aiPortraitModelStruct2.waitingTimeTip, aiPortraitModelStruct2.modelUserType, aiPortraitModelStruct2.isDefault, aiPortraitModelStruct2.userId, aiPortraitModelStruct2.retryDetail, aiPortraitModelStruct2.retryInfo, aiPortraitModelStruct2.codeInfo, aiPortraitModelStruct2.enableRetry)));
                                    break;
                                }
                            }
                        }
                        arrayList3.add(new C0GRV(true, "", new AiPortraitModelStruct(null, null, -1, -1L, 30, null, false, false, null, null, null, -1, false, null, null, null, null, false)));
                        ArrayList<C0GRV> arrayList4 = new ArrayList<>();
                        int size = arrayList3.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            C0GRV c0grv2 = (C0GRV) arrayList3.get(i2);
                            c0grv2.LIZ = true;
                            arrayList4.add(c0grv2);
                        }
                        c0grr.b = arrayList4;
                        c0grr.cl1(SelectActionType.UPDATE, null);
                    }
                }
            }
            if (obj instanceof ShortVideoContext) {
                c0grr.h = (ShortVideoContext) obj;
            }
        }
        C0GRR c0grr2 = this.b;
        if (c0grr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0grr2 = null;
        }
        c0grr2.getClass();
        AICreationModel aICreationModel2 = c0grr2.g;
        if (aICreationModel2 != null) {
            aiEntrance = aICreationModel2.getAiEntrance();
        }
        AIGCMobUtils.LJIILL(aiEntrance, c0grr2.n);
    }

    public final void X3(C0GRS c0grs) {
        String aiEntrance = null;
        if (c0grs.LIZ) {
            BottomSheetBehavior<?> bottomSheetBehavior = this.e;
            if (bottomSheetBehavior == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                bottomSheetBehavior = null;
            }
            bottomSheetBehavior.setState(3);
            View view = this.f;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
                view = null;
            }
            view.setVisibility(0);
        } else {
            BottomSheetBehavior<?> bottomSheetBehavior2 = this.e;
            if (bottomSheetBehavior2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                bottomSheetBehavior2 = null;
            }
            bottomSheetBehavior2.setState(4);
            View view2 = this.f;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
                view2 = null;
            }
            view2.setVisibility(8);
        }
        C419720GRb c419720GRb = this.c;
        if (c419720GRb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myModelAdapter");
            c419720GRb = null;
        }
        c419720GRb.d = c0grs.LIZJ;
        if (c0grs.LIZ) {
            C0GRR c0grr = this.b;
            if (c0grr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0grr = null;
            }
            c0grr.getClass();
            AICreationModel aICreationModel = c0grr.g;
            if (aICreationModel != null) {
                aiEntrance = aICreationModel.getAiEntrance();
            }
            AIGCMobUtils.LJIJ(aiEntrance, c0grr.n);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = AICreationMultiLoraChooseActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2011);
        getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06141b));
        this.b = (C0GRR) new ViewModelProvider(this).get(C0GRR.class);
        init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AICreationMultiLoraChooseActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
