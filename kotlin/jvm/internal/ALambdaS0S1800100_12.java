package kotlin.jvm.internal;

import X.C530350KkI;
import X.C530360KkJ;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.EditorComposerCompat;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS0S1800100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j9;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1800100_12 aLambdaS0S1800100_12, Object obj) {
        VideoComposer it = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((AtomicBoolean) aLambdaS0S1800100_12.l3).get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(1, "share_video_to_story", "end assemble composer");
            it.setFirstClickTime(Long.valueOf(aLambdaS0S1800100_12.j9));
            IVideoComposerService iVideoComposerService = (IVideoComposerService) aLambdaS0S1800100_12.l8;
            Context context = (Context) aLambdaS0S1800100_12.l4;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            IVideoComposerService.DefaultImpls.preview$default(iVideoComposerService, (Activity) context, it, new ALambdaS0S1600200_12((Aweme) aLambdaS0S1800100_12.l1, (ShareVideoToStoryModel) aLambdaS0S1800100_12.l6, (ShareVideoToStoryModel) aLambdaS0S1800100_12.l7, (C530350KkI) null, aLambdaS0S1800100_12.j9, jCurrentTimeMillis, it, aLambdaS0S1800100_12.s0, (VideoShareToDailyListener) aLambdaS0S1800100_12.l2, 3), null, 8, null);
        } else {
            ToolsLogUtil.d(C530360KkJ.LIZIZ, "canceled share");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1800100_12 aLambdaS0S1800100_12, Object obj) {
        EditorComposerCompat editorComposerCompat;
        Creation it = (Creation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((AtomicBoolean) aLambdaS0S1800100_12.l3).get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(1, "share_video_to_story", "end assemble composer");
            EditorComposer infiniEditor = it.getInfiniEditor();
            Intrinsics.checkNotNull(infiniEditor);
            if ((infiniEditor instanceof EditorComposerCompat) && (editorComposerCompat = (EditorComposerCompat) infiniEditor) != null) {
                editorComposerCompat.setFirstClickTime(Long.valueOf(aLambdaS0S1800100_12.j9));
            }
            IComposerService iComposerService = (IComposerService) aLambdaS0S1800100_12.l4;
            Context context = (Context) aLambdaS0S1800100_12.l5;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            EditorComposer infiniEditor2 = it.getInfiniEditor();
            Intrinsics.checkNotNull(infiniEditor2);
            IComposerService.DefaultImpls.startEditor$default(iComposerService, (Activity) context, infiniEditor2, it.getPublish(), it.getBizData(), null, null, null, CreationDslKt.callback(new ALambdaS0S1600200_12((Aweme) aLambdaS0S1800100_12.l1, (ShareVideoToStoryModel) aLambdaS0S1800100_12.l7, (ShareVideoToStoryModel) aLambdaS0S1800100_12.l8, (C530350KkI) null, aLambdaS0S1800100_12.j9, jCurrentTimeMillis, it, aLambdaS0S1800100_12.s0, (VideoShareToDailyListener) aLambdaS0S1800100_12.l2, 2)), null, 288, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1800100_12(AtomicBoolean atomicBoolean, long j, IComposerService iComposerService, Context context, Aweme aweme, ShareVideoToStoryModel shareVideoToStoryModel, ShareVideoToStoryModel shareVideoToStoryModel2, C530350KkI c530350KkI, String str, VideoShareToDailyListener videoShareToDailyListener, int i) {
        super(1);
        this.$t = i;
        this.l3 = atomicBoolean;
        this.j9 = j;
        this.l4 = iComposerService;
        this.l5 = context;
        this.l1 = aweme;
        this.l7 = shareVideoToStoryModel;
        this.l8 = shareVideoToStoryModel2;
        this.s0 = str;
        this.l2 = videoShareToDailyListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1800100_12(AtomicBoolean atomicBoolean, long j, IVideoComposerService iVideoComposerService, Context context, Aweme aweme, ShareVideoToStoryModel shareVideoToStoryModel, ShareVideoToStoryModel shareVideoToStoryModel2, C530350KkI c530350KkI, String str, VideoShareToDailyListener videoShareToDailyListener, int i) {
        super(1);
        this.$t = i;
        this.l3 = atomicBoolean;
        this.j9 = j;
        this.l8 = iVideoComposerService;
        this.l4 = context;
        this.l1 = aweme;
        this.l6 = shareVideoToStoryModel;
        this.l7 = shareVideoToStoryModel2;
        this.s0 = str;
        this.l2 = videoShareToDailyListener;
    }
}
