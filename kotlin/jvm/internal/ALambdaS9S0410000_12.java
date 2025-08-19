package kotlin.jvm.internal;

import X.C0K3V;
import X.C0RLG;
import X.C0RLH;
import X.C1868270ybm;
import X.C2239721Ced;
import X.InterfaceC528970Ki4;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.pic.PictureMockViewModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS9S0410000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0410000_12 aLambdaS9S0410000_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((ArrayList) ((PictureMockViewModel) aLambdaS9S0410000_12.l3).b).clear();
        if (zBooleanValue) {
            ((PictureMockViewModel) aLambdaS9S0410000_12.l3).bl1((StoryPictureContent) aLambdaS9S0410000_12.l2, (Message) aLambdaS9S0410000_12.l1, aLambdaS9S0410000_12.z4, (Function1) aLambdaS9S0410000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0410000_12 aLambdaS9S0410000_12, Object obj) {
        String string;
        C0K3V info = (C0K3V) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        MediaCheckHelper mediaCheckHelper = (MediaCheckHelper) aLambdaS9S0410000_12.l3;
        MyMediaModel myMediaModel = (MyMediaModel) aLambdaS9S0410000_12.l1;
        AvAlbumMobUtilsKt.LJJIJ(info, mediaCheckHelper.LIZIZ.i);
        AvAlbumMobUtilsKt.LJJIL(1, info.LIZIZ, info.LJ, myMediaModel, info.LIZJ);
        CreativeMonitorExperiment.LJII("aweme_movie_import_error_rate", new ALambdaS485S0200000_12(info, myMediaModel, 30));
        CreativeMonitorExperiment.LJII("multi_import_video_error", new ALambdaS896S0100000_12(info, 119));
        AvAlbumMobUtilsKt.LJJIJIIJI(info.LJ);
        AvAlbumMobUtilsKt.LJJIJL(myMediaModel, false);
        MediaCheckHelper mediaCheckHelper2 = (MediaCheckHelper) aLambdaS9S0410000_12.l3;
        boolean z = aLambdaS9S0410000_12.z4;
        ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12(mediaCheckHelper2, info, 21);
        mediaCheckHelper2.getClass();
        MediaCheckHelper.LJII(aLambdaS537S0200000_12, z);
        MediaCheckHelper mediaCheckHelper3 = (MediaCheckHelper) aLambdaS9S0410000_12.l3;
        ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12((InterfaceC528970Ki4) aLambdaS9S0410000_12.l0, 50);
        mediaCheckHelper3.getClass();
        MediaCheckHelper.LJII(aLambdaS843S0100000_12, true);
        C0RLH c0rlhLIZIZ = C0RLG.LIZIZ((C0RLH) aLambdaS9S0410000_12.l2, info.LJFF);
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("album_media_model", ((MyMediaModel) aLambdaS9S0410000_12.l1).toString());
        pairArr[1] = TuplesKt.to("error_code", Integer.valueOf(info.LJ));
        pairArr[2] = TuplesKt.to("file_suffix", info.LIZLLL);
        VEUtils.VEVideoFileInfo vEVideoFileInfo = info.LJI;
        if (vEVideoFileInfo == null || (string = vEVideoFileInfo.toString()) == null) {
            string = "";
        }
        pairArr[3] = TuplesKt.to("video_file_info", string);
        c0rlhLIZIZ.LIZ(MapsKt__MapsKt.mutableMapOf(pairArr));
        C1868270ybm.LIZJ.LJIIIIZZ(c0rlhLIZIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0410000_12(MediaCheckHelper mediaCheckHelper, MyMediaModel myMediaModel, boolean z, C0RLH c0rlh, InterfaceC528970Ki4 interfaceC528970Ki4, int i) {
        super(1);
        this.$t = i;
        this.l3 = mediaCheckHelper;
        this.l1 = myMediaModel;
        this.z4 = z;
        this.l2 = c0rlh;
        this.l0 = interfaceC528970Ki4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S0410000_12(PictureMockViewModel pictureMockViewModel, PictureMockViewModel pictureMockViewModel2, StoryPictureContent storyPictureContent, Message message, boolean z, Function1<? super C2239721Ced, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = pictureMockViewModel;
        this.l2 = pictureMockViewModel2;
        this.l1 = storyPictureContent;
        this.z4 = message;
        this.l0 = z;
    }
}
