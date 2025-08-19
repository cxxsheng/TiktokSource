package com.ss.android.ugc.aweme.tools.imagetemplate.templatelist;

import X.C0U52;
import X.C0U5G;
import X.C0U5M;
import X.C0U5N;
import X.C0U5O;
import X.C680150QfK;
import X.C680170QfM;
import X.C745480T5z;
import X.C770790U5i;
import X.C770840U5n;
import X.InterfaceC680210QfQ;
import Y.AConsumerS105S0100000_18;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.api.TemplatePanelApi;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class TemplateListViewModel implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final ImageTemplateParams b;
    public final C680150QfK c;
    public Disposable d;
    public Disposable e;
    public Disposable f;
    public C0U5N g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public static boolean LJ() {
        if (C0U5M.LJ != -1 && C0U5M.LIZLLL != null) {
            return true;
        }
        return false;
    }

    public final C0U5O LIZJ() {
        return (C0U5O) this.c.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TemplateListViewModel.class, "mTemplateListApi", "getMTemplateListApi()Lcom/ss/android/ugc/aweme/imgtemplate/TemplateListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    public final C0U52 LIZ(C0U5G t1) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Long lLJFF = t1.LJFF();
        Integer numLIZ = t1.LIZ();
        String strLJIIJ = t1.LJIIJ();
        Long lLJIIIIZZ = t1.LJIIIIZZ();
        String strLJIIL = t1.LJIIL();
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        String strLIZJ = t1.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        Integer numLJIILIIL = t1.LJIILIIL();
        Integer numLJ = t1.LJ();
        String strLJII = t1.LJII();
        if (strLJII == null) {
            strLJII = "";
        }
        String strLJIIJJI = t1.LJIIJJI();
        if (strLJIIJJI == null) {
            strLJIIJJI = "";
        }
        C770790U5i c770790U5iLIZIZ = t1.LIZIZ();
        if (c770790U5iLIZIZ == null) {
            c770790U5iLIZIZ = null;
        }
        String strLIZLLL = t1.LIZLLL();
        C770840U5n c770840U5nLJI = t1.LJI();
        Integer numLJIIIZ = t1.LJIIIZ();
        if (numLJIIIZ != null) {
            iIntValue = numLJIIIZ.intValue();
        } else {
            iIntValue = -1;
        }
        return new C0U52(lLJFF, numLIZ, strLJIIJ, 1, lLJIIIIZZ, strLJIIL, strLIZJ, numLJIILIIL, numLJ, strLJII, strLJIIJJI, c770790U5iLIZIZ, null, strLIZLLL, c770840U5nLJI, null, Integer.valueOf(iIntValue));
    }

    public final void LIZLLL(String categoryIds) {
        Intrinsics.checkNotNullParameter(categoryIds, "categoryIds");
        C0U5N c0u5n = new C0U5N();
        Lazy lazy = TemplatePanelApi.LIZ;
        ImageTemplateScene scene = this.b.getScene();
        String strNLEImage_getMaxVersion = NLEImageSwigJNI.NLEImage_getMaxVersion();
        Intrinsics.checkNotNullExpressionValue(strNLEImage_getMaxVersion, "getMaxVersion(...)");
        this.e = TemplatePanelApi.LJI(scene, strNLEImage_getMaxVersion, categoryIds).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, c0u5n, 119), 45), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 434), 45));
    }

    public TemplateListViewModel(ObjectContainer diContainer, ImageTemplateParams activityParams) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        this.a = diContainer;
        this.b = activityParams;
        this.c = C680170QfM.LIZ(diContainer, C0U5O.class);
    }

    public final void LIZIZ(boolean z, ImageTemplateScene imageTemplateScene) {
        try {
            C0U5N c0u5n = this.g;
            if (c0u5n != null) {
                Intrinsics.checkNotNull(c0u5n);
                C745480T5z.LIZIZ(c0u5n.LIZ(), z);
                if (z) {
                    MobHelper mobHelper = MobHelper.LIZ;
                    C0U5N c0u5n2 = this.g;
                    Intrinsics.checkNotNull(c0u5n2);
                    mobHelper.LJJIIJ(c0u5n2.LIZ(), imageTemplateScene);
                }
            }
            this.g = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ima1.tem3.tem26", "endlo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
