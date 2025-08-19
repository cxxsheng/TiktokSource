package com.ss.android.ugc.aweme.tools.infini.music.soundeffect;

import X.C1898770zOy;
import X.C473780IbF;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes44.dex */
public final class SoundEffectPlayHelper$mobSoundEffectDownload$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ MusicBuzModel $musicBuzModel;
    public final /* synthetic */ int $success;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoundEffectPlayHelper$mobSoundEffectDownload$1(int i, MusicBuzModel musicBuzModel, long j, String str) {
        super(1);
        this.$success = i;
        this.$musicBuzModel = musicBuzModel;
        this.$duration = j;
        this.$errorMsg = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", this.$success);
        creativeMobEvent.appendParam("resource_type", "music");
        creativeMobEvent.appendParam("resource_id", this.$musicBuzModel.getMusic().getMid());
        creativeMobEvent.appendParam("duration", (int) this.$duration);
        String localPath = this.$musicBuzModel.getLocalPath();
        if (localPath != null && StringExtKt.isNotNullOrEmpty(localPath)) {
            File fileLIZ = C1898770zOy.LIZ(localPath, false);
            if (fileLIZ.exists()) {
                creativeMobEvent.appendParam("file_size", (int) C473780IbF.LIZIZ(fileLIZ));
            }
        }
        creativeMobEvent.appendParam("select_page_name", "sound_effect_panel");
        String str = this.$errorMsg;
        if (str != null) {
            creativeMobEvent.appendParam("error_msg", str);
        }
        return Unit.INSTANCE;
    }
}
