package com.ss.android.ugc.aweme.ecommerce.edit;

import X.AbstractActivityC706820RhF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C423810Gcq;
import X.C681920QiB;
import X.C683630Qkw;
import X.C704300RdB;
import X.C706710Rh4;
import X.C706770RhA;
import X.C739390Ssg;
import X.InterfaceC679930Qey;
import X.InterfaceC706600Rgt;
import X.InterfaceC716520Rwt;
import Y.AObjectS286S0100000_16;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.ecommerce.edit.ECommerceVideoPreviewActivity;
import com.ss.android.ugc.aweme.ecommerce.edit.next.ECommerceEditPreviewInfo;
import com.ss.android.ugc.aweme.ecommerce.edit.next.ECommerceEditVideoSegment;
import com.ss.android.ugc.aweme.ecommerce.edit.next.ECommerceVideoCutInfo;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceMobHelper;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class ECommerceVideoPreviewActivity extends AbstractActivityC706820RhF {
    public static final String v;
    public Map<Integer, View> j = new LinkedHashMap();
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC679930Qey f9653m;
    public InterfaceC716520Rwt n;
    public InterfaceC706600Rgt o;
    public SurfaceView p;
    public C706710Rh4 q;
    public boolean r;
    public ECommerceTrackData s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9654t;
    public boolean u;

    public final void B4() {
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.back_btn), new Runnable() { // from class: X.0Rgq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC679930Qey interfaceC679930Qey = this.a.f9653m;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                ECommerceVideoPreviewActivity eCommerceVideoPreviewActivity = this.a;
                Intent intent = new Intent();
                String str = ECommerceVideoPreviewActivity.v;
                intent.putStringArrayListExtra("key.shooting.video.result", CollectionsKt__CollectionsKt.arrayListOf(ECommerceVideoPreviewActivity.v));
                eCommerceVideoPreviewActivity.setResult(-1, intent);
                this.a.finish();
            }
        });
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        SurfaceView surfaceView = this.p;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
            surfaceView = null;
        }
        aVScreenAdaptPresenter.LIZJ(this.k, this.l, surfaceView);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(C2317371Fga.LIZ, null);
        Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getPath());
        sb.append("/ecommerce_media_tmp.mp4");
        v = StringBuilderCache.release(sb);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eco1.edi.ECommerceVideoPreviewActivity", "com_ss_android_ugc_aweme_ecommerce_edit_ECommerceVideoPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.eco1.edi.ECommerceVideoPreviewActivity", "com_ss_android_ugc_aweme_ecommerce_edit_ECommerceVideoPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(final Context newBase) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(new ContextWrapper(newBase) { // from class: X.0Rgv
            @Override // android.content.ContextWrapper, android.content.Context
            public final Object getSystemService(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                if (Intrinsics.areEqual("audio", name)) {
                    return getApplicationContext().getSystemService(name);
                }
                return super.getSystemService(name);
            }
        });
        SceneContextTracker.pop(zPush);
    }

    public static final void w4(ECommerceVideoPreviewActivity eCommerceVideoPreviewActivity) {
        if (eCommerceVideoPreviewActivity.f9653m == null) {
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f11837e);
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(eCommerceVideoPreviewActivity, 1509, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            eCommerceVideoPreviewActivity.f9653m = interfaceC679930QeyLIZ;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ECommerceVideoPreviewActivity$compile$1(eCommerceVideoPreviewActivity, null), 2, null);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewFindViewById = this.j.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.j.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        if (z) {
            v4((ImageView) _$_findCachedViewById(R.id.back_btn));
        }
        int iLJIILIIL = C706770RhA.LJIILIIL(this);
        View viewFindViewById = findViewById(R.id.e8__res_0x7f0a25f6);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (!z) {
            iLJIILIIL = 0;
        }
        layoutParams2.topMargin = iLJIILIIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams2);
        if (z) {
            v4((ImageView) _$_findCachedViewById(R.id.back_btn));
        }
    }

    public final void v4(ImageView imageView) {
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = C706770RhA.LJIILIIL(this) + ((int) TypedValue.applyDimension(1, 36, getResources().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean booleanExtra;
        ECommerceTrackData eCommerceTrackData;
        C706710Rh4 c706710Rh4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String name = ECommerceVideoPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        C704300RdB.LIZ(application);
        C2317371Fga.LIZ = (Application) getApplicationContext();
        C2317371Fga.LIZLLL(true);
        C2317371Fga.LJ();
        Intent intent = getIntent();
        int i = 0;
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("is_from_comment_scene", false);
        } else {
            booleanExtra = false;
        }
        this.r = booleanExtra;
        Intent intent2 = getIntent();
        InterfaceC706600Rgt interfaceC706600Rgt = null;
        if (intent2 != null) {
            eCommerceTrackData = (ECommerceTrackData) intent2.getParcelableExtra("ecommerce_track_data");
        } else {
            eCommerceTrackData = null;
        }
        this.s = eCommerceTrackData;
        if (this.r && eCommerceTrackData != null) {
            ECommerceMobHelper.LJIIIIZZ(eCommerceTrackData);
        }
        ECommerceEditPreviewInfo eCommerceEditPreviewInfo = (ECommerceEditPreviewInfo) getIntent().getParcelableExtra("extra_template_edit_preview_info");
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = (MultiEditVideoStatusRecordData) getIntent().getParcelableExtra("extra_template_multi_edit_video_data");
        if (eCommerceEditPreviewInfo != null && multiEditVideoStatusRecordData != null) {
            int size = eCommerceEditPreviewInfo.getVideoList().size();
            String[] strArr = new String[size];
            for (int i2 = 0; i2 < size; i2++) {
                strArr[i2] = "";
            }
            String[] strArr2 = new String[size];
            for (int i3 = 0; i3 < size; i3++) {
                strArr2[i3] = "";
            }
            float[] fArr = new float[size];
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            int[] iArr3 = new int[size];
            for (Object obj : eCommerceEditPreviewInfo.getVideoList()) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ECommerceEditVideoSegment eCommerceEditVideoSegment = (ECommerceEditVideoSegment) obj;
                strArr[i] = eCommerceEditVideoSegment.getVideoPath();
                String audioPath = eCommerceEditVideoSegment.getAudioPath();
                if (audioPath == null) {
                    audioPath = "";
                }
                strArr2[i] = audioPath;
                ECommerceVideoCutInfo mVideoCutInfo = eCommerceEditVideoSegment.getMVideoCutInfo();
                if (mVideoCutInfo != null) {
                    fArr[i] = mVideoCutInfo.getSpeed();
                    iArr[i] = mVideoCutInfo.getRotate();
                    iArr2[i] = (int) mVideoCutInfo.getStart();
                    iArr3[i] = (int) mVideoCutInfo.getEnd();
                }
                i = i4;
            }
            c706710Rh4 = new C706710Rh4(strArr, strArr2, fArr, iArr, iArr2, iArr3);
            c706710Rh4.o = multiEditVideoStatusRecordData;
        } else {
            c706710Rh4 = new C706710Rh4(new String[0], null, new float[0], new int[0], new int[0], new int[0]);
        }
        this.q = c706710Rh4;
        C2274291DtI.LIZ(this, AFLambdaS371S0000000_16.get$arr$(87));
        AlsDSLKt.LIZ(this, new ALambdaS900S0100000_16(this, ReportExperiment.MASK_REPORT));
        C706710Rh4 c706710Rh42 = this.q;
        if (c706710Rh42 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewParams");
            c706710Rh42 = null;
        }
        this.k = c706710Rh42.k;
        this.l = c706710Rh42.l;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00f5);
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        Intrinsics.checkNotNull(objectContainerLJII);
        Object objLJII = objectContainerLJII.LJII(null, InterfaceC716520Rwt.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.n = (InterfaceC716520Rwt) objLJII;
        Object objLJII2 = objectContainerLJII.LJII(null, InterfaceC706600Rgt.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
        this.o = (InterfaceC706600Rgt) objLJII2;
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.hg__res_0x7f0a3464);
        InterfaceC716520Rwt interfaceC716520Rwt = this.n;
        if (interfaceC716520Rwt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPreviewApi");
            interfaceC716520Rwt = null;
        }
        viewGroup.addView(interfaceC716520Rwt.Qs());
        InterfaceC716520Rwt interfaceC716520Rwt2 = this.n;
        if (interfaceC716520Rwt2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPreviewApi");
            interfaceC716520Rwt2 = null;
        }
        interfaceC716520Rwt2.wF0().observe(this, new AObjectS286S0100000_16(this, 33));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), new DebounceOnClickListener() { // from class: X.0Rgr
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                ECommerceTrackData eCommerceTrackData2;
                this.a.setResult(0);
                ECommerceVideoPreviewActivity eCommerceVideoPreviewActivity = this.a;
                if (eCommerceVideoPreviewActivity.r && (eCommerceTrackData2 = eCommerceVideoPreviewActivity.s) != null) {
                    ECommerceMobHelper.LJIILL(eCommerceTrackData2);
                }
                this.a.finish();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wt2), new DebounceOnClickListener() { // from class: com.ss.android.ugc.aweme.ecommerce.edit.ECommerceVideoPreviewActivity$initListeners$2
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                if (C683630Qkw.LIZJ(this.a)) {
                    ECommerceVideoPreviewActivity.w4(this.a);
                } else {
                    C683630Qkw.LJ(this.a, new ECommerceVideoPreviewActivity$initListeners$2$doClick$1(this.a), AFLambdaS314S0000000_16.get$arr$(170));
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_j_res_0x7f0a7862), new DebounceOnClickListener() { // from class: X.0Rgs
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                ECommerceTrackData eCommerceTrackData2;
                ECommerceVideoPreviewActivity eCommerceVideoPreviewActivity = this.a;
                if (eCommerceVideoPreviewActivity.r && (eCommerceTrackData2 = eCommerceVideoPreviewActivity.s) != null) {
                    ECommerceMobHelper.LJIILLIIL(eCommerceTrackData2);
                }
                ECommerceVideoPreviewActivity eCommerceVideoPreviewActivity2 = this.a;
                eCommerceVideoPreviewActivity2.u = true;
                if (eCommerceVideoPreviewActivity2.f9654t) {
                    eCommerceVideoPreviewActivity2.B4();
                } else {
                    ECommerceVideoPreviewActivity.w4(eCommerceVideoPreviewActivity2);
                }
            }
        });
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.back_btn).getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = C423810Gcq.LIZ(C681920QiB.LIZ(UIUtils.px2dip(this, C706770RhA.LJIIIZ(this))));
        }
        AObjectS286S0100000_16 aObjectS286S0100000_16 = new AObjectS286S0100000_16(this, 32);
        InterfaceC706600Rgt interfaceC706600Rgt2 = this.o;
        if (interfaceC706600Rgt2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("compileApi");
        } else {
            interfaceC706600Rgt = interfaceC706600Rgt2;
        }
        interfaceC706600Rgt.LLZLLIL().observe(this, aObjectS286S0100000_16);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        int iLJIILJJIL = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null);
        View viewFindViewById = findViewById(R.id.e8__res_0x7f0a25f5);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (!z) {
            iLJIILJJIL = 0;
        }
        layoutParams2.bottomMargin = iLJIILJJIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent event) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECommerceVideoPreviewActivity.class.getName(), null);
        }
        Intrinsics.checkNotNullParameter(event, "event");
        if (i == 4) {
            setResult(0);
            finish();
            return false;
        }
        return super.onKeyDown(i, event);
    }
}
