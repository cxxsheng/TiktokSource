package kotlin.jvm.internal;

import X.C0S1H;
import X.C701690RXo;
import X.C712410RqG;
import X.C715660RvV;
import X.C715700RvZ;
import X.C733600SjL;
import X.InterfaceC734140SkD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniPublishMusicPanelComponent;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS8S0202000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0202000_17 aLambdaS8S0202000_17, Object obj) {
        InterfaceC734140SkD it = (InterfaceC734140SkD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<C733600SjL> listTG = it.TG();
        List list = (List) aLambdaS8S0202000_17.l0;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listTG) {
            C733600SjL c733600SjL = (C733600SjL) obj2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((BaseStickerParams) it2.next()).getUuid());
            }
            if (arrayList2.contains(c733600SjL.L.LIZIZ.getUuid())) {
                arrayList.add(obj2);
            }
        }
        int i = aLambdaS8S0202000_17.i3;
        int i2 = aLambdaS8S0202000_17.i2;
        Pair<Integer, Integer> pair = (Pair) aLambdaS8S0202000_17.l1;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((C733600SjL) it3.next()).L0.LJJIIJ(i, i2, pair, TextTemplateStickerTransformOpt.LIZ(), true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS8S0202000_17 aLambdaS8S0202000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        if (((MultiEditVideoRecordData) aLambdaS8S0202000_17.l0) != null) {
            if (aLambdaS8S0202000_17.i2 > ((C0S1H) aLambdaS8S0202000_17.l1).getDuration()) {
                ((C0S1H) aLambdaS8S0202000_17.l1).getDuration();
            }
            MusicBgmParams musicBgmParamsLJJLI = editorPro.LJFF().LJJLI();
            if (musicBgmParamsLJJLI != null) {
                MultiEditVideoRecordData multiEditVideoRecordData = (MultiEditVideoRecordData) aLambdaS8S0202000_17.l0;
                long j = multiEditVideoRecordData.musicTrimIn;
                long j2 = multiEditVideoRecordData.musicDuration;
                if (j >= 0 && j2 >= 0) {
                    musicBgmParamsLJJLI.LIZLLL = j;
                    musicBgmParamsLJJLI.LJ = j2;
                }
                musicBgmParamsLJJLI.LJIILLIIL = multiEditVideoRecordData.isSoundLoop;
                musicBgmParamsLJJLI.LJI = -2L;
                editorPro.LJFF().LJJJJI(musicBgmParamsLJJLI);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0202000_17 aLambdaS8S0202000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((InfiniMusicPanelComponent) aLambdaS8S0202000_17.l1).B.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InfiniMusicPanelComponent) aLambdaS8S0202000_17.l1).B.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniMusicPanelComponent) aLambdaS8S0202000_17.l1).B));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniMusicPanelComponent) aLambdaS8S0202000_17.l1).B));
        int i = 1;
        creativeMobEvent.appendParam("is_multi_content", 1);
        if (aLambdaS8S0202000_17.i3 <= 0) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_edit", i);
        creativeMobEvent.appendParam("music_edit_duration", aLambdaS8S0202000_17.i2);
        creativeMobEvent.appendParam("is_edit", ((C715660RvV) aLambdaS8S0202000_17.l0).LJFF ? 1 : 0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("music_id", ((InfiniMusicPanelComponent) aLambdaS8S0202000_17.l1).B.getEditorData().getAudioData().getMusicId());
        if (((C715660RvV) aLambdaS8S0202000_17.l0).LJIIIIZZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_click_blank_space", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0202000_17 aLambdaS8S0202000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((InfiniMusicPanelComponent) aLambdaS8S0202000_17.l1).B.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InfiniMusicPanelComponent) aLambdaS8S0202000_17.l1).B.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniMusicPanelComponent) aLambdaS8S0202000_17.l1).B));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniMusicPanelComponent) aLambdaS8S0202000_17.l1).B));
        int i = 1;
        creativeMobEvent.appendParam("is_multi_content", 1);
        if (aLambdaS8S0202000_17.i3 <= 0) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_edit", i);
        creativeMobEvent.appendParam("music_edit_duration", aLambdaS8S0202000_17.i2);
        creativeMobEvent.appendParam("is_edit", ((C715660RvV) aLambdaS8S0202000_17.l0).LJFF ? 1 : 0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("music_id", ((InfiniMusicPanelComponent) aLambdaS8S0202000_17.l1).B.getEditorData().getAudioData().getMusicId());
        if (((C715660RvV) aLambdaS8S0202000_17.l0).LJIIIIZZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_click_blank_space", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S0202000_17 aLambdaS8S0202000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((InfiniPublishMusicPanelComponent) aLambdaS8S0202000_17.l1).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InfiniPublishMusicPanelComponent) aLambdaS8S0202000_17.l1).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniPublishMusicPanelComponent) aLambdaS8S0202000_17.l1).getCreationData()));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniPublishMusicPanelComponent) aLambdaS8S0202000_17.l1).getCreationData()));
        int i = 1;
        creativeMobEvent.appendParam("is_multi_content", 1);
        if (aLambdaS8S0202000_17.i3 <= 0) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_edit", i);
        creativeMobEvent.appendParam("music_edit_duration", aLambdaS8S0202000_17.i2);
        creativeMobEvent.appendParam("is_edit", ((C715660RvV) aLambdaS8S0202000_17.l0).LJFF ? 1 : 0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("music_id", ((InfiniPublishMusicPanelComponent) aLambdaS8S0202000_17.l1).getCreationData().getEditorData().getAudioData().getMusicId());
        if (((C715660RvV) aLambdaS8S0202000_17.l0).LJIIIIZZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_click_blank_space", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS8S0202000_17 aLambdaS8S0202000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((InfiniPublishMusicPanelComponent) aLambdaS8S0202000_17.l1).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InfiniPublishMusicPanelComponent) aLambdaS8S0202000_17.l1).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniPublishMusicPanelComponent) aLambdaS8S0202000_17.l1).getCreationData()));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniPublishMusicPanelComponent) aLambdaS8S0202000_17.l1).getCreationData()));
        int i = 1;
        creativeMobEvent.appendParam("is_multi_content", 1);
        if (aLambdaS8S0202000_17.i3 <= 0) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_edit", i);
        creativeMobEvent.appendParam("music_edit_duration", aLambdaS8S0202000_17.i2);
        creativeMobEvent.appendParam("is_edit", ((C715660RvV) aLambdaS8S0202000_17.l0).LJFF ? 1 : 0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("music_id", ((InfiniPublishMusicPanelComponent) aLambdaS8S0202000_17.l1).getCreationData().getEditorData().getAudioData().getMusicId());
        if (((C715660RvV) aLambdaS8S0202000_17.l0).LJIIIIZZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_click_blank_space", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS8S0202000_17 aLambdaS8S0202000_17, Object obj) {
        int i;
        String mid;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((C715700RvZ) aLambdaS8S0202000_17.l1).E0().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((C715700RvZ) aLambdaS8S0202000_17.l1).E0().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII(((C715700RvZ) aLambdaS8S0202000_17.l1).E0()));
        creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ(((C715700RvZ) aLambdaS8S0202000_17.l1).E0()));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(((C715700RvZ) aLambdaS8S0202000_17.l1).E0()));
        if (aLambdaS8S0202000_17.i3 > 0) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_edit", i);
        creativeMobEvent.appendParam("music_edit_duration", aLambdaS8S0202000_17.i2);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("is_edit", ((C715660RvV) aLambdaS8S0202000_17.l0).LJFF ? 1 : 0);
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic == null || (mid = aVMusic.getMid()) == null) {
            mid = "";
        }
        creativeMobEvent.appendParam("music_id", mid);
        creativeMobEvent.appendParam("is_merge", VideoPublishEditModelExtKt.LJJLIIIJILLIZJL(((C715700RvZ) aLambdaS8S0202000_17.l1).E0()) ? 1 : 0);
        if (((C715660RvV) aLambdaS8S0202000_17.l0).LJIIIIZZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_click_blank_space", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS8S0202000_17 aLambdaS8S0202000_17, Object obj) {
        int i;
        String mid;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((C715700RvZ) aLambdaS8S0202000_17.l1).E0().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((C715700RvZ) aLambdaS8S0202000_17.l1).E0().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII(((C715700RvZ) aLambdaS8S0202000_17.l1).E0()));
        creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ(((C715700RvZ) aLambdaS8S0202000_17.l1).E0()));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(((C715700RvZ) aLambdaS8S0202000_17.l1).E0()));
        if (aLambdaS8S0202000_17.i3 > 0) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_edit", i);
        creativeMobEvent.appendParam("music_edit_duration", aLambdaS8S0202000_17.i2);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("is_edit", ((C715660RvV) aLambdaS8S0202000_17.l0).LJFF ? 1 : 0);
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic == null || (mid = aVMusic.getMid()) == null) {
            mid = "";
        }
        creativeMobEvent.appendParam("music_id", mid);
        creativeMobEvent.appendParam("is_merge", VideoPublishEditModelExtKt.LJJLIIIJILLIZJL(((C715700RvZ) aLambdaS8S0202000_17.l1).E0()) ? 1 : 0);
        if (((C715660RvV) aLambdaS8S0202000_17.l0).LJIIIIZZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_click_blank_space", str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S0202000_17(List list, List<? extends BaseStickerParams> list2, int i, int i2, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.l0 = list;
        this.i3 = list2;
        this.i2 = i;
        this.l1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0202000_17(MultiEditVideoRecordData multiEditVideoRecordData, int i, C0S1H c0s1h, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = multiEditVideoRecordData;
        this.i2 = i;
        this.l1 = c0s1h;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0202000_17(InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent, int i, int i2, C715660RvV c715660RvV, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = infiniPublishMusicPanelComponent;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = c715660RvV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0202000_17(C715700RvZ c715700RvZ, int i, int i2, C715660RvV c715660RvV, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = c715700RvZ;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = c715660RvV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0202000_17(InfiniMusicPanelComponent infiniMusicPanelComponent, int i, int i2, C715660RvV c715660RvV, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = infiniMusicPanelComponent;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = c715660RvV;
    }
}
