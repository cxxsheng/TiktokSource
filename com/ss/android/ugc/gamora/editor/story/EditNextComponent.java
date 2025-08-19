package com.ss.android.ugc.gamora.editor.story;

import X.AbstractC2274651Dts;
import X.C0L9S;
import X.C0S3S;
import X.C0TAR;
import X.C0TJM;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C420420GTt;
import X.C430240GnD;
import X.C430840GoB;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C715840Rvn;
import X.C763150Tpu;
import X.InterfaceC383470Ety;
import X.InterfaceC497690JWy;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC716480Rwp;
import X.InterfaceC719860S5l;
import X.InterfaceC746600TAh;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.IPageCallback;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.story.EditNextComponent;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class EditNextComponent extends LogicComponent<InterfaceC716480Rwp> implements InterfaceC716480Rwp, InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13878m;
    public final ObjectContainer a;
    public final EditNextComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public InterfaceC679930Qey l;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final VideoPublishEditModel s0() {
        return (VideoPublishEditModel) this.c.getValue(this, f13878m[0]);
    }

    public final InterfaceC716300RwX t0() {
        return (InterfaceC716300RwX) this.d.getValue(this, f13878m[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditNextComponent.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditNextComponent.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditNextComponent.class, "storyTTLComponent", "getStoryTTLComponent()Lcom/ss/android/ugc/gamora/editor/story/IStoryTTLComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EditNextComponent.class, "editPageEventConsumeComponent", "getEditPageEventConsumeComponent()Lcom/ss/android/ugc/aweme/eventhook/EditPageEventConsumeComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        f13878m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void u0(String str) {
        C2274291DtI.LJ(this);
        if (C2274291DtI.LJ(this).isFinishing()) {
            return;
        }
        if (this.l == null) {
            Activity activityLJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = str;
            this.l = CreativeStyleProgressFactory.LIZ(activityLJ, 1220, creativeStyleProgressBuilder);
        }
        InterfaceC679930Qey interfaceC679930Qey = this.l;
        Intrinsics.checkNotNull(interfaceC679930Qey);
        if (!interfaceC679930Qey.isShowing()) {
            InterfaceC679930Qey interfaceC679930Qey2 = this.l;
            if (interfaceC679930Qey2 != null) {
                interfaceC679930Qey2.show();
            }
            InterfaceC679930Qey interfaceC679930Qey3 = this.l;
            if (interfaceC679930Qey3 != null) {
                interfaceC679930Qey3.show();
            }
        }
    }

    public EditNextComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0TJM.class);
        this.f = C680170QfM.LIZIZ(diContainer, C715840Rvn.class);
        this.g = GamoraAlsExtKt.LIZIZ(this, C0S3S.class);
        this.h = GamoraAlsExtKt.LIZ(this, InterfaceC719860S5l.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1029));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(911));
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS309S0000000_12.get$arr$(550));
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC716480Rwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void we0(java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.story.EditNextComponent.we0(java.lang.String, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC716480Rwp
    public final void lz0(long j, String str, final boolean z) {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        T t3 = 0;
        if (ChargeContentModelExtKt.isPaidToWatchEnabled(s0().getPublishModel().getChargeInfo())) {
            s0().getPublishModel().setChargeInfo(null);
        }
        if (s0().hasLegalChapter()) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), R.string.__res_0x7f111198, (Map) null, 2, (Object) null));
            return;
        }
        try {
            VideoPublishEditModel videoPublishEditModelS0 = s0();
            if (videoPublishEditModelS0 != null) {
                videoPublishEditModelS0.isSendToMultiUser = false;
            }
            VideoPublishEditModel videoPublishEditModelS02 = s0();
            if (videoPublishEditModelS02 != null) {
                videoPublishEditModelS02.setEditPageIMShare(false);
            }
            ((InterfaceC719860S5l) this.h.getValue()).WR();
            AVPerformance.a.start("tool_performance_click_to_publish", "start");
            Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
            C0L9S.LIZ().LJ(new ALambdaS849S0100000_18(this, 957));
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            C420420GTt c420420GTt = new C420420GTt(zIsLogin);
            if (zIsLogin) {
                t2 = 0;
            } else {
                C430840GoB c430840GoB = new C430840GoB();
                c430840GoB.LIZ.putString("shoot_way", s0().getEditReportModel().getShootWay());
                c430840GoB.LIZ.putString("content_source", VideoEditPageMobHelper.LJII(s0()));
                c430840GoB.LIZ.putString("content_type", VideoEditPageMobHelper.LJIIIIZZ(s0()));
                CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(C2274291DtI.LJ(this), "video_edit_page", "quick_publish", c430840GoB.LIZ)), new ALambdaS848S0100000_17(this, 1028));
                t2 = Unit.INSTANCE;
            }
            c420420GTt.LIZJ = t2;
            if (zIsLogin) {
                final long jLJJJJZI = VideoPublishEditModelExt.LJJJJZI(s0(), 1, 0, j);
                C0TAR c0tarPublishService = C763150Tpu.LIZIZ.publishService();
                if (c0tarPublishService != null) {
                    c0tarPublishService.LJ(s0(), new InterfaceC746600TAh() { // from class: X.0TJL
                        @Override // X.InterfaceC746600TAh
                        public final void start() {
                            EditNextComponent editNextComponent = this.LIZ;
                            C0TJM c0tjm = (C0TJM) editNextComponent.e.getValue(editNextComponent, EditNextComponent.f13878m[2]);
                            if (c0tjm != null) {
                                c0tjm.vA();
                            }
                            C2268221DjV.LIZ().getPublishService().LJ(this.LIZ.s0(), this.LIZ.t0().Ll().getValue());
                            AVPerformance.a.step("tool_performance_click_to_publish", "prepareGoPublish");
                        }

                        @Override // X.InterfaceC746600TAh
                        public final boolean LIZIZ() {
                            Bundle extras;
                            Intent intent;
                            Bundle extras2;
                            Bundle bundle;
                            IPageCallback iPageCallback;
                            Intent intent2 = C2274291DtI.LJ(this.LIZ).getIntent();
                            if (intent2 != null && (extras = intent2.getExtras()) != null && extras.containsKey("extra_story_publish_hook_binder") && (intent = C2274291DtI.LJ(this.LIZ).getIntent()) != null && (extras2 = intent.getExtras()) != null && (bundle = extras2.getBundle("extra_story_publish_hook_binder")) != null) {
                                EditNextComponent editNextComponent = this.LIZ;
                                editNextComponent.u0(C2274291DtI.LJ(editNextComponent).getString(R.string.__res_0x7f110f62));
                                final IBinder binder = bundle.getBinder("social_express");
                                if (binder != null) {
                                    C428370GkC.LIZIZ(this);
                                    IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("com.ss.android.ugc.aweme.familiar.interfaces.IPageCallback");
                                    if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IPageCallback)) {
                                        iPageCallback = (IPageCallback) iInterfaceQueryLocalInterface;
                                    } else {
                                        iPageCallback = new IPageCallback(binder) { // from class: X.0Tpw
                                            public final IBinder a;

                                            @Override // android.os.IInterface
                                            public final IBinder asBinder() {
                                                return this.a;
                                            }

                                            {
                                                this.a = binder;
                                            }

                                            @Override // com.ss.android.ugc.aweme.familiar.IPageCallback
                                            public final void LJJLIIIJJIZ(Intent intent3) {
                                                Parcel parcelObtain = Parcel.obtain();
                                                Parcel parcelObtain2 = Parcel.obtain();
                                                try {
                                                    parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.familiar.interfaces.IPageCallback");
                                                    if (intent3 == null) {
                                                        parcelObtain.writeInt(0);
                                                    } else {
                                                        parcelObtain.writeInt(1);
                                                        intent3.writeToParcel(parcelObtain, 0);
                                                    }
                                                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                                                    parcelObtain2.readException();
                                                } finally {
                                                    parcelObtain2.recycle();
                                                    parcelObtain.recycle();
                                                }
                                            }
                                        };
                                    }
                                    iPageCallback.LJJLIIIJJIZ(new Intent());
                                }
                                return true;
                            }
                            this.LIZ.s0().isAvatarStory();
                            return false;
                        }

                        @Override // X.InterfaceC746600TAh
                        public final void LIZ() {
                            ((InterfaceC1080070e6U) this.LIZ.j.getValue()).LIZ(this.LIZ.s0(), false);
                            if (this.LIZ.s0().isAvatarStory() && !this.LIZ.s0().fromDraft()) {
                                EditNextComponent editNextComponent = this.LIZ;
                                editNextComponent.u0(C2274291DtI.LJ(editNextComponent).getString(R.string.__res_0x7f110840));
                                EditNextComponent editNextComponent2 = this.LIZ;
                                C715840Rvn c715840Rvn = (C715840Rvn) editNextComponent2.f.getValue(editNextComponent2, EditNextComponent.f13878m[3]);
                                if (c715840Rvn != null) {
                                    c715840Rvn.Yw0(new C715920Rvv(this.LIZ.s0()));
                                }
                            } else if (this.LIZ.s0().isSignatureStory() && !this.LIZ.s0().fromDraft()) {
                                this.LIZ.u0(null);
                                EditNextComponent editNextComponent3 = this.LIZ;
                                C715840Rvn c715840Rvn2 = (C715840Rvn) editNextComponent3.f.getValue(editNextComponent3, EditNextComponent.f13878m[3]);
                                if (c715840Rvn2 != null) {
                                    c715840Rvn2.Yw0(new C715880Rvr(this.LIZ.s0()));
                                }
                            } else {
                                VideoPublishEditModelExt.LJJJJZI(this.LIZ.s0(), 2, 0, jLJJJJZI);
                                this.LIZ.t0().lk1();
                                if (!z && (this.LIZ.t0() instanceof InterfaceC716300RwX)) {
                                    InterfaceC716300RwX interfaceC716300RwXT0 = this.LIZ.t0();
                                    if ((interfaceC716300RwXT0 instanceof InterfaceC716300RwX) && interfaceC716300RwXT0 != null) {
                                        interfaceC716300RwXT0.Vt0();
                                    }
                                } else {
                                    this.LIZ.t0().c11();
                                }
                                AVPerformance.a.step("tool_performance_click_to_publish", "shortCutPublish");
                            }
                            C0TDG.LIZ();
                        }
                    });
                }
                t3 = Unit.INSTANCE;
            }
            c420420GTt.LIZIZ = t3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.sto2.edi58", "quipub", "java/lang/Throwable", ProfileManager.VERSION);
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StoryEditBottomBarScene >>> onQuickPublishAction error : ");
            sb.append(th.getMessage());
            C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
        }
    }
}
