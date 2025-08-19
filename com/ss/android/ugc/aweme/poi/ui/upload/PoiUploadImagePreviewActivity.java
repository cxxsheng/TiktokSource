package com.ss.android.ugc.aweme.poi.ui.upload;

import X.C029F;
import X.C029G;
import X.C0KXL;
import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C20737815yf;
import X.C20738015yh;
import X.InterfaceC20737915yg;
import android.content.Intent;
import android.net.Uri;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiUploadImageResponse;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiUploadImagePreviewActivity extends C0XE4 implements InterfaceC20737915yg {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f11769m = 0;
    public PoiBundle c;
    public List<WeakHandler.IHandler> d;
    public SparseArray<AvatarUri> e;
    public AtomicInteger f;
    public AtomicInteger g;
    public ArrayList<String> h;
    public C20738015yh i;
    public String j;
    public boolean l;
    public Map<Integer, View> a = new LinkedHashMap();
    public final boolean b = true;
    public int k = 12;

    static {
        new C20737815yf();
    }

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d286e;
    }

    @Override // X.InterfaceC20737915yg
    public final void LJJJJJ() {
        Y3();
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
        immersionBarWith.statusBarView(R.id.status_bar);
        immersionBarWith.statusBarColor(R.color.white);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.autoStatusBarDarkModeEnable(false);
        immersionBarWith.init();
    }

    public final void Y3() {
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset();
        PopupToast popupToast = new PopupToast(this, LayoutInflater.from(this).inflate(R.layout.__res_0x7f0d29d6, (ViewGroup) null));
        popupToast.showToast(0, 0, 17, popupToast.LIZ);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ui.up.poi203", "com_ss_android_ugc_aweme_poi_ui_upload_PoiUploadImagePreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.ui.up.poi203", "com_ss_android_ugc_aweme_poi_ui_upload_PoiUploadImagePreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01d6 A[PHI: r8
      0x01d6: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:59:0x01d4, B:57:0x01d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01da A[PHI: r8
      0x01da: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:59:0x01d4, B:61:0x01d8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0XE4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ui.upload.PoiUploadImagePreviewActivity.init():void");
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

    @Override // X.InterfaceC20737915yg
    public final void W91(PoiUploadImageResponse response) {
        String str;
        Intrinsics.checkNotNullParameter(response, "response");
        if (Intrinsics.areEqual(response.LJJLIIIJLJLI(), Boolean.TRUE)) {
            ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset();
            DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116b14).show();
            String schema = response.getSchema();
            if (schema != null) {
                C029F c029fLIZ = C029G.LIZ(schema);
                String installId = DeviceRegisterManager.getInstallId();
                String str2 = "";
                if (installId == null) {
                    installId = "";
                }
                c029fLIZ.LIZ("install_id", installId);
                PoiBundle poiBundle = this.c;
                if (poiBundle != null && (str = poiBundle.sessionId) != null) {
                    str2 = str;
                }
                c029fLIZ.LIZ("trace_session_id", str2);
                SmartRouter.buildRoute(this, c029fLIZ.LIZIZ().toString()).open();
            }
            finish();
            return;
        }
        Y3();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PoiUploadImagePreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X3(int r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ui.upload.PoiUploadImagePreviewActivity.X3(int, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        PoiImgUploadPreviewList poiImgUploadPreviewList;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("PoiUploadImagePreviewActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i != 17769) {
            if (i == 17776 && i2 == -1) {
                Uri uri = C0KXL.LIZ;
                C0KXL.LIZ = null;
                if (uri != null && (poiImgUploadPreviewList = (PoiImgUploadPreviewList) _$_findCachedViewById(R.id.t3g)) != null) {
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    PoiUploadImgPreviewAdapter poiUploadImgPreviewAdapter = poiImgUploadPreviewList.f;
                    poiUploadImgPreviewAdapter.getClass();
                    ArrayList arrayList = new ArrayList(poiUploadImgPreviewAdapter.c);
                    arrayList.add(string);
                    poiUploadImgPreviewAdapter.LLLLJI(arrayList);
                }
            }
        } else if (i2 == -1 && intent != null) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("result_selected_photos");
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>();
            }
            PoiImgUploadPreviewList poiImgUploadPreviewList2 = (PoiImgUploadPreviewList) _$_findCachedViewById(R.id.t3g);
            if (poiImgUploadPreviewList2 != null) {
                poiImgUploadPreviewList2.f.LLLLJI(stringArrayListExtra);
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
