package kotlin.jvm.internal;

import X.C712410RqG;
import android.content.Context;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.android.ugc.gamora.editor.cutvideo.controller.EditCutVideoEditorPresenter;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS1S2301000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2301000_17 aLambdaS1S2301000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesPlayerMob.LIZ(creativeMobEvent, (Aweme) aLambdaS1S2301000_17.l2, (LaunchConfig) aLambdaS1S2301000_17.l4, (Context) aLambdaS1S2301000_17.l3);
        creativeMobEvent.appendParam("enter_from", aLambdaS1S2301000_17.s0);
        creativeMobEvent.appendParam("material_cnt", aLambdaS1S2301000_17.i5);
        creativeMobEvent.appendParam("pos", MemoriesDataCenter.LJ + 1);
        String str = aLambdaS1S2301000_17.s1;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        if (ToolThemeVideoSupportTemplate.LIZIZ()) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2301000_17 aLambdaS1S2301000_17, Object obj) {
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        NLETrackSlot nLETrackSlot;
        C712410RqG it = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EditCutVideoEditorPresenter editCutVideoEditorPresenter = (EditCutVideoEditorPresenter) aLambdaS1S2301000_17.l4;
        NLETrackType nLETrackType = (NLETrackType) aLambdaS1S2301000_17.l3;
        String str = aLambdaS1S2301000_17.s0;
        editCutVideoEditorPresenter.getClass();
        NLETrack nLETrackLJIIIIZZ = it.LJIIIIZZ(new ALambdaS142S1100000_17(nLETrackType, str, 61));
        if (nLETrackLJIIIIZZ != null) {
            int i = aLambdaS1S2301000_17.i5;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS1S2301000_17.l2;
            String str2 = aLambdaS1S2301000_17.s1;
            if (nLETrackLJIIIIZZ.LJJLIIJ().size() > i && (arrayListLJJLIIJ = nLETrackLJIIIIZZ.LJJLIIJ()) != null && (nLETrackSlot = arrayListLJJLIIJ.get(i)) != null) {
                String strLJJJI = it.LIZIZ.LJI().LJJJI(nLETrackSlot.getUUID(), str2);
                T t2 = strLJJJI;
                if (strLJJJI == null) {
                    t2 = "";
                }
                objectRef.element = t2;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S2301000_17(EditCutVideoEditorPresenter editCutVideoEditorPresenter, EditCutVideoEditorPresenter editCutVideoEditorPresenter2, NLETrackType nLETrackType, String str, int i, Ref.ObjectRef<String> objectRef, String str2) {
        super(1);
        this.$t = str2;
        this.l4 = editCutVideoEditorPresenter;
        this.l3 = editCutVideoEditorPresenter2;
        this.s0 = nLETrackType;
        this.i5 = str;
        this.l2 = i;
        this.s1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2301000_17(Aweme aweme, LaunchConfig launchConfig, Context context, String str, int i, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = aweme;
        this.l4 = launchConfig;
        this.l3 = context;
        this.s0 = str;
        this.i5 = i;
        this.s1 = str2;
    }
}
