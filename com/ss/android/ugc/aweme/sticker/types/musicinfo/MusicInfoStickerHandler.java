package com.ss.android.ugc.aweme.sticker.types.musicinfo;

import X.C02FY;
import X.C0ROB;
import X.C0RQ2;
import X.C1DW7;
import X.C1DW8;
import X.C1DW9;
import X.C501360Jed;
import X.C692300Qyv;
import X.C699860RQn;
import X.C700330RSi;
import X.C705340Rer;
import X.InterfaceC690560Qw7;
import X.InterfaceC692890Qzs;
import Y.AObjectS284S0100000_13;
import Y.AObjectS356S0200000_48;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes44.dex */
public final class MusicInfoStickerHandler extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public static final C1DW7 s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12856t;
    public static final Set<String> u;
    public final FragmentActivity b;
    public final ObjectContainer c;
    public final InterfaceC692890Qzs d;
    public Gson e;
    public final ICaptureSessionProtoService f;
    public final C1DW9 g;
    public Effect h;
    public volatile AVMusic i;
    public volatile int j;
    public Deferred<C1DW8> k;
    public Job l;

    /* renamed from: m, reason: collision with root package name */
    public Job f12857m;
    public final Lazy n;
    public final AObjectS356S0200000_48 o;
    public final AObjectS284S0100000_13 p;
    public final Flow<Pair<Duration, Duration>> q;
    public final Flow<Pair<Duration, Duration>> r;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final LifecycleOwner LJIIIZ() {
        return (LifecycleOwner) this.n.getValue();
    }

    public static GsonBuilder LJIIIIZZ() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.serializeNulls();
        gsonBuilder.registerTypeAdapter(new TypeToken<Double>() { // from class: X.14d2
        }.getType(), new JsonSerializer() { // from class: com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler$gsonBuilder$2
            @Override // com.google.gson.JsonSerializer
            public final JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
                Double d = (Double) obj;
                Intrinsics.checkNotNull(d);
                return new JsonPrimitive((Number) new BigDecimal(String.valueOf(d.doubleValue())));
            }
        });
        return gsonBuilder;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        LJIIIZ().getLifecycle().removeObserver(this);
        Job job = this.l;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.l = null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1DW7] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(MusicInfoStickerHandler.class, "musicInfoConfig", "getMusicInfoConfig()Lcom/ss/android/ugc/aweme/sticker/types/musicinfo/MusicInfoStickerHandler$Companion$MusicInfoConfig;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        f12856t = new KProperty[]{mutablePropertyReference1Impl};
        s = new Object() { // from class: X.1DW7
        };
        u = SetsKt__SetsKt.setOf((Object[]) new String[]{"music_cover", "music_singer", "lyrics", "music_name", "music_id", "music_duration", "music_timestamp", "system_timestamp", "play_range_length", "play_range_location"});
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.h = null;
        setValue(this, f12856t[0], null);
        Job job = this.l;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.l = null;
        this.d.oj0().LIZ(this.o);
        this.d.Wv().LIZ(this.p);
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return C699860RQn.LIZIZ(session.LIZ, "music_info", false);
    }

    public final Job LJIIJ(double d) {
        return BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(LJIIIZ()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)), null, new MusicInfoStickerHandler$provideSendMessageJob$1(this, d, null), 2, null);
    }

    public final void LJIIJJI(final C1DW8 c1dw8) {
        final int i;
        Object obj;
        if (this.h != null) {
            IEffectController effectController = this.f.getEffectController();
            Gson gson = this.e;
            final int i2 = 0;
            final int i3 = 1;
            if (getValue(this, f12856t[0]) == null) {
                i = 0;
            } else {
                i = 1;
            }
            if (c1dw8 == null) {
                final C1DW8 c1dw82 = null;
                obj = new Object(i2, i, c1dw82) { // from class: X.1BcI
                    public static final /* synthetic */ int LJ = 0;

                    @SerializedName("status")
                    public final int LIZ;

                    @SerializedName("info_type")
                    public final int LIZIZ;

                    @SerializedName("body")
                    public final C1DW8 LIZJ;

                    @SerializedName("interface")
                    public final String LIZLLL = "MusicInfo";

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (!(obj2 instanceof C2212791BcI)) {
                            return false;
                        }
                        C2212791BcI c2212791BcI = (C2212791BcI) obj2;
                        return this.LIZ == c2212791BcI.LIZ && this.LIZIZ == c2212791BcI.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2212791BcI.LIZJ);
                    }

                    public final int hashCode() {
                        int i4 = ((this.LIZ * 31) + this.LIZIZ) * 31;
                        C1DW8 c1dw83 = this.LIZJ;
                        return i4 + (c1dw83 == null ? 0 : c1dw83.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MusicInfoEffectCallback(status=");
                        sb.append(this.LIZ);
                        sb.append(", infoType=");
                        sb.append(this.LIZIZ);
                        sb.append(", body=");
                        sb.append(this.LIZJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = i2;
                        this.LIZIZ = i;
                        this.LIZJ = c1dw82;
                    }
                };
            } else {
                obj = new Object(i3, i, c1dw8) { // from class: X.1BcI
                    public static final /* synthetic */ int LJ = 0;

                    @SerializedName("status")
                    public final int LIZ;

                    @SerializedName("info_type")
                    public final int LIZIZ;

                    @SerializedName("body")
                    public final C1DW8 LIZJ;

                    @SerializedName("interface")
                    public final String LIZLLL = "MusicInfo";

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (!(obj2 instanceof C2212791BcI)) {
                            return false;
                        }
                        C2212791BcI c2212791BcI = (C2212791BcI) obj2;
                        return this.LIZ == c2212791BcI.LIZ && this.LIZIZ == c2212791BcI.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2212791BcI.LIZJ);
                    }

                    public final int hashCode() {
                        int i4 = ((this.LIZ * 31) + this.LIZIZ) * 31;
                        C1DW8 c1dw83 = this.LIZJ;
                        return i4 + (c1dw83 == null ? 0 : c1dw83.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MusicInfoEffectCallback(status=");
                        sb.append(this.LIZ);
                        sb.append(", infoType=");
                        sb.append(this.LIZIZ);
                        sb.append(", body=");
                        sb.append(this.LIZJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = i3;
                        this.LIZIZ = i;
                        this.LIZJ = c1dw8;
                    }
                };
            }
            String json = GsonProtectorUtils.toJson(gson, obj);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            effectController.LIZJ(41, 0L, 0L, json);
        }
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        LJ();
        this.h = session.LIZ;
        this.d.oj0().observe(LJIIIZ(), this.o);
        this.d.Wv().observe(LJIIIZ(), this.p);
        this.l = LJIIJ(15.0d);
    }

    public final void LJIIL(int i, AVMusic aVMusic) {
        Job job = this.f12857m;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f12857m = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(LJIIIZ()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C501360Jed(CoroutineExceptionHandler.Key)), null, new MusicInfoStickerHandler$updateMusicInfo$2(aVMusic, this, i, null), 2, null);
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        Object objCreateFailure;
        Deferred<C1DW8> deferred;
        C1DW8 completed;
        if (this.h != null) {
            try {
                if (i != 41) {
                    if (i == 17 && i2 == 9 && i3 == 3 && Intrinsics.areEqual(this.d.nA().getValue(), Boolean.TRUE) && (deferred = this.k) != null && (completed = deferred.getCompleted()) != null) {
                        Duration.Companion companion = Duration.Companion;
                        completed.LIZLLL(Double.valueOf(Duration.m3384toDoubleimpl(DurationKt.toDuration(System.currentTimeMillis(), DurationUnit.MILLISECONDS), DurationUnit.SECONDS)));
                        LJIIJJI(completed);
                    }
                } else {
                    JsonObject jsonObject = (JsonObject) this.e.fromJson(str, JsonObject.class);
                    if (Intrinsics.areEqual(jsonObject.get("interface").getAsString(), "MusicInfo")) {
                        setValue(this, f12856t[0], (C02FY) this.e.fromJson(jsonObject.get("body"), C02FY.class));
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ty.mus116.mus117", "omerec3", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1DW9] */
    public MusicInfoStickerHandler(AppCompatActivity activity, ObjectContainer diContainer, ShortVideoContext shortVideoContext, InterfaceC690560Qw7 cameraApiComponent, InterfaceC692890Qzs recordControlApi, C705340Rer c705340Rer, C692300Qyv c692300Qyv, Function0 curMusicPlayTime) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(curMusicPlayTime, "curMusicPlayTime");
        this.b = activity;
        this.c = diContainer;
        this.d = recordControlApi;
        Gson gsonCreate = LJIIIIZZ().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        this.e = gsonCreate;
        this.f = cameraApiComponent.l0();
        this.g = new ObservableProperty<C02FY>() { // from class: X.1DW9
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, C02FY c02fy, C02FY c02fy2) {
                GsonBuilder gsonBuilderLJIIIIZZ;
                double dDoubleValue;
                Double dLIZIZ;
                Intrinsics.checkNotNullParameter(property, "property");
                final C02FY c02fy3 = c02fy2;
                if (!Intrinsics.areEqual(c02fy, c02fy3)) {
                    MusicInfoStickerHandler musicInfoStickerHandler = this.a;
                    if (c02fy3 == null) {
                        musicInfoStickerHandler.getClass();
                        gsonBuilderLJIIIIZZ = MusicInfoStickerHandler.LJIIIIZZ();
                    } else {
                        musicInfoStickerHandler.getClass();
                        gsonBuilderLJIIIIZZ = MusicInfoStickerHandler.LJIIIIZZ();
                        gsonBuilderLJIIIIZZ.addSerializationExclusionStrategy(new ExclusionStrategy() { // from class: X.183T
                            @Override // com.google.gson.ExclusionStrategy
                            public final boolean shouldSkipClass(Class<?> clazz) {
                                Intrinsics.checkNotNullParameter(clazz, "clazz");
                                return false;
                            }

                            @Override // com.google.gson.ExclusionStrategy
                            public final boolean shouldSkipField(FieldAttributes f) {
                                String strValue;
                                Intrinsics.checkNotNullParameter(f, "f");
                                SerializedName serializedName = (SerializedName) f.getAnnotation(SerializedName.class);
                                if (serializedName == null || (strValue = serializedName.value()) == null) {
                                    return false;
                                }
                                MusicInfoStickerHandler.s.getClass();
                                if (!MusicInfoStickerHandler.u.contains(strValue) || c02fy3.LIZ(strValue)) {
                                    return false;
                                }
                                return true;
                            }
                        });
                    }
                    Gson gsonCreate2 = gsonBuilderLJIIIIZZ.create();
                    Intrinsics.checkNotNullExpressionValue(gsonCreate2, "create(...)");
                    musicInfoStickerHandler.e = gsonCreate2;
                    MusicInfoStickerHandler musicInfoStickerHandler2 = this.a;
                    if (musicInfoStickerHandler2.h != null) {
                        Job job = musicInfoStickerHandler2.l;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        MusicInfoStickerHandler musicInfoStickerHandler3 = this.a;
                        if (c02fy3 != null && (dLIZIZ = c02fy3.LIZIZ()) != null && dLIZIZ.doubleValue() > 0.0d) {
                            dDoubleValue = dLIZIZ.doubleValue();
                        } else {
                            dDoubleValue = 15.0d;
                        }
                        musicInfoStickerHandler3.l = musicInfoStickerHandler3.LJIIJ(dDoubleValue);
                    }
                }
            }
        };
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 446));
        this.o = new AObjectS356S0200000_48(this, shortVideoContext, 2);
        this.p = new AObjectS284S0100000_13(this, 1);
        LJIIIZ().getLifecycle().addObserver(this);
        if (c705340Rer != null) {
            c705340Rer.observe(LJIIIZ(), new AObjectS356S0200000_48(this, shortVideoContext, 0));
        }
        if (c692300Qyv != null) {
            c692300Qyv.observe(LJIIIZ(), new AObjectS356S0200000_48(this, shortVideoContext, 1));
        }
        this.q = FlowKt.conflate(FlowKt.flowOn(FlowKt.callbackFlow(new MusicInfoStickerHandler$veBgmTimestampFlow$1(this, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));
        this.r = FlowKt.conflate(FlowKt.flowOn(FlowKt.flow(new MusicInfoStickerHandler$playerTimestampFlow$1(curMusicPlayTime, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));
    }
}
