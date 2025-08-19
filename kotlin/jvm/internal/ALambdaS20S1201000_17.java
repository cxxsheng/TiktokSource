package kotlin.jvm.internal;

import X.C712410RqG;
import X.InterfaceC738250Sqq;
import X.InterfaceC744940T3x;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerViewModel;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS20S1201000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S1201000_17 aLambdaS20S1201000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJJIJIIJIL = AdvancedEditMobHelperKt.LJJIJIIJIL((InterfaceC744940T3x) aLambdaS20S1201000_17.l2);
        eventMapBuilderLJJIJIIJIL.appendParam("pinch_type", aLambdaS20S1201000_17.s0);
        eventMapBuilderLJJIJIIJIL.appendParam("is_rotated", aLambdaS20S1201000_17.i3);
        eventMapBuilderLJJIJIIJIL.appendParam((Map<? extends String, ? extends String>) aLambdaS20S1201000_17.l1);
        creativeMobEvent.appendParam(eventMapBuilderLJJIJIIJIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S1201000_17 aLambdaS20S1201000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        String str = aLambdaS20S1201000_17.s0;
        if (str != null && Intrinsics.areEqual(str, ((EffectPointModel) ((ArrayList) aLambdaS20S1201000_17.l2).get(aLambdaS20S1201000_17.i3)).getUuid())) {
            editorPro.LIZLLL().LJIILLIIL(new String[]{aLambdaS20S1201000_17.s0});
            ((ArrayList) aLambdaS20S1201000_17.l2).remove(aLambdaS20S1201000_17.i3);
            ((AtomicBoolean) aLambdaS20S1201000_17.l1).set(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S1201000_17 aLambdaS20S1201000_17, Object obj) {
        String strRelease;
        EditMusicModel editMusicModelLJJIFFI;
        boolean z;
        String effectId;
        AVChooseMusicResult resultBean = (AVChooseMusicResult) obj;
        Intrinsics.checkNotNullParameter(resultBean, "resultBean");
        if (resultBean.isCancelCurrentMusic()) {
            ((EditLyricStickerScene) aLambdaS20S1201000_17.l2).LLJLLL().LIZ();
        }
        String str = "";
        if (TextUtils.isEmpty(resultBean.getMusicOrigin())) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("edit_page_");
            sb.append(resultBean.getMusicOrigin());
            strRelease = StringBuilderCache.release(sb);
        }
        resultBean.setMusicOrigin(strRelease);
        if (resultBean.getMusic() != null) {
            ((EditLyricStickerScene) aLambdaS20S1201000_17.l2).b.invoke().is0();
            EditLyricStickerScene editLyricStickerScene = (EditLyricStickerScene) aLambdaS20S1201000_17.l2;
            Effect effect = (Effect) aLambdaS20S1201000_17.l1;
            String str2 = aLambdaS20S1201000_17.s0;
            int i = aLambdaS20S1201000_17.i3;
            InterfaceC738250Sqq interfaceC738250SqqLLJLLL = editLyricStickerScene.LLJLLL();
            resultBean.setAddLyricSticker(false);
            interfaceC738250SqqLLJLLL.LIZJ(resultBean, editLyricStickerScene.T);
            if (effect != null && (effectId = effect.getEffectId()) != null) {
                str = effectId;
            }
            StickerMobParams stickerMobParams = new StickerMobParams("choose_music", "lyric", -1, "", "", "", str, "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
            AVMusic music = resultBean.getMusic();
            Intrinsics.checkNotNull(music);
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            editLyricStickerScene.d71(music, effect, str2, z, stickerMobParams, null);
            EditMusicModel editMusicModelLJJIFFI2 = editLyricStickerScene.jy().LIZLLL().LJZL().LJJIFFI();
            if (editMusicModelLJJIFFI2 != null) {
                editMusicModelLJJIFFI2.setSelectedFrom("edit_page_lyricsticker");
            }
            editLyricStickerScene.LLJZIJLIL().tc(true, false, true);
            EditLyricStickerViewModel editLyricStickerViewModelInvoke = ((EditLyricStickerScene) aLambdaS20S1201000_17.l2).b.invoke();
            editLyricStickerViewModelInvoke.getClass();
            editLyricStickerViewModelInvoke.setState(AFLambdaS373S0000000_17.get$arr$(294));
            ((EditLyricStickerScene) aLambdaS20S1201000_17.l2).jy().LIZLLL().getShortVideoContext().getEditReportModel().setSearchParams(resultBean.getSearchParams());
        } else {
            ((EditLyricStickerScene) aLambdaS20S1201000_17.l2).LLL(aLambdaS20S1201000_17.i3);
        }
        if (resultBean.isFromCutMusic() && (editMusicModelLJJIFFI = ((EditLyricStickerScene) aLambdaS20S1201000_17.l2).jy().LIZLLL().LJZL().LJJIFFI()) != null) {
            editMusicModelLJJIFFI.setEditMusicFrom("lyricsticker");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S1201000_17(InterfaceC744940T3x interfaceC744940T3x, InterfaceC744940T3x interfaceC744940T3x2, String str, int i, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = interfaceC744940T3x;
        this.s0 = interfaceC744940T3x2;
        this.i3 = str;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S1201000_17(String str, String str2, ArrayList<EffectPointModel> arrayList, int i, AtomicBoolean atomicBoolean) {
        super(1);
        this.$t = atomicBoolean;
        this.s0 = str;
        this.l2 = str2;
        this.i3 = arrayList;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1201000_17(EditLyricStickerScene editLyricStickerScene, Effect effect, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = editLyricStickerScene;
        this.l1 = effect;
        this.s0 = str;
        this.i3 = i;
    }
}
