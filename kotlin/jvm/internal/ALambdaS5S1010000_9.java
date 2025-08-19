package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.wavepublish.CompileTask$updateDraft$1$1$1;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoCompileTask$updateDraft$1$1$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS5S1010000_9 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1010000_9 aLambdaS5S1010000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_preload", aLambdaS5S1010000_9.z1 ? 1 : 0);
        creativeMobEvent.appendParam("effect_id", aLambdaS5S1010000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S1010000_9 aLambdaS5S1010000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        save.setOnPreSave(new CompileTask$updateDraft$1$1$1(aLambdaS5S1010000_9.z1, aLambdaS5S1010000_9.s0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS5S1010000_9 aLambdaS5S1010000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        save.setOnPreSave(new InfiniSingleVideoCompileTask$updateDraft$1$1$1$1(aLambdaS5S1010000_9.z1, aLambdaS5S1010000_9.s0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1010000_9 aLambdaS5S1010000_9, Object obj) {
        int i;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        if (aLambdaS5S1010000_9.z1) {
            i = 21;
        } else {
            i = 14;
        }
        album.setChooseScene(Integer.valueOf(i));
        album.setEnterMethodAlbum("click_ai_upload_anchor");
        album.setColumnCount(3);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_NUMBER);
        album.setHintText(aLambdaS5S1010000_9.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1010000_9(boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.s0 = str;
    }
}
