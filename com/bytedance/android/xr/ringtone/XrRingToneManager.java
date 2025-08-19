package com.bytedance.android.xr.ringtone;

import X.InterfaceC1815200xEB;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrRingToneManager {
    public static final XrRingToneManager LIZ = new XrRingToneManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(175));
    public static final MutableLiveData<Music> LIZJ;
    public static final MutableLiveData LIZLLL;

    public static long LIZIZ() {
        return LIZJ().getLong("key_current_ring_tone_id", 0L);
    }

    public static InterfaceC1815200xEB LIZJ() {
        return (InterfaceC1815200xEB) LIZIZ.getValue();
    }

    static {
        MutableLiveData<Music> mutableLiveData = new MutableLiveData<>();
        LIZJ = mutableLiveData;
        LIZLLL = mutableLiveData;
    }

    public static void LIZLLL(Music music) {
        long id;
        LIZJ.setValue(music);
        if (music != null) {
            id = music.getId();
        } else {
            id = 0;
        }
        LIZJ().LIZ(Long.valueOf(id), "key_current_ring_tone_id");
    }

    public static void LIZ(String noticeType, String conversationId) {
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        InterfaceC1815200xEB interfaceC1815200xEBLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_tips_cnt");
        sb.append(noticeType);
        int i = interfaceC1815200xEBLIZJ.getInt(StringBuilderCache.release(sb), 0);
        InterfaceC1815200xEB interfaceC1815200xEBLIZJ2 = LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_tips_cnt");
        sb2.append(noticeType);
        interfaceC1815200xEBLIZJ2.LIZ(Integer.valueOf(i + 1), StringBuilderCache.release(sb2));
        InterfaceC1815200xEB interfaceC1815200xEBLIZJ3 = LIZJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("key_tips_con_pre");
        sb3.append(noticeType);
        sb3.append(conversationId);
        int i2 = interfaceC1815200xEBLIZJ3.getInt(StringBuilderCache.release(sb3), 0);
        InterfaceC1815200xEB interfaceC1815200xEBLIZJ4 = LIZJ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("key_tips_con_pre");
        sb4.append(noticeType);
        sb4.append(conversationId);
        interfaceC1815200xEBLIZJ4.LIZ(Integer.valueOf(i2 + 1), StringBuilderCache.release(sb4));
    }
}
