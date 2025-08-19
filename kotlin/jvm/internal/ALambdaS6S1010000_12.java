package kotlin.jvm.internal;

import X.InterfaceC534120KqN;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.ui.HotSpotLabelAb;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.services.composer.common.TextDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.EditorResourceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Music;
import com.ss.ugc.aweme.EditorResourceFileType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS6S1010000_12 extends Lambda implements Function1 {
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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S1010000_12 aLambdaS6S1010000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onClearMessage(aLambdaS6S1010000_12.s0, aLambdaS6S1010000_12.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S1010000_12 aLambdaS6S1010000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS6S1010000_12.s0);
        resource.setLocal(Boolean.valueOf(aLambdaS6S1010000_12.z1));
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_PIC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S1010000_12 aLambdaS6S1010000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS6S1010000_12(aLambdaS6S1010000_12.s0, aLambdaS6S1010000_12.z1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS6S1010000_12 aLambdaS6S1010000_12, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS6S1010000_12.s0);
        if (aLambdaS6S1010000_12.z1) {
            str = "cloud_video";
        } else {
            str = "cloud_photo";
        }
        creativeMobEvent.appendParam("content_type", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS6S1010000_12 aLambdaS6S1010000_12, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS6S1010000_12.z1) {
            str = "cloud_video";
        } else {
            str = "cloud_photo";
        }
        creativeMobEvent.appendParam("content_type", str);
        creativeMobEvent.appendParam("enter_from", aLambdaS6S1010000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS6S1010000_12 aLambdaS6S1010000_12, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS6S1010000_12.s0);
        if (aLambdaS6S1010000_12.z1) {
            str = "select";
        } else {
            str = "unselect";
        }
        creativeMobEvent.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS6S1010000_12 aLambdaS6S1010000_12, Object obj) {
        Music music = (Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setId(aLambdaS6S1010000_12.s0);
        music.setAuto(false);
        music.setImageBeat(aLambdaS6S1010000_12.z1);
        music.setLoop(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS6S1010000_12 aLambdaS6S1010000_12, Object obj) {
        Music music = (Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setId(aLambdaS6S1010000_12.s0);
        music.setAuto(false);
        music.setImageBeat(aLambdaS6S1010000_12.z1);
        music.setLoop(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS6S1010000_12 aLambdaS6S1010000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        if (aLambdaS6S1010000_12.z1) {
            infiniEditor.music(AFLambdaS365S0000000_12.get$arr$(834));
        }
        infiniEditor.instance(new ALambdaS63S1000000_12(aLambdaS6S1010000_12.s0, BalanceExecutionNormalLow.ID));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS6S1010000_12 aLambdaS6S1010000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        String str = aLambdaS6S1010000_12.s0;
        if (!aLambdaS6S1010000_12.z1 || !HotSpotLabelAb.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(' ');
            text.setBody(StringBuilderCache.release(sb2));
            text.hashtagMarker(new ALambdaS63S1000000_12(strRelease, 37));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1010000_12(boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1010000_12(String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
    }
}
