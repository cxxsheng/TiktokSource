package com.ss.android.ugc.aweme.im.format.rips.voice;

import X.C1709400uTX;
import X.C1726600uvH;
import X.C1751100vYn;
import X.C800110VKc;
import X.InterfaceC1728110uxi;
import X.InterfaceC1751380vZF;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.rips.voice.FormatVoiceMobServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatVoiceMobServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ReadOnlyProperty c;
    public final Lazy d;
    public Message e;
    public Pair<String, Float> f;
    public Pair<String, Float> g;
    public final C1726600uvH h;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatVoiceMobServiceLogic.class, "loggerService", "getLoggerService()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        C1751100vYn c1751100vYn = (C1751100vYn) this.d.getValue();
        if (c1751100vYn != null) {
            c1751100vYn.LJIILLIIL(this.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0uvH] */
    public FormatVoiceMobServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 766));
        this.h = new InterfaceC1751380vZF() { // from class: X.0uvH
            @Override // X.InterfaceC1751380vZF
            public final void LIZIZ(AudioRecordStatus status, C1751630vZe info) {
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(info, "info");
            }

            @Override // X.InterfaceC1751380vZF
            public final boolean LIZLLL(AudioTextStatus status, String str) {
                Intrinsics.checkNotNullParameter(status, "status");
                return false;
            }

            @Override // X.InterfaceC1751380vZF
            public final void LIZJ(AudioPlayStatus status, C1751290vZ6 info) {
                Message message;
                String uuid;
                C1751090vYm c1751090vYm;
                String first;
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(info, "info");
                int i2 = C1750940vYX.LIZ[status.ordinal()];
                Object objValueOf = null;
                if (i2 != 1) {
                    if (i2 != 2 && i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5) {
                                FormatVoiceMobServiceLogic formatVoiceMobServiceLogic = this.LIZ;
                                formatVoiceMobServiceLogic.e = null;
                                formatVoiceMobServiceLogic.f = null;
                                formatVoiceMobServiceLogic.g = null;
                                return;
                            }
                            return;
                        }
                        String str = info.LIZIZ;
                        Pair<String, Float> pair = this.LIZ.f;
                        if (pair != null) {
                            objValueOf = pair.getFirst();
                        }
                        if (!Intrinsics.areEqual(str, objValueOf)) {
                            return;
                        }
                        this.LIZ.g = new Pair<>(info.LIZIZ, Float.valueOf(1.0f));
                        this.LIZ.LJIILLIIL(true);
                        return;
                    }
                    String str2 = info.LIZIZ;
                    Pair<String, Float> pair2 = this.LIZ.f;
                    if (pair2 != null) {
                        first = pair2.getFirst();
                    } else {
                        first = null;
                    }
                    if (!Intrinsics.areEqual(str2, first)) {
                        return;
                    }
                    FormatVoiceMobServiceLogic formatVoiceMobServiceLogic2 = this.LIZ;
                    String str3 = info.LIZIZ;
                    C1751420vZJ c1751420vZJ = info.LJ;
                    if (c1751420vZJ != null) {
                        objValueOf = Float.valueOf(c1751420vZJ.LIZLLL);
                    }
                    formatVoiceMobServiceLogic2.g = new Pair<>(str3, objValueOf);
                    this.LIZ.LJIILLIIL(false);
                    return;
                }
                FormatVoiceMobServiceLogic formatVoiceMobServiceLogic3 = this.LIZ;
                C1751100vYn c1751100vYn = (C1751100vYn) formatVoiceMobServiceLogic3.d.getValue();
                if (c1751100vYn != null && (c1751090vYm = c1751100vYn.LJIILIIL) != null) {
                    message = c1751090vYm.LJ;
                } else {
                    message = null;
                }
                formatVoiceMobServiceLogic3.e = message;
                String str4 = info.LIZIZ;
                Message message2 = this.LIZ.e;
                if (message2 != null) {
                    uuid = message2.getUuid();
                } else {
                    uuid = null;
                }
                if (Intrinsics.areEqual(str4, uuid)) {
                    FormatVoiceMobServiceLogic formatVoiceMobServiceLogic4 = this.LIZ;
                    String str5 = info.LIZIZ;
                    C1751420vZJ c1751420vZJ2 = info.LJ;
                    if (c1751420vZJ2 != null) {
                        objValueOf = Float.valueOf(c1751420vZJ2.LIZLLL);
                    }
                    formatVoiceMobServiceLogic4.f = new Pair<>(str5, objValueOf);
                    return;
                }
                FormatVoiceMobServiceLogic formatVoiceMobServiceLogic5 = this.LIZ;
                formatVoiceMobServiceLogic5.e = null;
                formatVoiceMobServiceLogic5.f = null;
                formatVoiceMobServiceLogic5.g = null;
            }
        };
    }

    public final void LJIILLIIL(boolean z) {
        long j;
        float fFloatValue;
        Float second;
        Float second2;
        Message message = this.e;
        if (message != null) {
            AudioContent audioContent = (AudioContent) CommonExtKt.LJJJZ(message, AudioContent.class, true);
            if (audioContent != null) {
                j = audioContent.duration;
            } else {
                j = 0;
            }
            Pair<String, Float> pair = this.f;
            float fFloatValue2 = 0.0f;
            if (pair != null && (second2 = pair.getSecond()) != null) {
                fFloatValue = second2.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            float f = j;
            long j2 = (long) (fFloatValue * f);
            Pair<String, Float> pair2 = this.g;
            if (pair2 != null && (second = pair2.getSecond()) != null) {
                fFloatValue2 = second.floatValue();
            }
            long j3 = (long) (fFloatValue2 * f);
            long j4 = j3 - j2;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("message_id", String.valueOf(message.getMsgId()));
            linkedHashMap.put("req_id", C1709400uTX.LJIIIZ(message));
            linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, C1709400uTX.LJIIIIZZ(message));
            linkedHashMap.put("is_finish", C800110VKc.LIZIZ(z));
            linkedHashMap.put("audio_time", String.valueOf(j));
            linkedHashMap.put("start_time", String.valueOf(j2));
            linkedHashMap.put("end_time", String.valueOf(j3));
            if (j4 > 0) {
                linkedHashMap.put("duration", String.valueOf(j4));
            }
            HashMap<String, String> mapLJFF = C1709400uTX.LJFF(message);
            if (mapLJFF != null) {
                for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ((FormatLoggerServiceLogic) this.c.getValue(this, i[0])).LJIJ("format_audio_play_time", linkedHashMap);
        }
    }
}
