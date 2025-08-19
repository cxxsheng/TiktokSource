package com.ss.android.ugc.aweme.ecommerce.im.choosemedia;

import X.AbstractC567390M7a;
import X.C0LRM;
import X.C0MAG;
import X.C0MB1;
import X.C0QNU;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C546910LQg;
import X.C546980LQn;
import X.C568050M9o;
import X.InterfaceC546900LQf;
import X.InterfaceC567600M7v;
import X.InterfaceC568000M9j;
import X.InterfaceC568410MAy;
import X.InterfaceC568420MAz;
import Y.AConsumerS100S0100000_13;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creativex.mediaimport.preview.internal.main.MaterialAndPreviewCombiner;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryFactory;
import com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceImChooseMediaMobHelper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.vivo.push.BuildConfig;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS114S0110000_50;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS189S1100000_13;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ECommerceIMMediaChooseActivity extends AppCompatActivity {
    public static final /* synthetic */ int b = 0;
    public boolean a;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        setResult(0);
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.bottom_out);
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eco1.i.cho2.ECommerceIMMediaChooseActivity", "com_ss_android_ugc_aweme_ecommerce_im_choosemedia_ECommerceIMMediaChooseActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.eco1.i.cho2.ECommerceIMMediaChooseActivity", "com_ss_android_ugc_aweme_ecommerce_im_choosemedia_ECommerceIMMediaChooseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MaterialSelectView materialSelectView;
        String name = ECommerceIMMediaChooseActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C0QNU.LIZIZ();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00f2);
        boolean booleanExtra = getIntent().getBooleanExtra("key.pick.image.only", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("key.pick.use.upload.original.new.ui", false);
        DefaultMaterialRepositoryFactory defaultMaterialRepositoryFactory = new DefaultMaterialRepositoryFactory(this);
        if (booleanExtra) {
            defaultMaterialRepositoryFactory.LJIJI = AFLambdaS310S0000000_13.get$arr$(86);
        }
        defaultMaterialRepositoryFactory.LJIILJJIL = new AbstractC567390M7a() { // from class: X.1FaS
            @Override // X.C0M9I
            public final void LIZIZ(boolean z, MediaType mediaType, C567770M8m range, int i) {
                Intrinsics.checkNotNullParameter(mediaType, "mediaType");
                Intrinsics.checkNotNullParameter(range, "range");
                if (z) {
                    MediaQueryBusinessManager.LIZIZ.getClass();
                    C677870Qbe.LIZ().LIZJ(9, mediaType.ordinal());
                }
            }
        };
        defaultMaterialRepositoryFactory.LJFF = new InterfaceC567600M7v<InterfaceC568000M9j>() { // from class: X.0MAw
            @Override // X.InterfaceC567600M7v
            public final boolean LIZ(InterfaceC568000M9j interfaceC568000M9j) {
                InterfaceC568000M9j data = interfaceC568000M9j;
                Intrinsics.checkNotNullParameter(data, "data");
                if ((data instanceof IMediaItem) && C019L.LIZ() && !new File(C568020M9l.LIZ((IMediaItem) data)).exists()) {
                    return !FileUtils.LIZJ(data.getPath());
                }
                return false;
            }
        };
        final C568050M9o c568050M9o = new C568050M9o(this, defaultMaterialRepositoryFactory.LIZ(), AFLambdaS367S0000000_13.get$arr$(60), null, null, BuildConfig.VERSION_CODE);
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAz = c568050M9o.LJI;
        if (interfaceC568420MAz != null) {
            interfaceC568420MAz.Y31().subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS893S0100000_9(this, 153), 24));
            final int intExtra = getIntent().getIntExtra("key.max.choose.count", 9);
            int intExtra2 = getIntent().getIntExtra("key.max.album.duration.seconds", 60);
            final String stringExtra = getIntent().getStringExtra("key.choose.media.monitor.scene");
            if (stringExtra == null) {
                stringExtra = "unknown";
            }
            interfaceC568420MAz.kl(new C0LRM(new ALambdaS189S1100000_13(stringExtra, this, 1)));
            C546980LQn c546980LQn = new C546980LQn(intExtra, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity$addValidators$maxCountPreAndPostValidator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    String string = this.this$0.getString(R.string.__res_0x7f1156d6);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(intExtra)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    CreativeStyleToastFactory.LIZJ(this.this$0, str);
                    ECommerceImChooseMediaMobHelper.LIZ(stringExtra, str);
                    return Unit.INSTANCE;
                }
            });
            interfaceC568420MAz.kl(c546980LQn);
            interfaceC568420MAz.Tu(c546980LQn);
            final long j = intExtra2 * 1000;
            interfaceC568420MAz.kl(new InterfaceC546900LQf<InterfaceC568000M9j>(this, stringExtra, j) { // from class: X.0Lrc
                public final Activity a;
                public final long b;
                public final long c;
                public final String d;

                @Override // X.InterfaceC546900LQf
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.InterfaceC546900LQf
                public final void LIZJ() {
                }

                @Override // X.InterfaceC546900LQf
                public final boolean LIZLLL() {
                    return true;
                }

                {
                    Intrinsics.checkNotNullParameter(this, "activity");
                    Intrinsics.checkNotNullParameter(stringExtra, "chooseScene");
                    this.a = this;
                    this.b = 0L;
                    this.c = j;
                    this.d = stringExtra;
                }

                @Override // X.InterfaceC546900LQf
                public final Object LJ(InterfaceC568000M9j interfaceC568000M9j, List<? extends InterfaceC568000M9j> list, List<? extends InterfaceC568000M9j> list2, List<? extends InterfaceC568000M9j> list3, boolean z, Continuation continuation) {
                    InterfaceC568000M9j interfaceC568000M9j2 = interfaceC568000M9j;
                    boolean z2 = true;
                    if (C0M9E.LIZLLL(interfaceC568000M9j2)) {
                        Activity activity = this.a;
                        long j2 = this.b;
                        if (interfaceC568000M9j2.getDuration() <= j2) {
                            if (z) {
                                long j3 = j2 / 1000;
                                UIUtils.displayToast(activity, activity.getString(R.string.__res_0x7f11b560, Long.valueOf(j3)));
                                String string = activity.getString(R.string.__res_0x7f11b560, Long.valueOf(j3));
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                ECommerceImChooseMediaMobHelper.LIZ(this.d, string);
                            }
                        } else {
                            if (interfaceC568000M9j2.getDuration() > this.c) {
                                if (z) {
                                    String string2 = activity.getString(R.string.__res_0x7f1129ab);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    String str = String.format(string2, Arrays.copyOf(new Object[]{Long.valueOf(this.c / 1000)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                    UIUtils.displayToast(activity, str);
                                    ECommerceImChooseMediaMobHelper.LIZ(this.d, str);
                                }
                            }
                            return Boxing.boxBoolean(z2);
                        }
                        z2 = false;
                        return Boxing.boxBoolean(z2);
                    }
                    return Boxing.boxBoolean(true);
                }
            });
            interfaceC568420MAz.wV(new C546910LQg(new ALambdaS138S1100000_13(this, stringExtra, 8)));
        }
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(c568050M9o, 241));
        final ViewGroup viewGroup = (ViewGroup) findViewById(R.id.qnc);
        if (booleanExtra2) {
            Intrinsics.checkNotNull(viewGroup);
            final ALambdaS114S0110000_50 aLambdaS114S0110000_50 = new ALambdaS114S0110000_50(booleanExtra, this, 2);
            final ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this, 136);
            materialSelectView = new MaterialSelectView(viewGroup, this, c568050M9o, aLambdaS114S0110000_50, aLambdaS897S0100000_13) { // from class: X.1FVt
                public final ViewGroup LJJI;
                public final LifecycleOwner LJJIFFI;
                public final InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> LJJII;
                public final Function1<Boolean, Unit> LJJIII;

                @Override // com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView
                public final C1FU5<InterfaceC568000M9j> LJIIIZ(ViewGroup content) throws Resources.NotFoundException {
                    InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ;
                    Intrinsics.checkNotNullParameter(content, "content");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.xqo);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    LifecycleOwner lifecycleOwner = this.LJJIFFI;
                    InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t = this.LJJII;
                    InterfaceC568440MBb<C0M99> interfaceC568440MBbLJ = null;
                    if (interfaceC568100M9t != null) {
                        interfaceC568420MAzLIZ = interfaceC568100M9t.LIZ();
                    } else {
                        interfaceC568420MAzLIZ = null;
                    }
                    InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t2 = this.LJJII;
                    if (interfaceC568100M9t2 != null) {
                        interfaceC568440MBbLJ = interfaceC568100M9t2.LJ();
                    }
                    boolean zLIZIZ = this.LIZLLL.LJIILJJIL.LIZIZ();
                    C2312211FVw c2312211FVw = this.LIZLLL.LJIILJJIL;
                    String string = c2312211FVw.LJ;
                    if (string == null) {
                        string = this.LJJI.getContext().getResources().getString(c2312211FVw.LIZ());
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    C2219481Bn5 c2219481Bn5 = new C2219481Bn5(viewGroup2, lifecycleOwner, interfaceC568420MAzLIZ, interfaceC568440MBbLJ, zLIZIZ, string, this.LJJIII);
                    c2219481Bn5.LJ();
                    return c2219481Bn5;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewGroup, this, c568050M9o, aLambdaS114S0110000_50);
                    Intrinsics.checkNotNullParameter(viewGroup, "root");
                    Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                    this.LJJI = viewGroup;
                    this.LJJIFFI = this;
                    this.LJJII = c568050M9o;
                    this.LJJIII = aLambdaS897S0100000_13;
                }
            };
        } else {
            Intrinsics.checkNotNull(viewGroup);
            materialSelectView = new MaterialSelectView(viewGroup, this, c568050M9o, new ALambdaS114S0110000_50(booleanExtra, this, 3));
        }
        MaterialAndPreviewCombiner materialAndPreviewCombiner = new MaterialAndPreviewCombiner(new ALambdaS844S0100000_13(materialSelectView, 239), new ALambdaS844S0100000_13(c568050M9o, ReportExperiment.MASK_REPORT), new ALambdaS287S0300000_13((FrameLayout) findViewById(R.id.uho), (FrameLayout) this, (ECommerceIMMediaChooseActivity) lazy, (Lazy<? extends C0MAG<InterfaceC568000M9j>>) 6), new C0MB1().LIZ(this));
        InterfaceC568410MAy interfaceC568410MAy = c568050M9o.LJ;
        if (interfaceC568410MAy != null) {
            interfaceC568410MAy.hg1();
        }
        materialAndPreviewCombiner.LIZ();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECommerceIMMediaChooseActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
