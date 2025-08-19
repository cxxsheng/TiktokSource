package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterReeditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS0S3411000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i8;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;
    public String s2;
    public boolean z7;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3411000_18 aLambdaS0S3411000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS0S3411000_18.l6).LIZ();
        eventMapBuilderLIZ.appendParam("duration", System.currentTimeMillis() - ((ChapterMob) aLambdaS0S3411000_18.l6).LIZJ);
        eventMapBuilderLIZ.appendParam("action_type", aLambdaS0S3411000_18.s0);
        eventMapBuilderLIZ.appendParam("entrance_text", aLambdaS0S3411000_18.s2);
        if (aLambdaS0S3411000_18.z7) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderLIZ.appendParam("is_knowledge_point", str);
        eventMapBuilderLIZ.appendParam("chapter_num", aLambdaS0S3411000_18.i8);
        eventMapBuilderLIZ.appendParam("group_id", aLambdaS0S3411000_18.s1);
        Boolean bool = (Boolean) aLambdaS0S3411000_18.l3;
        Boolean bool2 = (Boolean) aLambdaS0S3411000_18.l4;
        Boolean bool3 = (Boolean) aLambdaS0S3411000_18.l5;
        if (bool != null) {
            eventMapBuilderLIZ.appendParam("is_with_chapter_summary", bool.booleanValue() ? 1 : 0);
        }
        if (bool2 != null) {
            eventMapBuilderLIZ.appendParam("is_with_video_summary", bool2.booleanValue() ? 1 : 0);
        }
        if (bool3 != null) {
            eventMapBuilderLIZ.appendParam("is_with_chapter", bool3.booleanValue() ? 1 : 0);
        }
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3411000_18 aLambdaS0S3411000_18, Object obj) {
        int iIntValue;
        String str;
        InfiniChapterEditData infiniChapterEditData;
        ChapterReeditData chapterReeditData;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS0S3411000_18.l6).LIZ();
        eventMapBuilderLIZ.appendParam("duration", System.currentTimeMillis() - ((ChapterMob) aLambdaS0S3411000_18.l6).LIZJ);
        Integer chapterType = ((ChapterMob) aLambdaS0S3411000_18.l6).LIZ.getDraftChapter().getChapterType();
        if (chapterType != null) {
            iIntValue = chapterType.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderLIZ.appendParam("chapter_showtype", iIntValue);
        eventMapBuilderLIZ.appendParam("action_type", aLambdaS0S3411000_18.s0);
        eventMapBuilderLIZ.appendParam("entrance_text", aLambdaS0S3411000_18.s2);
        if (aLambdaS0S3411000_18.z7) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderLIZ.appendParam("is_knowledge_point", str);
        eventMapBuilderLIZ.appendParam("chapter_num", aLambdaS0S3411000_18.i8);
        eventMapBuilderLIZ.appendParam("group_id", aLambdaS0S3411000_18.s1);
        Boolean bool = (Boolean) aLambdaS0S3411000_18.l3;
        Boolean bool2 = (Boolean) aLambdaS0S3411000_18.l4;
        Boolean bool3 = (Boolean) aLambdaS0S3411000_18.l5;
        ChapterMob chapterMob = (ChapterMob) aLambdaS0S3411000_18.l6;
        if (bool != null) {
            eventMapBuilderLIZ.appendParam("is_with_chapter_summary", bool.booleanValue() ? 1 : 0);
        }
        if (bool2 != null) {
            eventMapBuilderLIZ.appendParam("is_with_video_summary", bool2.booleanValue() ? 1 : 0);
        }
        if (bool3 != null) {
            eventMapBuilderLIZ.appendParam("is_with_chapter", bool3.booleanValue() ? 1 : 0);
        }
        IChapterEditData iChapterEditData = chapterMob.LIZ;
        if ((iChapterEditData instanceof InfiniChapterEditData) && (infiniChapterEditData = (InfiniChapterEditData) iChapterEditData) != null && (chapterReeditData = infiniChapterEditData.getChapterReeditData()) != null) {
            String aid = chapterReeditData.getAid();
            if (aid != null) {
                eventMapBuilderLIZ.appendParam("group_id", aid);
            }
            Integer numIsReEdit = chapterReeditData.isReEdit();
            if (numIsReEdit != null) {
                eventMapBuilderLIZ.appendParam("is_re_edit", numIsReEdit.intValue());
            }
            String chapterSource = chapterReeditData.getChapterSource();
            if (chapterSource != null) {
                eventMapBuilderLIZ.appendParam("chapter_source", chapterSource);
            }
        }
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3411000_18(ChapterMob chapterMob, String str, String str2, boolean z, int i, String str3, Boolean bool, Boolean bool2, Boolean bool3, int i2) {
        super(1);
        this.$t = i2;
        this.l6 = chapterMob;
        this.s0 = str;
        this.s2 = str2;
        this.z7 = z;
        this.i8 = i;
        this.s1 = str3;
        this.l3 = bool;
        this.l4 = bool2;
        this.l5 = bool3;
    }
}
