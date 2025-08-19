package kotlin.jvm.internal;

import X.C0S6T;
import X.C0SRG;
import X.C0TT5;
import X.C1G59;
import X.C2268221DjV;
import X.C527300KfN;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPFILLMODE;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.draft.service.DraftToRecordNavigator;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public class ALambdaS87S1300000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS87S1300000_18 aLambdaS87S1300000_18) {
        int i;
        Pair pair;
        String str;
        Map<String, String> linkedHashMap;
        CreativeMonitorExperiment.LJII("save_draft_notice_click", new ALambdaS53S1000000_2(aLambdaS87S1300000_18.s0, 5));
        C0TT5 c0tt5 = (C0TT5) aLambdaS87S1300000_18.l2;
        Activity activity = (Activity) aLambdaS87S1300000_18.l1;
        Map map = (Map) aLambdaS87S1300000_18.l3;
        c0tt5.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        AVMusic aVMusic = c0tt5.LIZIZ;
        String str2 = null;
        if (aVMusic != null && aVMusic.isLocalMusic()) {
            pair = new Pair(null, 0);
        } else {
            AVMusic aVMusic2 = c0tt5.LIZIZ;
            if (aVMusic2 != null) {
                aVMusic2.setMusicPriority(99);
                aVMusic2.musicType = 1;
            }
            AVMusic aVMusic3 = c0tt5.LIZIZ;
            if (aVMusic3 != null) {
                i = c0tt5.LIZJ;
            } else {
                i = 0;
            }
            pair = new Pair(aVMusic3, Integer.valueOf(i));
        }
        AVMusic aVMusic4 = (AVMusic) pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        String str3 = c0tt5.LIZLLL;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3) && !TextUtils.equals(str3, "0")) {
            str = c0tt5.LIZLLL;
        } else {
            str = null;
        }
        if (map != null) {
            str2 = (String) map.get("shoot_way");
        }
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        CurPlayVideoRecord curPlayVideoRecord = CurPlayVideoRecord.INSTANCE;
        String videoId = curPlayVideoRecord.getVideoId();
        Intrinsics.checkNotNullExpressionValue(videoId, "getVideoId(...)");
        linkedHashMap.put("from_group_id", videoId);
        String videoId2 = c0tt5.LJFF;
        if (videoId2 == null) {
            videoId2 = curPlayVideoRecord.getVideoId();
        }
        Intrinsics.checkNotNull(videoId2);
        linkedHashMap.put("last_group_id", videoId2);
        DraftToRecordNavigator draftToRecordNavigator = new DraftToRecordNavigator(c0tt5.LIZ, aVMusic4, Integer.valueOf(iIntValue), str, null, c0tt5.LJ, str2);
        draftToRecordNavigator.LJIIIIZZ = true;
        draftToRecordNavigator.LIZ(activity, linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS87S1300000_18 aLambdaS87S1300000_18) {
        Integer numValueOf;
        NPDynamicSlotInfo nPDynamicSlotInfo;
        NLEEditor nLEEditorLIZ = (NLEEditor) aLambdaS87S1300000_18.l3;
        if (nLEEditorLIZ == null) {
            nLEEditorLIZ = C0SRG.LIZ();
        }
        InfiniPackData infiniPackData = (InfiniPackData) aLambdaS87S1300000_18.l1;
        GenericTemplate genericTemplate = (GenericTemplate) aLambdaS87S1300000_18.l2;
        String str = aLambdaS87S1300000_18.s0;
        nLEEditorLIZ.LJIILIIL(infiniPackData.getNleString());
        if (!CoverFusionExperiment.INSTANCE.coverEditEnable()) {
            NPApplyTarget nPApplyTarget = new NPApplyTarget(nLEEditorLIZ.LJIIIZ());
            nPApplyTarget.setNPFillMode(NPFILLMODE.NPFill_Crop_Rotation);
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            ArrayList<NPDynamicSlotInfo> arrayListLJJIIJZLJL = appGenericTemplateService.LJJIIJZLJL(nPApplyTarget, genericTemplate, false);
            C0S6T c0s6t = C0S6T.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replaceNlePath:mutableSlotInfos.size=");
            if (arrayListLJJIIJZLJL != null) {
                numValueOf = Integer.valueOf(arrayListLJJIIJZLJL.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb));
            if (arrayListLJJIIJZLJL != null && (nPDynamicSlotInfo = (NPDynamicSlotInfo) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJIIJZLJL)) != null) {
                nPDynamicSlotInfo.setResourcePath(str);
                nPDynamicSlotInfo.setResourceType(NLEResType.IMAGE);
                Pair<Integer, Integer> pairLIZJ = C527300KfN.LIZJ(str);
                nPDynamicSlotInfo.setResourceWidth(pairLIZJ.getFirst().intValue());
                nPDynamicSlotInfo.setResourceHeight(pairLIZJ.getSecond().intValue());
                C2268221DjV.LIZ().LJJJLZIJ();
                appGenericTemplateService.LJJJJIZL(nPApplyTarget, genericTemplate, nPDynamicSlotInfo);
            }
        }
        nLEEditorLIZ.LIZJ();
        nLEEditorLIZ.LJFF();
        nLEEditorLIZ.LJIJ(0L, 0L);
        ((InfiniPackData) aLambdaS87S1300000_18.l1).setNleString(nLEEditorLIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS87S1300000_18(C0TT5 c0tt5, C0TT5 c0tt52, Activity activity, Map<String, String> map, String str) {
        super(0);
        this.$t = str;
        this.l2 = c0tt5;
        this.l1 = c0tt52;
        this.l3 = activity;
        this.s0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S1300000_18(NLEEditor nLEEditor, InfiniPackData infiniPackData, GenericTemplate genericTemplate, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = nLEEditor;
        this.l1 = infiniPackData;
        this.l2 = genericTemplate;
        this.s0 = str;
    }
}
