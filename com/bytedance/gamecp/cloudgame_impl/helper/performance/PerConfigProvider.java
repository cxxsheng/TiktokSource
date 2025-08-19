package com.bytedance.gamecp.cloudgame_impl.helper.performance;

import X.AnonymousClass1260;
import X.C0X5S;
import X.C122K;
import X.C123Y;
import X.C124W;
import X.C129P;
import X.C197376124d;
import X.C197408125j;
import X.C19758012Bz;
import X.C19759212Cl;
import X.C1EWE;
import X.InterfaceC197468127r;
import X.RunnableC197405125g;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext;
import com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey;
import com.bytedance.gamecp.cloudgame_impl.api.BootConfigResponse;
import com.bytedance.gamecp.cloudgame_impl.api.CgUserTypeV2;
import com.bytedance.gamecp.cloudgame_impl.bussiness.debug.XplayDebugComponent;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.PerConfigProvider;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.utils.CloudGameContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class PerConfigProvider extends C123Y implements C0X5S, C129P, InterfaceC197468127r {
    public volatile boolean e;
    public volatile int g;
    public CompositeDisposable b = new CompositeDisposable();
    public final RunnableC197405125g c = new RunnableC197405125g(this);
    public long d = 1400;
    public volatile Double f = Double.valueOf(0.0d);
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 254));

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIIJ(IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIL(int i, String str) {
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onCommonNotify(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitFail(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitReqSuccess() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SetBitrateFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SetBitrateFrom[] $VALUES;
        public static final SetBitrateFrom Dynamic;
        public static final SetBitrateFrom Level;
        public static final SetBitrateFrom PeakChange;
        public static final SetBitrateFrom Unknown;
        public final String value;

        public static EnumEntries<SetBitrateFrom> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static SetBitrateFrom[] values() {
            return (SetBitrateFrom[]) $VALUES.clone();
        }

        static {
            SetBitrateFrom setBitrateFrom = new SetBitrateFrom("Unknown", 0, "unknown");
            Unknown = setBitrateFrom;
            SetBitrateFrom setBitrateFrom2 = new SetBitrateFrom("Level", 1, "level");
            Level = setBitrateFrom2;
            SetBitrateFrom setBitrateFrom3 = new SetBitrateFrom("Dynamic", 2, "dynamic");
            Dynamic = setBitrateFrom3;
            SetBitrateFrom setBitrateFrom4 = new SetBitrateFrom("PeakChange", 3, "peak_change");
            PeakChange = setBitrateFrom4;
            SetBitrateFrom[] setBitrateFromArr = {setBitrateFrom, setBitrateFrom2, setBitrateFrom3, setBitrateFrom4};
            $VALUES = setBitrateFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(setBitrateFromArr);
        }

        public static SetBitrateFrom valueOf(String str) {
            return (SetBitrateFrom) Enum.valueOf(SetBitrateFrom.class, str);
        }

        public SetBitrateFrom(String str, int i, String str2) {
            this.value = str2;
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onLogin() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onLogin(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveExitGameRequest() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveExitGameRequest(this);
    }

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        LJJJLL();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onInitSuccess(this);
        ThreadUtils.LIZ().post(new Runnable() { // from class: X.125p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String value;
                String strLJJJJZI;
                Object next;
                List<C197473127w> listLIZ;
                Object next2;
                Double dValueOf;
                Object next3;
                CGRuntimeContextProvider cGRuntimeContextProvider;
                CGRuntimeProvider cGRuntimeProvider;
                CloudGameInternalDataProvider cloudGameInternalDataProvider;
                BootConfigResponse bootConfigResponse;
                C19758012Bz c19758012Bz = this.a.a;
                Double dValueOf2 = null;
                if (c19758012Bz == null || (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) == null || (cloudGameInternalDataProvider = (CloudGameInternalDataProvider) AnonymousClass1263.LIZ(cGRuntimeProvider.LJJIJL(), CloudGameInternalDataProvider.class)) == null || (bootConfigResponse = cloudGameInternalDataProvider.c) == null || (value = bootConfigResponse.s) == null) {
                    value = CgUserTypeV2.NORMAL.getValue();
                }
                PerConfigProvider perConfigProvider = this.a;
                perConfigProvider.getClass();
                ClientABTestKey clientABTestKey = new ClientABTestKey("live_gmcp_peak_period_config", C197461127k.class, new Object() { // from class: X.127k

                    @SerializedName("data")
                    public final List<C197455127e> LIZ;

                    public final List<C197455127e> LIZ() {
                        return this.LIZ;
                    }
                }, "高峰期降码率实验");
                C197461127k c197461127k = (C197461127k) C197388124p.LIZIZ(clientABTestKey);
                C19758012Bz c19758012Bz2 = perConfigProvider.a;
                if (c19758012Bz2 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
                    strLJJJJZI = cGRuntimeContextProvider.LJJJJZI();
                } else {
                    strLJJJJZI = null;
                }
                String strLIZLLL = CloudGameContext.LIZLLL(strLJJJJZI);
                List<C197455127e> listLIZ2 = c197461127k.LIZ();
                if (listLIZ2 != null) {
                    Iterator<T> it = listLIZ2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C197455127e) next).LIZIZ().contains(value)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C197455127e c197455127e = (C197455127e) next;
                    if (c197455127e != null && (listLIZ = c197455127e.LIZ()) != null) {
                        Iterator<T> it2 = listLIZ.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (StringsKt__StringsKt.contains$default((CharSequence) strLIZLLL, (CharSequence) ((C197473127w) next2).LIZIZ(), false, 2, (Object) null)) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        C197473127w c197473127w = (C197473127w) next2;
                        if (c197473127w != null) {
                            dValueOf = Double.valueOf(c197473127w.LIZ());
                        } else {
                            dValueOf = null;
                        }
                        perConfigProvider.f = dValueOf;
                        if (perConfigProvider.f == null) {
                            Iterator<T> it3 = listLIZ.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next3 = it3.next();
                                    if (Intrinsics.areEqual("default", ((C197473127w) next3).LIZIZ())) {
                                        break;
                                    }
                                } else {
                                    next3 = null;
                                    break;
                                }
                            }
                            C197473127w c197473127w2 = (C197473127w) next3;
                            if (c197473127w2 != null) {
                                dValueOf2 = Double.valueOf(c197473127w2.LIZ());
                            }
                            perConfigProvider.f = dValueOf2;
                        }
                        if (perConfigProvider.f != null) {
                            C197388124p.LIZ(clientABTestKey, strLJJJJZI);
                        }
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlaySuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlaySuccess(this);
        this.c.run();
    }

    public final void LJJJLL() {
        this.f = Double.valueOf(0.0d);
        this.g = 0;
        this.e = false;
        QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), this.c);
        this.b.dispose();
        this.b = new CompositeDisposable();
    }

    public final Double LJJJJZI() {
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        ResolutionInfoContext resolutionInfoContext;
        C19758012Bz c19758012Bz = this.a;
        boolean z = false;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null && (resolutionInfoContext = iXPlayApiForLive.getResolutionInfoContext()) != null && resolutionInfoContext.getVirtualType() == 1) {
            z = true;
        }
        if (!z) {
            return null;
        }
        Double d = this.f;
        if (!this.e || d == null || d.doubleValue() <= 0.0d || d.doubleValue() >= 1.0d) {
            return null;
        }
        return d;
    }

    public final int LJJJLIIL() {
        int bitRate;
        C19759212Cl c19759212ClLIZLLL;
        C197408125j c197408125j;
        XplayDebugComponent xplayDebugComponent;
        Integer num;
        if (this.g > 0) {
            return this.g;
        }
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (c197408125j = (C197408125j) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(C197408125j.class))) != null && (xplayDebugComponent = c197408125j.b) != null && (num = xplayDebugComponent.LIZLLL) != null) {
            return num.intValue();
        }
        Integer numValueOf = Integer.valueOf(AnonymousClass1260.LIZIZ.optInt("expect_kbps", 0));
        if (numValueOf.intValue() <= 0 && 0 == 0) {
            Integer numValueOf2 = Integer.valueOf(FeatureHelper.k.optInt("expect_kbps", 0));
            if (numValueOf2.intValue() > 0) {
                return numValueOf2.intValue();
            }
            IXPlayApiForLive iXPlayApiForLive = (IXPlayApiForLive) this.h.getValue();
            if (iXPlayApiForLive != null && (c19759212ClLIZLLL = iXPlayApiForLive.LIZLLL()) != null) {
                bitRate = (int) c19759212ClLIZLLL.getBitRate();
            } else {
                bitRate = 600;
            }
            return bitRate * 8;
        }
        return numValueOf.intValue();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent playerEvent) {
        C122K.onPlayEvent(this, playerEvent);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveCustomMsg(this, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        LJJJLL();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        C122K.onCommonBizEvent(this, i, map);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onError(this, str, str2);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayFail(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveLoginResult(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveLoginResult(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onSwitchResolution(this, num, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void LJJIFFI(String action, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onFirstFrameCancel(int i, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void showShareImageDialog(String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
    }

    public final boolean LJJJLZIJ(int i, SetBitrateFrom form) {
        Boolean boolValueOf;
        C124W c124w;
        C197376124d c197376124d;
        Intrinsics.checkNotNullParameter(form, "form");
        if (i <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setTargetBitrate error bitrate ");
            sb.append(i);
            C1EWE.LIZIZ(6, "PerConfigProvider", StringBuilderCache.release(sb));
            return false;
        }
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (c124w = (C124W) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(C124W.class))) != null && (c197376124d = c124w.o) != null) {
            int iLJJJLIIL = LJJJLIIL();
            String from = form.getValue();
            Intrinsics.checkNotNullParameter(from, "from");
            c197376124d.LIZ.LJL("livesdk_cg_dynamic_bitrate_change", MapsKt__MapsKt.mapOf(TuplesKt.to("original_bitrate", String.valueOf(iLJJJLIIL)), TuplesKt.to("new_bitrate", String.valueOf(i)), TuplesKt.to("bitrate_scene", from)));
        }
        IXPlayApiForLive iXPlayApiForLive = (IXPlayApiForLive) this.h.getValue();
        if (iXPlayApiForLive != null) {
            boolValueOf = Boolean.valueOf(iXPlayApiForLive.LJIJI(i));
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return false;
        }
        this.g = i;
        return true;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
    }
}
