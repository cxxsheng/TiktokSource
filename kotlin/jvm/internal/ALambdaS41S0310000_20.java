package kotlin.jvm.internal;

import X.C0L7L;
import X.C1478570oTE;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.comment.edit.upload.CommentImgUploadCenter;
import com.bytedance.ies.ugc.aweme.classroom.course.ClassroomVideoManagerExtension;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS41S0310000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S0310000_20 aLambdaS41S0310000_20) {
        CommentImgUploadCenter commentImgUploadCenter = (CommentImgUploadCenter) aLambdaS41S0310000_20.l2;
        ArrayList arrayList = (ArrayList) aLambdaS41S0310000_20.l0;
        Intrinsics.checkNotNull(arrayList);
        synchronized (commentImgUploadCenter) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                commentImgUploadCenter.LIZ.remove(((C0L7L) it.next()).LIZ);
            }
        }
        CommentImgUploadCenter commentImgUploadCenter2 = (CommentImgUploadCenter) aLambdaS41S0310000_20.l2;
        ArrayList arrayList2 = (ArrayList) aLambdaS41S0310000_20.l0;
        Intrinsics.checkNotNull(arrayList2);
        commentImgUploadCenter2.LIZIZ(arrayList2, (Function1) aLambdaS41S0310000_20.l1, aLambdaS41S0310000_20.z3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS41S0310000_20 aLambdaS41S0310000_20) {
        return new LessonOperationState(new SwitchLesson((SwitchLessonType) aLambdaS41S0310000_20.l1, ((ClassroomVideoManagerExtension) aLambdaS41S0310000_20.l2).LIZ.hl1().getCurrentLesson(), (LessonState) aLambdaS41S0310000_20.l0, aLambdaS41S0310000_20.z3), null, null, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S0310000_20 aLambdaS41S0310000_20) {
        String str;
        CommentImgUploadCenter commentImgUploadCenter = (CommentImgUploadCenter) aLambdaS41S0310000_20.l2;
        if (!aLambdaS41S0310000_20.z3) {
            commentImgUploadCenter.getClass();
            GameCPLogger.LIZJ(CommentImgUploadCenter.LJFF, "ImageChooseDialogDismissEvent");
            C1478570oTE.LIZ().LIZIZ(new Object() { // from class: X.0WPV
            });
        }
        for (Map.Entry<List<String>, Function1<LinkedHashMap<String, String>, Unit>> entry : commentImgUploadCenter.LIZLLL.entrySet()) {
            List<String> imgLocalPathLists = entry.getKey();
            Function1<LinkedHashMap<String, String>, Unit> block = entry.getValue();
            Intrinsics.checkNotNullParameter(imgLocalPathLists, "imgLocalPathLists");
            Intrinsics.checkNotNullParameter(block, "block");
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
            Iterator<String> it = imgLocalPathLists.iterator();
            while (true) {
                if (it.hasNext()) {
                    String next = it.next();
                    if (!commentImgUploadCenter.LIZIZ.containsKey(next) && commentImgUploadCenter.LIZ.containsKey(next)) {
                        commentImgUploadCenter.LIZLLL.put(imgLocalPathLists, block);
                        break;
                    }
                    C0L7L c0l7l = commentImgUploadCenter.LIZIZ.get(next);
                    if (c0l7l == null || (str = c0l7l.LIZJ) == null) {
                        str = "";
                    }
                    linkedHashMap.put(next, str);
                } else {
                    commentImgUploadCenter.LIZLLL.remove(imgLocalPathLists);
                    block.invoke(linkedHashMap);
                    break;
                }
            }
        }
        ((Function1) aLambdaS41S0310000_20.l1).invoke((LinkedHashMap) aLambdaS41S0310000_20.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S0310000_20(CommentImgUploadCenter commentImgUploadCenter, CommentImgUploadCenter commentImgUploadCenter2, ArrayList<C0L7L> arrayList, Function1<? super LinkedHashMap<String, String>, Unit> function1, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l2 = commentImgUploadCenter;
        this.l0 = commentImgUploadCenter2;
        this.l1 = arrayList;
        this.z3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0310000_20(SwitchLessonType switchLessonType, ClassroomVideoManagerExtension classroomVideoManagerExtension, LessonState lessonState, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = switchLessonType;
        this.l2 = classroomVideoManagerExtension;
        this.l0 = lessonState;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S0310000_20(CommentImgUploadCenter commentImgUploadCenter, CommentImgUploadCenter commentImgUploadCenter2, boolean z, Function1<? super LinkedHashMap<String, String>, Unit> function1, LinkedHashMap<String, String> linkedHashMap) {
        super(0);
        this.$t = linkedHashMap;
        this.l2 = commentImgUploadCenter;
        this.z3 = commentImgUploadCenter2;
        this.l1 = z;
        this.l0 = function1;
    }
}
