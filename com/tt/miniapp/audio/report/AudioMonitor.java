package com.tt.miniapp.audio.report;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.audio.module.NormalAudioStateModule;
import com.tt.miniapp.event.Event;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AudioMonitor {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final String type;

    public static final class Companion {
    }

    public final void monitorInnerAudioSetData(NormalAudioStateModule data) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Event.Builder builder = Event.builder("mp_audio_set_data", this.appContext, null, null);
        builder.kv("type", this.type);
        String xToutiaoVideoModel = data.getXToutiaoVideoModel();
        if (xToutiaoVideoModel != null && xToutiaoVideoModel.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            str = "video_model";
        } else {
            String src = data.getSrc();
            if (src != null && src.length() != 0) {
                String xToutiaoToken = data.getXToutiaoToken();
                if (xToutiaoToken != null && xToutiaoToken.length() != 0) {
                    str = "url_x_toutiao_token";
                } else {
                    String encryptToken = data.getEncryptToken();
                    if (encryptToken == null || encryptToken.length() == 0) {
                        str = "url";
                    } else {
                        str = "url_token";
                    }
                }
            } else {
                str = "error";
            }
        }
        builder.kv("data_type", str);
        builder.kv("url", data.getSrc());
        builder.flush();
    }

    public AudioMonitor(String type, BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.appContext = bdpAppContext;
    }
}
