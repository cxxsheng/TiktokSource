package com.ss.android.ugc.aweme.tools.moment.smartvideo.custom;

import X.AbstractActivityC757150TgE;
import X.C1097480eYZ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1G59;
import X.C674360QQl;
import X.C757250TgO;
import Y.AObjectS156S0100000_18;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MusicInfo;
import cn.everphoto.onekey.ErrorCode;
import cn.everphoto.onekey.ErrorState;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.tools.moment.smartvideo.custom.ui.UploadLoadingNewUIDelegate;
import com.ss.android.ugc.aweme.tools.moment.smartvideo.utils.MomentMobHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class UploadLoadingActivity extends AbstractActivityC757150TgE {
    public static final /* synthetic */ int I = 0;
    public long A;
    public boolean C;
    public String D;
    public int F;
    public MusicModel G;
    public UploadLoadingNewUIDelegate H;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList<MediaModel> f13615m;
    public EpTemplate n;
    public ShortVideoContext o;
    public MusicInfo p;
    public C674360QQl q;
    public volatile int r;
    public ArrayList<MediaItem> s;

    /* renamed from: t, reason: collision with root package name */
    public ArrayList<TextItem> f13616t;
    public int v;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;
    public String u = "";
    public String B = "";
    public Pair<Integer, Integer> E = TuplesKt.to(0, 0);

    @Override // X.AbstractActivityC706820RhF
    public final int getBgColor() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final int getStatusBarColor() {
        return 0;
    }

    @Override // X.AbstractActivityC757150TgE
    public final String getTag() {
        return "UploadLoading_TAG";
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0562 A[PHI: r3
      0x0562: PHI (r3v87 java.lang.String) = (r3v17 java.lang.String), (r3v88 java.lang.String) binds: [B:150:0x0560, B:146:0x0556] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0568 A[PHI: r3
      0x0568: PHI (r3v86 java.lang.String) = (r3v17 java.lang.String), (r3v87 java.lang.String) binds: [B:150:0x0560, B:152:0x0566] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0TZo] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.ss.ugc.aweme.creative.VideoQualityParams, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r49v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r50v0, types: [com.ss.android.ugc.aweme.smartvideo.MvMobData] */
    /* JADX WARN: Type inference failed for: r53v1, types: [com.ss.android.ugc.aweme.smartvideo.MobCutsameData] */
    /* JADX WARN: Type inference failed for: r54v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r56v0, types: [com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData] */
    /* JADX WARN: Type inference failed for: r57v0, types: [com.ss.android.ugc.aweme.draft.model.CutSameEditData] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F4() {
        /*
            Method dump skipped, instructions count: 2262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.moment.smartvideo.custom.UploadLoadingActivity.F4():void");
    }

    public final C674360QQl B4() {
        C674360QQl c674360QQl = this.q;
        if (c674360QQl != null) {
            return c674360QQl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingViewModel");
        return null;
    }

    public final ArrayList<MediaModel> E4() {
        ArrayList<MediaModel> arrayList = this.f13615m;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedMaterials");
        return null;
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate = this.H;
        if (uploadLoadingNewUIDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
            uploadLoadingNewUIDelegate = null;
        }
        uploadLoadingNewUIDelegate.LJI();
    }

    @Override // X.AbstractActivityC757150TgE, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        F4();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC757150TgE, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mom.sma5.cus2.upl33", "com_ss_android_ugc_aweme_tools_moment_smartvideo_custom_UploadLoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.mom.sma5.cus2.upl33", "com_ss_android_ugc_aweme_tools_moment_smartvideo_custom_UploadLoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void w4() {
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate = this.H;
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate2 = null;
        if (uploadLoadingNewUIDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
            uploadLoadingNewUIDelegate = null;
        }
        uploadLoadingNewUIDelegate.LIZ.finish();
        uploadLoadingNewUIDelegate.LIZ.overridePendingTransition(0, 0);
        C1G59.LJIILJJIL(C757250TgO.LIZIZ, "UploadLoading_TAG", "onBackPressed");
        if (this.C) {
            return;
        }
        v4(-1, System.currentTimeMillis() - this.A, "LOADING_ON_BACK_PRESS", "onBackPressed");
        int value = ErrorCode.LOADING_ON_BACK_PRESS.getValue();
        ErrorState errorState = ErrorState.LOADING_ON_BACK_PRESS;
        String value2 = errorState.getValue();
        B4().f13614t = System.currentTimeMillis();
        L4(this, 0.0f, errorState, value, value2, null, 1, 17);
        int i = this.l;
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate3 = this.H;
        if (uploadLoadingNewUIDelegate3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
            uploadLoadingNewUIDelegate3 = null;
        }
        if (i == uploadLoadingNewUIDelegate3.LIZLLL.LIZ()) {
            B4().u = System.currentTimeMillis();
            M4(value, value2);
        }
        int i2 = this.l;
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate4 = this.H;
        if (uploadLoadingNewUIDelegate4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
        } else {
            uploadLoadingNewUIDelegate2 = uploadLoadingNewUIDelegate4;
        }
        if (i2 == uploadLoadingNewUIDelegate2.LIZLLL.LIZJ()) {
            B4().w = System.currentTimeMillis();
            J4(this, 0.0f, value, value2, 1);
        }
    }

    public final void N4(final int i) {
        final UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate = this.H;
        if (uploadLoadingNewUIDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
            uploadLoadingNewUIDelegate = null;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(uploadLoadingNewUIDelegate.LIZ, new Runnable() { // from class: X.0TgH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                View view = null;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                View view2 = uploadLoadingNewUIDelegate.LIZIZ;
                                if (view2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                                    view2 = null;
                                }
                                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v6k)).setText(uploadLoadingNewUIDelegate.LIZ.getResources().getString(R.string.__res_0x7f1104f0));
                                View view3 = uploadLoadingNewUIDelegate.LIZIZ;
                                if (view3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                                    view3 = null;
                                }
                                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.v6h)).setText(uploadLoadingNewUIDelegate.LIZ.getResources().getString(R.string.__res_0x7f1104eb));
                            }
                        } else {
                            View view4 = uploadLoadingNewUIDelegate.LIZIZ;
                            if (view4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                                view4 = null;
                            }
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.v6k)).setText(uploadLoadingNewUIDelegate.LIZ.getResources().getString(R.string.__res_0x7f115e26));
                            View view5 = uploadLoadingNewUIDelegate.LIZIZ;
                            if (view5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                                view5 = null;
                            }
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.v6h)).setText(uploadLoadingNewUIDelegate.LIZ.getResources().getString(R.string.__res_0x7f1104ea));
                        }
                    } else {
                        View view6 = uploadLoadingNewUIDelegate.LIZIZ;
                        if (view6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                            view6 = null;
                        }
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.v6k)).setText(uploadLoadingNewUIDelegate.LIZ.getResources().getString(R.string.__res_0x7f112a4b));
                        View view7 = uploadLoadingNewUIDelegate.LIZIZ;
                        if (view7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                            view7 = null;
                        }
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.v6h)).setText(uploadLoadingNewUIDelegate.LIZ.getResources().getString(R.string.__res_0x7f1104eb));
                    }
                } else {
                    View view8 = uploadLoadingNewUIDelegate.LIZIZ;
                    if (view8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view8 = null;
                    }
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.v6k)).setText(uploadLoadingNewUIDelegate.LIZ.getResources().getString(R.string.__res_0x7f115e07));
                    View view9 = uploadLoadingNewUIDelegate.LIZIZ;
                    if (view9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view9 = null;
                    }
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.v6h)).setText(uploadLoadingNewUIDelegate.LIZ.getResources().getString(R.string.__res_0x7f1104ea));
                }
                View view10 = uploadLoadingNewUIDelegate.LIZIZ;
                if (view10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view10 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.v6k);
                View view11 = uploadLoadingNewUIDelegate.LIZIZ;
                if (view11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view11 = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.v6k)).getText());
                View view12 = uploadLoadingNewUIDelegate.LIZIZ;
                if (view12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view12 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.v6h);
                View view13 = uploadLoadingNewUIDelegate.LIZIZ;
                if (view13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view13 = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setContentDescription(((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.v6h)).getText());
                View view14 = uploadLoadingNewUIDelegate.LIZIZ;
                if (view14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view14 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.r2x).setVisibility(0);
                View view15 = uploadLoadingNewUIDelegate.LIZIZ;
                if (view15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    view = view15;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e3b).setVisibility(8);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v94, types: [T, kotlin.Unit] */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ShortVideoContext shortVideoContext;
        MusicModel musicModel;
        int size;
        Uri uriLJII;
        String str;
        String name = UploadLoadingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        super.onCreate(bundle);
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate = new UploadLoadingNewUIDelegate(this);
        this.H = uploadLoadingNewUIDelegate;
        uploadLoadingNewUIDelegate.LIZ();
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate2 = this.H;
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate3 = null;
        if (uploadLoadingNewUIDelegate2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
            uploadLoadingNewUIDelegate2 = null;
        }
        uploadLoadingNewUIDelegate2.getClass();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0178);
        this.A = System.currentTimeMillis();
        ArrayList<MediaModel> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList<>();
        }
        this.f13615m = parcelableArrayListExtra;
        Parcelable parcelableExtra = getIntent().getParcelableExtra("key_short_video_context");
        if (parcelableExtra instanceof ShortVideoContext) {
            shortVideoContext = (ShortVideoContext) parcelableExtra;
        } else {
            shortVideoContext = null;
        }
        this.o = shortVideoContext;
        Serializable serializableExtra = getIntent().getSerializableExtra(MusicModel.class.getName());
        if (serializableExtra instanceof MusicModel) {
            musicModel = (MusicModel) serializableExtra;
        } else {
            musicModel = null;
        }
        this.G = musicModel;
        ShortVideoContext shortVideoContext2 = this.o;
        if (shortVideoContext2 != null && (str = shortVideoContext2.d) != null) {
            this.p = new MusicInfo(str, "");
        }
        getIntent().getStringExtra("content_type");
        this.D = getIntent().getStringExtra("ai_upload_entrance");
        Iterator<MediaModel> it = E4().iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().isVideoType()) {
                i++;
            } else {
                i2++;
            }
        }
        this.E = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
        ArrayList<MediaModel> arrayListE4 = E4();
        ArrayList arrayList = new ArrayList();
        Iterator<MediaModel> it2 = arrayListE4.iterator();
        while (it2.hasNext()) {
            MediaModel next = it2.next();
            if (next.isVideoType()) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it3 = arrayList.iterator();
            int duration = 0;
            while (it3.hasNext()) {
                duration += (int) ((MediaModel) it3.next()).getDuration();
            }
            size = duration / arrayList.size();
        } else {
            size = 0;
        }
        this.F = size;
        this.r = 0;
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate4 = this.H;
        if (uploadLoadingNewUIDelegate4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
            uploadLoadingNewUIDelegate4 = null;
        }
        this.l = uploadLoadingNewUIDelegate4.LIZLLL.LIZ();
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate5 = this.H;
        if (uploadLoadingNewUIDelegate5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
            uploadLoadingNewUIDelegate5 = null;
        }
        uploadLoadingNewUIDelegate5.LJ();
        ArrayList<MediaModel> arrayListE42 = E4();
        if ((!arrayListE42.isEmpty()) && arrayListE42.get(0).getFileLocalUriPath() != null) {
            String fileLocalUriPath = arrayListE42.get(0).getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
            if (fileLocalUriPath.length() > 0 && (uriLJII = FileAdapterUtils.LJII(arrayListE42.get(0).getFileLocalUriPath())) != null) {
                UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate6 = this.H;
                if (uploadLoadingNewUIDelegate6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
                    uploadLoadingNewUIDelegate6 = null;
                }
                uploadLoadingNewUIDelegate6.LJFF(uriLJII);
            }
        }
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate7 = this.H;
        if (uploadLoadingNewUIDelegate7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
            uploadLoadingNewUIDelegate7 = null;
        }
        uploadLoadingNewUIDelegate7.LIZLLL();
        C674360QQl c674360QQl = (C674360QQl) ViewModelProviders.of(this).get(C674360QQl.class);
        Intrinsics.checkNotNullParameter(c674360QQl, "<set-?>");
        this.q = c674360QQl;
        B4().h.observe(this, new AObjectS156S0100000_18(this, 54));
        B4().d.observe(this, new AObjectS156S0100000_18(this, 55));
        B4().f.observe(this, new AObjectS156S0100000_18(this, 56));
        B4().j.observe(this, new AObjectS156S0100000_18(this, 57));
        B4().r.observe(this, new AObjectS156S0100000_18(this, 58));
        B4().n.observe(this, new AObjectS156S0100000_18(this, 59));
        B4().p.observe(this, new AObjectS156S0100000_18(this, 60));
        B4().l.observe(this, new AObjectS156S0100000_18(this, 61));
        C1097480eYZ.LIZ(this);
        B4().Yk1(E4(), this.p);
        B4().D.observe(this, new AObjectS156S0100000_18(this, 62));
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate8 = this.H;
        if (uploadLoadingNewUIDelegate8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
            uploadLoadingNewUIDelegate8 = null;
        }
        uploadLoadingNewUIDelegate8.LIZJ();
        UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate9 = this.H;
        if (uploadLoadingNewUIDelegate9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiDelegate");
        } else {
            uploadLoadingNewUIDelegate3 = uploadLoadingNewUIDelegate9;
        }
        uploadLoadingNewUIDelegate3.LIZIZ();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), UploadLoadingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void H4(int i, String str) {
        long templateId;
        if (B4().x <= 0) {
            return;
        }
        int iIntValue = this.E.getFirst().intValue();
        int iIntValue2 = this.E.getSecond().intValue();
        long j = B4().y - B4().x;
        if (this.k.size() > 0) {
            templateId = this.k.get(0).getMergedTemplateItem().getTemplateId();
        } else {
            templateId = -1;
        }
        MomentMobHelper.LIZLLL(iIntValue, iIntValue2, i, String.valueOf(templateId), j, str);
    }

    public final void M4(int i, String str) {
        String str2;
        if (this.A <= 0) {
            return;
        }
        ShortVideoContext shortVideoContext = this.o;
        String shootWay = null;
        if (shortVideoContext != null) {
            str2 = shortVideoContext.F;
            EditReportModel editReportModel = shortVideoContext.getEditReportModel();
            if (editReportModel != null) {
                shootWay = editReportModel.getShootWay();
            }
        } else {
            str2 = null;
        }
        MomentMobHelper.LJIIIZ(this.E.getFirst().intValue(), this.F, this.E.getSecond().intValue(), B4().u - this.A, str2, shootWay, this.D, i, str);
    }

    public static void J4(UploadLoadingActivity uploadLoadingActivity, float f, int i, String str, int i2) {
        String str2;
        long templateId;
        String str3 = str;
        int i3 = i;
        float f2 = f;
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            i3 = 0;
        }
        if ((i2 & 4) != 0) {
            str3 = "";
        }
        if (uploadLoadingActivity.B4().v > 0 && uploadLoadingActivity.k.size() != 0) {
            ShortVideoContext shortVideoContext = uploadLoadingActivity.o;
            String shootWay = null;
            if (shortVideoContext != null) {
                str2 = shortVideoContext.F;
                EditReportModel editReportModel = shortVideoContext.getEditReportModel();
                if (editReportModel != null) {
                    shootWay = editReportModel.getShootWay();
                }
            } else {
                str2 = null;
            }
            String str4 = uploadLoadingActivity.D;
            if (uploadLoadingActivity.k.size() > 0) {
                templateId = uploadLoadingActivity.k.get(0).getMergedTemplateItem().getTemplateId();
            } else {
                templateId = -1;
            }
            MomentMobHelper.LJII(str2, shootWay, str4, String.valueOf(templateId), f2, uploadLoadingActivity.B4().w - uploadLoadingActivity.B4().v, i3, str3);
        }
    }

    public static void L4(UploadLoadingActivity uploadLoadingActivity, float f, ErrorState errorState, int i, String str, String str2, int i2, int i3) {
        String str3;
        long templateId;
        int i4 = i2;
        String str4 = str;
        int value = i;
        ErrorState errorState2 = errorState;
        float f2 = f;
        if ((i3 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i3 & 2) != 0) {
            errorState2 = ErrorState.SUCCESS;
        }
        if ((i3 & 4) != 0) {
            value = ErrorCode.SUCCESS.getValue();
        }
        String str5 = "";
        if ((i3 & 8) != 0) {
            str4 = "";
        }
        if ((i3 & 16) == 0) {
            str5 = str2;
        }
        if ((i3 & 32) != 0) {
            i4 = 0;
        }
        if (uploadLoadingActivity.A > 0) {
            ShortVideoContext shortVideoContext = uploadLoadingActivity.o;
            String shootWay = null;
            if (shortVideoContext != null) {
                str3 = shortVideoContext.F;
                EditReportModel editReportModel = shortVideoContext.getEditReportModel();
                if (editReportModel != null) {
                    shootWay = editReportModel.getShootWay();
                }
            } else {
                str3 = null;
            }
            String str6 = uploadLoadingActivity.D;
            if (uploadLoadingActivity.k.size() > 0) {
                templateId = uploadLoadingActivity.k.get(0).getMergedTemplateItem().getTemplateId();
            } else {
                templateId = -1;
            }
            MomentMobHelper.LJIIIIZZ(str3, shootWay, str6, String.valueOf(templateId), f2, uploadLoadingActivity.E.getFirst().intValue(), uploadLoadingActivity.F, uploadLoadingActivity.E.getSecond().intValue(), uploadLoadingActivity.B4().f13614t - uploadLoadingActivity.A, errorState2, value, str4, i4, str5);
        }
    }
}
