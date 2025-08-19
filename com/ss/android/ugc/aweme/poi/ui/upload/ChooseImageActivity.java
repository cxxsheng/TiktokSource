package com.ss.android.ugc.aweme.poi.ui.upload;

import X.AbstractC1228950hyc;
import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1509505oo;
import X.InterfaceC1508205ob;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.widget.GridSpacingItemDecoration;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ui.upload.ChooseImageActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes23.dex */
public final class ChooseImageActivity extends C0XE4 implements InterfaceC1508205ob {
    public static final /* synthetic */ int e = 0;
    public C1509505oo b;
    public Map<Integer, View> a = new LinkedHashMap();
    public final List<Uri> c = new ArrayList();
    public final ArrayList<String> d = new ArrayList<>();

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d2862;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finish();
        overridePendingTransition(0, R.anim.bottom_out);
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
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.white);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.autoStatusBarDarkModeEnable(false);
        immersionBarWith.init();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ui.up.ChooseImageActivity", "com_ss_android_ugc_aweme_poi_ui_upload_ChooseImageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.ui.up.ChooseImageActivity", "com_ss_android_ugc_aweme_poi_ui_upload_ChooseImageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    @Override // X.C0XE4
    public final void init() {
        int size;
        super.init();
        boolean z = getIntent().getSerializableExtra("poi_bundle") instanceof PoiBundle;
        getIntent().getStringExtra("choose_image_enter_method");
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("chosen_photos");
        if (stringArrayListExtra != null) {
            size = stringArrayListExtra.size();
        } else {
            size = 0;
        }
        P1(size);
        _$_findCachedViewById(R.id.status_bar).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this);
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IMusicService iMusicService = (IMusicService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IMusicService.class));
        if (iMusicService != null && iMusicService.LJIJJ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PoiUploadImgTipDialog(this));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, 3433));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._1l3_res_0x7f0ab3a5), new ACListenerS40S0100000_2(this, 3434));
        ViewPagerBottomSheetBehavior viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(_$_findCachedViewById(R.id.ehu));
        AbstractC1228950hyc abstractC1228950hyc = new AbstractC1228950hyc() { // from class: X.05AI
            @Override // X.AbstractC1228950hyc
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.AbstractC1228950hyc
            public final void LIZIZ(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i == 5) {
                    ChooseImageActivity chooseImageActivity = this.a;
                    chooseImageActivity.finish();
                    chooseImageActivity.overridePendingTransition(0, R.anim.bottom_out);
                }
            }
        };
        ((ArrayList) viewPagerBottomSheetBehaviorFrom.q).clear();
        viewPagerBottomSheetBehaviorFrom.LJFF(abstractC1228950hyc);
        viewPagerBottomSheetBehaviorFrom.setHideable(true);
        viewPagerBottomSheetBehaviorFrom.setPeekHeight(ScreenUtils.getScreenHeight(this) + ScreenUtils.getNavigationBarHeight(this));
        ((RecyclerView) _$_findCachedViewById(R.id.lgo)).setLayoutManager(new GridLayoutManager(null, 4));
        ((RecyclerView) _$_findCachedViewById(R.id.lgo)).addItemDecoration(new GridSpacingItemDecoration(4, (int) UIUtils.dip2Px(this, 1.0f), false));
        C1509505oo c1509505oo = new C1509505oo(this, this);
        this.b = c1509505oo;
        ArrayList<String> photos = stringArrayListExtra;
        if (stringArrayListExtra == null) {
            photos = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(photos, "photos");
        ((ArrayList) c1509505oo.e).clear();
        ((ArrayList) c1509505oo.e).addAll(photos);
        ((RecyclerView) _$_findCachedViewById(R.id.lgo)).setAdapter(this.b);
        List<Uri> list = this.c;
        List<BdMediaItem> images = BdMediaFileSystem.getImages(this, null, null, "date_added DESC", 0, 0);
        Intrinsics.checkNotNull(images);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(images, 10));
        Iterator it = images.iterator();
        while (it.hasNext()) {
            arrayList.add(((BdMediaItem) it.next()).getUri());
        }
        ((ArrayList) list).addAll(arrayList);
        C1509505oo c1509505oo2 = this.b;
        if (c1509505oo2 != null) {
            List<Uri> filePaths = this.c;
            Intrinsics.checkNotNullParameter(filePaths, "filePaths");
            ((ArrayList) c1509505oo2.d).clear();
            ((ArrayList) c1509505oo2.d).addAll(filePaths);
            c1509505oo2.notifyDataSetChanged();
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

    @Override // X.InterfaceC1508205ob
    public final void P1(int i) {
        if (i > 0) {
            _$_findCachedViewById(R.id._1l3_res_0x7f0ab3a5).setVisibility(0);
            TextView textView = (TextView) _$_findCachedViewById(R.id._1l3_res_0x7f0ab3a5);
            String string = getString(R.string.__res_0x7f1162e6);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            return;
        }
        _$_findCachedViewById(R.id._1l3_res_0x7f0ab3a5).setVisibility(8);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChooseImageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ChooseImageActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 17) {
            finish();
        }
        SceneContextTracker.pop(zPush);
    }
}
