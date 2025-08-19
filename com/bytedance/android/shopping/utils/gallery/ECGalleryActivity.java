package com.bytedance.android.shopping.utils.gallery;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C333640Cvn;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder;
import com.bytedance.android.shopping.gallery2.GalleryViewer;
import com.bytedance.android.shopping.utils.GalleryEventUtil;
import com.bytedance.android.shopping.utils.gallery.ECGalleryActivity;
import com.bytedance.android.shopping.utils.gallery.HybridViewerDialog;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class ECGalleryActivity extends AbsActivity {
    public static final /* synthetic */ int d = 0;
    public View a;
    public int b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(715));

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        GalleryEventUtil.LIZ = null;
        super.onDestroy();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ut.gal.ECGalleryActivity", "com_bytedance_android_shopping_utils_gallery_ECGalleryActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.ut.gal.ECGalleryActivity", "com_bytedance_android_shopping_utils_gallery_ECGalleryActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ECGalleryActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0d5c);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
        View viewFindViewById = findViewById(R.id.rmz);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = viewFindViewById;
        View view = null;
        viewFindViewById.setBackgroundColor(C333640Cvn.LIZIZ(android.R.color.black));
        View view2 = this.a;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            view2 = null;
        }
        view2.getBackground().setAlpha(0);
        View view3 = this.a;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
        } else {
            view = view3;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Cxh
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
            @Override // java.lang.Runnable
            public final void run() {
                ?? EmptyList;
                List listEmptyList;
                List<String> listEmptyList2;
                Integer numValueOf;
                int iIntValue;
                Object objFirstOrNull;
                ArrayList<String> stringArrayListExtra;
                final ECGalleryActivity eCGalleryActivity = this.a;
                eCGalleryActivity.getClass();
                Gson gson = GsonHelper.getDefault();
                Intent intent = eCGalleryActivity.getIntent();
                if (intent != null && (stringArrayListExtra = intent.getStringArrayListExtra(UGCMonitor.TYPE_VIDEO)) != null) {
                    EmptyList = new ArrayList();
                    Iterator<String> it = stringArrayListExtra.iterator();
                    while (it.hasNext()) {
                        Object objFromJson = GsonProtectorUtils.fromJson(gson, it.next(), (Class<Object>) PlayInfo.class);
                        if (objFromJson != null) {
                            EmptyList.add(objFromJson);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Intent intent2 = eCGalleryActivity.getIntent();
                if (intent2 == null || (listEmptyList = intent2.getStringArrayListExtra("image")) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Intent intent3 = eCGalleryActivity.getIntent();
                if (intent3 == null || (listEmptyList2 = intent3.getStringArrayListExtra(MiPushMessage.KEY_TITLE)) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                Intent intent4 = eCGalleryActivity.getIntent();
                if (intent4 != null) {
                    numValueOf = Integer.valueOf(intent4.getIntExtra("position", 0));
                } else {
                    numValueOf = null;
                }
                Intent intent5 = eCGalleryActivity.getIntent();
                if (intent5 != null) {
                    intent5.getBooleanExtra("position", true);
                }
                Intent intent6 = eCGalleryActivity.getIntent();
                if (intent6 != null) {
                    intent6.getBooleanExtra("position", false);
                }
                PlayInfo playInfo = (PlayInfo) CollectionsKt___CollectionsKt.firstOrNull((List) EmptyList);
                if (playInfo != null) {
                    VideoHolder videoHolder = new VideoHolder(eCGalleryActivity, (C329450Cp2) eCGalleryActivity.c.getValue(), false, false, 4);
                    ECUrlModel eCUrlModel = new ECUrlModel();
                    if (listEmptyList != null) {
                        objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listEmptyList);
                    } else {
                        objFirstOrNull = null;
                    }
                    eCUrlModel.setUrlList(CollectionsKt__CollectionsKt.listOfNotNull(objFirstOrNull));
                    videoHolder.LJI(playInfo, eCUrlModel, AFLambdaS303S0000000_7.get$arr$(716));
                }
                HybridViewerDialog hybridViewerDialog = new HybridViewerDialog(eCGalleryActivity, new C334750Cxa());
                ArrayList arrayList = new ArrayList();
                for (PlayInfo playInfo2 : EmptyList) {
                    arrayList.add(GalleryMediaModel.Companion.transferToVideoModel(playInfo2.getPlayAddress(), playInfo2.getPosterUrl(), Integer.valueOf((int) playInfo2.getWidth()), Integer.valueOf((int) playInfo2.getHeight()), null));
                }
                Iterator it2 = listEmptyList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(GalleryMediaModel.Companion.transferToImageModel((String) it2.next(), null));
                }
                GalleryViewer.setMedias$default(hybridViewerDialog, arrayList, false, 2, null);
                hybridViewerDialog.setVideoProvider(null);
                hybridViewerDialog.setBanners(listEmptyList2);
                hybridViewerDialog.setOnDismissListener(new OnDismissListener() { // from class: X.0Cxm
                    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener
                    public final void onDismiss(int i) {
                        eCGalleryActivity.getClass();
                        GalleryEventUtil.LIZIZ(i, "willDismiss");
                        eCGalleryActivity.finish();
                    }
                });
                hybridViewerDialog.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0Cxo
                    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener
                    public final void onPageSelected(int i) {
                        eCGalleryActivity.b = i;
                        GalleryEventUtil.LIZIZ(i, "didSwipe");
                    }
                });
                GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(hybridViewerDialog, new DialogInterface.OnCancelListener() { // from class: X.0Cxl
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        GalleryEventUtil.LIZIZ(eCGalleryActivity.b, "willDismiss");
                        eCGalleryActivity.finish();
                    }
                });
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                hybridViewerDialog.showAnimated(iIntValue, hybridViewerDialog.getRootContainer());
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECGalleryActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
