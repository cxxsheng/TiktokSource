package kotlin.jvm.internal;

import X.C099G;
import X.C1868270ybm;
import X.C1900290zRQ;
import X.C526060KdN;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.als.livephoto.AlbumLivePhotoLogicComponent;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Music;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS5S1410000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1410000_12 aLambdaS5S1410000_12) {
        String id;
        final Function1 function1 = (Function1) aLambdaS5S1410000_12.l3;
        final boolean z = aLambdaS5S1410000_12.z5;
        SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener iSaveVideoToLocalListener = new SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener() { // from class: X.0Jdv
            @Override // com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener
            public final boolean needCopyFile() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener
            public final boolean needSendDownloadMobEvent() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener
            public final void onProgress(int i) {
            }

            @Override // com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener
            public final boolean needWaterMask() {
                return z;
            }

            @Override // com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener
            public final void onCompileComplete(File file) {
                Function1<File, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(file);
                }
            }
        };
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS5S1410000_12.l2;
        Music music = ((VideoComposer) aLambdaS5S1410000_12.l4).getMusic();
        if (music != null) {
            id = music.getId();
        } else {
            id = null;
        }
        videoPublishEditModel.musicId = id;
        if (VideoPublishEditModelExtKt.LJLL((VideoPublishEditModel) aLambdaS5S1410000_12.l2) && aLambdaS5S1410000_12.s0 != null && ((VideoPublishEditModel) aLambdaS5S1410000_12.l2).getMusicPath() != null) {
            String musicPath = ((VideoPublishEditModel) aLambdaS5S1410000_12.l2).getMusicPath();
            Intrinsics.checkNotNullExpressionValue(musicPath, "getMusicPath(...)");
            String strLIZIZ = C1900290zRQ.LIZIZ(musicPath);
            if (!FileUtils.LIZJ(strLIZIZ)) {
                File fileLJII = FileUtils.LJII(strLIZIZ, true);
                Intrinsics.checkNotNullExpressionValue(fileLJII, "createFile(...)");
                FilesKt__FileReadWriteKt.writeText$default(fileLJII, aLambdaS5S1410000_12.s0, null, 2, null);
            }
        }
        new SaveVideoToLocalPublishEntrance((FragmentActivity) ((Activity) aLambdaS5S1410000_12.l1), new Bundle(), (VideoPublishEditModel) aLambdaS5S1410000_12.l2, null, iSaveVideoToLocalListener).realPublish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1410000_12 aLambdaS5S1410000_12) {
        Object objCreateFailure;
        String str;
        ArrayList arrayList;
        int size;
        List<MyMediaModel> list;
        List<MyMediaModel> list2;
        if (!((AlbumLivePhotoLogicComponent) aLambdaS5S1410000_12.l4).x0()) {
            try {
                C099G c099g = (C099G) aLambdaS5S1410000_12.l1;
                if (c099g != null) {
                    if (((ArrayList) aLambdaS5S1410000_12.l2).size() > c099g.LJ.size()) {
                        ((C099G) aLambdaS5S1410000_12.l1).LJ = (ArrayList) aLambdaS5S1410000_12.l2;
                    }
                }
                C526060KdN value = ((AlbumLivePhotoLogicComponent) aLambdaS5S1410000_12.l3).t0().f8571m.getValue();
                if (value != null) {
                    str = value.LIZJ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, aLambdaS5S1410000_12.s0)) {
                    C526060KdN value2 = ((AlbumLivePhotoLogicComponent) aLambdaS5S1410000_12.l3).t0().f8571m.getValue();
                    if (value2 != null && (list2 = value2.LIZ) != null) {
                        arrayList = new ArrayList();
                        for (Object obj : list2) {
                            if (((MyMediaModel) obj).isLivePhotoType()) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = (ArrayList) aLambdaS5S1410000_12.l2;
                    }
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    int size2 = arrayList2.size();
                    C526060KdN value3 = ((AlbumLivePhotoLogicComponent) aLambdaS5S1410000_12.l3).t0().n.getValue();
                    if (value3 != null && (list = value3.LIZ) != null) {
                        size = list.size();
                    } else {
                        size = -1;
                    }
                    if (size2 >= size) {
                        ((AlbumLivePhotoLogicComponent) aLambdaS5S1410000_12.l3).t0().Il1(aLambdaS5S1410000_12.s0, aLambdaS5S1410000_12.z5, arrayList2);
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.als.liv219.AlbumLivePhotoLogicComponent$innerUpdateLivePhotoMediaList$$inlined$post$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1868270ybm.LIZJ.LJI("AlbumLivePhotoApi", thM1869exceptionOrNullimpl);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1410000_12(AlbumLivePhotoLogicComponent albumLivePhotoLogicComponent, C099G c099g, AlbumLivePhotoLogicComponent albumLivePhotoLogicComponent2, String str, ArrayList arrayList, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l4 = albumLivePhotoLogicComponent;
        this.l1 = c099g;
        this.l3 = albumLivePhotoLogicComponent2;
        this.s0 = str;
        this.l2 = arrayList;
        this.z5 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S1410000_12(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2, VideoComposer videoComposer, String str, Activity activity, Function1<? super File, Unit> function1, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l2 = videoPublishEditModel;
        this.l4 = videoPublishEditModel2;
        this.s0 = videoComposer;
        this.l1 = str;
        this.l3 = activity;
        this.z5 = function1;
    }
}
