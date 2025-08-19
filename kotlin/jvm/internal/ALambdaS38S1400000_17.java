package kotlin.jvm.internal;

import X.C730780Sen;
import X.InterfaceC716300RwX;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS38S1400000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S1400000_17 aLambdaS38S1400000_17) {
        ((VideoPublishEditModel) aLambdaS38S1400000_17.l3).getEditMusicModel().setLazyGetStreamMusicUrl(false);
        ((VideoPublishEditModel) aLambdaS38S1400000_17.l3).setMusicPath(aLambdaS38S1400000_17.s0);
        InterfaceC716300RwX interfaceC716300RwX = (InterfaceC716300RwX) aLambdaS38S1400000_17.l2;
        if (interfaceC716300RwX != null) {
            interfaceC716300RwX.Yz0();
        }
        EditMusicViewModel editMusicViewModel = (EditMusicViewModel) aLambdaS38S1400000_17.l1;
        if (editMusicViewModel != null) {
            editMusicViewModel.RT0((AVMusic) aLambdaS38S1400000_17.l4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S1400000_17 aLambdaS38S1400000_17) {
        String urlKey;
        UrlModel urlModel;
        ((VideoPublishEditModel) aLambdaS38S1400000_17.l3).getEditMusicModel().setLazyGetStreamMusicUrl(false);
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS38S1400000_17.l3;
        C730780Sen c730780Sen = C730780Sen.LIZ;
        String str = aLambdaS38S1400000_17.s0;
        AVMusic aVMusic = (AVMusic) aLambdaS38S1400000_17.l4;
        if (aVMusic != null && (urlModel = aVMusic.playUrl) != null) {
            urlKey = urlModel.getUrlKey();
        } else {
            urlKey = null;
        }
        videoPublishEditModel.setMusicPath(c730780Sen.LJFF(str, urlKey));
        InterfaceC716300RwX interfaceC716300RwX = (InterfaceC716300RwX) aLambdaS38S1400000_17.l2;
        if (interfaceC716300RwX != null) {
            interfaceC716300RwX.Yz0();
        }
        EditMusicViewModel editMusicViewModel = (EditMusicViewModel) aLambdaS38S1400000_17.l1;
        if (editMusicViewModel != null) {
            editMusicViewModel.RT0((AVMusic) aLambdaS38S1400000_17.l4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S1400000_17(VideoPublishEditModel videoPublishEditModel, String str, InterfaceC716300RwX interfaceC716300RwX, EditMusicViewModel editMusicViewModel, AVMusic aVMusic, int i) {
        super(0);
        this.$t = i;
        this.l3 = videoPublishEditModel;
        this.s0 = str;
        this.l2 = interfaceC716300RwX;
        this.l1 = editMusicViewModel;
        this.l4 = aVMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S1400000_17(VideoPublishEditModel videoPublishEditModel, String str, AVMusic aVMusic, InterfaceC716300RwX interfaceC716300RwX, EditMusicViewModel editMusicViewModel, int i) {
        super(0);
        this.$t = i;
        this.l3 = videoPublishEditModel;
        this.s0 = str;
        this.l4 = aVMusic;
        this.l2 = interfaceC716300RwX;
        this.l1 = editMusicViewModel;
    }
}
