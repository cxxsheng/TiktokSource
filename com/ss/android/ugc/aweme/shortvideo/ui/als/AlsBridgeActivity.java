package com.ss.android.ugc.aweme.shortvideo.ui.als;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2268221DjV;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C718120RzT;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.property.EnableImageAlbumReeditEdit;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.als.AlsBridgeActivity;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AlsBridgeActivity extends AppCompatActivity {
    public static final /* synthetic */ int d = 0;
    public final C718120RzT a = new C718120RzT(new ALambdaS848S0100000_17(this, 216));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 215));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 214));

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        this.a.getClass();
        C718120RzT.LIZ(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.als.AlsBridgeActivity", "com_ss_android_ugc_aweme_shortvideo_ui_als_AlsBridgeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.als.AlsBridgeActivity", "com_ss_android_ugc_aweme_shortvideo_ui_als_AlsBridgeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        Params.InfiniPreview infiniPreview;
        Params params = (Params) this.b.getValue();
        if ((params instanceof Params.InfiniPreview) && (infiniPreview = (Params.InfiniPreview) params) != null && EnableImageAlbumReeditEdit.LIZ() && CreationReviewerExtKt.LLLJ(infiniPreview.a) && infiniPreview.g != null) {
            Intent intent = new Intent();
            CreationData creationData = infiniPreview.a;
            Intrinsics.checkNotNull(creationData, "null cannot be cast to non-null type android.os.Parcelable");
            Intent intentPutExtra = intent.putExtra("video_edit_model_creation_data", (Parcelable) creationData);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction.LIZ.getClass();
                LargeTransaction.LJII(this, 1005, intentPutExtra);
            } else {
                setResult(1005, intentPutExtra);
            }
        }
        super.finish();
        PublishPageAnimation publishPageAnimation = (PublishPageAnimation) this.c.getValue();
        if (publishPageAnimation != null) {
            publishPageAnimation.LIZJ(this);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.a.LJ(this, outState);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = AlsBridgeActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.a.LIZLLL(this, bundle);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00cd);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f061bd2);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.fitsSystemWindows(false);
        immersionBarWith.init();
        C2274291DtI.LIZ(this, AFLambdaS373S0000000_17.get$arr$(64));
        AlsDSLKt.LIZ(this, AFLambdaS373S0000000_17.get$arr$(65));
        if (AlsDSLKt.LIZJ(this).LJFF() != null) {
            if (this.b.getValue() instanceof Params.InfiniPreview) {
                Params params = (Params) this.b.getValue();
                Intrinsics.checkNotNull(params, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ui.als.AlsBridgeActivity.Params.InfiniPreview");
                Params.InfiniPreview infiniPreview = (Params.InfiniPreview) params;
                C2273661DsH c2273661DsHLJ = C2268221DjV.LIZ().LJJIIJ().LJ(this, infiniPreview.a, infiniPreview.b, infiniPreview.c, infiniPreview.d, infiniPreview.e, infiniPreview.f, infiniPreview.g, infiniPreview.h, infiniPreview.i);
                c2273661DsHLJ.LIZJ = R.id.i58;
                c2273661DsHLJ.LIZLLL = false;
                c2273661DsHLJ.LIZ();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AlsBridgeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r4, int r5, android.content.Intent r6) {
        /*
            r3 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "activity"
            boolean r2 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r3, r1, r0)
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil r0 = com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.INSTANCE
            boolean r0 = r0.isInit()
            if (r0 == 0) goto L15
            java.lang.String r0 = "AlsBridgeActivity"
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.callOnActivityResult(r0)
        L15:
            super.onActivityResult(r4, r5, r6)
            r0 = 2000(0x7d0, float:2.803E-42)
            r1 = -1
            if (r4 != r0) goto L2b
            if (r5 != r1) goto L49
            r0 = 1001(0x3e9, float:1.403E-42)
            r3.setResult(r0, r6)
            r3.finish()
        L27:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r2)
            return
        L2b:
            r0 = 2001(0x7d1, float:2.804E-42)
            if (r4 != r0) goto L3a
            if (r5 != r1) goto L49
            r0 = 1002(0x3ea, float:1.404E-42)
            r3.setResult(r0, r6)
            r3.finish()
            goto L27
        L3a:
            r0 = 2002(0x7d2, float:2.805E-42)
            if (r4 != r0) goto L49
            if (r5 != r1) goto L49
            r0 = 1003(0x3eb, float:1.406E-42)
            r3.setResult(r0, r6)
            r3.finish()
            goto L27
        L49:
            com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken r0 = com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW
            int r0 = r0.getUniqueCode()
            if (r4 != r0) goto L27
            if (r5 != r1) goto L27
            r0 = 1006(0x3ee, float:1.41E-42)
            r3.setResult(r0, r6)
            r3.finish()
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.als.AlsBridgeActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    public static abstract class Params implements Parcelable {

        public static final class InfiniPreview extends Params {
            public static final Parcelable.Creator<InfiniPreview> CREATOR = new Parcelable.Creator<InfiniPreview>() { // from class: X.0Rza
                @Override // android.os.Parcelable.Creator
                public final AlsBridgeActivity.Params.InfiniPreview[] newArray(int i) {
                    return new AlsBridgeActivity.Params.InfiniPreview[i];
                }

                @Override // android.os.Parcelable.Creator
                public final AlsBridgeActivity.Params.InfiniPreview createFromParcel(Parcel parcel) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    CreationData creationData = (CreationData) parcel.readParcelable(AlsBridgeActivity.Params.InfiniPreview.class.getClassLoader());
                    String string = parcel.readString();
                    String string2 = parcel.readString();
                    String string3 = parcel.readString();
                    String string4 = parcel.readString();
                    if (parcel.readInt() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new AlsBridgeActivity.Params.InfiniPreview(creationData, string, string2, string3, string4, z, (ReeditData) parcel.readParcelable(AlsBridgeActivity.Params.InfiniPreview.class.getClassLoader()), parcel.readString(), parcel.readString());
                }
            };
            public final CreationData a;
            public final String b;
            public final String c;
            public final String d;
            public final String e;
            public final boolean f;
            public final ReeditData g;
            public final String h;
            public final String i;

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int i) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeParcelable(this.a, i);
                dest.writeString(this.b);
                dest.writeString(this.c);
                dest.writeString(this.d);
                dest.writeString(this.e);
                dest.writeInt(this.f ? 1 : 0);
                dest.writeParcelable(this.g, i);
                dest.writeString(this.h);
                dest.writeString(this.i);
            }

            public InfiniPreview(CreationData creationData, String str, String str2, String str3, String str4, boolean z, ReeditData reeditData, String str5, String str6) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.a = creationData;
                this.b = str;
                this.c = str2;
                this.d = str3;
                this.e = str4;
                this.f = z;
                this.g = reeditData;
                this.h = str5;
                this.i = str6;
            }
        }
    }
}
