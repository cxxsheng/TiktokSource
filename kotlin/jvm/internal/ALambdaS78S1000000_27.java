package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.filecache.service.FileCacheService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import java.io.BufferedWriter;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public class ALambdaS78S1000000_27 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS78S1000000_27 aLambdaS78S1000000_27, Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S1000000_27(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS78S1000000_27 aLambdaS78S1000000_27, Object obj) throws IOException {
        BufferedWriter bufferedWriter = (BufferedWriter) obj;
        bufferedWriter.append((CharSequence) aLambdaS78S1000000_27.s0);
        bufferedWriter.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS78S1000000_27 aLambdaS78S1000000_27, Object obj) throws IOException {
        BufferedWriter bufferedWriter = (BufferedWriter) obj;
        bufferedWriter.append((CharSequence) aLambdaS78S1000000_27.s0);
        bufferedWriter.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS78S1000000_27 aLambdaS78S1000000_27, Object obj) throws IOException {
        BufferedWriter bufferedWriter = (BufferedWriter) obj;
        bufferedWriter.append((CharSequence) aLambdaS78S1000000_27.s0);
        bufferedWriter.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS78S1000000_27 aLambdaS78S1000000_27, Object obj) {
        String aid;
        Aweme story;
        StoryStruct storyStruct = (StoryStruct) obj;
        if (storyStruct != null && (story = storyStruct.getStory()) != null) {
            aid = story.getAid();
        } else {
            aid = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(aid, aLambdaS78S1000000_27.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS78S1000000_27 aLambdaS78S1000000_27, Object obj) throws IOException {
        BufferedWriter bufferedWriter = (BufferedWriter) obj;
        bufferedWriter.write(aLambdaS78S1000000_27.s0);
        bufferedWriter.flush();
        try {
            bufferedWriter.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.cha1.CmdManager$dealWithServerCmd$1$4", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            FileCacheService.LJI.getClass();
            if (FileCacheService.LJFF) {
                th.getMessage();
            }
        }
        return Unit.INSTANCE;
    }
}
