package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose;

import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C501180JeL;
import X.InterfaceC568000M9j;
import X.InterfaceC679930Qey;
import Y.ACListenerS540S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.AlbumType;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui.EcAlbumChoosePanel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class EcMediaChooseActivity extends AbsActivityAdaptationActivity implements C0GX3, CoroutineScope {
    public static final /* synthetic */ int q = 0;
    public Pair<Long, String> g;
    public boolean i;
    public long j;
    public String k;
    public EcAlbumChoosePanel l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11218m;
    public boolean n;
    public Job o;
    public InterfaceC679930Qey p;
    public final CompletableJob d = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
    public final ArrayList<C0GR4> e = new ArrayList<>();
    public final ArrayList<C0GR3> f = new ArrayList<>();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(306));

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(this.d);
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        super.onEnterAnimationComplete();
        SceneContextTracker.pop(zPush);
    }

    public final void j4() {
        Job job = this.o;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: X.095v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC679930Qey interfaceC679930Qey = this.a.p;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                this.a.p = null;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Job.DefaultImpls.cancel$default((Job) this.d, (CancellationException) null, 1, (Object) null);
        j4();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.clo2.med6.EcMediaChooseActivity", "com_ss_android_ugc_aweme_memories_cloudalbum_mediachoose_EcMediaChooseActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mem1.clo2.med6.EcMediaChooseActivity", "com_ss_android_ugc_aweme_memories_cloudalbum_mediachoose_EcMediaChooseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f.remove(listener);
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f.add(listener);
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f.add(0, listener);
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.add(listener);
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.remove(listener);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00e1  */
    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r18) {
        /*
            r17 = this;
            java.lang.Class<com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity> r0 = com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity.class
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            r11 = r17
            if (r1 == 0) goto L23
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L23
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L23
            androidx.fragment.app.FragmentManager r0 = r11.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L23:
            r0 = r18
            super.onCreate(r0)
            r0 = 2130772083(0x7f010073, float:1.7147274E38)
            r2 = 0
            r11.overridePendingTransition(r0, r2)
            r0 = 2131558641(0x7f0d00f1, float:1.8742604E38)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r11, r0)
            kotlinx.coroutines.CoroutineDispatcher r12 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            r13 = 0
            com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity$initCloudAlbumSdk$1 r14 = new com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity$initCloudAlbumSdk$1
            r6 = 0
            r14.<init>(r11, r13)
            r15 = 2
            r16 = r13
            kotlinx.coroutines.BuildersKt.launch$default(r11, r12, r13, r14, r15, r16)
            com.bytedance.als.dsl.AlsDSLKt.LJIIIZ(r11)
            android.content.Intent r0 = r11.getIntent()
            android.os.Bundle r5 = r0.getExtras()
            r3 = 1
            if (r5 == 0) goto Le1
            java.lang.String r4 = "cloud_album_id"
            r0 = -1
            long r0 = r5.getLong(r4, r0)
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            long r9 = r5.longValue()
            r7 = 0
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 < 0) goto Le1
        L6a:
            android.content.Intent r0 = r11.getIntent()
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto Ldf
            java.lang.String r0 = "cloud_album_name"
            java.lang.String r4 = r1.getString(r0, r6)
        L7a:
            android.content.Intent r0 = r11.getIntent()
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto L8a
            java.lang.String r0 = "enter_mediachoose_from"
            java.lang.String r6 = r1.getString(r0, r6)
        L8a:
            r11.k = r6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "EcMediaChooseActivity onCreate choose media for albumId: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", albumName: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C501180JeL.LIZ(r0)
            if (r5 == 0) goto Lb2
            if (r4 == 0) goto Lb2
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r5, r4)
            r11.g = r0
        Lb2:
            java.lang.Class<com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui.EcMediaChooseScene> r0 = com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui.EcMediaChooseScene.class
            X.1DsR r1 = new X.1DsR
            r1.<init>(r11, r0)
            r0 = 2131373844(0x7f0a2f14, float:1.836779E38)
            r1.LJ = r0
            java.lang.String r0 = "EcMediaChooseActivity"
            r1.LJII = r0
            com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity$onCreate$1 r0 = new com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity$onCreate$1
            r0.<init>()
            r1.LJI = r0
            r1.LJFF = r2
            r1.LIZ()
            com.gyf.barlibrary.ImmersionBar r1 = com.gyf.barlibrary.ImmersionBar.with(r11)
            r1.autoStatusBarDarkModeEnable(r3)
            r0 = 2131106770(0x7f061bd2, float:1.78261E38)
            r1.statusBarColor(r0)
            r1.init()
            return
        Ldf:
            r4 = r6
            goto L7a
        Le1:
            r5 = r6
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity.onCreate(android.os.Bundle):void");
    }

    public static final class Companion {
        @JvmStatic
        public static void LIZ(final Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            final ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12(activity, bundle, 57);
            ArrayList arrayList = new ArrayList();
            if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                if (!CreativePermissionManager.LJIIJ(19, activity)) {
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                }
                if (!CreativePermissionManager.LJIIL(19, activity)) {
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                }
                if (TargetSdkAdaptKt.needAdaptToTarget34() && (!arrayList.isEmpty()) && !CreativePermissionManager.LJIILL(19, activity)) {
                    arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                }
            } else if (!CreativePermissionManager.LJIIJJI(19, activity)) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
            if (arrayList.isEmpty()) {
                aLambdaS537S0200000_12.invoke();
            } else {
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                CreativePermissionManager.LJJI((FragmentActivity) activity, (String[]) arrayList.toArray(new String[0]), 19, new PermissionResultListener() { // from class: X.0Kg3
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        if (grantedList.isEmpty() && deniedList.isEmpty()) {
                            return;
                        }
                        if (z) {
                            aLambdaS537S0200000_12.invoke();
                            return;
                        }
                        if (!CreativePermissionManager.LJIJI(activity, (String[]) deniedList.toArray(new String[0]))) {
                            return;
                        }
                        Activity activity2 = activity;
                        C1DRD c1drd = new C1DRD();
                        Activity activity3 = activity;
                        c1drd.LIZ.LIZ = activity3.getString(R.string.__res_0x7f1114f4);
                        c1drd.LIZIZ(activity3.getString(R.string.__res_0x7f1114f3), new ACListenerS540S0100000_12(activity3, 26));
                        c1drd.LIZ(activity3.getString(R.string.__res_0x7f1114f2), new DialogInterface.OnClickListener() { // from class: X.0Kg4
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                            }
                        });
                        CreativeStyleDialogFactory.LIZ(activity2, 1010, c1drd).show();
                    }
                });
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EcMediaChooseActivity.class.getName(), null);
        }
        Iterator<C0GR3> it = this.f.iterator();
        while (it.hasNext()) {
            if (it.next().onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("EcMediaChooseActivity");
        }
        Iterator<C0GR4> it = this.e.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().onActivityResult(i, i2, intent)) {
                    break;
                }
            } else {
                super.onActivityResult(i, i2, intent);
                break;
            }
        }
        SceneContextTracker.pop(zPush);
    }

    public final void k4(final EcMediaChooseActivity ecMediaChooseActivity, final Pair pair, final List list, final AlbumType albumType) {
        if (this.n) {
            C501180JeL.LIZ("EcMediaChooseActivity is uploading now, refuse redundant request");
        } else {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS235S0300000_12(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity$uploadMediasForAlbum$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    EcMediaChooseActivity ecMediaChooseActivity2 = this.this$0;
                    Context context = ecMediaChooseActivity;
                    Pair<Long, String> pair2 = pair;
                    List<InterfaceC568000M9j> list2 = list;
                    AlbumType albumType2 = albumType;
                    ecMediaChooseActivity2.getClass();
                    ecMediaChooseActivity2.o = BuildersKt__Builders_commonKt.launch$default(ecMediaChooseActivity2, null, null, new EcMediaChooseActivity$delayShowLoading$1(ecMediaChooseActivity2, null), 3, null);
                    ecMediaChooseActivity2.n = true;
                    BuildersKt__Builders_commonKt.launch$default(ecMediaChooseActivity2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EcMediaChooseActivity$actualUploadMediasForAlbum$1(ecMediaChooseActivity2, pair2, list2, context, albumType2, null), 2, null);
                    return Unit.INSTANCE;
                }
            }, (Function0<Unit>) this, (EcMediaChooseActivity) null, (Function0<Unit>) 39));
        }
    }
}
