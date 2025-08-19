package kotlin.jvm.internal;

import X.C701690RXo;
import X.C708630RkA;
import X.C712410RqG;
import X.C721060SAb;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentMV;
import com.bytedance.ies.nle.editor_jni.NLESegmentMVResolution;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackMV;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.ui.EditDraftIntentKtxKt;
import com.ss.android.ugc.gamora.editor.preview.AwemeEditPreviewComponent;
import com.ss.android.ugc.gamora.editor.text.util.TextUtil;
import com.ss.android.vesdk.VESize;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS12S0410000_17 extends Lambda implements Function1 {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, android.content.Intent] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0410000_17 aLambdaS12S0410000_17, Object obj) {
        String str;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj;
        if (aLambdaS12S0410000_17.z4) {
            Intrinsics.checkNotNull(videoPublishEditModel);
            TextUtil.LJFF(videoPublishEditModel);
        } else {
            String musicPath = videoPublishEditModel.getMusicPath();
            if (musicPath == null || musicPath.length() == 0) {
                AVMusic aVMusic = (AVMusic) aLambdaS12S0410000_17.l2;
                if (aVMusic != null) {
                    str = aVMusic.path;
                } else {
                    str = null;
                }
                videoPublishEditModel.setMusicPath(str);
            }
            videoPublishEditModel.mMusicStart = ((Intent) aLambdaS12S0410000_17.l1).getIntExtra("music_start", 0);
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS12S0410000_17.l3;
            Context context = (Context) aLambdaS12S0410000_17.l0;
            Intrinsics.checkNotNull(videoPublishEditModel);
            objectRef.element = EditDraftIntentKtxKt.LIZ(context, videoPublishEditModel, 8, (Intent) ((Ref.ObjectRef) aLambdaS12S0410000_17.l3).element, "CameraClientNavigationImpl.openTextEditActivity");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0410000_17 aLambdaS12S0410000_17, Object obj) {
        NLETrack next;
        int iSwigValue;
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        ArrayList<NLETrack> arrayListLJJLIIIJL = editorPro.LIZ.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (NLETrackMV.LJLJJLL(next) != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrackMV nLETrackMVLJLJJLL = NLETrackMV.LJLJJLL(next);
        if (nLETrackMVLJLJJLL != null) {
            MvCreateVideoData mvCreateVideoData = (MvCreateVideoData) aLambdaS12S0410000_17.l1;
            boolean z = aLambdaS12S0410000_17.z4;
            AVMusic aVMusic = (AVMusic) aLambdaS12S0410000_17.l0;
            AwemeEditPreviewComponent awemeEditPreviewComponent = (AwemeEditPreviewComponent) aLambdaS12S0410000_17.l3;
            List list = (List) aLambdaS12S0410000_17.l2;
            NLEResourceNode nLEResourceNode = new NLEResourceNode();
            nLEResourceNode.LJIILJJIL(mvCreateVideoData.mvResUnzipPath);
            nLETrackMVLJLJJLL.LJLLLL(nLEResourceNode);
            if (mvCreateVideoData.resRatio == 1) {
                iSwigValue = NLESegmentMVResolution.RES_1080P.swigValue();
            } else {
                iSwigValue = NLESegmentMVResolution.RES_720P.swigValue();
            }
            nLETrackMVLJLJJLL.LJLLLLLL(iSwigValue);
            Iterator<NLETrackSlot> it2 = nLETrackMVLJLJJLL.LJJLIIIJLLLLLLLZ().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                nLETrackMVLJLJJLL.LJL(it2.next());
            }
            Intrinsics.checkNotNull(mvCreateVideoData);
            List<VESize> listLIZ = C708630RkA.LIZ(mvCreateVideoData);
            ArrayList<String> srcSelectMediaList = mvCreateVideoData.srcSelectMediaList;
            Intrinsics.checkNotNullExpressionValue(srcSelectMediaList, "srcSelectMediaList");
            Iterator<String> it3 = srcSelectMediaList.iterator();
            int i = 0;
            while (it3.hasNext()) {
                String next2 = it3.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NLETrackSlot nLETrackSlot = new NLETrackSlot();
                NLESegmentMV nLESegmentMV = new NLESegmentMV();
                NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
                nLEResourceNode2.LJIILJJIL(next2);
                nLESegmentMV.LJI(nLEResourceNode2);
                if (i < list.size()) {
                    nLESegmentMV.LJII((String) list.get(i));
                }
                if (i < ((ArrayList) listLIZ).size()) {
                    nLESegmentMV.LJFF(((VESize) r9.get(i)).height);
                    nLESegmentMV.LJIIIIZZ(((VESize) r9.get(i)).width);
                }
                nLETrackSlot.LJLIIL(nLESegmentMV);
                nLETrackMVLJLJJLL.LJJJJ(nLETrackSlot);
                i = i2;
            }
            MusicBgmParams musicBgmParams = new MusicBgmParams();
            musicBgmParams.LIZIZ = "";
            float f = 1.0f;
            musicBgmParams.LJII = 1.0f;
            editorPro.LJFF().LJJJJI(musicBgmParams);
            if (z && aVMusic != null) {
                VideoPublishEditModel videoPublishEditModelW0 = awemeEditPreviewComponent.W0();
                VEPreviewMusicParams vEPreviewMusicParams = new VEPreviewMusicParams();
                vEPreviewMusicParams.a = aVMusic.path;
                vEPreviewMusicParams.b = 0;
                vEPreviewMusicParams.f = aVMusic.getMusicId();
                vEPreviewMusicParams.c = C721060SAb.LIZ(C701690RXo.LJ().LIZ, aVMusic.path);
                vEPreviewMusicParams.o = true;
                if (!TextUtils.isEmpty(videoPublishEditModelW0.musicId)) {
                    f = videoPublishEditModelW0.musicVolume;
                }
                vEPreviewMusicParams.e = f;
                VEVideoEditor vEVideoEditorSA = awemeEditPreviewComponent.sA();
                if (vEVideoEditorSA != null) {
                    vEVideoEditorSA.LJIIJ(vEPreviewMusicParams);
                }
            }
        }
        VEVideoEditor vEVideoEditorSA2 = ((AwemeEditPreviewComponent) aLambdaS12S0410000_17.l3).sA();
        if (vEVideoEditorSA2 != null) {
            vEVideoEditorSA2.LJJ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S0410000_17(AwemeEditPreviewComponent awemeEditPreviewComponent, AwemeEditPreviewComponent awemeEditPreviewComponent2, MvCreateVideoData mvCreateVideoData, boolean z, AVMusic aVMusic, List<String> list) {
        super(1);
        this.$t = list;
        this.l3 = awemeEditPreviewComponent;
        this.l1 = awemeEditPreviewComponent2;
        this.z4 = mvCreateVideoData;
        this.l0 = z;
        this.l2 = aVMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S0410000_17(boolean z, boolean z2, AVMusic aVMusic, Intent intent, Ref.ObjectRef<Intent> objectRef, Context context) {
        super(1);
        this.$t = context;
        this.z4 = z;
        this.l2 = z2;
        this.l1 = aVMusic;
        this.l3 = intent;
        this.l0 = objectRef;
    }
}
