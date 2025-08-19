package kotlin.jvm.internal;

import X.C0SGV;
import X.C0SHL;
import X.C0SMR;
import X.C0U4F;
import X.C500380Jd3;
import X.C712410RqG;
import X.C712550RqU;
import X.C722850SGy;
import X.C722920SHf;
import X.C723400SJb;
import X.C723410SJc;
import X.C723430SJe;
import X.C723440SJf;
import X.C731010SfA;
import X.C744510T2g;
import X.InterfaceC741090SvQ;
import X.InterfaceC741680SwN;
import X.InterfaceC744940T3x;
import Y.ACallableS52S0101000_17;
import Y.AContinuationS303S0200000_17;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackMV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.ktv.AudioInterval;
import com.ss.android.ugc.aweme.ktv.KtvAudioParam;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.text.view.InfiniNewTextTemplateListAdapter;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.edit.HashTagStickerEditScene;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.android.editor.components.base.model.SelectedMusicInfo;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.editorfactory.VEVideoEditorMvImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS68S0201000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(int i, InterfaceC744940T3x interfaceC744940T3x, Boolean bool, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = interfaceC744940T3x;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS68S0201000_17(int i, int i2, InterfaceC744940T3x interfaceC744940T3x, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = interfaceC744940T3x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(InterfaceC741680SwN interfaceC741680SwN, int i, StickerContainer stickerContainer, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = interfaceC741680SwN;
        this.i2 = i;
        this.l0 = stickerContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS68S0201000_17(Rect rect, Rect rect2, int i, Function1<? super float[], Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = rect;
        this.i2 = rect2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(InfiniNewTextTemplateListAdapter infiniNewTextTemplateListAdapter, int i, RecyclerView.ViewHolder viewHolder, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = infiniNewTextTemplateListAdapter;
        this.i2 = i;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(NLEEditorContext nLEEditorContext, int i, InterfaceC744940T3x interfaceC744940T3x, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = nLEEditorContext;
        this.i2 = i;
        this.l0 = interfaceC744940T3x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(VEPreviewMusicParams vEPreviewMusicParams, int i, VEVideoEditorMvImpl vEVideoEditorMvImpl, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = vEPreviewMusicParams;
        this.i2 = i;
        this.l1 = vEVideoEditorMvImpl;
    }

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
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        HashTagStickerEditScene hashTagStickerEditScene = (HashTagStickerEditScene) aLambdaS68S0201000_17.l1;
        C0U4F c0u4f = (C0U4F) aLambdaS68S0201000_17.l0;
        Integer numValueOf = Integer.valueOf(aLambdaS68S0201000_17.i2);
        hashTagStickerEditScene.getClass();
        HashTagStickerEditScene.LLJJIJIL(creativeMobEvent, c0u4f, numValueOf);
        ((HashTagStickerEditScene) aLambdaS68S0201000_17.l1).LLJJIJIIJIL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        HashTagStickerEditScene hashTagStickerEditScene = (HashTagStickerEditScene) aLambdaS68S0201000_17.l1;
        C0U4F c0u4f = (C0U4F) aLambdaS68S0201000_17.l0;
        Integer numValueOf = Integer.valueOf(aLambdaS68S0201000_17.i2);
        hashTagStickerEditScene.getClass();
        HashTagStickerEditScene.LLJJIJIL(creativeMobEvent, c0u4f, numValueOf);
        ((HashTagStickerEditScene) aLambdaS68S0201000_17.l1).LLJJIJIIJIL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        final C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        final VEPreviewMusicParams vEPreviewMusicParams = (VEPreviewMusicParams) aLambdaS68S0201000_17.l0;
        final int i = aLambdaS68S0201000_17.i2;
        Task.callInBackground(new Callable() { // from class: X.0Rrw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ArrayList<NLETrack> arrayListLJJLIIIJL;
                NLEResourceNode nLEResourceNodeLJLJL;
                String strLIZ = C2315151Fd0.LIZ();
                NLEModel nLEModelLJIIIZ = editorPro.LIZ.LJIIIZ();
                if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null) {
                    Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                    while (it.hasNext()) {
                        NLETrackMV nLETrackMVLJLJJLL = NLETrackMV.LJLJJLL(it.next());
                        if (nLETrackMVLJLJJLL != null && (nLEResourceNodeLJLJL = nLETrackMVLJLJJLL.LJLJL()) != null) {
                            nLEResourceNodeLJLJL.LJIILJJIL(strLIZ);
                        }
                    }
                }
                MusicBgmParams musicBgmParams = new MusicBgmParams();
                VEPreviewMusicParams vEPreviewMusicParams2 = vEPreviewMusicParams;
                int i2 = i;
                musicBgmParams.LJIIZILJ = MusicBgmParams.MVType.MV_ALGORITHM;
                musicBgmParams.LIZIZ = vEPreviewMusicParams2.a;
                musicBgmParams.LJII = vEPreviewMusicParams2.e;
                musicBgmParams.LJFF = 0L;
                long j = i2;
                musicBgmParams.LJI = j;
                musicBgmParams.LIZLLL = vEPreviewMusicParams2.b;
                musicBgmParams.LJ = j;
                editorPro.LJFF().LJJJJI(null);
                editorPro.LJFF().LJJJJI(musicBgmParams);
                return Boolean.TRUE;
            }
        }).continueWith(new AContinuationS303S0200000_17((VEVideoEditorMvImpl) aLambdaS68S0201000_17.l1, (VEPreviewMusicParams) aLambdaS68S0201000_17.l0, 5), Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (TextUtils.equals(it.getEffectId(), ((Effect) aLambdaS68S0201000_17.l0).getEffectId())) {
            Task.call(new ACallableS52S0101000_17((C723430SJe) aLambdaS68S0201000_17.l1, aLambdaS68S0201000_17.i2, 0), Task.UI_THREAD_EXECUTOR);
        }
        ((C723430SJe) aLambdaS68S0201000_17.l1).h = -1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (TextUtils.equals(it.getEffectId(), ((Effect) aLambdaS68S0201000_17.l0).getEffectId())) {
            Task.call(new ACallableS52S0101000_17((C723400SJb) aLambdaS68S0201000_17.l1, aLambdaS68S0201000_17.i2, 1), Task.UI_THREAD_EXECUTOR);
        }
        ((C723400SJb) aLambdaS68S0201000_17.l1).n = aLambdaS68S0201000_17.i2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (TextUtils.equals(it.getEffectId(), ((Effect) aLambdaS68S0201000_17.l0).getEffectId())) {
            Task.call(new ACallableS52S0101000_17((C723440SJf) aLambdaS68S0201000_17.l1, aLambdaS68S0201000_17.i2, 2), Task.UI_THREAD_EXECUTOR);
        }
        ((C723440SJf) aLambdaS68S0201000_17.l1).g = -1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        ((Ref.BooleanRef) aLambdaS68S0201000_17.l0).element = false;
        ((C723410SJc) aLambdaS68S0201000_17.l1).LLLLIL(aLambdaS68S0201000_17.i2, 2);
        ((C723410SJc) aLambdaS68S0201000_17.l1).j = aLambdaS68S0201000_17.i2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (TextUtils.equals(it.getEffectId(), ((Effect) aLambdaS68S0201000_17.l0).getEffectId())) {
            Task.call(new ACallableS52S0101000_17((C723410SJc) aLambdaS68S0201000_17.l1, aLambdaS68S0201000_17.i2, 3), Task.UI_THREAD_EXECUTOR);
        }
        ((C723410SJc) aLambdaS68S0201000_17.l1).j = aLambdaS68S0201000_17.i2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        InterfaceC741090SvQ listener = (InterfaceC741090SvQ) obj;
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.LIZLLL(C731010SfA.LIZ(((InterfaceC741680SwN) aLambdaS68S0201000_17.l1).getData(), aLambdaS68S0201000_17.i2, new ALambdaS848S0100000_17((InterfaceC741680SwN) aLambdaS68S0201000_17.l1, 523)), (StickerContainer) aLambdaS68S0201000_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        int i = aLambdaS68S0201000_17.i2;
        if (i < 0) {
            str = "back";
        } else if (i == 0) {
            str = "none";
        } else {
            str = "front";
        }
        EventMapBuilder eventMapBuilderLJJIJIIJIL = AdvancedEditMobHelperKt.LJJIJIIJIL((InterfaceC744940T3x) aLambdaS68S0201000_17.l1);
        eventMapBuilderLJJIJIIJIL.appendParam("order_type", str);
        eventMapBuilderLJJIJIIJIL.appendParam((Map<? extends String, ? extends String>) aLambdaS68S0201000_17.l0);
        eventMapBuilderLJJIJIIJIL.appendParam("original_material_duration", (String) ((Map) aLambdaS68S0201000_17.l0).get("material_duration"));
        creativeMobEvent.appendParam(eventMapBuilderLJJIJIIJIL.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS68S0201000_17 r4, java.lang.Object r5) {
        /*
            float[] r5 = (float[]) r5
            if (r5 == 0) goto L51
            java.lang.Object r0 = r4.l1
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            int r0 = r0.width()
            int r1 = r4.i2
            if (r0 >= r1) goto L51
            if (r1 == 0) goto L51
            java.lang.Object r0 = r4.l1
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            int r0 = r0.width()
            int r1 = r1 - r0
            float r3 = (float) r1
            r0 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 * r0
            int r0 = r4.i2
            float r2 = (float) r0
            r1 = 0
            r0 = r5[r1]
            float r2 = r2 * r0
            float r2 = r2 - r3
            java.lang.Object r0 = r4.l1
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            int r0 = r0.width()
            float r0 = (float) r0
            float r2 = r2 / r0
            r5[r1] = r2
            int r0 = r4.i2
            float r2 = (float) r0
            r1 = 2
            r0 = r5[r1]
            float r2 = r2 * r0
            float r2 = r2 - r3
            java.lang.Object r0 = r4.l1
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            int r0 = r0.width()
            float r0 = (float) r0
            float r2 = r2 / r0
            r5[r1] = r2
            java.lang.Object r0 = r4.l0
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r5)
        L4e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L51:
            java.lang.Object r0 = r4.l0
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r5)
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS68S0201000_17.invoke$10(kotlin.jvm.internal.ALambdaS68S0201000_17, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        Pair pair = (Pair) obj;
        if (((InfiniNewTextTemplateListAdapter) aLambdaS68S0201000_17.l1).c == ((Number) pair.getFirst()).intValue() && aLambdaS68S0201000_17.i2 - 1 == ((Number) pair.getSecond()).intValue()) {
            ((C744510T2g) ((RecyclerView.ViewHolder) aLambdaS68S0201000_17.l0)).b.setVisibility(0);
        } else {
            ((C744510T2g) ((RecyclerView.ViewHolder) aLambdaS68S0201000_17.l0)).b.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str2 = String.format("#%08X", Arrays.copyOf(new Object[]{Long.valueOf(4294967295L & aLambdaS68S0201000_17.i2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        creativeMobEvent.appendParam("color_type", str2);
        creativeMobEvent.appendParam("enter_from", "graffiti");
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS68S0201000_17.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS68S0201000_17.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((InterfaceC744940T3x) aLambdaS68S0201000_17.l1).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC744940T3x) aLambdaS68S0201000_17.l1).getContentSource());
        Boolean bool = (Boolean) aLambdaS68S0201000_17.l0;
        if (bool != null) {
            if (bool.booleanValue()) {
                str = "auto";
            } else {
                str = "click";
            }
            creativeMobEvent.appendParam("enter_method", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        int i;
        InterfaceC744940T3x interfaceC744940T3x;
        EditMusicModel editMusicModelLJJIFFI;
        AVChooseMusicResult it = (AVChooseMusicResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic music = it.getMusic();
        if (music != null) {
            C722850SGy.LIZIZ(music);
        }
        SelectedMusicInfo selectedMusicInfoLIZ = C0SGV.LIZ(it);
        AVMusic music2 = it.getMusic();
        if (music2 != null) {
            i = music2.duration;
        } else {
            i = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((NLEEditorContext) aLambdaS68S0201000_17.l1).getEditor().LJJJLIIL(new C0SHL(selectedMusicInfoLIZ.getTitle(), selectedMusicInfoLIZ.getPath(), selectedMusicInfoLIZ.getMusicId(), C722920SHf.LJIIIIZZ((NLEEditorContext) aLambdaS68S0201000_17.l1) * 1000, 0L, 0L, false, it.getMusicStart() * 1000, (it.getMusicStart() + Math.min(aLambdaS68S0201000_17.i2, i)) * 1000, null, 2288), 0, CommitLevel.COMMIT);
        AdvancedEditMobHelperKt.LJIILLIIL(System.currentTimeMillis() - jCurrentTimeMillis);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("music_id = ");
        sb.append(selectedMusicInfoLIZ.getMusicId());
        AdvancedEditMobHelperKt.LJJIL(StringBuilderCache.release(sb));
        C722920SHf.LJIIIZ((NLEEditorContext) aLambdaS68S0201000_17.l1).LJ(GsonUtil.LIZIZ(new C0SMR(ActionType.ADD_AUDIO.getNameId())));
        if (it.isFromCutMusic() && (interfaceC744940T3x = (InterfaceC744940T3x) aLambdaS68S0201000_17.l0) != null && (editMusicModelLJJIFFI = interfaceC744940T3x.LJJIFFI()) != null) {
            editMusicModelLJJIFFI.setEditMusicFrom("edit_find_music");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String shootWay = ((CreationData) aLambdaS68S0201000_17.l0).getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        String creationId = ((CreationData) aLambdaS68S0201000_17.l0).getEditContextModel().getCreationId();
        if (creationId == null && (creationId = C500380Jd3.LIZ()) == null) {
            creationId = "";
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ((CreationData) aLambdaS68S0201000_17.l0));
        String contentSource = ((CreationData) aLambdaS68S0201000_17.l0).getEditReportModel().getContentSource();
        if (contentSource == null) {
            contentSource = "";
        }
        creativeMobEvent.appendParam("content_source", contentSource);
        String contentType = ((CreationData) aLambdaS68S0201000_17.l0).getEditReportModel().getContentType();
        if (contentType != null) {
            str = contentType;
        }
        creativeMobEvent.appendParam("content_type", str);
        creativeMobEvent.appendParam("duration", ((InfiniSlideSlipBottomStickerComponent) aLambdaS68S0201000_17.l1).d1().r5().getPlayDuration());
        MobUtilsKt.LJJIJIIJI(creativeMobEvent, ((InfiniSlideSlipBottomStickerComponent) aLambdaS68S0201000_17.l1).n1(), false);
        creativeMobEvent.appendParam("duration", aLambdaS68S0201000_17.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS68S0201000_17 aLambdaS68S0201000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        if (((KtvAudioParam) aLambdaS68S0201000_17.l0).getVolumeFiltersNLE().isEmpty()) {
            List<AudioInterval> timeList = ((KtvAudioParam) aLambdaS68S0201000_17.l0).getTimeList();
            KtvTuningViewModel ktvTuningViewModel = (KtvTuningViewModel) aLambdaS68S0201000_17.l1;
            KtvAudioParam ktvAudioParam = (KtvAudioParam) aLambdaS68S0201000_17.l0;
            long end = 0;
            for (AudioInterval audioInterval : timeList) {
                String audioTrackUuid = ktvAudioParam.getAudioTrackUuid();
                int i = (int) end;
                int start = (int) audioInterval.getStart();
                ktvTuningViewModel.getClass();
                String strZk1 = KtvTuningViewModel.Zk1(editorPro, audioTrackUuid, i, start, 0.0f);
                if (!TextUtils.isEmpty(strZk1)) {
                    ktvAudioParam.getVolumeFiltersNLE().add(TuplesKt.to(strZk1, Boolean.FALSE));
                }
                String strZk12 = KtvTuningViewModel.Zk1(editorPro, ktvAudioParam.getAudioTrackUuid(), (int) audioInterval.getStart(), (int) audioInterval.getEnd(), ktvAudioParam.getVolume());
                if (!TextUtils.isEmpty(strZk12)) {
                    ktvAudioParam.getVolumeFiltersNLE().add(TuplesKt.to(strZk12, Boolean.TRUE));
                }
                end = audioInterval.getEnd();
            }
            KtvTuningViewModel ktvTuningViewModel2 = (KtvTuningViewModel) aLambdaS68S0201000_17.l1;
            int i2 = aLambdaS68S0201000_17.i2;
            ktvTuningViewModel2.getClass();
            String strZk13 = KtvTuningViewModel.Zk1(editorPro, ((KtvAudioParam) aLambdaS68S0201000_17.l0).getAudioTrackUuid(), (int) end, i2, 0.0f);
            if (TextUtils.isEmpty(strZk13)) {
                ((KtvAudioParam) aLambdaS68S0201000_17.l0).getVolumeFiltersNLE().add(TuplesKt.to(strZk13, Boolean.FALSE));
            }
        } else {
            List<Pair<String, Boolean>> volumeFiltersNLE = ((KtvAudioParam) aLambdaS68S0201000_17.l0).getVolumeFiltersNLE();
            KtvTuningViewModel ktvTuningViewModel3 = (KtvTuningViewModel) aLambdaS68S0201000_17.l1;
            KtvAudioParam ktvAudioParam2 = (KtvAudioParam) aLambdaS68S0201000_17.l0;
            Iterator<T> it = volumeFiltersNLE.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (((Boolean) pair.getSecond()).booleanValue()) {
                    String audioTrackUuid2 = ktvAudioParam2.getAudioTrackUuid();
                    String str = (String) pair.getFirst();
                    float volume = ktvAudioParam2.getVolume();
                    ktvTuningViewModel3.getClass();
                    C712550RqU c712550RqU = new C712550RqU(NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER());
                    c712550RqU.LIZJ = str;
                    c712550RqU.LIZIZ = audioTrackUuid2;
                    c712550RqU.LJI = Float.valueOf(volume);
                    editorPro.LJFF().LJFF(c712550RqU);
                } else {
                    String audioTrackUuid3 = ktvAudioParam2.getAudioTrackUuid();
                    String str2 = (String) pair.getFirst();
                    ktvTuningViewModel3.getClass();
                    C712550RqU c712550RqU2 = new C712550RqU(NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER());
                    c712550RqU2.LIZJ = str2;
                    c712550RqU2.LIZIZ = audioTrackUuid3;
                    c712550RqU2.LJI = Float.valueOf(0.0f);
                    editorPro.LJFF().LJFF(c712550RqU2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(Effect effect, C723410SJc c723410SJc, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = effect;
        this.l1 = c723410SJc;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(Effect effect, C723440SJf c723440SJf, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = effect;
        this.l1 = c723440SJf;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(CreationData creationData, InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = creationData;
        this.l1 = infiniSlideSlipBottomStickerComponent;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(Effect effect, C723400SJb c723400SJb, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = effect;
        this.l1 = c723400SJb;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(KtvAudioParam ktvAudioParam, KtvTuningViewModel ktvTuningViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = ktvAudioParam;
        this.l1 = ktvTuningViewModel;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(Ref.BooleanRef booleanRef, C723410SJc c723410SJc, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = booleanRef;
        this.l1 = c723410SJc;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(Effect effect, C723430SJe c723430SJe, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = effect;
        this.l1 = c723430SJe;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0201000_17(HashTagStickerEditScene hashTagStickerEditScene, C0U4F c0u4f, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = hashTagStickerEditScene;
        this.l0 = c0u4f;
        this.i2 = i;
    }
}
