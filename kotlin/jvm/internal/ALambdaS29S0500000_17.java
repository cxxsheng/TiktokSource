package kotlin.jvm.internal;

import X.C2268221DjV;
import X.C620802Nn;
import X.InterfaceC716300RwX;
import X.InterfaceC716890RxU;
import X.InterfaceC744470T2c;
import X.InterfaceC744940T3x;
import X.InterfaceC753170TZo;
import android.content.Intent;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditPageScene;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.vesdk.VEUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS29S0500000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0500000_17 aLambdaS29S0500000_17, Object obj) {
        InterfaceC744470T2c interfaceC744470T2c = (InterfaceC744470T2c) aLambdaS29S0500000_17.l1;
        int iLJFF = BrightnessKt.LJFF(((InfiniEditPageScene) aLambdaS29S0500000_17.l4).getActivity());
        InterfaceC744940T3x interfaceC744940T3xLJJJI = ((InterfaceC753170TZo) aLambdaS29S0500000_17.l2).LJJJI(null, (CreationData) aLambdaS29S0500000_17.l0);
        interfaceC744470T2c.LJJIII(iLJFF, interfaceC744940T3xLJJJI, (Intent) aLambdaS29S0500000_17.l3, VEUtils.getVideoFileInfo(interfaceC744940T3xLJJJI.LJJIII()), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0500000_17 aLambdaS29S0500000_17, Object obj) {
        String musicId = (String) obj;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        C2268221DjV.LIZ().LJLJLLL().LJIJ(true);
        C620802Nn.LIZ(new ALambdaS18S1500000_17(musicId, (String) aLambdaS29S0500000_17.l2, (VideoPublishEditModel) aLambdaS29S0500000_17.l1, (InterfaceC716300RwX) aLambdaS29S0500000_17.l0, (EditMusicViewModel) aLambdaS29S0500000_17.l3, (InterfaceC716890RxU) aLambdaS29S0500000_17.l4, (Function0<Unit>) 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS29S0500000_17(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2, InterfaceC716300RwX interfaceC716300RwX, EditMusicViewModel editMusicViewModel, InterfaceC716890RxU interfaceC716890RxU, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = videoPublishEditModel;
        this.l1 = videoPublishEditModel2;
        this.l0 = interfaceC716300RwX;
        this.l3 = editMusicViewModel;
        this.l4 = interfaceC716890RxU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0500000_17(InterfaceC744470T2c interfaceC744470T2c, InfiniEditPageScene infiniEditPageScene, InterfaceC753170TZo interfaceC753170TZo, CreationData creationData, Intent intent, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC744470T2c;
        this.l4 = infiniEditPageScene;
        this.l2 = interfaceC753170TZo;
        this.l0 = creationData;
        this.l3 = intent;
    }
}
