package kotlin.jvm.internal;

import X.C715310Ruw;
import X.InterfaceC716300RwX;
import X.InterfaceC716890RxU;
import X.InterfaceC737840SqB;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.restore.HashtagStickerRestoreComponentV2;
import dmt.av.video.editorfactory.VEVideoEditor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS18S1500000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S1500000_17 aLambdaS18S1500000_17) {
        InterfaceC737840SqB interfaceC737840SqBZ0 = ((HashtagStickerRestoreComponentV2) aLambdaS18S1500000_17.l5).z0();
        if (interfaceC737840SqBZ0 != null) {
            return interfaceC737840SqBZ0.Q61((Context) aLambdaS18S1500000_17.l1, (Boolean) aLambdaS18S1500000_17.l3, (HashtagStruct) aLambdaS18S1500000_17.l2, null, new ALambdaS490S0200000_17((NormalTrackTimeStamp) aLambdaS18S1500000_17.l4, (HashtagStickerRestoreComponentV2) aLambdaS18S1500000_17.l5, 462));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S1500000_17 aLambdaS18S1500000_17) {
        InterfaceC737840SqB interfaceC737840SqBZ0 = ((HashtagStickerRestoreComponentV2) aLambdaS18S1500000_17.l5).z0();
        if (interfaceC737840SqBZ0 != null) {
            Context context = (Context) aLambdaS18S1500000_17.l1;
            Boolean bool = (Boolean) aLambdaS18S1500000_17.l3;
            HashtagStruct hashtagStruct = (HashtagStruct) aLambdaS18S1500000_17.l2;
            return interfaceC737840SqBZ0.Q61(context, bool, hashtagStruct, null, new ALambdaS95S0400000_17((NormalTrackTimeStamp) aLambdaS18S1500000_17.l4, (HashtagStickerRestoreComponentV2) aLambdaS18S1500000_17.l5, context, hashtagStruct, 21));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S1500000_17 aLambdaS18S1500000_17) {
        VEVideoEditor vEVideoEditorSA;
        String str = aLambdaS18S1500000_17.s0;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS18S1500000_17.l3;
        InterfaceC716300RwX interfaceC716300RwX = (InterfaceC716300RwX) aLambdaS18S1500000_17.l2;
        EditMusicViewModel editMusicViewModel = (EditMusicViewModel) aLambdaS18S1500000_17.l1;
        InterfaceC716890RxU interfaceC716890RxU = (InterfaceC716890RxU) aLambdaS18S1500000_17.l4;
        if ((str == null || str.length() == 0) && videoPublishEditModel.getAdvanceEditorModel().isAdvancedEditDraft() && interfaceC716300RwX != null && editMusicViewModel != null && interfaceC716890RxU != null && (vEVideoEditorSA = interfaceC716300RwX.sA()) != null) {
            C715310Ruw.LIZLLL("", vEVideoEditorSA.LJJ(), new ALambdaS240S0300000_17(videoPublishEditModel, editMusicViewModel, interfaceC716890RxU, 228));
        }
        ((Function0) aLambdaS18S1500000_17.l5).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S1500000_17(String str, String str2, VideoPublishEditModel videoPublishEditModel, InterfaceC716300RwX interfaceC716300RwX, EditMusicViewModel editMusicViewModel, InterfaceC716890RxU interfaceC716890RxU, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.s0 = str;
        this.l3 = str2;
        this.l2 = videoPublishEditModel;
        this.l1 = interfaceC716300RwX;
        this.l4 = editMusicViewModel;
        this.l5 = interfaceC716890RxU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1500000_17(HashtagStickerRestoreComponentV2 hashtagStickerRestoreComponentV2, Context context, Boolean bool, HashtagStruct hashtagStruct, String str, NormalTrackTimeStamp normalTrackTimeStamp, int i) {
        super(0);
        this.$t = i;
        this.l5 = hashtagStickerRestoreComponentV2;
        this.l1 = context;
        this.l3 = bool;
        this.l2 = hashtagStruct;
        this.s0 = str;
        this.l4 = normalTrackTimeStamp;
    }
}
