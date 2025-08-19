package com.ss.android.ugc.aweme.tools.imagetemplate;

import X.C0S7R;
import X.C0SD9;
import X.C0U52;
import X.C0U5N;
import X.C0U5O;
import X.C0UC2;
import X.C0UC3;
import X.C0UC4;
import X.C0UC5;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C680160QfL;
import X.C680170QfM;
import X.C719870S5m;
import X.InterfaceC383470Ety;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC719890S5o;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import android.app.Dialog;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateActivityResult;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.EditDataHolder;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.TemplateData;
import com.ss.android.ugc.aweme.tools.imagetemplate.davinci.DavinciAPI;
import com.ss.android.ugc.aweme.tools.imagetemplate.errors.DataOutputError;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS32S0200100_18;
import kotlin.jvm.internal.ALambdaS4S0400100_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class SimpleImageTemplateComponent extends LogicComponent<InterfaceC719890S5o> implements InterfaceC719890S5o, InterfaceC680210QfQ, CoroutineScope {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final /* synthetic */ CoroutineScope a;
    public final ObjectContainer b;
    public final ImageTemplateParams c;
    public final C0UC2 d;
    public Job e;
    public final C0UC4 f;
    public final Lazy g;
    public final Lazy h;
    public InterfaceC679930Qey i;
    public String j;
    public final Lazy k;
    public TemplateData l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13122m;
    public final C680160QfL n;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC719890S5o
    public final boolean HD0() {
        if (this.l != null) {
            return true;
        }
        return false;
    }

    public final void t0() {
        InterfaceC679930Qey interfaceC679930Qey = this.i;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        this.i = null;
    }

    public final ResourceManager u0() {
        return (ResourceManager) this.k.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SimpleImageTemplateComponent.class, "templateListApi", "getTemplateListApi()Lcom/ss/android/ugc/aweme/imgtemplate/TemplateListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        o = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC719890S5o
    public final void cz0() {
        C0U5O c0u5o = (C0U5O) this.n.getValue(this, o[0]);
        if (c0u5o != null) {
            c0u5o.T31();
        }
        this.l = null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.f.LIZ();
        t0();
        s0("ON_DESTROY");
        CoroutineScopeKt.cancel$default(this, "ON_DESTROY", null, 2, null);
    }

    @Override // X.InterfaceC719890S5o
    public final boolean yJ() {
        if (this.c.getPrevEditDataPath() != null && this.c.getImgTemplateId() != null && this.c.getMediaId() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC719890S5o
    public final void We() {
        C2268221DjV.LIZ().LJJIJIIJI();
        CreativeImageTemplateService.LIZ.LJIIJ(this.c, null);
        C0U5O c0u5o = (C0U5O) this.n.getValue(this, o[0]);
        if (c0u5o != null) {
            c0u5o.show();
        }
    }

    @Override // X.InterfaceC719890S5o
    public final boolean rg0() {
        String templateId;
        boolean zEquals;
        TemplateData templateData = this.l;
        if (templateData != null) {
            templateId = templateData.getTemplateId();
        } else {
            templateId = null;
        }
        if (TextUtils.isEmpty(null)) {
            zEquals = TextUtils.isEmpty(templateId);
        } else if (TextUtils.isEmpty(templateId)) {
            zEquals = TextUtils.isEmpty(null);
        } else {
            zEquals = TextUtils.equals(null, templateId);
        }
        if (!zEquals) {
            return true;
        }
        C0SD9 c0sd9Invoke = this.d.LIZJ().invoke();
        if (c0sd9Invoke == null || !c0sd9Invoke.LJIIIIZZ()) {
            return false;
        }
        if (TextUtils.isEmpty(this.j) && this.l == null) {
            return false;
        }
        return !TextUtils.equals(c0sd9Invoke.save(), this.j);
    }

    @Override // X.InterfaceC719890S5o
    public final void n20(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.c.setOriginImgPath(path);
    }

    public final void s0(String str) {
        Job job = this.e;
        if (job != null) {
            JobKt__JobKt.cancel$default(job, str, null, 2, null);
        }
        ((ConcurrentHashSet) this.h.getValue()).clear();
        this.e = null;
    }

    @Override // X.InterfaceC719890S5o
    public final void f7(final Function1<? super Boolean, Unit> doResoteStickers) {
        Intrinsics.checkNotNullParameter(doResoteStickers, "doResoteStickers");
        if (this.c.getPrevEditDataPath() != null && this.c.getImgTemplateId() != null && this.c.getMediaId() != null) {
            String prevEditDataPath = this.c.getPrevEditDataPath();
            Intrinsics.checkNotNull(prevEditDataPath);
            String imgTemplateId = this.c.getImgTemplateId();
            Intrinsics.checkNotNull(imgTemplateId);
            String mediaId = this.c.getMediaId();
            Intrinsics.checkNotNull(mediaId);
            EditDataHolder editDataHolder = new EditDataHolder(prevEditDataPath, new TemplateData(imgTemplateId, mediaId), this.c.getOriginImgPath());
            final long jCurrentTimeMillis = System.currentTimeMillis();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new SimpleImageTemplateComponent$restoreTemplate$1(this, editDataHolder, new C0UC5() { // from class: X.0UBs
                @Override // X.C0UC5
                public final void LIZ(boolean z) {
                    doResoteStickers.invoke(Boolean.valueOf(z));
                }

                @Override // X.C0UC5
                public final void LIZIZ(boolean z) {
                    SimpleImageTemplateComponent simpleImageTemplateComponent = this.LIZ;
                    long j = jCurrentTimeMillis;
                    if (!z) {
                        simpleImageTemplateComponent.getClass();
                        C719870S5m c719870S5m = C719870S5m.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("restore ImageTemplate failed, time cost = ");
                        sb.append(System.currentTimeMillis() - j);
                        sb.append("ms");
                        c719870S5m.LJIIJ(StringBuilderCache.release(sb));
                        CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(simpleImageTemplateComponent), C739390Ssg.LIZJ(R.string.__res_0x7f114dcc));
                        return;
                    }
                    simpleImageTemplateComponent.d.LJ();
                    C719870S5m c719870S5m2 = C719870S5m.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("restore ImageTemplate success, time cost = ");
                    sb2.append(System.currentTimeMillis() - j);
                    sb2.append("ms");
                    c719870S5m2.LJIIJ(StringBuilderCache.release(sb2));
                }
            }, null), 3, null);
            return;
        }
        doResoteStickers.invoke(Boolean.TRUE);
    }

    @Override // X.InterfaceC719890S5o
    public final boolean L10(boolean z) {
        t0();
        if (!z && this.l == null) {
            return true;
        }
        C0SD9 c0sd9Invoke = this.d.LIZJ().invoke();
        if (c0sd9Invoke != null && c0sd9Invoke.LJIIIIZZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String originImgPath = this.c.getOriginImgPath();
            ImageTemplateUtils.LIZ.getClass();
            Pair pairLJIIIIZZ = ImageTemplateUtils.LJIIIIZZ(originImgPath);
            if (pairLJIIIIZZ == null) {
                C719870S5m.LIZJ.LJ("obtainImageSize failed.");
                return false;
            }
            this.l = null;
            C0U5O c0u5o = (C0U5O) this.n.getValue(this, o[0]);
            if (c0u5o != null) {
                c0u5o.T31();
            }
            boolean zLJIILLIIL = c0sd9Invoke.LJIILLIIL(((Number) pairLJIIIIZZ.getFirst()).intValue(), ((Number) pairLJIIIIZZ.getSecond()).intValue(), originImgPath);
            this.d.LJ();
            C719870S5m c719870S5m = C719870S5m.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clear ImageTemplate cost = ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append("ms.");
            c719870S5m.LJIIJ(StringBuilderCache.release(sb));
            if (!zLJIILLIIL) {
                c719870S5m.LJ("clear ImageTemplate data failed, due to openImage failed.");
            }
            return zLJIILLIIL;
        }
        C719870S5m.LIZJ.LJ("clear ImageTemplate data failed, due to imageEditor is not usable.");
        return false;
    }

    @Override // X.InterfaceC719890S5o
    public final void X81(Function1<? super ImageTemplateActivityResult.ChangeTemplate, Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        this.f.LIZ();
        TemplateData templateData = this.l;
        if (templateData != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final C0SD9 c0sd9Invoke = this.d.LIZJ().invoke();
            if (c0sd9Invoke != null) {
                c0sd9Invoke.LJJII(1920, 1920);
            }
            ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
            Activity activityLJ = C2274291DtI.LJ(this);
            ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 391);
            imageTemplateUtils.getClass();
            Dialog dialogLJIIJJI = ImageTemplateUtils.LJIIJJI(activityLJ, aLambdaS849S0100000_18);
            this.f.LIZ = Single.create(new SingleOnSubscribe() { // from class: X.0UBr
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<C0UBN> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.LIZ.d.LIZLLL();
                    C0SD9 c0sd9 = c0sd9Invoke;
                    if (c0sd9 != null) {
                        c0sd9.LJIIJ(true);
                    }
                    ImageTemplateUtils imageTemplateUtils2 = ImageTemplateUtils.LIZ;
                    ImageTemplateParams imageTemplateParams = this.LIZ.c;
                    imageTemplateUtils2.getClass();
                    C0UBN c0ubnLJ = ImageTemplateUtils.LJ(imageTemplateParams);
                    if (c0ubnLJ != null) {
                        C0SD9 c0sd9Invoke2 = this.LIZ.d.LIZJ().invoke();
                        if (c0sd9Invoke2 != null && c0sd9Invoke2.LJIIIIZZ() && c0sd9Invoke2.LJJJIL(c0ubnLJ.LIZ) == 0) {
                            ALambdaS849S0100000_18 aLambdaS849S0100000_182 = new ALambdaS849S0100000_18(c0ubnLJ, 390);
                            String strSave = c0sd9Invoke2.save();
                            if (strSave == null) {
                                aLambdaS849S0100000_182.invoke();
                            } else {
                                try {
                                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(c0ubnLJ.LIZIZ)));
                                    Throwable th = null;
                                    try {
                                        bufferedWriter.write(strSave);
                                        CloseableKt.closeFinally(bufferedWriter, null);
                                        it.onSuccess(c0ubnLJ);
                                        return;
                                    } finally {
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.sim17", "outd", "java/lang/Exception", ProfileManager.VERSION);
                                    C719870S5m.LIZJ.LJ(e.getMessage());
                                    aLambdaS849S0100000_182.invoke();
                                }
                            }
                        }
                    }
                    it.onError(new DataOutputError());
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS4S0400100_18(this, (SimpleImageTemplateComponent) dialogLJIIJJI, (Dialog) onFinish, (Function1<? super ImageTemplateActivityResult.ChangeTemplate, Unit>) templateData, (TemplateData) jCurrentTimeMillis, 0L), 44), new AConsumerS105S0100000_18((Function1) new ALambdaS32S0200100_18(this, dialogLJIIJJI, jCurrentTimeMillis, 4), 44));
            return;
        }
        onFinish.invoke(null);
    }

    public SimpleImageTemplateComponent(ObjectContainer diContainer, ImageTemplateParams templateParams, C0UC2 editCallBack) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(templateParams, "templateParams");
        Intrinsics.checkNotNullParameter(editCallBack, "editCallBack");
        this.a = CoroutineScopeKt.plus(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate());
        this.b = diContainer;
        this.c = templateParams;
        this.d = editCallBack;
        this.f = new C0UC4();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 339));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        DavinciAPI.LIZ.LJFF();
        this.j = "";
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 389));
        this.f13122m = true;
        this.n = C680170QfM.LIZIZ(diContainer, C0U5O.class);
    }

    @Override // X.InterfaceC719890S5o
    public final void QB0(final C0U52 template, String imgUri, final C0S7R c0s7r) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(imgUri, "imgUri");
        final C0U5N c0u5n = new C0U5N();
        ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[templateComponent:applyTemplate] reach apply template cost:");
        long j = c0u5n.LIZ;
        imageTemplateUtils.getClass();
        sb.append(j - ImageTemplateUtils.LIZIZ.LIZ);
        ImageTemplateUtils.LJI(StringBuilderCache.release(sb));
        t0();
        s0("cancel on apply another template");
        ALambdaS543S0200000_18 aLambdaS543S0200000_18 = new ALambdaS543S0200000_18(c0s7r, this, 38);
        Activity activityLJ = C2274291DtI.LJ(this);
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ.LIZJ = "加载中";
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS40S0100000_2(aLambdaS543S0200000_18, 4221);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLJ, 1108, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        this.i = interfaceC679930QeyLIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[templateComponent:showProgressDialog] showProgressDialog cost:");
        sb2.append(c0u5n.LIZ());
        ImageTemplateUtils.LJI(StringBuilderCache.release(sb2));
        this.e = BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SimpleImageTemplateComponent$realApplyTemplateOpti$1(template, this, imgUri, new C0UC3<Boolean>() { // from class: X.0UBm
            @Override // X.C0UC3
            public final void onComplete(Boolean bool) {
                TemplateListCallback.TemplateResult templateResult;
                boolean zBooleanValue = bool.booleanValue();
                final SimpleImageTemplateComponent simpleImageTemplateComponent = this.LIZ;
                String strValueOf = String.valueOf(template.LIZLLL());
                C0U5N c0u5n2 = c0u5n;
                C0S7R c0s7r2 = c0s7r;
                simpleImageTemplateComponent.getClass();
                ImageTemplateUtils imageTemplateUtils2 = ImageTemplateUtils.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[templateComponent:realApplyTemplate] on complete total cost ");
                sb3.append(c0u5n2.LIZ());
                String strRelease = StringBuilderCache.release(sb3);
                imageTemplateUtils2.getClass();
                ImageTemplateUtils.LJI(strRelease);
                simpleImageTemplateComponent.t0();
                C745480T5z.LIZ(c0u5n2.LIZ(), zBooleanValue);
                if (simpleImageTemplateComponent.f13122m) {
                    MobHelper.LJJIII(c0u5n2.LIZ(), strValueOf, simpleImageTemplateComponent.c.getScene());
                } else {
                    MobHelper.LJJIIJZLJL(c0u5n2.LIZ(), strValueOf, simpleImageTemplateComponent.c.getScene());
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[templateComponent:realApplyTemplate] on complete mob cost ");
                sb4.append(c0u5n2.LIZ());
                ImageTemplateUtils.LJI(StringBuilderCache.release(sb4));
                if (zBooleanValue && C0U5P.LIZ.getBoolean("key_should_layer_notice_show", true)) {
                    TimonTransmit.android_view_View_postDelayed(simpleImageTemplateComponent.d.getContainer().invoke(), new Runnable() { // from class: X.0UBn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Activity activityLJ2 = C2274291DtI.LJ(simpleImageTemplateComponent);
                            ImageTemplateUtils.LIZ.getClass();
                            C0U5P.LIZ.storeBoolean("key_should_layer_notice_show", false);
                            CreativeStyleToastFactory.LIZJ(activityLJ2, "点击文字或图片可进行编辑");
                        }
                    }, 1000L);
                }
                if (c0s7r2 != null) {
                    if (zBooleanValue) {
                        templateResult = TemplateListCallback.TemplateResult.SUCCESS;
                    } else {
                        templateResult = TemplateListCallback.TemplateResult.FAILED;
                    }
                    c0s7r2.LIZ(templateResult);
                }
                simpleImageTemplateComponent.f13122m = false;
            }
        }, null), 2, null);
    }
}
