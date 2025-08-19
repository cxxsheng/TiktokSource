package com.ss.android.ugc.aweme.servicimpl.aicreation.lora;

import X.C0GSY;
import X.C0GSZ;
import X.C1111104Gc;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1404505Uy;
import X.C2268221DjV;
import X.C417470GIk;
import X.C418990GOg;
import X.C419990GSc;
import X.C676260QXt;
import X.C677850Qbc;
import X.InterfaceC428000Gjb;
import X.InterfaceC679930Qey;
import X.InterfaceC753170TZo;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS22S0200000_9;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationCreateProcessOptSettings;
import com.ss.android.ugc.aweme.aicreation.AICreationLoraEnterAlbumAction;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessOpt;
import com.ss.android.ugc.aweme.property.AICreationLoraUploadConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughDataForMob;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class AICreationLoraUploadResultActivity extends AmeSSActivity {
    public TextView a;
    public RecyclerView b;
    public RecyclerView c;
    public DuxButton d;
    public View e;
    public View f;
    public C0GSY g;
    public C0GSY h;
    public ShortVideoContext i;
    public String j;
    public Effect k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f12244m;
    public AICreationLoraBusinessParams n;
    public AICreationLoraMobParams o;
    public List<AICreationLoraImageCheckResult> p;
    public List<AICreationLoraImageCheckResult> q;
    public C417470GIk s;
    public InterfaceC679930Qey u;
    public Job v;
    public List<String> r = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12245t = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 131));

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ((InterfaceC428000Gjb) this.f12245t.getValue()).show();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.lor.AICreationLoraUploadResultActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_AICreationLoraUploadResultActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser1.aic.lor.AICreationLoraUploadResultActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_AICreationLoraUploadResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0014 A[PHI: r1
      0x0014: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v8 java.lang.String) binds: [B:11:0x0012, B:7:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getEnterFrom() {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams r0 = r2.n
            if (r0 == 0) goto Lc
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly r0 = r0.e
            if (r0 == 0) goto Lc
            java.lang.String r1 = r0.c
            if (r1 != 0) goto L14
        Lc:
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams r0 = r2.o
            if (r0 == 0) goto L45
            java.lang.String r1 = r0.b
            if (r1 == 0) goto L1b
        L14:
            int r0 = r1.hashCode()
            switch(r0) {
                case -1470459908: goto L39;
                case -562830579: goto L25;
                case -76884800: goto L30;
                case 354796537: goto L1c;
                default: goto L1b;
            }
        L1b:
            return r1
        L1c:
            java.lang.String r0 = "lora_ai_page"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L2d
            return r1
        L25:
            java.lang.String r0 = "personal_homepage"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1b
        L2d:
            java.lang.String r1 = "lora_ai_main_page"
            return r1
        L30:
            java.lang.String r0 = "inspiration_tab"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L42
            return r1
        L39:
            java.lang.String r0 = "aigc_create_edit_page"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L42
            return r1
        L42:
            java.lang.String r1 = "aigc_create_page"
            return r1
        L45:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity.getEnterFrom():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String str;
        String strLIZ;
        String strLJIIL;
        String str2;
        String str3;
        String str4;
        EditReportModel editReportModel;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C0GSY c0gsy = this.g;
        Integer numValueOf = null;
        if (c0gsy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c0gsy = null;
        }
        List<Pair<String, AICreationLoraImageCheckResult>> listLLLLIL = c0gsy.LLLLIL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLLLIL, 10));
        Iterator it = ((ArrayList) listLLLLIL).iterator();
        while (it.hasNext()) {
            arrayList.add(((Pair) it.next()).getFirst());
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        if (set.size() == 1) {
            str = (String) CollectionsKt___CollectionsKt.first(set);
        } else {
            str = "upload & shoot";
        }
        C0GSY c0gsy2 = this.g;
        if (c0gsy2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c0gsy2 = null;
        }
        int size = ((ArrayList) c0gsy2.LLLLIL()).size();
        ShortVideoContext shortVideoContext = this.i;
        if (shortVideoContext == null || (editReportModel = shortVideoContext.getEditReportModel()) == null || (strLIZ = editReportModel.getShootWay()) == null) {
            AICreationLoraBusinessParams aICreationLoraBusinessParams = this.n;
            if (aICreationLoraBusinessParams != null) {
                strLIZ = C418990GOg.LIZ(aICreationLoraBusinessParams);
            } else {
                strLIZ = null;
            }
        }
        String str5 = this.j;
        String str6 = this.l;
        AICreationLoraMobParams aICreationLoraMobParams = this.o;
        if (aICreationLoraMobParams == null || (strLJIIL = aICreationLoraMobParams.g) == null) {
            strLJIIL = AIGCMobUtils.LJIIL(this.n);
        }
        AICreationLoraMobParams aICreationLoraMobParams2 = this.o;
        if (aICreationLoraMobParams2 != null) {
            str2 = aICreationLoraMobParams2.c;
            str3 = aICreationLoraMobParams2.d;
            str4 = aICreationLoraMobParams2.e;
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        String enterFrom = getEnterFrom();
        AICreationLoraMobParams aICreationLoraMobParams3 = this.o;
        if (aICreationLoraMobParams3 != null) {
            numValueOf = Integer.valueOf(aICreationLoraMobParams3.h);
        }
        AIGCMobUtils.LJIL(strLIZ, str5, str6, size, str, strLJIIL, str2, str3, str4, enterFrom, numValueOf);
    }

    public final void Y3() {
        String str;
        String strLIZ;
        String strLJIIL;
        String str2;
        Integer numValueOf;
        EditReportModel editReportModel;
        C0GSY c0gsy = this.g;
        C0GSY c0gsy2 = null;
        if (c0gsy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c0gsy = null;
        }
        List<Pair<String, AICreationLoraImageCheckResult>> listLLLLIL = c0gsy.LLLLIL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLLLIL, 10));
        Iterator it = ((ArrayList) listLLLLIL).iterator();
        while (it.hasNext()) {
            arrayList.add(((Pair) it.next()).getFirst());
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        if (set.size() == 1) {
            str = (String) CollectionsKt___CollectionsKt.first(set);
        } else {
            str = "upload & shoot";
        }
        ShortVideoContext shortVideoContext = this.i;
        if (shortVideoContext == null || (editReportModel = shortVideoContext.getEditReportModel()) == null || (strLIZ = editReportModel.getShootWay()) == null) {
            AICreationLoraBusinessParams aICreationLoraBusinessParams = this.n;
            if (aICreationLoraBusinessParams != null) {
                strLIZ = C418990GOg.LIZ(aICreationLoraBusinessParams);
            } else {
                strLIZ = null;
            }
        }
        String str3 = this.j;
        String str4 = this.l;
        C0GSY c0gsy3 = this.g;
        if (c0gsy3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c0gsy3 = null;
        }
        int size = ((ArrayList) c0gsy3.LLLLIL()).size();
        AICreationLoraMobParams aICreationLoraMobParams = this.o;
        if (aICreationLoraMobParams == null || (strLJIIL = aICreationLoraMobParams.g) == null) {
            strLJIIL = AIGCMobUtils.LJIIL(this.n);
        }
        AICreationLoraMobParams aICreationLoraMobParams2 = this.o;
        if (aICreationLoraMobParams2 != null) {
            str2 = aICreationLoraMobParams2.e;
            numValueOf = Integer.valueOf(aICreationLoraMobParams2.h);
        } else {
            str2 = null;
            numValueOf = null;
        }
        AIGCMobUtils.LJJ(strLIZ, str3, numValueOf, str4, "plus_icon", str, strLJIIL, size, str2, getEnterFrom());
        C0GSY c0gsy4 = this.g;
        if (c0gsy4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c0gsy4 = null;
        }
        if (((ArrayList) c0gsy4.LLLLIL()).size() >= AICreationLoraUploadConfig.LIZ().LIZ()) {
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = getString(R.string.__res_0x7f1103dc, Integer.valueOf(AICreationLoraUploadConfig.LIZ().LIZ()));
            c677850Qbc.LIZ.LIZJ = new C676260QXt(48, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(this, c677850Qbc).show();
            return;
        }
        String str5 = this.j;
        Effect effect = this.k;
        ShortVideoContext shortVideoContext2 = this.i;
        String str6 = this.l;
        int iLIZ = AICreationLoraUploadConfig.LIZ().LIZ();
        C0GSY c0gsy5 = this.g;
        if (c0gsy5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c0gsy5 = null;
        }
        int size2 = iLIZ - ((ArrayList) c0gsy5.LLLLIL()).size();
        AICreationLoraBusinessParams aICreationLoraBusinessParams2 = this.n;
        AICreationLoraMobParams aICreationLoraMobParams3 = this.o;
        C0GSY c0gsy6 = this.g;
        if (c0gsy6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            c0gsy2 = c0gsy6;
        }
        List<Pair<String, AICreationLoraImageCheckResult>> listLLLLIL2 = c0gsy2.LLLLIL();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLLLIL2, 10));
        Iterator it2 = ((ArrayList) listLLLLIL2).iterator();
        while (it2.hasNext()) {
            arrayList2.add(((AICreationLoraImageCheckResult) ((Pair) it2.next()).getSecond()).d);
        }
        new AICreationLoraEnterAlbumAction(this, str5, effect, shortVideoContext2, str6, "lora_upload_page_direct", 1, size2, true, aICreationLoraBusinessParams2, aICreationLoraMobParams3, arrayList2, 10240).LIZ();
    }

    public final void a4() throws Resources.NotFoundException {
        RecyclerView recyclerView = null;
        if (AICreationCreateProcessOpt.LIZ()) {
            C0GSY c0gsy = this.g;
            if (c0gsy == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c0gsy = null;
            }
            if (((ArrayList) c0gsy.LLLLIL()).size() >= AICreationLoraUploadConfig.LIZ().LIZIZ()) {
                DuxButton duxButton = this.d;
                if (duxButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nextStepDuxButton");
                    duxButton = null;
                }
                duxButton.setText(R.string.__res_0x7f1103ba);
                DuxButton duxButton2 = this.d;
                if (duxButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nextStepDuxButton");
                    duxButton2 = null;
                }
                duxButton2.LIZ(R.style.__res_0x7f120379);
                DuxButton duxButton3 = this.d;
                if (duxButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nextStepDuxButton");
                    duxButton3 = null;
                }
                duxButton3.setEnabled(true);
            } else {
                int iLIZIZ = AICreationLoraUploadConfig.LIZ().LIZIZ();
                C0GSY c0gsy2 = this.g;
                if (c0gsy2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c0gsy2 = null;
                }
                int size = iLIZIZ - ((ArrayList) c0gsy2.LLLLIL()).size();
                DuxButton duxButton4 = this.d;
                if (duxButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nextStepDuxButton");
                    duxButton4 = null;
                }
                duxButton4.setText(getString(R.string.__res_0x7f110434, Integer.valueOf(size)));
                DuxButton duxButton5 = this.d;
                if (duxButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nextStepDuxButton");
                    duxButton5 = null;
                }
                duxButton5.LIZ(R.style.__res_0x7f120398);
                DuxButton duxButton6 = this.d;
                if (duxButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nextStepDuxButton");
                    duxButton6 = null;
                }
                duxButton6.setEnabled(false);
            }
            C0GSY c0gsy3 = this.h;
            if (c0gsy3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("invalidAdapter");
                c0gsy3 = null;
            }
            if (c0gsy3.getItemCount() > 0) {
                View view = this.f;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("invalidTipsView");
                    view = null;
                }
                view.setVisibility(0);
                RecyclerView recyclerView2 = this.c;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("invalidRecyclerView");
                } else {
                    recyclerView = recyclerView2;
                }
                recyclerView.setVisibility(0);
                return;
            }
            View view2 = this.f;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("invalidTipsView");
                view2 = null;
            }
            view2.setVisibility(8);
            RecyclerView recyclerView3 = this.c;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("invalidRecyclerView");
            } else {
                recyclerView = recyclerView3;
            }
            recyclerView.setVisibility(8);
            return;
        }
        C0GSY c0gsy4 = this.g;
        if (c0gsy4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c0gsy4 = null;
        }
        if (((ArrayList) c0gsy4.LLLLIL()).size() >= AICreationLoraUploadConfig.LIZ().LIZIZ()) {
            Intrinsics.throwUninitializedPropertyAccessException("nextStepTextView");
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("nextStepTextView");
        throw null;
    }

    public final void Z3(AICreationLoraImageCheckResult aICreationLoraImageCheckResult) throws Resources.NotFoundException {
        String str;
        String strLIZ;
        String strLJIIL;
        String str2;
        EditReportModel editReportModel;
        a4();
        this.r.remove(aICreationLoraImageCheckResult.d);
        C0GSY c0gsy = this.g;
        Integer numValueOf = null;
        if (c0gsy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c0gsy = null;
        }
        List<Pair<String, AICreationLoraImageCheckResult>> listLLLLIL = c0gsy.LLLLIL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLLLIL, 10));
        Iterator it = ((ArrayList) listLLLLIL).iterator();
        while (it.hasNext()) {
            arrayList.add(((Pair) it.next()).getFirst());
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        if (set.size() == 1) {
            str = (String) CollectionsKt___CollectionsKt.first(set);
        } else {
            str = "upload & shoot";
        }
        ShortVideoContext shortVideoContext = this.i;
        if (shortVideoContext == null || (editReportModel = shortVideoContext.getEditReportModel()) == null || (strLIZ = editReportModel.getShootWay()) == null) {
            AICreationLoraBusinessParams aICreationLoraBusinessParams = this.n;
            if (aICreationLoraBusinessParams != null) {
                strLIZ = C418990GOg.LIZ(aICreationLoraBusinessParams);
            } else {
                strLIZ = null;
            }
        }
        String str3 = this.j;
        String str4 = this.l;
        C0GSY c0gsy2 = this.g;
        if (c0gsy2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c0gsy2 = null;
        }
        int size = ((ArrayList) c0gsy2.LLLLIL()).size();
        AICreationLoraMobParams aICreationLoraMobParams = this.o;
        if (aICreationLoraMobParams == null || (strLJIIL = aICreationLoraMobParams.g) == null) {
            strLJIIL = AIGCMobUtils.LJIIL(this.n);
        }
        AICreationLoraMobParams aICreationLoraMobParams2 = this.o;
        if (aICreationLoraMobParams2 != null) {
            str2 = aICreationLoraMobParams2.e;
            numValueOf = Integer.valueOf(aICreationLoraMobParams2.h);
        } else {
            str2 = null;
        }
        AIGCMobUtils.LJJ(strLIZ, str3, numValueOf, str4, "delete", str, strLJIIL, size, str2, getEnterFrom());
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        Class<? extends Activity> mvChoosePhotoActivityClass;
        IActivityNameService iActivityNameServiceClassnameService;
        IActivityNameService iActivityNameServiceClassnameService2;
        AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly;
        String name = AICreationLoraUploadResultActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d02cb);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.white);
        immersionBarWith.navigationBarColor(R.color.white);
        immersionBarWith.fitsSystemWindows(true);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.autoNavigationBarDarkModeEnable(true);
        immersionBarWith.init();
        View viewFindViewById = findViewById(R.id._3ia_res_0x7f0abfa7);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.vij);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.l6l);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.c = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.yni);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.d = (DuxButton) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.l6k);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.f = viewFindViewById5;
        AICreationLoraBusinessParams aICreationLoraBusinessParams = this.n;
        Class<? extends Activity> aICreationLoraCameraActivity = null;
        if (aICreationLoraBusinessParams != null && (aICreationLoraCreatePortraitOnly = aICreationLoraBusinessParams.e) != null && aICreationLoraCreatePortraitOnly.d != null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextStepTextView");
            throw null;
        }
        View viewFindViewById6 = findViewById(R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.e = viewFindViewById6;
        DuxButton duxButton = this.d;
        if (duxButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextStepDuxButton");
            duxButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS22S0200000_9(duxButton, this, 13));
        View view = this.e;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backButton");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 978));
        SmartImageView smartImageView = (SmartImageView) findViewById(R.id._w_res_0x7f0a0617);
        SmartImageView smartImageView2 = (SmartImageView) findViewById(R.id._x_res_0x7f0a0618);
        SmartImageView smartImageView3 = (SmartImageView) findViewById(R.id._y_res_0x7f0a0619);
        SmartImageView smartImageView4 = (SmartImageView) findViewById(R.id._z_res_0x7f0a061a);
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadDescriptionTextView");
            textView = null;
        }
        C1111104Gc.LIZJ(textView, 13.0f);
        View viewFindViewById7 = findViewById(R.id._0_res_0x7f0a061b);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        C1111104Gc.LIZJ((TextView) viewFindViewById7, 13.0f);
        View viewFindViewById8 = findViewById(R.id._1_res_0x7f0a061c);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        C1111104Gc.LIZJ((TextView) viewFindViewById8, 13.0f);
        View viewFindViewById9 = findViewById(R.id._2_res_0x7f0a061d);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        C1111104Gc.LIZJ((TextView) viewFindViewById9, 13.0f);
        View viewFindViewById10 = findViewById(R.id._3_res_0x7f0a061e);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        C1111104Gc.LIZJ((TextView) viewFindViewById10, 13.0f);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(AICreationCreateProcessOptSettings.LIZ().LIZLLL().get(0));
        lightenImageRequestBuilderLoad.into(smartImageView);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        float f = 8;
        builderNewBuilder.cornersRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(AICreationCreateProcessOptSettings.LIZ().LIZLLL().get(1));
        lightenImageRequestBuilderLoad2.into(smartImageView2);
        CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
        builderNewBuilder2.cornersRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        lightenImageRequestBuilderLoad2.circle(builderNewBuilder2.build());
        lightenImageRequestBuilderLoad2.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(AICreationCreateProcessOptSettings.LIZ().LIZLLL().get(2));
        lightenImageRequestBuilderLoad3.into(smartImageView3);
        CircleOptions.Builder builderNewBuilder3 = CircleOptions.newBuilder();
        builderNewBuilder3.cornersRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        lightenImageRequestBuilderLoad3.circle(builderNewBuilder3.build());
        lightenImageRequestBuilderLoad3.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(AICreationCreateProcessOptSettings.LIZ().LIZLLL().get(3));
        lightenImageRequestBuilderLoad4.into(smartImageView4);
        CircleOptions.Builder builderNewBuilder4 = CircleOptions.newBuilder();
        builderNewBuilder4.cornersRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        lightenImageRequestBuilderLoad4.circle(builderNewBuilder4.build());
        lightenImageRequestBuilderLoad4.display();
        this.j = getIntent().getStringExtra("ai_creation_queue_sticker_id");
        this.k = (Effect) getIntent().getParcelableExtra("ai_creation_queue_effect");
        this.l = getIntent().getStringExtra("ai_creation_queue_tab_name");
        this.i = (ShortVideoContext) getIntent().getParcelableExtra("key_short_video_context");
        this.f12244m = getIntent().getStringExtra("content_source");
        this.n = (AICreationLoraBusinessParams) getIntent().getParcelableExtra("ai_creation_lora_business_params");
        this.o = (AICreationLoraMobParams) getIntent().getParcelableExtra("ai_creation_lora_mob_params");
        this.g = new C0GSY(this, new AICreationLoraUploadResultActivity$initData2$1(this), new AICreationLoraUploadResultActivity$initData2$2(this));
        this.h = new C0GSY(this, new AICreationLoraUploadResultActivity$initData2$3(this), new AICreationLoraUploadResultActivity$initData2$4(this));
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        C0GSY c0gsy = this.g;
        if (c0gsy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c0gsy = null;
        }
        recyclerView.setAdapter(c0gsy);
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new GridLayoutManager(this, 4));
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        float f2 = 13;
        recyclerView3.addItemDecoration(new C1404505Uy(4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setItemAnimator(null);
        RecyclerView recyclerView5 = this.c;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invalidRecyclerView");
            recyclerView5 = null;
        }
        C0GSY c0gsy2 = this.h;
        if (c0gsy2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invalidAdapter");
            c0gsy2 = null;
        }
        recyclerView5.setAdapter(c0gsy2);
        RecyclerView recyclerView6 = this.c;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invalidRecyclerView");
            recyclerView6 = null;
        }
        recyclerView6.setLayoutManager(new GridLayoutManager(this, 4));
        RecyclerView recyclerView7 = this.c;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invalidRecyclerView");
            recyclerView7 = null;
        }
        recyclerView7.addItemDecoration(new C1404505Uy(4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        List<AICreationLoraImageCheckResult> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("ai_creation_queue_check_result");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
        }
        this.p = parcelableArrayListExtra;
        if (Intrinsics.areEqual(this.f12244m, "shoot")) {
            List<AICreationLoraImageCheckResult> listEmptyList = this.p;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            Iterator<T> it = listEmptyList.iterator();
            while (it.hasNext()) {
                arrayList.add(TuplesKt.to("shoot", it.next()));
            }
            C0GSY c0gsy3 = this.g;
            if (c0gsy3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c0gsy3 = null;
            }
            c0gsy3.LLLLL(arrayList);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((AICreationLoraImageCheckResult) ((Pair) it2.next()).getSecond()).d);
            }
            this.r = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        } else if (Intrinsics.areEqual(this.f12244m, "upload")) {
            List<AICreationLoraImageCheckResult> listEmptyList2 = this.p;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList2, 10));
            Iterator<T> it3 = listEmptyList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(TuplesKt.to("upload", it3.next()));
            }
            C0GSY c0gsy4 = this.g;
            if (c0gsy4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c0gsy4 = null;
            }
            c0gsy4.LLLLL(arrayList3);
        }
        List<AICreationLoraImageCheckResult> parcelableArrayListExtra2 = getIntent().getParcelableArrayListExtra("ai_creation_queue_check_invalid_result");
        if (parcelableArrayListExtra2 == null) {
            parcelableArrayListExtra2 = CollectionsKt__CollectionsKt.emptyList();
        }
        this.q = parcelableArrayListExtra2;
        if (parcelableArrayListExtra2 == null) {
            parcelableArrayListExtra2 = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parcelableArrayListExtra2, 10));
        Iterator<T> it4 = parcelableArrayListExtra2.iterator();
        while (it4.hasNext()) {
            arrayList4.add(TuplesKt.to("invalid", it4.next()));
        }
        C0GSY c0gsy5 = this.h;
        if (c0gsy5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invalidAdapter");
            c0gsy5 = null;
        }
        c0gsy5.getClass();
        c0gsy5.f = 1;
        c0gsy5.g = 0;
        if (arrayList4.isEmpty()) {
            ((ArrayList) c0gsy5.c).clear();
            c0gsy5.notifyDataSetChanged();
        } else {
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it5 = arrayList4.iterator();
            while (it5.hasNext()) {
                Pair pair = (Pair) it5.next();
                AICreationLoraImageCheckResult aICreationLoraImageCheckResult = (AICreationLoraImageCheckResult) pair.getSecond();
                int i = c0gsy5.g;
                c0gsy5.g = i + 1;
                arrayList5.add(new C0GSZ(aICreationLoraImageCheckResult, i, (String) pair.getFirst(), 1));
            }
            List list = CollectionsKt___CollectionsKt.toList(c0gsy5.c);
            ((ArrayList) c0gsy5.c).clear();
            ((ArrayList) c0gsy5.c).addAll(arrayList5);
            DiffUtil.calculateDiff(new C419990GSc(list, arrayList5), false).dispatchUpdatesTo(c0gsy5);
        }
        AICreationLoraPreUpload aICreationLoraPreUpload = AICreationLoraPreUpload.LIZ;
        List<AICreationLoraImageCheckResult> list2 = this.p;
        aICreationLoraPreUpload.getClass();
        AICreationLoraPreUpload.LIZJ(list2);
        setOnActivityResultListener(CameraPositionSearchWaitTime.DEFAULT, new AmeSSActivity.IOnActivityResultListener() { // from class: X.0GSX
            @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
            public final void onActivityResult(int i2, int i3, Intent intent) throws Resources.NotFoundException {
                if (i2 == 200 && i3 == 201) {
                    List parcelableArrayListExtra3 = intent.getParcelableArrayListExtra("ai_creation_queue_check_result");
                    if (parcelableArrayListExtra3 == null) {
                        parcelableArrayListExtra3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C0GSY c0gsy6 = this.a.g;
                    C0GSY c0gsy7 = null;
                    if (c0gsy6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        c0gsy6 = null;
                    }
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parcelableArrayListExtra3, 10));
                    Iterator it6 = parcelableArrayListExtra3.iterator();
                    while (it6.hasNext()) {
                        arrayList6.add(TuplesKt.to("upload", it6.next()));
                    }
                    c0gsy6.getClass();
                    if (!arrayList6.isEmpty()) {
                        List<C0GSZ> list3 = c0gsy6.c;
                        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
                        Iterator it7 = arrayList6.iterator();
                        while (it7.hasNext()) {
                            Pair pair2 = (Pair) it7.next();
                            AICreationLoraImageCheckResult aICreationLoraImageCheckResult2 = (AICreationLoraImageCheckResult) pair2.getSecond();
                            int i4 = c0gsy6.g;
                            c0gsy6.g = i4 + 1;
                            arrayList7.add(new C0GSZ(aICreationLoraImageCheckResult2, i4, (String) pair2.getFirst(), 0));
                        }
                        ((ArrayList) list3).addAll(arrayList7);
                        c0gsy6.notifyItemRangeInserted(((ArrayList) c0gsy6.c).size(), arrayList6.size());
                    }
                    Iterable parcelableArrayListExtra4 = intent.getParcelableArrayListExtra("ai_creation_queue_check_invalid_result");
                    if (parcelableArrayListExtra4 == null) {
                        parcelableArrayListExtra4 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (AICreationCreateProcessOpt.LIZ()) {
                        C0GSY c0gsy8 = this.a.h;
                        if (c0gsy8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("invalidAdapter");
                        } else {
                            c0gsy7 = c0gsy8;
                        }
                        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parcelableArrayListExtra4, 10));
                        Iterator it8 = parcelableArrayListExtra4.iterator();
                        while (it8.hasNext()) {
                            arrayList8.add(TuplesKt.to("invalid", it8.next()));
                        }
                        c0gsy7.getClass();
                        if (!arrayList8.isEmpty()) {
                            List<C0GSZ> list4 = c0gsy7.c;
                            ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
                            Iterator it9 = arrayList8.iterator();
                            while (it9.hasNext()) {
                                Pair pair3 = (Pair) it9.next();
                                AICreationLoraImageCheckResult aICreationLoraImageCheckResult3 = (AICreationLoraImageCheckResult) pair3.getSecond();
                                int i5 = c0gsy7.g;
                                c0gsy7.g = i5 + 1;
                                arrayList9.add(new C0GSZ(aICreationLoraImageCheckResult3, i5, (String) pair3.getFirst(), 1));
                            }
                            ((ArrayList) list4).addAll(arrayList9);
                            c0gsy7.notifyItemRangeInserted(((ArrayList) c0gsy7.c).size(), arrayList8.size());
                        }
                    }
                    this.a.a4();
                    AICreationLoraPreUpload.LIZ.getClass();
                    AICreationLoraPreUpload.LIZJ(parcelableArrayListExtra3);
                }
            }
        });
        a4();
        Activity previousActivity = ActivityStack.getPreviousActivity(this);
        if (previousActivity != null) {
            IExternalService.Companion companion = IExternalService.Companion;
            IExternalService orNull = companion.getOrNull();
            if (orNull != null && (iActivityNameServiceClassnameService2 = orNull.classnameService()) != null) {
                mvChoosePhotoActivityClass = iActivityNameServiceClassnameService2.getMvChoosePhotoActivityClass();
            } else {
                mvChoosePhotoActivityClass = null;
            }
            IExternalService orNull2 = companion.getOrNull();
            if (orNull2 != null && (iActivityNameServiceClassnameService = orNull2.classnameService()) != null) {
                aICreationLoraCameraActivity = iActivityNameServiceClassnameService.getAICreationLoraCameraActivity();
            }
            if (Intrinsics.areEqual(previousActivity.getClass(), mvChoosePhotoActivityClass)) {
                previousActivity.finish();
            } else {
                if (!Intrinsics.areEqual(previousActivity.getClass(), aICreationLoraCameraActivity)) {
                    return;
                }
                previousActivity.finish();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AICreationLoraUploadResultActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void X3(String str, List list) {
        String enterFrom;
        Effect effect;
        List<String> music;
        String str2;
        Creation creation;
        String shootWay;
        String shootEnterFrom;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EditReportModel editReportModel3;
        String enterFrom2;
        EditReportModel editReportModel4;
        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
        InfiniComposer infiniComposer = new InfiniComposer();
        infiniComposer.pack(new ALambdaS91S1200000_9(str, (String) this, (AICreationLoraUploadResultActivity) list, (List<AICreationLoraImageCheckResult>) 15));
        ShortVideoContext shortVideoContext = this.i;
        String str3 = "";
        if (shortVideoContext == null || (editReportModel4 = shortVideoContext.getEditReportModel()) == null || (enterFrom = editReportModel4.getEnterFrom()) == null) {
            enterFrom = "";
        }
        infiniComposer.setEnterFrom(enterFrom);
        ShortVideoContext shortVideoContext2 = this.i;
        String str4 = null;
        if ((shortVideoContext2 != null && (str2 = shortVideoContext2.d) != null) || ((effect = this.k) != null && (music = effect.getMusic()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music)) != null)) {
            infiniComposer.audio(new ALambdaS60S1000000_9(str2, 21));
        } else {
            infiniComposer.audio(AFLambdaS362S0000000_9.get$arr$(229));
        }
        CreationData creationData = new CreationData();
        EditReportModel editReportModel5 = new EditReportModel();
        ShortVideoContext shortVideoContext3 = this.i;
        if (shortVideoContext3 != null) {
            creation = shortVideoContext3.U6;
        } else {
            creation = null;
        }
        creationData.setCreation(creation);
        ShortVideoContext shortVideoContext4 = this.i;
        if (shortVideoContext4 != null && (editReportModel3 = shortVideoContext4.getEditReportModel()) != null && (enterFrom2 = editReportModel3.getEnterFrom()) != null) {
            str3 = enterFrom2;
        }
        editReportModel5.setEnterFrom(str3);
        ShortVideoContext shortVideoContext5 = this.i;
        if (shortVideoContext5 != null && (editReportModel2 = shortVideoContext5.getEditReportModel()) != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        editReportModel5.setShootWay(shootWay);
        ShortVideoContext shortVideoContext6 = this.i;
        if (shortVideoContext6 != null && (editReportModel = shortVideoContext6.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        editReportModel5.setShootEnterFrom(shootEnterFrom);
        editReportModel5.setEnterMethod("create_portrait_lora");
        editReportModel5.setContentSource("upload");
        creationData.setEditReportModel(editReportModel5);
        EditContextModel editContextModel = new EditContextModel();
        ShortVideoContext shortVideoContext7 = this.i;
        if (shortVideoContext7 != null) {
            str4 = shortVideoContext7.F;
        }
        editContextModel.setCreationId(str4);
        this.f12244m = "upload";
        creationData.setEditContextModel(editContextModel);
        creationData.setPassThroughData(new InfiniPassThroughData(null, null, null, null, null, null, "", 0, null, null, null, 0, 0, "", null, null, false, 12345, new InfiniPassThroughDataForMob("", ""), "", "", Boolean.FALSE, 0, null, null, false, false, 0L, "", null, null));
        interfaceC753170TZoLJJIIJ.LIZIZ(this, infiniComposer, creationData);
    }
}
