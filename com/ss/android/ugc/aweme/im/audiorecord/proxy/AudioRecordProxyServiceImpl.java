package com.ss.android.ugc.aweme.im.audiorecord.proxy;

import X.InterfaceC2385051IIa;
import Y.AObjectS494S0100000_12;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.audiorecord.api.AudioRecordServiceEmptyImpl;
import com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordProxyService;
import com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class AudioRecordProxyServiceImpl implements IAudioRecordProxyService {
    public static volatile AudioRecordProxyServiceImpl LIZIZ;

    public static AudioRecordProxyServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (AudioRecordProxyServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AudioRecordProxyServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordProxyService
    public final InterfaceC2385051IIa LIZ() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        return ((IAudioRecordService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IAudioRecordService.class))).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordProxyService
    public final boolean LIZJ() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        Intrinsics.checkNotNullParameter(ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IAudioRecordService.class)), "<this>");
        return !(r1 instanceof AudioRecordServiceEmptyImpl);
    }

    @Override // com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordProxyService
    public final boolean LIZIZ(final AObjectS494S0100000_12 aObjectS494S0100000_12) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (LIZJ()) {
            IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ensurePlugin: true, cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return true;
        }
        IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "start download plugin", null);
        Hive.INSTANCE.loadService(IAudioRecordService.class).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0Jcr
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str) {
                Function0<Unit> function0 = aObjectS494S0100000_12;
                if (function0 != null) {
                    function0.invoke();
                }
                IMModuleTag iMModuleTag2 = IMModuleTag.AUDIO_RECORD;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download plugin success: ");
                sb2.append(str);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            }
        }).addOnFail((PluginLoadFailCallback) new PluginLoadFailCallback() { // from class: X.0JgV
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                IMModuleTag iMModuleTag2 = IMModuleTag.AUDIO_RECORD;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download plugin failed: ");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(i);
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            }
        }).justPrepare("im_audio_record");
        return false;
    }
}
