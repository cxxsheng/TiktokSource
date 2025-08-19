package kotlin.jvm.internal;

import X.C0SG2;
import X.C0SN9;
import X.C0SPH;
import X.C0SQD;
import X.C0SSA;
import X.C2268221DjV;
import X.C500380Jd3;
import X.C620802Nn;
import X.C710490RnA;
import X.C712020Rpd;
import X.C721270SAw;
import X.C722500SFp;
import X.C724450SNc;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.holder.VideoTrackHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS13S0220000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S0220000_17 aLambdaS13S0220000_17) {
        double dCeil;
        String str = ((TrackPanel) aLambdaS13S0220000_17.l1).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePlayState ");
        sb.append((C724450SNc) aLambdaS13S0220000_17.l0);
        sb.append(' ');
        C721270SAw.LIZIZ(str, StringBuilderCache.release(sb));
        long j = 1000;
        long j2 = ((C724450SNc) aLambdaS13S0220000_17.l0).LIZ / j;
        int scrollX = ((TrackPanel) aLambdaS13S0220000_17.l1).LJI(R.id.jjz).getScrollX();
        if (scrollX != ((int) ((TrackPanel) aLambdaS13S0220000_17.l1).LJJI(j2))) {
            if (aLambdaS13S0220000_17.z3) {
                float fLJJI = ((TrackPanel) aLambdaS13S0220000_17.l1).LJJI(j2) - scrollX;
                if (fLJJI <= 0.0f) {
                    dCeil = Math.floor(fLJJI);
                } else {
                    dCeil = Math.ceil(fLJJI);
                }
                ((C0SSA) ((TrackPanel) aLambdaS13S0220000_17.l1).LJI(R.id.wyt)).LJLL((int) dCeil);
            } else {
                ((C0SSA) ((TrackPanel) aLambdaS13S0220000_17.l1).LJI(R.id.wyt)).H((int) ((TrackPanel) aLambdaS13S0220000_17.l1).LJJI(j2));
            }
        }
        VideoTrackHolder videoTrackHolder = ((TrackPanel) aLambdaS13S0220000_17.l1).getVideoTrackHolder();
        if (videoTrackHolder != null) {
            VideoTrackHolder.LIZLLL(videoTrackHolder, ((TrackPanel) aLambdaS13S0220000_17.l1).LJI(R.id.jjz).getScrollX(), false, false, 6);
        }
        ((TrackPanel) aLambdaS13S0220000_17.l1).setTimestamp(j2);
        C0SQD trackPanelActionListener = ((TrackPanel) aLambdaS13S0220000_17.l1).getTrackPanelActionListener();
        if (trackPanelActionListener != null) {
            trackPanelActionListener.LJJJLZIJ(new C0SN9(((TrackPanel) aLambdaS13S0220000_17.l1).getTimestamp() * j, 0.0f, 0.0f, aLambdaS13S0220000_17.z2, false, 94));
        }
        TrackPanel.LJJIIJZLJL((TrackPanel) aLambdaS13S0220000_17.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0220000_17 aLambdaS13S0220000_17) {
        C2268221DjV.LIZ().LJJJZ();
        DraftMobService draftMobService = DraftMobService.LIZ;
        String creationId = ((InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        draftMobService.LIZIZ(creationId);
        if (!aLambdaS13S0220000_17.z2) {
            ((InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1).E0().LJIIJ(null, C0SG2.LIZ);
            ((InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1).A.setValue(C722500SFp.LIZ(new Exception("music url not available")));
            ((InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1).getCreationData().getAdvanceEditorModel().setAdvanceBgm(null);
            C0SPH c0sphU0 = ((InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1).u0();
            if (c0sphU0 != null) {
                c0sphU0.hB0(((InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1).D0().r5());
            }
        } else if (aLambdaS13S0220000_17.z3) {
            InfiniMusicPreloadComponent infiniMusicPreloadComponent = (InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1;
            List list = (List) aLambdaS13S0220000_17.l0;
            NLEModel nleModel = infiniMusicPreloadComponent.D0().r5().getEditor().LIZ.LJIIIZ();
            NLEEditor nLEEditor = infiniMusicPreloadComponent.D0().r5().getEditor().LIZ;
            if (!TextUtils.isEmpty(infiniMusicPreloadComponent.D0().r5().getData().getNleString())) {
                if (list != null) {
                    for (Object obj : list) {
                        Intrinsics.checkNotNull(nleModel);
                        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((ArrayList) C710490RnA.LIZ(nleModel)).iterator();
                        while (it.hasNext()) {
                            NLETrack nLETrack = (NLETrack) it.next();
                            if (Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), "BGM") || Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), "EDITOR_MUSIC")) {
                                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
                                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                                ArrayList arrayList2 = new ArrayList();
                                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                                while (it2.hasNext()) {
                                    NLETrackSlot next = it2.next();
                                    if (Intrinsics.areEqual(next.getExtra("slot_extra_music_id"), obj)) {
                                        arrayList2.add(next);
                                    }
                                }
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    arrayList.add(new Pair(it3.next(), nLETrack));
                                }
                            }
                        }
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            Pair pair = (Pair) it4.next();
                            NLETrackSlot nLETrackSlot = (NLETrackSlot) pair.getFirst();
                            NLETrack nLETrack2 = (NLETrack) pair.getSecond();
                            nLETrack2.LJL(nLETrackSlot);
                            if (nLETrack2.LJJLIIIJLLLLLLLZ().size() == 0) {
                                nleModel.LJJLIIIJLLLLLLLZ(nLETrack2);
                            }
                        }
                    }
                }
                C620802Nn.LIZ(new ALambdaS848S0100000_17(nLEEditor, 620));
                infiniMusicPreloadComponent.D0().r5().LIZ(false);
                C0SPH c0sphU02 = infiniMusicPreloadComponent.u0();
                if (c0sphU02 != null) {
                    c0sphU02.hB0(infiniMusicPreloadComponent.D0().r5());
                }
            }
            ((InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1).getCreationData().getAdvanceEditorModel().setAdvanceMusicTrackJson(((InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1).D0().r5().getEditor().LJIIJJI().LLIIIJ(null, CollectionsKt__CollectionsKt.listOf((Object[]) new AudioParams.Type[]{AudioParams.Type.BGM, AudioParams.Type.EDITOR_MUSIC})));
        } else {
            C0SPH c0sphU03 = ((InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1).u0();
            if (c0sphU03 != null) {
                c0sphU03.hB0(((InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1).D0().r5());
            }
            ((InfiniMusicPreloadComponent) aLambdaS13S0220000_17.l1).getCreationData().getAdvanceEditorModel().setAdvanceMusicTrackJson(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0220000_17(TrackPanel trackPanel, C724450SNc c724450SNc, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l1 = trackPanel;
        this.l0 = c724450SNc;
        this.z3 = z;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S0220000_17(InfiniMusicPreloadComponent infiniMusicPreloadComponent, InfiniMusicPreloadComponent infiniMusicPreloadComponent2, boolean z, boolean z2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = infiniMusicPreloadComponent;
        this.z2 = infiniMusicPreloadComponent2;
        this.z3 = z;
        this.l0 = z2;
    }
}
