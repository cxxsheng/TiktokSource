package kotlin.jvm.internal;

import X.C08IY;
import X.C0K3V;
import X.C0L4K;
import X.C0RLG;
import X.C0RLH;
import X.C1868270ybm;
import X.C424410Gdo;
import X.C424420Gdp;
import X.C425170Gf2;
import X.InterfaceC528970Ki4;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl;
import com.ss.android.ugc.aweme.social.util.ComposerMobUtilKt;
import com.ss.android.ugc.aweme.template.TemplateMob;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public class ALambdaS3S0400100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0400100_12 aLambdaS3S0400100_12, Object obj) {
        int i;
        int i2;
        int i3;
        String str;
        Object next;
        C0K3V info = (C0K3V) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        MediaCheckHelper mediaCheckHelper = (MediaCheckHelper) aLambdaS3S0400100_12.l3;
        ALambdaS57S0200100_12 aLambdaS57S0200100_12 = new ALambdaS57S0200100_12((InterfaceC528970Ki4) aLambdaS3S0400100_12.l0, info, aLambdaS3S0400100_12.j4, 0);
        mediaCheckHelper.getClass();
        MediaCheckHelper.LJII(aLambdaS57S0200100_12, true);
        MediaCheckHelper mediaCheckHelper2 = (MediaCheckHelper) aLambdaS3S0400100_12.l3;
        MyMediaModel myMediaModel = (MyMediaModel) aLambdaS3S0400100_12.l1;
        AvAlbumMobUtilsKt.LJJIJ(info, mediaCheckHelper2.LIZIZ.i);
        AvAlbumMobUtilsKt.LJJIL(0, info.LIZIZ, info.LJ, myMediaModel, info.LIZJ);
        CreativeMonitorExperiment.LJII("aweme_movie_import_error_rate", AFLambdaS365S0000000_12.get$arr$(148));
        AvAlbumMobUtilsKt.LJJIJL(myMediaModel, true);
        String filePath = myMediaModel.getFileLocalUriPath();
        long jLJIIJ = FileUtils.LJIIJ(AlbumExtensionKt.LJIIIZ(myMediaModel));
        VEUtils.VEVideoFileInfo vEVideoFileInfo = myMediaModel.i;
        if (vEVideoFileInfo != null) {
            i = vEVideoFileInfo.width;
            i2 = vEVideoFileInfo.height;
            i3 = vEVideoFileInfo.duration;
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        String mvSource = mediaCheckHelper2.LIZIZ.m4;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(mvSource, "mvSource");
        if (!TemplateMob.LJ) {
            if (StringExtKt.isNotNullOrEmpty(mvSource)) {
                str = "TemplateFollow";
            } else {
                str = "AlbumAutoFilm";
            }
            TemplateMob.LIZIZ = str;
            if (filePath.length() != 0) {
                TemplateMob.LIZ("prepare_material");
                try {
                    List list = (List) ((LinkedHashMap) TemplateMob.LIZ).get(TemplateMob.LIZIZ);
                    Unit unit = null;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "prepare_material")) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (((C425170Gf2) next) != null) {
                            new C0L4K("select_media", TemplateMob.LIZJ, 1790);
                            System.currentTimeMillis();
                            new C08IY(i, jLJIIJ, i2, i3, filePath);
                            unit = Unit.INSTANCE;
                        }
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "storeMediaSelected", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        C1868270ybm.LIZJ.LJIIIIZZ(C0RLG.LIZJ((C0RLH) aLambdaS3S0400100_12.l2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0400100_12 aLambdaS3S0400100_12, Object obj) {
        String creationId;
        String reactId;
        String shootWay;
        String enterFrom;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        BizData bizData = ((Creation) aLambdaS3S0400100_12.l1).getBizData();
        if (bizData != null) {
            creationId = bizData.getCreationId();
        } else {
            creationId = null;
        }
        if (creationId != null && !StringsKt__StringsKt.isBlank(creationId)) {
            Creation creation = (Creation) aLambdaS3S0400100_12.l1;
            BizData bizData2 = creation.getBizData();
            String str = "composer";
            if (bizData2 == null || (shootWay = bizData2.getShootWay()) == null) {
                shootWay = "composer";
            }
            BizData bizData3 = creation.getBizData();
            if (bizData3 != null && (enterFrom = bizData3.getEnterFrom()) != null) {
                str = enterFrom;
            }
            C424420Gdp.LIZ = new C424410Gdo(shootWay, creationId, str);
        }
        IVideoComposerService iVideoComposerServiceVideoComposerService = execute.videoComposerService();
        Activity activity = (Activity) aLambdaS3S0400100_12.l0;
        IVideoComposerService.DefaultImpls.preview$default(iVideoComposerServiceVideoComposerService, activity, (VideoComposer) aLambdaS3S0400100_12.l2, new ALambdaS235S0300000_12((Creation) aLambdaS3S0400100_12.l1, activity, (ComposerServiceImpl) aLambdaS3S0400100_12.l3, 69), null, 8, null);
        ComposerMobUtilKt.LIZ("editor", (Creation) aLambdaS3S0400100_12.l1, 1, "", System.currentTimeMillis() - aLambdaS3S0400100_12.j4);
        BizData bizData4 = ((Creation) aLambdaS3S0400100_12.l1).getBizData();
        if (bizData4 == null || (reactId = bizData4.getReactId()) == null) {
            return null;
        }
        ((ComposerServiceImpl) aLambdaS3S0400100_12.l3).getClass();
        ComposerServiceImpl.LJIILL(reactId, true);
        return reactId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0400100_12(Creation creation, Activity activity, VideoComposer videoComposer, long j, ComposerServiceImpl composerServiceImpl, int i) {
        super(1);
        this.$t = i;
        this.l1 = creation;
        this.l0 = activity;
        this.l2 = videoComposer;
        this.j4 = j;
        this.l3 = composerServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0400100_12(MediaCheckHelper mediaCheckHelper, MyMediaModel myMediaModel, C0RLH c0rlh, InterfaceC528970Ki4 interfaceC528970Ki4, long j, int i) {
        super(1);
        this.$t = i;
        this.l3 = mediaCheckHelper;
        this.l1 = myMediaModel;
        this.l2 = c0rlh;
        this.l0 = interfaceC528970Ki4;
        this.j4 = j;
    }
}
