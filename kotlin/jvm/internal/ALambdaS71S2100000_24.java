package kotlin.jvm.internal;

import X.C1030510coY;
import X.C1054680dRX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class ALambdaS71S2100000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS71S2100000_24 aLambdaS71S2100000_24) {
        C1054680dRX.LIZLLL((CommentRoot) aLambdaS71S2100000_24.l2, aLambdaS71S2100000_24.s0, aLambdaS71S2100000_24.s1, "link");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS71S2100000_24 aLambdaS71S2100000_24) {
        return Boolean.valueOf(((C1030510coY) aLambdaS71S2100000_24.l2).LJIIJJI(aLambdaS71S2100000_24.s1, aLambdaS71S2100000_24.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS71S2100000_24 aLambdaS71S2100000_24) {
        Long lValueOf;
        String str;
        String str2 = aLambdaS71S2100000_24.s0;
        String str3 = aLambdaS71S2100000_24.s1;
        Music music = (Music) aLambdaS71S2100000_24.l2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
        eventMapBuilderNewBuilder.appendParam("from_group_id", str3);
        if (music != null) {
            lValueOf = Long.valueOf(music.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", lValueOf);
        eventMapBuilderNewBuilder.appendParam("enter_method", "music_detail");
        eventMapBuilderNewBuilder.appendParam("share_to_story_type", "music");
        eventMapBuilderNewBuilder.appendParam("share_to_story_enter_from", str2);
        if (music != null && music.isOriginalSound()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_original_song", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_share_to_diary", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage", "com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage$Companion", "onFirstVisibleToUser", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/music/model/Music;)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S2100000_24(CommentRoot commentRoot, CommentRoot<?> commentRoot2, String str, String str2) {
        super(0);
        this.$t = str2;
        this.l2 = commentRoot;
        this.s0 = commentRoot2;
        this.s1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S2100000_24(String str, String str2, Music music, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S2100000_24(C1030510coY c1030510coY, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1030510coY;
        this.s1 = str;
        this.s0 = str2;
    }
}
