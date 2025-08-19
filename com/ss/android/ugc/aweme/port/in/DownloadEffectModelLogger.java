package com.ss.android.ugc.aweme.port.in;

import X.C1G59;
import X.C530450KkS;
import X.C676810QZw;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.effect.IEffectModelLoggerService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.model.ModelInfo;
import com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS80S1000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public final class DownloadEffectModelLogger implements IEffectModelLoggerService {
    public static String LIZ(ModelInfo modelInfo) {
        String uri;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("model name:");
        sb.append(modelInfo.getName());
        sb.append("; model version:");
        sb.append(modelInfo.getVersion());
        sb.append("; model url:");
        sb.append(modelInfo.getFile_url());
        sb.append("; model size:");
        sb.append(modelInfo.getTotalSize());
        sb.append("k; model md5:");
        ExtendedUrlModel file_url = modelInfo.getFile_url();
        if (file_url != null) {
            uri = file_url.getUri();
        } else {
            uri = null;
        }
        sb.append(uri);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectModelLoggerService
    public final void startDownloadEffectModelAlog(Effect effect, Object modelInfo, String effectSdkVersion) {
        Intrinsics.checkNotNullParameter(modelInfo, "modelInfo");
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        if ((modelInfo instanceof ModelInfo) && effect != null) {
            StringBuilder sb = new StringBuilder();
            if (!C676810QZw.LIZ(effect.getRequirements())) {
                Iterator<String> it = effect.getRequirements().iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LIZ((ModelInfo) modelInfo));
            sb2.append("; effect id:");
            sb2.append(effect.getEffectId());
            sb2.append("; requirements");
            sb2.append((Object) sb);
            sb2.append("; effect_sdk_version:");
            sb2.append(effectSdkVersion);
            String strRelease = StringBuilderCache.release(sb2);
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("effect_platform::report>>>start_download_effect_model: ");
            sb3.append(strRelease);
            C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb3));
            CreativeMonitorExperiment.LJII("start_download_effect_model", new ALambdaS80S1000000_29(strRelease, 7));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectModelLoggerService
    public final void reportModelListAlog(boolean z, String str, long j, String effectSdkVersion) {
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_success:");
        sb.append(z);
        sb.append("; error_msg:");
        sb.append(str);
        sb.append("; duration:");
        sb.append(j);
        sb.append("ms; effect_sdk_version:");
        sb.append(effectSdkVersion);
        String strRelease = StringBuilderCache.release(sb);
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("effect_platform::report>>>fetch_algorithm_model_list: ");
        sb2.append(strRelease);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb2));
        CreativeMonitorExperiment.LJII("fetch_algorithm_model_list", new ALambdaS80S1000000_29(strRelease, 6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.services.effect.IEffectModelLoggerService
    public final void endDownloadEffectModelAlog(Effect effect, Object modelInfo, long j, int i, Exception exc, String effectSdkVersion) {
        Intrinsics.checkNotNullParameter(modelInfo, "modelInfo");
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        if ((modelInfo instanceof ModelInfo) && effect != null) {
            StringBuilder sb = new StringBuilder();
            if (!C676810QZw.LIZ(effect.getRequirements())) {
                Iterator<String> it = effect.getRequirements().iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LIZ((ModelInfo) modelInfo));
            sb2.append("; effect id:");
            sb2.append(effect.getEffectId());
            sb2.append("; requirements");
            sb2.append((Object) sb);
            sb2.append("; duration:");
            sb2.append(j);
            sb2.append("ms; effect_sdk_version:");
            sb2.append(effectSdkVersion);
            objectRef.element = StringBuilderCache.release(sb2);
            if (i == 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append((String) objectRef.element);
                sb3.append("; errorcode: 0");
                objectRef.element = StringBuilderCache.release(sb3);
            } else if (exc != null) {
                String stackTraceString = Log.getStackTraceString(exc);
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append((String) objectRef.element);
                sb4.append("; errorcode:");
                sb4.append(i);
                sb4.append("; errormsg:");
                sb4.append(stackTraceString);
                objectRef.element = StringBuilderCache.release(sb4);
            }
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("effect_platform::report>>>end_download_effect_model: ");
            sb5.append((String) objectRef.element);
            C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb5));
            CreativeMonitorExperiment.LJII("end_download_effect_model", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.port.in.DownloadEffectModelLogger.endDownloadEffectModelAlog.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("extra_info", objectRef.element);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
