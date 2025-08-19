package com.ss.android.ugc.aweme.sticker.grey;

import O.O;
import X.AnonymousClass0155;
import X.C0GU1;
import X.C0RBT;
import X.C0RPM;
import X.C0RRB;
import X.C0T61;
import X.C1G59;
import X.C2274291DtI;
import X.C413780G4f;
import X.C418520GMl;
import X.C533890Kq0;
import X.C567970M9g;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import X.InterfaceC697230RGk;
import X.InterfaceC701290RWa;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS286S0100000_16;
import android.os.Handler;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.sticker.grey.RecordStickerGreyCoreComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class RecordStickerGreyCoreComponent<API> extends LogicComponent<API> implements InterfaceC383470Ety, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C0RPM Companion;
    public static final List<Object> MSG_ALLOW_INTERFACE_LIST;
    public static final List<Integer> MSG_BLOCK_ID_LIST;
    public static final List<String> MSG_BLOCK_INTERFACE_LIST;
    public final ReadOnlyProperty cameraApiComponent$delegate;
    public boolean cameraIsOpen;
    public Effect curGrayEffect;
    public String curGrayEffectId;
    public final ObjectContainer diContainer;
    public final CompositeDisposable disposable;
    public final Lazy effectPlatform$delegate;
    public long grayStickerRunTime;
    public final Lazy handler$delegate;
    public final ReadOnlyProperty shortVideoContext$delegate;
    public final ReadOnlyProperty stickerCoreApiComponent$delegate;

    public abstract boolean enableApplyEffect();

    public abstract boolean enableTryApplyGrayEffect();

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.diContainer;
    }

    private final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.cameraApiComponent$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final C0GU1 getEffectPlatform() {
        return (C0GU1) this.effectPlatform$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC697230RGk getStickerCoreApiComponent() {
        return (InterfaceC697230RGk) this.stickerCoreApiComponent$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final boolean onWifiStatus() {
        return NetUtils.LIZLLL(C2274291DtI.LJFF(this));
    }

    public final Handler getHandler() {
        return (Handler) this.handler$delegate.getValue();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.shortVideoContext$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public void onDestroy() {
        super.onDestroy();
        this.disposable.clear();
    }

    private final boolean canApplyGrayEffect() {
        if (onWifiStatus() && enableApplyEffect() && this.cameraIsOpen) {
            return true;
        }
        return false;
    }

    public final void tryFetchGrayEffectIds() {
        if (!onWifiStatus()) {
            return;
        }
        C413780G4f.LIZIZ(getEffectPlatform(), "xnlhd", "dj", 0, 0, 0, "", new IFetchCategoryEffectListener(this) { // from class: X.0RR9
            public final /* synthetic */ RecordStickerGreyCoreComponent<API> LIZ;

            {
                this.LIZ = this;
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryFetchGrayEffectIds onFail: ");
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                sb.append(msg);
                C1G59.LJII(c418520GMl, "CQCQCQ", StringBuilderCache.release(sb));
                try {
                    TerminalMonitor.monitorStatusRate("fetch_gray_sticker_id", 1, new JSONObject());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.gre1.RecordStickerGreyCoreComponent$tryFetchGrayEffectIds$1", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) {
                List<Effect> effects;
                String effectId;
                CategoryEffectModel categoryEffects;
                List<Effect> effects2;
                Effect effect;
                CategoryEffectModel categoryEffects2;
                CategoryPageModel categoryPageModel2 = categoryPageModel;
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryFetchGrayEffectIds onSuccess: ");
                Effect effect2 = null;
                if (categoryPageModel2 != null && (categoryEffects2 = categoryPageModel2.getCategoryEffects()) != null) {
                    effects = categoryEffects2.getEffects();
                } else {
                    effects = null;
                }
                sb.append(effects);
                C1G59.LIZLLL(c418520GMl, "CQCQCQ", StringBuilderCache.release(sb));
                if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null && (effects2 = categoryEffects.getEffects()) != null && (effect = (Effect) CollectionsKt___CollectionsKt.getOrNull(effects2, 0)) != null) {
                    this.LIZ.downloadGrayEffect(effect.getEffectId());
                    effect2 = effect;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (effect2 == null || (effectId = effect2.getEffectId()) == null) {
                        effectId = "";
                    }
                    jSONObject.put("sticker_id", effectId);
                    TerminalMonitor.monitorStatusRate("fetch_gray_sticker_id", 0, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.gre1.RecordStickerGreyCoreComponent$tryFetchGrayEffectIds$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    public final void tryMobForGrayStickerFromClient() {
        if (this.grayStickerRunTime > 0) {
            CreativeMonitorExperiment.LJII("gray_sticker_run_info", new ALambdaS900S0100000_16(this, 826));
            this.grayStickerRunTime = 0L;
        }
    }

    public final void tryRestGrayEffect() {
        if (!canApplyGrayEffect()) {
            return;
        }
        getHandler().post(new Runnable(this) { // from class: X.0RRA
            public CallbackRunnable _d_p;
            public final /* synthetic */ RecordStickerGreyCoreComponent<API> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C0RBT c0rbtDe;
                Effect effectLIZ;
                C0RBT c0rbtDe2;
                InterfaceC697230RGk stickerCoreApiComponent = this.a.getStickerCoreApiComponent();
                if (stickerCoreApiComponent != null && (c0rbtDe = stickerCoreApiComponent.De()) != null && (effectLIZ = c0rbtDe.LIZ()) != null) {
                    RecordStickerGreyCoreComponent<API> recordStickerGreyCoreComponent = this.a;
                    if (recordStickerGreyCoreComponent.graySticker(effectLIZ) && Intrinsics.areEqual(effectLIZ.getEffectId(), recordStickerGreyCoreComponent.curGrayEffectId) && recordStickerGreyCoreComponent.curGrayEffectId.length() > 0) {
                        recordStickerGreyCoreComponent.mobStickerTry(effectLIZ, true);
                        IFoundationAVService iFoundationAVServiceLIZ = AVServiceImpl.LIZ();
                        if (iFoundationAVServiceLIZ != null) {
                            iFoundationAVServiceLIZ.setLastStickerId(effectLIZ.getEffectId(), effectLIZ.getResourceId(), 19);
                            iFoundationAVServiceLIZ.setLastSticker(effectLIZ);
                        }
                        InterfaceC697230RGk stickerCoreApiComponent2 = recordStickerGreyCoreComponent.getStickerCoreApiComponent();
                        if (stickerCoreApiComponent2 != null && (c0rbtDe2 = stickerCoreApiComponent2.De()) != null) {
                            c0rbtDe2.LIZJ(effectLIZ, false);
                        }
                        recordStickerGreyCoreComponent.grayStickerRunTime = System.currentTimeMillis();
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tryRestGrayEffect ");
                        sb.append(effectLIZ.getName());
                        sb.append(' ');
                        sb.append(effectLIZ.getEffectId());
                        C1G59.LIZLLL(c418520GMl, "CQCQCQ", StringBuilderCache.release(sb));
                    }
                }
            }
        });
    }

    private final boolean canTryApplyGrayEffect() {
        Effect effect = this.curGrayEffect;
        if (effect == null) {
            return false;
        }
        String effectId = effect.getEffectId();
        int iLIZLLL = AnonymousClass0155.LIZ().LIZLLL();
        Keva keva = C0RRB.LIZ;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (C0RRB.LIZ.getInt(effectId, 0) >= iLIZLLL) {
            return false;
        }
        String effectId2 = effect.getEffectId();
        Intrinsics.checkNotNullParameter(effectId2, "effectId");
        if (StringsKt__StringsKt.contains((CharSequence) AnonymousClass0155.LIZ().LIZ(), (CharSequence) effectId2, true) || !enableTryApplyGrayEffect()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        Observable<Pair<Effect, C533890Kq0>> observableJ5;
        Disposable disposableSubscribe;
        C694510R5y c694510R5yUh;
        super.onCreate();
        getCameraApiComponent().CN().observe(this, new AObjectS286S0100000_16(this, 381));
        InterfaceC697230RGk stickerCoreApiComponent = getStickerCoreApiComponent();
        if (stickerCoreApiComponent != null && (c694510R5yUh = stickerCoreApiComponent.uh()) != null) {
            c694510R5yUh.observe(this, new AObjectS286S0100000_16(this, 382));
        }
        InterfaceC697230RGk stickerCoreApiComponent2 = getStickerCoreApiComponent();
        if (stickerCoreApiComponent2 != null && (observableJ5 = stickerCoreApiComponent2.J5()) != null && (disposableSubscribe = observableJ5.subscribe(new AConsumerS103S0100000_16(this, 51), C567970M9g.LIZ)) != null) {
            this.disposable.add(disposableSubscribe);
        }
        if (getDiContainer().LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(getDiContainer(), InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 825));
        }
        getCameraApiComponent().oS0().observe(this, new AObjectS286S0100000_16(this, 384));
        getCameraApiComponent().O21().observe(this, new AObjectS286S0100000_16(this, 385));
    }

    public final void tryApplyGrayEffect() {
        Effect effect;
        C0RBT c0rbtDe;
        C0RBT c0rbtDe2;
        InterfaceC697230RGk stickerCoreApiComponent = getStickerCoreApiComponent();
        if ((stickerCoreApiComponent != null && (c0rbtDe2 = stickerCoreApiComponent.De()) != null && c0rbtDe2.LIZ() != null) || !canApplyGrayEffect() || (effect = this.curGrayEffect) == null || !getEffectPlatform().LJIJJ(effect)) {
            return;
        }
        getShortVideoContext().y4.add(effect.getEffectId());
        mobStickerTry(effect, false);
        InterfaceC697230RGk stickerCoreApiComponent2 = getStickerCoreApiComponent();
        if (stickerCoreApiComponent2 != null && (c0rbtDe = stickerCoreApiComponent2.De()) != null) {
            c0rbtDe.LIZJ(effect, false);
        }
        IFoundationAVService iFoundationAVServiceLIZ = AVServiceImpl.LIZ();
        if (iFoundationAVServiceLIZ != null) {
            iFoundationAVServiceLIZ.setLastStickerId(effect.getEffectId(), effect.getResourceId(), 19);
            iFoundationAVServiceLIZ.setLastSticker(effect);
        }
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryApplyGrayEffect");
        sb.append(effect.getName());
        sb.append(' ');
        sb.append(effect.getEffectId());
        C1G59.LIZLLL(c418520GMl, "CQCQCQ", StringBuilderCache.release(sb));
        String effectId = effect.getEffectId();
        Keva keva = C0RRB.LIZ;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Keva keva2 = C0RRB.LIZ;
        keva2.storeInt(effectId, keva2.getInt(effectId, 0) + 1);
        this.grayStickerRunTime = System.currentTimeMillis();
        this.curGrayEffectId = effect.getEffectId();
        this.curGrayEffect = null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0RPM] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordStickerGreyCoreComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordStickerGreyCoreComponent.class, "stickerCoreApiComponent", "getStickerCoreApiComponent()Lcom/bytedance/creativex/recorder/sticker/api/StickerCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordStickerGreyCoreComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.0RPM
        };
        MSG_BLOCK_ID_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{80, 8192, 71, 62, 30, 31, 45, 48, 72, 52, 32, 33, 69, 60, 61, Integer.valueOf(MessageConstant.MessageType.MESSAGE_P2P), 49});
        MSG_BLOCK_INTERFACE_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"matchID", "POKERNearby", "POKERChange", "GUITAR", "POKER", "clientToast", "NICK", "privacy", "trackservice"});
        MSG_ALLOW_INTERFACE_LIST = CollectionsKt__CollectionsKt.listOf("requestServerMessage", "download", "downloadModel", "cookie", 20481);
    }

    @JvmStatic
    public static final void register(InterfaceC701290RWa mapping) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        mapping.LIZ(Boolean.TYPE, "support_extract_frame");
    }

    public boolean graySticker(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return getShortVideoContext().y4.contains(effect.getEffectId());
    }

    public final void tryMobForGrayStickerFromEffect(String str) {
        try {
            CreativeMonitorExperiment.LJII("gray_sticker_run_info", new ALambdaS141S1100000_16(str, (String) this, 43));
            this.grayStickerRunTime = 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.gre1.rec108", "trmfogra2stifef", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void trySendMessageToApplyGrayEffect(int i) {
        if (canTryApplyGrayEffect()) {
            getHandler().sendMessageDelayed(getHandler().obtainMessage(152), i * 1000);
        }
    }

    public final void downloadGrayEffect(String str) {
        if (str.length() != 0) {
            int iLIZLLL = AnonymousClass0155.LIZ().LIZLLL();
            Keva keva = C0RRB.LIZ;
            if (C0RRB.LIZ.getInt(str, 0) < iLIZLLL && !StringsKt__StringsKt.contains((CharSequence) AnonymousClass0155.LIZ().LIZ(), (CharSequence) str, true) && onWifiStatus()) {
                getEffectPlatform().LJIIJJI(str, null, new IFetchEffectListener(this) { // from class: X.0RR8
                    public final /* synthetic */ RecordStickerGreyCoreComponent<API> LIZ;

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    {
                        this.LIZ = this;
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        String name;
                        String effectId;
                        Effect effect2 = effect;
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchEffect onSuccess: ");
                        if (effect2 != null) {
                            name = effect2.getName();
                        } else {
                            name = null;
                        }
                        sb.append(name);
                        C1G59.LIZLLL(c418520GMl, "CQCQCQ", StringBuilderCache.release(sb));
                        if (effect2 != null) {
                            RecordStickerGreyCoreComponent<API> recordStickerGreyCoreComponent = this.LIZ;
                            recordStickerGreyCoreComponent.curGrayEffect = effect2;
                            recordStickerGreyCoreComponent.trySendMessageToApplyGrayEffect(2);
                        }
                        RecordStickerGreyCoreComponent<API> recordStickerGreyCoreComponent2 = this.LIZ;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            Effect effect3 = recordStickerGreyCoreComponent2.curGrayEffect;
                            if (effect3 == null || (effectId = effect3.getEffectId()) == null) {
                                effectId = "";
                            }
                            jSONObject.put("sticker_id", effectId);
                            TerminalMonitor.monitorStatusRate("fetch_gray_sticker", 0, jSONObject);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.gre1.RecordStickerGreyCoreComponent$downloadGrayEffect$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        C1G59.LJII(C418520GMl.LIZIZ, "CQCQCQ", O.C("fetchEffect onFail: ", e.getMsg()));
                        try {
                            TerminalMonitor.monitorStatusRate("fetch_gray_sticker", 1, new JSONObject());
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.gre1.RecordStickerGreyCoreComponent$downloadGrayEffect$1", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
            }
        }
    }

    public RecordStickerGreyCoreComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.diContainer = diContainer;
        this.cameraApiComponent$delegate = C680170QfM.LIZ(getDiContainer(), InterfaceC687550QrG.class);
        final ObjectContainer diContainer2 = getDiContainer();
        this.stickerCoreApiComponent$delegate = new ReadOnlyProperty<Object, InterfaceC697230RGk>() { // from class: X.0Qfe
            public InterfaceC697230RGk a;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11 */
            /* JADX WARN: Type inference failed for: r0v12 */
            /* JADX WARN: Type inference failed for: r0v7, types: [X.0RGk] */
            @Override // kotlin.properties.ReadOnlyProperty
            public final InterfaceC697230RGk getValue(Object thisRef, KProperty property) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                InterfaceC697230RGk interfaceC697230RGk = this.a;
                if (interfaceC697230RGk == null) {
                    Object objLJII = diContainer2.LJII(null, InterfaceC419010GOi.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                    InterfaceC383470Ety interfaceC383470EtyB41 = ((InterfaceC419010GOi) objLJII).B41(InterfaceC697230RGk.class);
                    ?? r0 = interfaceC383470EtyB41;
                    if (interfaceC383470EtyB41 == null) {
                        InterfaceC383470Ety interfaceC383470Ety = (InterfaceC383470Ety) diContainer2.LJIILIIL(null, InterfaceC697230RGk.class);
                        r0 = interfaceC383470Ety;
                        if (interfaceC383470Ety == null) {
                            return null;
                        }
                    }
                    this.a = r0;
                    return r0;
                }
                return interfaceC697230RGk;
            }
        };
        this.shortVideoContext$delegate = C680170QfM.LIZ(getDiContainer(), ShortVideoContext.class);
        this.disposable = new CompositeDisposable();
        this.curGrayEffectId = "";
        this.effectPlatform$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(606));
        this.handler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((RecordStickerGreyCoreComponent) this, 823));
    }

    public final void mobStickerTry(Effect effect, boolean z) {
        CreativeMonitorExperiment.LJFF("prop_try", C0T61.LIZIZ(getShortVideoContext()), new ALambdaS44S0210000_16((RecordStickerGreyCoreComponent) this, effect, (Effect) z, true));
    }

    public static /* synthetic */ void trySendMessageToApplyGrayEffect$default(RecordStickerGreyCoreComponent recordStickerGreyCoreComponent, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                i = 1;
            }
            recordStickerGreyCoreComponent.trySendMessageToApplyGrayEffect(i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trySendMessageToApplyGrayEffect");
    }
}
